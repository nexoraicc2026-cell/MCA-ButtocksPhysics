package com.mcabutt.main.entitydata;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Client-side store of buttocks settings keyed by villager UUID.
 * Used by the editor UI until full gene registration is wired.
 */
public final class ButtockStore {

    private static final Map<UUID, Buttocks> DATA = new ConcurrentHashMap<>();

    private ButtockStore() {}

    public static Buttocks get(UUID id) {
        return DATA.computeIfAbsent(id, u -> new Buttocks());
    }

    public static void put(UUID id, Buttocks data) {
        DATA.put(id, data);
    }

    public static void clear(UUID id) {
        DATA.remove(id);
    }
}
