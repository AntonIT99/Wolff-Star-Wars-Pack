// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthMalgusBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthMalgusBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelDarthMalgusBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[14];
		leftLegModel[0] = new ModelRendererTurbo(this, 42, 55, textureX, textureY); // Boot shaft
		leftLegModel[1] = new ModelRendererTurbo(this, 46, 16, textureX, textureY); // Knee strap
		leftLegModel[2] = new ModelRendererTurbo(this, 88, 43, textureX, textureY); // Knee plate
		leftLegModel[3] = new ModelRendererTurbo(this, 76, 79, textureX, textureY); // Lower knee plate
		leftLegModel[4] = new ModelRendererTurbo(this, 70, 88, textureX, textureY); // Shin plate
		leftLegModel[5] = new ModelRendererTurbo(this, 44, 31, textureX, textureY); // Shin guard
		leftLegModel[6] = new ModelRendererTurbo(this, 102, 104, textureX, textureY); // Shin guard inner
		leftLegModel[7] = new ModelRendererTurbo(this, 46, 0, textureX, textureY); // Shoe
		leftLegModel[8] = new ModelRendererTurbo(this, 0, 98, textureX, textureY); // Instep
		leftLegModel[9] = new ModelRendererTurbo(this, 92, 0, textureX, textureY); // Toe
		leftLegModel[10] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Instep plate
		leftLegModel[11] = new ModelRendererTurbo(this, 92, 17, textureX, textureY); // Toe cap
		leftLegModel[12] = new ModelRendererTurbo(this, 92, 25, textureX, textureY); // Toe sole
		leftLegModel[13] = new ModelRendererTurbo(this, 84, 55, textureX, textureY); // Sole

		leftLegModel[0].addShapeBox(-2.05F, 5.7F, -2.22F, 10, 11, 11, 0F, 0F, 0F, 0F, -5.69F, 0F, 0F, -5.69F, 0F, -6.48F, 0F, 0F, -6.48F, 0F, -6.3F, 0F, -5.69F, -6.3F, 0F, -5.69F, -6.3F, -6.48F, 0F, -6.3F, -6.48F); // Boot shaft
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.07F, 5.55F, -2.32F, 11, 3, 12, 0F, 0F, 0F, 0F, -6.57F, 0F, 0F, -6.57F, 0F, -7.28F, 0F, 0F, -7.28F, 0F, -1.95F, 0F, -6.57F, -1.95F, 0F, -6.57F, -1.95F, -7.28F, 0F, -1.95F, -7.28F); // Knee strap
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-1.7F, 4.9F, -3F, 13, 5, 7, 0F, -0.2F, 0F, -0.2F, -9.7F, 0F, -0.2F, -9.7F, 0F, -5.2F, -0.2F, 0F, -6F, 0F, -3.8F, 0F, -9.4F, -3.8F, 0F, -9.4F, -3.8F, -5.2F, 0F, -3.8F, -6F); // Knee plate
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-1.65F, 6.15F, -2.95F, 13, 3, 6, 0F, 0F, 0F, 0F, -9.5F, 0F, 0F, -9.5F, 0F, -4.25F, 0F, 0F, -5.05F, -0.25F, -2.2F, -0.2F, -9.75F, -2.2F, -0.2F, -9.75F, -2.2F, -4.25F, -0.25F, -2.2F, -5.05F); // Lower knee plate
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-1.05F, 6.95F, -2.95F, 11, 17, 5, 0F, 0F, 0F, 0F, -8.8F, 0F, 0F, -8.8F, 0F, -4.05F, 0F, 0F, -4.05F, -0.1F, -13.65F, -0.25F, -8.95F, -13.65F, -0.25F, -8.95F, -13.65F, -4.05F, -0.1F, -13.65F, -4.05F); // Shin plate
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(1.05F, 7.2F, -2.65F, 11, 13, 11, 0F, -0.15F, 0F, 0F, -9.7F, 0F, -0.25F, -9.5F, -0.2F, -8.05F, -0.15F, 0F, -10.35F, 0F, -10F, -0.15F, -9.75F, -10.3F, -0.3F, -9.55F, -10.6F, -8.55F, 0F, -10F, -10.35F); // Shin guard
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-2F, 7.2F, -2.65F, 5, 13, 3, 0F, 0F, -0.1F, -0.2F, -4.1F, 0F, 0F, -4.1F, 0F, -2.35F, 0F, -0.1F, -2.35F, 0F, -10.4F, -0.25F, -4F, -10F, -0.15F, -4F, -10F, -2.35F, 0F, -10.4F, -2.35F); // Shin guard inner
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-2.09F, 10.1F, -2.25F, 11, 4, 12, 0F, 0F, 0F, 0F, -6.61F, 0F, 0F, -6.61F, 0F, -7.35F, 0F, 0F, -7.35F, 0F, -2.5F, 0F, -6.61F, -2.5F, 0F, -6.61F, -2.5F, -7.35F, 0F, -2.5F, -7.35F); // Shoe
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(-2.03F, 9.9F, -3.6F, 11, 4, 5, 0F, -0.38F, 0F, -1.15F, -7.22F, 0F, -1.15F, -6.66F, 0F, -3.2F, 0F, 0F, -3.2F, -0.43F, -2.95F, 0F, -7.22F, -2.95F, 0F, -6.64F, -2.5F, -3.2F, 0F, -2.5F, -3.2F); // Instep
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(-2.03F, 10.95F, -4.3F, 11, 3, 6, 0F, -0.48F, 0F, -0.7F, -7.27F, 0F, -0.7F, -6.66F, 0F, -3.6F, -0.005F, 0F, -3.6F, -0.43F, -2.4F, 0F, -7.22F, -2.4F, 0F, -6.62F, -2.4F, -3.6F, 0F, -2.4F, -3.6F); // Toe
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(-1.5F, 9.95F, -3.72F, 13, 6, 6, 0F, -0.25F, 0F, -1.02F, -10.15F, 0F, -1.02F, -9.9F, -0.15F, -4.18F, -0.05F, -0.15F, -4.18F, -0.15F, -5.25F, 0F, -10.05F, -5.25F, 0F, -9.85F, -4.95F, -4.58F, 0F, -4.95F, -4.58F); // Instep plate
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(-1.75F, 10.72F, -4.42F, 12, 3, 5, 0F, -0.45F, 0F, -0.67F, -8.8F, 0F, -0.67F, -8.35F, -0.03F, -3.18F, -0.05F, -0.03F, -3.18F, -0.45F, -2.37F, 0F, -8.8F, -2.37F, 0F, -8.25F, -2.32F, -3.48F, 0F, -2.32F, -3.48F); // Toe cap
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(-2.045F, 11.5F, -4.4F, 9, 1, 3, 0F, -0.445F, 0F, 0F, -5.205F, 0F, 0F, -4.535F, 0F, -1.7F, 0F, 0F, -1.7F, -0.445F, -0.47F, 0F, -5.205F, -0.47F, 0F, -4.535F, -0.47F, -1.7F, 0F, -0.47F, -1.7F); // Toe sole
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(-2.12F, 11.5F, -3.1F, 9, 1, 11, 0F, 0F, 0F, 0F, -4.46F, 0F, 0F, -4.46F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -0.47F, 0F, -4.46F, -0.47F, 0F, -4.46F, -0.47F, -5.4F, 0F, -0.47F, -5.4F); // Sole
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[14];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 55, textureX, textureY); // Boot shaft
		rightLegModel[1] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Knee strap
		rightLegModel[2] = new ModelRendererTurbo(this, 88, 31, textureX, textureY); // Knee plate
		rightLegModel[3] = new ModelRendererTurbo(this, 38, 77, textureX, textureY); // Lower knee plate
		rightLegModel[4] = new ModelRendererTurbo(this, 38, 86, textureX, textureY); // Shin plate
		rightLegModel[5] = new ModelRendererTurbo(this, 0, 31, textureX, textureY); // Shin guard
		rightLegModel[6] = new ModelRendererTurbo(this, 102, 88, textureX, textureY); // Shin guard inner
		rightLegModel[7] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shoe
		rightLegModel[8] = new ModelRendererTurbo(this, 0, 89, textureX, textureY); // Instep
		rightLegModel[9] = new ModelRendererTurbo(this, 92, 0, textureX, textureY); // Toe
		rightLegModel[10] = new ModelRendererTurbo(this, 84, 67, textureX, textureY); // Instep plate
		rightLegModel[11] = new ModelRendererTurbo(this, 92, 9, textureX, textureY); // Toe cap
		rightLegModel[12] = new ModelRendererTurbo(this, 92, 25, textureX, textureY); // Toe sole
		rightLegModel[13] = new ModelRendererTurbo(this, 84, 55, textureX, textureY); // Sole

		rightLegModel[0].addShapeBox(-2.26F, 5.7F, -2.22F, 10, 11, 11, 0F, 0F, 0F, 0F, -5.69F, 0F, 0F, -5.69F, 0F, -6.48F, 0F, 0F, -6.48F, 0F, -6.3F, 0F, -5.69F, -6.3F, 0F, -5.69F, -6.3F, -6.48F, 0F, -6.3F, -6.48F); // Boot shaft
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.36F, 5.55F, -2.32F, 11, 3, 12, 0F, 0F, 0F, 0F, -6.57F, 0F, 0F, -6.57F, 0F, -7.28F, 0F, 0F, -7.28F, 0F, -1.95F, 0F, -6.57F, -1.95F, 0F, -6.57F, -1.95F, -7.28F, 0F, -1.95F, -7.28F); // Knee strap
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1.9F, 4.9F, -3F, 13, 5, 7, 0F, -0.3F, 0F, -0.2F, -9.6F, 0F, -0.2F, -9.6F, 0F, -6F, -0.3F, 0F, -5.2F, 0F, -3.8F, 0F, -9.4F, -3.8F, 0F, -9.4F, -3.8F, -6F, 0F, -3.8F, -5.2F); // Knee plate
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-1.85F, 6.15F, -2.95F, 13, 3, 6, 0F, 0F, 0F, 0F, -9.5F, 0F, 0F, -9.5F, 0F, -5.05F, 0F, 0F, -4.25F, -0.25F, -2.2F, -0.2F, -9.75F, -2.2F, -0.2F, -9.75F, -2.2F, -5.05F, -0.25F, -2.2F, -4.25F); // Lower knee plate
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-1.15F, 6.95F, -2.95F, 11, 17, 5, 0F, 0F, 0F, 0F, -8.8F, 0F, 0F, -8.8F, 0F, -4.05F, 0F, 0F, -4.05F, -0.15F, -13.65F, -0.25F, -8.9F, -13.65F, -0.25F, -8.9F, -13.65F, -4.05F, -0.15F, -13.65F, -4.05F); // Shin plate
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2.55F, 7.2F, -2.65F, 11, 13, 11, 0F, -0.2F, 0F, -0.25F, -9.65F, 0F, 0F, -9.65F, 0F, -10.35F, 0F, -0.2F, -8.05F, -0.25F, -10.3F, -0.3F, -9.5F, -10F, -0.15F, -9.5F, -10F, -10.35F, -0.05F, -10.6F, -8.55F); // Shin guard
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(1F, 7.2F, -2.65F, 5, 13, 3, 0F, -0.1F, 0F, 0F, -4F, -0.1F, -0.2F, -4F, -0.1F, -2.35F, -0.1F, 0F, -2.35F, 0F, -10F, -0.15F, -4F, -10.4F, -0.25F, -4F, -10.4F, -2.35F, 0F, -10F, -2.35F); // Shin guard inner
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.3F, 10.1F, -2.25F, 11, 4, 12, 0F, 0F, 0F, 0F, -6.61F, 0F, 0F, -6.61F, 0F, -7.35F, 0F, 0F, -7.35F, 0F, -2.5F, 0F, -6.61F, -2.5F, 0F, -6.61F, -2.5F, -7.35F, 0F, -2.5F, -7.35F); // Shoe
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-2.33F, 9.9F, -3.6F, 11, 4, 5, 0F, -0.58F, 0F, -1.15F, -7.02F, 0F, -1.15F, -6.64F, 0F, -3.2F, -0.02F, 0F, -3.2F, -0.58F, -2.95F, 0F, -7.07F, -2.95F, 0F, -6.64F, -2.5F, -3.2F, 0F, -2.5F, -3.2F); // Instep
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-2.35F, 10.95F, -4.3F, 11, 3, 6, 0F, -0.65F, 0F, -0.7F, -7.1F, 0F, -0.7F, -6.625F, 0F, -3.6F, -0.04F, 0F, -3.6F, -0.6F, -2.4F, 0F, -7.05F, -2.4F, 0F, -6.62F, -2.4F, -3.6F, 0F, -2.4F, -3.6F); // Toe
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-1.65F, 9.95F, -3.72F, 13, 6, 6, 0F, -0.3F, 0F, -1.02F, -10.1F, 0F, -1.02F, -9.9F, -0.15F, -4.18F, -0.05F, -0.15F, -4.18F, -0.2F, -5.25F, 0F, -10F, -5.25F, 0F, -9.85F, -4.95F, -4.58F, 0F, -4.95F, -4.58F); // Instep plate
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-2F, 10.72F, -4.42F, 12, 3, 5, 0F, -0.55F, 0F, -0.67F, -8.7F, 0F, -0.67F, -8.3F, -0.03F, -3.18F, -0.1F, -0.03F, -3.18F, -0.55F, -2.37F, 0F, -8.7F, -2.37F, 0F, -8.25F, -2.32F, -3.48F, 0F, -2.32F, -3.48F); // Toe cap
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-2.42F, 11.5F, -4.4F, 9, 1, 3, 0F, -0.67F, 0F, 0F, -4.98F, 0F, 0F, -4.535F, 0F, -1.7F, 0F, 0F, -1.7F, -0.67F, -0.47F, 0F, -4.98F, -0.47F, 0F, -4.535F, -0.47F, -1.7F, 0F, -0.47F, -1.7F); // Toe sole
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-2.42F, 11.5F, -3.1F, 9, 1, 11, 0F, 0F, 0F, 0F, -4.46F, 0F, 0F, -4.46F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -0.47F, 0F, -4.46F, -0.47F, 0F, -4.46F, -0.47F, -5.4F, 0F, -0.47F, -5.4F); // Sole
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);
	}
}
