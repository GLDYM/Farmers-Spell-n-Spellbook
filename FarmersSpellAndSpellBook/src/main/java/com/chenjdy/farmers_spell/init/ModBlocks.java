package com.chenjdy.farmers_spell.init;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.block.*;
import com.chenjdy.farmers_spell.item.IcebreakerBreadItem;
import net.minecraft.world.level.block.*;
import vectorwing.farmersdelight.common.item.PlaceableItem;
import com.chenjdy.farmers_spell.item.SaingeziChickenItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.block.RotatedFeastBlock;

import java.util.Collections;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, FARMERSSPELL.MODID);

    // 橱柜
    public static final RegistryObject<CabinetBlock> WISEWOOD_CABINET = registerBlock("wisewood_cabinet",
            () -> new CabinetBlock(BlockBehaviour.Properties.copy(Blocks.BARREL)));
    // 炉灶
    public static final RegistryObject<CinderousStoveBlock> CINDEROUS_STOVE = registerBlock("cinderous_stove", CinderousStoveBlock::new);
    // 锅
    public static final RegistryObject<AlchemistPotBlock> ALCHEMIST_POT = registerBlock("alchemist_pot", AlchemistPotBlock::new);
    //紫晶甜菜 
    public static final RegistryObject<AmethystBeetrootBlock> AMETHYST_BEETROOT = BLOCKS.register("amethyst_beetroot", AmethystBeetrootBlock::new);
    // 霜皮蛋丛
    public static final RegistryObject<IceEggBushBlock> ICE_EGG_BUSH = BLOCKS.register("ice_egg_bush", IceEggBushBlock::new);
    // 红丝绒蛋糕
    public static final RegistryObject<RedVelvetCakeBlock> RED_VELVET_CAKE = registerBlockWithPlaceableItem("red_velvet_cake", RedVelvetCakeBlock::new);
    // 神莓派
    public static final RegistryObject<PieBlock> GOODBERRY_PIE = registerBlockWithPlaceableItem("goodberry_pie",
            () -> new PieBlock(BlockBehaviour.Properties.copy(Blocks.CAKE), ModItems.GOODBERRY_PIE_SLICE));
    // 黄油金苹果派
    public static final RegistryObject<EdenAppleTartBlock> EDEN_APPLE_TART = registerBlockWithPlaceableItem("eden_apple_tart",
            () -> new EdenAppleTartBlock(ModItems.EDEN_APPLE_TART_SLICE));
    // 坏苹果
    public static final RegistryObject<Block> BAD_APPLE = BLOCKS.register("bad_apple",
            () -> new Block(BlockBehaviour.Properties.of()));
    // 饕餮乱炖
    private static final VoxelShape GLUTTON_HOTCHPOTCH_SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 10.0D, 14.0D);
    public static final RegistryObject<RotatedFeastBlock> GLUTTON_HOTCHPOTCH = registerBlockWithPlaceableItem("glutton_hotchpotch",
            () -> new RotatedFeastBlock(BlockBehaviour.Properties.copy(Blocks.CAKE), () -> ModItems.BOWL_OF_GLUTTON_HOTCHPOTCH.get(), true, Collections.nCopies(5, GLUTTON_HOTCHPOTCH_SHAPE).toArray(new VoxelShape[0]), null));
    // 橡肤南瓜浓汤
    private static final VoxelShape PUMPKIN_SOUP_SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D);
    public static final RegistryObject<RotatedFeastBlock> PUMPKIN_SOUP = registerBlockWithPlaceableItem("pumpkin_soup",
            () -> new RotatedFeastBlock(BlockBehaviour.Properties.copy(Blocks.CAKE), () -> ModItems.BOWL_OF_PUMPKIN_SOUP.get(), true, Collections.nCopies(5, PUMPKIN_SOUP_SHAPE).toArray(new VoxelShape[0]), null));
    // 龙鳞冻
    private static final VoxelShape DRAGONSKIN_ASPIC_PLATE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 2.0D, 15.0D);
    private static final VoxelShape[] DRAGONSKIN_ASPIC_SHAPES = new VoxelShape[]{
            Block.box(2.0D, 2.0D, 2.0D, 5.0D, 10.0D, 14.0D),
            Block.box(2.0D, 2.0D, 2.0D, 8.0D, 10.0D, 14.0D),
            Block.box(2.0D, 2.0D, 2.0D, 11.0D, 10.0D, 14.0D),
            Block.box(2.0D, 2.0D, 2.0D, 14.0D, 10.0D, 14.0D)};
    public static final RegistryObject<RotatedFeastBlock> DRAGONSKIN_ASPIC = registerBlockWithPlaceableItem("dragonskin_aspic",
            () -> new RotatedFeastBlock(BlockBehaviour.Properties.copy(Blocks.CAKE), () -> ModItems.DRAGONSKIN_ASPIC_SLICE.get(), true, DRAGONSKIN_ASPIC_SHAPES, DRAGONSKIN_ASPIC_PLATE));
    // 成吉思鸡
    public static final RegistryObject<SaingeziChickenBlock> SAINGEZI_CHICKEN = registerBlockWithCustomItem("saingezi_chicken", SaingeziChickenBlock::new, SaingeziChickenItem.class);
    // 残焰块
    public static final RegistryObject<Block> EMBER_BLOCK = registerBlock("ember_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F)));
    // 雕文残焰块                
    public static final RegistryObject<Block> GLYPHED_EMBER_BLOCK = registerBlock("glyphed_ember_block",
        () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F)));
    // 残焰柱
    public static final RegistryObject<RotatedPillarBlock> EMBER_PILLAR = registerBlock("ember_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F)));
    // 残焰栅栏
    public static final RegistryObject<IronBarsBlock> EMBER_BARS = registerBlock("ember_bars",
            () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F).noOcclusion()));
    // 磨制残焰块
    public static final RegistryObject<Block> POLISHED_EMBER_BLOCK = registerBlock("polished_ember_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F)));
    // 凿制花纹残焰块
    public static final RegistryObject<Block> CHISELED_EMBER_BLOCK = registerBlock("chiseled_ember_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F)));
    // 残焰块台阶
    public static final RegistryObject<SlabBlock> EMBER_BLOCK_SLAB = registerBlock("ember_block_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3F, 6F)));
    // 箱装神莓
    public static final RegistryObject<Block> GOODBERRY_CRATE = registerBlock("goodberry_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    // 箱装紫晶甜菜
    public static final RegistryObject<Block> AMETHYST_BEETROOT_CRATE = registerBlock("amethyst_beetroot_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    // 箱装霜皮蛋
    public static final RegistryObject<SlabBlock> ICY_EGG_CRATE = registerBlock("icy_egg_crate",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    // 破冰面包
    public static final RegistryObject<IcebreakerBreadBlock> ICEBREAKER_BREAD = registerBlockWithCustomItem("icebreaker_bread", IcebreakerBreadBlock::new, IcebreakerBreadItem.class);
    // fufu
    public static final RegistryObject<FufuBlock> FUFU = BLOCKS.register("fufu", FufuBlock::new);

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<T> registerBlockWithPlaceableItem(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerPlaceableBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<T> registerBlockWithCustomItem(String name, Supplier<T> block, Class<? extends BlockItem> itemClass) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerCustomBlockItem(name, toReturn, itemClass);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties()));
    }

    private static <T extends Block> void registerPlaceableBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new PlaceableItem(block.get(),
                new Item.Properties()));
    }

    private static <T extends Block> void registerCustomBlockItem(String name, RegistryObject<T> block, Class<? extends BlockItem> itemClass) {
        ModItems.ITEMS.register(name, () -> {
            try {
                return itemClass.getConstructor(Block.class, Item.Properties.class)
                        .newInstance(block.get(), new Item.Properties());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }
}