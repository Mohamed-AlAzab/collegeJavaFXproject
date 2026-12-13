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

public class MainScene {
    Stage stage;
    String adminIcon = GetAssets.getAsset("admin.png");
    String reservationIcon = GetAssets.getAsset("reservationScene.png");
    String menuIcon = GetAssets.getAsset("menu.png");

    StackPane reservationCard = Card(reservationIcon, "Reservation");
    StackPane menuIconCard = Card(menuIcon, "Menu");
    StackPane tempAdminCard = Card(adminIcon, "Admin");

    HBox cardRow = new HBox(20, reservationCard, menuIconCard, tempAdminCard);
    StackPane root = new StackPane(cardRow);

    public MainScene(Stage stage) {
        this.stage = stage;
        initControls();
        initActions();
    }

    public void initControls() { cardRow.setAlignment(Pos.CENTER); }

    public void initActions() {
        reservationCard.setOnMouseClicked((e) ->{ stage.setScene((new ReservationScene(stage)).getScene());});
        menuIconCard.setOnMouseClicked((e) ->{ stage.setScene((new MenuScene(stage)).getScene()); });
        tempAdminCard.setOnMouseClicked((e) ->{ stage.setScene((new SignInScene(stage)).getScene()); });
    }

    public Scene getScene() {
        Scene scene=new Scene(root, SceneSize.width,SceneSize.height);
        scene.getStylesheets().add(Objects.requireNonNull(App.class.getResource("/com/example/restaurantmanagementsystem/Style.css")).toExternalForm());
        return scene;
    }
}