package hu.ywxlol.genCore.api.combat;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface CombatAPI {

    @NotNull
    static CombatAPI get() {
        CombatAPI instance = Holder.instance;
        if (instance != null) {
            return instance;
        }
        var registration = Bukkit.getServicesManager().getRegistration(CombatAPI.class);
        if (registration != null) {
            Holder.instance = registration.getProvider();
            return Holder.instance;
        }
        throw new IllegalStateException("CombatAPI is not initialized or registered!");
    }

    static void setInstance(@Nullable CombatAPI api) {
        Holder.instance = api;
    }

    final class Holder {
        private static CombatAPI instance;
    }

    boolean isInCombat(@NotNull Player player);

    boolean isInCombat(@NotNull UUID uuid);

    long getRemainingMillis(@NotNull UUID uuid);

    void untag(@NotNull Player player);

    void untag(@NotNull UUID uuid);

    void registerCombatFilter(@NotNull CombatFilter filter);

    void unregisterCombatFilter(@NotNull CombatFilter filter);

    boolean isCombatIgnored(@NotNull Player player);
}
