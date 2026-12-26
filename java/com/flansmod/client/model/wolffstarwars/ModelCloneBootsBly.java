// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneBootsBly

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneBootsBly extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelCloneBootsBly() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[4];
		leftLegModel[0] = new ModelRendererTurbo(this, 1, 41, textureX, textureY); // Box 52
		leftLegModel[1] = new ModelRendererTurbo(this, 25, 41, textureX, textureY); // Box 53
		leftLegModel[2] = new ModelRendererTurbo(this, 2, 57, textureX, textureY); // Box 5
		leftLegModel[3] = new ModelRendererTurbo(this, 2, 57, textureX, textureY); // Foot stripe

		leftLegModel[0].addShapeBox(-2F, 7.1F, -2F, 4, 3, 4, 0F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0F, 0.4F, 0.41F, 0F, 0.4F, 0.41F, 0F, 0.4F, 0.02F, 0F, 0.4F); // Box 52
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2F, 10.91F, -2F, 4, 1, 4, 0F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0.1F, 1.8F, 0.41F, 0.1F, 1.8F, 0.41F, 0.1F, 0.4F, 0.02F, 0.1F, 0.4F); // Box 53
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-3F, 8F, -3F, 1, 1, 1, 0F, -0.97F, -0.1F, -0.59F, 4.42F, -1.1F, -0.59F, 4.42F, -1.1F, 4.41F, -0.97F, -0.1F, 4.41F, -0.97F, 1.1F, -0.59F, 4.42F, 1.1F, -0.59F, 4.42F, 1.1F, 4.41F, -0.97F, 1.1F, 4.41F); // Box 5
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-3F, 10F, -4F, 1, 1, 1, 0F, -0.97F, -0.75F, -1.098F, 4.42F, -0.75F, -1.098F, 4.42F, -0.75F, 1.8F, -0.97F, -0.75F, 1.8F, -0.97F, 0.35F, -0.656F, 4.42F, 0.35F, -0.656F, 4.42F, 0.35F, 1.8F, -0.97F, 0.35F, 1.8F); // Foot stripe
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[4];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 25, textureX, textureY); // Box 43
		rightLegModel[1] = new ModelRendererTurbo(this, 25, 25, textureX, textureY); // Box 44
		rightLegModel[2] = new ModelRendererTurbo(this, 2, 57, textureX, textureY); // Box 4
		rightLegModel[3] = new ModelRendererTurbo(this, 2, 57, textureX, textureY); // Foot stripe

		rightLegModel[0].addShapeBox(-2F, 10.91F, -2F, 4, 1, 4, 0F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0.1F, 1.8F, 0.02F, 0.1F, 1.8F, 0.02F, 0.1F, 0.4F, 0.41F, 0.1F, 0.4F); // Box 43
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2F, 7.1F, -2F, 4, 3, 4, 0F, 0.41F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.02F, 0.8F, 0.4F, 0.41F, 0.8F, 0.4F, 0.41F, 0F, 0.4F, 0.02F, 0F, 0.4F, 0.02F, 0F, 0.4F, 0.41F, 0F, 0.4F); // Box 44
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-3F, 8F, -3F, 1, 1, 1, 0F, -0.58F, -1.1F, -0.59F, 4.03F, -0.1F, -0.59F, 4.03F, -0.1F, 4.41F, -0.58F, -1.1F, 4.41F, -0.58F, 1.1F, -0.59F, 4.03F, 1.1F, -0.59F, 4.03F, 1.1F, 4.41F, -0.58F, 1.1F, 4.41F); // Box 4
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 10F, -4F, 1, 1, 1, 0F, -0.58F, -0.75F, -1.098F, 4.03F, -0.75F, -1.098F, 4.03F, -0.75F, 1.8F, -0.58F, -0.75F, 1.8F, -0.58F, 0.35F, -0.656F, 4.03F, 0.35F, -0.656F, 4.03F, 0.35F, 1.8F, -0.58F, 0.35F, 1.8F); // Foot stripe
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);
	}
}
