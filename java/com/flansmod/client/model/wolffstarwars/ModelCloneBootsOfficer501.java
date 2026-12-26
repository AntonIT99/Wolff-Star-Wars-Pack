// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneBootsOfficer501

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneBootsOfficer501 extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelCloneBootsOfficer501() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[3];
		leftLegModel[0] = new ModelRendererTurbo(this, 1, 41, textureX, textureY); // Box 52
		leftLegModel[1] = new ModelRendererTurbo(this, 25, 41, textureX, textureY); // Box 53
		leftLegModel[2] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Ankle cuff

		leftLegModel[0].addShapeBox(-2F, 7.1F, -2F, 4, 3, 4, 0F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0F, 0.4F, 0.41F, 0F, 0.4F, 0.41F, 0F, 0.4F, 0.02F, 0F, 0.4F); // Box 52
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2F, 10.91F, -2F, 4, 1, 4, 0F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0.1F, 1.8F, 0.41F, 0.1F, 1.8F, 0.41F, 0.1F, 0.4F, 0.02F, 0.1F, 0.4F); // Box 53
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-3F, 9F, -3F, 1, 1, 1, 0F, -0.95F, -0.6F, -0.54F, 4.45F, -0.6F, -0.54F, 4.45F, -0.6F, 4.46F, -0.95F, -0.6F, 4.46F, -0.95F, 0.25F, -0.54F, 4.45F, 0.25F, -0.54F, 4.45F, 0.25F, 4.46F, -0.95F, 0.25F, 4.46F); // Ankle cuff
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[3];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 25, textureX, textureY); // Box 43
		rightLegModel[1] = new ModelRendererTurbo(this, 25, 25, textureX, textureY); // Box 44
		rightLegModel[2] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Ankle cuff

		rightLegModel[0].addShapeBox(-2F, 10.91F, -2F, 4, 1, 4, 0F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0.1F, 1.8F, 0.02F, 0.1F, 1.8F, 0.02F, 0.1F, 0.4F, 0.41F, 0.1F, 0.4F); // Box 43
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2F, 7.1F, -2F, 4, 3, 4, 0F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0F, 0.4F, 0.02F, 0F, 0.4F, 0.02F, 0F, 0.4F, 0.41F, 0F, 0.4F); // Box 44
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-3F, 9F, -3F, 1, 1, 1, 0F, -0.55F, -0.6F, -0.54F, 4.05F, -0.6F, -0.54F, 4.05F, -0.6F, 4.46F, -0.55F, -0.6F, 4.46F, -0.55F, 0.25F, -0.54F, 4.05F, 0.25F, -0.54F, 4.05F, 0.25F, 4.46F, -0.55F, 0.25F, 4.46F); // Ankle cuff
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);
	}
}
