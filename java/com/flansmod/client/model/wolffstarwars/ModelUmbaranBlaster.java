// This file is for Flan's Flying Mod Version 4.0.x+

// Model: UmbaranBlaster

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;
import com.flansmod.client.model.EnumAnimationType;

public class ModelUmbaranBlaster extends ModelGun //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelUmbaranBlaster() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[92];
		gunModel[0] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 120, 4, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 94, 18, textureX, textureY); // Barrel
		gunModel[9] = new ModelRendererTurbo(this, 94, 18, textureX, textureY); // Barrel
		gunModel[10] = new ModelRendererTurbo(this, 94, 18, textureX, textureY); // Barrel
		gunModel[11] = new ModelRendererTurbo(this, 120, 6, textureX, textureY); // Bore
		gunModel[12] = new ModelRendererTurbo(this, 120, 6, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 120, 6, textureX, textureY); // Bore
		gunModel[14] = new ModelRendererTurbo(this, 50, 18, textureX, textureY); // Shroud
		gunModel[15] = new ModelRendererTurbo(this, 42, 24, textureX, textureY); // Shroud
		gunModel[16] = new ModelRendererTurbo(this, 42, 35, textureX, textureY); // Shroud
		gunModel[17] = new ModelRendererTurbo(this, 0, 55, textureX, textureY); // Shroud light
		gunModel[18] = new ModelRendererTurbo(this, 118, 9, textureX, textureY); // Shroud light
		gunModel[19] = new ModelRendererTurbo(this, 50, 12, textureX, textureY); // Shroud light
		gunModel[20] = new ModelRendererTurbo(this, 34, 51, textureX, textureY); // Lower prong
		gunModel[21] = new ModelRendererTurbo(this, 50, 12, textureX, textureY); // Lower prong light
		gunModel[22] = new ModelRendererTurbo(this, 62, 62, textureX, textureY); // Lower prong light
		gunModel[23] = new ModelRendererTurbo(this, 48, 82, textureX, textureY); // Lower prong light
		gunModel[24] = new ModelRendererTurbo(this, 62, 101, textureX, textureY); // Body
		gunModel[25] = new ModelRendererTurbo(this, 24, 81, textureX, textureY); // Body
		gunModel[26] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Body
		gunModel[27] = new ModelRendererTurbo(this, 48, 86, textureX, textureY); // Body
		gunModel[28] = new ModelRendererTurbo(this, 30, 69, textureX, textureY); // Body
		gunModel[29] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Body
		gunModel[30] = new ModelRendererTurbo(this, 108, 42, textureX, textureY); // Body
		gunModel[31] = new ModelRendererTurbo(this, 86, 81, textureX, textureY); // Body
		gunModel[32] = new ModelRendererTurbo(this, 60, 9, textureX, textureY); // Body
		gunModel[33] = new ModelRendererTurbo(this, 22, 90, textureX, textureY); // Body
		gunModel[34] = new ModelRendererTurbo(this, 0, 71, textureX, textureY); // Body
		gunModel[35] = new ModelRendererTurbo(this, 0, 12, textureX, textureY); // Body
		gunModel[36] = new ModelRendererTurbo(this, 110, 69, textureX, textureY); // Body
		gunModel[37] = new ModelRendererTurbo(this, 86, 69, textureX, textureY); // Body
		gunModel[38] = new ModelRendererTurbo(this, 84, 30, textureX, textureY); // Body
		gunModel[39] = new ModelRendererTurbo(this, 32, 59, textureX, textureY); // Side disc
		gunModel[40] = new ModelRendererTurbo(this, 0, 36, textureX, textureY); // Side disc
		gunModel[41] = new ModelRendererTurbo(this, 36, 41, textureX, textureY); // Side disc
		gunModel[42] = new ModelRendererTurbo(this, 72, 42, textureX, textureY); // Side disc
		gunModel[43] = new ModelRendererTurbo(this, 0, 61, textureX, textureY); // Side disc
		gunModel[44] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[45] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[46] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[47] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[48] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[49] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[50] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[51] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[52] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[53] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[54] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[55] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[56] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[57] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[58] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[59] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Ring light
		gunModel[60] = new ModelRendererTurbo(this, 108, 99, textureX, textureY); // Front line
		gunModel[61] = new ModelRendererTurbo(this, 100, 52, textureX, textureY); // Front line
		gunModel[62] = new ModelRendererTurbo(this, 0, 82, textureX, textureY); // Front line
		gunModel[63] = new ModelRendererTurbo(this, 108, 90, textureX, textureY); // Front line
		gunModel[64] = new ModelRendererTurbo(this, 110, 80, textureX, textureY); // Rear line
		gunModel[65] = new ModelRendererTurbo(this, 20, 101, textureX, textureY); // Rear line
		gunModel[66] = new ModelRendererTurbo(this, 120, 0, textureX, textureY); // Rear line
		gunModel[67] = new ModelRendererTurbo(this, 120, 0, textureX, textureY); // Rear line
		gunModel[68] = new ModelRendererTurbo(this, 114, 107, textureX, textureY); // Rear line
		gunModel[69] = new ModelRendererTurbo(this, 98, 107, textureX, textureY); // Rear line
		gunModel[70] = new ModelRendererTurbo(this, 56, 109, textureX, textureY); // Top vent
		gunModel[71] = new ModelRendererTurbo(this, 56, 109, textureX, textureY); // Top vent
		gunModel[72] = new ModelRendererTurbo(this, 56, 109, textureX, textureY); // Top vent
		gunModel[73] = new ModelRendererTurbo(this, 0, 23, textureX, textureY); // Neck
		gunModel[74] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Neck
		gunModel[75] = new ModelRendererTurbo(this, 88, 62, textureX, textureY); // Neck vent
		gunModel[76] = new ModelRendererTurbo(this, 88, 62, textureX, textureY); // Neck vent
		gunModel[77] = new ModelRendererTurbo(this, 88, 62, textureX, textureY); // Neck vent
		gunModel[78] = new ModelRendererTurbo(this, 122, 30, textureX, textureY); // Trigger
		gunModel[79] = new ModelRendererTurbo(this, 122, 30, textureX, textureY); // Trigger
		gunModel[80] = new ModelRendererTurbo(this, 84, 24, textureX, textureY); // Stock
		gunModel[81] = new ModelRendererTurbo(this, 0, 100, textureX, textureY); // Stock
		gunModel[82] = new ModelRendererTurbo(this, 0, 91, textureX, textureY); // Stock
		gunModel[83] = new ModelRendererTurbo(this, 42, 98, textureX, textureY); // Stock
		gunModel[84] = new ModelRendererTurbo(this, 68, 90, textureX, textureY); // Stock
		gunModel[85] = new ModelRendererTurbo(this, 88, 90, textureX, textureY); // Stock
		gunModel[86] = new ModelRendererTurbo(this, 72, 109, textureX, textureY); // Stock
		gunModel[87] = new ModelRendererTurbo(this, 62, 67, textureX, textureY); // Grip
		gunModel[88] = new ModelRendererTurbo(this, 38, 107, textureX, textureY); // Hand guard
		gunModel[89] = new ModelRendererTurbo(this, 100, 61, textureX, textureY); // Hand guard
		gunModel[90] = new ModelRendererTurbo(this, 80, 101, textureX, textureY); // Hand guard
		gunModel[91] = new ModelRendererTurbo(this, 68, 52, textureX, textureY); // Hand guard

		gunModel[0].addShapeBox(15.033F, -2.295F, 0.071F, 3, 1, 1, 0F, 0F, -0.101F, 0F, -2.266F, -0.101F, 0F, -2.266F, 0F, -0.899F, 0F, 0F, -0.899F, 0F, -0.788F, -0.046F, -2.266F, -0.788F, -0.046F, -2.266F, -0.954F, -0.788F, 0F, -0.954F, -0.788F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(15.033F, -2.484F, 0.172F, 3, 1, 1, 0F, 0F, -0.189F, 0F, -2.266F, -0.189F, 0F, -2.266F, -0.046F, -1F, 0F, -0.046F, -1F, 0F, -0.765F, -0.111F, -2.266F, -0.765F, -0.111F, -2.266F, -1F, -0.889F, 0F, -1F, -0.889F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(15.033F, -2.65F, 0.071F, 3, 1, 1, 0F, 0F, -0.212F, -0.101F, -2.266F, -0.212F, -0.101F, -2.266F, -0.111F, -1F, 0F, -0.111F, -1F, 0F, -0.834F, -0.212F, -2.266F, -0.834F, -0.212F, -2.266F, -1F, -0.954F, 0F, -1F, -0.954F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(15.033F, -2.65F, -0.117F, 3, 1, 1, 0F, 0F, -0.111F, -0.188F, -2.266F, -0.111F, -0.188F, -2.266F, -0.111F, -0.954F, 0F, -0.111F, -0.954F, 0F, -1F, -0.234F, -2.266F, -1F, -0.234F, -2.266F, -1F, -1F, 0F, -1F, -1F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(15.033F, -2.65F, -0.283F, 3, 1, 1, 0F, 0F, -0.111F, -0.212F, -2.266F, -0.111F, -0.212F, -2.266F, -0.212F, -0.889F, 0F, -0.212F, -0.889F, 0F, -1F, -0.166F, -2.266F, -1F, -0.166F, -2.266F, -0.834F, -1F, 0F, -0.834F, -1F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(15.033F, -2.484F, -0.283F, 3, 1, 1, 0F, 0F, -0.046F, -0.111F, -2.266F, -0.046F, -0.111F, -2.266F, -0.189F, -0.889F, 0F, -0.189F, -0.889F, 0F, -1F, 0F, -2.266F, -1F, 0F, -2.266F, -0.765F, -1F, 0F, -0.765F, -1F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(15.033F, -2.295F, -0.283F, 3, 1, 1, 0F, 0F, 0F, -0.111F, -2.266F, 0F, -0.111F, -2.266F, -0.101F, -0.788F, 0F, -0.101F, -0.788F, 0F, -0.954F, 0F, -2.266F, -0.954F, 0F, -2.266F, -0.788F, -0.834F, 0F, -0.788F, -0.834F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(15.033F, -2.194F, -0.117F, 3, 1, 1, 0F, 0F, 0F, -0.046F, -2.266F, 0F, -0.046F, -2.266F, 0F, -0.812F, 0F, 0F, -0.812F, 0F, -0.889F, 0F, -2.266F, -0.889F, 0F, -2.266F, -0.889F, -0.766F, 0F, -0.889F, -0.766F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(11.733F, -2.65F, -0.283F, 14, 1, 3, 0F, 0F, 0F, -0.166F, -10.7F, 0F, -0.166F, -10.7F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -0.834F, 0F, -10.7F, -0.834F, 0F, -10.7F, -0.834F, -2.434F, 0F, -0.834F, -2.434F); // Barrel
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(11.733F, -2.484F, -0.283F, 14, 1, 3, 0F, 0F, 0F, 0F, -10.7F, 0F, 0F, -10.7F, 0F, -2.434F, 0F, 0F, -2.434F, 0F, -0.765F, 0F, -10.7F, -0.765F, 0F, -10.7F, -0.765F, -2.434F, 0F, -0.765F, -2.434F); // Barrel
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(11.733F, -2.249F, -0.283F, 14, 1, 3, 0F, 0F, 0F, 0F, -10.7F, 0F, 0F, -10.7F, 0F, -2.434F, 0F, 0F, -2.434F, 0F, -0.834F, -0.166F, -10.7F, -0.834F, -0.166F, -10.7F, -0.834F, -2.6F, 0F, -0.834F, -2.6F); // Barrel
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(15F, -2.558F, -0.191F, 1, 1, 2, 0F, 0F, 0F, -0.112F, -0.947F, 0F, -0.112F, -0.947F, 0F, -1.73F, 0F, 0F, -1.73F, 0F, -0.888F, 0F, -0.947F, -0.888F, 0F, -0.947F, -0.888F, -1.618F, 0F, -0.888F, -1.618F); // Bore
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(15F, -2.446F, -0.191F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.947F, 0F, 0F, -0.947F, 0F, -1.618F, 0F, 0F, -1.618F, 0F, -0.842F, 0F, -0.947F, -0.842F, 0F, -0.947F, -0.842F, -1.618F, 0F, -0.842F, -1.618F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(15F, -2.288F, -0.191F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.947F, 0F, 0F, -0.947F, 0F, -1.618F, 0F, 0F, -1.618F, 0F, -0.888F, -0.112F, -0.947F, -0.888F, -0.112F, -0.947F, -0.888F, -1.73F, 0F, -0.888F, -1.73F); // Bore
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(11.333F, -3.067F, -0.42F, 18, 2, 4, 0F, -0.167F, 0F, -0.103F, -13.566F, 0F, -0.103F, -13.566F, 0F, -3.263F, -0.167F, 0F, -3.263F, 0F, -1.8F, 0F, -13.819F, -1.8F, 0F, -13.819F, -1.8F, -3.16F, 0F, -1.8F, -3.16F); // Shroud
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(10.7F, -2.867F, -0.42F, 17, 7, 4, 0F, -0.633F, 0F, 0F, -12.186F, 0F, 0F, -12.186F, 0F, -3.16F, -0.633F, 0F, -3.16F, 0F, -5.966F, 0F, -13.49F, -5.966F, 0F, -13.49F, -5.966F, -3.16F, 0F, -5.966F, -3.16F); // Shroud
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(10.633F, -1.833F, -0.42F, 15, 2, 4, 0F, -0.067F, 0F, 0F, -11.423F, 0F, 0F, -11.423F, 0F, -3.16F, -0.067F, 0F, -3.16F, 0F, -1.834F, -0.103F, -11.633F, -1.834F, -0.103F, -11.633F, -1.834F, -3.263F, 0F, -1.834F, -3.263F); // Shroud
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(11.667F, -2.667F, -0.437F, 12, 2, 4, 0F, -0.166F, 0F, 0F, -9.067F, 0F, 0F, -9.067F, 0F, -3.126F, -0.166F, 0F, -3.126F, 0F, -1.8F, 0F, -9.334F, -1.8F, 0F, -9.334F, -1.8F, -3.126F, 0F, -1.8F, -3.126F); // Shroud light
		gunModel[17].setRotationPoint(0F, 0F, 0F);
		gunModel[17].glow = true;

		gunModel[18].addShapeBox(13.29F, -2.467F, -0.437F, 1, 5, 4, 0F, -0.897F, 0F, 0F, 0.09F, 0F, 0F, 0.09F, 0F, -3.126F, -0.897F, 0F, -3.126F, 0F, -4.366F, 0F, -0.807F, -4.366F, 0F, -0.807F, -4.366F, -3.126F, 0F, -4.366F, -3.126F); // Shroud light
		gunModel[18].setRotationPoint(0F, 0F, 0F);
		gunModel[18].glow = true;

		gunModel[19].addShapeBox(13.047F, -1.833F, -0.437F, 1, 2, 4, 0F, -0.243F, 0F, 0F, -0.564F, 0F, 0F, -0.564F, 0F, -3.126F, -0.243F, 0F, -3.126F, 0F, -1.817F, -0.107F, -0.82F, -1.817F, -0.107F, -0.82F, -1.817F, -3.233F, 0F, -1.817F, -3.233F); // Shroud light
		gunModel[19].setRotationPoint(0F, 0F, 0F);
		gunModel[19].glow = true;

		gunModel[20].addShapeBox(9.167F, -0.533F, -0.383F, 13, 4, 4, 0F, -0.333F, 0F, 0F, -9.434F, 0F, 0F, -9.434F, 0F, -3.234F, -0.333F, 0F, -3.234F, 0F, -3.134F, -0.104F, -10.267F, -3.467F, -0.064F, -10.267F, -3.467F, -3.298F, 0F, -3.134F, -3.338F); // Lower prong
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(11.667F, -0.5F, -0.394F, 1, 2, 4, 0F, -0.266F, 0F, 0F, -0.55F, 0F, 0F, -0.55F, 0F, -3.212F, -0.266F, 0F, -3.212F, 0F, -1.787F, -0.025F, -0.817F, -1.787F, -0.025F, -0.817F, -1.787F, -3.237F, 0F, -1.787F, -3.237F); // Lower prong light
		gunModel[21].setRotationPoint(0F, 0F, 0F);
		gunModel[21].glow = true;

		gunModel[22].addShapeBox(9.767F, -0.38F, -0.38F, 9, 1, 4, 0F, -0.066F, 0F, 0F, -6.8F, 0F, 0F, -6.8F, 0F, -3.24F, -0.066F, 0F, -3.24F, 0F, -0.907F, -0.011F, -6.917F, -0.907F, -0.011F, -6.917F, -0.907F, -3.251F, 0F, -0.907F, -3.251F); // Lower prong light
		gunModel[22].setRotationPoint(0F, 0F, 0F);
		gunModel[22].glow = true;

		gunModel[23].addShapeBox(9.633F, -0.22F, -0.361F, 8, 1, 3, 0F, -0.067F, 0F, 0F, -6.033F, 0F, 0F, -6.033F, 0F, -2.278F, -0.067F, 0F, -2.278F, 0F, -0.92F, -0.01F, -6.1F, -0.92F, -0.01F, -6.1F, -0.92F, -2.288F, 0F, -0.92F, -2.288F); // Lower prong light
		gunModel[23].setRotationPoint(0F, 0F, 0F);
		gunModel[23].glow = true;

		gunModel[24].addShapeBox(11.317F, -3.228F, -0.621F, 4, 3, 5, 0F, -0.416F, 0F, -0.124F, -2.784F, -0.061F, -0.134F, -2.784F, -0.061F, -3.892F, -0.416F, 0F, -3.882F, 0F, -2.472F, 0F, -3.2F, -2.472F, -0.128F, -3.2F, -2.472F, -3.886F, 0F, -2.472F, -3.758F); // Body
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(10.05F, -3.277F, -0.7F, 6, 3, 6, 0F, -0.417F, 0F, -0.2F, -4.317F, -0.049F, -0.203F, -4.317F, -0.049F, -4.803F, -0.417F, 0F, -4.8F, 0F, -2.423F, 0F, -4.733F, -2.423F, -0.079F, -4.733F, -2.423F, -4.679F, 0F, -2.423F, -4.6F); // Body
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(4.2F, -3.277F, -0.7F, 24, 3, 6, 0F, -0.467F, -0.11F, -0.2F, -17.733F, 0F, -0.2F, -17.733F, 0F, -4.8F, -0.467F, -0.11F, -4.8F, 0F, -2.423F, 0F, -18.15F, -2.423F, 0F, -18.15F, -2.423F, -4.6F, 0F, -2.423F, -4.6F); // Body
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(10.395F, -2.7F, -0.655F, 4, 6, 6, 0F, -0.922F, 0F, -0.034F, -2.278F, 0F, -0.162F, -2.278F, 0F, -4.852F, -0.922F, 0F, -4.724F, 0F, -4.967F, 0F, -3.2F, -4.967F, -0.155F, -3.2F, -4.967F, -4.845F, 0F, -4.967F, -4.69F); // Body
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(9.129F, -2.7F, -0.75F, 6, 6, 6, 0F, -0.921F, 0F, -0.05F, -3.812F, 0F, -0.129F, -3.812F, 0F, -4.629F, -0.921F, 0F, -4.55F, 0F, -4.967F, 0F, -4.734F, -4.967F, -0.095F, -4.734F, -4.967F, -4.595F, 0F, -4.967F, -4.5F); // Body
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(3.567F, -2.7F, -0.75F, 24, 6, 6, 0F, -0.633F, 0F, -0.05F, -17.517F, 0F, -0.05F, -17.517F, 0F, -4.55F, -0.633F, 0F, -4.55F, 0F, -4.967F, 0F, -18.438F, -4.967F, 0F, -18.438F, -4.967F, -4.5F, 0F, -4.967F, -4.5F); // Body
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(10.039F, -1.667F, -0.655F, 4, 3, 6, 0F, -0.356F, 0F, 0F, -2.844F, 0F, -0.155F, -2.844F, 0F, -4.845F, -0.356F, 0F, -4.69F, 0F, -2.6F, 0F, -3.2F, -2.6F, -0.155F, -3.2F, -2.6F, -4.845F, 0F, -2.6F, -4.69F); // Body
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(8.772F, -1.667F, -0.75F, 6, 3, 6, 0F, -0.357F, 0F, 0F, -4.377F, 0F, -0.095F, -4.377F, 0F, -4.595F, -0.357F, 0F, -4.5F, 0F, -2.6F, 0F, -4.733F, -2.6F, -0.095F, -4.733F, -2.6F, -4.595F, 0F, -2.6F, -4.5F); // Body
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(3.567F, -1.667F, -0.75F, 23, 3, 6, 0F, 0F, 0F, 0F, -17.438F, 0F, 0F, -17.438F, 0F, -4.5F, 0F, 0F, -4.5F, -0.566F, -2.6F, 0F, -17.795F, -2.6F, 0F, -17.795F, -2.6F, -4.5F, -0.566F, -2.6F, -4.5F); // Body
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(9.355F, -1.267F, -0.655F, 4, 5, 6, 0F, -0.684F, 0F, 0F, -2.516F, 0F, -0.155F, -2.516F, 0F, -4.845F, -0.684F, 0F, -4.69F, 0F, -4.233F, -0.034F, -3.2F, -4.233F, -0.162F, -3.2F, -4.233F, -4.852F, 0F, -4.233F, -4.724F); // Body
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(8.088F, -1.267F, -0.75F, 6, 5, 6, 0F, -0.684F, 0F, 0F, -4.049F, 0F, -0.095F, -4.049F, 0F, -4.595F, -0.684F, 0F, -4.5F, 0F, -4.233F, -0.05F, -4.733F, -4.233F, -0.129F, -4.733F, -4.233F, -4.629F, 0F, -4.233F, -4.55F); // Body
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(4.133F, -1.267F, -0.75F, 19, 5, 6, 0F, 0F, 0F, 0F, -14.361F, 0F, 0F, -14.361F, 0F, -4.5F, 0F, 0F, -4.5F, -0.8F, -4.233F, -0.05F, -15.045F, -4.233F, -0.05F, -15.045F, -4.233F, -4.55F, -0.8F, -4.233F, -4.55F); // Body
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(8.433F, -0.5F, -0.621F, 4, 6, 5, 0F, -0.922F, 0F, 0F, -2.278F, 0F, -0.128F, -2.278F, 0F, -3.886F, -0.922F, 0F, -3.758F, 0F, -4.967F, -0.175F, -3.2F, -4.967F, -0.208F, -3.2F, -4.967F, -3.966F, 0F, -4.967F, -3.933F); // Body
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(7.166F, -0.5F, -0.7F, 6, 6, 6, 0F, -0.922F, 0F, 0F, -3.811F, 0F, -0.079F, -3.811F, 0F, -4.679F, -0.922F, 0F, -4.6F, 0F, -4.967F, -0.233F, -4.733F, -4.967F, -0.254F, -4.733F, -4.967F, -4.854F, 0F, -4.967F, -4.833F); // Body
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(4.933F, -0.5F, -0.7F, 13, 6, 6, 0F, 0F, 0F, 0F, -9.845F, 0F, 0F, -9.845F, 0F, -4.6F, 0F, 0F, -4.6F, -0.934F, -4.967F, -0.233F, -10.767F, -4.967F, -0.233F, -10.767F, -4.967F, -4.833F, -0.934F, -4.967F, -4.833F); // Body
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(5.748F, -2.722F, -0.833F, 8, 3, 7, 0F, -0.582F, 0F, 0F, -6.745F, 0F, 0F, -6.745F, 0F, -5.334F, -0.582F, 0F, -5.334F, 0F, -2.664F, 0F, -6.162F, -2.664F, 0F, -6.162F, -2.664F, -5.334F, 0F, -2.664F, -5.334F); // Side disc
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(5.411F, -2.386F, -0.833F, 11, 3, 7, 0F, -0.337F, 0F, 0F, -8.825F, 0F, 0F, -8.825F, 0F, -5.334F, -0.337F, 0F, -5.334F, 0F, -2.417F, 0F, -8.489F, -2.417F, 0F, -8.489F, -2.417F, -5.334F, 0F, -2.417F, -5.334F); // Side disc
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(5.411F, -1.803F, -0.833F, 11, 3, 7, 0F, 0F, 0F, 0F, -8.489F, 0F, 0F, -8.489F, 0F, -5.334F, 0F, 0F, -5.334F, 0F, -2.327F, 0F, -8.489F, -2.327F, 0F, -8.489F, -2.327F, -5.334F, 0F, -2.327F, -5.334F); // Side disc
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(5.411F, -1.13F, -0.833F, 11, 3, 7, 0F, 0F, 0F, 0F, -8.489F, 0F, 0F, -8.489F, 0F, -5.334F, 0F, 0F, -5.334F, -0.337F, -2.418F, 0F, -8.825F, -2.418F, 0F, -8.825F, -2.418F, -5.334F, -0.337F, -2.418F, -5.334F); // Side disc
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(5.748F, -0.548F, -0.833F, 8, 3, 7, 0F, 0F, 0F, 0F, -6.162F, 0F, 0F, -6.162F, 0F, -5.334F, 0F, 0F, -5.334F, -0.582F, -2.663F, 0F, -6.745F, -2.663F, 0F, -6.745F, -2.663F, -5.334F, -0.582F, -2.663F, -5.334F); // Side disc
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(7.207F, -1.34F, -0.853F, 2, 2, 7, 0F, -0.097F, 0F, 0F, -1.641F, -0.052F, 0F, -1.641F, -0.052F, -5.294F, -0.097F, 0F, -5.294F, 0F, -1.766F, 0F, -1.778F, -1.617F, 0F, -1.778F, -1.617F, -5.294F, 0F, -1.766F, -5.294F); // Ring light
		gunModel[44].setRotationPoint(0F, 0F, 0F);
		gunModel[44].glow = true;

		gunModel[45].addShapeBox(7.028F, -1.106F, -0.853F, 2, 2, 7, 0F, -0.179F, 0F, 0F, -1.599F, -0.149F, 0F, -1.599F, -0.149F, -5.294F, -0.179F, 0F, -5.294F, 0F, -1.82F, 0F, -1.852F, -1.598F, 0F, -1.852F, -1.598F, -5.294F, 0F, -1.82F, -5.294F); // Ring light
		gunModel[45].setRotationPoint(0F, 0F, 0F);
		gunModel[45].glow = true;

		gunModel[46].addShapeBox(6.793F, -0.926F, -0.853F, 2, 2, 7, 0F, -0.235F, 0F, 0F, -1.617F, -0.222F, 0F, -1.617F, -0.222F, -5.294F, -0.235F, 0F, -5.294F, 0F, -1.903F, 0F, -1.948F, -1.642F, 0F, -1.948F, -1.642F, -5.294F, 0F, -1.903F, -5.294F); // Ring light
		gunModel[46].setRotationPoint(0F, 0F, 0F);
		gunModel[46].glow = true;

		gunModel[47].addShapeBox(6.488F, -0.829F, -0.853F, 2, 2, 7, 0F, -0.305F, 0F, 0F, -1.643F, -0.261F, 0F, -1.643F, -0.261F, -5.294F, -0.305F, 0F, -5.294F, -0.052F, -2F, 0F, -2F, -1.739F, 0F, -2F, -1.739F, -5.294F, -0.052F, -2F, -5.294F); // Ring light
		gunModel[47].setRotationPoint(0F, 0F, 0F);
		gunModel[47].glow = true;

		gunModel[48].addShapeBox(6.157F, -0.926F, -0.853F, 2, 2, 7, 0F, -0.383F, -0.097F, 0F, -1.669F, -0.358F, 0F, -1.669F, -0.358F, -5.294F, -0.383F, -0.097F, -5.294F, -0.149F, -2F, 0F, -2F, -1.778F, 0F, -2F, -1.778F, -5.294F, -0.149F, -2F, -5.294F); // Ring light
		gunModel[48].setRotationPoint(0F, 0F, 0F);
		gunModel[48].glow = true;

		gunModel[49].addShapeBox(5.904F, -1.106F, -0.853F, 2, 2, 7, 0F, -0.402F, -0.18F, 0F, -1.747F, -0.402F, 0F, -1.747F, -0.402F, -5.294F, -0.402F, -0.18F, -5.294F, -0.222F, -2F, 0F, -2F, -1.851F, 0F, -2F, -1.851F, -5.294F, -0.222F, -2F, -5.294F); // Ring light
		gunModel[49].setRotationPoint(0F, 0F, 0F);
		gunModel[49].glow = true;

		gunModel[50].addShapeBox(5.768F, -1.34F, -0.853F, 2, 2, 7, 0F, -0.358F, -0.234F, 0F, -1.864F, -0.383F, 0F, -1.864F, -0.383F, -5.294F, -0.358F, -0.234F, -5.294F, -0.261F, -2F, 0F, -2F, -1.948F, 0F, -2F, -1.948F, -5.294F, -0.261F, -2F, -5.294F); // Ring light
		gunModel[50].setRotationPoint(0F, 0F, 0F);
		gunModel[50].glow = true;

		gunModel[51].addShapeBox(5.768F, -1.645F, -0.853F, 2, 2, 7, 0F, -0.261F, -0.305F, 0F, -2F, -0.357F, 0F, -2F, -0.357F, -5.294F, -0.261F, -0.305F, -5.294F, -0.261F, -1.948F, 0F, -2F, -2F, 0F, -2F, -2F, -5.294F, -0.261F, -1.948F, -5.294F); // Ring light
		gunModel[51].setRotationPoint(0F, 0F, 0F);
		gunModel[51].glow = true;

		gunModel[52].addShapeBox(5.768F, -1.976F, -0.853F, 2, 2, 7, 0F, -0.261F, -0.383F, 0F, -2F, -0.331F, 0F, -2F, -0.331F, -5.294F, -0.261F, -0.383F, -5.294F, -0.358F, -1.852F, 0F, -1.864F, -2F, 0F, -1.864F, -2F, -5.294F, -0.358F, -1.852F, -5.294F); // Ring light
		gunModel[52].setRotationPoint(0F, 0F, 0F);
		gunModel[52].glow = true;

		gunModel[53].addShapeBox(5.904F, -2.229F, -0.853F, 2, 2, 7, 0F, -0.222F, -0.401F, 0F, -2F, -0.253F, 0F, -2F, -0.253F, -5.294F, -0.222F, -0.401F, -5.294F, -0.402F, -1.778F, 0F, -1.747F, -2F, 0F, -1.747F, -2F, -5.294F, -0.402F, -1.778F, -5.294F); // Ring light
		gunModel[53].setRotationPoint(0F, 0F, 0F);
		gunModel[53].glow = true;

		gunModel[54].addShapeBox(6.157F, -2.366F, -0.853F, 2, 2, 7, 0F, -0.149F, -0.359F, 0F, -2F, -0.137F, 0F, -2F, -0.137F, -5.294F, -0.149F, -0.359F, -5.294F, -0.383F, -1.738F, 0F, -1.669F, -2F, 0F, -1.669F, -2F, -5.294F, -0.383F, -1.738F, -5.294F); // Ring light
		gunModel[54].setRotationPoint(0F, 0F, 0F);
		gunModel[54].glow = true;

		gunModel[55].addShapeBox(6.488F, -2.366F, -0.853F, 2, 2, 7, 0F, -0.052F, -0.262F, 0F, -2F, 0F, 0F, -2F, 0F, -5.294F, -0.052F, -0.262F, -5.294F, -0.305F, -1.738F, 0F, -1.643F, -2F, 0F, -1.643F, -2F, -5.294F, -0.305F, -1.738F, -5.294F); // Ring light
		gunModel[55].setRotationPoint(0F, 0F, 0F);
		gunModel[55].glow = true;

		gunModel[56].addShapeBox(6.793F, -2.366F, -0.853F, 2, 2, 7, 0F, 0F, -0.262F, 0F, -1.948F, 0F, 0F, -1.948F, 0F, -5.294F, 0F, -0.262F, -5.294F, -0.235F, -1.641F, 0F, -1.617F, -1.863F, 0F, -1.617F, -1.863F, -5.294F, -0.235F, -1.641F, -5.294F); // Ring light
		gunModel[56].setRotationPoint(0F, 0F, 0F);
		gunModel[56].glow = true;

		gunModel[57].addShapeBox(7.028F, -2.229F, -0.853F, 2, 2, 7, 0F, 0F, -0.222F, 0F, -1.852F, 0F, 0F, -1.852F, 0F, -5.294F, 0F, -0.222F, -5.294F, -0.179F, -1.599F, 0F, -1.599F, -1.747F, 0F, -1.599F, -1.747F, -5.294F, -0.179F, -1.599F, -5.294F); // Ring light
		gunModel[57].setRotationPoint(0F, 0F, 0F);
		gunModel[57].glow = true;

		gunModel[58].addShapeBox(7.207F, -1.976F, -0.853F, 2, 2, 7, 0F, 0F, -0.148F, 0F, -1.778F, 0F, 0F, -1.778F, 0F, -5.294F, 0F, -0.148F, -5.294F, -0.097F, -1.617F, 0F, -1.641F, -1.669F, 0F, -1.641F, -1.669F, -5.294F, -0.097F, -1.617F, -5.294F); // Ring light
		gunModel[58].setRotationPoint(0F, 0F, 0F);
		gunModel[58].glow = true;

		gunModel[59].addShapeBox(7.304F, -1.645F, -0.853F, 2, 2, 7, 0F, 0F, -0.052F, 0F, -1.738F, 0F, 0F, -1.738F, 0F, -5.294F, 0F, -0.052F, -5.294F, 0F, -1.695F, 0F, -1.738F, -1.643F, 0F, -1.738F, -1.643F, -5.294F, 0F, -1.695F, -5.294F); // Ring light
		gunModel[59].setRotationPoint(0F, 0F, 0F);
		gunModel[59].glow = true;

		gunModel[60].addShapeBox(9.741F, -1.293F, -0.675F, 4, 2, 6, 0F, -0.321F, 0F, 0F, -2.852F, 0F, -0.155F, -2.852F, 0F, -4.805F, -0.321F, 0F, -4.65F, 0F, -1.64F, -0.015F, -3.173F, -1.64F, -0.158F, -3.173F, -1.64F, -4.808F, 0F, -1.64F, -4.665F); // Front line
		gunModel[60].setRotationPoint(0F, 0F, 0F);
		gunModel[60].glow = true;

		gunModel[61].addShapeBox(8.475F, -1.293F, -0.77F, 6, 2, 7, 0F, -0.321F, 0F, 0F, -4.413F, 0F, -0.095F, -4.413F, 0F, -5.555F, -0.321F, 0F, -5.46F, 0F, -1.64F, -0.022F, -4.734F, -1.64F, -0.11F, -4.734F, -1.64F, -5.57F, 0F, -1.64F, -5.482F); // Front line
		gunModel[61].setRotationPoint(0F, 0F, 0F);
		gunModel[61].glow = true;

		gunModel[62].addShapeBox(7.9F, -1.293F, -0.77F, 4, 2, 7, 0F, 0F, 0F, 0F, -3.104F, 0F, 0F, -3.104F, 0F, -5.46F, 0F, 0F, -5.46F, 0F, -1.64F, -0.022F, -3.425F, -1.64F, -0.022F, -3.425F, -1.64F, -5.482F, 0F, -1.64F, -5.482F); // Front line
		gunModel[62].setRotationPoint(0F, 0F, 0F);
		gunModel[62].glow = true;

		gunModel[63].addShapeBox(7.417F, -1.293F, -0.853F, 3, 2, 7, 0F, -0.1F, 0F, 0F, -2.384F, 0F, 0F, -2.384F, 0F, -5.294F, -0.1F, 0F, -5.294F, 0F, -1.64F, 0F, -2.384F, -1.64F, 0F, -2.384F, -1.64F, -5.294F, 0F, -1.64F, -5.294F); // Front line
		gunModel[63].setRotationPoint(0F, 0F, 0F);
		gunModel[63].glow = true;

		gunModel[64].addShapeBox(5.489F, -2.395F, -0.853F, 2, 2, 7, 0F, -0.205F, 0F, 0F, -1.405F, -0.286F, 0F, -1.405F, -0.286F, -5.294F, -0.205F, 0F, -5.294F, 0F, -1.72F, 0F, -1.61F, -1.435F, 0F, -1.61F, -1.435F, -5.294F, 0F, -1.72F, -5.294F); // Rear line
		gunModel[64].setRotationPoint(0F, 0F, 0F);
		gunModel[64].glow = true;

		gunModel[65].addShapeBox(4.692F, -2.7F, -0.75F, 3, 5, 6, 0F, 0F, 0F, -0.03F, -2.414F, 0F, -0.03F, -2.414F, 0F, -4.53F, 0F, 0F, -4.53F, -0.837F, -4.386F, 0F, -1.958F, -4.665F, -0.014F, -1.958F, -4.665F, -4.514F, -0.837F, -4.386F, -4.5F); // Rear line
		gunModel[65].setRotationPoint(0F, 0F, 0F);
		gunModel[65].glow = true;

		gunModel[66].addShapeBox(4.224F, -3.117F, 0.528F, 3, 3, 1, 0F, 0F, 0F, 0F, -2.514F, 0F, 0F, -2.514F, 0F, -0.947F, 0F, 0F, -0.947F, -0.468F, -2.583F, -0.139F, -1.946F, -2.583F, -0.139F, -1.946F, -2.583F, -0.808F, -0.468F, -2.583F, -0.808F); // Rear line
		gunModel[66].setRotationPoint(0F, 0F, 0F);
		gunModel[66].glow = true;

		gunModel[67].addShapeBox(4.224F, -3.117F, -0.72F, 3, 3, 1, 0F, 0F, 0F, -0.139F, -2.514F, 0F, -0.139F, -2.514F, 0F, -0.808F, 0F, 0F, -0.808F, -0.468F, -2.583F, 0F, -1.946F, -2.583F, 0F, -1.946F, -2.583F, -0.947F, -0.468F, -2.583F, -0.947F); // Rear line
		gunModel[67].setRotationPoint(0F, 0F, 0F);
		gunModel[67].glow = true;

		gunModel[68].addShapeBox(4.36F, -3.193F, -0.72F, 1, 3, 6, 0F, -0.345F, 0F, -0.164F, -0.568F, 0F, -0.164F, -0.568F, 0F, -4.724F, -0.345F, 0F, -4.724F, 0F, -2.507F, 0F, -0.913F, -2.507F, 0F, -0.913F, -2.507F, -4.56F, 0F, -2.507F, -4.56F); // Rear line
		gunModel[68].setRotationPoint(0F, 0F, 0F);
		gunModel[68].glow = true;

		gunModel[69].addShapeBox(3.637F, -2.7F, -0.77F, 1, 6, 7, 0F, -0.723F, 0F, -0.05F, -0.19F, 0F, -0.05F, -0.19F, 0F, -5.51F, -0.723F, 0F, -5.51F, 0F, -4.967F, 0F, -0.914F, -4.967F, 0F, -0.914F, -4.967F, -5.46F, 0F, -4.967F, -5.46F); // Rear line
		gunModel[69].setRotationPoint(0F, 0F, 0F);
		gunModel[69].glow = true;

		gunModel[70].addShapeBox(9.6F, -3.303F, -0.709F, 2, 3, 6, 0F, -0.433F, 0F, -0.189F, -1.3F, 0F, -0.189F, -1.3F, 0F, -4.771F, -0.433F, 0F, -4.771F, 0F, -2.43F, 0F, -1.733F, -2.43F, 0F, -1.733F, -2.43F, -4.582F, 0F, -2.43F, -4.582F); // Top vent
		gunModel[70].setRotationPoint(0F, 0F, 0F);
		gunModel[70].glow = true;

		gunModel[71].addShapeBox(8.967F, -3.296F, -0.709F, 2, 3, 6, 0F, -0.433F, 0F, -0.188F, -1.3F, 0F, -0.188F, -1.3F, 0F, -4.77F, -0.433F, 0F, -4.77F, 0F, -2.437F, 0F, -1.734F, -2.437F, 0F, -1.734F, -2.437F, -4.582F, 0F, -2.437F, -4.582F); // Top vent
		gunModel[71].setRotationPoint(0F, 0F, 0F);
		gunModel[71].glow = true;

		gunModel[72].addShapeBox(8.367F, -3.289F, -0.709F, 2, 3, 6, 0F, -0.433F, 0F, -0.185F, -1.3F, 0F, -0.185F, -1.3F, 0F, -4.767F, -0.433F, 0F, -4.767F, 0F, -2.444F, 0F, -1.734F, -2.444F, 0F, -1.734F, -2.444F, -4.582F, 0F, -2.444F, -4.582F); // Top vent
		gunModel[72].setRotationPoint(0F, 0F, 0F);
		gunModel[72].glow = true;

		gunModel[73].addShapeBox(0.233F, -3.033F, -0.433F, 17, 9, 4, 0F, -1.667F, 0F, 0F, -12.266F, 0F, 0F, -12.266F, 0F, -3.134F, -1.667F, 0F, -3.134F, 0F, -7.634F, 0F, -12.866F, -7.634F, 0F, -12.866F, -7.634F, -3.134F, 0F, -7.634F, -3.134F); // Neck
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(-0.967F, -2.633F, -0.42F, 13, 5, 4, 0F, 0F, -1F, 0F, -10.066F, 0F, 0F, -10.066F, 0F, -3.16F, 0F, -1F, -3.16F, -1.067F, -3.734F, 0F, -10.066F, -4.034F, 0F, -10.066F, -4.034F, -3.16F, -1.067F, -3.734F, -3.16F); // Neck
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(3.507F, -2.767F, -0.447F, 2, 3, 4, 0F, -0.366F, 0F, 0F, -1.367F, 0F, 0F, -1.367F, 0F, -3.106F, -0.366F, 0F, -3.106F, 0F, -2.416F, 0F, -1.734F, -2.416F, 0F, -1.734F, -2.416F, -3.106F, 0F, -2.416F, -3.106F); // Neck vent
		gunModel[75].setRotationPoint(0F, 0F, 0F);
		gunModel[75].glow = true;

		gunModel[76].addShapeBox(3.007F, -2.767F, -0.447F, 2, 3, 4, 0F, -0.366F, 0F, 0F, -1.367F, 0F, 0F, -1.367F, 0F, -3.106F, -0.366F, 0F, -3.106F, 0F, -2.416F, 0F, -1.734F, -2.416F, 0F, -1.734F, -2.416F, -3.106F, 0F, -2.416F, -3.106F); // Neck vent
		gunModel[76].setRotationPoint(0F, 0F, 0F);
		gunModel[76].glow = true;

		gunModel[77].addShapeBox(2.507F, -2.767F, -0.447F, 2, 3, 4, 0F, -0.366F, 0F, 0F, -1.367F, 0F, 0F, -1.367F, 0F, -3.106F, -0.366F, 0F, -3.106F, 0F, -2.416F, 0F, -1.734F, -2.416F, 0F, -1.734F, -2.416F, -3.106F, 0F, -2.416F, -3.106F); // Neck vent
		gunModel[77].setRotationPoint(0F, 0F, 0F);
		gunModel[77].glow = true;

		gunModel[78].addShapeBox(0.967F, -1.7F, -0.1F, 2, 2, 1, 0F, -0.033F, 0F, 0F, -1.467F, 0F, 0F, -1.467F, 0F, -0.8F, -0.033F, 0F, -0.8F, 0F, -1.633F, 0F, -1.65F, -1.633F, 0F, -1.65F, -1.633F, -0.8F, 0F, -1.633F, -0.8F); // Trigger
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(0.967F, -1.333F, -0.1F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.65F, 0F, 0F, -1.65F, 0F, -0.8F, 0F, 0F, -0.8F, -0.116F, -1.567F, 0F, -1.75F, -1.567F, 0F, -1.75F, -1.567F, -0.8F, -0.116F, -1.567F, -0.8F); // Trigger
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(-1F, -3.133F, -0.553F, 15, 1, 5, 0F, 0F, 0F, -0.106F, -11.433F, 0F, -0.106F, -11.433F, 0F, -4F, 0F, 0F, -4F, 0F, -0.834F, 0F, -11.533F, -0.834F, 0F, -11.533F, -0.834F, -3.894F, 0F, -0.834F, -3.894F); // Stock
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(-1.967F, -3.133F, -0.553F, 5, 1, 5, 0F, 0F, -0.566F, -0.106F, -4.033F, 0F, -0.106F, -4.033F, 0F, -4F, 0F, -0.566F, -4F, -0.084F, -0.317F, 0F, -4.033F, -0.834F, 0F, -4.033F, -0.834F, -3.894F, -0.084F, -0.317F, -3.894F); // Stock
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(1.233F, -2.967F, -0.553F, 5, 4, 5, 0F, 0F, 0F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -3.894F, 0F, 0F, -3.894F, 0F, -3.233F, 0F, -4.066F, -3.566F, 0F, -4.066F, -3.566F, -3.894F, 0F, -3.233F, -3.894F); // Stock
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(0F, -2.967F, -0.553F, 5, 4, 5, 0F, 0F, 0F, 0F, -3.767F, 0F, 0F, -3.767F, 0F, -3.894F, 0F, 0F, -3.894F, 0F, -3.2F, 0F, -3.767F, -3.233F, 0F, -3.767F, -3.233F, -3.894F, 0F, -3.2F, -3.894F); // Stock
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(-1F, -2.967F, -0.553F, 5, 6, 5, 0F, 0F, 0F, 0F, -4F, 0F, 0F, -4F, 0F, -3.894F, 0F, 0F, -3.894F, 0F, -4.533F, 0F, -4F, -5.2F, 0F, -4F, -5.2F, -3.894F, 0F, -4.533F, -3.894F); // Stock
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(-2.133F, -2.967F, -0.553F, 5, 6, 5, 0F, -0.25F, -0.517F, 0F, -3.867F, 0F, 0F, -3.867F, 0F, -3.894F, -0.25F, -0.517F, -3.894F, 0F, -4.533F, 0F, -3.867F, -4.533F, 0F, -3.867F, -4.533F, -3.894F, 0F, -4.533F, -3.894F); // Stock
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(-2.233F, -2.567F, -0.553F, 2, 4, 5, 0F, -0.266F, 0F, -0.106F, -1.65F, -0.117F, 0F, -1.65F, -0.117F, -3.894F, -0.266F, 0F, -4F, 0F, -3.166F, -0.106F, -1.9F, -2.933F, 0F, -1.9F, -2.933F, -3.894F, 0F, -3.166F, -4F); // Stock
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(-1.833F, -1.567F, -0.4F, 8, 11, 4, 0F, 0F, -0.067F, 0F, -6.1F, 0F, 0F, -6.1F, 0F, -3.2F, 0F, -0.067F, -3.2F, -1.633F, -8.9F, 0F, -5.2F, -9F, 0F, -5.2F, -9F, -3.2F, -1.633F, -8.9F, -3.2F); // Grip
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(-0.2F, 0.433F, -0.42F, 5, 2, 4, 0F, 0F, -0.1F, 0F, -3.833F, 0F, 0F, -3.833F, 0F, -3.16F, 0F, -0.1F, -3.16F, -0.167F, -1.733F, 0F, -3.7F, -1.733F, 0F, -3.7F, -1.733F, -3.16F, -0.167F, -1.733F, -3.16F); // Hand guard
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(-0.033F, 0.7F, -0.42F, 9, 4, 4, 0F, 0F, 0F, 0F, -6.867F, 0F, 0F, -6.867F, 0F, -3.16F, 0F, 0F, -3.16F, -0.666F, -3.4F, -0.053F, -6.867F, -3.4F, -0.053F, -6.867F, -3.4F, -3.213F, -0.666F, -3.4F, -3.213F); // Hand guard
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(2.1F, 0.283F, -0.42F, 5, 4, 4, 0F, 0F, -0.417F, 0F, -3.833F, 0F, 0F, -3.833F, 0F, -3.16F, 0F, -0.417F, -3.16F, 0F, -2.983F, -0.053F, -3.833F, -3.016F, -0.053F, -3.833F, -3.016F, -3.213F, 0F, -2.983F, -3.213F); // Hand guard
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(3.267F, -0.767F, -0.42F, 12, 6, 4, 0F, 0F, -1.05F, 0F, -10.3F, 0F, 0F, -10.3F, 0F, -3.16F, 0F, -1.05F, -3.16F, 0F, -3.966F, -0.053F, -9.4F, -4.866F, -0.053F, -9.4F, -4.866F, -3.213F, 0F, -3.966F, -3.213F); // Hand guard
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[2];
		ammoModel[0] = new ModelRendererTurbo(this, 0, 106, textureX, textureY); // Power cell
		ammoModel[1] = new ModelRendererTurbo(this, 70, 82, textureX, textureY); // Power cell light

		ammoModel[0].addShapeBox(6.167F, -0.433F, -0.283F, 6, 5, 3, 0F, 0F, 0F, 0F, -4.6F, 0F, 0F, -4.6F, 0F, -2.434F, 0F, 0F, -2.434F, 0F, -4.007F, 0F, -4.734F, -4.007F, 0F, -4.734F, -4.007F, -2.434F, 0F, -4.007F, -2.434F); // Power cell
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(6.4F, -0.167F, -0.3F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.167F, 0F, 0F, -3.167F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.8F, 0F, -3.2F, -0.8F, 0F, -3.2F, -0.8F, -2.4F, 0F, -0.8F, -2.4F); // Power cell light
		ammoModel[1].setRotationPoint(0F, 0F, 0F);
		ammoModel[1].glow = true;

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(15.767F / 16F, 2.367F / 16F, 0F);
		barrelAttachPoint = new Vector3f(15.767F / 16F, 2.367F / 16F, 0F);
		scopeAttachPoint = new Vector3f(7.567F / 16F, 3.283F / 16F, 0F);
		gripAttachPoint = new Vector3f(8.067F / 16F, -0.533F / 16F, 0F);
		stockAttachPoint = new Vector3f(-2.233F / 16F, 2.167F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
