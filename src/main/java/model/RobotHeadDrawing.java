package model;

import java.util.Arrays;
import java.util.List;

class RobotHeadDrawing extends Drawing {

    public RobotHeadDrawing() {
        super(new Resolution(17, 14));
    }

    @Override
    public List<Rectangle> getRectangles() {
        Rectangle head = new Rectangle(2, 1, 13, 12);
        Rectangle leftEye = new Square(4, 3, 3);
        Rectangle rightEye = new Square(10, 3, 3);
        Rectangle nose = new Rectangle(8, 3, 1, 4);
        Rectangle mouth = new Rectangle(5, 8, 7, 3);
        return Arrays.asList(head, leftEye, rightEye, nose, mouth);
    }

}
