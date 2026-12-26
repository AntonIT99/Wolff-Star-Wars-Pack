// This file is for Flan's Flying Mod Version 4.0.x+

// Model: ClonePantsSpecialist181

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelClonePantsSpecialist181 extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelClonePantsSpecialist181() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[7];
		leftLegModel[0] = new ModelRendererTurbo(this, 25, 1, textureX, textureY); // Box 39
		leftLegModel[1] = new ModelRendererTurbo(this, 1, 33, textureX, textureY); // Box 48
		leftLegModel[2] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 49
		leftLegModel[3] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 50
		leftLegModel[4] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 51
		leftLegModel[5] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh tick
		leftLegModel[6] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh tick

		leftLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.5F, 0.4F, 0.41F, 0.5F, 0.4F, 0.41F, 1F, 0.4F, 0.02F, 1F, 0.4F); // Box 48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(0F, 4F, -3F, 1, 1, 1, 0F, -0.91F, -0.21F, 0F, 1.41F, -0.91F, 0F, 1.41F, -1.21F, 4.4F, -0.91F, -1.21F, 4.4F, -0.91F, 1.61F, 0F, 1.41F, 0.91F, 0F, 1.41F, 0.61F, 4.4F, -0.91F, 0.61F, 4.4F); // Box 49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1F, 4F, -3F, 1, 1, 1, 0F, -0.49F, -0.21F, 0F, 0.91F, -0.21F, 0F, 0.91F, -1.21F, 4.4F, -0.49F, -1.21F, 4.4F, -0.49F, 1.61F, 0F, 0.91F, 1.61F, 0F, 0.91F, 0.61F, 4.4F, -0.49F, 0.61F, 4.4F); // Box 50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.98F, -0.91F, 0F, 1.5F, -0.21F, 0F, 1.5F, -1.21F, 4.4F, -0.98F, -1.21F, 4.4F, -0.98F, 0.91F, 0F, 1.5F, 1.61F, 0F, 1.5F, 0.61F, 4.4F, -0.98F, 0.61F, 4.4F); // Box 51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(0F, 0F, -3F, 1, 1, 1, 0F, -0.3F, -0.2F, -0.56F, 1.43F, -1.15F, -0.56F, 1.43F, -1.15F, 0F, -0.3F, -0.2F, 0F, -0.3F, -0.4F, -0.56F, 1.43F, 0.55F, -0.56F, 1.43F, 0.55F, 0F, -0.3F, -0.4F, 0F); // Thigh tick
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(0F, 1F, -3F, 1, 1, 1, 0F, -0.3F, -0.05F, -0.56F, 1.43F, -1F, -0.56F, 1.43F, -1F, 0F, -0.3F, -0.05F, 0F, -0.3F, -0.55F, -0.56F, 1.43F, 0.4F, -0.56F, 1.43F, 0.4F, 0F, -0.3F, -0.55F, 0F); // Thigh tick
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[7];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 38
		rightLegModel[1] = new ModelRendererTurbo(this, 41, 17, textureX, textureY); // Box 42
		rightLegModel[2] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 45
		rightLegModel[3] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 46
		rightLegModel[4] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 47
		rightLegModel[5] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh tick
		rightLegModel[6] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh tick

		rightLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 0.5F, 0.4F, 0.02F, 0.5F, 0.4F, 0.02F, 1F, 0.4F, 0.41F, 1F, 0.4F); // Box 42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1F, 4F, -3F, 1, 1, 1, 0F, -0.09F, -0.21F, 0F, 0.51F, -0.21F, 0F, 0.51F, -1.21F, 4.4F, -0.09F, -1.21F, 4.4F, -0.09F, 1.61F, 0F, 0.51F, 1.61F, 0F, 0.51F, 0.61F, 4.4F, -0.09F, 0.61F, 4.4F); // Box 45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.59F, -0.91F, 0F, 1.09F, -0.21F, 0F, 1.09F, -1.21F, 4.4F, -0.59F, -1.21F, 4.4F, -0.59F, 0.91F, 0F, 1.09F, 1.61F, 0F, 1.09F, 0.61F, 4.4F, -0.59F, 0.61F, 4.4F); // Box 46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(0F, 4F, -3F, 1, 1, 1, 0F, -0.5F, -0.21F, 0F, 1.02F, -0.91F, 0F, 1.02F, -1.21F, 4.4F, -0.5F, -1.21F, 4.4F, -0.5F, 1.61F, 0F, 1.02F, 0.91F, 0F, 1.02F, 0.61F, 4.4F, -0.5F, 0.61F, 4.4F); // Box 47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3F, 0F, -3F, 1, 1, 1, 0F, -0.57F, -1.15F, -0.56F, 1.7F, -0.2F, -0.56F, 1.7F, -0.2F, 0F, -0.57F, -1.15F, 0F, -0.57F, 0.55F, -0.56F, 1.7F, -0.4F, -0.56F, 1.7F, -0.4F, 0F, -0.57F, 0.55F, 0F); // Thigh tick
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, 1F, -3F, 1, 1, 1, 0F, -0.57F, -1F, -0.56F, 1.7F, -0.05F, -0.56F, 1.7F, -0.05F, 0F, -0.57F, -1F, 0F, -0.57F, 0.4F, -0.56F, 1.7F, -0.55F, -0.56F, 1.7F, -0.55F, 0F, -0.57F, 0.4F, 0F); // Thigh tick
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);
	}
}
