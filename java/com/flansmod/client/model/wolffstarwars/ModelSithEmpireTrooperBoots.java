// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SithEmpireTrooperBoots

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelSithEmpireTrooperBoots extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelSithEmpireTrooperBoots() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[14];
		leftLegModel[0] = new ModelRendererTurbo(this, 48, 48, textureX, textureY); // Shin collar
		leftLegModel[1] = new ModelRendererTurbo(this, 46, 64, textureX, textureY); // Shin guard
		leftLegModel[2] = new ModelRendererTurbo(this, 72, 101, textureX, textureY); // Shin plate
		leftLegModel[3] = new ModelRendererTurbo(this, 104, 101, textureX, textureY); // Shin plate outer
		leftLegModel[4] = new ModelRendererTurbo(this, 46, 108, textureX, textureY); // Shin plate inner
		leftLegModel[5] = new ModelRendererTurbo(this, 104, 33, textureX, textureY); // Shin pod
		leftLegModel[6] = new ModelRendererTurbo(this, 16, 108, textureX, textureY); // Shin pod lower
		leftLegModel[7] = new ModelRendererTurbo(this, 52, 21, textureX, textureY); // Calf strap
		leftLegModel[8] = new ModelRendererTurbo(this, 50, 35, textureX, textureY); // Calf strap
		leftLegModel[9] = new ModelRendererTurbo(this, 42, 85, textureX, textureY); // Boot
		leftLegModel[10] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Toe cap
		leftLegModel[11] = new ModelRendererTurbo(this, 64, 0, textureX, textureY); // Sole
		leftLegModel[12] = new ModelRendererTurbo(this, 92, 74, textureX, textureY); // Instep plate
		leftLegModel[13] = new ModelRendererTurbo(this, 84, 93, textureX, textureY); // Instep plate lower

		leftLegModel[0].addShapeBox(-2.045F, 5.25F, -2.72F, 11, 3, 13, 0F, 0F, -0.7F, 0F, -6.335F, -0.7F, 0F, -6.335F, 0F, -7.56F, 0F, 0F, -7.56F, 0F, -1.65F, -0.06F, -6.405F, -1.65F, -0.06F, -6.405F, -1.9F, -7.56F, 0F, -1.9F, -7.56F); // Shin collar
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.03F, 6.5F, -2.5F, 11, 9, 12, 0F, 0F, 0F, 0F, -6.52F, 0F, 0F, -6.52F, 0F, -6.95F, 0F, 0F, -6.95F, 0F, -5.5F, -0.18F, -6.67F, -5.5F, -0.18F, -6.67F, -5.5F, -7.15F, 0F, -5.5F, -7.15F); // Shin guard
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-0.72F, 6.44F, -2.92F, 5, 11, 3, 0F, 0F, 0F, 0F, -3.56F, 0F, 0F, -3.56F, 0F, -2.28F, 0F, 0F, -2.28F, -0.12F, -7.49F, -0.24F, -3.68F, -7.49F, -0.24F, -3.68F, -7.49F, -2.28F, -0.12F, -7.49F, -2.28F); // Shin plate
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(0.88F, 6.44F, -2.92F, 5, 11, 3, 0F, -0.14F, 0F, 0F, -3.43F, 0F, 0F, -3.43F, 0F, -2.28F, -0.14F, 0F, -2.28F, 0F, -7.49F, -0.24F, -3.68F, -7.49F, -0.24F, -3.68F, -7.49F, -2.28F, 0F, -7.49F, -2.28F); // Shin plate outer
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2F, 6.44F, -2.92F, 4, 11, 3, 0F, 0F, 0F, 0F, -3.02F, 0F, 0F, -3.02F, 0F, -2.28F, 0F, 0F, -2.28F, -0.03F, -7.49F, -0.24F, -2.88F, -7.49F, -0.24F, -2.88F, -7.49F, -2.28F, -0.03F, -7.49F, -2.28F); // Shin plate inner
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(2.3F, 6.75F, -1.25F, 2, 5, 7, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -3.65F, -0.1F, -1.55F, -3.65F, -0.1F, -1.55F, -3.65F, -4.85F, 0F, -3.65F, -4.85F); // Shin pod
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(2.2F, 8.1F, -1F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -4.3F, 0F, 0F, -4.3F, 0F, -1.35F, -0.1F, -1.65F, -1.35F, -0.1F, -1.65F, -1.35F, -4.4F, 0F, -1.35F, -4.4F); // Shin pod lower
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-2.045F, 7.2F, -1F, 14, 2, 12, 0F, 0F, 0F, 0F, -9.355F, 0F, 0F, -9.355F, 0F, -8.22F, 0F, 0F, -8.22F, 0F, -1.5F, 0F, -9.375F, -1.5F, 0F, -9.375F, -1.5F, -8.24F, 0F, -1.5F, -8.24F); // Calf strap
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(-2.045F, 8.2F, -0.9F, 14, 2, 11, 0F, 0F, 0F, 0F, -9.405F, 0F, 0F, -9.405F, 0F, -7.42F, 0F, 0F, -7.42F, 0F, -1.6F, 0F, -9.435F, -1.6F, 0F, -9.435F, -1.6F, -7.46F, 0F, -1.6F, -7.46F); // Calf strap
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(-2.03F, 9.95F, -2.25F, 10, 4, 11, 0F, 0F, 0F, 0F, -5.77F, 0F, 0F, -5.77F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -2.5F, 0F, -5.77F, -2.5F, 0F, -5.77F, -2.5F, -6.45F, 0F, -2.5F, -6.45F); // Boot
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(-1.8F, 10.95F, -3.8F, 12, 2, 6, 0F, -0.1F, 0F, -0.1F, -8.35F, 0F, -0.1F, -8.35F, 0F, -4.2F, -0.1F, 0F, -4.2F, 0F, -1.5F, 0F, -8.25F, -1.5F, 0F, -8.25F, -1.5F, -4.2F, 0F, -1.5F, -4.2F); // Toe cap
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(-2.045F, 11.42F, -3.88F, 13, 2, 19, 0F, 0F, 0F, 0F, -8.705F, 0F, 0F, -8.705F, 0F, -12.72F, 0F, 0F, -12.72F, 0F, -1.39F, 0F, -8.705F, -1.39F, 0F, -8.705F, -1.39F, -12.72F, 0F, -1.39F, -12.72F); // Sole
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(-1.9F, 9.75F, -3.35F, 13, 5, 5, 0F, -0.25F, 0F, -0.7F, -9.35F, 0F, -0.7F, -9.35F, 0F, -3.65F, -0.25F, 0F, -3.65F, 0F, -4F, 0F, -9F, -4F, 0F, -8.88F, -3.75F, -3.65F, 0F, -3.75F, -3.65F); // Instep plate
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(-1.97F, 10.6F, -3.95F, 14, 3, 5, 0F, -0.02F, 0F, -0.75F, -9.91F, 0F, -0.75F, -9.63F, 0F, -3.05F, 0F, 0F, -3.05F, -0.27F, -2.45F, 0F, -10.13F, -2.45F, 0F, -9.65F, -2.3F, -3.45F, 0F, -2.3F, -3.45F); // Instep plate lower
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[14];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 48, textureX, textureY); // Shin collar
		rightLegModel[1] = new ModelRendererTurbo(this, 0, 64, textureX, textureY); // Shin guard
		rightLegModel[2] = new ModelRendererTurbo(this, 100, 45, textureX, textureY); // Shin plate
		rightLegModel[3] = new ModelRendererTurbo(this, 88, 101, textureX, textureY); // Shin plate outer
		rightLegModel[4] = new ModelRendererTurbo(this, 32, 108, textureX, textureY); // Shin plate inner
		rightLegModel[5] = new ModelRendererTurbo(this, 104, 21, textureX, textureY); // Shin pod
		rightLegModel[6] = new ModelRendererTurbo(this, 0, 108, textureX, textureY); // Shin pod lower
		rightLegModel[7] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Calf strap
		rightLegModel[8] = new ModelRendererTurbo(this, 0, 35, textureX, textureY); // Calf strap
		rightLegModel[9] = new ModelRendererTurbo(this, 0, 85, textureX, textureY); // Boot
		rightLegModel[10] = new ModelRendererTurbo(this, 0, 100, textureX, textureY); // Toe cap
		rightLegModel[11] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Sole
		rightLegModel[12] = new ModelRendererTurbo(this, 92, 64, textureX, textureY); // Instep plate
		rightLegModel[13] = new ModelRendererTurbo(this, 84, 85, textureX, textureY); // Instep plate lower

		rightLegModel[0].addShapeBox(-2.62F, 5.25F, -2.72F, 11, 3, 13, 0F, 0F, -0.7F, 0F, -6.335F, -0.7F, 0F, -6.335F, 0F, -7.56F, 0F, 0F, -7.56F, -0.07F, -1.65F, -0.06F, -6.335F, -1.65F, -0.06F, -6.335F, -1.9F, -7.56F, -0.07F, -1.9F, -7.56F); // Shin collar
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.45F, 6.5F, -2.5F, 11, 9, 12, 0F, 0F, 0F, 0F, -6.52F, 0F, 0F, -6.52F, 0F, -6.95F, 0F, 0F, -6.95F, -0.15F, -5.5F, -0.18F, -6.52F, -5.5F, -0.18F, -6.52F, -5.5F, -7.15F, -0.15F, -5.5F, -7.15F); // Shin guard
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-0.72F, 6.44F, -2.92F, 5, 11, 3, 0F, 0F, 0F, 0F, -3.56F, 0F, 0F, -3.56F, 0F, -2.28F, 0F, 0F, -2.28F, -0.12F, -7.49F, -0.24F, -3.68F, -7.49F, -0.24F, -3.68F, -7.49F, -2.28F, -0.12F, -7.49F, -2.28F); // Shin plate
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.45F, 6.44F, -2.92F, 5, 11, 3, 0F, 0F, 0F, 0F, -3.57F, 0F, 0F, -3.57F, 0F, -2.28F, 0F, 0F, -2.28F, -0.25F, -7.49F, -0.24F, -3.43F, -7.49F, -0.24F, -3.43F, -7.49F, -2.28F, -0.25F, -7.49F, -2.28F); // Shin plate outer
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(0.88F, 6.44F, -2.92F, 4, 11, 3, 0F, -0.14F, 0F, 0F, -2.88F, 0F, 0F, -2.88F, 0F, -2.28F, -0.14F, 0F, -2.28F, 0F, -7.49F, -0.24F, -2.91F, -7.49F, -0.24F, -2.91F, -7.49F, -2.28F, 0F, -7.49F, -2.28F); // Shin plate inner
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-2.85F, 6.75F, -1.25F, 2, 5, 7, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -4.75F, 0F, 0F, -4.75F, -0.1F, -3.65F, -0.1F, -1.45F, -3.65F, -0.1F, -1.45F, -3.65F, -4.85F, -0.1F, -3.65F, -4.85F); // Shin pod
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-2.65F, 8.1F, -1F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -4.3F, 0F, 0F, -4.3F, -0.1F, -1.35F, -0.1F, -1.55F, -1.35F, -0.1F, -1.55F, -1.35F, -4.4F, -0.1F, -1.35F, -4.4F); // Shin pod lower
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-2.6F, 7.2F, -1F, 14, 2, 12, 0F, 0F, 0F, 0F, -9.355F, 0F, 0F, -9.355F, 0F, -8.22F, 0F, 0F, -8.22F, -0.02F, -1.5F, 0F, -9.355F, -1.5F, 0F, -9.355F, -1.5F, -8.24F, -0.02F, -1.5F, -8.24F); // Calf strap
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-2.55F, 8.2F, -0.9F, 14, 2, 11, 0F, 0F, 0F, 0F, -9.405F, 0F, 0F, -9.405F, 0F, -7.42F, 0F, 0F, -7.42F, -0.03F, -1.6F, 0F, -9.405F, -1.6F, 0F, -9.405F, -1.6F, -7.46F, -0.03F, -1.6F, -7.46F); // Calf strap
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-2.2F, 9.95F, -2.25F, 10, 4, 11, 0F, 0F, 0F, 0F, -5.77F, 0F, 0F, -5.77F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -2.5F, 0F, -5.77F, -2.5F, 0F, -5.77F, -2.5F, -6.45F, 0F, -2.5F, -6.45F); // Boot
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-1.95F, 10.95F, -3.8F, 12, 2, 6, 0F, -0.1F, 0F, -0.1F, -8.35F, 0F, -0.1F, -8.35F, 0F, -4.2F, -0.1F, 0F, -4.2F, 0F, -1.5F, 0F, -8.25F, -1.5F, 0F, -8.25F, -1.5F, -4.2F, 0F, -1.5F, -4.2F); // Toe cap
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-2.25F, 11.42F, -3.88F, 13, 2, 19, 0F, 0F, 0F, 0F, -8.705F, 0F, 0F, -8.705F, 0F, -12.72F, 0F, 0F, -12.72F, 0F, -1.39F, 0F, -8.705F, -1.39F, 0F, -8.705F, -1.39F, -12.72F, 0F, -1.39F, -12.72F); // Sole
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-2.22F, 9.75F, -3.35F, 13, 5, 5, 0F, -0.47F, 0F, -0.7F, -9.13F, 0F, -0.7F, -9.13F, 0F, -3.65F, -0.47F, 0F, -3.65F, -0.12F, -4F, 0F, -8.88F, -4F, 0F, -8.88F, -3.75F, -3.65F, 0F, -3.75F, -3.65F); // Instep plate
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-2.4F, 10.6F, -3.95F, 14, 3, 5, 0F, -0.28F, 0F, -0.75F, -9.65F, 0F, -0.75F, -9.63F, 0F, -3.05F, 0F, 0F, -3.05F, -0.5F, -2.45F, 0F, -9.9F, -2.45F, 0F, -9.63F, -2.3F, -3.45F, -0.02F, -2.3F, -3.45F); // Instep plate lower
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);
	}
}
