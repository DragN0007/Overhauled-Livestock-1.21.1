package com.dragn0007.dragnlivestock.entities;

import com.dragn0007.dragnlivestock.entities.bee.OBee;
import com.dragn0007.dragnlivestock.entities.camel.OCamel;
import com.dragn0007.dragnlivestock.entities.caribou.Caribou;
import com.dragn0007.dragnlivestock.entities.chicken.OChicken;
import com.dragn0007.dragnlivestock.entities.cod.OCod;
import com.dragn0007.dragnlivestock.entities.cow.OCow;
import com.dragn0007.dragnlivestock.entities.cow.moobloom.Moobloom;
import com.dragn0007.dragnlivestock.entities.cow.mooshroom.OMooshroom;
import com.dragn0007.dragnlivestock.entities.donkey.ODonkey;
import com.dragn0007.dragnlivestock.entities.farm_goat.FarmGoat;
import com.dragn0007.dragnlivestock.entities.frog.OFrog;
import com.dragn0007.dragnlivestock.entities.frog.food.Grub;
import com.dragn0007.dragnlivestock.entities.goat.OGoat;
import com.dragn0007.dragnlivestock.entities.horse.OHorse;
import com.dragn0007.dragnlivestock.entities.horse.headlesshorseman.HeadlessHorseman;
import com.dragn0007.dragnlivestock.entities.llama.OLlama;
import com.dragn0007.dragnlivestock.entities.mule.OMule;
import com.dragn0007.dragnlivestock.entities.pig.OPig;
import com.dragn0007.dragnlivestock.entities.rabbit.ORabbit;
import com.dragn0007.dragnlivestock.entities.salmon.OSalmon;
import com.dragn0007.dragnlivestock.entities.sheep.OSheep;
import com.dragn0007.dragnlivestock.entities.unicorn.Unicorn;
import com.dragn0007.dragnlivestock.entities.wagon.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.dragn0007.dragnlivestock.LivestockOverhaul.MODID;

public class EntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<OHorse>> O_HORSE_ENTITY = ENTITY_TYPES.register("o_horse",
            () -> EntityType.Builder.of(OHorse::new,
                    MobCategory.CREATURE)
                    .sized(1.5f,2f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_horse").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<ODonkey>> O_DONKEY_ENTITY = ENTITY_TYPES.register("o_donkey",
            () -> EntityType.Builder.of(ODonkey::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,1.1f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_donkey").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OMule>> O_MULE_ENTITY = ENTITY_TYPES.register("o_mule",
            () -> EntityType.Builder.of(OMule::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,2f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_mule").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OCow>> O_COW_ENTITY = ENTITY_TYPES.register("o_cow",
            () -> EntityType.Builder.of(OCow::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,1.5f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_cow").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OChicken>> O_CHICKEN_ENTITY = ENTITY_TYPES.register("o_chicken",
            () -> EntityType.Builder.of(OChicken::new,
                            MobCategory.CREATURE)
                    .sized(0.7f,0.7f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_chicken").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OSalmon>> O_SALMON_ENTITY = ENTITY_TYPES.register("o_salmon",
            () -> EntityType.Builder.of(OSalmon::new,
                            MobCategory.WATER_AMBIENT)
                    .sized(0.7f, 0.4f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_salmon").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OCod>> O_COD_ENTITY = ENTITY_TYPES.register("o_cod",
            () -> EntityType.Builder.of(OCod::new,
                            MobCategory.WATER_AMBIENT)
                    .sized(0.5f, 0.3f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_cod").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OBee>> O_BEE_ENTITY = ENTITY_TYPES.register("o_bee",
            () -> EntityType.Builder.of(OBee::new,
                            MobCategory.CREATURE)
                    .sized(0.3f, 0.3f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_bee").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<ORabbit>> O_RABBIT_ENTITY = ENTITY_TYPES.register("o_rabbit",
            () -> EntityType.Builder.of(ORabbit::new,
                            MobCategory.CREATURE)
                    .sized(0.7f, 0.7f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_rabbit").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OLlama>> O_LLAMA_ENTITY = ENTITY_TYPES.register("o_llama",
            () -> EntityType.Builder.of(OLlama::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,1.5f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_llama").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OSheep>> O_SHEEP_ENTITY = ENTITY_TYPES.register("o_sheep",
            () -> EntityType.Builder.of(OSheep::new,
                            MobCategory.CREATURE)
                    .sized(0.8f,0.8f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_sheep").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OPig>> O_PIG_ENTITY = ENTITY_TYPES.register("o_pig",
            () -> EntityType.Builder.of(OPig::new,
                            MobCategory.CREATURE)
                    .sized(1f,1f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_pig").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OMooshroom>> O_MOOSHROOM_ENTITY = ENTITY_TYPES.register("o_mooshroom",
            () -> EntityType.Builder.of(OMooshroom::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,1.5f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_mooshroom").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OCamel>> O_CAMEL_ENTITY = ENTITY_TYPES.register("o_camel",
            () -> EntityType.Builder.of(OCamel::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,2.5f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_camel").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OGoat>> O_GOAT_ENTITY = ENTITY_TYPES.register("o_goat",
            () -> EntityType.Builder.of(OGoat::new,
                            MobCategory.CREATURE)
                    .sized(0.9f,1f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_goat").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<FarmGoat>> FARM_GOAT_ENTITY = ENTITY_TYPES.register("farm_goat",
            () -> EntityType.Builder.of(FarmGoat::new,
                            MobCategory.CREATURE)
                    .sized(0.9f,1f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"farm_goat").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<OFrog>> O_FROG_ENTITY = ENTITY_TYPES.register("o_frog",
            () -> EntityType.Builder.of(OFrog::new,
                            MobCategory.CREATURE)
                    .sized(0.3f, 0.3f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"o_frog").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<Grub>> GRUB_ENTITY = ENTITY_TYPES.register("grub",
            () -> EntityType.Builder.of(Grub::new,
                            MobCategory.CREATURE)
                    .sized(0.3f, 0.3f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"grub").toString()));


    public static final DeferredHolder<EntityType<?>, EntityType<Unicorn>> UNICORN_ENTITY = ENTITY_TYPES.register("unicorn",
            () -> EntityType.Builder.of(Unicorn::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,2f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"unicorn").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<HeadlessHorseman>> HEADLESS_HORSEMAN_ENTITY = ENTITY_TYPES.register("headless_horseman",
            () -> EntityType.Builder.of(HeadlessHorseman::new,
                            MobCategory.MONSTER)
                    .sized(1.5f,2f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"headless_horseman").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<Caribou>> CARIBOU_ENTITY = ENTITY_TYPES.register("caribou",
            () -> EntityType.Builder.of(Caribou::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,2f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"caribou").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<Moobloom>> MOOBLOOM_ENTITY = ENTITY_TYPES.register("moobloom",
            () -> EntityType.Builder.of(Moobloom::new,
                            MobCategory.CREATURE)
                    .sized(1.5f,1.5f)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID,"moobloom").toString()));


    public static final DeferredHolder<EntityType<?>, EntityType<CoveredWagon>> COVERED_WAGON = ENTITY_TYPES.register("covered_wagon",
            () -> EntityType.Builder.of(CoveredWagon::new,
                    MobCategory.MISC)
                    .sized(3.0F, 1.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "covered_wagon").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<LivestockWagon>> LIVESTOCK_WAGON = ENTITY_TYPES.register("livestock_wagon",
            () -> EntityType.Builder.of(LivestockWagon::new,
                            MobCategory.MISC)
                    .sized(3.0F, 4.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "livestock_wagon").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<LumberWagon>> LUMBER_WAGON = ENTITY_TYPES.register("lumber_wagon",
            () -> EntityType.Builder.of(LumberWagon::new,
                            MobCategory.MISC)
                    .sized(3.0F, 3.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "lumber_wagon").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<GoodsCart>> GOODS_CART = ENTITY_TYPES.register("goods_cart",
            () -> EntityType.Builder.of(GoodsCart::new,
                            MobCategory.MISC)
                    .sized(1.5F, 2.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "goods_cart").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<DogSled>> DOG_SLED = ENTITY_TYPES.register("dog_sled",
            () -> EntityType.Builder.of(DogSled::new,
                            MobCategory.MISC)
                    .sized(1.5F, 0.5F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "dog_sled").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<MiningCart>> MINING_CART = ENTITY_TYPES.register("mining_cart",
            () -> EntityType.Builder.of(MiningCart::new,
                            MobCategory.MISC)
                    .sized(1.5F, 2.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "mining_cart").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<TransportCart>> TRANSPORT_CART = ENTITY_TYPES.register("transport_cart",
            () -> EntityType.Builder.of(TransportCart::new,
                            MobCategory.MISC)
                    .sized(1.5F, 1.5F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "transport_cart").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<Plow>> PLOW = ENTITY_TYPES.register("plow",
            () -> EntityType.Builder.of(Plow::new,
                            MobCategory.MISC)
                    .sized(1.5F, 2.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "plow").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<Mower>> MOWER = ENTITY_TYPES.register("mower",
            () -> EntityType.Builder.of(Mower::new,
                            MobCategory.MISC)
                    .sized(1.5F, 2.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "mower").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<Coupe>> COUPE = ENTITY_TYPES.register("coupe",
            () -> EntityType.Builder.of(Coupe::new,
                            MobCategory.MISC)
                    .sized(3.0F, 4.0F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "coupe").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<Cabriolet>> CABRIOLET = ENTITY_TYPES.register("cabriolet",
            () -> EntityType.Builder.of(Cabriolet::new,
                            MobCategory.MISC)
                    .sized(1.5F, 1.5F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "cabriolet").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<Sleigh>> SLEIGH = ENTITY_TYPES.register("sleigh",
            () -> EntityType.Builder.of(Sleigh::new,
                            MobCategory.MISC)
                    .sized(1.5F, 1.5F)
                    .build(ResourceLocation.fromNamespaceAndPath(MODID, "sleigh").toString()));
}

