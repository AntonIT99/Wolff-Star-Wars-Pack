// This file is for Flan's Flying Mod Version 4.0.x+

// Model: MuzzleFlash

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelFlash;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelMuzzleFlash extends ModelFlash //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelMuzzleFlash() //Same as Filename
	{
		flashModel = new ModelRendererTurbo[3][3];

		flashModel[0][0] = new ModelRendererTurbo(this, 0, 60, textureX, textureY); // Flare
		flashModel[0][1] = new ModelRendererTurbo(this, 54, 0, textureX, textureY); // Flare
		flashModel[0][2] = new ModelRendererTurbo(this, 0, 18, textureX, textureY); // Star

		flashModel[0][0].addShapeBox(0F, -1.885F, -0.02F, 17, 8, 1, 0F, 0F, 0F, 0F, -8.5F, 0F, 0F, -8.5F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -4.23F, 0F, -8.5F, -4.23F, 0F, -8.5F, -4.23F, -0.96F, 0F, -4.23F, -0.96F); // Flare
		flashModel[0][0].setRotationPoint(0F, 0F, 0F);
		flashModel[0][0].glow = true;

		flashModel[0][1].addShapeBox(0F, -0.02F, -1.885F, 17, 1, 8, 0F, 0F, 0F, 0F, -8.5F, 0F, 0F, -8.5F, 0F, -4.23F, 0F, 0F, -4.23F, 0F, -0.96F, 0F, -8.5F, -0.96F, 0F, -8.5F, -0.96F, -4.23F, 0F, -0.96F, -4.23F); // Flare
		flashModel[0][1].setRotationPoint(0F, 0F, 0F);
		flashModel[0][1].glow = true;

		flashModel[0][2].addShapeBox(0.58F, -5.2F, -5.2F, 1, 21, 21, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -10.6F, 0F, 0F, -10.6F, 0F, -10.6F, 0F, -0.96F, -10.6F, 0F, -0.96F, -10.6F, -10.6F, 0F, -10.6F, -10.6F); // Star
		flashModel[0][2].setRotationPoint(0F, 0F, 0F);
		flashModel[0][2].glow = true;

		flashModel[1][0] = new ModelRendererTurbo(this, 44, 53, textureX, textureY); // Flare
		flashModel[1][1] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Flare
		flashModel[1][2] = new ModelRendererTurbo(this, 86, 53, textureX, textureY); // Star

		flashModel[1][0].addShapeBox(0F, -1.625F, -0.02F, 20, 7, 1, 0F, 0F, 0F, 0F, -10F, 0F, 0F, -10F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -3.75F, 0F, -10F, -3.75F, 0F, -10F, -3.75F, -0.96F, 0F, -3.75F, -0.96F); // Flare
		flashModel[1][0].setRotationPoint(0F, 0F, 0F);
		flashModel[1][0].glow = true;

		flashModel[1][1].addShapeBox(0F, -0.02F, -1.625F, 20, 1, 7, 0F, 0F, 0F, 0F, -10F, 0F, 0F, -10F, 0F, -3.75F, 0F, 0F, -3.75F, 0F, -0.96F, 0F, -10F, -0.96F, 0F, -10F, -0.96F, -3.75F, 0F, -0.96F, -3.75F); // Flare
		flashModel[1][1].setRotationPoint(0F, 0F, 0F);
		flashModel[1][1].glow = true;

		flashModel[1][2].addShapeBox(0.58F, -4.6F, -4.6F, 1, 19, 19, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -9.8F, 0F, 0F, -9.8F, 0F, -9.8F, 0F, -0.96F, -9.8F, 0F, -0.96F, -9.8F, -9.8F, 0F, -9.8F, -9.8F); // Star
		flashModel[1][2].setRotationPoint(0F, 0F, 0F);
		flashModel[1][2].glow = true;

		flashModel[2][0] = new ModelRendererTurbo(this, 94, 9, textureX, textureY); // Flare
		flashModel[2][1] = new ModelRendererTurbo(this, 0, 8, textureX, textureY); // Flare
		flashModel[2][2] = new ModelRendererTurbo(this, 48, 9, textureX, textureY); // Star

		flashModel[2][0].addShapeBox(0F, -2.145F, -0.02F, 15, 9, 1, 0F, 0F, 0F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -4.71F, 0F, -7.5F, -4.71F, 0F, -7.5F, -4.71F, -0.96F, 0F, -4.71F, -0.96F); // Flare
		flashModel[2][0].setRotationPoint(0F, 0F, 0F);
		flashModel[2][0].glow = true;

		flashModel[2][1].addShapeBox(0F, -0.02F, -2.145F, 15, 1, 9, 0F, 0F, 0F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -4.71F, 0F, 0F, -4.71F, 0F, -0.96F, 0F, -7.5F, -0.96F, 0F, -7.5F, -0.96F, -4.71F, 0F, -0.96F, -4.71F); // Flare
		flashModel[2][1].setRotationPoint(0F, 0F, 0F);
		flashModel[2][1].glow = true;

		flashModel[2][2].addShapeBox(0.58F, -5.4F, -5.4F, 1, 22, 22, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -11.2F, 0F, 0F, -11.2F, 0F, -11.2F, 0F, -0.96F, -11.2F, 0F, -0.96F, -11.2F, -11.2F, 0F, -11.2F, -11.2F); // Star
		flashModel[2][2].setRotationPoint(0F, 0F, 0F);
		flashModel[2][2].glow = true;

		flipAll();
	}
}
