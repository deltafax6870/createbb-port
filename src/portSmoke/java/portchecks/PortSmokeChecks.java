package portchecks;

import net.minecraft.core.Direction;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

/** An opt-in development mod; excluded from the distributed main JAR. */
@Mod("port_smoke")
public final class PortSmokeChecks {
    public PortSmokeChecks() {
        NeoForge.EVENT_BUS.addListener(ServerStartedEvent.class, event -> { resourceChecks(event.getServer()); processingChecks(event.getServer()); tradeChecks(event.getServer()); });
    }

    private static void require(boolean value, String message) {
        if (!value) throw new IllegalStateException("Port resource check failed: " + message);
    }

    private static void resourceChecks(net.minecraft.server.MinecraftServer server) {
        java.util.Set<net.minecraft.resources.Identifier> recipes = new java.util.HashSet<>();
        for (var holder : server.getRecipeManager().getRecipes()) recipes.add(holder.id().identifier());
        var expectedRecipes = expectedResources(server, "recipe");
        var missingRecipes = new java.util.HashSet<>(expectedRecipes);
        missingRecipes.removeAll(recipes);
        require(missingRecipes.isEmpty(), "missing recipes: " + missingRecipes);

        java.util.Set<net.minecraft.resources.Identifier> loot = new java.util.HashSet<>();
        server.reloadableRegistries().lookup().lookupOrThrow(net.minecraft.core.registries.Registries.LOOT_TABLE)
                .listElements().forEach(holder -> loot.add(holder.key().identifier()));
        var expectedLoot = expectedResources(server, "loot_table");
        var missingLoot = new java.util.HashSet<>(expectedLoot);
        missingLoot.removeAll(loot);
        require(missingLoot.isEmpty(), "missing loot tables: " + missingLoot);
        System.out.println("PORT_SMOKE PASS: " + expectedRecipes.size() + " mod recipes and " + expectedLoot.size() + " mod loot tables registered");
    }

    private static void processingChecks(net.minecraft.server.MinecraftServer server) {
        var recipes = server.getRecipeManager().getRecipes();
        var flour = (com.simibubi.create.content.processing.recipe.ProcessingRecipe<?, ?>) recipes.stream()
                .filter(holder -> holder.id().identifier().toString().equals("createbb:misc/packed_flour"))
                .findFirst().orElseThrow().value();
        require(flour.getRollableResults().getFirst().getStack().getCount() == 2, "packed flour output count");
        var electrolysis = (com.simibubi.create.content.processing.recipe.ProcessingRecipe<?, ?>) recipes.stream()
                .filter(holder -> holder.id().identifier().toString().equals("createbb:phase2/water_electrolysis"))
                .findFirst().orElseThrow().value();
        require(electrolysis.getFluidIngredients().getFirst().amount() == 30, "electrolysis input volume");
        require(electrolysis.getFluidResults().stream().mapToInt(net.neoforged.neoforge.fluids.FluidStack::getAmount).sum() == 30,
                "electrolysis output volume");
        require(electrolysis.getRollableResults().size() == 1, "electrolysis catalyst return");
        require(electrolysis.getRequiredHeat() == com.simibubi.create.content.processing.recipe.HeatCondition.HEATED,
                "electrolysis heating requirement");
        var copper = (com.simibubi.create.content.processing.recipe.ProcessingRecipe<?, ?>) recipes.stream()
                .filter(holder -> holder.id().identifier().toString().equals("createbb:phase2/copper_crushing"))
                .findFirst().orElseThrow().value();
        require(copper.getProcessingDuration() == 25, "crushing duration");
        System.out.println("PORT_SMOKE PASS: processing quantities, catalyst return, heat and duration");
    }

    private static void tradeChecks(net.minecraft.server.MinecraftServer server) {
        var registry = server.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.VILLAGER_TRADE);
        for (String name : java.util.List.of("emerald_ephedra", "white_meth_emerald", "blue_meth_emerald")) {
            var key = net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.VILLAGER_TRADE,
                    net.minecraft.resources.Identifier.fromNamespaceAndPath("createbb", name));
            var holder = registry.getOrThrow(key);
            require(holder.tags().findAny().isPresent(), "trade must be assigned to a villager pool: " + name);
        }
        System.out.println("PORT_SMOKE PASS: all three custom trades belong to villager pools");
    }

    private static java.util.Set<net.minecraft.resources.Identifier> expectedResources(net.minecraft.server.MinecraftServer server, String folder) {
        java.util.Set<net.minecraft.resources.Identifier> result = new java.util.HashSet<>();
        server.getResourceManager().listResources(folder,
                id -> id.getNamespace().equals("createbb") && id.getPath().endsWith(".json"))
                .keySet().forEach(id -> result.add(id.withPath(path -> path.substring(folder.length() + 1, path.length() - 5))));
        return result;
    }

}
