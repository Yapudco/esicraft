package fr.esicraft.race.listener;

import fr.esicraft.EsicraftPlugin;
import fr.esicraft.race.Race;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.data.Ageable;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockGrowEvent;
import org.bukkit.configuration.file.FileConfiguration;

/**
 * Don du Sylvain : les cultures à côté de lui poussent 50 % plus vite. À chaque poussée d'une culture, si un Sylvain se trouve à moins de
 * {@code sylvan.growth.radius} blocs, la plante gagne un stade de plus avec une chance de {@code sylvan.growth.bonus-chance} (comme au printemps).
 * Le bonus ne dépend ni de la guilde ni du terrain : une ferme de Sylvain voisine profite à tous ceux qui cultivent près de lui. Il se cumule
 * avec la saison naturelle.
 */
public class SylvanGrowthListener implements Listener {
   private static final Set<Material> CROPS = EnumSet.of(Material.WHEAT, Material.CARROTS, Material.POTATOES, Material.BEETROOTS, Material.NETHER_WART,
      Material.MELON_STEM, Material.PUMPKIN_STEM, Material.SWEET_BERRY_BUSH, Material.COCOA, Material.TORCHFLOWER_CROP, Material.PITCHER_CROP);

   private final EsicraftPlugin plugin;

   public SylvanGrowthListener(EsicraftPlugin plugin) {
      this.plugin = plugin;
   }

   @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
   public void onGrow(BlockGrowEvent event) {
      FileConfiguration config = this.plugin.getConfig();
      if (!config.getBoolean("sylvan.growth.enabled", true) || !CROPS.contains(event.getBlock().getType())) {
         return;
      }

      // Tirage d'abord : la moitié des poussées s'arrêtent ici sans chercher de Sylvain.
      double chance = config.getDouble("sylvan.growth.bonus-chance", 0.5);
      if (chance <= 0.0 || ThreadLocalRandom.current().nextDouble() >= chance) {
         return;
      }

      BlockData data = event.getNewState().getBlockData();
      if (!(data instanceof Ageable ageable) || ageable.getAge() >= ageable.getMaximumAge()) {
         return;
      }

      if (this.sylvanNear(event.getBlock().getLocation(), config.getDouble("sylvan.growth.radius", 8.0))) {
         ageable.setAge(ageable.getAge() + 1);
         event.getNewState().setBlockData(ageable);
      }
   }

   private boolean sylvanNear(Location loc, double radius) {
      World world = loc.getWorld();
      if (world == null) {
         return false;
      }

      double radiusSquared = radius * radius;
      for (Player player : world.getPlayers()) {
         if (player.isDead() || player.getGameMode() == GameMode.SPECTATOR) {
            continue;
         }

         if (player.getLocation().distanceSquared(loc) <= radiusSquared && this.plugin.getRaceManager().getRace(player) == Race.SYLVAN) {
            return true;
         }
      }

      return false;
   }
}
