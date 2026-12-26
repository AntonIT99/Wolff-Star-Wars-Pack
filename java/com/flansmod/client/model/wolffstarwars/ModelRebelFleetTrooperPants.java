// This file is for Flan's Flying Mod Version 4.0.x+

// Model: RebelFleetTrooperPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelRebelFleetTrooperPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelRebelFleetTrooperPants() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[1];
		bodyModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Hips

		bodyModel[0].addShapeBox(-4.05F, 8.7F, -2.1F, 17, 7, 9, 0F, 0F, 0F, 0F, -8.9F, 0F, 0F, -8.9F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -3.64F, 0F, -8.9F, -3.64F, 0F, -8.9F, -3.64F, -4.8F, 0F, -3.64F, -4.8F); // Hips
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel = new ModelRendererTurbo[5];
		leftLegModel[0] = new ModelRendererTurbo(this, 36, 49, textureX, textureY); // Trouser leg
		leftLegModel[1] = new ModelRendererTurbo(this, 80, 30, textureX, textureY); // Trouser thigh
		leftLegModel[2] = new ModelRendererTurbo(this, 52, 15, textureX, textureY); // Trouser knee
		leftLegModel[3] = new ModelRendererTurbo(this, 0, 30, textureX, textureY); // Trouser blouse
		leftLegModel[4] = new ModelRendererTurbo(this, 72, 49, textureX, textureY); // Cargo pocket

		leftLegModel[0].addShapeBox(-2.01F, -0.3F, -2.12F, 9, 24, 9, 0F, 0F, 0F, 0F, -4.87F, 0F, 0F, -4.87F, 0F, -4.76F, 0F, 0F, -4.76F, 0F, -12.1F, 0F, -4.87F, -12.1F, 0F, -4.87F, -12.1F, -4.76F, 0F, -12.1F, -4.76F); // Trouser leg
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.03F, -0.25F, -2.36F, 9, 9, 10, 0F, -0.01F, 0F, -0.16F, -4.77F, 0F, -0.16F, -4.77F, 0F, -5.4F, -0.01F, 0F, -5.4F, 0F, -4.55F, 0F, -4.61F, -4.55F, 0F, -4.61F, -4.55F, -5.22F, 0F, -4.55F, -5.22F); // Trouser thigh
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-2.05F, 4.2F, -2.6F, 10, 4, 11, 0F, -0.02F, 0F, -0.24F, -5.59F, 0F, -0.24F, -5.59F, 0F, -5.98F, -0.02F, 0F, -5.98F, 0F, -2.5F, 0F, -5.33F, -2.5F, 0F, -5.33F, -2.5F, -5.72F, 0F, -2.5F, -5.72F); // Trouser knee
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-2.05F, 5.7F, -2.6F, 10, 3, 11, 0F, 0F, 0F, 0F, -5.33F, 0F, 0F, -5.33F, 0F, -5.72F, 0F, 0F, -5.72F, -0.01F, -1.95F, -0.18F, -5.53F, -1.95F, -0.18F, -5.53F, -1.95F, -5.92F, -0.01F, -1.95F, -5.92F); // Trouser blouse
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(2F, 0.75F, -1.7F, 2, 8, 8, 0F, 0F, 0F, 0F, -1.28F, 0F, -0.25F, -1.28F, 0F, -4.7F, 0F, 0F, -4.5F, 0F, -4.45F, 0F, -1.14F, -4.45F, -0.25F, -1.14F, -4.45F, -4.7F, 0F, -4.45F, -4.5F); // Cargo pocket
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[8];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 44, textureX, textureY); // Trouser leg
		rightLegModel[1] = new ModelRendererTurbo(this, 42, 30, textureX, textureY); // Trouser thigh
		rightLegModel[2] = new ModelRendererTurbo(this, 52, 0, textureX, textureY); // Trouser knee
		rightLegModel[3] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Trouser blouse
		rightLegModel[4] = new ModelRendererTurbo(this, 94, 0, textureX, textureY); // Cargo pocket
		rightLegModel[5] = new ModelRendererTurbo(this, 92, 49, textureX, textureY); // Holster
		rightLegModel[6] = new ModelRendererTurbo(this, 114, 0, textureX, textureY); // Holster loop
		rightLegModel[7] = new ModelRendererTurbo(this, 114, 11, textureX, textureY); // Pistol grip

		rightLegModel[0].addShapeBox(-2.12F, -0.3F, -2.12F, 9, 24, 9, 0F, 0F, 0F, 0F, -4.87F, 0F, 0F, -4.87F, 0F, -4.76F, 0F, 0F, -4.76F, 0F, -12.1F, 0F, -4.87F, -12.1F, 0F, -4.87F, -12.1F, -4.76F, 0F, -12.1F, -4.76F); // Trouser leg
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.36F, -0.25F, -2.36F, 9, 9, 10, 0F, -0.16F, 0F, -0.16F, -4.62F, 0F, -0.16F, -4.62F, 0F, -5.4F, -0.16F, 0F, -5.4F, 0F, -4.55F, 0F, -4.61F, -4.55F, 0F, -4.61F, -4.55F, -5.22F, 0F, -4.55F, -5.22F); // Trouser thigh
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.62F, 4.2F, -2.6F, 10, 4, 11, 0F, -0.26F, 0F, -0.24F, -5.35F, 0F, -0.24F, -5.35F, 0F, -5.98F, -0.26F, 0F, -5.98F, 0F, -2.5F, 0F, -5.33F, -2.5F, 0F, -5.33F, -2.5F, -5.72F, 0F, -2.5F, -5.72F); // Trouser knee
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.62F, 5.7F, -2.6F, 10, 3, 11, 0F, 0F, 0F, 0F, -5.33F, 0F, 0F, -5.33F, 0F, -5.72F, 0F, 0F, -5.72F, -0.2F, -1.95F, -0.18F, -5.34F, -1.95F, -0.18F, -5.34F, -1.95F, -5.92F, -0.2F, -1.95F, -5.92F); // Trouser blouse
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-2.86F, 0.75F, -1.7F, 2, 8, 8, 0F, -0.14F, 0F, -0.25F, -1.14F, 0F, 0F, -1.14F, 0F, -4.5F, -0.14F, 0F, -4.7F, 0F, -4.45F, -0.25F, -1.14F, -4.45F, 0F, -1.14F, -4.45F, -4.5F, 0F, -4.45F, -4.7F); // Cargo pocket
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3.45F, 0.55F, -1.75F, 3, 11, 6, 0F, 0F, 0F, 0F, -2.05F, 0F, 0F, -2.05F, 0F, -3.9F, 0F, 0F, -3.9F, -0.05F, -6.85F, -0.55F, -2.15F, -6.85F, -0.55F, -2.15F, -6.85F, -4.1F, -0.05F, -6.85F, -4.1F); // Holster
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3.1F, -1.8F, -1.5F, 2, 7, 4, 0F, -0.1F, 0F, 0F, -1.2F, 0F, 0F, -1.2F, 0F, -2.7F, -0.1F, 0F, -2.7F, 0F, -4.45F, 0F, -1.4F, -4.45F, 0F, -1.4F, -4.45F, -2.7F, 0F, -4.45F, -2.7F); // Holster loop
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-3.32F, -0.75F, -0.95F, 2, 5, 4, 0F, 0F, 0F, -0.6F, -1.38F, 0F, -0.6F, -1.38F, -0.2F, -2.5F, 0F, -0.2F, -2.5F, 0F, -3.55F, 0F, -1.38F, -3.55F, 0F, -1.38F, -3.55F, -2.85F, 0F, -3.55F, -2.85F); // Pistol grip
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);
	}
}
