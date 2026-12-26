// This file is for Flan's Flying Mod Version 4.0.x+

// Model: ClonePantsIIFox

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelClonePantsIIFox extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelClonePantsIIFox() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[19];
		leftLegModel[0] = new ModelRendererTurbo(this, 25, 1, textureX, textureY); // Box 39
		leftLegModel[1] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 48
		leftLegModel[2] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 49
		leftLegModel[3] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 50
		leftLegModel[4] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 51
		leftLegModel[5] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Box 12
		leftLegModel[6] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Box 13
		leftLegModel[7] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Box 14
		leftLegModel[8] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama rear
		leftLegModel[9] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Kama side
		leftLegModel[10] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		leftLegModel[11] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		leftLegModel[12] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		leftLegModel[13] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama front
		leftLegModel[14] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		leftLegModel[15] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		leftLegModel[16] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Holster
		leftLegModel[17] = new ModelRendererTurbo(this, 27, 52, textureX, textureY); // Holster strap
		leftLegModel[18] = new ModelRendererTurbo(this, 32, 52, textureX, textureY); // Blaster grip

		leftLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.98F, -2.51F, -0.6F, 4.41F, -0.51F, -0.6F, 4.41F, -0.51F, 4.4F, -0.98F, -2.51F, 4.4F, -0.98F, 4.41F, -0.6F, 4.41F, 4.41F, -0.6F, 4.41F, 4.91F, 4.4F, -0.98F, 4.91F, 4.4F); // Box 48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(0F, 4F, -3F, 1, 1, 1, 0F, -0.91F, -0.21F, 0F, 1.41F, -0.91F, 0F, 1.41F, -1.21F, 4.4F, -0.91F, -1.21F, 4.4F, -0.91F, 1.61F, 0F, 1.41F, 0.91F, 0F, 1.41F, 0.61F, 4.4F, -0.91F, 0.61F, 4.4F); // Box 49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1F, 4F, -3F, 1, 1, 1, 0F, -0.49F, -0.21F, 0F, 0.91F, -0.21F, 0F, 0.91F, -1.21F, 4.4F, -0.49F, -1.21F, 4.4F, -0.49F, 1.61F, 0F, 0.91F, 1.61F, 0F, 0.91F, 0.61F, 4.4F, -0.49F, 0.61F, 4.4F); // Box 50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.98F, -0.91F, 0F, 1.5F, -0.21F, 0F, 1.5F, -1.21F, 4.4F, -0.98F, -1.21F, 4.4F, -0.98F, 0.91F, 0F, 1.5F, 1.61F, 0F, 1.5F, 0.61F, 4.4F, -0.98F, 0.61F, 4.4F); // Box 51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-3F, -1F, -1F, 1, 1, 1, 0F, -0.98F, -2.51F, -0.8F, 4.43F, -0.51F, -0.8F, 4.43F, -0.51F, 0.2F, -0.98F, -2.51F, 0.2F, -0.98F, 4.66F, -0.8F, 4.43F, 4.66F, -0.8F, 4.43F, 4.71F, 0.2F, -0.98F, 4.71F, 0.2F); // Box 12
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-3F, 1F, -3F, 1, 1, 1, 0F, -0.97F, -0.61F, -0.58F, 4.42F, -0.61F, -0.58F, 4.42F, -0.61F, 2.58F, -0.97F, -0.61F, 2.58F, -0.97F, 0.21F, -0.58F, 4.42F, 0.21F, -0.58F, 4.42F, 0.21F, 2.58F, -0.97F, 0.21F, 2.58F); // Box 13
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-3F, 2F, -3F, 1, 1, 1, 0F, -0.97F, -0.61F, -0.58F, 4.42F, -0.61F, -0.58F, 4.42F, -0.61F, 2.58F, -0.97F, -0.61F, 2.58F, -0.97F, 0.21F, -0.58F, 4.42F, 0.21F, -0.58F, 4.42F, 0.21F, 2.58F, -0.97F, 0.21F, 2.58F); // Box 14
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(-2F, -2F, 1F, 1, 1, 1, 0F, -0.1F, -0.25F, -0.75F, 3.75F, -0.25F, -0.75F, 3.75F, -0.25F, 0.5F, -0.1F, -0.25F, 0.5F, -0.1F, 6.25F, -1.5F, 3.75F, 6.25F, -1.5F, 3.75F, 6.25F, 1.25F, -0.1F, 6.25F, 1.25F); // Kama rear
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(2F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.25F, -1.25F, -0.25F, -0.25F, -1.25F, -0.25F, -0.25F, 3.75F, 0F, -0.25F, 3.75F, 0F, 6.25F, -0.3F, -0.25F, 6.25F, -0.3F, -0.25F, 6.25F, 5.25F, 0F, 6.25F, 5.25F); // Kama side
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(-2F, 4F, 2F, 1, 1, 1, 0F, -0.07F, -0.93F, -0.6F, 3.79F, -0.93F, -0.6F, 3.79F, -0.93F, 0.256F, -0.07F, -0.93F, 0.256F, -0.07F, 0.29F, -0.6F, 3.79F, 0.29F, -0.6F, 3.79F, 0.29F, 0.29F, -0.07F, 0.29F, 0.29F); // Kama trim
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(1F, 4F, -3F, 1, 1, 1, 0F, -0.97F, -0.93F, -0.343F, 0.79F, -0.93F, -0.343F, 0.79F, -0.93F, 5.246F, -0.97F, -0.93F, 5.246F, -0.97F, 0.29F, -0.3F, 0.79F, 0.29F, -0.3F, 0.79F, 0.29F, 5.28F, -0.97F, 0.29F, 5.28F); // Kama trim
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(-2F, -2F, 2F, 1, 1, 1, 0F, -0.06F, -0.3F, -0.005F, -0.6F, -0.3F, -0.005F, -0.6F, -0.3F, -0.445F, -0.06F, -0.3F, -0.445F, -0.06F, 6.29F, -0.75F, -0.6F, 6.29F, -0.75F, -0.6F, 6.29F, 0.3F, -0.06F, 6.29F, 0.3F); // Kama trim
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(0F, -2F, -4F, 1, 1, 1, 0F, -0.75F, -0.25F, -1.38F, 1.75F, -0.25F, -1.38F, 1.75F, -0.25F, 1.25F, -0.75F, -0.25F, 1.25F, -1.1F, 6.25F, -0.8F, 1.75F, 6.25F, -0.8F, 1.75F, 6.25F, 0.3F, -1.1F, 6.25F, 0.3F); // Kama front
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(0F, -2F, -4F, 1, 1, 1, 0F, -0.7F, -0.25F, -1.33F, -0.05F, -0.25F, -1.33F, -0.05F, -0.25F, 1F, -0.7F, -0.25F, 1F, -1.05F, 6.29F, -0.75F, 0.3F, 6.29F, -0.75F, 0.3F, 6.29F, 0.4F, -1.05F, 6.29F, 0.4F); // Kama trim
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		leftLegModel[15].addShapeBox(1F, 4F, -4F, 1, 1, 1, 0F, -0.044F, -0.93F, -0.8F, 0.79F, -0.93F, -0.8F, 0.79F, -0.93F, 0.3F, -0.044F, -0.93F, 0.3F, -0.044F, 0.29F, -0.75F, 0.79F, 0.29F, -0.75F, 0.79F, 0.29F, 0.3F, -0.044F, 0.29F, 0.3F); // Kama trim
		leftLegModel[15].setRotationPoint(0F, 0F, 0F);

		leftLegModel[16].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.7F, -0.1F, -0.15F, 0.5F, -0.1F, -0.15F, 0.5F, -0.1F, 0.85F, -0.7F, -0.1F, 0.85F, -0.7F, 1.9F, -0.15F, 0.5F, 1.9F, -0.15F, 0.5F, 1.9F, 0.85F, -0.7F, 1.9F, 0.85F); // Holster
		leftLegModel[16].setRotationPoint(0F, 0F, 0F);

		leftLegModel[17].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.7F, -0.65F, -0.08F, 0.57F, -0.65F, -0.08F, 0.57F, -0.65F, 0.92F, -0.7F, -0.65F, 0.92F, -0.7F, 0F, -0.08F, 0.57F, 0F, -0.08F, 0.57F, 0F, 0.92F, -0.7F, 0F, 0.92F); // Holster strap
		leftLegModel[17].setRotationPoint(0F, 0F, 0F);

		leftLegModel[18].addShapeBox(2F, -1F, -1F, 1, 1, 1, 0F, -0.8F, -0.3F, -0.9F, 0.4F, -0.3F, -0.9F, 0.4F, -0.3F, 0.7F, -0.8F, -0.3F, 0.7F, -0.8F, 0.15F, -0.9F, 0.4F, 0.15F, -0.9F, 0.4F, 0.15F, 0.7F, -0.8F, 0.15F, 0.7F); // Blaster grip
		leftLegModel[18].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[19];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 38
		rightLegModel[1] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 42
		rightLegModel[2] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 45
		rightLegModel[3] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 46
		rightLegModel[4] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 47
		rightLegModel[5] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Box 15
		rightLegModel[6] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Box 16
		rightLegModel[7] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Box 17
		rightLegModel[8] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama rear
		rightLegModel[9] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Kama side
		rightLegModel[10] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		rightLegModel[11] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		rightLegModel[12] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		rightLegModel[13] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama front
		rightLegModel[14] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		rightLegModel[15] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Kama trim
		rightLegModel[16] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Holster
		rightLegModel[17] = new ModelRendererTurbo(this, 27, 52, textureX, textureY); // Holster strap
		rightLegModel[18] = new ModelRendererTurbo(this, 32, 52, textureX, textureY); // Blaster grip

		rightLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.59F, -0.51F, -0.6F, 4.02F, -2.51F, -0.6F, 4.02F, -2.51F, 4.4F, -0.59F, -0.51F, 4.4F, -0.59F, 4.41F, -0.6F, 4.02F, 4.41F, -0.6F, 4.02F, 4.91F, 4.4F, -0.59F, 4.91F, 4.4F); // Box 42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1F, 4F, -3F, 1, 1, 1, 0F, -0.09F, -0.21F, 0F, 0.51F, -0.21F, 0F, 0.51F, -1.21F, 4.4F, -0.09F, -1.21F, 4.4F, -0.09F, 1.61F, 0F, 0.51F, 1.61F, 0F, 0.51F, 0.61F, 4.4F, -0.09F, 0.61F, 4.4F); // Box 45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.59F, -0.91F, 0F, 1.09F, -0.21F, 0F, 1.09F, -1.21F, 4.4F, -0.59F, -1.21F, 4.4F, -0.59F, 0.91F, 0F, 1.09F, 1.61F, 0F, 1.09F, 0.61F, 4.4F, -0.59F, 0.61F, 4.4F); // Box 46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(0F, 4F, -3F, 1, 1, 1, 0F, -0.5F, -0.21F, 0F, 1.02F, -0.91F, 0F, 1.02F, -1.21F, 4.4F, -0.5F, -1.21F, 4.4F, -0.5F, 1.61F, 0F, 1.02F, 0.91F, 0F, 1.02F, 0.61F, 4.4F, -0.5F, 0.61F, 4.4F); // Box 47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3F, 1F, -3F, 1, 1, 1, 0F, -0.58F, -0.61F, -0.58F, 4.03F, -0.61F, -0.58F, 4.03F, -0.61F, 2.58F, -0.58F, -0.61F, 2.58F, -0.58F, 0.21F, -0.58F, 4.03F, 0.21F, -0.58F, 4.03F, 0.21F, 2.58F, -0.58F, 0.21F, 2.58F); // Box 15
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, 2F, -3F, 1, 1, 1, 0F, -0.58F, -0.61F, -0.58F, 4.03F, -0.61F, -0.58F, 4.03F, -0.61F, 2.58F, -0.58F, -0.61F, 2.58F, -0.58F, 0.21F, -0.58F, 4.03F, 0.21F, -0.58F, 4.03F, 0.21F, 2.58F, -0.58F, 0.21F, 2.58F); // Box 16
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-3F, -1F, -1F, 1, 1, 1, 0F, -0.57F, -0.51F, -0.8F, 4.02F, -2.51F, -0.8F, 4.02F, -2.51F, 0.2F, -0.57F, -0.51F, 0.2F, -0.57F, 4.66F, -0.8F, 4.02F, 4.66F, -0.8F, 4.02F, 4.71F, 0.2F, -0.57F, 4.71F, 0.2F); // Box 17
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-3F, -2F, 1F, 1, 1, 1, 0F, -0.25F, -0.25F, -0.75F, 3.9F, -0.25F, -0.75F, 3.9F, -0.25F, 0.5F, -0.25F, -0.25F, 0.5F, -0.25F, 6.25F, -1.5F, 3.9F, 6.25F, -1.5F, 3.9F, 6.25F, 1.25F, -0.25F, 6.25F, 1.25F); // Kama rear
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-3F, -2F, -3F, 1, 1, 1, 0F, -0.25F, -0.25F, -1.25F, 0F, -0.25F, -1.25F, 0F, -0.25F, 3.75F, -0.25F, -0.25F, 3.75F, -0.25F, 6.25F, -0.3F, 0F, 6.25F, -0.3F, 0F, 6.25F, 5.25F, -0.25F, 6.25F, 5.25F); // Kama side
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-3F, 4F, 2F, 1, 1, 1, 0F, -0.21F, -0.93F, -0.6F, 3.93F, -0.93F, -0.6F, 3.93F, -0.93F, 0.256F, -0.21F, -0.93F, 0.256F, -0.21F, 0.29F, -0.6F, 3.93F, 0.29F, -0.6F, 3.93F, 0.29F, 0.29F, -0.21F, 0.29F, 0.29F); // Kama trim
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.21F, -0.93F, -0.343F, 0.03F, -0.93F, -0.343F, 0.03F, -0.93F, 5.246F, -0.21F, -0.93F, 5.246F, -0.21F, 0.29F, -0.3F, 0.03F, 0.29F, -0.3F, 0.03F, 0.29F, 5.28F, -0.21F, 0.29F, 5.28F); // Kama trim
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(1F, -2F, 2F, 1, 1, 1, 0F, -0.6F, -0.3F, -0.005F, -0.06F, -0.3F, -0.005F, -0.06F, -0.3F, -0.445F, -0.6F, -0.3F, -0.445F, -0.6F, 6.29F, -0.75F, -0.06F, 6.29F, -0.75F, -0.06F, 6.29F, 0.3F, -0.6F, 6.29F, 0.3F); // Kama trim
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-3F, -2F, -4F, 1, 1, 1, 0F, -0.25F, -0.25F, -1.38F, 1.25F, -0.25F, -1.38F, 1.25F, -0.25F, 1.25F, -0.25F, -0.25F, 1.25F, -0.25F, 6.25F, -0.8F, 0.9F, 6.25F, -0.8F, 0.9F, 6.25F, 0.3F, -0.25F, 6.25F, 0.3F); // Kama front
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-2F, -2F, -4F, 1, 1, 1, 0F, -1.05F, -0.25F, -1.33F, 0.3F, -0.25F, -1.33F, 0.3F, -0.25F, 1F, -1.05F, -0.25F, 1F, -0.7F, 6.29F, -0.75F, -0.05F, 6.29F, -0.75F, -0.05F, 6.29F, 0.4F, -0.7F, 6.29F, 0.4F); // Kama trim
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel[15].addShapeBox(-3F, 4F, -4F, 1, 1, 1, 0F, -0.21F, -0.93F, -0.8F, 0.956F, -0.93F, -0.8F, 0.956F, -0.93F, 0.3F, -0.21F, -0.93F, 0.3F, -0.21F, 0.29F, -0.75F, 0.956F, 0.29F, -0.75F, 0.956F, 0.29F, 0.3F, -0.21F, 0.29F, 0.3F); // Kama trim
		rightLegModel[15].setRotationPoint(0F, 0F, 0F);

		rightLegModel[16].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.5F, -0.1F, -0.15F, 0.3F, -0.1F, -0.15F, 0.3F, -0.1F, 0.85F, -0.5F, -0.1F, 0.85F, -0.5F, 1.9F, -0.15F, 0.3F, 1.9F, -0.15F, 0.3F, 1.9F, 0.85F, -0.5F, 1.9F, 0.85F); // Holster
		rightLegModel[16].setRotationPoint(0F, 0F, 0F);

		rightLegModel[17].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.43F, -0.65F, -0.08F, 0.3F, -0.65F, -0.08F, 0.3F, -0.65F, 0.92F, -0.43F, -0.65F, 0.92F, -0.43F, 0F, -0.08F, 0.3F, 0F, -0.08F, 0.3F, 0F, 0.92F, -0.43F, 0F, 0.92F); // Holster strap
		rightLegModel[17].setRotationPoint(0F, 0F, 0F);

		rightLegModel[18].addShapeBox(-4F, -1F, -1F, 1, 1, 1, 0F, -0.6F, -0.3F, -0.9F, 0.2F, -0.3F, -0.9F, 0.2F, -0.3F, 0.7F, -0.6F, -0.3F, 0.7F, -0.6F, 0.15F, -0.9F, 0.2F, 0.15F, -0.9F, 0.2F, 0.15F, 0.7F, -0.6F, 0.15F, 0.7F); // Blaster grip
		rightLegModel[18].setRotationPoint(0F, 0F, 0F);
	}
}
