package com.example.restaurantmanagementsystem.view;

import com.example.restaurantmanagementsystem.util.GetAssets;
import com.example.restaurantmanagementsystem.util.SceneSize;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Objects;

import static com.example.restaurantmanagementsystem.view.component.CardComponent.Card;

public class MenuScene {
    Stage stage;
    String AddOrderIcon = GetAssets.getAsset("cartAdd.png");
    String cancelOrderIcon = GetAssets.getAsset("cancelReserve.png");
    String backIcon = GetAssets.getAsset("back.png");

    StackPane backCard = Card(backIcon,"Back");
    StackPane AddOrderCard = Card(AddOrderIcon, "Add Order");
    StackPane cancelOrderCard = Card(cancelOrderIcon, "Cancel Order");

    HBox cards = new HBox(20, AddOrderCard, cancelOrderCard, backCard);

    public MenuScene(Stage stage) {
        this.stage = stage;
        inItControl();
        inItAction();
    }

    void inItControl(){
        cards.setAlignment(Pos.CENTER);
        cards.setPadding(new Insets(30));
    }

    void inItAction(){
        AddOrderCard.setOnMouseClicked((e)->{stage.setScene((new MakeOrderScene(stage)).getScene());});
        cancelOrderCard.setOnMouseClicked((e)->{stage.setScene((new CancelOrderScene(stage)).getScene());});
        backCard.setOnMouseClicked(e->{stage.setScene(new MainScene(stage).getScene());});
    }

    Scene getScene(){
        Scene scene=new Scene (cards, SceneSize.width,SceneSize.height);
        scene.getStylesheets().add(Objects.requireNonNull(App.class.getResource("/com/example/restaurantmanagementsystem/Style.css")).toExternalForm());
        return scene;
    }
}