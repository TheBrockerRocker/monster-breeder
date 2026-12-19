package net.brocker.monster_breeder.blockentity.renderer;

import net.brocker.monster_breeder.blockentity.custom.DnaAltarBlockEntity;
import net.brocker.monster_breeder.util.AnimationUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

import java.util.Map;
import java.util.WeakHashMap;

public class DnaAltarBlockEntityRenderer implements BlockEntityRenderer<DnaAltarBlockEntity> {
	protected final BlockEntityRendererFactory.Context context;
	public static final Map<DnaAltarBlockEntity, Float> TICKS = new WeakHashMap<>();

	public DnaAltarBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
		this.context = context;
	}

	@Override
	public void render(DnaAltarBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        float ticks = TICKS.getOrDefault(entity, 0f);
		if (!MinecraftClient.getInstance().isPaused())
            TICKS.put(entity, ticks + tickDelta);

		if (entity.render(context, ticks, tickDelta, matrices, vertexConsumers, light, overlay)) {
            float yOffset = MathHelper.sin(ticks / 20) * 0.1F;

			matrices.push();
            matrices.translate(0.5, 1.4 + yOffset, 0.5);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(AnimationUtil.getAnimationFrame(ticks, 10) * 360));
			matrices.scale(0.6f, 0.6f, 0.6f);

			renderItem(entity.getStack(0), matrices, vertexConsumers, light, overlay);

			matrices.pop();
		}
	}

	protected void renderItem(ItemStack stack, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
		ItemRenderer itemRenderer = context.getItemRenderer();
		BakedModel model = itemRenderer.getModel(stack, null, null, 0);

		itemRenderer.renderItem(
				stack,
				ModelTransformationMode.FIXED,
				false,
				matrices,
				vertexConsumers,
				light,
				overlay,
				model
		);
	}
}
