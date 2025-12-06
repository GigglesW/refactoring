package model;

import model.ai.ControlStrategy;
import model.map.TronMap;
import util.Direction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player { // 既然有Human/AI子类，这里可以是 abstract 或普通类

    protected final String id;
    protected Position position;
    protected Direction direction;
    protected final List<Position> trail = new ArrayList<>();
    protected boolean alive = true;
    protected int score = 0;

    // === 新增：加速相关的属性 (Legacy Logic) ===
    protected int boostLeft = 3;           // 剩余加速次数
    protected boolean boosting = false;    // 是否正在加速
    protected double boostTimeRemaining = 0; // 加速剩余时间 (秒)

    // 速度设置
    protected int baseSpeed;
    protected int boostSpeed;  // 加速后的速度
    protected int currentSpeed;

    protected ControlStrategy controlStrategy;

    public Player(String id, Position startPosition, Direction startDirection, int stepSize) {
        this.id = id;
        this.position = startPosition;
        this.direction = startDirection;
        this.trail.add(startPosition);

        // 初始化速度
        this.baseSpeed = stepSize;

        this.boostSpeed = (int)(stepSize * 2.5);
        this.currentSpeed = baseSpeed;
    }

    // === 新增：加速控制方法 ===

    public void startBoost() {
        // Legacy: if (boostLeft > 0)
        if (boostLeft > 0 && !boosting) {
            boosting = true;
            boostLeft--;
            // Legacy使用 Timer(300ms)。
            boostTimeRemaining = 0.3;
            currentSpeed = boostSpeed;
            // System.out.println(id + " BOOST ACTIVATED!");
        }
    }

    public void updateBoostState(double deltaSeconds) {
        if (boosting) {
            boostTimeRemaining -= deltaSeconds;
            if (boostTimeRemaining <= 0) {
                boosting = false;
                currentSpeed = baseSpeed;
                // System.out.println(id + " BOOST ENDED.");
            }
        }
    }

    public int getBoostsLeft() {
        return boostLeft;
    }

    public boolean isBoosting() {
        return boosting;
    }

    // === 原有方法保持不变，但在 move 中使用 currentSpeed ===

    public String getId() { return id; }
    public Position getPosition() { return position; }
    public Direction getDirection() { return direction; }
    public List<Position> getTrail() { return Collections.unmodifiableList(trail); }
    public boolean isAlive() { return alive; }
    public int getScore() { return score; }

    public void setControlStrategy(ControlStrategy strategy) {
        this.controlStrategy = strategy;
    }

    public void updateDirection(TronMap map) {
        if (!alive || controlStrategy == null) return;
        Direction next = controlStrategy.nextDirection(this, map);
        if (next != null) {
            this.direction = next;
        }
    }

    // 修改：让 move 支持 variable speed
    public void move() {
        if (!alive) return;

        // 在这里计算具体的下一步位置
        // 注意：如果你之前的 move 逻辑是在子类实现的，
        // 请确保子类使用 this.currentSpeed 而不是固定的 stepSize
        Position nextPos = computeNextPosition(currentSpeed);

        this.position = nextPos;
        this.trail.add(nextPos);
    }

    // 计算下一个位置的通用方法
    protected Position computeNextPosition(int speed) {
        int newX = position.getX();
        int newY = position.getY();
        switch (direction) {
            case UP:    newY -= speed; break;
            case DOWN:  newY += speed; break;
            case LEFT:  newX -= speed; break;
            case RIGHT: newX += speed; break;
        }
        return new Position(newX, newY);
    }

    public void die() { this.alive = false; }
    public void addScore(int delta) { this.score += delta; }
}