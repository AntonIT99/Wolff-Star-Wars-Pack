// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthMalgusPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthMalgusPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelDarthMalgusPants() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[4];
		leftLegModel[0] = new ModelRendererTurbo(this, 52, 0, textureX, textureY); // Trousers
		leftLegModel[1] = new ModelRendererTurbo(this, 48, 86, textureX, textureY); // Thigh padding
		leftLegModel[2] = new ModelRendererTurbo(this, 52, 50, textureX, textureY); // Thigh padding
		leftLegModel[3] = new ModelRendererTurbo(this, 52, 70, textureX, textureY); // Thigh padding

		leftLegModel[0].addShapeBox(-2.01F, -0.3F, -2.13F, 13, 37, 13, 0F, 0F, 0F, 0F, -8.86F, 0F, 0F, -8.86F, 0F, -8.74F, 0F, 0F, -8.74F, 0F, -24.7F, 0F, -8.86F, -24.7F, 0F, -8.86F, -24.7F, -8.74F, 0F, -24.7F, -8.74F); // Trousers
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(0.3F, 0.75F, -2.5F, 12, 6, 12, 0F, -1.4F, 0F, 0F, -9.84F, 0F, 0F, -9.84F, 0F, -8.9F, -1.4F, 0F, -11.5F, 0F, -4.65F, 0F, -9.84F, -4.65F, 0F, -9.84F, -4.65F, -8.3F, 0F, -4.65F, -11.5F); // Thigh padding
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-0.55F, 2.1F, -2.5F, 14, 8, 12, 0F, -0.85F, 0F, 0F, -10.99F, 0F, 0F, -10.99F, 0F, -8.3F, -0.85F, 0F, -11.5F, 0F, -5.5F, 0F, -10.99F, -5.5F, 0F, -10.99F, -5.5F, -8.3F, 0F, -5.5F, -11.5F); // Thigh padding
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-0.55F, 4.6F, -2.5F, 14, 4, 12, 0F, 0F, 0F, 0F, -10.99F, 0F, 0F, -10.99F, 0F, -8.3F, 0F, 0F, -11.5F, -0.45F, -2.85F, 0F, -10.99F, -2.85F, 0F, -10.99F, -2.85F, -8.9F, -0.45F, -2.85F, -11.5F); // Thigh padding
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[4];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Trousers
		rightLegModel[1] = new ModelRendererTurbo(this, 0, 86, textureX, textureY); // Thigh padding
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 50, textureX, textureY); // Thigh padding
		rightLegModel[3] = new ModelRendererTurbo(this, 0, 70, textureX, textureY); // Thigh padding

		rightLegModel[0].addShapeBox(-2.13F, -0.3F, -2.13F, 13, 37, 13, 0F, 0F, 0F, 0F, -8.86F, 0F, 0F, -8.86F, 0F, -8.74F, 0F, 0F, -8.74F, 0F, -24.7F, 0F, -8.86F, -24.7F, 0F, -8.86F, -24.7F, -8.74F, 0F, -24.7F, -8.74F); // Trousers
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.46F, 0.75F, -2.5F, 12, 6, 12, 0F, 0F, 0F, 0F, -11.24F, 0F, 0F, -11.24F, 0F, -11.5F, 0F, 0F, -8.9F, 0F, -4.65F, 0F, -9.84F, -4.65F, 0F, -9.84F, -4.65F, -11.5F, 0F, -4.65F, -8.3F); // Thigh padding
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.46F, 2.1F, -2.5F, 14, 8, 12, 0F, 0F, 0F, 0F, -11.84F, 0F, 0F, -11.84F, 0F, -11.5F, 0F, 0F, -8.3F, 0F, -5.5F, 0F, -10.99F, -5.5F, 0F, -10.99F, -5.5F, -11.5F, 0F, -5.5F, -8.3F); // Thigh padding
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.46F, 4.6F, -2.5F, 14, 4, 12, 0F, 0F, 0F, 0F, -10.99F, 0F, 0F, -10.99F, 0F, -11.5F, 0F, 0F, -8.3F, 0F, -2.85F, 0F, -11.44F, -2.85F, 0F, -11.44F, -2.85F, -11.5F, 0F, -2.85F, -8.9F); // Thigh padding
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);
	}
}
