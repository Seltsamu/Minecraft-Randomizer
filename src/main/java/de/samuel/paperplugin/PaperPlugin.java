package de.samuel.paperplugin;

import de.samuel.paperplugin.commands.TimerCommand;
import de.samuel.paperplugin.listener.BlockBreakListener;
import de.samuel.paperplugin.listener.PlayerJoinListener;
import de.samuel.paperplugin.listener.PlayerQuitListener;
import de.samuel.paperplugin.services.GameTimer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;
import java.util.logging.Logger;

public final class PaperPlugin extends JavaPlugin {

    private final Map<Material, Material> dropMap = new HashMap<>();
    private final Logger logger = getLogger();
    private final GameTimer timer = new GameTimer(this);
    private long seed;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        logger.info("Plugin activated");

        seed = Bukkit.getWorlds().getFirst().getSeed();

        getServer().getPluginManager().registerEvents(new PlayerJoinListener(timer), this);
        getServer().getPluginManager().registerEvents(new PlayerQuitListener(timer), this);

        Objects.requireNonNull(getCommand("timer")).setExecutor(new TimerCommand(timer));

        RandomizeBlockDrops();
        logger.info("Item-drops shuffled");

        if (seed != getConfig().getLong("worldSeed", 0)) {
            timer.setCurrentTime(0);
            timer.setStoppedByCommand(true);
            getConfig().set("worldSeed", seed);
            logger.info("Timer reset due to new world-seed");
        }
    }

    @Override
    public void onDisable() {
        if (timer.isNotStoppedByCommand()) timer.stop();
        getLogger().info("Plugin deactivated");
    }

    private void RandomizeBlockDrops() {

        List<Material> possibleDrops = Arrays.stream(Material.values())
                .filter(Material::isItem)
                .filter(m -> m != Material.AIR)
                .filter(m -> m.getMaxStackSize() > 0)
                .filter(m -> m != Material.STRUCTURE_BLOCK)
                .filter(m -> m != Material.COMMAND_BLOCK)
                .filter(m -> m != Material.COMMAND_BLOCK_MINECART)
                .filter(m -> m != Material.REPEATING_COMMAND_BLOCK)
                .filter(m -> m != Material.CHAIN_COMMAND_BLOCK)
                .filter(m -> m != Material.STRUCTURE_VOID)
                .filter(m -> m != Material.VOID_AIR)
                .filter(m -> m != Material.ENCHANTED_BOOK)
                .filter(m -> m != Material.JIGSAW)
                .filter(m -> m != Material.KNOWLEDGE_BOOK)
                .filter(m -> m != Material.PETRIFIED_OAK_SLAB)
                .filter(m -> m != Material.PLAYER_HEAD)
                .filter(m -> m != Material.LIGHT)
                .filter(m -> m != Material.BARRIER)
                .filter(m -> m != Material.DEBUG_STICK)
                .toList();

        List<Material> blockTypes = Arrays.stream(Material.values())
                .filter(Material::isBlock)
                .toList();

        List<Material> shuffledDrops = new ArrayList<>(possibleDrops);

        Collections.shuffle(shuffledDrops, new Random(seed));

        for (int i = 0; i < blockTypes.size(); i++) {
            dropMap.put(blockTypes.get(i), shuffledDrops.get(i));
        }

        getServer().getPluginManager().registerEvents(new BlockBreakListener(dropMap), this);
    }
}
