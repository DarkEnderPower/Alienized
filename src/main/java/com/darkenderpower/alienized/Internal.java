package com.darkenderpower.alienized;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.AlienOverlay;
import com.darkenderpower.alienized.content.ui.alien_overlay.server.ServerWidgetManager;

public class Internal {

    //Client
    public static AlienOverlay overlayClient = new AlienOverlay();

    //Common
    public static ServerWidgetManager overlayServer;

    public static void initCommon() {
        overlayServer = new ServerWidgetManager();
    }

}
