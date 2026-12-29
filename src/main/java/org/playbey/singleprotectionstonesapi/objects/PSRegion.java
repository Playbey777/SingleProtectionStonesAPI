package org.playbey.singleprotectionstonesapi.objects;

import org.bukkit.Location;
import org.bukkit.Material;

import java.util.List;
import java.util.UUID;

public interface PSRegion {

    String getId();

    UUID getOwnerId();

    String getOwnerName();

    Location getLocation();

    Material getType();

    int getDurability();

    int getMaxDurability();

    List<UUID> getMembers();

    List<UUID> getOwners();

    boolean isDestroyed();

    default boolean isIndestructible() {
        return false;
    }

    default boolean isOwner(UUID playerUUID) {
        if (playerUUID == null) {
            return false;
        }
        UUID creator = getOwnerId();
        return playerUUID.equals(creator) || getOwners().contains(playerUUID);
    }

    default boolean isMember(UUID playerUUID) {
        return playerUUID != null && getMembers().contains(playerUUID);
    }

    default boolean hasAccess(UUID playerUUID) {
        return isOwner(playerUUID) || isMember(playerUUID);
    }
}
