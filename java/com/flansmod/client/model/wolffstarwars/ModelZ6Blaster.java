// This file is for Flan's Flying Mod Version 4.0.x+

// Model: Z6Blaster

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelZ6Blaster extends ModelGun //Same as Filename
{
	int textureX = 336;
	int textureY = 336;

	public ModelZ6Blaster() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[104];
		gunModel[0] = new ModelRendererTurbo(this, 282, 168, textureX, textureY); // Drum flange
		gunModel[1] = new ModelRendererTurbo(this, 238, 47, textureX, textureY); // Drum flange
		gunModel[2] = new ModelRendererTurbo(this, 0, 54, textureX, textureY); // Drum flange
		gunModel[3] = new ModelRendererTurbo(this, 56, 69, textureX, textureY); // Drum flange
		gunModel[4] = new ModelRendererTurbo(this, 92, 171, textureX, textureY); // Drum flange
		gunModel[5] = new ModelRendererTurbo(this, 298, 193, textureX, textureY); // Drum flange
		gunModel[6] = new ModelRendererTurbo(this, 220, 107, textureX, textureY); // Drum flange
		gunModel[7] = new ModelRendererTurbo(this, 270, 107, textureX, textureY); // Drum flange
		gunModel[8] = new ModelRendererTurbo(this, 108, 110, textureX, textureY); // Drum flange
		gunModel[9] = new ModelRendererTurbo(this, 40, 205, textureX, textureY); // Drum flange
		gunModel[10] = new ModelRendererTurbo(this, 112, 69, textureX, textureY); // Drum
		gunModel[11] = new ModelRendererTurbo(this, 204, 26, textureX, textureY); // Drum
		gunModel[12] = new ModelRendererTurbo(this, 268, 26, textureX, textureY); // Drum
		gunModel[13] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Drum
		gunModel[14] = new ModelRendererTurbo(this, 168, 76, textureX, textureY); // Drum
		gunModel[15] = new ModelRendererTurbo(this, 302, 143, textureX, textureY); // Drum ring
		gunModel[16] = new ModelRendererTurbo(this, 78, 207, textureX, textureY); // Drum ring
		gunModel[17] = new ModelRendererTurbo(this, 116, 207, textureX, textureY); // Drum ring
		gunModel[18] = new ModelRendererTurbo(this, 0, 209, textureX, textureY); // Drum ring
		gunModel[19] = new ModelRendererTurbo(this, 304, 218, textureX, textureY); // Drum ring
		gunModel[20] = new ModelRendererTurbo(this, 0, 186, textureX, textureY); // Rear coil
		gunModel[21] = new ModelRendererTurbo(this, 158, 112, textureX, textureY); // Rear coil
		gunModel[22] = new ModelRendererTurbo(this, 0, 114, textureX, textureY); // Rear coil
		gunModel[23] = new ModelRendererTurbo(this, 50, 119, textureX, textureY); // Rear coil
		gunModel[24] = new ModelRendererTurbo(this, 42, 190, textureX, textureY); // Rear coil
		gunModel[25] = new ModelRendererTurbo(this, 78, 229, textureX, textureY); // Rear cap
		gunModel[26] = new ModelRendererTurbo(this, 46, 168, textureX, textureY); // Rear cap
		gunModel[27] = new ModelRendererTurbo(this, 190, 168, textureX, textureY); // Rear cap
		gunModel[28] = new ModelRendererTurbo(this, 236, 168, textureX, textureY); // Rear cap
		gunModel[29] = new ModelRendererTurbo(this, 114, 229, textureX, textureY); // Rear cap
		gunModel[30] = new ModelRendererTurbo(this, 0, 235, textureX, textureY); // Rear cap
		gunModel[31] = new ModelRendererTurbo(this, 178, 190, textureX, textureY); // Rear cap
		gunModel[32] = new ModelRendererTurbo(this, 218, 190, textureX, textureY); // Rear cap
		gunModel[33] = new ModelRendererTurbo(this, 258, 193, textureX, textureY); // Rear cap
		gunModel[34] = new ModelRendererTurbo(this, 304, 236, textureX, textureY); // Rear cap
		gunModel[35] = new ModelRendererTurbo(this, 166, 93, textureX, textureY); // Coil guard
		gunModel[36] = new ModelRendererTurbo(this, 112, 86, textureX, textureY); // Coil guard
		gunModel[37] = new ModelRendererTurbo(this, 54, 100, textureX, textureY); // Coil guard
		gunModel[38] = new ModelRendererTurbo(this, 0, 271, textureX, textureY); // Top rail
		gunModel[39] = new ModelRendererTurbo(this, 262, 242, textureX, textureY); // Top rail
		gunModel[40] = new ModelRendererTurbo(this, 302, 161, textureX, textureY); // Top rail
		gunModel[41] = new ModelRendererTurbo(this, 36, 264, textureX, textureY); // Top rail
		gunModel[42] = new ModelRendererTurbo(this, 216, 18, textureX, textureY); // Top rail
		gunModel[43] = new ModelRendererTurbo(this, 254, 266, textureX, textureY); // Top rail
		gunModel[44] = new ModelRendererTurbo(this, 154, 207, textureX, textureY); // Top rail
		gunModel[45] = new ModelRendererTurbo(this, 58, 238, textureX, textureY); // Top rail
		gunModel[46] = new ModelRendererTurbo(this, 0, 258, textureX, textureY); // Top rail
		gunModel[47] = new ModelRendererTurbo(this, 320, 129, textureX, textureY); // Front sight
		gunModel[48] = new ModelRendererTurbo(this, 288, 242, textureX, textureY); // Front sight
		gunModel[49] = new ModelRendererTurbo(this, 320, 129, textureX, textureY); // Front sight
		gunModel[50] = new ModelRendererTurbo(this, 288, 242, textureX, textureY); // Front sight
		gunModel[51] = new ModelRendererTurbo(this, 54, 258, textureX, textureY); // Rail support
		gunModel[52] = new ModelRendererTurbo(this, 208, 112, textureX, textureY); // Rail block
		gunModel[53] = new ModelRendererTurbo(this, 320, 107, textureX, textureY); // Rail block
		gunModel[54] = new ModelRendererTurbo(this, 206, 131, textureX, textureY); // Rail block
		gunModel[55] = new ModelRendererTurbo(this, 180, 40, textureX, textureY); // Rail block
		gunModel[56] = new ModelRendererTurbo(this, 80, 246, textureX, textureY); // Rail block
		gunModel[57] = new ModelRendererTurbo(this, 102, 246, textureX, textureY); // Rail block
		gunModel[58] = new ModelRendererTurbo(this, 324, 0, textureX, textureY); // Rail block
		gunModel[59] = new ModelRendererTurbo(this, 124, 246, textureX, textureY); // Rail block
		gunModel[60] = new ModelRendererTurbo(this, 154, 266, textureX, textureY); // Rail block
		gunModel[61] = new ModelRendererTurbo(this, 192, 33, textureX, textureY); // Rail block
		gunModel[62] = new ModelRendererTurbo(this, 144, 141, textureX, textureY); // Rail block
		gunModel[63] = new ModelRendererTurbo(this, 168, 69, textureX, textureY); // Rail block
		gunModel[64] = new ModelRendererTurbo(this, 190, 161, textureX, textureY); // Rail block
		gunModel[65] = new ModelRendererTurbo(this, 250, 250, textureX, textureY); // Rail block
		gunModel[66] = new ModelRendererTurbo(this, 232, 257, textureX, textureY); // Rail block
		gunModel[67] = new ModelRendererTurbo(this, 208, 120, textureX, textureY); // Rail block
		gunModel[68] = new ModelRendererTurbo(this, 320, 118, textureX, textureY); // Rail block
		gunModel[69] = new ModelRendererTurbo(this, 166, 266, textureX, textureY); // Rail block
		gunModel[70] = new ModelRendererTurbo(this, 326, 166, textureX, textureY); // Drum bridge
		gunModel[71] = new ModelRendererTurbo(this, 302, 18, textureX, textureY); // Drum bridge
		gunModel[72] = new ModelRendererTurbo(this, 302, 138, textureX, textureY); // Drum bridge
		gunModel[73] = new ModelRendererTurbo(this, 178, 266, textureX, textureY); // Handle post
		gunModel[74] = new ModelRendererTurbo(this, 242, 266, textureX, textureY); // Handle post
		gunModel[75] = new ModelRendererTurbo(this, 124, 196, textureX, textureY); // Handle post
		gunModel[76] = new ModelRendererTurbo(this, 38, 230, textureX, textureY); // Handle grip
		gunModel[77] = new ModelRendererTurbo(this, 0, 231, textureX, textureY); // Handle grip
		gunModel[78] = new ModelRendererTurbo(this, 36, 234, textureX, textureY); // Handle grip
		gunModel[79] = new ModelRendererTurbo(this, 70, 258, textureX, textureY); // Handle collar
		gunModel[80] = new ModelRendererTurbo(this, 308, 264, textureX, textureY); // Handle collar
		gunModel[81] = new ModelRendererTurbo(this, 92, 272, textureX, textureY); // Handle collar
		gunModel[82] = new ModelRendererTurbo(this, 70, 258, textureX, textureY); // Handle collar
		gunModel[83] = new ModelRendererTurbo(this, 308, 264, textureX, textureY); // Handle collar
		gunModel[84] = new ModelRendererTurbo(this, 92, 272, textureX, textureY); // Handle collar
		gunModel[85] = new ModelRendererTurbo(this, 0, 263, textureX, textureY); // Handle post
		gunModel[86] = new ModelRendererTurbo(this, 70, 263, textureX, textureY); // Handle post
		gunModel[87] = new ModelRendererTurbo(this, 150, 242, textureX, textureY); // Handle yoke
		gunModel[88] = new ModelRendererTurbo(this, 30, 238, textureX, textureY); // Handle yoke
		gunModel[89] = new ModelRendererTurbo(this, 178, 242, textureX, textureY); // Handle yoke
		gunModel[90] = new ModelRendererTurbo(this, 326, 182, textureX, textureY); // Handle yoke
		gunModel[91] = new ModelRendererTurbo(this, 324, 9, textureX, textureY); // Handle yoke
		gunModel[92] = new ModelRendererTurbo(this, 326, 182, textureX, textureY); // Handle yoke
		gunModel[93] = new ModelRendererTurbo(this, 324, 9, textureX, textureY); // Handle yoke
		gunModel[94] = new ModelRendererTurbo(this, 46, 271, textureX, textureY); // Handle yoke
		gunModel[95] = new ModelRendererTurbo(this, 56, 271, textureX, textureY); // Handle yoke
		gunModel[96] = new ModelRendererTurbo(this, 144, 151, textureX, textureY); // Trigger handle
		gunModel[97] = new ModelRendererTurbo(this, 46, 263, textureX, textureY); // Trigger handle
		gunModel[98] = new ModelRendererTurbo(this, 264, 271, textureX, textureY); // Trigger handle
		gunModel[99] = new ModelRendererTurbo(this, 250, 261, textureX, textureY); // Trigger handle
		gunModel[100] = new ModelRendererTurbo(this, 144, 157, textureX, textureY); // Trigger handle
		gunModel[101] = new ModelRendererTurbo(this, 58, 263, textureX, textureY); // Trigger handle
		gunModel[102] = new ModelRendererTurbo(this, 250, 245, textureX, textureY); // Trigger handle
		gunModel[103] = new ModelRendererTurbo(this, 56, 54, textureX, textureY); // Trigger

		gunModel[0].addShapeBox(6.417F, -2.889F, -2.847F, 4, 7, 18, 0F, 0F, 0F, -1.805F, -2.778F, 0F, -1.805F, -2.778F, 0F, -14.111F, 0F, 0F, -14.111F, 0F, -5.958F, 0F, -2.778F, -5.958F, 0F, -2.778F, -5.958F, -12.306F, 0F, -5.958F, -12.306F); // Drum flange
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(6.417F, -1.847F, -3.889F, 4, 7, 24, 0F, 0F, 0F, -1.042F, -2.778F, 0F, -1.042F, -2.778F, 0F, -17.264F, 0F, 0F, -17.264F, 0F, -5.195F, 0F, -2.778F, -5.195F, 0F, -2.778F, -5.195F, -16.222F, 0F, -5.195F, -16.222F); // Drum flange
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(6.417F, -0.042F, -3.889F, 4, 7, 24, 0F, 0F, 0F, 0F, -2.778F, 0F, 0F, -2.778F, 0F, -16.222F, 0F, 0F, -16.222F, 0F, -4.916F, 0F, -2.778F, -4.916F, 0F, -2.778F, -4.916F, -16.222F, 0F, -4.916F, -16.222F); // Drum flange
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(6.417F, 2.042F, -3.889F, 4, 7, 24, 0F, 0F, 0F, 0F, -2.778F, 0F, 0F, -2.778F, 0F, -16.222F, 0F, 0F, -16.222F, 0F, -5.195F, -1.042F, -2.778F, -5.195F, -1.042F, -2.778F, -5.195F, -17.264F, 0F, -5.195F, -17.264F); // Drum flange
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(6.417F, 3.847F, -2.847F, 4, 7, 18, 0F, 0F, 0F, 0F, -2.778F, 0F, 0F, -2.778F, 0F, -12.306F, 0F, 0F, -12.306F, 0F, -5.958F, -1.805F, -2.778F, -5.958F, -1.805F, -2.778F, -5.958F, -14.111F, 0F, -5.958F, -14.111F); // Drum flange
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(6.861F, -3F, -2.928F, 1, 7, 18, 0F, 0F, 0F, -1.856F, -0.722F, 0F, -1.856F, -0.722F, 0F, -14F, 0F, 0F, -14F, 0F, -5.928F, 0F, -0.722F, -5.928F, 0F, -0.722F, -5.928F, -12.144F, 0F, -5.928F, -12.144F); // Drum flange
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(6.861F, -1.928F, -4F, 1, 7, 24, 0F, 0F, 0F, -1.072F, -0.722F, 0F, -1.072F, -0.722F, 0F, -17.072F, 0F, 0F, -17.072F, 0F, -5.144F, 0F, -0.722F, -5.144F, 0F, -0.722F, -5.144F, -16F, 0F, -5.144F, -16F); // Drum flange
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(6.861F, -0.072F, -4F, 1, 7, 24, 0F, 0F, 0F, 0F, -0.722F, 0F, 0F, -0.722F, 0F, -16F, 0F, 0F, -16F, 0F, -4.856F, 0F, -0.722F, -4.856F, 0F, -0.722F, -4.856F, -16F, 0F, -4.856F, -16F); // Drum flange
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(6.861F, 2.072F, -4F, 1, 7, 24, 0F, 0F, 0F, 0F, -0.722F, 0F, 0F, -0.722F, 0F, -16F, 0F, 0F, -16F, 0F, -5.144F, -1.072F, -0.722F, -5.144F, -1.072F, -0.722F, -5.144F, -17.072F, 0F, -5.144F, -17.072F); // Drum flange
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(6.861F, 3.928F, -2.928F, 1, 7, 18, 0F, 0F, 0F, 0F, -0.722F, 0F, 0F, -0.722F, 0F, -12.144F, 0F, 0F, -12.144F, 0F, -5.928F, -1.856F, -0.722F, -5.928F, -1.856F, -0.722F, -5.928F, -14F, 0F, -5.928F, -14F); // Drum flange
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(1.139F, -1.556F, -1.871F, 16, 5, 12, 0F, 0F, 0F, -1.186F, -10.722F, 0F, -1.186F, -10.722F, 0F, -9.444F, 0F, 0F, -9.444F, 0F, -4.315F, 0F, -10.722F, -4.315F, 0F, -10.722F, -4.315F, -8.258F, 0F, -4.315F, -8.258F); // Drum
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(1.139F, -0.871F, -2.556F, 16, 5, 16, 0F, 0F, 0F, -0.685F, -10.722F, 0F, -0.685F, -10.722F, 0F, -11.573F, 0F, 0F, -11.573F, 0F, -3.814F, 0F, -10.722F, -3.814F, 0F, -10.722F, -3.814F, -10.888F, 0F, -3.814F, -10.888F); // Drum
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(1.139F, 0.315F, -2.556F, 16, 5, 16, 0F, 0F, 0F, 0F, -10.722F, 0F, 0F, -10.722F, 0F, -10.888F, 0F, 0F, -10.888F, 0F, -3.63F, 0F, -10.722F, -3.63F, 0F, -10.722F, -3.63F, -10.888F, 0F, -3.63F, -10.888F); // Drum
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(1.139F, 1.685F, -2.556F, 16, 5, 16, 0F, 0F, 0F, 0F, -10.722F, 0F, 0F, -10.722F, 0F, -10.888F, 0F, 0F, -10.888F, 0F, -3.814F, -0.685F, -10.722F, -3.814F, -0.685F, -10.722F, -3.814F, -11.573F, 0F, -3.814F, -11.573F); // Drum
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(1.139F, 2.871F, -1.871F, 16, 5, 12, 0F, 0F, 0F, 0F, -10.722F, 0F, 0F, -10.722F, 0F, -8.258F, 0F, 0F, -8.258F, 0F, -4.315F, -1.186F, -10.722F, -4.315F, -1.186F, -10.722F, -4.315F, -9.444F, 0F, -4.315F, -9.444F); // Drum
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(0.806F, -1.778F, -2.033F, 2, 5, 13, 0F, 0F, 0F, -1.289F, -1.445F, 0F, -1.289F, -1.445F, 0F, -10.223F, 0F, 0F, -10.223F, 0F, -4.255F, 0F, -1.445F, -4.255F, 0F, -1.445F, -4.255F, -8.934F, 0F, -4.255F, -8.934F); // Drum ring
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(0.806F, -1.033F, -2.778F, 2, 5, 17, 0F, 0F, 0F, -0.745F, -1.445F, 0F, -0.745F, -1.445F, 0F, -12.189F, 0F, 0F, -12.189F, 0F, -3.711F, 0F, -1.445F, -3.711F, 0F, -1.445F, -3.711F, -11.444F, 0F, -3.711F, -11.444F); // Drum ring
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(0.806F, 0.256F, -2.778F, 2, 5, 17, 0F, 0F, 0F, 0F, -1.445F, 0F, 0F, -1.445F, 0F, -11.444F, 0F, 0F, -11.444F, 0F, -3.512F, 0F, -1.445F, -3.512F, 0F, -1.445F, -3.512F, -11.444F, 0F, -3.512F, -11.444F); // Drum ring
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(0.806F, 1.744F, -2.778F, 2, 5, 17, 0F, 0F, 0F, 0F, -1.445F, 0F, 0F, -1.445F, 0F, -11.444F, 0F, 0F, -11.444F, 0F, -3.711F, -0.745F, -1.445F, -3.711F, -0.745F, -1.445F, -3.711F, -12.189F, 0F, -3.711F, -12.189F); // Drum ring
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(0.806F, 3.033F, -2.033F, 2, 5, 13, 0F, 0F, 0F, 0F, -1.445F, 0F, 0F, -1.445F, 0F, -8.934F, 0F, 0F, -8.934F, 0F, -4.255F, -1.289F, -1.445F, -4.255F, -1.289F, -1.445F, -4.255F, -10.223F, 0F, -4.255F, -10.223F); // Drum ring
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(-2.306F, -1.389F, -1.749F, 10, 4, 11, 0F, 0F, 0F, -1.109F, -6.888F, 0F, -1.109F, -6.888F, 0F, -8.611F, 0F, 0F, -8.611F, 0F, -3.36F, 0F, -6.888F, -3.36F, 0F, -6.888F, -3.36F, -7.502F, 0F, -3.36F, -7.502F); // Rear coil
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(-2.306F, -0.749F, -2.389F, 10, 4, 15, 0F, 0F, 0F, -0.64F, -6.888F, 0F, -0.64F, -6.888F, 0F, -10.862F, 0F, 0F, -10.862F, 0F, -2.891F, 0F, -6.888F, -2.891F, 0F, -6.888F, -2.891F, -10.222F, 0F, -2.891F, -10.222F); // Rear coil
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(-2.306F, 0.36F, -2.389F, 10, 4, 15, 0F, 0F, 0F, 0F, -6.888F, 0F, 0F, -6.888F, 0F, -10.222F, 0F, 0F, -10.222F, 0F, -2.72F, 0F, -6.888F, -2.72F, 0F, -6.888F, -2.72F, -10.222F, 0F, -2.72F, -10.222F); // Rear coil
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(-2.306F, 1.64F, -2.389F, 10, 4, 15, 0F, 0F, 0F, 0F, -6.888F, 0F, 0F, -6.888F, 0F, -10.222F, 0F, 0F, -10.222F, 0F, -2.891F, -0.64F, -6.888F, -2.891F, -0.64F, -6.888F, -2.891F, -10.862F, 0F, -2.891F, -10.862F); // Rear coil
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(-2.306F, 2.749F, -1.749F, 10, 4, 11, 0F, 0F, 0F, 0F, -6.888F, 0F, 0F, -6.888F, 0F, -7.502F, 0F, 0F, -7.502F, 0F, -3.36F, -1.109F, -6.888F, -3.36F, -1.109F, -6.888F, -3.36F, -8.611F, 0F, -3.36F, -8.611F); // Rear coil
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(-3.972F, -1.694F, -1.972F, 6, 5, 12, 0F, 0F, 0F, -1.25F, -4.278F, 0F, -1.25F, -4.278F, 0F, -9.306F, 0F, 0F, -9.306F, 0F, -4.278F, 0F, -4.278F, -4.278F, 0F, -4.278F, -4.278F, -8.056F, 0F, -4.278F, -8.056F); // Rear cap
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(-3.972F, -0.972F, -2.694F, 6, 5, 17, 0F, 0F, 0F, -0.722F, -4.278F, 0F, -0.722F, -4.278F, 0F, -12.334F, 0F, 0F, -12.334F, 0F, -3.75F, 0F, -4.278F, -3.75F, 0F, -4.278F, -3.75F, -11.612F, 0F, -3.75F, -11.612F); // Rear cap
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(-3.972F, 0.278F, -2.694F, 6, 5, 17, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -11.612F, 0F, 0F, -11.612F, 0F, -3.556F, 0F, -4.278F, -3.556F, 0F, -4.278F, -3.556F, -11.612F, 0F, -3.556F, -11.612F); // Rear cap
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(-3.972F, 1.722F, -2.694F, 6, 5, 17, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -11.612F, 0F, 0F, -11.612F, 0F, -3.75F, -0.722F, -4.278F, -3.75F, -0.722F, -4.278F, -3.75F, -12.334F, 0F, -3.75F, -12.334F); // Rear cap
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(-3.972F, 2.972F, -1.972F, 6, 5, 12, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -8.056F, 0F, 0F, -8.056F, 0F, -4.278F, -1.25F, -4.278F, -4.278F, -1.25F, -4.278F, -4.278F, -9.306F, 0F, -4.278F, -9.306F); // Rear cap
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(-4.361F, -1.694F, -1.972F, 3, 5, 12, 0F, 0F, -0.861F, -1.481F, -2.611F, 0F, -1.25F, -2.611F, 0F, -9.306F, 0F, -0.861F, -9.537F, 0F, -3.648F, -0.63F, -2.611F, -4.278F, 0F, -2.611F, -4.278F, -8.056F, 0F, -3.648F, -8.686F); // Rear cap
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(-4.361F, -0.972F, -2.694F, 3, 5, 17, 0F, 0F, -0.63F, -1.352F, -2.611F, 0F, -0.722F, -2.611F, 0F, -12.334F, 0F, -0.63F, -12.964F, 0F, -3.519F, -0.861F, -2.611F, -3.75F, 0F, -2.611F, -3.75F, -11.612F, 0F, -3.519F, -12.473F); // Rear cap
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(-4.361F, 0.278F, -2.694F, 3, 5, 17, 0F, 0F, -0.231F, -0.861F, -2.611F, 0F, 0F, -2.611F, 0F, -11.612F, 0F, -0.231F, -12.473F, 0F, -3.787F, -0.861F, -2.611F, -3.556F, 0F, -2.611F, -3.556F, -11.612F, 0F, -3.787F, -12.473F); // Rear cap
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(-4.361F, 1.491F, -2.694F, 3, 5, 17, 0F, 0F, 0F, -0.861F, -2.611F, -0.231F, 0F, -2.611F, -0.231F, -11.612F, 0F, 0F, -12.473F, 0F, -4.149F, -1.352F, -2.611F, -3.519F, -0.722F, -2.611F, -3.519F, -12.334F, 0F, -4.149F, -12.964F); // Rear cap
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(-4.361F, 2.342F, -1.972F, 3, 5, 12, 0F, 0F, 0F, -0.63F, -2.611F, -0.63F, 0F, -2.611F, -0.63F, -8.056F, 0F, 0F, -8.686F, 0F, -4.509F, -1.481F, -2.611F, -3.648F, -1.25F, -2.611F, -3.648F, -9.306F, 0F, -4.509F, -9.537F); // Rear cap
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(-2.361F, 0.222F, -2.722F, 10, 2, 17, 0F, 0F, 0F, -0.266F, -6.778F, 0F, -0.266F, -6.778F, 0F, -11.822F, 0F, 0F, -11.822F, 0F, -1.666F, 0F, -6.778F, -1.666F, 0F, -6.778F, -1.666F, -11.556F, 0F, -1.666F, -11.556F); // Coil guard
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(-2.361F, 0.556F, -2.722F, 10, 7, 17, 0F, 0F, 0F, 0F, -6.778F, 0F, 0F, -6.778F, 0F, -11.556F, 0F, 0F, -11.556F, 0F, -4.723F, 0F, -6.778F, -4.723F, 0F, -6.778F, -4.723F, -11.556F, 0F, -4.723F, -11.556F); // Coil guard
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(-2.361F, 2.833F, -2.722F, 10, 2, 17, 0F, 0F, 0F, 0F, -6.778F, 0F, 0F, -6.778F, 0F, -11.556F, 0F, 0F, -11.556F, 0F, -1.666F, -0.266F, -6.778F, -1.666F, -0.266F, -6.778F, -1.666F, -11.822F, 0F, -1.666F, -11.822F); // Coil guard
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(21.556F, -4.417F, -0.583F, 1, 9, 4, 0F, 0F, -0.223F, 0F, -1F, 0F, -0.177F, -1F, 0F, -3.011F, 0F, -0.223F, -2.834F, -2.777F, -8.527F, 0F, 1.777F, -8.75F, -0.177F, 1.777F, -8.75F, -3.011F, -2.777F, -8.527F, -2.834F); // Top rail
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(21.556F, -4.194F, -0.583F, 9, 4, 4, 0F, 0F, 0F, 0F, -6.223F, -0.25F, 0F, -6.223F, -0.25F, -2.834F, 0F, 0F, -2.834F, 0F, -2.945F, 0F, -6.223F, -3F, 0F, -6.223F, -3F, -2.834F, 0F, -2.945F, -2.834F); // Top rail
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(21.556F, -3.194F, -0.583F, 9, 1, 4, 0F, 0F, -0.055F, 0F, -6.223F, 0F, 0F, -6.223F, 0F, -2.834F, 0F, -0.055F, -2.834F, 0F, -0.723F, -0.177F, -6.223F, -0.778F, -0.177F, -6.223F, -0.778F, -3.011F, 0F, -0.723F, -3.011F); // Top rail
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(8.917F, -4.417F, -0.583F, 1, 39, 4, 0F, -12.639F, 0F, -0.177F, 11.639F, -0.223F, 0F, 11.639F, -0.223F, -2.834F, -12.639F, 0F, -3.011F, 0F, -38.139F, -0.177F, -1F, -37.916F, 0F, -1F, -37.916F, -2.834F, 0F, -38.139F, -3.011F); // Top rail
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(8.917F, -4.194F, -0.583F, 39, 4, 4, 0F, 0F, -0.861F, 0F, -26.361F, 0F, 0F, -26.361F, 0F, -2.834F, 0F, -0.861F, -2.834F, 0F, -2.306F, 0F, -26.361F, -2.945F, 0F, -26.361F, -2.945F, -2.834F, 0F, -2.306F, -2.834F); // Top rail
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(8.917F, -3.139F, -0.583F, 1, 38, 4, 0F, -12.639F, 0F, 0F, 11.639F, -0.222F, -0.177F, 11.639F, -0.222F, -3.011F, -12.639F, 0F, -2.834F, 0F, -37.361F, 0F, -1F, -37.139F, -0.177F, -1F, -37.139F, -3.011F, 0F, -37.361F, -2.834F); // Top rail
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(7.528F, -3.556F, -0.583F, 5, 1, 4, 0F, 0F, -0.112F, -0.177F, -3.611F, 0F, -0.177F, -3.611F, 0F, -3.011F, 0F, -0.112F, -3.011F, 0F, -0.666F, 0F, -3.611F, -0.777F, 0F, -3.611F, -0.777F, -2.834F, 0F, -0.666F, -2.834F); // Top rail
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(7.528F, -3.333F, -0.583F, 5, 3, 4, 0F, 0F, -0.111F, 0F, -3.611F, 0F, 0F, -3.611F, 0F, -2.834F, 0F, -0.111F, -2.834F, 0F, -2.056F, 0F, -3.611F, -2.167F, 0F, -3.611F, -2.167F, -2.834F, 0F, -2.056F, -2.834F); // Top rail
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(7.528F, -2.5F, -0.583F, 5, 1, 4, 0F, 0F, -0.111F, 0F, -3.611F, 0F, 0F, -3.611F, 0F, -2.834F, 0F, -0.111F, -2.834F, 0F, -0.667F, -0.177F, -3.611F, -0.778F, -0.177F, -3.611F, -0.778F, -3.011F, 0F, -0.667F, -3.011F); // Top rail
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(23.25F, -6F, 0.25F, 6, 6, 2, 0F, 0F, 0F, 0F, -4.897F, -1.333F, 0F, -4.897F, -1.333F, -1.639F, 0F, 0F, -1.639F, 0F, -4.111F, 0F, -4.897F, -4.111F, 0F, -4.897F, -4.111F, -1.639F, 0F, -4.111F, -1.639F); // Front sight
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(21.556F, -6.111F, 0.25F, 6, 6, 2, 0F, 0F, 0F, 0F, -4.306F, -0.111F, 0F, -4.306F, -0.111F, -1.639F, 0F, 0F, -1.639F, 0F, -4F, 0F, -4.306F, -4F, 0F, -4.306F, -4F, -1.639F, 0F, -4F, -1.639F); // Front sight
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(23.25F, -6F, -0.611F, 6, 6, 2, 0F, 0F, 0F, 0F, -4.897F, -1.333F, 0F, -4.897F, -1.333F, -1.639F, 0F, 0F, -1.639F, 0F, -4.111F, 0F, -4.897F, -4.111F, 0F, -4.897F, -4.111F, -1.639F, 0F, -4.111F, -1.639F); // Front sight
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(21.556F, -6.111F, -0.611F, 6, 6, 2, 0F, 0F, 0F, 0F, -4.306F, -0.111F, 0F, -4.306F, -0.111F, -1.639F, 0F, 0F, -1.639F, 0F, -4F, 0F, -4.306F, -4F, 0F, -4.306F, -4F, -1.639F, 0F, -4F, -1.639F); // Front sight
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(17.472F, -3.111F, -0.444F, 5, 2, 3, 0F, 0F, -0.055F, 0F, -3.555F, 0F, 0F, -3.555F, 0F, -2.112F, 0F, -0.055F, -2.112F, 0F, -1.389F, 0F, -3.555F, -1.389F, 0F, -3.555F, -1.389F, -2.112F, 0F, -1.389F, -2.112F); // Rail support
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(8.806F, -4.417F, -0.833F, 1, 3, 5, 0F, 0F, -0.167F, 0F, -1F, 0F, -0.133F, -1F, 0F, -3.467F, 0F, -0.167F, -3.334F, -0.444F, -2.139F, 0F, -0.556F, -2.305F, -0.133F, -0.556F, -2.305F, -3.467F, -0.444F, -2.139F, -3.334F); // Rail block
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(8.806F, -4.25F, -0.833F, 3, 6, 5, 0F, 0F, 0F, 0F, -2.556F, -0.694F, 0F, -2.556F, -0.694F, -3.334F, 0F, 0F, -3.334F, 0F, -4.028F, 0F, -2.556F, -4.028F, 0F, -2.556F, -4.028F, -3.334F, 0F, -4.028F, -3.334F); // Rail block
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(8.806F, -2.278F, -0.833F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.556F, 0F, 0F, -1.556F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -0.833F, -0.133F, -1.556F, -0.833F, -0.133F, -1.556F, -0.833F, -3.467F, 0F, -0.833F, -3.467F); // Rail block
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(6.972F, -4.417F, -0.833F, 6, 1, 5, 0F, 0F, -0.056F, -0.133F, -4.166F, 0F, -0.133F, -4.166F, 0F, -3.467F, 0F, -0.056F, -3.467F, 0F, -0.777F, 0F, -4.166F, -0.833F, 0F, -4.166F, -0.833F, -3.334F, 0F, -0.777F, -3.334F); // Rail block
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(6.972F, -4.25F, -0.833F, 6, 6, 5, 0F, 0F, -0.056F, 0F, -4.166F, 0F, 0F, -4.166F, 0F, -3.334F, 0F, -0.056F, -3.334F, 0F, -4.028F, 0F, -4.166F, -4.028F, 0F, -4.166F, -4.028F, -3.334F, 0F, -4.028F, -3.334F); // Rail block
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(6.972F, -2.278F, -0.833F, 6, 1, 5, 0F, 0F, 0F, 0F, -4.166F, 0F, 0F, -4.166F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -0.833F, -0.133F, -4.166F, -0.833F, -0.133F, -4.166F, -0.833F, -3.467F, 0F, -0.833F, -3.467F); // Rail block
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(6.639F, -4.361F, -0.833F, 1, 4, 5, 0F, -0.333F, 0F, -0.133F, -0.667F, -0.167F, 0F, -0.667F, -0.167F, -3.334F, -0.333F, 0F, -3.467F, 0F, -3.028F, -0.133F, -1F, -2.861F, 0F, -1F, -2.861F, -3.334F, 0F, -3.028F, -3.467F); // Rail block
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(6.639F, -4.194F, -0.833F, 4, 6, 5, 0F, 0F, -0.972F, 0F, -3.667F, 0F, 0F, -3.667F, 0F, -3.334F, 0F, -0.972F, -3.334F, 0F, -4.084F, 0F, -3.667F, -4.084F, 0F, -3.667F, -4.084F, -3.334F, 0F, -4.084F, -3.334F); // Rail block
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(6.639F, -2.278F, -0.833F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -0.833F, -0.133F, -0.667F, -0.833F, -0.133F, -0.667F, -0.833F, -3.467F, 0F, -0.833F, -3.467F); // Rail block
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(6.139F, -3.667F, -0.833F, 1, 2, 5, 0F, 0F, -0.167F, 0F, -1F, 0F, -0.133F, -1F, 0F, -3.467F, 0F, -0.167F, -3.334F, -0.5F, -1.555F, 0F, -0.5F, -1.722F, -0.133F, -0.5F, -1.722F, -3.467F, -0.5F, -1.555F, -3.334F); // Rail block
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(6.139F, -3.5F, -0.833F, 2, 5, 5, 0F, 0F, 0F, 0F, -1.5F, -0.278F, 0F, -1.5F, -0.278F, -3.334F, 0F, 0F, -3.334F, 0F, -3.389F, 0F, -1.5F, -3.778F, 0F, -1.5F, -3.778F, -3.334F, 0F, -3.389F, -3.334F); // Rail block
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(6.139F, -2.278F, -0.833F, 1, 2, 5, 0F, -0.5F, 0F, 0F, -0.5F, -0.167F, -0.133F, -0.5F, -0.167F, -3.467F, -0.5F, 0F, -3.334F, 0F, -1.611F, 0F, -1F, -1.444F, -0.133F, -1F, -1.444F, -3.467F, 0F, -1.611F, -3.334F); // Rail block
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(5.139F, -3.667F, -0.833F, 3, 1, 5, 0F, 0F, 0F, -0.133F, -2F, 0F, -0.133F, -2F, 0F, -3.467F, 0F, 0F, -3.467F, 0F, -0.833F, 0F, -2F, -0.833F, 0F, -2F, -0.833F, -3.334F, 0F, -0.833F, -3.334F); // Rail block
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(5.139F, -3.5F, -0.833F, 4, 6, 5, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4.222F, 0F, -3F, -4.389F, 0F, -3F, -4.389F, -3.334F, 0F, -4.222F, -3.334F); // Rail block
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(5.139F, -1.889F, -0.833F, 4, 1, 5, 0F, 0F, -0.167F, 0F, -3F, 0F, 0F, -3F, 0F, -3.334F, 0F, -0.167F, -3.334F, 0F, -0.667F, -0.133F, -3F, -0.833F, -0.133F, -3F, -0.833F, -3.467F, 0F, -0.667F, -3.467F); // Rail block
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(4.972F, -3.667F, -0.833F, 1, 3, 5, 0F, -0.167F, 0F, -0.133F, -0.833F, -0.167F, 0F, -0.833F, -0.167F, -3.334F, -0.167F, 0F, -3.467F, 0F, -2.055F, -0.133F, -1F, -1.889F, 0F, -1F, -1.889F, -3.334F, 0F, -2.055F, -3.467F); // Rail block
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(4.972F, -3.5F, -0.833F, 3, 6, 5, 0F, 0F, -0.944F, 0F, -2.833F, 0F, 0F, -2.833F, 0F, -3.334F, 0F, -0.944F, -3.334F, 0F, -4.056F, 0F, -2.833F, -4.222F, 0F, -2.833F, -4.222F, -3.334F, 0F, -4.056F, -3.334F); // Rail block
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(4.972F, -1.722F, -0.833F, 1, 1, 5, 0F, 0F, -0.166F, 0F, -0.833F, 0F, 0F, -0.833F, 0F, -3.334F, 0F, -0.166F, -3.334F, 0F, -0.667F, -0.133F, -0.833F, -0.834F, -0.133F, -0.833F, -0.834F, -3.467F, 0F, -0.667F, -3.467F); // Rail block
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(1.278F, -2.167F, -0.611F, 1, 12, 4, 0F, -3.694F, 0F, -0.111F, 2.694F, -0.139F, 0F, 2.694F, -0.139F, -2.778F, -3.694F, 0F, -2.889F, 0F, -11.777F, -0.111F, -1F, -11.639F, 0F, -1F, -11.639F, -2.778F, 0F, -11.777F, -2.889F); // Drum bridge
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(1.278F, -2.028F, -0.611F, 12, 2, 4, 0F, 0F, -0.222F, 0F, -8.306F, 0F, 0F, -8.306F, 0F, -2.778F, 0F, -0.222F, -2.778F, 0F, -1.444F, 0F, -8.306F, -1.444F, 0F, -8.306F, -1.444F, -2.778F, 0F, -1.444F, -2.778F); // Drum bridge
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(1.278F, -1.472F, -0.611F, 12, 1, 4, 0F, 0F, 0F, 0F, -8.306F, 0F, 0F, -8.306F, 0F, -2.778F, 0F, 0F, -2.778F, 0F, -0.861F, -0.111F, -8.306F, -0.861F, -0.111F, -8.306F, -0.861F, -2.889F, 0F, -0.861F, -2.889F); // Drum bridge
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(5.441F, -5.235F, -0.361F, 3, 3, 3, 0F, -0.065F, 0F, 0F, -2.113F, -0.137F, 0F, -2.113F, -0.137F, -2.278F, -0.065F, 0F, -2.278F, 0F, -2.44F, 0F, -2.27F, -2.09F, 0F, -2.27F, -2.09F, -2.278F, 0F, -2.44F, -2.278F); // Handle post
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(4.887F, -4.675F, -0.361F, 3, 3, 3, 0F, -0.554F, 0F, 0F, -1.716F, -0.35F, 0F, -1.716F, -0.35F, -2.278F, -0.554F, 0F, -2.278F, 0F, -2.224F, 0F, -2.274F, -1.982F, 0F, -2.274F, -1.982F, -2.278F, 0F, -2.224F, -2.278F); // Handle post
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(4.751F, -3.899F, -0.361F, 3, 5, 3, 0F, -0.136F, 0F, 0F, -2.138F, -0.242F, 0F, -2.138F, -0.242F, -2.278F, -0.136F, 0F, -2.278F, 0F, -3.635F, 0F, -2.225F, -3.567F, 0F, -2.225F, -3.567F, -2.278F, 0F, -3.635F, -2.278F); // Handle post
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(0.528F, -5.167F, -0.389F, 15, 1, 3, 0F, 0F, 0F, -0.228F, -10.091F, 0F, -0.228F, -10.091F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -0.772F, 0F, -10.091F, -0.772F, 0F, -10.091F, -0.772F, -2.222F, 0F, -0.772F, -2.222F); // Handle grip
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(0.528F, -4.939F, -0.389F, 15, 1, 3, 0F, 0F, 0F, 0F, -10.091F, 0F, 0F, -10.091F, 0F, -2.222F, 0F, 0F, -2.222F, 0F, -0.678F, 0F, -10.091F, -0.678F, 0F, -10.091F, -0.678F, -2.222F, 0F, -0.678F, -2.222F); // Handle grip
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(0.528F, -4.617F, -0.389F, 15, 1, 3, 0F, 0F, 0F, 0F, -10.111F, 0F, 0F, -10.111F, 0F, -2.222F, 0F, 0F, -2.222F, 0F, -0.772F, -0.228F, -10.111F, -0.772F, -0.228F, -10.111F, -0.772F, -2.45F, 0F, -0.772F, -2.45F); // Handle grip
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(4.972F, -5.278F, -0.5F, 2, 2, 3, 0F, 0F, 0F, -0.293F, -1.555F, 0F, -0.293F, -1.555F, 0F, -2.293F, 0F, 0F, -2.293F, 0F, -1.707F, 0F, -1.555F, -1.707F, 0F, -1.555F, -1.707F, -2F, 0F, -1.707F, -2F); // Handle collar
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(4.972F, -4.985F, -0.5F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.555F, 0F, 0F, -1.555F, 0F, -2F, 0F, 0F, -2F, 0F, -1.586F, 0F, -1.555F, -1.586F, 0F, -1.555F, -1.586F, -2F, 0F, -1.586F, -2F); // Handle collar
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(4.972F, -4.571F, -0.5F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.555F, 0F, 0F, -1.555F, 0F, -2F, 0F, 0F, -2F, 0F, -1.707F, -0.293F, -1.555F, -1.707F, -0.293F, -1.555F, -1.707F, -2.293F, 0F, -1.707F, -2.293F); // Handle collar
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(0.583F, -5.278F, -0.5F, 2, 2, 3, 0F, 0F, 0F, -0.293F, -1.555F, 0F, -0.293F, -1.555F, 0F, -2.293F, 0F, 0F, -2.293F, 0F, -1.707F, 0F, -1.555F, -1.707F, 0F, -1.555F, -1.707F, -2F, 0F, -1.707F, -2F); // Handle collar
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(0.583F, -4.985F, -0.5F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.555F, 0F, 0F, -1.555F, 0F, -2F, 0F, 0F, -2F, 0F, -1.586F, 0F, -1.555F, -1.586F, 0F, -1.555F, -1.586F, -2F, 0F, -1.586F, -2F); // Handle collar
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(0.583F, -4.571F, -0.5F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.555F, 0F, 0F, -1.555F, 0F, -2F, 0F, 0F, -2F, 0F, -1.707F, -0.293F, -1.555F, -1.707F, -0.293F, -1.555F, -1.707F, -2.293F, 0F, -1.707F, -2.293F); // Handle collar
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(-0.226F, -5.506F, -0.409F, 3, 5, 3, 0F, -0.119F, 0F, 0F, -1.945F, -0.123F, 0F, -1.945F, -0.123F, -2.182F, -0.119F, 0F, -2.182F, 0F, -3.661F, 0F, -2.159F, -3.661F, 0F, -2.159F, -3.661F, -2.182F, 0F, -3.661F, -2.182F); // Handle post
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(-0.226F, -4.167F, -0.389F, 3, 4, 3, 0F, 0F, 0F, 0F, -2.159F, 0F, 0F, -2.159F, 0F, -2.222F, 0F, 0F, -2.222F, -0.177F, -2.983F, 0F, -2.003F, -3.128F, 0F, -2.003F, -3.128F, -2.222F, -0.177F, -2.983F, -2.222F); // Handle post
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(-0.139F, -3.389F, -1.667F, 3, 2, 11, 0F, 0F, 0F, -0.311F, -2F, 0F, -0.311F, -2F, 0F, -7.977F, 0F, 0F, -7.977F, 0F, -1.611F, 0F, -2F, -1.611F, 0F, -2F, -1.611F, -7.666F, 0F, -1.611F, -7.666F); // Handle yoke
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(-0.139F, -3F, -1.667F, 3, 4, 11, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -7.666F, 0F, 0F, -7.666F, 0F, -2.944F, 0F, -2F, -2.944F, 0F, -2F, -2.944F, -7.666F, 0F, -2.944F, -7.666F); // Handle yoke
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(-0.139F, -1.944F, -1.667F, 3, 2, 11, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -7.666F, 0F, 0F, -7.666F, 0F, -1.612F, -0.311F, -2F, -1.612F, -0.311F, -2F, -1.612F, -7.977F, 0F, -1.612F, -7.977F); // Handle yoke
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(-0.111F, -1.842F, 2.722F, 3, 9, 2, 0F, 0F, 0F, 0F, -2.056F, -0.018F, 0F, -2.056F, -0.018F, -1.666F, 0F, 0F, -1.666F, -0.028F, -6.116F, 0F, -2.195F, -6.089F, 0F, -2.195F, -6.089F, -1.666F, -0.028F, -6.116F, -1.666F); // Handle yoke
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(-0.305F, 1.042F, 2.722F, 4, 7, 2, 0F, -0.222F, 0F, 0F, -3.001F, -0.027F, 0F, -3.001F, -0.027F, -1.666F, -0.222F, 0F, -1.666F, 0F, -5.014F, 0F, -3.001F, -4.959F, 0F, -3.001F, -4.959F, -1.666F, 0F, -5.014F, -1.666F); // Handle yoke
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(-0.111F, -1.842F, -3.056F, 3, 9, 2, 0F, 0F, 0F, 0F, -2.056F, -0.018F, 0F, -2.056F, -0.018F, -1.666F, 0F, 0F, -1.666F, -0.028F, -6.116F, 0F, -2.195F, -6.089F, 0F, -2.195F, -6.089F, -1.666F, -0.028F, -6.116F, -1.666F); // Handle yoke
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(-0.305F, 1.042F, -3.056F, 4, 7, 2, 0F, -0.222F, 0F, 0F, -3.001F, -0.027F, 0F, -3.001F, -0.027F, -1.666F, -0.222F, 0F, -1.666F, 0F, -5.014F, 0F, -3.001F, -4.959F, 0F, -3.001F, -4.959F, -1.666F, 0F, -5.014F, -1.666F); // Handle yoke
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(-0.159F, -2.667F, 1.222F, 3, 6, 2, 0F, 0F, 0F, 0F, -1.96F, 0F, 0F, -1.96F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -5.055F, -1.445F, -1.96F, -5.055F, -1.445F, -1.96F, -5.055F, -0.166F, 0F, -5.055F, -0.166F); // Handle yoke
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(-0.159F, -2.667F, -3.056F, 3, 6, 2, 0F, 0F, 0F, -1.334F, -1.96F, 0F, -1.334F, -1.96F, 0F, -0.166F, 0F, 0F, -0.166F, 0F, -5.055F, 0F, -1.96F, -5.055F, 0F, -1.96F, -5.055F, -1.611F, 0F, -5.055F, -1.611F); // Handle yoke
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(-5.613F, -0.635F, -0.361F, 4, 3, 3, 0F, 0F, -0.227F, 0F, -2.74F, 0F, 0F, -2.74F, 0F, -2.278F, 0F, -0.227F, -2.278F, -0.504F, -2.29F, 0F, -2.645F, -2.397F, 0F, -2.645F, -2.397F, -2.278F, -0.504F, -2.29F, -2.278F); // Trigger handle
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(-5.866F, -0.408F, -0.361F, 3, 5, 3, 0F, -0.253F, 0F, 0F, -2.243F, -0.483F, 0F, -2.243F, -0.483F, -2.278F, -0.253F, 0F, -2.278F, 0F, -3.592F, 0F, -2.435F, -3.592F, 0F, -2.435F, -3.592F, -2.278F, 0F, -3.592F, -2.278F); // Trigger handle
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(-5.866F, 1F, -0.361F, 2, 5, 3, 0F, 0F, 0F, 0F, -1.435F, 0F, 0F, -1.435F, 0F, -2.278F, 0F, 0F, -2.278F, -0.264F, -3.547F, 0F, -1.255F, -4.008F, 0F, -1.255F, -4.008F, -2.278F, -0.264F, -3.547F, -2.278F); // Trigger handle
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(-5.602F, 1.992F, -0.361F, 4, 2, 3, 0F, -0.481F, 0F, 0F, -2.672F, -0.037F, 0F, -2.672F, -0.037F, -2.278F, -0.481F, 0F, -2.278F, 0F, -1.539F, 0F, -2.736F, -1.355F, 0F, -2.736F, -1.355F, -2.278F, 0F, -1.539F, -2.278F); // Trigger handle
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(-5.972F, 0.167F, -0.472F, 3, 1, 3, 0F, 0F, 0F, -0.111F, -2.167F, 0F, -0.111F, -2.167F, 0F, -2.167F, 0F, 0F, -2.167F, 0F, -0.861F, 0F, -2.167F, -0.861F, 0F, -2.167F, -0.861F, -2.056F, 0F, -0.861F, -2.056F); // Trigger handle
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(-5.972F, 0.306F, -0.472F, 3, 5, 3, 0F, 0F, 0F, 0F, -2.167F, 0F, 0F, -2.167F, 0F, -2.056F, 0F, 0F, -2.056F, 0F, -3.612F, 0F, -2.167F, -3.612F, 0F, -2.167F, -3.612F, -2.056F, 0F, -3.612F, -2.056F); // Trigger handle
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(-5.972F, 1.694F, -0.472F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.167F, 0F, 0F, -2.167F, 0F, -2.056F, 0F, 0F, -2.056F, 0F, -0.861F, -0.111F, -2.167F, -0.861F, -0.111F, -2.167F, -0.861F, -2.167F, 0F, -0.861F, -2.167F); // Trigger handle
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(-5.139F, 0.611F, -0.167F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.555F, 0F, 0F, -1.555F, 0F, -1.666F, 0F, 0F, -1.666F, 0F, -1.444F, 0F, -1.555F, -1.444F, 0F, -1.555F, -1.444F, -1.666F, 0F, -1.444F, -1.666F); // Trigger
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[4];
		ammoModel[0] = new ModelRendererTurbo(this, 294, 70, textureX, textureY); // Power pack
		ammoModel[1] = new ModelRendererTurbo(this, 84, 196, textureX, textureY); // Power pack
		ammoModel[2] = new ModelRendererTurbo(this, 0, 201, textureX, textureY); // Power pack
		ammoModel[3] = new ModelRendererTurbo(this, 302, 24, textureX, textureY); // Power light

		ammoModel[0].addShapeBox(0.917F, -2.556F, 0.667F, 13, 1, 7, 0F, 0F, -0.056F, -0.177F, -8.778F, 0F, -0.177F, -8.778F, 0F, -4.9F, 0F, -0.056F, -4.9F, 0F, -0.722F, 0F, -8.778F, -0.777F, 0F, -8.778F, -0.777F, -4.723F, 0F, -0.722F, -4.723F); // Power pack
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(0.917F, -2.333F, 0.667F, 13, 4, 7, 0F, 0F, -0.055F, 0F, -8.778F, 0F, 0F, -8.778F, 0F, -4.723F, 0F, -0.055F, -4.723F, 0F, -2.834F, 0F, -8.778F, -2.834F, 0F, -8.778F, -2.834F, -4.723F, 0F, -2.834F, -4.723F); // Power pack
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(0.917F, -1.167F, 0.667F, 13, 1, 7, 0F, 0F, 0F, 0F, -8.778F, 0F, 0F, -8.778F, 0F, -4.723F, 0F, 0F, -4.723F, 0F, -0.777F, -0.177F, -8.778F, -0.777F, -0.177F, -8.778F, -0.777F, -4.9F, 0F, -0.777F, -4.9F); // Power pack
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(3.028F, -1.861F, 2.778F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -0.792F, 0F, 0F, -0.792F, 0F, -0.722F, 0F, -4.278F, -0.722F, 0F, -4.278F, -0.722F, -0.792F, 0F, -0.722F, -0.792F); // Power light
		ammoModel[3].setRotationPoint(0F, 0F, 0F);
		ammoModel[3].glow = true;

		minigunBarrelModel = new ModelRendererTurbo[268];
		minigunBarrelModel[0] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel
		minigunBarrelModel[1] = new ModelRendererTurbo(this, 108, 0, textureX, textureY); // Barrel
		minigunBarrelModel[2] = new ModelRendererTurbo(this, 216, 0, textureX, textureY); // Barrel
		minigunBarrelModel[3] = new ModelRendererTurbo(this, 178, 184, textureX, textureY); // Barrel tip
		minigunBarrelModel[4] = new ModelRendererTurbo(this, 82, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[5] = new ModelRendererTurbo(this, 94, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[6] = new ModelRendererTurbo(this, 208, 128, textureX, textureY); // Barrel tip
		minigunBarrelModel[7] = new ModelRendererTurbo(this, 96, 138, textureX, textureY); // Barrel tip
		minigunBarrelModel[8] = new ModelRendererTurbo(this, 258, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[9] = new ModelRendererTurbo(this, 270, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[10] = new ModelRendererTurbo(this, 124, 204, textureX, textureY); // Barrel tip
		minigunBarrelModel[11] = new ModelRendererTurbo(this, 230, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[12] = new ModelRendererTurbo(this, 242, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[13] = new ModelRendererTurbo(this, 268, 215, textureX, textureY); // Barrel tip
		minigunBarrelModel[14] = new ModelRendererTurbo(this, 56, 58, textureX, textureY); // Bore
		minigunBarrelModel[15] = new ModelRendererTurbo(this, 56, 61, textureX, textureY); // Bore
		minigunBarrelModel[16] = new ModelRendererTurbo(this, 56, 64, textureX, textureY); // Bore
		minigunBarrelModel[17] = new ModelRendererTurbo(this, 0, 6, textureX, textureY); // Barrel
		minigunBarrelModel[18] = new ModelRendererTurbo(this, 108, 6, textureX, textureY); // Barrel
		minigunBarrelModel[19] = new ModelRendererTurbo(this, 216, 6, textureX, textureY); // Barrel
		minigunBarrelModel[20] = new ModelRendererTurbo(this, 106, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[21] = new ModelRendererTurbo(this, 118, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[22] = new ModelRendererTurbo(this, 194, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[23] = new ModelRendererTurbo(this, 208, 128, textureX, textureY); // Barrel tip
		minigunBarrelModel[24] = new ModelRendererTurbo(this, 280, 215, textureX, textureY); // Barrel tip
		minigunBarrelModel[25] = new ModelRendererTurbo(this, 258, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[26] = new ModelRendererTurbo(this, 206, 242, textureX, textureY); // Barrel tip
		minigunBarrelModel[27] = new ModelRendererTurbo(this, 124, 204, textureX, textureY); // Barrel tip
		minigunBarrelModel[28] = new ModelRendererTurbo(this, 82, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[29] = new ModelRendererTurbo(this, 94, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[30] = new ModelRendererTurbo(this, 106, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[31] = new ModelRendererTurbo(this, 56, 58, textureX, textureY); // Bore
		minigunBarrelModel[32] = new ModelRendererTurbo(this, 56, 61, textureX, textureY); // Bore
		minigunBarrelModel[33] = new ModelRendererTurbo(this, 56, 64, textureX, textureY); // Bore
		minigunBarrelModel[34] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel
		minigunBarrelModel[35] = new ModelRendererTurbo(this, 108, 0, textureX, textureY); // Barrel
		minigunBarrelModel[36] = new ModelRendererTurbo(this, 216, 0, textureX, textureY); // Barrel
		minigunBarrelModel[37] = new ModelRendererTurbo(this, 206, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[38] = new ModelRendererTurbo(this, 218, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[39] = new ModelRendererTurbo(this, 94, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[40] = new ModelRendererTurbo(this, 208, 128, textureX, textureY); // Barrel tip
		minigunBarrelModel[41] = new ModelRendererTurbo(this, 118, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[42] = new ModelRendererTurbo(this, 258, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[43] = new ModelRendererTurbo(this, 270, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[44] = new ModelRendererTurbo(this, 124, 204, textureX, textureY); // Barrel tip
		minigunBarrelModel[45] = new ModelRendererTurbo(this, 230, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[46] = new ModelRendererTurbo(this, 242, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[47] = new ModelRendererTurbo(this, 190, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[48] = new ModelRendererTurbo(this, 56, 58, textureX, textureY); // Bore
		minigunBarrelModel[49] = new ModelRendererTurbo(this, 56, 61, textureX, textureY); // Bore
		minigunBarrelModel[50] = new ModelRendererTurbo(this, 56, 64, textureX, textureY); // Bore
		minigunBarrelModel[51] = new ModelRendererTurbo(this, 0, 12, textureX, textureY); // Barrel
		minigunBarrelModel[52] = new ModelRendererTurbo(this, 108, 12, textureX, textureY); // Barrel
		minigunBarrelModel[53] = new ModelRendererTurbo(this, 216, 0, textureX, textureY); // Barrel
		minigunBarrelModel[54] = new ModelRendererTurbo(this, 230, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[55] = new ModelRendererTurbo(this, 318, 263, textureX, textureY); // Barrel tip
		minigunBarrelModel[56] = new ModelRendererTurbo(this, 12, 264, textureX, textureY); // Barrel tip
		minigunBarrelModel[57] = new ModelRendererTurbo(this, 208, 128, textureX, textureY); // Barrel tip
		minigunBarrelModel[58] = new ModelRendererTurbo(this, 202, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[59] = new ModelRendererTurbo(this, 258, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[60] = new ModelRendererTurbo(this, 214, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[61] = new ModelRendererTurbo(this, 124, 204, textureX, textureY); // Barrel tip
		minigunBarrelModel[62] = new ModelRendererTurbo(this, 226, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[63] = new ModelRendererTurbo(this, 242, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[64] = new ModelRendererTurbo(this, 308, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[65] = new ModelRendererTurbo(this, 56, 58, textureX, textureY); // Bore
		minigunBarrelModel[66] = new ModelRendererTurbo(this, 56, 61, textureX, textureY); // Bore
		minigunBarrelModel[67] = new ModelRendererTurbo(this, 56, 64, textureX, textureY); // Bore
		minigunBarrelModel[68] = new ModelRendererTurbo(this, 216, 12, textureX, textureY); // Barrel
		minigunBarrelModel[69] = new ModelRendererTurbo(this, 0, 18, textureX, textureY); // Barrel
		minigunBarrelModel[70] = new ModelRendererTurbo(this, 108, 18, textureX, textureY); // Barrel
		minigunBarrelModel[71] = new ModelRendererTurbo(this, 24, 264, textureX, textureY); // Barrel tip
		minigunBarrelModel[72] = new ModelRendererTurbo(this, 296, 264, textureX, textureY); // Barrel tip
		minigunBarrelModel[73] = new ModelRendererTurbo(this, 264, 265, textureX, textureY); // Barrel tip
		minigunBarrelModel[74] = new ModelRendererTurbo(this, 208, 128, textureX, textureY); // Barrel tip
		minigunBarrelModel[75] = new ModelRendererTurbo(this, 320, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[76] = new ModelRendererTurbo(this, 12, 270, textureX, textureY); // Barrel tip
		minigunBarrelModel[77] = new ModelRendererTurbo(this, 206, 242, textureX, textureY); // Barrel tip
		minigunBarrelModel[78] = new ModelRendererTurbo(this, 124, 204, textureX, textureY); // Barrel tip
		minigunBarrelModel[79] = new ModelRendererTurbo(this, 82, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[80] = new ModelRendererTurbo(this, 242, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[81] = new ModelRendererTurbo(this, 24, 270, textureX, textureY); // Barrel tip
		minigunBarrelModel[82] = new ModelRendererTurbo(this, 56, 58, textureX, textureY); // Bore
		minigunBarrelModel[83] = new ModelRendererTurbo(this, 56, 61, textureX, textureY); // Bore
		minigunBarrelModel[84] = new ModelRendererTurbo(this, 56, 64, textureX, textureY); // Bore
		minigunBarrelModel[85] = new ModelRendererTurbo(this, 0, 12, textureX, textureY); // Barrel
		minigunBarrelModel[86] = new ModelRendererTurbo(this, 108, 12, textureX, textureY); // Barrel
		minigunBarrelModel[87] = new ModelRendererTurbo(this, 216, 0, textureX, textureY); // Barrel
		minigunBarrelModel[88] = new ModelRendererTurbo(this, 276, 265, textureX, textureY); // Barrel tip
		minigunBarrelModel[89] = new ModelRendererTurbo(this, 130, 266, textureX, textureY); // Barrel tip
		minigunBarrelModel[90] = new ModelRendererTurbo(this, 142, 266, textureX, textureY); // Barrel tip
		minigunBarrelModel[91] = new ModelRendererTurbo(this, 208, 128, textureX, textureY); // Barrel tip
		minigunBarrelModel[92] = new ModelRendererTurbo(this, 70, 270, textureX, textureY); // Barrel tip
		minigunBarrelModel[93] = new ModelRendererTurbo(this, 258, 190, textureX, textureY); // Barrel tip
		minigunBarrelModel[94] = new ModelRendererTurbo(this, 214, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[95] = new ModelRendererTurbo(this, 124, 204, textureX, textureY); // Barrel tip
		minigunBarrelModel[96] = new ModelRendererTurbo(this, 226, 269, textureX, textureY); // Barrel tip
		minigunBarrelModel[97] = new ModelRendererTurbo(this, 242, 212, textureX, textureY); // Barrel tip
		minigunBarrelModel[98] = new ModelRendererTurbo(this, 288, 270, textureX, textureY); // Barrel tip
		minigunBarrelModel[99] = new ModelRendererTurbo(this, 56, 58, textureX, textureY); // Bore
		minigunBarrelModel[100] = new ModelRendererTurbo(this, 56, 61, textureX, textureY); // Bore
		minigunBarrelModel[101] = new ModelRendererTurbo(this, 56, 64, textureX, textureY); // Bore
		minigunBarrelModel[102] = new ModelRendererTurbo(this, 0, 252, textureX, textureY); // Front cup
		minigunBarrelModel[103] = new ModelRendererTurbo(this, 102, 252, textureX, textureY); // Front cup
		minigunBarrelModel[104] = new ModelRendererTurbo(this, 18, 253, textureX, textureY); // Front cup
		minigunBarrelModel[105] = new ModelRendererTurbo(this, 36, 253, textureX, textureY); // Front cup
		minigunBarrelModel[106] = new ModelRendererTurbo(this, 304, 253, textureX, textureY); // Front cup
		minigunBarrelModel[107] = new ModelRendererTurbo(this, 142, 255, textureX, textureY); // Front cup
		minigunBarrelModel[108] = new ModelRendererTurbo(this, 160, 255, textureX, textureY); // Front cup
		minigunBarrelModel[109] = new ModelRendererTurbo(this, 178, 255, textureX, textureY); // Front cup
		minigunBarrelModel[110] = new ModelRendererTurbo(this, 80, 257, textureX, textureY); // Front cup
		minigunBarrelModel[111] = new ModelRendererTurbo(this, 120, 257, textureX, textureY); // Front cup
		minigunBarrelModel[112] = new ModelRendererTurbo(this, 196, 257, textureX, textureY); // Front cup
		minigunBarrelModel[113] = new ModelRendererTurbo(this, 214, 257, textureX, textureY); // Front cup
		minigunBarrelModel[114] = new ModelRendererTurbo(this, 154, 212, textureX, textureY); // Spindle
		minigunBarrelModel[115] = new ModelRendererTurbo(this, 192, 212, textureX, textureY); // Spindle
		minigunBarrelModel[116] = new ModelRendererTurbo(this, 230, 215, textureX, textureY); // Spindle
		minigunBarrelModel[117] = new ModelRendererTurbo(this, 274, 271, textureX, textureY); // Spindle spoke
		minigunBarrelModel[118] = new ModelRendererTurbo(this, 82, 272, textureX, textureY); // Spindle spoke
		minigunBarrelModel[119] = new ModelRendererTurbo(this, 82, 272, textureX, textureY); // Spindle spoke
		minigunBarrelModel[120] = new ModelRendererTurbo(this, 322, 253, textureX, textureY); // Inner ring
		minigunBarrelModel[121] = new ModelRendererTurbo(this, 98, 258, textureX, textureY); // Inner ring
		minigunBarrelModel[122] = new ModelRendererTurbo(this, 322, 258, textureX, textureY); // Inner ring
		minigunBarrelModel[123] = new ModelRendererTurbo(this, 18, 259, textureX, textureY); // Inner ring
		minigunBarrelModel[124] = new ModelRendererTurbo(this, 32, 259, textureX, textureY); // Inner ring
		minigunBarrelModel[125] = new ModelRendererTurbo(this, 304, 259, textureX, textureY); // Inner ring
		minigunBarrelModel[126] = new ModelRendererTurbo(this, 268, 260, textureX, textureY); // Inner ring
		minigunBarrelModel[127] = new ModelRendererTurbo(this, 282, 260, textureX, textureY); // Inner ring
		minigunBarrelModel[128] = new ModelRendererTurbo(this, 138, 261, textureX, textureY); // Inner ring
		minigunBarrelModel[129] = new ModelRendererTurbo(this, 152, 261, textureX, textureY); // Inner ring
		minigunBarrelModel[130] = new ModelRendererTurbo(this, 166, 261, textureX, textureY); // Inner ring
		minigunBarrelModel[131] = new ModelRendererTurbo(this, 180, 261, textureX, textureY); // Inner ring
		minigunBarrelModel[132] = new ModelRendererTurbo(this, 144, 161, textureX, textureY); // Front plate
		minigunBarrelModel[133] = new ModelRendererTurbo(this, 64, 40, textureX, textureY); // Front plate
		minigunBarrelModel[134] = new ModelRendererTurbo(this, 122, 40, textureX, textureY); // Front plate
		minigunBarrelModel[135] = new ModelRendererTurbo(this, 180, 47, textureX, textureY); // Front plate
		minigunBarrelModel[136] = new ModelRendererTurbo(this, 0, 163, textureX, textureY); // Front plate
		minigunBarrelModel[137] = new ModelRendererTurbo(this, 154, 218, textureX, textureY); // Front plate rim
		minigunBarrelModel[138] = new ModelRendererTurbo(this, 158, 131, textureX, textureY); // Front plate rim
		minigunBarrelModel[139] = new ModelRendererTurbo(this, 0, 133, textureX, textureY); // Front plate rim
		minigunBarrelModel[140] = new ModelRendererTurbo(this, 48, 138, textureX, textureY); // Front plate rim
		minigunBarrelModel[141] = new ModelRendererTurbo(this, 190, 218, textureX, textureY); // Front plate rim
		minigunBarrelModel[142] = new ModelRendererTurbo(this, 154, 218, textureX, textureY); // Front plate rim
		minigunBarrelModel[143] = new ModelRendererTurbo(this, 158, 131, textureX, textureY); // Front plate rim
		minigunBarrelModel[144] = new ModelRendererTurbo(this, 0, 133, textureX, textureY); // Front plate rim
		minigunBarrelModel[145] = new ModelRendererTurbo(this, 48, 138, textureX, textureY); // Front plate rim
		minigunBarrelModel[146] = new ModelRendererTurbo(this, 190, 218, textureX, textureY); // Front plate rim
		minigunBarrelModel[147] = new ModelRendererTurbo(this, 64, 33, textureX, textureY); // Coil core
		minigunBarrelModel[148] = new ModelRendererTurbo(this, 0, 24, textureX, textureY); // Coil core
		minigunBarrelModel[149] = new ModelRendererTurbo(this, 68, 24, textureX, textureY); // Coil core
		minigunBarrelModel[150] = new ModelRendererTurbo(this, 136, 24, textureX, textureY); // Coil core
		minigunBarrelModel[151] = new ModelRendererTurbo(this, 128, 33, textureX, textureY); // Coil core
		minigunBarrelModel[152] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[153] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[154] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[155] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[156] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[157] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[158] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[159] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[160] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[161] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[162] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[163] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[164] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[165] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[166] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[167] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[168] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[169] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[170] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[171] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[172] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[173] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[174] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[175] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[176] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[177] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[178] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[179] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[180] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[181] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[182] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[183] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[184] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[185] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[186] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[187] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[188] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[189] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[190] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[191] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[192] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[193] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[194] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[195] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[196] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[197] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[198] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[199] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[200] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[201] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[202] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[203] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[204] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[205] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[206] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[207] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[208] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[209] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[210] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[211] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[212] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[213] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[214] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[215] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[216] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[217] = new ModelRendererTurbo(this, 268, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[218] = new ModelRendererTurbo(this, 206, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[219] = new ModelRendererTurbo(this, 228, 245, textureX, textureY); // Copper coil
		minigunBarrelModel[220] = new ModelRendererTurbo(this, 58, 246, textureX, textureY); // Copper coil
		minigunBarrelModel[221] = new ModelRendererTurbo(this, 286, 250, textureX, textureY); // Copper coil
		minigunBarrelModel[222] = new ModelRendererTurbo(this, 294, 47, textureX, textureY); // Rear plate
		minigunBarrelModel[223] = new ModelRendererTurbo(this, 224, 78, textureX, textureY); // Rear plate
		minigunBarrelModel[224] = new ModelRendererTurbo(this, 278, 78, textureX, textureY); // Rear plate
		minigunBarrelModel[225] = new ModelRendererTurbo(this, 0, 85, textureX, textureY); // Rear plate
		minigunBarrelModel[226] = new ModelRendererTurbo(this, 136, 184, textureX, textureY); // Rear plate
		minigunBarrelModel[227] = new ModelRendererTurbo(this, 268, 218, textureX, textureY); // Rear plate rim
		minigunBarrelModel[228] = new ModelRendererTurbo(this, 206, 138, textureX, textureY); // Rear plate rim
		minigunBarrelModel[229] = new ModelRendererTurbo(this, 254, 138, textureX, textureY); // Rear plate rim
		minigunBarrelModel[230] = new ModelRendererTurbo(this, 96, 141, textureX, textureY); // Rear plate rim
		minigunBarrelModel[231] = new ModelRendererTurbo(this, 226, 221, textureX, textureY); // Rear plate rim
		minigunBarrelModel[232] = new ModelRendererTurbo(this, 100, 119, textureX, textureY); // Copper bolt
		minigunBarrelModel[233] = new ModelRendererTurbo(this, 100, 122, textureX, textureY); // Copper bolt
		minigunBarrelModel[234] = new ModelRendererTurbo(this, 100, 125, textureX, textureY); // Copper bolt
		minigunBarrelModel[235] = new ModelRendererTurbo(this, 100, 119, textureX, textureY); // Copper bolt
		minigunBarrelModel[236] = new ModelRendererTurbo(this, 100, 122, textureX, textureY); // Copper bolt
		minigunBarrelModel[237] = new ModelRendererTurbo(this, 100, 125, textureX, textureY); // Copper bolt
		minigunBarrelModel[238] = new ModelRendererTurbo(this, 100, 128, textureX, textureY); // Copper bolt
		minigunBarrelModel[239] = new ModelRendererTurbo(this, 100, 131, textureX, textureY); // Copper bolt
		minigunBarrelModel[240] = new ModelRendererTurbo(this, 100, 134, textureX, textureY); // Copper bolt
		minigunBarrelModel[241] = new ModelRendererTurbo(this, 100, 128, textureX, textureY); // Copper bolt
		minigunBarrelModel[242] = new ModelRendererTurbo(this, 100, 131, textureX, textureY); // Copper bolt
		minigunBarrelModel[243] = new ModelRendererTurbo(this, 100, 134, textureX, textureY); // Copper bolt
		minigunBarrelModel[244] = new ModelRendererTurbo(this, 328, 161, textureX, textureY); // Copper bolt
		minigunBarrelModel[245] = new ModelRendererTurbo(this, 136, 171, textureX, textureY); // Copper bolt
		minigunBarrelModel[246] = new ModelRendererTurbo(this, 100, 134, textureX, textureY); // Copper bolt
		minigunBarrelModel[247] = new ModelRendererTurbo(this, 328, 161, textureX, textureY); // Copper bolt
		minigunBarrelModel[248] = new ModelRendererTurbo(this, 136, 171, textureX, textureY); // Copper bolt
		minigunBarrelModel[249] = new ModelRendererTurbo(this, 100, 134, textureX, textureY); // Copper bolt
		minigunBarrelModel[250] = new ModelRendererTurbo(this, 136, 174, textureX, textureY); // Copper bolt
		minigunBarrelModel[251] = new ModelRendererTurbo(this, 136, 177, textureX, textureY); // Copper bolt
		minigunBarrelModel[252] = new ModelRendererTurbo(this, 136, 180, textureX, textureY); // Copper bolt
		minigunBarrelModel[253] = new ModelRendererTurbo(this, 136, 174, textureX, textureY); // Copper bolt
		minigunBarrelModel[254] = new ModelRendererTurbo(this, 136, 177, textureX, textureY); // Copper bolt
		minigunBarrelModel[255] = new ModelRendererTurbo(this, 136, 180, textureX, textureY); // Copper bolt
		minigunBarrelModel[256] = new ModelRendererTurbo(this, 84, 190, textureX, textureY); // Copper bolt
		minigunBarrelModel[257] = new ModelRendererTurbo(this, 84, 193, textureX, textureY); // Copper bolt
		minigunBarrelModel[258] = new ModelRendererTurbo(this, 172, 207, textureX, textureY); // Copper bolt
		minigunBarrelModel[259] = new ModelRendererTurbo(this, 84, 190, textureX, textureY); // Copper bolt
		minigunBarrelModel[260] = new ModelRendererTurbo(this, 84, 193, textureX, textureY); // Copper bolt
		minigunBarrelModel[261] = new ModelRendererTurbo(this, 172, 207, textureX, textureY); // Copper bolt
		minigunBarrelModel[262] = new ModelRendererTurbo(this, 292, 215, textureX, textureY); // Copper bolt
		minigunBarrelModel[263] = new ModelRendererTurbo(this, 262, 221, textureX, textureY); // Copper bolt
		minigunBarrelModel[264] = new ModelRendererTurbo(this, 172, 207, textureX, textureY); // Copper bolt
		minigunBarrelModel[265] = new ModelRendererTurbo(this, 292, 215, textureX, textureY); // Copper bolt
		minigunBarrelModel[266] = new ModelRendererTurbo(this, 262, 221, textureX, textureY); // Copper bolt
		minigunBarrelModel[267] = new ModelRendererTurbo(this, 172, 207, textureX, textureY); // Copper bolt

		minigunBarrelModel[0].addShapeBox(8.75F, -1.996F, 0.722F, 50, 2, 4, 0F, 0F, 0F, -0.374F, -33.389F, 0F, -0.374F, -33.389F, 0F, -3.096F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -33.389F, -1.626F, 0F, -33.389F, -1.626F, -2.722F, 0F, -1.626F, -2.722F); // Barrel
		minigunBarrelModel[0].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[1].addShapeBox(8.75F, -1.622F, 0.722F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -33.389F, -1.471F, 0F, -33.389F, -1.471F, -2.722F, 0F, -1.471F, -2.722F); // Barrel
		minigunBarrelModel[1].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[2].addShapeBox(8.75F, -1.093F, 0.722F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.626F, -0.374F, -33.389F, -1.626F, -0.374F, -33.389F, -1.626F, -3.096F, 0F, -1.626F, -3.096F); // Barrel
		minigunBarrelModel[2].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[3].addShapeBox(25.306F, -1.996F, 0.722F, 2, 2, 4, 0F, 0F, 0F, -0.374F, -1.5F, -0.111F, -0.42F, -1.5F, -0.111F, -3.142F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -1.5F, -1.58F, -0.111F, -1.5F, -1.58F, -2.833F, 0F, -1.626F, -2.722F); // Barrel tip
		minigunBarrelModel[3].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[4].addShapeBox(25.306F, -1.622F, 0.722F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.5F, -0.046F, -0.111F, -1.5F, -0.046F, -2.833F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -1.5F, -1.517F, -0.111F, -1.5F, -1.517F, -2.833F, 0F, -1.471F, -2.722F); // Barrel tip
		minigunBarrelModel[4].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[5].addShapeBox(25.306F, -1.139F, 0.722F, 2, 2, 4, 0F, 0F, -0.046F, 0F, -1.5F, 0F, -0.111F, -1.5F, 0F, -2.833F, 0F, -0.046F, -2.722F, 0F, -1.58F, -0.374F, -1.5F, -1.691F, -0.42F, -1.5F, -1.691F, -3.142F, 0F, -1.58F, -3.096F); // Barrel tip
		minigunBarrelModel[5].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[6].addShapeBox(25.75F, -1.858F, 1.154F, 4, 1, 2, 0F, 0F, 0F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.777F, -0.092F, -2.667F, -0.777F, -0.092F, -2.667F, -0.777F, -1.678F, 0F, -0.777F, -1.678F); // Barrel tip
		minigunBarrelModel[6].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[7].addShapeBox(25.75F, -1.858F, 1.476F, 4, 1, 2, 0F, 0F, 0F, -0.092F, -2.667F, 0F, -0.092F, -2.667F, -0.293F, -1.615F, 0F, -0.293F, -1.615F, 0F, -0.777F, 0F, -2.667F, -0.777F, 0F, -2.667F, -0.615F, -1.837F, 0F, -0.615F, -1.837F); // Barrel tip
		minigunBarrelModel[7].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[8].addShapeBox(25.75F, -1.565F, 1.639F, 4, 1, 2, 0F, 0F, 0F, -0.222F, -2.667F, 0F, -0.222F, -2.667F, -0.415F, -1.778F, 0F, -0.415F, -1.778F, 0F, -0.908F, 0F, -2.667F, -0.908F, 0F, -2.667F, -0.677F, -2F, 0F, -0.677F, -2F); // Barrel tip
		minigunBarrelModel[8].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[9].addShapeBox(25.75F, -1.242F, 1.476F, 4, 1, 2, 0F, 0F, -0.092F, -0.385F, -2.667F, -0.092F, -0.385F, -2.667F, -0.384F, -1.908F, 0F, -0.384F, -1.908F, 0F, -1F, -0.163F, -2.667F, -1F, -0.163F, -2.667F, -0.838F, -2F, 0F, -0.838F, -2F); // Barrel tip
		minigunBarrelModel[9].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[10].addShapeBox(25.75F, -1.08F, 1.154F, 4, 1, 2, 0F, 0F, -0.222F, -0.414F, -2.667F, -0.222F, -0.414F, -2.667F, -0.222F, -2F, 0F, -0.222F, -2F, 0F, -1F, -0.322F, -2.667F, -1F, -0.322F, -2.667F, -1F, -1.908F, 0F, -1F, -1.908F); // Barrel tip
		minigunBarrelModel[10].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[11].addShapeBox(25.75F, -1.242F, 0.861F, 4, 1, 2, 0F, 0F, -0.384F, -0.293F, -2.667F, -0.384F, -0.293F, -2.667F, -0.092F, -2F, 0F, -0.092F, -2F, 0F, -0.838F, -0.385F, -2.667F, -0.838F, -0.385F, -2.667F, -1F, -1.778F, 0F, -1F, -1.778F); // Barrel tip
		minigunBarrelModel[11].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[12].addShapeBox(25.75F, -1.565F, 0.861F, 4, 1, 2, 0F, 0F, -0.415F, 0F, -2.667F, -0.415F, 0F, -2.667F, 0F, -2F, 0F, 0F, -2F, 0F, -0.677F, -0.222F, -2.667F, -0.677F, -0.222F, -2.667F, -0.908F, -1.778F, 0F, -0.908F, -1.778F); // Barrel tip
		minigunBarrelModel[12].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[13].addShapeBox(25.75F, -1.858F, 0.861F, 4, 1, 2, 0F, 0F, -0.293F, 0F, -2.667F, -0.293F, 0F, -2.667F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.615F, -0.222F, -2.667F, -0.615F, -0.222F, -2.667F, -0.777F, -1.615F, 0F, -0.777F, -1.615F); // Barrel tip
		minigunBarrelModel[13].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[14].addShapeBox(25.806F, -1.663F, 1.056F, 1, 1, 2, 0F, 0F, 0F, -0.179F, -0.889F, 0F, -0.179F, -0.889F, 0F, -1.568F, 0F, 0F, -1.568F, 0F, -0.821F, 0F, -0.889F, -0.821F, 0F, -0.889F, -0.821F, -1.389F, 0F, -0.821F, -1.389F); // Bore
		minigunBarrelModel[14].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[15].addShapeBox(25.806F, -1.484F, 1.056F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.747F, 0F, -0.889F, -0.747F, 0F, -0.889F, -0.747F, -1.389F, 0F, -0.747F, -1.389F); // Bore
		minigunBarrelModel[15].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[16].addShapeBox(25.806F, -1.231F, 1.056F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.821F, -0.179F, -0.889F, -0.821F, -0.179F, -0.889F, -0.821F, -1.568F, 0F, -0.821F, -1.568F); // Bore
		minigunBarrelModel[16].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[17].addShapeBox(8.75F, 0.361F, 2.083F, 50, 2, 4, 0F, 0F, 0F, -0.375F, -33.389F, 0F, -0.375F, -33.389F, 0F, -3.096F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -33.389F, -1.626F, 0F, -33.389F, -1.626F, -2.722F, 0F, -1.626F, -2.722F); // Barrel
		minigunBarrelModel[17].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[18].addShapeBox(8.75F, 0.735F, 2.083F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.47F, 0F, -33.389F, -1.47F, 0F, -33.389F, -1.47F, -2.722F, 0F, -1.47F, -2.722F); // Barrel
		minigunBarrelModel[18].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[19].addShapeBox(8.75F, 1.265F, 2.083F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.626F, -0.375F, -33.389F, -1.626F, -0.375F, -33.389F, -1.626F, -3.096F, 0F, -1.626F, -3.096F); // Barrel
		minigunBarrelModel[19].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[20].addShapeBox(25.306F, 0.361F, 2.083F, 2, 2, 4, 0F, 0F, 0F, -0.375F, -1.5F, -0.111F, -0.421F, -1.5F, -0.111F, -3.142F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -1.5F, -1.58F, -0.111F, -1.5F, -1.58F, -2.833F, 0F, -1.626F, -2.722F); // Barrel tip
		minigunBarrelModel[20].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[21].addShapeBox(25.306F, 0.735F, 2.083F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.5F, -0.046F, -0.111F, -1.5F, -0.046F, -2.833F, 0F, 0F, -2.722F, 0F, -1.47F, 0F, -1.5F, -1.516F, -0.111F, -1.5F, -1.516F, -2.833F, 0F, -1.47F, -2.722F); // Barrel tip
		minigunBarrelModel[21].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[22].addShapeBox(25.306F, 1.219F, 2.083F, 2, 2, 4, 0F, 0F, -0.046F, 0F, -1.5F, 0F, -0.111F, -1.5F, 0F, -2.833F, 0F, -0.046F, -2.722F, 0F, -1.58F, -0.375F, -1.5F, -1.691F, -0.421F, -1.5F, -1.691F, -3.142F, 0F, -1.58F, -3.096F); // Barrel tip
		minigunBarrelModel[22].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[23].addShapeBox(25.75F, 0.5F, 2.515F, 4, 1, 2, 0F, 0F, 0F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.778F, -0.092F, -2.667F, -0.778F, -0.092F, -2.667F, -0.778F, -1.678F, 0F, -0.778F, -1.678F); // Barrel tip
		minigunBarrelModel[23].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[24].addShapeBox(25.75F, 0.5F, 2.837F, 4, 1, 2, 0F, 0F, 0F, -0.092F, -2.667F, 0F, -0.092F, -2.667F, -0.293F, -1.615F, 0F, -0.293F, -1.615F, 0F, -0.778F, 0F, -2.667F, -0.778F, 0F, -2.667F, -0.615F, -1.837F, 0F, -0.615F, -1.837F); // Barrel tip
		minigunBarrelModel[24].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[25].addShapeBox(25.75F, 0.793F, 3F, 4, 1, 2, 0F, 0F, 0F, -0.222F, -2.667F, 0F, -0.222F, -2.667F, -0.414F, -1.778F, 0F, -0.414F, -1.778F, 0F, -0.908F, 0F, -2.667F, -0.908F, 0F, -2.667F, -0.678F, -2F, 0F, -0.678F, -2F); // Barrel tip
		minigunBarrelModel[25].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[26].addShapeBox(25.75F, 1.115F, 2.837F, 4, 1, 2, 0F, 0F, -0.092F, -0.385F, -2.667F, -0.092F, -0.385F, -2.667F, -0.385F, -1.908F, 0F, -0.385F, -1.908F, 0F, -1F, -0.163F, -2.667F, -1F, -0.163F, -2.667F, -0.837F, -2F, 0F, -0.837F, -2F); // Barrel tip
		minigunBarrelModel[26].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[27].addShapeBox(25.75F, 1.278F, 2.515F, 4, 1, 2, 0F, 0F, -0.222F, -0.414F, -2.667F, -0.222F, -0.414F, -2.667F, -0.222F, -2F, 0F, -0.222F, -2F, 0F, -1F, -0.322F, -2.667F, -1F, -0.322F, -2.667F, -1F, -1.908F, 0F, -1F, -1.908F); // Barrel tip
		minigunBarrelModel[27].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[28].addShapeBox(25.75F, 1.115F, 2.222F, 4, 1, 2, 0F, 0F, -0.385F, -0.293F, -2.667F, -0.385F, -0.293F, -2.667F, -0.092F, -2F, 0F, -0.092F, -2F, 0F, -0.837F, -0.385F, -2.667F, -0.837F, -0.385F, -2.667F, -1F, -1.778F, 0F, -1F, -1.778F); // Barrel tip
		minigunBarrelModel[28].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[29].addShapeBox(25.75F, 0.793F, 2.222F, 4, 1, 2, 0F, 0F, -0.414F, 0F, -2.667F, -0.414F, 0F, -2.667F, 0F, -2F, 0F, 0F, -2F, 0F, -0.678F, -0.222F, -2.667F, -0.678F, -0.222F, -2.667F, -0.908F, -1.778F, 0F, -0.908F, -1.778F); // Barrel tip
		minigunBarrelModel[29].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[30].addShapeBox(25.75F, 0.5F, 2.222F, 4, 1, 2, 0F, 0F, -0.293F, 0F, -2.667F, -0.293F, 0F, -2.667F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.615F, -0.222F, -2.667F, -0.615F, -0.222F, -2.667F, -0.778F, -1.615F, 0F, -0.778F, -1.615F); // Barrel tip
		minigunBarrelModel[30].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[31].addShapeBox(25.806F, 0.694F, 2.417F, 1, 1, 2, 0F, 0F, 0F, -0.179F, -0.889F, 0F, -0.179F, -0.889F, 0F, -1.568F, 0F, 0F, -1.568F, 0F, -0.821F, 0F, -0.889F, -0.821F, 0F, -0.889F, -0.821F, -1.389F, 0F, -0.821F, -1.389F); // Bore
		minigunBarrelModel[31].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[32].addShapeBox(25.806F, 0.873F, 2.417F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.746F, 0F, -0.889F, -0.746F, 0F, -0.889F, -0.746F, -1.389F, 0F, -0.746F, -1.389F); // Bore
		minigunBarrelModel[32].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[33].addShapeBox(25.806F, 1.127F, 2.417F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.821F, -0.179F, -0.889F, -0.821F, -0.179F, -0.889F, -0.821F, -1.568F, 0F, -0.821F, -1.568F); // Bore
		minigunBarrelModel[33].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[34].addShapeBox(8.75F, 2.719F, 0.722F, 50, 2, 4, 0F, 0F, 0F, -0.374F, -33.389F, 0F, -0.374F, -33.389F, 0F, -3.096F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -33.389F, -1.626F, 0F, -33.389F, -1.626F, -2.722F, 0F, -1.626F, -2.722F); // Barrel
		minigunBarrelModel[34].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[35].addShapeBox(8.75F, 3.093F, 0.722F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -33.389F, -1.471F, 0F, -33.389F, -1.471F, -2.722F, 0F, -1.471F, -2.722F); // Barrel
		minigunBarrelModel[35].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[36].addShapeBox(8.75F, 3.622F, 0.722F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.626F, -0.374F, -33.389F, -1.626F, -0.374F, -33.389F, -1.626F, -3.096F, 0F, -1.626F, -3.096F); // Barrel
		minigunBarrelModel[36].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[37].addShapeBox(25.306F, 2.719F, 0.722F, 2, 2, 4, 0F, 0F, 0F, -0.374F, -1.5F, -0.111F, -0.42F, -1.5F, -0.111F, -3.142F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -1.5F, -1.58F, -0.111F, -1.5F, -1.58F, -2.833F, 0F, -1.626F, -2.722F); // Barrel tip
		minigunBarrelModel[37].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[38].addShapeBox(25.306F, 3.093F, 0.722F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.5F, -0.046F, -0.111F, -1.5F, -0.046F, -2.833F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -1.5F, -1.517F, -0.111F, -1.5F, -1.517F, -2.833F, 0F, -1.471F, -2.722F); // Barrel tip
		minigunBarrelModel[38].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[39].addShapeBox(25.306F, 3.576F, 0.722F, 2, 2, 4, 0F, 0F, -0.046F, 0F, -1.5F, 0F, -0.111F, -1.5F, 0F, -2.833F, 0F, -0.046F, -2.722F, 0F, -1.58F, -0.374F, -1.5F, -1.691F, -0.42F, -1.5F, -1.691F, -3.142F, 0F, -1.58F, -3.096F); // Barrel tip
		minigunBarrelModel[39].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[40].addShapeBox(25.75F, 2.858F, 1.154F, 4, 1, 2, 0F, 0F, 0F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.778F, -0.092F, -2.667F, -0.778F, -0.092F, -2.667F, -0.778F, -1.678F, 0F, -0.778F, -1.678F); // Barrel tip
		minigunBarrelModel[40].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[41].addShapeBox(25.75F, 2.858F, 1.476F, 4, 1, 2, 0F, 0F, 0F, -0.092F, -2.667F, 0F, -0.092F, -2.667F, -0.292F, -1.615F, 0F, -0.292F, -1.615F, 0F, -0.778F, 0F, -2.667F, -0.778F, 0F, -2.667F, -0.616F, -1.837F, 0F, -0.616F, -1.837F); // Barrel tip
		minigunBarrelModel[41].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[42].addShapeBox(25.75F, 3.15F, 1.639F, 4, 1, 2, 0F, 0F, 0F, -0.222F, -2.667F, 0F, -0.222F, -2.667F, -0.415F, -1.778F, 0F, -0.415F, -1.778F, 0F, -0.908F, 0F, -2.667F, -0.908F, 0F, -2.667F, -0.677F, -2F, 0F, -0.677F, -2F); // Barrel tip
		minigunBarrelModel[42].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[43].addShapeBox(25.75F, 3.473F, 1.476F, 4, 1, 2, 0F, 0F, -0.092F, -0.385F, -2.667F, -0.092F, -0.385F, -2.667F, -0.385F, -1.908F, 0F, -0.385F, -1.908F, 0F, -1F, -0.163F, -2.667F, -1F, -0.163F, -2.667F, -0.838F, -2F, 0F, -0.838F, -2F); // Barrel tip
		minigunBarrelModel[43].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[44].addShapeBox(25.75F, 3.635F, 1.154F, 4, 1, 2, 0F, 0F, -0.223F, -0.414F, -2.667F, -0.223F, -0.414F, -2.667F, -0.223F, -2F, 0F, -0.223F, -2F, 0F, -1F, -0.322F, -2.667F, -1F, -0.322F, -2.667F, -1F, -1.908F, 0F, -1F, -1.908F); // Barrel tip
		minigunBarrelModel[44].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[45].addShapeBox(25.75F, 3.473F, 0.861F, 4, 1, 2, 0F, 0F, -0.385F, -0.293F, -2.667F, -0.385F, -0.293F, -2.667F, -0.092F, -2F, 0F, -0.092F, -2F, 0F, -0.838F, -0.385F, -2.667F, -0.838F, -0.385F, -2.667F, -1F, -1.778F, 0F, -1F, -1.778F); // Barrel tip
		minigunBarrelModel[45].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[46].addShapeBox(25.75F, 3.15F, 0.861F, 4, 1, 2, 0F, 0F, -0.415F, 0F, -2.667F, -0.415F, 0F, -2.667F, 0F, -2F, 0F, 0F, -2F, 0F, -0.677F, -0.222F, -2.667F, -0.677F, -0.222F, -2.667F, -0.908F, -1.778F, 0F, -0.908F, -1.778F); // Barrel tip
		minigunBarrelModel[46].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[47].addShapeBox(25.75F, 2.858F, 0.861F, 4, 1, 2, 0F, 0F, -0.292F, 0F, -2.667F, -0.292F, 0F, -2.667F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.616F, -0.222F, -2.667F, -0.616F, -0.222F, -2.667F, -0.778F, -1.615F, 0F, -0.778F, -1.615F); // Barrel tip
		minigunBarrelModel[47].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[48].addShapeBox(25.806F, 3.052F, 1.056F, 1, 1, 2, 0F, 0F, 0F, -0.179F, -0.889F, 0F, -0.179F, -0.889F, 0F, -1.568F, 0F, 0F, -1.568F, 0F, -0.821F, 0F, -0.889F, -0.821F, 0F, -0.889F, -0.821F, -1.389F, 0F, -0.821F, -1.389F); // Bore
		minigunBarrelModel[48].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[49].addShapeBox(25.806F, 3.231F, 1.056F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.747F, 0F, -0.889F, -0.747F, 0F, -0.889F, -0.747F, -1.389F, 0F, -0.747F, -1.389F); // Bore
		minigunBarrelModel[49].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[50].addShapeBox(25.806F, 3.484F, 1.056F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.821F, -0.179F, -0.889F, -0.821F, -0.179F, -0.889F, -0.821F, -1.568F, 0F, -0.821F, -1.568F); // Bore
		minigunBarrelModel[50].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[51].addShapeBox(8.75F, 2.719F, -2F, 50, 2, 4, 0F, 0F, 0F, -0.374F, -33.389F, 0F, -0.374F, -33.389F, 0F, -3.096F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -33.389F, -1.626F, 0F, -33.389F, -1.626F, -2.722F, 0F, -1.626F, -2.722F); // Barrel
		minigunBarrelModel[51].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[52].addShapeBox(8.75F, 3.093F, -2F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -33.389F, -1.471F, 0F, -33.389F, -1.471F, -2.722F, 0F, -1.471F, -2.722F); // Barrel
		minigunBarrelModel[52].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[53].addShapeBox(8.75F, 3.622F, -2F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.626F, -0.374F, -33.389F, -1.626F, -0.374F, -33.389F, -1.626F, -3.096F, 0F, -1.626F, -3.096F); // Barrel
		minigunBarrelModel[53].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[54].addShapeBox(25.306F, 2.719F, -2F, 2, 2, 4, 0F, 0F, 0F, -0.374F, -1.5F, -0.111F, -0.42F, -1.5F, -0.111F, -3.142F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -1.5F, -1.58F, -0.111F, -1.5F, -1.58F, -2.833F, 0F, -1.626F, -2.722F); // Barrel tip
		minigunBarrelModel[54].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[55].addShapeBox(25.306F, 3.093F, -2F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.5F, -0.046F, -0.111F, -1.5F, -0.046F, -2.833F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -1.5F, -1.517F, -0.111F, -1.5F, -1.517F, -2.833F, 0F, -1.471F, -2.722F); // Barrel tip
		minigunBarrelModel[55].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[56].addShapeBox(25.306F, 3.576F, -2F, 2, 2, 4, 0F, 0F, -0.046F, 0F, -1.5F, 0F, -0.111F, -1.5F, 0F, -2.833F, 0F, -0.046F, -2.722F, 0F, -1.58F, -0.374F, -1.5F, -1.691F, -0.42F, -1.5F, -1.691F, -3.142F, 0F, -1.58F, -3.096F); // Barrel tip
		minigunBarrelModel[56].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[57].addShapeBox(25.75F, 2.858F, -1.568F, 4, 1, 2, 0F, 0F, 0F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.778F, -0.092F, -2.667F, -0.778F, -0.092F, -2.667F, -0.778F, -1.678F, 0F, -0.778F, -1.678F); // Barrel tip
		minigunBarrelModel[57].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[58].addShapeBox(25.75F, 2.858F, -1.246F, 4, 1, 2, 0F, 0F, 0F, -0.092F, -2.667F, 0F, -0.092F, -2.667F, -0.292F, -1.615F, 0F, -0.292F, -1.615F, 0F, -0.778F, 0F, -2.667F, -0.778F, 0F, -2.667F, -0.616F, -1.837F, 0F, -0.616F, -1.837F); // Barrel tip
		minigunBarrelModel[58].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[59].addShapeBox(25.75F, 3.15F, -1.083F, 4, 1, 2, 0F, 0F, 0F, -0.222F, -2.667F, 0F, -0.222F, -2.667F, -0.415F, -1.778F, 0F, -0.415F, -1.778F, 0F, -0.908F, 0F, -2.667F, -0.908F, 0F, -2.667F, -0.677F, -2F, 0F, -0.677F, -2F); // Barrel tip
		minigunBarrelModel[59].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[60].addShapeBox(25.75F, 3.473F, -1.246F, 4, 1, 2, 0F, 0F, -0.092F, -0.385F, -2.667F, -0.092F, -0.385F, -2.667F, -0.385F, -1.908F, 0F, -0.385F, -1.908F, 0F, -1F, -0.163F, -2.667F, -1F, -0.163F, -2.667F, -0.838F, -2F, 0F, -0.838F, -2F); // Barrel tip
		minigunBarrelModel[60].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[61].addShapeBox(25.75F, 3.635F, -1.568F, 4, 1, 2, 0F, 0F, -0.223F, -0.414F, -2.667F, -0.223F, -0.414F, -2.667F, -0.223F, -2F, 0F, -0.223F, -2F, 0F, -1F, -0.322F, -2.667F, -1F, -0.322F, -2.667F, -1F, -1.908F, 0F, -1F, -1.908F); // Barrel tip
		minigunBarrelModel[61].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[62].addShapeBox(25.75F, 3.473F, -1.861F, 4, 1, 2, 0F, 0F, -0.385F, -0.293F, -2.667F, -0.385F, -0.293F, -2.667F, -0.092F, -2F, 0F, -0.092F, -2F, 0F, -0.838F, -0.385F, -2.667F, -0.838F, -0.385F, -2.667F, -1F, -1.778F, 0F, -1F, -1.778F); // Barrel tip
		minigunBarrelModel[62].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[63].addShapeBox(25.75F, 3.15F, -1.861F, 4, 1, 2, 0F, 0F, -0.415F, 0F, -2.667F, -0.415F, 0F, -2.667F, 0F, -2F, 0F, 0F, -2F, 0F, -0.677F, -0.222F, -2.667F, -0.677F, -0.222F, -2.667F, -0.908F, -1.778F, 0F, -0.908F, -1.778F); // Barrel tip
		minigunBarrelModel[63].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[64].addShapeBox(25.75F, 2.858F, -1.861F, 4, 1, 2, 0F, 0F, -0.292F, 0F, -2.667F, -0.292F, 0F, -2.667F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.616F, -0.222F, -2.667F, -0.616F, -0.222F, -2.667F, -0.778F, -1.615F, 0F, -0.778F, -1.615F); // Barrel tip
		minigunBarrelModel[64].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[65].addShapeBox(25.806F, 3.052F, -1.667F, 1, 1, 2, 0F, 0F, 0F, -0.179F, -0.889F, 0F, -0.179F, -0.889F, 0F, -1.568F, 0F, 0F, -1.568F, 0F, -0.821F, 0F, -0.889F, -0.821F, 0F, -0.889F, -0.821F, -1.389F, 0F, -0.821F, -1.389F); // Bore
		minigunBarrelModel[65].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[66].addShapeBox(25.806F, 3.231F, -1.667F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.747F, 0F, -0.889F, -0.747F, 0F, -0.889F, -0.747F, -1.389F, 0F, -0.747F, -1.389F); // Bore
		minigunBarrelModel[66].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[67].addShapeBox(25.806F, 3.484F, -1.667F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.821F, -0.179F, -0.889F, -0.821F, -0.179F, -0.889F, -0.821F, -1.568F, 0F, -0.821F, -1.568F); // Bore
		minigunBarrelModel[67].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[68].addShapeBox(8.75F, 0.361F, -3.361F, 50, 2, 4, 0F, 0F, 0F, -0.374F, -33.389F, 0F, -0.374F, -33.389F, 0F, -3.097F, 0F, 0F, -3.097F, 0F, -1.626F, 0F, -33.389F, -1.626F, 0F, -33.389F, -1.626F, -2.722F, 0F, -1.626F, -2.722F); // Barrel
		minigunBarrelModel[68].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[69].addShapeBox(8.75F, 0.735F, -3.361F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.47F, 0F, -33.389F, -1.47F, 0F, -33.389F, -1.47F, -2.722F, 0F, -1.47F, -2.722F); // Barrel
		minigunBarrelModel[69].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[70].addShapeBox(8.75F, 1.265F, -3.361F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.626F, -0.374F, -33.389F, -1.626F, -0.374F, -33.389F, -1.626F, -3.097F, 0F, -1.626F, -3.097F); // Barrel
		minigunBarrelModel[70].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[71].addShapeBox(25.306F, 0.361F, -3.361F, 2, 2, 4, 0F, 0F, 0F, -0.374F, -1.5F, -0.111F, -0.42F, -1.5F, -0.111F, -3.143F, 0F, 0F, -3.097F, 0F, -1.626F, 0F, -1.5F, -1.58F, -0.111F, -1.5F, -1.58F, -2.833F, 0F, -1.626F, -2.722F); // Barrel tip
		minigunBarrelModel[71].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[72].addShapeBox(25.306F, 0.735F, -3.361F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.5F, -0.046F, -0.111F, -1.5F, -0.046F, -2.833F, 0F, 0F, -2.722F, 0F, -1.47F, 0F, -1.5F, -1.516F, -0.111F, -1.5F, -1.516F, -2.833F, 0F, -1.47F, -2.722F); // Barrel tip
		minigunBarrelModel[72].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[73].addShapeBox(25.306F, 1.219F, -3.361F, 2, 2, 4, 0F, 0F, -0.046F, 0F, -1.5F, 0F, -0.111F, -1.5F, 0F, -2.833F, 0F, -0.046F, -2.722F, 0F, -1.58F, -0.374F, -1.5F, -1.691F, -0.42F, -1.5F, -1.691F, -3.143F, 0F, -1.58F, -3.097F); // Barrel tip
		minigunBarrelModel[73].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[74].addShapeBox(25.75F, 0.5F, -2.929F, 4, 1, 2, 0F, 0F, 0F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.778F, -0.092F, -2.667F, -0.778F, -0.092F, -2.667F, -0.778F, -1.678F, 0F, -0.778F, -1.678F); // Barrel tip
		minigunBarrelModel[74].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[75].addShapeBox(25.75F, 0.5F, -2.607F, 4, 1, 2, 0F, 0F, 0F, -0.092F, -2.667F, 0F, -0.092F, -2.667F, -0.293F, -1.615F, 0F, -0.293F, -1.615F, 0F, -0.778F, 0F, -2.667F, -0.778F, 0F, -2.667F, -0.615F, -1.837F, 0F, -0.615F, -1.837F); // Barrel tip
		minigunBarrelModel[75].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[76].addShapeBox(25.75F, 0.793F, -2.444F, 4, 1, 2, 0F, 0F, 0F, -0.222F, -2.667F, 0F, -0.222F, -2.667F, -0.414F, -1.778F, 0F, -0.414F, -1.778F, 0F, -0.908F, 0F, -2.667F, -0.908F, 0F, -2.667F, -0.678F, -2F, 0F, -0.678F, -2F); // Barrel tip
		minigunBarrelModel[76].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[77].addShapeBox(25.75F, 1.115F, -2.607F, 4, 1, 2, 0F, 0F, -0.092F, -0.385F, -2.667F, -0.092F, -0.385F, -2.667F, -0.385F, -1.908F, 0F, -0.385F, -1.908F, 0F, -1F, -0.163F, -2.667F, -1F, -0.163F, -2.667F, -0.837F, -2F, 0F, -0.837F, -2F); // Barrel tip
		minigunBarrelModel[77].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[78].addShapeBox(25.75F, 1.278F, -2.929F, 4, 1, 2, 0F, 0F, -0.222F, -0.414F, -2.667F, -0.222F, -0.414F, -2.667F, -0.222F, -2F, 0F, -0.222F, -2F, 0F, -1F, -0.322F, -2.667F, -1F, -0.322F, -2.667F, -1F, -1.908F, 0F, -1F, -1.908F); // Barrel tip
		minigunBarrelModel[78].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[79].addShapeBox(25.75F, 1.115F, -3.222F, 4, 1, 2, 0F, 0F, -0.385F, -0.293F, -2.667F, -0.385F, -0.293F, -2.667F, -0.092F, -2F, 0F, -0.092F, -2F, 0F, -0.837F, -0.385F, -2.667F, -0.837F, -0.385F, -2.667F, -1F, -1.778F, 0F, -1F, -1.778F); // Barrel tip
		minigunBarrelModel[79].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[80].addShapeBox(25.75F, 0.793F, -3.222F, 4, 1, 2, 0F, 0F, -0.414F, 0F, -2.667F, -0.414F, 0F, -2.667F, 0F, -2F, 0F, 0F, -2F, 0F, -0.678F, -0.222F, -2.667F, -0.678F, -0.222F, -2.667F, -0.908F, -1.778F, 0F, -0.908F, -1.778F); // Barrel tip
		minigunBarrelModel[80].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[81].addShapeBox(25.75F, 0.5F, -3.222F, 4, 1, 2, 0F, 0F, -0.293F, 0F, -2.667F, -0.293F, 0F, -2.667F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.615F, -0.222F, -2.667F, -0.615F, -0.222F, -2.667F, -0.778F, -1.615F, 0F, -0.778F, -1.615F); // Barrel tip
		minigunBarrelModel[81].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[82].addShapeBox(25.806F, 0.694F, -3.028F, 1, 1, 2, 0F, 0F, 0F, -0.179F, -0.889F, 0F, -0.179F, -0.889F, 0F, -1.568F, 0F, 0F, -1.568F, 0F, -0.821F, 0F, -0.889F, -0.821F, 0F, -0.889F, -0.821F, -1.389F, 0F, -0.821F, -1.389F); // Bore
		minigunBarrelModel[82].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[83].addShapeBox(25.806F, 0.873F, -3.028F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.746F, 0F, -0.889F, -0.746F, 0F, -0.889F, -0.746F, -1.389F, 0F, -0.746F, -1.389F); // Bore
		minigunBarrelModel[83].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[84].addShapeBox(25.806F, 1.127F, -3.028F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.821F, -0.179F, -0.889F, -0.821F, -0.179F, -0.889F, -0.821F, -1.568F, 0F, -0.821F, -1.568F); // Bore
		minigunBarrelModel[84].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[85].addShapeBox(8.75F, -1.996F, -2F, 50, 2, 4, 0F, 0F, 0F, -0.374F, -33.389F, 0F, -0.374F, -33.389F, 0F, -3.096F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -33.389F, -1.626F, 0F, -33.389F, -1.626F, -2.722F, 0F, -1.626F, -2.722F); // Barrel
		minigunBarrelModel[85].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[86].addShapeBox(8.75F, -1.622F, -2F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -33.389F, -1.471F, 0F, -33.389F, -1.471F, -2.722F, 0F, -1.471F, -2.722F); // Barrel
		minigunBarrelModel[86].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[87].addShapeBox(8.75F, -1.093F, -2F, 50, 2, 4, 0F, 0F, 0F, 0F, -33.389F, 0F, 0F, -33.389F, 0F, -2.722F, 0F, 0F, -2.722F, 0F, -1.626F, -0.374F, -33.389F, -1.626F, -0.374F, -33.389F, -1.626F, -3.096F, 0F, -1.626F, -3.096F); // Barrel
		minigunBarrelModel[87].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[88].addShapeBox(25.306F, -1.996F, -2F, 2, 2, 4, 0F, 0F, 0F, -0.374F, -1.5F, -0.111F, -0.42F, -1.5F, -0.111F, -3.142F, 0F, 0F, -3.096F, 0F, -1.626F, 0F, -1.5F, -1.58F, -0.111F, -1.5F, -1.58F, -2.833F, 0F, -1.626F, -2.722F); // Barrel tip
		minigunBarrelModel[88].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[89].addShapeBox(25.306F, -1.622F, -2F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.5F, -0.046F, -0.111F, -1.5F, -0.046F, -2.833F, 0F, 0F, -2.722F, 0F, -1.471F, 0F, -1.5F, -1.517F, -0.111F, -1.5F, -1.517F, -2.833F, 0F, -1.471F, -2.722F); // Barrel tip
		minigunBarrelModel[89].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[90].addShapeBox(25.306F, -1.139F, -2F, 2, 2, 4, 0F, 0F, -0.046F, 0F, -1.5F, 0F, -0.111F, -1.5F, 0F, -2.833F, 0F, -0.046F, -2.722F, 0F, -1.58F, -0.374F, -1.5F, -1.691F, -0.42F, -1.5F, -1.691F, -3.142F, 0F, -1.58F, -3.096F); // Barrel tip
		minigunBarrelModel[90].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[91].addShapeBox(25.75F, -1.858F, -1.568F, 4, 1, 2, 0F, 0F, 0F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.777F, -0.092F, -2.667F, -0.777F, -0.092F, -2.667F, -0.777F, -1.678F, 0F, -0.777F, -1.678F); // Barrel tip
		minigunBarrelModel[91].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[92].addShapeBox(25.75F, -1.858F, -1.246F, 4, 1, 2, 0F, 0F, 0F, -0.092F, -2.667F, 0F, -0.092F, -2.667F, -0.293F, -1.615F, 0F, -0.293F, -1.615F, 0F, -0.777F, 0F, -2.667F, -0.777F, 0F, -2.667F, -0.615F, -1.837F, 0F, -0.615F, -1.837F); // Barrel tip
		minigunBarrelModel[92].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[93].addShapeBox(25.75F, -1.565F, -1.083F, 4, 1, 2, 0F, 0F, 0F, -0.222F, -2.667F, 0F, -0.222F, -2.667F, -0.415F, -1.778F, 0F, -0.415F, -1.778F, 0F, -0.908F, 0F, -2.667F, -0.908F, 0F, -2.667F, -0.677F, -2F, 0F, -0.677F, -2F); // Barrel tip
		minigunBarrelModel[93].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[94].addShapeBox(25.75F, -1.242F, -1.246F, 4, 1, 2, 0F, 0F, -0.092F, -0.385F, -2.667F, -0.092F, -0.385F, -2.667F, -0.384F, -1.908F, 0F, -0.384F, -1.908F, 0F, -1F, -0.163F, -2.667F, -1F, -0.163F, -2.667F, -0.838F, -2F, 0F, -0.838F, -2F); // Barrel tip
		minigunBarrelModel[94].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[95].addShapeBox(25.75F, -1.08F, -1.568F, 4, 1, 2, 0F, 0F, -0.222F, -0.414F, -2.667F, -0.222F, -0.414F, -2.667F, -0.222F, -2F, 0F, -0.222F, -2F, 0F, -1F, -0.322F, -2.667F, -1F, -0.322F, -2.667F, -1F, -1.908F, 0F, -1F, -1.908F); // Barrel tip
		minigunBarrelModel[95].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[96].addShapeBox(25.75F, -1.242F, -1.861F, 4, 1, 2, 0F, 0F, -0.384F, -0.293F, -2.667F, -0.384F, -0.293F, -2.667F, -0.092F, -2F, 0F, -0.092F, -2F, 0F, -0.838F, -0.385F, -2.667F, -0.838F, -0.385F, -2.667F, -1F, -1.778F, 0F, -1F, -1.778F); // Barrel tip
		minigunBarrelModel[96].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[97].addShapeBox(25.75F, -1.565F, -1.861F, 4, 1, 2, 0F, 0F, -0.415F, 0F, -2.667F, -0.415F, 0F, -2.667F, 0F, -2F, 0F, 0F, -2F, 0F, -0.677F, -0.222F, -2.667F, -0.677F, -0.222F, -2.667F, -0.908F, -1.778F, 0F, -0.908F, -1.778F); // Barrel tip
		minigunBarrelModel[97].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[98].addShapeBox(25.75F, -1.858F, -1.861F, 4, 1, 2, 0F, 0F, -0.293F, 0F, -2.667F, -0.293F, 0F, -2.667F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.615F, -0.222F, -2.667F, -0.615F, -0.222F, -2.667F, -0.777F, -1.615F, 0F, -0.777F, -1.615F); // Barrel tip
		minigunBarrelModel[98].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[99].addShapeBox(25.806F, -1.663F, -1.667F, 1, 1, 2, 0F, 0F, 0F, -0.179F, -0.889F, 0F, -0.179F, -0.889F, 0F, -1.568F, 0F, 0F, -1.568F, 0F, -0.821F, 0F, -0.889F, -0.821F, 0F, -0.889F, -0.821F, -1.389F, 0F, -0.821F, -1.389F); // Bore
		minigunBarrelModel[99].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[100].addShapeBox(25.806F, -1.484F, -1.667F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.747F, 0F, -0.889F, -0.747F, 0F, -0.889F, -0.747F, -1.389F, 0F, -0.747F, -1.389F); // Bore
		minigunBarrelModel[100].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[101].addShapeBox(25.806F, -1.231F, -1.667F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.389F, 0F, 0F, -1.389F, 0F, -0.821F, -0.179F, -0.889F, -0.821F, -0.179F, -0.889F, -0.821F, -1.568F, 0F, -0.821F, -1.568F); // Bore
		minigunBarrelModel[101].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[102].addShapeBox(23.639F, -1F, -0.536F, 5, 2, 4, 0F, 0F, 0F, 0F, -3.556F, 0F, 0F, -3.556F, 0F, -2.928F, 0F, 0F, -2.928F, 0F, -1.611F, -0.104F, -3.556F, -1.611F, -0.104F, -3.556F, -1.611F, -3.032F, 0F, -1.611F, -3.032F); // Front cup
		minigunBarrelModel[102].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[103].addShapeBox(23.639F, -1F, 0.432F, 5, 2, 4, 0F, 0F, 0F, -0.104F, -3.556F, 0F, -0.104F, -3.556F, -0.536F, -2.968F, 0F, -0.536F, -2.968F, 0F, -1.611F, 0F, -3.556F, -1.611F, 0F, -3.556F, -1.179F, -3.253F, 0F, -1.179F, -3.253F); // Front cup
		minigunBarrelModel[103].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[104].addShapeBox(23.639F, -0.464F, 1.179F, 5, 2, 4, 0F, 0F, 0F, -0.285F, -3.556F, 0F, -0.285F, -3.556F, -0.928F, -3.179F, 0F, -0.928F, -3.179F, 0F, -1.715F, 0F, -3.556F, -1.715F, 0F, -3.556F, -0.968F, -3.568F, 0F, -0.968F, -3.568F); // Front cup
		minigunBarrelModel[104].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[105].addShapeBox(23.639F, 0.464F, 1.611F, 5, 2, 4, 0F, 0F, 0F, -0.389F, -3.556F, 0F, -0.389F, -3.556F, -1.072F, -3.611F, 0F, -1.072F, -3.611F, 0F, -1.896F, 0F, -3.556F, -1.896F, 0F, -3.556F, -1.032F, -4F, 0F, -1.032F, -4F); // Front cup
		minigunBarrelModel[105].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[106].addShapeBox(23.639F, 1.432F, 1.179F, 5, 2, 4, 0F, 0F, -0.104F, -0.821F, -3.556F, -0.104F, -0.821F, -3.556F, -1.032F, -3.715F, 0F, -1.032F, -3.715F, 0F, -2F, -0.432F, -3.556F, -2F, -0.432F, -3.556F, -1.253F, -4F, 0F, -1.253F, -4F); // Front cup
		minigunBarrelModel[106].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[107].addShapeBox(23.639F, 2.179F, 0.432F, 5, 2, 4, 0F, 0F, -0.285F, -1.032F, -3.556F, -0.285F, -1.032F, -3.556F, -0.821F, -3.896F, 0F, -0.821F, -3.896F, 0F, -2F, -0.747F, -3.556F, -2F, -0.747F, -3.556F, -1.568F, -4F, 0F, -1.568F, -4F); // Front cup
		minigunBarrelModel[107].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[108].addShapeBox(23.639F, 2.611F, -0.536F, 5, 2, 4, 0F, 0F, -0.389F, -1.072F, -3.556F, -0.389F, -1.072F, -3.556F, -0.389F, -4F, 0F, -0.389F, -4F, 0F, -2F, -0.968F, -3.556F, -2F, -0.968F, -3.556F, -2F, -3.896F, 0F, -2F, -3.896F); // Front cup
		minigunBarrelModel[108].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[109].addShapeBox(23.639F, 2.179F, -1.464F, 5, 2, 4, 0F, 0F, -0.821F, -0.928F, -3.556F, -0.821F, -0.928F, -3.556F, -0.285F, -4F, 0F, -0.285F, -4F, 0F, -1.568F, -1.032F, -3.556F, -1.568F, -1.032F, -3.556F, -2F, -3.715F, 0F, -2F, -3.715F); // Front cup
		minigunBarrelModel[109].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[110].addShapeBox(23.639F, 1.432F, -2F, 5, 2, 4, 0F, 0F, -1.032F, -0.536F, -3.556F, -1.032F, -0.536F, -3.556F, -0.104F, -4F, 0F, -0.104F, -4F, 0F, -1.253F, -0.821F, -3.556F, -1.253F, -0.821F, -3.556F, -2F, -3.611F, 0F, -2F, -3.611F); // Front cup
		minigunBarrelModel[110].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[111].addShapeBox(23.639F, 0.464F, -2F, 5, 2, 4, 0F, 0F, -1.072F, 0F, -3.556F, -1.072F, 0F, -3.556F, 0F, -4F, 0F, 0F, -4F, 0F, -1.032F, -0.389F, -3.556F, -1.032F, -0.389F, -3.556F, -1.896F, -3.611F, 0F, -1.896F, -3.611F); // Front cup
		minigunBarrelModel[111].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[112].addShapeBox(23.639F, -0.464F, -2F, 5, 2, 4, 0F, 0F, -0.928F, 0F, -3.556F, -0.928F, 0F, -3.556F, 0F, -3.464F, 0F, 0F, -3.464F, 0F, -0.968F, -0.389F, -3.556F, -0.968F, -0.389F, -3.556F, -1.715F, -3.179F, 0F, -1.715F, -3.179F); // Front cup
		minigunBarrelModel[112].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[113].addShapeBox(23.639F, -1F, -1.464F, 5, 2, 4, 0F, 0F, -0.536F, 0F, -3.556F, -0.536F, 0F, -3.556F, 0F, -3.072F, 0F, 0F, -3.072F, 0F, -1.179F, -0.285F, -3.556F, -1.179F, -0.285F, -3.556F, -1.611F, -2.968F, 0F, -1.611F, -2.968F); // Front cup
		minigunBarrelModel[113].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[114].addShapeBox(18.917F, 0.444F, -0.556F, 15, 2, 4, 0F, 0F, 0F, -0.326F, -10.223F, 0F, -0.326F, -10.223F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -1.674F, 0F, -10.223F, -1.674F, 0F, -10.223F, -1.674F, -2.888F, 0F, -1.674F, -2.888F); // Spindle
		minigunBarrelModel[114].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[115].addShapeBox(18.917F, 0.77F, -0.556F, 15, 2, 4, 0F, 0F, 0F, 0F, -10.223F, 0F, 0F, -10.223F, 0F, -2.888F, 0F, 0F, -2.888F, 0F, -1.54F, 0F, -10.223F, -1.54F, 0F, -10.223F, -1.54F, -2.888F, 0F, -1.54F, -2.888F); // Spindle
		minigunBarrelModel[115].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[116].addShapeBox(18.917F, 1.23F, -0.556F, 15, 2, 4, 0F, 0F, 0F, 0F, -10.223F, 0F, 0F, -10.223F, 0F, -2.888F, 0F, 0F, -2.888F, 0F, -1.674F, -0.326F, -10.223F, -1.674F, -0.326F, -10.223F, -1.674F, -3.214F, 0F, -1.674F, -3.214F); // Spindle
		minigunBarrelModel[116].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[117].addShapeBox(23.806F, -0.722F, -0.194F, 3, 4, 2, 0F, 0F, 0F, 0F, -2.056F, 0F, 0F, -2.056F, 0F, -1.612F, 0F, 0F, -1.612F, 0F, -2.722F, 0F, -2.056F, -2.722F, 0F, -2.056F, -2.722F, -1.612F, 0F, -2.722F, -1.612F); // Spindle spoke
		minigunBarrelModel[117].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[118].addShapeBox(23.806F, 1.054F, 0.288F, 3, 4, 2, 0F, 0F, -0.639F, -1.301F, -2.056F, -0.639F, -1.301F, -2.056F, -0.976F, -0.894F, 0F, -0.976F, -0.894F, 0F, -4F, -0.194F, -2.056F, -4F, -0.194F, -2.056F, -3.663F, -2F, 0F, -3.663F, -2F); // Spindle spoke
		minigunBarrelModel[118].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[119].addShapeBox(23.806F, 1.054F, -1.589F, 3, 4, 2, 0F, 0F, -0.976F, -0.195F, -2.056F, -0.976F, -0.195F, -2.056F, -0.639F, -2F, 0F, -0.639F, -2F, 0F, -3.663F, -1.301F, -2.056F, -3.663F, -1.301F, -2.056F, -4F, -0.893F, 0F, -4F, -0.893F); // Spindle spoke
		minigunBarrelModel[119].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[120].addShapeBox(20.028F, -0.556F, -0.417F, 4, 2, 3, 0F, 0F, 0F, 0F, -2.75F, 0F, 0F, -2.75F, 0F, -2.166F, 0F, 0F, -2.166F, 0F, -1.555F, -0.119F, -2.75F, -1.555F, -0.119F, -2.75F, -1.555F, -2.285F, 0F, -1.555F, -2.285F); // Inner ring
		minigunBarrelModel[120].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[121].addShapeBox(20.028F, -0.556F, 0.298F, 4, 2, 3, 0F, 0F, 0F, -0.119F, -2.75F, 0F, -0.119F, -2.75F, -0.417F, -2.159F, 0F, -0.417F, -2.159F, 0F, -1.555F, 0F, -2.75F, -1.555F, 0F, -2.75F, -1.257F, -2.485F, 0F, -1.257F, -2.485F); // Inner ring
		minigunBarrelModel[121].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[122].addShapeBox(20.028F, -0.139F, 0.813F, 4, 2, 3, 0F, 0F, 0F, -0.326F, -2.75F, 0F, -0.326F, -2.75F, -0.722F, -2.257F, 0F, -0.722F, -2.257F, 0F, -1.674F, 0F, -2.75F, -1.674F, 0F, -2.75F, -1.159F, -2.702F, 0F, -1.159F, -2.702F); // Inner ring
		minigunBarrelModel[122].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[123].addShapeBox(20.028F, 0.583F, 1.111F, 4, 2, 3, 0F, 0F, 0F, -0.445F, -2.75F, 0F, -0.445F, -2.75F, -0.834F, -2.555F, 0F, -0.834F, -2.555F, 0F, -1.881F, 0F, -2.75F, -1.881F, 0F, -2.75F, -1.285F, -3F, 0F, -1.285F, -3F); // Inner ring
		minigunBarrelModel[123].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[124].addShapeBox(20.028F, 1.298F, 0.813F, 4, 2, 3, 0F, 0F, -0.119F, -0.743F, -2.75F, -0.119F, -0.743F, -2.75F, -0.841F, -2.674F, 0F, -0.841F, -2.674F, 0F, -2F, -0.298F, -2.75F, -2F, -0.298F, -2.75F, -1.485F, -3F, 0F, -1.485F, -3F); // Inner ring
		minigunBarrelModel[124].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[125].addShapeBox(20.028F, 1.813F, 0.298F, 4, 2, 3, 0F, 0F, -0.326F, -0.841F, -2.75F, -0.326F, -0.841F, -2.75F, -0.743F, -2.881F, 0F, -0.743F, -2.881F, 0F, -2F, -0.515F, -2.75F, -2F, -0.515F, -2.75F, -1.702F, -3F, 0F, -1.702F, -3F); // Inner ring
		minigunBarrelModel[125].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[126].addShapeBox(20.028F, 2.111F, -0.417F, 4, 2, 3, 0F, 0F, -0.445F, -0.834F, -2.75F, -0.445F, -0.834F, -2.75F, -0.445F, -3F, 0F, -0.445F, -3F, 0F, -2F, -0.715F, -2.75F, -2F, -0.715F, -2.75F, -2F, -2.881F, 0F, -2F, -2.881F); // Inner ring
		minigunBarrelModel[126].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[127].addShapeBox(20.028F, 1.813F, -1.139F, 4, 2, 3, 0F, 0F, -0.743F, -0.722F, -2.75F, -0.743F, -0.722F, -2.75F, -0.326F, -3F, 0F, -0.326F, -3F, 0F, -1.702F, -0.841F, -2.75F, -1.702F, -0.841F, -2.75F, -2F, -2.674F, 0F, -2F, -2.674F); // Inner ring
		minigunBarrelModel[127].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[128].addShapeBox(20.028F, 1.298F, -1.556F, 4, 2, 3, 0F, 0F, -0.841F, -0.417F, -2.75F, -0.841F, -0.417F, -2.75F, -0.119F, -3F, 0F, -0.119F, -3F, 0F, -1.485F, -0.743F, -2.75F, -1.485F, -0.743F, -2.75F, -2F, -2.555F, 0F, -2F, -2.555F); // Inner ring
		minigunBarrelModel[128].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[129].addShapeBox(20.028F, 0.583F, -1.556F, 4, 2, 3, 0F, 0F, -0.834F, 0F, -2.75F, -0.834F, 0F, -2.75F, 0F, -3F, 0F, 0F, -3F, 0F, -1.285F, -0.445F, -2.75F, -1.285F, -0.445F, -2.75F, -1.881F, -2.555F, 0F, -1.881F, -2.555F); // Inner ring
		minigunBarrelModel[129].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[130].addShapeBox(20.028F, -0.139F, -1.556F, 4, 2, 3, 0F, 0F, -0.722F, 0F, -2.75F, -0.722F, 0F, -2.75F, 0F, -2.583F, 0F, 0F, -2.583F, 0F, -1.159F, -0.445F, -2.75F, -1.159F, -0.445F, -2.75F, -1.674F, -2.257F, 0F, -1.674F, -2.257F); // Inner ring
		minigunBarrelModel[130].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[131].addShapeBox(20.028F, -0.556F, -1.139F, 4, 2, 3, 0F, 0F, -0.417F, 0F, -2.75F, -0.417F, 0F, -2.75F, 0F, -2.278F, 0F, 0F, -2.278F, 0F, -1.257F, -0.326F, -2.75F, -1.257F, -0.326F, -2.75F, -1.555F, -2.159F, 0F, -1.555F, -2.159F); // Inner ring
		minigunBarrelModel[131].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[132].addShapeBox(17.417F, -2.694F, -2.705F, 6, 6, 17, 0F, 0F, 0F, -1.715F, -4.278F, 0F, -1.715F, -4.278F, 0F, -13.305F, 0F, 0F, -13.305F, 0F, -5.011F, 0F, -4.278F, -5.011F, 0F, -4.278F, -5.011F, -11.59F, 0F, -5.011F, -11.59F); // Front plate
		minigunBarrelModel[132].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[133].addShapeBox(17.417F, -1.705F, -3.694F, 6, 6, 23, 0F, 0F, 0F, -0.989F, -4.278F, 0F, -0.989F, -4.278F, 0F, -16.601F, 0F, 0F, -16.601F, 0F, -4.285F, 0F, -4.278F, -4.285F, 0F, -4.278F, -4.285F, -15.612F, 0F, -4.285F, -15.612F); // Front plate
		minigunBarrelModel[133].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[134].addShapeBox(17.417F, 0.01F, -3.694F, 6, 6, 23, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -15.612F, 0F, 0F, -15.612F, 0F, -4.02F, 0F, -4.278F, -4.02F, 0F, -4.278F, -4.02F, -15.612F, 0F, -4.02F, -15.612F); // Front plate
		minigunBarrelModel[134].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[135].addShapeBox(17.417F, 1.99F, -3.694F, 6, 6, 23, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -15.612F, 0F, 0F, -15.612F, 0F, -4.285F, -0.989F, -4.278F, -4.285F, -0.989F, -4.278F, -4.285F, -16.601F, 0F, -4.285F, -16.601F); // Front plate
		minigunBarrelModel[135].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[136].addShapeBox(17.417F, 3.705F, -2.705F, 6, 6, 17, 0F, 0F, 0F, 0F, -4.278F, 0F, 0F, -4.278F, 0F, -11.59F, 0F, 0F, -11.59F, 0F, -5.011F, -1.715F, -4.278F, -5.011F, -1.715F, -4.278F, -5.011F, -13.305F, 0F, -5.011F, -13.305F); // Front plate
		minigunBarrelModel[136].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[137].addShapeBox(18.778F, -2.778F, -2.766F, 1, 7, 17, 0F, 0F, 0F, -1.754F, -0.75F, 0F, -1.754F, -0.75F, 0F, -13.222F, 0F, 0F, -13.222F, 0F, -5.988F, 0F, -0.75F, -5.988F, 0F, -0.75F, -5.988F, -11.468F, 0F, -5.988F, -11.468F); // Front plate rim
		minigunBarrelModel[137].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[138].addShapeBox(18.778F, -1.766F, -3.778F, 1, 7, 23, 0F, 0F, 0F, -1.012F, -0.75F, 0F, -1.012F, -0.75F, 0F, -16.456F, 0F, 0F, -16.456F, 0F, -5.246F, 0F, -0.75F, -5.246F, 0F, -0.75F, -5.246F, -15.444F, 0F, -5.246F, -15.444F); // Front plate rim
		minigunBarrelModel[138].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[139].addShapeBox(18.778F, -0.012F, -3.778F, 1, 7, 23, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -15.444F, 0F, 0F, -15.444F, 0F, -4.976F, 0F, -0.75F, -4.976F, 0F, -0.75F, -4.976F, -15.444F, 0F, -4.976F, -15.444F); // Front plate rim
		minigunBarrelModel[139].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[140].addShapeBox(18.778F, 2.012F, -3.778F, 1, 7, 23, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -15.444F, 0F, 0F, -15.444F, 0F, -5.246F, -1.012F, -0.75F, -5.246F, -1.012F, -0.75F, -5.246F, -16.456F, 0F, -5.246F, -16.456F); // Front plate rim
		minigunBarrelModel[140].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[141].addShapeBox(18.778F, 3.766F, -2.766F, 1, 7, 17, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -11.468F, 0F, 0F, -11.468F, 0F, -5.988F, -1.754F, -0.75F, -5.988F, -1.754F, -0.75F, -5.988F, -13.222F, 0F, -5.988F, -13.222F); // Front plate rim
		minigunBarrelModel[141].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[142].addShapeBox(17.5F, -2.778F, -2.766F, 1, 7, 17, 0F, 0F, 0F, -1.754F, -0.75F, 0F, -1.754F, -0.75F, 0F, -13.222F, 0F, 0F, -13.222F, 0F, -5.988F, 0F, -0.75F, -5.988F, 0F, -0.75F, -5.988F, -11.468F, 0F, -5.988F, -11.468F); // Front plate rim
		minigunBarrelModel[142].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[143].addShapeBox(17.5F, -1.766F, -3.778F, 1, 7, 23, 0F, 0F, 0F, -1.012F, -0.75F, 0F, -1.012F, -0.75F, 0F, -16.456F, 0F, 0F, -16.456F, 0F, -5.246F, 0F, -0.75F, -5.246F, 0F, -0.75F, -5.246F, -15.444F, 0F, -5.246F, -15.444F); // Front plate rim
		minigunBarrelModel[143].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[144].addShapeBox(17.5F, -0.012F, -3.778F, 1, 7, 23, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -15.444F, 0F, 0F, -15.444F, 0F, -4.976F, 0F, -0.75F, -4.976F, 0F, -0.75F, -4.976F, -15.444F, 0F, -4.976F, -15.444F); // Front plate rim
		minigunBarrelModel[144].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[145].addShapeBox(17.5F, 2.012F, -3.778F, 1, 7, 23, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -15.444F, 0F, 0F, -15.444F, 0F, -5.246F, -1.012F, -0.75F, -5.246F, -1.012F, -0.75F, -5.246F, -16.456F, 0F, -5.246F, -16.456F); // Front plate rim
		minigunBarrelModel[145].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[146].addShapeBox(17.5F, 3.766F, -2.766F, 1, 7, 17, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -11.468F, 0F, 0F, -11.468F, 0F, -5.988F, -1.754F, -0.75F, -5.988F, -1.754F, -0.75F, -5.988F, -13.222F, 0F, -5.988F, -13.222F); // Front plate rim
		minigunBarrelModel[146].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[147].addShapeBox(8.75F, -0.056F, -0.773F, 27, 2, 5, 0F, 0F, 0F, -0.49F, -18.333F, 0F, -0.49F, -18.333F, 0F, -3.944F, 0F, 0F, -3.944F, 0F, -1.717F, 0F, -18.333F, -1.717F, 0F, -18.333F, -1.717F, -3.454F, 0F, -1.717F, -3.454F); // Coil core
		minigunBarrelModel[147].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[148].addShapeBox(8.75F, 0.227F, -1.056F, 27, 2, 7, 0F, 0F, 0F, -0.283F, -18.333F, 0F, -0.283F, -18.333F, 0F, -5.171F, 0F, 0F, -5.171F, 0F, -1.51F, 0F, -18.333F, -1.51F, 0F, -18.333F, -1.51F, -4.888F, 0F, -1.51F, -4.888F); // Coil core
		minigunBarrelModel[148].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[149].addShapeBox(8.75F, 0.717F, -1.056F, 27, 2, 7, 0F, 0F, 0F, 0F, -18.333F, 0F, 0F, -18.333F, 0F, -4.888F, 0F, 0F, -4.888F, 0F, -1.434F, 0F, -18.333F, -1.434F, 0F, -18.333F, -1.434F, -4.888F, 0F, -1.434F, -4.888F); // Coil core
		minigunBarrelModel[149].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[150].addShapeBox(8.75F, 1.283F, -1.056F, 27, 2, 7, 0F, 0F, 0F, 0F, -18.333F, 0F, 0F, -18.333F, 0F, -4.888F, 0F, 0F, -4.888F, 0F, -1.51F, -0.283F, -18.333F, -1.51F, -0.283F, -18.333F, -1.51F, -5.171F, 0F, -1.51F, -5.171F); // Coil core
		minigunBarrelModel[150].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[151].addShapeBox(8.75F, 1.773F, -0.773F, 27, 2, 5, 0F, 0F, 0F, 0F, -18.333F, 0F, 0F, -18.333F, 0F, -3.454F, 0F, 0F, -3.454F, 0F, -1.717F, -0.49F, -18.333F, -1.717F, -0.49F, -18.333F, -1.717F, -3.944F, 0F, -1.717F, -3.944F); // Coil core
		minigunBarrelModel[151].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[152].addShapeBox(16.833F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[152].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[153].addShapeBox(16.833F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[153].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[154].addShapeBox(16.833F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[154].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[155].addShapeBox(16.833F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[155].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[156].addShapeBox(16.833F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[156].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[157].addShapeBox(16.222F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[157].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[158].addShapeBox(16.222F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[158].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[159].addShapeBox(16.222F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[159].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[160].addShapeBox(16.222F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[160].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[161].addShapeBox(16.222F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[161].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[162].addShapeBox(15.611F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[162].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[163].addShapeBox(15.611F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[163].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[164].addShapeBox(15.611F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[164].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[165].addShapeBox(15.611F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[165].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[166].addShapeBox(15.611F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[166].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[167].addShapeBox(15F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[167].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[168].addShapeBox(15F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[168].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[169].addShapeBox(15F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[169].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[170].addShapeBox(15F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[170].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[171].addShapeBox(15F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[171].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[172].addShapeBox(14.389F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[172].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[173].addShapeBox(14.389F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[173].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[174].addShapeBox(14.389F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[174].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[175].addShapeBox(14.389F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[175].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[176].addShapeBox(14.389F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[176].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[177].addShapeBox(13.778F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[177].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[178].addShapeBox(13.778F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[178].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[179].addShapeBox(13.778F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[179].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[180].addShapeBox(13.778F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[180].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[181].addShapeBox(13.778F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[181].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[182].addShapeBox(13.167F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[182].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[183].addShapeBox(13.167F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[183].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[184].addShapeBox(13.167F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[184].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[185].addShapeBox(13.167F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[185].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[186].addShapeBox(13.167F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[186].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[187].addShapeBox(12.556F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[187].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[188].addShapeBox(12.556F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[188].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[189].addShapeBox(12.556F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[189].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[190].addShapeBox(12.556F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[190].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[191].addShapeBox(12.556F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[191].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[192].addShapeBox(11.944F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.638F, 0F, -0.67F, -1.638F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.638F, -2.613F, 0F, -1.638F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[192].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[193].addShapeBox(11.944F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.638F, 0F, -0.387F, -1.638F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.638F, -2.33F, 0F, -1.638F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[193].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[194].addShapeBox(11.944F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.638F, 0F, 0F, -1.638F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.638F, -2.226F, 0F, -1.638F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[194].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[195].addShapeBox(11.944F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.638F, 0F, 0F, -1.638F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.638F, -2.33F, -0.387F, -1.638F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[195].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[196].addShapeBox(11.944F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.638F, 0F, 0F, -1.638F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.638F, -2.613F, -0.67F, -1.638F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[196].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[197].addShapeBox(11.333F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[197].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[198].addShapeBox(11.333F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[198].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[199].addShapeBox(11.333F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[199].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[200].addShapeBox(11.333F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[200].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[201].addShapeBox(11.333F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[201].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[202].addShapeBox(10.722F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[202].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[203].addShapeBox(10.722F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[203].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[204].addShapeBox(10.722F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[204].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[205].addShapeBox(10.722F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[205].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[206].addShapeBox(10.722F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[206].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[207].addShapeBox(10.111F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[207].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[208].addShapeBox(10.111F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[208].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[209].addShapeBox(10.111F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[209].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[210].addShapeBox(10.111F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[210].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[211].addShapeBox(10.111F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[211].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[212].addShapeBox(9.5F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[212].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[213].addShapeBox(9.5F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[213].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[214].addShapeBox(9.5F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[214].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[215].addShapeBox(9.5F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[215].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[216].addShapeBox(9.5F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[216].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[217].addShapeBox(8.889F, -0.444F, -1.057F, 2, 3, 7, 0F, 0F, 0F, -0.67F, -1.639F, 0F, -0.67F, -1.639F, 0F, -5.556F, 0F, 0F, -5.556F, 0F, -2.613F, 0F, -1.639F, -2.613F, 0F, -1.639F, -2.613F, -4.886F, 0F, -2.613F, -4.886F); // Copper coil
		minigunBarrelModel[217].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[218].addShapeBox(8.889F, -0.057F, -1.444F, 2, 3, 9, 0F, 0F, 0F, -0.387F, -1.639F, 0F, -0.387F, -1.639F, 0F, -6.499F, 0F, 0F, -6.499F, 0F, -2.33F, 0F, -1.639F, -2.33F, 0F, -1.639F, -2.33F, -6.112F, 0F, -2.33F, -6.112F); // Copper coil
		minigunBarrelModel[218].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[219].addShapeBox(8.889F, 0.613F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.226F, 0F, -1.639F, -2.226F, 0F, -1.639F, -2.226F, -6.112F, 0F, -2.226F, -6.112F); // Copper coil
		minigunBarrelModel[219].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[220].addShapeBox(8.889F, 1.387F, -1.444F, 2, 3, 9, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -6.112F, 0F, 0F, -6.112F, 0F, -2.33F, -0.387F, -1.639F, -2.33F, -0.387F, -1.639F, -2.33F, -6.499F, 0F, -2.33F, -6.499F); // Copper coil
		minigunBarrelModel[220].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[221].addShapeBox(8.889F, 2.057F, -1.057F, 2, 3, 7, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -2.613F, -0.67F, -1.639F, -2.613F, -0.67F, -1.639F, -2.613F, -5.556F, 0F, -2.613F, -5.556F); // Copper coil
		minigunBarrelModel[221].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[222].addShapeBox(7.75F, -2.722F, -2.725F, 4, 6, 17, 0F, 0F, 0F, -1.728F, -2.833F, 0F, -1.728F, -2.833F, 0F, -13.278F, 0F, 0F, -13.278F, 0F, -5.003F, 0F, -2.833F, -5.003F, 0F, -2.833F, -5.003F, -11.55F, 0F, -5.003F, -11.55F); // Rear plate
		minigunBarrelModel[222].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[223].addShapeBox(7.75F, -1.725F, -3.722F, 4, 6, 23, 0F, 0F, 0F, -0.997F, -2.833F, 0F, -0.997F, -2.833F, 0F, -16.553F, 0F, 0F, -16.553F, 0F, -4.272F, 0F, -2.833F, -4.272F, 0F, -2.833F, -4.272F, -15.556F, 0F, -4.272F, -15.556F); // Rear plate
		minigunBarrelModel[223].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[224].addShapeBox(7.75F, 0.003F, -3.722F, 4, 6, 23, 0F, 0F, 0F, 0F, -2.833F, 0F, 0F, -2.833F, 0F, -15.556F, 0F, 0F, -15.556F, 0F, -4.006F, 0F, -2.833F, -4.006F, 0F, -2.833F, -4.006F, -15.556F, 0F, -4.006F, -15.556F); // Rear plate
		minigunBarrelModel[224].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[225].addShapeBox(7.75F, 1.997F, -3.722F, 4, 6, 23, 0F, 0F, 0F, 0F, -2.833F, 0F, 0F, -2.833F, 0F, -15.556F, 0F, 0F, -15.556F, 0F, -4.272F, -0.997F, -2.833F, -4.272F, -0.997F, -2.833F, -4.272F, -16.553F, 0F, -4.272F, -16.553F); // Rear plate
		minigunBarrelModel[225].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[226].addShapeBox(7.75F, 3.725F, -2.725F, 4, 6, 17, 0F, 0F, 0F, 0F, -2.833F, 0F, 0F, -2.833F, 0F, -11.55F, 0F, 0F, -11.55F, 0F, -5.003F, -1.728F, -2.833F, -5.003F, -1.728F, -2.833F, -5.003F, -13.278F, 0F, -5.003F, -13.278F); // Rear plate
		minigunBarrelModel[226].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[227].addShapeBox(8.583F, -2.806F, -2.786F, 1, 7, 17, 0F, 0F, 0F, -1.766F, -0.777F, 0F, -1.766F, -0.777F, 0F, -13.194F, 0F, 0F, -13.194F, 0F, -5.98F, 0F, -0.777F, -5.98F, 0F, -0.777F, -5.98F, -11.428F, 0F, -5.98F, -11.428F); // Rear plate rim
		minigunBarrelModel[227].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[228].addShapeBox(8.583F, -1.786F, -3.806F, 1, 7, 23, 0F, 0F, 0F, -1.02F, -0.777F, 0F, -1.02F, -0.777F, 0F, -16.408F, 0F, 0F, -16.408F, 0F, -5.234F, 0F, -0.777F, -5.234F, 0F, -0.777F, -5.234F, -15.388F, 0F, -5.234F, -15.388F); // Rear plate rim
		minigunBarrelModel[228].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[229].addShapeBox(8.583F, -0.02F, -3.806F, 1, 7, 23, 0F, 0F, 0F, 0F, -0.777F, 0F, 0F, -0.777F, 0F, -15.388F, 0F, 0F, -15.388F, 0F, -4.96F, 0F, -0.777F, -4.96F, 0F, -0.777F, -4.96F, -15.388F, 0F, -4.96F, -15.388F); // Rear plate rim
		minigunBarrelModel[229].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[230].addShapeBox(8.583F, 2.02F, -3.806F, 1, 7, 23, 0F, 0F, 0F, 0F, -0.777F, 0F, 0F, -0.777F, 0F, -15.388F, 0F, 0F, -15.388F, 0F, -5.234F, -1.02F, -0.777F, -5.234F, -1.02F, -0.777F, -5.234F, -16.408F, 0F, -5.234F, -16.408F); // Rear plate rim
		minigunBarrelModel[230].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[231].addShapeBox(8.583F, 3.786F, -2.786F, 1, 7, 17, 0F, 0F, 0F, 0F, -0.777F, 0F, 0F, -0.777F, 0F, -11.428F, 0F, 0F, -11.428F, 0F, -5.98F, -1.766F, -0.777F, -5.98F, -1.766F, -0.777F, -5.98F, -13.194F, 0F, -5.98F, -13.194F); // Rear plate rim
		minigunBarrelModel[231].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[232].addShapeBox(19.028F, -2.139F, -0.25F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.853F, 0F, -0.667F, -0.853F, 0F, -0.667F, -0.853F, -1.5F, 0F, -0.853F, -1.5F); // Copper bolt
		minigunBarrelModel[232].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[233].addShapeBox(19.028F, -1.992F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[233].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[234].addShapeBox(19.028F, -1.785F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.146F, -0.667F, -0.854F, -0.146F, -0.667F, -0.854F, -1.646F, 0F, -0.854F, -1.646F); // Copper bolt
		minigunBarrelModel[234].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[235].addShapeBox(8.806F, -2.139F, -0.25F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.853F, 0F, -0.667F, -0.853F, 0F, -0.667F, -0.853F, -1.5F, 0F, -0.853F, -1.5F); // Copper bolt
		minigunBarrelModel[235].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[236].addShapeBox(8.806F, -1.992F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[236].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[237].addShapeBox(8.806F, -1.785F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.146F, -0.667F, -0.854F, -0.146F, -0.667F, -0.854F, -1.646F, 0F, -0.854F, -1.646F); // Copper bolt
		minigunBarrelModel[237].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[238].addShapeBox(19.028F, -0.694F, 2.252F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.647F, 0F, 0F, -1.647F, 0F, -0.854F, 0F, -0.667F, -0.854F, 0F, -0.667F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Copper bolt
		minigunBarrelModel[238].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[239].addShapeBox(19.028F, -0.548F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[239].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[240].addShapeBox(19.028F, -0.341F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.853F, -0.146F, -0.667F, -0.853F, -0.146F, -0.667F, -0.853F, -1.647F, 0F, -0.853F, -1.647F); // Copper bolt
		minigunBarrelModel[240].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[241].addShapeBox(8.806F, -0.694F, 2.252F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.647F, 0F, 0F, -1.647F, 0F, -0.854F, 0F, -0.667F, -0.854F, 0F, -0.667F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Copper bolt
		minigunBarrelModel[241].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[242].addShapeBox(8.806F, -0.548F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[242].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[243].addShapeBox(8.806F, -0.341F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.853F, -0.146F, -0.667F, -0.853F, -0.146F, -0.667F, -0.853F, -1.647F, 0F, -0.853F, -1.647F); // Copper bolt
		minigunBarrelModel[243].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[244].addShapeBox(19.028F, 2.194F, 2.252F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.647F, 0F, 0F, -1.647F, 0F, -0.853F, 0F, -0.667F, -0.853F, 0F, -0.667F, -0.853F, -1.5F, 0F, -0.853F, -1.5F); // Copper bolt
		minigunBarrelModel[244].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[245].addShapeBox(19.028F, 2.341F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[245].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[246].addShapeBox(19.028F, 2.548F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.146F, -0.667F, -0.854F, -0.146F, -0.667F, -0.854F, -1.647F, 0F, -0.854F, -1.647F); // Copper bolt
		minigunBarrelModel[246].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[247].addShapeBox(8.806F, 2.194F, 2.252F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.647F, 0F, 0F, -1.647F, 0F, -0.853F, 0F, -0.667F, -0.853F, 0F, -0.667F, -0.853F, -1.5F, 0F, -0.853F, -1.5F); // Copper bolt
		minigunBarrelModel[247].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[248].addShapeBox(8.806F, 2.341F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[248].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[249].addShapeBox(8.806F, 2.548F, 2.252F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.146F, -0.667F, -0.854F, -0.146F, -0.667F, -0.854F, -1.647F, 0F, -0.854F, -1.647F); // Copper bolt
		minigunBarrelModel[249].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[250].addShapeBox(19.028F, 3.639F, -0.25F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.854F, 0F, -0.667F, -0.854F, 0F, -0.667F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Copper bolt
		minigunBarrelModel[250].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[251].addShapeBox(19.028F, 3.785F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[251].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[252].addShapeBox(19.028F, 3.992F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.853F, -0.146F, -0.667F, -0.853F, -0.146F, -0.667F, -0.853F, -1.646F, 0F, -0.853F, -1.646F); // Copper bolt
		minigunBarrelModel[252].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[253].addShapeBox(8.806F, 3.639F, -0.25F, 1, 1, 2, 0F, 0F, 0F, -0.146F, -0.667F, 0F, -0.146F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.854F, 0F, -0.667F, -0.854F, 0F, -0.667F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Copper bolt
		minigunBarrelModel[253].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[254].addShapeBox(8.806F, 3.785F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[254].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[255].addShapeBox(8.806F, 3.992F, -0.25F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.853F, -0.146F, -0.667F, -0.853F, -0.146F, -0.667F, -0.853F, -1.646F, 0F, -0.853F, -1.646F); // Copper bolt
		minigunBarrelModel[255].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[256].addShapeBox(19.028F, 2.194F, -2.752F, 1, 1, 2, 0F, 0F, 0F, -0.147F, -0.667F, 0F, -0.147F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.853F, 0F, -0.667F, -0.853F, 0F, -0.667F, -0.853F, -1.5F, 0F, -0.853F, -1.5F); // Copper bolt
		minigunBarrelModel[256].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[257].addShapeBox(19.028F, 2.341F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[257].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[258].addShapeBox(19.028F, 2.548F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.147F, -0.667F, -0.854F, -0.147F, -0.667F, -0.854F, -1.646F, 0F, -0.854F, -1.646F); // Copper bolt
		minigunBarrelModel[258].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[259].addShapeBox(8.806F, 2.194F, -2.752F, 1, 1, 2, 0F, 0F, 0F, -0.147F, -0.667F, 0F, -0.147F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.853F, 0F, -0.667F, -0.853F, 0F, -0.667F, -0.853F, -1.5F, 0F, -0.853F, -1.5F); // Copper bolt
		minigunBarrelModel[259].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[260].addShapeBox(8.806F, 2.341F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[260].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[261].addShapeBox(8.806F, 2.548F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.147F, -0.667F, -0.854F, -0.147F, -0.667F, -0.854F, -1.646F, 0F, -0.854F, -1.646F); // Copper bolt
		minigunBarrelModel[261].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[262].addShapeBox(19.028F, -0.694F, -2.752F, 1, 1, 2, 0F, 0F, 0F, -0.147F, -0.667F, 0F, -0.147F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.854F, 0F, -0.667F, -0.854F, 0F, -0.667F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Copper bolt
		minigunBarrelModel[262].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[263].addShapeBox(19.028F, -0.548F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[263].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[264].addShapeBox(19.028F, -0.341F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.853F, -0.147F, -0.667F, -0.853F, -0.147F, -0.667F, -0.853F, -1.646F, 0F, -0.853F, -1.646F); // Copper bolt
		minigunBarrelModel[264].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[265].addShapeBox(8.806F, -0.694F, -2.752F, 1, 1, 2, 0F, 0F, 0F, -0.147F, -0.667F, 0F, -0.147F, -0.667F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.854F, 0F, -0.667F, -0.854F, 0F, -0.667F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Copper bolt
		minigunBarrelModel[265].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[266].addShapeBox(8.806F, -0.548F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.793F, 0F, -0.667F, -0.793F, 0F, -0.667F, -0.793F, -1.5F, 0F, -0.793F, -1.5F); // Copper bolt
		minigunBarrelModel[266].setRotationPoint(0F, 0F, 0F);

		minigunBarrelModel[267].addShapeBox(8.806F, -0.341F, -2.752F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.667F, 0F, 0F, -0.667F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.853F, -0.147F, -0.667F, -0.853F, -0.147F, -0.667F, -0.853F, -1.646F, 0F, -0.853F, -1.646F); // Copper bolt
		minigunBarrelModel[267].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.SIDE_CLIP;
		thirdPersonOffset = new Vector3f(0F, -0.15F, 0F);
		itemFrameOffset = new Vector3f(-16F / 16F, 3F / 16F, 0F);
		minigunBarrelOrigin = new Vector3f(14.472F / 16F, -1F / 16F, 0F);
		flashScale = 1.5F;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(27.083F / 16F, -1F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
