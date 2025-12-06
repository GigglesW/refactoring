package model;

import util.Direction;

public class HumanPlayer extends Player {

    public HumanPlayer(String id, Position startPosition, Direction startDirection, int stepSize) {
        // 修复：这里必须传 4 个参数给父类，包括 stepSize
        super(id, startPosition, startDirection, stepSize);
    }

    // 注意：如果有 @Override protected Position computeNextPosition() ...
    // 请直接删除它！因为父类 Player.java 已经写好了支持加速的移动逻辑。
    // 如果你保留它，必须去掉 @Override，或者确保参数和父类完全一致。
    // 建议直接删除，使用父类的逻辑。
}