// This file is for Flan's Flying Mod Version 4.0.x+

// Model: ClonePantsIIFives

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelClonePantsIIFives extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelClonePantsIIFives() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[35];
		leftLegModel[0] = new ModelRendererTurbo(this, 25, 1, textureX, textureY); // Box 39
		leftLegModel[1] = new ModelRendererTurbo(this, 1, 33, textureX, textureY); // Box 48
		leftLegModel[2] = new ModelRendererTurbo(this, 49, 25, textureX, textureY); // Box 49
		leftLegModel[3] = new ModelRendererTurbo(this, 25, 33, textureX, textureY); // Box 50
		leftLegModel[4] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Box 51
		leftLegModel[5] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Kama rear
		leftLegModel[6] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Kama side
		leftLegModel[7] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		leftLegModel[8] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		leftLegModel[9] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		leftLegModel[10] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Kama front
		leftLegModel[11] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		leftLegModel[12] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		leftLegModel[13] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[14] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[15] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[16] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[17] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[18] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[19] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[20] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[21] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[22] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[23] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[24] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		leftLegModel[25] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh strap
		leftLegModel[26] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh strap
		leftLegModel[27] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh strap
		leftLegModel[28] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh box
		leftLegModel[29] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Thigh box flap
		leftLegModel[30] = new ModelRendererTurbo(this, 27, 52, textureX, textureY); // Thigh box clasp
		leftLegModel[31] = new ModelRendererTurbo(this, 27, 52, textureX, textureY); // Thigh box clasp
		leftLegModel[32] = new ModelRendererTurbo(this, 32, 52, textureX, textureY); // Holster
		leftLegModel[33] = new ModelRendererTurbo(this, 37, 52, textureX, textureY); // Holster strap
		leftLegModel[34] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Blaster grip

		leftLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.5F, 0.4F, 0.41F, 0.5F, 0.4F, 0.41F, 1F, 0.4F, 0.02F, 1F, 0.4F); // Box 48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.09F, 0.7F, 1F, 0.41F, 0F, 1F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F, 0.09F, 0.7F, 1F, 0.41F, 0F, 1F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F); // Box 49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.01F, 0.7F, 1F, 0.41F, 0.7F, 1F, 0.41F, -0.3F, 0.4F, 0.01F, -0.3F, 0.4F, 0.01F, 0.7F, 1F, 0.41F, 0.7F, 1F, 0.41F, -0.3F, 0.4F, 0.01F, -0.3F, 0.4F); // Box 50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.02F, 0F, 1F, 0.5F, 0.7F, 1F, 0.5F, -0.3F, 0.4F, 0.02F, -0.3F, 0.4F, 0.02F, 0F, 1F, 0.5F, 0.7F, 1F, 0.5F, -0.3F, 0.4F, 0.02F, -0.3F, 0.4F); // Box 51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-2F, -2F, 1F, 1, 1, 1, 0F, -0.1F, -0.25F, -0.75F, 3.75F, -0.25F, -0.75F, 3.75F, -0.25F, 0.5F, -0.1F, -0.25F, 0.5F, -0.1F, 6.25F, -1.5F, 3.75F, 6.25F, -1.5F, 3.75F, 6.25F, 1.25F, -0.1F, 6.25F, 1.25F); // Kama rear
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(2F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.25F, -1.25F, -0.25F, -0.25F, -1.25F, -0.25F, -0.25F, 3.75F, 0F, -0.25F, 3.75F, 0F, 6.25F, -0.3F, -0.25F, 6.25F, -0.3F, -0.25F, 6.25F, 5.25F, 0F, 6.25F, 5.25F); // Kama side
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-2F, 4F, 2F, 1, 1, 1, 0F, -0.07F, -0.93F, -0.6F, 3.79F, -0.93F, -0.6F, 3.79F, -0.93F, 0.256F, -0.07F, -0.93F, 0.256F, -0.07F, 0.29F, -0.6F, 3.79F, 0.29F, -0.6F, 3.79F, 0.29F, 0.29F, -0.07F, 0.29F, 0.29F); // Kama trim
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(1F, 4F, -3F, 1, 1, 1, 0F, -0.97F, -0.93F, -0.343F, 0.79F, -0.93F, -0.343F, 0.79F, -0.93F, 5.246F, -0.97F, -0.93F, 5.246F, -0.97F, 0.29F, -0.3F, 0.79F, 0.29F, -0.3F, 0.79F, 0.29F, 5.28F, -0.97F, 0.29F, 5.28F); // Kama trim
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(-2F, -2F, 2F, 1, 1, 1, 0F, -0.06F, -0.3F, -0.005F, -0.6F, -0.3F, -0.005F, -0.6F, -0.3F, -0.445F, -0.06F, -0.3F, -0.445F, -0.06F, 6.29F, -0.75F, -0.6F, 6.29F, -0.75F, -0.6F, 6.29F, 0.3F, -0.06F, 6.29F, 0.3F); // Kama trim
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(0F, -2F, -4F, 1, 1, 1, 0F, -0.75F, -0.25F, -1.38F, 1.75F, -0.25F, -1.38F, 1.75F, -0.25F, 1.25F, -0.75F, -0.25F, 1.25F, -1.1F, 6.25F, -0.8F, 1.75F, 6.25F, -0.8F, 1.75F, 6.25F, 0.3F, -1.1F, 6.25F, 0.3F); // Kama front
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(0F, -2F, -4F, 1, 1, 1, 0F, -0.7F, -0.25F, -1.33F, -0.05F, -0.25F, -1.33F, -0.05F, -0.25F, 1F, -0.7F, -0.25F, 1F, -1.05F, 6.29F, -0.75F, 0.3F, 6.29F, -0.75F, 0.3F, 6.29F, 0.4F, -1.05F, 6.29F, 0.4F); // Kama trim
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(1F, 4F, -4F, 1, 1, 1, 0F, -0.044F, -0.93F, -0.8F, 0.79F, -0.93F, -0.8F, 0.79F, -0.93F, 0.3F, -0.044F, -0.93F, 0.3F, -0.044F, 0.29F, -0.75F, 0.79F, 0.29F, -0.75F, 0.79F, 0.29F, 0.3F, -0.044F, 0.29F, 0.3F); // Kama trim
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(1F, -2F, -3F, 1, 1, 1, 0F, -0.3F, -0.25F, -0.35F, 0.75F, -0.25F, -0.35F, 0.75F, -0.25F, -0.42F, -0.3F, -0.25F, -0.42F, -0.3F, -0.631F, -0.34F, 0.75F, -0.187F, -0.303F, 0.75F, -0.187F, -0.467F, -0.3F, -0.631F, -0.43F); // Kama chevron
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(2F, -2F, -3F, 1, 1, 1, 0F, -0.6F, -0.25F, -0.45F, -0.22F, -0.25F, -0.45F, -0.22F, -0.25F, 3.4F, -0.6F, -0.25F, 3.4F, -0.6F, -0.11F, -0.45F, -0.22F, -0.11F, -0.45F, -0.22F, 1.1F, 3.4F, -0.6F, 1.1F, 3.4F); // Kama chevron
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		leftLegModel[15].addShapeBox(2F, -2F, 1F, 1, 1, 1, 0F, -0.6F, -0.25F, -0.4F, -0.22F, -0.25F, -0.4F, -0.22F, -0.25F, 0.85F, -0.6F, -0.25F, 0.85F, -0.6F, 1.1F, -0.4F, -0.22F, 1.1F, -0.4F, -0.22F, 0.656F, 0.85F, -0.6F, 0.656F, 0.85F); // Kama chevron
		leftLegModel[15].setRotationPoint(0F, 0F, 0F);

		leftLegModel[16].addShapeBox(-2F, -2F, 2F, 1, 1, 1, 0F, -0.4F, -0.25F, -0.3F, 3.75F, -0.25F, -0.3F, 3.75F, -0.25F, -0.47F, -0.4F, -0.25F, -0.47F, -0.4F, -0.72F, -0.303F, 3.75F, 0.579F, -0.442F, 3.75F, 0.579F, -0.328F, -0.4F, -0.72F, -0.467F); // Kama chevron
		leftLegModel[16].setRotationPoint(0F, 0F, 0F);

		leftLegModel[17].addShapeBox(1F, -1F, -3F, 1, 1, 1, 0F, -0.3F, -0.319F, -0.261F, 0.75F, -0.763F, -0.225F, 0.75F, -0.763F, -0.545F, -0.3F, -0.319F, -0.509F, -0.3F, 0.469F, -0.166F, 0.75F, 0.913F, -0.129F, 0.75F, 0.913F, -0.641F, -0.3F, 0.469F, -0.604F); // Kama chevron
		leftLegModel[17].setRotationPoint(0F, 0F, 0F);

		leftLegModel[18].addShapeBox(2F, -1F, -3F, 1, 1, 1, 0F, -0.6F, -0.84F, -0.45F, -0.22F, -0.84F, -0.45F, -0.22F, -2.05F, 3.4F, -0.6F, -2.05F, 3.4F, -0.6F, 0.99F, -0.45F, -0.22F, 0.99F, -0.45F, -0.22F, 2.2F, 3.4F, -0.6F, 2.2F, 3.4F); // Kama chevron
		leftLegModel[18].setRotationPoint(0F, 0F, 0F);

		leftLegModel[19].addShapeBox(2F, 0F, 1F, 1, 1, 1, 0F, -0.6F, -1.05F, -0.4F, -0.22F, -1.05F, -0.4F, -0.22F, -0.606F, 0.85F, -0.6F, -0.606F, 0.85F, -0.6F, 1.2F, -0.4F, -0.22F, 1.2F, -0.4F, -0.22F, 0.756F, 0.85F, -0.6F, 0.756F, 0.85F); // Kama chevron
		leftLegModel[19].setRotationPoint(0F, 0F, 0F);

		leftLegModel[20].addShapeBox(-2F, -1F, 2F, 1, 1, 1, 0F, -0.4F, -0.196F, -0.401F, 3.75F, -1.529F, -0.544F, 3.75F, -1.529F, -0.226F, -0.4F, -0.196F, -0.369F, -0.4F, 0.346F, -0.525F, 3.75F, 1.679F, -0.667F, 3.75F, 1.679F, -0.103F, -0.4F, 0.346F, -0.245F); // Kama chevron
		leftLegModel[20].setRotationPoint(0F, 0F, 0F);

		leftLegModel[21].addShapeBox(1F, 1F, -4F, 1, 1, 1, 0F, -0.3F, -0.469F, -1.083F, 0.75F, -0.913F, -1.047F, 0.75F, -0.913F, 0.277F, -0.3F, -0.469F, 0.313F, -0.3F, 0.619F, -0.988F, 0.75F, 1.063F, -0.951F, 0.75F, 1.063F, 0.181F, -0.3F, 0.619F, 0.218F); // Kama chevron
		leftLegModel[21].setRotationPoint(0F, 0F, 0F);

		leftLegModel[22].addShapeBox(2F, 1F, -3F, 1, 1, 1, 0F, -0.6F, -0.99F, -0.45F, -0.22F, -0.99F, -0.45F, -0.22F, -2.2F, 3.4F, -0.6F, -2.2F, 3.4F, -0.6F, 1.14F, -0.45F, -0.22F, 1.14F, -0.45F, -0.22F, 2.35F, 3.4F, -0.6F, 2.35F, 3.4F); // Kama chevron
		leftLegModel[22].setRotationPoint(0F, 0F, 0F);

		leftLegModel[23].addShapeBox(2F, 2F, 1F, 1, 1, 1, 0F, -0.6F, -1.2F, -0.4F, -0.22F, -1.2F, -0.4F, -0.22F, -0.756F, 0.85F, -0.6F, -0.756F, 0.85F, -0.6F, 1.35F, -0.4F, -0.22F, 1.35F, -0.4F, -0.22F, 0.906F, 0.85F, -0.6F, 0.906F, 0.85F); // Kama chevron
		leftLegModel[23].setRotationPoint(0F, 0F, 0F);

		leftLegModel[24].addShapeBox(-2F, 1F, 2F, 1, 1, 1, 0F, -0.4F, -0.346F, -0.632F, 3.75F, -1.679F, -0.775F, 3.75F, -1.679F, 0.005F, -0.4F, -0.346F, -0.138F, -0.4F, 0.496F, -0.755F, 3.75F, 1.829F, -0.898F, 3.75F, 1.829F, 0.128F, -0.4F, 0.496F, -0.015F); // Kama chevron
		leftLegModel[24].setRotationPoint(0F, 0F, 0F);

		leftLegModel[25].addShapeBox(-3F, -1F, -4F, 1, 1, 1, 0F, -1.191F, -0.585F, -0.88F, 4.891F, -3.085F, -0.88F, 4.891F, -3.085F, 0.7F, -1.191F, -0.585F, 0.7F, -0.909F, 0.115F, -0.88F, 4.609F, 2.615F, -0.88F, 4.609F, 2.615F, 0.7F, -0.909F, 0.115F, 0.7F); // Thigh strap
		leftLegModel[25].setRotationPoint(0F, 0F, 0F);

		leftLegModel[26].addShapeBox(-2F, -1F, 2F, 1, 1, 1, 0F, -0.291F, -0.635F, -0.5F, 3.891F, -3.085F, -0.5F, 3.891F, -3.085F, 0.1F, -0.291F, -0.635F, 0.1F, -0.009F, 0.165F, -0.5F, 3.609F, 2.615F, -0.5F, 3.609F, 2.615F, 0.1F, -0.009F, 0.165F, 0.1F); // Thigh strap
		leftLegModel[26].setRotationPoint(0F, 0F, 0F);

		leftLegModel[27].addShapeBox(2F, 2F, -4F, 1, 1, 1, 0F, -0.7F, 0F, -0.9F, -0.14F, 0F, -0.9F, -0.14F, 0F, 6.1F, -0.7F, 0F, 6.1F, -0.7F, -0.3F, -0.9F, -0.14F, -0.3F, -0.9F, -0.14F, -0.3F, 6.1F, -0.7F, -0.3F, 6.1F); // Thigh strap
		leftLegModel[27].setRotationPoint(0F, 0F, 0F);

		leftLegModel[28].addShapeBox(1F, 1F, -4F, 1, 1, 1, 0F, 0F, -0.9F, -0.15F, 0.6F, -0.9F, -0.15F, 0.6F, -0.9F, 0F, 0F, -0.9F, 0F, 0F, 2.3F, -0.15F, 0.6F, 2.3F, -0.15F, 0.6F, 2.3F, 0F, 0F, 2.3F, 0F); // Thigh box
		leftLegModel[28].setRotationPoint(0F, 0F, 0F);

		leftLegModel[29].addShapeBox(0F, 1F, -4F, 1, 1, 1, 0F, -0.95F, -0.8F, -0.05F, 1.65F, -0.8F, -0.05F, 1.65F, -0.8F, 0F, -0.95F, -0.8F, 0F, -0.95F, 1F, -0.05F, 1.65F, 1F, -0.05F, 1.65F, 1F, 0F, -0.95F, 1F, 0F); // Thigh box flap
		leftLegModel[29].setRotationPoint(0F, 0F, 0F);

		leftLegModel[30].addShapeBox(1F, 2F, -5F, 1, 1, 1, 0F, -0.5F, -0.45F, -0.98F, 0.1F, -0.45F, -0.98F, 0.1F, -0.45F, 0.1F, -0.5F, -0.45F, 0.1F, -0.5F, -0.4F, -0.98F, 0.1F, -0.4F, -0.98F, 0.1F, -0.4F, 0.1F, -0.5F, -0.4F, 0.1F); // Thigh box clasp
		leftLegModel[30].setRotationPoint(0F, 0F, 0F);

		leftLegModel[31].addShapeBox(1F, 2F, -5F, 1, 1, 1, 0F, -0.5F, -0.7F, -0.98F, 0.1F, -0.7F, -0.98F, 0.1F, -0.7F, 0.1F, -0.5F, -0.7F, 0.1F, -0.5F, -0.2F, -0.98F, 0.1F, -0.2F, -0.98F, 0.1F, -0.2F, 0.1F, -0.5F, -0.2F, 0.1F); // Thigh box clasp
		leftLegModel[31].setRotationPoint(0F, 0F, 0F);

		leftLegModel[32].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.75F, -0.3F, -0.15F, 0.55F, -0.3F, -0.15F, 0.55F, -0.3F, 0.85F, -0.75F, -0.3F, 0.85F, -0.75F, 2.6F, -0.15F, 0.55F, 2.6F, -0.15F, 0.55F, 2.6F, 0.85F, -0.75F, 2.6F, 0.85F); // Holster
		leftLegModel[32].setRotationPoint(0F, 0F, 0F);

		leftLegModel[33].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.75F, -0.85F, -0.08F, 0.62F, -0.85F, -0.08F, 0.62F, -0.85F, 0.92F, -0.75F, -0.85F, 0.92F, -0.75F, 0.2F, -0.08F, 0.62F, 0.2F, -0.08F, 0.62F, 0.2F, 0.92F, -0.75F, 0.2F, 0.92F); // Holster strap
		leftLegModel[33].setRotationPoint(0F, 0F, 0F);

		leftLegModel[34].addShapeBox(2F, -1F, -1F, 1, 1, 1, 0F, -0.85F, -0.4F, -0.9F, 0.45F, -0.4F, -0.9F, 0.45F, -0.4F, 0.7F, -0.85F, -0.4F, 0.7F, -0.85F, 0.35F, -0.9F, 0.45F, 0.35F, -0.9F, 0.45F, 0.35F, 0.7F, -0.85F, 0.35F, 0.7F); // Blaster grip
		leftLegModel[34].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[35];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 38
		rightLegModel[1] = new ModelRendererTurbo(this, 41, 17, textureX, textureY); // Box 42
		rightLegModel[2] = new ModelRendererTurbo(this, 49, 1, textureX, textureY); // Box 45
		rightLegModel[3] = new ModelRendererTurbo(this, 49, 9, textureX, textureY); // Box 46
		rightLegModel[4] = new ModelRendererTurbo(this, 17, 17, textureX, textureY); // Box 47
		rightLegModel[5] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Kama rear
		rightLegModel[6] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Kama side
		rightLegModel[7] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		rightLegModel[8] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		rightLegModel[9] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		rightLegModel[10] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Kama front
		rightLegModel[11] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		rightLegModel[12] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama trim
		rightLegModel[13] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[14] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[15] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[16] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[17] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[18] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[19] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[20] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[21] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[22] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[23] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[24] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama chevron
		rightLegModel[25] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh strap
		rightLegModel[26] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh strap
		rightLegModel[27] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh strap
		rightLegModel[28] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Thigh box
		rightLegModel[29] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Thigh box flap
		rightLegModel[30] = new ModelRendererTurbo(this, 27, 52, textureX, textureY); // Thigh box clasp
		rightLegModel[31] = new ModelRendererTurbo(this, 27, 52, textureX, textureY); // Thigh box clasp
		rightLegModel[32] = new ModelRendererTurbo(this, 32, 52, textureX, textureY); // Holster
		rightLegModel[33] = new ModelRendererTurbo(this, 37, 52, textureX, textureY); // Holster strap
		rightLegModel[34] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Blaster grip

		rightLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Box 38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 0.5F, 0.4F, 0.02F, 0.5F, 0.4F, 0.02F, 1F, 0.4F, 0.41F, 1F, 0.4F); // Box 42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, 0.7F, 1F, 0.01F, 0.7F, 1F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0.7F, 1F, 0.01F, 0.7F, 1F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, 0F, 1F, 0.09F, 0.7F, 1F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0F, 1F, 0.09F, 0.7F, 1F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.5F, 0.7F, 1F, 0.02F, 0F, 1F, 0.02F, -0.3F, 0.4F, 0.5F, -0.3F, 0.4F, 0.5F, 0.7F, 1F, 0.02F, 0F, 1F, 0.02F, -0.3F, 0.4F, 0.5F, -0.3F, 0.4F); // Box 47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3F, -2F, 1F, 1, 1, 1, 0F, -0.25F, -0.25F, -0.75F, 3.9F, -0.25F, -0.75F, 3.9F, -0.25F, 0.5F, -0.25F, -0.25F, 0.5F, -0.25F, 6.25F, -1.5F, 3.9F, 6.25F, -1.5F, 3.9F, 6.25F, 1.25F, -0.25F, 6.25F, 1.25F); // Kama rear
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, -2F, -3F, 1, 1, 1, 0F, -0.25F, -0.25F, -1.25F, 0F, -0.25F, -1.25F, 0F, -0.25F, 3.75F, -0.25F, -0.25F, 3.75F, -0.25F, 6.25F, -0.3F, 0F, 6.25F, -0.3F, 0F, 6.25F, 5.25F, -0.25F, 6.25F, 5.25F); // Kama side
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-3F, 4F, 2F, 1, 1, 1, 0F, -0.21F, -0.93F, -0.6F, 3.93F, -0.93F, -0.6F, 3.93F, -0.93F, 0.256F, -0.21F, -0.93F, 0.256F, -0.21F, 0.29F, -0.6F, 3.93F, 0.29F, -0.6F, 3.93F, 0.29F, 0.29F, -0.21F, 0.29F, 0.29F); // Kama trim
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.21F, -0.93F, -0.343F, 0.03F, -0.93F, -0.343F, 0.03F, -0.93F, 5.246F, -0.21F, -0.93F, 5.246F, -0.21F, 0.29F, -0.3F, 0.03F, 0.29F, -0.3F, 0.03F, 0.29F, 5.28F, -0.21F, 0.29F, 5.28F); // Kama trim
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(1F, -2F, 2F, 1, 1, 1, 0F, -0.6F, -0.3F, -0.005F, -0.06F, -0.3F, -0.005F, -0.06F, -0.3F, -0.445F, -0.6F, -0.3F, -0.445F, -0.6F, 6.29F, -0.75F, -0.06F, 6.29F, -0.75F, -0.06F, 6.29F, 0.3F, -0.6F, 6.29F, 0.3F); // Kama trim
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-3F, -2F, -4F, 1, 1, 1, 0F, -0.25F, -0.25F, -1.38F, 1.25F, -0.25F, -1.38F, 1.25F, -0.25F, 1.25F, -0.25F, -0.25F, 1.25F, -0.25F, 6.25F, -0.8F, 0.9F, 6.25F, -0.8F, 0.9F, 6.25F, 0.3F, -0.25F, 6.25F, 0.3F); // Kama front
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-2F, -2F, -4F, 1, 1, 1, 0F, -1.05F, -0.25F, -1.33F, 0.3F, -0.25F, -1.33F, 0.3F, -0.25F, 1F, -1.05F, -0.25F, 1F, -0.7F, 6.29F, -0.75F, -0.05F, 6.29F, -0.75F, -0.05F, 6.29F, 0.4F, -0.7F, 6.29F, 0.4F); // Kama trim
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-3F, 4F, -4F, 1, 1, 1, 0F, -0.21F, -0.93F, -0.8F, 0.956F, -0.93F, -0.8F, 0.956F, -0.93F, 0.3F, -0.21F, -0.93F, 0.3F, -0.21F, 0.29F, -0.75F, 0.956F, 0.29F, -0.75F, 0.956F, 0.29F, 0.3F, -0.21F, 0.29F, 0.3F); // Kama trim
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-3F, -2F, -3F, 1, 1, 1, 0F, -0.25F, -0.25F, -0.35F, 0.7F, -0.25F, -0.35F, 0.7F, -0.25F, -0.42F, -0.25F, -0.25F, -0.42F, -0.25F, -0.187F, -0.303F, 0.7F, -0.631F, -0.34F, 0.7F, -0.631F, -0.43F, -0.25F, -0.187F, -0.467F); // Kama chevron
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-3F, -2F, -3F, 1, 1, 1, 0F, -0.22F, -0.25F, -0.45F, -0.6F, -0.25F, -0.45F, -0.6F, -0.25F, 3.4F, -0.22F, -0.25F, 3.4F, -0.22F, -0.11F, -0.45F, -0.6F, -0.11F, -0.45F, -0.6F, 1.1F, 3.4F, -0.22F, 1.1F, 3.4F); // Kama chevron
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel[15].addShapeBox(-3F, -2F, 1F, 1, 1, 1, 0F, -0.22F, -0.25F, -0.4F, -0.6F, -0.25F, -0.4F, -0.6F, -0.25F, 0.85F, -0.22F, -0.25F, 0.85F, -0.22F, 1.1F, -0.4F, -0.6F, 1.1F, -0.4F, -0.6F, 0.656F, 0.85F, -0.22F, 0.656F, 0.85F); // Kama chevron
		rightLegModel[15].setRotationPoint(0F, 0F, 0F);

		rightLegModel[16].addShapeBox(-3F, -2F, 2F, 1, 1, 1, 0F, -0.25F, -0.25F, -0.3F, 3.6F, -0.25F, -0.3F, 3.6F, -0.25F, -0.47F, -0.25F, -0.25F, -0.47F, -0.25F, 0.579F, -0.442F, 3.6F, -0.72F, -0.303F, 3.6F, -0.72F, -0.467F, -0.25F, 0.579F, -0.328F); // Kama chevron
		rightLegModel[16].setRotationPoint(0F, 0F, 0F);

		rightLegModel[17].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.25F, -0.763F, -0.225F, 0.7F, -0.319F, -0.261F, 0.7F, -0.319F, -0.509F, -0.25F, -0.763F, -0.545F, -0.25F, 0.913F, -0.129F, 0.7F, 0.469F, -0.166F, 0.7F, 0.469F, -0.604F, -0.25F, 0.913F, -0.641F); // Kama chevron
		rightLegModel[17].setRotationPoint(0F, 0F, 0F);

		rightLegModel[18].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.22F, -0.84F, -0.45F, -0.6F, -0.84F, -0.45F, -0.6F, -2.05F, 3.4F, -0.22F, -2.05F, 3.4F, -0.22F, 0.99F, -0.45F, -0.6F, 0.99F, -0.45F, -0.6F, 2.2F, 3.4F, -0.22F, 2.2F, 3.4F); // Kama chevron
		rightLegModel[18].setRotationPoint(0F, 0F, 0F);

		rightLegModel[19].addShapeBox(-3F, 0F, 1F, 1, 1, 1, 0F, -0.22F, -1.05F, -0.4F, -0.6F, -1.05F, -0.4F, -0.6F, -0.606F, 0.85F, -0.22F, -0.606F, 0.85F, -0.22F, 1.2F, -0.4F, -0.6F, 1.2F, -0.4F, -0.6F, 0.756F, 0.85F, -0.22F, 0.756F, 0.85F); // Kama chevron
		rightLegModel[19].setRotationPoint(0F, 0F, 0F);

		rightLegModel[20].addShapeBox(-3F, -1F, 2F, 1, 1, 1, 0F, -0.25F, -1.529F, -0.544F, 3.6F, -0.196F, -0.401F, 3.6F, -0.196F, -0.369F, -0.25F, -1.529F, -0.226F, -0.25F, 1.679F, -0.667F, 3.6F, 0.346F, -0.525F, 3.6F, 0.346F, -0.245F, -0.25F, 1.679F, -0.103F); // Kama chevron
		rightLegModel[20].setRotationPoint(0F, 0F, 0F);

		rightLegModel[21].addShapeBox(-3F, 1F, -4F, 1, 1, 1, 0F, -0.25F, -0.913F, -1.047F, 0.7F, -0.469F, -1.083F, 0.7F, -0.469F, 0.313F, -0.25F, -0.913F, 0.277F, -0.25F, 1.063F, -0.951F, 0.7F, 0.619F, -0.988F, 0.7F, 0.619F, 0.218F, -0.25F, 1.063F, 0.181F); // Kama chevron
		rightLegModel[21].setRotationPoint(0F, 0F, 0F);

		rightLegModel[22].addShapeBox(-3F, 1F, -3F, 1, 1, 1, 0F, -0.22F, -0.99F, -0.45F, -0.6F, -0.99F, -0.45F, -0.6F, -2.2F, 3.4F, -0.22F, -2.2F, 3.4F, -0.22F, 1.14F, -0.45F, -0.6F, 1.14F, -0.45F, -0.6F, 2.35F, 3.4F, -0.22F, 2.35F, 3.4F); // Kama chevron
		rightLegModel[22].setRotationPoint(0F, 0F, 0F);

		rightLegModel[23].addShapeBox(-3F, 2F, 1F, 1, 1, 1, 0F, -0.22F, -1.2F, -0.4F, -0.6F, -1.2F, -0.4F, -0.6F, -0.756F, 0.85F, -0.22F, -0.756F, 0.85F, -0.22F, 1.35F, -0.4F, -0.6F, 1.35F, -0.4F, -0.6F, 0.906F, 0.85F, -0.22F, 0.906F, 0.85F); // Kama chevron
		rightLegModel[23].setRotationPoint(0F, 0F, 0F);

		rightLegModel[24].addShapeBox(-3F, 1F, 2F, 1, 1, 1, 0F, -0.25F, -1.679F, -0.775F, 3.6F, -0.346F, -0.632F, 3.6F, -0.346F, -0.138F, -0.25F, -1.679F, 0.005F, -0.25F, 1.829F, -0.898F, 3.6F, 0.496F, -0.755F, 3.6F, 0.496F, -0.015F, -0.25F, 1.829F, 0.128F); // Kama chevron
		rightLegModel[24].setRotationPoint(0F, 0F, 0F);

		rightLegModel[25].addShapeBox(-3F, -1F, -4F, 1, 1, 1, 0F, -5.091F, -1.115F, -0.88F, -0.609F, -3.615F, -0.88F, -0.609F, -3.615F, 0.7F, -5.091F, -1.115F, 0.7F, -4.809F, -0.415F, -0.88F, -0.891F, 2.085F, -0.88F, -0.891F, 2.085F, 0.7F, -4.809F, -0.415F, 0.7F); // Thigh strap
		rightLegModel[25].setRotationPoint(0F, 0F, 0F);

		rightLegModel[26].addShapeBox(-3F, -1F, 2F, 1, 1, 1, 0F, -4.991F, -1.165F, -0.5F, -0.609F, -3.615F, -0.5F, -0.609F, -3.615F, 0.1F, -4.991F, -1.165F, 0.1F, -4.709F, -0.365F, -0.5F, -0.891F, 2.085F, -0.5F, -0.891F, 2.085F, 0.1F, -4.709F, -0.365F, 0.1F); // Thigh strap
		rightLegModel[26].setRotationPoint(0F, 0F, 0F);

		rightLegModel[27].addShapeBox(-3F, 2F, -4F, 1, 1, 1, 0F, -0.14F, 0F, -0.9F, -0.7F, 0F, -0.9F, -0.7F, 0F, 6.1F, -0.14F, 0F, 6.1F, -0.14F, -0.3F, -0.9F, -0.7F, -0.3F, -0.9F, -0.7F, -0.3F, 6.1F, -0.14F, -0.3F, 6.1F); // Thigh strap
		rightLegModel[27].setRotationPoint(0F, 0F, 0F);

		rightLegModel[28].addShapeBox(-3F, 1F, -4F, 1, 1, 1, 0F, -0.4F, -0.9F, -0.15F, 1F, -0.9F, -0.15F, 1F, -0.9F, 0F, -0.4F, -0.9F, 0F, -0.4F, 2.3F, -0.15F, 1F, 2.3F, -0.15F, 1F, 2.3F, 0F, -0.4F, 2.3F, 0F); // Thigh box
		rightLegModel[28].setRotationPoint(0F, 0F, 0F);

		rightLegModel[29].addShapeBox(-3F, 1F, -4F, 1, 1, 1, 0F, -0.35F, -0.8F, -0.05F, 1.05F, -0.8F, -0.05F, 1.05F, -0.8F, 0F, -0.35F, -0.8F, 0F, -0.35F, 1F, -0.05F, 1.05F, 1F, -0.05F, 1.05F, 1F, 0F, -0.35F, 1F, 0F); // Thigh box flap
		rightLegModel[29].setRotationPoint(0F, 0F, 0F);

		rightLegModel[30].addShapeBox(-3F, 2F, -5F, 1, 1, 1, 0F, -0.9F, -0.45F, -0.98F, 0.5F, -0.45F, -0.98F, 0.5F, -0.45F, 0.1F, -0.9F, -0.45F, 0.1F, -0.9F, -0.4F, -0.98F, 0.5F, -0.4F, -0.98F, 0.5F, -0.4F, 0.1F, -0.9F, -0.4F, 0.1F); // Thigh box clasp
		rightLegModel[30].setRotationPoint(0F, 0F, 0F);

		rightLegModel[31].addShapeBox(-3F, 2F, -5F, 1, 1, 1, 0F, -0.9F, -0.7F, -0.98F, 0.5F, -0.7F, -0.98F, 0.5F, -0.7F, 0.1F, -0.9F, -0.7F, 0.1F, -0.9F, -0.2F, -0.98F, 0.5F, -0.2F, -0.98F, 0.5F, -0.2F, 0.1F, -0.9F, -0.2F, 0.1F); // Thigh box clasp
		rightLegModel[31].setRotationPoint(0F, 0F, 0F);

		rightLegModel[32].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.45F, -0.3F, -0.15F, 0.25F, -0.3F, -0.15F, 0.25F, -0.3F, 0.85F, -0.45F, -0.3F, 0.85F, -0.45F, 2.6F, -0.15F, 0.25F, 2.6F, -0.15F, 0.25F, 2.6F, 0.85F, -0.45F, 2.6F, 0.85F); // Holster
		rightLegModel[32].setRotationPoint(0F, 0F, 0F);

		rightLegModel[33].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.38F, -0.85F, -0.08F, 0.25F, -0.85F, -0.08F, 0.25F, -0.85F, 0.92F, -0.38F, -0.85F, 0.92F, -0.38F, 0.2F, -0.08F, 0.25F, 0.2F, -0.08F, 0.25F, 0.2F, 0.92F, -0.38F, 0.2F, 0.92F); // Holster strap
		rightLegModel[33].setRotationPoint(0F, 0F, 0F);

		rightLegModel[34].addShapeBox(-4F, -1F, -1F, 1, 1, 1, 0F, -0.55F, -0.4F, -0.9F, 0.15F, -0.4F, -0.9F, 0.15F, -0.4F, 0.7F, -0.55F, -0.4F, 0.7F, -0.55F, 0.35F, -0.9F, 0.15F, 0.35F, -0.9F, 0.15F, 0.35F, 0.7F, -0.55F, 0.35F, 0.7F); // Blaster grip
		rightLegModel[34].setRotationPoint(0F, 0F, 0F);
	}
}
