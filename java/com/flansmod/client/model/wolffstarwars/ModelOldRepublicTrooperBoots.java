// This file is for Flan's Flying Mod Version 4.0.x+

// Model: OldRepublicTrooperBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelOldRepublicTrooperBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelOldRepublicTrooperBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[16];
		leftLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Greave cuff
		leftLegModel[1] = new ModelRendererTurbo(this, 52, 16, textureX, textureY); // Greave cuff lower
		leftLegModel[2] = new ModelRendererTurbo(this, 0, 64, textureX, textureY); // Greave ridge
		leftLegModel[3] = new ModelRendererTurbo(this, 92, 62, textureX, textureY); // Greave ridge lower
		leftLegModel[4] = new ModelRendererTurbo(this, 50, 32, textureX, textureY); // Shin guard
		leftLegModel[5] = new ModelRendererTurbo(this, 104, 13, textureX, textureY); // Shin stripe
		leftLegModel[6] = new ModelRendererTurbo(this, 0, 18, textureX, textureY); // Ankle strap
		leftLegModel[7] = new ModelRendererTurbo(this, 116, 15, textureX, textureY); // Ankle button
		leftLegModel[8] = new ModelRendererTurbo(this, 104, 19, textureX, textureY); // Ankle button
		leftLegModel[9] = new ModelRendererTurbo(this, 114, 20, textureX, textureY); // Ankle button
		leftLegModel[10] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Boot
		leftLegModel[11] = new ModelRendererTurbo(this, 96, 32, textureX, textureY); // Instep
		leftLegModel[12] = new ModelRendererTurbo(this, 96, 41, textureX, textureY); // Toe cap
		leftLegModel[13] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Instep stripe
		leftLegModel[14] = new ModelRendererTurbo(this, 104, 8, textureX, textureY); // Toe stripe
		leftLegModel[15] = new ModelRendererTurbo(this, 46, 50, textureX, textureY); // Sole

		leftLegModel[0].addShapeBox(-2.04F, 5.95F, -2.75F, 12, 4, 14, 0F, 0F, 0F, -0.05F, -7.24F, 0F, -0.05F, -7.24F, 0F, -8.5F, 0F, 0F, -8.5F, 0F, -2.6F, 0F, -7.18F, -2.6F, 0F, -7.18F, -2.6F, -8.45F, 0F, -2.6F, -8.45F); // Greave cuff
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.04F, 7.35F, -2.75F, 12, 2, 14, 0F, 0F, 0F, 0F, -7.18F, 0F, 0F, -7.18F, 0F, -8.45F, 0F, 0F, -8.45F, -0.005F, -1.35F, -0.2F, -7.46F, -1.35F, -0.2F, -7.46F, -1.6F, -8.65F, -0.005F, -1.6F, -8.65F); // Greave cuff lower
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-1.65F, 5.85F, -3.2F, 11, 5, 4, 0F, -0.9F, 0F, -0.05F, -8.5F, 0F, -0.05F, -7.6F, 0F, -3.4F, 0F, 0F, -3.4F, -0.9F, -3.35F, 0F, -8.5F, -3.35F, 0F, -7.6F, -3.35F, -3.4F, 0F, -3.35F, -3.4F); // Greave ridge
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1.95F, 7.5F, -3.2F, 13, 7, 5, 0F, -1.2F, 0F, 0F, -10.2F, 0F, 0F, -8.75F, 0F, -4.4F, 0F, 0F, -4.4F, -1.35F, -5.8F, -0.35F, -10.35F, -5.8F, -0.35F, -10.3F, -5.75F, -4.2F, -1.3F, -5.75F, -4.2F); // Greave ridge lower
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2.03F, 7.7F, -2.45F, 11, 6, 12, 0F, 0F, 0F, 0F, -6.55F, 0F, 0F, -6.55F, 0F, -7.05F, 0F, 0F, -7.05F, 0F, -3.8F, -0.15F, -6.69F, -3.8F, -0.15F, -6.69F, -3.8F, -7.2F, 0F, -3.8F, -7.2F); // Shin guard
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-0.6F, 8.6F, -2.75F, 4, 4, 2, 0F, 0F, 0F, 0F, -2.7F, 0F, 0F, -2.7F, 0F, -1.35F, 0F, 0F, -1.35F, -0.05F, -2.7F, -0.15F, -2.75F, -2.7F, -0.15F, -2.75F, -2.7F, -1.35F, -0.05F, -2.7F, -1.35F); // Shin stripe
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-2.04F, 9.75F, -2.85F, 12, 2, 13, 0F, 0F, 0F, -0.15F, -7.46F, 0F, -0.15F, -7.46F, 0F, -7.65F, 0F, 0F, -7.65F, 0F, -1.35F, 0F, -7.41F, -1.35F, 0F, -7.41F, -1.35F, -7.6F, 0F, -1.35F, -7.6F); // Ankle strap
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(2.4F, 9.89F, 0F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.62F, 0F, 0F, -1.62F, 0F, -2F, 0F, 0F, -2F, 0F, -1.58F, 0F, -1.62F, -1.58F, 0F, -1.62F, -1.58F, -2F, 0F, -1.58F, -2F); // Ankle button
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(2.4F, 9.6F, 0F, 2, 2, 3, 0F, 0F, 0F, -0.29F, -1.62F, 0F, -0.29F, -1.62F, 0F, -2.29F, 0F, 0F, -2.29F, 0F, -1.71F, 0F, -1.62F, -1.71F, 0F, -1.62F, -1.71F, -2F, 0F, -1.71F, -2F); // Ankle button
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(2.4F, 10.31F, 0F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.62F, 0F, 0F, -1.62F, 0F, -2F, 0F, 0F, -2F, 0F, -1.71F, -0.29F, -1.62F, -1.71F, -0.29F, -1.62F, -1.71F, -2.29F, 0F, -1.71F, -2.29F); // Ankle button
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(-2.03F, 10.3F, -2.3F, 11, 4, 12, 0F, 0F, 0F, 0F, -6.67F, 0F, 0F, -6.67F, 0F, -7.35F, 0F, 0F, -7.35F, 0F, -2.65F, 0F, -6.67F, -2.65F, 0F, -6.67F, -2.65F, -7.35F, 0F, -2.65F, -7.35F); // Boot
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(-2.02F, 10.35F, -3.95F, 11, 4, 5, 0F, -0.12F, 0F, -1.35F, -6.88F, 0F, -1.35F, -6.7F, 0F, -3.05F, 0F, 0F, -3.05F, -0.27F, -3.15F, 0F, -7.03F, -3.15F, 0F, -6.7F, -2.7F, -3.05F, 0F, -2.7F, -3.05F); // Instep
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(-2.02F, 11.2F, -4.1F, 11, 2, 5, 0F, -0.27F, 0F, -0.15F, -7.03F, 0F, -0.15F, -6.78F, 0F, -3.1F, -0.04F, 0F, -3.1F, -0.32F, -1.55F, 0F, -7.08F, -1.55F, 0F, -6.7F, -1.55F, -3.1F, 0F, -1.55F, -3.1F); // Toe cap
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(-0.5F, 10.22F, -4.05F, 4, 5, 3, 0F, 0F, 0F, -1.3F, -2.9F, 0F, -1.3F, -2.9F, -0.38F, -1.35F, 0F, -0.38F, -1.35F, 0F, -4.12F, 0F, -2.9F, -4.12F, 0F, -2.9F, -3.82F, -2.35F, 0F, -3.82F, -2.35F); // Instep stripe
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(-0.5F, 11.1F, -4.17F, 4, 2, 3, 0F, 0F, 0F, -0.12F, -2.9F, 0F, -0.12F, -2.9F, 0F, -2.33F, 0F, 0F, -2.33F, -0.1F, -1.65F, 0F, -3F, -1.65F, 0F, -3F, -1.65F, -2.33F, -0.1F, -1.65F, -2.33F); // Toe stripe
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		leftLegModel[15].addShapeBox(-2.045F, 11.62F, -4.16F, 9, 1, 14, 0F, 0F, 0F, 0F, -4.595F, 0F, 0F, -4.595F, 0F, -7.42F, 0F, 0F, -7.42F, 0F, -0.59F, 0F, -4.595F, -0.59F, 0F, -4.595F, -0.59F, -7.42F, 0F, -0.59F, -7.42F); // Sole
		leftLegModel[15].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[16];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Greave cuff
		rightLegModel[1] = new ModelRendererTurbo(this, 52, 0, textureX, textureY); // Greave cuff lower
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 64, textureX, textureY); // Greave ridge
		rightLegModel[3] = new ModelRendererTurbo(this, 92, 50, textureX, textureY); // Greave ridge lower
		rightLegModel[4] = new ModelRendererTurbo(this, 50, 32, textureX, textureY); // Shin guard
		rightLegModel[5] = new ModelRendererTurbo(this, 104, 13, textureX, textureY); // Shin stripe
		rightLegModel[6] = new ModelRendererTurbo(this, 0, 18, textureX, textureY); // Ankle strap
		rightLegModel[7] = new ModelRendererTurbo(this, 118, 0, textureX, textureY); // Ankle button
		rightLegModel[8] = new ModelRendererTurbo(this, 118, 5, textureX, textureY); // Ankle button
		rightLegModel[9] = new ModelRendererTurbo(this, 118, 10, textureX, textureY); // Ankle button
		rightLegModel[10] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Boot
		rightLegModel[11] = new ModelRendererTurbo(this, 96, 32, textureX, textureY); // Instep
		rightLegModel[12] = new ModelRendererTurbo(this, 96, 41, textureX, textureY); // Toe cap
		rightLegModel[13] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Instep stripe
		rightLegModel[14] = new ModelRendererTurbo(this, 104, 8, textureX, textureY); // Toe stripe
		rightLegModel[15] = new ModelRendererTurbo(this, 0, 49, textureX, textureY); // Sole

		rightLegModel[0].addShapeBox(-2.78F, 5.95F, -2.75F, 12, 4, 14, 0F, -0.06F, 0F, -0.05F, -7.18F, 0F, -0.05F, -7.18F, 0F, -8.5F, -0.06F, 0F, -8.5F, 0F, -2.6F, 0F, -7.18F, -2.6F, 0F, -7.18F, -2.6F, -8.45F, 0F, -2.6F, -8.45F); // Greave cuff
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.78F, 7.35F, -2.75F, 12, 2, 14, 0F, 0F, 0F, 0F, -7.18F, 0F, 0F, -7.18F, 0F, -8.45F, 0F, 0F, -8.45F, -0.28F, -1.35F, -0.2F, -7.185F, -1.35F, -0.2F, -7.185F, -1.6F, -8.65F, -0.28F, -1.6F, -8.65F); // Greave cuff lower
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1.75F, 5.85F, -3.2F, 11, 5, 4, 0F, -0.9F, 0F, -0.05F, -8.5F, 0F, -0.05F, -7.6F, 0F, -3.4F, 0F, 0F, -3.4F, -0.9F, -3.35F, 0F, -8.5F, -3.35F, 0F, -7.6F, -3.35F, -3.4F, 0F, -3.35F, -3.4F); // Greave ridge
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.3F, 7.5F, -3.2F, 13, 7, 5, 0F, -1.45F, 0F, 0F, -9.95F, 0F, 0F, -8.75F, 0F, -4.4F, 0F, 0F, -4.4F, -1.6F, -5.8F, -0.35F, -10.1F, -5.8F, -0.35F, -10.05F, -5.75F, -4.2F, -1.55F, -5.75F, -4.2F); // Greave ridge lower
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-2.42F, 7.7F, -2.45F, 11, 6, 12, 0F, 0F, 0F, 0F, -6.55F, 0F, 0F, -6.55F, 0F, -7.05F, 0F, 0F, -7.05F, -0.14F, -3.8F, -0.15F, -6.55F, -3.8F, -0.15F, -6.55F, -3.8F, -7.2F, -0.14F, -3.8F, -7.2F); // Shin guard
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-0.7F, 8.6F, -2.75F, 4, 4, 2, 0F, 0F, 0F, 0F, -2.7F, 0F, 0F, -2.7F, 0F, -1.35F, 0F, 0F, -1.35F, -0.05F, -2.7F, -0.15F, -2.75F, -2.7F, -0.15F, -2.75F, -2.7F, -1.35F, -0.05F, -2.7F, -1.35F); // Shin stripe
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2.55F, 9.75F, -2.85F, 12, 2, 13, 0F, -0.05F, 0F, -0.15F, -7.41F, 0F, -0.15F, -7.41F, 0F, -7.65F, -0.05F, 0F, -7.65F, 0F, -1.35F, 0F, -7.41F, -1.35F, 0F, -7.41F, -1.35F, -7.6F, 0F, -1.35F, -7.6F); // Ankle strap
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.78F, 9.89F, 0F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.62F, 0F, 0F, -1.62F, 0F, -2F, 0F, 0F, -2F, 0F, -1.58F, 0F, -1.62F, -1.58F, 0F, -1.62F, -1.58F, -2F, 0F, -1.58F, -2F); // Ankle button
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-2.78F, 9.6F, 0F, 2, 2, 3, 0F, 0F, 0F, -0.29F, -1.62F, 0F, -0.29F, -1.62F, 0F, -2.29F, 0F, 0F, -2.29F, 0F, -1.71F, 0F, -1.62F, -1.71F, 0F, -1.62F, -1.71F, -2F, 0F, -1.71F, -2F); // Ankle button
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-2.78F, 10.31F, 0F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.62F, 0F, 0F, -1.62F, 0F, -2F, 0F, 0F, -2F, 0F, -1.71F, -0.29F, -1.62F, -1.71F, -0.29F, -1.62F, -1.71F, -2.29F, 0F, -1.71F, -2.29F); // Ankle button
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-2.3F, 10.3F, -2.3F, 11, 4, 12, 0F, 0F, 0F, 0F, -6.67F, 0F, 0F, -6.67F, 0F, -7.35F, 0F, 0F, -7.35F, 0F, -2.65F, 0F, -6.67F, -2.65F, 0F, -6.67F, -2.65F, -7.35F, 0F, -2.65F, -7.35F); // Boot
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-2.28F, 10.35F, -3.95F, 11, 4, 5, 0F, -0.18F, 0F, -1.35F, -6.82F, 0F, -1.35F, -6.7F, 0F, -3.05F, 0F, 0F, -3.05F, -0.33F, -3.15F, 0F, -6.97F, -3.15F, 0F, -6.7F, -2.7F, -3.05F, 0F, -2.7F, -3.05F); // Instep
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-2.28F, 11.2F, -4.1F, 11, 2, 5, 0F, -0.33F, 0F, -0.15F, -6.97F, 0F, -0.15F, -6.74F, 0F, -3.1F, -0.08F, 0F, -3.1F, -0.38F, -1.55F, 0F, -7.02F, -1.55F, 0F, -6.7F, -1.55F, -3.1F, 0F, -1.55F, -3.1F); // Toe cap
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-0.6F, 10.22F, -4.05F, 4, 5, 3, 0F, 0F, 0F, -1.3F, -2.9F, 0F, -1.3F, -2.9F, -0.38F, -1.35F, 0F, -0.38F, -1.35F, 0F, -4.12F, 0F, -2.9F, -4.12F, 0F, -2.9F, -3.82F, -2.35F, 0F, -3.82F, -2.35F); // Instep stripe
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-0.6F, 11.1F, -4.17F, 4, 2, 3, 0F, 0F, 0F, -0.12F, -2.9F, 0F, -0.12F, -2.9F, 0F, -2.33F, 0F, 0F, -2.33F, -0.1F, -1.65F, 0F, -3F, -1.65F, 0F, -3F, -1.65F, -2.33F, -0.1F, -1.65F, -2.33F); // Toe stripe
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel[15].addShapeBox(-2.36F, 11.62F, -4.16F, 9, 1, 14, 0F, 0F, 0F, 0F, -4.595F, 0F, 0F, -4.595F, 0F, -7.42F, 0F, 0F, -7.42F, 0F, -0.59F, 0F, -4.595F, -0.59F, 0F, -4.595F, -0.59F, -7.42F, 0F, -0.59F, -7.42F); // Sole
		rightLegModel[15].setRotationPoint(0F, 0F, 0F);
	}
}
