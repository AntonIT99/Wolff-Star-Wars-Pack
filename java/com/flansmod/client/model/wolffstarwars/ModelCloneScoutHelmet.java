// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneScoutHelmet

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneScoutHelmet extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelCloneScoutHelmet() //Same as Filename
	{
		headModel = new ModelRendererTurbo[46];
		headModel[0] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Skull
		headModel[1] = new ModelRendererTurbo(this, 92, 0, textureX, textureY); // Dome
		headModel[2] = new ModelRendererTurbo(this, 0, 9, textureX, textureY); // Dome ridge
		headModel[3] = new ModelRendererTurbo(this, 20, 9, textureX, textureY); // Visor frame top
		headModel[4] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Visor frame shadow
		headModel[5] = new ModelRendererTurbo(this, 44, 9, textureX, textureY); // Visor frame side
		headModel[6] = new ModelRendererTurbo(this, 92, 10, textureX, textureY); // Face plate
		headModel[7] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Ear cap rim
		headModel[8] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Ear cap rim
		headModel[9] = new ModelRendererTurbo(this, 52, 9, textureX, textureY); // Ear cap
		headModel[10] = new ModelRendererTurbo(this, 104, 10, textureX, textureY); // Ear cap
		headModel[11] = new ModelRendererTurbo(this, 20, 14, textureX, textureY); // Lower side
		headModel[12] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear vent
		headModel[13] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Breather
		headModel[14] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Breather filter
		headModel[15] = new ModelRendererTurbo(this, 112, 10, textureX, textureY); // Visor frame side
		headModel[16] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Face plate
		headModel[17] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Ear cap rim
		headModel[18] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Ear cap rim
		headModel[19] = new ModelRendererTurbo(this, 120, 10, textureX, textureY); // Ear cap
		headModel[20] = new ModelRendererTurbo(this, 52, 14, textureX, textureY); // Ear cap
		headModel[21] = new ModelRendererTurbo(this, 60, 16, textureX, textureY); // Lower side
		headModel[22] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear vent
		headModel[23] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Breather
		headModel[24] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Breather filter
		headModel[25] = new ModelRendererTurbo(this, 78, 16, textureX, textureY); // Lower rear
		headModel[26] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[27] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[28] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[29] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[30] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[31] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[32] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[33] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[34] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear stripe
		headModel[35] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Visor bed
		headModel[36] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Visor
		headModel[37] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Visor
		headModel[38] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Visor
		headModel[39] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Visor
		headModel[40] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Snout top
		headModel[41] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Snout
		headModel[42] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Snout bar
		headModel[43] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Snout bar
		headModel[44] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Snout bar
		headModel[45] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Snout bar

		headModel[0].addShapeBox(-5F, -9F, -4F, 8, 8, 8, 0F, -0.75F, -0.8F, -0.1F, 1.25F, -0.8F, -0.1F, 1.25F, -0.8F, 0.25F, -0.75F, -0.8F, 0.25F, -0.75F, 1.15F, -0.1F, 1.25F, 1.15F, -0.1F, 1.25F, 1.15F, 0.25F, -0.75F, 1.15F, 0.25F); // Skull
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-5F, -9F, -4F, 8, 2, 8, 0F, -1.7F, 0F, -0.8F, 0.3F, 0F, -0.8F, 0.3F, 0F, -0.9F, -1.7F, 0F, -0.9F, -0.75F, -1.2F, 0F, 1.25F, -1.2F, 0F, 1.25F, -1.2F, 0.25F, -0.75F, -1.2F, 0.25F); // Dome
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-2F, -10F, -4F, 4, 1, 6, 0F, -0.4F, -0.65F, -1.4F, -0.4F, -0.65F, -1.4F, -0.4F, -0.65F, 0.4F, -0.4F, -0.65F, 0.4F, -0.1F, 0.1F, -0.9F, -0.1F, 0.1F, -0.9F, -0.1F, 0.1F, 1F, -0.1F, 0.1F, 1F); // Dome ridge
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-5F, -9F, -6F, 9, 2, 3, 0F, -1.3F, -0.25F, -1.7F, -0.3F, -0.25F, -1.7F, -0.3F, -0.25F, 0.4F, -1.3F, -0.25F, 0.4F, -0.65F, 0F, -0.65F, 0.35F, 0F, -0.65F, 0.35F, 0F, 0.4F, -0.65F, 0F, 0.4F); // Visor frame top
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-5F, -7F, -6F, 1, 1, 1, 0F, -0.65F, 0F, -0.65F, 8.35F, 0F, -0.65F, 8.35F, 0F, 1F, -0.65F, 0F, 1F, -0.65F, -0.7F, -0.65F, 8.35F, -0.7F, -0.65F, 8.35F, -0.7F, 1F, -0.65F, -0.7F, 1F); // Visor frame shadow
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(3F, -7F, -6F, 1, 4, 3, 0F, -0.45F, 0F, -0.65F, 0.6F, 0F, -0.65F, 0.6F, 0F, 1F, -0.45F, 0F, 1F, -0.45F, -0.4F, -1.05F, 0.6F, -0.4F, -1.05F, 0.6F, -0.4F, 0.6F, -0.45F, -0.4F, 0.6F); // Visor frame side
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(1F, -4F, -5F, 4, 4, 2, 0F, 0F, -0.25F, 0F, -0.4F, -0.25F, -0.1F, -0.4F, -0.25F, -0.5F, 0F, -0.25F, -0.5F, -0.3F, 0.35F, -0.25F, -1.5F, -0.1F, -0.7F, -1.5F, -0.1F, -0.5F, -0.3F, 0.35F, -0.5F); // Face plate
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(4F, -7F, -2F, 1, 1, 1, 0F, -0.2F, -0.7F, -0.8F, -0.28F, -0.7F, -0.8F, -0.28F, -0.7F, 2.4F, -0.2F, -0.7F, 2.4F, -0.2F, 3.1F, -0.8F, -0.28F, 3.1F, -0.8F, -0.28F, 3.1F, 2.4F, -0.2F, 3.1F, 2.4F); // Ear cap rim
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(4F, -6F, -2F, 1, 1, 1, 0F, -0.2F, -0.3F, -0.2F, -0.28F, -0.3F, -0.2F, -0.28F, -0.3F, 3F, -0.2F, -0.3F, 3F, -0.2F, 1.5F, -0.2F, -0.28F, 1.5F, -0.2F, -0.28F, 1.5F, 3F, -0.2F, 1.5F, 3F); // Ear cap rim
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(4F, -6F, -1F, 1, 3, 2, 0F, -0.6F, 0F, -0.1F, -0.1F, 0F, -0.1F, -0.1F, 0F, 0.1F, -0.6F, 0F, 0.1F, -0.6F, -0.2F, -0.1F, -0.1F, -0.2F, -0.1F, -0.1F, -0.2F, 0.1F, -0.6F, -0.2F, 0.1F); // Ear cap
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(4F, -6F, -2F, 1, 2, 3, 0F, -0.6F, -0.6F, -0.5F, -0.1F, -0.6F, -0.5F, -0.1F, -0.6F, 0.7F, -0.6F, -0.6F, 0.7F, -0.6F, 0.2F, -0.5F, -0.1F, 0.2F, -0.5F, -0.1F, 0.2F, 0.7F, -0.6F, 0.2F, 0.7F); // Ear cap
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(4F, -3F, -4F, 1, 3, 8, 0F, -0.2F, -0.1F, -1.8F, -0.75F, -0.1F, -1.8F, -0.75F, -0.1F, 0.25F, -0.2F, -0.1F, 0.25F, -0.2F, 0.35F, -0.8F, 0F, 0.35F, -0.8F, 0F, 0.35F, 0.7F, -0.2F, 0.35F, 0.7F); // Lower side
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(1F, -8F, 4F, 1, 1, 1, 0F, -0.7F, -0.7F, -0.1F, 1.1F, -0.7F, -0.1F, 1.1F, -0.7F, -0.68F, -0.7F, -0.7F, -0.68F, -0.9F, 1.1F, -0.1F, 1.35F, 1.1F, -0.1F, 1.35F, 1.1F, -0.68F, -0.9F, 1.1F, -0.68F); // Rear vent
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(1F, -2F, -6F, 1, 1, 1, 0F, -0.15F, -0.75F, -0.25F, 0.05F, -0.75F, -0.25F, 0.05F, -0.75F, 0.4F, -0.15F, -0.75F, 0.4F, -0.15F, 0.95F, -0.25F, 0.05F, 0.95F, -0.25F, 0.05F, 0.95F, 0.4F, -0.15F, 0.95F, 0.4F); // Breather
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(1F, -1F, -6F, 1, 1, 1, 0F, -0.35F, 0F, -0.18F, -0.15F, 0F, -0.18F, -0.15F, 0F, -0.7F, -0.35F, 0F, -0.7F, -0.35F, -0.3F, -0.18F, -0.15F, -0.3F, -0.18F, -0.15F, -0.3F, -0.7F, -0.35F, -0.3F, -0.7F); // Breather filter
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(-5F, -7F, -6F, 1, 4, 3, 0F, -0.4F, 0F, -0.65F, 0.55F, 0F, -0.65F, 0.55F, 0F, 1F, -0.4F, 0F, 1F, -0.4F, -0.4F, -1.05F, 0.55F, -0.4F, -1.05F, 0.55F, -0.4F, 0.6F, -0.4F, -0.4F, 0.6F); // Visor frame side
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(-5F, -4F, -5F, 4, 4, 2, 0F, -0.4F, -0.25F, 0F, 0F, -0.25F, -0.1F, 0F, -0.25F, -0.5F, -0.4F, -0.25F, -0.5F, -1.5F, -0.1F, -0.25F, -0.3F, 0.35F, -0.7F, -0.3F, 0.35F, -0.5F, -1.5F, -0.1F, -0.5F); // Face plate
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(-5F, -7F, -2F, 1, 1, 1, 0F, -0.28F, -0.7F, -0.8F, -0.2F, -0.7F, -0.8F, -0.2F, -0.7F, 2.4F, -0.28F, -0.7F, 2.4F, -0.28F, 3.1F, -0.8F, -0.2F, 3.1F, -0.8F, -0.2F, 3.1F, 2.4F, -0.28F, 3.1F, 2.4F); // Ear cap rim
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(-5F, -6F, -2F, 1, 1, 1, 0F, -0.28F, -0.3F, -0.2F, -0.2F, -0.3F, -0.2F, -0.2F, -0.3F, 3F, -0.28F, -0.3F, 3F, -0.28F, 1.5F, -0.2F, -0.2F, 1.5F, -0.2F, -0.2F, 1.5F, 3F, -0.28F, 1.5F, 3F); // Ear cap rim
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(-5F, -6F, -1F, 1, 3, 2, 0F, -0.1F, 0F, -0.1F, -0.6F, 0F, -0.1F, -0.6F, 0F, 0.1F, -0.1F, 0F, 0.1F, -0.1F, -0.2F, -0.1F, -0.6F, -0.2F, -0.1F, -0.6F, -0.2F, 0.1F, -0.1F, -0.2F, 0.1F); // Ear cap
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(-5F, -6F, -2F, 1, 2, 3, 0F, -0.1F, -0.6F, -0.5F, -0.6F, -0.6F, -0.5F, -0.6F, -0.6F, 0.7F, -0.1F, -0.6F, 0.7F, -0.1F, 0.2F, -0.5F, -0.6F, 0.2F, -0.5F, -0.6F, 0.2F, 0.7F, -0.1F, 0.2F, 0.7F); // Ear cap
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(-5F, -3F, -4F, 1, 3, 8, 0F, -0.75F, -0.1F, -1.8F, -0.2F, -0.1F, -1.8F, -0.2F, -0.1F, 0.25F, -0.75F, -0.1F, 0.25F, 0F, 0.35F, -0.8F, -0.2F, 0.35F, -0.8F, -0.2F, 0.35F, 0.7F, 0F, 0.35F, 0.7F); // Lower side
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(-4F, -8F, 4F, 1, 1, 1, 0F, -0.9F, -0.7F, -0.1F, 1.3F, -0.7F, -0.1F, 1.3F, -0.7F, -0.68F, -0.9F, -0.7F, -0.68F, -0.65F, 1.1F, -0.1F, 1.1F, 1.1F, -0.1F, 1.1F, 1.1F, -0.68F, -0.65F, 1.1F, -0.68F); // Rear vent
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(-3F, -2F, -6F, 1, 1, 1, 0F, -0.95F, -0.75F, -0.25F, 0.85F, -0.75F, -0.25F, 0.85F, -0.75F, 0.4F, -0.95F, -0.75F, 0.4F, -0.95F, 0.95F, -0.25F, 0.85F, 0.95F, -0.25F, 0.85F, 0.95F, 0.4F, -0.95F, 0.95F, 0.4F); // Breather
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(-2F, -1F, -6F, 1, 1, 1, 0F, -0.15F, 0F, -0.18F, -0.35F, 0F, -0.18F, -0.35F, 0F, -0.7F, -0.15F, 0F, -0.7F, -0.15F, -0.3F, -0.18F, -0.35F, -0.3F, -0.18F, -0.35F, -0.3F, -0.7F, -0.15F, -0.3F, -0.7F); // Breather filter
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(-5F, -3F, 4F, 10, 3, 1, 0F, -0.75F, -0.1F, -0.2F, -0.75F, -0.1F, -0.2F, -0.75F, -0.1F, -0.75F, -0.75F, -0.1F, -0.75F, -0.1F, 0.35F, -0.2F, -0.1F, 0.35F, -0.2F, -0.1F, 0.35F, -0.25F, -0.1F, 0.35F, -0.25F); // Lower rear
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(0F, -2F, 4F, 1, 1, 1, 0F, -0.55F, -0.4F, -0.4F, -0.25F, -0.4F, -0.4F, -0.25F, -0.4F, -0.47F, -0.55F, -0.4F, -0.47F, -0.55F, 0.6F, -0.5F, -0.25F, 0.6F, -0.5F, -0.25F, 0.6F, -0.28F, -0.55F, 0.6F, -0.28F); // Rear stripe
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(0F, -2F, 4F, 1, 1, 1, 0F, -0.97F, -0.4F, -0.4F, 0.17F, -0.4F, -0.4F, 0.17F, -0.4F, -0.47F, -0.97F, -0.4F, -0.47F, -0.97F, 0.6F, -0.5F, 0.17F, 0.6F, -0.5F, 0.17F, 0.6F, -0.28F, -0.97F, 0.6F, -0.28F); // Rear stripe
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(1F, -2F, 4F, 1, 1, 1, 0F, -0.39F, -0.4F, -0.4F, -0.41F, -0.4F, -0.4F, -0.41F, -0.4F, -0.47F, -0.39F, -0.4F, -0.47F, -0.39F, 0.6F, -0.5F, -0.41F, 0.6F, -0.5F, -0.41F, 0.6F, -0.28F, -0.39F, 0.6F, -0.28F); // Rear stripe
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(1F, -2F, 4F, 1, 1, 1, 0F, -0.81F, -0.4F, -0.4F, 0.01F, -0.4F, -0.4F, 0.01F, -0.4F, -0.47F, -0.81F, -0.4F, -0.47F, -0.81F, 0.6F, -0.5F, 0.01F, 0.6F, -0.5F, 0.01F, 0.6F, -0.28F, -0.81F, 0.6F, -0.28F); // Rear stripe
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(2F, -2F, 4F, 1, 1, 1, 0F, -0.23F, -0.4F, -0.4F, -0.57F, -0.4F, -0.4F, -0.57F, -0.4F, -0.47F, -0.23F, -0.4F, -0.47F, -0.23F, 0.6F, -0.5F, -0.57F, 0.6F, -0.5F, -0.57F, 0.6F, -0.28F, -0.23F, 0.6F, -0.28F); // Rear stripe
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(2F, -2F, 4F, 1, 1, 1, 0F, -0.65F, -0.4F, -0.4F, -0.15F, -0.4F, -0.4F, -0.15F, -0.4F, -0.47F, -0.65F, -0.4F, -0.47F, -0.65F, 0.6F, -0.5F, -0.15F, 0.6F, -0.5F, -0.15F, 0.6F, -0.28F, -0.65F, 0.6F, -0.28F); // Rear stripe
		headModel[31].setRotationPoint(0F, 0F, 0F);

		headModel[32].addShapeBox(3F, -2F, 4F, 1, 1, 1, 0F, -0.07F, -0.4F, -0.4F, -0.73F, -0.4F, -0.4F, -0.73F, -0.4F, -0.47F, -0.07F, -0.4F, -0.47F, -0.07F, 0.6F, -0.5F, -0.73F, 0.6F, -0.5F, -0.73F, 0.6F, -0.28F, -0.07F, 0.6F, -0.28F); // Rear stripe
		headModel[32].setRotationPoint(0F, 0F, 0F);

		headModel[33].addShapeBox(3F, -2F, 4F, 1, 1, 1, 0F, -0.49F, -0.4F, -0.4F, -0.31F, -0.4F, -0.4F, -0.31F, -0.4F, -0.47F, -0.49F, -0.4F, -0.47F, -0.49F, 0.6F, -0.5F, -0.31F, 0.6F, -0.5F, -0.31F, 0.6F, -0.28F, -0.49F, 0.6F, -0.28F); // Rear stripe
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(3F, -2F, 4F, 1, 1, 1, 0F, -0.91F, -0.4F, -0.4F, 0.11F, -0.4F, -0.4F, 0.11F, -0.4F, -0.47F, -0.91F, -0.4F, -0.47F, -0.91F, 0.6F, -0.5F, 0.11F, 0.6F, -0.5F, 0.11F, 0.6F, -0.28F, -0.91F, 0.6F, -0.28F); // Rear stripe
		headModel[34].setRotationPoint(0F, 0F, 0F);

		headModel[35].addShapeBox(-4F, -7F, -5F, 1, 1, 1, 0F, -0.5F, -0.2F, -0.65F, 6.5F, -0.2F, -0.65F, 6.5F, -0.2F, 0.2F, -0.5F, -0.2F, 0.2F, -0.5F, 2.3F, -0.65F, 6.5F, 2.3F, -0.65F, 6.5F, 2.3F, 0.2F, -0.5F, 2.3F, 0.2F); // Visor bed
		headModel[35].setRotationPoint(0F, 0F, 0F);

		headModel[36].addShapeBox(0F, -7F, -5F, 1, 1, 1, 0F, 0F, -0.3F, -0.4F, 2.45F, -0.3F, -0.4F, 2.45F, -0.3F, -0.2F, 0F, -0.3F, -0.2F, 0F, 0.8F, -0.4F, 2.45F, 0.8F, -0.4F, 2.45F, 0.8F, -0.2F, 0F, 0.8F, -0.2F); // Visor
		headModel[36].setRotationPoint(0F, 0F, 0F);

		headModel[37].addShapeBox(0F, -6F, -5F, 1, 1, 1, 0F, -0.75F, -0.8F, -0.4F, 2.45F, -0.8F, -0.4F, 2.45F, -0.8F, -0.2F, -0.75F, -0.8F, -0.2F, -1.1F, 0.9F, -0.4F, 1.9F, 0.9F, -0.4F, 1.9F, 0.9F, -0.2F, -1.1F, 0.9F, -0.2F); // Visor
		headModel[37].setRotationPoint(0F, 0F, 0F);

		headModel[38].addShapeBox(-4F, -7F, -5F, 1, 1, 1, 0F, -0.55F, -0.3F, -0.4F, 3F, -0.3F, -0.4F, 3F, -0.3F, -0.2F, -0.55F, -0.3F, -0.2F, -0.55F, 0.8F, -0.4F, 3F, 0.8F, -0.4F, 3F, 0.8F, -0.2F, -0.55F, 0.8F, -0.2F); // Visor
		headModel[38].setRotationPoint(0F, 0F, 0F);

		headModel[39].addShapeBox(-4F, -6F, -5F, 1, 1, 1, 0F, -0.55F, -0.8F, -0.4F, 2.25F, -0.8F, -0.4F, 2.25F, -0.8F, -0.2F, -0.55F, -0.8F, -0.2F, -1.1F, 0.9F, -0.4F, 1.9F, 0.9F, -0.4F, 1.9F, 0.9F, -0.2F, -1.1F, 0.9F, -0.2F); // Visor
		headModel[39].setRotationPoint(0F, 0F, 0F);

		headModel[40].addShapeBox(-1F, -6F, -6F, 1, 1, 1, 0F, -0.45F, -0.4F, -1.1F, 0.55F, -0.4F, -1.1F, 0.55F, -0.4F, 0.7F, -0.45F, -0.4F, 0.7F, -0.05F, 2F, -0.5F, 0.95F, 2F, -0.5F, 0.95F, 2F, 0.7F, -0.05F, 2F, 0.7F); // Snout top
		headModel[40].setRotationPoint(0F, 0F, 0F);

		headModel[41].addShapeBox(-2F, -3F, -6F, 1, 1, 1, 0F, -1.05F, 0F, -0.5F, 1.95F, 0F, -0.5F, 1.95F, 0F, 0.7F, -1.05F, 0F, 0.7F, -0.75F, 2.4F, -0.7F, 2.25F, 2.4F, -0.7F, 2.25F, 2.4F, 1F, -0.75F, 2.4F, 1F); // Snout
		headModel[41].setRotationPoint(0F, 0F, 0F);

		headModel[42].addShapeBox(-1F, -3F, -6F, 1, 1, 1, 0F, -0.45F, -0.4F, -0.4F, 0.55F, -0.4F, -0.4F, 0.55F, -0.4F, -0.3F, -0.45F, -0.4F, -0.3F, -0.45F, -0.38F, -0.4F, 0.55F, -0.38F, -0.4F, 0.55F, -0.38F, -0.3F, -0.45F, -0.38F, -0.3F); // Snout bar
		headModel[42].setRotationPoint(0F, 0F, 0F);

		headModel[43].addShapeBox(-1F, -3F, -6F, 1, 1, 1, 0F, -0.45F, -0.95F, -0.4F, 0.55F, -0.95F, -0.4F, 0.55F, -0.95F, -0.3F, -0.45F, -0.95F, -0.3F, -0.45F, 0.17F, -0.4F, 0.55F, 0.17F, -0.4F, 0.55F, 0.17F, -0.3F, -0.45F, 0.17F, -0.3F); // Snout bar
		headModel[43].setRotationPoint(0F, 0F, 0F);

		headModel[44].addShapeBox(-1F, -2F, -6F, 1, 1, 1, 0F, -0.45F, -0.5F, -0.4F, 0.55F, -0.5F, -0.4F, 0.55F, -0.5F, -0.3F, -0.45F, -0.5F, -0.3F, -0.45F, -0.28F, -0.4F, 0.55F, -0.28F, -0.4F, 0.55F, -0.28F, -0.3F, -0.45F, -0.28F, -0.3F); // Snout bar
		headModel[44].setRotationPoint(0F, 0F, 0F);

		headModel[45].addShapeBox(-1F, -1F, -6F, 1, 1, 1, 0F, -0.45F, -0.05F, -0.4F, 0.55F, -0.05F, -0.4F, 0.55F, -0.05F, -0.3F, -0.45F, -0.05F, -0.3F, -0.45F, -0.73F, -0.4F, 0.55F, -0.73F, -0.4F, 0.55F, -0.73F, -0.3F, -0.45F, -0.73F, -0.3F); // Snout bar
		headModel[45].setRotationPoint(0F, 0F, 0F);
	}
}
