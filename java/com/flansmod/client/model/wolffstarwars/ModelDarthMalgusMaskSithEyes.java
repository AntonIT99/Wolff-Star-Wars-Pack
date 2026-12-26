// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthMalgusMaskSithEyes

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthMalgusMaskSithEyes extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelDarthMalgusMaskSithEyes() //Same as Filename
	{
		headModel = new ModelRendererTurbo[35];
		headModel[0] = new ModelRendererTurbo(this, 0, 78, textureX, textureY); // Nose bridge
		headModel[1] = new ModelRendererTurbo(this, 48, 72, textureX, textureY); // Mask ridge
		headModel[2] = new ModelRendererTurbo(this, 98, 29, textureX, textureY); // Nose side
		headModel[3] = new ModelRendererTurbo(this, 32, 110, textureX, textureY); // Nose side
		headModel[4] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Mask side
		headModel[5] = new ModelRendererTurbo(this, 0, 6, textureX, textureY); // Mask side
		headModel[6] = new ModelRendererTurbo(this, 92, 72, textureX, textureY); // Hose clamp
		headModel[7] = new ModelRendererTurbo(this, 92, 85, textureX, textureY); // Hose clamp
		headModel[8] = new ModelRendererTurbo(this, 96, 65, textureX, textureY); // Red button
		headModel[9] = new ModelRendererTurbo(this, 112, 65, textureX, textureY); // Red button
		headModel[10] = new ModelRendererTurbo(this, 82, 112, textureX, textureY); // Red button
		headModel[11] = new ModelRendererTurbo(this, 98, 112, textureX, textureY); // Red button
		headModel[12] = new ModelRendererTurbo(this, 82, 118, textureX, textureY); // Red button
		headModel[13] = new ModelRendererTurbo(this, 82, 112, textureX, textureY); // Red button
		headModel[14] = new ModelRendererTurbo(this, 48, 51, textureX, textureY); // Breathing hose
		headModel[15] = new ModelRendererTurbo(this, 50, 29, textureX, textureY); // Breathing hose
		headModel[16] = new ModelRendererTurbo(this, 48, 51, textureX, textureY); // Breathing hose
		headModel[17] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Breathing hose
		headModel[18] = new ModelRendererTurbo(this, 0, 35, textureX, textureY); // Breathing hose
		headModel[19] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Breathing hose
		headModel[20] = new ModelRendererTurbo(this, 96, 51, textureX, textureY); // Corrugated hose
		headModel[21] = new ModelRendererTurbo(this, 0, 96, textureX, textureY); // Corrugated hose
		headModel[22] = new ModelRendererTurbo(this, 32, 96, textureX, textureY); // Corrugated hose
		headModel[23] = new ModelRendererTurbo(this, 64, 98, textureX, textureY); // Corrugated hose
		headModel[24] = new ModelRendererTurbo(this, 96, 98, textureX, textureY); // Corrugated hose
		headModel[25] = new ModelRendererTurbo(this, 0, 110, textureX, textureY); // Corrugated hose
		headModel[26] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Hose behind the head
		headModel[27] = new ModelRendererTurbo(this, 110, 0, textureX, textureY); // Hose joint
		headModel[28] = new ModelRendererTurbo(this, 110, 12, textureX, textureY); // Hose joint
		headModel[29] = new ModelRendererTurbo(this, 58, 112, textureX, textureY); // Neck unit
		headModel[30] = new ModelRendererTurbo(this, 114, 112, textureX, textureY); // Neck strip
		headModel[31] = new ModelRendererTurbo(this, 50, 6, textureX, textureY); // Sith eye
		headModel[32] = new ModelRendererTurbo(this, 50, 6, textureX, textureY); // Sith eye
		headModel[33] = new ModelRendererTurbo(this, 50, 11, textureX, textureY); // Sith pupil
		headModel[34] = new ModelRendererTurbo(this, 50, 11, textureX, textureY); // Sith pupil

		headModel[0].addShapeBox(-0.95F, -4.15F, -5.65F, 10, 9, 9, 0F, -0.5F, 0F, -0.95F, -8.6F, 0F, -0.95F, -8.6F, 0F, -7.25F, -0.5F, 0F, -7.25F, 0F, -7.8F, 0F, -8.1F, -7.8F, 0F, -8.1F, -7.8F, -7.25F, 0F, -7.8F, -7.25F); // Nose bridge
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-1.12F, -2.95F, -5.8F, 12, 14, 10, 0F, -0.17F, 0F, -0.15F, -9.93F, 0F, -0.15F, -9.93F, 0F, -8.1F, -0.17F, 0F, -8.1F, 0F, -11.35F, 0F, -9.76F, -11.35F, 0F, -9.76F, -11.35F, -8.1F, 0F, -11.35F, -8.1F); // Mask ridge
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-0.99F, -4.15F, -5.65F, 4, 9, 9, 0F, -0.29F, -0.15F, -1.5F, -3.46F, 0F, -0.95F, -3.46F, 0F, -7.25F, -0.29F, -0.15F, -7.25F, 0F, -7.8F, -0.15F, -3.94F, -7.8F, 0F, -3.94F, -7.8F, -7.25F, 0F, -7.8F, -7.25F); // Nose side
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(0.45F, -4.15F, -5.65F, 4, 9, 9, 0F, 0F, 0F, -0.95F, -3.75F, -0.15F, -1.5F, -3.75F, -0.15F, -7.25F, 0F, 0F, -7.25F, -0.48F, -7.8F, 0F, -3.46F, -7.8F, -0.15F, -3.46F, -7.8F, -7.25F, -0.48F, -7.8F, -7.25F); // Nose side
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-3F, -2.95F, -5.8F, 13, 17, 12, 0F, -1.45F, -0.02F, -1F, -10.95F, 0F, -0.15F, -10.95F, 0F, -10.1F, -1.45F, -0.02F, -10.1F, 0F, -14.55F, -1.05F, -11.12F, -14.35F, 0F, -11.12F, -14.35F, -10.1F, 0F, -14.55F, -10.1F); // Mask side
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(0.95F, -2.95F, -5.8F, 13, 17, 12, 0F, 0F, 0F, -0.15F, -12.4F, -0.02F, -1F, -12.4F, -0.02F, -10.1F, 0F, 0F, -10.1F, -0.17F, -14.35F, 0F, -10.95F, -14.55F, -1.05F, -10.95F, -14.55F, -10.1F, -0.17F, -14.35F, -10.1F); // Mask side
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-4.75F, -2F, -4.85F, 10, 5, 8, 0F, -0.45F, 0F, -0.4F, -7.6F, -0.4F, 0F, -7.6F, -0.4F, -6.15F, 0F, 0F, -6.15F, -0.55F, -3.85F, -0.4F, -7.95F, -3.55F, 0F, -7.95F, -3.55F, -6.15F, 0F, -3.85F, -6.15F); // Hose clamp
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(2.35F, -2F, -4.85F, 10, 5, 8, 0F, 0F, -0.4F, 0F, -8.05F, 0F, -0.4F, -7.6F, 0F, -6.15F, 0F, -0.4F, -6.15F, -0.35F, -3.55F, 0F, -8.15F, -3.85F, -0.4F, -7.6F, -3.85F, -6.15F, -0.35F, -3.55F, -6.15F); // Hose clamp
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-3.02F, -0.89F, -5.15F, 4, 2, 4, 0F, -0.157F, 0F, 0F, -3.617F, 0F, 0F, -3.617F, 0F, -3.45F, -0.157F, 0F, -3.45F, 0F, -1.843F, 0F, -3.46F, -1.843F, 0F, -3.46F, -1.843F, -3.45F, 0F, -1.843F, -3.45F); // Red button
		headModel[8].setRotationPoint(0F, 0F, 0F);
		headModel[8].glow = true;

		headModel[9].addShapeBox(-3.02F, -0.733F, -5.15F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.46F, 0F, 0F, -3.46F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -1.774F, 0F, -3.46F, -1.774F, 0F, -3.46F, -1.774F, -3.45F, 0F, -1.774F, -3.45F); // Red button
		headModel[9].setRotationPoint(0F, 0F, 0F);
		headModel[9].glow = true;

		headModel[10].addShapeBox(-3.02F, -0.507F, -5.15F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.46F, 0F, 0F, -3.46F, 0F, -3.45F, 0F, 0F, -3.45F, -0.157F, -1.843F, 0F, -3.617F, -1.843F, 0F, -3.617F, -1.843F, -3.45F, -0.157F, -1.843F, -3.45F); // Red button
		headModel[10].setRotationPoint(0F, 0F, 0F);
		headModel[10].glow = true;

		headModel[11].addShapeBox(2.48F, -0.89F, -5.15F, 4, 2, 4, 0F, -0.157F, 0F, 0F, -3.617F, 0F, 0F, -3.617F, 0F, -3.45F, -0.157F, 0F, -3.45F, 0F, -1.843F, 0F, -3.46F, -1.843F, 0F, -3.46F, -1.843F, -3.45F, 0F, -1.843F, -3.45F); // Red button
		headModel[11].setRotationPoint(0F, 0F, 0F);
		headModel[11].glow = true;

		headModel[12].addShapeBox(2.48F, -0.733F, -5.15F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.46F, 0F, 0F, -3.46F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -1.774F, 0F, -3.46F, -1.774F, 0F, -3.46F, -1.774F, -3.45F, 0F, -1.774F, -3.45F); // Red button
		headModel[12].setRotationPoint(0F, 0F, 0F);
		headModel[12].glow = true;

		headModel[13].addShapeBox(2.48F, -0.507F, -5.15F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.46F, 0F, 0F, -3.46F, 0F, -3.45F, 0F, 0F, -3.45F, -0.157F, -1.843F, 0F, -3.617F, -1.843F, 0F, -3.617F, -1.843F, -3.45F, -0.157F, -1.843F, -3.45F); // Red button
		headModel[13].setRotationPoint(0F, 0F, 0F);
		headModel[13].glow = true;

		headModel[14].addShapeBox(-4.92F, -2.63F, -3.05F, 5, 2, 19, 0F, -0.286F, -0.5F, 0F, -4.246F, -0.5F, 0F, -4.246F, 0F, -14.5F, -0.286F, 0F, -14.5F, 0F, -1.126F, 0F, -3.96F, -1.126F, 0F, -3.96F, -1.626F, -14.5F, 0F, -1.626F, -14.5F); // Breathing hose
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(-4.92F, -2.256F, -3.05F, 5, 3, 19, 0F, 0F, -0.5F, 0F, -3.96F, -0.5F, 0F, -3.96F, 0F, -14.5F, 0F, 0F, -14.5F, 0F, -1.888F, 0F, -3.96F, -1.888F, 0F, -3.96F, -2.388F, -14.5F, 0F, -2.388F, -14.5F); // Breathing hose
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(-4.92F, -1.644F, -3.05F, 5, 2, 19, 0F, 0F, -0.5F, 0F, -3.96F, -0.5F, 0F, -3.96F, 0F, -14.5F, 0F, 0F, -14.5F, -0.286F, -1.126F, 0F, -4.246F, -1.126F, 0F, -4.246F, -1.626F, -14.5F, -0.286F, -1.626F, -14.5F); // Breathing hose
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(3.88F, -2.63F, -3.05F, 5, 2, 19, 0F, -0.286F, -0.5F, 0F, -4.246F, -0.5F, 0F, -4.246F, 0F, -14.5F, -0.286F, 0F, -14.5F, 0F, -1.126F, 0F, -3.96F, -1.126F, 0F, -3.96F, -1.626F, -14.5F, 0F, -1.626F, -14.5F); // Breathing hose
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(3.88F, -2.256F, -3.05F, 5, 3, 19, 0F, 0F, -0.5F, 0F, -3.96F, -0.5F, 0F, -3.96F, 0F, -14.5F, 0F, 0F, -14.5F, 0F, -1.888F, 0F, -3.96F, -1.888F, 0F, -3.96F, -2.388F, -14.5F, 0F, -2.388F, -14.5F); // Breathing hose
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(3.88F, -1.644F, -3.05F, 5, 2, 19, 0F, 0F, -0.5F, 0F, -3.96F, -0.5F, 0F, -3.96F, 0F, -14.5F, 0F, 0F, -14.5F, -0.286F, -1.126F, 0F, -4.246F, -1.126F, 0F, -4.246F, -1.626F, -14.5F, -0.286F, -1.626F, -14.5F); // Breathing hose
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(-4.75F, -2.75F, 1.4F, 4, 2, 12, 0F, -0.22F, -0.3F, 0F, -3.42F, -0.3F, 0F, -3.37F, 0F, -9.1F, -0.27F, 0F, -9.1F, 0F, -1.425F, 0F, -3.2F, -1.425F, 0F, -3.15F, -1.725F, -9.1F, -0.05F, -1.725F, -9.1F); // Corrugated hose
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(-4.75F, -2.475F, 1.4F, 4, 2, 12, 0F, 0F, -0.3F, 0F, -3.2F, -0.3F, 0F, -3.15F, 0F, -9.1F, -0.05F, 0F, -9.1F, 0F, -1.25F, 0F, -3.2F, -1.25F, 0F, -3.15F, -1.55F, -9.1F, -0.05F, -1.55F, -9.1F); // Corrugated hose
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(-4.75F, -2.025F, 1.4F, 4, 2, 12, 0F, 0F, -0.3F, 0F, -3.2F, -0.3F, 0F, -3.15F, 0F, -9.1F, -0.05F, 0F, -9.1F, -0.22F, -1.425F, 0F, -3.42F, -1.425F, 0F, -3.37F, -1.725F, -9.1F, -0.27F, -1.725F, -9.1F); // Corrugated hose
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(3.9F, -2.75F, 1.4F, 4, 2, 12, 0F, -0.27F, -0.3F, 0F, -3.37F, -0.3F, 0F, -3.42F, 0F, -9.1F, -0.22F, 0F, -9.1F, -0.05F, -1.425F, 0F, -3.15F, -1.425F, 0F, -3.2F, -1.725F, -9.1F, 0F, -1.725F, -9.1F); // Corrugated hose
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(3.9F, -2.475F, 1.4F, 4, 2, 12, 0F, -0.05F, -0.3F, 0F, -3.15F, -0.3F, 0F, -3.2F, 0F, -9.1F, 0F, 0F, -9.1F, -0.05F, -1.25F, 0F, -3.15F, -1.25F, 0F, -3.2F, -1.55F, -9.1F, 0F, -1.55F, -9.1F); // Corrugated hose
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(3.9F, -2.025F, 1.4F, 4, 2, 12, 0F, -0.05F, -0.3F, 0F, -3.15F, -0.3F, 0F, -3.2F, 0F, -9.1F, 0F, 0F, -9.1F, -0.27F, -1.425F, 0F, -3.37F, -1.425F, 0F, -3.42F, -1.725F, -9.1F, -0.22F, -1.725F, -9.1F); // Corrugated hose
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(-4.4F, -2.7F, 4.02F, 27, 3, 3, 0F, 0F, 0F, 0F, -18.2F, 0F, 0F, -18.2F, 0F, -2.32F, 0F, 0F, -2.32F, 0F, -2.08F, 0F, -18.2F, -2.08F, 0F, -18.2F, -2.08F, -2.32F, 0F, -2.08F, -2.32F); // Hose behind the head
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(-4.95F, -3F, 3.75F, 4, 7, 5, 0F, 0F, 0F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -3.85F, 0F, 0F, -3.85F, 0F, -5.45F, 0F, -3.2F, -5.45F, 0F, -3.2F, -5.45F, -3.85F, 0F, -5.45F, -3.85F); // Hose joint
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(4.15F, -3F, 3.75F, 4, 7, 5, 0F, 0F, 0F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -3.85F, 0F, 0F, -3.85F, 0F, -5.45F, 0F, -3.2F, -5.45F, 0F, -3.2F, -5.45F, -3.85F, 0F, -5.45F, -3.85F); // Hose joint
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(-0.95F, -3.15F, 4.02F, 8, 7, 4, 0F, 0F, 0F, 0F, -6.1F, 0F, 0F, -6.1F, 0F, -3.02F, 0F, 0F, -3.02F, 0F, -5.25F, 0F, -6.1F, -5.25F, 0F, -6.1F, -5.25F, -3.02F, 0F, -5.25F, -3.02F); // Neck unit
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(-0.45F, -5.3F, 4F, 4, 9, 3, 0F, -0.13F, 0F, 0F, -3.23F, 0F, 0F, -3.23F, 0F, -2.7F, -0.13F, 0F, -2.7F, 0F, -6.8F, 0F, -3.1F, -6.8F, 0F, -3.1F, -6.8F, -2.25F, 0F, -6.8F, -2.25F); // Neck strip
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(-2F, -4F, -4.02F, 4, 4, 1, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -0.88F, 0F, 0F, -0.88F, 0F, -3F, 0F, -3F, -3F, 0F, -3F, -3F, -0.88F, 0F, -3F, -0.88F); // Sith eye
		headModel[31].setRotationPoint(0F, 0F, 0F);
		headModel[31].glow = true;

		headModel[32].addShapeBox(1F, -4F, -4.02F, 4, 4, 1, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -0.88F, 0F, 0F, -0.88F, 0F, -3F, 0F, -3F, -3F, 0F, -3F, -3F, -0.88F, 0F, -3F, -0.88F); // Sith eye
		headModel[32].setRotationPoint(0F, 0F, 0F);
		headModel[32].glow = true;

		headModel[33].addShapeBox(-1.75F, -3.75F, -4.05F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.88F, 0F, 0F, -0.88F, 0F, -1.5F, 0F, -1.5F, -1.5F, 0F, -1.5F, -1.5F, -0.88F, 0F, -1.5F, -0.88F); // Sith pupil
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(1.25F, -3.75F, -4.05F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.88F, 0F, 0F, -0.88F, 0F, -1.5F, 0F, -1.5F, -1.5F, 0F, -1.5F, -1.5F, -0.88F, 0F, -1.5F, -0.88F); // Sith pupil
		headModel[34].setRotationPoint(0F, 0F, 0F);
	}
}
