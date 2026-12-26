// This file is for Flan's Flying Mod Version 4.0.x+

// Model: ClonePantsGree

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelClonePantsGree extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelClonePantsGree() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[8];
		leftLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Box 39
		leftLegModel[1] = new ModelRendererTurbo(this, 40, 0, textureX, textureY); // Box 48
		leftLegModel[2] = new ModelRendererTurbo(this, 0, 9, textureX, textureY); // Box 49
		leftLegModel[3] = new ModelRendererTurbo(this, 14, 9, textureX, textureY); // Box 50
		leftLegModel[4] = new ModelRendererTurbo(this, 26, 9, textureX, textureY); // Box 51
		leftLegModel[5] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Thigh strap
		leftLegModel[6] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Thigh pouch
		leftLegModel[7] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Thigh pouch flap

		leftLegModel[0].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.99F, -0.11F, -0.89F, 4.01F, -0.11F, -0.89F, 4.01F, -0.11F, 4.11F, -0.99F, -0.11F, 4.11F, -0.99F, 11.91F, -0.89F, 4.01F, 11.91F, -0.89F, 4.01F, 11.91F, 4.11F, -0.99F, 11.91F, 4.11F); // Box 39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-3F, -1F, -3F, 5, 5, 5, 0F, -0.98F, -2.51F, -0.6F, 0.41F, -0.51F, -0.6F, 0.41F, -0.51F, 0.4F, -0.98F, -2.51F, 0.4F, -0.98F, 0.41F, -0.6F, 0.41F, 0.41F, -0.6F, 0.41F, 0.91F, 0.4F, -0.98F, 0.91F, 0.4F); // Box 48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(0F, 4F, -3F, 2, 2, 5, 0F, -0.91F, -0.21F, 0F, 0.41F, -0.91F, 0F, 0.41F, -1.21F, 0.4F, -0.91F, -1.21F, 0.4F, -0.91F, 0.61F, 0F, 0.41F, -0.09F, 0F, 0.41F, -0.39F, 0.4F, -0.91F, -0.39F, 0.4F); // Box 49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1F, 4F, -3F, 1, 2, 5, 0F, -0.49F, -0.21F, 0F, 0.91F, -0.21F, 0F, 0.91F, -1.21F, 0.4F, -0.49F, -1.21F, 0.4F, -0.49F, 0.61F, 0F, 0.91F, 0.61F, 0F, 0.91F, -0.39F, 0.4F, -0.49F, -0.39F, 0.4F); // Box 50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-3F, 4F, -3F, 2, 2, 5, 0F, -0.98F, -0.91F, 0F, 0.5F, -0.21F, 0F, 0.5F, -1.21F, 0.4F, -0.98F, -1.21F, 0.4F, -0.98F, -0.09F, 0F, 0.5F, 0.61F, 0F, 0.5F, -0.39F, 0.4F, -0.98F, -0.39F, 0.4F); // Box 51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-3F, 1F, -3F, 1, 1, 1, 0F, -0.97F, -0.5F, -0.5F, 4.5F, -0.5F, -0.5F, 4.5F, -0.5F, 4.5F, -0.97F, -0.5F, 4.5F, -0.97F, 0.4F, -0.5F, 4.5F, 0.4F, -0.5F, 4.5F, 0.4F, 4.5F, -0.97F, 0.4F, 4.5F); // Thigh strap
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(2F, 0F, -2F, 1, 1, 1, 0F, -0.4F, -0.9F, -0.5F, 0.3F, -0.9F, -0.5F, 0.3F, -0.9F, 2.5F, -0.4F, -0.9F, 2.5F, -0.4F, 3.2F, -0.5F, 0.3F, 3.2F, -0.5F, 0.3F, 3.2F, 2.5F, -0.4F, 3.2F, 2.5F); // Thigh pouch
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(2F, 0F, -2F, 1, 1, 1, 0F, -0.4F, -0.8F, -0.4F, 0.4F, -0.8F, -0.4F, 0.4F, -0.8F, 2.6F, -0.4F, -0.8F, 2.6F, -0.4F, 0.8F, -0.4F, 0.4F, 0.8F, -0.4F, 0.4F, 0.8F, 2.6F, -0.4F, 0.8F, 2.6F); // Thigh pouch flap
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[5];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Box 38
		rightLegModel[1] = new ModelRendererTurbo(this, 40, 10, textureX, textureY); // Box 42
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Box 45
		rightLegModel[3] = new ModelRendererTurbo(this, 12, 16, textureX, textureY); // Box 46
		rightLegModel[4] = new ModelRendererTurbo(this, 26, 16, textureX, textureY); // Box 47

		rightLegModel[0].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.99F, -0.11F, -0.89F, 4.01F, -0.11F, -0.89F, 4.01F, -0.11F, 4.11F, -0.99F, -0.11F, 4.11F, -0.99F, 11.91F, -0.89F, 4.01F, 11.91F, -0.89F, 4.01F, 11.91F, 4.11F, -0.99F, 11.91F, 4.11F); // Box 38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3F, -1F, -3F, 5, 5, 5, 0F, -0.59F, -0.51F, -0.6F, 0.02F, -2.51F, -0.6F, 0.02F, -2.51F, 0.4F, -0.59F, -0.51F, 0.4F, -0.59F, 0.41F, -0.6F, 0.02F, 0.41F, -0.6F, 0.02F, 0.91F, 0.4F, -0.59F, 0.91F, 0.4F); // Box 42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1F, 4F, -3F, 1, 2, 5, 0F, -0.09F, -0.21F, 0F, 0.51F, -0.21F, 0F, 0.51F, -1.21F, 0.4F, -0.09F, -1.21F, 0.4F, -0.09F, 0.61F, 0F, 0.51F, 0.61F, 0F, 0.51F, -0.39F, 0.4F, -0.09F, -0.39F, 0.4F); // Box 45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 4F, -3F, 2, 2, 5, 0F, -0.59F, -0.91F, 0F, 0.09F, -0.21F, 0F, 0.09F, -1.21F, 0.4F, -0.59F, -1.21F, 0.4F, -0.59F, -0.09F, 0F, 0.09F, 0.61F, 0F, 0.09F, -0.39F, 0.4F, -0.59F, -0.39F, 0.4F); // Box 46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(0F, 4F, -3F, 2, 2, 5, 0F, -0.5F, -0.21F, 0F, 0.02F, -0.91F, 0F, 0.02F, -1.21F, 0.4F, -0.5F, -1.21F, 0.4F, -0.5F, 0.61F, 0F, 0.02F, -0.09F, 0F, 0.02F, -0.39F, 0.4F, -0.5F, -0.39F, 0.4F); // Box 47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);
	}
}
