package com.dragn0007.dragnlivestock.datagen;

//public class MECompatItemModelProvider extends ItemModelProvider {
//    public MECompatItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
//        super(output, "medievalembroidery", existingFileHelper);
//    }
//
//    @Override
//    public void registerModels() {
//
//        simpleMedievalItem(MECompatItems.LEATHER_RUMP_STRAPS);
//        simpleMedievalItem(MECompatItems.BLACK_RUMP_STRAPS);
//        simpleMedievalItem(MECompatItems.WHITE_RUMP_STRAPS);
//
//        for (DyeColor color : DyeColor.values()) {
//            simpleMedievalItem(MECompatItems.SOLID_CAPARISON_CAPES.get(color));
//            simpleMedievalItem(MECompatItems.SOLID_CAPARISON_FULLS.get(color));
//            simpleMedievalItem(MECompatItems.SOLID_CAPARISON_HALFS.get(color));
//            simpleMedievalItem(MECompatItems.SOLID_CAPARISON_SHOULDERS.get(color));
//        }
//
//        for (DyeColor color : DyeColor.values()) {
//            if (color == DyeColor.BLACK)
//                continue;
//            simpleMedievalItem(MECompatItems.BLACK_CHECKER_CAPARISON_CAPES.get(color));
//            simpleMedievalItem(MECompatItems.BLACK_CHECKER_CAPARISON_FULLS.get(color));
//            simpleMedievalItem(MECompatItems.BLACK_CHECKER_CAPARISON_HALFS.get(color));
//            simpleMedievalItem(MECompatItems.BLACK_CHECKER_CAPARISON_SHOULDERS.get(color));
//        }
//
//        for (DyeColor color : DyeColor.values()) {
//            if (color == DyeColor.WHITE)
//                continue;
//            simpleMedievalItem(MECompatItems.WHITE_CHECKER_CAPARISON_CAPES.get(color));
//            simpleMedievalItem(MECompatItems.WHITE_CHECKER_CAPARISON_FULLS.get(color));
//            simpleMedievalItem(MECompatItems.WHITE_CHECKER_CAPARISON_HALFS.get(color));
//            simpleMedievalItem(MECompatItems.WHITE_CHECKER_CAPARISON_SHOULDERS.get(color));
//        }
//    }
//
//    private ItemModelBuilder simpleMedievalItem(RegistryObject<Item> item) {
//        return withExistingParent(item.getId().getPath(),
//                ResourceLocation.fromNamespaceAndPath("item/generated")).texture("layer0",
//                ResourceLocation.fromNamespaceAndPath("medievalembroidery","item/" + item.getId().getPath()));
//    }
//}