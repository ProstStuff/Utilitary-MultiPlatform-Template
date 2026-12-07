package com.example.examplemod;

import com.fraynn.utilitary.platform.ModInfo;
import com.fraynn.utilitary.platform.helper.RegistryHelper;
import com.fraynn.utilitary.platform.services.IPlatformHelper;
import com.fraynn.utilitary.util.SimpleIdentifier;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod {
    public static final String ID = "examplemod";
    public static final String NAME = "Example Mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    public static Identifier of(String name) {
        return Identifier.fromNamespaceAndPath(ID, name);
    }

    public static SimpleIdentifier ofSimple(String name) {
        return SimpleIdentifier.of(ID, name);
    }

    public static void init() {
        // Example Common Registration
        ModInfo modInfo = IPlatformHelper.INSTANCE.getModInfo(ID);
        RegistryHelper.registerItem(of("testificate"), Item::new, (prop) -> prop.durability(1));
    }
}