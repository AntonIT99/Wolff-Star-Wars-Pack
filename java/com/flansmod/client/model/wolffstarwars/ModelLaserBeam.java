// This file is for Flan's Flying Mod Version 4.0.x+

// Model: LaserBeam

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmodultimate.client.model.ModelBase;
import com.flansmodultimate.client.render.EnumRenderPass;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.jetbrains.annotations.NotNull;

public class ModelLaserBeam extends ModelBase //Same as Filename
{
	int textureX = 128;
	int textureY = 64;

	private final ModelRendererTurbo[] boltModel;

	public ModelLaserBeam() //Same as Filename
	{
		boltModel = new ModelRendererTurbo[15];
		boltModel[0] = new ModelRendererTurbo(this, 110, 0, textureX, textureY); // Core
		boltModel[1] = new ModelRendererTurbo(this, 110, 0, textureX, textureY); // Core
		boltModel[2] = new ModelRendererTurbo(this, 110, 0, textureX, textureY); // Core
		boltModel[3] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Core
		boltModel[4] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Core
		boltModel[5] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Core
		boltModel[6] = new ModelRendererTurbo(this, 116, 0, textureX, textureY); // Core
		boltModel[7] = new ModelRendererTurbo(this, 116, 0, textureX, textureY); // Core
		boltModel[8] = new ModelRendererTurbo(this, 116, 0, textureX, textureY); // Core
		boltModel[9] = new ModelRendererTurbo(this, 50, 0, textureX, textureY); // Glow
		boltModel[10] = new ModelRendererTurbo(this, 32, 0, textureX, textureY); // Glow
		boltModel[11] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Glow
		boltModel[12] = new ModelRendererTurbo(this, 80, 0, textureX, textureY); // Shell
		boltModel[13] = new ModelRendererTurbo(this, 68, 0, textureX, textureY); // Shell
		boltModel[14] = new ModelRendererTurbo(this, 92, 0, textureX, textureY); // Shell

		boltModel[0].addShapeBox(-1F, -20F, -0.42F, 2, 8, 1, 0F, -0.7F, 0F, -0.294F, -0.7F, 0F, -0.294F, -0.7F, 0F, -0.454F, -0.7F, 0F, -0.454F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, -1F, -0.16F, 0F, -1F, -0.16F); // Core
		boltModel[0].setRotationPoint(0F, 0F, 0F);
		boltModel[0].glow = true;

		boltModel[1].addShapeBox(-1F, -20F, -1F, 2, 8, 1, 0F, -0.874F, 0F, -0.7F, -0.874F, 0F, -0.7F, -0.7F, 0F, -0.126F, -0.7F, 0F, -0.126F, -0.58F, -1F, 0F, -0.58F, -1F, 0F, 0F, -1F, -0.42F, 0F, -1F, -0.42F); // Core
		boltModel[1].setRotationPoint(0F, 0F, 0F);
		boltModel[1].glow = true;

		boltModel[2].addShapeBox(-1F, -20F, 0.126F, 2, 8, 1, 0F, -0.7F, 0F, 0F, -0.7F, 0F, 0F, -0.874F, 0F, -0.826F, -0.874F, 0F, -0.826F, 0F, -1F, -0.294F, 0F, -1F, -0.294F, -0.58F, -1F, -0.126F, -0.58F, -1F, -0.126F); // Core
		boltModel[2].setRotationPoint(0F, 0F, 0F);
		boltModel[2].glow = true;

		boltModel[3].addShapeBox(-1F, -13F, -0.42F, 2, 26, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.16F, 0F, 0F, -0.16F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.16F, 0F, 0F, -0.16F); // Core
		boltModel[3].setRotationPoint(0F, 0F, 0F);
		boltModel[3].glow = true;

		boltModel[4].addShapeBox(-1F, -13F, -1F, 2, 26, 1, 0F, -0.58F, 0F, 0F, -0.58F, 0F, 0F, 0F, 0F, -0.42F, 0F, 0F, -0.42F, -0.58F, 0F, 0F, -0.58F, 0F, 0F, 0F, 0F, -0.42F, 0F, 0F, -0.42F); // Core
		boltModel[4].setRotationPoint(0F, 0F, 0F);
		boltModel[4].glow = true;

		boltModel[5].addShapeBox(-1F, -13F, 0.42F, 2, 26, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.58F, 0F, -0.42F, -0.58F, 0F, -0.42F, 0F, 0F, 0F, 0F, 0F, 0F, -0.58F, 0F, -0.42F, -0.58F, 0F, -0.42F); // Core
		boltModel[5].setRotationPoint(0F, 0F, 0F);
		boltModel[5].glow = true;

		boltModel[6].addShapeBox(-1F, 13F, -0.42F, 2, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.16F, 0F, 0F, -0.16F, -0.75F, -1F, -0.315F, -0.75F, -1F, -0.315F, -0.75F, -1F, -0.475F, -0.75F, -1F, -0.475F); // Core
		boltModel[6].setRotationPoint(0F, 0F, 0F);
		boltModel[6].glow = true;

		boltModel[7].addShapeBox(-1F, 13F, -1F, 2, 7, 1, 0F, -0.58F, 0F, 0F, -0.58F, 0F, 0F, 0F, 0F, -0.42F, 0F, 0F, -0.42F, -0.895F, -1F, -0.75F, -0.895F, -1F, -0.75F, -0.75F, -1F, -0.105F, -0.75F, -1F, -0.105F); // Core
		boltModel[7].setRotationPoint(0F, 0F, 0F);
		boltModel[7].glow = true;

		boltModel[8].addShapeBox(-1F, 13F, 0.105F, 2, 7, 1, 0F, 0F, 0F, -0.315F, 0F, 0F, -0.315F, -0.58F, 0F, -0.105F, -0.58F, 0F, -0.105F, -0.75F, -1F, 0F, -0.75F, -1F, 0F, -0.895F, -1F, -0.855F, -0.895F, -1F, -0.855F); // Core
		boltModel[8].setRotationPoint(0F, 0F, 0F);
		boltModel[8].glow = true;

		boltModel[9].addShapeBox(-3.6F, -31F, -0.02F, 8, 56, 1, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -0.96F, 0F, 0F, -0.96F); // Glow
		boltModel[9].setRotationPoint(0F, 0F, 0F);
		boltModel[9].glowNoDepthWrite = true;

		boltModel[10].addShapeBox(-0.02F, -31F, -3.6F, 1, 56, 8, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -0.8F, 0F, 0F, -0.8F); // Glow
		boltModel[10].setRotationPoint(0F, 0F, 0F);
		boltModel[10].glowNoDepthWrite = true;

		boltModel[11].addShapeBox(-3.6F, -0.02F, -3.6F, 8, 1, 8, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -0.96F, 0F, -0.8F, -0.96F, 0F, -0.8F, -0.96F, -0.8F, 0F, -0.96F, -0.8F); // Glow
		boltModel[11].setRotationPoint(0F, 0F, 0F);
		boltModel[11].glowNoDepthWrite = true;

		boltModel[12].addShapeBox(-1.45F, -26F, -1.45F, 3, 13, 3, 0F, -0.95F, 0F, -0.95F, -1.05F, 0F, -0.95F, -1.05F, 0F, -1.05F, -0.95F, 0F, -1.05F, 0F, -1F, 0F, -0.1F, -1F, 0F, -0.1F, -1F, -0.1F, 0F, -1F, -0.1F); // Shell
		boltModel[12].setRotationPoint(0F, 0F, 0F);
		boltModel[12].glowNoDepthWrite = true;

		boltModel[13].addShapeBox(-1.45F, -14F, -1.45F, 3, 28, 3, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -0.1F, 0F, 0F, -0.1F); // Shell
		boltModel[13].setRotationPoint(0F, 0F, 0F);
		boltModel[13].glowNoDepthWrite = true;

		boltModel[14].addShapeBox(-1.45F, 14F, -1.45F, 3, 9, 3, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -0.1F, 0F, 0F, -0.1F, -1.05F, -1F, -1.05F, -1.15F, -1F, -1.05F, -1.15F, -1F, -1.15F, -1.05F, -1F, -1.15F); // Shell
		boltModel[14].setRotationPoint(0F, 0F, 0F);
		boltModel[14].glowNoDepthWrite = true;
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha, EnumRenderPass renderPass)
	{
		poseStack.pushPose();
		poseStack.scale(0.5F, 0.5F, 0.5F);
		poseStack.translate(0F, 3F, 0F);
		super.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha, renderPass);
		poseStack.popPose();
	}
}
