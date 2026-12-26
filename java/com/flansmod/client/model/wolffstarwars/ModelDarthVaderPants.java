// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthVaderPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthVaderPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelDarthVaderPants() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[1];
		leftLegModel[0] = new ModelRendererTurbo(this, 52, 0, textureX, textureY); // Padded trousers

		leftLegModel[0].addShapeBox(-2.01F, -0.3F, -2.12F, 13, 37, 13, 0F, 0F, 0F, 0F, -8.87F, 0F, 0F, -8.87F, 0F, -8.76F, 0F, 0F, -8.76F, 0F, -24.7F, 0F, -8.87F, -24.7F, 0F, -8.87F, -24.7F, -8.76F, 0F, -24.7F, -8.76F); // Padded trousers
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[1];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Padded trousers

		rightLegModel[0].addShapeBox(-2.12F, -0.3F, -2.12F, 13, 37, 13, 0F, 0F, 0F, 0F, -8.87F, 0F, 0F, -8.87F, 0F, -8.76F, 0F, 0F, -8.76F, 0F, -24.7F, 0F, -8.87F, -24.7F, 0F, -8.87F, -24.7F, -8.76F, 0F, -24.7F, -8.76F); // Padded trousers
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);
	}
}
