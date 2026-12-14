package me.eigenraven.lwjgl3ify;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;

import zone.rong.mixinbooter.ILateMixinLoader;

public class CommonProxy implements ILateMixinLoader {

    public void registerEventHandler() {}

    @SuppressWarnings("unchecked")
    public void runCompatHooks() {
        // Fix crash with cofh core transformer present when computing frames
        try {
            Class<?> cofhAT = Class.forName("cofh.asm.CoFHAccessTransformer");
            Field superClassesField = cofhAT.getDeclaredField("superClasses");
            superClassesField.setAccessible(true);
            HashMap<String, String> superClasses = (HashMap<String, String>) superClassesField.get(null);
            superClasses.put("org/lwjglx/opengl/DisplayMode", "java/lang/Object");
            superClasses.put("org/lwjgl/opengl/DisplayMode", "java/lang/Object");
            Lwjgl3ify.LOG.info("Installed CoFH AT compatibility hook");
        } catch (ReflectiveOperationException e) {
            // ignore - cofh not present
        }
    }

    @Override
    public List<String> getMixinConfigs() {
        ArrayList<String> mixinConfigs = new ArrayList<>();
        mixinConfigs.add("mixins.lwjgl3ify.late.cmm.json");
        mixinConfigs.add("mixins.lwjgl3ify.late.sfr.json");
        mixinConfigs.add("mixins.lwjgl3ify.late.plustic.json");
        mixinConfigs.add("mixins.lwjgl3ify.late.lp.json");
        mixinConfigs.add("mixins.lwjgl3ify.late.athenaeum.json");
        mixinConfigs.add("mixins.lwjgl3ify.late.gravisuite.json");
        mixinConfigs.add("mixins.lwjgl3ify.late.bq.json");
        return mixinConfigs;
    }

    @Override
    public boolean shouldMixinConfigQueue(String mixinConfig) {
        return switch (mixinConfig) {
            case "mixins.lwjgl3ify.late.cmm.json" -> Loader.isModLoaded("custommainmenu");
            case "mixins.lwjgl3ify.late.sfr.json" -> Loader.isModLoaded("solarflux");
            case "mixins.lwjgl3ify.late.plustic.json" -> Loader.isModLoaded("plustic");
            case "mixins.lwjgl3ify.late.lp.json" -> Loader.isModLoaded("logisticspipes");
            case "mixins.lwjgl3ify.late.athenaeum.json" -> Loader.isModLoaded("athenaeum");
            case "mixins.lwjgl3ify.late.gravisuite.json" -> Loader.isModLoaded("gravisuite");
            case "mixins.lwjgl3ify.late.bq.json" -> Loader.isModLoaded("betterquesting")
                && FMLLaunchHandler.side().isClient();
            default -> true;
        };
    }
}
