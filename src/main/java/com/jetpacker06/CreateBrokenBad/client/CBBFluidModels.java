package com.jetpacker06.CreateBrokenBad.client;

import com.jetpacker06.CreateBrokenBad.CreateBrokenBad;
import com.jetpacker06.CreateBrokenBad.register.CBBFluids;
import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSources;

/** Current fluid models replace the former FluidType rendering hook. */
@EventBusSubscriber(modid = CreateBrokenBad.MOD_ID, value = Dist.CLIENT)
public final class CBBFluidModels {
    private CBBFluidModels() {}

    @SubscribeEvent
    public static void register(RegisterFluidModelsEvent event) {
        register(event, CBBFluids.LIQUID_BLUE_METHAMPHETAMINE, 0xff42ddf5);
        register(event, CBBFluids.LIQUID_METHAMPHETAMINE, 0xffffffff);
        register(event, CBBFluids.METHYLAMINE, 0xffffffff);
        register(event, CBBFluids.METHANOL, 0xffffffff);
        register(event, CBBFluids.HYDROGEN, 0xffffffff);
        register(event, CBBFluids.OXYGEN, 0xffffffff);
        register(event, CBBFluids.AMMONIA, 0xffffffff);
        register(event, CBBFluids.PHENYLACETIC_ACID, 0xffffffff);
        register(event, CBBFluids.ACETIC_ANHYDRIDE, 0xffffffff);
        register(event, CBBFluids.PHENYLACETONE, 0xffffffff);
    }

    private static void register(RegisterFluidModelsEvent event, FluidEntry<?> fluid, int tint) {
        var model = new FluidModel.Unbaked(new Material(CBBFluids.still), new Material(CBBFluids.flow),
                null, FluidTintSources.constant(tint));
        event.register(model, fluid.getSource(), fluid.get());
    }
}
