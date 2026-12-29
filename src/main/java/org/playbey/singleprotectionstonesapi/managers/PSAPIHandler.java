package org.playbey.singleprotectionstonesapi.managers;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.playbey.singleprotectionstonesapi.objects.PSRegion;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface PSAPIHandler {

    boolean isProtectionBlock(Material material);

    boolean isProtectionStone(Block block);

    PSRegion getRegion(Location location);

    PSRegion getRegion(String regionId);

    List<PSRegion> getPlayerRegions(Player player);

    List<PSRegion> getPlayerRegions(UUID playerUUID);

    boolean canCreateRegion(Player player, Location location);

    void repairRegion(String regionId);

    default boolean canCreateRegion(Player player, Location location, Material material) {
        return canCreateRegion(player, location);
    }

    default Set<String> getProtectionBlockKeys() {
        return Collections.emptySet();
    }

    default ItemStack getProtectionBlockItem(String materialName) {
        return null;
    }

    default int getPlayerRegionCount(Player player) {
        return getPlayerRegions(player).size();
    }

    default int getPlayerRegionCount(UUID playerUUID) {
        return getPlayerRegions(playerUUID).size();
    }

    default int getPlayerRegionLimit(Player player) {
        return 0;
    }

    default boolean damageRegion(String regionId, int damage) {
        return false;
    }

    default boolean removeRegion(String regionId) {
        return false;
    }

    default boolean addMember(String regionId, String playerName) {
        return false;
    }

    default boolean removeMember(String regionId, String playerName) {
        return false;
    }

    default boolean addOwner(String regionId, String playerName) {
        return false;
    }

    default boolean removeOwner(String regionId, String playerName) {
        return false;
    }
}
