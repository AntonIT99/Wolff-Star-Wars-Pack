// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthVaderBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthVaderBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelDarthVaderBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[9];
		leftLegModel[0] = new ModelRendererTurbo(this, 48, 48, textureX, textureY); // Shin guard 1
		leftLegModel[1] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Shin guard 2
		leftLegModel[2] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Shin guard 3
		leftLegModel[3] = new ModelRendererTurbo(this, 44, 62, textureX, textureY); // Boot shaft
		leftLegModel[4] = new ModelRendererTurbo(this, 44, 84, textureX, textureY); // Shoe
		leftLegModel[5] = new ModelRendererTurbo(this, 88, 73, textureX, textureY); // Instep
		leftLegModel[6] = new ModelRendererTurbo(this, 0, 89, textureX, textureY); // Toe
		leftLegModel[7] = new ModelRendererTurbo(this, 98, 0, textureX, textureY); // Toe sole
		leftLegModel[8] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Sole

		leftLegModel[0].addShapeBox(-2.07F, 4.4F, -3F, 14, 5, 9, 0F, -0.92F, 0F, -0.25F, -10.78F, 0F, -0.25F, -10.78F, 0F, -6.6F, -0.92F, 0F, -6.6F, 0F, -4.1F, 0F, -9.61F, -4.1F, 0F, -9.61F, -4.1F, -6.2F, 0F, -4.1F, -6.2F); // Shin guard 1
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.07F, 5.3F, -3F, 14, 7, 10, 0F, 0F, 0F, 0F, -9.61F, 0F, 0F, -9.61F, 0F, -7.2F, 0F, 0F, -7.2F, 0F, -4.9F, -0.05F, -9.63F, -4.9F, -0.05F, -9.63F, -4.9F, -6.7F, 0F, -4.9F, -6.7F); // Shin guard 2
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-2.07F, 7.4F, -2.95F, 14, 7, 10, 0F, 0F, 0F, 0F, -9.63F, 0F, 0F, -9.63F, 0F, -6.75F, 0F, 0F, -6.75F, 0F, -4.7F, -0.35F, -9.73F, -4.7F, -0.35F, -9.73F, -4.7F, -6.65F, 0F, -4.7F, -6.65F); // Shin guard 3
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-2.04F, 5.4F, -2.05F, 11, 11, 11, 0F, 0F, 0F, 0F, -6.76F, 0F, 0F, -6.76F, 0F, -6.7F, 0F, 0F, -6.7F, 0F, -6.8F, 0F, -6.76F, -6.8F, 0F, -6.76F, -6.8F, -6.7F, 0F, -6.8F, -6.7F); // Boot shaft
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2.09F, 9.5F, -2.2F, 11, 6, 11, 0F, 0F, 0F, 0F, -6.69F, 0F, 0F, -6.69F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -3.9F, 0F, -6.69F, -3.9F, 0F, -6.69F, -3.9F, -6.45F, 0F, -3.9F, -6.45F); // Shoe
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-2.03F, 9.6F, -3.6F, 12, 5, 6, 0F, -0.38F, 0F, -1.15F, -8.22F, 0F, -1.15F, -7.74F, 0F, -4.2F, 0F, 0F, -4.2F, -0.43F, -3.65F, 0F, -8.22F, -3.65F, 0F, -7.71F, -3.2F, -4.2F, 0F, -3.2F, -4.2F); // Instep
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-2.03F, 10.95F, -4.25F, 12, 3, 6, 0F, -0.48F, 0F, -0.65F, -8.27F, 0F, -0.65F, -7.73F, 0F, -4.15F, -0.005F, 0F, -4.15F, -0.43F, -2.4F, 0F, -8.22F, -2.4F, 0F, -7.67F, -2.4F, -4.15F, 0F, -2.4F, -4.15F); // Toe
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-2.045F, 11.5F, -4.35F, 11, 2, 4, 0F, -0.445F, 0F, 0F, -7.205F, 0F, 0F, -6.575F, 0F, -2.75F, 0F, 0F, -2.75F, -0.445F, -1.47F, 0F, -7.205F, -1.47F, 0F, -6.575F, -1.47F, -2.75F, 0F, -1.47F, -2.75F); // Toe sole
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(-2.12F, 11.5F, -3.1F, 11, 2, 14, 0F, 0F, 0F, 0F, -6.5F, 0F, 0F, -6.5F, 0F, -8.45F, 0F, 0F, -8.45F, 0F, -1.47F, 0F, -6.5F, -1.47F, 0F, -6.5F, -1.47F, -8.45F, 0F, -1.47F, -8.45F); // Sole
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[9];
		rightLegModel[0] = new ModelRendererTurbo(this, 48, 34, textureX, textureY); // Shin guard 1
		rightLegModel[1] = new ModelRendererTurbo(this, 50, 0, textureX, textureY); // Shin guard 2
		rightLegModel[2] = new ModelRendererTurbo(this, 48, 17, textureX, textureY); // Shin guard 3
		rightLegModel[3] = new ModelRendererTurbo(this, 0, 50, textureX, textureY); // Boot shaft
		rightLegModel[4] = new ModelRendererTurbo(this, 0, 72, textureX, textureY); // Shoe
		rightLegModel[5] = new ModelRendererTurbo(this, 88, 62, textureX, textureY); // Instep
		rightLegModel[6] = new ModelRendererTurbo(this, 88, 84, textureX, textureY); // Toe
		rightLegModel[7] = new ModelRendererTurbo(this, 98, 0, textureX, textureY); // Toe sole
		rightLegModel[8] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Sole

		rightLegModel[0].addShapeBox(-2.32F, 4.4F, -3F, 14, 5, 9, 0F, -1.17F, 0F, -0.25F, -10.53F, 0F, -0.25F, -10.53F, 0F, -6.6F, -1.17F, 0F, -6.6F, 0F, -4.1F, 0F, -9.61F, -4.1F, 0F, -9.61F, -4.1F, -6.2F, 0F, -4.1F, -6.2F); // Shin guard 1
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.32F, 5.3F, -3F, 14, 7, 10, 0F, 0F, 0F, 0F, -9.61F, 0F, 0F, -9.61F, 0F, -7.2F, 0F, 0F, -7.2F, -0.02F, -4.9F, -0.05F, -9.61F, -4.9F, -0.05F, -9.61F, -4.9F, -6.7F, -0.02F, -4.9F, -6.7F); // Shin guard 2
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.3F, 7.4F, -2.95F, 14, 7, 10, 0F, 0F, 0F, 0F, -9.63F, 0F, 0F, -9.63F, 0F, -6.75F, 0F, 0F, -6.75F, -0.1F, -4.7F, -0.35F, -9.63F, -4.7F, -0.35F, -9.63F, -4.7F, -6.65F, -0.1F, -4.7F, -6.65F); // Shin guard 3
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.2F, 5.4F, -2.05F, 11, 11, 11, 0F, 0F, 0F, 0F, -6.76F, 0F, 0F, -6.76F, 0F, -6.7F, 0F, 0F, -6.7F, 0F, -6.8F, 0F, -6.76F, -6.8F, 0F, -6.76F, -6.8F, -6.7F, 0F, -6.8F, -6.7F); // Boot shaft
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-2.22F, 9.5F, -2.2F, 11, 6, 11, 0F, 0F, 0F, 0F, -6.69F, 0F, 0F, -6.69F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -3.9F, 0F, -6.69F, -3.9F, 0F, -6.69F, -3.9F, -6.45F, 0F, -3.9F, -6.45F); // Shoe
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2.26F, 9.6F, -3.6F, 12, 5, 6, 0F, -0.51F, 0F, -1.15F, -8.09F, 0F, -1.15F, -7.71F, 0F, -4.2F, -0.03F, 0F, -4.2F, -0.51F, -3.65F, 0F, -8.14F, -3.65F, 0F, -7.71F, -3.2F, -4.2F, 0F, -3.2F, -4.2F); // Instep
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2.3F, 10.95F, -4.25F, 12, 3, 6, 0F, -0.6F, 0F, -0.65F, -8.15F, 0F, -0.65F, -7.675F, 0F, -4.15F, -0.06F, 0F, -4.15F, -0.55F, -2.4F, 0F, -8.1F, -2.4F, 0F, -7.67F, -2.4F, -4.15F, 0F, -2.4F, -4.15F); // Toe
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.38F, 11.5F, -4.35F, 11, 2, 4, 0F, -0.63F, 0F, 0F, -7.02F, 0F, 0F, -6.575F, 0F, -2.75F, 0F, 0F, -2.75F, -0.63F, -1.47F, 0F, -7.02F, -1.47F, 0F, -6.575F, -1.47F, -2.75F, 0F, -1.47F, -2.75F); // Toe sole
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-2.38F, 11.5F, -3.1F, 11, 2, 14, 0F, 0F, 0F, 0F, -6.5F, 0F, 0F, -6.5F, 0F, -8.45F, 0F, 0F, -8.45F, 0F, -1.47F, 0F, -6.5F, -1.47F, 0F, -6.5F, -1.47F, -8.45F, 0F, -1.47F, -8.45F); // Sole
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);
	}
}
