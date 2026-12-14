package me.eigenraven.lwjgl3ify.core;

import net.minecraftforge.fml.relauncher.FMLLaunchHandler;

import org.lwjglx.Sys;

public class LateInit {

    private static boolean initialized = false;

    public static void lateConstruct() {
        if (initialized) {
            return;
        }
        initialized = true;
        if (FMLLaunchHandler.side()
            .isClient()) {
            Sys.initialize();
        }
    }
}
