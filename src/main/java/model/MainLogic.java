package model;

public class MainLogic {

    public void onStart() {
        Drawing drawing = new RobotHeadDrawing();
        DrawingEngine drawingEngine = new DrawingEngine(drawing.resolution);
        drawingEngine.draw(drawing.getRectangles());
    }

}
