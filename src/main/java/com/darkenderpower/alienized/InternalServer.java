package com.darkenderpower.alienized;

import com.darkenderpower.alienized.content.ui.alien_overlay.server.ServerWidgetManager;

public class InternalServer {

    public static ServerWidgetManager overlayServer;

    public static void init() {
        overlayServer = new ServerWidgetManager();
    }

}
