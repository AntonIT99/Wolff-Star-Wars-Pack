//This File was created with the Minecraft-SMP Modelling Toolbox 2.3.0.0
// Copyright (C) 2020 Minecraft-SMP.de
// This file is for Flan's Flying Mod Version 4.0.x+

// Model: YourClassName
// Model Creator:
// Created on: 23.05.2020 - 17:04:08
// Last changed on: 23.05.2020 - 17:04:08

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDroideka extends ModelDroidekaBase //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelDroideka() //Same as Filename
	{
		// Sensor head
		headModel = new ModelRendererTurbo[14];
		headModel[0] = new ModelRendererTurbo(this, 57, 41, textureX, textureY); // Box 25
		headModel[1] = new ModelRendererTurbo(this, 73, 41, textureX, textureY); // Box 27
		headModel[2] = new ModelRendererTurbo(this, 97, 41, textureX, textureY); // Box 28
		headModel[3] = new ModelRendererTurbo(this, 1, 49, textureX, textureY); // Box 29
		headModel[4] = new ModelRendererTurbo(this, 25, 49, textureX, textureY); // Box 30
		headModel[5] = new ModelRendererTurbo(this, 49, 49, textureX, textureY); // Box 31
		headModel[6] = new ModelRendererTurbo(this, 105, 17, textureX, textureY); // Box 44
		headModel[7] = new ModelRendererTurbo(this, 17, 33, textureX, textureY); // Box 47
		headModel[8] = new ModelRendererTurbo(this, 41, 25, textureX, textureY); // Box 60
		headModel[9] = new ModelRendererTurbo(this, 73, 57, textureX, textureY); // Box 61
		headModel[10] = new ModelRendererTurbo(this, 89, 41, textureX, textureY); // Box 62
		headModel[11] = new ModelRendererTurbo(this, 41, 22, textureX, textureY); // Box 75
		headModel[12] = new ModelRendererTurbo(this, 41, 22, textureX, textureY); // Box 76
		headModel[13] = new ModelRendererTurbo(this, 41, 22, textureX, textureY); // Box 77

		headModel[0].addShapeBox(-1.5F, -8F, -8F, 4, 1, 3, 0F, -1.25F, -1.5F, 0F, -1.25F, -1.5F, 0F, -1.25F, 0F, 0F, -1.25F, 0F, 0F, -1.25F, 1.5F, 0F, -1.25F, 1.5F, 0F, -1.25F, 0F, 0F, -1.25F, 0F, 0F); // Box 25
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-2.5F, -6F, -11F, 6, 1, 3, 0F, -2F, -0.5F, 0F, -2F, -0.5F, 0F, -2F, 0F, 0F, -2F, 0F, 0F, -2F, 0.5F, 0F, -2F, 0.5F, 0F, -2F, 0F, 0F, -2F, 0F, 0F); // Box 27
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-2.5F, -7F, -11F, 6, 1, 3, 0F, -1F, -0.5F, 0F, -1F, -0.5F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, -1F, 0.5F, 0F, -1F, 0.5F, 0F, -1F, 0F, 0F, -1F, 0F, 0F); // Box 28
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-2.5F, -6.5F, -14F, 6, 1, 3, 0F, -2F, -0.5F, -2.5F, -2F, -0.5F, -2.5F, -1F, 0F, 0F, -1F, 0F, 0F, -2F, 0.5F, -2.5F, -2F, 0.5F, -2.5F, -1F, 0F, 0F, -1F, 0F, 0F); // Box 29
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-2.5F, -6F, -14.5F, 6, 1, 3, 0F, -2F, -1F, -1.5F, -2F, -1F, -1.5F, -2F, 0F, 0F, -2F, 0F, 0F, -2F, 0.5F, -1.5F, -2F, 0.5F, -1.5F, -2F, 0F, 0F, -2F, 0F, 0F); // Box 30
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-2.5F, -5.5F, -13F, 6, 1, 2, 0F, -2F, -0.5F, -1.5F, -2F, -0.5F, -1.5F, -2F, 0F, 0F, -2F, 0F, 0F, -2F, -0.5F, -1.5F, -2F, -0.5F, -1.5F, -2F, 0F, 0F, -2F, 0F, 0F); // Box 31
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-1.5F, -6.2F, -14F, 1, 1, 3, 0F, -0.3F, -1.5F, 0F, -0.3F, -1.5F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, 0.9F, 0F, -0.3F, 0.9F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F); // Box 44
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(1.5F, -6.2F, -14F, 1, 1, 3, 0F, -0.3F, -1.5F, 0F, -0.3F, -1.5F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, 0.9F, 0F, -0.3F, 0.9F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F); // Box 47
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(0F, -3.2F, -14F, 1, 1, 1, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F, -0.3F, -0.3F, 0F); // Box 60
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(0F, -3.2F, -13F, 1, 1, 2, 0F, -0.4F, -0.4F, 0F, -0.4F, -0.4F, 0F, -0.4F, 0.6F, 0F, -0.4F, 0.6F, 0F, -0.4F, -0.4F, 0F, -0.4F, -0.4F, 0F, -0.4F, -1.3F, 0F, -0.4F, -1.3F, 0F); // Box 61
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(0F, -4.2F, -11F, 1, 1, 1, 0F, -0.4F, -0.4F, 0F, -0.4F, -0.4F, 0F, -0.4F, 1.6F, 0F, -0.4F, 1.6F, 0F, -0.4F, -0.3F, 0F, -0.4F, -0.3F, 0F, -0.4F, -2.2F, 0F, -0.4F, -2.2F, 0F); // Box 62
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(0F, -3.2F, -14.45F, 1, 1, 1, 0F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F); // Box 75
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(1.5F, -5F, -14.45F, 1, 1, 1, 0F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.45F, -0.4F, -0.35F, -0.45F, -0.4F); // Box 76
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(-1.5F, -5F, -14.45F, 1, 1, 1, 0F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.35F, -0.4F, -0.35F, -0.45F, -0.4F, -0.35F, -0.45F, -0.4F); // Box 77
		headModel[13].setRotationPoint(0F, 0F, 0F);

		// Spine, chest and hood
		bodyModel = new ModelRendererTurbo[20];
		bodyModel[0] = new ModelRendererTurbo(this, 33, 1, textureX, textureY); // Import
		bodyModel[1] = new ModelRendererTurbo(this, 65, 1, textureX, textureY); // Import
		bodyModel[2] = new ModelRendererTurbo(this, 89, 1, textureX, textureY); // Import
		bodyModel[3] = new ModelRendererTurbo(this, 49, 9, textureX, textureY); // Import
		bodyModel[4] = new ModelRendererTurbo(this, 89, 9, textureX, textureY); // Import
		bodyModel[5] = new ModelRendererTurbo(this, 121, 1, textureX, textureY); // Box 13
		bodyModel[6] = new ModelRendererTurbo(this, 121, 25, textureX, textureY); // Box 15
		bodyModel[7] = new ModelRendererTurbo(this, 65, 33, textureX, textureY); // Box 16
		bodyModel[8] = new ModelRendererTurbo(this, 81, 33, textureX, textureY); // Box 17
		bodyModel[9] = new ModelRendererTurbo(this, 9, 41, textureX, textureY); // Box 18
		bodyModel[10] = new ModelRendererTurbo(this, 33, 41, textureX, textureY); // Box 24
		bodyModel[11] = new ModelRendererTurbo(this, 17, 65, textureX, textureY); // Box 51
		bodyModel[12] = new ModelRendererTurbo(this, 41, 65, textureX, textureY); // Box 52
		bodyModel[13] = new ModelRendererTurbo(this, 89, 65, textureX, textureY); // Box 53
		bodyModel[14] = new ModelRendererTurbo(this, 121, 41, textureX, textureY); // Box 54
		bodyModel[15] = new ModelRendererTurbo(this, 65, 65, textureX, textureY); // Box 55
		bodyModel[16] = new ModelRendererTurbo(this, 73, 65, textureX, textureY); // Box 56
		bodyModel[17] = new ModelRendererTurbo(this, 113, 65, textureX, textureY); // Box 57
		bodyModel[18] = new ModelRendererTurbo(this, 121, 65, textureX, textureY); // Box 58
		bodyModel[19] = new ModelRendererTurbo(this, 9, 73, textureX, textureY); // Box 59

		bodyModel[0].addBox(-2F, -7F, 0F, 5, 16, 2, 0F); // Import
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-2F, -8F, -5F, 5, 1, 4, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 1F, 0F, 0F, 1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 1F, 0F, 0F, 1F, 0F, 0F); // Import
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(-3F, -8F, -1F, 7, 1, 5, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.5F, 0F, 0F, -0.5F); // Import
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addBox(-7F, -1F, -3F, 15, 2, 2, 0F); // Import
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(-1.5F, -1.5F, -4F, 4, 4, 4, 0F, 0.5F, 0F, -0.5F, 0.5F, 0F, -0.5F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0F, 0F, -0.5F, 0F, 0F, -0.5F, 0F, 0F, 0F, 0F, 0F, 0F); // Import
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(-3F, -1F, 3F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.75F, 0F, 0F, 0.75F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F); // Box 13
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(-3F, -1F, 2F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 15
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(-3F, -7F, 3F, 7, 3, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.5F, 0F, 0F, -0.5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.75F, 0F, 0F, 0.75F); // Box 16
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(-3F, -9F, -1F, 7, 1, 5, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -4F, 0F, 0F, -4F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F); // Box 17
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(-3F, -9F, -5F, 7, 1, 4, 0F, -1F, -1F, 0F, -1F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 18
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(-1.5F, -5.5F, -1F, 4, 4, 2, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 2F, 0F, 0F, 2F, 0F, 0F, -3F, 0F, 0F, -3F); // Box 24
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(-3F, -7F, -1F, 7, 2, 3, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 3F, 0F, 0F, 3F, 0F); // Box 51
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(-3F, -7F, 2F, 7, 6, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 52
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(-3F, -4F, 3F, 7, 3, 2, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.25F, 0F, 0F, -0.25F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.25F, 0F, 0F, -0.25F); // Box 53
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(3F, -1F, 3F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.75F, 0F, 0F, 0.75F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F); // Box 54
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(3F, -1F, 2F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 55
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(1F, -1F, 3F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.75F, 0F, 0F, 0.75F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F); // Box 56
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(1F, -1F, 2F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 57
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(-1F, -1F, 3F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.75F, 0F, 0F, 0.75F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F); // Box 58
		bodyModel[18].setRotationPoint(0F, 0F, 0F);

		bodyModel[19].addShapeBox(-1F, -1F, 2F, 1, 7, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 59
		bodyModel[19].setRotationPoint(0F, 0F, 0F);

		// Right arm
		rightArmModel = new ModelRendererTurbo[3];
		rightArmModel[0] = new ModelRendererTurbo(this, 113, 9, textureX, textureY); // Import
		rightArmModel[1] = new ModelRendererTurbo(this, 81, 57, textureX, textureY); // Box 49
		rightArmModel[2] = new ModelRendererTurbo(this, 25, 73, textureX, textureY); // Box 67

		rightArmModel[0].addShapeBox(-2F, -2F, -3F, 2, 8, 2, 0F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, 3F, 0F, 3.6F, -3F, 0F, 3.6F, -3F, 0F, -4.4F, 3F, 0F, -4.4F); // Import
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-4F, 0F, -7F, 2, 6, 2, 0F, -1.6F, 0F, -3.6F, 0.4F, 0F, -3.6F, 0.4F, -1F, 1.4F, -1.6F, -1F, 1.4F, 0.4F, 0F, 2.4F, -1.6F, 0F, 2.4F, -1.6F, 0F, -3.6F, 0.4F, 0F, -3.6F); // Box 49
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-3.5F, -4F, -3F, 1, 4, 2, 0F, -1F, 0F, 0.5F, 1F, 0F, 0.5F, 1F, 0F, 0.5F, -1F, 0F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0.5F); // Box 67
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		// Right blaster
		rightForearmModel = new ModelRendererTurbo[6];
		rightForearmModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Import
		rightForearmModel[1] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 37
		rightForearmModel[2] = new ModelRendererTurbo(this, 17, 57, textureX, textureY); // Box 38
		rightForearmModel[3] = new ModelRendererTurbo(this, 105, 9, textureX, textureY); // Box 39
		rightForearmModel[4] = new ModelRendererTurbo(this, 113, 41, textureX, textureY); // Box 63
		rightForearmModel[5] = new ModelRendererTurbo(this, 17, 49, textureX, textureY); // Box 64

		rightForearmModel[0].addShapeBox(-6F, 6F, -15F, 1, 1, 2, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F); // Import
		rightForearmModel[0].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[1].addShapeBox(-6F, 5F, -9F, 3, 1, 3, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 1F, 0F, 0F, 1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 37
		rightForearmModel[1].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[2].addShapeBox(-6F, 6F, -12F, 3, 1, 3, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F); // Box 38
		rightForearmModel[2].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[3].addShapeBox(-4F, 6F, -15F, 1, 1, 2, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F); // Box 39
		rightForearmModel[3].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[4].addShapeBox(-6F, 6F, -13F, 1, 1, 1, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F); // Box 63
		rightForearmModel[4].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[5].addShapeBox(-4F, 6F, -13F, 1, 1, 1, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F); // Box 64
		rightForearmModel[5].setRotationPoint(0F, 0F, 0F);

		// Left arm
		leftArmModel = new ModelRendererTurbo[3];
		leftArmModel[0] = new ModelRendererTurbo(this, 49, 33, textureX, textureY); // Box 12
		leftArmModel[1] = new ModelRendererTurbo(this, 1, 65, textureX, textureY); // Box 50
		leftArmModel[2] = new ModelRendererTurbo(this, 33, 73, textureX, textureY); // Box 68

		leftArmModel[0].addShapeBox(1F, -2F, -3F, 2, 8, 2, 0F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, -3F, 0F, 3.6F, 3F, 0F, 3.6F, 3F, 0F, -4.4F, -3F, 0F, -4.4F); // Box 12
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(3F, 0F, -7F, 2, 6, 2, 0F, 0.4F, 0F, -3.6F, -1.6F, 0F, -3.6F, -1.6F, -1F, 1.4F, 0.4F, -1F, 1.4F, -1.6F, 0F, 2.4F, 0.4F, 0F, 2.4F, 0.4F, 0F, -3.6F, -1.6F, 0F, -3.6F); // Box 50
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(3.5F, -4F, -3F, 1, 4, 2, 0F, 1F, 0F, 0.5F, -1F, 0F, 0.5F, -1F, 0F, 0.5F, 1F, 0F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0.5F, 0F, 0F, 0.5F); // Box 68
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		// Left blaster
		leftForearmModel = new ModelRendererTurbo[6];
		leftForearmModel[0] = new ModelRendererTurbo(this, 33, 57, textureX, textureY); // Box 40
		leftForearmModel[1] = new ModelRendererTurbo(this, 49, 57, textureX, textureY); // Box 41
		leftForearmModel[2] = new ModelRendererTurbo(this, 1, 17, textureX, textureY); // Box 42
		leftForearmModel[3] = new ModelRendererTurbo(this, 25, 17, textureX, textureY); // Box 43
		leftForearmModel[4] = new ModelRendererTurbo(this, 41, 49, textureX, textureY); // Box 65
		leftForearmModel[5] = new ModelRendererTurbo(this, 17, 73, textureX, textureY); // Box 66

		leftForearmModel[0].addShapeBox(4F, 5F, -9F, 3, 1, 3, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 1F, 0F, 0F, 1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 40
		leftForearmModel[0].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[1].addShapeBox(4F, 6F, -12F, 3, 1, 3, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F); // Box 41
		leftForearmModel[1].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[2].addShapeBox(4F, 6F, -15F, 1, 1, 2, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F); // Box 42
		leftForearmModel[2].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[3].addShapeBox(6F, 6F, -15F, 1, 1, 2, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0.5F, -0.2F, -0.2F, 0F, -0.2F, -0.2F, 0F); // Box 43
		leftForearmModel[3].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[4].addShapeBox(4F, 6F, -13F, 1, 1, 1, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F); // Box 65
		leftForearmModel[4].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[5].addShapeBox(6F, 6F, -13F, 1, 1, 1, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F, 0.1F, 0.1F, 0.5F, 0.1F, 0.1F, 0.5F, 0.4F, 0.4F, 0F, 0.4F, 0.4F, 0F); // Box 66
		leftForearmModel[5].setRotationPoint(0F, 0F, 0F);

		// Abdomen
		ModelRendererTurbo[] abdomenModel = new ModelRendererTurbo[11];
		abdomenModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Import
		abdomenModel[1] = new ModelRendererTurbo(this, 1, 17, textureX, textureY); // Box 3
		abdomenModel[2] = new ModelRendererTurbo(this, 57, 57, textureX, textureY); // Box 48
		abdomenModel[3] = new ModelRendererTurbo(this, 33, 73, textureX, textureY); // Box 68
		abdomenModel[4] = new ModelRendererTurbo(this, 73, 73, textureX, textureY); // Box 69
		abdomenModel[5] = new ModelRendererTurbo(this, 97, 73, textureX, textureY); // Box 70
		abdomenModel[6] = new ModelRendererTurbo(this, 17, 81, textureX, textureY); // Box 71
		abdomenModel[7] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 78
		abdomenModel[8] = new ModelRendererTurbo(this, 20, 86, textureX, textureY); // Box 79
		abdomenModel[9] = new ModelRendererTurbo(this, 1, 17, textureX, textureY); // Box 80
		abdomenModel[10] = new ModelRendererTurbo(this, 33, 83, textureX, textureY); // Box 81

		abdomenModel[0].addShapeBox(-3F, 10F, -4F, 2, 5, 7, 0F, 0F, 0F, 0F, 0.9F, 0F, 0F, 0.9F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.9F, 0F, 0F, 0.9F, 0F, 0F, 0F, 0F, 0F); // Import
		abdomenModel[0].setRotationPoint(0F, 0F, 0F);

		abdomenModel[1].addShapeBox(-3F, 15F, -4F, 3, 1, 7, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, -1F, -0.1F, 0F, -1F, -0.1F, 0F, -1F, -1F, 0F, -1F); // Box 3
		abdomenModel[1].setRotationPoint(0F, 0F, 0F);

		abdomenModel[2].addShapeBox(-2F, 16F, -3F, 5, 1, 5, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, -0.5F, -1F, -1F, -0.5F, -1F, -1F, -0.5F, -1F, -1F, -0.5F, -1F); // Box 48
		abdomenModel[2].setRotationPoint(0F, 0F, 0F);

		abdomenModel[3].addShapeBox(-3F, 9F, -4F, 7, 1, 7, 0F, -5F, 0F, -1F, -1F, 0F, -1F, -1F, 0F, -1F, -5F, 0F, -1F, -5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -5F, 0F, 0F); // Box 68
		abdomenModel[3].setRotationPoint(0F, 0F, 0F);

		abdomenModel[4].addShapeBox(-3F, 9F, -4F, 7, 1, 7, 0F, -1F, 0F, -1F, -5F, 0F, -1F, -5F, 0F, -1F, -1F, 0F, -1F, 0F, 0F, 0F, -5F, 0F, 0F, -5F, 0F, 0F, 0F, 0F, 0F); // Box 69
		abdomenModel[4].setRotationPoint(0F, 0F, 0F);

		abdomenModel[5].addShapeBox(-1F, 9F, 0F, 3, 1, 2, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 1F, 0F, 0F, 1F); // Box 70
		abdomenModel[5].setRotationPoint(0F, 0F, 0F);

		abdomenModel[6].addShapeBox(-1F, 9F, -2F, 3, 1, 2, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 1F, 0F, 0F, 1F); // Box 71
		abdomenModel[6].setRotationPoint(0F, 0F, 0F);

		abdomenModel[7].addShapeBox(2F, 10F, -4F, 2, 5, 7, 0F, 0.9F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.9F, 0F, 0F, 0.9F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0.9F, 0F, 0F); // Box 78
		abdomenModel[7].setRotationPoint(0F, 0F, 0F);

		abdomenModel[8].addShapeBox(-0.5F, 10F, -4F, 2, 5, 7, 0F, -0.4F, 0F, -0.2F, -0.4F, 0F, -0.2F, -0.4F, 0F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, -0.2F, -0.4F, 0F, -0.2F, -0.4F, 0F, 0F, -0.4F, 0F, 0F); // Box 79
		abdomenModel[8].setRotationPoint(0F, 0F, 0F);

		abdomenModel[9].addShapeBox(1F, 15F, -4F, 3, 1, 7, 0F, -0.1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -0.1F, 0F, 0F, -0.1F, 0F, -1F, -1F, 0F, -1F, -1F, 0F, -1F, -0.1F, 0F, -1F); // Box 80
		abdomenModel[9].setRotationPoint(0F, 0F, 0F);

		abdomenModel[10].addShapeBox(-1F, 15F, -4F, 3, 1, 7, 0F, -0.9F, 0F, -0.2F, -0.9F, 0F, -0.2F, -0.9F, 0F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -1.2F, -0.9F, 0F, -1.2F, -0.9F, 0F, -1F, -0.9F, 0F, -1F); // Box 81
		abdomenModel[10].setRotationPoint(0F, 0F, 0F);

		// Plates behind the abdomen
		ModelRendererTurbo[] finModel = new ModelRendererTurbo[9];
		finModel[0] = new ModelRendererTurbo(this, 49, 1, textureX, textureY); // Import
		finModel[1] = new ModelRendererTurbo(this, 25, 1, textureX, textureY); // Box 19
		finModel[2] = new ModelRendererTurbo(this, 81, 1, textureX, textureY); // Box 20
		finModel[3] = new ModelRendererTurbo(this, 89, 1, textureX, textureY); // Box 21
		finModel[4] = new ModelRendererTurbo(this, 81, 17, textureX, textureY); // Box 22
		finModel[5] = new ModelRendererTurbo(this, 113, 1, textureX, textureY); // Box 23
		finModel[6] = new ModelRendererTurbo(this, 1, 83, textureX, textureY); // Box 72
		finModel[7] = new ModelRendererTurbo(this, 1, 88, textureX, textureY); // Box 73
		finModel[8] = new ModelRendererTurbo(this, 1, 91, textureX, textureY); // Box 74

		finModel[0].addShapeBox(-6F, 7F, 1.8F, 3, 4, 1, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Import
		finModel[0].setRotationPoint(0F, 0F, 0F);

		finModel[1].addShapeBox(-7F, 8F, 1.8F, 1, 3, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F); // Box 19
		finModel[1].setRotationPoint(0F, 0F, 0F);

		finModel[2].addShapeBox(-7F, 7F, 1.8F, 1, 1, 1, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 20
		finModel[2].setRotationPoint(0F, 0F, 0F);

		finModel[3].addShapeBox(7F, 7F, 1.8F, 1, 1, 1, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 21
		finModel[3].setRotationPoint(0F, 0F, 0F);

		finModel[4].addShapeBox(4F, 7F, 1.8F, 3, 4, 1, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 22
		finModel[4].setRotationPoint(0F, 0F, 0F);

		finModel[5].addShapeBox(7F, 8F, 1.8F, 1, 3, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F); // Box 23
		finModel[5].setRotationPoint(0F, 0F, 0F);

		finModel[6].addShapeBox(-1F, 8F, 1.8F, 3, 2, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 72
		finModel[6].setRotationPoint(0F, 0F, 0F);

		finModel[7].addShapeBox(2F, 8.5F, 1.8F, 2, 1, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 73
		finModel[7].setRotationPoint(0F, 0F, 0F);

		finModel[8].addShapeBox(-3F, 8.5F, 1.8F, 2, 1, 1, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F); // Box 74
		finModel[8].setRotationPoint(0F, 0F, 0F);

		// Right leg, upper part
		ModelRendererTurbo[] rightThighModel = new ModelRendererTurbo[1];
		rightThighModel[0] = new ModelRendererTurbo(this, 81, 25, textureX, textureY); // Box 8

		rightThighModel[0].addShapeBox(-11F, 12F, -3F, 8, 2, 2, 0F, 0F, -2F, 5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -2F, -5F, 0F, 2F, 5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 2F, -5F); // Box 8
		rightThighModel[0].setRotationPoint(0F, 0F, 0F);

		// Right leg, lower part
		ModelRendererTurbo[] rightCalfModel = new ModelRendererTurbo[2];
		rightCalfModel[0] = new ModelRendererTurbo(this, 49, 17, textureX, textureY); // Box 6
		rightCalfModel[1] = new ModelRendererTurbo(this, 65, 17, textureX, textureY); // Box 7

		rightCalfModel[0].addShapeBox(-10F, 15F, -7.4F, 2, 9, 2, 0F, 0F, 0F, 0F, -1.5F, 0F, -0.3F, -1.5F, 0F, 0.3F, 0F, 0F, 0F, 0F, 0F, 0F, -1.5F, 0F, -0.3F, -1.5F, 0F, 0.3F, 0F, 0F, 0F); // Box 6
		rightCalfModel[0].setRotationPoint(0F, 0F, 0F);

		rightCalfModel[1].addShapeBox(-11F, 15F, -8F, 2, 9, 2, 0F, 0F, 0F, 0F, -1F, 0F, -0.6F, -1F, 0F, 0.6F, 0F, 0F, 0F, 0F, -7F, 0F, -1F, 0F, -0.6F, -1F, 0F, 0.6F, 0F, -7F, 0F); // Box 7
		rightCalfModel[1].setRotationPoint(0F, 0F, 0F);

		// Left leg, upper part
		ModelRendererTurbo[] leftThighModel = new ModelRendererTurbo[1];
		leftThighModel[0] = new ModelRendererTurbo(this, 73, 49, textureX, textureY); // Box 34

		leftThighModel[0].addShapeBox(4F, 12F, -3F, 8, 2, 2, 0F, 0F, 0F, 0F, 0F, -2F, 5F, 0F, -2F, -5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 2F, 5F, 0F, 2F, -5F, 0F, 0F, 0F); // Box 34
		leftThighModel[0].setRotationPoint(0F, 0F, 0F);

		// Left leg, lower part
		ModelRendererTurbo[] leftCalfModel = new ModelRendererTurbo[2];
		leftCalfModel[0] = new ModelRendererTurbo(this, 97, 49, textureX, textureY); // Box 35
		leftCalfModel[1] = new ModelRendererTurbo(this, 113, 49, textureX, textureY); // Box 36

		leftCalfModel[0].addShapeBox(10F, 15F, -8F, 2, 9, 2, 0F, -1F, 0F, -0.6F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0.6F, -1F, 0F, -0.6F, 0F, -7F, 0F, 0F, -7F, 0F, -1F, 0F, 0.6F); // Box 35
		leftCalfModel[0].setRotationPoint(0F, 0F, 0F);

		leftCalfModel[1].addShapeBox(10.5F, 15F, -7.1F, 2, 9, 2, 0F, 0F, 0F, 0F, -1.5F, 0F, 0.3F, -1.5F, 0F, -0.3F, 0F, 0F, 0F, 0F, 0F, 0F, -1.5F, 0F, 0.3F, -1.5F, 0F, -0.3F, 0F, 0F, 0F); // Box 36
		leftCalfModel[1].setRotationPoint(0F, 0F, 0F);

		// Rear leg, upper part
		ModelRendererTurbo[] rearThighModel = new ModelRendererTurbo[1];
		rearThighModel[0] = new ModelRendererTurbo(this, 25, 25, textureX, textureY); // Box 9

		rearThighModel[0].addShapeBox(-1F, 12F, 3F, 2, 2, 8, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 2F, 0F, 0F, 2F, 0F); // Box 9
		rearThighModel[0].setRotationPoint(0F, 0F, 0F);

		// Rear leg, lower part
		ModelRendererTurbo[] rearCalfModel = new ModelRendererTurbo[2];
		rearCalfModel[0] = new ModelRendererTurbo(this, 105, 25, textureX, textureY); // Box 10
		rearCalfModel[1] = new ModelRendererTurbo(this, 1, 33, textureX, textureY); // Box 11

		rearCalfModel[0].addShapeBox(-1F, 15F, 9F, 2, 9, 2, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1F, 0F, 0F, -1F, 0F, -7F, 0F, 0F, -7F, 0F); // Box 10
		rearCalfModel[0].setRotationPoint(0F, 0F, 0F);

		rearCalfModel[1].addShapeBox(-1F, 15F, 9.5F, 2, 9, 2, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F); // Box 11
		rearCalfModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[11].glow = true;
		headModel[12].glow = true;
		headModel[13].glow = true;

		addLowerBody(abdomenModel, finModel, new ModelRendererTurbo[][]{rightThighModel, leftThighModel, rearThighModel}, new ModelRendererTurbo[][]{rightCalfModel, leftCalfModel, rearCalfModel});
	}
}
