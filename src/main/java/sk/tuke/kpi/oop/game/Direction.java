package sk.tuke.kpi.oop.game;

public enum Direction {
    NORTH(0, 1, 0),
    SOUTH(0, -1, 180),
    WEST(-1, 0, 90),
    EAST(1, 0, 270) ,


    NORTHEAST(1,1, 315),
    NORTHWEST(-1,1 , 45),
    SOUTHEAST(1,-1, 225),
    SOUTHWEST(-1,-1, 135 ),
    NONE(0,0, 0);

    private final int dx;
    private final int dy;
    private final int angle;
    Direction(int dx, int dy, int angle) {
        this.dx = dx;
        this.dy = dy;
        this.angle = angle;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public float getAngle() {
        return angle;
    }

    public Direction combine(Direction other) {
        int combinedDx = clamp(getDx() + other.getDx());
        int combinedDy = clamp(getDy()+ other.getDy());
        return getDirectionForDelta(combinedDx, combinedDy);

    }

    private int clamp(int value) {
        if(value > 0) {
            return 1;
        } else if (value < 0) {
            return -1;
        }
        else return 0;
    }
    private static Direction getDirectionForDelta(int dx, int dy) {
        for(Direction dir: Direction.values()) {
            if(dir.getDx() == dx && dir.getDy() == dy) {
                return dir;
            }
        }
        return NONE;
    }
   public static Direction fromAngle(float angle) {
       for(Direction dir : Direction.values()) {
           if(dir.getAngle() == angle) {
               return dir;
           }
       }
       return Direction.NONE;
   }


}
