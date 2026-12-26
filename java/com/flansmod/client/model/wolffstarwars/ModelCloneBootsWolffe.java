// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneBootsWolffe

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneBootsWolffe extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelCloneBootsWolffe() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[7];
		leftLegModel[0] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 52
		leftLegModel[1] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 53
		leftLegModel[2] = new ModelRendererTurbo(this, 13, 0, textureX, textureY); // Shin teeth
		leftLegModel[3] = new ModelRendererTurbo(this, 37, 0, textureX, textureY); // Shin teeth
		leftLegModel[4] = new ModelRendererTurbo(this, 0, 17, textureX, textureY); // Shin teeth
		leftLegModel[5] = new ModelRendererTurbo(this, 27, 17, textureX, textureY); // Shin teeth
		leftLegModel[6] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Ankle band

		leftLegModel[0].addShapeBox(-3F, 6F, -3F, 1, 1, 1, 0F, -0.98F, -0.3F, -0.6F, 4.41F, -0.3F, -0.6F, 4.41F, -0.3F, 4.4F, -0.98F, -0.3F, 4.4F, -0.98F, 3.1F, -0.6F, 4.41F, 3.1F, -0.6F, 4.41F, 3.1F, 4.4F, -0.98F, 3.1F, 4.4F); // Box 52
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-3F, 10F, -4F, 1, 1, 1, 0F, -0.98F, -0.11F, -1.6F, 4.41F, -0.11F, -1.6F, 4.41F, -0.11F, 5.4F, -0.98F, -0.11F, 5.4F, -0.98F, 1.01F, -0.2F, 4.41F, 1.01F, -0.2F, 4.41F, 1.01F, 5.4F, -0.98F, 1.01F, 5.4F); // Box 53
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-3F, 6F, -3F, 11, 4, 1, 0F, -0.98F, -0.3F, -0.58F, -5.59F, -0.3F, -0.58F, -5.59F, -0.3F, -0.37F, -0.98F, -0.3F, -0.37F, -0.98F, -2.2F, -0.58F, -5.59F, -2.2F, -0.58F, -5.59F, -2.2F, -0.37F, -0.98F, -2.2F, -0.37F); // Shin teeth
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-3F, 6F, 2F, 11, 4, 1, 0F, -5.41F, -0.3F, -0.42F, -10.02F, -0.3F, -0.42F, -10.02F, -0.3F, -0.63F, -5.41F, -0.3F, -0.63F, -5.41F, -2.2F, -0.42F, -10.02F, -2.2F, -0.42F, -10.02F, -2.2F, -0.63F, -5.41F, -2.2F, -0.63F); // Shin teeth
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(2F, 6F, -3F, 12, 4, 1, 0F, -0.43F, -0.3F, -0.6F, -11.57F, -0.3F, -5.4F, -11.62F, -0.3F, 4.4F, -0.38F, -0.3F, -0.4F, -0.43F, -2.2F, -0.6F, -11.57F, -2.2F, -5.4F, -11.62F, -2.2F, 4.4F, -0.38F, -2.2F, -0.4F); // Shin teeth
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-3F, 6F, -3F, 12, 4, 1, 0F, -0.96F, -0.3F, -5.4F, -11.04F, -0.3F, -0.6F, -10.99F, -0.3F, -0.4F, -1.01F, -0.3F, 4.4F, -0.96F, -2.2F, -5.4F, -11.04F, -2.2F, -0.6F, -10.99F, -2.2F, -0.4F, -1.01F, -2.2F, 4.4F); // Shin teeth
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-3F, 9F, -3F, 1, 1, 1, 0F, -0.97F, -0.75F, -0.57F, 4.43F, -0.75F, -0.57F, 4.43F, -0.75F, 4.42F, -0.97F, -0.75F, 4.42F, -0.97F, 0.1F, -0.57F, 4.43F, 0.1F, -0.57F, 4.43F, 0.1F, 4.42F, -0.97F, 0.1F, 4.42F); // Ankle band
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[7];
		rightLegModel[0] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 43
		rightLegModel[1] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Box 44
		rightLegModel[2] = new ModelRendererTurbo(this, 13, 22, textureX, textureY); // Shin teeth
		rightLegModel[3] = new ModelRendererTurbo(this, 37, 23, textureX, textureY); // Shin teeth
		rightLegModel[4] = new ModelRendererTurbo(this, 47, 30, textureX, textureY); // Shin teeth
		rightLegModel[5] = new ModelRendererTurbo(this, 13, 32, textureX, textureY); // Shin teeth
		rightLegModel[6] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Ankle band

		rightLegModel[0].addShapeBox(-3F, 10F, -4F, 1, 1, 1, 0F, -0.59F, -0.11F, -1.6F, 4.02F, -0.11F, -1.6F, 4.02F, -0.11F, 5.4F, -0.59F, -0.11F, 5.4F, -0.59F, 1.01F, -0.2F, 4.02F, 1.01F, -0.2F, 4.02F, 1.01F, 5.4F, -0.59F, 1.01F, 5.4F); // Box 43
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3F, 6F, -3F, 1, 1, 1, 0F, -0.59F, -0.3F, -0.6F, 4.02F, -0.3F, -0.6F, 4.02F, -0.3F, 4.4F, -0.59F, -0.3F, 4.4F, -0.59F, 3.1F, -0.6F, 4.02F, 3.1F, -0.6F, 4.02F, 3.1F, 4.4F, -0.59F, 3.1F, 4.4F); // Box 44
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-3F, 6F, -3F, 11, 4, 1, 0F, -0.59F, -0.3F, -0.58F, -5.98F, -0.3F, -0.58F, -5.98F, -0.3F, -0.37F, -0.59F, -0.3F, -0.37F, -0.59F, -2.2F, -0.58F, -5.98F, -2.2F, -0.58F, -5.98F, -2.2F, -0.37F, -0.59F, -2.2F, -0.37F); // Shin teeth
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 6F, 2F, 11, 4, 1, 0F, -5.02F, -0.3F, -0.42F, -10.41F, -0.3F, -0.42F, -10.41F, -0.3F, -0.63F, -5.02F, -0.3F, -0.63F, -5.02F, -2.2F, -0.42F, -10.41F, -2.2F, -0.42F, -10.41F, -2.2F, -0.63F, -5.02F, -2.2F, -0.63F); // Shin teeth
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-3F, 6F, -3F, 12, 4, 1, 0F, -0.57F, -0.3F, -5.4F, -11.43F, -0.3F, -0.6F, -11.38F, -0.3F, -0.4F, -0.62F, -0.3F, 4.4F, -0.57F, -2.2F, -5.4F, -11.43F, -2.2F, -0.6F, -11.38F, -2.2F, -0.4F, -0.62F, -2.2F, 4.4F); // Shin teeth
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(1F, 6F, -3F, 12, 4, 1, 0F, -1.04F, -0.3F, -0.6F, -10.96F, -0.3F, -5.4F, -11.01F, -0.3F, 4.4F, -0.99F, -0.3F, -0.4F, -1.04F, -2.2F, -0.6F, -10.96F, -2.2F, -5.4F, -11.01F, -2.2F, 4.4F, -0.99F, -2.2F, -0.4F); // Shin teeth
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, 9F, -3F, 1, 1, 1, 0F, -0.57F, -0.75F, -0.57F, 4.03F, -0.75F, -0.57F, 4.03F, -0.75F, 4.42F, -0.57F, -0.75F, 4.42F, -0.57F, 0.1F, -0.57F, 4.03F, 0.1F, -0.57F, 4.03F, 0.1F, 4.42F, -0.57F, 0.1F, 4.42F); // Ankle band
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);
	}
}
