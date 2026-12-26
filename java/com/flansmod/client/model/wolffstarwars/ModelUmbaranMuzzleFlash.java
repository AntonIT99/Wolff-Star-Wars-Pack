// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranMuzzleFlash

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelFlash;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelUmbaranMuzzleFlash extends ModelFlash //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelUmbaranMuzzleFlash() //Same as Filename
	{
		flashModel = new ModelRendererTurbo[3][3];

		flashModel[0][0] = new ModelRendererTurbo(this, 64, 34, textureX, textureY); // Flare
		flashModel[0][1] = new ModelRendererTurbo(this, 46, 0, textureX, textureY); // Flare
		flashModel[0][2] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Star

		flashModel[0][0].addShapeBox(0F, -1.755F, -0.02F, 14, 8, 1, 0F, 0F, 0F, 0F, -7F, 0F, 0F, -7F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -4.49F, 0F, -7F, -4.49F, 0F, -7F, -4.49F, -0.96F, 0F, -4.49F, -0.96F); // Flare
		flashModel[0][0].setRotationPoint(0F, 0F, 0F);
		flashModel[0][0].glow = true;

		flashModel[0][1].addShapeBox(0F, -0.02F, -1.755F, 14, 1, 8, 0F, 0F, 0F, 0F, -7F, 0F, 0F, -7F, 0F, -4.49F, 0F, 0F, -4.49F, 0F, -0.96F, 0F, -7F, -0.96F, 0F, -7F, -0.96F, -4.49F, 0F, -0.96F, -4.49F); // Flare
		flashModel[0][1].setRotationPoint(0F, 0F, 0F);
		flashModel[0][1].glow = true;

		flashModel[0][2].addShapeBox(0.58F, -4F, -4F, 1, 16, 16, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -8F, 0F, 0F, -8F, 0F, -8F, 0F, -0.96F, -8F, 0F, -0.96F, -8F, -8F, 0F, -8F, -8F); // Star
		flashModel[0][2].setRotationPoint(0F, 0F, 0F);
		flashModel[0][2].glow = true;

		flashModel[1][0] = new ModelRendererTurbo(this, 40, 9, textureX, textureY); // Flare
		flashModel[1][1] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Flare
		flashModel[1][2] = new ModelRendererTurbo(this, 34, 16, textureX, textureY); // Star

		flashModel[1][0].addShapeBox(0F, -1.495F, -0.02F, 17, 6, 1, 0F, 0F, 0F, 0F, -8.5F, 0F, 0F, -8.5F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -3.01F, 0F, -8.5F, -3.01F, 0F, -8.5F, -3.01F, -0.96F, 0F, -3.01F, -0.96F); // Flare
		flashModel[1][0].setRotationPoint(0F, 0F, 0F);
		flashModel[1][0].glow = true;

		flashModel[1][1].addShapeBox(0F, -0.02F, -1.495F, 17, 1, 6, 0F, 0F, 0F, 0F, -8.5F, 0F, 0F, -8.5F, 0F, -3.01F, 0F, 0F, -3.01F, 0F, -0.96F, 0F, -8.5F, -0.96F, 0F, -8.5F, -0.96F, -3.01F, 0F, -0.96F, -3.01F); // Flare
		flashModel[1][1].setRotationPoint(0F, 0F, 0F);
		flashModel[1][1].glow = true;

		flashModel[1][2].addShapeBox(0.58F, -3.5F, -3.5F, 1, 14, 14, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -7F, 0F, 0F, -7F, 0F, -7F, 0F, -0.96F, -7F, 0F, -0.96F, -7F, -7F, 0F, -7F, -7F); // Star
		flashModel[1][2].setRotationPoint(0F, 0F, 0F);
		flashModel[1][2].glow = true;

		flashModel[2][0] = new ModelRendererTurbo(this, 64, 16, textureX, textureY); // Flare
		flashModel[2][1] = new ModelRendererTurbo(this, 0, 7, textureX, textureY); // Flare
		flashModel[2][2] = new ModelRendererTurbo(this, 90, 0, textureX, textureY); // Star

		flashModel[2][0].addShapeBox(0F, -1.95F, -0.02F, 12, 8, 1, 0F, 0F, 0F, 0F, -6F, 0F, 0F, -6F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -4.1F, 0F, -6F, -4.1F, 0F, -6F, -4.1F, -0.96F, 0F, -4.1F, -0.96F); // Flare
		flashModel[2][0].setRotationPoint(0F, 0F, 0F);
		flashModel[2][0].glow = true;

		flashModel[2][1].addShapeBox(0F, -0.02F, -1.95F, 12, 1, 8, 0F, 0F, 0F, 0F, -6F, 0F, 0F, -6F, 0F, -4.1F, 0F, 0F, -4.1F, 0F, -0.96F, 0F, -6F, -0.96F, 0F, -6F, -0.96F, -4.1F, 0F, -0.96F, -4.1F); // Flare
		flashModel[2][1].setRotationPoint(0F, 0F, 0F);
		flashModel[2][1].glow = true;

		flashModel[2][2].addShapeBox(0.58F, -4.2F, -4.2F, 1, 17, 17, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -8.6F, 0F, 0F, -8.6F, 0F, -8.6F, 0F, -0.96F, -8.6F, 0F, -0.96F, -8.6F, -8.6F, 0F, -8.6F, -8.6F); // Star
		flashModel[2][2].setRotationPoint(0F, 0F, 0F);
		flashModel[2][2].glow = true;

		flipAll();
	}
}
