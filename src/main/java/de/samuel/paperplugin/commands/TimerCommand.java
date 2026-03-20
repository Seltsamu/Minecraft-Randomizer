package de.samuel.paperplugin.commands;

import de.samuel.paperplugin.services.GameTimer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NonNull;

public final class TimerCommand implements CommandExecutor {

    private final GameTimer timer;

    public TimerCommand(GameTimer timer) {
        this.timer = timer;
    }

    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, String[] args) {

        if (args.length == 0) {
            sender.sendMessage("Usage: /timer <start|stop|reset>");
            return true;
        }

        if (args[0].equalsIgnoreCase("start")) {

            timer.start();
            timer.setStoppedByCommand(false);
            return true;
        }

        if (args[0].equalsIgnoreCase("stop")) {

            timer.stop();
            timer.setStoppedByCommand(true);
            return true;
        }

        if (args[0].equalsIgnoreCase("reset")) {

            timer.reset();
            timer.setStoppedByCommand(true);
            return true;
        }

        sender.sendMessage("Unknown subcommand");
        return true;
    }
}
