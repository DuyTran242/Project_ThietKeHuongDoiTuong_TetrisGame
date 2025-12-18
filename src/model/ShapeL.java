package model;

import java.awt.*;

public class ShapeL extends AShape {
    public ShapeL(Color color) {
        super.color = color;
        this.element = new int[][]{{1, 1, 1}, {1, 0, 0}};
    }

    @Override
    public void rotate() {
        int[][] currentElement = this.element;
        int rows = currentElement.length;
        int cols = currentElement[0].length;

        int[][] rotatedElement = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedElement[j][rows - 1 - i] = currentElement[i][j];
            }
        }
        this.element = rotatedElement;
    }
}
