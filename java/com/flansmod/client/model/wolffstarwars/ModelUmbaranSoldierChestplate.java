// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranSoldierChestplate

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelUmbaranSoldierChestplate extends ModelCustomArmour //Same as Filename
{
	int textureX = 256;
	int textureY = 128;

	public ModelUmbaranSoldierChestplate() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[33];
		bodyModel[0] = new ModelRendererTurbo(this, 0, 56, textureX, textureY); // Body glove
		bodyModel[1] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Collar
		bodyModel[2] = new ModelRendererTurbo(this, 76, 0, textureX, textureY); // Collar hem
		bodyModel[3] = new ModelRendererTurbo(this, 218, 72, textureX, textureY); // Chest plate
		bodyModel[4] = new ModelRendererTurbo(this, 0, 82, textureX, textureY); // Chest plate
		bodyModel[5] = new ModelRendererTurbo(this, 142, 69, textureX, textureY); // Chest plate lower
		bodyModel[6] = new ModelRendererTurbo(this, 40, 71, textureX, textureY); // Chest plate lower
		bodyModel[7] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Side plate
		bodyModel[8] = new ModelRendererTurbo(this, 208, 96, textureX, textureY); // Side plate
		bodyModel[9] = new ModelRendererTurbo(this, 132, 21, textureX, textureY); // Side badge
		bodyModel[10] = new ModelRendererTurbo(this, 132, 27, textureX, textureY); // Side badge
		bodyModel[11] = new ModelRendererTurbo(this, 132, 21, textureX, textureY); // Side badge
		bodyModel[12] = new ModelRendererTurbo(this, 132, 27, textureX, textureY); // Side badge
		bodyModel[13] = new ModelRendererTurbo(this, 142, 54, textureX, textureY); // Back plate
		bodyModel[14] = new ModelRendererTurbo(this, 234, 96, textureX, textureY); // Back stripe
		bodyModel[15] = new ModelRendererTurbo(this, 218, 83, textureX, textureY); // Chest stripe
		bodyModel[16] = new ModelRendererTurbo(this, 116, 88, textureX, textureY); // Chest stripe middle
		bodyModel[17] = new ModelRendererTurbo(this, 234, 53, textureX, textureY); // Chest stripe lower
		bodyModel[18] = new ModelRendererTurbo(this, 186, 53, textureX, textureY); // Abdomen plates
		bodyModel[19] = new ModelRendererTurbo(this, 54, 19, textureX, textureY); // Abdomen stripe
		bodyModel[20] = new ModelRendererTurbo(this, 78, 89, textureX, textureY); // Clasp top
		bodyModel[21] = new ModelRendererTurbo(this, 104, 38, textureX, textureY); // Clasp
		bodyModel[22] = new ModelRendererTurbo(this, 146, 0, textureX, textureY); // Belt
		bodyModel[23] = new ModelRendererTurbo(this, 152, 88, textureX, textureY); // Buckle top
		bodyModel[24] = new ModelRendererTurbo(this, 180, 90, textureX, textureY); // Buckle
		bodyModel[25] = new ModelRendererTurbo(this, 132, 16, textureX, textureY); // Buckle warning light
		bodyModel[26] = new ModelRendererTurbo(this, 186, 36, textureX, textureY); // Buckle light
		bodyModel[27] = new ModelRendererTurbo(this, 186, 36, textureX, textureY); // Buckle light
		bodyModel[28] = new ModelRendererTurbo(this, 38, 90, textureX, textureY); // Belt box
		bodyModel[29] = new ModelRendererTurbo(this, 38, 90, textureX, textureY); // Belt box
		bodyModel[30] = new ModelRendererTurbo(this, 234, 62, textureX, textureY); // Rear belt box
		bodyModel[31] = new ModelRendererTurbo(this, 116, 71, textureX, textureY); // Tabard
		bodyModel[32] = new ModelRendererTurbo(this, 116, 99, textureX, textureY); // Tabard tip

		bodyModel[0].addShapeBox(-4.05F, -0.02F, -2.2F, 13, 19, 7, 0F, 0F, 0F, 0F, -4.9F, 0F, 0F, -4.9F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -6.93F, 0F, -4.9F, -6.93F, 0F, -4.9F, -6.93F, -2.6F, 0F, -6.93F, -2.6F); // Body glove
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-5.35F, -0.6F, -3F, 24, 5, 14, 0F, -1.65F, 0F, -0.15F, -14.95F, 0F, -0.15F, -14.95F, 0F, -8.15F, -1.65F, 0F, -8.15F, 0F, -3.65F, 0F, -13.3F, -3.65F, 0F, -13.3F, -3.65F, -8F, 0F, -3.65F, -8F); // Collar
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(-5.35F, 0.75F, -3.15F, 22, 3, 13, 0F, 0F, 0F, -0.15F, -11.3F, 0F, -0.15F, -11.3F, 0F, -6.85F, 0F, 0F, -6.85F, -1.05F, -2.15F, 0F, -12.35F, -2.15F, 0F, -12.35F, -2.15F, -6.75F, -1.05F, -2.15F, -6.75F); // Collar hem
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(-4.4F, 1.35F, -3.55F, 14, 6, 5, 0F, -0.1F, 0F, -0.6F, -9.6F, 0F, -0.5F, -9.6F, 0F, -3.45F, -0.1F, 0F, -3.45F, 0F, -4.15F, -0.3F, -9.6F, -4.15F, 0F, -9.6F, -4.15F, -3.45F, 0F, -4.15F, -3.05F); // Chest plate
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(0F, 1.35F, -3.55F, 14, 6, 5, 0F, 0F, 0F, -0.5F, -9.7F, 0F, -0.6F, -9.7F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -4.15F, 0F, -9.6F, -4.15F, -0.3F, -9.6F, -4.15F, -3.05F, 0F, -4.15F, -3.45F); // Chest plate
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(-4.4F, 3.2F, -3.55F, 14, 14, 5, 0F, 0F, 0F, -0.3F, -9.6F, 0F, 0F, -9.6F, 0F, -3.45F, 0F, 0F, -3.05F, -0.1F, -9.5F, -0.7F, -9.6F, -11.15F, -0.35F, -9.6F, -11.15F, -3.45F, -0.1F, -9.5F, -3.05F); // Chest plate lower
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(0F, 3.2F, -3.55F, 14, 14, 5, 0F, 0F, 0F, 0F, -9.6F, 0F, -0.3F, -9.6F, 0F, -3.05F, 0F, 0F, -3.45F, 0F, -11.15F, -0.35F, -9.7F, -9.5F, -0.7F, -9.7F, -9.5F, -3.05F, 0F, -11.15F, -3.45F); // Chest plate lower
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(-4.44F, 2.4F, -1.7F, 2, 16, 11, 0F, 0F, 0F, 0F, -1.56F, 0F, 0F, -1.56F, 0F, -7.6F, 0F, 0F, -7.6F, -0.08F, -10.7F, 0F, -1.56F, -10.7F, 0F, -1.56F, -11.2F, -7.6F, -0.08F, -11.2F, -7.6F); // Side plate
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(4F, 2.4F, -1.7F, 2, 16, 11, 0F, 0F, 0F, 0F, -1.56F, 0F, 0F, -1.56F, 0F, -7.6F, 0F, 0F, -7.6F, 0F, -10.7F, 0F, -1.64F, -10.7F, 0F, -1.64F, -11.2F, -7.6F, 0F, -11.2F, -7.6F); // Side plate
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(-4.56F, 4.48F, -1.6F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -2.46F, 0F, -1.64F, -2.46F, 0F, -1.64F, -2.46F, -2.3F, 0F, -2.46F, -2.3F); // Side badge
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(4.2F, 4.48F, -1.6F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -2.46F, 0F, -1.64F, -2.46F, 0F, -1.64F, -2.46F, -2.3F, 0F, -2.46F, -2.3F); // Side badge
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(-4.56F, 5.78F, -1.6F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -2.46F, 0F, -1.64F, -2.46F, 0F, -1.64F, -2.46F, -2.3F, 0F, -2.46F, -2.3F); // Side badge
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(4.2F, 5.78F, -1.6F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -2.46F, 0F, -1.64F, -2.46F, 0F, -1.64F, -2.46F, -2.3F, 0F, -2.46F, -2.3F); // Side badge
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(-4.3F, 1.35F, 1.6F, 18, 12, 3, 0F, 0F, 0F, 0F, -9.4F, 0F, 0F, -9.5F, 0F, -1.65F, -0.1F, 0F, -1.65F, 0F, -6.15F, 0F, -9.4F, -6.15F, 0F, -9.6F, -6.15F, -1.85F, -0.2F, -6.15F, -1.85F); // Back plate
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(-1.3F, 1.4F, 2.5F, 8, 18, 2, 0F, 0F, 0F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -1.42F, 0F, 0F, -1.42F, -0.6F, -12.15F, 0F, -6F, -12.15F, 0F, -6F, -12.15F, -1.62F, -0.6F, -12.15F, -1.62F); // Back stripe
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(-2.1F, 1.2F, -3.66F, 13, 8, 5, 0F, -1.15F, 0F, -0.49F, -9.95F, 0F, -0.49F, -9.95F, 0F, -3.54F, -1.15F, 0F, -3.54F, 0F, -6F, 0F, -8.8F, -6F, 0F, -8.8F, -6F, -3.54F, 0F, -6F, -3.54F); // Chest stripe
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(-2.1F, 3.2F, -3.66F, 13, 6, 5, 0F, 0F, 0F, 0F, -8.8F, 0F, 0F, -8.8F, 0F, -3.54F, 0F, 0F, -3.54F, -0.95F, -4.5F, -0.19F, -9.75F, -4.5F, -0.19F, -9.75F, -4.5F, -3.54F, -0.95F, -4.5F, -3.54F); // Chest stripe middle
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(-1.15F, 4.7F, -3.47F, 7, 5, 4, 0F, 0F, 0F, 0F, -4.7F, 0F, 0F, -4.7F, 0F, -2.73F, 0F, 0F, -2.73F, -0.3F, -3.65F, -0.16F, -5F, -3.65F, -0.16F, -5F, -3.65F, -2.73F, -0.3F, -3.65F, -2.73F); // Chest stripe lower
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(-2.45F, 5.7F, -2.85F, 20, 15, 4, 0F, 0F, 0F, 0F, -15.1F, 0F, 0F, -15.1F, 0F, -3.15F, 0F, 0F, -3.15F, -0.75F, -11.5F, -0.15F, -15.85F, -11.5F, -0.15F, -15.85F, -11.5F, -3.15F, -0.75F, -11.5F, -3.15F); // Abdomen plates
		bodyModel[18].setRotationPoint(0F, 0F, 0F);

		bodyModel[19].addShapeBox(-0.85F, 5.9F, -2.97F, 7, 14, 4, 0F, 0F, 0F, 0F, -5.3F, 0F, 0F, -5.3F, 0F, -3.23F, 0F, 0F, -3.23F, -0.15F, -10.7F, -0.15F, -5.45F, -10.7F, -0.15F, -5.45F, -10.7F, -3.23F, -0.15F, -10.7F, -3.23F); // Abdomen stripe
		bodyModel[19].setRotationPoint(0F, 0F, 0F);

		bodyModel[20].addShapeBox(-1.5F, 0.55F, -3.42F, 12, 4, 4, 0F, 0F, 0F, -0.12F, -9F, 0F, -0.12F, -9F, 0F, -3.18F, 0F, 0F, -3.18F, -0.45F, -3.4F, 0F, -9.45F, -3.4F, 0F, -9.45F, -3.4F, -3.18F, -0.45F, -3.4F, -3.18F); // Clasp top
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(-1.05F, 1.15F, -3.72F, 9, 6, 5, 0F, 0F, 0F, -0.3F, -6.9F, 0F, -0.3F, -6.9F, 0F, -3.88F, 0F, 0F, -3.88F, -0.43F, -4.7F, 0F, -7.33F, -4.7F, 0F, -7.33F, -4.7F, -3.88F, -0.43F, -4.7F, -3.88F); // Clasp
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(-4.3F, 8.95F, -2.75F, 18, 3, 11, 0F, 0F, 0F, 0F, -9.4F, 0F, 0F, -9.4F, 0F, -5.5F, 0F, 0F, -5.5F, 0F, -1.9F, 0F, -9.4F, -1.9F, 0F, -9.4F, -1.9F, -5.5F, 0F, -1.9F, -5.5F); // Belt
		bodyModel[22].setRotationPoint(0F, 0F, 0F);

		bodyModel[23].addShapeBox(-1.15F, 8.4F, -3.3F, 10, 6, 4, 0F, -1.03F, 0F, 0F, -8.73F, 0F, 0F, -8.73F, 0F, -3.2F, -1.03F, 0F, -3.2F, 0F, -5.1F, 0F, -7.7F, -5.1F, 0F, -7.7F, -5.1F, -3.2F, 0F, -5.1F, -3.2F); // Buckle top
		bodyModel[23].setRotationPoint(0F, 0F, 0F);

		bodyModel[24].addShapeBox(-1.15F, 9.3F, -3.3F, 10, 5, 4, 0F, 0F, 0F, 0F, -7.7F, 0F, 0F, -7.7F, 0F, -3.2F, 0F, 0F, -3.2F, -0.15F, -3.9F, 0F, -7.85F, -3.9F, 0F, -7.85F, -3.9F, -3.2F, -0.15F, -3.9F, -3.2F); // Buckle
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(-0.55F, 8.88F, -3.39F, 5, 3, 2, 0F, -0.51F, 0F, 0F, -4.41F, 0F, 0F, -4.41F, 0F, -1.71F, -0.51F, 0F, -1.71F, 0F, -2.46F, 0F, -3.9F, -2.46F, 0F, -3.9F, -2.46F, -1.71F, 0F, -2.46F, -1.71F); // Buckle warning light
		bodyModel[25].setRotationPoint(0F, 0F, 0F);
		bodyModel[25].glow = true;

		bodyModel[26].addShapeBox(-0.52F, 9.6F, -3.39F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.58F, 0F, 0F, -1.58F, 0F, -1.71F, 0F, 0F, -1.71F, 0F, -1.58F, 0F, -1.58F, -1.58F, 0F, -1.58F, -1.58F, -1.71F, 0F, -1.58F, -1.71F); // Buckle light
		bodyModel[26].setRotationPoint(0F, 0F, 0F);
		bodyModel[26].glow = true;

		bodyModel[27].addShapeBox(0.1F, 9.6F, -3.39F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.58F, 0F, 0F, -1.58F, 0F, -1.71F, 0F, 0F, -1.71F, 0F, -1.58F, 0F, -1.58F, -1.58F, 0F, -1.58F, -1.58F, -1.71F, 0F, -1.58F, -1.71F); // Buckle light
		bodyModel[27].setRotationPoint(0F, 0F, 0F);
		bodyModel[27].glow = true;

		bodyModel[28].addShapeBox(-5.1F, 8.55F, -1.75F, 4, 8, 11, 0F, -0.1F, 0F, -0.25F, -3F, 0F, 0F, -3F, 0F, -7.5F, -0.1F, 0F, -7.75F, 0F, -5.45F, -0.35F, -3F, -5.45F, -0.1F, -3F, -5.45F, -7.6F, 0F, -5.45F, -7.85F); // Belt box
		bodyModel[28].setRotationPoint(0F, 0F, 0F);

		bodyModel[29].addShapeBox(4.1F, 8.55F, -1.75F, 4, 8, 11, 0F, 0F, 0F, 0F, -3.1F, 0F, -0.25F, -3.1F, 0F, -7.75F, 0F, 0F, -7.5F, 0F, -5.45F, -0.1F, -3F, -5.45F, -0.35F, -3F, -5.45F, -7.85F, 0F, -5.45F, -7.6F); // Belt box
		bodyModel[29].setRotationPoint(0F, 0F, 0F);

		bodyModel[30].addShapeBox(-1.5F, 8.7F, 2.6F, 8, 5, 3, 0F, 0F, 0F, 0F, -5F, 0F, 0F, -5F, 0F, -2.1F, 0F, 0F, -2.1F, 0F, -3.3F, 0F, -5F, -3.3F, 0F, -5F, -3.3F, -2.1F, 0F, -3.3F, -2.1F); // Rear belt box
		bodyModel[30].setRotationPoint(0F, 0F, 0F);

		bodyModel[31].addShapeBox(-0.92F, 10.2F, -3F, 8, 7, 4, 0F, 0F, 0F, -0.05F, -6.16F, 0F, -0.05F, -6.16F, 0F, -3.2F, 0F, 0F, -3.2F, -0.2F, -5.3F, 0F, -6.36F, -5.3F, 0F, -6.36F, -5.3F, -3.2F, -0.2F, -5.3F, -3.2F); // Tabard
		bodyModel[31].setRotationPoint(0F, 0F, 0F);

		bodyModel[32].addShapeBox(-0.72F, 11.9F, -3F, 6, 6, 3, 0F, 0F, 0F, 0F, -4.56F, 0F, 0F, -4.56F, 0F, -2.3F, 0F, 0F, -2.3F, -0.42F, -4.8F, -0.25F, -4.98F, -4.8F, -0.25F, -4.98F, -4.8F, -2.3F, -0.42F, -4.8F, -2.3F); // Tabard tip
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[9];
		leftArmModel[0] = new ModelRendererTurbo(this, 92, 97, textureX, textureY); // Sleeve and glove
		leftArmModel[1] = new ModelRendererTurbo(this, 0, 40, textureX, textureY); // Pauldron top
		leftArmModel[2] = new ModelRendererTurbo(this, 180, 72, textureX, textureY); // Mantle
		leftArmModel[3] = new ModelRendererTurbo(this, 76, 16, textureX, textureY); // Pauldron
		leftArmModel[4] = new ModelRendererTurbo(this, 96, 54, textureX, textureY); // Pauldron lower
		leftArmModel[5] = new ModelRendererTurbo(this, 132, 36, textureX, textureY); // Gauntlet cuff
		leftArmModel[6] = new ModelRendererTurbo(this, 0, 19, textureX, textureY); // Gauntlet
		leftArmModel[7] = new ModelRendererTurbo(this, 204, 0, textureX, textureY); // Gauntlet rim
		leftArmModel[8] = new ModelRendererTurbo(this, 152, 98, textureX, textureY); // Hand guard

		leftArmModel[0].addShapeBox(-1.1F, -2.1F, -2.15F, 6, 16, 6, 0F, 0F, 0F, 0F, -1.75F, 0F, 0F, -1.75F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -3.82F, 0F, -1.75F, -3.82F, 0F, -1.75F, -3.82F, -1.7F, 0F, -3.82F, -1.7F); // Sleeve and glove
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-1.12F, -2.5F, -2.65F, 12, 3, 13, 0F, -0.22F, 0F, -0.55F, -7.88F, 0F, -0.55F, -7.88F, 0F, -8.25F, -0.22F, 0F, -8.25F, 0F, -2.05F, 0F, -7.13F, -2.2F, 0F, -7.13F, -2.2F, -7.7F, 0F, -2.05F, -7.7F); // Pauldron top
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1.14F, -2.72F, -2.9F, 6, 5, 13, 0F, 0F, 0F, -0.45F, -4.16F, -0.1F, -0.45F, -4.16F, -0.1F, -7.65F, 0F, 0F, -7.65F, 0F, -3.03F, 0F, -3.51F, -3.83F, 0F, -3.51F, -3.83F, -7.2F, 0F, -3.03F, -7.2F); // Mantle
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(-1.12F, -1.7F, -2.85F, 13, 7, 15, 0F, 0F, -0.15F, -0.2F, -8.13F, 0F, -0.2F, -8.13F, 0F, -9.5F, 0F, -0.15F, -9.5F, -0.17F, -5.2F, 0F, -7.78F, -4.5F, 0F, -7.78F, -4.5F, -9.3F, -0.17F, -5.2F, -9.3F); // Pauldron
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(-0.95F, 0.1F, -2.85F, 11, 5, 12, 0F, 0F, 0F, 0F, -5.95F, -0.7F, 0F, -5.95F, -0.7F, -6.3F, 0F, 0F, -6.3F, -1.15F, -4.1F, -0.4F, -6.1F, -2.4F, -0.4F, -6.1F, -2.4F, -6.7F, -1.15F, -4.1F, -6.7F); // Pauldron lower
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(-1.16F, 3.75F, -2.8F, 13, 4, 14, 0F, -0.03F, -0.5F, -0.25F, -8.24F, 0F, -0.25F, -8.24F, 0F, -8.65F, -0.03F, -0.5F, -8.65F, 0F, -2.55F, 0F, -7.99F, -2.55F, 0F, -7.99F, -2.55F, -8.4F, 0F, -2.55F, -8.4F); // Gauntlet cuff
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		leftArmModel[6].addShapeBox(-1.18F, 5.2F, -2.9F, 13, 7, 14, 0F, -0.02F, 0F, -0.1F, -7.97F, 0F, -0.1F, -7.97F, 0F, -8.3F, -0.02F, 0F, -8.3F, 0F, -4.2F, 0F, -7.84F, -4.2F, 0F, -7.84F, -4.2F, -8.2F, 0F, -4.2F, -8.2F); // Gauntlet
		leftArmModel[6].setRotationPoint(0F, 0F, 0F);

		leftArmModel[7].addShapeBox(-1.18F, 8F, -2.9F, 11, 2, 12, 0F, 0F, 0F, 0F, -5.84F, 0F, 0F, -5.84F, 0F, -6.2F, 0F, 0F, -6.2F, -0.04F, -1.55F, -0.25F, -6.12F, -1.55F, -0.25F, -6.12F, -1.55F, -6.45F, -0.04F, -1.55F, -6.45F); // Gauntlet rim
		leftArmModel[7].setRotationPoint(0F, 0F, 0F);

		leftArmModel[8].addShapeBox(3F, 8.4F, -1.3F, 2, 4, 7, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -2.7F, -0.3F, -1.6F, -2.7F, -0.3F, -1.6F, -2.7F, -4.7F, 0F, -2.7F, -4.7F); // Hand guard
		leftArmModel[8].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[9];
		rightArmModel[0] = new ModelRendererTurbo(this, 68, 97, textureX, textureY); // Sleeve and glove
		rightArmModel[1] = new ModelRendererTurbo(this, 54, 38, textureX, textureY); // Pauldron top
		rightArmModel[2] = new ModelRendererTurbo(this, 78, 71, textureX, textureY); // Mantle
		rightArmModel[3] = new ModelRendererTurbo(this, 146, 14, textureX, textureY); // Pauldron
		rightArmModel[4] = new ModelRendererTurbo(this, 50, 54, textureX, textureY); // Pauldron lower
		rightArmModel[5] = new ModelRendererTurbo(this, 202, 35, textureX, textureY); // Gauntlet cuff
		rightArmModel[6] = new ModelRendererTurbo(this, 202, 14, textureX, textureY); // Gauntlet
		rightArmModel[7] = new ModelRendererTurbo(this, 204, 0, textureX, textureY); // Gauntlet rim
		rightArmModel[8] = new ModelRendererTurbo(this, 152, 98, textureX, textureY); // Hand guard

		rightArmModel[0].addShapeBox(-3.15F, -2.1F, -2.15F, 6, 16, 6, 0F, 0F, 0F, 0F, -1.75F, 0F, 0F, -1.75F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -3.82F, 0F, -1.75F, -3.82F, 0F, -1.75F, -3.82F, -1.7F, 0F, -3.82F, -1.7F); // Sleeve and glove
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-3.75F, -2.5F, -2.65F, 12, 3, 13, 0F, -0.75F, 0F, -0.55F, -7.35F, 0F, -0.55F, -7.35F, 0F, -8.25F, -0.75F, 0F, -8.25F, 0F, -2.2F, 0F, -7.13F, -2.05F, 0F, -7.13F, -2.05F, -7.7F, 0F, -2.2F, -7.7F); // Pauldron top
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-1.35F, -2.72F, -2.9F, 6, 5, 13, 0F, -0.65F, -0.1F, -0.45F, -3.51F, 0F, -0.45F, -3.51F, 0F, -7.65F, -0.65F, -0.1F, -7.65F, 0F, -3.83F, 0F, -3.51F, -3.03F, 0F, -3.51F, -3.03F, -7.2F, 0F, -3.83F, -7.2F); // Mantle
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-4.1F, -1.7F, -2.85F, 13, 7, 15, 0F, -0.35F, 0F, -0.2F, -7.78F, -0.15F, -0.2F, -7.78F, -0.15F, -9.5F, -0.35F, 0F, -9.5F, 0F, -4.5F, 0F, -7.95F, -5.2F, 0F, -7.95F, -5.2F, -9.3F, 0F, -4.5F, -9.3F); // Pauldron
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-4.1F, 0.1F, -2.85F, 11, 5, 12, 0F, 0F, -0.7F, 0F, -5.95F, 0F, 0F, -5.95F, 0F, -6.3F, 0F, -0.7F, -6.3F, -0.15F, -2.4F, -0.4F, -7.1F, -4.1F, -0.4F, -7.1F, -4.1F, -6.7F, -0.15F, -2.4F, -6.7F); // Pauldron lower
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-3.85F, 3.75F, -2.8F, 13, 4, 14, 0F, -0.25F, 0F, -0.25F, -8.02F, -0.5F, -0.25F, -8.02F, -0.5F, -8.65F, -0.25F, 0F, -8.65F, 0F, -2.55F, 0F, -7.99F, -2.55F, 0F, -7.99F, -2.55F, -8.4F, 0F, -2.55F, -8.4F); // Gauntlet cuff
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel[6].addShapeBox(-3.98F, 5.2F, -2.9F, 13, 7, 14, 0F, -0.13F, 0F, -0.1F, -7.86F, 0F, -0.1F, -7.86F, 0F, -8.3F, -0.13F, 0F, -8.3F, 0F, -4.2F, 0F, -7.84F, -4.2F, 0F, -7.84F, -4.2F, -8.2F, 0F, -4.2F, -8.2F); // Gauntlet
		rightArmModel[6].setRotationPoint(0F, 0F, 0F);

		rightArmModel[7].addShapeBox(-3.98F, 8F, -2.9F, 11, 2, 12, 0F, 0F, 0F, 0F, -5.84F, 0F, 0F, -5.84F, 0F, -6.2F, 0F, 0F, -6.2F, -0.28F, -1.55F, -0.25F, -5.88F, -1.55F, -0.25F, -5.88F, -1.55F, -6.45F, -0.28F, -1.55F, -6.45F); // Gauntlet rim
		rightArmModel[7].setRotationPoint(0F, 0F, 0F);

		rightArmModel[8].addShapeBox(-3.5F, 8.4F, -1.3F, 2, 4, 7, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -4.4F, 0F, 0F, -4.4F, -0.1F, -2.7F, -0.3F, -1.5F, -2.7F, -0.3F, -1.5F, -2.7F, -4.7F, -0.1F, -2.7F, -4.7F); // Hand guard
		rightArmModel[8].setRotationPoint(0F, 0F, 0F);
	}
}
