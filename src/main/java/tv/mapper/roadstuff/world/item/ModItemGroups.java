package tv.mapper.roadstuff.world.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import tv.mapper.roadstuff.RoadStuff;
import tv.mapper.roadstuff.world.level.block.RSBlockRegistry;

public class ModItemGroups
{
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RoadStuff.MODID);

    public static final RegistryObject<CreativeModeTab> ROADSTUFF = TABS.register("roadstuff_group", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.roadstuff_group"))
            .icon(() -> new ItemStack(RSBlockRegistry.TRAFFIC_CONE_BLOCKS.get(DyeColor.ORANGE).get()))
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .displayItems((parameters, output) ->
            {
                RSItemRegistry.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
            })
            .build());

    public static void init(IEventBus modEventBus)
    {
        TABS.register(modEventBus);
    }
}
