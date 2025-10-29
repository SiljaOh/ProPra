package de.lmu.bio.ifi.gui;

import de.lmu.bio.ifi.AI;
import de.lmu.bio.ifi.GameStatus;
import de.lmu.bio.ifi.TicTacToe;
import javafx.application.Application;

import javafx.event.EventHandler;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.scene.control.*;





public class MyWindow extends Application  {

    private TicTacToe ticTacToe;
    private AI ai;
    private Button[][] buttons;
    private Label statusLabel;

    @Override
    public void start(Stage window) throws Exception {

          ticTacToe=new TicTacToe(3);
          ai=new AI();

        GridPane grid = new GridPane();
        grid.setStyle("-fx-background-color: pink; -fx-border-color: black; -fx-border-width: 3;");

        buttons = new Button[3][3];
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                Button button = new Button("");
                button.setPrefSize(200, 200);
                final int fx = x;
                final int fy = y;
                button.setOnAction(e -> handlePlayerMove(fx, fy));
                buttons[y][x] = button;
                grid.add(button, x, y);
                button.setStyle("-fx-background-color: pink; -fx-border-color: red; -fx-border-width: 1px;");

            }
        }
        statusLabel = new Label("DEIN ZUG");
        statusLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: blue; -fx-font-weight: bold;");
        statusLabel.setMaxWidth(Double.MAX_VALUE);
        statusLabel.setAlignment(javafx.geometry.Pos.CENTER);
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(statusLabel,grid);

        window.setScene(new Scene(vbox,600,650));
        window.setTitle("TicTacToe Game");
        window.show();
    }

    private void handlePlayerMove(int x, int y) {
        statusLabel.setText("AI zieht...");

        if (!ticTacToe.makeMove(true, x, y)) return; // dein Zug
        buttons[y][x].setText("X");

        GameStatus status = ticTacToe.gameStatus();
        if (checkGameOver(status)) return;

        // Jetzt ist die KI dran
        int[] move = ai.makeMove(ticTacToe);
        if (move != null) {
            ticTacToe.makeMove(false, move[0], move[1]);
            buttons[move[1]][move[0]].setText("O");
        }

        status = ticTacToe.gameStatus();
        statusLabel.setText("DEIN ZUG");
        checkGameOver(status);
    }

    private boolean checkGameOver(GameStatus status) {
        if (status == GameStatus.PLAYER_1_WON) {
            statusLabel.setText("Du hast gewonnen:)");

            disableAll();
            return true;
        } else if (status == GameStatus.PLAYER_2_WON) {
            statusLabel.setText("Die AI hat gewonnen");

            disableAll();
            return true;
        } else if (status == GameStatus.DRAW) {
            statusLabel.setText("Unentschieden");

            disableAll();
            return true;
        }
        return false;
    }

    private void disableAll() {
        for (Button[] row : buttons) {
            for (Button b : row) {
                b.setDisable(true);
            }
        }
    }

//    @Override
//    public void handle(MouseEvent event) {
//        if (event.getEventType() == MouseEvent.MOUSE_CLICKED) {
//            //System.out.println(event.getSource()+" "+event.getX()+" "+event.getY());
//            if (event.getSource() instanceof CustomPaintLabel) {
//                ((CustomPaintLabel)event.getSource()).paint(event.getX(), event.getY());
//            }else {
//               // System.out.println(event.getEventType());
//            }
//
//        }
//    }
//
//    public class CustomPaintLabel extends Label {
//       Circle circle;
//       public CustomPaintLabel(String text) {
//           super(text);
//       }
//       public void paint(double x, double y) {
//           if (circle == null) {
//               circle = new Circle(x, y,10);
//               this.getChildren().add(circle);
//           }else {
//           circle.setCenterX(x);
//           circle.setCenterY(y);}
//       }
//    }

    public static void main(String[]args){
        launch(args);
    }
}

