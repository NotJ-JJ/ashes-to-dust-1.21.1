package net.ashleyterra.ashestodust.item;

import net.ashleyterra.ashestodust.AshesToDust;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(AshesToDust.MOD_ID,name),item);
    }

    public static void registerModItems() {
        AshesToDust.LOGGER.info("Registering Mod Items; " + AshesToDust.MOD_ID);


    }
}
