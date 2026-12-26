// This file is for Flan's Flying Mod Version 4.0.x+

// Model: E5S

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelE5S extends ModelGun //Same as Filename
{
	int textureX = 208;
	int textureY = 208;

	public ModelE5S() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[208];
		gunModel[0] = new ModelRendererTurbo(this, 158, 25, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 18, 32, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 200, 45, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 204, 45, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 70, 46, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 42, 57, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 180, 57, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 192, 59, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 204, 59, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 156, 60, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 196, 60, textureX, textureY); // Muzzle
		gunModel[11] = new ModelRendererTurbo(this, 200, 60, textureX, textureY); // Muzzle
		gunModel[12] = new ModelRendererTurbo(this, 26, 61, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 30, 61, textureX, textureY); // Bore
		gunModel[14] = new ModelRendererTurbo(this, 34, 61, textureX, textureY); // Bore
		gunModel[15] = new ModelRendererTurbo(this, 202, 22, textureX, textureY); // Muzzle
		gunModel[16] = new ModelRendererTurbo(this, 198, 38, textureX, textureY); // Muzzle
		gunModel[17] = new ModelRendererTurbo(this, 18, 55, textureX, textureY); // Muzzle
		gunModel[18] = new ModelRendererTurbo(this, 82, 55, textureX, textureY); // Muzzle
		gunModel[19] = new ModelRendererTurbo(this, 202, 25, textureX, textureY); // Muzzle
		gunModel[20] = new ModelRendererTurbo(this, 100, 20, textureX, textureY); // Muzzle
		gunModel[21] = new ModelRendererTurbo(this, 120, 23, textureX, textureY); // Muzzle
		gunModel[22] = new ModelRendererTurbo(this, 32, 42, textureX, textureY); // Muzzle
		gunModel[23] = new ModelRendererTurbo(this, 116, 42, textureX, textureY); // Muzzle
		gunModel[24] = new ModelRendererTurbo(this, 196, 42, textureX, textureY); // Muzzle
		gunModel[25] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[26] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[27] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[28] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[29] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[30] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[31] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[32] = new ModelRendererTurbo(this, 34, 40, textureX, textureY); // Muzzle light
		gunModel[33] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel
		gunModel[34] = new ModelRendererTurbo(this, 0, 3, textureX, textureY); // Barrel
		gunModel[35] = new ModelRendererTurbo(this, 0, 6, textureX, textureY); // Barrel
		gunModel[36] = new ModelRendererTurbo(this, 0, 9, textureX, textureY); // Barrel
		gunModel[37] = new ModelRendererTurbo(this, 0, 12, textureX, textureY); // Barrel
		gunModel[38] = new ModelRendererTurbo(this, 82, 48, textureX, textureY); // Barrel ring
		gunModel[39] = new ModelRendererTurbo(this, 90, 55, textureX, textureY); // Barrel ring
		gunModel[40] = new ModelRendererTurbo(this, 46, 56, textureX, textureY); // Barrel ring
		gunModel[41] = new ModelRendererTurbo(this, 70, 56, textureX, textureY); // Barrel ring
		gunModel[42] = new ModelRendererTurbo(this, 82, 51, textureX, textureY); // Barrel ring
		gunModel[43] = new ModelRendererTurbo(this, 82, 48, textureX, textureY); // Barrel ring
		gunModel[44] = new ModelRendererTurbo(this, 90, 55, textureX, textureY); // Barrel ring
		gunModel[45] = new ModelRendererTurbo(this, 46, 56, textureX, textureY); // Barrel ring
		gunModel[46] = new ModelRendererTurbo(this, 70, 56, textureX, textureY); // Barrel ring
		gunModel[47] = new ModelRendererTurbo(this, 82, 51, textureX, textureY); // Barrel ring
		gunModel[48] = new ModelRendererTurbo(this, 82, 48, textureX, textureY); // Barrel ring
		gunModel[49] = new ModelRendererTurbo(this, 90, 55, textureX, textureY); // Barrel ring
		gunModel[50] = new ModelRendererTurbo(this, 46, 56, textureX, textureY); // Barrel ring
		gunModel[51] = new ModelRendererTurbo(this, 70, 56, textureX, textureY); // Barrel ring
		gunModel[52] = new ModelRendererTurbo(this, 82, 51, textureX, textureY); // Barrel ring
		gunModel[53] = new ModelRendererTurbo(this, 94, 59, textureX, textureY); // Front sight
		gunModel[54] = new ModelRendererTurbo(this, 0, 60, textureX, textureY); // Front sight
		gunModel[55] = new ModelRendererTurbo(this, 202, 28, textureX, textureY); // Front sight
		gunModel[56] = new ModelRendererTurbo(this, 198, 30, textureX, textureY); // Upper body
		gunModel[57] = new ModelRendererTurbo(this, 26, 46, textureX, textureY); // Upper body
		gunModel[58] = new ModelRendererTurbo(this, 120, 54, textureX, textureY); // Upper body
		gunModel[59] = new ModelRendererTurbo(this, 18, 34, textureX, textureY); // Upper body
		gunModel[60] = new ModelRendererTurbo(this, 62, 30, textureX, textureY); // Upper body
		gunModel[61] = new ModelRendererTurbo(this, 100, 28, textureX, textureY); // Upper body
		gunModel[62] = new ModelRendererTurbo(this, 118, 30, textureX, textureY); // Upper body
		gunModel[63] = new ModelRendererTurbo(this, 0, 29, textureX, textureY); // Upper body
		gunModel[64] = new ModelRendererTurbo(this, 78, 15, textureX, textureY); // Upper body
		gunModel[65] = new ModelRendererTurbo(this, 44, 15, textureX, textureY); // Upper body
		gunModel[66] = new ModelRendererTurbo(this, 160, 54, textureX, textureY); // Vent light
		gunModel[67] = new ModelRendererTurbo(this, 58, 46, textureX, textureY); // Lower body
		gunModel[68] = new ModelRendererTurbo(this, 152, 31, textureX, textureY); // Lower body
		gunModel[69] = new ModelRendererTurbo(this, 116, 46, textureX, textureY); // Lower body
		gunModel[70] = new ModelRendererTurbo(this, 58, 35, textureX, textureY); // Lower body
		gunModel[71] = new ModelRendererTurbo(this, 82, 25, textureX, textureY); // Lower body
		gunModel[72] = new ModelRendererTurbo(this, 14, 46, textureX, textureY); // Lower body
		gunModel[73] = new ModelRendererTurbo(this, 148, 10, textureX, textureY); // Lower body
		gunModel[74] = new ModelRendererTurbo(this, 148, 0, textureX, textureY); // Lower body
		gunModel[75] = new ModelRendererTurbo(this, 0, 15, textureX, textureY); // Lower body
		gunModel[76] = new ModelRendererTurbo(this, 112, 15, textureX, textureY); // Control panel
		gunModel[77] = new ModelRendererTurbo(this, 100, 47, textureX, textureY); // Panel light
		gunModel[78] = new ModelRendererTurbo(this, 184, 47, textureX, textureY); // Panel light
		gunModel[79] = new ModelRendererTurbo(this, 184, 47, textureX, textureY); // Panel light
		gunModel[80] = new ModelRendererTurbo(this, 88, 41, textureX, textureY); // Panel light
		gunModel[81] = new ModelRendererTurbo(this, 88, 41, textureX, textureY); // Panel light
		gunModel[82] = new ModelRendererTurbo(this, 88, 41, textureX, textureY); // Panel light
		gunModel[83] = new ModelRendererTurbo(this, 140, 47, textureX, textureY); // Panel light
		gunModel[84] = new ModelRendererTurbo(this, 122, 35, textureX, textureY); // Panel light
		gunModel[85] = new ModelRendererTurbo(this, 162, 16, textureX, textureY); // Receiver top
		gunModel[86] = new ModelRendererTurbo(this, 138, 16, textureX, textureY); // Receiver top
		gunModel[87] = new ModelRendererTurbo(this, 158, 22, textureX, textureY); // Handle post
		gunModel[88] = new ModelRendererTurbo(this, 134, 23, textureX, textureY); // Handle post
		gunModel[89] = new ModelRendererTurbo(this, 18, 29, textureX, textureY); // Handle post
		gunModel[90] = new ModelRendererTurbo(this, 158, 22, textureX, textureY); // Handle post
		gunModel[91] = new ModelRendererTurbo(this, 134, 23, textureX, textureY); // Handle post
		gunModel[92] = new ModelRendererTurbo(this, 18, 29, textureX, textureY); // Handle post
		gunModel[93] = new ModelRendererTurbo(this, 58, 31, textureX, textureY); // Handle post
		gunModel[94] = new ModelRendererTurbo(this, 134, 23, textureX, textureY); // Handle post
		gunModel[95] = new ModelRendererTurbo(this, 112, 47, textureX, textureY); // Handle post
		gunModel[96] = new ModelRendererTurbo(this, 58, 31, textureX, textureY); // Handle post
		gunModel[97] = new ModelRendererTurbo(this, 134, 23, textureX, textureY); // Handle post
		gunModel[98] = new ModelRendererTurbo(this, 112, 47, textureX, textureY); // Handle post
		gunModel[99] = new ModelRendererTurbo(this, 192, 14, textureX, textureY); // Handle
		gunModel[100] = new ModelRendererTurbo(this, 172, 45, textureX, textureY); // Handle
		gunModel[101] = new ModelRendererTurbo(this, 186, 45, textureX, textureY); // Handle
		gunModel[102] = new ModelRendererTurbo(this, 192, 14, textureX, textureY); // Handle
		gunModel[103] = new ModelRendererTurbo(this, 172, 45, textureX, textureY); // Handle
		gunModel[104] = new ModelRendererTurbo(this, 186, 45, textureX, textureY); // Handle
		gunModel[105] = new ModelRendererTurbo(this, 74, 35, textureX, textureY); // Rear body
		gunModel[106] = new ModelRendererTurbo(this, 42, 31, textureX, textureY); // Rear body
		gunModel[107] = new ModelRendererTurbo(this, 90, 35, textureX, textureY); // Rear body
		gunModel[108] = new ModelRendererTurbo(this, 106, 35, textureX, textureY); // Rear body
		gunModel[109] = new ModelRendererTurbo(this, 182, 30, textureX, textureY); // Rear body
		gunModel[110] = new ModelRendererTurbo(this, 128, 46, textureX, textureY); // Rear body
		gunModel[111] = new ModelRendererTurbo(this, 0, 36, textureX, textureY); // Rear body
		gunModel[112] = new ModelRendererTurbo(this, 136, 30, textureX, textureY); // Rear body
		gunModel[113] = new ModelRendererTurbo(this, 0, 47, textureX, textureY); // Rear body
		gunModel[114] = new ModelRendererTurbo(this, 196, 47, textureX, textureY); // Rear body
		gunModel[115] = new ModelRendererTurbo(this, 168, 31, textureX, textureY); // Rear body
		gunModel[116] = new ModelRendererTurbo(this, 172, 47, textureX, textureY); // Rear body
		gunModel[117] = new ModelRendererTurbo(this, 70, 48, textureX, textureY); // Rear body
		gunModel[118] = new ModelRendererTurbo(this, 46, 42, textureX, textureY); // Rear body
		gunModel[119] = new ModelRendererTurbo(this, 152, 48, textureX, textureY); // Rear body
		gunModel[120] = new ModelRendererTurbo(this, 88, 47, textureX, textureY); // Rear body
		gunModel[121] = new ModelRendererTurbo(this, 192, 0, textureX, textureY); // Rear body
		gunModel[122] = new ModelRendererTurbo(this, 102, 41, textureX, textureY); // Rear body
		gunModel[123] = new ModelRendererTurbo(this, 138, 22, textureX, textureY); // Stock bar
		gunModel[124] = new ModelRendererTurbo(this, 42, 22, textureX, textureY); // Stock bar
		gunModel[125] = new ModelRendererTurbo(this, 182, 22, textureX, textureY); // Stock bar
		gunModel[126] = new ModelRendererTurbo(this, 140, 54, textureX, textureY); // Stock bar
		gunModel[127] = new ModelRendererTurbo(this, 74, 41, textureX, textureY); // Stock bar
		gunModel[128] = new ModelRendererTurbo(this, 0, 42, textureX, textureY); // Stock bar
		gunModel[129] = new ModelRendererTurbo(this, 162, 21, textureX, textureY); // Stock
		gunModel[130] = new ModelRendererTurbo(this, 152, 39, textureX, textureY); // Stock bar
		gunModel[131] = new ModelRendererTurbo(this, 16, 41, textureX, textureY); // Stock bar
		gunModel[132] = new ModelRendererTurbo(this, 58, 41, textureX, textureY); // Stock bar
		gunModel[133] = new ModelRendererTurbo(this, 170, 54, textureX, textureY); // Stock
		gunModel[134] = new ModelRendererTurbo(this, 110, 54, textureX, textureY); // Stock
		gunModel[135] = new ModelRendererTurbo(this, 0, 55, textureX, textureY); // Stock
		gunModel[136] = new ModelRendererTurbo(this, 100, 23, textureX, textureY); // Stock
		gunModel[137] = new ModelRendererTurbo(this, 22, 21, textureX, textureY); // Stock
		gunModel[138] = new ModelRendererTurbo(this, 62, 25, textureX, textureY); // Stock
		gunModel[139] = new ModelRendererTurbo(this, 130, 54, textureX, textureY); // Stock
		gunModel[140] = new ModelRendererTurbo(this, 100, 54, textureX, textureY); // Butt plate
		gunModel[141] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[142] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[143] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[144] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[145] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[146] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[147] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[148] = new ModelRendererTurbo(this, 184, 53, textureX, textureY); // Butt teeth
		gunModel[149] = new ModelRendererTurbo(this, 38, 61, textureX, textureY); // Scope
		gunModel[150] = new ModelRendererTurbo(this, 54, 61, textureX, textureY); // Scope
		gunModel[151] = new ModelRendererTurbo(this, 58, 61, textureX, textureY); // Scope
		gunModel[152] = new ModelRendererTurbo(this, 62, 61, textureX, textureY); // Scope
		gunModel[153] = new ModelRendererTurbo(this, 66, 61, textureX, textureY); // Scope
		gunModel[154] = new ModelRendererTurbo(this, 140, 61, textureX, textureY); // Scope
		gunModel[155] = new ModelRendererTurbo(this, 144, 61, textureX, textureY); // Scope
		gunModel[156] = new ModelRendererTurbo(this, 192, 61, textureX, textureY); // Scope
		gunModel[157] = new ModelRendererTurbo(this, 204, 61, textureX, textureY); // Scope
		gunModel[158] = new ModelRendererTurbo(this, 86, 62, textureX, textureY); // Scope
		gunModel[159] = new ModelRendererTurbo(this, 90, 62, textureX, textureY); // Scope
		gunModel[160] = new ModelRendererTurbo(this, 94, 62, textureX, textureY); // Scope
		gunModel[161] = new ModelRendererTurbo(this, 62, 22, textureX, textureY); // Scope
		gunModel[162] = new ModelRendererTurbo(this, 182, 42, textureX, textureY); // Scope
		gunModel[163] = new ModelRendererTurbo(this, 130, 43, textureX, textureY); // Scope
		gunModel[164] = new ModelRendererTurbo(this, 144, 44, textureX, textureY); // Scope
		gunModel[165] = new ModelRendererTurbo(this, 158, 45, textureX, textureY); // Scope
		gunModel[166] = new ModelRendererTurbo(this, 0, 26, textureX, textureY); // Scope
		gunModel[167] = new ModelRendererTurbo(this, 120, 27, textureX, textureY); // Scope
		gunModel[168] = new ModelRendererTurbo(this, 140, 27, textureX, textureY); // Scope
		gunModel[169] = new ModelRendererTurbo(this, 182, 27, textureX, textureY); // Scope
		gunModel[170] = new ModelRendererTurbo(this, 42, 28, textureX, textureY); // Scope
		gunModel[171] = new ModelRendererTurbo(this, 86, 59, textureX, textureY); // Scope dial
		gunModel[172] = new ModelRendererTurbo(this, 160, 59, textureX, textureY); // Scope dial
		gunModel[173] = new ModelRendererTurbo(this, 168, 59, textureX, textureY); // Scope dial
		gunModel[174] = new ModelRendererTurbo(this, 176, 59, textureX, textureY); // Scope dial
		gunModel[175] = new ModelRendererTurbo(this, 184, 59, textureX, textureY); // Scope dial
		gunModel[176] = new ModelRendererTurbo(this, 6, 60, textureX, textureY); // Scope
		gunModel[177] = new ModelRendererTurbo(this, 12, 60, textureX, textureY); // Scope
		gunModel[178] = new ModelRendererTurbo(this, 42, 60, textureX, textureY); // Scope
		gunModel[179] = new ModelRendererTurbo(this, 48, 60, textureX, textureY); // Scope
		gunModel[180] = new ModelRendererTurbo(this, 70, 60, textureX, textureY); // Scope
		gunModel[181] = new ModelRendererTurbo(this, 150, 60, textureX, textureY); // Scope lens
		gunModel[182] = new ModelRendererTurbo(this, 150, 60, textureX, textureY); // Scope lens
		gunModel[183] = new ModelRendererTurbo(this, 150, 60, textureX, textureY); // Scope lens
		gunModel[184] = new ModelRendererTurbo(this, 196, 53, textureX, textureY); // Scope mount
		gunModel[185] = new ModelRendererTurbo(this, 26, 54, textureX, textureY); // Scope mount
		gunModel[186] = new ModelRendererTurbo(this, 58, 54, textureX, textureY); // Scope mount
		gunModel[187] = new ModelRendererTurbo(this, 112, 50, textureX, textureY); // Dish mount
		gunModel[188] = new ModelRendererTurbo(this, 120, 62, textureX, textureY); // Dish arm
		gunModel[189] = new ModelRendererTurbo(this, 124, 62, textureX, textureY); // Dish arm
		gunModel[190] = new ModelRendererTurbo(this, 196, 56, textureX, textureY); // Dish
		gunModel[191] = new ModelRendererTurbo(this, 164, 48, textureX, textureY); // Dish
		gunModel[192] = new ModelRendererTurbo(this, 26, 57, textureX, textureY); // Dish
		gunModel[193] = new ModelRendererTurbo(this, 34, 57, textureX, textureY); // Dish
		gunModel[194] = new ModelRendererTurbo(this, 150, 54, textureX, textureY); // Dish
		gunModel[195] = new ModelRendererTurbo(this, 38, 52, textureX, textureY); // Dish
		gunModel[196] = new ModelRendererTurbo(this, 54, 57, textureX, textureY); // Dish
		gunModel[197] = new ModelRendererTurbo(this, 34, 34, textureX, textureY); // Dish
		gunModel[198] = new ModelRendererTurbo(this, 62, 57, textureX, textureY); // Dish
		gunModel[199] = new ModelRendererTurbo(this, 18, 59, textureX, textureY); // Dish
		gunModel[200] = new ModelRendererTurbo(this, 38, 46, textureX, textureY); // Dish
		gunModel[201] = new ModelRendererTurbo(this, 78, 59, textureX, textureY); // Dish
		gunModel[202] = new ModelRendererTurbo(this, 10, 55, textureX, textureY); // Dish light
		gunModel[203] = new ModelRendererTurbo(this, 180, 54, textureX, textureY); // Trigger guard
		gunModel[204] = new ModelRendererTurbo(this, 78, 56, textureX, textureY); // Trigger guard
		gunModel[205] = new ModelRendererTurbo(this, 70, 54, textureX, textureY); // Trigger guard
		gunModel[206] = new ModelRendererTurbo(this, 204, 56, textureX, textureY); // Trigger
		gunModel[207] = new ModelRendererTurbo(this, 128, 62, textureX, textureY); // Trigger

		gunModel[0].addShapeBox(25.512F, -2.1F, -0.05F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -0.913F, -0.023F, -0.75F, -0.913F, -0.023F, -0.75F, -0.913F, -0.923F, 0F, -0.913F, -0.923F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(25.512F, -2.1F, 0.027F, 1, 1, 1, 0F, 0F, 0F, -0.023F, -0.75F, 0F, -0.023F, -0.75F, -0.05F, -0.89F, 0F, -0.05F, -0.89F, 0F, -0.913F, 0F, -0.75F, -0.913F, 0F, -0.75F, -0.886F, -0.954F, 0F, -0.886F, -0.954F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(25.512F, -2.05F, 0.073F, 1, 1, 1, 0F, 0F, 0F, -0.064F, -0.75F, 0F, -0.064F, -0.75F, -0.087F, -0.885F, 0F, -0.087F, -0.885F, 0F, -0.936F, 0F, -0.75F, -0.936F, 0F, -0.75F, -0.889F, -0.973F, 0F, -0.889F, -0.973F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(25.512F, -1.963F, 0.1F, 1, 1, 1, 0F, 0F, 0F, -0.088F, -0.75F, 0F, -0.088F, -0.75F, -0.101F, -0.912F, 0F, -0.101F, -0.912F, 0F, -0.976F, 0F, -0.75F, -0.976F, 0F, -0.75F, -0.923F, -1F, 0F, -0.923F, -1F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(25.512F, -1.886F, 0.073F, 1, 1, 1, 0F, 0F, -0.024F, -0.115F, -0.75F, -0.024F, -0.115F, -0.75F, -0.111F, -0.936F, 0F, -0.111F, -0.936F, 0F, -1F, -0.027F, -0.75F, -1F, -0.027F, -0.75F, -0.953F, -1F, 0F, -0.953F, -1F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(25.512F, -1.839F, 0.027F, 1, 1, 1, 0F, 0F, -0.064F, -0.11F, -0.75F, -0.064F, -0.11F, -0.75F, -0.114F, -0.977F, 0F, -0.114F, -0.977F, 0F, -1F, -0.046F, -0.75F, -1F, -0.046F, -0.75F, -0.973F, -1F, 0F, -0.973F, -1F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(25.512F, -1.812F, -0.05F, 1, 1, 1, 0F, 0F, -0.087F, -0.1F, -0.75F, -0.087F, -0.1F, -0.75F, -0.087F, -1F, 0F, -0.087F, -1F, 0F, -1F, -0.077F, -0.75F, -1F, -0.077F, -0.75F, -1F, -0.977F, 0F, -1F, -0.977F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(25.512F, -1.839F, -0.137F, 1, 1, 1, 0F, 0F, -0.114F, -0.087F, -0.75F, -0.114F, -0.087F, -0.75F, -0.064F, -1F, 0F, -0.064F, -1F, 0F, -0.973F, -0.11F, -0.75F, -0.973F, -0.11F, -0.75F, -1F, -0.936F, 0F, -1F, -0.936F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(25.512F, -1.886F, -0.188F, 1, 1, 1, 0F, 0F, -0.111F, -0.051F, -0.75F, -0.111F, -0.051F, -0.75F, -0.024F, -1F, 0F, -0.024F, -1F, 0F, -0.953F, -0.115F, -0.75F, -0.953F, -0.115F, -0.75F, -1F, -0.912F, 0F, -1F, -0.912F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(25.512F, -1.963F, -0.188F, 1, 1, 1, 0F, 0F, -0.101F, 0F, -0.75F, -0.101F, 0F, -0.75F, 0F, -1F, 0F, 0F, -1F, 0F, -0.923F, -0.088F, -0.75F, -0.923F, -0.088F, -0.75F, -0.976F, -0.912F, 0F, -0.976F, -0.912F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(25.512F, -2.05F, -0.188F, 1, 1, 1, 0F, 0F, -0.087F, 0F, -0.75F, -0.087F, 0F, -0.75F, 0F, -0.949F, 0F, 0F, -0.949F, 0F, -0.889F, -0.088F, -0.75F, -0.889F, -0.088F, -0.75F, -0.936F, -0.885F, 0F, -0.936F, -0.885F); // Muzzle
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(25.512F, -2.1F, -0.137F, 1, 1, 1, 0F, 0F, -0.05F, 0F, -0.75F, -0.05F, 0F, -0.75F, 0F, -0.913F, 0F, 0F, -0.913F, 0F, -0.886F, -0.064F, -0.75F, -0.886F, -0.064F, -0.75F, -0.913F, -0.89F, 0F, -0.913F, -0.89F); // Muzzle
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(25.488F, -2.025F, -0.112F, 1, 1, 1, 0F, 0F, 0F, -0.065F, -0.95F, 0F, -0.065F, -0.95F, 0F, -0.841F, 0F, 0F, -0.841F, 0F, -0.934F, 0F, -0.95F, -0.934F, 0F, -0.95F, -0.934F, -0.776F, 0F, -0.934F, -0.776F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(25.488F, -1.959F, -0.112F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -0.776F, 0F, 0F, -0.776F, 0F, -0.907F, 0F, -0.95F, -0.907F, 0F, -0.95F, -0.907F, -0.776F, 0F, -0.907F, -0.776F); // Bore
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(25.488F, -1.866F, -0.112F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -0.776F, 0F, 0F, -0.776F, 0F, -0.934F, -0.065F, -0.95F, -0.934F, -0.065F, -0.95F, -0.934F, -0.841F, 0F, -0.934F, -0.841F); // Bore
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(25.438F, -2.2F, -0.21F, 1, 1, 2, 0F, 0F, 0F, -0.133F, -0.85F, -0.075F, -0.153F, -0.85F, -0.075F, -1.733F, 0F, 0F, -1.713F, 0F, -0.923F, 0F, -0.85F, -0.868F, -0.054F, -0.85F, -0.868F, -1.634F, 0F, -0.923F, -1.58F); // Muzzle
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(25.438F, -2.123F, -0.288F, 1, 1, 3, 0F, 0F, 0F, -0.078F, -0.85F, -0.055F, -0.132F, -0.85F, -0.055F, -2.556F, 0F, 0F, -2.502F, 0F, -0.867F, 0F, -0.85F, -0.846F, -0.076F, -0.85F, -0.846F, -2.5F, 0F, -0.867F, -2.424F); // Muzzle
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(25.438F, -1.99F, -0.288F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.85F, -0.021F, -0.076F, -0.85F, -0.021F, -2.5F, 0F, 0F, -2.424F, 0F, -0.845F, 0F, -0.85F, -0.866F, -0.076F, -0.85F, -0.866F, -2.5F, 0F, -0.845F, -2.424F); // Muzzle
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(25.438F, -1.856F, -0.288F, 1, 1, 3, 0F, 0F, -0.021F, 0F, -0.85F, 0F, -0.076F, -0.85F, 0F, -2.5F, 0F, -0.021F, -2.424F, 0F, -0.846F, -0.078F, -0.85F, -0.901F, -0.132F, -0.85F, -0.901F, -2.556F, 0F, -0.846F, -2.502F); // Muzzle
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(25.438F, -1.757F, -0.21F, 1, 1, 2, 0F, 0F, -0.055F, 0F, -0.85F, 0F, -0.054F, -0.85F, 0F, -1.634F, 0F, -0.055F, -1.58F, 0F, -0.868F, -0.133F, -0.85F, -0.943F, -0.153F, -0.85F, -0.943F, -1.733F, 0F, -0.868F, -1.713F); // Muzzle
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(24.462F, -2.2F, -0.21F, 4, 1, 2, 0F, 0F, 0F, -0.133F, -3.024F, 0F, -0.133F, -3.024F, 0F, -1.713F, 0F, 0F, -1.713F, 0F, -0.923F, 0F, -3.024F, -0.923F, 0F, -3.024F, -0.923F, -1.58F, 0F, -0.923F, -1.58F); // Muzzle
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(24.462F, -2.123F, -0.288F, 4, 1, 3, 0F, 0F, 0F, -0.078F, -3.024F, 0F, -0.078F, -3.024F, 0F, -2.502F, 0F, 0F, -2.502F, 0F, -0.867F, 0F, -3.024F, -0.867F, 0F, -3.024F, -0.867F, -2.424F, 0F, -0.867F, -2.424F); // Muzzle
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(24.462F, -1.99F, -0.288F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.024F, 0F, 0F, -3.024F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -0.845F, 0F, -3.024F, -0.845F, 0F, -3.024F, -0.845F, -2.424F, 0F, -0.845F, -2.424F); // Muzzle
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(24.462F, -1.835F, -0.288F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.024F, 0F, 0F, -3.024F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -0.867F, -0.078F, -3.024F, -0.867F, -0.078F, -3.024F, -0.867F, -2.502F, 0F, -0.867F, -2.502F); // Muzzle
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(24.462F, -1.702F, -0.21F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.024F, 0F, 0F, -3.024F, 0F, -1.58F, 0F, 0F, -1.58F, 0F, -0.923F, -0.133F, -3.024F, -0.923F, -0.133F, -3.024F, -0.923F, -1.713F, 0F, -0.923F, -1.713F); // Muzzle
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(24.812F, -2.231F, -0.05F, 3, 1, 1, 0F, 0F, 0F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -0.931F, 0F, -2.4F, -0.931F, 0F, -2.4F, -0.931F, -0.9F, 0F, -0.931F, -0.9F); // Muzzle light
		gunModel[25].setRotationPoint(0F, 0F, 0F);
		gunModel[25].glow = true;

		gunModel[26].addShapeBox(24.812F, -2.173F, 0.141F, 3, 1, 1, 0F, 0F, 0F, -0.049F, -2.4F, 0F, -0.049F, -2.4F, -0.07F, -0.88F, 0F, -0.07F, -0.88F, 0F, -0.952F, 0F, -2.4F, -0.952F, 0F, -2.4F, -0.881F, -0.929F, 0F, -0.881F, -0.929F); // Muzzle light
		gunModel[26].setRotationPoint(0F, 0F, 0F);
		gunModel[26].glow = true;

		gunModel[27].addShapeBox(24.812F, -1.962F, 0.25F, 3, 1, 1, 0F, 0F, 0F, -0.069F, -2.4F, 0F, -0.069F, -2.4F, -0.1F, -0.931F, 0F, -0.1F, -0.931F, 0F, -1F, 0F, -2.4F, -1F, 0F, -2.4F, -0.9F, -1F, 0F, -0.9F, -1F); // Muzzle light
		gunModel[27].setRotationPoint(0F, 0F, 0F);
		gunModel[27].glow = true;

		gunModel[28].addShapeBox(24.812F, -1.771F, 0.141F, 3, 1, 1, 0F, 0F, -0.049F, -0.12F, -2.4F, -0.049F, -0.12F, -2.4F, -0.119F, -0.951F, 0F, -0.119F, -0.951F, 0F, -1F, -0.071F, -2.4F, -1F, -0.071F, -2.4F, -0.929F, -1F, 0F, -0.929F, -1F); // Muzzle light
		gunModel[28].setRotationPoint(0F, 0F, 0F);
		gunModel[28].glow = true;

		gunModel[29].addShapeBox(24.812F, -1.662F, -0.05F, 3, 1, 1, 0F, 0F, -0.068F, -0.1F, -2.4F, -0.068F, -0.1F, -2.4F, -0.068F, -1F, 0F, -0.068F, -1F, 0F, -1F, -0.1F, -2.4F, -1F, -0.1F, -2.4F, -1F, -1F, 0F, -1F, -1F); // Muzzle light
		gunModel[29].setRotationPoint(0F, 0F, 0F);
		gunModel[29].glow = true;

		gunModel[30].addShapeBox(24.812F, -1.771F, -0.261F, 3, 1, 1, 0F, 0F, -0.119F, -0.071F, -2.4F, -0.119F, -0.071F, -2.4F, -0.049F, -1F, 0F, -0.049F, -1F, 0F, -0.929F, -0.12F, -2.4F, -0.929F, -0.12F, -2.4F, -1F, -0.951F, 0F, -1F, -0.951F); // Muzzle light
		gunModel[30].setRotationPoint(0F, 0F, 0F);
		gunModel[30].glow = true;

		gunModel[31].addShapeBox(24.812F, -1.962F, -0.319F, 3, 1, 1, 0F, 0F, -0.1F, 0F, -2.4F, -0.1F, 0F, -2.4F, 0F, -1F, 0F, 0F, -1F, 0F, -0.9F, -0.069F, -2.4F, -0.9F, -0.069F, -2.4F, -1F, -0.931F, 0F, -1F, -0.931F); // Muzzle light
		gunModel[31].setRotationPoint(0F, 0F, 0F);
		gunModel[31].glow = true;

		gunModel[32].addShapeBox(24.812F, -2.173F, -0.261F, 3, 1, 1, 0F, 0F, -0.07F, 0F, -2.4F, -0.07F, 0F, -2.4F, 0F, -0.929F, 0F, 0F, -0.929F, 0F, -0.881F, -0.049F, -2.4F, -0.881F, -0.049F, -2.4F, -0.952F, -0.88F, 0F, -0.952F, -0.88F); // Muzzle light
		gunModel[32].setRotationPoint(0F, 0F, 0F);
		gunModel[32].glow = true;

		gunModel[33].addShapeBox(6.688F, -2.138F, -0.174F, 72, 1, 2, 0F, 0F, 0F, -0.11F, -54.226F, 0F, -0.11F, -54.226F, 0F, -1.762F, 0F, 0F, -1.762F, 0F, -0.936F, 0F, -54.226F, -0.936F, 0F, -54.226F, -0.936F, -1.652F, 0F, -0.936F, -1.652F); // Barrel
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(6.688F, -2.074F, -0.238F, 72, 1, 2, 0F, 0F, 0F, -0.064F, -54.226F, 0F, -0.064F, -54.226F, 0F, -1.588F, 0F, 0F, -1.588F, 0F, -0.89F, 0F, -54.226F, -0.89F, 0F, -54.226F, -0.89F, -1.524F, 0F, -0.89F, -1.524F); // Barrel
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(6.688F, -1.964F, -0.238F, 72, 1, 2, 0F, 0F, 0F, 0F, -54.226F, 0F, 0F, -54.226F, 0F, -1.524F, 0F, 0F, -1.524F, 0F, -0.872F, 0F, -54.226F, -0.872F, 0F, -54.226F, -0.872F, -1.524F, 0F, -0.872F, -1.524F); // Barrel
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(6.688F, -1.836F, -0.238F, 72, 1, 2, 0F, 0F, 0F, 0F, -54.226F, 0F, 0F, -54.226F, 0F, -1.524F, 0F, 0F, -1.524F, 0F, -0.89F, -0.064F, -54.226F, -0.89F, -0.064F, -54.226F, -0.89F, -1.588F, 0F, -0.89F, -1.588F); // Barrel
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(6.688F, -1.726F, -0.174F, 72, 1, 2, 0F, 0F, 0F, 0F, -54.226F, 0F, 0F, -54.226F, 0F, -1.652F, 0F, 0F, -1.652F, 0F, -0.936F, -0.11F, -54.226F, -0.936F, -0.11F, -54.226F, -0.936F, -1.762F, 0F, -0.936F, -1.762F); // Barrel
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(20.562F, -2.156F, -0.188F, 1, 1, 2, 0F, 0F, 0F, -0.119F, -0.874F, 0F, -0.119F, -0.874F, 0F, -1.743F, 0F, 0F, -1.743F, 0F, -0.932F, 0F, -0.874F, -0.932F, 0F, -0.874F, -0.932F, -1.624F, 0F, -0.932F, -1.624F); // Barrel ring
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(20.562F, -2.088F, -0.256F, 1, 1, 3, 0F, 0F, 0F, -0.068F, -0.874F, 0F, -0.068F, -0.874F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -0.881F, 0F, -0.874F, -0.881F, 0F, -0.874F, -0.881F, -2.488F, 0F, -0.881F, -2.488F); // Barrel ring
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(20.562F, -1.969F, -0.256F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -2.488F, 0F, 0F, -2.488F, 0F, -0.862F, 0F, -0.874F, -0.862F, 0F, -0.874F, -0.862F, -2.488F, 0F, -0.862F, -2.488F); // Barrel ring
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(20.562F, -1.831F, -0.256F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -2.488F, 0F, 0F, -2.488F, 0F, -0.881F, -0.068F, -0.874F, -0.881F, -0.068F, -0.874F, -0.881F, -2.556F, 0F, -0.881F, -2.556F); // Barrel ring
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(20.562F, -1.712F, -0.188F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.932F, -0.119F, -0.874F, -0.932F, -0.119F, -0.874F, -0.932F, -1.743F, 0F, -0.932F, -1.743F); // Barrel ring
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(16.312F, -2.156F, -0.188F, 1, 1, 2, 0F, 0F, 0F, -0.119F, -0.874F, 0F, -0.119F, -0.874F, 0F, -1.743F, 0F, 0F, -1.743F, 0F, -0.932F, 0F, -0.874F, -0.932F, 0F, -0.874F, -0.932F, -1.624F, 0F, -0.932F, -1.624F); // Barrel ring
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(16.312F, -2.088F, -0.256F, 1, 1, 3, 0F, 0F, 0F, -0.068F, -0.874F, 0F, -0.068F, -0.874F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -0.881F, 0F, -0.874F, -0.881F, 0F, -0.874F, -0.881F, -2.488F, 0F, -0.881F, -2.488F); // Barrel ring
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(16.312F, -1.969F, -0.256F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -2.488F, 0F, 0F, -2.488F, 0F, -0.862F, 0F, -0.874F, -0.862F, 0F, -0.874F, -0.862F, -2.488F, 0F, -0.862F, -2.488F); // Barrel ring
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(16.312F, -1.831F, -0.256F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -2.488F, 0F, 0F, -2.488F, 0F, -0.881F, -0.068F, -0.874F, -0.881F, -0.068F, -0.874F, -0.881F, -2.556F, 0F, -0.881F, -2.556F); // Barrel ring
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(16.312F, -1.712F, -0.188F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.932F, -0.119F, -0.874F, -0.932F, -0.119F, -0.874F, -0.932F, -1.743F, 0F, -0.932F, -1.743F); // Barrel ring
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(12.062F, -2.156F, -0.188F, 1, 1, 2, 0F, 0F, 0F, -0.119F, -0.874F, 0F, -0.119F, -0.874F, 0F, -1.743F, 0F, 0F, -1.743F, 0F, -0.932F, 0F, -0.874F, -0.932F, 0F, -0.874F, -0.932F, -1.624F, 0F, -0.932F, -1.624F); // Barrel ring
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(12.062F, -2.088F, -0.256F, 1, 1, 3, 0F, 0F, 0F, -0.068F, -0.874F, 0F, -0.068F, -0.874F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -0.881F, 0F, -0.874F, -0.881F, 0F, -0.874F, -0.881F, -2.488F, 0F, -0.881F, -2.488F); // Barrel ring
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(12.062F, -1.969F, -0.256F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -2.488F, 0F, 0F, -2.488F, 0F, -0.862F, 0F, -0.874F, -0.862F, 0F, -0.874F, -0.862F, -2.488F, 0F, -0.862F, -2.488F); // Barrel ring
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(12.062F, -1.831F, -0.256F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -2.488F, 0F, 0F, -2.488F, 0F, -0.881F, -0.068F, -0.874F, -0.881F, -0.068F, -0.874F, -0.881F, -2.556F, 0F, -0.881F, -2.556F); // Barrel ring
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(12.062F, -1.712F, -0.188F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.932F, -0.119F, -0.874F, -0.932F, -0.119F, -0.874F, -0.932F, -1.743F, 0F, -0.932F, -1.743F); // Barrel ring
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(24.725F, -2.588F, -0.062F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.737F, 0F, 0F, -1.737F, 0F, -0.876F, 0F, 0F, -0.876F, 0F, -1.562F, 0F, -1.737F, -1.562F, 0F, -1.737F, -1.562F, -0.876F, 0F, -1.562F, -0.876F); // Front sight
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(24.525F, -2.588F, -0.062F, 2, 2, 1, 0F, 0F, -0.376F, 0F, -1.8F, 0F, 0F, -1.8F, 0F, -0.876F, 0F, -0.376F, -0.876F, 0F, -1.562F, 0F, -1.8F, -1.562F, 0F, -1.8F, -1.562F, -0.876F, 0F, -1.562F, -0.876F); // Front sight
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(24.688F, -1.7F, -0.062F, 2, 1, 1, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -0.876F, 0F, 0F, -0.876F, 0F, -0.8F, 0F, -1.7F, -0.8F, 0F, -1.7F, -0.8F, -0.876F, 0F, -0.8F, -0.876F); // Front sight
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(10.188F, -2.562F, -0.488F, 1, 4, 4, 0F, 0F, -0.174F, 0F, -1F, 0F, -0.14F, -1F, 0F, -3.164F, 0F, -0.174F, -3.024F, -0.774F, -3.376F, 0F, -0.226F, -3.55F, -0.14F, -0.226F, -3.55F, -3.164F, -0.774F, -3.376F, -3.024F); // Upper body
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(10.188F, -2.388F, -0.488F, 2, 4, 4, 0F, 0F, -0.338F, 0F, -2F, 0F, 0F, -2F, 0F, -3.024F, 0F, -0.338F, -3.024F, -0.794F, -3.662F, 0F, -1.206F, -3.55F, 0F, -1.206F, -3.55F, -3.024F, -0.794F, -3.662F, -3.024F); // Upper body
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(9.312F, -2.8F, -0.488F, 1, 4, 4, 0F, 0F, -0.175F, 0F, -1F, 0F, -0.14F, -1F, 0F, -3.164F, 0F, -0.175F, -3.024F, -0.876F, -3.588F, 0F, -0.124F, -3.762F, -0.14F, -0.124F, -3.762F, -3.164F, -0.876F, -3.588F, -3.024F); // Upper body
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(9.312F, -2.625F, -0.488F, 4, 3, 4, 0F, 0F, 0F, 0F, -3.124F, -0.237F, 0F, -3.124F, -0.237F, -3.024F, 0F, 0F, -3.024F, 0F, -2.425F, 0F, -3.124F, -2.425F, 0F, -3.124F, -2.425F, -3.024F, 0F, -2.425F, -3.024F); // Upper body
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(8.188F, -2.938F, -0.488F, 5, 1, 4, 0F, 0F, 0F, -0.14F, -3.876F, -0.138F, -0.14F, -3.876F, -0.138F, -3.164F, 0F, 0F, -3.164F, 0F, -0.824F, 0F, -3.876F, -0.687F, 0F, -3.876F, -0.687F, -3.024F, 0F, -0.824F, -3.024F); // Upper body
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(8.188F, -2.762F, -0.488F, 5, 3, 4, 0F, 0F, 0F, 0F, -3.876F, -0.137F, 0F, -3.876F, -0.137F, -3.024F, 0F, 0F, -3.024F, 0F, -2.288F, 0F, -3.876F, -2.288F, 0F, -3.876F, -2.288F, -3.024F, 0F, -2.288F, -3.024F); // Upper body
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(7.188F, -2.962F, -0.488F, 5, 1, 4, 0F, 0F, 0F, -0.14F, -4F, -0.024F, -0.14F, -4F, -0.024F, -3.164F, 0F, 0F, -3.164F, 0F, -0.826F, 0F, -4F, -0.8F, 0F, -4F, -0.8F, -3.024F, 0F, -0.826F, -3.024F); // Upper body
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(7.188F, -2.788F, -0.488F, 5, 3, 4, 0F, 0F, 0F, 0F, -4F, -0.026F, 0F, -4F, -0.026F, -3.024F, 0F, 0F, -3.024F, 0F, -2.262F, 0F, -4F, -2.262F, 0F, -4F, -2.262F, -3.024F, 0F, -2.262F, -3.024F); // Upper body
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(4.037F, -2.962F, -0.488F, 13, 1, 4, 0F, 0F, -0.024F, -0.14F, -9.849F, 0F, -0.14F, -9.849F, 0F, -3.164F, 0F, -0.024F, -3.164F, 0F, -0.8F, 0F, -9.849F, -0.826F, 0F, -9.849F, -0.826F, -3.024F, 0F, -0.8F, -3.024F); // Upper body
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(4.037F, -2.788F, -0.488F, 13, 3, 4, 0F, 0F, -0.026F, 0F, -9.849F, 0F, 0F, -9.849F, 0F, -3.024F, 0F, -0.026F, -3.024F, 0F, -2.262F, 0F, -9.849F, -2.262F, 0F, -9.849F, -2.262F, -3.024F, 0F, -2.262F, -3.024F); // Upper body
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(8.538F, -2.662F, -0.5F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -3F, 0F, 0F, -3F, 0F, -0.888F, 0F, -0.8F, -0.888F, 0F, -0.8F, -0.888F, -3F, 0F, -0.888F, -3F); // Vent light
		gunModel[66].setRotationPoint(0F, 0F, 0F);
		gunModel[66].glow = true;

		gunModel[67].addShapeBox(7.038F, -2.138F, -0.562F, 1, 3, 5, 0F, 0F, -0.1F, 0F, -1F, 0F, -0.079F, -1F, 0F, -3.955F, 0F, -0.1F, -3.876F, -0.482F, -2.35F, 0F, -0.518F, -2.45F, -0.079F, -0.518F, -2.45F, -3.955F, -0.482F, -2.35F, -3.876F); // Lower body
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(7.038F, -2.038F, -0.562F, 3, 3, 5, 0F, 0F, 0F, 0F, -2.538F, -0.55F, 0F, -2.538F, -0.55F, -3.876F, 0F, 0F, -3.876F, 0F, -2.312F, 0F, -2.538F, -2.6F, 0F, -2.538F, -2.6F, -3.876F, 0F, -2.312F, -3.876F); // Lower body
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(7.038F, -1.638F, -0.562F, 1, 3, 5, 0F, -0.509F, 0F, 0F, -0.491F, -0.1F, -0.079F, -0.491F, -0.1F, -3.955F, -0.509F, 0F, -3.876F, 0F, -2.712F, 0F, -1F, -2.612F, -0.079F, -1F, -2.612F, -3.955F, 0F, -2.712F, -3.876F); // Lower body
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(6.312F, -2.15F, -0.562F, 3, 1, 5, 0F, 0F, 0F, -0.079F, -2.274F, -0.012F, -0.079F, -2.274F, -0.012F, -3.955F, 0F, 0F, -3.955F, 0F, -0.9F, 0F, -2.274F, -0.888F, 0F, -2.274F, -0.888F, -3.876F, 0F, -0.9F, -3.876F); // Lower body
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(6.312F, -2.05F, -0.562F, 4, 5, 5, 0F, 0F, 0F, 0F, -3.274F, -0.012F, 0F, -3.274F, -0.012F, -3.876F, 0F, 0F, -3.876F, 0F, -3.875F, 0F, -3.274F, -4.3F, 0F, -3.274F, -4.3F, -3.876F, 0F, -3.875F, -3.876F); // Lower body
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(6.312F, -1.35F, -0.562F, 1, 4, 5, 0F, -0.726F, 0F, 0F, -0.274F, -0.1F, -0.079F, -0.274F, -0.1F, -3.955F, -0.726F, 0F, -3.876F, 0F, -3.575F, 0F, -1F, -3.475F, -0.079F, -1F, -3.475F, -3.955F, 0F, -3.575F, -3.876F); // Lower body
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(2.162F, -2.15F, -0.562F, 17, 1, 5, 0F, 0F, 0F, -0.079F, -12.85F, 0F, -0.079F, -12.85F, 0F, -3.955F, 0F, 0F, -3.955F, 0F, -0.9F, 0F, -12.85F, -0.9F, 0F, -12.85F, -0.9F, -3.876F, 0F, -0.9F, -3.876F); // Lower body
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(2.162F, -2.05F, -0.562F, 17, 5, 5, 0F, 0F, 0F, 0F, -12.85F, 0F, 0F, -12.85F, 0F, -3.876F, 0F, 0F, -3.876F, 0F, -3.875F, 0F, -12.85F, -3.875F, 0F, -12.85F, -3.875F, -3.876F, 0F, -3.875F, -3.876F); // Lower body
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(2.162F, -0.925F, -0.562F, 17, 1, 5, 0F, 0F, 0F, 0F, -12.85F, 0F, 0F, -12.85F, 0F, -3.876F, 0F, 0F, -3.876F, 0F, -0.9F, -0.079F, -12.85F, -0.9F, -0.079F, -12.85F, -0.9F, -3.955F, 0F, -0.9F, -3.955F); // Lower body
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(2.2F, -2.125F, -0.588F, 8, 3, 5, 0F, 0F, 0F, 0F, -6.188F, 0F, 0F, -6.188F, 0F, -3.824F, 0F, 0F, -3.824F, 0F, -2.463F, 0F, -6.188F, -2.463F, 0F, -6.188F, -2.463F, -3.824F, 0F, -2.463F, -3.824F); // Control panel
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(3.775F, -2.025F, -0.617F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.913F, 0F, 0F, -0.913F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -1.687F, 0F, -0.913F, -1.687F, 0F, -0.913F, -1.687F, -3.766F, 0F, -1.687F, -3.766F); // Panel light
		gunModel[77].setRotationPoint(0F, 0F, 0F);
		gunModel[77].glow = true;

		gunModel[78].addShapeBox(3.65F, -2.025F, -0.617F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.925F, 0F, 0F, -0.925F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -0.85F, 0F, -0.925F, -0.85F, 0F, -0.925F, -0.85F, -3.766F, 0F, -0.85F, -3.766F); // Panel light
		gunModel[78].setRotationPoint(0F, 0F, 0F);
		gunModel[78].glow = true;

		gunModel[79].addShapeBox(3.538F, -2.025F, -0.617F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.938F, 0F, 0F, -0.938F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -0.913F, 0F, -0.938F, -0.913F, 0F, -0.938F, -0.913F, -3.766F, 0F, -0.913F, -3.766F); // Panel light
		gunModel[79].setRotationPoint(0F, 0F, 0F);
		gunModel[79].glow = true;

		gunModel[80].addShapeBox(3.188F, -1.962F, -0.617F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -0.944F, 0F, -1.7F, -0.944F, 0F, -1.7F, -0.944F, -3.766F, 0F, -0.944F, -3.766F); // Panel light
		gunModel[80].setRotationPoint(0F, 0F, 0F);
		gunModel[80].glow = true;

		gunModel[81].addShapeBox(3.188F, -1.862F, -0.617F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -0.944F, 0F, -1.7F, -0.944F, 0F, -1.7F, -0.944F, -3.766F, 0F, -0.944F, -3.766F); // Panel light
		gunModel[81].setRotationPoint(0F, 0F, 0F);
		gunModel[81].glow = true;

		gunModel[82].addShapeBox(3.188F, -1.762F, -0.617F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -0.944F, 0F, -1.7F, -0.944F, 0F, -1.7F, -0.944F, -3.766F, 0F, -0.944F, -3.766F); // Panel light
		gunModel[82].setRotationPoint(0F, 0F, 0F);
		gunModel[82].glow = true;

		gunModel[83].addShapeBox(2.788F, -1.962F, -0.617F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.926F, 0F, 0F, -0.926F, 0F, -3.766F, 0F, 0F, -3.766F, -0.237F, -1.738F, 0F, -0.676F, -1.738F, 0F, -0.676F, -1.738F, -3.766F, -0.237F, -1.738F, -3.766F); // Panel light
		gunModel[83].setRotationPoint(0F, 0F, 0F);
		gunModel[83].glow = true;

		gunModel[84].addShapeBox(2.338F, -2F, -0.617F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.726F, 0F, 0F, -1.726F, 0F, -3.766F, 0F, 0F, -3.766F, 0F, -1.725F, 0F, -1.726F, -1.725F, 0F, -1.726F, -1.725F, -3.766F, 0F, -1.725F, -3.766F); // Panel light
		gunModel[84].setRotationPoint(0F, 0F, 0F);
		gunModel[84].glow = true;

		gunModel[85].addShapeBox(2.212F, -2.55F, -0.412F, 8, 1, 4, 0F, 0F, 0F, -0.06F, -6.15F, 0F, -0.06F, -6.15F, 0F, -3.236F, 0F, 0F, -3.236F, 0F, -0.925F, 0F, -6.15F, -0.925F, 0F, -6.15F, -0.925F, -3.176F, 0F, -0.925F, -3.176F); // Receiver top
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(2.212F, -2.475F, -0.412F, 8, 2, 4, 0F, 0F, 0F, 0F, -6.15F, 0F, 0F, -6.15F, 0F, -3.176F, 0F, 0F, -3.176F, 0F, -1.65F, 0F, -6.15F, -1.65F, 0F, -6.15F, -1.65F, -3.176F, 0F, -1.65F, -3.176F); // Receiver top
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(3.888F, -2.95F, 0.15F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.926F, -0.05F, 0F, -0.926F, -0.05F, -0.875F, 0F, 0F, -0.875F, 0F, -1.575F, 0F, -0.926F, -1.575F, 0F, -0.926F, -1.575F, -0.875F, 0F, -1.575F, -0.875F); // Handle post
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(3.762F, -2.95F, 0.13F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -0.835F, 0F, 0F, -0.835F, 0F, -1.575F, 0F, -0.874F, -1.575F, 0F, -0.874F, -1.575F, -0.835F, 0F, -1.575F, -0.835F); // Handle post
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(3.712F, -2.95F, 0.15F, 1, 2, 1, 0F, 0F, -0.075F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -0.875F, 0F, -0.075F, -0.875F, 0F, -1.575F, 0F, -0.95F, -1.575F, 0F, -0.95F, -1.575F, -0.875F, 0F, -1.575F, -0.875F); // Handle post
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(3.888F, -2.95F, -0.275F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.926F, -0.05F, 0F, -0.926F, -0.05F, -0.875F, 0F, 0F, -0.875F, 0F, -1.575F, 0F, -0.926F, -1.575F, 0F, -0.926F, -1.575F, -0.875F, 0F, -1.575F, -0.875F); // Handle post
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(3.762F, -2.95F, -0.295F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.874F, 0F, 0F, -0.874F, 0F, -0.835F, 0F, 0F, -0.835F, 0F, -1.575F, 0F, -0.874F, -1.575F, 0F, -0.874F, -1.575F, -0.835F, 0F, -1.575F, -0.835F); // Handle post
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(3.712F, -2.95F, -0.275F, 1, 2, 1, 0F, 0F, -0.075F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -0.875F, 0F, -0.075F, -0.875F, 0F, -1.575F, 0F, -0.95F, -1.575F, 0F, -0.95F, -1.575F, -0.875F, 0F, -1.575F, -0.875F); // Handle post
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(2.612F, -2.95F, 0.13F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.924F, -0.05F, 0F, -0.924F, -0.05F, -0.835F, 0F, 0F, -0.835F, 0F, -1.575F, 0F, -0.924F, -1.575F, 0F, -0.924F, -1.575F, -0.835F, 0F, -1.575F, -0.835F); // Handle post
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(2.488F, -2.95F, 0.13F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.876F, 0F, 0F, -0.876F, 0F, -0.835F, 0F, 0F, -0.835F, 0F, -1.575F, 0F, -0.876F, -1.575F, 0F, -0.876F, -1.575F, -0.835F, 0F, -1.575F, -0.835F); // Handle post
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(2.438F, -2.95F, 0.15F, 1, 2, 1, 0F, 0F, -0.075F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -0.875F, 0F, -0.075F, -0.875F, 0F, -1.575F, 0F, -0.95F, -1.575F, 0F, -0.95F, -1.575F, -0.875F, 0F, -1.575F, -0.875F); // Handle post
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(2.612F, -2.95F, -0.295F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.924F, -0.05F, 0F, -0.924F, -0.05F, -0.835F, 0F, 0F, -0.835F, 0F, -1.575F, 0F, -0.924F, -1.575F, 0F, -0.924F, -1.575F, -0.835F, 0F, -1.575F, -0.835F); // Handle post
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(2.488F, -2.95F, -0.295F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.876F, 0F, 0F, -0.876F, 0F, -0.835F, 0F, 0F, -0.835F, 0F, -1.575F, 0F, -0.876F, -1.575F, 0F, -0.876F, -1.575F, -0.835F, 0F, -1.575F, -0.835F); // Handle post
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(2.438F, -2.95F, -0.275F, 1, 2, 1, 0F, 0F, -0.075F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -0.875F, 0F, -0.075F, -0.875F, 0F, -1.575F, 0F, -0.95F, -1.575F, 0F, -0.95F, -1.575F, -0.875F, 0F, -1.575F, -0.875F); // Handle post
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(2.512F, -2.888F, 0.15F, 6, 1, 1, 0F, 0F, 0F, -0.037F, -4.624F, 0F, -0.037F, -4.624F, 0F, -0.912F, 0F, 0F, -0.912F, 0F, -0.963F, 0F, -4.624F, -0.963F, 0F, -4.624F, -0.963F, -0.875F, 0F, -0.963F, -0.875F); // Handle
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(2.512F, -2.851F, 0.15F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.624F, 0F, 0F, -4.624F, 0F, -0.875F, 0F, 0F, -0.875F, 0F, -0.948F, 0F, -4.624F, -0.948F, 0F, -4.624F, -0.948F, -0.875F, 0F, -0.948F, -0.875F); // Handle
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(2.512F, -2.799F, 0.15F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.624F, 0F, 0F, -4.624F, 0F, -0.875F, 0F, 0F, -0.875F, 0F, -0.963F, -0.037F, -4.624F, -0.963F, -0.037F, -4.624F, -0.963F, -0.912F, 0F, -0.963F, -0.912F); // Handle
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(2.512F, -2.888F, -0.275F, 6, 1, 1, 0F, 0F, 0F, -0.037F, -4.624F, 0F, -0.037F, -4.624F, 0F, -0.912F, 0F, 0F, -0.912F, 0F, -0.963F, 0F, -4.624F, -0.963F, 0F, -4.624F, -0.963F, -0.875F, 0F, -0.963F, -0.875F); // Handle
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(2.512F, -2.851F, -0.275F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.624F, 0F, 0F, -4.624F, 0F, -0.875F, 0F, 0F, -0.875F, 0F, -0.948F, 0F, -4.624F, -0.948F, 0F, -4.624F, -0.948F, -0.875F, 0F, -0.948F, -0.875F); // Handle
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(2.512F, -2.799F, -0.275F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.624F, 0F, 0F, -4.624F, 0F, -0.875F, 0F, 0F, -0.875F, 0F, -0.963F, -0.037F, -4.624F, -0.963F, -0.037F, -4.624F, -0.963F, -0.912F, 0F, -0.963F, -0.912F); // Handle
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(1.625F, -2.45F, -0.525F, 3, 1, 5, 0F, 0F, 0F, -0.08F, -2.437F, 0F, -0.08F, -2.437F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -0.9F, 0F, -2.437F, -0.9F, 0F, -2.437F, -0.9F, -3.95F, 0F, -0.9F, -3.95F); // Rear body
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(1.625F, -2.35F, -0.525F, 3, 6, 5, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -4.575F, 0F, -2.437F, -4.575F, 0F, -2.437F, -4.575F, -3.95F, 0F, -4.575F, -3.95F); // Rear body
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(1.625F, -0.925F, -0.525F, 3, 1, 5, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -0.9F, -0.08F, -2.437F, -0.9F, -0.08F, -2.437F, -0.9F, -4.03F, 0F, -0.9F, -4.03F); // Rear body
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(1.062F, -2.45F, -0.525F, 3, 1, 5, 0F, 0F, 0F, -0.08F, -2.437F, 0F, -0.08F, -2.437F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -0.9F, 0F, -2.437F, -0.9F, 0F, -2.437F, -0.9F, -3.95F, 0F, -0.9F, -3.95F); // Rear body
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(1.062F, -2.35F, -0.525F, 3, 7, 5, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -5.425F, 0F, -2.437F, -5.575F, 0F, -2.437F, -5.575F, -3.95F, 0F, -5.425F, -3.95F); // Rear body
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(1.062F, -0.925F, -0.525F, 1, 3, 5, 0F, -0.563F, 0F, 0F, -0.437F, -0.1F, -0.08F, -0.437F, -0.1F, -4.03F, -0.563F, 0F, -3.95F, 0F, -2.85F, 0F, -1F, -2.75F, -0.08F, -1F, -2.75F, -4.03F, 0F, -2.85F, -3.95F); // Rear body
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(0.5F, -2.45F, -0.525F, 3, 1, 5, 0F, 0F, 0F, -0.08F, -2.438F, 0F, -0.08F, -2.438F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -0.9F, 0F, -2.438F, -0.9F, 0F, -2.438F, -0.9F, -3.95F, 0F, -0.9F, -3.95F); // Rear body
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(0.5F, -2.35F, -0.525F, 3, 8, 5, 0F, 0F, 0F, 0F, -2.438F, 0F, 0F, -2.438F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -6.075F, 0F, -2.438F, -6.425F, 0F, -2.438F, -6.425F, -3.95F, 0F, -6.075F, -3.95F); // Rear body
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(0.5F, -0.775F, -0.525F, 1, 3, 5, 0F, -0.562F, 0F, 0F, -0.438F, -0.1F, -0.08F, -0.438F, -0.1F, -4.03F, -0.562F, 0F, -3.95F, 0F, -2.65F, 0F, -1F, -2.55F, -0.08F, -1F, -2.55F, -4.03F, 0F, -2.65F, -3.95F); // Rear body
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(0.288F, -2.45F, -0.525F, 1, 1, 5, 0F, 0F, 0F, -0.08F, -0.788F, 0F, -0.08F, -0.788F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -0.9F, 0F, -0.788F, -0.9F, 0F, -0.788F, -0.9F, -3.95F, 0F, -0.9F, -3.95F); // Rear body
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(0.288F, -2.35F, -0.525F, 2, 9, 5, 0F, 0F, 0F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -6.825F, 0F, -1.788F, -7.075F, 0F, -1.788F, -7.075F, -3.95F, 0F, -6.825F, -3.95F); // Rear body
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(0.288F, -0.425F, -0.525F, 1, 2, 5, 0F, -0.212F, 0F, 0F, -0.788F, -0.1F, -0.08F, -0.788F, -0.1F, -4.03F, -0.212F, 0F, -3.95F, 0F, -1.75F, 0F, -1F, -1.65F, -0.08F, -1F, -1.65F, -4.03F, 0F, -1.75F, -3.95F); // Rear body
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(0.212F, -2.45F, -0.525F, 1, 1, 5, 0F, 0F, -0.012F, -0.08F, -0.924F, 0F, -0.08F, -0.924F, 0F, -4.03F, 0F, -0.012F, -4.03F, 0F, -0.888F, 0F, -0.924F, -0.9F, 0F, -0.924F, -0.9F, -3.95F, 0F, -0.888F, -3.95F); // Rear body
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(0.212F, -2.35F, -0.525F, 1, 9, 5, 0F, 0F, -0.012F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -3.95F, 0F, -0.012F, -3.95F, 0F, -6.825F, 0F, -0.924F, -6.825F, 0F, -0.924F, -6.825F, -3.95F, 0F, -6.825F, -3.95F); // Rear body
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(0.212F, -0.175F, -0.525F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -0.9F, -0.08F, -0.924F, -0.9F, -0.08F, -0.924F, -0.9F, -4.03F, 0F, -0.9F, -4.03F); // Rear body
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(-0.25F, -2.438F, -0.525F, 1, 3, 5, 0F, -0.462F, 0F, -0.08F, -0.538F, -0.1F, 0F, -0.538F, -0.1F, -3.95F, -0.462F, 0F, -4.03F, 0F, -2.662F, -0.08F, -1F, -2.562F, 0F, -1F, -2.562F, -3.95F, 0F, -2.662F, -4.03F); // Rear body
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(-0.25F, -2.338F, -0.525F, 3, 9, 5, 0F, 0F, -0.338F, 0F, -2.538F, 0F, 0F, -2.538F, 0F, -3.95F, 0F, -0.338F, -3.95F, 0F, -6.837F, 0F, -2.538F, -6.837F, 0F, -2.538F, -6.837F, -3.95F, 0F, -6.837F, -3.95F); // Rear body
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(-0.25F, -0.175F, -0.525F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.538F, 0F, 0F, -1.538F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -0.9F, -0.08F, -1.538F, -0.9F, -0.08F, -1.538F, -0.9F, -4.03F, 0F, -0.9F, -4.03F); // Rear body
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(-1.625F, -2.1F, -0.45F, 6, 1, 4, 0F, 0F, 0F, -0.08F, -4.625F, 0F, -0.08F, -4.625F, 0F, -3.18F, 0F, 0F, -3.18F, 0F, -0.9F, 0F, -4.625F, -0.9F, 0F, -4.625F, -0.9F, -3.1F, 0F, -0.9F, -3.1F); // Stock bar
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(-1.625F, -2F, -0.45F, 6, 2, 4, 0F, 0F, 0F, 0F, -4.625F, 0F, 0F, -4.625F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -1.625F, 0F, -4.625F, -1.625F, 0F, -4.625F, -1.625F, -3.1F, 0F, -1.625F, -3.1F); // Stock bar
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(-1.625F, -1.625F, -0.45F, 6, 1, 4, 0F, 0F, 0F, 0F, -4.625F, 0F, 0F, -4.625F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.9F, -0.08F, -4.625F, -0.9F, -0.08F, -4.625F, -0.9F, -3.18F, 0F, -0.9F, -3.18F); // Stock bar
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(-2.288F, -2.45F, -0.45F, 1, 3, 4, 0F, 0F, -0.1F, 0F, -1F, 0F, -0.08F, -1F, 0F, -3.18F, 0F, -0.1F, -3.1F, -0.663F, -2.55F, 0F, -0.337F, -2.65F, -0.08F, -0.337F, -2.65F, -3.18F, -0.663F, -2.55F, -3.1F); // Stock bar
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(-2.288F, -2.35F, -0.45F, 3, 3, 4, 0F, 0F, 0F, 0F, -2.337F, -0.35F, 0F, -2.337F, -0.35F, -3.1F, 0F, 0F, -3.1F, 0F, -2.275F, 0F, -2.337F, -2.275F, 0F, -2.337F, -2.275F, -3.1F, 0F, -2.275F, -3.1F); // Stock bar
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(-2.288F, -1.625F, -0.45F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.337F, 0F, 0F, -2.337F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.9F, -0.08F, -2.337F, -0.9F, -0.08F, -2.337F, -0.9F, -3.18F, 0F, -0.9F, -3.18F); // Stock bar
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(-1.288F, -1.525F, -0.475F, 6, 6, 4, 0F, 0F, -1.025F, 0F, -4.962F, 0F, 0F, -4.962F, 0F, -3.05F, 0F, -1.025F, -3.05F, 0F, -4.55F, 0F, -4.962F, -4.55F, 0F, -4.962F, -4.55F, -3.05F, 0F, -4.55F, -3.05F); // Stock
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(-2.288F, -0.5F, -0.45F, 4, 1, 4, 0F, 0F, 0F, -0.08F, -3F, 0F, -0.08F, -3F, 0F, -3.18F, 0F, 0F, -3.18F, 0F, -0.9F, 0F, -3F, -0.9F, 0F, -3F, -0.9F, -3.1F, 0F, -0.9F, -3.1F); // Stock bar
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(-2.288F, -0.4F, -0.45F, 4, 1, 4, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.775F, 0F, -3F, -0.775F, 0F, -3F, -0.775F, -3.1F, 0F, -0.775F, -3.1F); // Stock bar
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(-2.288F, -0.175F, -0.45F, 4, 1, 4, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.9F, -0.08F, -3F, -0.9F, -0.08F, -3F, -0.9F, -3.18F, 0F, -0.9F, -3.18F); // Stock bar
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(-2.362F, -2.475F, -0.5F, 1, 1, 4, 0F, 0F, 0F, -0.09F, -0.926F, -0.025F, -0.09F, -0.926F, -0.025F, -3.09F, 0F, 0F, -3.09F, 0F, -0.887F, 0F, -0.926F, -0.863F, 0F, -0.926F, -0.863F, -3F, 0F, -0.887F, -3F); // Stock
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(-2.362F, -2.362F, -0.5F, 1, 9, 4, 0F, 0F, 0F, 0F, -0.926F, -0.024F, 0F, -0.926F, -0.024F, -3F, 0F, 0F, -3F, 0F, -6.826F, 0F, -0.926F, -6.826F, 0F, -0.926F, -6.826F, -3F, 0F, -6.826F, -3F); // Stock
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(-2.362F, -0.188F, -0.5F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.926F, 0F, 0F, -0.926F, 0F, -3F, 0F, 0F, -3F, 0F, -0.887F, -0.09F, -0.926F, -0.887F, -0.09F, -0.926F, -0.887F, -3.09F, 0F, -0.887F, -3.09F); // Stock
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(-3.712F, -2.5F, -0.5F, 6, 1, 4, 0F, 0F, 0F, -0.09F, -4.65F, -0.025F, -0.09F, -4.65F, -0.025F, -3.09F, 0F, 0F, -3.09F, 0F, -0.888F, 0F, -4.65F, -0.862F, 0F, -4.65F, -0.862F, -3F, 0F, -0.888F, -3F); // Stock
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(-3.712F, -2.388F, -0.5F, 6, 9, 4, 0F, 0F, 0F, 0F, -4.65F, -0.026F, 0F, -4.65F, -0.026F, -3F, 0F, 0F, -3F, 0F, -6.8F, 0F, -4.65F, -6.8F, 0F, -4.65F, -6.8F, -3F, 0F, -6.8F, -3F); // Stock
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(-3.712F, -0.188F, -0.5F, 6, 1, 4, 0F, 0F, 0F, 0F, -4.65F, 0F, 0F, -4.65F, 0F, -3F, 0F, 0F, -3F, 0F, -0.887F, -0.09F, -4.65F, -0.887F, -0.09F, -4.65F, -0.887F, -3.09F, 0F, -0.887F, -3.09F); // Stock
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(-2.462F, -1.5F, -0.425F, 1, 4, 4, 0F, 0F, 0F, 0F, -0.876F, 0F, 0F, -0.876F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -3.025F, 0F, -0.876F, -3.025F, 0F, -0.876F, -3.025F, -3.15F, 0F, -3.025F, -3.15F); // Stock
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(-3.788F, -2.5F, -0.425F, 1, 10, 4, 0F, 0F, 0F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -7.555F, 0F, -0.9F, -7.555F, 0F, -0.9F, -7.555F, -3.15F, 0F, -7.555F, -3.15F); // Butt plate
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(-3.888F, -2.325F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.863F, 0F, -0.75F, -0.863F, 0F, -0.75F, -0.863F, -3.976F, 0F, -0.863F, -3.976F); // Butt teeth
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(-3.888F, -2.05F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.862F, 0F, -0.75F, -0.862F, 0F, -0.75F, -0.862F, -3.976F, 0F, -0.862F, -3.976F); // Butt teeth
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(-3.888F, -1.775F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.863F, 0F, -0.75F, -0.863F, 0F, -0.75F, -0.863F, -3.976F, 0F, -0.863F, -3.976F); // Butt teeth
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(-3.888F, -1.5F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.862F, 0F, -0.75F, -0.862F, 0F, -0.75F, -0.862F, -3.976F, 0F, -0.862F, -3.976F); // Butt teeth
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(-3.888F, -1.225F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.863F, 0F, -0.75F, -0.863F, 0F, -0.75F, -0.863F, -3.976F, 0F, -0.863F, -3.976F); // Butt teeth
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(-3.888F, -0.95F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.862F, 0F, -0.75F, -0.862F, 0F, -0.75F, -0.862F, -3.976F, 0F, -0.862F, -3.976F); // Butt teeth
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(-3.888F, -0.675F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.863F, 0F, -0.75F, -0.863F, 0F, -0.75F, -0.863F, -3.976F, 0F, -0.863F, -3.976F); // Butt teeth
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(-3.888F, -0.4F, -0.512F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -0.862F, 0F, -0.75F, -0.862F, 0F, -0.75F, -0.862F, -3.976F, 0F, -0.862F, -3.976F); // Butt teeth
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(7.612F, -3.5F, -0.05F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -0.95F, -0.013F, -0.8F, -0.95F, -0.013F, -0.8F, -0.95F, -0.913F, 0F, -0.95F, -0.913F); // Scope
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(7.612F, -3.5F, 0.037F, 1, 1, 1, 0F, 0F, 0F, -0.013F, -0.8F, 0F, -0.013F, -0.8F, -0.05F, -0.9F, 0F, -0.05F, -0.9F, 0F, -0.95F, 0F, -0.8F, -0.95F, 0F, -0.8F, -0.913F, -0.936F, 0F, -0.913F, -0.936F); // Scope
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(7.612F, -3.45F, 0.101F, 1, 1, 1, 0F, 0F, 0F, -0.036F, -0.8F, 0F, -0.036F, -0.8F, -0.087F, -0.913F, 0F, -0.087F, -0.913F, 0F, -0.963F, 0F, -0.8F, -0.963F, 0F, -0.8F, -0.899F, -0.963F, 0F, -0.899F, -0.963F); // Scope
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(7.612F, -3.363F, 0.138F, 1, 1, 1, 0F, 0F, 0F, -0.05F, -0.8F, 0F, -0.05F, -0.8F, -0.101F, -0.95F, 0F, -0.101F, -0.95F, 0F, -0.986F, 0F, -0.8F, -0.986F, 0F, -0.8F, -0.913F, -1F, 0F, -0.913F, -1F); // Scope
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(7.612F, -3.276F, 0.101F, 1, 1, 1, 0F, 0F, -0.014F, -0.087F, -0.8F, -0.014F, -0.087F, -0.8F, -0.101F, -0.964F, 0F, -0.101F, -0.964F, 0F, -1F, -0.037F, -0.8F, -1F, -0.037F, -0.8F, -0.936F, -1F, 0F, -0.936F, -1F); // Scope
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(7.612F, -3.212F, 0.037F, 1, 1, 1, 0F, 0F, -0.037F, -0.1F, -0.8F, -0.037F, -0.1F, -0.8F, -0.087F, -0.987F, 0F, -0.087F, -0.987F, 0F, -1F, -0.064F, -0.8F, -1F, -0.064F, -0.8F, -0.963F, -1F, 0F, -0.963F, -1F); // Scope
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(7.612F, -3.175F, -0.05F, 1, 1, 1, 0F, 0F, -0.05F, -0.1F, -0.8F, -0.05F, -0.1F, -0.8F, -0.05F, -1F, 0F, -0.05F, -1F, 0F, -1F, -0.087F, -0.8F, -1F, -0.087F, -0.8F, -1F, -0.987F, 0F, -1F, -0.987F); // Scope
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(7.612F, -3.212F, -0.137F, 1, 1, 1, 0F, 0F, -0.087F, -0.087F, -0.8F, -0.087F, -0.087F, -0.8F, -0.037F, -1F, 0F, -0.037F, -1F, 0F, -0.963F, -0.1F, -0.8F, -0.963F, -0.1F, -0.8F, -1F, -0.964F, 0F, -1F, -0.964F); // Scope
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(7.612F, -3.276F, -0.188F, 1, 1, 1, 0F, 0F, -0.101F, -0.051F, -0.8F, -0.101F, -0.051F, -0.8F, -0.014F, -1F, 0F, -0.014F, -1F, 0F, -0.936F, -0.087F, -0.8F, -0.936F, -0.087F, -0.8F, -1F, -0.95F, 0F, -1F, -0.95F); // Scope
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(7.612F, -3.363F, -0.188F, 1, 1, 1, 0F, 0F, -0.101F, 0F, -0.8F, -0.101F, 0F, -0.8F, 0F, -1F, 0F, 0F, -1F, 0F, -0.913F, -0.05F, -0.8F, -0.913F, -0.05F, -0.8F, -0.986F, -0.95F, 0F, -0.986F, -0.95F); // Scope
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(7.612F, -3.45F, -0.188F, 1, 1, 1, 0F, 0F, -0.087F, 0F, -0.8F, -0.087F, 0F, -0.8F, 0F, -0.949F, 0F, 0F, -0.949F, 0F, -0.899F, -0.05F, -0.8F, -0.899F, -0.05F, -0.8F, -0.963F, -0.913F, 0F, -0.963F, -0.913F); // Scope
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(7.612F, -3.5F, -0.137F, 1, 1, 1, 0F, 0F, -0.05F, 0F, -0.8F, -0.05F, 0F, -0.8F, 0F, -0.913F, 0F, 0F, -0.913F, 0F, -0.913F, -0.036F, -0.8F, -0.913F, -0.036F, -0.8F, -0.95F, -0.9F, 0F, -0.95F, -0.9F); // Scope
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(6.412F, -3.5F, -0.137F, 5, 1, 2, 0F, 0F, 0F, -0.087F, -3.774F, 0F, -0.087F, -3.774F, 0F, -1.813F, 0F, 0F, -1.813F, 0F, -0.95F, 0F, -3.774F, -0.95F, 0F, -3.774F, -0.95F, -1.726F, 0F, -0.95F, -1.726F); // Scope
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(6.412F, -3.45F, -0.188F, 5, 1, 2, 0F, 0F, 0F, -0.051F, -3.774F, 0F, -0.051F, -3.774F, 0F, -1.675F, 0F, 0F, -1.675F, 0F, -0.913F, 0F, -3.774F, -0.913F, 0F, -3.774F, -0.913F, -1.624F, 0F, -0.913F, -1.624F); // Scope
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(6.412F, -3.363F, -0.188F, 5, 1, 2, 0F, 0F, 0F, 0F, -3.774F, 0F, 0F, -3.774F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.899F, 0F, -3.774F, -0.899F, 0F, -3.774F, -0.899F, -1.624F, 0F, -0.899F, -1.624F); // Scope
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(6.412F, -3.262F, -0.188F, 5, 1, 2, 0F, 0F, 0F, 0F, -3.774F, 0F, 0F, -3.774F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.913F, -0.051F, -3.774F, -0.913F, -0.051F, -3.774F, -0.913F, -1.675F, 0F, -0.913F, -1.675F); // Scope
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(6.412F, -3.175F, -0.137F, 5, 1, 2, 0F, 0F, 0F, 0F, -3.774F, 0F, 0F, -3.774F, 0F, -1.726F, 0F, 0F, -1.726F, 0F, -0.95F, -0.087F, -3.774F, -0.95F, -0.087F, -3.774F, -0.95F, -1.813F, 0F, -0.95F, -1.813F); // Scope
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(4.612F, -3.538F, -0.165F, 8, 1, 2, 0F, 0F, 0F, -0.105F, -6.174F, 0F, -0.105F, -6.174F, 0F, -1.775F, 0F, 0F, -1.775F, 0F, -0.939F, 0F, -6.174F, -0.939F, 0F, -6.174F, -0.939F, -1.67F, 0F, -0.939F, -1.67F); // Scope
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(4.612F, -3.477F, -0.225F, 8, 1, 2, 0F, 0F, 0F, -0.06F, -6.174F, 0F, -0.06F, -6.174F, 0F, -1.61F, 0F, 0F, -1.61F, 0F, -0.896F, 0F, -6.174F, -0.896F, 0F, -6.174F, -0.896F, -1.55F, 0F, -0.896F, -1.55F); // Scope
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(4.612F, -3.373F, -0.225F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.174F, 0F, 0F, -6.174F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -0.879F, 0F, -6.174F, -0.879F, 0F, -6.174F, -0.879F, -1.55F, 0F, -0.879F, -1.55F); // Scope
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(4.612F, -3.252F, -0.225F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.174F, 0F, 0F, -6.174F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -0.896F, -0.06F, -6.174F, -0.896F, -0.06F, -6.174F, -0.896F, -1.61F, 0F, -0.896F, -1.61F); // Scope
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(4.612F, -3.148F, -0.165F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.174F, 0F, 0F, -6.174F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -0.94F, -0.105F, -6.174F, -0.94F, -0.105F, -6.174F, -0.94F, -1.775F, 0F, -0.94F, -1.775F); // Scope
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(4.212F, -3.544F, -0.169F, 2, 1, 2, 0F, 0F, 0F, -0.107F, -1.6F, 0F, -0.107F, -1.6F, 0F, -1.769F, 0F, 0F, -1.769F, 0F, -0.938F, 0F, -1.6F, -0.938F, 0F, -1.6F, -0.938F, -1.662F, 0F, -0.938F, -1.662F); // Scope dial
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(4.212F, -3.482F, -0.231F, 2, 1, 2, 0F, 0F, 0F, -0.062F, -1.6F, 0F, -0.062F, -1.6F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -0.892F, 0F, -1.6F, -0.892F, 0F, -1.6F, -0.892F, -1.538F, 0F, -0.892F, -1.538F); // Scope dial
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(4.212F, -3.374F, -0.231F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.538F, 0F, 0F, -1.538F, 0F, -0.877F, 0F, -1.6F, -0.877F, 0F, -1.6F, -0.877F, -1.538F, 0F, -0.877F, -1.538F); // Scope dial
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(4.212F, -3.251F, -0.231F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.538F, 0F, 0F, -1.538F, 0F, -0.892F, -0.062F, -1.6F, -0.892F, -0.062F, -1.6F, -0.892F, -1.6F, 0F, -0.892F, -1.6F); // Scope dial
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(4.212F, -3.143F, -0.169F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.662F, 0F, 0F, -1.662F, 0F, -0.938F, -0.107F, -1.6F, -0.938F, -0.107F, -1.6F, -0.938F, -1.769F, 0F, -0.938F, -1.769F); // Scope dial
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(4.037F, -3.538F, -0.165F, 1, 1, 2, 0F, 0F, 0F, -0.105F, -0.825F, 0F, -0.105F, -0.825F, 0F, -1.775F, 0F, 0F, -1.775F, 0F, -0.939F, 0F, -0.825F, -0.939F, 0F, -0.825F, -0.939F, -1.67F, 0F, -0.939F, -1.67F); // Scope
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(4.037F, -3.477F, -0.225F, 1, 1, 2, 0F, 0F, 0F, -0.06F, -0.825F, 0F, -0.06F, -0.825F, 0F, -1.61F, 0F, 0F, -1.61F, 0F, -0.896F, 0F, -0.825F, -0.896F, 0F, -0.825F, -0.896F, -1.55F, 0F, -0.896F, -1.55F); // Scope
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(4.037F, -3.373F, -0.225F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.825F, 0F, 0F, -0.825F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -0.879F, 0F, -0.825F, -0.879F, 0F, -0.825F, -0.879F, -1.55F, 0F, -0.879F, -1.55F); // Scope
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(4.037F, -3.252F, -0.225F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.825F, 0F, 0F, -0.825F, 0F, -1.55F, 0F, 0F, -1.55F, 0F, -0.896F, -0.06F, -0.825F, -0.896F, -0.06F, -0.825F, -0.896F, -1.61F, 0F, -0.896F, -1.61F); // Scope
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(4.037F, -3.148F, -0.165F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.825F, 0F, 0F, -0.825F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -0.94F, -0.105F, -0.825F, -0.94F, -0.105F, -0.825F, -0.94F, -1.775F, 0F, -0.94F, -1.775F); // Scope
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(7.612F, -3.456F, -0.144F, 1, 1, 2, 0F, 0F, 0F, -0.084F, -0.95F, 0F, -0.084F, -0.95F, 0F, -1.796F, 0F, 0F, -1.796F, 0F, -0.916F, 0F, -0.95F, -0.916F, 0F, -0.95F, -0.916F, -1.712F, 0F, -0.916F, -1.712F); // Scope lens
		gunModel[181].setRotationPoint(0F, 0F, 0F);
		gunModel[181].glow = true;

		gunModel[182].addShapeBox(7.612F, -3.372F, -0.144F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -1.712F, 0F, 0F, -1.712F, 0F, -0.881F, 0F, -0.95F, -0.881F, 0F, -0.95F, -0.881F, -1.712F, 0F, -0.881F, -1.712F); // Scope lens
		gunModel[182].setRotationPoint(0F, 0F, 0F);
		gunModel[182].glow = true;

		gunModel[183].addShapeBox(7.612F, -3.253F, -0.144F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.95F, 0F, 0F, -0.95F, 0F, -1.712F, 0F, 0F, -1.712F, 0F, -0.916F, -0.084F, -0.95F, -0.916F, -0.084F, -0.95F, -0.916F, -1.796F, 0F, -0.916F, -1.796F); // Scope lens
		gunModel[183].setRotationPoint(0F, 0F, 0F);
		gunModel[183].glow = true;

		gunModel[184].addShapeBox(5.412F, -3.125F, -0.188F, 4, 1, 2, 0F, 0F, 0F, -0.04F, -3.224F, 0F, -0.04F, -3.224F, 0F, -1.664F, 0F, 0F, -1.664F, 0F, -0.95F, 0F, -3.224F, -0.95F, 0F, -3.224F, -0.95F, -1.624F, 0F, -0.95F, -1.624F); // Scope mount
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(5.412F, -3.075F, -0.188F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.875F, 0F, -3.224F, -0.875F, 0F, -3.224F, -0.875F, -1.624F, 0F, -0.875F, -1.624F); // Scope mount
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(5.412F, -2.95F, -0.188F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -1.624F, 0F, 0F, -1.624F, 0F, -0.95F, -0.04F, -3.224F, -0.95F, -0.04F, -3.224F, -0.95F, -1.664F, 0F, -0.95F, -1.664F); // Scope mount
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(5.238F, -3.775F, -0.112F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -0.776F, 0F, 0F, -0.776F, 0F, -1.725F, 0F, -0.75F, -1.725F, 0F, -0.75F, -1.725F, -0.776F, 0F, -1.725F, -0.776F); // Dish mount
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(5.314F, -3.928F, -0.075F, 1, 1, 1, 0F, -0.1F, 0F, 0F, -0.803F, -0.056F, 0F, -0.803F, -0.056F, -0.85F, -0.1F, 0F, -0.85F, 0F, -0.825F, 0F, -0.903F, -0.769F, 0F, -0.903F, -0.769F, -0.85F, 0F, -0.825F, -0.85F); // Dish arm
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(5.414F, -4.054F, -0.075F, 1, 1, 1, 0F, -0.075F, 0F, 0F, -0.828F, -0.058F, 0F, -0.828F, -0.058F, -0.85F, -0.075F, 0F, -0.85F, 0F, -0.874F, 0F, -0.903F, -0.818F, 0F, -0.903F, -0.818F, -0.85F, 0F, -0.874F, -0.85F); // Dish arm
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(5.675F, -4.525F, -0.338F, 1, 1, 3, 0F, 0F, -0.075F, 0F, -1F, 0F, -0.061F, -1F, 0F, -2.385F, 0F, -0.075F, -2.324F, -0.075F, -0.775F, 0F, -0.925F, -0.85F, -0.061F, -0.925F, -0.85F, -2.385F, -0.075F, -0.775F, -2.324F); // Dish
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(5.675F, -4.45F, -0.338F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.925F, -0.15F, 0F, -0.925F, -0.15F, -2.324F, 0F, 0F, -2.324F, 0F, -1.625F, 0F, -0.925F, -1.8F, 0F, -0.925F, -1.8F, -2.324F, 0F, -1.625F, -2.324F); // Dish
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(5.675F, -4.25F, -0.338F, 1, 1, 3, 0F, -0.075F, 0F, 0F, -0.925F, -0.075F, -0.061F, -0.925F, -0.075F, -2.385F, -0.075F, 0F, -2.324F, 0F, -0.825F, 0F, -1F, -0.75F, -0.061F, -1F, -0.75F, -2.385F, 0F, -0.825F, -2.324F); // Dish
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(5.462F, -4.625F, -0.338F, 1, 1, 3, 0F, 0F, -0.075F, 0F, -1F, 0F, -0.061F, -1F, 0F, -2.385F, 0F, -0.075F, -2.324F, -0.213F, -0.825F, 0F, -0.787F, -0.9F, -0.061F, -0.787F, -0.9F, -2.385F, -0.213F, -0.825F, -2.324F); // Dish
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(5.462F, -4.55F, -0.338F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.787F, -0.1F, 0F, -1.787F, -0.1F, -2.324F, 0F, 0F, -2.324F, 0F, -2.388F, 0F, -1.787F, -2.525F, 0F, -1.787F, -2.525F, -2.324F, 0F, -2.388F, -2.324F); // Dish
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(5.462F, -4.075F, -0.338F, 1, 2, 3, 0F, -0.213F, 0F, 0F, -0.787F, -0.075F, -0.061F, -0.787F, -0.075F, -2.385F, -0.213F, 0F, -2.324F, 0F, -1.863F, 0F, -1F, -1.787F, -0.061F, -1F, -1.787F, -2.385F, 0F, -1.863F, -2.324F); // Dish
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(5.312F, -4.638F, -0.338F, 1, 1, 3, 0F, 0F, 0F, -0.061F, -0.85F, -0.013F, -0.061F, -0.85F, -0.013F, -2.385F, 0F, 0F, -2.385F, 0F, -0.924F, 0F, -0.85F, -0.912F, 0F, -0.85F, -0.912F, -2.324F, 0F, -0.924F, -2.324F); // Dish
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(5.312F, -4.562F, -0.338F, 1, 3, 3, 0F, 0F, 0F, 0F, -0.85F, -0.012F, 0F, -0.85F, -0.012F, -2.324F, 0F, 0F, -2.324F, 0F, -2.413F, 0F, -0.85F, -2.376F, 0F, -0.85F, -2.376F, -2.324F, 0F, -2.413F, -2.324F); // Dish
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(5.312F, -3.975F, -0.338F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.85F, -0.037F, 0F, -0.85F, -0.037F, -2.324F, 0F, 0F, -2.324F, 0F, -0.925F, -0.061F, -0.85F, -0.887F, -0.061F, -0.85F, -0.887F, -2.385F, 0F, -0.925F, -2.385F); // Dish
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(5.238F, -4.638F, -0.338F, 1, 1, 3, 0F, -0.074F, 0F, -0.061F, -0.926F, -0.076F, 0F, -0.926F, -0.076F, -2.324F, -0.074F, 0F, -2.385F, 0F, -0.862F, -0.061F, -1F, -0.787F, 0F, -1F, -0.787F, -2.324F, 0F, -0.862F, -2.385F); // Dish
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(5.238F, -4.562F, -0.338F, 1, 3, 3, 0F, 0F, -0.137F, 0F, -0.926F, 0F, 0F, -0.926F, 0F, -2.324F, 0F, -0.137F, -2.324F, 0F, -2.613F, 0F, -0.926F, -2.413F, 0F, -0.926F, -2.413F, -2.324F, 0F, -2.613F, -2.324F); // Dish
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(5.238F, -4.175F, -0.338F, 1, 1, 3, 0F, 0F, -0.075F, -0.061F, -1F, 0F, 0F, -1F, 0F, -2.324F, 0F, -0.075F, -2.385F, -0.074F, -0.725F, -0.061F, -0.926F, -0.8F, 0F, -0.926F, -0.8F, -2.324F, -0.074F, -0.725F, -2.385F); // Dish
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(5.275F, -4.425F, -0.35F, 1, 2, 3, 0F, 0F, -0.063F, 0F, -0.987F, 0F, 0F, -0.987F, 0F, -2.3F, 0F, -0.063F, -2.3F, -0.475F, -1.787F, 0F, -0.513F, -1.85F, 0F, -0.513F, -1.85F, -2.3F, -0.475F, -1.787F, -2.3F); // Dish light
		gunModel[202].setRotationPoint(0F, 0F, 0F);
		gunModel[202].glow = true;

		gunModel[203].addShapeBox(1.527F, -0.856F, -0.125F, 1, 2, 1, 0F, -0.036F, 0F, 0F, -0.865F, -0.012F, 0F, -0.865F, -0.012F, -0.75F, -0.036F, 0F, -0.75F, 0F, -1.69F, 0F, -0.904F, -1.648F, 0F, -0.904F, -1.648F, -0.75F, 0F, -1.69F, -0.75F); // Trigger guard
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(1.349F, -0.546F, -0.125F, 1, 2, 1, 0F, -0.178F, 0F, 0F, -0.726F, -0.042F, 0F, -0.726F, -0.042F, -0.75F, -0.178F, 0F, -0.75F, 0F, -1.801F, 0F, -0.973F, -1.682F, 0F, -0.973F, -1.682F, -0.75F, 0F, -1.801F, -0.75F); // Trigger guard
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(0.361F, -0.347F, -0.125F, 5, 1, 1, 0F, 0F, -0.047F, 0F, -4.012F, 0F, 0F, -4.012F, 0F, -0.75F, 0F, -0.047F, -0.75F, -0.003F, -0.853F, 0F, -3.985F, -0.881F, 0F, -3.985F, -0.881F, -0.75F, -0.003F, -0.853F, -0.75F); // Trigger guard
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(0.926F, -0.764F, -0.075F, 1, 2, 1, 0F, 0F, -0.028F, 0F, -0.827F, 0F, 0F, -0.827F, 0F, -0.85F, 0F, -0.028F, -0.85F, -0.072F, -1.731F, 0F, -0.824F, -1.791F, 0F, -0.824F, -1.791F, -0.85F, -0.072F, -1.731F, -0.85F); // Trigger
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(0.998F, -0.555F, -0.075F, 1, 1, 1, 0F, 0F, -0.06F, 0F, -0.896F, 0F, 0F, -0.896F, 0F, -0.85F, 0F, -0.06F, -0.85F, -0.192F, -0.815F, 0F, -0.763F, -0.875F, 0F, -0.763F, -0.875F, -0.85F, -0.192F, -0.815F, -0.85F); // Trigger
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[3];
		ammoModel[0] = new ModelRendererTurbo(this, 78, 20, textureX, textureY); // Power pack
		ammoModel[1] = new ModelRendererTurbo(this, 186, 16, textureX, textureY); // Power pack
		ammoModel[2] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Power pack

		ammoModel[0].addShapeBox(2.712F, -1.3F, -0.425F, 7, 1, 4, 0F, 0F, 0F, -0.06F, -5.274F, 0F, -0.06F, -5.274F, 0F, -3.21F, 0F, 0F, -3.21F, 0F, -0.925F, 0F, -5.274F, -0.925F, 0F, -5.274F, -0.925F, -3.15F, 0F, -0.925F, -3.15F); // Power pack
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(2.712F, -1.225F, -0.425F, 7, 2, 4, 0F, 0F, 0F, 0F, -5.274F, 0F, 0F, -5.274F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -1.525F, 0F, -5.274F, -1.525F, 0F, -5.274F, -1.525F, -3.15F, 0F, -1.525F, -3.15F); // Power pack
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(2.712F, -0.75F, -0.425F, 7, 1, 4, 0F, 0F, 0F, 0F, -5.274F, 0F, 0F, -5.274F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -0.925F, -0.06F, -5.274F, -0.925F, -0.06F, -5.274F, -0.925F, -3.21F, 0F, -0.925F, -3.21F); // Power pack
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		hasFlash = true;
		muzzleFlashPoint = new Vector3f(25.762F / 16F, 1.913F / 16F, 0F);

		barrelAttachPoint = new Vector3f(25.762F / 16F, 1.913F / 16F, 0F);
		scopeAttachPoint = new Vector3f(5.812F / 16F, 2.962F / 16F, 0F);
		gripAttachPoint = new Vector3f(6.688F / 16F, 1F / 16F, 0F);
		stockAttachPoint = new Vector3f(-3.888F / 16F, 1.25F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
