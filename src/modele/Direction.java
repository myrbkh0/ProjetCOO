package modele;

import java.util.List;

public enum Direction {
    N(-1,0),
    NE(-1,1),
    E(0,1),
    SE(1,1),
    S(1,0),
    SO(1,-1),
    O(0,-1),
    NO(-1,-1);

    private final int dX, dY;

    Direction(int dX, int dY){
        this.dX = dX;
        this.dY = dY;
    }

    public int getdX() {
        return dX;
    }

    public int getdY() {
        return dY;
    }
}
