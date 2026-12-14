package me.eigenraven.lwjgl3ify.redirects;

import net.minecraftforge.fml.relauncher.FMLLaunchHandler;

import me.eigenraven.lwjgl3ify.Lwjgl3ify;
import me.eigenraven.lwjgl3ify.client.ClientProxy;

public final class ProgressBar {

    @SuppressWarnings("unused") // called via ASM
    public static void onProgressUpdate() {
        if (FMLLaunchHandler.side()
            .isClient() && Lwjgl3ify.PROXY != null) {
            ClientProxy.onProgressUpdate();
        }
    }
}
