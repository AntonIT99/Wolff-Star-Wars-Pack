// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranSoldierHelmet

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelUmbaranSoldierHelmet extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelUmbaranSoldierHelmet() //Same as Filename
	{
		headModel = new ModelRendererTurbo[38];
		headModel[0] = new ModelRendererTurbo(this, 96, 81, textureX, textureY); // Hood 1
		headModel[1] = new ModelRendererTurbo(this, 102, 75, textureX, textureY); // Hood back 1
		headModel[2] = new ModelRendererTurbo(this, 90, 41, textureX, textureY); // Hood 2
		headModel[3] = new ModelRendererTurbo(this, 98, 21, textureX, textureY); // Hood back 2
		headModel[4] = new ModelRendererTurbo(this, 0, 60, textureX, textureY); // Hood 3
		headModel[5] = new ModelRendererTurbo(this, 68, 75, textureX, textureY); // Hood back 3
		headModel[6] = new ModelRendererTurbo(this, 44, 52, textureX, textureY); // Hood 4
		headModel[7] = new ModelRendererTurbo(this, 84, 68, textureX, textureY); // Hood back 4
		headModel[8] = new ModelRendererTurbo(this, 86, 52, textureX, textureY); // Hood 5
		headModel[9] = new ModelRendererTurbo(this, 0, 70, textureX, textureY); // Hood back 5
		headModel[10] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Hood 6
		headModel[11] = new ModelRendererTurbo(this, 34, 72, textureX, textureY); // Hood back 6
		headModel[12] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Side fin tip
		headModel[13] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Side fin tip
		headModel[14] = new ModelRendererTurbo(this, 106, 0, textureX, textureY); // Side fin
		headModel[15] = new ModelRendererTurbo(this, 0, 98, textureX, textureY); // Side fin
		headModel[16] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Side fin lower
		headModel[17] = new ModelRendererTurbo(this, 32, 79, textureX, textureY); // Side fin lower
		headModel[18] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Neck ring
		headModel[19] = new ModelRendererTurbo(this, 84, 63, textureX, textureY); // Neck ring front
		headModel[20] = new ModelRendererTurbo(this, 84, 63, textureX, textureY); // Neck ring back
		headModel[21] = new ModelRendererTurbo(this, 64, 89, textureX, textureY); // Chin guard
		headModel[22] = new ModelRendererTurbo(this, 92, 90, textureX, textureY); // Chin guard
		headModel[23] = new ModelRendererTurbo(this, 22, 100, textureX, textureY); // Chin guard side
		headModel[24] = new ModelRendererTurbo(this, 22, 100, textureX, textureY); // Chin guard side
		headModel[25] = new ModelRendererTurbo(this, 50, 100, textureX, textureY); // Chin guard stripe
		headModel[26] = new ModelRendererTurbo(this, 106, 16, textureX, textureY); // Glass side 1
		headModel[27] = new ModelRendererTurbo(this, 64, 81, textureX, textureY); // Glass 1
		headModel[28] = new ModelRendererTurbo(this, 92, 29, textureX, textureY); // Glass side 2
		headModel[29] = new ModelRendererTurbo(this, 0, 51, textureX, textureY); // Glass 2
		headModel[30] = new ModelRendererTurbo(this, 42, 63, textureX, textureY); // Glass side 3
		headModel[31] = new ModelRendererTurbo(this, 50, 21, textureX, textureY); // Glass 3
		headModel[32] = new ModelRendererTurbo(this, 46, 29, textureX, textureY); // Glass side 4
		headModel[33] = new ModelRendererTurbo(this, 56, 11, textureX, textureY); // Glass 4
		headModel[34] = new ModelRendererTurbo(this, 0, 39, textureX, textureY); // Glass side 5
		headModel[35] = new ModelRendererTurbo(this, 56, 0, textureX, textureY); // Glass 5
		headModel[36] = new ModelRendererTurbo(this, 46, 41, textureX, textureY); // Glass side 6
		headModel[37] = new ModelRendererTurbo(this, 0, 15, textureX, textureY); // Glass 6

		headModel[0].addShapeBox(-3.1F, -12F, -2.3F, 9, 3, 6, 0F, -1.5F, 0F, -0.4F, -4.3F, 0F, -0.4F, -4.3F, 0F, -2.4F, -1.5F, 0F, -2.4F, 0F, -2.35F, 0F, -2.8F, -2.35F, 0F, -2.8F, -2.35F, -1.45F, 0F, -2.35F, -1.45F); // Hood 1
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-3.1F, -12F, 1.3F, 9, 3, 3, 0F, -1.5F, 0F, 0F, -4.3F, 0F, 0F, -5F, 0F, -2.3F, -2.2F, 0F, -2.3F, 0F, -2.35F, -0.95F, -2.8F, -2.35F, -0.95F, -4.05F, -2.35F, -0.8F, -1.25F, -2.35F, -0.8F); // Hood back 1
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-4.5F, -11.35F, -2.3F, 12, 4, 7, 0F, -1.4F, 0F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -2.45F, -1.4F, 0F, -2.45F, 0F, -2.55F, -0.5F, -3F, -2.55F, -0.5F, -3F, -2.55F, -1.2F, 0F, -2.55F, -1.2F); // Hood 2
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-4.5F, -11.35F, 2.25F, 12, 4, 3, 0F, -1.4F, 0F, 0F, -4.4F, 0F, 0F, -5.65F, 0F, -1.75F, -2.65F, 0F, -1.75F, 0F, -2.55F, -1.25F, -3F, -2.55F, -1.25F, -4.3F, -2.55F, -0.45F, -1.3F, -2.55F, -0.45F); // Hood back 2
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-5.1F, -9.9F, -1.8F, 14, 3, 7, 0F, -0.6F, 0F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.7F, -0.6F, 0F, -1.7F, 0F, -1.3F, -0.8F, -3.8F, -1.3F, -0.8F, -3.8F, -1.3F, -1.05F, 0F, -1.3F, -1.05F); // Hood 3
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-5.1F, -9.9F, 3.5F, 14, 3, 3, 0F, -0.6F, 0F, 0F, -4.4F, 0F, 0F, -5.7F, 0F, -1.7F, -1.9F, 0F, -1.7F, 0F, -1.3F, -0.65F, -3.8F, -1.3F, -0.65F, -5F, -1.3F, -1.15F, -1.2F, -1.3F, -1.15F); // Hood back 3
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-5.35F, -8.2F, -1F, 14, 4, 7, 0F, -0.25F, 0F, 0F, -3.55F, 0F, 0F, -3.55F, 0F, -1.85F, -0.25F, 0F, -1.85F, 0F, -1.4F, -0.7F, -3.3F, -1.4F, -0.7F, -3.3F, -1.4F, -1.8F, 0F, -1.4F, -1.8F); // Hood 4
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(-5.35F, -8.2F, 4.15F, 14, 4, 3, 0F, -0.25F, 0F, 0F, -3.55F, 0F, 0F, -4.75F, 0F, -1.8F, -1.45F, 0F, -1.8F, 0F, -1.4F, -0.05F, -3.3F, -1.4F, -0.05F, -4.6F, -1.4F, -1.65F, -1.3F, -1.4F, -1.65F); // Hood back 4
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-5.35F, -5.6F, -0.9F, 14, 4, 7, 0F, 0F, 0F, -0.6F, -3.3F, 0F, -0.6F, -3.3F, 0F, -1.9F, 0F, 0F, -1.9F, -0.15F, -1F, 0F, -3.45F, -1F, 0F, -3.45F, -1F, -2.1F, -0.15F, -1F, -2.1F); // Hood 5
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(-5.35F, -5.6F, 4F, 14, 4, 3, 0F, 0F, 0F, -0.2F, -3.3F, 0F, -0.2F, -4.6F, 0F, -1.5F, -1.3F, 0F, -1.5F, -0.15F, -1F, 0F, -3.45F, -1F, 0F, -4.75F, -1F, -1.7F, -1.45F, -1F, -1.7F); // Hood back 5
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(-5.2F, -2.6F, -2.8F, 14, 5, 9, 0F, 0F, 0F, -1.9F, -3.6F, 0F, -1.9F, -3.6F, 0F, -2.2F, 0F, 0F, -2.2F, -0.3F, -2.5F, 0F, -3.9F, -2.5F, 0F, -3.9F, -2.5F, -2.4F, -0.3F, -2.5F, -2.4F); // Hood 6
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(-5.2F, -2.6F, 3.8F, 14, 4, 3, 0F, 0F, 0F, -0.2F, -3.6F, 0F, -0.2F, -4.9F, 0F, -1.5F, -1.3F, 0F, -1.5F, -0.3F, -1.5F, 0F, -3.9F, -1.5F, 0F, -5F, -1.5F, -1.9F, -1.4F, -1.5F, -1.9F); // Hood back 6
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(-5.68F, -6.6F, 0.55F, 3, 4, 4, 0F, -0.226F, 0F, -0.4F, -2.074F, 0F, -0.4F, -2.074F, 0F, -3.25F, -0.226F, 0F, -3.25F, 0F, -2.8F, 0F, -2.16F, -2.8F, 0F, -2.16F, -2.8F, -2.45F, 0F, -2.8F, -2.45F); // Side fin tip
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(4.754F, -6.6F, 0.55F, 3, 4, 4, 0F, 0F, 0F, -0.4F, -2.3F, 0F, -0.4F, -2.3F, 0F, -3.25F, 0F, 0F, -3.25F, -0.086F, -2.8F, 0F, -2.074F, -2.8F, 0F, -2.074F, -2.8F, -2.45F, -0.086F, -2.8F, -2.45F); // Side fin tip
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(-5.68F, -5.4F, 0F, 3, 8, 8, 0F, 0F, 0F, -0.55F, -2.16F, 0F, -0.55F, -2.16F, 0F, -5.9F, 0F, 0F, -5.9F, -0.164F, -5F, 0F, -1.996F, -5F, 0F, -1.996F, -5F, -4.9F, -0.164F, -5F, -4.9F); // Side fin
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(4.676F, -5.4F, 0F, 3, 8, 8, 0F, -0.164F, 0F, -0.55F, -1.996F, 0F, -0.55F, -1.996F, 0F, -5.9F, -0.164F, 0F, -5.9F, 0F, -5F, 0F, -2.16F, -5F, 0F, -2.16F, -5F, -4.9F, 0F, -5F, -4.9F); // Side fin
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(-5.516F, -2.4F, -1.6F, 3, 8, 13, 0F, 0F, 0F, -1.6F, -2.16F, 0F, -1.6F, -2.16F, 0F, -8.3F, 0F, 0F, -8.3F, -0.216F, -5.35F, 0F, -1.884F, -5.35F, 0F, -1.884F, -5.35F, -7.7F, -0.216F, -5.35F, -7.7F); // Side fin lower
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(4.4F, -2.4F, -1.6F, 3, 8, 13, 0F, -0.276F, 0F, -1.6F, -1.884F, 0F, -1.6F, -1.884F, 0F, -8.3F, -0.276F, 0F, -8.3F, 0F, -5.35F, 0F, -2.1F, -5.35F, 0F, -2.1F, -5.35F, -7.7F, 0F, -5.35F, -7.7F); // Side fin lower
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(-5F, -0.35F, -4.4F, 15, 2, 13, 0F, 0F, 0F, 0F, -5F, 0F, 0F, -5F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -1.2F, 0F, -5F, -1.2F, 0F, -5F, -1.2F, -4.75F, 0F, -1.2F, -4.75F); // Neck ring
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(-5F, -0.35F, -5.55F, 15, 2, 3, 0F, -1.15F, 0F, 0F, -6.15F, 0F, 0F, -5F, 0F, -1.85F, 0F, 0F, -1.85F, -1.15F, -1.2F, 0F, -6.15F, -1.2F, 0F, -5F, -1.2F, -1.85F, 0F, -1.2F, -1.85F); // Neck ring front
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(-5F, -0.35F, 3.85F, 15, 2, 3, 0F, 0F, 0F, 0F, -5F, 0F, 0F, -6.15F, 0F, -1.85F, -1.15F, 0F, -1.85F, 0F, -1.2F, 0F, -5F, -1.2F, 0F, -6.15F, -1.2F, -1.85F, -1.15F, -1.2F, -1.85F); // Neck ring back
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(-1.9F, -1.95F, -6.75F, 8, 13, 6, 0F, -1.4F, 0F, -0.43F, -6.1F, 0F, -0.33F, -6.1F, 0F, -5.15F, -1.4F, 0F, -5.15F, 0F, -10.2F, -0.5F, -6.1F, -10.2F, 0F, -6.1F, -10.2F, -4.65F, 0F, -10.2F, -4.65F); // Chin guard
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(0F, -1.95F, -6.75F, 8, 13, 6, 0F, 0F, 0F, -0.33F, -7.5F, 0F, -0.43F, -7.5F, 0F, -5.15F, 0F, 0F, -5.15F, 0F, -10.2F, 0F, -6.1F, -10.2F, -0.5F, -6.1F, -10.2F, -4.65F, 0F, -10.2F, -4.65F); // Chin guard
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(-3.1F, -1.95F, -6.32F, 3, 8, 4, 0F, -2.6F, 0F, 0F, -0.35F, 0F, 0F, -0.35F, -0.15F, -3.63F, -2.4F, -0.15F, -3.63F, -1.2F, -5.2F, -0.07F, -1.75F, -5.2F, -0.07F, -1.75F, -5.2F, -2.78F, 0F, -5.2F, -2.78F); // Chin guard side
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(0.45F, -1.95F, -6.32F, 3, 8, 4, 0F, 0F, 0F, 0F, -2.95F, 0F, 0F, -2.75F, -0.15F, -3.63F, 0F, -0.15F, -3.63F, -1.4F, -5.2F, -0.07F, -1.55F, -5.2F, -0.07F, -0.35F, -5.2F, -2.78F, -1.4F, -5.2F, -2.78F); // Chin guard side
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(-0.3F, -2.03F, -6.84F, 2, 9, 3, 0F, -0.08F, 0F, -0.34F, -1.48F, 0F, -0.34F, -1.48F, 0F, -2.16F, -0.08F, 0F, -2.16F, 0F, -6.07F, 0F, -1.4F, -6.07F, 0F, -1.4F, -6.07F, -2.16F, 0F, -6.07F, -2.16F); // Chin guard stripe
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(-2.98F, -12F, -2.75F, 9, 3, 1, 0F, -1.5F, 0F, -0.75F, -4.54F, 0F, -0.75F, -4.54F, 0F, -0.15F, -1.5F, 0F, -0.15F, 0F, -2.35F, 0F, -3.04F, -2.35F, 0F, -3.04F, -2.35F, -0.55F, 0F, -2.35F, -0.55F); // Glass side 1
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(-2.98F, -12F, -4F, 12, 4, 4, 0F, -2.08F, 0F, -1.3F, -8.12F, 0F, -1.3F, -7.54F, 0F, -2F, -1.5F, 0F, -2F, -1.13F, -3.35F, 0F, -7.17F, -3.35F, 0F, -6.04F, -3.35F, -2.75F, 0F, -3.35F, -2.75F); // Glass 1
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(-4.38F, -11.35F, -4.1F, 14, 4, 4, 0F, -1.4F, 0F, -1.35F, -6.64F, 0F, -1.35F, -6.64F, 0F, -2.2F, -1.4F, 0F, -2.2F, 0F, -2.55F, 0F, -5.24F, -2.55F, 0F, -5.24F, -2.55F, -1.7F, 0F, -2.55F, -1.7F); // Glass side 2
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(-4.38F, -11.35F, -5.4F, 18, 5, 4, 0F, -2.53F, 0F, -1.4F, -11.77F, 0F, -1.4F, -10.64F, 0F, -1.35F, -1.4F, 0F, -1.35F, -1.18F, -3.55F, 0F, -10.42F, -3.55F, 0F, -9.24F, -3.55F, -2.7F, 0F, -3.55F, -2.7F); // Glass 2
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(-4.98F, -9.9F, -4.8F, 15, 3, 6, 0F, -0.6F, 0F, -0.7F, -5.64F, 0F, -0.7F, -5.64F, 0F, -3F, -0.6F, 0F, -3F, 0F, -1.3F, 0F, -5.04F, -1.3F, 0F, -5.04F, -1.3F, -2.2F, 0F, -1.3F, -2.2F); // Glass side 3
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(-4.98F, -9.9F, -6F, 20, 4, 4, 0F, -1.78F, 0F, -0.6F, -11.82F, 0F, -0.6F, -10.64F, 0F, -2.1F, -0.6F, 0F, -2.1F, -1.08F, -2.3F, 0F, -11.12F, -2.3F, 0F, -10.04F, -2.3F, -2.8F, 0F, -2.3F, -2.8F); // Glass 3
		headModel[31].setRotationPoint(0F, 0F, 0F);

		headModel[32].addShapeBox(-5.23F, -8.2F, -4.95F, 16, 5, 7, 0F, -0.25F, 0F, -0.15F, -5.79F, 0F, -0.15F, -5.79F, 0F, -3.05F, -0.25F, 0F, -3.05F, 0F, -2.4F, 0F, -5.54F, -2.4F, 0F, -5.54F, -2.4F, -2.35F, 0F, -2.4F, -2.35F); // Glass side 4
		headModel[32].setRotationPoint(0F, 0F, 0F);

		headModel[33].addShapeBox(-5.23F, -8.2F, -6.25F, 21, 6, 4, 0F, -1.33F, 0F, -0.25F, -11.87F, 0F, -0.25F, -10.79F, 0F, -2.55F, -0.25F, 0F, -2.55F, -1.18F, -3.4F, 0F, -11.72F, -3.4F, 0F, -10.54F, -3.4F, -2.7F, 0F, -3.4F, -2.7F); // Glass 4
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(-5.23F, -5.6F, -4.95F, 16, 5, 7, 0F, 0F, 0F, 0F, -5.54F, 0F, 0F, -5.54F, 0F, -2.35F, 0F, 0F, -2.35F, -0.15F, -2F, -0.15F, -5.69F, -2F, -0.15F, -5.69F, -2F, -2.95F, -0.15F, -2F, -2.95F); // Glass side 5
		headModel[34].setRotationPoint(0F, 0F, 0F);

		headModel[35].addShapeBox(-5.23F, -5.6F, -6.25F, 21, 7, 4, 0F, -1.18F, 0F, 0F, -11.72F, 0F, 0F, -10.54F, 0F, -2.7F, 0F, 0F, -2.7F, -1.33F, -4F, -0.15F, -11.87F, -4F, -0.15F, -10.69F, -4F, -2.55F, -0.15F, -4F, -2.55F); // Glass 5
		headModel[35].setRotationPoint(0F, 0F, 0F);

		headModel[36].addShapeBox(-5.08F, -2.6F, -4.8F, 16, 5, 6, 0F, 0F, 0F, 0F, -5.84F, 0F, 0F, -5.84F, 0F, -2.1F, 0F, 0F, -2.1F, -0.3F, -2.5F, -0.5F, -6.14F, -2.5F, -0.5F, -6.14F, -2.5F, -4F, -0.3F, -2.5F, -4F); // Glass side 6
		headModel[36].setRotationPoint(0F, 0F, 0F);

		headModel[37].addShapeBox(-5.08F, -2.6F, -6.1F, 21, 6, 4, 0F, -1.18F, 0F, 0F, -12.02F, 0F, 0F, -10.84F, 0F, -2.7F, 0F, 0F, -2.7F, -1.28F, -3.5F, -0.7F, -12.12F, -3.5F, -0.7F, -11.14F, -3.5F, -2.2F, -0.3F, -3.5F, -2.2F); // Glass 6
		headModel[37].setRotationPoint(0F, 0F, 0F);
	}
}
