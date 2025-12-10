package net.fabricmc.loader.api;

// This is a STUB. You are tricking Fabric mods into thinking the loader exists.
public interface FabricLoader {
    static FabricLoader getInstance() {
        throw new RuntimeException("FabricBridge: Not fully implemented yet.");
    }

    Object getGameInstance();
    boolean isModLoaded(String modId);
    String getEnvironmentType();
}
