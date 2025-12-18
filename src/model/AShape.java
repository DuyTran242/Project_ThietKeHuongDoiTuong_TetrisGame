package model;
import java.awt.Color;
import java.util.Arrays;

public abstract class AShape {
    protected  int[][] element;
    protected Color color; 
    protected int x;
    protected int y;
    protected int size;
    public AShape() {
        this.x = 4;
        this.y = 0;
        this.size = 30;
    }
    public boolean checkCollideBelow(int boardHeight) {
        return this.y + 1 + this.element.length > boardHeight;
    }
 
    public void moveDown() {
        this.y++;
    }
    public boolean canMoveHorizontal(int positionX, int boardWidth, Color[][] board) {
        int newX = this.x + positionX;
        
        if (newX < 0 || newX + this.element[0].length > boardWidth) {
            return false;
        }
  
        for (int i = 0; i < this.element.length; i++) {
            for (int j = 0; j < this.element[i].length; j++) {
                if (this.element[i][j] == 1 && board[this.y + i][newX + j] != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public void moveHorizontal(int positionX, int boardWidth, Color[][] board) {
        if (canMoveHorizontal(positionX, boardWidth, board)) {
            this.x += positionX;
        }
    }
    
    public boolean checkVerticalForMovement(Color[][] board) {
        for (int i = 0; i < this.element.length; i++) {
            for (int j = 0; j < this.element[i].length; j++) {
                if (this.element[i][j] == 1) {
                    int checkY = this.y + 1 + i;
                    int checkX = this.x + j;
                    if (checkY >= board.length || 
                        (checkX >= 0 && checkX < board[0].length && 
                         board[checkY][checkX] != null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void moveHorizontal(int positionX, int boardWidth) {
        if (!(this.x + this.element[0].length + positionX > boardWidth)
                && !(this.x + positionX < 0)){
            this.x += positionX;
        }
    }

    public int[][] getElement() {
        return element;
    }

    public void setElements(int[][] elements) {
        this.element = elements;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public abstract void rotate();

    @Override
    public String toString() {
        return "Shape{" +
                "elements=" + Arrays.toString(element) +
                ", color=" + color +
                ", x=" + x +
                ", y=" + y +
                ", size=" + size +
                '}';
    }
}
