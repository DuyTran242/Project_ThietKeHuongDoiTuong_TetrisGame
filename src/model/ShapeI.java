package model;

import java.awt.*;

public class ShapeI extends AShape {
    public ShapeI(Color color) {
        super.color = color;
        this.element = new int[][]{{1, 1, 1, 1}};
    }

    @Override
    public void rotate() {
        if (this.element.length == 1) { 
            this.element = new int[][]{{1}, {1}, {1}, {1}};
        } else {
            this.element = new int[][]{{1, 1, 1, 1}};
        }
    }
}
