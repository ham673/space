/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */


public abstract class Vehicle {
    public static final double BOOST_MULTIPLIER = 1.5;
    public static final double GRASS_FACTOR = 0.2;
    public static final double REVERSE_FACTOR = 0.4;

    private static final double BRAKE_DECELERATION = 420;
    private static final double FRICTION = 110;
    private static final double SLIDE_FRICTION = 25;
    private static final double OVERSPEED_DECAY = 260;
    private static final double WALL_SPEED_KEEP = 0.4;
    private static final double MIN_STEER_FACTOR = 0.4;

    private final String name;
    private final double maxSpeed;
    private final double acceleration;
    private final double handling;
    private final double length;
    private final double width;

    private double x;
    private double y;
    private double heading;
    private double speed;

    private int lapsCompleted;
    private int checkpointIndex;

    private double boostTimer;
    private double controlLossTimer;

    protected Vehicle(String name, double maxSpeed, double acceleration, double handling,
                      double length, double width) {
        if (maxSpeed <= 0 || acceleration <= 0 || handling <= 0) {
            throw new IllegalArgumentException("Vehicle stats must be positive");
        }
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.length = length;
        this.width = width;
    }

    public abstract void onCollision(Obstacle obstacle);

    public abstract String getSpecialEffect();

    public void update(double dt, DriveInput input, boolean onGrass) {
        boostTimer = Math.max(0, boostTimer - dt);
        controlLossTimer = Math.max(0, controlLossTimer - dt);
        double previousSpeed = speed;

        double limit = maxSpeed * (boostTimer > 0 ? BOOST_MULTIPLIER : 1.0)
                * (onGrass ? GRASS_FACTOR : 1.0);
        double reverseLimit = maxSpeed * REVERSE_FACTOR * (onGrass ? GRASS_FACTOR : 1.0);

        if (controlLossTimer > 0) {
            speed = moveToward(speed, 0, SLIDE_FRICTION * dt);
        } else {
            if (input.isAccelerate()) {
                speed += acceleration * dt;
            } else if (input.isBrake()) {
                if (speed > 0) {
                    speed -= BRAKE_DECELERATION * dt;
                } else {
                    speed -= acceleration * dt;
                }
            } else {
                speed = moveToward(speed, 0, FRICTION * dt);
            }
            steer(dt, input);
        }

        if (speed > limit) {
            speed = Math.max(limit, previousSpeed - OVERSPEED_DECAY * dt);
        }
        if (speed < -reverseLimit) {
            speed = Math.min(-reverseLimit, previousSpeed + OVERSPEED_DECAY * dt);
        }

        x += Math.cos(heading) * speed * dt;
        y += Math.sin(heading) * speed * dt;
    }

    private void steer(double dt, DriveInput input) {
        double direction = (input.isRight() ? 1 : 0) - (input.isLeft() ? 1 : 0);
        if (direction == 0 || Math.abs(speed) < 1) {
            return;
        }
        double speedFactor = Math.max(MIN_STEER_FACTOR,
                Math.min(1.0, Math.abs(speed) / (maxSpeed * 0.35)));
        double reverse = speed >= 0 ? 1 : -1;
        heading += direction * reverse * handling * speedFactor * dt;
        heading = normalizeAngle(heading);
    }

    private static double moveToward(double value, double target, double maxDelta) {
        if (Math.abs(target - value) <= maxDelta) {
            return target;
        }
        return value + Math.signum(target - value) * maxDelta;
    }

    private static double normalizeAngle(double a) {
        double twoPi = Math.PI * 2;
        a %= twoPi;
        return a < 0 ? a + twoPi : a;
    }

    public void applyBoost(double seconds) {
        boostTimer = Math.max(boostTimer, seconds);
    }

    public void loseControl(double seconds) {
        controlLossTimer = Math.max(controlLossTimer, seconds);
    }

    protected void reduceSpeedByFraction(double fraction) {
        double f = Math.max(0, Math.min(1, fraction));
        speed *= (1 - f);
    }

    public void onWallHit() {
        speed *= WALL_SPEED_KEEP;
    }

    public boolean clampPosition(double minX, double minY, double maxX, double maxY) {
        double nx = Math.max(minX, Math.min(maxX, x));
        double ny = Math.max(minY, Math.min(maxY, y));
        boolean hit = nx != x || ny != y;
        x = nx;
        y = ny;
        return hit;
    }

    public boolean pushOutOf(Rect box) {
        double half = (length + width) / 4.0;
        double minX = box.getX() - half;
        double maxX = box.getMaxX() + half;
        double minY = box.getY() - half;
        double maxY = box.getMaxY() + half;

        if (x > minX && x < maxX && y > minY && y < maxY) {
            double leftPen = x - minX;
            double rightPen = maxX - x;
            double topPen = y - minY;
            double bottomPen = maxY - y;

            double minPen = Math.min(Math.min(leftPen, rightPen), Math.min(topPen, bottomPen));
            if (minPen == leftPen) {
                x = minX;
            } else if (minPen == rightPen) {
                x = maxX;
            } else if (minPen == topPen) {
                y = minY;
            } else {
                y = maxY;
            }
            return true;
        }
        return false;
    }

    public void passCheckpoint() {
        checkpointIndex++;
    }

    public void completeLap() {
        lapsCompleted++;
        checkpointIndex = 0;
    }

    public void resetTo(double startX, double startY, double startHeading) {
        x = startX;
        y = startY;
        heading = normalizeAngle(startHeading);
        speed = 0;
        lapsCompleted = 0;
        checkpointIndex = 0;
        boostTimer = 0;
        controlLossTimer = 0;
    }

    public String getName() { return name; }
    public double getMaxSpeed() { return maxSpeed; }
    public double getAcceleration() { return acceleration; }
    public double getHandling() { return handling; }
    public double getLength() { return length; }
    public double getWidth() { return width; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getHeading() { return heading; }
    public double getSpeed() { return speed; }
    public int getLapsCompleted() { return lapsCompleted; }
    public int getCheckpointIndex() { return checkpointIndex; }
    public boolean isBoosted() { return boostTimer > 0; }
    public boolean isOutOfControl() { return controlLossTimer > 0; }

    public Rect getBounds() {
        double size = (length + width) / 2;
        return Rect.centered(x, y, size, size);
    }
}