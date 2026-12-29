package com.test.testmod;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.test.testmod.Abstract.SubstanceMixture;
import com.test.testmod.Registers.DataComponents;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.model.data.ModelData;

public class SyringeRenderer extends BlockEntityWithoutLevelRenderer {
    public static final ModelResourceLocation BACK_MODEL = ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "item/syringe_back"));
    public static final ModelResourceLocation FLUID_MODEL = ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "item/syringe_fluid"));
    public static final ModelResourceLocation FRONT_MODEL = ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "item/syringe_front"));

    public SyringeRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    public void renderFluidQuad(float clipHeight, BakedQuad quad, PoseStack.Pose pose, VertexConsumer consumer, int color, int packedLight, int packedOverlay) {
        int[] vertices = quad.getVertices();

        // float clipY = 0.5f;

        for (int i = 0; i < 4; i++) {
            float x = Float.intBitsToFloat(vertices[i * 8]);
            float y = Float.intBitsToFloat(vertices[i * 8 + 1]);
            float z = Float.intBitsToFloat(vertices[i * 8 + 2]);

            float u = quad.getSprite().getUOffset(
                Float.intBitsToFloat(vertices[i * 8 + 4])
            );
            float v = quad.getSprite().getVOffset(
                Float.intBitsToFloat(vertices[i * 8 + 5])
            );

            z -= 0.001f * Math.signum(z - 0.5f);
            v = Math.max(v, 1 - clipHeight);
            y = Math.min(y, clipHeight);
            

            consumer.addVertex(pose.pose(), x, y, z)
                .setUv(u, v)
                .setColor(color)
                .setOverlay(packedOverlay)
                .setLight(packedLight)
                .setNormal(
                    pose,
                    quad.getDirection().getStepX(),
                    quad.getDirection().getStepY(),
                    quad.getDirection().getStepZ()
                );
        }
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext transform, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BakedModel backModel = Minecraft.getInstance().getModelManager().getModel(BACK_MODEL);
        BakedModel fluidModel = Minecraft.getInstance().getModelManager().getModel(FLUID_MODEL);
        BakedModel frontModel = Minecraft.getInstance().getModelManager().getModel(FRONT_MODEL);

        // Lighting.setupForFlatItems();

        poseStack.pushPose();
        poseStack.translate(0.5f, 0.5f, 0.5f);

        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        
        // Render Back
        poseStack.pushPose();

        BakedModel model = ClientHooks.handleCameraTransforms(poseStack, backModel, transform, false);
        poseStack.translate(0.5f, 0.5f, 0.5f);
        poseStack.translate(0.0f, 0.0f, -0.5f);
        poseStack.scale(1.0f, 1.0f, 0.96f);
        poseStack.translate(0.0f, 0.0f, 0.5f);
        poseStack.translate(-1.0f, -1.0f, -1.0f);
        
        boolean fabulous = Minecraft.useShaderTransparency();

        for (BakedModel pass : model.getRenderPasses(stack, fabulous)) {
            for (RenderType renderType : pass.getRenderTypes(stack, fabulous)) {
                VertexConsumer backConsumer = ItemRenderer.getFoilBufferDirect(bufferSource, renderType, true, stack.hasFoil());
                itemRenderer.renderModelLists(pass, stack, packedLight, packedOverlay, poseStack, backConsumer);
            }
        }

        poseStack.popPose();
        
        // Render Fluid
        poseStack.pushPose();
        fluidModel.applyTransform(transform, poseStack, false);
        poseStack.translate(-0.5f, -0.5f, -0.5f);
        

        PoseStack.Pose pose = poseStack.last();

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "textures/item/syringe_fluid.png")));
        // VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(fluidModel.getParticleIcon(ModelData.EMPTY).atlasLocation()));
        // VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(fluidModel.getQuads(null, null, RandomSource.create(), ModelData.EMPTY, null).get(0).getSprite().contents().name()));
    

        int fluidColor = stack.getOrDefault(DataComponents.CONTENTS, SubstanceMixture.EMPTY).getColor();

        final float fluid_top = 0.0625f * 4;
        final float fluid_bottom = 1.0f - 0.0625f * 4;
        float fill = stack.getOrDefault(DataComponents.CONTENTS, SubstanceMixture.EMPTY).getTotalAmount() / stack.getOrDefault(DataComponents.FLUID_CAPACITY, 250.0f);
        fill = Mth.clamp(fill, 0.0f, 1.0f);
        float topVisible = Mth.lerp(fill, fluid_top, fluid_bottom);

        for (Direction direction : Direction.values()) {
            for (BakedQuad quad : fluidModel.getQuads(
                null,
                direction,
                RandomSource.create(),
                ModelData.EMPTY,
                null
            )) {
                renderFluidQuad(topVisible, quad, pose, consumer, fluidColor, packedLight, packedOverlay);
            }
        }

        for (BakedQuad quad : fluidModel.getQuads(
            null,
            null,
            RandomSource.create(),
            ModelData.EMPTY,
            null
        )) {
            renderFluidQuad(topVisible, quad, pose, consumer, fluidColor, packedLight, packedOverlay);
        }

        poseStack.popPose();

        // Render Front
        itemRenderer.render(stack, transform, false, poseStack, bufferSource, packedLight, packedOverlay, frontModel);
        poseStack.popPose();

        // Lighting.setupFor3DItems();
    }
}
