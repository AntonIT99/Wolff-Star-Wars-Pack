// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneScoutBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneScoutBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelCloneScoutBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[8];
		leftLegModel[0] = new ModelRendererTurbo(this, 40, 0, textureX, textureY); // Box 52
		leftLegModel[1] = new ModelRendererTurbo(this, 0, 9, textureX, textureY); // Box 53
		leftLegModel[2] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shin strap
		leftLegModel[3] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Shin buckle
		leftLegModel[4] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shin strap
		leftLegModel[5] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Shin buckle
		leftLegModel[6] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Ankle
		leftLegModel[7] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Sole

		leftLegModel[0].addShapeBox(-3F, 6F, -3F, 4, 4, 5, 0F, -0.98F, -0.3F, -0.6F, 1.41F, -0.3F, -0.6F, 1.41F, -0.3F, 0.4F, -0.98F, -0.3F, 0.4F, -0.98F, 0.1F, -0.6F, 1.41F, 0.1F, -0.6F, 1.41F, 0.1F, 0.4F, -0.98F, 0.1F, 0.4F); // Box 52
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-3F, 10F, -4F, 4, 2, 6, 0F, -0.98F, -0.11F, -1.6F, 1.41F, -0.11F, -1.6F, 1.41F, -0.11F, 0.4F, -0.98F, -0.11F, 0.4F, -0.98F, 0.01F, -0.2F, 1.41F, 0.01F, -0.2F, 1.41F, 0.01F, 0.4F, -0.98F, 0.01F, 0.4F); // Box 53
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-3F, 7F, -1F, 1, 1, 1, 0F, -0.97F, 0F, -0.4F, 4.45F, 0F, -0.4F, 4.45F, 0F, 2.46F, -0.97F, 0F, 2.46F, -0.97F, -0.6F, -0.4F, 4.45F, -0.6F, -0.4F, 4.45F, -0.6F, 2.46F, -0.97F, -0.6F, 2.46F); // Shin strap
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(2F, 6F, -1F, 1, 1, 1, 0F, -0.4F, -0.9F, -0.5F, -0.38F, -0.9F, -0.5F, -0.38F, -0.9F, 0.3F, -0.4F, -0.9F, 0.3F, -0.4F, 0.5F, -0.5F, -0.38F, 0.5F, -0.5F, -0.38F, 0.5F, 0.3F, -0.4F, 0.5F, 0.3F); // Shin buckle
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-3F, 8F, -1F, 1, 1, 1, 0F, -0.97F, -0.6F, -0.4F, 4.45F, -0.6F, -0.4F, 4.45F, -0.6F, 2.46F, -0.97F, -0.6F, 2.46F, -0.97F, 0F, -0.4F, 4.45F, 0F, -0.4F, 4.45F, 0F, 2.46F, -0.97F, 0F, 2.46F); // Shin strap
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(2F, 8F, -1F, 1, 1, 1, 0F, -0.4F, -0.5F, -0.5F, -0.38F, -0.5F, -0.5F, -0.38F, -0.5F, 0.3F, -0.4F, -0.5F, 0.3F, -0.4F, 0.1F, -0.5F, -0.38F, 0.1F, -0.5F, -0.38F, 0.1F, 0.3F, -0.4F, 0.1F, 0.3F); // Shin buckle
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-3F, 10F, -3F, 1, 1, 1, 0F, -0.95F, 0F, -0.54F, 4.45F, 0F, -0.54F, 4.45F, 0F, 4.46F, -0.95F, 0F, 4.46F, -0.95F, -0.7F, -0.54F, 4.45F, -0.7F, -0.54F, 4.45F, -0.7F, 4.46F, -0.95F, -0.7F, 4.46F); // Ankle
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-3F, 11F, -4F, 1, 1, 1, 0F, -0.97F, -0.65F, -0.17F, 4.43F, -0.65F, -0.17F, 4.43F, -0.65F, 5.43F, -0.97F, -0.65F, 5.43F, -0.97F, 0.03F, -0.17F, 4.43F, 0.03F, -0.17F, 4.43F, 0.03F, 5.43F, -0.97F, 0.03F, 5.43F); // Sole
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[8];
		rightLegModel[0] = new ModelRendererTurbo(this, 20, 9, textureX, textureY); // Box 43
		rightLegModel[1] = new ModelRendererTurbo(this, 40, 9, textureX, textureY); // Box 44
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shin strap
		rightLegModel[3] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Shin buckle
		rightLegModel[4] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shin strap
		rightLegModel[5] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Shin buckle
		rightLegModel[6] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Ankle
		rightLegModel[7] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Sole

		rightLegModel[0].addShapeBox(-3F, 10F, -4F, 4, 2, 6, 0F, -0.59F, -0.11F, -1.6F, 1.02F, -0.11F, -1.6F, 1.02F, -0.11F, 0.4F, -0.59F, -0.11F, 0.4F, -0.59F, 0.01F, -0.2F, 1.02F, 0.01F, -0.2F, 1.02F, 0.01F, 0.4F, -0.59F, 0.01F, 0.4F); // Box 43
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3F, 6F, -3F, 4, 4, 5, 0F, -0.59F, -0.3F, -0.6F, 1.02F, -0.3F, -0.6F, 1.02F, -0.3F, 0.4F, -0.59F, -0.3F, 0.4F, -0.59F, 0.1F, -0.6F, 1.02F, 0.1F, -0.6F, 1.02F, 0.1F, 0.4F, -0.59F, 0.1F, 0.4F); // Box 44
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-3F, 7F, -1F, 1, 1, 1, 0F, -0.55F, 0F, -0.4F, 4.03F, 0F, -0.4F, 4.03F, 0F, 2.46F, -0.55F, 0F, 2.46F, -0.55F, -0.6F, -0.4F, 4.03F, -0.6F, -0.4F, 4.03F, -0.6F, 2.46F, -0.55F, -0.6F, 2.46F); // Shin strap
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, 6F, -1F, 1, 1, 1, 0F, -0.38F, -0.9F, -0.5F, -0.4F, -0.9F, -0.5F, -0.4F, -0.9F, 0.3F, -0.38F, -0.9F, 0.3F, -0.38F, 0.5F, -0.5F, -0.4F, 0.5F, -0.5F, -0.4F, 0.5F, 0.3F, -0.38F, 0.5F, 0.3F); // Shin buckle
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-3F, 8F, -1F, 1, 1, 1, 0F, -0.55F, -0.6F, -0.4F, 4.03F, -0.6F, -0.4F, 4.03F, -0.6F, 2.46F, -0.55F, -0.6F, 2.46F, -0.55F, 0F, -0.4F, 4.03F, 0F, -0.4F, 4.03F, 0F, 2.46F, -0.55F, 0F, 2.46F); // Shin strap
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3F, 8F, -1F, 1, 1, 1, 0F, -0.38F, -0.5F, -0.5F, -0.4F, -0.5F, -0.5F, -0.4F, -0.5F, 0.3F, -0.38F, -0.5F, 0.3F, -0.38F, 0.1F, -0.5F, -0.4F, 0.1F, -0.5F, -0.4F, 0.1F, 0.3F, -0.38F, 0.1F, 0.3F); // Shin buckle
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, 10F, -3F, 1, 1, 1, 0F, -0.55F, 0F, -0.54F, 4.05F, 0F, -0.54F, 4.05F, 0F, 4.46F, -0.55F, 0F, 4.46F, -0.55F, -0.7F, -0.54F, 4.05F, -0.7F, -0.54F, 4.05F, -0.7F, 4.46F, -0.55F, -0.7F, 4.46F); // Ankle
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-3F, 11F, -4F, 1, 1, 1, 0F, -0.57F, -0.65F, -0.17F, 4.03F, -0.65F, -0.17F, 4.03F, -0.65F, 5.43F, -0.57F, -0.65F, 5.43F, -0.57F, 0.03F, -0.17F, 4.03F, 0.03F, -0.17F, 4.03F, 0.03F, 5.43F, -0.57F, 0.03F, 5.43F); // Sole
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);
	}
}
