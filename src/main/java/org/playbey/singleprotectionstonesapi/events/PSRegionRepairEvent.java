package org.playbey.singleprotectionstonesapi.events;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.Nullable;
import org.playbey.singleprotectionstonesapi.objects.PSRegion;

public class PSRegionRepairEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();
    private final Player player;
    private final PSRegion region;
    private final int oldDurability;
    private int newDurability;
    private boolean cancelled;

    public PSRegionRepairEvent(@Nullable Player player, PSRegion region, int oldDurability, int newDurability) {
        this.player = player;
        this.region = region;
        this.oldDurability = oldDurability;
        this.newDurability = Math.max(oldDurability, newDurability);
    }

    @Nullable
    public Player getPlayer() {
        return player;
    }

    public PSRegion getRegion() {
        return region;
    }

    public int getOldDurability() {
        return oldDurability;
    }

    public int getNewDurability() {
        return newDurability;
    }

    public void setNewDurability(int newDurability) {
        this.newDurability = Math.max(0, newDurability);
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
