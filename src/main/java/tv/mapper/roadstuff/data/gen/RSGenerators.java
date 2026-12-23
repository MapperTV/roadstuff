package tv.mapper.roadstuff.data.gen;

import java.util.Collections;
import java.util.List;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import tv.mapper.roadstuff.RoadStuff;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class RSGenerators
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        String modid = RoadStuff.MODID;
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeServer(), new RSRecipes(generator));
        generator.addProvider(event.includeServer(), new LootTableProvider(generator.getPackOutput(), Collections.emptySet(), List.of(new LootTableProvider.SubProviderEntry(() -> new RSLootTables(modid), LootContextParamSets.BLOCK))));
        generator.addProvider(event.includeClient(), new RSBlockStates(generator, modid, existingFileHelper));
        generator.addProvider(event.includeClient(), new RSBlockModels(generator, modid, existingFileHelper));
        generator.addProvider(event.includeClient(), new RSItemModels(generator, modid, existingFileHelper));

        RSBlockTags rsBlockTags = new RSBlockTags(generator.getPackOutput(), event.getLookupProvider(), modid, existingFileHelper);

        generator.addProvider(event.includeServer(), rsBlockTags);
        generator.addProvider(event.includeServer(), new RSItemTags(generator.getPackOutput(), event.getLookupProvider(), rsBlockTags, existingFileHelper));
        generator.addProvider(event.includeClient(), new RSLang(generator, modid, "en_us"));
        generator.addProvider(event.includeClient(), new RSLang(generator, modid, "fr_fr"));
    }
}
