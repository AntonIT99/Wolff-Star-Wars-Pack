// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneScoutPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneScoutPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelCloneScoutPants() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[10];
		leftLegModel[0] = new ModelRendererTurbo(this, 40, 0, textureX, textureY); // Box 39
		leftLegModel[1] = new ModelRendererTurbo(this, 0, 9, textureX, textureY); // Box 48
		leftLegModel[2] = new ModelRendererTurbo(this, 20, 9, textureX, textureY); // Box 49
		leftLegModel[3] = new ModelRendererTurbo(this, 20, 16, textureX, textureY); // Box 50
		leftLegModel[4] = new ModelRendererTurbo(this, 32, 17, textureX, textureY); // Box 51
		leftLegModel[5] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Knee strap
		leftLegModel[6] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Knee shadow
		leftLegModel[7] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Side pocket
		leftLegModel[8] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Side pocket flap
		leftLegModel[9] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Inner thigh patch

		leftLegModel[0].addShapeBox(-3F, -1F, -3F, 4, 13, 4, 0F, -0.99F, -0.11F, -0.89F, 1.01F, -0.11F, -0.89F, 1.01F, -0.11F, 1.11F, -0.99F, -0.11F, 1.11F, -0.99F, -0.09F, -0.89F, 1.01F, -0.09F, -0.89F, 1.01F, -0.09F, 1.11F, -0.99F, -0.09F, 1.11F); // Box 39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-3F, -1F, -3F, 5, 5, 5, 0F, -0.98F, -2.51F, -0.6F, 0.41F, -0.51F, -0.6F, 0.41F, -0.51F, 0.4F, -0.98F, -2.51F, 0.4F, -0.98F, 0.41F, -0.6F, 0.41F, 0.41F, -0.6F, 0.41F, 0.91F, 0.4F, -0.98F, 0.91F, 0.4F); // Box 48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(0F, 4F, -3F, 2, 2, 5, 0F, -0.91F, -0.21F, 0F, 0.41F, -0.91F, 0F, 0.41F, -1.21F, 0.4F, -0.91F, -1.21F, 0.4F, -0.91F, 0.61F, 0F, 0.41F, -0.09F, 0F, 0.41F, -0.39F, 0.4F, -0.91F, -0.39F, 0.4F); // Box 49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1F, 4F, -3F, 1, 2, 5, 0F, -0.49F, -0.21F, 0F, 0.91F, -0.21F, 0F, 0.91F, -1.21F, 0.4F, -0.49F, -1.21F, 0.4F, -0.49F, 0.61F, 0F, 0.91F, 0.61F, 0F, 0.91F, -0.39F, 0.4F, -0.49F, -0.39F, 0.4F); // Box 50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-3F, 4F, -3F, 2, 2, 5, 0F, -0.98F, -0.91F, 0F, 0.5F, -0.21F, 0F, 0.5F, -1.21F, 0.4F, -0.98F, -1.21F, 0.4F, -0.98F, -0.09F, 0F, 0.5F, 0.61F, 0F, 0.5F, -0.39F, 0.4F, -0.98F, -0.39F, 0.4F); // Box 51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-2F, 6F, -3F, 1, 1, 1, 0F, 0F, 0F, -0.5F, 3.45F, 0F, -0.5F, 3.45F, 0F, 4.5F, 0F, 0F, 4.5F, 0F, -0.65F, -0.5F, 3.45F, -0.65F, -0.5F, 3.45F, -0.65F, 4.5F, 0F, -0.65F, 4.5F); // Knee strap
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-3F, 6F, -3F, 1, 1, 1, 0F, -0.98F, -0.45F, -0.05F, 4.43F, -0.45F, -0.05F, 4.43F, -0.45F, 0F, -0.98F, -0.45F, 0F, -0.98F, -0.15F, -0.05F, 4.43F, -0.15F, -0.05F, 4.43F, -0.15F, 0F, -0.98F, -0.15F, 0F); // Knee shadow
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(2F, 1F, -2F, 1, 1, 1, 0F, -0.2F, 0F, -0.5F, -0.15F, 0F, -0.5F, -0.15F, 0F, 2.5F, -0.2F, 0F, 2.5F, -0.2F, 1.9F, -0.5F, -0.15F, 1.9F, -0.5F, -0.15F, 1.9F, 2.5F, -0.2F, 1.9F, 2.5F); // Side pocket
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(2F, 0F, -2F, 1, 1, 1, 0F, -0.2F, -0.9F, -0.4F, -0.05F, -0.9F, -0.4F, -0.05F, -0.9F, 2.6F, -0.2F, -0.9F, 2.6F, -0.2F, 0.7F, -0.4F, -0.05F, 0.7F, -0.4F, -0.05F, 0.7F, 2.6F, -0.2F, 0.7F, 2.6F); // Side pocket flap
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(-2F, -1F, -3F, 1, 1, 1, 0F, -0.02F, -0.7F, -0.54F, 0.1F, -0.7F, -0.54F, 0.1F, -0.7F, -0.2F, -0.02F, -0.7F, -0.2F, -0.02F, 3.8F, -0.54F, 0.3F, 3.2F, -0.54F, 0.3F, 3.2F, -0.2F, -0.02F, 3.8F, -0.2F); // Inner thigh patch
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[10];
		rightLegModel[0] = new ModelRendererTurbo(this, 46, 17, textureX, textureY); // Box 38
		rightLegModel[1] = new ModelRendererTurbo(this, 0, 19, textureX, textureY); // Box 42
		rightLegModel[2] = new ModelRendererTurbo(this, 20, 23, textureX, textureY); // Box 45
		rightLegModel[3] = new ModelRendererTurbo(this, 32, 24, textureX, textureY); // Box 46
		rightLegModel[4] = new ModelRendererTurbo(this, 0, 29, textureX, textureY); // Box 47
		rightLegModel[5] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Knee strap
		rightLegModel[6] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Knee shadow
		rightLegModel[7] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Side pocket
		rightLegModel[8] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Side pocket flap
		rightLegModel[9] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Inner thigh patch

		rightLegModel[0].addShapeBox(-3F, -1F, -3F, 4, 13, 4, 0F, -0.99F, -0.11F, -0.89F, 1.01F, -0.11F, -0.89F, 1.01F, -0.11F, 1.11F, -0.99F, -0.11F, 1.11F, -0.99F, -0.09F, -0.89F, 1.01F, -0.09F, -0.89F, 1.01F, -0.09F, 1.11F, -0.99F, -0.09F, 1.11F); // Box 38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3F, -1F, -3F, 5, 5, 5, 0F, -0.59F, -0.51F, -0.6F, 0.02F, -2.51F, -0.6F, 0.02F, -2.51F, 0.4F, -0.59F, -0.51F, 0.4F, -0.59F, 0.41F, -0.6F, 0.02F, 0.41F, -0.6F, 0.02F, 0.91F, 0.4F, -0.59F, 0.91F, 0.4F); // Box 42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1F, 4F, -3F, 1, 2, 5, 0F, -0.09F, -0.21F, 0F, 0.51F, -0.21F, 0F, 0.51F, -1.21F, 0.4F, -0.09F, -1.21F, 0.4F, -0.09F, 0.61F, 0F, 0.51F, 0.61F, 0F, 0.51F, -0.39F, 0.4F, -0.09F, -0.39F, 0.4F); // Box 45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 4F, -3F, 2, 2, 5, 0F, -0.59F, -0.91F, 0F, 0.09F, -0.21F, 0F, 0.09F, -1.21F, 0.4F, -0.59F, -1.21F, 0.4F, -0.59F, -0.09F, 0F, 0.09F, 0.61F, 0F, 0.09F, -0.39F, 0.4F, -0.59F, -0.39F, 0.4F); // Box 46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(0F, 4F, -3F, 2, 2, 5, 0F, -0.5F, -0.21F, 0F, 0.02F, -0.91F, 0F, 0.02F, -1.21F, 0.4F, -0.5F, -1.21F, 0.4F, -0.5F, 0.61F, 0F, 0.02F, -0.09F, 0F, 0.02F, -0.39F, 0.4F, -0.5F, -0.39F, 0.4F); // Box 47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3F, 6F, -3F, 1, 1, 1, 0F, -0.55F, 0F, -0.5F, 4F, 0F, -0.5F, 4F, 0F, 4.5F, -0.55F, 0F, 4.5F, -0.55F, -0.65F, -0.5F, 4F, -0.65F, -0.5F, 4F, -0.65F, 4.5F, -0.55F, -0.65F, 4.5F); // Knee strap
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, 6F, -3F, 1, 1, 1, 0F, -0.57F, -0.45F, -0.05F, 4.02F, -0.45F, -0.05F, 4.02F, -0.45F, 0F, -0.57F, -0.45F, 0F, -0.57F, -0.15F, -0.05F, 4.02F, -0.15F, -0.05F, 4.02F, -0.15F, 0F, -0.57F, -0.15F, 0F); // Knee shadow
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-3F, 1F, -2F, 1, 1, 1, 0F, -0.15F, 0F, -0.5F, -0.2F, 0F, -0.5F, -0.2F, 0F, 2.5F, -0.15F, 0F, 2.5F, -0.15F, 1.9F, -0.5F, -0.2F, 1.9F, -0.5F, -0.2F, 1.9F, 2.5F, -0.15F, 1.9F, 2.5F); // Side pocket
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-3F, 0F, -2F, 1, 1, 1, 0F, -0.05F, -0.9F, -0.4F, -0.2F, -0.9F, -0.4F, -0.2F, -0.9F, 2.6F, -0.05F, -0.9F, 2.6F, -0.05F, 0.7F, -0.4F, -0.2F, 0.7F, -0.4F, -0.2F, 0.7F, 2.6F, -0.05F, 0.7F, 2.6F); // Side pocket flap
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(0F, -1F, -3F, 1, 1, 1, 0F, -0.9F, -0.7F, -0.54F, 0.98F, -0.7F, -0.54F, 0.98F, -0.7F, -0.2F, -0.9F, -0.7F, -0.2F, -0.7F, 3.2F, -0.54F, 0.98F, 3.8F, -0.54F, 0.98F, 3.8F, -0.2F, -0.7F, 3.2F, -0.2F); // Inner thigh patch
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);
	}
}
