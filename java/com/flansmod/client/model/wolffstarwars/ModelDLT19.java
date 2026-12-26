// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DLT19

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDLT19 extends ModelGun //Same as Filename
{
	int textureX = 208;
	int textureY = 208;

	public ModelDLT19() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[367];
		gunModel[0] = new ModelRendererTurbo(this, 134, 41, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 16, 140, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 82, 140, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 112, 140, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 120, 140, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 148, 140, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 62, 141, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 70, 141, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 90, 141, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 98, 141, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 8, 142, textureX, textureY); // Muzzle
		gunModel[11] = new ModelRendererTurbo(this, 24, 142, textureX, textureY); // Muzzle
		gunModel[12] = new ModelRendererTurbo(this, 62, 137, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 40, 15, textureX, textureY); // Bore
		gunModel[14] = new ModelRendererTurbo(this, 72, 131, textureX, textureY); // Bore
		gunModel[15] = new ModelRendererTurbo(this, 94, 131, textureX, textureY); // Bore
		gunModel[16] = new ModelRendererTurbo(this, 186, 138, textureX, textureY); // Bore
		gunModel[17] = new ModelRendererTurbo(this, 120, 71, textureX, textureY); // Muzzle
		gunModel[18] = new ModelRendererTurbo(this, 0, 49, textureX, textureY); // Muzzle
		gunModel[19] = new ModelRendererTurbo(this, 86, 52, textureX, textureY); // Muzzle
		gunModel[20] = new ModelRendererTurbo(this, 178, 52, textureX, textureY); // Muzzle
		gunModel[21] = new ModelRendererTurbo(this, 136, 71, textureX, textureY); // Muzzle
		gunModel[22] = new ModelRendererTurbo(this, 182, 109, textureX, textureY); // Flash hider
		gunModel[23] = new ModelRendererTurbo(this, 50, 60, textureX, textureY); // Flash hider
		gunModel[24] = new ModelRendererTurbo(this, 0, 62, textureX, textureY); // Flash hider
		gunModel[25] = new ModelRendererTurbo(this, 158, 62, textureX, textureY); // Flash hider
		gunModel[26] = new ModelRendererTurbo(this, 194, 109, textureX, textureY); // Flash hider
		gunModel[27] = new ModelRendererTurbo(this, 188, 46, textureX, textureY); // Flash hider
		gunModel[28] = new ModelRendererTurbo(this, 0, 36, textureX, textureY); // Flash hider
		gunModel[29] = new ModelRendererTurbo(this, 142, 36, textureX, textureY); // Flash hider
		gunModel[30] = new ModelRendererTurbo(this, 88, 37, textureX, textureY); // Flash hider
		gunModel[31] = new ModelRendererTurbo(this, 22, 47, textureX, textureY); // Flash hider
		gunModel[32] = new ModelRendererTurbo(this, 52, 114, textureX, textureY); // Flash hider
		gunModel[33] = new ModelRendererTurbo(this, 72, 53, textureX, textureY); // Flash hider
		gunModel[34] = new ModelRendererTurbo(this, 106, 93, textureX, textureY); // Flash hider
		gunModel[35] = new ModelRendererTurbo(this, 28, 94, textureX, textureY); // Flash hider
		gunModel[36] = new ModelRendererTurbo(this, 64, 114, textureX, textureY); // Flash hider
		gunModel[37] = new ModelRendererTurbo(this, 42, 94, textureX, textureY); // Barrel nut
		gunModel[38] = new ModelRendererTurbo(this, 50, 68, textureX, textureY); // Barrel nut
		gunModel[39] = new ModelRendererTurbo(this, 34, 69, textureX, textureY); // Barrel nut
		gunModel[40] = new ModelRendererTurbo(this, 174, 69, textureX, textureY); // Barrel nut
		gunModel[41] = new ModelRendererTurbo(this, 78, 94, textureX, textureY); // Barrel nut
		gunModel[42] = new ModelRendererTurbo(this, 14, 95, textureX, textureY); // Bipod mount
		gunModel[43] = new ModelRendererTurbo(this, 78, 83, textureX, textureY); // Bipod mount
		gunModel[44] = new ModelRendererTurbo(this, 196, 52, textureX, textureY); // Bipod mount
		gunModel[45] = new ModelRendererTurbo(this, 0, 56, textureX, textureY); // Bipod mount
		gunModel[46] = new ModelRendererTurbo(this, 106, 47, textureX, textureY); // Bipod mount
		gunModel[47] = new ModelRendererTurbo(this, 160, 56, textureX, textureY); // Bipod mount
		gunModel[48] = new ModelRendererTurbo(this, 76, 113, textureX, textureY); // Bipod mount
		gunModel[49] = new ModelRendererTurbo(this, 146, 105, textureX, textureY); // Bipod mount
		gunModel[50] = new ModelRendererTurbo(this, 158, 113, textureX, textureY); // Bipod mount
		gunModel[51] = new ModelRendererTurbo(this, 96, 27, textureX, textureY); // Front sight
		gunModel[52] = new ModelRendererTurbo(this, 34, 21, textureX, textureY); // Front sight
		gunModel[53] = new ModelRendererTurbo(this, 46, 41, textureX, textureY); // Front sight
		gunModel[54] = new ModelRendererTurbo(this, 140, 124, textureX, textureY); // Front sight
		gunModel[55] = new ModelRendererTurbo(this, 160, 130, textureX, textureY); // Front sight
		gunModel[56] = new ModelRendererTurbo(this, 134, 14, textureX, textureY); // Barrel jacket
		gunModel[57] = new ModelRendererTurbo(this, 162, 7, textureX, textureY); // Barrel jacket
		gunModel[58] = new ModelRendererTurbo(this, 50, 13, textureX, textureY); // Barrel jacket
		gunModel[59] = new ModelRendererTurbo(this, 92, 13, textureX, textureY); // Barrel jacket
		gunModel[60] = new ModelRendererTurbo(this, 0, 15, textureX, textureY); // Barrel jacket
		gunModel[61] = new ModelRendererTurbo(this, 112, 20, textureX, textureY); // Cooling fin
		gunModel[62] = new ModelRendererTurbo(this, 112, 20, textureX, textureY); // Cooling fin
		gunModel[63] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Cooling fin
		gunModel[64] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Cooling fin
		gunModel[65] = new ModelRendererTurbo(this, 146, 21, textureX, textureY); // Cooling fin
		gunModel[66] = new ModelRendererTurbo(this, 146, 21, textureX, textureY); // Cooling fin
		gunModel[67] = new ModelRendererTurbo(this, 112, 22, textureX, textureY); // Cooling fin
		gunModel[68] = new ModelRendererTurbo(this, 112, 22, textureX, textureY); // Cooling fin
		gunModel[69] = new ModelRendererTurbo(this, 0, 7, textureX, textureY); // Barrel jacket
		gunModel[70] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel jacket
		gunModel[71] = new ModelRendererTurbo(this, 58, 0, textureX, textureY); // Barrel jacket
		gunModel[72] = new ModelRendererTurbo(this, 116, 0, textureX, textureY); // Barrel jacket
		gunModel[73] = new ModelRendererTurbo(this, 56, 7, textureX, textureY); // Barrel jacket
		gunModel[74] = new ModelRendererTurbo(this, 112, 7, textureX, textureY); // Cooling fin
		gunModel[75] = new ModelRendererTurbo(this, 112, 7, textureX, textureY); // Cooling fin
		gunModel[76] = new ModelRendererTurbo(this, 112, 9, textureX, textureY); // Cooling fin
		gunModel[77] = new ModelRendererTurbo(this, 112, 9, textureX, textureY); // Cooling fin
		gunModel[78] = new ModelRendererTurbo(this, 112, 11, textureX, textureY); // Cooling fin
		gunModel[79] = new ModelRendererTurbo(this, 112, 11, textureX, textureY); // Cooling fin
		gunModel[80] = new ModelRendererTurbo(this, 0, 13, textureX, textureY); // Cooling fin
		gunModel[81] = new ModelRendererTurbo(this, 0, 13, textureX, textureY); // Cooling fin
		gunModel[82] = new ModelRendererTurbo(this, 120, 124, textureX, textureY); // Fin band
		gunModel[83] = new ModelRendererTurbo(this, 134, 83, textureX, textureY); // Fin band
		gunModel[84] = new ModelRendererTurbo(this, 148, 83, textureX, textureY); // Fin band
		gunModel[85] = new ModelRendererTurbo(this, 28, 86, textureX, textureY); // Fin band
		gunModel[86] = new ModelRendererTurbo(this, 130, 124, textureX, textureY); // Fin band
		gunModel[87] = new ModelRendererTurbo(this, 120, 124, textureX, textureY); // Fin band
		gunModel[88] = new ModelRendererTurbo(this, 134, 83, textureX, textureY); // Fin band
		gunModel[89] = new ModelRendererTurbo(this, 148, 83, textureX, textureY); // Fin band
		gunModel[90] = new ModelRendererTurbo(this, 28, 86, textureX, textureY); // Fin band
		gunModel[91] = new ModelRendererTurbo(this, 130, 124, textureX, textureY); // Fin band
		gunModel[92] = new ModelRendererTurbo(this, 120, 124, textureX, textureY); // Fin band
		gunModel[93] = new ModelRendererTurbo(this, 134, 83, textureX, textureY); // Fin band
		gunModel[94] = new ModelRendererTurbo(this, 148, 83, textureX, textureY); // Fin band
		gunModel[95] = new ModelRendererTurbo(this, 28, 86, textureX, textureY); // Fin band
		gunModel[96] = new ModelRendererTurbo(this, 130, 124, textureX, textureY); // Fin band
		gunModel[97] = new ModelRendererTurbo(this, 120, 124, textureX, textureY); // Fin band
		gunModel[98] = new ModelRendererTurbo(this, 134, 83, textureX, textureY); // Fin band
		gunModel[99] = new ModelRendererTurbo(this, 148, 83, textureX, textureY); // Fin band
		gunModel[100] = new ModelRendererTurbo(this, 28, 86, textureX, textureY); // Fin band
		gunModel[101] = new ModelRendererTurbo(this, 130, 124, textureX, textureY); // Fin band
		gunModel[102] = new ModelRendererTurbo(this, 18, 53, textureX, textureY); // Jacket ring
		gunModel[103] = new ModelRendererTurbo(this, 188, 38, textureX, textureY); // Jacket ring
		gunModel[104] = new ModelRendererTurbo(this, 46, 45, textureX, textureY); // Jacket ring
		gunModel[105] = new ModelRendererTurbo(this, 66, 45, textureX, textureY); // Jacket ring
		gunModel[106] = new ModelRendererTurbo(this, 36, 53, textureX, textureY); // Jacket ring
		gunModel[107] = new ModelRendererTurbo(this, 82, 39, textureX, textureY); // Jacket sight
		gunModel[108] = new ModelRendererTurbo(this, 82, 71, textureX, textureY); // Jacket sight
		gunModel[109] = new ModelRendererTurbo(this, 202, 76, textureX, textureY); // Jacket sight
		gunModel[110] = new ModelRendererTurbo(this, 84, 143, textureX, textureY); // Bipod clip
		gunModel[111] = new ModelRendererTurbo(this, 146, 23, textureX, textureY); // Barrel jacket
		gunModel[112] = new ModelRendererTurbo(this, 174, 0, textureX, textureY); // Barrel jacket
		gunModel[113] = new ModelRendererTurbo(this, 174, 14, textureX, textureY); // Barrel jacket
		gunModel[114] = new ModelRendererTurbo(this, 78, 20, textureX, textureY); // Barrel jacket
		gunModel[115] = new ModelRendererTurbo(this, 112, 24, textureX, textureY); // Barrel jacket
		gunModel[116] = new ModelRendererTurbo(this, 76, 106, textureX, textureY); // Jacket ring
		gunModel[117] = new ModelRendererTurbo(this, 42, 86, textureX, textureY); // Jacket ring
		gunModel[118] = new ModelRendererTurbo(this, 134, 91, textureX, textureY); // Jacket ring
		gunModel[119] = new ModelRendererTurbo(this, 148, 91, textureX, textureY); // Jacket ring
		gunModel[120] = new ModelRendererTurbo(this, 158, 106, textureX, textureY); // Jacket ring
		gunModel[121] = new ModelRendererTurbo(this, 56, 95, textureX, textureY); // Barrel latch
		gunModel[122] = new ModelRendererTurbo(this, 190, 69, textureX, textureY); // Barrel latch
		gunModel[123] = new ModelRendererTurbo(this, 0, 70, textureX, textureY); // Barrel latch
		gunModel[124] = new ModelRendererTurbo(this, 16, 70, textureX, textureY); // Barrel latch
		gunModel[125] = new ModelRendererTurbo(this, 0, 96, textureX, textureY); // Barrel latch
		gunModel[126] = new ModelRendererTurbo(this, 32, 82, textureX, textureY); // Rear sight
		gunModel[127] = new ModelRendererTurbo(this, 114, 78, textureX, textureY); // Rear sight
		gunModel[128] = new ModelRendererTurbo(this, 24, 36, textureX, textureY); // Rear sight
		gunModel[129] = new ModelRendererTurbo(this, 70, 95, textureX, textureY); // Rear sight
		gunModel[130] = new ModelRendererTurbo(this, 12, 120, textureX, textureY); // Sight wheel
		gunModel[131] = new ModelRendererTurbo(this, 36, 120, textureX, textureY); // Sight wheel
		gunModel[132] = new ModelRendererTurbo(this, 110, 120, textureX, textureY); // Sight wheel
		gunModel[133] = new ModelRendererTurbo(this, 122, 120, textureX, textureY); // Sight wheel
		gunModel[134] = new ModelRendererTurbo(this, 182, 98, textureX, textureY); // Receiver front
		gunModel[135] = new ModelRendererTurbo(this, 194, 59, textureX, textureY); // Receiver front
		gunModel[136] = new ModelRendererTurbo(this, 106, 99, textureX, textureY); // Receiver front
		gunModel[137] = new ModelRendererTurbo(this, 176, 32, textureX, textureY); // Receiver front
		gunModel[138] = new ModelRendererTurbo(this, 32, 31, textureX, textureY); // Receiver front
		gunModel[139] = new ModelRendererTurbo(this, 60, 33, textureX, textureY); // Receiver front
		gunModel[140] = new ModelRendererTurbo(this, 110, 105, textureX, textureY); // Receiver plate
		gunModel[141] = new ModelRendererTurbo(this, 122, 105, textureX, textureY); // Receiver plate
		gunModel[142] = new ModelRendererTurbo(this, 32, 25, textureX, textureY); // Receiver
		gunModel[143] = new ModelRendererTurbo(this, 0, 23, textureX, textureY); // Receiver
		gunModel[144] = new ModelRendererTurbo(this, 64, 27, textureX, textureY); // Receiver
		gunModel[145] = new ModelRendererTurbo(this, 104, 72, textureX, textureY); // Receiver
		gunModel[146] = new ModelRendererTurbo(this, 72, 59, textureX, textureY); // Receiver
		gunModel[147] = new ModelRendererTurbo(this, 50, 75, textureX, textureY); // Receiver
		gunModel[148] = new ModelRendererTurbo(this, 120, 99, textureX, textureY); // Receiver
		gunModel[149] = new ModelRendererTurbo(this, 14, 83, textureX, textureY); // Receiver
		gunModel[150] = new ModelRendererTurbo(this, 134, 99, textureX, textureY); // Receiver
		gunModel[151] = new ModelRendererTurbo(this, 0, 107, textureX, textureY); // Receiver
		gunModel[152] = new ModelRendererTurbo(this, 64, 83, textureX, textureY); // Receiver
		gunModel[153] = new ModelRendererTurbo(this, 134, 99, textureX, textureY); // Receiver
		gunModel[154] = new ModelRendererTurbo(this, 40, 106, textureX, textureY); // Receiver
		gunModel[155] = new ModelRendererTurbo(this, 124, 47, textureX, textureY); // Receiver
		gunModel[156] = new ModelRendererTurbo(this, 104, 58, textureX, textureY); // Receiver
		gunModel[157] = new ModelRendererTurbo(this, 32, 76, textureX, textureY); // Receiver
		gunModel[158] = new ModelRendererTurbo(this, 178, 59, textureX, textureY); // Receiver
		gunModel[159] = new ModelRendererTurbo(this, 170, 76, textureX, textureY); // Receiver
		gunModel[160] = new ModelRendererTurbo(this, 60, 39, textureX, textureY); // Receiver
		gunModel[161] = new ModelRendererTurbo(this, 166, 38, textureX, textureY); // Receiver
		gunModel[162] = new ModelRendererTurbo(this, 24, 41, textureX, textureY); // Receiver
		gunModel[163] = new ModelRendererTurbo(this, 122, 58, textureX, textureY); // Receiver rear
		gunModel[164] = new ModelRendererTurbo(this, 142, 47, textureX, textureY); // Receiver rear
		gunModel[165] = new ModelRendererTurbo(this, 140, 58, textureX, textureY); // Receiver rear
		gunModel[166] = new ModelRendererTurbo(this, 56, 101, textureX, textureY); // Receiver rear
		gunModel[167] = new ModelRendererTurbo(this, 88, 59, textureX, textureY); // Receiver rear
		gunModel[168] = new ModelRendererTurbo(this, 88, 106, textureX, textureY); // Receiver rear
		gunModel[169] = new ModelRendererTurbo(this, 66, 78, textureX, textureY); // Receiver rear
		gunModel[170] = new ModelRendererTurbo(this, 18, 60, textureX, textureY); // Receiver rear
		gunModel[171] = new ModelRendererTurbo(this, 88, 114, textureX, textureY); // Receiver rear
		gunModel[172] = new ModelRendererTurbo(this, 162, 101, textureX, textureY); // Receiver rear
		gunModel[173] = new ModelRendererTurbo(this, 120, 83, textureX, textureY); // Receiver rear
		gunModel[174] = new ModelRendererTurbo(this, 0, 102, textureX, textureY); // Receiver rear
		gunModel[175] = new ModelRendererTurbo(this, 176, 101, textureX, textureY); // Cover latch
		gunModel[176] = new ModelRendererTurbo(this, 52, 106, textureX, textureY); // Cover catch
		gunModel[177] = new ModelRendererTurbo(this, 160, 48, textureX, textureY); // Cover catch
		gunModel[178] = new ModelRendererTurbo(this, 116, 33, textureX, textureY); // Counter plate
		gunModel[179] = new ModelRendererTurbo(this, 88, 33, textureX, textureY); // Counter plate
		gunModel[180] = new ModelRendererTurbo(this, 144, 34, textureX, textureY); // Counter plate
		gunModel[181] = new ModelRendererTurbo(this, 120, 92, textureX, textureY); // Stock ring
		gunModel[182] = new ModelRendererTurbo(this, 122, 63, textureX, textureY); // Stock ring
		gunModel[183] = new ModelRendererTurbo(this, 138, 63, textureX, textureY); // Stock ring
		gunModel[184] = new ModelRendererTurbo(this, 104, 64, textureX, textureY); // Stock ring
		gunModel[185] = new ModelRendererTurbo(this, 92, 93, textureX, textureY); // Stock ring
		gunModel[186] = new ModelRendererTurbo(this, 98, 78, textureX, textureY); // Stock
		gunModel[187] = new ModelRendererTurbo(this, 34, 60, textureX, textureY); // Stock
		gunModel[188] = new ModelRendererTurbo(this, 48, 81, textureX, textureY); // Stock
		gunModel[189] = new ModelRendererTurbo(this, 176, 104, textureX, textureY); // Stock
		gunModel[190] = new ModelRendererTurbo(this, 92, 83, textureX, textureY); // Stock
		gunModel[191] = new ModelRendererTurbo(this, 190, 104, textureX, textureY); // Stock
		gunModel[192] = new ModelRendererTurbo(this, 40, 115, textureX, textureY); // Stock
		gunModel[193] = new ModelRendererTurbo(this, 28, 106, textureX, textureY); // Stock
		gunModel[194] = new ModelRendererTurbo(this, 156, 124, textureX, textureY); // Stock
		gunModel[195] = new ModelRendererTurbo(this, 182, 115, textureX, textureY); // Stock
		gunModel[196] = new ModelRendererTurbo(this, 0, 83, textureX, textureY); // Stock
		gunModel[197] = new ModelRendererTurbo(this, 194, 120, textureX, textureY); // Stock
		gunModel[198] = new ModelRendererTurbo(this, 194, 115, textureX, textureY); // Stock
		gunModel[199] = new ModelRendererTurbo(this, 134, 105, textureX, textureY); // Stock
		gunModel[200] = new ModelRendererTurbo(this, 146, 116, textureX, textureY); // Stock
		gunModel[201] = new ModelRendererTurbo(this, 146, 121, textureX, textureY); // Stock
		gunModel[202] = new ModelRendererTurbo(this, 182, 82, textureX, textureY); // Stock
		gunModel[203] = new ModelRendererTurbo(this, 170, 121, textureX, textureY); // Stock
		gunModel[204] = new ModelRendererTurbo(this, 24, 122, textureX, textureY); // Stock
		gunModel[205] = new ModelRendererTurbo(this, 168, 82, textureX, textureY); // Stock
		gunModel[206] = new ModelRendererTurbo(this, 88, 122, textureX, textureY); // Stock
		gunModel[207] = new ModelRendererTurbo(this, 0, 125, textureX, textureY); // Stock
		gunModel[208] = new ModelRendererTurbo(this, 196, 82, textureX, textureY); // Stock
		gunModel[209] = new ModelRendererTurbo(this, 98, 125, textureX, textureY); // Stock
		gunModel[210] = new ModelRendererTurbo(this, 170, 116, textureX, textureY); // Stock
		gunModel[211] = new ModelRendererTurbo(this, 98, 105, textureX, textureY); // Stock
		gunModel[212] = new ModelRendererTurbo(this, 24, 117, textureX, textureY); // Stock
		gunModel[213] = new ModelRendererTurbo(this, 0, 114, textureX, textureY); // Stock hook
		gunModel[214] = new ModelRendererTurbo(this, 104, 131, textureX, textureY); // Stock toe
		gunModel[215] = new ModelRendererTurbo(this, 106, 83, textureX, textureY); // Stock toe
		gunModel[216] = new ModelRendererTurbo(this, 186, 133, textureX, textureY); // Stock toe
		gunModel[217] = new ModelRendererTurbo(this, 64, 106, textureX, textureY); // Stock toe
		gunModel[218] = new ModelRendererTurbo(this, 190, 127, textureX, textureY); // Stock toe
		gunModel[219] = new ModelRendererTurbo(this, 12, 107, textureX, textureY); // Stock toe
		gunModel[220] = new ModelRendererTurbo(this, 186, 76, textureX, textureY); // Bipod pivot
		gunModel[221] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Bipod pivot
		gunModel[222] = new ModelRendererTurbo(this, 16, 77, textureX, textureY); // Bipod pivot
		gunModel[223] = new ModelRendererTurbo(this, 186, 76, textureX, textureY); // Bipod pivot
		gunModel[224] = new ModelRendererTurbo(this, 178, 48, textureX, textureY); // Bipod pivot
		gunModel[225] = new ModelRendererTurbo(this, 180, 123, textureX, textureY); // Bipod pivot
		gunModel[226] = new ModelRendererTurbo(this, 112, 136, textureX, textureY); // Bipod pivot
		gunModel[227] = new ModelRendererTurbo(this, 112, 143, textureX, textureY); // Bipod leg
		gunModel[228] = new ModelRendererTurbo(this, 200, 127, textureX, textureY); // Bipod leg
		gunModel[229] = new ModelRendererTurbo(this, 32, 142, textureX, textureY); // Bipod leg
		gunModel[230] = new ModelRendererTurbo(this, 162, 94, textureX, textureY); // Bipod leg
		gunModel[231] = new ModelRendererTurbo(this, 148, 99, textureX, textureY); // Bipod leg
		gunModel[232] = new ModelRendererTurbo(this, 184, 142, textureX, textureY); // Bipod leg
		gunModel[233] = new ModelRendererTurbo(this, 202, 138, textureX, textureY); // Bipod leg
		gunModel[234] = new ModelRendererTurbo(this, 40, 20, textureX, textureY); // Bipod leg
		gunModel[235] = new ModelRendererTurbo(this, 106, 141, textureX, textureY); // Bipod leg
		gunModel[236] = new ModelRendererTurbo(this, 66, 60, textureX, textureY); // Bipod leg
		gunModel[237] = new ModelRendererTurbo(this, 0, 44, textureX, textureY); // Bipod leg
		gunModel[238] = new ModelRendererTurbo(this, 134, 44, textureX, textureY); // Bipod leg
		gunModel[239] = new ModelRendererTurbo(this, 128, 30, textureX, textureY); // Bipod leg
		gunModel[240] = new ModelRendererTurbo(this, 52, 119, textureX, textureY); // Bipod leg
		gunModel[241] = new ModelRendererTurbo(this, 182, 120, textureX, textureY); // Bipod leg
		gunModel[242] = new ModelRendererTurbo(this, 118, 143, textureX, textureY); // Bipod foot
		gunModel[243] = new ModelRendererTurbo(this, 178, 136, textureX, textureY); // Bipod foot
		gunModel[244] = new ModelRendererTurbo(this, 124, 143, textureX, textureY); // Bipod foot
		gunModel[245] = new ModelRendererTurbo(this, 130, 143, textureX, textureY); // Bipod foot
		gunModel[246] = new ModelRendererTurbo(this, 56, 86, textureX, textureY); // Bipod foot
		gunModel[247] = new ModelRendererTurbo(this, 136, 143, textureX, textureY); // Bipod foot
		gunModel[248] = new ModelRendererTurbo(this, 40, 142, textureX, textureY); // Bipod foot
		gunModel[249] = new ModelRendererTurbo(this, 132, 136, textureX, textureY); // Bipod foot
		gunModel[250] = new ModelRendererTurbo(this, 48, 142, textureX, textureY); // Bipod foot
		gunModel[251] = new ModelRendererTurbo(this, 142, 143, textureX, textureY); // Bipod foot
		gunModel[252] = new ModelRendererTurbo(this, 170, 136, textureX, textureY); // Bipod foot
		gunModel[253] = new ModelRendererTurbo(this, 148, 143, textureX, textureY); // Bipod foot
		gunModel[254] = new ModelRendererTurbo(this, 154, 143, textureX, textureY); // Bipod foot
		gunModel[255] = new ModelRendererTurbo(this, 0, 137, textureX, textureY); // Bipod foot
		gunModel[256] = new ModelRendererTurbo(this, 160, 143, textureX, textureY); // Bipod foot
		gunModel[257] = new ModelRendererTurbo(this, 166, 143, textureX, textureY); // Bipod leg
		gunModel[258] = new ModelRendererTurbo(this, 200, 127, textureX, textureY); // Bipod leg
		gunModel[259] = new ModelRendererTurbo(this, 32, 142, textureX, textureY); // Bipod leg
		gunModel[260] = new ModelRendererTurbo(this, 190, 142, textureX, textureY); // Bipod leg
		gunModel[261] = new ModelRendererTurbo(this, 148, 99, textureX, textureY); // Bipod leg
		gunModel[262] = new ModelRendererTurbo(this, 196, 142, textureX, textureY); // Bipod leg
		gunModel[263] = new ModelRendererTurbo(this, 56, 142, textureX, textureY); // Bipod leg
		gunModel[264] = new ModelRendererTurbo(this, 40, 20, textureX, textureY); // Bipod leg
		gunModel[265] = new ModelRendererTurbo(this, 178, 142, textureX, textureY); // Bipod leg
		gunModel[266] = new ModelRendererTurbo(this, 162, 83, textureX, textureY); // Bipod leg
		gunModel[267] = new ModelRendererTurbo(this, 0, 44, textureX, textureY); // Bipod leg
		gunModel[268] = new ModelRendererTurbo(this, 134, 44, textureX, textureY); // Bipod leg
		gunModel[269] = new ModelRendererTurbo(this, 128, 30, textureX, textureY); // Bipod leg
		gunModel[270] = new ModelRendererTurbo(this, 52, 119, textureX, textureY); // Bipod leg
		gunModel[271] = new ModelRendererTurbo(this, 182, 120, textureX, textureY); // Bipod leg
		gunModel[272] = new ModelRendererTurbo(this, 172, 143, textureX, textureY); // Bipod foot
		gunModel[273] = new ModelRendererTurbo(this, 178, 136, textureX, textureY); // Bipod foot
		gunModel[274] = new ModelRendererTurbo(this, 62, 144, textureX, textureY); // Bipod foot
		gunModel[275] = new ModelRendererTurbo(this, 130, 143, textureX, textureY); // Bipod foot
		gunModel[276] = new ModelRendererTurbo(this, 56, 86, textureX, textureY); // Bipod foot
		gunModel[277] = new ModelRendererTurbo(this, 136, 143, textureX, textureY); // Bipod foot
		gunModel[278] = new ModelRendererTurbo(this, 40, 142, textureX, textureY); // Bipod foot
		gunModel[279] = new ModelRendererTurbo(this, 132, 136, textureX, textureY); // Bipod foot
		gunModel[280] = new ModelRendererTurbo(this, 48, 142, textureX, textureY); // Bipod foot
		gunModel[281] = new ModelRendererTurbo(this, 142, 143, textureX, textureY); // Bipod foot
		gunModel[282] = new ModelRendererTurbo(this, 170, 136, textureX, textureY); // Bipod foot
		gunModel[283] = new ModelRendererTurbo(this, 148, 143, textureX, textureY); // Bipod foot
		gunModel[284] = new ModelRendererTurbo(this, 154, 143, textureX, textureY); // Bipod foot
		gunModel[285] = new ModelRendererTurbo(this, 0, 137, textureX, textureY); // Bipod foot
		gunModel[286] = new ModelRendererTurbo(this, 68, 144, textureX, textureY); // Bipod foot
		gunModel[287] = new ModelRendererTurbo(this, 194, 138, textureX, textureY); // Bipod clip
		gunModel[288] = new ModelRendererTurbo(this, 204, 7, textureX, textureY); // Bipod pin
		gunModel[289] = new ModelRendererTurbo(this, 170, 109, textureX, textureY); // Trigger housing
		gunModel[290] = new ModelRendererTurbo(this, 86, 45, textureX, textureY); // Trigger housing
		gunModel[291] = new ModelRendererTurbo(this, 12, 114, textureX, textureY); // Trigger housing
		gunModel[292] = new ModelRendererTurbo(this, 64, 119, textureX, textureY); // Selector
		gunModel[293] = new ModelRendererTurbo(this, 76, 119, textureX, textureY); // Selector
		gunModel[294] = new ModelRendererTurbo(this, 134, 119, textureX, textureY); // Selector
		gunModel[295] = new ModelRendererTurbo(this, 158, 119, textureX, textureY); // Housing pin
		gunModel[296] = new ModelRendererTurbo(this, 158, 119, textureX, textureY); // Housing pin
		gunModel[297] = new ModelRendererTurbo(this, 0, 120, textureX, textureY); // Housing pin
		gunModel[298] = new ModelRendererTurbo(this, 114, 131, textureX, textureY); // Trigger guard
		gunModel[299] = new ModelRendererTurbo(this, 0, 143, textureX, textureY); // Trigger guard
		gunModel[300] = new ModelRendererTurbo(this, 16, 143, textureX, textureY); // Trigger guard
		gunModel[301] = new ModelRendererTurbo(this, 156, 44, textureX, textureY); // Trigger guard
		gunModel[302] = new ModelRendererTurbo(this, 98, 100, textureX, textureY); // Trigger guard
		gunModel[303] = new ModelRendererTurbo(this, 140, 139, textureX, textureY); // Trigger guard
		gunModel[304] = new ModelRendererTurbo(this, 8, 137, textureX, textureY); // Trigger
		gunModel[305] = new ModelRendererTurbo(this, 160, 139, textureX, textureY); // Trigger
		gunModel[306] = new ModelRendererTurbo(this, 30, 137, textureX, textureY); // Trigger
		gunModel[307] = new ModelRendererTurbo(this, 12, 124, textureX, textureY); // Grip
		gunModel[308] = new ModelRendererTurbo(this, 140, 128, textureX, textureY); // Grip
		gunModel[309] = new ModelRendererTurbo(this, 180, 21, textureX, textureY); // Grip
		gunModel[310] = new ModelRendererTurbo(this, 166, 128, textureX, textureY); // Grip
		gunModel[311] = new ModelRendererTurbo(this, 22, 129, textureX, textureY); // Grip
		gunModel[312] = new ModelRendererTurbo(this, 116, 35, textureX, textureY); // Grip
		gunModel[313] = new ModelRendererTurbo(this, 84, 129, textureX, textureY); // Grip
		gunModel[314] = new ModelRendererTurbo(this, 120, 130, textureX, textureY); // Grip
		gunModel[315] = new ModelRendererTurbo(this, 112, 41, textureX, textureY); // Grip
		gunModel[316] = new ModelRendererTurbo(this, 34, 124, textureX, textureY); // Grip
		gunModel[317] = new ModelRendererTurbo(this, 130, 130, textureX, textureY); // Grip
		gunModel[318] = new ModelRendererTurbo(this, 54, 53, textureX, textureY); // Grip
		gunModel[319] = new ModelRendererTurbo(this, 44, 124, textureX, textureY); // Grip
		gunModel[320] = new ModelRendererTurbo(this, 54, 124, textureX, textureY); // Grip
		gunModel[321] = new ModelRendererTurbo(this, 88, 70, textureX, textureY); // Grip
		gunModel[322] = new ModelRendererTurbo(this, 64, 124, textureX, textureY); // Grip
		gunModel[323] = new ModelRendererTurbo(this, 74, 124, textureX, textureY); // Grip
		gunModel[324] = new ModelRendererTurbo(this, 154, 70, textureX, textureY); // Grip
		gunModel[325] = new ModelRendererTurbo(this, 150, 130, textureX, textureY); // Grip
		gunModel[326] = new ModelRendererTurbo(this, 110, 124, textureX, textureY); // Grip
		gunModel[327] = new ModelRendererTurbo(this, 66, 71, textureX, textureY); // Grip
		gunModel[328] = new ModelRendererTurbo(this, 176, 130, textureX, textureY); // Grip
		gunModel[329] = new ModelRendererTurbo(this, 196, 133, textureX, textureY); // Grip
		gunModel[330] = new ModelRendererTurbo(this, 82, 77, textureX, textureY); // Grip
		gunModel[331] = new ModelRendererTurbo(this, 0, 131, textureX, textureY); // Grip
		gunModel[332] = new ModelRendererTurbo(this, 10, 131, textureX, textureY); // Grip
		gunModel[333] = new ModelRendererTurbo(this, 120, 77, textureX, textureY); // Grip
		gunModel[334] = new ModelRendererTurbo(this, 32, 131, textureX, textureY); // Grip
		gunModel[335] = new ModelRendererTurbo(this, 42, 131, textureX, textureY); // Grip
		gunModel[336] = new ModelRendererTurbo(this, 28, 100, textureX, textureY); // Grip
		gunModel[337] = new ModelRendererTurbo(this, 52, 131, textureX, textureY); // Grip
		gunModel[338] = new ModelRendererTurbo(this, 140, 134, textureX, textureY); // Grip
		gunModel[339] = new ModelRendererTurbo(this, 62, 131, textureX, textureY); // Grip
		gunModel[340] = new ModelRendererTurbo(this, 42, 100, textureX, textureY); // Grip disc
		gunModel[341] = new ModelRendererTurbo(this, 136, 77, textureX, textureY); // Grip disc
		gunModel[342] = new ModelRendererTurbo(this, 152, 77, textureX, textureY); // Grip disc
		gunModel[343] = new ModelRendererTurbo(this, 136, 77, textureX, textureY); // Grip disc
		gunModel[344] = new ModelRendererTurbo(this, 42, 100, textureX, textureY); // Grip disc
		gunModel[345] = new ModelRendererTurbo(this, 160, 134, textureX, textureY); // Grip screw
		gunModel[346] = new ModelRendererTurbo(this, 20, 135, textureX, textureY); // Grip screw
		gunModel[347] = new ModelRendererTurbo(this, 82, 135, textureX, textureY); // Grip screw
		gunModel[348] = new ModelRendererTurbo(this, 160, 134, textureX, textureY); // Grip screw
		gunModel[349] = new ModelRendererTurbo(this, 72, 136, textureX, textureY); // Grip screw
		gunModel[350] = new ModelRendererTurbo(this, 82, 135, textureX, textureY); // Grip screw
		gunModel[351] = new ModelRendererTurbo(this, 160, 134, textureX, textureY); // Grip screw
		gunModel[352] = new ModelRendererTurbo(this, 92, 136, textureX, textureY); // Grip screw
		gunModel[353] = new ModelRendererTurbo(this, 82, 135, textureX, textureY); // Grip screw
		gunModel[354] = new ModelRendererTurbo(this, 160, 134, textureX, textureY); // Grip screw
		gunModel[355] = new ModelRendererTurbo(this, 102, 136, textureX, textureY); // Grip screw
		gunModel[356] = new ModelRendererTurbo(this, 82, 135, textureX, textureY); // Grip screw
		gunModel[357] = new ModelRendererTurbo(this, 38, 137, textureX, textureY); // Sling mount
		gunModel[358] = new ModelRendererTurbo(this, 78, 143, textureX, textureY); // Sling mount
		gunModel[359] = new ModelRendererTurbo(this, 46, 137, textureX, textureY); // Sling mount
		gunModel[360] = new ModelRendererTurbo(this, 54, 137, textureX, textureY); // Sling mount
		gunModel[361] = new ModelRendererTurbo(this, 122, 136, textureX, textureY); // Sling mount
		gunModel[362] = new ModelRendererTurbo(this, 150, 136, textureX, textureY); // Sling mount
		gunModel[363] = new ModelRendererTurbo(this, 122, 136, textureX, textureY); // Sling mount
		gunModel[364] = new ModelRendererTurbo(this, 70, 100, textureX, textureY); // Screw
		gunModel[365] = new ModelRendererTurbo(this, 84, 100, textureX, textureY); // Screw
		gunModel[366] = new ModelRendererTurbo(this, 14, 101, textureX, textureY); // Screw

		gunModel[0].addShapeBox(21.738F, -2.59F, -0.114F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.771F, 0F, 0F, -1.771F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.885F, -0.031F, -1.771F, -0.885F, -0.031F, -1.771F, -0.885F, -1.803F, 0F, -0.885F, -1.803F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(21.738F, -2.59F, 0.083F, 2, 1, 2, 0F, 0F, 0F, -0.031F, -1.771F, 0F, -0.031F, -1.771F, -0.114F, -1.771F, 0F, -0.114F, -1.771F, 0F, -0.885F, 0F, -1.771F, -0.885F, 0F, -1.771F, -0.802F, -1.855F, 0F, -0.802F, -1.855F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(21.738F, -2.476F, 0.228F, 2, 1, 2, 0F, 0F, 0F, -0.084F, -1.771F, 0F, -0.084F, -1.771F, -0.198F, -1.802F, 0F, -0.198F, -1.802F, 0F, -0.916F, 0F, -1.771F, -0.916F, 0F, -1.771F, -0.771F, -1.917F, 0F, -0.771F, -1.917F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(21.738F, -2.278F, 0.311F, 2, 1, 2, 0F, 0F, 0F, -0.115F, -1.771F, 0F, -0.115F, -1.771F, -0.228F, -1.885F, 0F, -0.228F, -1.885F, 0F, -0.969F, 0F, -1.771F, -0.969F, 0F, -1.771F, -0.802F, -2F, 0F, -0.802F, -2F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(21.738F, -2.08F, 0.228F, 2, 1, 2, 0F, 0F, -0.03F, -0.198F, -1.771F, -0.03F, -0.198F, -1.771F, -0.228F, -1.916F, 0F, -0.228F, -1.916F, 0F, -1F, -0.083F, -1.771F, -1F, -0.083F, -1.771F, -0.856F, -2F, 0F, -0.856F, -2F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(21.738F, -1.936F, 0.083F, 2, 1, 2, 0F, 0F, -0.084F, -0.229F, -1.771F, -0.084F, -0.229F, -1.771F, -0.198F, -1.969F, 0F, -0.198F, -1.969F, 0F, -1F, -0.145F, -1.771F, -1F, -0.145F, -1.771F, -0.916F, -2F, 0F, -0.916F, -2F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(21.738F, -1.852F, -0.114F, 2, 1, 2, 0F, 0F, -0.114F, -0.228F, -1.771F, -0.114F, -0.228F, -1.771F, -0.114F, -2F, 0F, -0.114F, -2F, 0F, -1F, -0.197F, -1.771F, -1F, -0.197F, -1.771F, -1F, -1.969F, 0F, -1F, -1.969F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(21.738F, -1.936F, -0.312F, 2, 1, 2, 0F, 0F, -0.198F, -0.198F, -1.771F, -0.198F, -0.198F, -1.771F, -0.084F, -2F, 0F, -0.084F, -2F, 0F, -0.916F, -0.229F, -1.771F, -0.916F, -0.229F, -1.771F, -1F, -1.916F, 0F, -1F, -1.916F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(21.738F, -2.08F, -0.426F, 2, 1, 2, 0F, 0F, -0.228F, -0.114F, -1.771F, -0.228F, -0.114F, -1.771F, -0.03F, -2F, 0F, -0.03F, -2F, 0F, -0.856F, -0.198F, -1.771F, -0.856F, -0.198F, -1.771F, -1F, -1.885F, 0F, -1F, -1.885F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(21.738F, -2.278F, -0.426F, 2, 1, 2, 0F, 0F, -0.228F, 0F, -1.771F, -0.228F, 0F, -1.771F, 0F, -2F, 0F, 0F, -2F, 0F, -0.802F, -0.115F, -1.771F, -0.802F, -0.115F, -1.771F, -0.969F, -1.885F, 0F, -0.969F, -1.885F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(21.738F, -2.476F, -0.426F, 2, 1, 2, 0F, 0F, -0.198F, 0F, -1.771F, -0.198F, 0F, -1.771F, 0F, -1.886F, 0F, 0F, -1.886F, 0F, -0.771F, -0.115F, -1.771F, -0.771F, -0.115F, -1.771F, -0.916F, -1.802F, 0F, -0.916F, -1.802F); // Muzzle
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(21.738F, -2.59F, -0.312F, 2, 1, 2, 0F, 0F, -0.114F, 0F, -1.771F, -0.114F, 0F, -1.771F, 0F, -1.802F, 0F, 0F, -1.802F, 0F, -0.802F, -0.084F, -1.771F, -0.802F, -0.084F, -1.771F, -0.885F, -1.771F, 0F, -0.885F, -1.771F); // Muzzle
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(21.672F, -2.485F, -0.235F, 1, 1, 3, 0F, 0F, 0F, -0.149F, -0.836F, 0F, -0.149F, -0.836F, 0F, -2.679F, 0F, 0F, -2.679F, 0F, -0.914F, 0F, -0.836F, -0.914F, 0F, -0.836F, -0.914F, -2.53F, 0F, -0.914F, -2.53F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(21.672F, -2.399F, -0.321F, 1, 1, 4, 0F, 0F, 0F, -0.086F, -0.836F, 0F, -0.086F, -0.836F, 0F, -3.444F, 0F, 0F, -3.444F, 0F, -0.851F, 0F, -0.836F, -0.851F, 0F, -0.836F, -0.851F, -3.358F, 0F, -0.851F, -3.358F); // Bore
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(21.672F, -2.25F, -0.321F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -3.358F, 0F, 0F, -3.358F, 0F, -0.828F, 0F, -0.836F, -0.828F, 0F, -0.836F, -0.828F, -3.358F, 0F, -0.828F, -3.358F); // Bore
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(21.672F, -2.078F, -0.321F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -3.358F, 0F, 0F, -3.358F, 0F, -0.851F, -0.086F, -0.836F, -0.851F, -0.086F, -0.836F, -0.851F, -3.444F, 0F, -0.851F, -3.444F); // Bore
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(21.672F, -1.929F, -0.235F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -2.53F, 0F, 0F, -2.53F, 0F, -0.914F, -0.149F, -0.836F, -0.914F, -0.149F, -0.836F, -0.914F, -2.679F, 0F, -0.914F, -2.679F); // Bore
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(20.951F, -2.577F, -0.302F, 4, 2, 4, 0F, 0F, -0.085F, -0.214F, -3.213F, 0F, -0.191F, -3.213F, 0F, -3.587F, 0F, -0.085F, -3.61F, 0F, -1.827F, -0.062F, -3.213F, -1.889F, 0F, -3.213F, -1.889F, -3.396F, 0F, -1.827F, -3.458F); // Muzzle
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(20.951F, -2.466F, -0.413F, 4, 2, 5, 0F, 0F, -0.062F, -0.173F, -3.213F, 0F, -0.111F, -3.213F, 0F, -4.285F, 0F, -0.062F, -4.347F, 0F, -1.786F, -0.085F, -3.213F, -1.809F, 0F, -3.213F, -1.809F, -4.174F, 0F, -1.786F, -4.259F); // Muzzle
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(20.951F, -2.275F, -0.413F, 4, 2, 5, 0F, 0F, -0.023F, -0.085F, -3.213F, 0F, 0F, -3.213F, 0F, -4.174F, 0F, -0.023F, -4.259F, 0F, -1.801F, -0.085F, -3.213F, -1.778F, 0F, -3.213F, -1.778F, -4.174F, 0F, -1.801F, -4.259F); // Muzzle
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(20.951F, -2.076F, -0.413F, 4, 2, 5, 0F, 0F, 0F, -0.085F, -3.213F, -0.023F, 0F, -3.213F, -0.023F, -4.174F, 0F, 0F, -4.259F, 0F, -1.848F, -0.173F, -3.213F, -1.786F, -0.111F, -3.213F, -1.786F, -4.285F, 0F, -1.848F, -4.347F); // Muzzle
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(20.951F, -1.924F, -0.302F, 4, 2, 4, 0F, 0F, 0F, -0.062F, -3.213F, -0.062F, 0F, -3.213F, -0.062F, -3.396F, 0F, 0F, -3.458F, 0F, -1.912F, -0.214F, -3.213F, -1.827F, -0.191F, -3.213F, -1.827F, -3.587F, 0F, -1.912F, -3.61F); // Muzzle
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(20.82F, -2.689F, -0.384F, 2, 2, 4, 0F, 0F, 0F, -0.243F, -1.804F, -0.132F, -0.279F, -1.804F, -0.132F, -3.511F, 0F, 0F, -3.475F, 0F, -1.859F, 0F, -1.804F, -1.763F, -0.096F, -1.804F, -1.763F, -3.328F, 0F, -1.859F, -3.232F); // Flash hider
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(20.82F, -2.548F, -0.525F, 2, 2, 6, 0F, 0F, 0F, -0.141F, -1.804F, -0.096F, -0.237F, -1.804F, -0.096F, -5.187F, 0F, 0F, -5.091F, 0F, -1.756F, 0F, -1.804F, -1.721F, -0.132F, -1.804F, -1.721F, -5.082F, 0F, -1.756F, -4.95F); // Flash hider
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(20.82F, -2.304F, -0.525F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.804F, -0.035F, -0.132F, -1.804F, -0.035F, -5.082F, 0F, 0F, -4.95F, 0F, -1.719F, 0F, -1.804F, -1.755F, -0.132F, -1.804F, -1.755F, -5.082F, 0F, -1.719F, -4.95F); // Flash hider
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(20.82F, -2.059F, -0.525F, 2, 2, 6, 0F, 0F, -0.036F, 0F, -1.804F, 0F, -0.132F, -1.804F, 0F, -5.082F, 0F, -0.036F, -4.95F, 0F, -1.721F, -0.141F, -1.804F, -1.817F, -0.237F, -1.804F, -1.817F, -5.187F, 0F, -1.721F, -5.091F); // Flash hider
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(20.82F, -1.876F, -0.384F, 2, 2, 4, 0F, 0F, -0.096F, 0F, -1.804F, 0F, -0.096F, -1.804F, 0F, -3.328F, 0F, -0.096F, -3.232F, 0F, -1.763F, -0.243F, -1.804F, -1.894F, -0.279F, -1.804F, -1.894F, -3.511F, 0F, -1.763F, -3.475F); // Flash hider
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(19.803F, -2.689F, -0.384F, 6, 2, 4, 0F, 0F, 0F, -0.243F, -4.983F, 0F, -0.243F, -4.983F, 0F, -3.475F, 0F, 0F, -3.475F, 0F, -1.859F, 0F, -4.983F, -1.859F, 0F, -4.983F, -1.859F, -3.232F, 0F, -1.859F, -3.232F); // Flash hider
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(19.803F, -2.548F, -0.525F, 6, 2, 6, 0F, 0F, 0F, -0.141F, -4.983F, 0F, -0.141F, -4.983F, 0F, -5.091F, 0F, 0F, -5.091F, 0F, -1.756F, 0F, -4.983F, -1.756F, 0F, -4.983F, -1.756F, -4.95F, 0F, -1.756F, -4.95F); // Flash hider
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(19.803F, -2.304F, -0.525F, 6, 2, 6, 0F, 0F, 0F, 0F, -4.983F, 0F, 0F, -4.983F, 0F, -4.95F, 0F, 0F, -4.95F, 0F, -1.719F, 0F, -4.983F, -1.719F, 0F, -4.983F, -1.719F, -4.95F, 0F, -1.719F, -4.95F); // Flash hider
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(19.803F, -2.023F, -0.525F, 6, 2, 6, 0F, 0F, 0F, 0F, -4.983F, 0F, 0F, -4.983F, 0F, -4.95F, 0F, 0F, -4.95F, 0F, -1.757F, -0.141F, -4.983F, -1.757F, -0.141F, -4.983F, -1.757F, -5.091F, 0F, -1.757F, -5.091F); // Flash hider
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(19.803F, -1.78F, -0.384F, 6, 2, 4, 0F, 0F, 0F, 0F, -4.983F, 0F, 0F, -4.983F, 0F, -3.232F, 0F, 0F, -3.232F, 0F, -1.859F, -0.243F, -4.983F, -1.859F, -0.243F, -4.983F, -1.859F, -3.475F, 0F, -1.859F, -3.475F); // Flash hider
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(19.279F, -2.557F, -0.288F, 3, 2, 3, 0F, 0F, 0F, -0.183F, -2.476F, 0F, -0.183F, -2.476F, 0F, -2.607F, 0F, 0F, -2.607F, 0F, -1.895F, 0F, -2.476F, -1.895F, 0F, -2.476F, -1.895F, -2.424F, 0F, -1.895F, -2.424F); // Flash hider
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(19.279F, -2.452F, -0.393F, 3, 2, 4, 0F, 0F, 0F, -0.105F, -2.476F, 0F, -0.105F, -2.476F, 0F, -3.319F, 0F, 0F, -3.319F, 0F, -1.817F, 0F, -2.476F, -1.817F, 0F, -2.476F, -1.817F, -3.214F, 0F, -1.817F, -3.214F); // Flash hider
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(19.279F, -2.269F, -0.393F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -1.79F, 0F, -2.476F, -1.79F, 0F, -2.476F, -1.79F, -3.214F, 0F, -1.79F, -3.214F); // Flash hider
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(19.279F, -2.059F, -0.393F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -1.817F, -0.105F, -2.476F, -1.817F, -0.105F, -2.476F, -1.817F, -3.319F, 0F, -1.817F, -3.319F); // Flash hider
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(19.279F, -1.876F, -0.288F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -1.894F, -0.183F, -2.476F, -1.894F, -0.183F, -2.476F, -1.894F, -2.607F, 0F, -1.894F, -2.607F); // Flash hider
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(18.787F, -2.639F, -0.348F, 3, 2, 4, 0F, 0F, 0F, -0.221F, -2.443F, 0F, -0.221F, -2.443F, 0F, -3.525F, 0F, 0F, -3.525F, 0F, -1.873F, 0F, -2.443F, -1.873F, 0F, -2.443F, -1.873F, -3.304F, 0F, -1.873F, -3.304F); // Barrel nut
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(18.787F, -2.512F, -0.475F, 3, 2, 5, 0F, 0F, 0F, -0.127F, -2.443F, 0F, -0.127F, -2.443F, 0F, -4.177F, 0F, 0F, -4.177F, 0F, -1.779F, 0F, -2.443F, -1.779F, 0F, -2.443F, -1.779F, -4.05F, 0F, -1.779F, -4.05F); // Barrel nut
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(18.787F, -2.291F, -0.475F, 3, 2, 5, 0F, 0F, 0F, 0F, -2.443F, 0F, 0F, -2.443F, 0F, -4.05F, 0F, 0F, -4.05F, 0F, -1.746F, 0F, -2.443F, -1.746F, 0F, -2.443F, -1.746F, -4.05F, 0F, -1.746F, -4.05F); // Barrel nut
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(18.787F, -2.037F, -0.475F, 3, 2, 5, 0F, 0F, 0F, 0F, -2.443F, 0F, 0F, -2.443F, 0F, -4.05F, 0F, 0F, -4.05F, 0F, -1.779F, -0.127F, -2.443F, -1.779F, -0.127F, -2.443F, -1.779F, -4.177F, 0F, -1.779F, -4.177F); // Barrel nut
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(18.787F, -1.816F, -0.348F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.443F, 0F, 0F, -2.443F, 0F, -3.304F, 0F, 0F, -3.304F, 0F, -1.873F, -0.221F, -2.443F, -1.873F, -0.221F, -2.443F, -1.873F, -3.525F, 0F, -1.873F, -3.525F); // Barrel nut
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(18.59F, -2.721F, -0.475F, 2, 1, 5, 0F, 0F, 0F, -0.078F, -1.803F, -0.065F, -0.078F, -1.803F, -0.065F, -4.128F, 0F, 0F, -4.128F, 0F, -0.902F, 0F, -1.803F, -0.836F, 0F, -1.803F, -0.836F, -4.05F, 0F, -0.902F, -4.05F); // Bipod mount
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(18.59F, -2.623F, -0.475F, 2, 6, 5, 0F, 0F, 0F, 0F, -1.803F, -0.066F, 0F, -1.803F, -0.066F, -4.05F, 0F, 0F, -4.05F, 0F, -4.885F, 0F, -1.803F, -5.082F, 0F, -1.803F, -5.082F, -4.05F, 0F, -4.885F, -4.05F); // Bipod mount
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(18.59F, -1.705F, -0.475F, 1, 2, 5, 0F, -0.197F, 0F, 0F, -0.803F, -0.098F, -0.078F, -0.803F, -0.098F, -4.128F, -0.197F, 0F, -4.05F, 0F, -1.803F, 0F, -1F, -1.705F, -0.078F, -1F, -1.705F, -4.128F, 0F, -1.803F, -4.05F); // Bipod mount
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(17.902F, -2.721F, -0.475F, 4, 1, 5, 0F, 0F, 0F, -0.078F, -3.312F, 0F, -0.078F, -3.312F, 0F, -4.128F, 0F, 0F, -4.128F, 0F, -0.902F, 0F, -3.312F, -0.902F, 0F, -3.312F, -0.902F, -4.05F, 0F, -0.902F, -4.05F); // Bipod mount
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(17.902F, -2.623F, -0.475F, 4, 6, 5, 0F, 0F, 0F, 0F, -3.312F, 0F, 0F, -3.312F, 0F, -4.05F, 0F, 0F, -4.05F, 0F, -4.852F, 0F, -3.312F, -4.885F, 0F, -3.312F, -4.885F, -4.05F, 0F, -4.852F, -4.05F); // Bipod mount
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(17.902F, -1.508F, -0.475F, 4, 1, 5, 0F, 0F, -0.033F, 0F, -3.312F, 0F, 0F, -3.312F, 0F, -4.05F, 0F, -0.033F, -4.05F, 0F, -0.869F, -0.078F, -3.312F, -0.902F, -0.078F, -3.312F, -0.902F, -4.128F, 0F, -0.869F, -4.128F); // Bipod mount
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(17.803F, -2.721F, -0.475F, 1, 1, 5, 0F, 0F, -0.065F, -0.078F, -0.901F, 0F, -0.078F, -0.901F, 0F, -4.128F, 0F, -0.065F, -4.128F, 0F, -0.836F, 0F, -0.901F, -0.902F, 0F, -0.901F, -0.902F, -4.05F, 0F, -0.836F, -4.05F); // Bipod mount
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(17.803F, -2.623F, -0.495F, 1, 6, 5, 0F, 0F, -0.066F, 0F, -0.901F, 0F, 0F, -0.901F, 0F, -4.01F, 0F, -0.066F, -4.01F, 0F, -4.918F, 0F, -0.901F, -4.852F, 0F, -0.901F, -4.852F, -4.01F, 0F, -4.918F, -4.01F); // Bipod mount
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(17.803F, -1.541F, -0.475F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.901F, -0.066F, 0F, -0.901F, -0.066F, -4.05F, 0F, 0F, -4.05F, 0F, -0.902F, -0.078F, -0.901F, -0.836F, -0.078F, -0.901F, -0.836F, -4.128F, 0F, -0.902F, -4.128F); // Bipod mount
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(19.049F, -2.918F, -0.131F, 5, 1, 2, 0F, 0F, 0F, 0F, -4.082F, -0.098F, 0F, -4.082F, -0.098F, -1.738F, 0F, 0F, -1.738F, 0F, -0.803F, 0F, -4.082F, -0.771F, 0F, -4.082F, -0.771F, -1.738F, 0F, -0.803F, -1.738F); // Front sight
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(18.918F, -2.984F, -0.131F, 1, 2, 2, 0F, 0F, 0F, 0F, -0.869F, -0.066F, 0F, -0.869F, -0.066F, -1.738F, 0F, 0F, -1.738F, 0F, -1.705F, 0F, -0.869F, -1.737F, 0F, -0.869F, -1.737F, -1.738F, 0F, -1.705F, -1.738F); // Front sight
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(18.066F, -3.016F, -0.131F, 5, 2, 2, 0F, 0F, 0F, 0F, -4.148F, -0.032F, 0F, -4.148F, -0.032F, -1.738F, 0F, 0F, -1.738F, 0F, -1.705F, 0F, -4.148F, -1.673F, 0F, -4.148F, -1.673F, -1.738F, 0F, -1.705F, -1.738F); // Front sight
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(17.967F, -3.016F, -0.131F, 1, 2, 2, 0F, 0F, -0.032F, 0F, -0.901F, 0F, 0F, -0.901F, 0F, -1.738F, 0F, -0.032F, -1.738F, 0F, -1.705F, 0F, -0.901F, -1.705F, 0F, -0.901F, -1.705F, -1.738F, 0F, -1.705F, -1.738F); // Front sight
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(18.23F, -2.984F, -0.177F, 1, 2, 2, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -1.77F, 0F, -0.804F, -1.77F, 0F, -0.804F, -1.77F, -1.646F, 0F, -1.77F, -1.646F); // Front sight
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(14.656F, -2.643F, -0.35F, 16, 2, 4, 0F, 0F, 0F, -0.222F, -12.82F, 0F, -0.222F, -12.82F, 0F, -3.522F, 0F, 0F, -3.522F, 0F, -1.871F, 0F, -12.82F, -1.871F, 0F, -12.82F, -1.871F, -3.3F, 0F, -1.871F, -3.3F); // Barrel jacket
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(14.656F, -2.514F, -0.479F, 16, 2, 5, 0F, 0F, 0F, -0.129F, -12.82F, 0F, -0.129F, -12.82F, 0F, -4.171F, 0F, 0F, -4.171F, 0F, -1.778F, 0F, -12.82F, -1.778F, 0F, -12.82F, -1.778F, -4.042F, 0F, -1.778F, -4.042F); // Barrel jacket
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(14.656F, -2.292F, -0.479F, 16, 2, 5, 0F, 0F, 0F, 0F, -12.82F, 0F, 0F, -12.82F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.744F, 0F, -12.82F, -1.744F, 0F, -12.82F, -1.744F, -4.042F, 0F, -1.744F, -4.042F); // Barrel jacket
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(14.656F, -2.036F, -0.479F, 16, 2, 5, 0F, 0F, 0F, 0F, -12.82F, 0F, 0F, -12.82F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.778F, -0.129F, -12.82F, -1.778F, -0.129F, -12.82F, -1.778F, -4.171F, 0F, -1.778F, -4.171F); // Barrel jacket
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(14.656F, -1.814F, -0.35F, 16, 2, 4, 0F, 0F, 0F, 0F, -12.82F, 0F, 0F, -12.82F, 0F, -3.3F, 0F, 0F, -3.3F, 0F, -1.871F, -0.222F, -12.82F, -1.871F, -0.222F, -12.82F, -1.871F, -3.522F, 0F, -1.871F, -3.522F); // Barrel jacket
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(14.689F, -2.72F, 0.134F, 16, 1, 1, 0F, -0.065F, 0F, -0.067F, -12.951F, 0F, -0.067F, -12.951F, -0.034F, -0.855F, -0.065F, -0.034F, -0.855F, 0F, -0.851F, 0F, -12.886F, -0.851F, 0F, -12.886F, -0.816F, -0.922F, 0F, -0.816F, -0.922F); // Cooling fin
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(14.689F, -2.72F, -0.279F, 16, 1, 1, 0F, -0.065F, -0.034F, 0F, -12.951F, -0.034F, 0F, -12.951F, 0F, -0.922F, -0.065F, 0F, -0.922F, 0F, -0.816F, -0.067F, -12.886F, -0.816F, -0.067F, -12.886F, -0.851F, -0.855F, 0F, -0.851F, -0.855F); // Cooling fin
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(14.689F, -2.591F, 0.288F, 16, 1, 1, 0F, -0.065F, 0F, -0.122F, -12.951F, 0F, -0.122F, -12.951F, -0.064F, -0.821F, -0.065F, -0.064F, -0.821F, 0F, -0.89F, 0F, -12.886F, -0.89F, 0F, -12.886F, -0.826F, -0.943F, 0F, -0.826F, -0.943F); // Cooling fin
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(14.689F, -2.591F, -0.467F, 16, 1, 1, 0F, -0.065F, -0.064F, 0F, -12.951F, -0.064F, 0F, -12.951F, 0F, -0.943F, -0.065F, 0F, -0.943F, 0F, -0.826F, -0.122F, -12.886F, -0.826F, -0.122F, -12.886F, -0.89F, -0.821F, 0F, -0.89F, -0.821F); // Cooling fin
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(14.689F, -2.001F, 0.356F, 16, 1, 1, 0F, -0.065F, -0.076F, -0.185F, -12.951F, -0.076F, -0.185F, -12.951F, -0.152F, -0.855F, -0.065F, -0.152F, -0.855F, 0F, -1F, -0.04F, -12.886F, -1F, -0.04F, -12.886F, -0.925F, -1F, 0F, -0.925F, -1F); // Cooling fin
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(14.689F, -2.001F, -0.541F, 16, 1, 1, 0F, -0.065F, -0.152F, -0.04F, -12.951F, -0.152F, -0.04F, -12.951F, -0.076F, -1F, -0.065F, -0.076F, -1F, 0F, -0.925F, -0.185F, -12.886F, -0.925F, -0.185F, -12.886F, -1F, -0.855F, 0F, -1F, -0.855F); // Cooling fin
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(14.689F, -1.834F, 0.203F, 16, 1, 1, 0F, -0.065F, -0.135F, -0.162F, -12.951F, -0.135F, -0.162F, -12.951F, -0.183F, -0.908F, -0.065F, -0.183F, -0.908F, 0F, -1F, -0.071F, -12.886F, -1F, -0.071F, -12.886F, -0.953F, -1F, 0F, -0.953F, -1F); // Cooling fin
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(14.689F, -1.834F, -0.365F, 16, 1, 1, 0F, -0.065F, -0.183F, -0.07F, -12.951F, -0.183F, -0.07F, -12.951F, -0.135F, -1F, -0.065F, -0.135F, -1F, 0F, -0.953F, -0.162F, -12.886F, -0.953F, -0.162F, -12.886F, -1F, -0.909F, 0F, -1F, -0.909F); // Cooling fin
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(9.377F, -2.643F, -0.35F, 24, 2, 4, 0F, 0F, 0F, -0.222F, -19.311F, 0F, -0.222F, -19.311F, 0F, -3.522F, 0F, 0F, -3.522F, 0F, -1.871F, 0F, -19.311F, -1.871F, 0F, -19.311F, -1.871F, -3.3F, 0F, -1.871F, -3.3F); // Barrel jacket
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(9.377F, -2.514F, -0.479F, 24, 2, 5, 0F, 0F, 0F, -0.129F, -19.311F, 0F, -0.129F, -19.311F, 0F, -4.171F, 0F, 0F, -4.171F, 0F, -1.778F, 0F, -19.311F, -1.778F, 0F, -19.311F, -1.778F, -4.042F, 0F, -1.778F, -4.042F); // Barrel jacket
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(9.377F, -2.292F, -0.479F, 24, 2, 5, 0F, 0F, 0F, 0F, -19.311F, 0F, 0F, -19.311F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.744F, 0F, -19.311F, -1.744F, 0F, -19.311F, -1.744F, -4.042F, 0F, -1.744F, -4.042F); // Barrel jacket
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(9.377F, -2.036F, -0.479F, 24, 2, 5, 0F, 0F, 0F, 0F, -19.311F, 0F, 0F, -19.311F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.778F, -0.129F, -19.311F, -1.778F, -0.129F, -19.311F, -1.778F, -4.171F, 0F, -1.778F, -4.171F); // Barrel jacket
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(9.377F, -1.814F, -0.35F, 24, 2, 4, 0F, 0F, 0F, 0F, -19.311F, 0F, 0F, -19.311F, 0F, -3.3F, 0F, 0F, -3.3F, 0F, -1.871F, -0.222F, -19.311F, -1.871F, -0.222F, -19.311F, -1.871F, -3.522F, 0F, -1.871F, -3.522F); // Barrel jacket
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(9.41F, -2.72F, 0.134F, 24, 1, 1, 0F, -0.065F, 0F, -0.067F, -19.443F, 0F, -0.067F, -19.443F, -0.034F, -0.855F, -0.065F, -0.034F, -0.855F, 0F, -0.851F, 0F, -19.377F, -0.851F, 0F, -19.377F, -0.816F, -0.922F, 0F, -0.816F, -0.922F); // Cooling fin
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(9.41F, -2.72F, -0.279F, 24, 1, 1, 0F, -0.065F, -0.034F, 0F, -19.443F, -0.034F, 0F, -19.443F, 0F, -0.922F, -0.065F, 0F, -0.922F, 0F, -0.816F, -0.067F, -19.377F, -0.816F, -0.067F, -19.377F, -0.851F, -0.855F, 0F, -0.851F, -0.855F); // Cooling fin
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(9.41F, -2.591F, 0.288F, 24, 1, 1, 0F, -0.065F, 0F, -0.122F, -19.443F, 0F, -0.122F, -19.443F, -0.064F, -0.821F, -0.065F, -0.064F, -0.821F, 0F, -0.89F, 0F, -19.377F, -0.89F, 0F, -19.377F, -0.826F, -0.943F, 0F, -0.826F, -0.943F); // Cooling fin
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(9.41F, -2.591F, -0.467F, 24, 1, 1, 0F, -0.065F, -0.064F, 0F, -19.443F, -0.064F, 0F, -19.443F, 0F, -0.943F, -0.065F, 0F, -0.943F, 0F, -0.826F, -0.122F, -19.377F, -0.826F, -0.122F, -19.377F, -0.89F, -0.821F, 0F, -0.89F, -0.821F); // Cooling fin
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(9.41F, -2.001F, 0.356F, 24, 1, 1, 0F, -0.065F, -0.076F, -0.185F, -19.443F, -0.076F, -0.185F, -19.443F, -0.152F, -0.855F, -0.065F, -0.152F, -0.855F, 0F, -1F, -0.04F, -19.377F, -1F, -0.04F, -19.377F, -0.925F, -1F, 0F, -0.925F, -1F); // Cooling fin
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(9.41F, -2.001F, -0.541F, 24, 1, 1, 0F, -0.065F, -0.152F, -0.04F, -19.443F, -0.152F, -0.04F, -19.443F, -0.076F, -1F, -0.065F, -0.076F, -1F, 0F, -0.925F, -0.185F, -19.377F, -0.925F, -0.185F, -19.377F, -1F, -0.855F, 0F, -1F, -0.855F); // Cooling fin
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(9.41F, -1.834F, 0.203F, 24, 1, 1, 0F, -0.065F, -0.135F, -0.162F, -19.443F, -0.135F, -0.162F, -19.443F, -0.183F, -0.908F, -0.065F, -0.183F, -0.908F, 0F, -1F, -0.071F, -19.377F, -1F, -0.071F, -19.377F, -0.953F, -1F, 0F, -0.953F, -1F); // Cooling fin
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(9.41F, -1.834F, -0.365F, 24, 1, 1, 0F, -0.065F, -0.183F, -0.07F, -19.443F, -0.183F, -0.07F, -19.443F, -0.135F, -1F, -0.065F, -0.135F, -1F, 0F, -0.953F, -0.162F, -19.377F, -0.953F, -0.162F, -19.377F, -1F, -0.909F, 0F, -1F, -0.909F); // Cooling fin
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(17.567F, -2.675F, -0.374F, 1, 2, 4, 0F, 0F, 0F, -0.237F, -0.921F, 0F, -0.237F, -0.921F, 0F, -3.489F, 0F, 0F, -3.489F, 0F, -1.863F, 0F, -0.921F, -1.863F, 0F, -0.921F, -1.863F, -3.252F, 0F, -1.863F, -3.252F); // Fin band
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(17.567F, -2.538F, -0.511F, 1, 2, 6, 0F, 0F, 0F, -0.137F, -0.921F, 0F, -0.137F, -0.921F, 0F, -5.115F, 0F, 0F, -5.115F, 0F, -1.763F, 0F, -0.921F, -1.763F, 0F, -0.921F, -1.763F, -4.978F, 0F, -1.763F, -4.978F); // Fin band
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(17.567F, -2.301F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.726F, 0F, -0.921F, -1.726F, 0F, -0.921F, -1.726F, -4.978F, 0F, -1.726F, -4.978F); // Fin band
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(17.567F, -2.027F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.763F, -0.137F, -0.921F, -1.763F, -0.137F, -0.921F, -1.763F, -5.115F, 0F, -1.763F, -5.115F); // Fin band
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(17.567F, -1.79F, -0.374F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -3.252F, 0F, 0F, -3.252F, 0F, -1.862F, -0.237F, -0.921F, -1.862F, -0.237F, -0.921F, -1.862F, -3.489F, 0F, -1.862F, -3.489F); // Fin band
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(14.944F, -2.675F, -0.374F, 1, 2, 4, 0F, 0F, 0F, -0.237F, -0.921F, 0F, -0.237F, -0.921F, 0F, -3.489F, 0F, 0F, -3.489F, 0F, -1.863F, 0F, -0.921F, -1.863F, 0F, -0.921F, -1.863F, -3.252F, 0F, -1.863F, -3.252F); // Fin band
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(14.944F, -2.538F, -0.511F, 1, 2, 6, 0F, 0F, 0F, -0.137F, -0.921F, 0F, -0.137F, -0.921F, 0F, -5.115F, 0F, 0F, -5.115F, 0F, -1.763F, 0F, -0.921F, -1.763F, 0F, -0.921F, -1.763F, -4.978F, 0F, -1.763F, -4.978F); // Fin band
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(14.944F, -2.301F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.726F, 0F, -0.921F, -1.726F, 0F, -0.921F, -1.726F, -4.978F, 0F, -1.726F, -4.978F); // Fin band
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(14.944F, -2.027F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.763F, -0.137F, -0.921F, -1.763F, -0.137F, -0.921F, -1.763F, -5.115F, 0F, -1.763F, -5.115F); // Fin band
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(14.944F, -1.79F, -0.374F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -3.252F, 0F, 0F, -3.252F, 0F, -1.862F, -0.237F, -0.921F, -1.862F, -0.237F, -0.921F, -1.862F, -3.489F, 0F, -1.862F, -3.489F); // Fin band
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(13.731F, -2.675F, -0.374F, 1, 2, 4, 0F, 0F, 0F, -0.237F, -0.921F, 0F, -0.237F, -0.921F, 0F, -3.489F, 0F, 0F, -3.489F, 0F, -1.863F, 0F, -0.921F, -1.863F, 0F, -0.921F, -1.863F, -3.252F, 0F, -1.863F, -3.252F); // Fin band
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(13.731F, -2.538F, -0.511F, 1, 2, 6, 0F, 0F, 0F, -0.137F, -0.921F, 0F, -0.137F, -0.921F, 0F, -5.115F, 0F, 0F, -5.115F, 0F, -1.763F, 0F, -0.921F, -1.763F, 0F, -0.921F, -1.763F, -4.978F, 0F, -1.763F, -4.978F); // Fin band
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(13.731F, -2.301F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.726F, 0F, -0.921F, -1.726F, 0F, -0.921F, -1.726F, -4.978F, 0F, -1.726F, -4.978F); // Fin band
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(13.731F, -2.027F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.763F, -0.137F, -0.921F, -1.763F, -0.137F, -0.921F, -1.763F, -5.115F, 0F, -1.763F, -5.115F); // Fin band
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(13.731F, -1.79F, -0.374F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.921F, 0F, 0F, -0.921F, 0F, -3.252F, 0F, 0F, -3.252F, 0F, -1.862F, -0.237F, -0.921F, -1.862F, -0.237F, -0.921F, -1.862F, -3.489F, 0F, -1.862F, -3.489F); // Fin band
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(9.633F, -2.675F, -0.374F, 1, 2, 4, 0F, 0F, 0F, -0.237F, -0.922F, 0F, -0.237F, -0.922F, 0F, -3.489F, 0F, 0F, -3.489F, 0F, -1.863F, 0F, -0.922F, -1.863F, 0F, -0.922F, -1.863F, -3.252F, 0F, -1.863F, -3.252F); // Fin band
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(9.633F, -2.538F, -0.511F, 1, 2, 6, 0F, 0F, 0F, -0.137F, -0.922F, 0F, -0.137F, -0.922F, 0F, -5.115F, 0F, 0F, -5.115F, 0F, -1.763F, 0F, -0.922F, -1.763F, 0F, -0.922F, -1.763F, -4.978F, 0F, -1.763F, -4.978F); // Fin band
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(9.633F, -2.301F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.922F, 0F, 0F, -0.922F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.726F, 0F, -0.922F, -1.726F, 0F, -0.922F, -1.726F, -4.978F, 0F, -1.726F, -4.978F); // Fin band
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(9.633F, -2.027F, -0.511F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.922F, 0F, 0F, -0.922F, 0F, -4.978F, 0F, 0F, -4.978F, 0F, -1.763F, -0.137F, -0.922F, -1.763F, -0.137F, -0.922F, -1.763F, -5.115F, 0F, -1.763F, -5.115F); // Fin band
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(9.633F, -1.79F, -0.374F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.922F, 0F, 0F, -0.922F, 0F, -3.252F, 0F, 0F, -3.252F, 0F, -1.862F, -0.237F, -0.922F, -1.862F, -0.237F, -0.922F, -1.862F, -3.489F, 0F, -1.862F, -3.489F); // Fin band
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(14.033F, -2.721F, -0.408F, 4, 2, 5, 0F, 0F, 0F, -0.259F, -3.344F, 0F, -0.259F, -3.344F, 0F, -4.443F, 0F, 0F, -4.443F, 0F, -1.851F, 0F, -3.344F, -1.851F, 0F, -3.344F, -1.851F, -4.184F, 0F, -1.851F, -4.184F); // Jacket ring
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(14.033F, -2.572F, -0.557F, 4, 2, 6, 0F, 0F, 0F, -0.149F, -3.344F, 0F, -0.149F, -3.344F, 0F, -5.035F, 0F, 0F, -5.035F, 0F, -1.741F, 0F, -3.344F, -1.741F, 0F, -3.344F, -1.741F, -4.886F, 0F, -1.741F, -4.886F); // Jacket ring
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(14.033F, -2.313F, -0.557F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.344F, 0F, 0F, -3.344F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -1.702F, 0F, -3.344F, -1.702F, 0F, -3.344F, -1.702F, -4.886F, 0F, -1.702F, -4.886F); // Jacket ring
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(14.033F, -2.015F, -0.557F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.344F, 0F, 0F, -3.344F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -1.741F, -0.149F, -3.344F, -1.741F, -0.149F, -3.344F, -1.741F, -5.035F, 0F, -1.741F, -5.035F); // Jacket ring
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(14.033F, -1.756F, -0.408F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.344F, 0F, 0F, -3.344F, 0F, -4.184F, 0F, 0F, -4.184F, 0F, -1.851F, -0.259F, -3.344F, -1.851F, -0.259F, -3.344F, -1.851F, -4.443F, 0F, -1.851F, -4.443F); // Jacket ring
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(14.492F, -3.082F, -0.164F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.935F, -0.066F, 0F, -0.935F, -0.066F, -1.672F, 0F, 0F, -1.672F, 0F, -2.508F, 0F, -0.935F, -2.508F, 0F, -0.935F, -2.508F, -1.672F, 0F, -2.508F, -1.672F); // Jacket sight
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(14.295F, -3.082F, -0.164F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -1.672F, 0F, 0F, -1.672F, 0F, -2.508F, 0F, -0.803F, -2.508F, 0F, -0.803F, -2.508F, -1.672F, 0F, -2.508F, -1.672F); // Jacket sight
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(14.23F, -3.082F, -0.164F, 1, 3, 2, 0F, 0F, -0.066F, 0F, -0.935F, 0F, 0F, -0.935F, 0F, -1.672F, 0F, -0.066F, -1.672F, 0F, -2.508F, 0F, -0.935F, -2.508F, 0F, -0.935F, -2.508F, -1.672F, 0F, -2.508F, -1.672F); // Jacket sight
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(14.262F, -1.672F, -0.131F, 1, 2, 2, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -1.738F, 0F, 0F, -1.738F, 0F, -1.639F, 0F, -0.803F, -1.639F, 0F, -0.803F, -1.639F, -1.738F, 0F, -1.639F, -1.738F); // Bipod clip
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(7.016F, -2.643F, -0.35F, 12, 2, 4, 0F, 0F, 0F, -0.222F, -9.606F, 0F, -0.222F, -9.606F, 0F, -3.522F, 0F, 0F, -3.522F, 0F, -1.871F, 0F, -9.606F, -1.871F, 0F, -9.606F, -1.871F, -3.3F, 0F, -1.871F, -3.3F); // Barrel jacket
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(7.016F, -2.514F, -0.479F, 12, 2, 5, 0F, 0F, 0F, -0.129F, -9.606F, 0F, -0.129F, -9.606F, 0F, -4.171F, 0F, 0F, -4.171F, 0F, -1.778F, 0F, -9.606F, -1.778F, 0F, -9.606F, -1.778F, -4.042F, 0F, -1.778F, -4.042F); // Barrel jacket
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(7.016F, -2.292F, -0.479F, 12, 2, 5, 0F, 0F, 0F, 0F, -9.606F, 0F, 0F, -9.606F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.744F, 0F, -9.606F, -1.744F, 0F, -9.606F, -1.744F, -4.042F, 0F, -1.744F, -4.042F); // Barrel jacket
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(7.016F, -2.036F, -0.479F, 12, 2, 5, 0F, 0F, 0F, 0F, -9.606F, 0F, 0F, -9.606F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.778F, -0.129F, -9.606F, -1.778F, -0.129F, -9.606F, -1.778F, -4.171F, 0F, -1.778F, -4.171F); // Barrel jacket
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(7.016F, -1.814F, -0.35F, 12, 2, 4, 0F, 0F, 0F, 0F, -9.606F, 0F, 0F, -9.606F, 0F, -3.3F, 0F, 0F, -3.3F, 0F, -1.871F, -0.222F, -9.606F, -1.871F, -0.222F, -9.606F, -1.871F, -3.522F, 0F, -1.871F, -3.522F); // Barrel jacket
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(6.885F, -2.715F, -0.403F, 1, 2, 5, 0F, 0F, 0F, -0.255F, -0.803F, 0F, -0.255F, -0.803F, 0F, -4.449F, 0F, 0F, -4.449F, 0F, -1.852F, 0F, -0.803F, -1.852F, 0F, -0.803F, -1.852F, -4.194F, 0F, -1.852F, -4.194F); // Jacket ring
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(6.885F, -2.567F, -0.551F, 1, 2, 6, 0F, 0F, 0F, -0.148F, -0.803F, 0F, -0.148F, -0.803F, 0F, -5.046F, 0F, 0F, -5.046F, 0F, -1.745F, 0F, -0.803F, -1.745F, 0F, -0.803F, -1.745F, -4.898F, 0F, -1.745F, -4.898F); // Jacket ring
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(6.885F, -2.312F, -0.551F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -4.898F, 0F, 0F, -4.898F, 0F, -1.704F, 0F, -0.803F, -1.704F, 0F, -0.803F, -1.704F, -4.898F, 0F, -1.704F, -4.898F); // Jacket ring
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(6.885F, -2.016F, -0.551F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -4.898F, 0F, 0F, -4.898F, 0F, -1.745F, -0.148F, -0.803F, -1.745F, -0.148F, -0.803F, -1.745F, -5.046F, 0F, -1.745F, -5.046F); // Jacket ring
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(6.885F, -1.761F, -0.403F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -4.194F, 0F, 0F, -4.194F, 0F, -1.852F, -0.255F, -0.803F, -1.852F, -0.255F, -0.803F, -1.852F, -4.449F, 0F, -1.852F, -4.449F); // Jacket ring
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(6.459F, -2.616F, -0.331F, 3, 2, 4, 0F, 0F, 0F, -0.21F, -2.574F, 0F, -0.21F, -2.574F, 0F, -3.548F, 0F, 0F, -3.548F, 0F, -1.879F, 0F, -2.574F, -1.879F, 0F, -2.574F, -1.879F, -3.338F, 0F, -1.879F, -3.338F); // Barrel latch
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(6.459F, -2.495F, -0.452F, 3, 2, 5, 0F, 0F, 0F, -0.121F, -2.574F, 0F, -0.121F, -2.574F, 0F, -4.217F, 0F, 0F, -4.217F, 0F, -1.79F, 0F, -2.574F, -1.79F, 0F, -2.574F, -1.79F, -4.096F, 0F, -1.79F, -4.096F); // Barrel latch
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(6.459F, -2.285F, -0.452F, 3, 2, 5, 0F, 0F, 0F, 0F, -2.574F, 0F, 0F, -2.574F, 0F, -4.096F, 0F, 0F, -4.096F, 0F, -1.758F, 0F, -2.574F, -1.758F, 0F, -2.574F, -1.758F, -4.096F, 0F, -1.758F, -4.096F); // Barrel latch
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(6.459F, -2.043F, -0.452F, 3, 2, 5, 0F, 0F, 0F, 0F, -2.574F, 0F, 0F, -2.574F, 0F, -4.096F, 0F, 0F, -4.096F, 0F, -1.79F, -0.121F, -2.574F, -1.79F, -0.121F, -2.574F, -1.79F, -4.217F, 0F, -1.79F, -4.217F); // Barrel latch
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(6.459F, -1.833F, -0.331F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.574F, 0F, 0F, -2.574F, 0F, -3.338F, 0F, 0F, -3.338F, 0F, -1.878F, -0.21F, -2.574F, -1.878F, -0.21F, -2.574F, -1.878F, -3.548F, 0F, -1.878F, -3.548F); // Barrel latch
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(6.754F, -2.984F, -0.164F, 6, 2, 2, 0F, 0F, 0F, 0F, -4.918F, -0.017F, 0F, -4.918F, -0.017F, -1.672F, 0F, 0F, -1.672F, 0F, -1.77F, 0F, -4.918F, -1.77F, 0F, -4.918F, -1.77F, -1.672F, 0F, -1.77F, -1.672F); // Rear sight
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(6.689F, -3.098F, -0.164F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.935F, -0.114F, 0F, -0.935F, -0.114F, -1.672F, 0F, 0F, -1.672F, 0F, -2.591F, 0F, -0.935F, -2.656F, 0F, -0.935F, -2.656F, -1.672F, 0F, -2.591F, -1.672F); // Rear sight
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(6.328F, -3.098F, -0.164F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -1.672F, 0F, 0F, -1.672F, 0F, -2.591F, 0F, -1.639F, -2.591F, 0F, -1.639F, -2.591F, -1.672F, 0F, -2.591F, -1.672F); // Rear sight
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(6.197F, -3.098F, -0.164F, 2, 3, 2, 0F, 0F, -0.18F, 0F, -1.869F, 0F, 0F, -1.869F, 0F, -1.672F, 0F, -0.18F, -1.672F, 0F, -2.623F, 0F, -1.869F, -2.591F, 0F, -1.869F, -2.591F, -1.672F, 0F, -2.623F, -1.672F); // Rear sight
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(5.788F, -2.905F, -0.262F, 3, 1, 3, 0F, -0.131F, 0F, 0F, -2.707F, 0F, 0F, -2.707F, 0F, -2.476F, -0.131F, 0F, -2.476F, 0F, -0.905F, 0F, -2.576F, -0.905F, 0F, -2.576F, -0.905F, -2.476F, 0F, -0.905F, -2.476F); // Sight wheel
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(5.738F, -2.81F, -0.262F, 3, 1, 3, 0F, -0.05F, 0F, 0F, -2.526F, 0F, 0F, -2.526F, 0F, -2.476F, -0.05F, 0F, -2.476F, 0F, -0.846F, 0F, -2.476F, -0.846F, 0F, -2.476F, -0.846F, -2.476F, 0F, -0.846F, -2.476F); // Sight wheel
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(5.738F, -2.656F, -0.262F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -2.476F, 0F, 0F, -2.476F, -0.05F, -0.846F, 0F, -2.526F, -0.846F, 0F, -2.526F, -0.846F, -2.476F, -0.05F, -0.846F, -2.476F); // Sight wheel
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(5.788F, -2.502F, -0.262F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.576F, 0F, 0F, -2.576F, 0F, -2.476F, 0F, 0F, -2.476F, -0.131F, -0.905F, 0F, -2.707F, -0.905F, 0F, -2.707F, -0.905F, -2.476F, -0.131F, -0.905F, -2.476F); // Sight wheel
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(6.262F, -2.721F, -0.41F, 2, 1, 5, 0F, 0F, 0F, -0.066F, -1.77F, -0.065F, -0.066F, -1.77F, -0.065F, -4.246F, 0F, 0F, -4.246F, 0F, -0.918F, 0F, -1.77F, -0.853F, 0F, -1.77F, -0.853F, -4.18F, 0F, -0.918F, -4.18F); // Receiver front
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(6.262F, -2.639F, -0.41F, 2, 5, 5, 0F, 0F, 0F, 0F, -1.77F, -0.065F, 0F, -1.77F, -0.065F, -4.18F, 0F, 0F, -4.18F, 0F, -4.017F, 0F, -1.77F, -4.05F, 0F, -1.77F, -4.05F, -4.18F, 0F, -4.017F, -4.18F); // Receiver front
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(6.262F, -1.689F, -0.41F, 2, 1, 5, 0F, 0F, -0.033F, 0F, -1.77F, 0F, 0F, -1.77F, 0F, -4.18F, 0F, -0.033F, -4.18F, 0F, -0.885F, -0.066F, -1.77F, -0.918F, -0.066F, -1.77F, -0.918F, -4.246F, 0F, -0.885F, -4.246F); // Receiver front
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(4.59F, -2.721F, -0.41F, 9, 1, 5, 0F, 0F, 0F, -0.066F, -7.328F, 0F, -0.066F, -7.328F, 0F, -4.246F, 0F, 0F, -4.246F, 0F, -0.918F, 0F, -7.328F, -0.918F, 0F, -7.328F, -0.918F, -4.18F, 0F, -0.918F, -4.18F); // Receiver front
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(4.59F, -2.639F, -0.41F, 9, 5, 5, 0F, 0F, 0F, 0F, -7.328F, 0F, 0F, -7.328F, 0F, -4.18F, 0F, 0F, -4.18F, 0F, -4.017F, 0F, -7.328F, -4.017F, 0F, -7.328F, -4.017F, -4.18F, 0F, -4.017F, -4.18F); // Receiver front
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(4.59F, -1.656F, -0.41F, 9, 1, 5, 0F, 0F, 0F, 0F, -7.328F, 0F, 0F, -7.328F, 0F, -4.18F, 0F, 0F, -4.18F, 0F, -0.918F, -0.066F, -7.328F, -0.918F, -0.066F, -7.328F, -0.918F, -4.246F, 0F, -0.918F, -4.246F); // Receiver front
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(4.59F, -3.279F, -0.492F, 1, 10, 5, 0F, 0F, 0F, 0F, -0.951F, -0.033F, 0F, -0.951F, -0.033F, -4.016F, 0F, 0F, -4.016F, 0F, -8.131F, 0F, -0.951F, -8.131F, 0F, -0.951F, -8.131F, -4.016F, 0F, -8.131F, -4.016F); // Receiver plate
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(4.426F, -3.279F, -0.492F, 1, 10, 5, 0F, 0F, 0F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -4.016F, 0F, 0F, -4.016F, 0F, -8.111F, 0F, -0.836F, -8.111F, 0F, -0.836F, -8.111F, -4.016F, 0F, -8.111F, -4.016F); // Receiver plate
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(2.361F, -3.18F, -0.426F, 11, 1, 5, 0F, 0F, 0F, -0.078F, -8.902F, 0F, -0.078F, -8.902F, 0F, -4.226F, 0F, 0F, -4.226F, 0F, -0.902F, 0F, -8.902F, -0.902F, 0F, -8.902F, -0.902F, -4.148F, 0F, -0.902F, -4.148F); // Receiver
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(2.361F, -3.082F, -0.426F, 11, 8, 5, 0F, 0F, 0F, 0F, -8.902F, 0F, 0F, -8.902F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -6.426F, 0F, -8.902F, -6.426F, 0F, -8.902F, -6.426F, -4.148F, 0F, -6.426F, -4.148F); // Receiver
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(2.361F, -1.508F, -0.426F, 11, 1, 5, 0F, 0F, 0F, 0F, -8.902F, 0F, 0F, -8.902F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.902F, -0.078F, -8.902F, -0.902F, -0.078F, -8.902F, -0.902F, -4.226F, 0F, -0.902F, -4.226F); // Receiver
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(1.902F, -3.18F, -0.426F, 3, 1, 5, 0F, 0F, 0F, -0.065F, -2.541F, 0F, -0.065F, -2.541F, 0F, -4.213F, 0F, 0F, -4.213F, 0F, -0.918F, 0F, -2.541F, -0.918F, 0F, -2.541F, -0.918F, -4.148F, 0F, -0.918F, -4.148F); // Receiver
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(1.902F, -3.098F, -0.426F, 3, 7, 5, 0F, 0F, 0F, 0F, -2.541F, 0F, 0F, -2.541F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -5.722F, 0F, -2.541F, -5.722F, 0F, -2.541F, -5.722F, -4.148F, 0F, -5.722F, -4.148F); // Receiver
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(1.902F, -1.82F, -0.426F, 3, 1, 5, 0F, 0F, 0F, 0F, -2.541F, 0F, 0F, -2.541F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.918F, -0.065F, -2.541F, -0.918F, -0.065F, -2.541F, -0.918F, -4.213F, 0F, -0.918F, -4.213F); // Receiver
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(1.672F, -3.18F, -0.426F, 2, 1, 5, 0F, 0F, -0.065F, -0.065F, -1.77F, 0F, -0.065F, -1.77F, 0F, -4.213F, 0F, -0.065F, -4.213F, 0F, -0.853F, 0F, -1.77F, -0.918F, 0F, -1.77F, -0.918F, -4.148F, 0F, -0.853F, -4.148F); // Receiver
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(1.672F, -3.098F, -0.426F, 2, 7, 5, 0F, 0F, -0.065F, 0F, -1.77F, 0F, 0F, -1.77F, 0F, -4.148F, 0F, -0.065F, -4.148F, 0F, -5.722F, 0F, -1.77F, -5.722F, 0F, -1.77F, -5.722F, -4.148F, 0F, -5.722F, -4.148F); // Receiver
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(1.672F, -1.82F, -0.426F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.77F, 0F, 0F, -1.77F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.918F, -0.065F, -1.77F, -0.918F, -0.065F, -1.77F, -0.918F, -4.213F, 0F, -0.918F, -4.213F); // Receiver
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(1.377F, -3.115F, -0.426F, 1, 2, 5, 0F, -0.295F, 0F, -0.065F, -0.705F, -0.082F, 0F, -0.705F, -0.082F, -4.148F, -0.295F, 0F, -4.213F, 0F, -1.803F, -0.065F, -1F, -1.721F, 0F, -1F, -1.721F, -4.148F, 0F, -1.803F, -4.213F); // Receiver
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(1.377F, -3.033F, -0.426F, 2, 7, 5, 0F, 0F, -0.197F, 0F, -1.705F, 0F, 0F, -1.705F, 0F, -4.148F, 0F, -0.197F, -4.148F, 0F, -5.787F, 0F, -1.705F, -5.787F, 0F, -1.705F, -5.787F, -4.148F, 0F, -5.787F, -4.148F); // Receiver
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(1.377F, -1.82F, -0.426F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.705F, 0F, 0F, -1.705F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.918F, -0.065F, -1.705F, -0.918F, -0.065F, -1.705F, -0.918F, -4.213F, 0F, -0.918F, -4.213F); // Receiver
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(0.623F, -2.918F, -0.426F, 1, 4, 5, 0F, -0.754F, 0F, -0.065F, -0.246F, -0.082F, 0F, -0.246F, -0.082F, -4.148F, -0.754F, 0F, -4.213F, 0F, -3.869F, -0.065F, -1F, -3.787F, 0F, -1F, -3.787F, -4.148F, 0F, -3.869F, -4.213F); // Receiver
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(0.623F, -2.836F, -0.426F, 4, 6, 5, 0F, 0F, -0.131F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -4.148F, 0F, -0.131F, -4.148F, 0F, -4.984F, 0F, -3.246F, -4.984F, 0F, -3.246F, -4.984F, -4.148F, 0F, -4.984F, -4.148F); // Receiver
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(0.623F, -1.82F, -0.426F, 4, 1, 5, 0F, 0F, 0F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.918F, -0.065F, -3.246F, -0.918F, -0.065F, -3.246F, -0.918F, -4.213F, 0F, -0.918F, -4.213F); // Receiver
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(0.033F, -2.787F, -0.426F, 3, 1, 5, 0F, 0F, -0.066F, -0.065F, -2.41F, 0F, -0.065F, -2.41F, 0F, -4.213F, 0F, -0.066F, -4.213F, 0F, -0.852F, 0F, -2.41F, -0.918F, 0F, -2.41F, -0.918F, -4.148F, 0F, -0.852F, -4.148F); // Receiver
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(0.033F, -2.705F, -0.426F, 3, 5, 5, 0F, 0F, -0.066F, 0F, -2.41F, 0F, 0F, -2.41F, 0F, -4.148F, 0F, -0.066F, -4.148F, 0F, -4.115F, 0F, -2.41F, -4.115F, 0F, -2.41F, -4.115F, -4.148F, 0F, -4.115F, -4.148F); // Receiver
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(0.033F, -1.82F, -0.426F, 3, 1, 5, 0F, 0F, 0F, 0F, -2.41F, 0F, 0F, -2.41F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.918F, -0.065F, -2.41F, -0.918F, -0.065F, -2.41F, -0.918F, -4.213F, 0F, -0.918F, -4.213F); // Receiver
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(-1.049F, -2.721F, -0.426F, 6, 1, 5, 0F, 0F, 0F, -0.065F, -4.918F, 0F, -0.065F, -4.918F, 0F, -4.213F, 0F, 0F, -4.213F, 0F, -0.918F, 0F, -4.918F, -0.918F, 0F, -4.918F, -0.918F, -4.148F, 0F, -0.918F, -4.148F); // Receiver
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(-1.049F, -2.639F, -0.426F, 6, 5, 5, 0F, 0F, 0F, 0F, -4.918F, 0F, 0F, -4.918F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -4.181F, 0F, -4.918F, -4.181F, 0F, -4.918F, -4.181F, -4.148F, 0F, -4.181F, -4.148F); // Receiver
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(-1.049F, -1.82F, -0.426F, 6, 1, 5, 0F, 0F, 0F, 0F, -4.918F, 0F, 0F, -4.918F, 0F, -4.148F, 0F, 0F, -4.148F, 0F, -0.918F, -0.065F, -4.918F, -0.918F, -0.065F, -4.918F, -0.918F, -4.213F, 0F, -0.918F, -4.213F); // Receiver
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(-1.869F, -2.721F, -0.393F, 5, 1, 4, 0F, 0F, 0F, -0.065F, -4.18F, 0F, -0.065F, -4.18F, 0F, -3.279F, 0F, 0F, -3.279F, 0F, -0.918F, 0F, -4.18F, -0.918F, 0F, -4.18F, -0.918F, -3.214F, 0F, -0.918F, -3.214F); // Receiver rear
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(-1.869F, -2.639F, -0.393F, 5, 7, 4, 0F, 0F, 0F, 0F, -4.18F, 0F, 0F, -4.18F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -5.787F, 0F, -4.18F, -5.754F, 0F, -4.18F, -5.754F, -3.214F, 0F, -5.787F, -3.214F); // Receiver rear
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(-1.869F, -1.426F, -0.393F, 5, 1, 4, 0F, 0F, 0F, 0F, -4.18F, -0.033F, 0F, -4.18F, -0.033F, -3.214F, 0F, 0F, -3.214F, 0F, -0.918F, -0.065F, -4.18F, -0.885F, -0.065F, -4.18F, -0.885F, -3.279F, 0F, -0.918F, -3.279F); // Receiver rear
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(-2.459F, -2.721F, -0.393F, 3, 1, 4, 0F, 0F, 0F, -0.065F, -2.41F, 0F, -0.065F, -2.41F, 0F, -3.279F, 0F, 0F, -3.279F, 0F, -0.918F, 0F, -2.41F, -0.918F, 0F, -2.41F, -0.918F, -3.214F, 0F, -0.918F, -3.214F); // Receiver rear
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(-2.459F, -2.639F, -0.393F, 4, 7, 4, 0F, 0F, 0F, 0F, -3.41F, 0F, 0F, -3.41F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -5.951F, 0F, -3.41F, -5.787F, 0F, -3.41F, -5.787F, -3.214F, 0F, -5.951F, -3.214F); // Receiver rear
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(-2.459F, -1.59F, -0.393F, 1, 4, 4, 0F, 0F, -0.082F, -0.065F, -1F, 0F, 0F, -1F, 0F, -3.214F, 0F, -0.082F, -3.279F, -0.59F, -3.754F, -0.065F, -0.41F, -3.836F, 0F, -0.41F, -3.836F, -3.214F, -0.59F, -3.754F, -3.279F); // Receiver rear
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(-3.18F, -2.721F, -0.393F, 4, 1, 4, 0F, 0F, 0F, -0.065F, -3.279F, 0F, -0.065F, -3.279F, 0F, -3.279F, 0F, 0F, -3.279F, 0F, -0.918F, 0F, -3.279F, -0.918F, 0F, -3.279F, -0.918F, -3.214F, 0F, -0.918F, -3.214F); // Receiver rear
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(-3.18F, -2.639F, -0.393F, 4, 6, 4, 0F, 0F, 0F, 0F, -3.279F, 0F, 0F, -3.279F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -5.05F, 0F, -3.279F, -4.951F, 0F, -3.279F, -4.951F, -3.214F, 0F, -5.05F, -3.214F); // Receiver rear
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(-3.18F, -1.689F, -0.393F, 1, 4, 4, 0F, 0F, -0.082F, -0.065F, -1F, 0F, 0F, -1F, 0F, -3.214F, 0F, -0.082F, -3.279F, -0.721F, -3.819F, -0.065F, -0.279F, -3.901F, 0F, -0.279F, -3.901F, -3.214F, -0.721F, -3.819F, -3.279F); // Receiver rear
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(-3.738F, -2.721F, -0.393F, 3, 1, 4, 0F, 0F, 0F, -0.065F, -2.442F, 0F, -0.065F, -2.442F, 0F, -3.279F, 0F, 0F, -3.279F, 0F, -0.918F, 0F, -2.442F, -0.918F, 0F, -2.442F, -0.918F, -3.214F, 0F, -0.918F, -3.214F); // Receiver rear
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(-3.738F, -2.639F, -0.393F, 3, 5, 4, 0F, 0F, 0F, 0F, -2.442F, 0F, 0F, -2.442F, 0F, -3.214F, 0F, 0F, -3.214F, 0F, -4.082F, 0F, -2.442F, -4.05F, 0F, -2.442F, -4.05F, -3.214F, 0F, -4.082F, -3.214F); // Receiver rear
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(-3.738F, -1.721F, -0.393F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.442F, -0.032F, 0F, -2.442F, -0.032F, -3.214F, 0F, 0F, -3.214F, 0F, -0.918F, -0.065F, -2.442F, -0.886F, -0.065F, -2.442F, -0.886F, -3.279F, 0F, -0.918F, -3.279F); // Receiver rear
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(1.738F, -3.246F, -0.131F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -1.738F, 0F, 0F, -1.738F, 0F, -0.836F, 0F, -0.836F, -0.869F, 0F, -0.836F, -0.869F, -1.738F, 0F, -0.836F, -1.738F); // Cover latch
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(-2.033F, -2.902F, -0.443F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.836F, -0.05F, 0F, -0.836F, -0.05F, -4.114F, 0F, 0F, -4.114F, 0F, -2.524F, 0F, -0.836F, -2.524F, 0F, -0.836F, -2.524F, -4.114F, 0F, -2.524F, -4.114F); // Cover catch
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(-2.721F, -2.902F, -0.443F, 4, 3, 5, 0F, 0F, -0.115F, 0F, -3.312F, 0F, 0F, -3.312F, 0F, -4.114F, 0F, -0.115F, -4.114F, 0F, -2.524F, 0F, -3.312F, -2.524F, 0F, -3.312F, -2.524F, -4.114F, 0F, -2.524F, -4.114F); // Cover catch
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(1.869F, -2.721F, -0.492F, 13, 1, 1, 0F, 0F, 0F, -0.026F, -10.574F, 0F, -0.026F, -10.574F, 0F, -0.928F, 0F, 0F, -0.928F, 0F, -0.968F, 0F, -10.574F, -0.968F, 0F, -10.574F, -0.968F, -0.901F, 0F, -0.968F, -0.901F); // Counter plate
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(1.869F, -2.689F, -0.492F, 13, 3, 1, 0F, 0F, 0F, 0F, -10.574F, 0F, 0F, -10.574F, 0F, -0.901F, 0F, 0F, -0.901F, 0F, -2.475F, 0F, -10.574F, -2.475F, 0F, -10.574F, -2.475F, -0.901F, 0F, -2.475F, -0.901F); // Counter plate
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(1.869F, -2.164F, -0.492F, 13, 1, 1, 0F, 0F, 0F, 0F, -10.574F, 0F, 0F, -10.574F, 0F, -0.901F, 0F, 0F, -0.901F, 0F, -0.967F, -0.026F, -10.574F, -0.967F, -0.026F, -10.574F, -0.967F, -0.928F, 0F, -0.967F, -0.928F); // Counter plate
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(-4.066F, -2.741F, -0.408F, 2, 2, 5, 0F, 0F, 0F, -0.259F, -1.639F, 0F, -0.259F, -1.639F, 0F, -4.443F, 0F, 0F, -4.443F, 0F, -1.831F, 0F, -1.639F, -1.831F, 0F, -1.639F, -1.831F, -4.184F, 0F, -1.831F, -4.184F); // Stock ring
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(-4.066F, -2.572F, -0.557F, 2, 2, 6, 0F, 0F, 0F, -0.149F, -1.639F, 0F, -0.149F, -1.639F, 0F, -5.035F, 0F, 0F, -5.035F, 0F, -1.741F, 0F, -1.639F, -1.741F, 0F, -1.639F, -1.741F, -4.886F, 0F, -1.741F, -4.886F); // Stock ring
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(-4.066F, -2.313F, -0.557F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -1.702F, 0F, -1.639F, -1.702F, 0F, -1.639F, -1.702F, -4.886F, 0F, -1.702F, -4.886F); // Stock ring
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(-4.066F, -2.015F, -0.557F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.886F, 0F, 0F, -4.886F, 0F, -1.741F, -0.149F, -1.639F, -1.741F, -0.149F, -1.639F, -1.741F, -5.035F, 0F, -1.741F, -5.035F); // Stock ring
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(-4.066F, -1.756F, -0.408F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -4.184F, 0F, 0F, -4.184F, 0F, -1.851F, -0.259F, -1.639F, -1.851F, -0.259F, -1.639F, -1.851F, -4.443F, 0F, -1.851F, -4.443F); // Stock ring
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(-4.82F, -2.705F, -0.361F, 4, 1, 4, 0F, 0F, 0F, -0.105F, -3.213F, -0.016F, -0.105F, -3.213F, -0.016F, -3.383F, 0F, 0F, -3.383F, 0F, -0.869F, 0F, -3.213F, -0.852F, 0F, -3.213F, -0.852F, -3.278F, 0F, -0.869F, -3.278F); // Stock
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(-4.82F, -2.574F, -0.361F, 4, 5, 4, 0F, 0F, 0F, 0F, -3.213F, -0.017F, 0F, -3.213F, -0.017F, -3.278F, 0F, 0F, -3.278F, 0F, -4.098F, 0F, -3.213F, -4.164F, 0F, -3.213F, -4.164F, -3.278F, 0F, -4.098F, -3.278F); // Stock
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(-4.82F, -1.738F, -0.361F, 4, 1, 4, 0F, 0F, -0.066F, 0F, -3.213F, 0F, 0F, -3.213F, 0F, -3.278F, 0F, -0.066F, -3.278F, 0F, -0.803F, -0.105F, -3.213F, -0.869F, -0.105F, -3.213F, -0.869F, -3.383F, 0F, -0.803F, -3.383F); // Stock
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(-5.246F, -2.738F, -0.361F, 3, 1, 4, 0F, 0F, 0F, -0.105F, -2.574F, -0.033F, -0.105F, -2.574F, -0.033F, -3.383F, 0F, 0F, -3.383F, 0F, -0.869F, 0F, -2.574F, -0.836F, 0F, -2.574F, -0.836F, -3.278F, 0F, -0.869F, -3.278F); // Stock
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(-5.246F, -2.607F, -0.361F, 3, 6, 4, 0F, 0F, 0F, 0F, -2.574F, -0.033F, 0F, -2.574F, -0.033F, -3.278F, 0F, 0F, -3.278F, 0F, -4.934F, 0F, -2.574F, -5.065F, 0F, -2.574F, -5.065F, -3.278F, 0F, -4.934F, -3.278F); // Stock
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(-5.246F, -1.672F, -0.361F, 3, 1, 4, 0F, 0F, -0.131F, 0F, -2.574F, 0F, 0F, -2.574F, 0F, -3.278F, 0F, -0.131F, -3.278F, 0F, -0.738F, -0.105F, -2.574F, -0.869F, -0.105F, -2.574F, -0.869F, -3.383F, 0F, -0.738F, -3.383F); // Stock
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(-5.475F, -2.77F, -0.361F, 2, 1, 4, 0F, 0F, 0F, -0.105F, -1.771F, -0.032F, -0.105F, -1.771F, -0.032F, -3.383F, 0F, 0F, -3.383F, 0F, -0.869F, 0F, -1.771F, -0.837F, 0F, -1.771F, -0.837F, -3.278F, 0F, -0.869F, -3.278F); // Stock
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(-5.475F, -2.639F, -0.361F, 2, 7, 4, 0F, 0F, 0F, 0F, -1.771F, -0.032F, 0F, -1.771F, -0.032F, -3.278F, 0F, 0F, -3.278F, 0F, -5.672F, 0F, -1.771F, -5.902F, 0F, -1.771F, -5.902F, -3.278F, 0F, -5.672F, -3.278F); // Stock
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(-5.475F, -1.541F, -0.361F, 1, 2, 4, 0F, -0.229F, 0F, 0F, -0.771F, -0.131F, -0.105F, -0.771F, -0.131F, -3.383F, -0.229F, 0F, -3.278F, 0F, -1.77F, 0F, -1F, -1.639F, -0.105F, -1F, -1.639F, -3.383F, 0F, -1.77F, -3.278F); // Stock
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(-5.803F, -2.852F, -0.361F, 2, 1, 4, 0F, 0F, 0F, -0.105F, -1.672F, -0.082F, -0.105F, -1.672F, -0.082F, -3.383F, 0F, 0F, -3.383F, 0F, -0.869F, 0F, -1.672F, -0.787F, 0F, -1.672F, -0.787F, -3.278F, 0F, -0.869F, -3.278F); // Stock
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(-5.803F, -2.721F, -0.361F, 3, 9, 4, 0F, 0F, 0F, 0F, -2.672F, -0.082F, 0F, -2.672F, -0.082F, -3.278F, 0F, 0F, -3.278F, 0F, -7.295F, 0F, -2.672F, -7.59F, 0F, -2.672F, -7.59F, -3.278F, 0F, -7.295F, -3.278F); // Stock
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(-5.803F, -1.311F, -0.361F, 1, 3, 4, 0F, -0.328F, 0F, 0F, -0.672F, -0.131F, -0.105F, -0.672F, -0.131F, -3.383F, -0.328F, 0F, -3.278F, 0F, -2.705F, 0F, -1F, -2.574F, -0.105F, -1F, -2.574F, -3.383F, 0F, -2.705F, -3.278F); // Stock
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(-6.131F, -2.967F, -0.361F, 2, 1, 4, 0F, 0F, 0F, -0.105F, -1.672F, -0.115F, -0.105F, -1.672F, -0.115F, -3.383F, 0F, 0F, -3.383F, 0F, -0.869F, 0F, -1.672F, -0.754F, 0F, -1.672F, -0.754F, -3.278F, 0F, -0.869F, -3.278F); // Stock
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(-6.131F, -2.836F, -0.361F, 2, 10, 4, 0F, 0F, 0F, 0F, -1.672F, -0.115F, 0F, -1.672F, -0.115F, -3.278F, 0F, 0F, -3.278F, 0F, -8.082F, 0F, -1.672F, -8.18F, 0F, -1.672F, -8.18F, -3.278F, 0F, -8.082F, -3.278F); // Stock
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(-6.131F, -1.016F, -0.361F, 2, 1, 4, 0F, 0F, -0.098F, 0F, -1.672F, 0F, 0F, -1.672F, 0F, -3.278F, 0F, -0.098F, -3.278F, 0F, -0.771F, -0.105F, -1.672F, -0.869F, -0.105F, -1.672F, -0.869F, -3.383F, 0F, -0.771F, -3.383F); // Stock
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(-6.59F, -3.18F, -0.361F, 1, 3, 4, 0F, 0F, -0.131F, 0F, -1F, 0F, -0.105F, -1F, 0F, -3.383F, 0F, -0.131F, -3.278F, -0.459F, -2.656F, 0F, -0.541F, -2.787F, -0.105F, -0.541F, -2.787F, -3.383F, -0.459F, -2.656F, -3.278F); // Stock
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(-6.59F, -3.049F, -0.361F, 3, 12, 4, 0F, 0F, 0F, 0F, -2.541F, -0.213F, 0F, -2.541F, -0.213F, -3.278F, 0F, 0F, -3.278F, 0F, -9.64F, 0F, -2.541F, -9.869F, 0F, -2.541F, -9.869F, -3.278F, 0F, -9.64F, -3.278F); // Stock
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(-6.59F, -0.918F, -0.361F, 1, 3, 4, 0F, -0.459F, 0F, 0F, -0.541F, -0.131F, -0.105F, -0.541F, -0.131F, -3.383F, -0.459F, 0F, -3.278F, 0F, -2.771F, 0F, -1F, -2.639F, -0.105F, -1F, -2.639F, -3.383F, 0F, -2.771F, -3.278F); // Stock
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(-7.049F, -3.41F, -0.361F, 1, 3, 4, 0F, 0F, -0.131F, 0F, -1F, 0F, -0.105F, -1F, 0F, -3.383F, 0F, -0.131F, -3.278F, -0.459F, -2.639F, 0F, -0.541F, -2.77F, -0.105F, -0.541F, -2.77F, -3.383F, -0.459F, -2.639F, -3.278F); // Stock
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(-7.049F, -3.279F, -0.361F, 3, 15, 4, 0F, 0F, 0F, 0F, -2.541F, -0.23F, 0F, -2.541F, -0.23F, -3.278F, 0F, 0F, -3.278F, 0F, -12.147F, 0F, -2.541F, -12.41F, 0F, -2.541F, -12.41F, -3.278F, 0F, -12.147F, -3.278F); // Stock
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(-7.049F, -0.689F, -0.361F, 1, 3, 4, 0F, -0.459F, 0F, 0F, -0.541F, -0.132F, -0.105F, -0.541F, -0.132F, -3.383F, -0.459F, 0F, -3.278F, 0F, -2.737F, 0F, -1F, -2.606F, -0.105F, -1F, -2.606F, -3.383F, 0F, -2.737F, -3.278F); // Stock
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(-7.377F, -3.541F, -0.361F, 1, 2, 4, 0F, 0F, -0.131F, 0F, -1F, 0F, -0.105F, -1F, 0F, -3.383F, 0F, -0.131F, -3.278F, -0.328F, -1.738F, 0F, -0.672F, -1.869F, -0.105F, -0.672F, -1.869F, -3.383F, -0.328F, -1.738F, -3.278F); // Stock
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(-7.377F, -3.41F, -0.361F, 2, 16, 4, 0F, 0F, 0F, 0F, -1.672F, -0.131F, 0F, -1.672F, -0.131F, -3.278F, 0F, 0F, -3.278F, 0F, -12.852F, 0F, -1.672F, -13.016F, 0F, -1.672F, -13.016F, -3.278F, 0F, -12.852F, -3.278F); // Stock
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(-7.377F, -0.426F, -0.361F, 1, 2, 4, 0F, -0.328F, 0F, 0F, -0.672F, -0.131F, -0.105F, -0.672F, -0.131F, -3.383F, -0.328F, 0F, -3.278F, 0F, -1.836F, 0F, -1F, -1.705F, -0.105F, -1F, -1.705F, -3.383F, 0F, -1.836F, -3.278F); // Stock
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(-7.59F, -3.574F, -0.361F, 2, 1, 4, 0F, 0F, 0F, -0.105F, -1.787F, -0.033F, -0.105F, -1.787F, -0.033F, -3.383F, 0F, 0F, -3.383F, 0F, -0.869F, 0F, -1.787F, -0.836F, 0F, -1.787F, -0.836F, -3.278F, 0F, -0.869F, -3.278F); // Stock
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(-7.59F, -3.443F, -0.361F, 2, 16, 4, 0F, 0F, 0F, 0F, -1.787F, -0.033F, 0F, -1.787F, -0.033F, -3.278F, 0F, 0F, -3.278F, 0F, -12.852F, 0F, -1.787F, -12.819F, 0F, -1.787F, -12.819F, -3.278F, 0F, -12.852F, -3.278F); // Stock
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(-7.59F, -0.295F, -0.361F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.787F, -0.033F, 0F, -1.787F, -0.033F, -3.278F, 0F, 0F, -3.278F, 0F, -0.869F, -0.105F, -1.787F, -0.836F, -0.105F, -1.787F, -0.836F, -3.383F, 0F, -0.869F, -3.383F); // Stock
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(-5.836F, -1.246F, -0.262F, 3, 3, 3, 0F, -0.033F, -0.295F, 0F, -2.639F, 0F, 0F, -2.639F, 0F, -2.476F, -0.033F, -0.295F, -2.476F, 0F, -2.59F, 0F, -2.508F, -2.443F, 0F, -2.508F, -2.443F, -2.476F, 0F, -2.59F, -2.476F); // Stock hook
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(-7.705F, -3.574F, -0.361F, 1, 1, 4, 0F, 0F, 0F, -0.066F, -0.869F, 0F, -0.066F, -0.869F, 0F, -3.344F, 0F, 0F, -3.344F, 0F, -0.918F, 0F, -0.869F, -0.918F, 0F, -0.869F, -0.918F, -3.278F, 0F, -0.918F, -3.278F); // Stock toe
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(-7.705F, -3.492F, -0.381F, 3, 6, 4, 0F, 0F, 0F, 0F, -2.869F, 0F, 0F, -2.869F, 0F, -3.238F, 0F, 0F, -3.238F, 0F, -5.295F, 0F, -2.869F, -4.901F, 0F, -2.869F, -4.901F, -3.238F, 0F, -5.295F, -3.238F); // Stock toe
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(-7.902F, -3.574F, -0.361F, 1, 1, 4, 0F, 0F, -0.033F, -0.066F, -0.803F, 0F, -0.066F, -0.803F, 0F, -3.344F, 0F, -0.033F, -3.344F, 0F, -0.885F, 0F, -0.803F, -0.918F, 0F, -0.803F, -0.918F, -3.278F, 0F, -0.885F, -3.278F); // Stock toe
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(-7.902F, -3.492F, -0.361F, 2, 4, 4, 0F, 0F, -0.033F, 0F, -1.803F, 0F, 0F, -1.803F, 0F, -3.278F, 0F, -0.033F, -3.278F, 0F, -3.524F, 0F, -1.803F, -3.295F, 0F, -1.803F, -3.295F, -3.278F, 0F, -3.524F, -3.278F); // Stock toe
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(-8.098F, -3.541F, -0.361F, 1, 2, 4, 0F, -0.196F, 0F, -0.066F, -0.804F, -0.082F, 0F, -0.804F, -0.082F, -3.278F, -0.196F, 0F, -3.344F, 0F, -1.836F, -0.066F, -1F, -1.754F, 0F, -1F, -1.754F, -3.278F, 0F, -1.836F, -3.344F); // Stock toe
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(-8.098F, -3.459F, -0.361F, 2, 3, 4, 0F, 0F, -0.164F, 0F, -1.804F, 0F, 0F, -1.804F, 0F, -3.278F, 0F, -0.164F, -3.278F, 0F, -2.754F, 0F, -1.804F, -2.557F, 0F, -1.804F, -2.557F, -3.278F, 0F, -2.754F, -3.278F); // Stock toe
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(17.988F, -1.377F, -0.361F, 4, 2, 4, 0F, -0.19F, 0F, 0F, -3.576F, 0F, 0F, -3.576F, 0F, -3.278F, -0.19F, 0F, -3.278F, 0F, -1.862F, 0F, -3.386F, -1.862F, 0F, -3.386F, -1.862F, -3.278F, 0F, -1.862F, -3.278F); // Bipod pivot
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(17.916F, -1.239F, -0.361F, 4, 2, 4, 0F, -0.072F, 0F, 0F, -3.314F, 0F, 0F, -3.314F, 0F, -3.278F, -0.072F, 0F, -3.278F, 0F, -1.777F, 0F, -3.242F, -1.777F, 0F, -3.242F, -1.777F, -3.278F, 0F, -1.777F, -3.278F); // Bipod pivot
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(17.916F, -1.016F, -0.361F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.242F, 0F, 0F, -3.242F, 0F, -3.278F, 0F, 0F, -3.278F, -0.072F, -1.777F, 0F, -3.314F, -1.777F, 0F, -3.314F, -1.777F, -3.278F, -0.072F, -1.777F, -3.278F); // Bipod pivot
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(17.988F, -0.793F, -0.361F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.386F, 0F, 0F, -3.386F, 0F, -3.278F, 0F, 0F, -3.278F, -0.19F, -1.863F, 0F, -3.576F, -1.863F, 0F, -3.576F, -1.863F, -3.278F, -0.19F, -1.863F, -3.278F); // Bipod pivot
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(17.705F, -1.443F, -0.295F, 2, 1, 3, 0F, 0F, 0F, -0.052F, -1.639F, 0F, -0.052F, -1.639F, 0F, -2.462F, 0F, 0F, -2.462F, 0F, -0.934F, 0F, -1.639F, -0.934F, 0F, -1.639F, -0.934F, -2.41F, 0F, -0.934F, -2.41F); // Bipod pivot
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(17.705F, -1.377F, -0.295F, 2, 4, 3, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -2.41F, 0F, 0F, -2.41F, 0F, -3.344F, 0F, -1.639F, -3.344F, 0F, -1.639F, -3.344F, -2.41F, 0F, -3.344F, -2.41F); // Bipod pivot
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(17.705F, -0.721F, -0.295F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.639F, 0F, 0F, -1.639F, 0F, -2.41F, 0F, 0F, -2.41F, 0F, -0.935F, -0.052F, -1.639F, -0.935F, -0.052F, -1.639F, -0.935F, -2.462F, 0F, -0.935F, -2.462F); // Bipod pivot
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(17.475F, -1.393F, 0.039F, 1, 2, 2, 0F, 0F, -0.049F, 0F, -1F, 0F, -0.04F, -1F, 0F, -1.783F, 0F, -0.049F, -1.744F, -0.263F, -1.902F, 0F, -0.737F, -1.951F, -0.04F, -0.737F, -1.951F, -1.783F, -0.263F, -1.902F, -1.744F); // Bipod leg
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(17.475F, -1.344F, 0.039F, 2, 4, 2, 0F, 0F, 0F, 0F, -1.737F, -0.049F, 0F, -1.737F, -0.049F, -1.724F, 0F, 0F, -1.724F, 0F, -3.361F, 0F, -1.737F, -3.394F, 0F, -1.737F, -3.394F, -1.724F, 0F, -3.361F, -1.724F); // Bipod leg
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(17.475F, -0.738F, 0.039F, 2, 1, 2, 0F, 0F, -0.033F, 0F, -1.737F, 0F, 0F, -1.737F, 0F, -1.744F, 0F, -0.033F, -1.744F, 0F, -0.918F, -0.04F, -1.737F, -0.951F, -0.04F, -1.737F, -0.951F, -1.783F, 0F, -0.918F, -1.783F); // Bipod leg
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(16.492F, -1.393F, 0.039F, 1, 5, 2, 0F, -0.983F, 0F, -0.04F, -0.017F, -0.049F, 0F, -0.017F, -0.049F, -1.744F, -0.983F, 0F, -1.783F, 0F, -4.918F, -0.04F, -1F, -4.869F, 0F, -1F, -4.869F, -1.744F, 0F, -4.918F, -1.783F); // Bipod leg
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(16.492F, -1.344F, 0.039F, 5, 4, 2, 0F, 0F, -0.082F, 0F, -4.017F, 0F, 0F, -4.017F, 0F, -1.744F, 0F, -0.082F, -1.744F, 0F, -3.492F, 0F, -4.017F, -3.361F, 0F, -4.017F, -3.361F, -1.744F, 0F, -3.492F, -1.744F); // Bipod leg
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		gunModel[232].addShapeBox(16.492F, -0.836F, 0.039F, 1, 5, 2, 0F, 0F, -0.049F, -0.04F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.049F, -1.783F, -0.983F, -4.82F, -0.04F, -0.017F, -4.869F, 0F, -0.017F, -4.869F, -1.744F, -0.983F, -4.82F, -1.783F); // Bipod leg
		gunModel[232].setRotationPoint(0F, 0F, 0F);

		gunModel[233].addShapeBox(13.213F, -1.393F, 0.039F, 1, 17, 2, 0F, 0F, -0.049F, 0F, -1F, 0F, -0.04F, -1F, 0F, -1.783F, 0F, -0.049F, -1.744F, -3.279F, -16.869F, 0F, 2.279F, -16.918F, -0.04F, 2.279F, -16.918F, -1.783F, -3.279F, -16.869F, -1.744F); // Bipod leg
		gunModel[233].setRotationPoint(0F, 0F, 0F);

		gunModel[234].addShapeBox(13.213F, -1.344F, 0.039F, 17, 3, 2, 0F, 0F, 0F, 0F, -13.721F, -0.082F, 0F, -13.721F, -0.082F, -1.744F, 0F, 0F, -1.744F, 0F, -2.574F, 0F, -13.721F, -2.492F, 0F, -13.721F, -2.492F, -1.744F, 0F, -2.574F, -1.744F); // Bipod leg
		gunModel[234].setRotationPoint(0F, 0F, 0F);

		gunModel[235].addShapeBox(13.213F, -0.918F, 0.039F, 1, 17, 2, 0F, 0F, -0.049F, -0.04F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.049F, -1.783F, -3.279F, -16.869F, -0.04F, 2.279F, -16.918F, 0F, 2.279F, -16.918F, -1.744F, -3.279F, -16.869F, -1.783F); // Bipod leg
		gunModel[235].setRotationPoint(0F, 0F, 0F);

		gunModel[236].addShapeBox(11.508F, -1.475F, 0.039F, 1, 9, 2, 0F, 0F, -0.049F, 0F, -1F, 0F, -0.04F, -1F, 0F, -1.783F, 0F, -0.049F, -1.744F, -1.705F, -8.869F, 0F, 0.705F, -8.918F, -0.04F, 0.705F, -8.918F, -1.783F, -1.705F, -8.869F, -1.744F); // Bipod leg
		gunModel[236].setRotationPoint(0F, 0F, 0F);

		gunModel[237].addShapeBox(11.508F, -1.426F, 0.039F, 9, 3, 2, 0F, 0F, 0F, 0F, -7.295F, -0.082F, 0F, -7.295F, -0.082F, -1.744F, 0F, 0F, -1.744F, 0F, -2.508F, 0F, -7.295F, -2.492F, 0F, -7.295F, -2.492F, -1.744F, 0F, -2.508F, -1.744F); // Bipod leg
		gunModel[237].setRotationPoint(0F, 0F, 0F);

		gunModel[238].addShapeBox(11.508F, -0.934F, 0.039F, 9, 1, 2, 0F, 0F, 0F, 0F, -7.295F, -0.016F, 0F, -7.295F, -0.016F, -1.744F, 0F, 0F, -1.744F, 0F, -0.951F, -0.04F, -7.295F, -0.935F, -0.04F, -7.295F, -0.935F, -1.783F, 0F, -0.951F, -1.783F); // Bipod leg
		gunModel[238].setRotationPoint(0F, 0F, 0F);

		gunModel[239].addShapeBox(10.852F, -1.508F, 0.039F, 4, 1, 2, 0F, 0F, 0F, -0.04F, -3.344F, -0.033F, -0.04F, -3.344F, -0.033F, -1.783F, 0F, 0F, -1.783F, 0F, -0.951F, 0F, -3.344F, -0.918F, 0F, -3.344F, -0.918F, -1.744F, 0F, -0.951F, -1.744F); // Bipod leg
		gunModel[239].setRotationPoint(0F, 0F, 0F);

		gunModel[240].addShapeBox(10.852F, -1.459F, 0.039F, 4, 3, 2, 0F, 0F, 0F, 0F, -3.344F, -0.033F, 0F, -3.344F, -0.033F, -1.744F, 0F, 0F, -1.744F, 0F, -2.508F, 0F, -3.344F, -2.475F, 0F, -3.344F, -2.475F, -1.744F, 0F, -2.508F, -1.744F); // Bipod leg
		gunModel[240].setRotationPoint(0F, 0F, 0F);

		gunModel[241].addShapeBox(10.852F, -0.967F, 0.039F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.344F, -0.033F, 0F, -3.344F, -0.033F, -1.744F, 0F, 0F, -1.744F, 0F, -0.951F, -0.04F, -3.344F, -0.918F, -0.04F, -3.344F, -0.918F, -1.783F, 0F, -0.951F, -1.783F); // Bipod leg
		gunModel[241].setRotationPoint(0F, 0F, 0F);

		gunModel[242].addShapeBox(10.557F, -1.705F, 0.039F, 1, 2, 2, 0F, 0F, -0.066F, 0F, -1F, 0F, -0.053F, -1F, 0F, -1.796F, 0F, -0.066F, -1.744F, -0.328F, -1.738F, 0F, -0.672F, -1.803F, -0.053F, -0.672F, -1.803F, -1.796F, -0.328F, -1.738F, -1.744F); // Bipod foot
		gunModel[242].setRotationPoint(0F, 0F, 0F);

		gunModel[243].addShapeBox(10.557F, -1.639F, 0.019F, 2, 4, 2, 0F, 0F, 0F, 0F, -1.672F, -0.196F, 0F, -1.672F, -0.196F, -1.704F, 0F, 0F, -1.704F, 0F, -3.213F, 0F, -1.672F, -3.345F, 0F, -1.672F, -3.345F, -1.704F, 0F, -3.213F, -1.704F); // Bipod foot
		gunModel[243].setRotationPoint(0F, 0F, 0F);

		gunModel[244].addShapeBox(10.557F, -0.984F, 0.039F, 1, 2, 2, 0F, -0.328F, 0F, 0F, -0.672F, -0.066F, -0.053F, -0.672F, -0.066F, -1.796F, -0.328F, 0F, -1.744F, 0F, -1.868F, 0F, -1F, -1.803F, -0.053F, -1F, -1.803F, -1.796F, 0F, -1.868F, -1.744F); // Bipod foot
		gunModel[244].setRotationPoint(0F, 0F, 0F);

		gunModel[245].addShapeBox(10.262F, -1.803F, 0.039F, 1, 2, 2, 0F, 0F, -0.065F, 0F, -1F, 0F, -0.053F, -1F, 0F, -1.796F, 0F, -0.065F, -1.744F, -0.295F, -1.836F, 0F, -0.705F, -1.902F, -0.053F, -0.705F, -1.902F, -1.796F, -0.295F, -1.836F, -1.744F); // Bipod foot
		gunModel[245].setRotationPoint(0F, 0F, 0F);

		gunModel[246].addShapeBox(10.262F, -1.738F, 0.039F, 2, 5, 2, 0F, 0F, 0F, 0F, -1.705F, -0.099F, 0F, -1.705F, -0.099F, -1.744F, 0F, 0F, -1.744F, 0F, -4.032F, 0F, -1.705F, -4.114F, 0F, -1.705F, -4.114F, -1.744F, 0F, -4.032F, -1.744F); // Bipod foot
		gunModel[246].setRotationPoint(0F, 0F, 0F);

		gunModel[247].addShapeBox(10.262F, -0.852F, 0.039F, 1, 2, 2, 0F, -0.295F, 0F, 0F, -0.705F, -0.065F, -0.053F, -0.705F, -0.065F, -1.796F, -0.295F, 0F, -1.744F, 0F, -1.918F, 0F, -1F, -1.853F, -0.053F, -1F, -1.853F, -1.796F, 0F, -1.918F, -1.744F); // Bipod foot
		gunModel[247].setRotationPoint(0F, 0F, 0F);

		gunModel[248].addShapeBox(9.869F, -1.803F, 0.039F, 2, 1, 2, 0F, 0F, 0F, -0.053F, -1.607F, 0F, -0.053F, -1.607F, 0F, -1.796F, 0F, 0F, -1.796F, 0F, -0.935F, 0F, -1.607F, -0.935F, 0F, -1.607F, -0.935F, -1.744F, 0F, -0.935F, -1.744F); // Bipod foot
		gunModel[248].setRotationPoint(0F, 0F, 0F);

		gunModel[249].addShapeBox(9.869F, -1.738F, 0.039F, 2, 5, 2, 0F, 0F, 0F, 0F, -1.607F, 0F, 0F, -1.607F, 0F, -1.744F, 0F, 0F, -1.744F, 0F, -4.032F, 0F, -1.607F, -4.032F, 0F, -1.607F, -4.032F, -1.744F, 0F, -4.032F, -1.744F); // Bipod foot
		gunModel[249].setRotationPoint(0F, 0F, 0F);

		gunModel[250].addShapeBox(9.869F, -0.77F, 0.039F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.607F, 0F, 0F, -1.607F, 0F, -1.744F, 0F, 0F, -1.744F, 0F, -0.935F, -0.053F, -1.607F, -0.935F, -0.053F, -1.607F, -0.935F, -1.796F, 0F, -0.935F, -1.796F); // Bipod foot
		gunModel[250].setRotationPoint(0F, 0F, 0F);

		gunModel[251].addShapeBox(9.607F, -1.803F, 0.039F, 1, 2, 2, 0F, -0.262F, 0F, -0.053F, -0.738F, -0.065F, 0F, -0.738F, -0.065F, -1.744F, -0.262F, 0F, -1.796F, 0F, -1.869F, -0.053F, -1F, -1.804F, 0F, -1F, -1.804F, -1.744F, 0F, -1.869F, -1.796F); // Bipod foot
		gunModel[251].setRotationPoint(0F, 0F, 0F);

		gunModel[252].addShapeBox(9.607F, -1.738F, 0.039F, 2, 5, 2, 0F, 0F, -0.131F, 0F, -1.738F, 0F, 0F, -1.738F, 0F, -1.744F, 0F, -0.131F, -1.744F, 0F, -4.114F, 0F, -1.738F, -4.032F, 0F, -1.738F, -4.032F, -1.744F, 0F, -4.114F, -1.744F); // Bipod foot
		gunModel[252].setRotationPoint(0F, 0F, 0F);

		gunModel[253].addShapeBox(9.607F, -0.852F, 0.039F, 1, 2, 2, 0F, 0F, -0.065F, -0.053F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.065F, -1.796F, -0.262F, -1.853F, -0.053F, -0.738F, -1.918F, 0F, -0.738F, -1.918F, -1.744F, -0.262F, -1.853F, -1.796F); // Bipod foot
		gunModel[253].setRotationPoint(0F, 0F, 0F);

		gunModel[254].addShapeBox(9.475F, -1.672F, 0.039F, 1, 2, 2, 0F, -0.132F, 0F, -0.053F, -0.868F, -0.065F, 0F, -0.868F, -0.065F, -1.744F, -0.132F, 0F, -1.796F, 0F, -1.771F, -0.053F, -1F, -1.705F, 0F, -1F, -1.705F, -1.744F, 0F, -1.771F, -1.796F); // Bipod foot
		gunModel[254].setRotationPoint(0F, 0F, 0F);

		gunModel[255].addShapeBox(9.475F, -1.607F, 0.039F, 2, 4, 2, 0F, 0F, -0.23F, 0F, -1.868F, 0F, 0F, -1.868F, 0F, -1.744F, 0F, -0.23F, -1.744F, 0F, -3.508F, 0F, -1.868F, -3.245F, 0F, -1.868F, -3.245F, -1.744F, 0F, -3.508F, -1.744F); // Bipod foot
		gunModel[255].setRotationPoint(0F, 0F, 0F);

		gunModel[256].addShapeBox(9.475F, -1.115F, 0.039F, 1, 2, 2, 0F, 0F, -0.066F, -0.053F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.066F, -1.796F, -0.132F, -1.672F, -0.053F, -0.868F, -1.737F, 0F, -0.868F, -1.737F, -1.744F, -0.132F, -1.672F, -1.796F); // Bipod foot
		gunModel[256].setRotationPoint(0F, 0F, 0F);

		gunModel[257].addShapeBox(17.475F, -1.393F, -0.295F, 1, 2, 2, 0F, 0F, -0.049F, 0F, -1F, 0F, -0.039F, -1F, 0F, -1.784F, 0F, -0.049F, -1.744F, -0.263F, -1.902F, 0F, -0.737F, -1.951F, -0.039F, -0.737F, -1.951F, -1.784F, -0.263F, -1.902F, -1.744F); // Bipod leg
		gunModel[257].setRotationPoint(0F, 0F, 0F);

		gunModel[258].addShapeBox(17.475F, -1.344F, -0.315F, 2, 4, 2, 0F, 0F, 0F, 0F, -1.737F, -0.049F, 0F, -1.737F, -0.049F, -1.724F, 0F, 0F, -1.724F, 0F, -3.361F, 0F, -1.737F, -3.394F, 0F, -1.737F, -3.394F, -1.724F, 0F, -3.361F, -1.724F); // Bipod leg
		gunModel[258].setRotationPoint(0F, 0F, 0F);

		gunModel[259].addShapeBox(17.475F, -0.738F, -0.295F, 2, 1, 2, 0F, 0F, -0.033F, 0F, -1.737F, 0F, 0F, -1.737F, 0F, -1.744F, 0F, -0.033F, -1.744F, 0F, -0.918F, -0.039F, -1.737F, -0.951F, -0.039F, -1.737F, -0.951F, -1.784F, 0F, -0.918F, -1.784F); // Bipod leg
		gunModel[259].setRotationPoint(0F, 0F, 0F);

		gunModel[260].addShapeBox(16.492F, -1.393F, -0.295F, 1, 5, 2, 0F, -0.983F, 0F, -0.039F, -0.017F, -0.049F, 0F, -0.017F, -0.049F, -1.744F, -0.983F, 0F, -1.784F, 0F, -4.918F, -0.039F, -1F, -4.869F, 0F, -1F, -4.869F, -1.744F, 0F, -4.918F, -1.784F); // Bipod leg
		gunModel[260].setRotationPoint(0F, 0F, 0F);

		gunModel[261].addShapeBox(16.492F, -1.344F, -0.295F, 5, 4, 2, 0F, 0F, -0.082F, 0F, -4.017F, 0F, 0F, -4.017F, 0F, -1.744F, 0F, -0.082F, -1.744F, 0F, -3.492F, 0F, -4.017F, -3.361F, 0F, -4.017F, -3.361F, -1.744F, 0F, -3.492F, -1.744F); // Bipod leg
		gunModel[261].setRotationPoint(0F, 0F, 0F);

		gunModel[262].addShapeBox(16.492F, -0.836F, -0.295F, 1, 5, 2, 0F, 0F, -0.049F, -0.039F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.049F, -1.784F, -0.983F, -4.82F, -0.039F, -0.017F, -4.869F, 0F, -0.017F, -4.869F, -1.744F, -0.983F, -4.82F, -1.784F); // Bipod leg
		gunModel[262].setRotationPoint(0F, 0F, 0F);

		gunModel[263].addShapeBox(13.213F, -1.393F, -0.295F, 1, 17, 2, 0F, 0F, -0.049F, 0F, -1F, 0F, -0.039F, -1F, 0F, -1.784F, 0F, -0.049F, -1.744F, -3.279F, -16.869F, 0F, 2.279F, -16.918F, -0.039F, 2.279F, -16.918F, -1.784F, -3.279F, -16.869F, -1.744F); // Bipod leg
		gunModel[263].setRotationPoint(0F, 0F, 0F);

		gunModel[264].addShapeBox(13.213F, -1.344F, -0.295F, 17, 3, 2, 0F, 0F, 0F, 0F, -13.721F, -0.082F, 0F, -13.721F, -0.082F, -1.744F, 0F, 0F, -1.744F, 0F, -2.574F, 0F, -13.721F, -2.492F, 0F, -13.721F, -2.492F, -1.744F, 0F, -2.574F, -1.744F); // Bipod leg
		gunModel[264].setRotationPoint(0F, 0F, 0F);

		gunModel[265].addShapeBox(13.213F, -0.918F, -0.295F, 1, 17, 2, 0F, 0F, -0.049F, -0.039F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.049F, -1.784F, -3.279F, -16.869F, -0.039F, 2.279F, -16.918F, 0F, 2.279F, -16.918F, -1.744F, -3.279F, -16.869F, -1.784F); // Bipod leg
		gunModel[265].setRotationPoint(0F, 0F, 0F);

		gunModel[266].addShapeBox(11.508F, -1.475F, -0.295F, 1, 9, 2, 0F, 0F, -0.049F, 0F, -1F, 0F, -0.039F, -1F, 0F, -1.784F, 0F, -0.049F, -1.744F, -1.705F, -8.869F, 0F, 0.705F, -8.918F, -0.039F, 0.705F, -8.918F, -1.784F, -1.705F, -8.869F, -1.744F); // Bipod leg
		gunModel[266].setRotationPoint(0F, 0F, 0F);

		gunModel[267].addShapeBox(11.508F, -1.426F, -0.295F, 9, 3, 2, 0F, 0F, 0F, 0F, -7.295F, -0.082F, 0F, -7.295F, -0.082F, -1.744F, 0F, 0F, -1.744F, 0F, -2.508F, 0F, -7.295F, -2.492F, 0F, -7.295F, -2.492F, -1.744F, 0F, -2.508F, -1.744F); // Bipod leg
		gunModel[267].setRotationPoint(0F, 0F, 0F);

		gunModel[268].addShapeBox(11.508F, -0.934F, -0.295F, 9, 1, 2, 0F, 0F, 0F, 0F, -7.295F, -0.016F, 0F, -7.295F, -0.016F, -1.744F, 0F, 0F, -1.744F, 0F, -0.951F, -0.039F, -7.295F, -0.935F, -0.039F, -7.295F, -0.935F, -1.784F, 0F, -0.951F, -1.784F); // Bipod leg
		gunModel[268].setRotationPoint(0F, 0F, 0F);

		gunModel[269].addShapeBox(10.852F, -1.508F, -0.295F, 4, 1, 2, 0F, 0F, 0F, -0.039F, -3.344F, -0.033F, -0.039F, -3.344F, -0.033F, -1.784F, 0F, 0F, -1.784F, 0F, -0.951F, 0F, -3.344F, -0.918F, 0F, -3.344F, -0.918F, -1.744F, 0F, -0.951F, -1.744F); // Bipod leg
		gunModel[269].setRotationPoint(0F, 0F, 0F);

		gunModel[270].addShapeBox(10.852F, -1.459F, -0.295F, 4, 3, 2, 0F, 0F, 0F, 0F, -3.344F, -0.033F, 0F, -3.344F, -0.033F, -1.744F, 0F, 0F, -1.744F, 0F, -2.508F, 0F, -3.344F, -2.475F, 0F, -3.344F, -2.475F, -1.744F, 0F, -2.508F, -1.744F); // Bipod leg
		gunModel[270].setRotationPoint(0F, 0F, 0F);

		gunModel[271].addShapeBox(10.852F, -0.967F, -0.295F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.344F, -0.033F, 0F, -3.344F, -0.033F, -1.744F, 0F, 0F, -1.744F, 0F, -0.951F, -0.039F, -3.344F, -0.918F, -0.039F, -3.344F, -0.918F, -1.784F, 0F, -0.951F, -1.784F); // Bipod leg
		gunModel[271].setRotationPoint(0F, 0F, 0F);

		gunModel[272].addShapeBox(10.557F, -1.705F, -0.295F, 1, 2, 2, 0F, 0F, -0.066F, 0F, -1F, 0F, -0.052F, -1F, 0F, -1.797F, 0F, -0.066F, -1.744F, -0.328F, -1.738F, 0F, -0.672F, -1.803F, -0.052F, -0.672F, -1.803F, -1.797F, -0.328F, -1.738F, -1.744F); // Bipod foot
		gunModel[272].setRotationPoint(0F, 0F, 0F);

		gunModel[273].addShapeBox(10.557F, -1.639F, -0.315F, 2, 4, 2, 0F, 0F, 0F, 0F, -1.672F, -0.196F, 0F, -1.672F, -0.196F, -1.704F, 0F, 0F, -1.704F, 0F, -3.213F, 0F, -1.672F, -3.345F, 0F, -1.672F, -3.345F, -1.704F, 0F, -3.213F, -1.704F); // Bipod foot
		gunModel[273].setRotationPoint(0F, 0F, 0F);

		gunModel[274].addShapeBox(10.557F, -0.984F, -0.295F, 1, 2, 2, 0F, -0.328F, 0F, 0F, -0.672F, -0.066F, -0.052F, -0.672F, -0.066F, -1.797F, -0.328F, 0F, -1.744F, 0F, -1.868F, 0F, -1F, -1.803F, -0.052F, -1F, -1.803F, -1.797F, 0F, -1.868F, -1.744F); // Bipod foot
		gunModel[274].setRotationPoint(0F, 0F, 0F);

		gunModel[275].addShapeBox(10.262F, -1.803F, -0.295F, 1, 2, 2, 0F, 0F, -0.065F, 0F, -1F, 0F, -0.052F, -1F, 0F, -1.797F, 0F, -0.065F, -1.744F, -0.295F, -1.836F, 0F, -0.705F, -1.902F, -0.052F, -0.705F, -1.902F, -1.797F, -0.295F, -1.836F, -1.744F); // Bipod foot
		gunModel[275].setRotationPoint(0F, 0F, 0F);

		gunModel[276].addShapeBox(10.262F, -1.738F, -0.295F, 2, 5, 2, 0F, 0F, 0F, 0F, -1.705F, -0.099F, 0F, -1.705F, -0.099F, -1.744F, 0F, 0F, -1.744F, 0F, -4.032F, 0F, -1.705F, -4.114F, 0F, -1.705F, -4.114F, -1.744F, 0F, -4.032F, -1.744F); // Bipod foot
		gunModel[276].setRotationPoint(0F, 0F, 0F);

		gunModel[277].addShapeBox(10.262F, -0.852F, -0.295F, 1, 2, 2, 0F, -0.295F, 0F, 0F, -0.705F, -0.065F, -0.052F, -0.705F, -0.065F, -1.797F, -0.295F, 0F, -1.744F, 0F, -1.918F, 0F, -1F, -1.853F, -0.052F, -1F, -1.853F, -1.797F, 0F, -1.918F, -1.744F); // Bipod foot
		gunModel[277].setRotationPoint(0F, 0F, 0F);

		gunModel[278].addShapeBox(9.869F, -1.803F, -0.295F, 2, 1, 2, 0F, 0F, 0F, -0.052F, -1.607F, 0F, -0.052F, -1.607F, 0F, -1.797F, 0F, 0F, -1.797F, 0F, -0.935F, 0F, -1.607F, -0.935F, 0F, -1.607F, -0.935F, -1.744F, 0F, -0.935F, -1.744F); // Bipod foot
		gunModel[278].setRotationPoint(0F, 0F, 0F);

		gunModel[279].addShapeBox(9.869F, -1.738F, -0.295F, 2, 5, 2, 0F, 0F, 0F, 0F, -1.607F, 0F, 0F, -1.607F, 0F, -1.744F, 0F, 0F, -1.744F, 0F, -4.032F, 0F, -1.607F, -4.032F, 0F, -1.607F, -4.032F, -1.744F, 0F, -4.032F, -1.744F); // Bipod foot
		gunModel[279].setRotationPoint(0F, 0F, 0F);

		gunModel[280].addShapeBox(9.869F, -0.77F, -0.295F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.607F, 0F, 0F, -1.607F, 0F, -1.744F, 0F, 0F, -1.744F, 0F, -0.935F, -0.052F, -1.607F, -0.935F, -0.052F, -1.607F, -0.935F, -1.797F, 0F, -0.935F, -1.797F); // Bipod foot
		gunModel[280].setRotationPoint(0F, 0F, 0F);

		gunModel[281].addShapeBox(9.607F, -1.803F, -0.295F, 1, 2, 2, 0F, -0.262F, 0F, -0.052F, -0.738F, -0.065F, 0F, -0.738F, -0.065F, -1.744F, -0.262F, 0F, -1.797F, 0F, -1.869F, -0.052F, -1F, -1.804F, 0F, -1F, -1.804F, -1.744F, 0F, -1.869F, -1.797F); // Bipod foot
		gunModel[281].setRotationPoint(0F, 0F, 0F);

		gunModel[282].addShapeBox(9.607F, -1.738F, -0.295F, 2, 5, 2, 0F, 0F, -0.131F, 0F, -1.738F, 0F, 0F, -1.738F, 0F, -1.744F, 0F, -0.131F, -1.744F, 0F, -4.114F, 0F, -1.738F, -4.032F, 0F, -1.738F, -4.032F, -1.744F, 0F, -4.114F, -1.744F); // Bipod foot
		gunModel[282].setRotationPoint(0F, 0F, 0F);

		gunModel[283].addShapeBox(9.607F, -0.852F, -0.295F, 1, 2, 2, 0F, 0F, -0.065F, -0.052F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.065F, -1.797F, -0.262F, -1.853F, -0.052F, -0.738F, -1.918F, 0F, -0.738F, -1.918F, -1.744F, -0.262F, -1.853F, -1.797F); // Bipod foot
		gunModel[283].setRotationPoint(0F, 0F, 0F);

		gunModel[284].addShapeBox(9.475F, -1.672F, -0.295F, 1, 2, 2, 0F, -0.132F, 0F, -0.052F, -0.868F, -0.065F, 0F, -0.868F, -0.065F, -1.744F, -0.132F, 0F, -1.797F, 0F, -1.771F, -0.052F, -1F, -1.705F, 0F, -1F, -1.705F, -1.744F, 0F, -1.771F, -1.797F); // Bipod foot
		gunModel[284].setRotationPoint(0F, 0F, 0F);

		gunModel[285].addShapeBox(9.475F, -1.607F, -0.295F, 2, 4, 2, 0F, 0F, -0.23F, 0F, -1.868F, 0F, 0F, -1.868F, 0F, -1.744F, 0F, -0.23F, -1.744F, 0F, -3.508F, 0F, -1.868F, -3.245F, 0F, -1.868F, -3.245F, -1.744F, 0F, -3.508F, -1.744F); // Bipod foot
		gunModel[285].setRotationPoint(0F, 0F, 0F);

		gunModel[286].addShapeBox(9.475F, -1.115F, -0.295F, 1, 2, 2, 0F, 0F, -0.066F, -0.052F, -1F, 0F, 0F, -1F, 0F, -1.744F, 0F, -0.066F, -1.797F, -0.132F, -1.672F, -0.052F, -0.868F, -1.737F, 0F, -0.868F, -1.737F, -1.744F, -0.132F, -1.672F, -1.797F); // Bipod foot
		gunModel[286].setRotationPoint(0F, 0F, 0F);

		gunModel[287].addShapeBox(11.508F, -1.738F, -0.164F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -1.672F, 0F, 0F, -1.672F, 0F, -1.639F, 0F, -1.606F, -1.639F, 0F, -1.606F, -1.639F, -1.672F, 0F, -1.639F, -1.672F); // Bipod clip
		gunModel[287].setRotationPoint(0F, 0F, 0F);

		gunModel[288].addShapeBox(17.475F, -1.541F, -0.098F, 1, 6, 1, 0F, 0F, 0F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -4.984F, 0F, -0.836F, -4.984F, 0F, -0.836F, -4.984F, -0.804F, 0F, -4.984F, -0.804F); // Bipod pin
		gunModel[288].setRotationPoint(0F, 0F, 0F);

		gunModel[289].addShapeBox(2.262F, -1.738F, -0.328F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.869F, -0.263F, 0F, -1.869F, -0.263F, -3.344F, 0F, 0F, -3.344F, 0F, -2.508F, 0F, -1.869F, -2.508F, 0F, -1.869F, -2.508F, -3.344F, 0F, -2.508F, -3.344F); // Trigger housing
		gunModel[289].setRotationPoint(0F, 0F, 0F);

		gunModel[290].addShapeBox(1.213F, -1.738F, -0.328F, 6, 3, 4, 0F, 0F, 0F, 0F, -4.951F, 0F, 0F, -4.951F, 0F, -3.344F, 0F, 0F, -3.344F, 0F, -2.639F, 0F, -4.951F, -2.508F, 0F, -4.951F, -2.508F, -3.344F, 0F, -2.639F, -3.344F); // Trigger housing
		gunModel[290].setRotationPoint(0F, 0F, 0F);

		gunModel[291].addShapeBox(0.885F, -1.738F, -0.328F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.672F, 0F, 0F, -1.672F, 0F, -3.344F, 0F, 0F, -3.344F, 0F, -1.606F, 0F, -1.672F, -1.639F, 0F, -1.672F, -1.639F, -3.344F, 0F, -1.606F, -3.344F); // Trigger housing
		gunModel[291].setRotationPoint(0F, 0F, 0F);

		gunModel[292].addShapeBox(1.62F, -1.626F, -0.377F, 2, 1, 4, 0F, -0.088F, 0F, 0F, -1.787F, 0F, 0F, -1.787F, 0F, -3.246F, -0.088F, 0F, -3.246F, 0F, -0.912F, 0F, -1.699F, -0.912F, 0F, -1.699F, -0.912F, -3.246F, 0F, -0.912F, -3.246F); // Selector
		gunModel[292].setRotationPoint(0F, 0F, 0F);

		gunModel[293].addShapeBox(1.62F, -1.538F, -0.377F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.699F, 0F, 0F, -1.699F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -0.875F, 0F, -1.699F, -0.875F, 0F, -1.699F, -0.875F, -3.246F, 0F, -0.875F, -3.246F); // Selector
		gunModel[293].setRotationPoint(0F, 0F, 0F);

		gunModel[294].addShapeBox(1.62F, -1.413F, -0.377F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.699F, 0F, 0F, -1.699F, 0F, -3.246F, 0F, 0F, -3.246F, -0.088F, -0.912F, 0F, -1.787F, -0.912F, 0F, -1.787F, -0.912F, -3.246F, -0.088F, -0.912F, -3.246F); // Selector
		gunModel[294].setRotationPoint(0F, 0F, 0F);

		gunModel[295].addShapeBox(2.052F, -1.62F, -0.361F, 2, 1, 4, 0F, -0.066F, 0F, 0F, -1.842F, 0F, 0F, -1.842F, 0F, -3.278F, -0.066F, 0F, -3.278F, 0F, -0.934F, 0F, -1.777F, -0.934F, 0F, -1.777F, -0.934F, -3.278F, 0F, -0.934F, -3.278F); // Housing pin
		gunModel[295].setRotationPoint(0F, 0F, 0F);

		gunModel[296].addShapeBox(2.052F, -1.554F, -0.361F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.777F, 0F, 0F, -1.777F, 0F, -3.278F, 0F, 0F, -3.278F, 0F, -0.908F, 0F, -1.777F, -0.908F, 0F, -1.777F, -0.908F, -3.278F, 0F, -0.908F, -3.278F); // Housing pin
		gunModel[296].setRotationPoint(0F, 0F, 0F);

		gunModel[297].addShapeBox(2.052F, -1.462F, -0.361F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.777F, 0F, 0F, -1.777F, 0F, -3.278F, 0F, 0F, -3.278F, -0.066F, -0.935F, 0F, -1.842F, -0.935F, 0F, -1.842F, -0.935F, -3.278F, -0.066F, -0.935F, -3.278F); // Housing pin
		gunModel[297].setRotationPoint(0F, 0F, 0F);

		gunModel[298].addShapeBox(2.237F, -1.347F, -0.164F, 1, 3, 2, 0F, -0.009F, 0F, 0F, -0.86F, -0.005F, 0F, -0.86F, -0.005F, -1.672F, -0.009F, 0F, -1.672F, 0F, -2.552F, 0F, -0.883F, -2.524F, 0F, -0.883F, -2.524F, -1.672F, 0F, -2.552F, -1.672F); // Trigger guard
		gunModel[298].setRotationPoint(0F, 0F, 0F);

		gunModel[299].addShapeBox(2.053F, -0.899F, -0.164F, 1, 3, 2, 0F, -0.184F, 0F, 0F, -0.699F, -0.028F, 0F, -0.699F, -0.028F, -1.672F, -0.184F, 0F, -1.672F, 0F, -2.602F, 0F, -0.909F, -2.518F, 0F, -0.909F, -2.518F, -1.672F, 0F, -2.602F, -1.672F); // Trigger guard
		gunModel[299].setRotationPoint(0F, 0F, 0F);

		gunModel[300].addShapeBox(1.729F, -0.501F, -0.164F, 1, 3, 2, 0F, -0.324F, 0F, 0F, -0.585F, -0.084F, 0F, -0.585F, -0.084F, -1.672F, -0.324F, 0F, -1.672F, 0F, -2.847F, 0F, -0.983F, -2.709F, 0F, -0.983F, -2.709F, -1.672F, 0F, -2.847F, -1.672F); // Trigger guard
		gunModel[300].setRotationPoint(0F, 0F, 0F);

		gunModel[301].addShapeBox(1.25F, -0.439F, -0.164F, 3, 1, 2, 0F, -0.057F, 0F, 0F, -2.521F, -0.091F, 0F, -2.521F, -0.091F, -1.672F, -0.057F, 0F, -1.672F, 0F, -0.843F, 0F, -2.504F, -0.771F, 0F, -2.504F, -0.771F, -1.672F, 0F, -0.843F, -1.672F); // Trigger guard
		gunModel[301].setRotationPoint(0F, 0F, 0F);

		gunModel[302].addShapeBox(0.859F, -0.707F, -0.164F, 2, 3, 2, 0F, 0F, -0.234F, 0F, -1.947F, 0F, 0F, -1.947F, 0F, -1.672F, 0F, -0.234F, -1.672F, -0.391F, -2.575F, 0F, -1.552F, -2.732F, 0F, -1.552F, -2.732F, -1.672F, -0.391F, -2.575F, -1.672F); // Trigger guard
		gunModel[302].setRotationPoint(0F, 0F, 0F);

		gunModel[303].addShapeBox(0.528F, -0.707F, -0.164F, 2, 2, 2, 0F, 0F, -0.038F, 0F, -1.616F, 0F, 0F, -1.616F, 0F, -1.672F, 0F, -0.038F, -1.672F, -0.058F, -1.673F, 0F, -1.669F, -1.766F, 0F, -1.669F, -1.766F, -1.672F, -0.058F, -1.673F, -1.672F); // Trigger guard
		gunModel[303].setRotationPoint(0F, 0F, 0F);

		gunModel[304].addShapeBox(1.167F, -1.344F, -0.148F, 2, 3, 2, 0F, 0F, -0.065F, 0F, -1.645F, 0F, 0F, -1.645F, 0F, -1.704F, 0F, -0.065F, -1.704F, -0.092F, -2.614F, 0F, -1.606F, -2.599F, 0F, -1.606F, -2.599F, -1.704F, -0.092F, -2.614F, -1.704F); // Trigger
		gunModel[304].setRotationPoint(0F, 0F, 0F);

		gunModel[305].addShapeBox(1.157F, -0.958F, -0.148F, 2, 2, 2, 0F, -0.102F, 0F, 0F, -1.596F, -0.015F, 0F, -1.596F, -0.015F, -1.704F, -0.102F, 0F, -1.704F, 0F, -1.649F, 0F, -1.691F, -1.747F, 0F, -1.691F, -1.747F, -1.704F, 0F, -1.649F, -1.704F); // Trigger
		gunModel[305].setRotationPoint(0F, 0F, 0F);

		gunModel[306].addShapeBox(1.157F, -0.705F, -0.148F, 2, 3, 2, 0F, 0F, -0.098F, 0F, -1.691F, 0F, 0F, -1.691F, 0F, -1.704F, 0F, -0.098F, -1.704F, -0.401F, -2.579F, 0F, -1.502F, -2.667F, 0F, -1.502F, -2.667F, -1.704F, -0.401F, -2.579F, -1.704F); // Trigger
		gunModel[306].setRotationPoint(0F, 0F, 0F);

		gunModel[307].addShapeBox(0.951F, -1.803F, -0.311F, 1, 3, 4, 0F, -0.197F, 0F, 0F, -0.672F, 0F, -0.091F, -0.672F, 0F, -3.469F, -0.197F, 0F, -3.378F, 0F, -2.607F, 0F, -0.869F, -2.607F, -0.091F, -0.869F, -2.607F, -3.469F, 0F, -2.607F, -3.378F); // Grip
		gunModel[307].setRotationPoint(0F, 0F, 0F);

		gunModel[308].addShapeBox(-0.984F, -1.803F, -0.311F, 1, 2, 4, 0F, 0F, 0F, -0.091F, -0.868F, 0F, 0F, -0.868F, 0F, -3.378F, 0F, 0F, -3.469F, -0.033F, -1.607F, -0.091F, -0.836F, -1.607F, 0F, -0.836F, -1.607F, -3.378F, -0.033F, -1.607F, -3.469F); // Grip
		gunModel[308].setRotationPoint(0F, 0F, 0F);

		gunModel[309].addShapeBox(-0.852F, -1.803F, -0.311F, 10, 3, 4, 0F, 0F, 0F, 0F, -8F, 0F, 0F, -8F, 0F, -3.378F, 0F, 0F, -3.378F, -0.032F, -2.607F, 0F, -8.197F, -2.607F, 0F, -8.197F, -2.607F, -3.378F, -0.032F, -2.607F, -3.378F); // Grip
		gunModel[309].setRotationPoint(0F, 0F, 0F);

		gunModel[310].addShapeBox(0.82F, -1.41F, -0.311F, 1, 2, 4, 0F, -0.131F, 0F, 0F, -0.738F, 0F, -0.091F, -0.738F, 0F, -3.469F, -0.131F, 0F, -3.378F, 0F, -1.836F, 0F, -0.869F, -1.836F, -0.091F, -0.869F, -1.836F, -3.469F, 0F, -1.836F, -3.378F); // Grip
		gunModel[310].setRotationPoint(0F, 0F, 0F);

		gunModel[311].addShapeBox(-0.951F, -1.41F, -0.311F, 1, 2, 4, 0F, 0F, 0F, -0.091F, -0.869F, 0F, 0F, -0.869F, 0F, -3.378F, 0F, 0F, -3.469F, -0.328F, -1.836F, -0.091F, -0.541F, -1.836F, 0F, -0.541F, -1.836F, -3.378F, -0.328F, -1.836F, -3.469F); // Grip
		gunModel[311].setRotationPoint(0F, 0F, 0F);

		gunModel[312].addShapeBox(-0.82F, -1.41F, -0.311F, 9, 2, 4, 0F, 0F, 0F, 0F, -7.229F, 0F, 0F, -7.229F, 0F, -3.378F, 0F, 0F, -3.378F, -0.328F, -1.836F, 0F, -7.36F, -1.836F, 0F, -7.36F, -1.836F, -3.378F, -0.328F, -1.836F, -3.378F); // Grip
		gunModel[312].setRotationPoint(0F, 0F, 0F);

		gunModel[313].addShapeBox(0.656F, -1.246F, -0.311F, 1, 2, 4, 0F, -0.164F, 0F, 0F, -0.705F, 0F, -0.091F, -0.705F, 0F, -3.469F, -0.164F, 0F, -3.378F, 0F, -1.77F, 0F, -0.869F, -1.77F, -0.091F, -0.869F, -1.77F, -3.469F, 0F, -1.77F, -3.378F); // Grip
		gunModel[313].setRotationPoint(0F, 0F, 0F);

		gunModel[314].addShapeBox(-0.623F, -1.246F, -0.311F, 1, 2, 4, 0F, 0F, 0F, -0.091F, -0.869F, 0F, 0F, -0.869F, 0F, -3.378F, 0F, 0F, -3.469F, -0.262F, -1.77F, -0.091F, -0.607F, -1.77F, 0F, -0.607F, -1.77F, -3.378F, -0.262F, -1.77F, -3.469F); // Grip
		gunModel[314].setRotationPoint(0F, 0F, 0F);

		gunModel[315].addShapeBox(-0.492F, -1.246F, -0.311F, 7, 2, 4, 0F, 0F, 0F, 0F, -5.688F, 0F, 0F, -5.688F, 0F, -3.378F, 0F, 0F, -3.378F, -0.262F, -1.77F, 0F, -5.852F, -1.77F, 0F, -5.852F, -1.77F, -3.378F, -0.262F, -1.77F, -3.378F); // Grip
		gunModel[315].setRotationPoint(0F, 0F, 0F);

		gunModel[316].addShapeBox(0.492F, -1.016F, -0.311F, 1, 3, 4, 0F, -0.164F, 0F, 0F, -0.705F, 0F, -0.091F, -0.705F, 0F, -3.469F, -0.164F, 0F, -3.378F, 0F, -2.607F, 0F, -0.869F, -2.607F, -0.091F, -0.869F, -2.607F, -3.469F, 0F, -2.607F, -3.378F); // Grip
		gunModel[316].setRotationPoint(0F, 0F, 0F);

		gunModel[317].addShapeBox(-0.361F, -1.016F, -0.311F, 1, 2, 4, 0F, 0F, 0F, -0.091F, -0.869F, 0F, 0F, -0.869F, 0F, -3.378F, 0F, 0F, -3.469F, -0.066F, -1.607F, -0.091F, -0.803F, -1.607F, 0F, -0.803F, -1.607F, -3.378F, -0.066F, -1.607F, -3.469F); // Grip
		gunModel[317].setRotationPoint(0F, 0F, 0F);

		gunModel[318].addShapeBox(-0.23F, -1.016F, -0.311F, 5, 3, 4, 0F, 0F, 0F, 0F, -4.114F, 0F, 0F, -4.114F, 0F, -3.378F, 0F, 0F, -3.378F, -0.066F, -2.607F, 0F, -4.278F, -2.607F, 0F, -4.278F, -2.607F, -3.378F, -0.066F, -2.607F, -3.378F); // Grip
		gunModel[318].setRotationPoint(0F, 0F, 0F);

		gunModel[319].addShapeBox(0.328F, -0.623F, -0.311F, 1, 3, 4, 0F, -0.164F, 0F, 0F, -0.705F, 0F, -0.091F, -0.705F, 0F, -3.469F, -0.164F, 0F, -3.378F, 0F, -2.607F, 0F, -0.869F, -2.607F, -0.091F, -0.869F, -2.607F, -3.469F, 0F, -2.607F, -3.378F); // Grip
		gunModel[319].setRotationPoint(0F, 0F, 0F);

		gunModel[320].addShapeBox(-0.393F, -0.623F, -0.311F, 1, 3, 4, 0F, -0.098F, 0F, -0.091F, -0.771F, 0F, 0F, -0.771F, 0F, -3.378F, -0.098F, 0F, -3.469F, 0F, -2.607F, -0.091F, -0.869F, -2.607F, 0F, -0.869F, -2.607F, -3.378F, 0F, -2.607F, -3.469F); // Grip
		gunModel[320].setRotationPoint(0F, 0F, 0F);

		gunModel[321].addShapeBox(-0.262F, -0.623F, -0.311F, 4, 3, 4, 0F, -0.098F, 0F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -3.378F, -0.098F, 0F, -3.378F, 0F, -2.607F, 0F, -3.41F, -2.607F, 0F, -3.41F, -2.607F, -3.378F, 0F, -2.607F, -3.378F); // Grip
		gunModel[321].setRotationPoint(0F, 0F, 0F);

		gunModel[322].addShapeBox(0.131F, -0.23F, -0.311F, 1, 3, 4, 0F, -0.197F, 0F, 0F, -0.672F, 0F, -0.091F, -0.672F, 0F, -3.469F, -0.197F, 0F, -3.378F, 0F, -2.606F, 0F, -0.869F, -2.606F, -0.091F, -0.869F, -2.606F, -3.469F, 0F, -2.606F, -3.378F); // Grip
		gunModel[322].setRotationPoint(0F, 0F, 0F);

		gunModel[323].addShapeBox(-0.623F, -0.23F, -0.311F, 1, 3, 4, 0F, -0.23F, 0F, -0.091F, -0.639F, 0F, 0F, -0.639F, 0F, -3.378F, -0.23F, 0F, -3.469F, 0F, -2.606F, -0.091F, -0.869F, -2.606F, 0F, -0.869F, -2.606F, -3.378F, 0F, -2.606F, -3.469F); // Grip
		gunModel[323].setRotationPoint(0F, 0F, 0F);

		gunModel[324].addShapeBox(-0.492F, -0.23F, -0.311F, 4, 3, 4, 0F, -0.23F, 0F, 0F, -3.18F, 0F, 0F, -3.18F, 0F, -3.378F, -0.23F, 0F, -3.378F, 0F, -2.606F, 0F, -3.377F, -2.606F, 0F, -3.377F, -2.606F, -3.378F, 0F, -2.606F, -3.378F); // Grip
		gunModel[324].setRotationPoint(0F, 0F, 0F);

		gunModel[325].addShapeBox(-0.016F, 0.164F, -0.311F, 1, 2, 4, 0F, -0.147F, 0F, 0F, -0.722F, 0F, -0.091F, -0.722F, 0F, -3.469F, -0.147F, 0F, -3.378F, 0F, -1.672F, 0F, -0.869F, -1.672F, -0.091F, -0.869F, -1.672F, -3.469F, 0F, -1.672F, -3.378F); // Grip
		gunModel[325].setRotationPoint(0F, 0F, 0F);

		gunModel[326].addShapeBox(-0.852F, 0.164F, -0.311F, 1, 3, 4, 0F, -0.229F, 0F, -0.091F, -0.64F, 0F, 0F, -0.64F, 0F, -3.378F, -0.229F, 0F, -3.469F, 0F, -2.672F, -0.091F, -0.869F, -2.672F, 0F, -0.869F, -2.672F, -3.378F, 0F, -2.672F, -3.469F); // Grip
		gunModel[326].setRotationPoint(0F, 0F, 0F);

		gunModel[327].addShapeBox(-0.721F, 0.164F, -0.311F, 4, 3, 4, 0F, -0.229F, 0F, 0F, -3.148F, 0F, 0F, -3.148F, 0F, -3.378F, -0.229F, 0F, -3.378F, 0F, -2.672F, 0F, -3.295F, -2.672F, 0F, -3.295F, -2.672F, -3.378F, 0F, -2.672F, -3.378F); // Grip
		gunModel[327].setRotationPoint(0F, 0F, 0F);

		gunModel[328].addShapeBox(-0.016F, 0.492F, -0.311F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.869F, 0F, -0.091F, -0.869F, 0F, -3.469F, 0F, 0F, -3.378F, -0.082F, -1.803F, 0F, -0.787F, -1.803F, -0.091F, -0.787F, -1.803F, -3.469F, -0.082F, -1.803F, -3.378F); // Grip
		gunModel[328].setRotationPoint(0F, 0F, 0F);

		gunModel[329].addShapeBox(-0.852F, 0.492F, -0.311F, 1, 1, 4, 0F, 0F, 0F, -0.091F, -0.869F, 0F, 0F, -0.869F, 0F, -3.378F, 0F, 0F, -3.469F, -0.032F, -0.803F, -0.091F, -0.837F, -0.803F, 0F, -0.837F, -0.803F, -3.378F, -0.032F, -0.803F, -3.469F); // Grip
		gunModel[329].setRotationPoint(0F, 0F, 0F);

		gunModel[330].addShapeBox(-0.721F, 0.492F, -0.311F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.295F, 0F, 0F, -3.295F, 0F, -3.378F, 0F, 0F, -3.378F, -0.032F, -1.803F, 0F, -3.213F, -1.803F, 0F, -3.213F, -1.803F, -3.378F, -0.032F, -1.803F, -3.378F); // Grip
		gunModel[330].setRotationPoint(0F, 0F, 0F);

		gunModel[331].addShapeBox(0.066F, 0.689F, -0.311F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.869F, 0F, -0.091F, -0.869F, 0F, -3.469F, 0F, 0F, -3.378F, -0.082F, -1.804F, 0F, -0.787F, -1.804F, -0.091F, -0.787F, -1.804F, -3.469F, -0.082F, -1.804F, -3.378F); // Grip
		gunModel[331].setRotationPoint(0F, 0F, 0F);

		gunModel[332].addShapeBox(-0.82F, 0.689F, -0.311F, 1, 2, 4, 0F, 0F, 0F, -0.091F, -0.869F, 0F, 0F, -0.869F, 0F, -3.378F, 0F, 0F, -3.469F, -0.295F, -1.804F, -0.091F, -0.573F, -1.804F, 0F, -0.573F, -1.804F, -3.378F, -0.295F, -1.804F, -3.469F); // Grip
		gunModel[332].setRotationPoint(0F, 0F, 0F);

		gunModel[333].addShapeBox(-0.689F, 0.689F, -0.311F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.245F, 0F, 0F, -3.245F, 0F, -3.378F, 0F, 0F, -3.378F, -0.296F, -1.804F, 0F, -3.163F, -1.804F, 0F, -3.163F, -1.804F, -3.378F, -0.296F, -1.804F, -3.378F); // Grip
		gunModel[333].setRotationPoint(0F, 0F, 0F);

		gunModel[334].addShapeBox(0.033F, 0.885F, -0.311F, 1, 2, 4, 0F, -0.115F, 0F, 0F, -0.754F, 0F, -0.091F, -0.754F, 0F, -3.469F, -0.115F, 0F, -3.378F, 0F, -1.803F, 0F, -0.869F, -1.803F, -0.091F, -0.869F, -1.803F, -3.469F, 0F, -1.803F, -3.378F); // Grip
		gunModel[334].setRotationPoint(0F, 0F, 0F);

		gunModel[335].addShapeBox(-0.525F, 0.885F, -0.311F, 1, 2, 4, 0F, 0F, 0F, -0.091F, -0.868F, 0F, 0F, -0.868F, 0F, -3.378F, 0F, 0F, -3.469F, -0.263F, -1.803F, -0.091F, -0.606F, -1.803F, 0F, -0.606F, -1.803F, -3.378F, -0.263F, -1.803F, -3.469F); // Grip
		gunModel[335].setRotationPoint(0F, 0F, 0F);

		gunModel[336].addShapeBox(-0.393F, 0.885F, -0.311F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.459F, 0F, 0F, -2.459F, 0F, -3.378F, 0F, 0F, -3.378F, -0.262F, -1.803F, 0F, -2.574F, -1.803F, 0F, -2.574F, -1.803F, -3.378F, -0.262F, -1.803F, -3.378F); // Grip
		gunModel[336].setRotationPoint(0F, 0F, 0F);

		gunModel[337].addShapeBox(-0.262F, 1.082F, -0.311F, 1, 2, 4, 0F, -0.295F, 0F, 0F, -0.574F, 0F, -0.091F, -0.574F, 0F, -3.469F, -0.295F, 0F, -3.378F, 0F, -1.869F, 0F, -0.869F, -1.869F, -0.091F, -0.869F, -1.869F, -3.469F, 0F, -1.869F, -3.378F); // Grip
		gunModel[337].setRotationPoint(0F, 0F, 0F);

		gunModel[338].addShapeBox(-0.361F, 1.082F, -0.311F, 1, 1, 4, 0F, -0.099F, 0F, -0.091F, -0.77F, 0F, 0F, -0.77F, 0F, -3.378F, -0.099F, 0F, -3.469F, 0F, -0.849F, -0.091F, -0.869F, -0.849F, 0F, -0.869F, -0.849F, -3.378F, 0F, -0.849F, -3.469F); // Grip
		gunModel[338].setRotationPoint(0F, 0F, 0F);

		gunModel[339].addShapeBox(-0.262F, 1.082F, -0.311F, 1, 2, 4, 0F, -0.131F, 0F, 0F, -0.705F, 0F, 0F, -0.705F, 0F, -3.378F, -0.131F, 0F, -3.378F, -0.032F, -1.822F, 0F, -1F, -1.822F, 0F, -1F, -1.822F, -3.378F, -0.032F, -1.822F, -3.378F); // Grip
		gunModel[339].setRotationPoint(0F, 0F, 0F);

		gunModel[340].addShapeBox(-0.014F, -1.738F, -0.361F, 3, 2, 4, 0F, -0.175F, 0F, 0F, -2.623F, 0F, 0F, -2.623F, 0F, -3.278F, -0.175F, 0F, -3.278F, 0F, -1.899F, 0F, -2.448F, -1.899F, 0F, -2.448F, -1.899F, -3.278F, 0F, -1.899F, -3.278F); // Grip disc
		gunModel[340].setRotationPoint(0F, 0F, 0F);

		gunModel[341].addShapeBox(-0.115F, -1.637F, -0.361F, 4, 2, 4, 0F, -0.101F, 0F, 0F, -3.347F, 0F, 0F, -3.347F, 0F, -3.278F, -0.101F, 0F, -3.278F, 0F, -1.825F, 0F, -3.246F, -1.825F, 0F, -3.246F, -1.825F, -3.278F, 0F, -1.825F, -3.278F); // Grip disc
		gunModel[341].setRotationPoint(0F, 0F, 0F);

		gunModel[342].addShapeBox(-0.115F, -1.462F, -0.361F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -3.278F, 0F, 0F, -3.278F, 0F, -1.798F, 0F, -3.246F, -1.798F, 0F, -3.246F, -1.798F, -3.278F, 0F, -1.798F, -3.278F); // Grip disc
		gunModel[342].setRotationPoint(0F, 0F, 0F);

		gunModel[343].addShapeBox(-0.115F, -1.26F, -0.361F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -3.278F, 0F, 0F, -3.278F, -0.101F, -1.825F, 0F, -3.347F, -1.825F, 0F, -3.347F, -1.825F, -3.278F, -0.101F, -1.825F, -3.278F); // Grip disc
		gunModel[343].setRotationPoint(0F, 0F, 0F);

		gunModel[344].addShapeBox(-0.014F, -1.085F, -0.361F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.448F, 0F, 0F, -2.448F, 0F, -3.278F, 0F, 0F, -3.278F, -0.175F, -1.899F, 0F, -2.623F, -1.899F, 0F, -2.623F, -1.899F, -3.278F, -0.175F, -1.899F, -3.278F); // Grip disc
		gunModel[344].setRotationPoint(0F, 0F, 0F);

		gunModel[345].addShapeBox(0.689F, -1.443F, -0.354F, 1, 1, 4, 0F, -0.057F, 0F, 0F, -0.861F, 0F, 0F, -0.861F, 0F, -3.292F, -0.057F, 0F, -3.292F, 0F, -0.942F, 0F, -0.804F, -0.942F, 0F, -0.804F, -0.942F, -3.292F, 0F, -0.942F, -3.292F); // Grip screw
		gunModel[345].setRotationPoint(0F, 0F, 0F);

		gunModel[346].addShapeBox(0.689F, -1.385F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -3.292F, 0F, 0F, -3.292F, 0F, -0.919F, 0F, -0.804F, -0.919F, 0F, -0.804F, -0.919F, -3.292F, 0F, -0.919F, -3.292F); // Grip screw
		gunModel[346].setRotationPoint(0F, 0F, 0F);

		gunModel[347].addShapeBox(0.689F, -1.304F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -3.292F, 0F, 0F, -3.292F, -0.057F, -0.942F, 0F, -0.861F, -0.942F, 0F, -0.861F, -0.942F, -3.292F, -0.057F, -0.942F, -3.292F); // Grip screw
		gunModel[347].setRotationPoint(0F, 0F, 0F);

		gunModel[348].addShapeBox(-0.361F, -1.459F, -0.354F, 1, 1, 4, 0F, -0.058F, 0F, 0F, -0.861F, 0F, 0F, -0.861F, 0F, -3.292F, -0.058F, 0F, -3.292F, 0F, -0.942F, 0F, -0.803F, -0.942F, 0F, -0.803F, -0.942F, -3.292F, 0F, -0.942F, -3.292F); // Grip screw
		gunModel[348].setRotationPoint(0F, 0F, 0F);

		gunModel[349].addShapeBox(-0.361F, -1.401F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -3.292F, 0F, 0F, -3.292F, 0F, -0.919F, 0F, -0.803F, -0.919F, 0F, -0.803F, -0.919F, -3.292F, 0F, -0.919F, -3.292F); // Grip screw
		gunModel[349].setRotationPoint(0F, 0F, 0F);

		gunModel[350].addShapeBox(-0.361F, -1.32F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -3.292F, 0F, 0F, -3.292F, -0.058F, -0.942F, 0F, -0.861F, -0.942F, 0F, -0.861F, -0.942F, -3.292F, -0.058F, -0.942F, -3.292F); // Grip screw
		gunModel[350].setRotationPoint(0F, 0F, 0F);

		gunModel[351].addShapeBox(-0.721F, 0.393F, -0.354F, 1, 1, 4, 0F, -0.057F, 0F, 0F, -0.861F, 0F, 0F, -0.861F, 0F, -3.292F, -0.057F, 0F, -3.292F, 0F, -0.942F, 0F, -0.804F, -0.942F, 0F, -0.804F, -0.942F, -3.292F, 0F, -0.942F, -3.292F); // Grip screw
		gunModel[351].setRotationPoint(0F, 0F, 0F);

		gunModel[352].addShapeBox(-0.721F, 0.451F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -3.292F, 0F, 0F, -3.292F, 0F, -0.918F, 0F, -0.804F, -0.918F, 0F, -0.804F, -0.918F, -3.292F, 0F, -0.918F, -3.292F); // Grip screw
		gunModel[352].setRotationPoint(0F, 0F, 0F);

		gunModel[353].addShapeBox(-0.721F, 0.533F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -3.292F, 0F, 0F, -3.292F, -0.057F, -0.943F, 0F, -0.861F, -0.943F, 0F, -0.861F, -0.943F, -3.292F, -0.057F, -0.943F, -3.292F); // Grip screw
		gunModel[353].setRotationPoint(0F, 0F, 0F);

		gunModel[354].addShapeBox(-0.098F, 0.82F, -0.354F, 1, 1, 4, 0F, -0.057F, 0F, 0F, -0.861F, 0F, 0F, -0.861F, 0F, -3.292F, -0.057F, 0F, -3.292F, 0F, -0.943F, 0F, -0.804F, -0.943F, 0F, -0.804F, -0.943F, -3.292F, 0F, -0.943F, -3.292F); // Grip screw
		gunModel[354].setRotationPoint(0F, 0F, 0F);

		gunModel[355].addShapeBox(-0.098F, 0.877F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -3.292F, 0F, 0F, -3.292F, 0F, -0.918F, 0F, -0.804F, -0.918F, 0F, -0.804F, -0.918F, -3.292F, 0F, -0.918F, -3.292F); // Grip screw
		gunModel[355].setRotationPoint(0F, 0F, 0F);

		gunModel[356].addShapeBox(-0.098F, 0.959F, -0.354F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.804F, 0F, 0F, -0.804F, 0F, -3.292F, 0F, 0F, -3.292F, -0.057F, -0.943F, 0F, -0.861F, -0.943F, 0F, -0.861F, -0.943F, -3.292F, -0.057F, -0.943F, -3.292F); // Grip screw
		gunModel[356].setRotationPoint(0F, 0F, 0F);

		gunModel[357].addShapeBox(-1.344F, -1.672F, -0.197F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.685F, 0F, 0F, -1.685F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.574F, 0F, -1.685F, -2.639F, 0F, -1.685F, -2.639F, -1.606F, 0F, -2.574F, -1.606F); // Sling mount
		gunModel[357].setRotationPoint(0F, 0F, 0F);

		gunModel[358].addShapeBox(-1.475F, -1.672F, -0.197F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.869F, 0F, 0F, -0.869F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.443F, 0F, -0.869F, -2.574F, 0F, -0.869F, -2.574F, -1.606F, 0F, -2.443F, -1.606F); // Sling mount
		gunModel[358].setRotationPoint(0F, 0F, 0F);

		gunModel[359].addShapeBox(-1.77F, -1.672F, -0.197F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.705F, 0F, 0F, -1.705F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.443F, 0F, -1.705F, -2.443F, 0F, -1.705F, -2.443F, -1.606F, 0F, -2.443F, -1.606F); // Sling mount
		gunModel[359].setRotationPoint(0F, 0F, 0F);

		gunModel[360].addShapeBox(-1.902F, -1.672F, -0.197F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.868F, 0F, 0F, -1.868F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.639F, 0F, -1.868F, -2.443F, 0F, -1.868F, -2.443F, -1.606F, 0F, -2.639F, -1.606F); // Sling mount
		gunModel[360].setRotationPoint(0F, 0F, 0F);

		gunModel[361].addShapeBox(-1.757F, -1.462F, -0.236F, 2, 1, 3, 0F, -0.069F, 0F, 0F, -1.833F, 0F, 0F, -1.833F, 0F, -2.528F, -0.069F, 0F, -2.528F, 0F, -0.931F, 0F, -1.764F, -0.931F, 0F, -1.764F, -0.931F, -2.528F, 0F, -0.931F, -2.528F); // Sling mount
		gunModel[361].setRotationPoint(0F, 0F, 0F);

		gunModel[362].addShapeBox(-1.757F, -1.393F, -0.236F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.764F, 0F, 0F, -1.764F, 0F, -2.528F, 0F, 0F, -2.528F, 0F, -0.902F, 0F, -1.764F, -0.902F, 0F, -1.764F, -0.902F, -2.528F, 0F, -0.902F, -2.528F); // Sling mount
		gunModel[362].setRotationPoint(0F, 0F, 0F);

		gunModel[363].addShapeBox(-1.757F, -1.295F, -0.236F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.764F, 0F, 0F, -1.764F, 0F, -2.528F, 0F, 0F, -2.528F, -0.069F, -0.931F, 0F, -1.833F, -0.931F, 0F, -1.833F, -0.931F, -2.528F, -0.069F, -0.931F, -2.528F); // Sling mount
		gunModel[363].setRotationPoint(0F, 0F, 0F);

		gunModel[364].addShapeBox(-1.259F, -1.587F, -0.413F, 2, 1, 5, 0F, -0.065F, 0F, 0F, -1.842F, 0F, 0F, -1.842F, 0F, -4.174F, -0.065F, 0F, -4.174F, 0F, -0.935F, 0F, -1.777F, -0.935F, 0F, -1.777F, -0.935F, -4.174F, 0F, -0.935F, -4.174F); // Screw
		gunModel[364].setRotationPoint(0F, 0F, 0F);

		gunModel[365].addShapeBox(-1.259F, -1.522F, -0.413F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.75F, 0F, 0F, -1.75F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -0.907F, 0F, -1.75F, -0.907F, 0F, -1.75F, -0.907F, -4.174F, 0F, -0.907F, -4.174F); // Screw
		gunModel[365].setRotationPoint(0F, 0F, 0F);

		gunModel[366].addShapeBox(-1.259F, -1.429F, -0.413F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.777F, 0F, 0F, -1.777F, 0F, -4.174F, 0F, 0F, -4.174F, -0.065F, -0.935F, 0F, -1.842F, -0.935F, 0F, -1.842F, -0.935F, -4.174F, -0.065F, -0.935F, -4.174F); // Screw
		gunModel[366].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[3];
		ammoModel[0] = new ModelRendererTurbo(this, 176, 29, textureX, textureY); // Power pack
		ammoModel[1] = new ModelRendererTurbo(this, 144, 29, textureX, textureY); // Power pack
		ammoModel[2] = new ModelRendererTurbo(this, 96, 30, textureX, textureY); // Power pack

		ammoModel[0].addShapeBox(1.77F, -2.787F, 0.393F, 14, 1, 2, 0F, 0F, 0F, -0.053F, -11.377F, 0F, -0.053F, -11.377F, 0F, -1.79F, 0F, 0F, -1.79F, 0F, -0.934F, 0F, -11.377F, -0.934F, 0F, -11.377F, -0.934F, -1.737F, 0F, -0.934F, -1.737F); // Power pack
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(1.77F, -2.721F, 0.393F, 14, 3, 2, 0F, 0F, 0F, 0F, -11.377F, 0F, 0F, -11.377F, 0F, -1.737F, 0F, 0F, -1.737F, 0F, -2.41F, 0F, -11.377F, -2.41F, 0F, -11.377F, -2.41F, -1.737F, 0F, -2.41F, -1.737F); // Power pack
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(1.77F, -2.131F, 0.393F, 14, 1, 2, 0F, 0F, 0F, 0F, -11.377F, 0F, 0F, -11.377F, 0F, -1.737F, 0F, 0F, -1.737F, 0F, -0.935F, -0.053F, -11.377F, -0.935F, -0.053F, -11.377F, -0.935F, -1.79F, 0F, -0.935F, -1.79F); // Power pack
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(21.967F / 16F, 2.164F / 16F, 0F);

		barrelAttachPoint = new Vector3f(21.967F / 16F, 2.164F / 16F, 0F);
		scopeAttachPoint = new Vector3f(0.426F / 16F, 2.754F / 16F, 0F);
		gripAttachPoint = new Vector3f(13.213F / 16F, 1.672F / 16F, 0F);
		stockAttachPoint = new Vector3f(-3.738F / 16F, 2.164F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
