package com.example.restaurantmanagementsystem.view;

import com.example.restaurantmanagementsystem.util.GetAssets;
import com.example.restaurantmanagementsystem.util.SceneSize;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Objects;

import static com.example.restaurantmanagementsystem.view.component.CardComponent.Card;

public class ReservationScene {
    Stage stage;
    String reservationIcon = GetAssets.getAsset("reservationScene.png");
    String cancelReserveIcon = GetAssets.getAsset("cancelReserve.png");
    String backIcon = GetAssets.getAsset("back.png");

    StackPane reserveCard = Card(reservationIcon, "Reservation");
    StackPane cancelReserveCard = Card(cancelReserveIcon, "Cancel Reservation");
    StackPane backCard = Card(backIcon, "Back");

    HBox cardRow = new HBox(20, reserveCard, cancelReserveCard, backCard);
    StackPane root = new StackPane(cardRow);

    public ReservationScene(Stage stage) {
        this.stage = stage;
        initControls();
        initActions();
    }

    public void initControls() {
        cardRow.setAlignment(Pos.CENTER);
    }

    public void initActions() {
        reserveCard.setOnMouseClicked((e) ->{
            stage.setScene((new MakeReservationScene(stage)).getScene());
        });
        cancelReserveCard.setOnMouseClicked((e) ->{
            stage.setScene((new CancelReservationScene(stage)).getScene());
        });
        backCard.setOnMouseClicked(e->{
            stage.setScene(new MainScene(stage).getScene());
        });
    }

    public Scene getScene() {
        Scene scene=new Scene(root, SceneSize.width,SceneSize.height);
        scene.getStylesheets().add(Objects.requireNonNull(App.class.getResource("/com/example/restaurantmanagementsystem/Style.css")).toExternalForm());
        return scene;
    }
}
