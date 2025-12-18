package controller;

import model.Board;
import model.StateGame;
import model.builder.game.GameBuilder;
import view.BoardComponent;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameController implements IController {
    private final Board model;
    private final BoardComponent component;
    private final Timer timer;
    private Timer leftMoveTimer;
    private Timer rightMoveTimer;

    public GameController(Board board) {
        this.model = board;
        this.component = new BoardComponent(board);
        this.actionMouse();
        this.actionKey();
        this.timer = new Timer(1000 / 60, e -> {
            this.model.state();
            this.component.repaint();
        });

        leftMoveTimer = new Timer(149, e -> {
            if (model.getStateGame() == StateGame.PLAY) {
                if (model.getCurrentShape().canMoveHorizontal(-1, model.getWidth(), model.getShapesFreeze())) {
                    model.getCurrentShape().moveHorizontal(-1, model.getWidth(), model.getShapesFreeze());
                    component.repaint();
                } else {
                    leftMoveTimer.stop();
                }
            }
        });
        
        rightMoveTimer = new Timer(149, e -> {
            if (model.getStateGame() == StateGame.PLAY) {
                if (model.getCurrentShape().canMoveHorizontal(1, model.getWidth(), model.getShapesFreeze())) {
                    model.getCurrentShape().moveHorizontal(1, model.getWidth(), model.getShapesFreeze());
                    component.repaint();
                } else {
                    rightMoveTimer.stop();
                }
            }
        });

        new GameBuilder()
                .title("Tetris")
                .width(445)
                .height(640)
                .model(board)
                .controller(this)
                .component(this.component)
                .build();
    }

    @Override
    public void start() {
        this.timer.start();
    }

    @Override
    public void stop() {
        this.timer.stop();
    }

    @Override
    public void refresh() {
        this.model.refresh();
    }

    @Override
    public void actionKey() {
        this.component.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            
            @Override
            public void keyReleased(KeyEvent e) {
                if (model.getStateGame() == StateGame.PLAY) { 
                    int positionX = 0;
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_DOWN -> model.setDelayTime(600);
                        case KeyEvent.VK_RIGHT -> {
                            rightMoveTimer.stop();
                            positionX = 1;
                        }
                        case KeyEvent.VK_LEFT -> {
                            leftMoveTimer.stop();
                            positionX = -1;
                        }
                        case KeyEvent.VK_UP -> model.getCurrentShape().rotate();
                    }
                    if (e.getKeyCode() != KeyEvent.VK_LEFT && e.getKeyCode() != KeyEvent.VK_RIGHT) {
                        model.getCurrentShape().moveHorizontal(positionX, model.getWidth(), model.getShapesFreeze());
                    }
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (model.getStateGame() == StateGame.PLAY) { 
                    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                        model.setDelayTime(50);
                    } 
                    else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                        while (!model.getCurrentShape().checkCollideBelow(model.getHeight()) && 
                               !model.getCurrentShape().checkVerticalForMovement(model.getShapesFreeze())) {
                            model.getCurrentShape().moveDown();
                        }
                        component.repaint();
                    }
                    else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        if (!leftMoveTimer.isRunning()) {
                            model.getCurrentShape().moveHorizontal(-1, model.getWidth(), model.getShapesFreeze());
                            leftMoveTimer.start();
                        }
                    } 
                    else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        if (!rightMoveTimer.isRunning()) {
                            model.getCurrentShape().moveHorizontal(1, model.getWidth(), model.getShapesFreeze());
                            rightMoveTimer.start();
                        }
                    }
                }
            }
        });
    }

    @Override
    public void actionMouse() {
        this.component.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if (component.getStopBounds().contains(e.getX(), e.getY())) {
                    if (model.getStateGame() == StateGame.PLAY) {
                        model.setStateGame(StateGame.PAUSE);
                    } else if (model.getStateGame() == StateGame.PAUSE) {
                        model.setStateGame(StateGame.PLAY);
                    }
                }
                if (component.getRefreshBounds().contains(e.getX(), e.getY()))
                    refresh();
            }
        });
    }
}
