package com.example.blackholeremote;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client-only entry point. The project is intentionally set up for Minecraft 26.3.
 * The visual renderer and targeting input are the next implementation stage; this
 * initial source package does not claim to be a finished playable mod yet.
 */
public final class BlackHoleRemoteClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[Black Hole Remote] Client prototype loaded. Singleplayer visual effects only.");
    }
}
