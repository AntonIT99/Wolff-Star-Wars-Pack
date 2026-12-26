// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranBolt

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmodultimate.client.model.ModelBase;
import com.flansmodultimate.client.render.EnumRenderPass;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.jetbrains.annotations.NotNull;

public class ModelUmbaranBolt extends ModelBase //Same as Filename
{
	int textureX = 64;
	int textureY = 32;

	private final ModelRendererTurbo[] boltModel;

	public ModelUmbaranBolt() //Same as Filename
	{
		boltModel = new ModelRendererTurbo[12];
		boltModel[0] = new ModelRendererTurbo(this, 54, 0, textureX, textureY); // Core
		boltModel[1] = new ModelRendererTurbo(this, 54, 0, textureX, textureY); // Core
		boltModel[2] = new ModelRendererTurbo(this, 54, 0, textureX, textureY); // Core
		boltModel[3] = new ModelRendererTurbo(this, 48, 0, textureX, textureY); // Core
		boltModel[4] = new ModelRendererTurbo(this, 48, 0, textureX, textureY); // Core
		boltModel[5] = new ModelRendererTurbo(this, 48, 0, textureX, textureY); // Core
		boltModel[6] = new ModelRendererTurbo(this, 54, 8, textureX, textureY); // Core
		boltModel[7] = new ModelRendererTurbo(this, 54, 8, textureX, textureY); // Core
		boltModel[8] = new ModelRendererTurbo(this, 54, 8, textureX, textureY); // Core
		boltModel[9] = new ModelRendererTurbo(this, 16, 0, textureX, textureY); // Halo
		boltModel[10] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Halo
		boltModel[11] = new ModelRendererTurbo(this, 32, 0, textureX, textureY); // Halo

		boltModel[0].addShapeBox(-0.95F, -19F, -0.399F, 2, 7, 1, 0F, -0.65F, 0F, -0.273F, -0.75F, 0F, -0.273F, -0.75F, 0F, -0.475F, -0.65F, 0F, -0.475F, 0F, -1F, 0F, -0.1F, -1F, 0F, -0.1F, -1F, -0.202F, 0F, -1F, -0.202F); // Core
		boltModel[0].setRotationPoint(0F, 0F, 0F);
		boltModel[0].glow = true;

		boltModel[1].addShapeBox(-0.95F, -19F, -0.95F, 2, 7, 1, 0F, -0.824F, 0F, -0.65F, -0.924F, 0F, -0.65F, -0.75F, 0F, -0.176F, -0.65F, 0F, -0.176F, -0.551F, -1F, 0F, -0.651F, -1F, 0F, -0.1F, -1F, -0.449F, 0F, -1F, -0.449F); // Core
		boltModel[1].setRotationPoint(0F, 0F, 0F);
		boltModel[1].glow = true;

		boltModel[2].addShapeBox(-0.95F, -19F, 0.126F, 2, 7, 1, 0F, -0.65F, 0F, 0F, -0.75F, 0F, 0F, -0.924F, 0F, -0.826F, -0.824F, 0F, -0.826F, 0F, -1F, -0.273F, -0.1F, -1F, -0.273F, -0.651F, -1F, -0.176F, -0.551F, -1F, -0.176F); // Core
		boltModel[2].setRotationPoint(0F, 0F, 0F);
		boltModel[2].glow = true;

		boltModel[3].addShapeBox(-0.95F, -13F, -0.399F, 2, 23, 1, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -0.202F, 0F, 0F, -0.202F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -0.202F, 0F, 0F, -0.202F); // Core
		boltModel[3].setRotationPoint(0F, 0F, 0F);
		boltModel[3].glow = true;

		boltModel[4].addShapeBox(-0.95F, -13F, -0.95F, 2, 23, 1, 0F, -0.551F, 0F, 0F, -0.651F, 0F, 0F, -0.1F, 0F, -0.449F, 0F, 0F, -0.449F, -0.551F, 0F, 0F, -0.651F, 0F, 0F, -0.1F, 0F, -0.449F, 0F, 0F, -0.449F); // Core
		boltModel[4].setRotationPoint(0F, 0F, 0F);
		boltModel[4].glow = true;

		boltModel[5].addShapeBox(-0.95F, -13F, 0.399F, 2, 23, 1, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.651F, 0F, -0.449F, -0.551F, 0F, -0.449F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.651F, 0F, -0.449F, -0.551F, 0F, -0.449F); // Core
		boltModel[5].setRotationPoint(0F, 0F, 0F);
		boltModel[5].glow = true;

		boltModel[6].addShapeBox(-0.95F, 10F, -0.399F, 2, 7, 1, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -0.202F, 0F, 0F, -0.202F, -0.75F, -1F, -0.315F, -0.85F, -1F, -0.315F, -0.85F, -1F, -0.517F, -0.75F, -1F, -0.517F); // Core
		boltModel[6].setRotationPoint(0F, 0F, 0F);
		boltModel[6].glow = true;

		boltModel[7].addShapeBox(-0.95F, 10F, -0.95F, 2, 7, 1, 0F, -0.551F, 0F, 0F, -0.651F, 0F, 0F, -0.1F, 0F, -0.449F, 0F, 0F, -0.449F, -0.866F, -1F, -0.75F, -0.966F, -1F, -0.75F, -0.85F, -1F, -0.134F, -0.75F, -1F, -0.134F); // Core
		boltModel[7].setRotationPoint(0F, 0F, 0F);
		boltModel[7].glow = true;

		boltModel[8].addShapeBox(-0.95F, 10F, 0.084F, 2, 7, 1, 0F, 0F, 0F, -0.315F, -0.1F, 0F, -0.315F, -0.651F, 0F, -0.134F, -0.551F, 0F, -0.134F, -0.75F, -1F, 0F, -0.85F, -1F, 0F, -0.966F, -1F, -0.884F, -0.866F, -1F, -0.884F); // Core
		boltModel[8].setRotationPoint(0F, 0F, 0F);
		boltModel[8].glow = true;

		boltModel[9].addShapeBox(-1.9F, -24F, -1.9F, 4, 10, 4, 0F, -1.2F, 0F, -1.2F, -1.4F, 0F, -1.2F, -1.4F, 0F, -1.4F, -1.2F, 0F, -1.4F, 0F, -1F, 0F, -0.2F, -1F, 0F, -0.2F, -1F, -0.2F, 0F, -1F, -0.2F); // Halo
		boltModel[9].setRotationPoint(0F, 0F, 0F);
		boltModel[9].glowAdditive = true;

		boltModel[10].addShapeBox(-1.9F, -15F, -1.9F, 4, 27, 4, 0F, 0F, 0F, 0F, -0.2F, 0F, 0F, -0.2F, 0F, -0.2F, 0F, 0F, -0.2F, 0F, 0F, 0F, -0.2F, 0F, 0F, -0.2F, 0F, -0.2F, 0F, 0F, -0.2F); // Halo
		boltModel[10].setRotationPoint(0F, 0F, 0F);
		boltModel[10].glowAdditive = true;

		boltModel[11].addShapeBox(-1.9F, 12F, -1.9F, 4, 7, 4, 0F, 0F, 0F, 0F, -0.2F, 0F, 0F, -0.2F, 0F, -0.2F, 0F, 0F, -0.2F, -1.3F, -1F, -1.3F, -1.5F, -1F, -1.3F, -1.5F, -1F, -1.5F, -1.3F, -1F, -1.5F); // Halo
		boltModel[11].setRotationPoint(0F, 0F, 0F);
		boltModel[11].glowAdditive = true;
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
