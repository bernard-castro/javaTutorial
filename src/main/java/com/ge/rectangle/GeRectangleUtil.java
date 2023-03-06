package com.ge.rectangle;

public class GeRectangleUtil {

    public boolean isOverlapping(Rectangle a, Rectangle b) {
        if (((a.x >= b.x) && (a.x <= (b.x + b.width)))
                || ((b.x >= a.x) && (b.x <= (a.x + a.width)))) {
            if (((a.y >= b.y) && (a.y <= (b.y + b.height)))
                    || ((b.y >= a.y) && (b.y <= (a.y + a.height)))) {
                return true;
            }
        }
        return false;
    }

    public int areaOfOverlap() {
//        double areaOfIntersection = 
//                Math.max(0, Math.max(rect1x2, rect2x2) - Math.min(rect1x1, rect2x1)) 
//               * Math.max(0, Math.max(rect1y2, rect2y2) - Math.min(rect1y1, rect2y1));
        /*
        The two code fragments do different things and work with different ways of representing a rectangle.

        The first one defines rectangle in terms of lower left right corner (x,y), width, and height.
        The second gives the coordinates of lower left corner (x1,y1) and upper right corner (x2,y2).
        The mathematically natural formula for the area of intersection is

        A=max(0,min(x2,x'2)-max(x1,x'1))�max(0,min(y2,y'2)-max(y1,y'1))
        where I used primes to denote the coordinates of the second rectangle. Your Approach 2 attempts to implement this formula, but max and min are mistakenly interchanged. Should have been

        double areaOfIntersection = 
         Math.max(0, Math.min(rect1x2, rect2x2) - Math.max(rect1x1, rect2x1)) 
        * Math.max(0, Math.min(rect1y2, rect2y2) - Math.max(rect1y1, rect2y1)); 
        The first code does not actually compute the area, it returns the rectangle of intersection itself as a Java object. If you just need the area, use the second code.    }
        */
//        Math.max(a, b);
        return 0;
    }

    public static int areaOfOverlap(GeRectangle a, GeRectangle b) {
        int areaOfIntersection = (Math.min(a.NE.x, b.NE.x) - Math.max(a.SW.x, b.SW.x))
                * (Math.min(a.NE.y, b.NE.y) - Math.max(a.SW.y, b.SW.y));
        return areaOfIntersection;
    }

    public static void main(String[] args) {
        Coordinates aSW = new Coordinates(1,2);
        Coordinates aNE = new Coordinates(4,6);
        Coordinates bSW = new Coordinates(3,1);
        Coordinates bNE = new Coordinates(6,4);
        int area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(1,1);
        aNE = new Coordinates(4,4);
        bSW = new Coordinates(3,3);
        bNE = new Coordinates(7,7);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(1,3);
        aNE = new Coordinates(4,7);
        bSW = new Coordinates(2,1);
        bNE = new Coordinates(6,5);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(1,1);
        aNE = new Coordinates(5,7);
        bSW = new Coordinates(3,2);
        bNE = new Coordinates(7,5);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(1,1);
        aNE = new Coordinates(7,6);
        bSW = new Coordinates(2,4);
        bNE = new Coordinates(6,7);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(1,1);
        aNE = new Coordinates(7,7);
        bSW = new Coordinates(2,2);
        bNE = new Coordinates(4,5);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(2,2);
        aNE = new Coordinates(5,6);
        bSW = new Coordinates(2,2);
        bNE = new Coordinates(5,6);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(1,4);
        aNE = new Coordinates(4,7);
        bSW = new Coordinates(5,2);
        bNE = new Coordinates(8,4);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(-6,-6);
        aNE = new Coordinates(-3,-2);
        bSW = new Coordinates(-6,-6);
        bNE = new Coordinates(-3,-2);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(-8,-8);
        aNE = new Coordinates(-2,-2);
        bSW = new Coordinates(-7,-7);
        bNE = new Coordinates(-5,-4);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(-8,-7);
        aNE = new Coordinates(-4,-1);
        bSW = new Coordinates(-6,-6);
        bNE = new Coordinates(-2,-3);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);

        aSW = new Coordinates(-8,-5);
        aNE = new Coordinates(-5,-2);
        bSW = new Coordinates(-4,-7);
        bNE = new Coordinates(-1,-5);
        area = GeRectangleUtil.areaOfOverlap(new GeRectangle(aSW, aNE), new GeRectangle(bSW, bNE));
        System.out.println(area);
    }


}