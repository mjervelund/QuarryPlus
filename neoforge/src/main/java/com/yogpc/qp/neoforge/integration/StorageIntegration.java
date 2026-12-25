package com.yogpc.qp.neoforge.integration;

import com.yogpc.qp.machine.MachineStorageHolder;
import com.yogpc.qp.neoforge.PlatformAccessNeoForge;
import com.yogpc.qp.neoforge.machine.MachineStorageNeoForge;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.item.VanillaContainerWrapper;

public final class StorageIntegration {
    @SubscribeEvent
    public static void attachCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Item.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.DEBUG_STORAGE_TYPE.get(), (t, ignored) ->
            MachineStorageHolder.getHolder(t).map(h -> MachineStorageNeoForge.createItemHandler(h, t)).orElse(null)
        );
        event.registerBlockEntity(Capabilities.Fluid.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.DEBUG_STORAGE_TYPE.get(), (t, ignored) ->
            MachineStorageHolder.getHolder(t).map(h -> MachineStorageNeoForge.createFluidHandler(h, t)).orElse(null)
        );
        // Quarry output, extract-only, so item pipes connect to quarries and receive or pull their items.
        event.registerBlockEntity(Capabilities.Item.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.QUARRY_ENTITY_TYPE.get(), (t, ignored) ->
            MachineStorageHolder.getHolder(t).map(h -> MachineStorageNeoForge.createExtractOnlyItemHandler(h, t)).orElse(null)
        );
        event.registerBlockEntity(Capabilities.Item.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.ADV_QUARRY_ENTITY_TYPE.get(), (t, ignored) ->
            MachineStorageHolder.getHolder(t).map(h -> MachineStorageNeoForge.createExtractOnlyItemHandler(h, t)).orElse(null)
        );
        event.registerBlockEntity(Capabilities.Fluid.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.ADV_PUMP_ENTITY_TYPE.get(), (t, ignored) ->
            MachineStorageHolder.getHolder(t).map(h -> new AdvPumpFluidHandler<>(h, t)).orElse(null)
        );
        // Pipes only see item handlers; without these only a hopper could fill a placer or empty it in break mode.
        event.registerBlockEntity(Capabilities.Item.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.PLACER_ENTITY_TYPE.get(), (t, ignored) ->
            VanillaContainerWrapper.of(t)
        );
        event.registerBlockEntity(Capabilities.Item.BLOCK, PlatformAccessNeoForge.RegisterObjectsNeoForge.REMOTE_PLACER_ENTITY_TYPE.get(), (t, ignored) ->
            VanillaContainerWrapper.of(t)
        );
    }
}
