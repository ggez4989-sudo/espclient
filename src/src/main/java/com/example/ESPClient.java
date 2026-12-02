package com.example;

import net.fabricmc.api.ClientModInitializer;

public class ESPClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[ESPClient] Loaded!");
    }
}
