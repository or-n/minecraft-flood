package com.example;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Flood extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("Flood enabled!");
        getServer().getScheduler().runTask(this, () -> {
            for (World world : getServer().getWorlds()) {
                var spawn = world.getSpawnLocation();
                var chunk = spawn.getChunk();
                chunk.load();
                floodChunk(chunk);
            }
        });
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        if (event.isNewChunk()) {
            floodChunk(event.getChunk());
        }
    }

    private void floodChunk(Chunk chunk) {
        int minY = chunk.getWorld().getMinHeight();
        int maxY = chunk.getWorld().getMaxHeight();
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                for (int y = minY; y < maxY; y++) {
                    Block block = chunk.getBlock(x, y, z);
                    if (block.getType() == Material.AIR) {
                        block.setType(Material.WATER, false);
                    }
                }
            }
        }
    }
}
