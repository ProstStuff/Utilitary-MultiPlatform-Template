package com.example.examplemod;


import com.fraynn.utilitary.platform.helper.RegistryHelper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = ExampleMod.ID)
public class ExampleModNeoForge {
    public ExampleModNeoForge(ModContainer modContainer, IEventBus eventBus) {
        ExampleMod.init();
        // This code is required to register all your registry entries in NeoForge
        RegistryHelper.registerNeoForge(ExampleMod.ID, eventBus);
    }
}