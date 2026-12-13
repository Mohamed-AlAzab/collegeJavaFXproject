package com.example.restaurantmanagementsystem.util;

public class GetAssets {
    public static String getAsset(String filename) {
        var resource = GetAssets.class.getResource("/assets/" + filename);

        if (resource == null) {
            throw new IllegalArgumentException(
                    "Asset not found: " + filename
            );
        }

        return resource.toExternalForm();
    }
}
