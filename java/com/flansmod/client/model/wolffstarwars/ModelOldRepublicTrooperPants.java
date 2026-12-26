// This file is for Flan's Flying Mod Version 4.0.x+

// Model: OldRepublicTrooperPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelOldRepublicTrooperPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelOldRepublicTrooperPants() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[9];
		leftLegModel[0] = new ModelRendererTurbo(this, 28, 59, textureX, textureY); // Trousers
		leftLegModel[1] = new ModelRendererTurbo(this, 62, 0, textureX, textureY); // Thigh plate
		leftLegModel[2] = new ModelRendererTurbo(this, 52, 26, textureX, textureY); // Thigh rim
		leftLegModel[3] = new ModelRendererTurbo(this, 104, 26, textureX, textureY); // Thigh patch
		leftLegModel[4] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Knee strap
		leftLegModel[5] = new ModelRendererTurbo(this, 80, 52, textureX, textureY); // Knee cap top
		leftLegModel[6] = new ModelRendererTurbo(this, 80, 43, textureX, textureY); // Knee cap
		leftLegModel[7] = new ModelRendererTurbo(this, 74, 59, textureX, textureY); // Knee stripe top
		leftLegModel[8] = new ModelRendererTurbo(this, 56, 59, textureX, textureY); // Knee stripe

		leftLegModel[0].addShapeBox(-2.01F, -0.3F, -2.12F, 7, 20, 7, 0F, 0F, 0F, 0F, -2.87F, 0F, 0F, -2.87F, 0F, -2.76F, 0F, 0F, -2.76F, 0F, -7.7F, 0F, -2.87F, -7.7F, 0F, -2.87F, -7.7F, -2.76F, 0F, -7.7F, -2.76F); // Trousers
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.03F, 0.15F, -2.6F, 15, 10, 16, 0F, 0F, -1.4F, -0.1F, -10.47F, 0F, -0.1F, -10.47F, 0F, -10.9F, 0F, -1.15F, -10.9F, 0F, -6.75F, 0F, -10.39F, -6.75F, 0F, -10.39F, -6.75F, -10.8F, 0F, -6.75F, -10.8F); // Thigh plate
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-2.035F, 3.3F, -2.85F, 12, 3, 14, 0F, 0F, 0F, -0.1F, -7.245F, 0F, -0.1F, -7.245F, 0F, -8.43F, 0F, 0F, -8.43F, 0F, -2.35F, 0F, -7.165F, -1.95F, 0F, -7.165F, -2.3F, -8.37F, 0F, -2.35F, -8.37F); // Thigh rim
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(1.45F, 0.08F, -2.7F, 4, 9, 8, 0F, 0F, 0F, -0.06F, -2.83F, 0F, -0.06F, -2.83F, 0F, -5.5F, 0F, 0F, -5.5F, 0F, -6.08F, 0F, -2.77F, -6.08F, 0F, -2.77F, -6.08F, -5.5F, 0F, -6.08F, -5.5F); // Thigh patch
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2.03F, 4.95F, -2.3F, 11, 2, 12, 0F, 0F, 0F, 0F, -6.67F, 0F, 0F, -6.67F, 0F, -7.35F, 0F, 0F, -7.35F, 0F, -1.4F, 0F, -6.67F, -1.4F, 0F, -6.67F, -1.4F, -7.35F, 0F, -1.4F, -7.35F); // Knee strap
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-2.02F, 4.45F, -2.85F, 13, 3, 4, 0F, -0.77F, 0F, -0.05F, -9.63F, 0F, -0.05F, -9.28F, 0F, -3.15F, -0.42F, 0F, -3.15F, -0.27F, -2.25F, 0F, -9.13F, -2.25F, 0F, -8.71F, -2.25F, -2.85F, 0F, -2.25F, -2.85F); // Knee cap top
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-2.02F, 5.2F, -2.85F, 13, 5, 4, 0F, -0.27F, 0F, 0F, -9.13F, 0F, 0F, -8.71F, 0F, -2.85F, 0F, 0F, -2.85F, -1.07F, -3.85F, -0.1F, -9.93F, -3.85F, -0.1F, -9.38F, -3.85F, -3.15F, -0.52F, -3.85F, -3.15F); // Knee cap
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-0.95F, 4.35F, -3.25F, 6, 3, 3, 0F, -0.2F, 0F, -0.2F, -4.2F, 0F, -0.2F, -4.2F, 0F, -2.25F, -0.2F, 0F, -2.25F, 0F, -2.1F, 0F, -4F, -2.1F, 0F, -4F, -2.1F, -2.25F, 0F, -2.1F, -2.25F); // Knee stripe top
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(-0.95F, 5.25F, -3.25F, 6, 4, 3, 0F, 0F, 0F, 0F, -4F, 0F, 0F, -4F, 0F, -2.25F, 0F, 0F, -2.25F, -0.3F, -3.05F, -0.25F, -4.3F, -3.05F, -0.25F, -4.3F, -3.05F, -2.25F, -0.3F, -3.05F, -2.25F); // Knee stripe
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[9];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Trousers
		rightLegModel[1] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Thigh plate
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 26, textureX, textureY); // Thigh rim
		rightLegModel[3] = new ModelRendererTurbo(this, 104, 26, textureX, textureY); // Thigh patch
		rightLegModel[4] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Knee strap
		rightLegModel[5] = new ModelRendererTurbo(this, 46, 52, textureX, textureY); // Knee cap top
		rightLegModel[6] = new ModelRendererTurbo(this, 46, 43, textureX, textureY); // Knee cap
		rightLegModel[7] = new ModelRendererTurbo(this, 74, 59, textureX, textureY); // Knee stripe top
		rightLegModel[8] = new ModelRendererTurbo(this, 56, 59, textureX, textureY); // Knee stripe

		rightLegModel[0].addShapeBox(-2.12F, -0.3F, -2.12F, 7, 20, 7, 0F, 0F, 0F, 0F, -2.87F, 0F, 0F, -2.87F, 0F, -2.76F, 0F, 0F, -2.76F, 0F, -7.7F, 0F, -2.87F, -7.7F, 0F, -2.87F, -7.7F, -2.76F, 0F, -7.7F, -2.76F); // Trousers
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.58F, 0.15F, -2.6F, 15, 10, 16, 0F, -0.08F, 0F, -0.1F, -10.39F, -1.4F, -0.1F, -10.39F, -1.15F, -10.9F, -0.08F, 0F, -10.9F, 0F, -6.75F, 0F, -10.39F, -6.75F, 0F, -10.39F, -6.75F, -10.8F, 0F, -6.75F, -10.8F); // Thigh plate
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.8F, 3.3F, -2.85F, 12, 3, 14, 0F, -0.08F, 0F, -0.1F, -7.165F, 0F, -0.1F, -7.165F, 0F, -8.43F, -0.08F, 0F, -8.43F, 0F, -1.95F, 0F, -7.165F, -2.35F, 0F, -7.165F, -2.35F, -8.37F, 0F, -2.3F, -8.37F); // Thigh rim
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.68F, 0.08F, -2.7F, 4, 9, 8, 0F, -0.06F, 0F, -0.06F, -2.77F, 0F, -0.06F, -2.77F, 0F, -5.5F, -0.06F, 0F, -5.5F, 0F, -6.08F, 0F, -2.77F, -6.08F, 0F, -2.77F, -6.08F, -5.5F, 0F, -6.08F, -5.5F); // Thigh patch
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-2.3F, 4.95F, -2.3F, 11, 2, 12, 0F, 0F, 0F, 0F, -6.67F, 0F, 0F, -6.67F, 0F, -7.35F, 0F, 0F, -7.35F, 0F, -1.4F, 0F, -6.67F, -1.4F, 0F, -6.67F, -1.4F, -7.35F, 0F, -1.4F, -7.35F); // Knee strap
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2.27F, 4.45F, -2.85F, 13, 3, 4, 0F, -0.92F, 0F, -0.05F, -9.48F, 0F, -0.05F, -9.13F, 0F, -3.15F, -0.57F, 0F, -3.15F, -0.42F, -2.25F, 0F, -8.98F, -2.25F, 0F, -8.71F, -2.25F, -2.85F, 0F, -2.25F, -2.85F); // Knee cap top
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2.27F, 5.2F, -2.85F, 13, 5, 4, 0F, -0.42F, 0F, 0F, -8.98F, 0F, 0F, -8.71F, 0F, -2.85F, 0F, 0F, -2.85F, -1.22F, -3.85F, -0.1F, -9.78F, -3.85F, -0.1F, -9.23F, -3.85F, -3.15F, -0.67F, -3.85F, -3.15F); // Knee cap
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-1.05F, 4.35F, -3.25F, 6, 3, 3, 0F, -0.2F, 0F, -0.2F, -4.2F, 0F, -0.2F, -4.2F, 0F, -2.25F, -0.2F, 0F, -2.25F, 0F, -2.1F, 0F, -4F, -2.1F, 0F, -4F, -2.1F, -2.25F, 0F, -2.1F, -2.25F); // Knee stripe top
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-1.05F, 5.25F, -3.25F, 6, 4, 3, 0F, 0F, 0F, 0F, -4F, 0F, 0F, -4F, 0F, -2.25F, 0F, 0F, -2.25F, -0.3F, -3.05F, -0.25F, -4.3F, -3.05F, -0.25F, -4.3F, -3.05F, -2.25F, -0.3F, -3.05F, -2.25F); // Knee stripe
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);
	}
}
