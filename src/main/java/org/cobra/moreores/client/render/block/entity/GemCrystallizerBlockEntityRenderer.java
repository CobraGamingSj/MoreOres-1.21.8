package org.cobra.moreores.client.render.block.entity;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import org.cobra.moreores.block.GemPurifierBlock;
import org.cobra.moreores.block.entity.gem.machine.GemCrystallizerBlockEntity;

public record GemCrystallizerBlockEntityRenderer(
        BlockEntityRendererFactory.Context context) implements BlockEntityRenderer<GemCrystallizerBlockEntity> {

    private void renderEnergyTray(GemCrystallizerBlockEntity entity, ItemStack stack, MatrixStack matrices,
                                  VertexConsumerProvider vertexConsumers, float x, float z, float rotationAngle) {
        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();
        matrices.push();

        matrices.translate(0.5, 0, 0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotationAngle));
        matrices.translate(-0.5, 0, -0.5);

        matrices.translate(x, 0.9F, z);
        matrices.scale(0.125f, 0.125f, 0.125f);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-270));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(270));

        if(entity.getWorld() == null) return;

        itemRenderer.renderItem(stack, ItemDisplayContext.GUI, getLightLevel(entity.getWorld(), entity.getPos()), OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
        matrices.pop();
    }

    // X-axis
    private void renderInputTray(GemCrystallizerBlockEntity entity, ItemStack stack, MatrixStack matrices,
                                 VertexConsumerProvider vertexConsumers, float x, float z, float rotationAngle) {
        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();
        matrices.push();

        matrices.translate(0.5, 0, 0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotationAngle));
        matrices.translate(-0.5, 0, -0.5);

        matrices.translate(x, 0.9F, z);
        matrices.scale(0.15f, 0.15f, 0.15f);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-270));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(270));

        if(entity.getWorld() == null) return;

        itemRenderer.renderItem(stack, ItemDisplayContext.GUI, getLightLevel(entity.getWorld(), entity.getPos()), OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
        matrices.pop();
    }

    private void renderOutputTray(GemCrystallizerBlockEntity entity, ItemStack stack, MatrixStack matrices,
                                  VertexConsumerProvider vertexConsumers, float x, float z, float rotationAngle) {
        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();
        matrices.push();

        matrices.translate(0.5, 0, 0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotationAngle));
        matrices.translate(-0.5, 0, -0.5);

        matrices.translate(x, 0.9F, z);
        matrices.scale(0.25f, 0.25f, 0.25f);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-270));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(270));

        if(entity.getWorld() == null) return;

        itemRenderer.renderItem(stack, ItemDisplayContext.GUI, getLightLevel(entity.getWorld(), entity.getPos()), OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
        matrices.pop();
    }

    private float getRotationAngle(GemCrystallizerBlockEntity entity) {
        if (entity.getWorld() != null) {
            return switch (entity.getCachedState().get(GemPurifierBlock.FACING)) {
                case NORTH -> 180f;
                case EAST -> 90f;
                case WEST -> -90f;
                default -> 0f;
            };
        }
        return 0f;
    }

    private int getLightLevel(World world, BlockPos pos) {
        int bLight = world.getLightLevel(LightType.BLOCK, pos);
        int sLight = world.getLightLevel(LightType.SKY, pos);
        return LightmapTextureManager.pack(bLight, sLight);
    }

    @Override
    public void render(GemCrystallizerBlockEntity entity, float tickProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay, Vec3d cameraPos) {
        if (entity == null || entity.getWorld() == null) return;

        ItemStack inputBeforeStack = entity.getStack(GemCrystallizerBlockEntity.INGREDIENT_BEFORE_SLOT);
        ItemStack inputAfterStack = entity.getStack(GemCrystallizerBlockEntity.INGREDIENT_AFTER_SLOT);
        ItemStack energyStack = entity.getStack(GemCrystallizerBlockEntity.ENERGY_SOURCE_SLOT);
        ItemStack resultStack = entity.getStack(GemCrystallizerBlockEntity.RESULT_SLOT);

        float rotationAngles = getRotationAngle(entity);

        renderEnergyTray(entity, energyStack, matrices, vertexConsumers, 0.5f, 0.25f, rotationAngles);
        renderInputTray(entity, inputBeforeStack, matrices, vertexConsumers, 0.775f, 0.21f, rotationAngles);
        renderInputTray(entity, inputAfterStack, matrices, vertexConsumers, 0.225f, 0.21f, rotationAngles);
        renderOutputTray(entity, resultStack, matrices, vertexConsumers, 0.51f, 0.675f, rotationAngles);
    }
}
