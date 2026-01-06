package com.maxwell.valine_manaita.client;

import com.google.common.collect.Sets;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.ForgeHooksClient;
import org.joml.Matrix4f;

import java.util.Random;
import java.util.Set;

public class ValineGlitchRenderer extends BlockEntityWithoutLevelRenderer {
    private static final Random RANDOM = new Random();
    private static final Set<Particle> PARTICLES = Sets.newHashSet();
    private final long delay = RANDOM.nextLong(0, 10000000);

    public ValineGlitchRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(ItemStack pStack, ItemDisplayContext pDisplayContext, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
        if (pDisplayContext != ItemDisplayContext.GUI && RANDOM.nextInt(20) == 0) {
            PARTICLES.add(new Particle());
        }
        pPoseStack.pushPose();
        renderGlitchModel(pPoseStack, pBuffer, pDisplayContext, pPackedLight, pPackedOverlay, pStack);
        pPoseStack.popPose();
        if (pDisplayContext != ItemDisplayContext.GUI) {
            PARTICLES.removeIf(particle -> particle.render(pPoseStack, pBuffer, pDisplayContext));
        }
    }

    private void renderGlitchModel(PoseStack poseStack, MultiBufferSource buffer, ItemDisplayContext context, int light, int overlay, ItemStack stack) {
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        BakedModel model = itemRenderer.getModel(stack, null, null, 0);
        poseStack.translate(0.5, 0.5, 0.5);
        long delayed = (this.delay + Util.getMillis());
        double time = delayed % 5000;
        if (time <= 200 || (3000 < time && time <= 3200)) {
            float sx = RANDOM.nextFloat(0.8f, 1.5f);
            float sy = RANDOM.nextFloat(0.8f, 1.5f);
            float sz = RANDOM.nextFloat(0.8f, 1.5f);
            poseStack.scale(sx, sy, sz);
        }
        float cos = Mth.cos(delayed / 800f);
        poseStack.mulPose(Axis.ZP.rotationDegrees(cos * 5));
        poseStack.mulPose(Axis.YP.rotationDegrees(cos * 2));
        BakedModel transformedModel = ForgeHooksClient.handleCameraTransforms(poseStack, model, context, false);
        poseStack.translate(-0.5, -0.5, -0.5);
        int color = 0xFFFFFFFF;
        if (time <= 100) {
            color = 0xFFFF0000;
        }
        for (RenderType renderType : transformedModel.getRenderTypes(stack, true)) {
            VertexConsumer vertexConsumer = ItemRenderer.getFoilBufferDirect(buffer, renderType, true, stack.hasFoil());
            itemRenderer.renderModelLists(transformedModel, stack, light, overlay, poseStack, vertexConsumer);
        }
    }

    private static class Particle {
        private final long made;
        private final float age;
        private final long delay;
        private final int color;
        private final double x, y;
        private final float xRot, yRot;

        public Particle() {
            this.made = Util.getMillis();
            this.age = RANDOM.nextInt(500, 1000);
            this.delay = RANDOM.nextLong(0, 10000000);
            this.color = 0xFF000000 | RANDOM.nextInt(0xFFFFFF);
            double angle = Math.toRadians(RANDOM.nextInt(360));
            this.x = Math.cos(angle) / 2.5;
            this.y = Math.sin(angle) / 2.5;
            this.xRot = RANDOM.nextFloat(-45, 45);
            this.yRot = RANDOM.nextFloat(-45, 45);
        }

        public boolean render(PoseStack poseStack, MultiBufferSource bufferSource, ItemDisplayContext context) {
            long aliveTime = Util.getMillis() - this.made;
            if (aliveTime >= this.age) return true;
            poseStack.pushPose();
            poseStack.translate(0.5, 0.5, 0.5);
            if (context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND) {
                poseStack.translate(0.3, 0.3, 0.3);
            }
            poseStack.translate(this.x, this.y, 0);
            float cos = Mth.cos((this.delay + Util.getMillis()) / 200f);
            poseStack.mulPose(Axis.ZP.rotationDegrees(cos * 20));
            poseStack.mulPose(Axis.XP.rotationDegrees(this.xRot));
            poseStack.mulPose(Axis.YP.rotationDegrees(this.yRot));
            float t = (this.age - aliveTime) / (this.age - 100);
            if (t < 0) t = 0;
            poseStack.scale(t, t, t);
            VertexConsumer buffer = bufferSource.getBuffer(RenderType.lightning());
            renderHollowTriangle(poseStack, buffer, 0.2f, this.color);
            poseStack.popPose();
            return false;
        }

        private void renderHollowTriangle(PoseStack poseStack, VertexConsumer buffer, float size, int color) {
            Matrix4f matrix = poseStack.last().pose();
            float r = ((color >> 16) & 0xFF) / 255f;
            float g = ((color >> 8) & 0xFF) / 255f;
            float b = (color & 0xFF) / 255f;
            float a = 1.0f;
            float p1x = 0, p1y = size;
            float p2x = -size, p2y = -size;
            float p3x = size, p3y = -size;
            addVertex(buffer, matrix, p1x, p1y, r, g, b);
            addVertex(buffer, matrix, p2x, p2y, r, g, b);
            addVertex(buffer, matrix, p2x, p2y, r, g, b);
            addVertex(buffer, matrix, p3x, p3y, r, g, b);
            addVertex(buffer, matrix, p3x, p3y, r, g, b);
            addVertex(buffer, matrix, p1x, p1y, r, g, b);
        }

        private void addVertex(VertexConsumer buffer, Matrix4f matrix, float x, float y, float r, float g, float b) {
            buffer.vertex(matrix, x, y, 0).color(r, g, b, 1.0f).endVertex();
        }
    }
}