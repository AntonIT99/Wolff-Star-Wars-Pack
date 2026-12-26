// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthMalgusChestplate

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthMalgusChestplate extends ModelCustomArmour //Same as Filename
{
	int textureX = 256;
	int textureY = 256;

	public ModelDarthMalgusChestplate() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[63];
		bodyModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Suit
		bodyModel[1] = new ModelRendererTurbo(this, 110, 133, textureX, textureY); // Breast
		bodyModel[2] = new ModelRendererTurbo(this, 58, 151, textureX, textureY); // Breast lower
		bodyModel[3] = new ModelRendererTurbo(this, 238, 110, textureX, textureY); // Black panel
		bodyModel[4] = new ModelRendererTurbo(this, 226, 226, textureX, textureY); // Black panel
		bodyModel[5] = new ModelRendererTurbo(this, 140, 233, textureX, textureY); // Black panel lower
		bodyModel[6] = new ModelRendererTurbo(this, 158, 233, textureX, textureY); // Black panel lower
		bodyModel[7] = new ModelRendererTurbo(this, 0, 102, textureX, textureY); // Life support plate
		bodyModel[8] = new ModelRendererTurbo(this, 132, 197, textureX, textureY); // Dial
		bodyModel[9] = new ModelRendererTurbo(this, 176, 197, textureX, textureY); // Dial
		bodyModel[10] = new ModelRendererTurbo(this, 0, 199, textureX, textureY); // Dial
		bodyModel[11] = new ModelRendererTurbo(this, 220, 156, textureX, textureY); // Small dial
		bodyModel[12] = new ModelRendererTurbo(this, 220, 197, textureX, textureY); // Small dial
		bodyModel[13] = new ModelRendererTurbo(this, 44, 199, textureX, textureY); // Small dial
		bodyModel[14] = new ModelRendererTurbo(this, 58, 135, textureX, textureY); // Lower dial
		bodyModel[15] = new ModelRendererTurbo(this, 210, 182, textureX, textureY); // Lower dial
		bodyModel[16] = new ModelRendererTurbo(this, 42, 184, textureX, textureY); // Lower dial
		bodyModel[17] = new ModelRendererTurbo(this, 192, 209, textureX, textureY); // Control unit
		bodyModel[18] = new ModelRendererTurbo(this, 244, 0, textureX, textureY); // Red light
		bodyModel[19] = new ModelRendererTurbo(this, 244, 0, textureX, textureY); // Red light
		bodyModel[20] = new ModelRendererTurbo(this, 48, 167, textureX, textureY); // Gorget
		bodyModel[21] = new ModelRendererTurbo(this, 100, 177, textureX, textureY); // Gorget
		bodyModel[22] = new ModelRendererTurbo(this, 0, 130, textureX, textureY); // Gorget light
		bodyModel[23] = new ModelRendererTurbo(this, 24, 130, textureX, textureY); // Gorget light
		bodyModel[24] = new ModelRendererTurbo(this, 224, 61, textureX, textureY); // Gorget clasp
		bodyModel[25] = new ModelRendererTurbo(this, 166, 41, textureX, textureY); // Waist
		bodyModel[26] = new ModelRendererTurbo(this, 78, 41, textureX, textureY); // Belt
		bodyModel[27] = new ModelRendererTurbo(this, 0, 211, textureX, textureY); // Belt box
		bodyModel[28] = new ModelRendererTurbo(this, 220, 211, textureX, textureY); // Belt box
		bodyModel[29] = new ModelRendererTurbo(this, 52, 241, textureX, textureY); // Belt stud
		bodyModel[30] = new ModelRendererTurbo(this, 224, 241, textureX, textureY); // Belt stud
		bodyModel[31] = new ModelRendererTurbo(this, 74, 242, textureX, textureY); // Belt stud
		bodyModel[32] = new ModelRendererTurbo(this, 24, 244, textureX, textureY); // Belt stud
		bodyModel[33] = new ModelRendererTurbo(this, 96, 245, textureX, textureY); // Belt stud
		bodyModel[34] = new ModelRendererTurbo(this, 118, 245, textureX, textureY); // Belt stud
		bodyModel[35] = new ModelRendererTurbo(this, 84, 194, textureX, textureY); // Belt plate
		bodyModel[36] = new ModelRendererTurbo(this, 54, 233, textureX, textureY); // Buckle
		bodyModel[37] = new ModelRendererTurbo(this, 152, 209, textureX, textureY); // Codpiece
		bodyModel[38] = new ModelRendererTurbo(this, 24, 226, textureX, textureY); // Codpiece tip
		bodyModel[39] = new ModelRendererTurbo(this, 182, 26, textureX, textureY); // Hood
		bodyModel[40] = new ModelRendererTurbo(this, 152, 182, textureX, textureY); // Hood fold
		bodyModel[41] = new ModelRendererTurbo(this, 80, 206, textureX, textureY); // Hood tip
		bodyModel[42] = new ModelRendererTurbo(this, 120, 63, textureX, textureY); // Hood on the shoulder
		bodyModel[43] = new ModelRendererTurbo(this, 0, 177, textureX, textureY); // Hood on the shoulder
		bodyModel[44] = new ModelRendererTurbo(this, 116, 209, textureX, textureY); // Cape lining
		bodyModel[45] = new ModelRendererTurbo(this, 178, 87, textureX, textureY); // Pauldron
		bodyModel[46] = new ModelRendererTurbo(this, 58, 89, textureX, textureY); // Pauldron
		bodyModel[47] = new ModelRendererTurbo(this, 224, 79, textureX, textureY); // Pauldron front
		bodyModel[48] = new ModelRendererTurbo(this, 100, 167, textureX, textureY); // Pauldron front
		bodyModel[49] = new ModelRendererTurbo(this, 88, 235, textureX, textureY); // Pauldron back
		bodyModel[50] = new ModelRendererTurbo(this, 24, 237, textureX, textureY); // Pauldron back
		bodyModel[51] = new ModelRendererTurbo(this, 178, 110, textureX, textureY); // Pauldron outer
		bodyModel[52] = new ModelRendererTurbo(this, 50, 112, textureX, textureY); // Pauldron outer
		bodyModel[53] = new ModelRendererTurbo(this, 116, 238, textureX, textureY); // Pauldron outer front
		bodyModel[54] = new ModelRendererTurbo(this, 176, 239, textureX, textureY); // Pauldron outer front
		bodyModel[55] = new ModelRendererTurbo(this, 200, 240, textureX, textureY); // Pauldron outer back
		bodyModel[56] = new ModelRendererTurbo(this, 0, 241, textureX, textureY); // Pauldron outer back
		bodyModel[57] = new ModelRendererTurbo(this, 166, 61, textureX, textureY); // Pauldron rim
		bodyModel[58] = new ModelRendererTurbo(this, 62, 63, textureX, textureY); // Pauldron rim
		bodyModel[59] = new ModelRendererTurbo(this, 28, 213, textureX, textureY); // Pauldron flap
		bodyModel[60] = new ModelRendererTurbo(this, 60, 220, textureX, textureY); // Pauldron flap
		bodyModel[61] = new ModelRendererTurbo(this, 220, 170, textureX, textureY); // Pauldron rear flap
		bodyModel[62] = new ModelRendererTurbo(this, 152, 221, textureX, textureY); // Pauldron rear flap

		bodyModel[0].addShapeBox(-4.08F, -0.02F, -2.2F, 25, 37, 14, 0F, 0F, 0F, 0F, -16.84F, 0F, 0F, -16.84F, 0F, -9.6F, 0F, 0F, -9.6F, 0F, -24.93F, 0F, -16.84F, -24.93F, 0F, -16.84F, -24.93F, -9.6F, 0F, -24.93F, -9.6F); // Suit
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-4.05F, -0.1F, -2.95F, 33, 13, 5, 0F, 0F, 0F, -0.55F, -24.9F, 0F, -0.55F, -24.9F, 0F, -3.85F, 0F, 0F, -3.85F, -0.1F, -9.8F, 0F, -25F, -9.8F, 0F, -25F, -9.8F, -3.85F, -0.1F, -9.8F, -3.85F); // Breast
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(-3.95F, 3.1F, -2.95F, 32, 11, 5, 0F, 0F, 0F, 0F, -24.1F, 0F, 0F, -24.1F, 0F, -3.85F, 0F, 0F, -3.85F, -1.65F, -9F, -0.55F, -25.75F, -9F, -0.55F, -25.75F, -9F, -3.85F, -1.65F, -9F, -3.85F); // Breast lower
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(-2.62F, 0.7F, -3.15F, 4, 10, 5, 0F, 0F, -0.05F, -0.404F, -3.1F, 0F, -0.412F, -3.1F, 0F, -3.95F, 0F, -0.05F, -3.95F, -0.12F, -7.6F, 0F, -3.04F, -7.6F, 0F, -3.04F, -7.6F, -3.95F, -0.12F, -7.6F, -3.95F); // Black panel
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(1.66F, 0.7F, -3.15F, 4, 10, 5, 0F, -0.06F, 0F, -0.412F, -3.04F, -0.05F, -0.404F, -3.04F, -0.05F, -3.95F, -0.06F, 0F, -3.95F, 0F, -7.6F, 0F, -3.16F, -7.6F, 0F, -3.16F, -7.6F, -3.95F, 0F, -7.6F, -3.95F); // Black panel
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(-2.5F, 3.1F, -3.15F, 4, 9, 5, 0F, 0F, 0F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -3.95F, 0F, 0F, -3.95F, -0.45F, -7.5F, -0.412F, -3.05F, -7.05F, -0.536F, -3.05F, -7.05F, -3.95F, -0.45F, -7.5F, -3.95F); // Black panel lower
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(1.55F, 3.1F, -3.15F, 4, 9, 5, 0F, -0.11F, 0F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -3.95F, -0.11F, 0F, -3.95F, 0F, -7.05F, -0.536F, -3.5F, -7.5F, -0.412F, -3.5F, -7.5F, -3.95F, 0F, -7.05F, -3.95F); // Black panel lower
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(-1.42F, 0.95F, -3.3F, 18, 21, 7, 0F, 0F, 0F, -0.3F, -15.16F, 0F, -0.3F, -15.16F, 0F, -5.9F, 0F, 0F, -5.9F, 0F, -17.6F, 0F, -15.16F, -17.6F, 0F, -15.16F, -17.6F, -5.9F, 0F, -17.6F, -5.9F); // Life support plate
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(-1.08F, 1.22F, -3.38F, 18, 8, 4, 0F, -0.626F, 0F, 0F, -16.466F, 0F, 0F, -16.466F, 0F, -3.62F, -0.626F, 0F, -3.62F, 0F, -7.374F, 0F, -15.84F, -7.374F, 0F, -15.84F, -7.374F, -3.62F, 0F, -7.374F, -3.62F); // Dial
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(-1.08F, 1.846F, -3.38F, 18, 8, 4, 0F, 0F, 0F, 0F, -15.84F, 0F, 0F, -15.84F, 0F, -3.62F, 0F, 0F, -3.62F, 0F, -7.092F, 0F, -15.84F, -7.092F, 0F, -15.84F, -7.092F, -3.62F, 0F, -7.092F, -3.62F); // Dial
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(-1.08F, 2.754F, -3.38F, 18, 8, 4, 0F, 0F, 0F, 0F, -15.84F, 0F, 0F, -15.84F, 0F, -3.62F, 0F, 0F, -3.62F, -0.626F, -7.374F, 0F, -16.466F, -7.374F, 0F, -16.466F, -7.374F, -3.62F, -0.626F, -7.374F, -3.62F); // Dial
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(-0.82F, 3.75F, -3.5F, 8, 4, 10, 0F, -0.29F, 0F, 0F, -7.29F, 0F, 0F, -7.29F, 0F, -8.8F, -0.29F, 0F, -8.8F, 0F, -3.71F, 0F, -7F, -3.71F, 0F, -7F, -3.71F, -8.8F, 0F, -3.71F, -8.8F); // Small dial
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(-0.82F, 4.04F, -3.5F, 8, 4, 10, 0F, 0F, 0F, 0F, -7F, 0F, 0F, -7F, 0F, -8.8F, 0F, 0F, -8.8F, 0F, -3.58F, 0F, -7F, -3.58F, 0F, -7F, -3.58F, -8.8F, 0F, -3.58F, -8.8F); // Small dial
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(-0.82F, 4.46F, -3.5F, 8, 4, 10, 0F, 0F, 0F, 0F, -7F, 0F, 0F, -7F, 0F, -8.8F, 0F, 0F, -8.8F, -0.29F, -3.71F, 0F, -7.29F, -3.71F, 0F, -7.29F, -3.71F, -8.8F, -0.29F, -3.71F, -8.8F); // Small dial
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(0.16F, 3.71F, -3.46F, 11, 5, 10, 0F, -0.371F, 0F, 0F, -10.091F, 0F, 0F, -10.091F, 0F, -8.84F, -0.371F, 0F, -8.84F, 0F, -4.629F, 0F, -9.72F, -4.629F, 0F, -9.72F, -4.629F, -8.84F, 0F, -4.629F, -8.84F); // Lower dial
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(0.16F, 4.081F, -3.46F, 11, 5, 10, 0F, 0F, 0F, 0F, -9.72F, 0F, 0F, -9.72F, 0F, -8.84F, 0F, 0F, -8.84F, 0F, -4.462F, 0F, -9.72F, -4.462F, 0F, -9.72F, -4.462F, -8.84F, 0F, -4.462F, -8.84F); // Lower dial
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(0.16F, 4.619F, -3.46F, 11, 5, 10, 0F, 0F, 0F, 0F, -9.72F, 0F, 0F, -9.72F, 0F, -8.84F, 0F, 0F, -8.84F, -0.371F, -4.629F, 0F, -10.091F, -4.629F, 0F, -10.091F, -4.629F, -8.84F, -0.371F, -4.629F, -8.84F); // Lower dial
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(-1.78F, 4.02F, -3.42F, 6, 7, 8, 0F, 0F, 0F, 0F, -5.04F, 0F, 0F, -5.04F, 0F, -6.78F, 0F, 0F, -6.78F, 0F, -5.97F, 0F, -5.04F, -5.97F, 0F, -5.04F, -5.97F, -6.78F, 0F, -5.97F, -6.78F); // Control unit
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(-1.68F, 4.12F, -3.5F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.52F, 0F, 0F, -2.52F, 0F, -1.8F, 0F, 0F, -1.8F, 0F, -2.66F, 0F, -2.52F, -2.66F, 0F, -2.52F, -2.66F, -1.8F, 0F, -2.66F, -1.8F); // Red light
		bodyModel[18].setRotationPoint(0F, 0F, 0F);
		bodyModel[18].glow = true;

		bodyModel[19].addShapeBox(-1.68F, 4.54F, -3.5F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.52F, 0F, 0F, -2.52F, 0F, -1.8F, 0F, 0F, -1.8F, 0F, -2.66F, 0F, -2.52F, -2.66F, 0F, -2.52F, -2.66F, -1.8F, 0F, -2.66F, -1.8F); // Red light
		bodyModel[19].setRotationPoint(0F, 0F, 0F);
		bodyModel[19].glow = true;

		bodyModel[20].addShapeBox(-3.75F, -0.2F, -4.2F, 16, 7, 10, 0F, 0F, 0F, -1.25F, -12.25F, -0.15F, 0F, -12.25F, -0.15F, -7.7F, 0F, 0F, -7.7F, -0.6F, -6.1F, -1.45F, -12.25F, -5.65F, -0.95F, -12.25F, -5.65F, -7.7F, -0.6F, -6.1F, -7.7F); // Gorget
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(0F, -0.2F, -4.2F, 16, 7, 10, 0F, 0F, -0.15F, 0F, -12.25F, 0F, -1.25F, -12.25F, 0F, -7.7F, 0F, -0.15F, -7.7F, 0F, -5.65F, -0.95F, -12.85F, -6.1F, -1.45F, -12.85F, -6.1F, -7.7F, 0F, -5.65F, -7.7F); // Gorget
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(-2.239F, 0.277F, -3.693F, 9, 2, 3, 0F, 0F, 0F, -0.4F, -7.68F, -0.038F, 0F, -7.68F, -0.038F, -2.61F, 0F, 0F, -2.21F, -0.205F, -1.805F, -0.453F, -7.655F, -1.783F, -0.121F, -7.655F, -1.783F, -2.489F, -0.205F, -1.805F, -2.157F); // Gorget light
		bodyModel[22].setRotationPoint(0F, 0F, 0F);
		bodyModel[22].glow = true;

		bodyModel[23].addShapeBox(0.894F, 0.277F, -3.693F, 9, 2, 3, 0F, -0.025F, -0.038F, 0F, -7.655F, 0F, -0.4F, -7.655F, 0F, -2.21F, -0.025F, -0.038F, -2.61F, 0F, -1.783F, -0.121F, -7.86F, -1.805F, -0.453F, -7.86F, -1.805F, -2.157F, 0F, -1.783F, -2.489F); // Gorget light
		bodyModel[23].setRotationPoint(0F, 0F, 0F);
		bodyModel[23].glow = true;

		bodyModel[24].addShapeBox(-0.62F, -0.12F, -4.4F, 7, 9, 9, 0F, 0F, 0F, 0F, -5.76F, 0F, 0F, -5.76F, 0F, -7.2F, 0F, 0F, -7.2F, -0.12F, -7.58F, -0.9F, -5.88F, -7.58F, -0.9F, -5.88F, -7.58F, -7.2F, -0.12F, -7.58F, -7.2F); // Gorget clasp
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(-4.2F, 7.55F, -2.36F, 26, 5, 15, 0F, 0F, 0F, 0F, -17.6F, 0F, 0F, -17.6F, 0F, -10.28F, 0F, 0F, -10.28F, 0F, -3.55F, 0F, -17.6F, -3.55F, 0F, -17.6F, -3.55F, -10.28F, 0F, -3.55F, -10.28F); // Waist
		bodyModel[25].setRotationPoint(0F, 0F, 0F);

		bodyModel[26].addShapeBox(-4.4F, 8.9F, -2.72F, 27, 5, 17, 0F, 0F, 0F, 0F, -18.2F, 0F, 0F, -18.2F, 0F, -11.56F, 0F, 0F, -11.56F, 0F, -3.65F, 0F, -18.2F, -3.65F, 0F, -18.2F, -3.65F, -11.56F, 0F, -3.65F, -11.56F); // Belt
		bodyModel[26].setRotationPoint(0F, 0F, 0F);

		bodyModel[27].addShapeBox(-4.62F, 8.95F, -3.05F, 6, 7, 8, 0F, 0F, 0F, 0F, -4.88F, 0F, 0F, -4.88F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -5.75F, 0F, -4.88F, -5.75F, 0F, -4.88F, -5.75F, -6.45F, 0F, -5.75F, -6.45F); // Belt box
		bodyModel[27].setRotationPoint(0F, 0F, 0F);

		bodyModel[28].addShapeBox(3.5F, 8.95F, -3.05F, 6, 7, 8, 0F, 0F, 0F, 0F, -4.88F, 0F, 0F, -4.88F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -5.75F, 0F, -4.88F, -5.75F, 0F, -4.88F, -5.75F, -6.45F, 0F, -5.75F, -6.45F); // Belt box
		bodyModel[28].setRotationPoint(0F, 0F, 0F);

		bodyModel[29].addShapeBox(-3.23F, 8.79F, -3.12F, 7, 3, 4, 0F, -0.394F, 0F, 0F, -6.034F, 0F, 0F, -6.034F, 0F, -3.38F, -0.394F, 0F, -3.38F, 0F, -2.675F, 0F, -5.64F, -2.675F, 0F, -5.64F, -2.675F, -3.38F, 0F, -2.675F, -3.38F); // Belt stud
		bodyModel[29].setRotationPoint(0F, 0F, 0F);

		bodyModel[30].addShapeBox(1.87F, 8.79F, -3.12F, 7, 3, 4, 0F, -0.394F, 0F, 0F, -6.034F, 0F, 0F, -6.034F, 0F, -3.38F, -0.394F, 0F, -3.38F, 0F, -2.675F, 0F, -5.64F, -2.675F, 0F, -5.64F, -2.675F, -3.38F, 0F, -2.675F, -3.38F); // Belt stud
		bodyModel[30].setRotationPoint(0F, 0F, 0F);

		bodyModel[31].addShapeBox(-3.23F, 9.115F, -3.12F, 7, 3, 4, 0F, 0F, 0F, 0F, -5.64F, 0F, 0F, -5.64F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -2.53F, 0F, -5.64F, -2.53F, 0F, -5.64F, -2.53F, -3.38F, 0F, -2.53F, -3.38F); // Belt stud
		bodyModel[31].setRotationPoint(0F, 0F, 0F);

		bodyModel[32].addShapeBox(1.87F, 9.115F, -3.12F, 7, 3, 4, 0F, 0F, 0F, 0F, -5.64F, 0F, 0F, -5.64F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -2.53F, 0F, -5.64F, -2.53F, 0F, -5.64F, -2.53F, -3.38F, 0F, -2.53F, -3.38F); // Belt stud
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		bodyModel[33].addShapeBox(-3.23F, 9.585F, -3.12F, 7, 3, 4, 0F, 0F, 0F, 0F, -5.64F, 0F, 0F, -5.64F, 0F, -3.38F, 0F, 0F, -3.38F, -0.394F, -2.675F, 0F, -6.034F, -2.675F, 0F, -6.034F, -2.675F, -3.38F, -0.394F, -2.675F, -3.38F); // Belt stud
		bodyModel[33].setRotationPoint(0F, 0F, 0F);

		bodyModel[34].addShapeBox(1.87F, 9.585F, -3.12F, 7, 3, 4, 0F, 0F, 0F, 0F, -5.64F, 0F, 0F, -5.64F, 0F, -3.38F, 0F, 0F, -3.38F, -0.394F, -2.675F, 0F, -6.034F, -2.675F, 0F, -6.034F, -2.675F, -3.38F, -0.394F, -2.675F, -3.38F); // Belt stud
		bodyModel[34].setRotationPoint(0F, 0F, 0F);

		bodyModel[35].addShapeBox(-2.05F, 8.72F, -3.05F, 21, 9, 3, 0F, -0.3F, 0F, 0F, -17.2F, 0F, 0F, -17.2F, 0F, -2.45F, -0.3F, 0F, -2.45F, 0F, -7.3F, 0F, -16.9F, -7.3F, 0F, -16.9F, -7.3F, -2.45F, 0F, -7.3F, -2.45F); // Belt plate
		bodyModel[35].setRotationPoint(0F, 0F, 0F);

		bodyModel[36].addShapeBox(-1.12F, 9.5F, -3.28F, 14, 5, 3, 0F, -0.27F, 0F, 0F, -12.03F, 0F, 0F, -12.03F, 0F, -2.62F, -0.27F, 0F, -2.62F, 0F, -4.25F, 0F, -11.76F, -4.25F, 0F, -11.76F, -4.25F, -2.62F, 0F, -4.25F, -2.62F); // Buckle
		bodyModel[36].setRotationPoint(0F, 0F, 0F);

		bodyModel[37].addShapeBox(-1.95F, 10.2F, -2.8F, 16, 8, 4, 0F, 0F, 0F, -0.18F, -12.1F, 0F, -0.18F, -12.1F, 0F, -3.2F, 0F, 0F, -3.2F, -0.65F, -6.2F, 0F, -12.75F, -6.2F, 0F, -12.75F, -6.2F, -3.2F, -0.65F, -6.2F, -3.2F); // Codpiece
		bodyModel[37].setRotationPoint(0F, 0F, 0F);

		bodyModel[38].addShapeBox(-1.3F, 12F, -2.8F, 11, 7, 4, 0F, 0F, 0F, 0F, -8.4F, 0F, 0F, -8.4F, 0F, -3F, 0F, 0F, -3F, -0.8F, -5.6F, -0.3F, -9.2F, -5.6F, -0.3F, -9.2F, -5.6F, -3F, -0.8F, -5.6F, -3F); // Codpiece tip
		bodyModel[38].setRotationPoint(0F, 0F, 0F);

		bodyModel[39].addShapeBox(-3.9F, -0.62F, 2F, 24, 6, 8, 0F, 0F, -0.07F, 0F, -16.2F, -0.07F, 0F, -16.2F, 0F, -6.1F, 0F, 0F, -6.1F, -0.4F, -4.28F, 0F, -16.6F, -4.28F, 0F, -16.6F, -4.28F, -5.45F, -0.4F, -4.28F, -5.45F); // Hood
		bodyModel[39].setRotationPoint(0F, 0F, 0F);

		bodyModel[40].addShapeBox(-3.5F, 1.1F, 2F, 21, 7, 8, 0F, 0F, 0F, 0F, -14F, 0F, 0F, -14F, 0F, -5.45F, 0F, 0F, -5.45F, -1.75F, -5.7F, 0F, -15.75F, -5.7F, 0F, -15.75F, -5.7F, -5.7F, -1.75F, -5.7F, -5.7F); // Hood fold
		bodyModel[40].setRotationPoint(0F, 0F, 0F);

		bodyModel[41].addShapeBox(-1.75F, 2.4F, 2F, 11, 7, 7, 0F, 0F, 0F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -4.7F, 0F, 0F, -4.7F, -1.55F, -5.8F, 0F, -9.05F, -5.8F, 0F, -9.05F, -5.8F, -5.4F, -1.55F, -5.8F, -5.4F); // Hood tip
		bodyModel[41].setRotationPoint(0F, 0F, 0F);

		bodyModel[42].addShapeBox(-4.75F, -0.6F, -2.75F, 5, 4, 16, 0F, 0F, -0.2F, -1.05F, -3.25F, 0F, -0.15F, -3.25F, 0F, -9.65F, 0F, -0.05F, -10.25F, -0.35F, -2.8F, -0.45F, -3.25F, -2.8F, 0F, -3.25F, -2.5F, -9.65F, -0.15F, -2.5F, -10.25F); // Hood on the shoulder
		bodyModel[42].setRotationPoint(0F, 0F, 0F);

		bodyModel[43].addShapeBox(3F, -0.6F, -2.75F, 5, 4, 16, 0F, 0F, 0F, -0.15F, -3.25F, -0.2F, -1.05F, -3.25F, -0.05F, -10.25F, 0F, 0F, -9.65F, 0F, -2.8F, 0F, -3.6F, -2.8F, -0.45F, -3.4F, -2.5F, -10.25F, 0F, -2.5F, -9.65F); // Hood on the shoulder
		bodyModel[43].setRotationPoint(0F, 0F, 0F);

		bodyModel[44].addShapeBox(-4.95F, 0.5F, 2.1F, 16, 12, 2, 0F, 0F, 0F, 0F, -6.1F, 0F, 0F, -6.1F, 0F, -1.17F, 0F, 0F, -1.17F, -0.35F, -5F, 0F, -6.45F, -5F, 0F, -6.45F, -5F, -0.95F, -0.35F, -5F, -0.95F); // Cape lining
		bodyModel[44].setRotationPoint(0F, 0F, 0F);

		bodyModel[45].addShapeBox(-6.6F, -0.98F, -3F, 10, 2, 21, 0F, 0F, 0F, 0F, -7.15F, -0.06F, 0F, -7.15F, -0.06F, -15F, 0F, 0F, -15F, 0F, -1.6F, 0F, -7.15F, -1.54F, 0F, -7.15F, -1.54F, -15F, 0F, -1.6F, -15F); // Pauldron
		bodyModel[45].setRotationPoint(0F, 0F, 0F);

		bodyModel[46].addShapeBox(3.75F, -0.98F, -3F, 10, 2, 21, 0F, 0F, -0.06F, 0F, -7.15F, 0F, 0F, -7.15F, 0F, -15F, 0F, -0.06F, -15F, 0F, -1.54F, 0F, -7.15F, -1.6F, 0F, -7.15F, -1.6F, -15F, 0F, -1.54F, -15F); // Pauldron
		bodyModel[46].setRotationPoint(0F, 0F, 0F);

		bodyModel[47].addShapeBox(-6.6F, -0.95F, -3.5F, 12, 5, 2, 0F, 0F, 0F, -0.52F, -9.15F, -0.06F, -0.52F, -9.15F, -0.06F, -1.13F, 0F, 0F, -1.13F, 0F, -4.03F, 0F, -9.15F, -4.22F, 0F, -9.15F, -4.22F, -1.65F, 0F, -4.03F, -1.65F); // Pauldron front
		bodyModel[47].setRotationPoint(0F, 0F, 0F);

		bodyModel[48].addShapeBox(3.75F, -0.95F, -3.5F, 12, 5, 2, 0F, 0F, -0.06F, -0.52F, -9.15F, 0F, -0.52F, -9.15F, 0F, -1.13F, 0F, -0.06F, -1.13F, 0F, -4.22F, 0F, -9.15F, -4.03F, 0F, -9.15F, -4.03F, -1.65F, 0F, -4.22F, -1.65F); // Pauldron front
		bodyModel[48].setRotationPoint(0F, 0F, 0F);

		bodyModel[49].addShapeBox(-6.6F, -0.95F, 2.63F, 12, 5, 2, 0F, 0F, 0F, 0F, -9.15F, -0.06F, 0F, -9.15F, -0.06F, -1.65F, 0F, 0F, -1.65F, 0F, -4.03F, -0.52F, -9.15F, -4.22F, -0.52F, -9.15F, -4.22F, -1.13F, 0F, -4.03F, -1.13F); // Pauldron back
		bodyModel[49].setRotationPoint(0F, 0F, 0F);

		bodyModel[50].addShapeBox(3.75F, -0.95F, 2.63F, 12, 5, 2, 0F, 0F, -0.06F, 0F, -9.15F, 0F, 0F, -9.15F, 0F, -1.65F, 0F, -0.06F, -1.65F, 0F, -4.22F, -0.52F, -9.15F, -4.03F, -0.52F, -9.15F, -4.03F, -1.13F, 0F, -4.22F, -1.13F); // Pauldron back
		bodyModel[50].setRotationPoint(0F, 0F, 0F);

		bodyModel[51].addShapeBox(-9F, -0.98F, -3F, 9, 2, 21, 0F, 0F, -0.63F, 0F, -6.6F, 0F, 0F, -6.6F, 0F, -15F, 0F, -0.63F, -15F, 0F, -0.97F, 0F, -6.6F, -1.6F, 0F, -6.6F, -1.6F, -15F, 0F, -0.97F, -15F); // Pauldron outer
		bodyModel[51].setRotationPoint(0F, 0F, 0F);

		bodyModel[52].addShapeBox(6.6F, -0.98F, -3F, 9, 2, 21, 0F, 0F, 0F, 0F, -6.6F, -0.63F, 0F, -6.6F, -0.63F, -15F, 0F, 0F, -15F, 0F, -1.6F, 0F, -6.6F, -0.97F, 0F, -6.6F, -0.97F, -15F, 0F, -1.6F, -15F); // Pauldron outer
		bodyModel[52].setRotationPoint(0F, 0F, 0F);

		bodyModel[53].addShapeBox(-9F, -0.95F, -3.5F, 10, 5, 2, 0F, 0F, -0.63F, -0.52F, -7.6F, 0F, -0.52F, -7.6F, 0F, -1.13F, 0F, -0.63F, -1.13F, 0F, -3.4F, 0F, -7.6F, -4.03F, 0F, -7.6F, -4.03F, -1.65F, 0F, -3.4F, -1.65F); // Pauldron outer front
		bodyModel[53].setRotationPoint(0F, 0F, 0F);

		bodyModel[54].addShapeBox(6.6F, -0.95F, -3.5F, 10, 5, 2, 0F, 0F, 0F, -0.52F, -7.6F, -0.63F, -0.52F, -7.6F, -0.63F, -1.13F, 0F, 0F, -1.13F, 0F, -4.03F, 0F, -7.6F, -3.4F, 0F, -7.6F, -3.4F, -1.65F, 0F, -4.03F, -1.65F); // Pauldron outer front
		bodyModel[54].setRotationPoint(0F, 0F, 0F);

		bodyModel[55].addShapeBox(-9F, -0.95F, 2.63F, 10, 5, 2, 0F, 0F, -0.63F, 0F, -7.6F, 0F, 0F, -7.6F, 0F, -1.65F, 0F, -0.63F, -1.65F, 0F, -3.4F, -0.52F, -7.6F, -4.03F, -0.52F, -7.6F, -4.03F, -1.13F, 0F, -3.4F, -1.13F); // Pauldron outer back
		bodyModel[55].setRotationPoint(0F, 0F, 0F);

		bodyModel[56].addShapeBox(6.6F, -0.95F, 2.63F, 10, 5, 2, 0F, 0F, 0F, 0F, -7.6F, -0.63F, 0F, -7.6F, -0.63F, -1.65F, 0F, 0F, -1.65F, 0F, -4.03F, -0.52F, -7.6F, -3.4F, -0.52F, -7.6F, -3.4F, -1.13F, 0F, -4.03F, -1.13F); // Pauldron outer back
		bodyModel[56].setRotationPoint(0F, 0F, 0F);

		bodyModel[57].addShapeBox(-9.42F, -0.35F, -3F, 5, 2, 24, 0F, 0F, -1.1F, 0F, -4.58F, 0F, 0F, -4.58F, 0F, -18F, 0F, -1.1F, -18F, -0.32F, -0.8F, 0F, -4.28F, -1.85F, 0F, -4.28F, -1.85F, -18F, -0.32F, -0.8F, -18F); // Pauldron rim
		bodyModel[57].setRotationPoint(0F, 0F, 0F);

		bodyModel[58].addShapeBox(8.7F, -0.35F, -3F, 5, 2, 24, 0F, -0.3F, 0F, 0F, -4.28F, -1.1F, 0F, -4.28F, -1.1F, -18F, -0.3F, 0F, -18F, 0F, -1.85F, 0F, -4.6F, -0.8F, 0F, -4.6F, -0.8F, -18F, 0F, -1.85F, -18F); // Pauldron rim
		bodyModel[58].setRotationPoint(0F, 0F, 0F);

		bodyModel[59].addShapeBox(-6.5F, -0.35F, -3.62F, 14, 11, 2, 0F, 0F, -0.2F, 0F, -10.6F, 0F, -0.2F, -10.6F, 0F, -1.48F, 0F, -0.2F, -1.68F, -1.8F, -8.9F, -0.22F, -10.55F, -9.9F, -0.32F, -10.55F, -9.9F, -1.33F, -1.8F, -8.9F, -1.43F); // Pauldron flap
		bodyModel[59].setRotationPoint(0F, 0F, 0F);

		bodyModel[60].addShapeBox(3.05F, -0.35F, -3.62F, 14, 11, 2, 0F, -0.05F, 0F, -0.2F, -10.55F, -0.2F, 0F, -10.55F, -0.2F, -1.68F, -0.05F, 0F, -1.48F, 0F, -9.9F, -0.32F, -12.35F, -8.9F, -0.22F, -12.35F, -8.9F, -1.43F, 0F, -9.9F, -1.33F); // Pauldron flap
		bodyModel[60].setRotationPoint(0F, 0F, 0F);

		bodyModel[61].addShapeBox(-6.5F, -0.35F, 3F, 13, 10, 2, 0F, 0F, -0.2F, -0.25F, -9.8F, 0F, -0.1F, -9.8F, 0F, -1.45F, 0F, -0.2F, -1.38F, -1.4F, -7.8F, -0.05F, -10.4F, -8.6F, 0F, -10.4F, -8.6F, -1.6F, -1.4F, -7.8F, -1.55F); // Pauldron rear flap
		bodyModel[61].setRotationPoint(0F, 0F, 0F);

		bodyModel[62].addShapeBox(3.3F, -0.35F, 3F, 13, 10, 2, 0F, 0F, 0F, -0.1F, -9.8F, -0.2F, -0.25F, -9.8F, -0.2F, -1.38F, 0F, 0F, -1.45F, -0.6F, -8.6F, 0F, -11.2F, -7.8F, -0.05F, -11.2F, -7.8F, -1.55F, -0.6F, -8.6F, -1.6F); // Pauldron rear flap
		bodyModel[62].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[13];
		leftArmModel[0] = new ModelRendererTurbo(this, 0, 135, textureX, textureY); // Shoulder
		leftArmModel[1] = new ModelRendererTurbo(this, 120, 87, textureX, textureY); // Sleeve
		leftArmModel[2] = new ModelRendererTurbo(this, 176, 156, textureX, textureY); // Elbow
		leftArmModel[3] = new ModelRendererTurbo(this, 206, 226, textureX, textureY); // Elbow plate
		leftArmModel[4] = new ModelRendererTurbo(this, 116, 223, textureX, textureY); // Elbow guard
		leftArmModel[5] = new ModelRendererTurbo(this, 0, 51, textureX, textureY); // Gauntlet
		leftArmModel[6] = new ModelRendererTurbo(this, 130, 0, textureX, textureY); // Wrist controls
		leftArmModel[7] = new ModelRendererTurbo(this, 244, 5, textureX, textureY); // Wrist light
		leftArmModel[8] = new ModelRendererTurbo(this, 250, 5, textureX, textureY); // Wrist light
		leftArmModel[9] = new ModelRendererTurbo(this, 250, 5, textureX, textureY); // Wrist light
		leftArmModel[10] = new ModelRendererTurbo(this, 244, 5, textureX, textureY); // Wrist light
		leftArmModel[11] = new ModelRendererTurbo(this, 0, 158, textureX, textureY); // Glove
		leftArmModel[12] = new ModelRendererTurbo(this, 0, 226, textureX, textureY); // Hand plate

		leftArmModel[0].addShapeBox(-1.07F, -2.02F, -2.36F, 14, 8, 15, 0F, -0.02F, 0F, -0.16F, -9.73F, 0F, -0.16F, -9.73F, 0F, -10.44F, -0.02F, 0F, -10.44F, 0F, -5.38F, 0F, -9.51F, -5.38F, 0F, -9.51F, -5.38F, -10.28F, 0F, -5.38F, -10.28F); // Shoulder
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-1.08F, 0.6F, -2.45F, 14, 10, 15, 0F, -0.01F, 0F, -0.09F, -9.5F, 0F, -0.09F, -9.5F, 0F, -10.19F, -0.01F, 0F, -10.19F, 0F, -7.65F, 0F, -9.42F, -6.85F, 0F, -9.42F, -6.85F, -10.1F, 0F, -7.65F, -10.1F); // Sleeve
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1.06F, 2.4F, -2.1F, 11, 15, 11, 0F, 0F, 0F, 0F, -6.84F, 0F, 0F, -6.84F, 0F, -6.8F, 0F, 0F, -6.8F, 0F, -9.2F, 0F, -6.84F, -9.2F, 0F, -6.84F, -9.2F, -6.8F, 0F, -9.2F, -6.8F); // Elbow
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(3F, 3.75F, -1.35F, 1, 5, 9, 0F, 0F, 0F, 0F, -0.8F, -0.2F, 0F, -0.8F, -0.2F, -6.3F, 0F, 0F, -6.3F, 0F, -3.35F, 0F, -0.8F, -3.55F, 0F, -0.8F, -3.55F, -6.3F, 0F, -3.35F, -6.3F); // Elbow plate
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(3.1F, 3.85F, -1.1F, 3, 6, 9, 0F, 0F, 0F, 0F, -2.48F, -0.25F, -0.4F, -2.48F, -0.25F, -7.2F, 0F, 0F, -6.8F, 0F, -4.55F, 0F, -2.48F, -4.8F, -0.4F, -2.48F, -4.8F, -7.2F, 0F, -4.55F, -6.8F); // Elbow guard
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(-1.13F, 5F, -2.55F, 15, 10, 16, 0F, 0F, -0.35F, 0F, -10.32F, 0F, 0F, -10.32F, 0F, -10.9F, 0F, -0.35F, -10.9F, -0.02F, -6.95F, -0.3F, -10.59F, -6.95F, -0.3F, -10.59F, -6.95F, -11.2F, -0.02F, -6.95F, -11.2F); // Gauntlet
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		leftArmModel[6].addShapeBox(3.1F, 4.75F, -1.75F, 5, 20, 21, 0F, 0F, -0.2F, 0F, -4.22F, 0F, 0F, -4.22F, 0F, -17.5F, 0F, -0.2F, -17.5F, 0F, -16.8F, -0.3F, -4.48F, -16.8F, -0.3F, -4.48F, -16.8F, -17.8F, 0F, -16.8F, -17.8F); // Wrist controls
		leftArmModel[6].setRotationPoint(0F, 0F, 0F);

		leftArmModel[7].addShapeBox(3.669F, 5.38F, -1.15F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		leftArmModel[7].setRotationPoint(0F, 0F, 0F);
		leftArmModel[7].glow = true;

		leftArmModel[8].addShapeBox(3.669F, 5.38F, -0.67F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		leftArmModel[8].setRotationPoint(0F, 0F, 0F);
		leftArmModel[8].glow = true;

		leftArmModel[9].addShapeBox(3.643F, 5.7F, -1.15F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		leftArmModel[9].setRotationPoint(0F, 0F, 0F);
		leftArmModel[9].glow = true;

		leftArmModel[10].addShapeBox(3.643F, 5.7F, -0.67F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		leftArmModel[10].setRotationPoint(0F, 0F, 0F);
		leftArmModel[10].glow = true;

		leftArmModel[11].addShapeBox(-1.09F, 7.8F, -2.13F, 12, 7, 12, 0F, 0F, 0F, 0F, -7.78F, 0F, 0F, -7.78F, 0F, -7.74F, 0F, 0F, -7.74F, 0F, -4.7F, 0F, -7.78F, -4.7F, 0F, -7.78F, -4.7F, -7.74F, 0F, -4.7F, -7.74F); // Glove
		leftArmModel[11].setRotationPoint(0F, 0F, 0F);

		leftArmModel[12].addShapeBox(3.05F, 8.35F, -1.25F, 2, 5, 10, 0F, 0F, 0F, 0F, -1.69F, 0F, 0F, -1.69F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -3.9F, 0F, -1.69F, -3.9F, 0F, -1.69F, -3.9F, -7.5F, 0F, -3.9F, -7.5F); // Hand plate
		leftArmModel[12].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[13];
		rightArmModel[0] = new ModelRendererTurbo(this, 186, 133, textureX, textureY); // Shoulder
		rightArmModel[1] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Sleeve
		rightArmModel[2] = new ModelRendererTurbo(this, 132, 151, textureX, textureY); // Elbow
		rightArmModel[3] = new ModelRendererTurbo(this, 158, 112, textureX, textureY); // Elbow plate
		rightArmModel[4] = new ModelRendererTurbo(this, 92, 220, textureX, textureY); // Elbow guard
		rightArmModel[5] = new ModelRendererTurbo(this, 182, 0, textureX, textureY); // Gauntlet
		rightArmModel[6] = new ModelRendererTurbo(this, 78, 0, textureX, textureY); // Wrist controls
		rightArmModel[7] = new ModelRendererTurbo(this, 244, 5, textureX, textureY); // Wrist light
		rightArmModel[8] = new ModelRendererTurbo(this, 250, 5, textureX, textureY); // Wrist light
		rightArmModel[9] = new ModelRendererTurbo(this, 250, 5, textureX, textureY); // Wrist light
		rightArmModel[10] = new ModelRendererTurbo(this, 244, 5, textureX, textureY); // Wrist light
		rightArmModel[11] = new ModelRendererTurbo(this, 110, 112, textureX, textureY); // Glove
		rightArmModel[12] = new ModelRendererTurbo(this, 182, 224, textureX, textureY); // Hand plate

		rightArmModel[0].addShapeBox(-3.42F, -2.02F, -2.36F, 14, 8, 15, 0F, -0.22F, 0F, -0.16F, -9.53F, 0F, -0.16F, -9.53F, 0F, -10.44F, -0.22F, 0F, -10.44F, 0F, -5.38F, 0F, -9.51F, -5.38F, 0F, -9.51F, -5.38F, -10.28F, 0F, -5.38F, -10.28F); // Shoulder
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-3.5F, 0.6F, -2.45F, 14, 10, 15, 0F, -0.08F, 0F, -0.09F, -9.43F, 0F, -0.09F, -9.43F, 0F, -10.19F, -0.08F, 0F, -10.19F, 0F, -6.85F, 0F, -9.42F, -7.65F, 0F, -9.42F, -7.65F, -10.1F, 0F, -6.85F, -10.1F); // Sleeve
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-3.1F, 2.4F, -2.1F, 11, 15, 11, 0F, 0F, 0F, 0F, -6.84F, 0F, 0F, -6.84F, 0F, -6.8F, 0F, 0F, -6.8F, 0F, -9.2F, 0F, -6.84F, -9.2F, 0F, -6.84F, -9.2F, -6.8F, 0F, -9.2F, -6.8F); // Elbow
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-3.2F, 3.75F, -1.35F, 1, 5, 9, 0F, 0F, -0.2F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -6.3F, 0F, -0.2F, -6.3F, 0F, -3.55F, 0F, -0.8F, -3.35F, 0F, -0.8F, -3.35F, -6.3F, 0F, -3.55F, -6.3F); // Elbow plate
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-3.62F, 3.85F, -1.1F, 3, 6, 9, 0F, 0F, -0.25F, -0.4F, -2.48F, 0F, 0F, -2.48F, 0F, -6.8F, 0F, -0.25F, -7.2F, 0F, -4.8F, -0.4F, -2.48F, -4.55F, 0F, -2.48F, -4.55F, -6.8F, 0F, -4.8F, -7.2F); // Elbow guard
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-3.55F, 5F, -2.55F, 15, 10, 16, 0F, 0F, 0F, 0F, -10.32F, -0.35F, 0F, -10.32F, -0.35F, -10.9F, 0F, 0F, -10.9F, -0.27F, -6.95F, -0.3F, -10.34F, -6.95F, -0.3F, -10.34F, -6.95F, -11.2F, -0.27F, -6.95F, -11.2F); // Gauntlet
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel[6].addShapeBox(-3.88F, 4.75F, -1.75F, 5, 20, 21, 0F, 0F, 0F, 0F, -4.22F, -0.2F, 0F, -4.22F, -0.2F, -17.5F, 0F, 0F, -17.5F, -0.26F, -16.8F, -0.3F, -4.22F, -16.8F, -0.3F, -4.22F, -16.8F, -17.8F, -0.26F, -16.8F, -17.8F); // Wrist controls
		rightArmModel[6].setRotationPoint(0F, 0F, 0F);

		rightArmModel[7].addShapeBox(-3.869F, 5.38F, -1.15F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		rightArmModel[7].setRotationPoint(0F, 0F, 0F);
		rightArmModel[7].glow = true;

		rightArmModel[8].addShapeBox(-3.869F, 5.38F, -0.67F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		rightArmModel[8].setRotationPoint(0F, 0F, 0F);
		rightArmModel[8].glow = true;

		rightArmModel[9].addShapeBox(-3.843F, 5.7F, -1.15F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		rightArmModel[9].setRotationPoint(0F, 0F, 0F);
		rightArmModel[9].glow = true;

		rightArmModel[10].addShapeBox(-3.843F, 5.7F, -0.67F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.76F, 0F, -0.8F, -0.76F, 0F, -0.8F, -0.76F, -1.7F, 0F, -0.76F, -1.7F); // Wrist light
		rightArmModel[10].setRotationPoint(0F, 0F, 0F);
		rightArmModel[10].glow = true;

		rightArmModel[11].addShapeBox(-3.13F, 7.8F, -2.13F, 12, 7, 12, 0F, 0F, 0F, 0F, -7.78F, 0F, 0F, -7.78F, 0F, -7.74F, 0F, 0F, -7.74F, 0F, -4.7F, 0F, -7.78F, -4.7F, 0F, -7.78F, -4.7F, -7.74F, 0F, -4.7F, -7.74F); // Glove
		rightArmModel[11].setRotationPoint(0F, 0F, 0F);

		rightArmModel[12].addShapeBox(-3.36F, 8.35F, -1.25F, 2, 5, 10, 0F, 0F, 0F, 0F, -1.69F, 0F, 0F, -1.69F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -3.9F, 0F, -1.69F, -3.9F, 0F, -1.69F, -3.9F, -7.5F, 0F, -3.9F, -7.5F); // Hand plate
		rightArmModel[12].setRotationPoint(0F, 0F, 0F);
	}
}
