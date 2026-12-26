// This file is for Flan's Flying Mod Version 4.0.x+

// Model: T21

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelT21 extends ModelGun //Same as Filename
{
	int textureX = 208;
	int textureY = 208;

	public ModelT21() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[287];
		gunModel[0] = new ModelRendererTurbo(this, 90, 49, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 78, 156, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 90, 156, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 124, 156, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 136, 156, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 148, 156, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 160, 156, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 172, 156, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 0, 157, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 60, 159, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 72, 160, textureX, textureY); // Muzzle
		gunModel[11] = new ModelRendererTurbo(this, 84, 160, textureX, textureY); // Muzzle
		gunModel[12] = new ModelRendererTurbo(this, 150, 137, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 98, 122, textureX, textureY); // Bore
		gunModel[14] = new ModelRendererTurbo(this, 116, 122, textureX, textureY); // Bore
		gunModel[15] = new ModelRendererTurbo(this, 0, 123, textureX, textureY); // Bore
		gunModel[16] = new ModelRendererTurbo(this, 164, 137, textureX, textureY); // Bore
		gunModel[17] = new ModelRendererTurbo(this, 26, 74, textureX, textureY); // Inner barrel
		gunModel[18] = new ModelRendererTurbo(this, 138, 92, textureX, textureY); // Inner barrel
		gunModel[19] = new ModelRendererTurbo(this, 200, 118, textureX, textureY); // Inner barrel
		gunModel[20] = new ModelRendererTurbo(this, 78, 153, textureX, textureY); // Inner barrel
		gunModel[21] = new ModelRendererTurbo(this, 162, 164, textureX, textureY); // Inner barrel
		gunModel[22] = new ModelRendererTurbo(this, 170, 164, textureX, textureY); // Inner barrel
		gunModel[23] = new ModelRendererTurbo(this, 144, 165, textureX, textureY); // Inner barrel
		gunModel[24] = new ModelRendererTurbo(this, 32, 166, textureX, textureY); // Inner barrel
		gunModel[25] = new ModelRendererTurbo(this, 0, 54, textureX, textureY); // Barrel shroud
		gunModel[26] = new ModelRendererTurbo(this, 160, 0, textureX, textureY); // Barrel shroud
		gunModel[27] = new ModelRendererTurbo(this, 102, 42, textureX, textureY); // Barrel shroud
		gunModel[28] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Barrel shroud
		gunModel[29] = new ModelRendererTurbo(this, 42, 55, textureX, textureY); // Barrel shroud
		gunModel[30] = new ModelRendererTurbo(this, 172, 94, textureX, textureY); // Barrel shroud
		gunModel[31] = new ModelRendererTurbo(this, 168, 63, textureX, textureY); // Barrel shroud
		gunModel[32] = new ModelRendererTurbo(this, 34, 64, textureX, textureY); // Barrel shroud
		gunModel[33] = new ModelRendererTurbo(this, 64, 65, textureX, textureY); // Barrel shroud
		gunModel[34] = new ModelRendererTurbo(this, 24, 95, textureX, textureY); // Barrel shroud
		gunModel[35] = new ModelRendererTurbo(this, 128, 95, textureX, textureY); // Shroud band
		gunModel[36] = new ModelRendererTurbo(this, 122, 66, textureX, textureY); // Shroud band
		gunModel[37] = new ModelRendererTurbo(this, 0, 68, textureX, textureY); // Shroud band
		gunModel[38] = new ModelRendererTurbo(this, 94, 70, textureX, textureY); // Shroud band
		gunModel[39] = new ModelRendererTurbo(this, 150, 95, textureX, textureY); // Shroud band
		gunModel[40] = new ModelRendererTurbo(this, 98, 100, textureX, textureY); // Front sight
		gunModel[41] = new ModelRendererTurbo(this, 152, 124, textureX, textureY); // Front sight
		gunModel[42] = new ModelRendererTurbo(this, 74, 128, textureX, textureY); // Front sight
		gunModel[43] = new ModelRendererTurbo(this, 80, 13, textureX, textureY); // Barrel shroud
		gunModel[44] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel shroud
		gunModel[45] = new ModelRendererTurbo(this, 80, 0, textureX, textureY); // Barrel shroud
		gunModel[46] = new ModelRendererTurbo(this, 0, 13, textureX, textureY); // Barrel shroud
		gunModel[47] = new ModelRendererTurbo(this, 80, 23, textureX, textureY); // Barrel shroud
		gunModel[48] = new ModelRendererTurbo(this, 158, 37, textureX, textureY); // Radiator
		gunModel[49] = new ModelRendererTurbo(this, 154, 13, textureX, textureY); // Radiator
		gunModel[50] = new ModelRendererTurbo(this, 154, 25, textureX, textureY); // Radiator
		gunModel[51] = new ModelRendererTurbo(this, 0, 26, textureX, textureY); // Radiator
		gunModel[52] = new ModelRendererTurbo(this, 52, 39, textureX, textureY); // Radiator
		gunModel[53] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[54] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[55] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[56] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[57] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[58] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[59] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[60] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[61] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[62] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[63] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[64] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[65] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[66] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[67] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[68] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[69] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[70] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[71] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[72] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[73] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[74] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[75] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[76] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[77] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[78] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[79] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[80] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[81] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[82] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[83] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[84] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[85] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[86] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[87] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[88] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[89] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[90] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[91] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[92] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[93] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[94] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[95] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[96] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[97] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[98] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[99] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[100] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[101] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[102] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[103] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[104] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[105] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[106] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[107] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[108] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[109] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[110] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[111] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[112] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[113] = new ModelRendererTurbo(this, 40, 122, textureX, textureY); // Radiator fin
		gunModel[114] = new ModelRendererTurbo(this, 52, 91, textureX, textureY); // Radiator fin
		gunModel[115] = new ModelRendererTurbo(this, 104, 92, textureX, textureY); // Radiator fin
		gunModel[116] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Radiator fin
		gunModel[117] = new ModelRendererTurbo(this, 80, 122, textureX, textureY); // Radiator fin
		gunModel[118] = new ModelRendererTurbo(this, 148, 66, textureX, textureY); // Shroud collar
		gunModel[119] = new ModelRendererTurbo(this, 148, 76, textureX, textureY); // Shroud collar
		gunModel[120] = new ModelRendererTurbo(this, 174, 76, textureX, textureY); // Shroud collar
		gunModel[121] = new ModelRendererTurbo(this, 26, 77, textureX, textureY); // Shroud collar
		gunModel[122] = new ModelRendererTurbo(this, 40, 109, textureX, textureY); // Shroud collar
		gunModel[123] = new ModelRendererTurbo(this, 76, 100, textureX, textureY); // Shroud collar
		gunModel[124] = new ModelRendererTurbo(this, 52, 78, textureX, textureY); // Shroud collar
		gunModel[125] = new ModelRendererTurbo(this, 120, 79, textureX, textureY); // Shroud collar
		gunModel[126] = new ModelRendererTurbo(this, 0, 81, textureX, textureY); // Shroud collar
		gunModel[127] = new ModelRendererTurbo(this, 172, 104, textureX, textureY); // Shroud collar
		gunModel[128] = new ModelRendererTurbo(this, 192, 47, textureX, textureY); // Shroud collar
		gunModel[129] = new ModelRendererTurbo(this, 142, 106, textureX, textureY); // Shroud collar
		gunModel[130] = new ModelRendererTurbo(this, 0, 108, textureX, textureY); // Shroud collar
		gunModel[131] = new ModelRendererTurbo(this, 20, 109, textureX, textureY); // Shroud collar
		gunModel[132] = new ModelRendererTurbo(this, 134, 129, textureX, textureY); // Shroud collar
		gunModel[133] = new ModelRendererTurbo(this, 106, 33, textureX, textureY); // Bipod rail
		gunModel[134] = new ModelRendererTurbo(this, 40, 166, textureX, textureY); // Bipod rail
		gunModel[135] = new ModelRendererTurbo(this, 48, 166, textureX, textureY); // Bipod rail
		gunModel[136] = new ModelRendererTurbo(this, 112, 166, textureX, textureY); // Bipod rail
		gunModel[137] = new ModelRendererTurbo(this, 56, 163, textureX, textureY); // Bipod rail
		gunModel[138] = new ModelRendererTurbo(this, 64, 163, textureX, textureY); // Bipod rail
		gunModel[139] = new ModelRendererTurbo(this, 24, 105, textureX, textureY); // Inner barrel
		gunModel[140] = new ModelRendererTurbo(this, 46, 105, textureX, textureY); // Inner barrel
		gunModel[141] = new ModelRendererTurbo(this, 98, 106, textureX, textureY); // Inner barrel
		gunModel[142] = new ModelRendererTurbo(this, 120, 106, textureX, textureY); // Inner barrel
		gunModel[143] = new ModelRendererTurbo(this, 98, 110, textureX, textureY); // Gas rod
		gunModel[144] = new ModelRendererTurbo(this, 118, 110, textureX, textureY); // Gas rod
		gunModel[145] = new ModelRendererTurbo(this, 60, 111, textureX, textureY); // Gas rod
		gunModel[146] = new ModelRendererTurbo(this, 80, 113, textureX, textureY); // Gas rod
		gunModel[147] = new ModelRendererTurbo(this, 100, 113, textureX, textureY); // Gas rod
		gunModel[148] = new ModelRendererTurbo(this, 120, 113, textureX, textureY); // Gas rod
		gunModel[149] = new ModelRendererTurbo(this, 60, 114, textureX, textureY); // Gas rod
		gunModel[150] = new ModelRendererTurbo(this, 162, 115, textureX, textureY); // Gas rod
		gunModel[151] = new ModelRendererTurbo(this, 182, 115, textureX, textureY); // Gas rod
		gunModel[152] = new ModelRendererTurbo(this, 80, 116, textureX, textureY); // Gas rod
		gunModel[153] = new ModelRendererTurbo(this, 100, 116, textureX, textureY); // Gas rod
		gunModel[154] = new ModelRendererTurbo(this, 120, 116, textureX, textureY); // Gas rod
		gunModel[155] = new ModelRendererTurbo(this, 60, 117, textureX, textureY); // Gas rod
		gunModel[156] = new ModelRendererTurbo(this, 140, 118, textureX, textureY); // Gas rod
		gunModel[157] = new ModelRendererTurbo(this, 160, 118, textureX, textureY); // Gas rod
		gunModel[158] = new ModelRendererTurbo(this, 180, 118, textureX, textureY); // Gas rod
		gunModel[159] = new ModelRendererTurbo(this, 40, 119, textureX, textureY); // Gas rod
		gunModel[160] = new ModelRendererTurbo(this, 80, 119, textureX, textureY); // Gas rod
		gunModel[161] = new ModelRendererTurbo(this, 100, 119, textureX, textureY); // Gas rod
		gunModel[162] = new ModelRendererTurbo(this, 120, 119, textureX, textureY); // Gas rod
		gunModel[163] = new ModelRendererTurbo(this, 0, 120, textureX, textureY); // Gas rod
		gunModel[164] = new ModelRendererTurbo(this, 76, 95, textureX, textureY); // Lower strut
		gunModel[165] = new ModelRendererTurbo(this, 192, 149, textureX, textureY); // Receiver end
		gunModel[166] = new ModelRendererTurbo(this, 196, 121, textureX, textureY); // Receiver end
		gunModel[167] = new ModelRendererTurbo(this, 26, 150, textureX, textureY); // Receiver end
		gunModel[168] = new ModelRendererTurbo(this, 118, 59, textureX, textureY); // Receiver end
		gunModel[169] = new ModelRendererTurbo(this, 18, 129, textureX, textureY); // Receiver end
		gunModel[170] = new ModelRendererTurbo(this, 104, 83, textureX, textureY); // Receiver end
		gunModel[171] = new ModelRendererTurbo(this, 46, 49, textureX, textureY); // Receiver
		gunModel[172] = new ModelRendererTurbo(this, 148, 47, textureX, textureY); // Receiver
		gunModel[173] = new ModelRendererTurbo(this, 90, 53, textureX, textureY); // Receiver
		gunModel[174] = new ModelRendererTurbo(this, 42, 148, textureX, textureY); // Receiver
		gunModel[175] = new ModelRendererTurbo(this, 98, 131, textureX, textureY); // Receiver
		gunModel[176] = new ModelRendererTurbo(this, 0, 132, textureX, textureY); // Receiver
		gunModel[177] = new ModelRendererTurbo(this, 168, 57, textureX, textureY); // Receiver
		gunModel[178] = new ModelRendererTurbo(this, 134, 57, textureX, textureY); // Receiver
		gunModel[179] = new ModelRendererTurbo(this, 84, 59, textureX, textureY); // Receiver
		gunModel[180] = new ModelRendererTurbo(this, 124, 150, textureX, textureY); // Ejection cover
		gunModel[181] = new ModelRendererTurbo(this, 144, 149, textureX, textureY); // Ejection cover
		gunModel[182] = new ModelRendererTurbo(this, 66, 153, textureX, textureY); // Ejection cover
		gunModel[183] = new ModelRendererTurbo(this, 78, 83, textureX, textureY); // Ejection cover
		gunModel[184] = new ModelRendererTurbo(this, 54, 26, textureX, textureY); // Ejection cover
		gunModel[185] = new ModelRendererTurbo(this, 78, 89, textureX, textureY); // Ejection cover
		gunModel[186] = new ModelRendererTurbo(this, 112, 155, textureX, textureY); // Ejection cover
		gunModel[187] = new ModelRendererTurbo(this, 156, 149, textureX, textureY); // Ejection cover
		gunModel[188] = new ModelRendererTurbo(this, 192, 155, textureX, textureY); // Ejection cover
		gunModel[189] = new ModelRendererTurbo(this, 106, 37, textureX, textureY); // Lower receiver
		gunModel[190] = new ModelRendererTurbo(this, 54, 33, textureX, textureY); // Lower receiver
		gunModel[191] = new ModelRendererTurbo(this, 0, 38, textureX, textureY); // Lower receiver
		gunModel[192] = new ModelRendererTurbo(this, 172, 89, textureX, textureY); // Lower receiver
		gunModel[193] = new ModelRendererTurbo(this, 146, 89, textureX, textureY); // Lower receiver
		gunModel[194] = new ModelRendererTurbo(this, 26, 90, textureX, textureY); // Lower receiver
		gunModel[195] = new ModelRendererTurbo(this, 138, 33, textureX, textureY); // Trigger frame
		gunModel[196] = new ModelRendererTurbo(this, 24, 156, textureX, textureY); // Trigger frame
		gunModel[197] = new ModelRendererTurbo(this, 0, 63, textureX, textureY); // Trigger frame
		gunModel[198] = new ModelRendererTurbo(this, 198, 72, textureX, textureY); // Rear sight
		gunModel[199] = new ModelRendererTurbo(this, 154, 160, textureX, textureY); // Rear sight
		gunModel[200] = new ModelRendererTurbo(this, 198, 72, textureX, textureY); // Rear sight
		gunModel[201] = new ModelRendererTurbo(this, 94, 65, textureX, textureY); // Rear sight base
		gunModel[202] = new ModelRendererTurbo(this, 60, 120, textureX, textureY); // Rear sight leaf
		gunModel[203] = new ModelRendererTurbo(this, 20, 121, textureX, textureY); // Rear sight leaf
		gunModel[204] = new ModelRendererTurbo(this, 140, 121, textureX, textureY); // Rear sight leaf
		gunModel[205] = new ModelRendererTurbo(this, 200, 144, textureX, textureY); // Rear sight
		gunModel[206] = new ModelRendererTurbo(this, 104, 89, textureX, textureY); // Top cover
		gunModel[207] = new ModelRendererTurbo(this, 164, 160, textureX, textureY); // Top cover
		gunModel[208] = new ModelRendererTurbo(this, 174, 160, textureX, textureY); // Top cover
		gunModel[209] = new ModelRendererTurbo(this, 164, 160, textureX, textureY); // Top cover
		gunModel[210] = new ModelRendererTurbo(this, 26, 68, textureX, textureY); // Cover latch
		gunModel[211] = new ModelRendererTurbo(this, 148, 42, textureX, textureY); // Top cover
		gunModel[212] = new ModelRendererTurbo(this, 192, 166, textureX, textureY); // Top cover
		gunModel[213] = new ModelRendererTurbo(this, 46, 43, textureX, textureY); // Cocking post
		gunModel[214] = new ModelRendererTurbo(this, 200, 76, textureX, textureY); // Cocking post
		gunModel[215] = new ModelRendererTurbo(this, 202, 57, textureX, textureY); // Cocking post
		gunModel[216] = new ModelRendererTurbo(this, 144, 139, textureX, textureY); // Trigger guard
		gunModel[217] = new ModelRendererTurbo(this, 84, 55, textureX, textureY); // Trigger guard
		gunModel[218] = new ModelRendererTurbo(this, 128, 92, textureX, textureY); // Trigger guard
		gunModel[219] = new ModelRendererTurbo(this, 34, 129, textureX, textureY); // Trigger guard
		gunModel[220] = new ModelRendererTurbo(this, 124, 146, textureX, textureY); // Trigger guard
		gunModel[221] = new ModelRendererTurbo(this, 102, 39, textureX, textureY); // Trigger
		gunModel[222] = new ModelRendererTurbo(this, 48, 95, textureX, textureY); // Trigger
		gunModel[223] = new ModelRendererTurbo(this, 32, 161, textureX, textureY); // Grip
		gunModel[224] = new ModelRendererTurbo(this, 40, 161, textureX, textureY); // Grip
		gunModel[225] = new ModelRendererTurbo(this, 36, 156, textureX, textureY); // Grip
		gunModel[226] = new ModelRendererTurbo(this, 48, 161, textureX, textureY); // Grip
		gunModel[227] = new ModelRendererTurbo(this, 112, 161, textureX, textureY); // Grip
		gunModel[228] = new ModelRendererTurbo(this, 88, 141, textureX, textureY); // Grip
		gunModel[229] = new ModelRendererTurbo(this, 200, 82, textureX, textureY); // Grip
		gunModel[230] = new ModelRendererTurbo(this, 68, 105, textureX, textureY); // Grip
		gunModel[231] = new ModelRendererTurbo(this, 0, 138, textureX, textureY); // Grip
		gunModel[232] = new ModelRendererTurbo(this, 136, 150, textureX, textureY); // Grip
		gunModel[233] = new ModelRendererTurbo(this, 184, 156, textureX, textureY); // Grip
		gunModel[234] = new ModelRendererTurbo(this, 130, 139, textureX, textureY); // Grip
		gunModel[235] = new ModelRendererTurbo(this, 192, 161, textureX, textureY); // Grip
		gunModel[236] = new ModelRendererTurbo(this, 200, 161, textureX, textureY); // Grip
		gunModel[237] = new ModelRendererTurbo(this, 102, 141, textureX, textureY); // Grip
		gunModel[238] = new ModelRendererTurbo(this, 72, 164, textureX, textureY); // Grip
		gunModel[239] = new ModelRendererTurbo(this, 80, 164, textureX, textureY); // Grip
		gunModel[240] = new ModelRendererTurbo(this, 134, 53, textureX, textureY); // Grip
		gunModel[241] = new ModelRendererTurbo(this, 8, 162, textureX, textureY); // Grip
		gunModel[242] = new ModelRendererTurbo(this, 88, 164, textureX, textureY); // Grip
		gunModel[243] = new ModelRendererTurbo(this, 116, 141, textureX, textureY); // Grip
		gunModel[244] = new ModelRendererTurbo(this, 0, 161, textureX, textureY); // Grip
		gunModel[245] = new ModelRendererTurbo(this, 154, 164, textureX, textureY); // Grip
		gunModel[246] = new ModelRendererTurbo(this, 12, 156, textureX, textureY); // Grip
		gunModel[247] = new ModelRendererTurbo(this, 16, 162, textureX, textureY); // Grip frame
		gunModel[248] = new ModelRendererTurbo(this, 24, 161, textureX, textureY); // Grip frame
		gunModel[249] = new ModelRendererTurbo(this, 184, 162, textureX, textureY); // Grip frame
		gunModel[250] = new ModelRendererTurbo(this, 58, 123, textureX, textureY); // Stock
		gunModel[251] = new ModelRendererTurbo(this, 160, 121, textureX, textureY); // Stock
		gunModel[252] = new ModelRendererTurbo(this, 18, 124, textureX, textureY); // Stock
		gunModel[253] = new ModelRendererTurbo(this, 78, 78, textureX, textureY); // Stock
		gunModel[254] = new ModelRendererTurbo(this, 58, 128, textureX, textureY); // Stock
		gunModel[255] = new ModelRendererTurbo(this, 162, 106, textureX, textureY); // Stock
		gunModel[256] = new ModelRendererTurbo(this, 134, 124, textureX, textureY); // Stock
		gunModel[257] = new ModelRendererTurbo(this, 178, 121, textureX, textureY); // Stock
		gunModel[258] = new ModelRendererTurbo(this, 198, 63, textureX, textureY); // Stock
		gunModel[259] = new ModelRendererTurbo(this, 48, 156, textureX, textureY); // Stock
		gunModel[260] = new ModelRendererTurbo(this, 34, 133, textureX, textureY); // Stock
		gunModel[261] = new ModelRendererTurbo(this, 48, 133, textureX, textureY); // Stock
		gunModel[262] = new ModelRendererTurbo(this, 88, 133, textureX, textureY); // Stock
		gunModel[263] = new ModelRendererTurbo(this, 194, 104, textureX, textureY); // Stock
		gunModel[264] = new ModelRendererTurbo(this, 124, 160, textureX, textureY); // Stock
		gunModel[265] = new ModelRendererTurbo(this, 14, 142, textureX, textureY); // Stock
		gunModel[266] = new ModelRendererTurbo(this, 178, 135, textureX, textureY); // Stock
		gunModel[267] = new ModelRendererTurbo(this, 48, 143, textureX, textureY); // Stock
		gunModel[268] = new ModelRendererTurbo(this, 134, 160, textureX, textureY); // Stock
		gunModel[269] = new ModelRendererTurbo(this, 192, 135, textureX, textureY); // Stock
		gunModel[270] = new ModelRendererTurbo(this, 62, 143, textureX, textureY); // Stock
		gunModel[271] = new ModelRendererTurbo(this, 150, 129, textureX, textureY); // Stock
		gunModel[272] = new ModelRendererTurbo(this, 114, 131, textureX, textureY); // Stock
		gunModel[273] = new ModelRendererTurbo(this, 0, 144, textureX, textureY); // Stock
		gunModel[274] = new ModelRendererTurbo(this, 144, 144, textureX, textureY); // Stock
		gunModel[275] = new ModelRendererTurbo(this, 74, 133, textureX, textureY); // Stock
		gunModel[276] = new ModelRendererTurbo(this, 158, 144, textureX, textureY); // Stock
		gunModel[277] = new ModelRendererTurbo(this, 102, 156, textureX, textureY); // Butt plate
		gunModel[278] = new ModelRendererTurbo(this, 172, 144, textureX, textureY); // Stock disc
		gunModel[279] = new ModelRendererTurbo(this, 186, 144, textureX, textureY); // Stock disc
		gunModel[280] = new ModelRendererTurbo(this, 28, 145, textureX, textureY); // Stock disc
		gunModel[281] = new ModelRendererTurbo(this, 130, 145, textureX, textureY); // Stock disc
		gunModel[282] = new ModelRendererTurbo(this, 198, 89, textureX, textureY); // Stock screw
		gunModel[283] = new ModelRendererTurbo(this, 66, 148, textureX, textureY); // Stock screw
		gunModel[284] = new ModelRendererTurbo(this, 144, 160, textureX, textureY); // Stock screw
		gunModel[285] = new ModelRendererTurbo(this, 48, 140, textureX, textureY); // Sling stud
		gunModel[286] = new ModelRendererTurbo(this, 100, 95, textureX, textureY); // Sling stud

		gunModel[0].addShapeBox(20.413F, -3.267F, -0.216F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.524F, 0F, 0F, -2.524F, 0F, -2.568F, 0F, 0F, -2.568F, 0F, -0.844F, -0.042F, -2.524F, -0.844F, -0.042F, -2.524F, -0.844F, -2.61F, 0F, -0.844F, -2.61F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(20.413F, -3.267F, 0.174F, 3, 1, 3, 0F, 0F, 0F, -0.042F, -2.524F, 0F, -0.042F, -2.524F, -0.216F, -2.584F, 0F, -0.216F, -2.584F, 0F, -0.844F, 0F, -2.524F, -0.844F, 0F, -2.524F, -0.67F, -2.698F, 0F, -0.67F, -2.698F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(20.413F, -3.051F, 0.476F, 3, 1, 3, 0F, 0F, 0F, -0.114F, -2.524F, 0F, -0.114F, -2.524F, -0.375F, -2.67F, 0F, -0.375F, -2.67F, 0F, -0.886F, 0F, -2.524F, -0.886F, 0F, -2.524F, -0.584F, -2.825F, 0F, -0.584F, -2.825F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(20.413F, -2.676F, 0.651F, 3, 1, 3, 0F, 0F, 0F, -0.155F, -2.524F, 0F, -0.155F, -2.524F, -0.432F, -2.845F, 0F, -0.432F, -2.845F, 0F, -0.959F, 0F, -2.524F, -0.959F, 0F, -2.524F, -0.61F, -3F, 0F, -0.61F, -3F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(20.413F, -2.286F, 0.476F, 3, 1, 3, 0F, 0F, -0.042F, -0.33F, -2.524F, -0.042F, -0.33F, -2.524F, -0.416F, -2.886F, 0F, -0.416F, -2.886F, 0F, -1F, -0.175F, -2.524F, -1F, -0.175F, -2.524F, -0.698F, -3F, 0F, -0.698F, -3F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(20.413F, -1.984F, 0.174F, 3, 1, 3, 0F, 0F, -0.114F, -0.416F, -2.524F, -0.114F, -0.416F, -2.524F, -0.33F, -2.958F, 0F, -0.33F, -2.958F, 0F, -1F, -0.302F, -2.524F, -1F, -0.302F, -2.524F, -0.826F, -3F, 0F, -0.826F, -3F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(20.413F, -1.81F, -0.216F, 3, 1, 3, 0F, 0F, -0.156F, -0.432F, -2.524F, -0.156F, -0.432F, -2.524F, -0.156F, -3F, 0F, -0.156F, -3F, 0F, -1F, -0.39F, -2.524F, -1F, -0.39F, -2.524F, -1F, -2.958F, 0F, -1F, -2.958F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(20.413F, -1.984F, -0.59F, 3, 1, 3, 0F, 0F, -0.33F, -0.374F, -2.524F, -0.33F, -0.374F, -2.524F, -0.114F, -3F, 0F, -0.114F, -3F, 0F, -0.826F, -0.416F, -2.524F, -0.826F, -0.416F, -2.524F, -1F, -2.886F, 0F, -1F, -2.886F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(20.413F, -2.286F, -0.806F, 3, 1, 3, 0F, 0F, -0.416F, -0.216F, -2.524F, -0.416F, -0.216F, -2.524F, -0.042F, -3F, 0F, -0.042F, -3F, 0F, -0.698F, -0.33F, -2.524F, -0.698F, -0.33F, -2.524F, -1F, -2.845F, 0F, -1F, -2.845F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(20.413F, -2.676F, -0.806F, 3, 1, 3, 0F, 0F, -0.432F, 0F, -2.524F, -0.432F, 0F, -2.524F, 0F, -3F, 0F, 0F, -3F, 0F, -0.61F, -0.155F, -2.524F, -0.61F, -0.155F, -2.524F, -0.959F, -2.845F, 0F, -0.959F, -2.845F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(20.413F, -3.051F, -0.806F, 3, 1, 3, 0F, 0F, -0.375F, 0F, -2.524F, -0.375F, 0F, -2.524F, 0F, -2.784F, 0F, 0F, -2.784F, 0F, -0.584F, -0.155F, -2.524F, -0.584F, -0.155F, -2.524F, -0.886F, -2.67F, 0F, -0.886F, -2.67F); // Muzzle
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(20.413F, -3.267F, -0.59F, 3, 1, 3, 0F, 0F, -0.216F, 0F, -2.524F, -0.216F, 0F, -2.524F, 0F, -2.626F, 0F, 0F, -2.626F, 0F, -0.67F, -0.114F, -2.524F, -0.67F, -0.114F, -2.524F, -0.844F, -2.584F, 0F, -0.844F, -2.584F); // Muzzle
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(20.254F, -3.124F, -0.486F, 2, 2, 5, 0F, 0F, 0F, -0.308F, -1.746F, 0F, -0.308F, -1.746F, 0F, -4.336F, 0F, 0F, -4.336F, 0F, -1.822F, 0F, -1.746F, -1.822F, 0F, -1.746F, -1.822F, -4.028F, 0F, -1.822F, -4.028F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(20.254F, -2.946F, -0.663F, 2, 2, 7, 0F, 0F, 0F, -0.177F, -1.746F, 0F, -0.177F, -1.746F, 0F, -5.851F, 0F, 0F, -5.851F, 0F, -1.692F, 0F, -1.746F, -1.692F, 0F, -1.746F, -1.692F, -5.674F, 0F, -1.692F, -5.674F); // Bore
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(20.254F, -2.638F, -0.663F, 2, 2, 7, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -5.674F, 0F, 0F, -5.674F, 0F, -1.645F, 0F, -1.746F, -1.645F, 0F, -1.746F, -1.645F, -5.674F, 0F, -1.645F, -5.674F); // Bore
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(20.254F, -2.283F, -0.663F, 2, 2, 7, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -5.674F, 0F, 0F, -5.674F, 0F, -1.692F, -0.177F, -1.746F, -1.692F, -0.177F, -1.746F, -1.692F, -5.851F, 0F, -1.692F, -5.851F); // Bore
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(20.254F, -1.975F, -0.486F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -4.028F, 0F, 0F, -4.028F, 0F, -1.822F, -0.308F, -1.746F, -1.822F, -0.308F, -1.746F, -1.822F, -4.336F, 0F, -1.822F, -4.336F); // Bore
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(20.444F, -2.714F, -0.105F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -1.79F, 0F, 0F, -1.79F, 0F, -0.889F, -0.046F, -1.746F, -0.889F, -0.046F, -1.746F, -0.889F, -1.836F, 0F, -0.889F, -1.836F); // Inner barrel
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(20.444F, -2.714F, 0.059F, 2, 1, 2, 0F, 0F, 0F, -0.046F, -1.746F, 0F, -0.046F, -1.746F, -0.148F, -1.805F, 0F, -0.148F, -1.805F, 0F, -0.889F, 0F, -1.746F, -0.889F, 0F, -1.746F, -0.805F, -1.916F, 0F, -0.805F, -1.916F); // Inner barrel
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(20.444F, -2.566F, 0.143F, 2, 1, 2, 0F, 0F, 0F, -0.111F, -1.746F, 0F, -0.111F, -1.746F, -0.211F, -1.889F, 0F, -0.211F, -1.889F, 0F, -0.953F, 0F, -1.746F, -0.953F, 0F, -1.746F, -0.835F, -2F, 0F, -0.835F, -2F); // Inner barrel
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(20.444F, -2.401F, 0.059F, 2, 1, 2, 0F, 0F, -0.046F, -0.195F, -1.746F, -0.046F, -0.195F, -1.746F, -0.195F, -1.954F, 0F, -0.195F, -1.954F, 0F, -1F, -0.084F, -1.746F, -1F, -0.084F, -1.746F, -0.916F, -2F, 0F, -0.916F, -2F); // Inner barrel
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(20.444F, -2.317F, -0.105F, 2, 1, 2, 0F, 0F, -0.111F, -0.21F, -1.746F, -0.111F, -0.21F, -1.746F, -0.111F, -2F, 0F, -0.111F, -2F, 0F, -1F, -0.164F, -1.746F, -1F, -0.164F, -1.746F, -1F, -1.954F, 0F, -1F, -1.954F); // Inner barrel
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(20.444F, -2.401F, -0.254F, 2, 1, 2, 0F, 0F, -0.195F, -0.149F, -1.746F, -0.195F, -0.149F, -1.746F, -0.046F, -2F, 0F, -0.046F, -2F, 0F, -0.916F, -0.195F, -1.746F, -0.916F, -0.195F, -1.746F, -1F, -1.889F, 0F, -1F, -1.889F); // Inner barrel
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(20.444F, -2.566F, -0.254F, 2, 1, 2, 0F, 0F, -0.211F, 0F, -1.746F, -0.211F, 0F, -1.746F, 0F, -2F, 0F, 0F, -2F, 0F, -0.835F, -0.111F, -1.746F, -0.835F, -0.111F, -1.746F, -0.953F, -1.889F, 0F, -0.953F, -1.889F); // Inner barrel
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(20.444F, -2.714F, -0.254F, 2, 1, 2, 0F, 0F, -0.148F, 0F, -1.746F, -0.148F, 0F, -1.746F, 0F, -1.851F, 0F, 0F, -1.851F, 0F, -0.805F, -0.111F, -1.746F, -0.805F, -0.111F, -1.746F, -0.889F, -1.805F, 0F, -0.889F, -1.805F); // Inner barrel
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(17.524F, -3.235F, -0.567F, 15, 3, 6, 0F, 0F, 0F, -0.359F, -12.08F, 0F, -0.359F, -12.08F, 0F, -5.225F, 0F, 0F, -5.225F, 0F, -2.792F, 0F, -12.08F, -2.792F, 0F, -12.08F, -2.792F, -4.866F, 0F, -2.792F, -4.866F); // Barrel shroud
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(17.524F, -3.027F, -0.775F, 15, 3, 8, 0F, 0F, 0F, -0.208F, -12.08F, 0F, -0.208F, -12.08F, 0F, -6.658F, 0F, 0F, -6.658F, 0F, -2.641F, 0F, -12.08F, -2.641F, 0F, -12.08F, -2.641F, -6.45F, 0F, -2.641F, -6.45F); // Barrel shroud
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(17.524F, -2.668F, -0.775F, 15, 3, 8, 0F, 0F, 0F, 0F, -12.08F, 0F, 0F, -12.08F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -2.585F, 0F, -12.08F, -2.585F, 0F, -12.08F, -2.585F, -6.45F, 0F, -2.585F, -6.45F); // Barrel shroud
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(17.524F, -2.253F, -0.775F, 15, 3, 8, 0F, 0F, 0F, 0F, -12.08F, 0F, 0F, -12.08F, 0F, -6.45F, 0F, 0F, -6.45F, 0F, -2.64F, -0.208F, -12.08F, -2.64F, -0.208F, -12.08F, -2.64F, -6.658F, 0F, -2.64F, -6.658F); // Barrel shroud
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(17.524F, -1.893F, -0.567F, 15, 3, 6, 0F, 0F, 0F, 0F, -12.08F, 0F, 0F, -12.08F, 0F, -4.866F, 0F, 0F, -4.866F, 0F, -2.793F, -0.359F, -12.08F, -2.793F, -0.359F, -12.08F, -2.793F, -5.225F, 0F, -2.793F, -5.225F); // Barrel shroud
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(16.73F, -3.397F, -0.674F, 5, 3, 7, 0F, 0F, 0F, -0.427F, -4.174F, -0.162F, -0.466F, -4.174F, -0.162F, -6.118F, 0F, 0F, -6.079F, 0F, -2.753F, 0F, -4.174F, -2.63F, -0.107F, -4.174F, -2.63F, -5.759F, 0F, -2.753F, -5.652F); // Barrel shroud
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(16.73F, -3.15F, -0.921F, 5, 3, 10, 0F, 0F, 0F, -0.247F, -4.174F, -0.123F, -0.354F, -4.174F, -0.123F, -8.512F, 0F, 0F, -8.405F, 0F, -2.573F, 0F, -4.174F, -2.518F, -0.146F, -4.174F, -2.518F, -8.304F, 0F, -2.573F, -8.158F); // Barrel shroud
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(16.73F, -2.723F, -0.921F, 5, 3, 10, 0F, 0F, 0F, 0F, -4.174F, -0.055F, -0.146F, -4.174F, -0.055F, -8.304F, 0F, 0F, -8.158F, 0F, -2.507F, 0F, -4.174F, -2.53F, -0.146F, -4.174F, -2.53F, -8.304F, 0F, -2.507F, -8.158F); // Barrel shroud
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(16.73F, -2.253F, -0.921F, 5, 3, 10, 0F, 0F, -0.023F, 0F, -4.174F, 0F, -0.146F, -4.174F, 0F, -8.304F, 0F, -0.023F, -8.158F, 0F, -2.549F, -0.247F, -4.174F, -2.64F, -0.354F, -4.174F, -2.64F, -8.512F, 0F, -2.549F, -8.405F); // Barrel shroud
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(16.73F, -1.893F, -0.674F, 5, 3, 7, 0F, 0F, -0.091F, 0F, -4.174F, 0F, -0.107F, -4.174F, 0F, -5.759F, 0F, -0.091F, -5.652F, 0F, -2.663F, -0.427F, -4.174F, -2.793F, -0.466F, -4.174F, -2.793F, -6.118F, 0F, -2.663F, -6.079F); // Barrel shroud
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(16.286F, -3.448F, -0.711F, 3, 3, 8, 0F, 0F, 0F, -0.451F, -2.524F, 0F, -0.451F, -2.524F, 0F, -7.029F, 0F, 0F, -7.029F, 0F, -2.739F, 0F, -2.524F, -2.739F, 0F, -2.524F, -2.739F, -6.578F, 0F, -2.739F, -6.578F); // Shroud band
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(16.286F, -3.187F, -0.971F, 3, 3, 10, 0F, 0F, 0F, -0.26F, -2.524F, 0F, -0.26F, -2.524F, 0F, -8.318F, 0F, 0F, -8.318F, 0F, -2.549F, 0F, -2.524F, -2.549F, 0F, -2.524F, -2.549F, -8.058F, 0F, -2.549F, -8.058F); // Shroud band
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(16.286F, -2.736F, -0.971F, 3, 3, 10, 0F, 0F, 0F, 0F, -2.524F, 0F, 0F, -2.524F, 0F, -8.058F, 0F, 0F, -8.058F, 0F, -2.48F, 0F, -2.524F, -2.48F, 0F, -2.524F, -2.48F, -8.058F, 0F, -2.48F, -8.058F); // Shroud band
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(16.286F, -2.216F, -0.971F, 3, 3, 10, 0F, 0F, 0F, 0F, -2.524F, 0F, 0F, -2.524F, 0F, -8.058F, 0F, 0F, -8.058F, 0F, -2.549F, -0.26F, -2.524F, -2.549F, -0.26F, -2.524F, -2.549F, -8.318F, 0F, -2.549F, -8.318F); // Shroud band
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(16.286F, -1.765F, -0.711F, 3, 3, 8, 0F, 0F, 0F, 0F, -2.524F, 0F, 0F, -2.524F, 0F, -6.578F, 0F, 0F, -6.578F, 0F, -2.74F, -0.451F, -2.524F, -2.74F, -0.451F, -2.524F, -2.74F, -7.029F, 0F, -2.74F, -7.029F); // Shroud band
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(16.317F, -3.905F, -0.108F, 1, 3, 2, 0F, 0F, -0.064F, 0F, -0.936F, 0F, 0F, -0.936F, 0F, -1.784F, 0F, -0.064F, -1.784F, 0F, -2.46F, 0F, -0.936F, -2.46F, 0F, -0.936F, -2.46F, -1.784F, 0F, -2.46F, -1.784F); // Front sight
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(16.381F, -3.905F, -0.108F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -1.784F, 0F, 0F, -1.784F, 0F, -2.46F, 0F, -1.746F, -2.46F, 0F, -1.746F, -2.46F, -1.784F, 0F, -2.46F, -1.784F); // Front sight
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(16.635F, -3.905F, -0.108F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.937F, -0.064F, 0F, -0.937F, -0.064F, -1.784F, 0F, 0F, -1.784F, 0F, -2.46F, 0F, -0.937F, -2.46F, 0F, -0.937F, -2.46F, -1.784F, 0F, -2.46F, -1.784F); // Front sight
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(10.413F, -3.39F, -0.669F, 30, 3, 7, 0F, 0F, 0F, -0.424F, -24.096F, 0F, -0.424F, -24.096F, 0F, -6.086F, 0F, 0F, -6.086F, 0F, -2.755F, 0F, -24.096F, -2.755F, 0F, -24.096F, -2.755F, -5.662F, 0F, -2.755F, -5.662F); // Barrel shroud
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(10.413F, -3.145F, -0.914F, 30, 3, 10, 0F, 0F, 0F, -0.245F, -24.096F, 0F, -0.245F, -24.096F, 0F, -8.417F, 0F, 0F, -8.417F, 0F, -2.576F, 0F, -24.096F, -2.576F, 0F, -24.096F, -2.576F, -8.172F, 0F, -2.576F, -8.172F); // Barrel shroud
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(10.413F, -2.721F, -0.914F, 30, 3, 10, 0F, 0F, 0F, 0F, -24.096F, 0F, 0F, -24.096F, 0F, -8.172F, 0F, 0F, -8.172F, 0F, -2.51F, 0F, -24.096F, -2.51F, 0F, -24.096F, -2.51F, -8.172F, 0F, -2.51F, -8.172F); // Barrel shroud
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(10.413F, -2.231F, -0.914F, 30, 3, 10, 0F, 0F, 0F, 0F, -24.096F, 0F, 0F, -24.096F, 0F, -8.172F, 0F, 0F, -8.172F, 0F, -2.576F, -0.245F, -24.096F, -2.576F, -0.245F, -24.096F, -2.576F, -8.417F, 0F, -2.576F, -8.417F); // Barrel shroud
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(10.413F, -1.807F, -0.669F, 30, 3, 7, 0F, 0F, 0F, 0F, -24.096F, 0F, 0F, -24.096F, 0F, -5.662F, 0F, 0F, -5.662F, 0F, -2.755F, -0.424F, -24.096F, -2.755F, -0.424F, -24.096F, -2.755F, -6.086F, 0F, -2.755F, -6.086F); // Barrel shroud
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(7.048F, -3.365F, -0.651F, 18, 3, 7, 0F, 0F, 0F, -0.413F, -14.572F, 0F, -0.413F, -14.572F, 0F, -6.111F, 0F, 0F, -6.111F, 0F, -2.762F, 0F, -14.572F, -2.762F, 0F, -14.572F, -2.762F, -5.698F, 0F, -2.762F, -5.698F); // Radiator
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(7.048F, -3.127F, -0.889F, 18, 3, 9, 0F, 0F, 0F, -0.238F, -14.572F, 0F, -0.238F, -14.572F, 0F, -7.46F, 0F, 0F, -7.46F, 0F, -2.587F, 0F, -14.572F, -2.587F, 0F, -14.572F, -2.587F, -7.222F, 0F, -2.587F, -7.222F); // Radiator
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(7.048F, -2.714F, -0.889F, 18, 3, 9, 0F, 0F, 0F, 0F, -14.572F, 0F, 0F, -14.572F, 0F, -7.222F, 0F, 0F, -7.222F, 0F, -2.524F, 0F, -14.572F, -2.524F, 0F, -14.572F, -2.524F, -7.222F, 0F, -2.524F, -7.222F); // Radiator
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(7.048F, -2.238F, -0.889F, 18, 3, 9, 0F, 0F, 0F, 0F, -14.572F, 0F, 0F, -14.572F, 0F, -7.222F, 0F, 0F, -7.222F, 0F, -2.587F, -0.238F, -14.572F, -2.587F, -0.238F, -14.572F, -2.587F, -7.46F, 0F, -2.587F, -7.46F); // Radiator
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(7.048F, -1.825F, -0.651F, 18, 3, 7, 0F, 0F, 0F, 0F, -14.572F, 0F, 0F, -14.572F, 0F, -5.698F, 0F, 0F, -5.698F, 0F, -2.762F, -0.413F, -14.572F, -2.762F, -0.413F, -14.572F, -2.762F, -6.111F, 0F, -2.762F, -6.111F); // Radiator
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(7.095F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.847F, 0F, -0.486F, -0.847F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.847F, -2.719F, 0F, -0.847F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(7.095F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.847F, 0F, -0.281F, -0.847F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.847F, -2.514F, 0F, -0.847F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(7.095F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.847F, -2.438F, 0F, -0.847F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(7.095F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.847F, -2.514F, -0.281F, -0.847F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(7.095F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.847F, -2.72F, -0.486F, -0.847F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(7.356F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(7.356F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(7.356F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(7.356F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(7.356F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(7.616F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(7.616F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(7.616F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(7.616F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(7.616F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(7.876F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.847F, 0F, -0.486F, -0.847F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.847F, -2.719F, 0F, -0.847F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(7.876F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.847F, 0F, -0.281F, -0.847F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.847F, -2.514F, 0F, -0.847F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(7.876F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.847F, -2.438F, 0F, -0.847F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(7.876F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.847F, -2.514F, -0.281F, -0.847F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(7.876F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.847F, -2.72F, -0.486F, -0.847F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(8.137F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(8.137F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(8.137F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(8.137F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(8.137F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(8.397F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(8.397F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(8.397F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(8.397F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(8.397F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(8.657F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.847F, 0F, -0.486F, -0.847F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.847F, -2.719F, 0F, -0.847F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(8.657F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.847F, 0F, -0.281F, -0.847F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.847F, -2.514F, 0F, -0.847F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(8.657F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.847F, -2.438F, 0F, -0.847F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(8.657F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.847F, -2.514F, -0.281F, -0.847F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(8.657F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.847F, -2.72F, -0.486F, -0.847F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(8.917F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.847F, 0F, -0.486F, -0.847F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.847F, -2.719F, 0F, -0.847F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(8.917F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.847F, 0F, -0.281F, -0.847F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.847F, -2.514F, 0F, -0.847F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(8.917F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.847F, -2.438F, 0F, -0.847F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(8.917F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.847F, -2.514F, -0.281F, -0.847F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(8.917F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.847F, -2.72F, -0.486F, -0.847F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(9.178F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(9.178F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(9.178F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(9.178F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(9.178F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(9.438F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(9.438F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(9.438F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(9.438F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(9.438F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(9.698F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.847F, 0F, -0.486F, -0.847F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.847F, -2.719F, 0F, -0.847F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(9.698F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.847F, 0F, -0.281F, -0.847F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.847F, -2.514F, 0F, -0.847F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(9.698F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.847F, -2.438F, 0F, -0.847F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(9.698F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.847F, -2.514F, -0.281F, -0.847F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(9.698F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.847F, 0F, 0F, -0.847F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.847F, -2.72F, -0.486F, -0.847F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(9.959F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(9.959F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(9.959F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(9.959F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(9.959F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(10.219F, -3.524F, -0.767F, 1, 3, 8, 0F, 0F, 0F, -0.486F, -0.848F, 0F, -0.486F, -0.848F, 0F, -6.952F, 0F, 0F, -6.952F, 0F, -2.719F, 0F, -0.848F, -2.719F, 0F, -0.848F, -2.719F, -6.466F, 0F, -2.719F, -6.466F); // Radiator fin
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(10.219F, -3.243F, -1.048F, 1, 3, 11, 0F, 0F, 0F, -0.281F, -0.848F, 0F, -0.281F, -0.848F, 0F, -9.185F, 0F, 0F, -9.185F, 0F, -2.514F, 0F, -0.848F, -2.514F, 0F, -0.848F, -2.514F, -8.904F, 0F, -2.514F, -8.904F); // Radiator fin
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(10.219F, -2.757F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.438F, 0F, -0.848F, -2.438F, 0F, -0.848F, -2.438F, -8.904F, 0F, -2.438F, -8.904F); // Radiator fin
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(10.219F, -2.195F, -1.048F, 1, 3, 11, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -8.904F, 0F, 0F, -8.904F, 0F, -2.514F, -0.281F, -0.848F, -2.514F, -0.281F, -0.848F, -2.514F, -9.185F, 0F, -2.514F, -9.185F); // Radiator fin
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(10.219F, -1.709F, -0.767F, 1, 3, 8, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -6.466F, 0F, 0F, -6.466F, 0F, -2.72F, -0.486F, -0.848F, -2.72F, -0.486F, -0.848F, -2.72F, -6.952F, 0F, -2.72F, -6.952F); // Radiator fin
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(6.54F, -3.397F, -0.674F, 3, 3, 7, 0F, 0F, 0F, -0.427F, -2.461F, 0F, -0.427F, -2.461F, 0F, -6.079F, 0F, 0F, -6.079F, 0F, -2.753F, 0F, -2.461F, -2.753F, 0F, -2.461F, -2.753F, -5.652F, 0F, -2.753F, -5.652F); // Shroud collar
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(6.54F, -3.15F, -0.921F, 3, 3, 10, 0F, 0F, 0F, -0.247F, -2.461F, 0F, -0.247F, -2.461F, 0F, -8.405F, 0F, 0F, -8.405F, 0F, -2.573F, 0F, -2.461F, -2.573F, 0F, -2.461F, -2.573F, -8.158F, 0F, -2.573F, -8.158F); // Shroud collar
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(6.54F, -2.723F, -0.921F, 3, 3, 10, 0F, 0F, 0F, 0F, -2.461F, 0F, 0F, -2.461F, 0F, -8.158F, 0F, 0F, -8.158F, 0F, -2.507F, 0F, -2.461F, -2.507F, 0F, -2.461F, -2.507F, -8.158F, 0F, -2.507F, -8.158F); // Shroud collar
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(6.54F, -2.23F, -0.921F, 3, 3, 10, 0F, 0F, 0F, 0F, -2.461F, 0F, 0F, -2.461F, 0F, -8.158F, 0F, 0F, -8.158F, 0F, -2.572F, -0.247F, -2.461F, -2.572F, -0.247F, -2.461F, -2.572F, -8.405F, 0F, -2.572F, -8.405F); // Shroud collar
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(6.54F, -1.802F, -0.674F, 3, 3, 7, 0F, 0F, 0F, 0F, -2.461F, 0F, 0F, -2.461F, 0F, -5.652F, 0F, 0F, -5.652F, 0F, -2.754F, -0.427F, -2.461F, -2.754F, -0.427F, -2.461F, -2.754F, -6.079F, 0F, -2.754F, -6.079F); // Shroud collar
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(6.127F, -3.46F, -0.72F, 3, 3, 8, 0F, 0F, 0F, -0.456F, -2.556F, 0F, -0.456F, -2.556F, 0F, -7.016F, 0F, 0F, -7.016F, 0F, -2.737F, 0F, -2.556F, -2.737F, 0F, -2.556F, -2.737F, -6.56F, 0F, -2.737F, -6.56F); // Shroud collar
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(6.127F, -3.197F, -0.984F, 3, 3, 10, 0F, 0F, 0F, -0.264F, -2.556F, 0F, -0.264F, -2.556F, 0F, -8.296F, 0F, 0F, -8.296F, 0F, -2.543F, 0F, -2.556F, -2.543F, 0F, -2.556F, -2.543F, -8.032F, 0F, -2.543F, -8.032F); // Shroud collar
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(6.127F, -2.74F, -0.984F, 3, 3, 10, 0F, 0F, 0F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -8.032F, 0F, 0F, -8.032F, 0F, -2.472F, 0F, -2.556F, -2.472F, 0F, -2.556F, -2.472F, -8.032F, 0F, -2.472F, -8.032F); // Shroud collar
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(6.127F, -2.212F, -0.984F, 3, 3, 10, 0F, 0F, 0F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -8.032F, 0F, 0F, -8.032F, 0F, -2.544F, -0.264F, -2.556F, -2.544F, -0.264F, -2.556F, -2.544F, -8.296F, 0F, -2.544F, -8.296F); // Shroud collar
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(6.127F, -1.756F, -0.72F, 3, 3, 8, 0F, 0F, 0F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -6.56F, 0F, 0F, -6.56F, 0F, -2.736F, -0.456F, -2.556F, -2.736F, -0.456F, -2.556F, -2.736F, -7.016F, 0F, -2.736F, -7.016F); // Shroud collar
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(6.032F, -3.333F, -0.627F, 1, 3, 7, 0F, 0F, 0F, -0.397F, -0.873F, 0F, -0.397F, -0.873F, 0F, -6.143F, 0F, 0F, -6.143F, 0F, -2.771F, 0F, -0.873F, -2.771F, 0F, -0.873F, -2.771F, -5.746F, 0F, -2.771F, -5.746F); // Shroud collar
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(6.032F, -3.104F, -0.857F, 1, 3, 9, 0F, 0F, 0F, -0.23F, -0.873F, 0F, -0.23F, -0.873F, 0F, -7.516F, 0F, 0F, -7.516F, 0F, -2.602F, 0F, -0.873F, -2.602F, 0F, -0.873F, -2.602F, -7.286F, 0F, -2.602F, -7.286F); // Shroud collar
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(6.032F, -2.706F, -0.857F, 1, 3, 9, 0F, 0F, 0F, 0F, -0.873F, 0F, 0F, -0.873F, 0F, -7.286F, 0F, 0F, -7.286F, 0F, -2.541F, 0F, -0.873F, -2.541F, 0F, -0.873F, -2.541F, -7.286F, 0F, -2.541F, -7.286F); // Shroud collar
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(6.032F, -2.247F, -0.857F, 1, 3, 9, 0F, 0F, 0F, 0F, -0.873F, 0F, 0F, -0.873F, 0F, -7.286F, 0F, 0F, -7.286F, 0F, -2.602F, -0.23F, -0.873F, -2.602F, -0.23F, -0.873F, -2.602F, -7.516F, 0F, -2.602F, -7.516F); // Shroud collar
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(6.032F, -1.849F, -0.627F, 1, 3, 7, 0F, 0F, 0F, 0F, -0.873F, 0F, 0F, -0.873F, 0F, -5.746F, 0F, 0F, -5.746F, 0F, -2.77F, -0.397F, -0.873F, -2.77F, -0.397F, -0.873F, -2.77F, -6.143F, 0F, -2.77F, -6.143F); // Shroud collar
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(13.27F, -1.587F, -0.127F, 14, 1, 2, 0F, 0F, 0F, 0F, -11.207F, 0F, 0F, -11.207F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -0.873F, 0F, -11.207F, -0.873F, 0F, -11.207F, -0.873F, -1.746F, 0F, -0.873F, -1.746F); // Bipod rail
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(13.225F, -1.537F, -0.108F, 2, 1, 2, 0F, -0.082F, 0F, 0F, -1.802F, 0F, 0F, -1.802F, 0F, -1.784F, -0.082F, 0F, -1.784F, 0F, -0.918F, 0F, -1.72F, -0.918F, 0F, -1.72F, -0.918F, -1.784F, 0F, -0.918F, -1.784F); // Bipod rail
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(13.225F, -1.455F, -0.108F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.72F, 0F, 0F, -1.72F, 0F, -1.784F, 0F, 0F, -1.784F, 0F, -0.884F, 0F, -1.72F, -0.884F, 0F, -1.72F, -0.884F, -1.784F, 0F, -0.884F, -1.784F); // Bipod rail
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(13.225F, -1.339F, -0.108F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.72F, 0F, 0F, -1.72F, 0F, -1.784F, 0F, 0F, -1.784F, -0.082F, -0.918F, 0F, -1.802F, -0.918F, 0F, -1.802F, -0.918F, -1.784F, -0.082F, -0.918F, -1.784F); // Bipod rail
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(15.492F, -1.524F, -0.146F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.778F, 0F, 0F, -1.778F, 0F, -1.708F, 0F, 0F, -1.708F, 0F, -1.905F, 0F, -1.778F, -1.746F, 0F, -1.778F, -1.746F, -1.708F, 0F, -1.905F, -1.708F); // Bipod rail
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(15.714F, -1.524F, -0.146F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.619F, 0F, 0F, -1.619F, 0F, -1.708F, 0F, 0F, -1.708F, 0F, -1.746F, 0F, -1.619F, -1.746F, 0F, -1.619F, -1.746F, -1.708F, 0F, -1.746F, -1.708F); // Bipod rail
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(4.635F, -2.667F, -0.243F, 8, 1, 3, 0F, 0F, 0F, -0.15F, -6.508F, 0F, -0.15F, -6.508F, 0F, -2.664F, 0F, 0F, -2.664F, 0F, -0.891F, 0F, -6.508F, -0.891F, 0F, -6.508F, -0.891F, -2.514F, 0F, -0.891F, -2.514F); // Inner barrel
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(4.635F, -2.558F, -0.3F, 8, 1, 3, 0F, 0F, 0F, -0.057F, -6.508F, 0F, -0.057F, -6.508F, 0F, -2.457F, 0F, 0F, -2.457F, 0F, -0.823F, 0F, -6.508F, -0.823F, 0F, -6.508F, -0.823F, -2.4F, 0F, -0.823F, -2.4F); // Inner barrel
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(4.635F, -2.381F, -0.3F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.823F, -0.057F, -6.508F, -0.823F, -0.057F, -6.508F, -0.823F, -2.457F, 0F, -0.823F, -2.457F); // Inner barrel
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(4.635F, -2.204F, -0.243F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -2.514F, 0F, 0F, -2.514F, 0F, -0.891F, -0.15F, -6.508F, -0.891F, -0.15F, -6.508F, -0.891F, -2.664F, 0F, -0.891F, -2.664F); // Inner barrel
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(4.635F, -2.857F, -0.127F, 8, 1, 2, 0F, 0F, 0F, -0.074F, -6.508F, 0F, -0.074F, -6.508F, 0F, -1.82F, 0F, 0F, -1.82F, 0F, -0.926F, 0F, -6.508F, -0.926F, 0F, -6.508F, -0.926F, -1.746F, 0F, -0.926F, -1.746F); // Gas rod
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(4.635F, -2.783F, -0.127F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -0.895F, 0F, -6.508F, -0.895F, 0F, -6.508F, -0.895F, -1.746F, 0F, -0.895F, -1.746F); // Gas rod
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(4.635F, -2.678F, -0.127F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -0.925F, -0.074F, -6.508F, -0.925F, -0.074F, -6.508F, -0.925F, -1.82F, 0F, -0.925F, -1.82F); // Gas rod
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(4.635F, -2.686F, -0.463F, 8, 1, 2, 0F, 0F, 0F, -0.066F, -6.508F, 0F, -0.066F, -6.508F, 0F, -1.839F, 0F, 0F, -1.839F, 0F, -0.933F, 0F, -6.508F, -0.933F, 0F, -6.508F, -0.933F, -1.772F, 0F, -0.933F, -1.772F); // Gas rod
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(4.635F, -2.619F, -0.463F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.905F, 0F, -6.508F, -0.905F, 0F, -6.508F, -0.905F, -1.772F, 0F, -0.905F, -1.772F); // Gas rod
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(4.635F, -2.524F, -0.463F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.933F, -0.066F, -6.508F, -0.933F, -0.066F, -6.508F, -0.933F, -1.839F, 0F, -0.933F, -1.839F); // Gas rod
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(4.635F, -2.4F, -0.463F, 8, 1, 2, 0F, 0F, 0F, -0.066F, -6.508F, 0F, -0.066F, -6.508F, 0F, -1.839F, 0F, 0F, -1.839F, 0F, -0.933F, 0F, -6.508F, -0.933F, 0F, -6.508F, -0.933F, -1.772F, 0F, -0.933F, -1.772F); // Gas rod
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(4.635F, -2.333F, -0.463F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.905F, 0F, -6.508F, -0.905F, 0F, -6.508F, -0.905F, -1.772F, 0F, -0.905F, -1.772F); // Gas rod
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(4.635F, -2.238F, -0.463F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.933F, -0.066F, -6.508F, -0.933F, -0.066F, -6.508F, -0.933F, -1.839F, 0F, -0.933F, -1.839F); // Gas rod
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(4.635F, -2.146F, -0.463F, 8, 1, 2, 0F, 0F, 0F, -0.066F, -6.508F, -0.127F, -0.066F, -6.508F, -0.127F, -1.839F, 0F, 0F, -1.839F, 0F, -0.933F, 0F, -6.508F, -0.806F, 0F, -6.508F, -0.806F, -1.772F, 0F, -0.933F, -1.772F); // Gas rod
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(4.635F, -2.079F, -0.463F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, -0.127F, 0F, -6.508F, -0.127F, -1.772F, 0F, 0F, -1.772F, 0F, -0.905F, 0F, -6.508F, -0.778F, 0F, -6.508F, -0.778F, -1.772F, 0F, -0.905F, -1.772F); // Gas rod
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(4.635F, -1.984F, -0.463F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, -0.127F, 0F, -6.508F, -0.127F, -1.772F, 0F, 0F, -1.772F, 0F, -0.933F, -0.066F, -6.508F, -0.806F, -0.066F, -6.508F, -0.806F, -1.839F, 0F, -0.933F, -1.839F); // Gas rod
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(4.635F, -2.686F, 0.235F, 8, 1, 2, 0F, 0F, 0F, -0.067F, -6.508F, 0F, -0.067F, -6.508F, 0F, -1.838F, 0F, 0F, -1.838F, 0F, -0.933F, 0F, -6.508F, -0.933F, 0F, -6.508F, -0.933F, -1.772F, 0F, -0.933F, -1.772F); // Gas rod
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(4.635F, -2.619F, 0.235F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.905F, 0F, -6.508F, -0.905F, 0F, -6.508F, -0.905F, -1.772F, 0F, -0.905F, -1.772F); // Gas rod
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(4.635F, -2.524F, 0.235F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.933F, -0.067F, -6.508F, -0.933F, -0.067F, -6.508F, -0.933F, -1.838F, 0F, -0.933F, -1.838F); // Gas rod
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(4.635F, -2.4F, 0.235F, 8, 1, 2, 0F, 0F, 0F, -0.067F, -6.508F, 0F, -0.067F, -6.508F, 0F, -1.838F, 0F, 0F, -1.838F, 0F, -0.933F, 0F, -6.508F, -0.933F, 0F, -6.508F, -0.933F, -1.772F, 0F, -0.933F, -1.772F); // Gas rod
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(4.635F, -2.333F, 0.235F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.905F, 0F, -6.508F, -0.905F, 0F, -6.508F, -0.905F, -1.772F, 0F, -0.905F, -1.772F); // Gas rod
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(4.635F, -2.238F, 0.235F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, 0F, 0F, -6.508F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -0.933F, -0.067F, -6.508F, -0.933F, -0.067F, -6.508F, -0.933F, -1.838F, 0F, -0.933F, -1.838F); // Gas rod
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(4.635F, -2.146F, 0.235F, 8, 1, 2, 0F, 0F, 0F, -0.067F, -6.508F, -0.127F, -0.067F, -6.508F, -0.127F, -1.838F, 0F, 0F, -1.838F, 0F, -0.933F, 0F, -6.508F, -0.806F, 0F, -6.508F, -0.806F, -1.772F, 0F, -0.933F, -1.772F); // Gas rod
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(4.635F, -2.079F, 0.235F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, -0.127F, 0F, -6.508F, -0.127F, -1.772F, 0F, 0F, -1.772F, 0F, -0.905F, 0F, -6.508F, -0.778F, 0F, -6.508F, -0.778F, -1.772F, 0F, -0.905F, -1.772F); // Gas rod
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(4.635F, -1.984F, 0.235F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.508F, -0.127F, 0F, -6.508F, -0.127F, -1.772F, 0F, 0F, -1.772F, 0F, -0.933F, -0.067F, -6.508F, -0.806F, -0.067F, -6.508F, -0.806F, -1.838F, 0F, -0.933F, -1.838F); // Gas rod
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(4.635F, -1.714F, -0.317F, 8, 1, 4, 0F, 0F, 0F, 0F, -6.508F, -0.095F, 0F, -6.508F, -0.095F, -3.366F, 0F, 0F, -3.366F, 0F, -0.81F, 0F, -6.508F, -0.778F, 0F, -6.508F, -0.778F, -3.366F, 0F, -0.81F, -3.366F); // Lower strut
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(-2F, -3.048F, -0.444F, 1, 1, 5, 0F, -0.127F, 0F, -0.063F, -0.873F, -0.08F, 0F, -0.873F, -0.08F, -4.112F, -0.127F, 0F, -4.175F, 0F, -0.873F, -0.063F, -1F, -0.793F, 0F, -1F, -0.793F, -4.112F, 0F, -0.873F, -4.175F); // Receiver end
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(-2F, -2.968F, -0.444F, 1, 8, 5, 0F, 0F, -0.127F, 0F, -0.873F, 0F, 0F, -0.873F, 0F, -4.112F, 0F, -0.127F, -4.112F, 0F, -6.603F, 0F, -0.873F, -6.572F, 0F, -0.873F, -6.572F, -4.112F, 0F, -6.603F, -4.112F); // Receiver end
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(-2F, -1.571F, -0.444F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.873F, -0.031F, 0F, -0.873F, -0.031F, -4.112F, 0F, 0F, -4.112F, 0F, -0.921F, -0.063F, -0.873F, -0.889F, -0.063F, -0.873F, -0.889F, -4.175F, 0F, -0.921F, -4.175F); // Receiver end
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(-1.873F, -3.048F, -0.444F, 3, 1, 5, 0F, 0F, 0F, -0.063F, -2.492F, 0F, -0.063F, -2.492F, 0F, -4.175F, 0F, 0F, -4.175F, 0F, -0.92F, 0F, -2.492F, -0.92F, 0F, -2.492F, -0.92F, -4.112F, 0F, -0.92F, -4.112F); // Receiver end
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(-1.873F, -2.968F, -0.444F, 3, 8, 5, 0F, 0F, 0F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -4.112F, 0F, 0F, -4.112F, 0F, -6.572F, 0F, -2.492F, -6.572F, 0F, -2.492F, -6.572F, -4.112F, 0F, -6.572F, -4.112F); // Receiver end
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(-1.873F, -1.54F, -0.444F, 3, 1, 5, 0F, 0F, 0F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -4.112F, 0F, 0F, -4.112F, 0F, -0.92F, -0.063F, -2.492F, -0.92F, -0.063F, -2.492F, -0.92F, -4.175F, 0F, -0.92F, -4.175F); // Receiver end
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(-1.397F, -3.016F, -0.413F, 17, 1, 5, 0F, 0F, 0F, -0.076F, -13.762F, 0F, -0.076F, -13.762F, 0F, -4.25F, 0F, 0F, -4.25F, 0F, -0.905F, 0F, -13.762F, -0.905F, 0F, -13.762F, -0.905F, -4.174F, 0F, -0.905F, -4.174F); // Receiver
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(-1.397F, -2.921F, -0.413F, 17, 5, 5, 0F, 0F, 0F, 0F, -13.762F, 0F, 0F, -13.762F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -4.079F, 0F, -13.762F, -4.079F, 0F, -13.762F, -4.079F, -4.174F, 0F, -4.079F, -4.174F); // Receiver
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(-1.397F, -2F, -0.413F, 17, 1, 5, 0F, 0F, 0F, 0F, -13.762F, 0F, 0F, -13.762F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -0.905F, -0.076F, -13.762F, -0.905F, -0.076F, -13.762F, -0.905F, -4.25F, 0F, -0.905F, -4.25F); // Receiver
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(1.841F, -3.016F, -0.413F, 1, 3, 5, 0F, 0F, -0.095F, 0F, -1F, 0F, -0.076F, -1F, 0F, -4.25F, 0F, -0.095F, -4.174F, -0.508F, -2.778F, 0F, -0.492F, -2.873F, -0.076F, -0.492F, -2.873F, -4.25F, -0.508F, -2.778F, -4.174F); // Receiver
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(1.841F, -2.921F, -0.413F, 3, 5, 5, 0F, 0F, 0F, 0F, -2.492F, -0.127F, 0F, -2.492F, -0.127F, -4.174F, 0F, 0F, -4.174F, 0F, -4.079F, 0F, -2.492F, -4.079F, 0F, -2.492F, -4.079F, -4.174F, 0F, -4.079F, -4.174F); // Receiver
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(1.841F, -2F, -0.413F, 3, 1, 5, 0F, 0F, 0F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -0.905F, -0.076F, -2.492F, -0.905F, -0.076F, -2.492F, -0.905F, -4.25F, 0F, -0.905F, -4.25F); // Receiver
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(2.349F, -2.889F, -0.413F, 12, 1, 5, 0F, 0F, 0F, -0.076F, -9.651F, 0F, -0.076F, -9.651F, 0F, -4.25F, 0F, 0F, -4.25F, 0F, -0.905F, 0F, -9.651F, -0.905F, 0F, -9.651F, -0.905F, -4.174F, 0F, -0.905F, -4.174F); // Receiver
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(2.349F, -2.794F, -0.413F, 12, 4, 5, 0F, 0F, 0F, 0F, -9.651F, 0F, 0F, -9.651F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -3.206F, 0F, -9.651F, -3.206F, 0F, -9.651F, -3.206F, -4.174F, 0F, -3.206F, -4.174F); // Receiver
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(2.349F, -2F, -0.413F, 12, 1, 5, 0F, 0F, 0F, 0F, -9.651F, 0F, 0F, -9.651F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -0.905F, -0.076F, -9.651F, -0.905F, -0.076F, -9.651F, -0.905F, -4.25F, 0F, -0.905F, -4.25F); // Receiver
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(1.587F, -2.556F, -0.444F, 1, 1, 5, 0F, 0F, -0.048F, -0.05F, -0.904F, 0F, -0.05F, -0.904F, 0F, -4.162F, 0F, -0.048F, -4.162F, 0F, -0.888F, 0F, -0.904F, -0.936F, 0F, -0.904F, -0.936F, -4.112F, 0F, -0.888F, -4.112F); // Ejection cover
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(1.587F, -2.492F, -0.444F, 1, 2, 5, 0F, 0F, -0.048F, 0F, -0.904F, 0F, 0F, -0.904F, 0F, -4.112F, 0F, -0.048F, -4.112F, 0F, -1.825F, 0F, -0.904F, -1.778F, 0F, -0.904F, -1.778F, -4.112F, 0F, -1.825F, -4.112F); // Ejection cover
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(1.587F, -2.317F, -0.444F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.904F, -0.047F, 0F, -0.904F, -0.047F, -4.112F, 0F, 0F, -4.112F, 0F, -0.937F, -0.05F, -0.904F, -0.889F, -0.05F, -0.904F, -0.889F, -4.162F, 0F, -0.937F, -4.162F); // Ejection cover
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(1.683F, -2.556F, -0.444F, 8, 1, 5, 0F, 0F, 0F, -0.05F, -6.445F, 0F, -0.05F, -6.445F, 0F, -4.162F, 0F, 0F, -4.162F, 0F, -0.936F, 0F, -6.445F, -0.936F, 0F, -6.445F, -0.936F, -4.112F, 0F, -0.936F, -4.112F); // Ejection cover
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(1.683F, -2.492F, -0.444F, 8, 2, 5, 0F, 0F, 0F, 0F, -6.445F, 0F, 0F, -6.445F, 0F, -4.112F, 0F, 0F, -4.112F, 0F, -1.778F, 0F, -6.445F, -1.778F, 0F, -6.445F, -1.778F, -4.112F, 0F, -1.778F, -4.112F); // Ejection cover
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(1.683F, -2.27F, -0.444F, 8, 1, 5, 0F, 0F, 0F, 0F, -6.445F, 0F, 0F, -6.445F, 0F, -4.112F, 0F, 0F, -4.112F, 0F, -0.936F, -0.05F, -6.445F, -0.936F, -0.05F, -6.445F, -0.936F, -4.162F, 0F, -0.936F, -4.162F); // Ejection cover
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(3.238F, -2.556F, -0.444F, 1, 1, 5, 0F, 0F, 0F, -0.05F, -0.873F, -0.048F, -0.05F, -0.873F, -0.048F, -4.162F, 0F, 0F, -4.162F, 0F, -0.936F, 0F, -0.873F, -0.888F, 0F, -0.873F, -0.888F, -4.112F, 0F, -0.936F, -4.112F); // Ejection cover
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(3.238F, -2.492F, -0.444F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.873F, -0.048F, 0F, -0.873F, -0.048F, -4.112F, 0F, 0F, -4.112F, 0F, -1.778F, 0F, -0.873F, -1.825F, 0F, -0.873F, -1.825F, -4.112F, 0F, -1.778F, -4.112F); // Ejection cover
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(3.238F, -2.317F, -0.444F, 1, 1, 5, 0F, 0F, -0.047F, 0F, -0.873F, 0F, 0F, -0.873F, 0F, -4.112F, 0F, -0.047F, -4.112F, 0F, -0.889F, -0.05F, -0.873F, -0.937F, -0.05F, -0.873F, -0.937F, -4.162F, 0F, -0.889F, -4.162F); // Ejection cover
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(-1.397F, -1.937F, -0.381F, 22, 1, 4, 0F, 0F, 0F, -0.051F, -17.619F, 0F, -0.051F, -17.619F, 0F, -3.289F, 0F, 0F, -3.289F, 0F, -0.936F, 0F, -17.619F, -0.936F, 0F, -17.619F, -0.936F, -3.238F, 0F, -0.936F, -3.238F); // Lower receiver
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(-1.397F, -1.873F, -0.381F, 22, 2, 4, 0F, 0F, 0F, 0F, -17.619F, 0F, 0F, -17.619F, 0F, -3.238F, 0F, 0F, -3.238F, 0F, -1.619F, 0F, -17.619F, -1.619F, 0F, -17.619F, -1.619F, -3.238F, 0F, -1.619F, -3.238F); // Lower receiver
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(-1.397F, -1.492F, -0.381F, 22, 1, 4, 0F, 0F, 0F, 0F, -17.619F, 0F, 0F, -17.619F, 0F, -3.238F, 0F, 0F, -3.238F, 0F, -0.937F, -0.051F, -17.619F, -0.937F, -0.051F, -17.619F, -0.937F, -3.289F, 0F, -0.937F, -3.289F); // Lower receiver
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(2.984F, -1.937F, -0.381F, 9, 1, 4, 0F, 0F, 0F, -0.051F, -7.222F, 0F, -0.051F, -7.222F, 0F, -3.289F, 0F, 0F, -3.289F, 0F, -0.936F, 0F, -7.222F, -0.936F, 0F, -7.222F, -0.936F, -3.238F, 0F, -0.936F, -3.238F); // Lower receiver
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(2.984F, -1.873F, -0.381F, 9, 2, 4, 0F, 0F, 0F, 0F, -7.222F, 0F, 0F, -7.222F, 0F, -3.238F, 0F, 0F, -3.238F, 0F, -1.619F, 0F, -7.222F, -1.651F, 0F, -7.222F, -1.651F, -3.238F, 0F, -1.619F, -3.238F); // Lower receiver
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(2.984F, -1.524F, -0.381F, 9, 1, 4, 0F, 0F, -0.032F, 0F, -7.222F, 0F, 0F, -7.222F, 0F, -3.238F, 0F, -0.032F, -3.238F, 0F, -0.905F, -0.051F, -7.222F, -0.936F, -0.051F, -7.222F, -0.936F, -3.289F, 0F, -0.905F, -3.289F); // Lower receiver
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(-1.46F, -1.46F, -0.286F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.238F, 0F, 0F, -3.238F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -0.905F, 0F, -3.238F, -0.842F, 0F, -3.238F, -0.842F, -2.428F, 0F, -0.905F, -2.428F); // Trigger frame
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(-0.698F, -1.46F, -0.286F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -1.842F, 0F, -2.556F, -1.746F, 0F, -2.556F, -1.746F, -2.428F, 0F, -1.842F, -2.428F); // Trigger frame
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(-0.254F, -1.46F, -0.286F, 14, 2, 3, 0F, 0F, 0F, 0F, -11.27F, 0F, 0F, -11.27F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -1.746F, 0F, -11.27F, -1.778F, 0F, -11.27F, -1.778F, -2.428F, 0F, -1.746F, -2.428F); // Trigger frame
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(-1.857F, -3.508F, -0.222F, 2, 1, 3, 0F, -0.084F, 0F, 0F, -1.798F, 0F, 0F, -1.798F, 0F, -2.556F, -0.084F, 0F, -2.556F, 0F, -0.916F, 0F, -1.714F, -0.916F, 0F, -1.714F, -0.916F, -2.556F, 0F, -0.916F, -2.556F); // Rear sight
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(-1.857F, -3.424F, -0.222F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.714F, 0F, 0F, -1.714F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -0.882F, 0F, -1.714F, -0.882F, 0F, -1.714F, -0.882F, -2.556F, 0F, -0.882F, -2.556F); // Rear sight
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(-1.857F, -3.306F, -0.222F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.714F, 0F, 0F, -1.714F, 0F, -2.556F, 0F, 0F, -2.556F, -0.084F, -0.916F, 0F, -1.798F, -0.916F, 0F, -1.798F, -0.916F, -2.556F, -0.084F, -0.916F, -2.556F); // Rear sight
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(-1.778F, -3.238F, -0.222F, 11, 2, 3, 0F, 0F, 0F, 0F, -8.905F, -0.032F, 0F, -8.905F, -0.032F, -2.556F, 0F, 0F, -2.556F, 0F, -1.746F, 0F, -8.905F, -1.746F, 0F, -8.905F, -1.746F, -2.556F, 0F, -1.746F, -2.556F); // Rear sight base
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(-1.524F, -3.46F, -0.159F, 8, 1, 2, 0F, 0F, 0F, -0.038F, -6.413F, 0F, -0.038F, -6.413F, 0F, -1.72F, 0F, 0F, -1.72F, 0F, -0.953F, 0F, -6.413F, -0.953F, 0F, -6.413F, -0.953F, -1.682F, 0F, -0.953F, -1.682F); // Rear sight leaf
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(-1.524F, -3.413F, -0.159F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.413F, 0F, 0F, -6.413F, 0F, -1.682F, 0F, 0F, -1.682F, 0F, -0.841F, 0F, -6.413F, -0.841F, 0F, -6.413F, -0.841F, -1.682F, 0F, -0.841F, -1.682F); // Rear sight leaf
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(-1.524F, -3.254F, -0.159F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.413F, 0F, 0F, -6.413F, 0F, -1.682F, 0F, 0F, -1.682F, 0F, -0.952F, -0.038F, -6.413F, -0.952F, -0.038F, -6.413F, -0.952F, -1.72F, 0F, -0.952F, -1.72F); // Rear sight leaf
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(0.063F, -3.492F, -0.242F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.809F, 0F, 0F, -0.809F, 0F, -2.516F, 0F, 0F, -2.516F, 0F, -1.683F, 0F, -0.809F, -1.683F, 0F, -0.809F, -1.683F, -2.516F, 0F, -1.683F, -2.516F); // Rear sight
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(0.286F, -3.175F, -0.19F, 5, 1, 2, 0F, 0F, 0F, 0F, -4.08F, 0F, 0F, -4.08F, 0F, -1.62F, 0F, 0F, -1.62F, 0F, -0.809F, 0F, -4.08F, -0.809F, 0F, -4.08F, -0.809F, -1.62F, 0F, -0.809F, -1.62F); // Top cover
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(0.87F, -3.257F, -0.235F, 2, 1, 3, 0F, -0.067F, 0F, 0F, -1.839F, 0F, 0F, -1.839F, 0F, -2.53F, -0.067F, 0F, -2.53F, 0F, -0.933F, 0F, -1.772F, -0.933F, 0F, -1.772F, -0.933F, -2.53F, 0F, -0.933F, -2.53F); // Top cover
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(0.87F, -3.19F, -0.235F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -2.53F, 0F, 0F, -2.53F, 0F, -0.906F, 0F, -1.772F, -0.906F, 0F, -1.772F, -0.906F, -2.53F, 0F, -0.906F, -2.53F); // Top cover
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(0.87F, -3.096F, -0.235F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -2.53F, 0F, 0F, -2.53F, -0.067F, -0.933F, 0F, -1.839F, -0.933F, 0F, -1.839F, -0.933F, -2.53F, -0.067F, -0.933F, -2.53F); // Top cover
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(1.206F, -3.206F, -0.286F, 1, 3, 3, 0F, 0F, 0F, 0F, -0.873F, 0F, 0F, -0.873F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -2.588F, 0F, -0.873F, -2.588F, 0F, -0.873F, -2.588F, -2.428F, 0F, -2.588F, -2.428F); // Cover latch
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(1.46F, -3.206F, -0.222F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.619F, 0F, 0F, -1.619F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -1.746F, 0F, -1.619F, -1.746F, 0F, -1.619F, -1.746F, -2.556F, 0F, -1.746F, -2.556F); // Top cover
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(1.905F, -3.079F, -0.19F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.619F, -0.063F, 0F, -1.619F, -0.063F, -1.62F, 0F, 0F, -1.62F, 0F, -0.81F, 0F, -1.619F, -0.778F, 0F, -1.619F, -0.778F, -1.62F, 0F, -0.81F, -1.62F); // Top cover
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(3.46F, -3.492F, -0.159F, 1, 4, 2, 0F, 0F, -0.095F, 0F, -0.936F, 0F, 0F, -0.936F, 0F, -1.682F, 0F, -0.095F, -1.682F, 0F, -3.365F, 0F, -0.936F, -3.365F, 0F, -0.936F, -3.365F, -1.682F, 0F, -3.365F, -1.682F); // Cocking post
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(3.524F, -3.492F, -0.159F, 2, 4, 2, 0F, 0F, 0F, 0F, -1.714F, 0F, 0F, -1.714F, 0F, -1.682F, 0F, 0F, -1.682F, 0F, -3.365F, 0F, -1.714F, -3.365F, 0F, -1.714F, -3.365F, -1.682F, 0F, -3.365F, -1.682F); // Cocking post
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(3.81F, -3.492F, -0.159F, 1, 4, 2, 0F, 0F, 0F, 0F, -0.937F, -0.095F, 0F, -0.937F, -0.095F, -1.682F, 0F, 0F, -1.682F, 0F, -3.365F, 0F, -0.937F, -3.365F, 0F, -0.937F, -3.365F, -1.682F, 0F, -3.365F, -1.682F); // Cocking post
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(0.677F, -1.31F, -0.159F, 1, 3, 2, 0F, 0F, -0.017F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -1.682F, 0F, -0.017F, -1.682F, -0.066F, -2.555F, 0F, -0.832F, -2.602F, 0F, -0.832F, -2.602F, -1.682F, -0.066F, -2.555F, -1.682F); // Trigger guard
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(0.743F, -0.912F, -0.159F, 1, 2, 2, 0F, 0F, -0.047F, 0F, -0.898F, 0F, 0F, -0.898F, 0F, -1.682F, 0F, -0.047F, -1.682F, -0.254F, -1.714F, 0F, -0.708F, -1.827F, 0F, -0.708F, -1.827F, -1.682F, -0.254F, -1.714F, -1.682F); // Trigger guard
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(0.997F, -0.739F, -0.159F, 3, 1, 2, 0F, -0.038F, 0F, 0F, -2.552F, -0.018F, 0F, -2.552F, -0.018F, -1.682F, -0.038F, 0F, -1.682F, 0F, -0.887F, 0F, -2.521F, -0.873F, 0F, -2.521F, -0.873F, -1.682F, 0F, -0.887F, -1.682F); // Trigger guard
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(1.445F, -0.924F, -0.159F, 1, 2, 2, 0F, -0.258F, 0F, 0F, -0.656F, -0.07F, 0F, -0.656F, -0.07F, -1.682F, -0.258F, 0F, -1.682F, 0F, -1.797F, 0F, -0.969F, -1.688F, 0F, -0.969F, -1.688F, -1.682F, 0F, -1.797F, -1.682F); // Trigger guard
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(1.703F, -1.23F, -0.159F, 1, 2, 2, 0F, -0.153F, 0F, 0F, -0.75F, -0.048F, 0F, -0.75F, -0.048F, -1.682F, -0.153F, 0F, -1.682F, 0F, -1.694F, 0F, -0.914F, -1.624F, 0F, -0.914F, -1.624F, -1.682F, 0F, -1.694F, -1.682F); // Trigger guard
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(1.069F, -1.286F, -0.095F, 1, 2, 1, 0F, -0.028F, 0F, 0F, -0.817F, -0.033F, 0F, -0.817F, -0.033F, -0.81F, -0.028F, 0F, -0.81F, 0F, -1.762F, 0F, -0.884F, -1.762F, 0F, -0.884F, -1.762F, -0.81F, 0F, -1.762F, -0.81F); // Trigger
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(1.069F, -1.048F, -0.095F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.884F, 0F, 0F, -0.884F, 0F, -0.81F, 0F, 0F, -0.81F, -0.068F, -1.769F, 0F, -0.857F, -1.785F, 0F, -0.857F, -1.785F, -0.81F, -0.068F, -1.769F, -0.81F); // Trigger
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(-0.19F, -1.27F, -0.286F, 1, 2, 3, 0F, 0F, 0F, -0.1F, -0.858F, 0F, 0F, -0.858F, 0F, -2.428F, 0F, 0F, -2.528F, -0.095F, -1.714F, -0.1F, -0.762F, -1.714F, 0F, -0.762F, -1.714F, -2.428F, -0.095F, -1.714F, -2.528F); // Grip
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(0.524F, -1.27F, -0.286F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.857F, 0F, -0.1F, -0.857F, 0F, -2.528F, 0F, 0F, -2.428F, -0.032F, -1.714F, 0F, -0.826F, -1.714F, -0.1F, -0.826F, -1.714F, -2.528F, -0.032F, -1.714F, -2.428F); // Grip
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(-0.048F, -1.27F, -0.306F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -2.388F, 0F, 0F, -2.388F, -0.096F, -1.714F, 0F, -2.396F, -1.714F, 0F, -2.396F, -1.714F, -2.388F, -0.096F, -1.714F, -2.388F); // Grip
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(-0.222F, -0.984F, -0.286F, 1, 2, 3, 0F, -0.127F, 0F, -0.1F, -0.73F, 0F, 0F, -0.73F, 0F, -2.428F, -0.127F, 0F, -2.528F, 0F, -1.651F, -0.1F, -0.857F, -1.651F, 0F, -0.857F, -1.651F, -2.428F, 0F, -1.651F, -2.528F); // Grip
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(0.556F, -0.984F, -0.286F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.858F, 0F, -0.1F, -0.858F, 0F, -2.528F, 0F, 0F, -2.428F, 0F, -1.651F, 0F, -0.858F, -1.651F, -0.1F, -0.858F, -1.651F, -2.528F, 0F, -1.651F, -2.428F); // Grip
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(-0.079F, -0.984F, -0.286F, 4, 2, 3, 0F, -0.127F, 0F, 0F, -3.365F, 0F, 0F, -3.365F, 0F, -2.428F, -0.127F, 0F, -2.428F, 0F, -1.651F, 0F, -3.365F, -1.651F, 0F, -3.365F, -1.651F, -2.428F, 0F, -1.651F, -2.428F); // Grip
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(-0.381F, -0.635F, -0.286F, 1, 3, 3, 0F, -0.159F, 0F, -0.1F, -0.698F, 0F, 0F, -0.698F, 0F, -2.428F, -0.159F, 0F, -2.528F, 0F, -2.555F, -0.1F, -0.857F, -2.555F, 0F, -0.857F, -2.555F, -2.428F, 0F, -2.555F, -2.528F); // Grip
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(0.429F, -0.635F, -0.286F, 1, 3, 3, 0F, -0.127F, 0F, 0F, -0.731F, 0F, -0.1F, -0.731F, 0F, -2.528F, -0.127F, 0F, -2.428F, 0F, -2.555F, 0F, -0.858F, -2.555F, -0.1F, -0.858F, -2.555F, -2.528F, 0F, -2.555F, -2.428F); // Grip
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(-0.238F, -0.635F, -0.286F, 4, 3, 3, 0F, -0.159F, 0F, 0F, -3.206F, 0F, 0F, -3.206F, 0F, -2.428F, -0.159F, 0F, -2.428F, 0F, -2.555F, 0F, -3.333F, -2.555F, 0F, -3.333F, -2.555F, -2.428F, 0F, -2.555F, -2.428F); // Grip
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		gunModel[232].addShapeBox(-0.508F, -0.19F, -0.286F, 1, 3, 3, 0F, -0.127F, 0F, -0.1F, -0.73F, 0F, 0F, -0.73F, 0F, -2.428F, -0.127F, 0F, -2.528F, 0F, -2.62F, -0.1F, -0.857F, -2.62F, 0F, -0.857F, -2.62F, -2.428F, 0F, -2.62F, -2.528F); // Grip
		gunModel[232].setRotationPoint(0F, 0F, 0F);

		gunModel[233].addShapeBox(0.27F, -0.19F, -0.286F, 1, 3, 3, 0F, -0.159F, 0F, 0F, -0.699F, 0F, -0.1F, -0.699F, 0F, -2.528F, -0.159F, 0F, -2.428F, 0F, -2.62F, 0F, -0.857F, -2.62F, -0.1F, -0.857F, -2.62F, -2.528F, 0F, -2.62F, -2.428F); // Grip
		gunModel[233].setRotationPoint(0F, 0F, 0F);

		gunModel[234].addShapeBox(-0.365F, -0.19F, -0.286F, 4, 3, 3, 0F, -0.127F, 0F, 0F, -3.206F, 0F, 0F, -3.206F, 0F, -2.428F, -0.127F, 0F, -2.428F, 0F, -2.62F, 0F, -3.365F, -2.62F, 0F, -3.365F, -2.62F, -2.428F, 0F, -2.62F, -2.428F); // Grip
		gunModel[234].setRotationPoint(0F, 0F, 0F);

		gunModel[235].addShapeBox(-0.619F, 0.19F, -0.286F, 1, 2, 3, 0F, -0.111F, 0F, -0.1F, -0.746F, 0F, 0F, -0.746F, 0F, -2.428F, -0.111F, 0F, -2.528F, 0F, -1.714F, -0.1F, -0.857F, -1.714F, 0F, -0.857F, -1.714F, -2.428F, 0F, -1.714F, -2.528F); // Grip
		gunModel[235].setRotationPoint(0F, 0F, 0F);

		gunModel[236].addShapeBox(0.206F, 0.19F, -0.286F, 1, 2, 3, 0F, -0.064F, 0F, 0F, -0.793F, 0F, -0.1F, -0.793F, 0F, -2.528F, -0.064F, 0F, -2.428F, 0F, -1.714F, 0F, -0.857F, -1.714F, -0.1F, -0.857F, -1.714F, -2.528F, 0F, -1.714F, -2.428F); // Grip
		gunModel[236].setRotationPoint(0F, 0F, 0F);

		gunModel[237].addShapeBox(-0.476F, 0.19F, -0.286F, 4, 2, 3, 0F, -0.111F, 0F, 0F, -3.254F, 0F, 0F, -3.254F, 0F, -2.428F, -0.111F, 0F, -2.428F, 0F, -1.714F, 0F, -3.318F, -1.714F, 0F, -3.318F, -1.714F, -2.428F, 0F, -1.714F, -2.428F); // Grip
		gunModel[237].setRotationPoint(0F, 0F, 0F);

		gunModel[238].addShapeBox(-0.619F, 0.476F, -0.286F, 1, 1, 3, 0F, 0F, 0F, -0.1F, -0.857F, 0F, 0F, -0.857F, 0F, -2.428F, 0F, 0F, -2.528F, -0.016F, -0.841F, -0.1F, -0.841F, -0.841F, 0F, -0.841F, -0.841F, -2.428F, -0.016F, -0.841F, -2.528F); // Grip
		gunModel[238].setRotationPoint(0F, 0F, 0F);

		gunModel[239].addShapeBox(0.206F, 0.476F, -0.286F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.857F, 0F, -0.1F, -0.857F, 0F, -2.528F, 0F, 0F, -2.428F, -0.08F, -0.841F, 0F, -0.777F, -0.841F, -0.1F, -0.777F, -0.841F, -2.528F, -0.08F, -0.841F, -2.428F); // Grip
		gunModel[239].setRotationPoint(0F, 0F, 0F);

		gunModel[240].addShapeBox(-0.476F, 0.476F, -0.286F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.318F, 0F, 0F, -3.318F, 0F, -2.428F, 0F, 0F, -2.428F, -0.016F, -0.841F, 0F, -3.238F, -0.841F, 0F, -3.238F, -0.841F, -2.428F, -0.016F, -0.841F, -2.428F); // Grip
		gunModel[240].setRotationPoint(0F, 0F, 0F);

		gunModel[241].addShapeBox(-0.603F, 0.635F, -0.286F, 1, 2, 3, 0F, 0F, 0F, -0.1F, -0.857F, 0F, 0F, -0.857F, 0F, -2.428F, 0F, 0F, -2.528F, -0.349F, -1.873F, -0.1F, -0.508F, -1.873F, 0F, -0.508F, -1.873F, -2.428F, -0.349F, -1.873F, -2.528F); // Grip
		gunModel[241].setRotationPoint(0F, 0F, 0F);

		gunModel[242].addShapeBox(0.286F, 0.635F, -0.286F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.857F, 0F, -0.1F, -0.857F, 0F, -2.528F, 0F, 0F, -2.428F, -0.016F, -0.873F, 0F, -0.842F, -0.873F, -0.1F, -0.842F, -0.873F, -2.528F, -0.016F, -0.873F, -2.428F); // Grip
		gunModel[242].setRotationPoint(0F, 0F, 0F);

		gunModel[243].addShapeBox(-0.46F, 0.635F, -0.286F, 4, 2, 3, 0F, 0F, 0F, 0F, -3.254F, 0F, 0F, -3.254F, 0F, -2.428F, 0F, 0F, -2.428F, -0.349F, -1.873F, 0F, -3.238F, -1.873F, 0F, -3.238F, -1.873F, -2.428F, -0.349F, -1.873F, -2.428F); // Grip
		gunModel[243].setRotationPoint(0F, 0F, 0F);

		gunModel[244].addShapeBox(-0.254F, 0.762F, -0.286F, 1, 3, 3, 0F, 0F, 0F, -0.1F, -0.857F, 0F, 0F, -0.857F, 0F, -2.428F, 0F, 0F, -2.528F, -0.413F, -2.873F, -0.1F, -0.444F, -2.873F, 0F, -0.444F, -2.873F, -2.428F, -0.413F, -2.873F, -2.528F); // Grip
		gunModel[244].setRotationPoint(0F, 0F, 0F);

		gunModel[245].addShapeBox(0.206F, 0.762F, -0.286F, 1, 1, 3, 0F, -0.096F, 0F, 0F, -0.762F, 0F, -0.1F, -0.762F, 0F, -2.528F, -0.096F, 0F, -2.428F, 0F, -0.853F, 0F, -0.857F, -0.853F, -0.1F, -0.857F, -0.853F, -2.528F, 0F, -0.853F, -2.428F); // Grip
		gunModel[245].setRotationPoint(0F, 0F, 0F);

		gunModel[246].addShapeBox(-0.111F, 0.762F, -0.286F, 3, 3, 3, 0F, 0F, 0F, 0F, -2.587F, 0F, 0F, -2.587F, 0F, -2.428F, 0F, 0F, -2.428F, -0.413F, -2.826F, 0F, -2.683F, -2.826F, 0F, -2.683F, -2.826F, -2.428F, -0.413F, -2.826F, -2.428F); // Grip
		gunModel[246].setRotationPoint(0F, 0F, 0F);

		gunModel[247].addShapeBox(-0.294F, -1.277F, -0.222F, 1, 2, 3, 0F, -0.063F, 0F, 0F, -0.856F, -0.014F, 0F, -0.856F, -0.014F, -2.556F, -0.063F, 0F, -2.556F, 0F, -1.623F, 0F, -0.92F, -1.601F, 0F, -0.92F, -1.601F, -2.556F, 0F, -1.623F, -2.556F); // Grip frame
		gunModel[247].setRotationPoint(0F, 0F, 0F);

		gunModel[248].addShapeBox(-0.453F, -0.9F, -0.222F, 1, 3, 3, 0F, -0.159F, 0F, 0F, -0.761F, -0.022F, 0F, -0.761F, -0.022F, -2.556F, -0.159F, 0F, -2.556F, 0F, -2.555F, 0F, -0.92F, -2.534F, 0F, -0.92F, -2.534F, -2.556F, 0F, -2.555F, -2.556F); // Grip frame
		gunModel[248].setRotationPoint(0F, 0F, 0F);

		gunModel[249].addShapeBox(-0.517F, -0.455F, -0.222F, 1, 2, 3, 0F, -0.064F, 0F, 0F, -0.856F, -0.021F, 0F, -0.856F, -0.021F, -2.556F, -0.064F, 0F, -2.556F, 0F, -1.615F, 0F, -0.918F, -1.602F, 0F, -0.918F, -1.602F, -2.556F, 0F, -1.615F, -2.556F); // Grip frame
		gunModel[249].setRotationPoint(0F, 0F, 0F);

		gunModel[250].addShapeBox(-7.302F, -2.19F, -0.349F, 5, 1, 4, 0F, 0F, -0.031F, -0.101F, -4.174F, 0F, -0.101F, -4.174F, 0F, -3.403F, 0F, -0.031F, -3.403F, 0F, -0.842F, 0F, -4.174F, -0.873F, 0F, -4.174F, -0.873F, -3.302F, 0F, -0.842F, -3.302F); // Stock
		gunModel[250].setRotationPoint(0F, 0F, 0F);

		gunModel[251].addShapeBox(-7.302F, -2.063F, -0.349F, 5, 12, 4, 0F, 0F, -0.031F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -3.302F, 0F, -0.031F, -3.302F, 0F, -9.683F, 0F, -4.174F, -9.81F, 0F, -4.174F, -9.81F, -3.302F, 0F, -9.683F, -3.302F); // Stock
		gunModel[251].setRotationPoint(0F, 0F, 0F);

		gunModel[252].addShapeBox(-7.302F, 0.127F, -0.349F, 5, 1, 4, 0F, 0F, -0.127F, 0F, -4.174F, 0F, 0F, -4.174F, 0F, -3.302F, 0F, -0.127F, -3.302F, 0F, -0.746F, -0.101F, -4.174F, -0.873F, -0.101F, -4.174F, -0.873F, -3.403F, 0F, -0.746F, -3.403F); // Stock
		gunModel[252].setRotationPoint(0F, 0F, 0F);

		gunModel[253].addShapeBox(-6.476F, -2.222F, -0.349F, 4, 1, 4, 0F, 0F, -0.032F, -0.101F, -3.302F, 0F, -0.101F, -3.302F, 0F, -3.403F, 0F, -0.032F, -3.403F, 0F, -0.841F, 0F, -3.302F, -0.873F, 0F, -3.302F, -0.873F, -3.302F, 0F, -0.841F, -3.302F); // Stock
		gunModel[253].setRotationPoint(0F, 0F, 0F);

		gunModel[254].addShapeBox(-6.476F, -2.095F, -0.349F, 4, 11, 4, 0F, 0F, -0.032F, 0F, -3.302F, 0F, 0F, -3.302F, 0F, -3.302F, 0F, -0.032F, -3.302F, 0F, -8.778F, 0F, -3.302F, -9.159F, 0F, -3.302F, -9.159F, -3.302F, 0F, -8.778F, -3.302F); // Stock
		gunModel[254].setRotationPoint(0F, 0F, 0F);

		gunModel[255].addShapeBox(-6.476F, -0.254F, -0.349F, 1, 4, 4, 0F, -0.698F, 0F, 0F, -0.302F, -0.127F, -0.101F, -0.302F, -0.127F, -3.403F, -0.698F, 0F, -3.302F, 0F, -3.619F, 0F, -1F, -3.492F, -0.101F, -1F, -3.492F, -3.403F, 0F, -3.619F, -3.302F); // Stock
		gunModel[255].setRotationPoint(0F, 0F, 0F);

		gunModel[256].addShapeBox(-5.778F, -2.286F, -0.349F, 5, 1, 4, 0F, 0F, -0.064F, -0.101F, -4.111F, 0F, -0.101F, -4.111F, 0F, -3.403F, 0F, -0.064F, -3.403F, 0F, -0.809F, 0F, -4.111F, -0.873F, 0F, -4.111F, -0.873F, -3.302F, 0F, -0.809F, -3.302F); // Stock
		gunModel[256].setRotationPoint(0F, 0F, 0F);

		gunModel[257].addShapeBox(-5.778F, -2.159F, -0.349F, 5, 10, 4, 0F, 0F, -0.064F, 0F, -4.111F, 0F, 0F, -4.111F, 0F, -3.302F, 0F, -0.064F, -3.302F, 0F, -8.095F, 0F, -4.111F, -8.476F, 0F, -4.111F, -8.476F, -3.302F, 0F, -8.095F, -3.302F); // Stock
		gunModel[257].setRotationPoint(0F, 0F, 0F);

		gunModel[258].addShapeBox(-5.778F, -0.635F, -0.349F, 1, 5, 4, 0F, -0.889F, 0F, 0F, -0.111F, -0.127F, -0.101F, -0.111F, -0.127F, -3.403F, -0.889F, 0F, -3.302F, 0F, -4.619F, 0F, -1F, -4.492F, -0.101F, -1F, -4.492F, -3.403F, 0F, -4.619F, -3.302F); // Stock
		gunModel[258].setRotationPoint(0F, 0F, 0F);

		gunModel[259].addShapeBox(-4.889F, -2.286F, -0.349F, 2, 1, 4, 0F, 0F, 0F, -0.101F, -1.619F, -0.096F, -0.101F, -1.619F, -0.096F, -3.403F, 0F, 0F, -3.403F, 0F, -0.873F, 0F, -1.619F, -0.777F, 0F, -1.619F, -0.777F, -3.302F, 0F, -0.873F, -3.302F); // Stock
		gunModel[259].setRotationPoint(0F, 0F, 0F);

		gunModel[260].addShapeBox(-4.889F, -2.159F, -0.349F, 3, 8, 4, 0F, 0F, 0F, 0F, -2.619F, -0.096F, 0F, -2.619F, -0.096F, -3.302F, 0F, 0F, -3.302F, 0F, -6.476F, 0F, -2.619F, -6.635F, 0F, -2.619F, -6.635F, -3.302F, 0F, -6.476F, -3.302F); // Stock
		gunModel[260].setRotationPoint(0F, 0F, 0F);

		gunModel[261].addShapeBox(-4.889F, -0.794F, -0.349F, 1, 3, 4, 0F, -0.381F, 0F, 0F, -0.619F, -0.127F, -0.101F, -0.619F, -0.127F, -3.403F, -0.381F, 0F, -3.302F, 0F, -2.841F, 0F, -1F, -2.714F, -0.101F, -1F, -2.714F, -3.403F, 0F, -2.841F, -3.302F); // Stock
		gunModel[261].setRotationPoint(0F, 0F, 0F);

		gunModel[262].addShapeBox(-4.508F, -2.19F, -0.349F, 1, 3, 4, 0F, 0F, -0.127F, 0F, -1F, 0F, -0.101F, -1F, 0F, -3.403F, 0F, -0.127F, -3.302F, -0.413F, -2.683F, 0F, -0.587F, -2.81F, -0.101F, -0.587F, -2.81F, -3.403F, -0.413F, -2.683F, -3.302F); // Stock
		gunModel[262].setRotationPoint(0F, 0F, 0F);

		gunModel[263].addShapeBox(-4.508F, -2.063F, -0.349F, 3, 7, 4, 0F, 0F, 0F, 0F, -2.587F, -0.19F, 0F, -2.587F, -0.19F, -3.302F, 0F, 0F, -3.302F, 0F, -5.731F, 0F, -2.587F, -5.953F, 0F, -2.587F, -5.953F, -3.302F, 0F, -5.731F, -3.302F); // Stock
		gunModel[263].setRotationPoint(0F, 0F, 0F);

		gunModel[264].addShapeBox(-4.508F, -1.016F, -0.349F, 1, 3, 4, 0F, -0.413F, 0F, 0F, -0.587F, -0.127F, -0.101F, -0.587F, -0.127F, -3.403F, -0.413F, 0F, -3.302F, 0F, -2.778F, 0F, -1F, -2.651F, -0.101F, -1F, -2.651F, -3.403F, 0F, -2.778F, -3.302F); // Stock
		gunModel[264].setRotationPoint(0F, 0F, 0F);

		gunModel[265].addShapeBox(-4.095F, -2.032F, -0.349F, 3, 1, 4, 0F, 0F, -0.032F, -0.101F, -2.524F, 0F, -0.101F, -2.524F, 0F, -3.403F, 0F, -0.032F, -3.403F, 0F, -0.841F, 0F, -2.524F, -0.873F, 0F, -2.524F, -0.873F, -3.302F, 0F, -0.841F, -3.302F); // Stock
		gunModel[265].setRotationPoint(0F, 0F, 0F);

		gunModel[266].addShapeBox(-4.095F, -1.905F, -0.349F, 3, 5, 4, 0F, 0F, -0.032F, 0F, -2.524F, 0F, 0F, -2.524F, 0F, -3.302F, 0F, -0.032F, -3.302F, 0F, -4.111F, 0F, -2.524F, -4.238F, 0F, -2.524F, -4.238F, -3.302F, 0F, -4.111F, -3.302F); // Stock
		gunModel[266].setRotationPoint(0F, 0F, 0F);

		gunModel[267].addShapeBox(-4.095F, -1.143F, -0.349F, 3, 1, 4, 0F, 0F, -0.127F, 0F, -2.524F, 0F, 0F, -2.524F, 0F, -3.302F, 0F, -0.127F, -3.302F, 0F, -0.746F, -0.101F, -2.524F, -0.873F, -0.101F, -2.524F, -0.873F, -3.403F, 0F, -0.746F, -3.403F); // Stock
		gunModel[267].setRotationPoint(0F, 0F, 0F);

		gunModel[268].addShapeBox(-3.619F, -2.317F, -0.349F, 1, 3, 4, 0F, -0.508F, 0F, -0.101F, -0.492F, -0.127F, 0F, -0.492F, -0.127F, -3.302F, -0.508F, 0F, -3.403F, 0F, -2.715F, -0.101F, -1F, -2.588F, 0F, -1F, -2.588F, -3.302F, 0F, -2.715F, -3.403F); // Stock
		gunModel[268].setRotationPoint(0F, 0F, 0F);

		gunModel[269].addShapeBox(-3.619F, -2.19F, -0.349F, 3, 5, 4, 0F, 0F, -0.285F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -3.302F, 0F, -0.285F, -3.302F, 0F, -3.953F, 0F, -2.492F, -4.08F, 0F, -2.492F, -4.08F, -3.302F, 0F, -3.953F, -3.302F); // Stock
		gunModel[269].setRotationPoint(0F, 0F, 0F);

		gunModel[270].addShapeBox(-3.619F, -1.27F, -0.349F, 3, 1, 4, 0F, 0F, -0.127F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -3.302F, 0F, -0.127F, -3.302F, 0F, -0.746F, -0.101F, -2.492F, -0.873F, -0.101F, -2.492F, -0.873F, -3.403F, 0F, -0.746F, -3.403F); // Stock
		gunModel[270].setRotationPoint(0F, 0F, 0F);

		gunModel[271].addShapeBox(-3.111F, -2.603F, -0.349F, 1, 4, 4, 0F, -0.571F, 0F, -0.101F, -0.429F, -0.127F, 0F, -0.429F, -0.127F, -3.302F, -0.571F, 0F, -3.403F, 0F, -3.714F, -0.101F, -1F, -3.587F, 0F, -1F, -3.587F, -3.302F, 0F, -3.714F, -3.403F); // Stock
		gunModel[271].setRotationPoint(0F, 0F, 0F);

		gunModel[272].addShapeBox(-3.111F, -2.476F, -0.349F, 4, 6, 4, 0F, 0F, -0.286F, 0F, -3.429F, 0F, 0F, -3.429F, 0F, -3.302F, 0F, -0.286F, -3.302F, 0F, -4.794F, 0F, -3.429F, -4.921F, 0F, -3.429F, -4.921F, -3.302F, 0F, -4.794F, -3.302F); // Stock
		gunModel[272].setRotationPoint(0F, 0F, 0F);

		gunModel[273].addShapeBox(-3.111F, -1.397F, -0.349F, 3, 1, 4, 0F, 0F, -0.127F, 0F, -2.429F, 0F, 0F, -2.429F, 0F, -3.302F, 0F, -0.127F, -3.302F, 0F, -0.746F, -0.101F, -2.429F, -0.873F, -0.101F, -2.429F, -0.873F, -3.403F, 0F, -0.746F, -3.403F); // Stock
		gunModel[273].setRotationPoint(0F, 0F, 0F);

		gunModel[274].addShapeBox(-2.54F, -2.698F, -0.349F, 3, 1, 4, 0F, 0F, -0.095F, -0.101F, -2.428F, 0F, -0.101F, -2.428F, 0F, -3.403F, 0F, -0.095F, -3.403F, 0F, -0.778F, 0F, -2.428F, -0.873F, 0F, -2.428F, -0.873F, -3.302F, 0F, -0.778F, -3.302F); // Stock
		gunModel[274].setRotationPoint(0F, 0F, 0F);

		gunModel[275].addShapeBox(-2.54F, -2.571F, -0.349F, 3, 6, 4, 0F, 0F, -0.095F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -3.302F, 0F, -0.095F, -3.302F, 0F, -4.826F, 0F, -2.428F, -4.953F, 0F, -2.428F, -4.953F, -3.302F, 0F, -4.826F, -3.302F); // Stock
		gunModel[275].setRotationPoint(0F, 0F, 0F);

		gunModel[276].addShapeBox(-2.54F, -1.524F, -0.349F, 3, 1, 4, 0F, 0F, -0.127F, 0F, -2.428F, 0F, 0F, -2.428F, 0F, -3.302F, 0F, -0.127F, -3.302F, 0F, -0.746F, -0.101F, -2.428F, -0.873F, -0.101F, -2.428F, -0.873F, -3.403F, 0F, -0.746F, -3.403F); // Stock
		gunModel[276].setRotationPoint(0F, 0F, 0F);

		gunModel[277].addShapeBox(-7.413F, -2.19F, -0.368F, 1, 14, 4, 0F, 0F, -0.095F, 0F, -0.857F, 0F, 0F, -0.857F, 0F, -3.264F, 0F, -0.095F, -3.264F, 0F, -11.397F, 0F, -0.857F, -11.381F, 0F, -0.857F, -11.381F, -3.264F, 0F, -11.397F, -3.264F); // Butt plate
		gunModel[277].setRotationPoint(0F, 0F, 0F);

		gunModel[278].addShapeBox(-5.592F, -1.632F, -0.387F, 3, 1, 4, 0F, -0.14F, 0F, 0F, -2.686F, 0F, 0F, -2.686F, 0F, -3.226F, -0.14F, 0F, -3.226F, 0F, -0.898F, 0F, -2.546F, -0.898F, 0F, -2.546F, -0.898F, -3.226F, 0F, -0.898F, -3.226F); // Stock disc
		gunModel[278].setRotationPoint(0F, 0F, 0F);

		gunModel[279].addShapeBox(-5.645F, -1.53F, -0.387F, 3, 1, 4, 0F, -0.053F, 0F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -3.226F, -0.053F, 0F, -3.226F, 0F, -0.835F, 0F, -2.44F, -0.835F, 0F, -2.44F, -0.835F, -3.226F, 0F, -0.835F, -3.226F); // Stock disc
		gunModel[279].setRotationPoint(0F, 0F, 0F);

		gunModel[280].addShapeBox(-5.645F, -1.365F, -0.387F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -3.226F, 0F, 0F, -3.226F, -0.053F, -0.835F, 0F, -2.493F, -0.835F, 0F, -2.493F, -0.835F, -3.226F, -0.053F, -0.835F, -3.226F); // Stock disc
		gunModel[280].setRotationPoint(0F, 0F, 0F);

		gunModel[281].addShapeBox(-5.592F, -1.2F, -0.387F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -3.226F, 0F, 0F, -3.226F, -0.14F, -0.898F, 0F, -2.686F, -0.898F, 0F, -2.686F, -0.898F, -3.226F, -0.14F, -0.898F, -3.226F); // Stock disc
		gunModel[281].setRotationPoint(0F, 0F, 0F);

		gunModel[282].addShapeBox(-6.19F, -0.73F, -0.375F, 1, 1, 4, 0F, -0.055F, 0F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -3.25F, -0.055F, 0F, -3.25F, 0F, -0.944F, 0F, -0.81F, -0.944F, 0F, -0.81F, -0.944F, -3.25F, 0F, -0.944F, -3.25F); // Stock screw
		gunModel[282].setRotationPoint(0F, 0F, 0F);

		gunModel[283].addShapeBox(-6.19F, -0.674F, -0.375F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.81F, 0F, 0F, -0.81F, 0F, -3.25F, 0F, 0F, -3.25F, 0F, -0.921F, 0F, -0.81F, -0.921F, 0F, -0.81F, -0.921F, -3.25F, 0F, -0.921F, -3.25F); // Stock screw
		gunModel[283].setRotationPoint(0F, 0F, 0F);

		gunModel[284].addShapeBox(-6.19F, -0.595F, -0.375F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.81F, 0F, 0F, -0.81F, 0F, -3.25F, 0F, 0F, -3.25F, -0.055F, -0.945F, 0F, -0.866F, -0.945F, 0F, -0.866F, -0.945F, -3.25F, -0.055F, -0.945F, -3.25F); // Stock screw
		gunModel[284].setRotationPoint(0F, 0F, 0F);

		gunModel[285].addShapeBox(-6F, -2.476F, -0.127F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.587F, 0F, 0F, -2.587F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -0.873F, 0F, -2.587F, -0.873F, 0F, -2.587F, -0.873F, -1.746F, 0F, -0.873F, -1.746F); // Sling stud
		gunModel[285].setRotationPoint(0F, 0F, 0F);

		gunModel[286].addShapeBox(-5.873F, -2.381F, -0.076F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.841F, 0F, 0F, -0.841F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -1.778F, 0F, -0.841F, -1.778F, 0F, -0.841F, -1.778F, -0.848F, 0F, -1.778F, -0.848F); // Sling stud
		gunModel[286].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[10];
		ammoModel[0] = new ModelRendererTurbo(this, 168, 149, textureX, textureY); // Power pack
		ammoModel[1] = new ModelRendererTurbo(this, 54, 148, textureX, textureY); // Power pack
		ammoModel[2] = new ModelRendererTurbo(this, 112, 146, textureX, textureY); // Power pack
		ammoModel[3] = new ModelRendererTurbo(this, 196, 94, textureX, textureY); // Power pack
		ammoModel[4] = new ModelRendererTurbo(this, 76, 143, textureX, textureY); // Power pack
		ammoModel[5] = new ModelRendererTurbo(this, 88, 146, textureX, textureY); // Power pack
		ammoModel[6] = new ModelRendererTurbo(this, 100, 146, textureX, textureY); // Power pack
		ammoModel[7] = new ModelRendererTurbo(this, 14, 147, textureX, textureY); // Power pack
		ammoModel[8] = new ModelRendererTurbo(this, 0, 149, textureX, textureY); // Power pack
		ammoModel[9] = new ModelRendererTurbo(this, 180, 149, textureX, textureY); // Power pack

		ammoModel[0].addShapeBox(2.413F, -1.476F, -0.333F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.963F, 0F, 0F, -1.963F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -2.667F, 0F, -1.963F, -2.431F, 0F, -1.963F, -2.431F, -3.334F, 0F, -2.667F, -3.334F); // Power pack
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(2.45F, -1.476F, -0.333F, 2, 4, 4, 0F, 0F, 0F, 0F, -1.892F, 0F, 0F, -1.892F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -3.431F, 0F, -1.892F, -3.219F, 0F, -1.892F, -3.219F, -3.334F, 0F, -3.431F, -3.334F); // Power pack
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(2.558F, -1.476F, -0.333F, 2, 5, 4, 0F, 0F, 0F, 0F, -1.831F, 0F, 0F, -1.831F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4.219F, 0F, -1.831F, -4.05F, 0F, -1.831F, -4.05F, -3.334F, 0F, -4.219F, -3.334F); // Power pack
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(2.727F, -1.476F, -0.333F, 2, 6, 4, 0F, 0F, 0F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -5.05F, 0F, -1.788F, -4.942F, 0F, -1.788F, -4.942F, -3.334F, 0F, -5.05F, -3.334F); // Power pack
		ammoModel[3].setRotationPoint(0F, 0F, 0F);

		ammoModel[4].addShapeBox(2.939F, -1.476F, -0.333F, 2, 6, 4, 0F, 0F, 0F, 0F, -1.764F, 0F, 0F, -1.764F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4.942F, 0F, -1.764F, -4.905F, 0F, -1.764F, -4.905F, -3.334F, 0F, -4.942F, -3.334F); // Power pack
		ammoModel[4].setRotationPoint(0F, 0F, 0F);

		ammoModel[5].addShapeBox(3.175F, -1.476F, -0.333F, 2, 6, 4, 0F, 0F, 0F, 0F, -1.765F, 0F, 0F, -1.765F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4.905F, 0F, -1.765F, -4.942F, 0F, -1.765F, -4.942F, -3.334F, 0F, -4.905F, -3.334F); // Power pack
		ammoModel[5].setRotationPoint(0F, 0F, 0F);

		ammoModel[6].addShapeBox(3.41F, -1.476F, -0.333F, 2, 6, 4, 0F, 0F, 0F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4.942F, 0F, -1.788F, -5.05F, 0F, -1.788F, -5.05F, -3.334F, 0F, -4.942F, -3.334F); // Power pack
		ammoModel[6].setRotationPoint(0F, 0F, 0F);

		ammoModel[7].addShapeBox(3.622F, -1.476F, -0.333F, 2, 5, 4, 0F, 0F, 0F, 0F, -1.831F, 0F, 0F, -1.831F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4.05F, 0F, -1.831F, -4.219F, 0F, -1.831F, -4.219F, -3.334F, 0F, -4.05F, -3.334F); // Power pack
		ammoModel[7].setRotationPoint(0F, 0F, 0F);

		ammoModel[8].addShapeBox(3.791F, -1.476F, -0.333F, 2, 4, 4, 0F, 0F, 0F, 0F, -1.892F, 0F, 0F, -1.892F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -3.219F, 0F, -1.892F, -3.431F, 0F, -1.892F, -3.431F, -3.334F, 0F, -3.219F, -3.334F); // Power pack
		ammoModel[8].setRotationPoint(0F, 0F, 0F);

		ammoModel[9].addShapeBox(3.899F, -1.476F, -0.333F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.962F, 0F, 0F, -1.962F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -2.431F, 0F, -1.962F, -2.667F, 0F, -1.962F, -2.667F, -3.334F, 0F, -2.431F, -3.334F); // Power pack
		ammoModel[9].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(20.889F / 16F, 2.46F / 16F, 0F);

		barrelAttachPoint = new Vector3f(20.889F / 16F, 2.46F / 16F, 0F);
		scopeAttachPoint = new Vector3f(0.889F / 16F, 3.175F / 16F, 0F);
		gripAttachPoint = new Vector3f(12F / 16F, 1.556F / 16F, 0F);
		stockAttachPoint = new Vector3f(-1.968F / 16F, 2.095F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
