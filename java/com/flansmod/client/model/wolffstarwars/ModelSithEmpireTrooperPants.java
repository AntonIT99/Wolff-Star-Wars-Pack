// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SithEmpireTrooperPants

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelSithEmpireTrooperPants extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelSithEmpireTrooperPants() //Same as Filename
	{
		leftLegModel = new ModelRendererTurbo[16];
		leftLegModel[0] = new ModelRendererTurbo(this, 36, 66, textureX, textureY); // Trousers
		leftLegModel[1] = new ModelRendererTurbo(this, 60, 21, textureX, textureY); // Thigh plate
		leftLegModel[2] = new ModelRendererTurbo(this, 60, 46, textureX, textureY); // Thigh plate lower
		leftLegModel[3] = new ModelRendererTurbo(this, 64, 0, textureX, textureY); // Thigh band
		leftLegModel[4] = new ModelRendererTurbo(this, 72, 77, textureX, textureY); // Knee strap
		leftLegModel[5] = new ModelRendererTurbo(this, 98, 95, textureX, textureY); // Knee cap
		leftLegModel[6] = new ModelRendererTurbo(this, 0, 100, textureX, textureY); // Knee cap
		leftLegModel[7] = new ModelRendererTurbo(this, 26, 100, textureX, textureY); // Knee cap
		leftLegModel[8] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Knee rim
		leftLegModel[9] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Knee rim
		leftLegModel[10] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Knee rim
		leftLegModel[11] = new ModelRendererTurbo(this, 108, 66, textureX, textureY); // Knee disc
		leftLegModel[12] = new ModelRendererTurbo(this, 108, 70, textureX, textureY); // Knee disc
		leftLegModel[13] = new ModelRendererTurbo(this, 108, 70, textureX, textureY); // Knee disc
		leftLegModel[14] = new ModelRendererTurbo(this, 118, 77, textureX, textureY); // Knee tab
		leftLegModel[15] = new ModelRendererTurbo(this, 118, 77, textureX, textureY); // Knee tab

		leftLegModel[0].addShapeBox(-2.01F, -0.3F, -2.12F, 9, 25, 9, 0F, 0F, 0F, 0F, -4.87F, 0F, 0F, -4.87F, 0F, -4.76F, 0F, 0F, -4.76F, 0F, -12.7F, 0F, -4.87F, -12.7F, 0F, -4.87F, -12.7F, -4.76F, 0F, -12.7F, -4.76F); // Trousers
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(-2.03F, 0.1F, -2.61F, 14, 9, 16, 0F, 0F, -1.1F, -0.09F, -9.47F, 0F, -0.09F, -9.47F, 0F, -10.87F, 0F, -1F, -10.87F, 0F, -6.15F, 0F, -9.39F, -6.15F, 0F, -9.39F, -6.15F, -10.8F, 0F, -6.15F, -10.8F); // Thigh plate
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-2.03F, 2.95F, -2.66F, 14, 4, 16, 0F, 0F, 0F, -0.05F, -9.39F, 0F, -0.05F, -9.39F, 0F, -10.75F, 0F, 0F, -10.75F, 0F, -3.05F, 0F, -9.35F, -2.9F, 0F, -9.35F, -2.9F, -10.72F, 0F, -3.05F, -10.72F); // Thigh plate lower
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(-2.045F, -1.05F, -2.72F, 15, 4, 17, 0F, 0F, -1.5F, -0.1F, -10.335F, 0F, -0.1F, -10.335F, 0F, -11.66F, 0F, -1.4F, -11.66F, 0F, -1.5F, 0F, -10.235F, -2.75F, 0F, -10.235F, -2.75F, -11.56F, 0F, -1.65F, -11.56F); // Thigh band
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(-2.03F, 4.45F, -2.3F, 9, 2, 9, 0F, 0F, 0F, 0F, -4.65F, 0F, 0F, -4.65F, 0F, -4.7F, 0F, 0F, -4.7F, 0F, -1.1F, 0F, -4.65F, -1.1F, 0F, -4.65F, -1.1F, -4.7F, 0F, -1.1F, -4.7F); // Knee strap
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(-1.5F, 3.57F, -3F, 10, 4, 3, 0F, -0.899F, 0F, 0F, -7.799F, 0F, 0F, -7.799F, 0F, -2.1F, -0.899F, 0F, -2.1F, 0F, -3.258F, 0F, -6.9F, -3.258F, 0F, -6.9F, -3.258F, -2.1F, 0F, -3.258F, -2.1F); // Knee cap
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(-1.5F, 4.312F, -3F, 10, 4, 3, 0F, 0F, 0F, 0F, -6.9F, 0F, 0F, -6.9F, 0F, -2.1F, 0F, 0F, -2.1F, 0F, -2.924F, 0F, -6.9F, -2.924F, 0F, -6.9F, -2.924F, -2.1F, 0F, -2.924F, -2.1F); // Knee cap
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(-1.5F, 5.388F, -3F, 10, 4, 3, 0F, 0F, 0F, 0F, -6.9F, 0F, 0F, -6.9F, 0F, -2.1F, 0F, 0F, -2.1F, -0.899F, -3.258F, 0F, -7.799F, -3.258F, 0F, -7.799F, -3.258F, -2.1F, -0.899F, -3.258F, -2.1F); // Knee cap
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(-1.15F, 3.85F, -3.1F, 5, 2, 1, 0F, -0.696F, 0F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -0.8F, -0.696F, 0F, -0.8F, 0F, -1.42F, 0F, -2.6F, -1.42F, 0F, -2.6F, -1.42F, -0.8F, 0F, -1.42F, -0.8F); // Knee rim
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(-1.15F, 4.43F, -3.1F, 5, 2, 1, 0F, 0F, 0F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.16F, 0F, -2.6F, -1.16F, 0F, -2.6F, -1.16F, -0.8F, 0F, -1.16F, -0.8F); // Knee rim
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(-1.15F, 5.27F, -3.1F, 5, 2, 1, 0F, 0F, 0F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -0.8F, 0F, 0F, -0.8F, -0.696F, -1.42F, 0F, -3.296F, -1.42F, 0F, -3.296F, -1.42F, -0.8F, -0.696F, -1.42F, -0.8F); // Knee rim
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(-1.05F, 3.95F, -3.2F, 7, 3, 1, 0F, -0.638F, 0F, 0F, -5.438F, 0F, 0F, -5.438F, 0F, -0.7F, -0.638F, 0F, -0.7F, 0F, -2.478F, 0F, -4.8F, -2.478F, 0F, -4.8F, -2.478F, -0.7F, 0F, -2.478F, -0.7F); // Knee disc
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(-1.05F, 4.472F, -3.2F, 7, 3, 1, 0F, 0F, 0F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -0.7F, 0F, 0F, -0.7F, 0F, -2.244F, 0F, -4.8F, -2.244F, 0F, -4.8F, -2.244F, -0.7F, 0F, -2.244F, -0.7F); // Knee disc
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(-1.05F, 5.228F, -3.2F, 7, 3, 1, 0F, 0F, 0F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -0.7F, 0F, 0F, -0.7F, -0.638F, -2.478F, 0F, -5.438F, -2.478F, 0F, -5.438F, -2.478F, -0.7F, -0.638F, -2.478F, -0.7F); // Knee disc
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(-0.45F, 3.72F, -3.26F, 3, 2, 2, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -1.4F, 0F, -2F, -1.4F, 0F, -2F, -1.4F, -1.64F, 0F, -1.4F, -1.64F); // Knee tab
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		leftLegModel[15].addShapeBox(-0.45F, 5.38F, -3.26F, 3, 2, 2, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -1.4F, 0F, -2F, -1.4F, 0F, -2F, -1.4F, -1.64F, 0F, -1.4F, -1.64F); // Knee tab
		leftLegModel[15].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[16];
		rightLegModel[0] = new ModelRendererTurbo(this, 0, 66, textureX, textureY); // Trousers
		rightLegModel[1] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Thigh plate
		rightLegModel[2] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Thigh plate lower
		rightLegModel[3] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Thigh band
		rightLegModel[4] = new ModelRendererTurbo(this, 72, 66, textureX, textureY); // Knee strap
		rightLegModel[5] = new ModelRendererTurbo(this, 72, 88, textureX, textureY); // Knee cap
		rightLegModel[6] = new ModelRendererTurbo(this, 98, 88, textureX, textureY); // Knee cap
		rightLegModel[7] = new ModelRendererTurbo(this, 72, 95, textureX, textureY); // Knee cap
		rightLegModel[8] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Knee rim
		rightLegModel[9] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Knee rim
		rightLegModel[10] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Knee rim
		rightLegModel[11] = new ModelRendererTurbo(this, 108, 66, textureX, textureY); // Knee disc
		rightLegModel[12] = new ModelRendererTurbo(this, 108, 70, textureX, textureY); // Knee disc
		rightLegModel[13] = new ModelRendererTurbo(this, 108, 70, textureX, textureY); // Knee disc
		rightLegModel[14] = new ModelRendererTurbo(this, 108, 77, textureX, textureY); // Knee tab
		rightLegModel[15] = new ModelRendererTurbo(this, 108, 77, textureX, textureY); // Knee tab

		rightLegModel[0].addShapeBox(-2.12F, -0.3F, -2.12F, 9, 25, 9, 0F, 0F, 0F, 0F, -4.87F, 0F, 0F, -4.87F, 0F, -4.76F, 0F, 0F, -4.76F, 0F, -12.7F, 0F, -4.87F, -12.7F, 0F, -4.87F, -12.7F, -4.76F, 0F, -12.7F, -4.76F); // Trousers
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-2.58F, 0.1F, -2.61F, 14, 9, 16, 0F, -0.08F, 0F, -0.09F, -9.39F, -1.1F, -0.09F, -9.39F, -1F, -10.87F, -0.08F, 0F, -10.87F, 0F, -6.15F, 0F, -9.39F, -6.15F, 0F, -9.39F, -6.15F, -10.8F, 0F, -6.15F, -10.8F); // Thigh plate
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-2.62F, 2.95F, -2.66F, 14, 4, 16, 0F, -0.04F, 0F, -0.05F, -9.35F, 0F, -0.05F, -9.35F, 0F, -10.75F, -0.04F, 0F, -10.75F, 0F, -2.9F, 0F, -9.35F, -3.05F, 0F, -9.35F, -3.05F, -10.72F, 0F, -2.9F, -10.72F); // Thigh plate lower
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-2.72F, -1.05F, -2.72F, 15, 4, 17, 0F, -0.1F, 0F, -0.1F, -10.235F, -1.5F, -0.1F, -10.235F, -1.4F, -11.66F, -0.1F, 0F, -11.66F, 0F, -2.75F, 0F, -10.235F, -1.5F, 0F, -10.235F, -1.65F, -11.56F, 0F, -2.75F, -11.56F); // Thigh band
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-2.32F, 4.45F, -2.3F, 9, 2, 9, 0F, 0F, 0F, 0F, -4.65F, 0F, 0F, -4.65F, 0F, -4.7F, 0F, 0F, -4.7F, 0F, -1.1F, 0F, -4.65F, -1.1F, 0F, -4.65F, -1.1F, -4.7F, 0F, -1.1F, -4.7F); // Knee strap
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-1.6F, 3.57F, -3F, 10, 4, 3, 0F, -0.899F, 0F, 0F, -7.799F, 0F, 0F, -7.799F, 0F, -2.1F, -0.899F, 0F, -2.1F, 0F, -3.258F, 0F, -6.9F, -3.258F, 0F, -6.9F, -3.258F, -2.1F, 0F, -3.258F, -2.1F); // Knee cap
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-1.6F, 4.312F, -3F, 10, 4, 3, 0F, 0F, 0F, 0F, -6.9F, 0F, 0F, -6.9F, 0F, -2.1F, 0F, 0F, -2.1F, 0F, -2.924F, 0F, -6.9F, -2.924F, 0F, -6.9F, -2.924F, -2.1F, 0F, -2.924F, -2.1F); // Knee cap
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-1.6F, 5.388F, -3F, 10, 4, 3, 0F, 0F, 0F, 0F, -6.9F, 0F, 0F, -6.9F, 0F, -2.1F, 0F, 0F, -2.1F, -0.899F, -3.258F, 0F, -7.799F, -3.258F, 0F, -7.799F, -3.258F, -2.1F, -0.899F, -3.258F, -2.1F); // Knee cap
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-1.25F, 3.85F, -3.1F, 5, 2, 1, 0F, -0.696F, 0F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -0.8F, -0.696F, 0F, -0.8F, 0F, -1.42F, 0F, -2.6F, -1.42F, 0F, -2.6F, -1.42F, -0.8F, 0F, -1.42F, -0.8F); // Knee rim
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-1.25F, 4.43F, -3.1F, 5, 2, 1, 0F, 0F, 0F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -1.16F, 0F, -2.6F, -1.16F, 0F, -2.6F, -1.16F, -0.8F, 0F, -1.16F, -0.8F); // Knee rim
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-1.25F, 5.27F, -3.1F, 5, 2, 1, 0F, 0F, 0F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -0.8F, 0F, 0F, -0.8F, -0.696F, -1.42F, 0F, -3.296F, -1.42F, 0F, -3.296F, -1.42F, -0.8F, -0.696F, -1.42F, -0.8F); // Knee rim
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-1.15F, 3.95F, -3.2F, 7, 3, 1, 0F, -0.638F, 0F, 0F, -5.438F, 0F, 0F, -5.438F, 0F, -0.7F, -0.638F, 0F, -0.7F, 0F, -2.478F, 0F, -4.8F, -2.478F, 0F, -4.8F, -2.478F, -0.7F, 0F, -2.478F, -0.7F); // Knee disc
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-1.15F, 4.472F, -3.2F, 7, 3, 1, 0F, 0F, 0F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -0.7F, 0F, 0F, -0.7F, 0F, -2.244F, 0F, -4.8F, -2.244F, 0F, -4.8F, -2.244F, -0.7F, 0F, -2.244F, -0.7F); // Knee disc
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-1.15F, 5.228F, -3.2F, 7, 3, 1, 0F, 0F, 0F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -0.7F, 0F, 0F, -0.7F, -0.638F, -2.478F, 0F, -5.438F, -2.478F, 0F, -5.438F, -2.478F, -0.7F, -0.638F, -2.478F, -0.7F); // Knee disc
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-0.55F, 3.72F, -3.26F, 3, 2, 2, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -1.4F, 0F, -2F, -1.4F, 0F, -2F, -1.4F, -1.64F, 0F, -1.4F, -1.64F); // Knee tab
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel[15].addShapeBox(-0.55F, 5.38F, -3.26F, 3, 2, 2, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -1.4F, 0F, -2F, -1.4F, 0F, -2F, -1.4F, -1.64F, 0F, -1.4F, -1.64F); // Knee tab
		rightLegModel[15].setRotationPoint(0F, 0F, 0F);
	}
}
