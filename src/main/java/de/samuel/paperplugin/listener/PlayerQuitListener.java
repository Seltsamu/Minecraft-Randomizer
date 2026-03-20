package de.samuel.paperplugin.listener;

import de.samuel.paperplugin.services.GameTimer;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jspecify.annotations.NonNull;

public class PlayerQuitListener implements Listener {

    private final GameTimer timer;

    public PlayerQuitListener(GameTimer timer) {
        this.timer = timer;
    }

    @EventHandler
    public void onLeave(@NonNull PlayerQuitEvent event) {
        // -1 bc the leaving player is still listed as online
        int onlinePlayersCount = Bukkit.getServer().getOnlinePlayers().size() - 1;

        if (onlinePlayersCount == 0 && timer.isNotStoppedByCommand()) {
            timer.stop();
            Bukkit.getLogger().info("Timer stopped due to empty server");
        }
    }
}
