// This file is for Flan's Flying Mod Version 4.0.x+

// Model: ClonePantsHeavyShock

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelClonePantsHeavyShock extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelClonePantsHeavyShock() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[10];
		leftLegModel[0] = new ModelRendererTurbo(this, 25, 1, textureX, textureY); // Box 39
		leftLegModel[1] = new ModelRendererTurbo(this, 1, 33, textureX, textureY); // Box 48
		leftLegModel[2] = new ModelRendererTurbo(this, 49, 25, textureX, textureY); // Box 49
		leftLegModel[3] = new ModelRendererTurbo(this, 25, 33, textureX, textureY); // Box 50
		leftLegModel[4] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Box 51
		leftLegModel[5] = new ModelRendererTurbo(this, 1, 41, textureX, textureY); // Box 12
		leftLegModel[6] = new ModelRendererTurbo(this, 1, 54, textureX, textureY); // Box 13
		leftLegModel[7] = new ModelRendererTurbo(this, 1, 54, textureX, textureY); // Box 14
		leftLegModel[8] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Knee plate
		leftLegModel[9] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh marking

		leftLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.5F, 0.4F, 0.41F, 0.5F, 0.4F, 0.41F, 1F, 0.4F, 0.02F, 1F, 0.4F); // Box 48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.09F, 0.7F, 1F, 0.41F, 0F, 1F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F, 0.09F, 0.7F, 1F, 0.41F, 0F, 1F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F); // Box 49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.01F, 0.7F, 1F, 0.41F, 0.7F, 1F, 0.41F, -0.3F, 0.4F, 0.01F, -0.3F, 0.4F, 0.01F, 0.7F, 1F, 0.41F, 0.7F, 1F, 0.41F, -0.3F, 0.4F, 0.01F, -0.3F, 0.4F); // Box 50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.02F, 0F, 1F, 0.5F, 0.7F, 1F, 0.5F, -0.3F, 0.4F, 0.02F, -0.3F, 0.4F, 0.02F, 0F, 1F, 0.5F, 0.7F, 1F, 0.5F, -0.3F, 0.4F, 0.02F, -0.3F, 0.4F); // Box 51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-1.99F, 1.91F, -2F, 4, 2, 4, 0F, 0.03F, 0.4F, -1.8F, 0.42F, 2.4F, -1.8F, 0.42F, 2.4F, -1.8F, 0.03F, 0.4F, -1.8F, 0.03F, 0.75F, -1.8F, 0.42F, 0.75F, -1.8F, 0.42F, 0.8F, -1.8F, 0.03F, 0.8F, -1.8F); // Box 12
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-2F, 1.41F, -2.42F, 4, 1, 4, 0F, 0.03F, -0.2F, 0F, 0.42F, -0.2F, 0F, 0.42F, -0.2F, -1F, 0.03F, -0.2F, -1F, 0.03F, -0.2F, 0F, 0.42F, -0.2F, 0F, 0.42F, -0.2F, -1F, 0.03F, -0.2F, -1F); // Box 13
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-2F, 2.41F, -2.42F, 4, 1, 4, 0F, 0.03F, -0.2F, 0F, 0.42F, -0.2F, 0F, 0.42F, -0.2F, -1F, 0.03F, -0.2F, -1F, 0.03F, -0.2F, 0F, 0.42F, -0.2F, 0F, 0.42F, -0.2F, -1F, 0.03F, -0.2F, -1F); // Box 14
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(0F, 4F, -4F, 1, 1, 1, 0F, -0.35F, -0.75F, -0.93F, 0.05F, -0.75F, -0.93F, 0.05F, -0.75F, 0.4F, -0.35F, -0.75F, 0.4F, -0.4F, 1.1F, -0.93F, 0F, 1.1F, -0.93F, 0F, 1.1F, 0.4F, -0.4F, 1.1F, 0.4F); // Knee plate
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(1F, 3F, -3F, 1, 1, 1, 0F, -0.35F, -0.55F, -0.57F, 0.44F, -0.55F, -0.57F, 0.44F, -0.55F, 1.8F, -0.35F, -0.55F, 1.8F, -0.35F, 0.7F, -0.57F, 0.44F, 0.7F, -0.57F, 0.44F, 0.7F, 1.8F, -0.35F, 0.7F, 1.8F); // Thigh marking
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[10];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 38
		rightLegModel[1] = new ModelRendererTurbo(this, 41, 17, textureX, textureY); // Box 42
		rightLegModel[2] = new ModelRendererTurbo(this, 49, 1, textureX, textureY); // Box 45
		rightLegModel[3] = new ModelRendererTurbo(this, 49, 9, textureX, textureY); // Box 46
		rightLegModel[4] = new ModelRendererTurbo(this, 17, 17, textureX, textureY); // Box 47
		rightLegModel[5] = new ModelRendererTurbo(this, 1, 41, textureX, textureY); // Box 15
		rightLegModel[6] = new ModelRendererTurbo(this, 1, 41, textureX, textureY); // Box 16
		rightLegModel[7] = new ModelRendererTurbo(this, 19, 41, textureX, textureY); // Box 17
		rightLegModel[8] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Knee plate
		rightLegModel[9] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh marking

		rightLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 0.5F, 0.4F, 0.02F, 0.5F, 0.4F, 0.02F, 1F, 0.4F, 0.41F, 1F, 0.4F); // Box 42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, 0.7F, 1F, 0.01F, 0.7F, 1F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0.7F, 1F, 0.01F, 0.7F, 1F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, 0F, 1F, 0.09F, 0.7F, 1F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0F, 1F, 0.09F, 0.7F, 1F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.5F, 0.7F, 1F, 0.02F, 0F, 1F, 0.02F, -0.3F, 0.4F, 0.5F, -0.3F, 0.4F, 0.5F, 0.7F, 1F, 0.02F, 0F, 1F, 0.02F, -0.3F, 0.4F, 0.5F, -0.3F, 0.4F); // Box 47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2F, 1.41F, -2.42F, 4, 1, 4, 0F, 0.42F, -0.2F, 0F, 0.03F, -0.2F, 0F, 0.03F, -0.2F, -1F, 0.42F, -0.2F, -1F, 0.42F, -0.2F, 0F, 0.03F, -0.2F, 0F, 0.03F, -0.2F, -1F, 0.42F, -0.2F, -1F); // Box 15
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2F, 2.41F, -2.42F, 4, 1, 4, 0F, 0.42F, -0.2F, 0F, 0.03F, -0.2F, 0F, 0.03F, -0.2F, -1F, 0.42F, -0.2F, -1F, 0.42F, -0.2F, 0F, 0.03F, -0.2F, 0F, 0.03F, -0.2F, -1F, 0.42F, -0.2F, -1F); // Box 16
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.01F, 1.91F, -2F, 4, 2, 4, 0F, 0.42F, 2.4F, -1.8F, 0.03F, 0.4F, -1.8F, 0.03F, 0.4F, -1.8F, 0.42F, 2.4F, -1.8F, 0.42F, 0.75F, -1.8F, 0.03F, 0.75F, -1.8F, 0.03F, 0.8F, -1.8F, 0.42F, 0.8F, -1.8F); // Box 17
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-2F, 4F, -4F, 1, 1, 1, 0F, -0.95F, -0.75F, -0.93F, 0.65F, -0.75F, -0.93F, 0.65F, -0.75F, 0.4F, -0.95F, -0.75F, 0.4F, -1F, 1.1F, -0.93F, 0.6F, 1.1F, -0.93F, 0.6F, 1.1F, 0.4F, -1F, 1.1F, 0.4F); // Knee plate
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-3F, 3F, -3F, 1, 1, 1, 0F, -0.56F, -0.55F, -0.57F, 0.65F, -0.55F, -0.57F, 0.65F, -0.55F, 1.8F, -0.56F, -0.55F, 1.8F, -0.56F, 0.7F, -0.57F, 0.65F, 0.7F, -0.57F, 0.65F, 0.7F, 1.8F, -0.56F, 0.7F, 1.8F); // Thigh marking
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);
	}
}
