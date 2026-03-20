package de.samuel.paperplugin.listener;

import de.samuel.paperplugin.services.GameTimer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.jspecify.annotations.NonNull;

public class PlayerJoinListener implements Listener {

    private final GameTimer timer;

    public PlayerJoinListener(GameTimer timer) {
        this.timer = timer;
    }

    @EventHandler
    public void onJoin(@NonNull PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Bukkit.broadcastMessage(player.getName() + " stinks!");

        int onlinePlayersCount = Bukkit.getOnlinePlayers().size();

        if (onlinePlayersCount == 1 && timer.isNotStoppedByCommand()) {
            timer.start();
        }
    }
}
