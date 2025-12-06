package util;

public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT;

    /**
     * 判断 this 和 other 是否是完全相反的方向
     */
    public boolean isOpposite(Direction other) {
        if (other == null) return false;
        switch (this) {
            case UP:    return other == DOWN;
            case DOWN:  return other == UP;
            case LEFT:  return other == RIGHT;
            case RIGHT: return other == LEFT;
            default:    return false;
        }
    }
}
