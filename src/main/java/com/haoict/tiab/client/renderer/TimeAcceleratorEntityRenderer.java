package com.haoict.tiab.client.renderer;

import com.haoict.tiab.common.config.Constants;
import com.haoict.tiab.common.entities.TimeAcceleratorEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class TimeAcceleratorEntityRenderer extends EntityRenderer<TimeAcceleratorEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Constants.MOD_ID, "accelerate");

    private static final float TEXT_1PX_BELOW_MIDDLE = -0.0625F;
    private static final float TEXT_1PX_ABOVE_MIDDLE = 0.2063F;

    private final BlockFaceTextRenderer textRenderer;

    public TimeAcceleratorEntityRenderer(EntityRendererProvider.Context erp) {
        super(erp);
        this.textRenderer = BlockFaceTextRenderer.create(erp.getFont());
    }

    @Override
    public void render(TimeAcceleratorEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLightIn) {
        String timeRate = "x" + 2 * entity.getTimeRate();
        float paddingLeftRightMult = Math.max(0, getFont().width(timeRate) - 1) * 0.01F;

        int remainingTimeSeconds = entity.getRemainingTime() / 20;
        String timeRemaining = remainingTimeSeconds + "s";
        float paddingLeftRightTime = Math.max(0, getFont().width(timeRemaining) - 1) * 0.01F;

        var rendererText = textRenderer.of(poseStack, bufferSource);

        rendererText.render(BlockFaceTextRenderer.Face.valuesList(), timeRate, packedLightIn, ChatFormatting.WHITE.getColor(), paddingLeftRightMult, TEXT_1PX_BELOW_MIDDLE, 0.51F);
        rendererText.render(BlockFaceTextRenderer.Face.valuesList(), timeRemaining, packedLightIn, remainingTimeSeconds > 10 ? ChatFormatting.WHITE.getColor() : ChatFormatting.RED.getColor(), paddingLeftRightTime, TEXT_1PX_ABOVE_MIDDLE, 0.51F);
    }

    @Override
    public ResourceLocation getTextureLocation(TimeAcceleratorEntity entity) {
        return TEXTURE;
    }
}
