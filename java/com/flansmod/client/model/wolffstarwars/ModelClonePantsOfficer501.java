// This file is for Flan's Flying Mod Version 4.0.x+

// Model: ClonePantsOfficer501

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelClonePantsOfficer501 extends ModelCustomArmour //Same as Filename
{
	int textureX = 64;
	int textureY = 64;

	public ModelClonePantsOfficer501() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[15];
		leftLegModel[0] = new ModelRendererTurbo(this, 25, 1, textureX, textureY); // Import Box39
		leftLegModel[1] = new ModelRendererTurbo(this, 1, 33, textureX, textureY); // Import Box48
		leftLegModel[2] = new ModelRendererTurbo(this, 49, 25, textureX, textureY); // Import Box49
		leftLegModel[3] = new ModelRendererTurbo(this, 25, 33, textureX, textureY); // Import Box50
		leftLegModel[4] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Import Box51
		leftLegModel[5] = new ModelRendererTurbo(this, 43, 41, textureX, textureY); // Box 60
		leftLegModel[6] = new ModelRendererTurbo(this, 43, 41, textureX, textureY); // Box 61
		leftLegModel[7] = new ModelRendererTurbo(this, 43, 41, textureX, textureY); // Box 62
		leftLegModel[8] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh stripe
		leftLegModel[9] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh stripe
		leftLegModel[10] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama
		leftLegModel[11] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama
		leftLegModel[12] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Holster
		leftLegModel[13] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Holster strap
		leftLegModel[14] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Blaster grip

		leftLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Import Box39
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.5F, 0.4F, 0.41F, 0.5F, 0.4F, 0.41F, 1F, 0.4F, 0.02F, 1F, 0.4F); // Import Box48
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.09F, 0.7F, 1F, 0.41F, 0F, 1F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F, 0.09F, 0.7F, 1F, 0.41F, 0F, 1F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F); // Import Box49
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.01F, 0.7F, 1F, 0.41F, 0.7F, 1F, 0.41F, -0.3F, 0.4F, 0.01F, -0.3F, 0.4F, 0.01F, 0.7F, 1F, 0.41F, 0.7F, 1F, 0.41F, -0.3F, 0.4F, 0.01F, -0.3F, 0.4F); // Import Box50
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.02F, 0F, 1F, 0.5F, 0.7F, 1F, 0.5F, -0.3F, 0.4F, 0.02F, -0.3F, 0.4F, 0.02F, 0F, 1F, 0.5F, 0.7F, 1F, 0.5F, -0.3F, 0.4F, 0.02F, -0.3F, 0.4F); // Import Box51
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-1.6F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, -0.7F, 1.01F, 0.09F, -1F, 1.01F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0F, 1.01F, 0.09F, 0.7F, 1.01F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 60
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-0.1F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, -1F, 1.01F, 0.01F, -1F, 1.01F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0.7F, 1.01F, 0.01F, 0.7F, 1.01F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 61
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.09F, -1F, 1.01F, 0.41F, -0.7F, 1.01F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F, 0.09F, 0.7F, 1.01F, 0.41F, 0F, 1.01F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F); // Box 62
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(1F, 0F, -3F, 1, 1, 1, 0F, 0F, -0.45F, -0.56F, 0.43F, -0.45F, -0.56F, 0.43F, -0.45F, 0.8F, 0F, -0.45F, 0.8F, 0F, -0.1F, -0.56F, 0.43F, -0.1F, -0.56F, 0.43F, -0.1F, 0.8F, 0F, -0.1F, 0.8F); // Thigh stripe
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(1F, 1F, -3F, 1, 1, 1, 0F, 0F, -0.35F, -0.56F, 0.43F, -0.35F, -0.56F, 0.43F, -0.35F, 0.8F, 0F, -0.35F, 0.8F, 0F, -0.2F, -0.56F, 0.43F, -0.2F, -0.56F, 0.43F, -0.2F, 0.8F, 0F, -0.2F, 0.8F); // Thigh stripe
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(-2F, -2F, 1F, 1, 1, 1, 0F, -0.1F, -0.25F, -0.75F, 3.75F, -0.25F, -0.75F, 3.75F, -0.25F, 0.5F, -0.1F, -0.25F, 0.5F, -0.1F, 6.25F, -1.5F, 3.75F, 6.25F, -1.5F, 3.75F, 6.25F, 1.25F, -0.1F, 6.25F, 1.25F); // Kama
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(2F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.25F, -1.25F, -0.25F, -0.25F, -1.25F, -0.25F, -0.25F, 3.75F, 0F, -0.25F, 3.75F, 0F, 6.25F, -0.9F, -0.25F, 6.25F, -0.9F, -0.25F, 6.25F, 5.25F, 0F, 6.25F, 5.25F); // Kama
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.4F, -0.1F, -0.2F, 0.1F, -0.1F, -0.2F, 0.1F, -0.1F, 0.8F, -0.4F, -0.1F, 0.8F, -0.4F, 1.7F, -0.2F, 0.1F, 1.7F, -0.2F, 0.1F, 1.7F, 0.8F, -0.4F, 1.7F, 0.8F); // Holster
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.4F, -0.6F, -0.12F, 0.18F, -0.6F, -0.12F, 0.18F, -0.6F, 0.88F, -0.4F, -0.6F, 0.88F, -0.4F, 0F, -0.12F, 0.18F, 0F, -0.12F, 0.18F, 0F, 0.88F, -0.4F, 0F, 0.88F); // Holster strap
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(2F, -1F, -1F, 1, 1, 1, 0F, -0.5F, -0.3F, -0.9F, 0F, -0.3F, -0.9F, 0F, -0.3F, 0.7F, -0.5F, -0.3F, 0.7F, -0.5F, 0.15F, -0.9F, 0F, 0.15F, -0.9F, 0F, 0.15F, 0.7F, -0.5F, 0.15F, 0.7F); // Blaster grip
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[15];
		rightLegModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Import Box38
		rightLegModel[1] = new ModelRendererTurbo(this, 41, 17, textureX, textureY); // Import Box42
		rightLegModel[2] = new ModelRendererTurbo(this, 49, 1, textureX, textureY); // Import Box45
		rightLegModel[3] = new ModelRendererTurbo(this, 49, 9, textureX, textureY); // Import Box46
		rightLegModel[4] = new ModelRendererTurbo(this, 17, 17, textureX, textureY); // Import Box47
		rightLegModel[5] = new ModelRendererTurbo(this, 43, 41, textureX, textureY); // Box 57
		rightLegModel[6] = new ModelRendererTurbo(this, 43, 41, textureX, textureY); // Box 58
		rightLegModel[7] = new ModelRendererTurbo(this, 43, 41, textureX, textureY); // Box 59
		rightLegModel[8] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh stripe
		rightLegModel[9] = new ModelRendererTurbo(this, 2, 52, textureX, textureY); // Thigh stripe
		rightLegModel[10] = new ModelRendererTurbo(this, 7, 52, textureX, textureY); // Kama
		rightLegModel[11] = new ModelRendererTurbo(this, 12, 52, textureX, textureY); // Kama
		rightLegModel[12] = new ModelRendererTurbo(this, 17, 52, textureX, textureY); // Holster
		rightLegModel[13] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Holster strap
		rightLegModel[14] = new ModelRendererTurbo(this, 22, 52, textureX, textureY); // Blaster grip

		rightLegModel[0].addShapeBox(-2F, -0.0899999999999999F, -2F, 4, 12, 4, 0F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0.8F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F, 0.01F, 0F, 0.11F); // Import Box38
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2F, 1.91F, -2F, 4, 2, 4, 0F, 0.41F, 2.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.02F, 0.4F, 0.4F, 0.41F, 2.4F, 0.4F, 0.41F, 0.5F, 0.4F, 0.02F, 0.5F, 0.4F, 0.02F, 1F, 0.4F, 0.41F, 1F, 0.4F); // Import Box42
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, 0.7F, 1F, 0.01F, 0.7F, 1F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0.7F, 1F, 0.01F, 0.7F, 1F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Import Box45
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, 0F, 1F, 0.09F, 0.7F, 1F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0F, 1F, 0.09F, 0.7F, 1F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Import Box46
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(1F, 4.91F, -2F, 1, 1, 4, 0F, 0.5F, 0.7F, 1F, 0.02F, 0F, 1F, 0.02F, -0.3F, 0.4F, 0.5F, -0.3F, 0.4F, 0.5F, 0.7F, 1F, 0.02F, 0F, 1F, 0.02F, -0.3F, 0.4F, 0.5F, -0.3F, 0.4F); // Import Box47
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, -0.7F, 1.01F, 0.09F, -1F, 1.01F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0F, 1.01F, 0.09F, 0.7F, 1.01F, 0.09F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 57
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(0.6F, 4.91F, -2F, 1, 1, 4, 0F, 0.09F, -1F, 1.01F, 0.41F, -0.7F, 1.01F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F, 0.09F, 0.7F, 1.01F, 0.41F, 0F, 1.01F, 0.41F, -0.3F, 0.4F, 0.09F, -0.3F, 0.4F); // Box 58
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-0.5F, 4.91F, -2F, 1, 1, 4, 0F, 0.41F, -1F, 1.01F, 0.01F, -1F, 1.01F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F, 0.41F, 0.7F, 1.01F, 0.01F, 0.7F, 1.01F, 0.01F, -0.3F, 0.4F, 0.41F, -0.3F, 0.4F); // Box 59
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-3F, 0F, -3F, 1, 1, 1, 0F, -0.57F, -0.45F, -0.56F, 1F, -0.45F, -0.56F, 1F, -0.45F, 0.8F, -0.57F, -0.45F, 0.8F, -0.57F, -0.1F, -0.56F, 1F, -0.1F, -0.56F, 1F, -0.1F, 0.8F, -0.57F, -0.1F, 0.8F); // Thigh stripe
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-3F, 1F, -3F, 1, 1, 1, 0F, -0.57F, -0.35F, -0.56F, 1F, -0.35F, -0.56F, 1F, -0.35F, 0.8F, -0.57F, -0.35F, 0.8F, -0.57F, -0.2F, -0.56F, 1F, -0.2F, -0.56F, 1F, -0.2F, 0.8F, -0.57F, -0.2F, 0.8F); // Thigh stripe
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-3F, -2F, 1F, 1, 1, 1, 0F, -0.25F, -0.25F, -0.75F, 3.9F, -0.25F, -0.75F, 3.9F, -0.25F, 0.5F, -0.25F, -0.25F, 0.5F, -0.25F, 6.25F, -1.5F, 3.9F, 6.25F, -1.5F, 3.9F, 6.25F, 1.25F, -0.25F, 6.25F, 1.25F); // Kama
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-3F, -2F, -3F, 1, 1, 1, 0F, -0.25F, -0.25F, -1.25F, 0F, -0.25F, -1.25F, 0F, -0.25F, 3.75F, -0.25F, -0.25F, 3.75F, -0.25F, 6.25F, -0.9F, 0F, 6.25F, -0.9F, 0F, 6.25F, 5.25F, -0.25F, 6.25F, 5.25F); // Kama
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.9F, -0.1F, -0.2F, 0.6F, -0.1F, -0.2F, 0.6F, -0.1F, 0.8F, -0.9F, -0.1F, 0.8F, -0.9F, 1.7F, -0.2F, 0.6F, 1.7F, -0.2F, 0.6F, 1.7F, 0.8F, -0.9F, 1.7F, 0.8F); // Holster
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.82F, -0.6F, -0.12F, 0.6F, -0.6F, -0.12F, 0.6F, -0.6F, 0.88F, -0.82F, -0.6F, 0.88F, -0.82F, 0F, -0.12F, 0.6F, 0F, -0.12F, 0.6F, 0F, 0.88F, -0.82F, 0F, 0.88F); // Holster strap
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-3F, -1F, -1F, 1, 1, 1, 0F, 0F, -0.3F, -0.9F, -0.5F, -0.3F, -0.9F, -0.5F, -0.3F, 0.7F, 0F, -0.3F, 0.7F, 0F, 0.15F, -0.9F, -0.5F, 0.15F, -0.9F, -0.5F, 0.15F, 0.7F, 0F, 0.15F, 0.7F); // Blaster grip
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);
	}
}
