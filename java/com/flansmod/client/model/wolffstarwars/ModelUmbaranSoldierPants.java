// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranSoldierPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelUmbaranSoldierPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelUmbaranSoldierPants() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[4];
		leftLegModel[0] = new ModelRendererTurbo(this, 52, 0, textureX, textureY); // Trousers
		leftLegModel[1] = new ModelRendererTurbo(this, 88, 75, textureX, textureY); // Knee cap 1
		leftLegModel[2] = new ModelRendererTurbo(this, 44, 65, textureX, textureY); // Knee cap 2
		leftLegModel[3] = new ModelRendererTurbo(this, 50, 50, textureX, textureY); // Knee cap 3

		leftLegModel[0].addShapeBox(-2.01F, -0.3F, -2.12F, 13, 37, 13, 0F, 0F, 0F, 0F, -8.87F, 0F, 0F, -8.87F, 0F, -8.76F, 0F, 0F, -8.76F, 0F, -24.7F, 0F, -8.87F, -24.7F, 0F, -8.87F, -24.7F, -8.76F, 0F, -24.7F, -8.76F); // Trousers
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-1.25F, 2F, -2.95F, 11, 5, 5, 0F, -1.08F, 0F, -0.5F, -9.48F, 0F, -0.5F, -9.3F, 0F, -4.15F, -0.85F, 0F, -4.15F, -0.45F, -4.25F, 0F, -8.85F, -4.25F, 0F, -8.45F, -4.25F, -3.95F, 0F, -4.25F, -3.95F); // Knee cap 1
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-1.85F, 2.75F, -3.2F, 15, 6, 7, 0F, -1.05F, 0F, -0.25F, -12.25F, 0F, -0.25F, -11.85F, 0F, -5.7F, -0.6F, 0F, -5.7F, -0.7F, -4.85F, 0F, -11.9F, -4.85F, 0F, -11.25F, -4.85F, -5.4F, 0F, -4.85F, -5.4F); // Knee cap 2
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-2.03F, 3.9F, -3.25F, 17, 7, 8, 0F, -0.88F, 0F, -0.05F, -13.72F, 0F, -0.05F, -13.07F, 0F, -6.35F, -0.18F, 0F, -6.35F, -0.78F, -5.3F, 0F, -13.62F, -5.3F, 0F, -12.86F, -5.3F, -6.25F, 0F, -5.3F, -6.25F); // Knee cap 3
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[4];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Trousers
		rightLegModel[1] = new ModelRendererTurbo(this, 88, 65, textureX, textureY); // Knee cap 1
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 65, textureX, textureY); // Knee cap 2
		rightLegModel[3] = new ModelRendererTurbo(this, 0, 50, textureX, textureY); // Knee cap 3

		rightLegModel[0].addShapeBox(-2.12F, -0.3F, -2.12F, 13, 37, 13, 0F, 0F, 0F, 0F, -8.87F, 0F, 0F, -8.87F, 0F, -8.76F, 0F, 0F, -8.76F, 0F, -24.7F, 0F, -8.87F, -24.7F, 0F, -8.87F, -24.7F, -8.76F, 0F, -24.7F, -8.76F); // Trousers
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-1.3F, 2F, -2.95F, 11, 5, 5, 0F, -1.03F, 0F, -0.5F, -9.53F, 0F, -0.5F, -9.3F, 0F, -4.15F, -0.85F, 0F, -4.15F, -0.4F, -4.25F, 0F, -8.9F, -4.25F, 0F, -8.45F, -4.25F, -3.95F, 0F, -4.25F, -3.95F); // Knee cap 1
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-1.9F, 2.75F, -3.2F, 15, 6, 7, 0F, -1F, 0F, -0.25F, -12.3F, 0F, -0.25F, -11.85F, 0F, -5.7F, -0.6F, 0F, -5.7F, -0.65F, -4.85F, 0F, -11.95F, -4.85F, 0F, -11.25F, -4.85F, -5.4F, 0F, -4.85F, -5.4F); // Knee cap 2
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.11F, 3.9F, -3.25F, 17, 7, 8, 0F, -0.86F, 0F, -0.05F, -13.74F, 0F, -0.05F, -13.04F, 0F, -6.35F, -0.21F, 0F, -6.35F, -0.76F, -5.3F, 0F, -13.64F, -5.3F, 0F, -12.86F, -5.3F, -6.25F, 0F, -5.3F, -6.25F); // Knee cap 3
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);
	}
}
