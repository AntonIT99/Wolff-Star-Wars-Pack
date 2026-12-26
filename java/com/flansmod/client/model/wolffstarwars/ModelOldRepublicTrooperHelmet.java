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
		headModel = new ModelRendererTurbo[81];
		headModel[0] = new ModelRendererTurbo(this, 112, 17, textureX, textureY); // Neck seal
		headModel[1] = new ModelRendererTurbo(this, 44, 68, textureX, textureY); // Face crown top
		headModel[2] = new ModelRendererTurbo(this, 60, 17, textureX, textureY); // Face crown
		headModel[3] = new ModelRendererTurbo(this, 0, 44, textureX, textureY); // Forehead
		headModel[4] = new ModelRendererTurbo(this, 92, 60, textureX, textureY); // Mask eye band
		headModel[5] = new ModelRendererTurbo(this, 48, 52, textureX, textureY); // Mask cheeks
		headModel[6] = new ModelRendererTurbo(this, 46, 60, textureX, textureY); // Mask jaw
		headModel[7] = new ModelRendererTurbo(this, 0, 53, textureX, textureY); // Mask chin
		headModel[8] = new ModelRendererTurbo(this, 118, 9, textureX, textureY); // Mask side upper
		headModel[9] = new ModelRendererTurbo(this, 118, 9, textureX, textureY); // Mask side upper
		headModel[10] = new ModelRendererTurbo(this, 118, 0, textureX, textureY); // Mask side
		headModel[11] = new ModelRendererTurbo(this, 118, 0, textureX, textureY); // Mask side
		headModel[12] = new ModelRendererTurbo(this, 50, 18, textureX, textureY); // Mask side lower
		headModel[13] = new ModelRendererTurbo(this, 50, 18, textureX, textureY); // Mask side lower
		headModel[14] = new ModelRendererTurbo(this, 0, 75, textureX, textureY); // Visor
		headModel[15] = new ModelRendererTurbo(this, 106, 91, textureX, textureY); // Visor lower edge
		headModel[16] = new ModelRendererTurbo(this, 106, 91, textureX, textureY); // Visor lower edge
		headModel[17] = new ModelRendererTurbo(this, 120, 46, textureX, textureY); // Visor stem
		headModel[18] = new ModelRendererTurbo(this, 100, 38, textureX, textureY); // Forehead patch
		headModel[19] = new ModelRendererTurbo(this, 96, 46, textureX, textureY); // Forehead bar
		headModel[20] = new ModelRendererTurbo(this, 12, 100, textureX, textureY); // Crown tab
		headModel[21] = new ModelRendererTurbo(this, 12, 100, textureX, textureY); // Crown tab
		headModel[22] = new ModelRendererTurbo(this, 12, 100, textureX, textureY); // Mask stripe
		headModel[23] = new ModelRendererTurbo(this, 12, 100, textureX, textureY); // Mask stripe
		headModel[24] = new ModelRendererTurbo(this, 0, 100, textureX, textureY); // Mask stripe middle
		headModel[25] = new ModelRendererTurbo(this, 0, 100, textureX, textureY); // Mask stripe middle
		headModel[26] = new ModelRendererTurbo(this, 12, 100, textureX, textureY); // Mask stripe lower
		headModel[27] = new ModelRendererTurbo(this, 12, 100, textureX, textureY); // Mask stripe lower
		headModel[28] = new ModelRendererTurbo(this, 118, 56, textureX, textureY); // Mouth line top
		headModel[29] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Mouth line
		headModel[30] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Mouth line
		headModel[31] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Mouth line side
		headModel[32] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Mouth line side
		headModel[33] = new ModelRendererTurbo(this, 106, 86, textureX, textureY); // Breather arch top
		headModel[34] = new ModelRendererTurbo(this, 100, 33, textureX, textureY); // Breather arch
		headModel[35] = new ModelRendererTurbo(this, 100, 27, textureX, textureY); // Breather base
		headModel[36] = new ModelRendererTurbo(this, 84, 92, textureX, textureY); // Breather snout top
		headModel[37] = new ModelRendererTurbo(this, 84, 86, textureX, textureY); // Breather snout
		headModel[38] = new ModelRendererTurbo(this, 0, 62, textureX, textureY); // Breather vent
		headModel[39] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Shell crown
		headModel[40] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shell side
		headModel[41] = new ModelRendererTurbo(this, 48, 40, textureX, textureY); // Shell rear crown
		headModel[42] = new ModelRendererTurbo(this, 0, 18, textureX, textureY); // Shell rear side
		headModel[43] = new ModelRendererTurbo(this, 0, 31, textureX, textureY); // Shell tail crown
		headModel[44] = new ModelRendererTurbo(this, 50, 27, textureX, textureY); // Shell tail
		headModel[45] = new ModelRendererTurbo(this, 96, 51, textureX, textureY); // Tail marker
		headModel[46] = new ModelRendererTurbo(this, 96, 51, textureX, textureY); // Tail marker
		headModel[47] = new ModelRendererTurbo(this, 118, 51, textureX, textureY); // Shell marker
		headModel[48] = new ModelRendererTurbo(this, 118, 51, textureX, textureY); // Shell marker
		headModel[49] = new ModelRendererTurbo(this, 88, 68, textureX, textureY); // Pod hood
		headModel[50] = new ModelRendererTurbo(this, 88, 68, textureX, textureY); // Pod hood
		headModel[51] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Pod
		headModel[52] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Pod
		headModel[53] = new ModelRendererTurbo(this, 42, 80, textureX, textureY); // Pod lower
		headModel[54] = new ModelRendererTurbo(this, 42, 80, textureX, textureY); // Pod lower
		headModel[55] = new ModelRendererTurbo(this, 24, 100, textureX, textureY); // Pod brow
		headModel[56] = new ModelRendererTurbo(this, 24, 100, textureX, textureY); // Pod brow
		headModel[57] = new ModelRendererTurbo(this, 100, 92, textureX, textureY); // Pod rim
		headModel[58] = new ModelRendererTurbo(this, 100, 92, textureX, textureY); // Pod rim
		headModel[59] = new ModelRendererTurbo(this, 100, 92, textureX, textureY); // Pod rim corner
		headModel[60] = new ModelRendererTurbo(this, 100, 92, textureX, textureY); // Pod rim corner
		headModel[61] = new ModelRendererTurbo(this, 36, 106, textureX, textureY); // Pod rim lower
		headModel[62] = new ModelRendererTurbo(this, 36, 106, textureX, textureY); // Pod rim lower
		headModel[63] = new ModelRendererTurbo(this, 24, 105, textureX, textureY); // Pod bolt
		headModel[64] = new ModelRendererTurbo(this, 84, 105, textureX, textureY); // Pod bolt
		headModel[65] = new ModelRendererTurbo(this, 112, 105, textureX, textureY); // Pod bolt
		headModel[66] = new ModelRendererTurbo(this, 24, 105, textureX, textureY); // Pod bolt
		headModel[67] = new ModelRendererTurbo(this, 84, 105, textureX, textureY); // Pod bolt
		headModel[68] = new ModelRendererTurbo(this, 112, 105, textureX, textureY); // Pod bolt
		headModel[69] = new ModelRendererTurbo(this, 84, 97, textureX, textureY); // Side disc
		headModel[70] = new ModelRendererTurbo(this, 112, 98, textureX, textureY); // Side disc
		headModel[71] = new ModelRendererTurbo(this, 42, 99, textureX, textureY); // Side disc
		headModel[72] = new ModelRendererTurbo(this, 98, 98, textureX, textureY); // Side disc
		headModel[73] = new ModelRendererTurbo(this, 56, 99, textureX, textureY); // Side disc
		headModel[74] = new ModelRendererTurbo(this, 70, 99, textureX, textureY); // Side disc
		headModel[75] = new ModelRendererTurbo(this, 46, 106, textureX, textureY); // Side disc cap
		headModel[76] = new ModelRendererTurbo(this, 46, 106, textureX, textureY); // Side disc cap
		headModel[77] = new ModelRendererTurbo(this, 46, 106, textureX, textureY); // Side disc cap
		headModel[78] = new ModelRendererTurbo(this, 46, 106, textureX, textureY); // Side disc cap
		headModel[79] = new ModelRendererTurbo(this, 46, 106, textureX, textureY); // Side disc cap
		headModel[80] = new ModelRendererTurbo(this, 46, 106, textureX, textureY); // Side disc cap

		headModel[0].addShapeBox(-4.17F, -7.8F, -4.17F, 4, 4, 4, 0F, 0F, 0F, 0F, 4.34F, 0F, 0F, 4.34F, 0F, 4.47F, 0F, 0F, 4.47F, 0F, 3.85F, 0F, 4.34F, 3.85F, 0F, 4.34F, 3.85F, 4.47F, 0F, 3.85F, 4.47F); // Neck seal
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-3.4F, -10F, -3.95F, 14, 4, 8, 0F, -1F, 0F, -1.35F, -8.2F, 0F, -1.35F, -8.2F, 0F, -4.05F, -1F, 0F, -4.05F, 0F, -3.3F, 0F, -7.2F, -3.3F, 0F, -7.2F, -3.3F, -4.05F, 0F, -3.3F, -4.05F); // Face crown top
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-4.9F, -9.3F, -4.95F, 20, 4, 6, 0F, -1.5F, 0F, -1F, -11.7F, 0F, -1F, -11.45F, 0F, -3.45F, -1.25F, 0F, -3.45F, -1F, -2.8F, 0F, -11.2F, -2.8F, 0F, -10.2F, -2.8F, -3.45F, 0F, -2.8F, -3.45F); // Face crown
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-5F, -8.1F, -5.3F, 20, 5, 4, 0F, -1.1F, 0F, -0.35F, -11.1F, 0F, -0.35F, -10.1F, 0F, -2.8F, -0.1F, 0F, -2.8F, -1.05F, -2.6F, 0F, -11.05F, -2.6F, 0F, -10F, -2.6F, -2.8F, 0F, -2.6F, -2.8F); // Forehead
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-5F, -5.7F, -5.32F, 15, 3, 3, 0F, -1.05F, 0F, -0.02F, -6.05F, 0F, -0.02F, -5F, 0F, -1.78F, 0F, 0F, -1.78F, -1.1F, -1.6F, 0F, -6.1F, -1.6F, 0F, -5.18F, -1.6F, -1.78F, -0.18F, -1.6F, -1.78F); // Mask eye band
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-4.82F, -4.3F, -5.4F, 20, 4, 4, 0F, -0.92F, 0F, -0.08F, -11.28F, 0F, -0.08F, -10.36F, 0F, -2.7F, 0F, 0F, -2.7F, -1.12F, -2.3F, 0F, -11.48F, -2.3F, 0F, -10.58F, -2.3F, -2.7F, -0.22F, -2.3F, -2.7F); // Mask cheeks
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-4.6F, -2.6F, -5.4F, 19, 4, 4, 0F, -0.9F, 0F, 0F, -10.7F, 0F, 0F, -9.8F, 0F, -2.7F, 0F, 0F, -2.7F, -1.4F, -2.3F, 0F, -11.2F, -2.3F, 0F, -9.95F, -2.3F, -2.7F, -0.15F, -2.3F, -2.7F); // Mask jaw
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(-4.45F, -0.9F, -5.4F, 18, 4, 5, 0F, -1.25F, 0F, 0F, -10.35F, 0F, 0F, -9.1F, 0F, -3.7F, 0F, 0F, -3.7F, -2.15F, -2.65F, -0.2F, -11.25F, -2.65F, -0.2F, -9.35F, -2.65F, -3.7F, -0.25F, -2.65F, -3.7F); // Mask chin
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-5F, -8.1F, -4.1F, 2, 5, 3, 0F, -0.1F, 0F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -1.3F, -0.1F, 0F, -1.3F, 0F, -2.6F, 0F, -0.9F, -2.6F, 0F, -0.9F, -2.6F, -1.3F, 0F, -2.6F, -1.3F); // Mask side upper
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(3.9F, -8.1F, -4.1F, 2, 5, 3, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -2.6F, 0F, -0.9F, -2.6F, 0F, -0.9F, -2.6F, -1.3F, 0F, -2.6F, -1.3F); // Mask side upper
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(-5F, -5.7F, -4.1F, 2, 6, 3, 0F, 0F, 0F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -1.3F, 0F, 0F, -1.3F, -0.4F, -2.9F, 0F, -0.9F, -2.9F, 0F, -0.9F, -2.9F, -1.3F, -0.4F, -2.9F, -1.3F); // Mask side
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(3.9F, -5.7F, -4.1F, 2, 6, 3, 0F, 0F, 0F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -2.9F, 0F, -1.3F, -2.9F, 0F, -1.3F, -2.9F, -1.3F, 0F, -2.9F, -1.3F); // Mask side
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(-4.6F, -2.6F, -4.1F, 2, 6, 3, 0F, 0F, 0F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -1.3F, 0F, 0F, -1.3F, -0.372F, -3.1F, 0F, -1.3F, -3.1F, 0F, -1.3F, -3.1F, -1.3F, -0.372F, -3.1F, -1.3F); // Mask side lower
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(3.9F, -2.6F, -4.1F, 2, 6, 3, 0F, 0F, 0F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -3.1F, 0F, -1.672F, -3.1F, 0F, -1.672F, -3.1F, -1.3F, 0F, -3.1F, -1.3F); // Mask side lower
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(-4.66F, -5.68F, -5.4F, 19, 2, 3, 0F, -0.69F, 0F, -0.01F, -10.37F, 0F, -0.01F, -9.68F, 0F, -2.2F, 0F, 0F, -2.2F, -0.76F, -1.12F, 0F, -10.44F, -1.12F, 0F, -9.84F, -1.12F, -2.2F, -0.16F, -1.12F, -2.2F); // Visor
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(-3.9F, -4.8F, -5.4F, 8, 6, 1, 0F, 0F, 0F, 0F, -4.1F, 0F, 0F, -4.1F, 0F, -0.6F, 0F, 0F, -0.6F, -2.9F, -5.45F, 0F, -4.1F, -5.45F, 0F, -4.1F, -5.45F, -0.6F, -2.9F, -5.45F, -0.6F); // Visor lower edge
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(0F, -4.8F, -5.4F, 8, 6, 1, 0F, 0F, 0F, 0F, -4.1F, 0F, 0F, -4.1F, 0F, -0.6F, 0F, 0F, -0.6F, 0F, -5.45F, 0F, -7F, -5.45F, 0F, -7F, -5.45F, -0.6F, 0F, -5.45F, -0.6F); // Visor lower edge
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(-0.62F, -4.25F, -5.47F, 3, 4, 1, 0F, 0F, 0F, -0.07F, -1.76F, 0F, -0.07F, -1.76F, 0F, -0.53F, 0F, 0F, -0.53F, -0.26F, -2.35F, 0F, -2.02F, -2.35F, 0F, -2.02F, -2.35F, -0.53F, -0.26F, -2.35F, -0.53F); // Visor stem
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(-1.45F, -7.25F, -5.403F, 9, 5, 3, 0F, 0F, 0F, -0.229F, -6.1F, 0F, -0.229F, -6.1F, 0F, -2.171F, 0F, 0F, -2.171F, 0F, -3.43F, 0F, -6.1F, -3.43F, 0F, -6.1F, -3.43F, -2.171F, 0F, -3.43F, -2.171F); // Forehead patch
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(-1.45F, -8.05F, -5.138F, 9, 2, 3, 0F, -0.05F, 0F, -0.081F, -6.15F, 0F, -0.081F, -6.15F, 0F, -2.319F, -0.05F, 0F, -2.319F, 0F, -1.45F, 0F, -6.1F, -1.45F, 0F, -6.1F, -1.45F, -2.319F, 0F, -1.45F, -2.319F); // Forehead bar
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(-1.72F, -9.25F, -4.613F, 2, 3, 4, 0F, -0.1F, 0F, -0.541F, -1.36F, 0F, -0.541F, -1.36F, 0F, -2.787F, -0.1F, 0F, -2.787F, 0F, -2.35F, 0F, -1.46F, -2.35F, 0F, -1.46F, -2.35F, -2.787F, 0F, -2.35F, -2.787F); // Crown tab
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(1.08F, -9.25F, -4.613F, 2, 3, 4, 0F, 0F, 0F, -0.541F, -1.46F, 0F, -0.541F, -1.46F, 0F, -2.787F, 0F, 0F, -2.787F, -0.1F, -2.35F, 0F, -1.36F, -2.35F, 0F, -1.36F, -2.35F, -2.787F, -0.1F, -2.35F, -2.787F); // Crown tab
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(-4.915F, -3.95F, -4.656F, 2, 3, 4, 0F, 0F, 0F, -0.656F, -1.687F, 0F, -0.02F, -1.085F, 0F, -2.294F, -0.02F, 0F, -2.294F, -0.175F, -1.65F, -0.656F, -1.517F, -1.65F, 0F, -1.085F, -1.65F, -2.294F, -0.195F, -1.65F, -2.294F); // Mask stripe
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(4F, -3.95F, -4.656F, 2, 3, 4, 0F, -0.602F, 0F, -0.02F, -1.085F, 0F, -0.656F, -1.105F, 0F, -2.294F, 0F, 0F, -2.294F, -0.432F, -1.65F, 0F, -1.26F, -1.65F, -0.656F, -1.28F, -1.65F, -2.294F, 0F, -1.65F, -2.294F); // Mask stripe
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(-4.74F, -2.6F, -4.656F, 2, 4, 4, 0F, 0F, 0F, -0.656F, -1.692F, 0F, 0F, -1.26F, 0F, -2.294F, -0.02F, 0F, -2.294F, -0.15F, -2.3F, -0.656F, -1.43F, -2.3F, 0F, -1.26F, -2.3F, -2.294F, -0.17F, -2.3F, -2.294F); // Mask stripe middle
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(4F, -2.6F, -4.656F, 2, 4, 4, 0F, -0.432F, 0F, 0F, -1.26F, 0F, -0.656F, -1.28F, 0F, -2.294F, 0F, 0F, -2.294F, -0.17F, -2.3F, 0F, -1.41F, -2.3F, -0.656F, -1.43F, -2.3F, -2.294F, 0F, -2.3F, -2.294F); // Mask stripe middle
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(-4.59F, -0.9F, -4.656F, 2, 3, 4, 0F, 0F, 0F, -0.656F, -1.58F, 0F, 0F, -1.41F, 0F, -2.294F, -0.02F, 0F, -2.294F, -0.204F, -1.9F, -0.656F, -1.207F, -1.9F, -0.052F, -1.41F, -1.9F, -2.294F, -0.224F, -1.9F, -2.294F); // Mask stripe lower
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(3.797F, -0.9F, -4.656F, 2, 3, 4, 0F, -0.373F, 0F, 0F, -1.207F, 0F, -0.656F, -1.227F, 0F, -2.294F, -0.203F, 0F, -2.294F, 0F, -1.9F, -0.052F, -1.411F, -1.9F, -0.656F, -1.431F, -1.9F, -2.294F, -0.203F, -1.9F, -2.294F); // Mask stripe lower
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(-0.8F, -3.36F, -5.5F, 4, 2, 1, 0F, 0F, 0F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.6F, 0F, 0F, -0.6F, 0F, -1.44F, 0F, -2.4F, -1.44F, 0F, -2.4F, -1.44F, -0.6F, 0F, -1.44F, -0.6F); // Mouth line top
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(-2.14F, -3.36F, -5.5F, 2, 4, 1, 0F, -1.34F, 0F, 0F, -0.66F, -0.56F, 0F, -0.66F, -0.56F, -0.6F, -1.34F, 0F, -0.6F, 0F, -3.06F, 0F, -1.46F, -2.79F, 0F, -1.46F, -2.79F, -0.6F, 0F, -3.06F, -0.6F); // Mouth line
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(0.8F, -3.36F, -5.5F, 2, 4, 1, 0F, 0F, -0.56F, 0F, -2F, 0F, 0F, -2F, 0F, -0.6F, 0F, -0.56F, -0.6F, -0.8F, -2.79F, 0F, -0.66F, -3.06F, 0F, -0.66F, -3.06F, -0.6F, -0.8F, -2.79F, -0.6F); // Mouth line
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(-2.6F, -2.42F, -5.5F, 2, 4, 1, 0F, -0.46F, 0F, 0F, -1F, -0.27F, 0F, -1F, -0.27F, -0.5F, -0.46F, 0F, -0.5F, 0F, -2.38F, 0F, -1.6F, -2.33F, 0F, -1.6F, -2.33F, -0.5F, 0F, -2.38F, -0.5F); // Mouth line side
		headModel[31].setRotationPoint(0F, 0F, 0F);

		headModel[32].addShapeBox(1.6F, -2.42F, -5.5F, 2, 4, 1, 0F, 0F, -0.27F, 0F, -1.46F, 0F, 0F, -1.46F, 0F, -0.5F, 0F, -0.27F, -0.5F, -0.6F, -2.33F, 0F, -1F, -2.38F, 0F, -1F, -2.38F, -0.5F, -0.6F, -2.33F, -0.5F); // Mouth line side
		headModel[32].setRotationPoint(0F, 0F, 0F);

		headModel[33].addShapeBox(-2F, -3F, -5.74F, 8, 3, 2, 0F, -1.2F, 0F, -0.19F, -5.2F, 0F, -0.19F, -4.9F, 0F, -1.36F, -0.9F, 0F, -1.36F, -0.3F, -2.3F, 0F, -4.3F, -2.3F, 0F, -4F, -2.3F, -1.36F, 0F, -2.3F, -1.36F); // Breather arch top
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(-2.55F, -2.3F, -5.98F, 11, 3, 2, 0F, -0.85F, 0F, -0.24F, -6.75F, 0F, -0.24F, -6.45F, 0F, -1.12F, -0.55F, 0F, -1.12F, -0.3F, -1.7F, 0F, -6.2F, -1.7F, 0F, -5.9F, -1.7F, -1.12F, 0F, -1.7F, -1.12F); // Breather arch
		headModel[34].setRotationPoint(0F, 0F, 0F);

		headModel[35].addShapeBox(-2.55F, -1F, -5.98F, 11, 4, 2, 0F, -0.3F, 0F, 0F, -6.2F, 0F, 0F, -5.9F, 0F, -1.12F, 0F, 0F, -1.12F, -0.6F, -2.45F, -0.03F, -6.5F, -2.45F, -0.03F, -6.2F, -2.45F, -1.12F, -0.3F, -2.45F, -1.12F); // Breather base
		headModel[35].setRotationPoint(0F, 0F, 0F);

		headModel[36].addShapeBox(-1.5F, -2.6F, -6.4F, 6, 3, 2, 0F, -0.9F, 0F, -0.58F, -3.9F, 0F, -0.58F, -3.6F, 0F, -1.2F, -0.6F, 0F, -1.2F, -0.3F, -2.35F, 0F, -3.3F, -2.35F, 0F, -3F, -2.35F, -1.2F, 0F, -2.35F, -1.2F); // Breather snout top
		headModel[36].setRotationPoint(0F, 0F, 0F);

		headModel[37].addShapeBox(-1.8F, -1.95F, -6.95F, 8, 3, 3, 0F, -0.6F, 0F, -0.55F, -5F, 0F, -0.55F, -4.7F, 0F, -1.65F, -0.3F, 0F, -1.65F, -0.3F, -2F, 0F, -4.7F, -2F, 0F, -4.4F, -2F, -1.65F, 0F, -2F, -1.65F); // Breather snout
		headModel[37].setRotationPoint(0F, 0F, 0F);

		headModel[38].addShapeBox(-1.9F, -0.95F, -6.95F, 16, 7, 6, 0F, -0.4F, 0F, 0F, -12.6F, 0F, 0F, -12.3F, 0F, -4.65F, -0.1F, 0F, -4.65F, -0.3F, -5.39F, -0.23F, -12.5F, -5.39F, -0.23F, -12.2F, -5.39F, -4.65F, 0F, -5.39F, -4.65F); // Breather vent
		headModel[38].setRotationPoint(0F, 0F, 0F);

		headModel[39].addShapeBox(-5.12F, -10.25F, -3.25F, 18, 6, 11, 0F, -2.52F, -0.05F, -0.4F, -10.28F, -0.05F, -0.4F, -10.13F, 0F, -4.75F, -2.37F, 0F, -4.75F, 0F, -4.1F, 0F, -7.76F, -4.1F, 0F, -7.76F, -4.2F, -4.75F, 0F, -4.2F, -4.75F); // Shell crown
		headModel[39].setRotationPoint(0F, 0F, 0F);

		headModel[40].addShapeBox(-5.35F, -8.45F, -3.25F, 19, 7, 11, 0F, -0.23F, -0.1F, 0F, -8.53F, -0.1F, 0F, -8.53F, 0F, -4.75F, -0.23F, 0F, -4.75F, 0F, -3.1F, 0F, -8.3F, -3.1F, 0F, -8.3F, -3.05F, -4.75F, 0F, -3.05F, -4.75F); // Shell side
		headModel[40].setRotationPoint(0F, 0F, 0F);

		headModel[41].addShapeBox(-5.12F, -10.25F, 3F, 18, 6, 6, 0F, -2.37F, 0F, 0F, -10.13F, 0F, 0F, -10.48F, -1.7F, -3.2F, -2.72F, -1.7F, -3.2F, 0F, -4.2F, 0F, -7.76F, -4.2F, 0F, -8.43F, -2.95F, -3.2F, -0.67F, -2.95F, -3.2F); // Shell rear crown
		headModel[41].setRotationPoint(0F, 0F, 0F);

		headModel[42].addShapeBox(-5.35F, -8.45F, 3F, 19, 7, 6, 0F, -0.23F, 0F, 0F, -8.53F, 0F, 0F, -9.2F, -1.25F, -3.2F, -0.9F, -1.25F, -3.2F, 0F, -3.05F, 0F, -8.3F, -3.05F, 0F, -8.95F, -3F, -3.2F, -0.65F, -3F, -3.2F); // Shell rear side
		headModel[42].setRotationPoint(0F, 0F, 0F);

		headModel[43].addShapeBox(-4.45F, -8.55F, 5.8F, 16, 5, 8, 0F, -2.05F, 0F, 0F, -9.15F, 0F, 0F, -10.05F, -3.1F, -5.4F, -2.95F, -3.1F, -5.4F, 0F, -3.65F, 0F, -7.1F, -3.65F, 0F, -9.25F, -1.5F, -5.4F, -2.15F, -1.5F, -5.4F); // Shell tail crown
		headModel[43].setRotationPoint(0F, 0F, 0F);

		headModel[44].addShapeBox(-4.7F, -7.2F, 5.8F, 17, 5, 8, 0F, -0.25F, 0F, 0F, -7.85F, 0F, 0F, -10F, -2.15F, -5.4F, -2.4F, -2.15F, -5.4F, 0F, -2.25F, 0F, -7.6F, -2.25F, 0F, -9.9F, -2.25F, -5.4F, -2.3F, -2.25F, -5.4F); // Shell tail
		headModel[44].setRotationPoint(0F, 0F, 0F);

		headModel[45].addShapeBox(-4.414F, -5.35F, 6.2F, 6, 2, 5, 0F, -0.08F, 0F, 0F, -4.586F, 0F, 0F, -3.286F, 0F, -4.1F, -0.859F, 0F, -4.1F, 0F, -1.35F, 0F, -4.586F, -1.35F, 0F, -3.286F, -1.35F, -4.1F, -0.779F, -1.35F, -4.1F); // Tail marker
		headModel[45].setRotationPoint(0F, 0F, 0F);

		headModel[46].addShapeBox(1.7F, -5.35F, 6.2F, 6, 2, 5, 0F, -1.3F, 0F, 0F, -3.366F, 0F, 0F, -4.145F, 0F, -4.1F, 0F, 0F, -4.1F, -1.3F, -1.35F, 0F, -3.286F, -1.35F, 0F, -4.065F, -1.35F, -4.1F, 0F, -1.35F, -4.1F); // Tail marker
		headModel[46].setRotationPoint(0F, 0F, 0F);

		headModel[47].addShapeBox(-2.35F, -10.35F, -2.92F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.4F, 0F, 0F, -1.4F, 0F, -2.08F, 0F, 0F, -2.08F, 0F, -1.65F, 0F, -1.4F, -1.65F, 0F, -1.4F, -1.65F, -2.08F, 0F, -1.65F, -2.08F); // Shell marker
		headModel[47].setRotationPoint(0F, 0F, 0F);

		headModel[48].addShapeBox(1.75F, -10.35F, -2.92F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.4F, 0F, 0F, -1.4F, 0F, -2.08F, 0F, 0F, -2.08F, 0F, -1.65F, 0F, -1.4F, -1.65F, 0F, -1.4F, -1.65F, -2.08F, 0F, -1.65F, -2.08F); // Shell marker
		headModel[48].setRotationPoint(0F, 0F, 0F);

		headModel[49].addShapeBox(-6.05F, -4.8F, -2.95F, 4, 3, 15, 0F, -0.67F, 0F, 0F, -2.15F, 0F, 0F, -2.1F, -0.1F, -7.75F, -0.69F, -0.1F, -7.75F, 0F, -1.85F, 0F, -2.15F, -1.85F, 0F, -2.1F, -2.5F, -7.75F, -0.55F, -2.5F, -7.75F); // Pod hood
		headModel[49].setRotationPoint(0F, 0F, 0F);

		headModel[50].addShapeBox(4.15F, -4.8F, -2.95F, 4, 3, 15, 0F, -0.05F, 0F, 0F, -2.77F, 0F, 0F, -2.79F, -0.1F, -7.75F, 0F, -0.1F, -7.75F, -0.05F, -1.85F, 0F, -2.1F, -1.85F, 0F, -2.65F, -2.5F, -7.75F, 0F, -2.5F, -7.75F); // Pod hood
		headModel[50].setRotationPoint(0F, 0F, 0F);

		headModel[51].addShapeBox(-6.25F, -4.3F, -2.95F, 5, 4, 16, 0F, -0.2F, -0.65F, 0F, -2.95F, -0.65F, 0F, -2.9F, 0F, -8.75F, -0.75F, 0F, -8.75F, 0F, -1.7F, 0F, -2.95F, -1.7F, 0F, -2.9F, -3.55F, -8.75F, -0.75F, -3.55F, -8.75F); // Pod
		headModel[51].setRotationPoint(0F, 0F, 0F);

		headModel[52].addShapeBox(4.15F, -4.3F, -2.95F, 5, 4, 16, 0F, -0.05F, -0.65F, 0F, -3.1F, -0.65F, 0F, -3.65F, 0F, -8.75F, 0F, 0F, -8.75F, -0.05F, -1.7F, 0F, -2.9F, -1.7F, 0F, -3.65F, -3.55F, -8.75F, 0F, -3.55F, -8.75F); // Pod
		headModel[52].setRotationPoint(0F, 0F, 0F);

		headModel[53].addShapeBox(-6.25F, -3.85F, -2.95F, 5, 3, 16, 0F, 0F, -1.85F, 0F, -2.95F, -1.85F, 0F, -2.9F, 0F, -8.75F, -0.75F, 0F, -8.75F, -0.75F, -0.1F, 0F, -2.95F, -0.1F, 0F, -2.9F, -2.6F, -8.75F, -1.05F, -2.6F, -8.75F); // Pod lower
		headModel[53].setRotationPoint(0F, 0F, 0F);

		headModel[54].addShapeBox(4.15F, -3.85F, -2.95F, 5, 3, 16, 0F, -0.05F, -1.85F, 0F, -2.9F, -1.85F, 0F, -3.65F, 0F, -8.75F, 0F, 0F, -8.75F, -0.05F, -0.1F, 0F, -3.65F, -0.1F, 0F, -3.95F, -2.6F, -8.75F, 0F, -2.6F, -8.75F); // Pod lower
		headModel[54].setRotationPoint(0F, 0F, 0F);

		headModel[55].addShapeBox(-6.09F, -4.75F, -3.35F, 4, 3, 2, 0F, -0.67F, 0F, 0F, -2.66F, 0F, 0F, -2.66F, 0F, -1.3F, -0.67F, 0F, -1.3F, 0F, -1.95F, 0F, -2.66F, -1.95F, 0F, -2.66F, -1.95F, -1.3F, 0F, -1.95F, -1.3F); // Pod brow
		headModel[55].setRotationPoint(0F, 0F, 0F);

		headModel[56].addShapeBox(4.75F, -4.75F, -3.35F, 4, 3, 2, 0F, 0F, 0F, 0F, -3.33F, 0F, 0F, -3.33F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -1.95F, 0F, -2.66F, -1.95F, 0F, -2.66F, -1.95F, -1.3F, 0F, -1.95F, -1.3F); // Pod brow
		headModel[56].setRotationPoint(0F, 0F, 0F);

		headModel[57].addShapeBox(-6.29F, -3.7F, -3.35F, 1, 4, 2, 0F, -0.2F, 0F, 0F, -0.43F, 0F, 0F, -0.43F, 0F, -1.3F, -0.2F, 0F, -1.3F, 0F, -2.35F, 0F, -0.63F, -2.35F, 0F, -0.63F, -2.35F, -1.3F, 0F, -2.35F, -1.3F); // Pod rim
		headModel[57].setRotationPoint(0F, 0F, 0F);

		headModel[58].addShapeBox(5.72F, -3.7F, -3.35F, 1, 4, 2, 0F, 0F, 0F, 0F, -0.63F, 0F, 0F, -0.63F, 0F, -1.3F, 0F, 0F, -1.3F, -0.2F, -2.35F, 0F, -0.43F, -2.35F, 0F, -0.43F, -2.35F, -1.3F, -0.2F, -2.35F, -1.3F); // Pod rim
		headModel[58].setRotationPoint(0F, 0F, 0F);

		headModel[59].addShapeBox(-6.29F, -2.05F, -3.35F, 1, 4, 2, 0F, 0F, 0F, 0F, -0.63F, 0F, 0F, -0.63F, 0F, -1.3F, 0F, 0F, -1.3F, -0.75F, -2.85F, 0F, -0.01F, -3.17F, 0F, -0.01F, -3.17F, -1.3F, -0.75F, -2.85F, -1.3F); // Pod rim corner
		headModel[59].setRotationPoint(0F, 0F, 0F);

		headModel[60].addShapeBox(5.3F, -2.05F, -3.35F, 1, 4, 2, 0F, -0.62F, 0F, 0F, -0.01F, 0F, 0F, -0.01F, 0F, -1.3F, -0.62F, 0F, -1.3F, 0F, -3.17F, 0F, -0.76F, -2.85F, 0F, -0.76F, -2.85F, -1.3F, 0F, -3.17F, -1.3F); // Pod rim corner
		headModel[60].setRotationPoint(0F, 0F, 0F);

		headModel[61].addShapeBox(-5.54F, -1.22F, -3.35F, 3, 1, 2, 0F, -0.24F, 0F, 0F, -1.96F, 0F, 0F, -1.96F, 0F, -1.3F, -0.24F, 0F, -1.3F, 0F, -0.68F, 0F, -1.96F, -0.68F, 0F, -1.96F, -0.68F, -1.3F, 0F, -0.68F, -1.3F); // Pod rim lower
		headModel[61].setRotationPoint(0F, 0F, 0F);

		headModel[62].addShapeBox(4.5F, -1.22F, -3.35F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.2F, 0F, 0F, -2.2F, 0F, -1.3F, 0F, 0F, -1.3F, 0F, -0.68F, 0F, -1.96F, -0.68F, 0F, -1.96F, -0.68F, -1.3F, 0F, -0.68F, -1.3F); // Pod rim lower
		headModel[62].setRotationPoint(0F, 0F, 0F);

		headModel[63].addShapeBox(-5.85F, -3.02F, -3.2F, 4, 2, 2, 0F, -0.336F, 0F, 0F, -3.176F, 0F, 0F, -3.176F, 0F, -1.55F, -0.336F, 0F, -1.55F, 0F, -1.64F, 0F, -2.84F, -1.64F, 0F, -2.84F, -1.64F, -1.55F, 0F, -1.64F, -1.55F); // Pod bolt
		headModel[63].setRotationPoint(0F, 0F, 0F);

		headModel[64].addShapeBox(-5.85F, -2.66F, -3.2F, 4, 2, 2, 0F, 0F, 0F, 0F, -2.84F, 0F, 0F, -2.84F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -1.48F, 0F, -2.84F, -1.48F, 0F, -2.84F, -1.48F, -1.55F, 0F, -1.48F, -1.55F); // Pod bolt
		headModel[64].setRotationPoint(0F, 0F, 0F);

		headModel[65].addShapeBox(-5.85F, -2.14F, -3.2F, 4, 2, 2, 0F, 0F, 0F, 0F, -2.84F, 0F, 0F, -2.84F, 0F, -1.55F, 0F, 0F, -1.55F, -0.336F, -1.64F, 0F, -3.176F, -1.64F, 0F, -3.176F, -1.64F, -1.55F, -0.336F, -1.64F, -1.55F); // Pod bolt
		headModel[65].setRotationPoint(0F, 0F, 0F);

		headModel[66].addShapeBox(4.69F, -3.02F, -3.2F, 4, 2, 2, 0F, -0.336F, 0F, 0F, -3.176F, 0F, 0F, -3.176F, 0F, -1.55F, -0.336F, 0F, -1.55F, 0F, -1.64F, 0F, -2.84F, -1.64F, 0F, -2.84F, -1.64F, -1.55F, 0F, -1.64F, -1.55F); // Pod bolt
		headModel[66].setRotationPoint(0F, 0F, 0F);

		headModel[67].addShapeBox(4.69F, -2.66F, -3.2F, 4, 2, 2, 0F, 0F, 0F, 0F, -2.84F, 0F, 0F, -2.84F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -1.48F, 0F, -2.84F, -1.48F, 0F, -2.84F, -1.48F, -1.55F, 0F, -1.48F, -1.55F); // Pod bolt
		headModel[67].setRotationPoint(0F, 0F, 0F);

		headModel[68].addShapeBox(4.69F, -2.14F, -3.2F, 4, 2, 2, 0F, 0F, 0F, 0F, -2.84F, 0F, 0F, -2.84F, 0F, -1.55F, 0F, 0F, -1.55F, -0.336F, -1.64F, 0F, -3.176F, -1.64F, 0F, -3.176F, -1.64F, -1.55F, -0.336F, -1.64F, -1.55F); // Pod bolt
		headModel[68].setRotationPoint(0F, 0F, 0F);

		headModel[69].addShapeBox(-5.55F, -7.054F, -0.9F, 2, 3, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.992F, 0F, -1.45F, -1.992F, 0F, -1.45F, -1.992F, -2.6F, 0F, -1.992F, -2.6F); // Side disc
		headModel[69].setRotationPoint(0F, 0F, 0F);

		headModel[70].addShapeBox(-5.55F, -7.75F, -0.9F, 2, 2, 5, 0F, 0F, 0F, -0.696F, -1.45F, 0F, -0.696F, -1.45F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -1.304F, 0F, -1.45F, -1.304F, 0F, -1.45F, -1.304F, -2.6F, 0F, -1.304F, -2.6F); // Side disc
		headModel[70].setRotationPoint(0F, 0F, 0F);

		headModel[71].addShapeBox(-5.55F, -6.046F, -0.9F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.304F, -0.696F, -1.45F, -1.304F, -0.696F, -1.45F, -1.304F, -3.296F, 0F, -1.304F, -3.296F); // Side disc
		headModel[71].setRotationPoint(0F, 0F, 0F);

		headModel[72].addShapeBox(5F, -7.054F, -0.9F, 2, 3, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.992F, 0F, -1.45F, -1.992F, 0F, -1.45F, -1.992F, -2.6F, 0F, -1.992F, -2.6F); // Side disc
		headModel[72].setRotationPoint(0F, 0F, 0F);

		headModel[73].addShapeBox(5F, -7.75F, -0.9F, 2, 2, 5, 0F, 0F, 0F, -0.696F, -1.45F, 0F, -0.696F, -1.45F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -1.304F, 0F, -1.45F, -1.304F, 0F, -1.45F, -1.304F, -2.6F, 0F, -1.304F, -2.6F); // Side disc
		headModel[73].setRotationPoint(0F, 0F, 0F);

		headModel[74].addShapeBox(5F, -6.046F, -0.9F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -1.304F, -0.696F, -1.45F, -1.304F, -0.696F, -1.45F, -1.304F, -3.296F, 0F, -1.304F, -3.296F); // Side disc
		headModel[74].setRotationPoint(0F, 0F, 0F);

		headModel[75].addShapeBox(-5.73F, -6.865F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.37F, 0F, -0.67F, -1.37F, 0F, -0.67F, -1.37F, -1.5F, 0F, -1.37F, -1.5F); // Side disc cap
		headModel[75].setRotationPoint(0F, 0F, 0F);

		headModel[76].addShapeBox(-5.73F, -7.3F, -0.45F, 1, 2, 3, 0F, 0F, 0F, -0.435F, -0.67F, 0F, -0.435F, -0.67F, 0F, -1.935F, 0F, 0F, -1.935F, 0F, -1.565F, 0F, -0.67F, -1.565F, 0F, -0.67F, -1.565F, -1.5F, 0F, -1.565F, -1.5F); // Side disc cap
		headModel[76].setRotationPoint(0F, 0F, 0F);

		headModel[77].addShapeBox(-5.73F, -6.235F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.565F, -0.435F, -0.67F, -1.565F, -0.435F, -0.67F, -1.565F, -1.935F, 0F, -1.565F, -1.935F); // Side disc cap
		headModel[77].setRotationPoint(0F, 0F, 0F);

		headModel[78].addShapeBox(5.4F, -6.865F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.37F, 0F, -0.67F, -1.37F, 0F, -0.67F, -1.37F, -1.5F, 0F, -1.37F, -1.5F); // Side disc cap
		headModel[78].setRotationPoint(0F, 0F, 0F);

		headModel[79].addShapeBox(5.4F, -7.3F, -0.45F, 1, 2, 3, 0F, 0F, 0F, -0.435F, -0.67F, 0F, -0.435F, -0.67F, 0F, -1.935F, 0F, 0F, -1.935F, 0F, -1.565F, 0F, -0.67F, -1.565F, 0F, -0.67F, -1.565F, -1.5F, 0F, -1.565F, -1.5F); // Side disc cap
		headModel[79].setRotationPoint(0F, 0F, 0F);

		headModel[80].addShapeBox(5.4F, -6.235F, -0.45F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.67F, 0F, 0F, -0.67F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.565F, -0.435F, -0.67F, -1.565F, -0.435F, -0.67F, -1.565F, -1.935F, 0F, -1.565F, -1.935F); // Side disc cap
		headModel[80].setRotationPoint(0F, 0F, 0F);
	}
}
