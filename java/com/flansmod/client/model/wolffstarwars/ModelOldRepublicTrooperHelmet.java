// This file is for Flan's Flying Mod Version 4.0.x+

// Model: OldRepublicTrooperHelmet

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelOldRepublicTrooperHelmet extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelOldRepublicTrooperHelmet() //Same as Filename
	{
		headModel = new ModelRendererTurbo[48];
		headModel[0] = new ModelRendererTurbo(this, 108, 87, textureX, textureY); // Neck seal
		headModel[1] = new ModelRendererTurbo(this, 48, 53, textureX, textureY); // Face crown top
		headModel[2] = new ModelRendererTurbo(this, 48, 45, textureX, textureY); // Face crown
		headModel[3] = new ModelRendererTurbo(this, 0, 45, textureX, textureY); // Forehead
		headModel[4] = new ModelRendererTurbo(this, 92, 53, textureX, textureY); // Visor
		headModel[5] = new ModelRendererTurbo(this, 116, 59, textureX, textureY); // Visor stem
		headModel[6] = new ModelRendererTurbo(this, 82, 98, textureX, textureY); // Forehead patch
		headModel[7] = new ModelRendererTurbo(this, 92, 59, textureX, textureY); // Forehead bar
		headModel[8] = new ModelRendererTurbo(this, 14, 107, textureX, textureY); // Crown tab
		headModel[9] = new ModelRendererTurbo(this, 14, 107, textureX, textureY); // Crown tab
		headModel[10] = new ModelRendererTurbo(this, 98, 43, textureX, textureY); // Cheek plate
		headModel[11] = new ModelRendererTurbo(this, 0, 98, textureX, textureY); // Cheek plate
		headModel[12] = new ModelRendererTurbo(this, 98, 32, textureX, textureY); // Cheek plate lower
		headModel[13] = new ModelRendererTurbo(this, 82, 87, textureX, textureY); // Cheek plate lower
		headModel[14] = new ModelRendererTurbo(this, 34, 113, textureX, textureY); // Cheek stripe
		headModel[15] = new ModelRendererTurbo(this, 34, 113, textureX, textureY); // Cheek stripe
		headModel[16] = new ModelRendererTurbo(this, 26, 113, textureX, textureY); // Cheek stripe lower
		headModel[17] = new ModelRendererTurbo(this, 26, 113, textureX, textureY); // Cheek stripe lower
		headModel[18] = new ModelRendererTurbo(this, 26, 106, textureX, textureY); // Breather arch
		headModel[19] = new ModelRendererTurbo(this, 106, 98, textureX, textureY); // Breather base
		headModel[20] = new ModelRendererTurbo(this, 50, 106, textureX, textureY); // Breather snout top
		headModel[21] = new ModelRendererTurbo(this, 42, 87, textureX, textureY); // Breather snout
		headModel[22] = new ModelRendererTurbo(this, 64, 0, textureX, textureY); // Shell crown
		headModel[23] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shell side
		headModel[24] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Shell rear crown
		headModel[25] = new ModelRendererTurbo(this, 64, 19, textureX, textureY); // Shell rear side
		headModel[26] = new ModelRendererTurbo(this, 50, 32, textureX, textureY); // Shell tail crown
		headModel[27] = new ModelRendererTurbo(this, 0, 20, textureX, textureY); // Shell tail
		headModel[28] = new ModelRendererTurbo(this, 72, 106, textureX, textureY); // Tail marker
		headModel[29] = new ModelRendererTurbo(this, 72, 106, textureX, textureY); // Tail marker
		headModel[30] = new ModelRendererTurbo(this, 114, 27, textureX, textureY); // Shell marker
		headModel[31] = new ModelRendererTurbo(this, 114, 27, textureX, textureY); // Shell marker
		headModel[32] = new ModelRendererTurbo(this, 0, 54, textureX, textureY); // Ear flare
		headModel[33] = new ModelRendererTurbo(this, 42, 65, textureX, textureY); // Ear flare
		headModel[34] = new ModelRendererTurbo(this, 84, 65, textureX, textureY); // Ear flare lower
		headModel[35] = new ModelRendererTurbo(this, 0, 76, textureX, textureY); // Ear flare lower
		headModel[36] = new ModelRendererTurbo(this, 114, 19, textureX, textureY); // Side disc
		headModel[37] = new ModelRendererTurbo(this, 26, 98, textureX, textureY); // Side disc
		headModel[38] = new ModelRendererTurbo(this, 0, 107, textureX, textureY); // Side disc
		headModel[39] = new ModelRendererTurbo(this, 50, 20, textureX, textureY); // Side disc
		headModel[40] = new ModelRendererTurbo(this, 94, 107, textureX, textureY); // Side disc
		headModel[41] = new ModelRendererTurbo(this, 108, 107, textureX, textureY); // Side disc
		headModel[42] = new ModelRendererTurbo(this, 42, 113, textureX, textureY); // Side disc cap
		headModel[43] = new ModelRendererTurbo(this, 42, 113, textureX, textureY); // Side disc cap
		headModel[44] = new ModelRendererTurbo(this, 42, 113, textureX, textureY); // Side disc cap
		headModel[45] = new ModelRendererTurbo(this, 42, 113, textureX, textureY); // Side disc cap
		headModel[46] = new ModelRendererTurbo(this, 42, 113, textureX, textureY); // Side disc cap
		headModel[47] = new ModelRendererTurbo(this, 42, 113, textureX, textureY); // Side disc cap

		headModel[0].addShapeBox(-4.35F, -7.8F, -4.35F, 4, 4, 4, 0F, 0F, 0F, 0F, 4.7F, 0F, 0F, 4.7F, 0F, 4.7F, 0F, 0F, 4.7F, 0F, 3.85F, 0F, 4.7F, 3.85F, 0F, 4.7F, 3.85F, 4.7F, 0F, 3.85F, 4.7F); // Neck seal
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-3.4F, -10F, -3.95F, 14, 4, 8, 0F, -1F, 0F, -1.35F, -8.2F, 0F, -1.35F, -8.2F, 0F, -4.05F, -1F, 0F, -4.05F, 0F, -3.3F, 0F, -7.2F, -3.3F, 0F, -7.2F, -3.3F, -4.05F, 0F, -3.3F, -4.05F); // Face crown top
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-4.9F, -9.3F, -4.95F, 20, 4, 4, 0F, -1.5F, 0F, -1F, -11.7F, 0F, -1F, -11.45F, 0F, -2.35F, -1.25F, 0F, -2.35F, -1F, -2.8F, 0F, -11.2F, -2.8F, 0F, -10.2F, -2.8F, -2.35F, 0F, -2.8F, -2.35F); // Face crown
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-5F, -8.1F, -5.3F, 20, 5, 4, 0F, -1.1F, 0F, -0.35F, -11.1F, 0F, -0.35F, -10.1F, 0F, -2.8F, -0.1F, 0F, -2.8F, -1.05F, -2.6F, 0F, -11.05F, -2.6F, 0F, -10F, -2.6F, -2.8F, 0F, -2.6F, -2.8F); // Forehead
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-4.88F, -5.75F, -5.05F, 15, 3, 3, 0F, -1.03F, 0F, 0F, -6.27F, 0F, 0F, -5.24F, 0F, -2.05F, 0F, 0F, -2.05F, -1.08F, -1.15F, 0F, -6.32F, -1.15F, 0F, -5.27F, -1.15F, -2.05F, -0.03F, -1.15F, -2.05F); // Visor
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-0.95F, -4F, -5.09F, 4, 4, 2, 0F, 0F, 0F, 0F, -2.1F, 0F, 0F, -2.1F, 0F, -1.41F, 0F, 0F, -1.41F, 0F, -2.3F, 0F, -2.1F, -2.3F, 0F, -2.1F, -2.3F, -1.41F, 0F, -2.3F, -1.41F); // Visor stem
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-1.45F, -7.25F, -5.403F, 9, 5, 3, 0F, 0F, 0F, -0.229F, -6.1F, 0F, -0.229F, -6.1F, 0F, -2.171F, 0F, 0F, -2.171F, 0F, -3.43F, 0F, -6.1F, -3.43F, 0F, -6.1F, -3.43F, -2.171F, 0F, -3.43F, -2.171F); // Forehead patch
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(-1.45F, -8.05F, -5.138F, 9, 2, 3, 0F, -0.05F, 0F, -0.081F, -6.15F, 0F, -0.081F, -6.15F, 0F, -2.319F, -0.05F, 0F, -2.319F, 0F, -1.45F, 0F, -6.1F, -1.45F, 0F, -6.1F, -1.45F, -2.319F, 0F, -1.45F, -2.319F); // Forehead bar
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-1.72F, -9.25F, -4.613F, 2, 3, 4, 0F, -0.1F, 0F, -0.541F, -1.36F, 0F, -0.541F, -1.36F, 0F, -2.787F, -0.1F, 0F, -2.787F, 0F, -2.35F, 0F, -1.46F, -2.35F, 0F, -1.46F, -2.35F, -2.787F, 0F, -2.35F, -2.787F); // Crown tab
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(1.08F, -9.25F, -4.613F, 2, 3, 4, 0F, 0F, 0F, -0.541F, -1.46F, 0F, -0.541F, -1.46F, 0F, -2.787F, 0F, 0F, -2.787F, -0.1F, -2.35F, 0F, -1.36F, -2.35F, 0F, -1.36F, -2.35F, -2.787F, -0.1F, -2.35F, -2.787F); // Crown tab
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(-5F, -4.75F, -5.45F, 9, 5, 4, 0F, -1.05F, 0F, -0.2F, -5F, -0.6F, -0.05F, -5F, -0.6F, -2.85F, 0F, 0F, -2.6F, -1.4F, -2.95F, -0.2F, -4.42F, -2.95F, 0F, -4.42F, -2.95F, -2.85F, -0.4F, -2.95F, -2.6F); // Cheek plate
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(0.42F, -4.75F, -5.45F, 9, 5, 4, 0F, -0.58F, -0.6F, -0.05F, -5.47F, 0F, -0.2F, -4.42F, 0F, -2.6F, -0.58F, -0.6F, -2.85F, 0F, -2.95F, 0F, -5.82F, -2.95F, -0.2F, -4.82F, -2.95F, -2.6F, 0F, -2.95F, -2.85F); // Cheek plate
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(-4.6F, -2.7F, -5.45F, 9, 7, 4, 0F, -1F, 0F, -0.2F, -4.82F, 0F, 0F, -4.82F, 0F, -2.85F, 0F, 0F, -2.6F, -2F, -3.95F, -0.4F, -5F, -3.95F, -0.1F, -5F, -3.95F, -2.85F, -1.1F, -3.95F, -2.6F); // Cheek plate lower
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(0.42F, -2.7F, -5.45F, 9, 7, 4, 0F, 0F, 0F, 0F, -5.82F, 0F, -0.2F, -4.82F, 0F, -2.6F, 0F, 0F, -2.85F, -0.18F, -3.95F, -0.1F, -6.82F, -3.95F, -0.4F, -5.92F, -3.95F, -2.6F, -0.18F, -3.95F, -2.85F); // Cheek plate lower
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(-4.725F, -3.9F, -5.15F, 2, 3, 2, 0F, -0.514F, 0F, 0F, -0.886F, 0F, -0.5F, -1.4F, 0F, -1.1F, 0F, 0F, -1.4F, -0.725F, -1.8F, 0F, -0.675F, -1.8F, -0.5F, -1.175F, -1.8F, -1.1F, -0.225F, -1.8F, -1.4F); // Cheek stripe
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(3.4F, -3.9F, -5.15F, 2, 3, 2, 0F, -0.211F, 0F, -0.5F, -1.189F, 0F, 0F, -0.675F, 0F, -1.4F, -0.725F, 0F, -1.1F, 0F, -1.8F, -0.5F, -1.4F, -1.8F, 0F, -0.9F, -1.8F, -1.4F, -0.5F, -1.8F, -1.1F); // Cheek stripe
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(-4.5F, -2.7F, -5.15F, 2, 6, 2, 0F, -0.5F, 0F, 0F, -0.9F, 0F, -0.5F, -1.4F, 0F, -1.1F, 0F, 0F, -1.4F, -1.436F, -3.2F, -0.147F, 0.036F, -3.2F, -0.647F, -0.418F, -3.2F, -1.045F, -0.982F, -3.2F, -1.345F); // Cheek stripe lower
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(2.464F, -2.7F, -5.15F, 2, 6, 2, 0F, -0.936F, 0F, -0.5F, -0.464F, 0F, 0F, 0.036F, 0F, -1.4F, -1.436F, 0F, -1.1F, 0F, -3.2F, -0.647F, -1.4F, -3.2F, -0.147F, -0.946F, -3.2F, -1.345F, -0.454F, -3.2F, -1.045F); // Cheek stripe lower
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(-1.4F, -3.05F, -5.75F, 9, 4, 3, 0F, -0.7F, 0F, -0.25F, -6.9F, 0F, -0.25F, -6.9F, 0F, -2.15F, -0.7F, 0F, -2.15F, 0F, -3.15F, 0F, -6.2F, -3.15F, 0F, -6.2F, -3.15F, -2.15F, 0F, -3.15F, -2.15F); // Breather arch
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(-1.95F, -2.2F, -5.95F, 8, 6, 3, 0F, -0.55F, 0F, -0.2F, -4.65F, 0F, -0.2F, -4.65F, 0F, -1.65F, -0.55F, 0F, -1.65F, 0F, -3.3F, 0F, -4.1F, -3.3F, 0F, -4.1F, -3.3F, -1.65F, 0F, -3.3F, -1.65F); // Breather base
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(-1.05F, -2.55F, -6.25F, 7, 3, 4, 0F, -0.45F, 0F, -0.4F, -5.35F, 0F, -0.4F, -5.35F, 0F, -2.95F, -0.45F, 0F, -2.95F, 0F, -2.3F, 0F, -4.9F, -2.3F, 0F, -4.9F, -2.3F, -2.95F, 0F, -2.3F, -2.95F); // Breather snout top
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(-1.5F, -1.85F, -6.85F, 12, 11, 8, 0F, -0.45F, 0F, -0.6F, -9.45F, 0F, -0.6F, -9.45F, 0F, -6.35F, -0.45F, 0F, -6.35F, 0F, -8.45F, 0F, -9F, -8.45F, 0F, -9F, -8.45F, -6.15F, 0F, -8.45F, -6.15F); // Breather snout
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(-5.12F, -10.25F, -4.15F, 18, 6, 13, 0F, -2.52F, -0.05F, -0.4F, -10.28F, -0.05F, -0.4F, -10.13F, 0F, -5.85F, -2.37F, 0F, -5.85F, 0F, -4.1F, 0F, -7.76F, -4.1F, 0F, -7.76F, -4.2F, -5.85F, 0F, -4.2F, -5.85F); // Shell crown
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(-5.35F, -8.45F, -4.15F, 19, 7, 13, 0F, -0.23F, -0.1F, 0F, -8.53F, -0.1F, 0F, -8.53F, 0F, -5.85F, -0.23F, 0F, -5.85F, 0F, -3.1F, 0F, -8.3F, -3.1F, 0F, -8.3F, -3.05F, -5.85F, 0F, -3.05F, -5.85F); // Shell side
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(-5.12F, -10.25F, 3F, 18, 6, 6, 0F, -2.37F, 0F, 0F, -10.13F, 0F, 0F, -10.48F, -1.7F, -3.2F, -2.72F, -1.7F, -3.2F, 0F, -4.2F, 0F, -7.76F, -4.2F, 0F, -8.43F, -2.95F, -3.2F, -0.67F, -2.95F, -3.2F); // Shell rear crown
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(-5.35F, -8.45F, 3F, 19, 7, 6, 0F, -0.23F, 0F, 0F, -8.53F, 0F, 0F, -9.2F, -1.25F, -3.2F, -0.9F, -1.25F, -3.2F, 0F, -3.05F, 0F, -8.3F, -3.05F, 0F, -8.95F, -3F, -3.2F, -0.65F, -3F, -3.2F); // Shell rear side
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(-4.45F, -8.55F, 5.8F, 16, 5, 8, 0F, -2.05F, 0F, 0F, -9.15F, 0F, 0F, -10.05F, -3.1F, -5.4F, -2.95F, -3.1F, -5.4F, 0F, -3.65F, 0F, -7.1F, -3.65F, 0F, -9.25F, -1.5F, -5.4F, -2.15F, -1.5F, -5.4F); // Shell tail crown
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(-4.7F, -7.2F, 5.8F, 17, 5, 8, 0F, -0.25F, 0F, 0F, -7.85F, 0F, 0F, -10F, -2.15F, -5.4F, -2.4F, -2.15F, -5.4F, 0F, -2.25F, 0F, -7.6F, -2.25F, 0F, -9.9F, -2.25F, -5.4F, -2.3F, -2.25F, -5.4F); // Shell tail
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(-4.414F, -5.35F, 6.2F, 6, 2, 5, 0F, -0.08F, 0F, 0F, -4.586F, 0F, 0F, -3.286F, 0F, -4.1F, -0.859F, 0F, -4.1F, 0F, -1.35F, 0F, -4.586F, -1.35F, 0F, -3.286F, -1.35F, -4.1F, -0.779F, -1.35F, -4.1F); // Tail marker
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(1.7F, -5.35F, 6.2F, 6, 2, 5, 0F, -1.3F, 0F, 0F, -3.366F, 0F, 0F, -4.145F, 0F, -4.1F, 0F, 0F, -4.1F, -1.3F, -1.35F, 0F, -3.286F, -1.35F, 0F, -4.065F, -1.35F, -4.1F, 0F, -1.35F, -4.1F); // Tail marker
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(-2.35F, -10.35F, -3.82F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.4F, 0F, 0F, -1.4F, 0F, -2.08F, 0F, 0F, -2.08F, 0F, -1.65F, 0F, -1.4F, -1.65F, 0F, -1.4F, -1.65F, -2.08F, 0F, -1.65F, -2.08F); // Shell marker
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(1.75F, -10.35F, -3.82F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.4F, 0F, 0F, -1.4F, 0F, -2.08F, 0F, 0F, -2.08F, 0F, -1.65F, 0F, -1.4F, -1.65F, 0F, -1.4F, -1.65F, -2.08F, 0F, -1.65F, -2.08F); // Shell marker
		headModel[31].setRotationPoint(0F, 0F, 0F);

		headModel[32].addShapeBox(-6.2F, -4.6F, -3.6F, 4, 5, 17, 0F, -0.8F, 0F, 0F, -2.1F, 0F, 0F, -2F, 0F, -9.1F, -0.9F, 0F, -9.1F, 0F, -2.9F, 0F, -2.1F, -2.9F, 0F, -2F, -4.15F, -9.1F, -0.7F, -4.15F, -9.1F); // Ear flare
		headModel[32].setRotationPoint(0F, 0F, 0F);

		headModel[33].addShapeBox(4.2F, -4.6F, -3.6F, 4, 5, 17, 0F, -0.1F, 0F, 0F, -2.8F, 0F, 0F, -2.9F, 0F, -9.1F, 0F, 0F, -9.1F, -0.1F, -2.9F, 0F, -2F, -2.9F, 0F, -2.7F, -4.15F, -9.1F, 0F, -4.15F, -9.1F); // Ear flare
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(-6.2F, -3.75F, -3.6F, 4, 5, 17, 0F, 0F, -1.25F, 0F, -2.1F, -1.25F, 0F, -2F, 0F, -9.1F, -0.7F, 0F, -9.1F, -0.7F, -1.8F, -0.3F, -2.1F, -2F, -0.3F, -2F, -4.6F, -9.1F, -1F, -4.6F, -9.1F); // Ear flare lower
		headModel[34].setRotationPoint(0F, 0F, 0F);

		headModel[35].addShapeBox(4.2F, -3.75F, -3.6F, 4, 5, 17, 0F, -0.1F, -1.25F, 0F, -2F, -1.25F, 0F, -2.7F, 0F, -9.1F, 0F, 0F, -9.1F, -0.1F, -2F, -0.3F, -2.7F, -1.8F, -0.3F, -3F, -4.6F, -9.1F, 0F, -4.6F, -9.1F); // Ear flare lower
		headModel[35].setRotationPoint(0F, 0F, 0F);

		headModel[36].addShapeBox(-5.55F, -7.054F, -0.9F, 2, 3, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.992F, 0F, -1.45F, -1.992F, 0F, -1.45F, -1.992F, -2.6F, 0F, -1.992F, -2.6F); // Side disc
		headModel[36].setRotationPoint(0F, 0F, 0F);

		headModel[37].addShapeBox(-5.55F, -7.75F, -0.9F, 2, 2, 5, 0F, 0F, 0F, -0.696F, -1.45F, 0F, -0.696F, -1.45F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -1.304F, 0F, -1.45F, -1.304F, 0F, -1.45F, -1.304F, -2.6F, 0F, -1.304F, -2.6F); // Side disc
		headModel[37].setRotationPoint(0F, 0F, 0F);

		headModel[38].addShapeBox(-5.55F, -6.046F, -0.9F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.304F, -0.696F, -1.45F, -1.304F, -0.696F, -1.45F, -1.304F, -3.296F, 0F, -1.304F, -3.296F); // Side disc
		headModel[38].setRotationPoint(0F, 0F, 0F);

		headModel[39].addShapeBox(5F, -7.054F, -0.9F, 2, 3, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.992F, 0F, -1.45F, -1.992F, 0F, -1.45F, -1.992F, -2.6F, 0F, -1.992F, -2.6F); // Side disc
		headModel[39].setRotationPoint(0F, 0F, 0F);

		headModel[40].addShapeBox(5F, -7.75F, -0.9F, 2, 2, 5, 0F, 0F, 0F, -0.696F, -1.45F, 0F, -0.696F, -1.45F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -1.304F, 0F, -1.45F, -1.304F, 0F, -1.45F, -1.304F, -2.6F, 0F, -1.304F, -2.6F); // Side disc
		headModel[40].setRotationPoint(0F, 0F, 0F);

		headModel[41].addShapeBox(5F, -6.046F, -0.9F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.304F, -0.696F, -1.45F, -1.304F, -0.696F, -1.45F, -1.304F, -3.296F, 0F, -1.304F, -3.296F); // Side disc
		headModel[41].setRotationPoint(0F, 0F, 0F);

		headModel[42].addShapeBox(-5.73F, -6.865F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.37F, 0F, -0.67F, -1.37F, 0F, -0.67F, -1.37F, -1.5F, 0F, -1.37F, -1.5F); // Side disc cap
		headModel[42].setRotationPoint(0F, 0F, 0F);

		headModel[43].addShapeBox(-5.73F, -7.3F, -0.45F, 1, 2, 3, 0F, 0F, 0F, -0.435F, -0.67F, 0F, -0.435F, -0.67F, 0F, -1.935F, 0F, 0F, -1.935F, 0F, -1.565F, 0F, -0.67F, -1.565F, 0F, -0.67F, -1.565F, -1.5F, 0F, -1.565F, -1.5F); // Side disc cap
		headModel[43].setRotationPoint(0F, 0F, 0F);

		headModel[44].addShapeBox(-5.73F, -6.235F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.565F, -0.435F, -0.67F, -1.565F, -0.435F, -0.67F, -1.565F, -1.935F, 0F, -1.565F, -1.935F); // Side disc cap
		headModel[44].setRotationPoint(0F, 0F, 0F);

		headModel[45].addShapeBox(5.4F, -6.865F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.37F, 0F, -0.67F, -1.37F, 0F, -0.67F, -1.37F, -1.5F, 0F, -1.37F, -1.5F); // Side disc cap
		headModel[45].setRotationPoint(0F, 0F, 0F);

		headModel[46].addShapeBox(5.4F, -7.3F, -0.45F, 1, 2, 3, 0F, 0F, 0F, -0.435F, -0.67F, 0F, -0.435F, -0.67F, 0F, -1.935F, 0F, 0F, -1.935F, 0F, -1.565F, 0F, -0.67F, -1.565F, 0F, -0.67F, -1.565F, -1.5F, 0F, -1.565F, -1.5F); // Side disc cap
		headModel[46].setRotationPoint(0F, 0F, 0F);

		headModel[47].addShapeBox(5.4F, -6.235F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.565F, -0.435F, -0.67F, -1.565F, -0.435F, -0.67F, -1.565F, -1.935F, 0F, -1.565F, -1.935F); // Side disc cap
		headModel[47].setRotationPoint(0F, 0F, 0F);
	}
}
