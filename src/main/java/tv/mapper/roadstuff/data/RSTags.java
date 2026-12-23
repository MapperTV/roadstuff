package tv.mapper.roadstuff.data;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import tv.mapper.roadstuff.RoadStuff;

public class RSTags
{
    public static class Blocks
    {
        public static final TagKey<Block> CONCRETE_ROAD = tag("concrete_road");
        public static final TagKey<Block> ASPHALT_ROAD = tag("asphalt_road");
        public static final TagKey<Block> REFLECTORS = tag("reflectors");
        public static final TagKey<Block> STANDARD_REFLECTORS = tag("standard_reflectors");
        public static final TagKey<Block> LUMINESCENT_REFLECTORS = tag("luminescent_reflectors");
        public static final TagKey<Block> CONCRETE = tag("concrete");
        public static final TagKey<Block> ASPHALT = tag("asphalt");
        public static final TagKey<Block> GUARDRAILS = tag("guardrails");
        public static final TagKey<Block> TRAFFIC_CONES = tag("traffic_cones");
        public static final TagKey<Block> TRAFFIC_BARRELS = tag("traffic_barrels");
        public static final TagKey<Block> TRAFFIC_BOLLARDS = tag("traffic_bollards");
        public static final TagKey<Block> CYLINDRICAL_BOLLARDS = tag("cylindrical_bollards");

        private static TagKey<Block> tag(String name)
        {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(RoadStuff.MODID, name));
        }
    }

    public static class Items
    {
        public static final TagKey<Item> CONCRETE_ROAD = tag("concrete_road");
        public static final TagKey<Item> ASPHALT_ROAD = tag("asphalt_road");
        public static final TagKey<Item> REFLECTORS = tag("reflectors");
        public static final TagKey<Item> STANDARD_REFLECTORS = tag("standard_reflectors");
        public static final TagKey<Item> LUMINESCENT_REFLECTORS = tag("luminescent_reflectors");
        public static final TagKey<Item> CONCRETE = tag("concrete");
        public static final TagKey<Item> ASPHALT = tag("asphalt");
        public static final TagKey<Item> GUARDRAILS = tag("guardrails");
        public static final TagKey<Item> TRAFFIC_CONES = tag("traffic_cones");
        public static final TagKey<Item> TRAFFIC_BARRELS = tag("traffic_barrels");
        public static final TagKey<Item> TRAFFIC_BOLLARDS = tag("traffic_bollards");
        public static final TagKey<Item> CYLINDRICAL_BOLLARDS = tag("cylindrical_bollards");

        private static TagKey<Item> tag(String name)
        {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(RoadStuff.MODID, name));
        }
    }

    public static class ForgeBlocks
    {
        public static final TagKey<Block> STORAGE_BLOCKS_BITUMEN = tag("storage_blocks/bitumen");
        public static final TagKey<Block> ORES_BITUMEN = tag("ores/bitumen");

        private static TagKey<Block> tag(String name)
        {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath("forge", name));
        }
    }

    public static class ForgeItems
    {
        public static final TagKey<Item> STORAGE_BLOCKS_BITUMEN = tag("storage_blocks/bitumen");
        public static final TagKey<Item> ORES_BITUMEN = tag("ores/bitumen");

        public static final TagKey<Item> BITUMEN = tag("bitumen");

        private static TagKey<Item> tag(String name)
        {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", name));
        }
    }
}