package dev.colossalblades.registry;

import dev.colossalblades.ColossalBlades;
import dev.colossalblades.item.GreatswordItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ColossalBlades.MOD_ID);

    public static final RegistryObject<Item> SWORD_HILT = ITEMS.register(
            "sword_hilt",
            () -> new Item(new Item.Properties().setId(ITEMS.key("sword_hilt")))
    );

    public static final RegistryObject<Item> SWORD_BLADE = ITEMS.register(
            "sword_blade",
            () -> new Item(new Item.Properties().setId(ITEMS.key("sword_blade")))
    );

    public static final RegistryObject<Item> GREATSWORD = ITEMS.register(
            "greatsword",
            () -> new GreatswordItem(new Item.Properties().setId(ITEMS.key("greatsword")).stacksTo(1))
    );

    private ModItems() {}
}
