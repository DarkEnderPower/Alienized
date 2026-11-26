package com.darkenderpower.alienized;

import com.darkenderpower.alienized.content.ui.alien_overlay.AlienOverlay;
import com.darkenderpower.alienized.widgetsTest.ServerWidgetHandler;

public class Internal {

    //Client
    public static AlienOverlay alienOverlay = new AlienOverlay();

    //Common
    public static ServerWidgetHandler overlayServer;

    public static void initCommon() {
        overlayServer = new ServerWidgetHandler();
    }
}
