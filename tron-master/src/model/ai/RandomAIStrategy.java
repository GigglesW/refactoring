package model.ai;

import model.Player;
import model.Position;
import model.map.TronMap;
import util.Direction;

import java.util.List;
import java.util.Random;

/**
 * 这是一个基于旧版 PlayerAI 逻辑移植的策略。
 * 保留了原有的 time 计数器、随机加速概率以及基于距离(6像素)的避障逻辑。
 */
public class RandomAIStrategy implements ControlStrategy {

    // === Legacy Code 特征变量 ===
    // the number of steps before a random turn (原版逻辑)
    private int time = 40;

    // 随机数生成器
    private final Random rand = new Random();


    private static final int PROXIMITY_THRESHOLD = 6;

    @Override
    public Direction nextDirection(Player me, TronMap map) {
        // 1. Boost Logic (原版：1% 概率加速)
        // boosts randomly
        int r = rand.nextInt(100);
        if (r == 1) {
            me.startBoost();
        }

        // 2. React Proximity 如果有危险，强制改变方向
        Direction avoidDirection = reactProximity(me, map);

        // 如果避障逻辑返回了一个新的方向（说明有危险），直接执行
        if (avoidDirection != null && avoidDirection != me.getDirection()) {
            time = 40; // 重置计时器 (Legacy behavior)
            return avoidDirection;
        }

        // 3. Random Movement
        // moves randomly if all others do not cause the Player to change direction
        if (time <= 0) {
            Direction randomDir = tryRandomTurn(me, map);
            if (randomDir != null) {
                time = 40; // 重置计时器
                return randomDir;
            }
        }

        // 计数器递减
        time--;

        return me.getDirection();
    }

    /**
     * 检测前方是否有墙壁或轨迹线。
     */
    private Direction reactProximity(Player me, TronMap map) {
        Position head = me.getPosition();
        Direction currentDir = me.getDirection();

        // 检查前方是否危险 (模拟旧代码中检查 lines 和 bounds 的逻辑)
        boolean dangerAhead = isDanger(head, currentDir, map);

        if (dangerAhead) {
            // 如果前方有危险，检查左右两边哪里是安全的
            // 旧代码逻辑：check adjacent lines -> reacts appropriately

            Direction leftDir = getRelativeLeft(currentDir);
            Direction rightDir = getRelativeRight(currentDir);

            boolean leftSafe = !isDanger(head, leftDir, map);
            boolean rightSafe = !isDanger(head, rightDir, map);

            if (leftSafe && rightSafe) {
                // 两边都安全，随机选一边
                return rand.nextBoolean() ? leftDir : rightDir;
            } else if (leftSafe) {
                return leftDir;
            } else if (rightSafe) {
                return rightDir;
            }
            // 如果死胡同，也没办法，只能保持原样撞上去
        }

        // 如果前方没危险，返回当前方向（表示不需要改变）
        return currentDir;
    }

    /**
     * 对应旧代码中的 time == 0 时的逻辑
     */
    private Direction tryRandomTurn(Player me, TronMap map) {
        int rando = rand.nextInt(4);
        Direction newDir = null;

        // 尝试把 int 映射为 Direction
        if (rando == 0) newDir = Direction.LEFT;
        else if (rando == 1) newDir = Direction.RIGHT;
        else if (rando == 2) newDir = Direction.UP;
        else if (rando == 3) newDir = Direction.DOWN;

        // 必须由子类验证：不能掉头，且转向后不能立刻撞墙
        if (newDir != null && isValidTurn(me, newDir, map)) {
            return newDir;
        }
        return null; // 没随机出合法的方向
    }

    // === 辅助检测方法 (模拟旧代码的碰撞检测) ===

    private boolean isDanger(Position pos, Direction dir, TronMap map) {
        // 向前探测 PROXIMITY_THRESHOLD (6像素)
        // 因为我们现在的坐标是像素坐标，所以直接加减即可
        int lookAhead = PROXIMITY_THRESHOLD;

        int checkX = pos.getX();
        int checkY = pos.getY();

        switch (dir) {
            case UP:    checkY -= lookAhead; break;
            case DOWN:  checkY += lookAhead; break;
            case LEFT:  checkX -= lookAhead; break;
            case RIGHT: checkX += lookAhead; break;
        }

        // 1. 检查是否撞墙 (Legacy: checks if close to edge)
        if (checkX < 0 || checkX >= map.getWidth()) return true;
        if (checkY < 0 || checkY >= map.getHeight()) return true;

        // 2. 检查是否撞线 (Legacy: loops through lines)
        // 我们遍历所有玩家的 trail
        for (Player p : map.getPlayers()) {
            List<Position> trail = p.getTrail();
            // 简单优化：只检查最近生成的轨迹太耗时，我们检查指定点附近有没有轨迹点
            // 这里做一个简化碰撞盒检测
            for (Position trailPos : trail) {
                if (Math.abs(trailPos.getX() - checkX) < 4 && Math.abs(trailPos.getY() - checkY) < 4) {
                    // 排除掉自己头部的几个点（防止误判撞自己）
                    if (p == map.getPlayers().stream().filter(pl -> pl.getPosition().equals(pos)).findFirst().orElse(null)) {
                        if (Math.abs(trailPos.getX() - pos.getX()) < 6 && Math.abs(trailPos.getY() - pos.getY()) < 6) {
                            continue;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isValidTurn(Player me, Direction newDir, TronMap map) {
        // 1. 不能掉头
        if (isOpposite(me.getDirection(), newDir)) return false;
        // 2. 转向后前方不能马上就是障碍
        if (isDanger(me.getPosition(), newDir, map)) return false;
        return true;
    }

    private Direction getRelativeLeft(Direction dir) {
        switch (dir) {
            case UP: return Direction.LEFT;
            case DOWN: return Direction.RIGHT;
            case LEFT: return Direction.DOWN;
            case RIGHT: return Direction.UP;
            default: return dir;
        }
    }

    private Direction getRelativeRight(Direction dir) {
        switch (dir) {
            case UP: return Direction.RIGHT;
            case DOWN: return Direction.LEFT;
            case LEFT: return Direction.UP;
            case RIGHT: return Direction.DOWN;
            default: return dir;
        }
    }

    private boolean isOpposite(Direction d1, Direction d2) {
        if (d1 == Direction.UP && d2 == Direction.DOWN) return true;
        if (d1 == Direction.DOWN && d2 == Direction.UP) return true;
        if (d1 == Direction.LEFT && d2 == Direction.RIGHT) return true;
        if (d1 == Direction.RIGHT && d2 == Direction.LEFT) return true;
        return false;
    }
}