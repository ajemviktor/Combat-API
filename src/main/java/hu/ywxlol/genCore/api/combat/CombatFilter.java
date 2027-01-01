package hu.ywxlol.genCore.api.combat;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface CombatFilter {
    boolean shouldIgnoreCombat(@NotNull Player player);
}
