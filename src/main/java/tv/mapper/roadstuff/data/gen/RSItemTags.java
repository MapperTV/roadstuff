package tv.mapper.roadstuff.data.gen;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import tv.mapper.roadstuff.RoadStuff;
import tv.mapper.roadstuff.data.RSTags;
import tv.mapper.roadstuff.world.item.RSItemRegistry;

public class RSItemTags extends ItemTagsProvider
{
    public RSItemTags(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider, RSBlockTags provider, ExistingFileHelper existingFileHelper)
    {
        super(packOutput, lookupProvider, provider.contentsGetter(), RoadStuff.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.tag(RSTags.Items.ASPHALT).add(RSItemRegistry.ASPHALT_ITEM.get());
        this.tag(RSTags.Items.CONCRETE).add(RSItemRegistry.CONCRETE_ITEM.get());
        this.tag(RSTags.Items.ASPHALT_ROAD).add(RSItemRegistry.ASPHALT_ITEM.get(), RSItemRegistry.ASPHALT_SLOPE_ITEM.get());
        this.tag(RSTags.Items.CONCRETE_ROAD).add(RSItemRegistry.CONCRETE_ITEM.get(), RSItemRegistry.CONCRETE_SLOPE_ITEM.get());
        copy(RSTags.Blocks.REFLECTORS, RSTags.Items.REFLECTORS);
        copy(RSTags.Blocks.STANDARD_REFLECTORS, RSTags.Items.STANDARD_REFLECTORS);
        copy(RSTags.Blocks.LUMINESCENT_REFLECTORS, RSTags.Items.LUMINESCENT_REFLECTORS);
        copy(RSTags.Blocks.GUARDRAILS, RSTags.Items.GUARDRAILS);
        copy(RSTags.Blocks.TRAFFIC_CONES, RSTags.Items.TRAFFIC_CONES);
        copy(RSTags.Blocks.TRAFFIC_BARRELS, RSTags.Items.TRAFFIC_BARRELS);
        copy(RSTags.Blocks.TRAFFIC_BOLLARDS, RSTags.Items.TRAFFIC_BOLLARDS);
        copy(RSTags.Blocks.CYLINDRICAL_BOLLARDS, RSTags.Items.CYLINDRICAL_BOLLARDS);

        copy(RSTags.ForgeBlocks.ORES_BITUMEN, RSTags.ForgeItems.ORES_BITUMEN);
        copy(RSTags.ForgeBlocks.STORAGE_BLOCKS_BITUMEN, RSTags.ForgeItems.STORAGE_BLOCKS_BITUMEN);
        tag(RSTags.ForgeItems.BITUMEN).add(RSItemRegistry.RAW_BITUMEN.get());
        tag(ItemTags.COALS).add(RSItemRegistry.BITUMINOUS_COAL.get());
    }
}
