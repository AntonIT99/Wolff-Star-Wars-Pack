// This file is for Flan's Flying Mod Version 4.0.x+

// Model: RebelFleetTrooperBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelRebelFleetTrooperBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelRebelFleetTrooperBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[8];
		leftLegModel[0] = new ModelRendererTurbo(this, 50, 50, textureX, textureY); // Boot shaft
		leftLegModel[1] = new ModelRendererTurbo(this, 82, 17, textureX, textureY); // Boot shaft lower
		leftLegModel[2] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Boot strap
		leftLegModel[3] = new ModelRendererTurbo(this, 0, 69, textureX, textureY); // Boot heel
		leftLegModel[4] = new ModelRendererTurbo(this, 86, 79, textureX, textureY); // Instep
		leftLegModel[5] = new ModelRendererTurbo(this, 0, 85, textureX, textureY); // Toe
		leftLegModel[6] = new ModelRendererTurbo(this, 100, 50, textureX, textureY); // Toe sole
		leftLegModel[7] = new ModelRendererTurbo(this, 46, 69, textureX, textureY); // Sole

		leftLegModel[0].addShapeBox(-2.05F, 6.35F, -2.52F, 12, 6, 13, 0F, 0F, 0F, 0F, -7.4F, 0F, 0F, -7.4F, 0F, -7.88F, 0F, 0F, -7.88F, -0.01F, -3.75F, -0.12F, -7.53F, -3.75F, -0.12F, -7.53F, -3.75F, -7.98F, -0.01F, -3.75F, -7.98F); // Boot shaft
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.04F, 8.6F, -2.42F, 11, 5, 12, 0F, 0F, 0F, -0.02F, -6.54F, 0F, -0.02F, -6.54F, 0F, -7.08F, 0F, 0F, -7.08F, -0.005F, -3.2F, 0F, -6.66F, -3.2F, 0F, -6.66F, -3.2F, -7.22F, -0.005F, -3.2F, -7.22F); // Boot shaft lower
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-2.055F, 6.6F, -2.58F, 19, 3, 22, 0F, 0F, 0F, 0F, -14.345F, 0F, 0F, -14.345F, 0F, -16.72F, 0F, 0F, -16.72F, -0.002F, -2.5F, -0.03F, -14.375F, -2.5F, -0.03F, -14.375F, -2.5F, -16.76F, -0.002F, -2.5F, -16.76F); // Boot strap
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-2.04F, 10.3F, -2.36F, 11, 4, 12, 0F, 0F, 0F, 0F, -6.6F, 0F, 0F, -6.6F, 0F, -7.22F, 0F, 0F, -7.22F, 0F, -2.65F, 0F, -6.6F, -2.65F, 0F, -6.6F, -2.65F, -7.22F, 0F, -2.65F, -7.22F); // Boot heel
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2.035F, 9.9F, -3.6F, 11, 5, 5, 0F, -0.235F, 0F, -1.15F, -6.965F, 0F, -1.15F, -6.685F, 0F, -3.3F, -0.005F, 0F, -3.3F, -0.285F, -3.95F, 0F, -7.015F, -3.95F, 0F, -6.625F, -3.25F, -3.3F, 0F, -3.25F, -3.3F); // Instep
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-2.035F, 10.95F, -4.15F, 11, 3, 5, 0F, -0.285F, 0F, -0.55F, -7.015F, 0F, -0.55F, -6.665F, 0F, -3.05F, -0.005F, 0F, -3.05F, -0.385F, -2.3F, 0F, -7.115F, -2.3F, 0F, -6.625F, -2.3F, -3.05F, 0F, -2.3F, -3.05F); // Toe
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-2.045F, 11.6F, -4.25F, 9, 1, 4, 0F, -0.295F, 0F, 0F, -5.005F, 0F, 0F, -4.535F, 0F, -2.35F, 0F, 0F, -2.35F, -0.295F, -0.57F, 0F, -5.005F, -0.57F, 0F, -4.535F, -0.57F, -2.35F, 0F, -0.57F, -2.35F); // Toe sole
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-2.045F, 11.6F, -2.62F, 9, 1, 11, 0F, 0F, 0F, 0F, -4.535F, 0F, 0F, -4.535F, 0F, -5.88F, 0F, 0F, -5.88F, 0F, -0.57F, 0F, -4.535F, -0.57F, 0F, -4.535F, -0.57F, -5.88F, 0F, -0.57F, -5.88F); // Sole
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[8];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 50, textureX, textureY); // Boot shaft
		rightLegModel[1] = new ModelRendererTurbo(this, 82, 0, textureX, textureY); // Boot shaft lower
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Boot strap
		rightLegModel[3] = new ModelRendererTurbo(this, 82, 34, textureX, textureY); // Boot heel
		rightLegModel[4] = new ModelRendererTurbo(this, 86, 69, textureX, textureY); // Instep
		rightLegModel[5] = new ModelRendererTurbo(this, 46, 81, textureX, textureY); // Toe
		rightLegModel[6] = new ModelRendererTurbo(this, 100, 50, textureX, textureY); // Toe sole
		rightLegModel[7] = new ModelRendererTurbo(this, 46, 69, textureX, textureY); // Sole

		rightLegModel[0].addShapeBox(-2.55F, 6.35F, -2.52F, 12, 6, 13, 0F, 0F, 0F, 0F, -7.4F, 0F, 0F, -7.4F, 0F, -7.88F, 0F, 0F, -7.88F, -0.13F, -3.75F, -0.12F, -7.41F, -3.75F, -0.12F, -7.41F, -3.75F, -7.98F, -0.13F, -3.75F, -7.98F); // Boot shaft
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.42F, 8.6F, -2.42F, 11, 5, 12, 0F, 0F, 0F, -0.02F, -6.54F, 0F, -0.02F, -6.54F, 0F, -7.08F, 0F, 0F, -7.08F, -0.12F, -3.2F, 0F, -6.545F, -3.2F, 0F, -6.545F, -3.2F, -7.22F, -0.12F, -3.2F, -7.22F); // Boot shaft lower
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.6F, 6.6F, -2.58F, 19, 3, 22, 0F, 0F, 0F, 0F, -14.345F, 0F, 0F, -14.345F, 0F, -16.72F, 0F, 0F, -16.72F, -0.03F, -2.5F, -0.03F, -14.347F, -2.5F, -0.03F, -14.347F, -2.5F, -16.76F, -0.03F, -2.5F, -16.76F); // Boot strap
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.36F, 10.3F, -2.36F, 11, 4, 12, 0F, 0F, 0F, 0F, -6.6F, 0F, 0F, -6.6F, 0F, -7.22F, 0F, 0F, -7.22F, 0F, -2.65F, 0F, -6.6F, -2.65F, 0F, -6.6F, -2.65F, -7.22F, 0F, -2.65F, -7.22F); // Boot heel
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-2.34F, 9.9F, -3.6F, 11, 5, 5, 0F, -0.34F, 0F, -1.15F, -6.86F, 0F, -1.15F, -6.63F, 0F, -3.3F, -0.06F, 0F, -3.3F, -0.39F, -3.95F, 0F, -6.91F, -3.95F, 0F, -6.625F, -3.25F, -3.3F, 0F, -3.25F, -3.3F); // Instep
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2.34F, 10.95F, -4.15F, 11, 3, 5, 0F, -0.39F, 0F, -0.55F, -6.91F, 0F, -0.55F, -6.63F, 0F, -3.05F, -0.04F, 0F, -3.05F, -0.49F, -2.3F, 0F, -7.01F, -2.3F, 0F, -6.625F, -2.3F, -3.05F, 0F, -2.3F, -3.05F); // Toe
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2.42F, 11.6F, -4.25F, 9, 1, 4, 0F, -0.47F, 0F, 0F, -4.83F, 0F, 0F, -4.535F, 0F, -2.35F, 0F, 0F, -2.35F, -0.47F, -0.57F, 0F, -4.83F, -0.57F, 0F, -4.535F, -0.57F, -2.35F, 0F, -0.57F, -2.35F); // Toe sole
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.42F, 11.6F, -2.62F, 9, 1, 11, 0F, 0F, 0F, 0F, -4.535F, 0F, 0F, -4.535F, 0F, -5.88F, 0F, 0F, -5.88F, 0F, -0.57F, 0F, -4.535F, -0.57F, 0F, -4.535F, -0.57F, -5.88F, 0F, -0.57F, -5.88F); // Sole
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);
	}
}
