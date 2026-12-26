// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranSoldierBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelUmbaranSoldierBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelUmbaranSoldierBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[17];
		leftLegModel[0] = new ModelRendererTurbo(this, 62, 0, textureX, textureY); // Greave 1
		leftLegModel[1] = new ModelRendererTurbo(this, 62, 45, textureX, textureY); // Greave 2
		leftLegModel[2] = new ModelRendererTurbo(this, 0, 23, textureX, textureY); // Greave flare
		leftLegModel[3] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Greave ridge
		leftLegModel[4] = new ModelRendererTurbo(this, 64, 77, textureX, textureY); // Greave ridge lower
		leftLegModel[5] = new ModelRendererTurbo(this, 44, 46, textureX, textureY); // Calf pad
		leftLegModel[6] = new ModelRendererTurbo(this, 44, 56, textureX, textureY); // Calf pad
		leftLegModel[7] = new ModelRendererTurbo(this, 106, 67, textureX, textureY); // Calf pad
		leftLegModel[8] = new ModelRendererTurbo(this, 28, 82, textureX, textureY); // Calf pad crown
		leftLegModel[9] = new ModelRendererTurbo(this, 38, 82, textureX, textureY); // Calf pad crown
		leftLegModel[10] = new ModelRendererTurbo(this, 38, 82, textureX, textureY); // Calf pad crown
		leftLegModel[11] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Shoe
		leftLegModel[12] = new ModelRendererTurbo(this, 74, 67, textureX, textureY); // Instep
		leftLegModel[13] = new ModelRendererTurbo(this, 32, 75, textureX, textureY); // Toe
		leftLegModel[14] = new ModelRendererTurbo(this, 94, 77, textureX, textureY); // Toe sole
		leftLegModel[15] = new ModelRendererTurbo(this, 40, 67, textureX, textureY); // Sole
		leftLegModel[16] = new ModelRendererTurbo(this, 0, 62, textureX, textureY); // Heel sole

		leftLegModel[0].addShapeBox(-2.035F, 5.5F, -2.75F, 14, 6, 17, 0F, 0F, 0F, 0F, -9.545F, 0F, 0F, -9.545F, 0F, -11.65F, 0F, 0F, -11.65F, 0F, -4.2F, 0F, -9.505F, -4.2F, 0F, -9.505F, -4.2F, -11.53F, 0F, -4.2F, -11.53F); // Greave 1
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.035F, 7.3F, -2.75F, 14, 5, 17, 0F, 0F, 0F, 0F, -9.505F, 0F, 0F, -9.505F, 0F, -11.53F, 0F, 0F, -11.53F, 0F, -3.4F, -0.25F, -9.705F, -3.4F, -0.25F, -9.705F, -3.4F, -11.85F, 0F, -3.4F, -11.85F); // Greave 2
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-2.04F, 8.9F, -2.72F, 14, 6, 17, 0F, -0.005F, 0F, -0.22F, -9.7F, 0F, -0.22F, -9.7F, 0F, -11.88F, -0.005F, 0F, -11.88F, 0F, -4.9F, 0F, -9.46F, -4.9F, 0F, -9.46F, -4.15F, -11.6F, 0F, -4.15F, -11.6F); // Greave flare
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1.6F, 5.55F, -3.2F, 10, 11, 4, 0F, -0.95F, 0F, 0F, -7.65F, 0F, 0F, -6.7F, 0F, -3.4F, 0F, 0F, -3.4F, -1.2F, -7.65F, -0.45F, -7.9F, -7.65F, -0.45F, -7.1F, -7.65F, -3.2F, -0.4F, -7.65F, -3.2F); // Greave ridge
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-1.7F, 8.9F, -2.98F, 11, 4, 4, 0F, -1.3F, 0F, -0.23F, -8.8F, 0F, -0.23F, -8F, 0F, -3.42F, -0.5F, 0F, -3.42F, -1.2F, -3.15F, 0F, -8.7F, -3.15F, 0F, -7.5F, -2.9F, -3.72F, 0F, -2.9F, -3.72F); // Greave ridge lower
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(2.2F, 6.457F, -0.4F, 2, 4, 6, 0F, 0F, 0F, 0F, -1.35F, 0F, 0F, -1.35F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -2.614F, 0F, -1.35F, -2.614F, 0F, -1.35F, -2.614F, -3.7F, 0F, -2.614F, -3.7F); // Calf pad
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(2.2F, 5.5F, -0.4F, 2, 3, 6, 0F, 0F, 0F, -0.667F, -1.35F, 0F, -0.667F, -1.35F, 0F, -4.367F, 0F, 0F, -4.367F, 0F, -2.043F, 0F, -1.35F, -2.043F, 0F, -1.35F, -2.043F, -3.7F, 0F, -2.043F, -3.7F); // Calf pad
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(2.2F, 7.843F, -0.4F, 2, 3, 6, 0F, 0F, 0F, 0F, -1.35F, 0F, 0F, -1.35F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -2.043F, -0.667F, -1.35F, -2.043F, -0.667F, -1.35F, -2.043F, -4.367F, 0F, -2.043F, -4.367F); // Calf pad
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(2.7F, 6.667F, 0F, 1, 3, 4, 0F, 0F, 0F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -2.5F, 0F, 0F, -2.5F, 0F, -2.034F, 0F, -0.65F, -2.034F, 0F, -0.65F, -2.034F, -2.5F, 0F, -2.034F, -2.5F); // Calf pad crown
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(2.7F, 6F, 0F, 1, 2, 4, 0F, 0F, 0F, -0.435F, -0.65F, 0F, -0.435F, -0.65F, 0F, -2.935F, 0F, 0F, -2.935F, 0F, -1.333F, 0F, -0.65F, -1.333F, 0F, -0.65F, -1.333F, -2.5F, 0F, -1.333F, -2.5F); // Calf pad crown
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(2.7F, 7.633F, 0F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -2.5F, 0F, 0F, -2.5F, 0F, -1.333F, -0.435F, -0.65F, -1.333F, -0.435F, -0.65F, -1.333F, -2.935F, 0F, -1.333F, -2.935F); // Calf pad crown
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(-2.03F, 9.6F, -2.2F, 11, 5, 11, 0F, 0F, 0F, 0F, -6.77F, 0F, 0F, -6.77F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -3F, 0F, -6.77F, -3F, 0F, -6.77F, -3F, -6.45F, 0F, -3F, -6.45F); // Shoe
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(-2.03F, 9.75F, -3.7F, 11, 5, 5, 0F, -0.38F, 0F, -1.2F, -7.22F, 0F, -1.2F, -6.77F, 0F, -3.1F, 0F, 0F, -3.1F, -0.43F, -3.8F, 0F, -7.22F, -3.8F, 0F, -6.72F, -3.35F, -3.1F, 0F, -3.35F, -3.1F); // Instep
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(-2.03F, 10.95F, -4.2F, 11, 2, 5, 0F, -0.43F, 0F, -0.5F, -7.22F, 0F, -0.5F, -6.75F, 0F, -3.2F, -0.01F, 0F, -3.2F, -0.38F, -1.5F, 0F, -7.17F, -1.5F, 0F, -6.69F, -1.5F, -3.2F, 0F, -1.5F, -3.2F); // Toe
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(-2.045F, 11.35F, -4.4F, 11, 2, 4, 0F, -0.445F, 0F, 0F, -7.205F, 0F, 0F, -6.535F, 0F, -2.8F, 0F, 0F, -2.8F, -0.445F, -1.32F, 0F, -7.205F, -1.32F, 0F, -6.535F, -1.32F, -2.8F, 0F, -1.32F, -2.8F); // Toe sole
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		leftLegModel[15].addShapeBox(-2.045F, 11.35F, -3.2F, 11, 2, 6, 0F, 0F, 0F, 0F, -6.535F, 0F, 0F, -6.535F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -1.32F, 0F, -6.535F, -1.32F, 0F, -6.535F, -1.32F, -3.7F, 0F, -1.32F, -3.7F); // Sole
		leftLegModel[15].setRotationPoint(0F, 0F, 0F);

		leftLegModel[16].addShapeBox(-2.05F, 11.5F, -0.9F, 11, 2, 9, 0F, 0F, 0F, 0F, -6.63F, 0F, 0F, -6.63F, 0F, -5.6F, 0F, 0F, -5.6F, 0F, -1.47F, 0F, -6.63F, -1.47F, 0F, -6.63F, -1.47F, -5.6F, 0F, -1.47F, -5.6F); // Heel sole
		leftLegModel[16].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[17];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Greave 1
		rightLegModel[1] = new ModelRendererTurbo(this, 62, 23, textureX, textureY); // Greave 2
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 23, textureX, textureY); // Greave flare
		rightLegModel[3] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Greave ridge
		rightLegModel[4] = new ModelRendererTurbo(this, 64, 77, textureX, textureY); // Greave ridge lower
		rightLegModel[5] = new ModelRendererTurbo(this, 44, 46, textureX, textureY); // Calf pad
		rightLegModel[6] = new ModelRendererTurbo(this, 44, 56, textureX, textureY); // Calf pad
		rightLegModel[7] = new ModelRendererTurbo(this, 106, 67, textureX, textureY); // Calf pad
		rightLegModel[8] = new ModelRendererTurbo(this, 28, 82, textureX, textureY); // Calf pad crown
		rightLegModel[9] = new ModelRendererTurbo(this, 38, 82, textureX, textureY); // Calf pad crown
		rightLegModel[10] = new ModelRendererTurbo(this, 38, 82, textureX, textureY); // Calf pad crown
		rightLegModel[11] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Shoe
		rightLegModel[12] = new ModelRendererTurbo(this, 74, 67, textureX, textureY); // Instep
		rightLegModel[13] = new ModelRendererTurbo(this, 0, 73, textureX, textureY); // Toe
		rightLegModel[14] = new ModelRendererTurbo(this, 94, 77, textureX, textureY); // Toe sole
		rightLegModel[15] = new ModelRendererTurbo(this, 40, 67, textureX, textureY); // Sole
		rightLegModel[16] = new ModelRendererTurbo(this, 0, 62, textureX, textureY); // Heel sole

		rightLegModel[0].addShapeBox(-2.46F, 5.5F, -2.75F, 14, 6, 17, 0F, -0.04F, 0F, 0F, -9.505F, 0F, 0F, -9.505F, 0F, -11.65F, -0.04F, 0F, -11.65F, 0F, -4.2F, 0F, -9.505F, -4.2F, 0F, -9.505F, -4.2F, -11.53F, 0F, -4.2F, -11.53F); // Greave 1
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.46F, 7.3F, -2.75F, 14, 5, 17, 0F, 0F, 0F, 0F, -9.505F, 0F, 0F, -9.505F, 0F, -11.53F, 0F, 0F, -11.53F, -0.2F, -3.4F, -0.25F, -9.505F, -3.4F, -0.25F, -9.505F, -3.4F, -11.85F, -0.2F, -3.4F, -11.85F); // Greave 2
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.5F, 8.9F, -2.72F, 14, 6, 17, 0F, -0.24F, 0F, -0.22F, -9.465F, 0F, -0.22F, -9.465F, 0F, -11.88F, -0.24F, 0F, -11.88F, 0F, -4.9F, 0F, -9.46F, -4.9F, 0F, -9.46F, -4.15F, -11.6F, 0F, -4.15F, -11.6F); // Greave flare
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-1.7F, 5.55F, -3.2F, 10, 11, 4, 0F, -0.95F, 0F, 0F, -7.65F, 0F, 0F, -6.7F, 0F, -3.4F, 0F, 0F, -3.4F, -1.2F, -7.65F, -0.45F, -7.9F, -7.65F, -0.45F, -7.1F, -7.65F, -3.2F, -0.4F, -7.65F, -3.2F); // Greave ridge
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-1.8F, 8.9F, -2.98F, 11, 4, 4, 0F, -1.3F, 0F, -0.23F, -8.8F, 0F, -0.23F, -8F, 0F, -3.42F, -0.5F, 0F, -3.42F, -1.2F, -3.15F, 0F, -8.7F, -3.15F, 0F, -7.5F, -2.9F, -3.72F, 0F, -2.9F, -3.72F); // Greave ridge lower
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2.85F, 6.457F, -0.4F, 2, 4, 6, 0F, 0F, 0F, 0F, -1.35F, 0F, 0F, -1.35F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -2.614F, 0F, -1.35F, -2.614F, 0F, -1.35F, -2.614F, -3.7F, 0F, -2.614F, -3.7F); // Calf pad
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2.85F, 5.5F, -0.4F, 2, 3, 6, 0F, 0F, 0F, -0.667F, -1.35F, 0F, -0.667F, -1.35F, 0F, -4.367F, 0F, 0F, -4.367F, 0F, -2.043F, 0F, -1.35F, -2.043F, 0F, -1.35F, -2.043F, -3.7F, 0F, -2.043F, -3.7F); // Calf pad
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.85F, 7.843F, -0.4F, 2, 3, 6, 0F, 0F, 0F, 0F, -1.35F, 0F, 0F, -1.35F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -2.043F, -0.667F, -1.35F, -2.043F, -0.667F, -1.35F, -2.043F, -4.367F, 0F, -2.043F, -4.367F); // Calf pad
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-3.05F, 6.667F, 0F, 1, 3, 4, 0F, 0F, 0F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -2.5F, 0F, 0F, -2.5F, 0F, -2.034F, 0F, -0.65F, -2.034F, 0F, -0.65F, -2.034F, -2.5F, 0F, -2.034F, -2.5F); // Calf pad crown
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-3.05F, 6F, 0F, 1, 2, 4, 0F, 0F, 0F, -0.435F, -0.65F, 0F, -0.435F, -0.65F, 0F, -2.935F, 0F, 0F, -2.935F, 0F, -1.333F, 0F, -0.65F, -1.333F, 0F, -0.65F, -1.333F, -2.5F, 0F, -1.333F, -2.5F); // Calf pad crown
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-3.05F, 7.633F, 0F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -2.5F, 0F, 0F, -2.5F, 0F, -1.333F, -0.435F, -0.65F, -1.333F, -0.435F, -0.65F, -1.333F, -2.935F, 0F, -1.333F, -2.935F); // Calf pad crown
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-2.2F, 9.6F, -2.2F, 11, 5, 11, 0F, 0F, 0F, 0F, -6.77F, 0F, 0F, -6.77F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -3F, 0F, -6.77F, -3F, 0F, -6.77F, -3F, -6.45F, 0F, -3F, -6.45F); // Shoe
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-2.25F, 9.75F, -3.7F, 11, 5, 5, 0F, -0.5F, 0F, -1.2F, -7.1F, 0F, -1.2F, -6.72F, 0F, -3.1F, -0.05F, 0F, -3.1F, -0.5F, -3.8F, 0F, -7.15F, -3.8F, 0F, -6.72F, -3.35F, -3.1F, 0F, -3.35F, -3.1F); // Instep
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-2.28F, 10.95F, -4.2F, 11, 2, 5, 0F, -0.53F, 0F, -0.5F, -7.12F, 0F, -0.5F, -6.7F, 0F, -3.2F, -0.06F, 0F, -3.2F, -0.48F, -1.5F, 0F, -7.07F, -1.5F, 0F, -6.69F, -1.5F, -3.2F, 0F, -1.5F, -3.2F); // Toe
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-2.42F, 11.35F, -4.4F, 11, 2, 4, 0F, -0.67F, 0F, 0F, -6.98F, 0F, 0F, -6.535F, 0F, -2.8F, 0F, 0F, -2.8F, -0.67F, -1.32F, 0F, -6.98F, -1.32F, 0F, -6.535F, -1.32F, -2.8F, 0F, -1.32F, -2.8F); // Toe sole
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel[15].addShapeBox(-2.42F, 11.35F, -3.2F, 11, 2, 6, 0F, 0F, 0F, 0F, -6.535F, 0F, 0F, -6.535F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -1.32F, 0F, -6.535F, -1.32F, 0F, -6.535F, -1.32F, -3.7F, 0F, -1.32F, -3.7F); // Sole
		rightLegModel[15].setRotationPoint(0F, 0F, 0F);

		rightLegModel[16].addShapeBox(-2.32F, 11.5F, -0.9F, 11, 2, 9, 0F, 0F, 0F, 0F, -6.63F, 0F, 0F, -6.63F, 0F, -5.6F, 0F, 0F, -5.6F, 0F, -1.47F, 0F, -6.63F, -1.47F, 0F, -6.63F, -1.47F, -5.6F, 0F, -1.47F, -5.6F); // Heel sole
		rightLegModel[16].setRotationPoint(0F, 0F, 0F);
	}
}
