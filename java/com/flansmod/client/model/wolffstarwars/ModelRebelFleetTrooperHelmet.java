// This file is for Flan's Flying Mod Version 4.0.x+

// Model: RebelFleetTrooperHelmet

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelRebelFleetTrooperHelmet extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelRebelFleetTrooperHelmet() //Same as Filename
	{
		headModel = new ModelRendererTurbo[30];
		headModel[0] = new ModelRendererTurbo(this, 56, 97, textureX, textureY); // Visor crown
		headModel[1] = new ModelRendererTurbo(this, 64, 86, textureX, textureY); // Visor
		headModel[2] = new ModelRendererTurbo(this, 0, 59, textureX, textureY); // Brow band
		headModel[3] = new ModelRendererTurbo(this, 0, 73, textureX, textureY); // Visor crown rear
		headModel[4] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Visor rear
		headModel[5] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Brow band side
		headModel[6] = new ModelRendererTurbo(this, 0, 112, textureX, textureY); // Shell crown
		headModel[7] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Shell side upper
		headModel[8] = new ModelRendererTurbo(this, 0, 102, textureX, textureY); // Shell side
		headModel[9] = new ModelRendererTurbo(this, 78, 43, textureX, textureY); // Shell rear crown
		headModel[10] = new ModelRendererTurbo(this, 0, 89, textureX, textureY); // Shell rear upper
		headModel[11] = new ModelRendererTurbo(this, 64, 73, textureX, textureY); // Shell rear
		headModel[12] = new ModelRendererTurbo(this, 90, 38, textureX, textureY); // Neck guard front
		headModel[13] = new ModelRendererTurbo(this, 102, 38, textureX, textureY); // Neck guard front
		headModel[14] = new ModelRendererTurbo(this, 112, 97, textureX, textureY); // Neck guard
		headModel[15] = new ModelRendererTurbo(this, 112, 106, textureX, textureY); // Neck guard
		headModel[16] = new ModelRendererTurbo(this, 54, 109, textureX, textureY); // Rear guard
		headModel[17] = new ModelRendererTurbo(this, 76, 59, textureX, textureY); // Rear guard brim
		headModel[18] = new ModelRendererTurbo(this, 92, 10, textureX, textureY); // Ear box
		headModel[19] = new ModelRendererTurbo(this, 110, 28, textureX, textureY); // Ear box knob
		headModel[20] = new ModelRendererTurbo(this, 124, 70, textureX, textureY); // Antenna
		headModel[21] = new ModelRendererTurbo(this, 124, 81, textureX, textureY); // Antenna tip
		headModel[22] = new ModelRendererTurbo(this, 122, 26, textureX, textureY); // Antenna socket
		headModel[23] = new ModelRendererTurbo(this, 104, 109, textureX, textureY); // Chin strap front
		headModel[24] = new ModelRendererTurbo(this, 104, 109, textureX, textureY); // Chin strap front
		headModel[25] = new ModelRendererTurbo(this, 122, 10, textureX, textureY); // Chin strap rear
		headModel[26] = new ModelRendererTurbo(this, 122, 10, textureX, textureY); // Chin strap rear
		headModel[27] = new ModelRendererTurbo(this, 90, 28, textureX, textureY); // Chin strap
		headModel[28] = new ModelRendererTurbo(this, 90, 33, textureX, textureY); // Chin strap
		headModel[29] = new ModelRendererTurbo(this, 92, 0, textureX, textureY); // Chin cup

		headModel[0].addShapeBox(-4.6F, -10.65F, -4.65F, 23, 7, 5, 0F, -2.9F, -0.45F, -1.65F, -16.7F, -0.45F, -1.65F, -16.1F, 0F, -1.95F, -2.3F, 0F, -1.95F, -0.75F, -5.65F, 0F, -14.55F, -5.65F, 0F, -13.8F, -6.15F, -3.15F, 0F, -6.15F, -3.15F); // Visor crown
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-5F, -9.8F, -5.25F, 24, 6, 5, 0F, -1.15F, -0.5F, -0.6F, -15.15F, -0.5F, -0.6F, -14.4F, 0F, -2.55F, -0.4F, 0F, -2.55F, -0.7F, -3.8F, 0F, -14.7F, -3.8F, 0F, -14F, -3.8F, -3.2F, 0F, -3.8F, -3.2F); // Visor
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-5.1F, -7.6F, -5.4F, 31, 7, 7, 0F, -0.8F, 0F, -0.15F, -21.6F, 0F, -0.15F, -20.9F, 0F, -5.05F, -0.1F, 0F, -5.05F, -0.8F, -4.75F, 0F, -21.6F, -4.75F, 0F, -20.8F, -4.75F, -5.15F, 0F, -4.75F, -5.15F); // Brow band
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-4.7F, -10.8F, -2.8F, 23, 7, 9, 0F, -2.4F, -0.15F, -1.2F, -16F, -0.15F, -1.2F, -15.9F, 0F, -5.6F, -2.3F, 0F, -5.6F, -0.1F, -6F, 0F, -13.7F, -6F, 0F, -13.6F, -6.15F, -5.45F, 0F, -6.15F, -5.45F); // Visor crown rear
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-5.2F, -9.95F, -3.45F, 32, 9, 13, 0F, -0.6F, -0.15F, -0.65F, -22.2F, -0.15F, -0.65F, -22.1F, 0F, -8.8F, -0.5F, 0F, -8.8F, -0.2F, -6.65F, 0F, -21.8F, -6.65F, 0F, -21.6F, -6.3F, -8.75F, 0F, -6.3F, -8.75F); // Visor rear
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-5.3F, -7.6F, -3.55F, 32, 7, 14, 0F, -0.3F, 0F, -0.1F, -21.7F, 0F, -0.1F, -21.5F, -0.35F, -9.65F, -0.1F, -0.35F, -9.65F, -0.2F, -4.75F, 0F, -21.6F, -4.75F, 0F, -21.4F, -4.65F, -9.65F, 0F, -4.65F, -9.65F); // Brow band side
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-4.7F, -10.8F, 0.6F, 19, 5, 5, 0F, -2.3F, 0F, 0F, -11.9F, 0F, 0F, -11.9F, -0.25F, -2.8F, -2.3F, -0.25F, -2.8F, 0F, -4.15F, -0.15F, -9.6F, -4.15F, -0.15F, -9.6F, -3.8F, -2.8F, 0F, -3.8F, -2.8F); // Shell crown
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(-5.2F, -9.95F, 0.75F, 32, 9, 7, 0F, -0.5F, 0F, 0F, -22.1F, 0F, 0F, -22.1F, -0.35F, -4.95F, -0.5F, -0.35F, -4.95F, 0F, -6.3F, -0.05F, -21.6F, -6.3F, -0.05F, -21.65F, -6.15F, -4.95F, -0.05F, -6.15F, -4.95F); // Shell side upper
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-5.35F, -7.25F, 0.8F, 22, 5, 5, 0F, -0.15F, 0F, 0F, -11.45F, 0F, 0F, -11.5F, -0.15F, -3F, -0.2F, -0.15F, -3F, -0.05F, -3F, 0F, -11.35F, -3F, 0F, -11.3F, -2.85F, -3F, 0F, -2.85F, -3F); // Shell side
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(-4.7F, -10.55F, 2.8F, 19, 6, 6, 0F, -2.3F, 0F, 0F, -11.9F, 0F, 0F, -12.3F, -1.2F, -3.9F, -2.7F, -1.2F, -3.9F, 0F, -5.05F, 0F, -9.6F, -5.05F, 0F, -9.95F, -3.95F, -3.5F, -0.35F, -3.95F, -3.5F); // Shell rear crown
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(-5.15F, -9.6F, 2.8F, 21, 6, 7, 0F, -0.45F, 0F, 0F, -11.15F, 0F, 0F, -11.5F, -1.1F, -4.5F, -0.8F, -1.1F, -4.5F, 0F, -3.5F, 0F, -10.7F, -3.5F, 0F, -11.45F, -2.6F, -3.9F, -0.75F, -2.6F, -3.9F); // Shell rear upper
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(-5.35F, -7.1F, 2.8F, 22, 5, 8, 0F, -0.2F, 0F, 0F, -11.5F, 0F, 0F, -12.25F, -0.9F, -4.9F, -0.95F, -0.9F, -4.9F, 0F, -3F, 0F, -11.3F, -3F, 0F, -12.25F, -2.1F, -4.45F, -0.95F, -2.1F, -4.45F); // Shell rear
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(-5.4F, -5.3F, 0.4F, 3, 2, 3, 0F, -0.1F, 0F, 0F, -1.9F, 0F, 0F, -1.9F, -0.1F, -1.7F, -0.07F, -0.1F, -1.7F, -0.1F, -1.9F, 0F, -1.9F, -1.9F, 0F, -1.9F, -1.3F, -1.7F, 0F, -1.3F, -1.7F); // Neck guard front
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(4.3F, -5.3F, 0.4F, 3, 2, 3, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -1.97F, -0.1F, -1.7F, 0F, -0.1F, -1.7F, 0F, -1.9F, 0F, -2F, -1.9F, 0F, -1.9F, -1.3F, -1.7F, 0F, -1.3F, -1.7F); // Neck guard front
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(-5.5F, -5.2F, 1.7F, 3, 5, 4, 0F, -0.17F, 0F, 0F, -1.8F, 0F, 0F, -1.8F, -0.1F, -2.9F, -0.15F, -0.1F, -2.9F, -0.1F, -4.4F, 0F, -1.8F, -4.4F, 0F, -1.8F, -2.9F, -2.9F, 0F, -2.9F, -2.9F); // Neck guard
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(4.3F, -5.2F, 1.7F, 3, 5, 4, 0F, 0F, 0F, 0F, -1.97F, 0F, 0F, -1.95F, -0.1F, -2.9F, 0F, -0.1F, -2.9F, 0F, -4.4F, 0F, -1.9F, -4.4F, 0F, -1.8F, -2.9F, -2.9F, 0F, -2.9F, -2.9F); // Neck guard
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(-5.5F, -5.1F, 2.8F, 18, 4, 7, 0F, -0.15F, 0F, 0F, -7.15F, 0F, 0F, -8.1F, -0.9F, -3.45F, -1.1F, -0.9F, -3.45F, 0F, -2F, 0F, -7F, -2F, 0F, -7.95F, -1.5F, -2.95F, -0.95F, -1.5F, -2.95F); // Rear guard
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(-5.65F, -3.1F, 2.8F, 19, 4, 7, 0F, -0.15F, 0F, 0F, -7.85F, 0F, 0F, -8.8F, -0.5F, -2.95F, -1.1F, -0.5F, -2.95F, 0F, -2.6F, -1.4F, -7.7F, -2.6F, -1.4F, -8.6F, -2F, -2.4F, -0.9F, -2F, -2.4F); // Rear guard brim
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(3.8F, -7.85F, 1.7F, 6, 9, 9, 0F, -0.8F, 0F, -0.1F, -3.75F, 0F, -0.2F, -4.1F, 0F, -6.4F, 0F, 0F, -6.3F, -1F, -6.25F, 0F, -3.5F, -6.25F, -0.1F, -3.75F, -6.25F, -6.25F, -0.4F, -6.25F, -6.2F); // Ear box
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(5.7F, -6.75F, 2.4F, 3, 5, 5, 0F, 0F, 0F, 0F, -2.43F, 0F, 0F, -2.55F, 0F, -3.9F, 0F, 0F, -3.9F, 0F, -3.9F, 0F, -2.33F, -3.9F, 0F, -2.45F, -3.9F, -3.9F, 0F, -3.9F, -3.9F); // Ear box knob
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(4.94F, -12.6F, 2.69F, 1, 10, 1, 0F, 0F, 0F, 0F, -0.88F, 0F, 0F, -0.88F, 0F, -0.88F, 0F, 0F, -0.88F, -0.17F, -5.2F, -0.82F, -0.65F, -5.2F, -0.82F, -0.65F, -5.2F, 0F, -0.17F, -5.2F, 0F); // Antenna
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(4.81F, -15.8F, 2.11F, 1, 7, 1, 0F, 0F, 0F, 0F, -0.92F, 0F, 0F, -0.92F, 0F, -0.92F, 0F, 0F, -0.92F, -0.13F, -3.8F, -0.58F, -0.75F, -3.8F, -0.58F, -0.75F, -3.8F, -0.3F, -0.13F, -3.8F, -0.3F); // Antenna tip
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(4.96F, -8.05F, 3.36F, 1, 1, 1, 0F, -0.04F, 0F, -0.04F, -0.56F, 0F, -0.04F, -0.56F, 0F, -0.56F, -0.04F, 0F, -0.56F, 0F, -0.65F, 0F, -0.52F, -0.65F, 0F, -0.52F, -0.65F, -0.52F, 0F, -0.65F, -0.52F); // Antenna socket
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(-4.22F, -5.6F, -3.9F, 1, 11, 2, 0F, 0F, 0F, -1.15F, -0.73F, 0F, -1.15F, -0.73F, 0F, -0.2F, 0F, 0F, -0.2F, 0F, -6.6F, 0F, -0.73F, -6.6F, 0F, -0.73F, -6.6F, -1.35F, 0F, -6.6F, -1.35F); // Chin strap front
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(3.95F, -5.6F, -3.9F, 1, 11, 2, 0F, 0F, 0F, -1.15F, -0.73F, 0F, -1.15F, -0.73F, 0F, -0.2F, 0F, 0F, -0.2F, 0F, -6.6F, 0F, -0.73F, -6.6F, 0F, -0.73F, -6.6F, -1.35F, 0F, -6.6F, -1.35F); // Chin strap front
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(-4.22F, -5.6F, -3.6F, 1, 14, 2, 0F, 0F, 0F, -3.8F, -0.73F, 0F, -3.8F, -0.73F, 0F, 2.45F, 0F, 0F, 2.45F, 0F, -9.6F, 0F, -0.73F, -9.6F, 0F, -0.73F, -9.6F, -1.25F, 0F, -9.6F, -1.25F); // Chin strap rear
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(3.95F, -5.6F, -3.6F, 1, 14, 2, 0F, 0F, 0F, -3.8F, -0.73F, 0F, -3.8F, -0.73F, 0F, 2.45F, 0F, 0F, 2.45F, 0F, -9.6F, 0F, -0.73F, -9.6F, 0F, -0.73F, -9.6F, -1.25F, 0F, -9.6F, -1.25F); // Chin strap rear
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(-4.22F, -1.75F, -4.32F, 7, 2, 3, 0F, 0F, 0F, -0.1F, -4.48F, -0.8F, 0F, -4.48F, -0.8F, -2.58F, 0F, 0F, -1.88F, 0F, -1.3F, -0.1F, -4.48F, -0.5F, 0F, -4.48F, -0.5F, -2.58F, 0F, -1.3F, -1.88F); // Chin strap
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(1.7F, -1.75F, -4.32F, 7, 2, 3, 0F, 0F, -0.8F, 0F, -4.48F, 0F, -0.1F, -4.48F, 0F, -1.88F, 0F, -0.8F, -2.58F, 0F, -0.5F, 0F, -4.48F, -1.3F, -0.1F, -4.48F, -1.3F, -1.88F, 0F, -0.5F, -2.58F); // Chin strap
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(-1.95F, -1.15F, -4.6F, 12, 5, 5, 0F, -0.6F, 0F, -0.15F, -8.7F, 0F, -0.15F, -8.1F, -0.15F, -4.3F, 0F, -0.15F, -4.3F, -0.95F, -3.63F, 0F, -9.05F, -3.63F, 0F, -8.35F, -3.63F, -3.8F, -0.25F, -3.63F, -3.8F); // Chin cup
		headModel[29].setRotationPoint(0F, 0F, 0F);
	}
}
