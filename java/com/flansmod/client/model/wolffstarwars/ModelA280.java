// This file is for Flan's Flying Mod Version 4.0.x+

// Model: A280

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelA280 extends ModelGun //Same as Filename
{
	int textureX = 208;
	int textureY = 208;

	public ModelA280() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[338];
		gunModel[0] = new ModelRendererTurbo(this, 82, 8, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 86, 8, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 90, 8, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 94, 8, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 98, 8, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 72, 12, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 76, 12, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 204, 17, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 204, 30, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 22, 73, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 102, 45, textureX, textureY); // Bore
		gunModel[11] = new ModelRendererTurbo(this, 96, 49, textureX, textureY); // Bore
		gunModel[12] = new ModelRendererTurbo(this, 22, 70, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 150, 123, textureX, textureY); // Muzzle
		gunModel[14] = new ModelRendererTurbo(this, 24, 138, textureX, textureY); // Muzzle
		gunModel[15] = new ModelRendererTurbo(this, 78, 143, textureX, textureY); // Muzzle
		gunModel[16] = new ModelRendererTurbo(this, 164, 128, textureX, textureY); // Muzzle
		gunModel[17] = new ModelRendererTurbo(this, 140, 90, textureX, textureY); // Front sight base
		gunModel[18] = new ModelRendererTurbo(this, 20, 80, textureX, textureY); // Front sight base
		gunModel[19] = new ModelRendererTurbo(this, 84, 81, textureX, textureY); // Front sight base
		gunModel[20] = new ModelRendererTurbo(this, 158, 90, textureX, textureY); // Front sight base
		gunModel[21] = new ModelRendererTurbo(this, 126, 137, textureX, textureY); // Front sight
		gunModel[22] = new ModelRendererTurbo(this, 200, 65, textureX, textureY); // Front sight
		gunModel[23] = new ModelRendererTurbo(this, 88, 67, textureX, textureY); // Front sight
		gunModel[24] = new ModelRendererTurbo(this, 28, 56, textureX, textureY); // Front sight
		gunModel[25] = new ModelRendererTurbo(this, 194, 85, textureX, textureY); // Front sight
		gunModel[26] = new ModelRendererTurbo(this, 36, 41, textureX, textureY); // Barrel
		gunModel[27] = new ModelRendererTurbo(this, 46, 28, textureX, textureY); // Barrel
		gunModel[28] = new ModelRendererTurbo(this, 144, 28, textureX, textureY); // Barrel
		gunModel[29] = new ModelRendererTurbo(this, 72, 42, textureX, textureY); // Barrel
		gunModel[30] = new ModelRendererTurbo(this, 82, 10, textureX, textureY); // Barrel shroud
		gunModel[31] = new ModelRendererTurbo(this, 0, 12, textureX, textureY); // Barrel shroud
		gunModel[32] = new ModelRendererTurbo(this, 72, 14, textureX, textureY); // Barrel shroud
		gunModel[33] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Barrel shroud
		gunModel[34] = new ModelRendererTurbo(this, 104, 4, textureX, textureY); // Upper tube
		gunModel[35] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Upper tube
		gunModel[36] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Upper tube
		gunModel[37] = new ModelRendererTurbo(this, 0, 4, textureX, textureY); // Upper tube
		gunModel[38] = new ModelRendererTurbo(this, 104, 7, textureX, textureY); // Upper tube
		gunModel[39] = new ModelRendererTurbo(this, 168, 103, textureX, textureY); // Upper tube
		gunModel[40] = new ModelRendererTurbo(this, 196, 155, textureX, textureY); // Upper tube
		gunModel[41] = new ModelRendererTurbo(this, 186, 156, textureX, textureY); // Upper tube
		gunModel[42] = new ModelRendererTurbo(this, 54, 157, textureX, textureY); // Upper tube
		gunModel[43] = new ModelRendererTurbo(this, 160, 111, textureX, textureY); // Upper tube
		gunModel[44] = new ModelRendererTurbo(this, 0, 8, textureX, textureY); // Tube bridge
		gunModel[45] = new ModelRendererTurbo(this, 124, 59, textureX, textureY); // Hand guard
		gunModel[46] = new ModelRendererTurbo(this, 96, 52, textureX, textureY); // Hand guard
		gunModel[47] = new ModelRendererTurbo(this, 126, 52, textureX, textureY); // Hand guard
		gunModel[48] = new ModelRendererTurbo(this, 156, 52, textureX, textureY); // Hand guard
		gunModel[49] = new ModelRendererTurbo(this, 152, 59, textureX, textureY); // Hand guard
		gunModel[50] = new ModelRendererTurbo(this, 144, 22, textureX, textureY); // Fore grip
		gunModel[51] = new ModelRendererTurbo(this, 0, 20, textureX, textureY); // Fore grip
		gunModel[52] = new ModelRendererTurbo(this, 48, 21, textureX, textureY); // Fore grip
		gunModel[53] = new ModelRendererTurbo(this, 96, 22, textureX, textureY); // Fore grip
		gunModel[54] = new ModelRendererTurbo(this, 0, 27, textureX, textureY); // Fore grip
		gunModel[55] = new ModelRendererTurbo(this, 160, 114, textureX, textureY); // Fore grip ring
		gunModel[56] = new ModelRendererTurbo(this, 192, 32, textureX, textureY); // Fore grip ring
		gunModel[57] = new ModelRendererTurbo(this, 162, 72, textureX, textureY); // Fore grip ring
		gunModel[58] = new ModelRendererTurbo(this, 18, 93, textureX, textureY); // Fore grip ring
		gunModel[59] = new ModelRendererTurbo(this, 80, 115, textureX, textureY); // Fore grip ring
		gunModel[60] = new ModelRendererTurbo(this, 160, 114, textureX, textureY); // Fore grip ring
		gunModel[61] = new ModelRendererTurbo(this, 192, 32, textureX, textureY); // Fore grip ring
		gunModel[62] = new ModelRendererTurbo(this, 162, 72, textureX, textureY); // Fore grip ring
		gunModel[63] = new ModelRendererTurbo(this, 18, 93, textureX, textureY); // Fore grip ring
		gunModel[64] = new ModelRendererTurbo(this, 80, 115, textureX, textureY); // Fore grip ring
		gunModel[65] = new ModelRendererTurbo(this, 160, 114, textureX, textureY); // Fore grip ring
		gunModel[66] = new ModelRendererTurbo(this, 192, 32, textureX, textureY); // Fore grip ring
		gunModel[67] = new ModelRendererTurbo(this, 162, 72, textureX, textureY); // Fore grip ring
		gunModel[68] = new ModelRendererTurbo(this, 18, 93, textureX, textureY); // Fore grip ring
		gunModel[69] = new ModelRendererTurbo(this, 80, 115, textureX, textureY); // Fore grip ring
		gunModel[70] = new ModelRendererTurbo(this, 160, 114, textureX, textureY); // Fore grip ring
		gunModel[71] = new ModelRendererTurbo(this, 192, 32, textureX, textureY); // Fore grip ring
		gunModel[72] = new ModelRendererTurbo(this, 162, 72, textureX, textureY); // Fore grip ring
		gunModel[73] = new ModelRendererTurbo(this, 18, 93, textureX, textureY); // Fore grip ring
		gunModel[74] = new ModelRendererTurbo(this, 80, 115, textureX, textureY); // Fore grip ring
		gunModel[75] = new ModelRendererTurbo(this, 94, 115, textureX, textureY); // Fore grip ring
		gunModel[76] = new ModelRendererTurbo(this, 56, 93, textureX, textureY); // Fore grip ring
		gunModel[77] = new ModelRendererTurbo(this, 72, 93, textureX, textureY); // Fore grip ring
		gunModel[78] = new ModelRendererTurbo(this, 88, 93, textureX, textureY); // Fore grip ring
		gunModel[79] = new ModelRendererTurbo(this, 0, 116, textureX, textureY); // Fore grip ring
		gunModel[80] = new ModelRendererTurbo(this, 46, 116, textureX, textureY); // Fore grip ring
		gunModel[81] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Fore grip ring
		gunModel[82] = new ModelRendererTurbo(this, 122, 95, textureX, textureY); // Fore grip ring
		gunModel[83] = new ModelRendererTurbo(this, 138, 95, textureX, textureY); // Fore grip ring
		gunModel[84] = new ModelRendererTurbo(this, 60, 116, textureX, textureY); // Fore grip ring
		gunModel[85] = new ModelRendererTurbo(this, 160, 114, textureX, textureY); // Fore grip ring
		gunModel[86] = new ModelRendererTurbo(this, 192, 32, textureX, textureY); // Fore grip ring
		gunModel[87] = new ModelRendererTurbo(this, 162, 72, textureX, textureY); // Fore grip ring
		gunModel[88] = new ModelRendererTurbo(this, 18, 93, textureX, textureY); // Fore grip ring
		gunModel[89] = new ModelRendererTurbo(this, 80, 115, textureX, textureY); // Fore grip ring
		gunModel[90] = new ModelRendererTurbo(this, 130, 116, textureX, textureY); // Fore grip ring
		gunModel[91] = new ModelRendererTurbo(this, 154, 95, textureX, textureY); // Fore grip ring
		gunModel[92] = new ModelRendererTurbo(this, 34, 97, textureX, textureY); // Fore grip ring
		gunModel[93] = new ModelRendererTurbo(this, 104, 99, textureX, textureY); // Fore grip ring
		gunModel[94] = new ModelRendererTurbo(this, 14, 117, textureX, textureY); // Fore grip ring
		gunModel[95] = new ModelRendererTurbo(this, 108, 117, textureX, textureY); // Fore grip ring
		gunModel[96] = new ModelRendererTurbo(this, 16, 101, textureX, textureY); // Fore grip ring
		gunModel[97] = new ModelRendererTurbo(this, 50, 101, textureX, textureY); // Fore grip ring
		gunModel[98] = new ModelRendererTurbo(this, 66, 101, textureX, textureY); // Fore grip ring
		gunModel[99] = new ModelRendererTurbo(this, 174, 120, textureX, textureY); // Fore grip ring
		gunModel[100] = new ModelRendererTurbo(this, 188, 120, textureX, textureY); // Fore grip ring
		gunModel[101] = new ModelRendererTurbo(this, 82, 101, textureX, textureY); // Fore grip ring
		gunModel[102] = new ModelRendererTurbo(this, 0, 102, textureX, textureY); // Fore grip ring
		gunModel[103] = new ModelRendererTurbo(this, 120, 103, textureX, textureY); // Fore grip ring
		gunModel[104] = new ModelRendererTurbo(this, 28, 121, textureX, textureY); // Fore grip ring
		gunModel[105] = new ModelRendererTurbo(this, 196, 163, textureX, textureY); // Sling stud
		gunModel[106] = new ModelRendererTurbo(this, 0, 164, textureX, textureY); // Sling stud
		gunModel[107] = new ModelRendererTurbo(this, 196, 163, textureX, textureY); // Sling stud
		gunModel[108] = new ModelRendererTurbo(this, 120, 32, textureX, textureY); // Hand guard block
		gunModel[109] = new ModelRendererTurbo(this, 84, 29, textureX, textureY); // Hand guard block
		gunModel[110] = new ModelRendererTurbo(this, 156, 32, textureX, textureY); // Hand guard block
		gunModel[111] = new ModelRendererTurbo(this, 90, 143, textureX, textureY); // Hand guard block
		gunModel[112] = new ModelRendererTurbo(this, 42, 135, textureX, textureY); // Hand guard block
		gunModel[113] = new ModelRendererTurbo(this, 24, 144, textureX, textureY); // Hand guard block
		gunModel[114] = new ModelRendererTurbo(this, 78, 135, textureX, textureY); // Cooling rib
		gunModel[115] = new ModelRendererTurbo(this, 78, 135, textureX, textureY); // Cooling rib
		gunModel[116] = new ModelRendererTurbo(this, 78, 135, textureX, textureY); // Cooling rib
		gunModel[117] = new ModelRendererTurbo(this, 90, 135, textureX, textureY); // Cooling rib
		gunModel[118] = new ModelRendererTurbo(this, 90, 135, textureX, textureY); // Cooling rib
		gunModel[119] = new ModelRendererTurbo(this, 78, 135, textureX, textureY); // Cooling rib
		gunModel[120] = new ModelRendererTurbo(this, 78, 135, textureX, textureY); // Cooling rib
		gunModel[121] = new ModelRendererTurbo(this, 78, 135, textureX, textureY); // Cooling rib
		gunModel[122] = new ModelRendererTurbo(this, 130, 111, textureX, textureY); // Receiver
		gunModel[123] = new ModelRendererTurbo(this, 192, 92, textureX, textureY); // Receiver
		gunModel[124] = new ModelRendererTurbo(this, 36, 33, textureX, textureY); // Receiver
		gunModel[125] = new ModelRendererTurbo(this, 70, 153, textureX, textureY); // Receiver
		gunModel[126] = new ModelRendererTurbo(this, 54, 135, textureX, textureY); // Receiver
		gunModel[127] = new ModelRendererTurbo(this, 174, 114, textureX, textureY); // Receiver
		gunModel[128] = new ModelRendererTurbo(this, 108, 43, textureX, textureY); // Receiver
		gunModel[129] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Receiver
		gunModel[130] = new ModelRendererTurbo(this, 142, 43, textureX, textureY); // Receiver
		gunModel[131] = new ModelRendererTurbo(this, 36, 148, textureX, textureY); // Receiver
		gunModel[132] = new ModelRendererTurbo(this, 104, 81, textureX, textureY); // Receiver
		gunModel[133] = new ModelRendererTurbo(this, 176, 150, textureX, textureY); // Receiver
		gunModel[134] = new ModelRendererTurbo(this, 176, 43, textureX, textureY); // Receiver
		gunModel[135] = new ModelRendererTurbo(this, 66, 49, textureX, textureY); // Receiver
		gunModel[136] = new ModelRendererTurbo(this, 126, 150, textureX, textureY); // Receiver
		gunModel[137] = new ModelRendererTurbo(this, 184, 112, textureX, textureY); // Fire selector
		gunModel[138] = new ModelRendererTurbo(this, 0, 70, textureX, textureY); // Ejection port
		gunModel[139] = new ModelRendererTurbo(this, 186, 52, textureX, textureY); // Ejection port
		gunModel[140] = new ModelRendererTurbo(this, 118, 71, textureX, textureY); // Ejection port
		gunModel[141] = new ModelRendererTurbo(this, 0, 123, textureX, textureY); // Forward assist
		gunModel[142] = new ModelRendererTurbo(this, 42, 123, textureX, textureY); // Forward assist
		gunModel[143] = new ModelRendererTurbo(this, 0, 123, textureX, textureY); // Forward assist
		gunModel[144] = new ModelRendererTurbo(this, 56, 123, textureX, textureY); // Bolt catch
		gunModel[145] = new ModelRendererTurbo(this, 122, 123, textureX, textureY); // Bolt catch
		gunModel[146] = new ModelRendererTurbo(this, 56, 123, textureX, textureY); // Bolt catch
		gunModel[147] = new ModelRendererTurbo(this, 116, 129, textureX, textureY); // Upper receiver
		gunModel[148] = new ModelRendererTurbo(this, 144, 14, textureX, textureY); // Upper receiver
		gunModel[149] = new ModelRendererTurbo(this, 176, 19, textureX, textureY); // Carry rail
		gunModel[150] = new ModelRendererTurbo(this, 164, 133, textureX, textureY); // Carry rail
		gunModel[151] = new ModelRendererTurbo(this, 120, 29, textureX, textureY); // Carry rail
		gunModel[152] = new ModelRendererTurbo(this, 72, 18, textureX, textureY); // Carry rail
		gunModel[153] = new ModelRendererTurbo(this, 154, 10, textureX, textureY); // Carry rail
		gunModel[154] = new ModelRendererTurbo(this, 124, 19, textureX, textureY); // Carry rail
		gunModel[155] = new ModelRendererTurbo(this, 102, 137, textureX, textureY); // Charging handle
		gunModel[156] = new ModelRendererTurbo(this, 138, 137, textureX, textureY); // Charging handle
		gunModel[157] = new ModelRendererTurbo(this, 136, 123, textureX, textureY); // Charging handle
		gunModel[158] = new ModelRendererTurbo(this, 100, 157, textureX, textureY); // Sight tube
		gunModel[159] = new ModelRendererTurbo(this, 110, 157, textureX, textureY); // Sight tube
		gunModel[160] = new ModelRendererTurbo(this, 64, 158, textureX, textureY); // Sight tube
		gunModel[161] = new ModelRendererTurbo(this, 74, 158, textureX, textureY); // Sight tube
		gunModel[162] = new ModelRendererTurbo(this, 84, 158, textureX, textureY); // Sight tube
		gunModel[163] = new ModelRendererTurbo(this, 68, 45, textureX, textureY); // Sight tube
		gunModel[164] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Sight tube
		gunModel[165] = new ModelRendererTurbo(this, 0, 38, textureX, textureY); // Sight tube
		gunModel[166] = new ModelRendererTurbo(this, 120, 38, textureX, textureY); // Sight tube
		gunModel[167] = new ModelRendererTurbo(this, 102, 48, textureX, textureY); // Sight tube
		gunModel[168] = new ModelRendererTurbo(this, 178, 133, textureX, textureY); // Sight mount
		gunModel[169] = new ModelRendererTurbo(this, 192, 133, textureX, textureY); // Sight mount
		gunModel[170] = new ModelRendererTurbo(this, 28, 134, textureX, textureY); // Sight mount
		gunModel[171] = new ModelRendererTurbo(this, 136, 48, textureX, textureY); // Scope mount
		gunModel[172] = new ModelRendererTurbo(this, 34, 44, textureX, textureY); // Scope mount
		gunModel[173] = new ModelRendererTurbo(this, 170, 48, textureX, textureY); // Scope mount
		gunModel[174] = new ModelRendererTurbo(this, 170, 95, textureX, textureY); // Scope objective
		gunModel[175] = new ModelRendererTurbo(this, 50, 97, textureX, textureY); // Scope objective
		gunModel[176] = new ModelRendererTurbo(this, 170, 98, textureX, textureY); // Scope objective
		gunModel[177] = new ModelRendererTurbo(this, 98, 101, textureX, textureY); // Scope objective
		gunModel[178] = new ModelRendererTurbo(this, 98, 104, textureX, textureY); // Scope objective
		gunModel[179] = new ModelRendererTurbo(this, 114, 107, textureX, textureY); // Scope objective
		gunModel[180] = new ModelRendererTurbo(this, 74, 116, textureX, textureY); // Scope objective
		gunModel[181] = new ModelRendererTurbo(this, 74, 119, textureX, textureY); // Scope objective
		gunModel[182] = new ModelRendererTurbo(this, 202, 120, textureX, textureY); // Scope objective
		gunModel[183] = new ModelRendererTurbo(this, 202, 123, textureX, textureY); // Scope objective
		gunModel[184] = new ModelRendererTurbo(this, 116, 124, textureX, textureY); // Scope objective
		gunModel[185] = new ModelRendererTurbo(this, 202, 126, textureX, textureY); // Scope objective
		gunModel[186] = new ModelRendererTurbo(this, 200, 80, textureX, textureY); // Scope lens
		gunModel[187] = new ModelRendererTurbo(this, 186, 150, textureX, textureY); // Scope lens
		gunModel[188] = new ModelRendererTurbo(this, 60, 151, textureX, textureY); // Scope lens
		gunModel[189] = new ModelRendererTurbo(this, 102, 151, textureX, textureY); // Scope lens
		gunModel[190] = new ModelRendererTurbo(this, 80, 162, textureX, textureY); // Scope lens
		gunModel[191] = new ModelRendererTurbo(this, 80, 109, textureX, textureY); // Scope objective
		gunModel[192] = new ModelRendererTurbo(this, 176, 85, textureX, textureY); // Scope objective
		gunModel[193] = new ModelRendererTurbo(this, 20, 86, textureX, textureY); // Scope objective
		gunModel[194] = new ModelRendererTurbo(this, 64, 86, textureX, textureY); // Scope objective
		gunModel[195] = new ModelRendererTurbo(this, 0, 110, textureX, textureY); // Scope objective
		gunModel[196] = new ModelRendererTurbo(this, 126, 144, textureX, textureY); // Scope objective
		gunModel[197] = new ModelRendererTurbo(this, 160, 121, textureX, textureY); // Scope objective
		gunModel[198] = new ModelRendererTurbo(this, 74, 122, textureX, textureY); // Scope objective
		gunModel[199] = new ModelRendererTurbo(this, 88, 122, textureX, textureY); // Scope objective
		gunModel[200] = new ModelRendererTurbo(this, 138, 144, textureX, textureY); // Scope objective
		gunModel[201] = new ModelRendererTurbo(this, 182, 28, textureX, textureY); // Scope tube
		gunModel[202] = new ModelRendererTurbo(this, 44, 75, textureX, textureY); // Scope tube
		gunModel[203] = new ModelRendererTurbo(this, 66, 75, textureX, textureY); // Scope tube
		gunModel[204] = new ModelRendererTurbo(this, 0, 76, textureX, textureY); // Scope tube
		gunModel[205] = new ModelRendererTurbo(this, 118, 77, textureX, textureY); // Scope tube
		gunModel[206] = new ModelRendererTurbo(this, 48, 148, textureX, textureY); // Scope ring
		gunModel[207] = new ModelRendererTurbo(this, 14, 124, textureX, textureY); // Scope ring
		gunModel[208] = new ModelRendererTurbo(this, 102, 124, textureX, textureY); // Scope ring
		gunModel[209] = new ModelRendererTurbo(this, 174, 127, textureX, textureY); // Scope ring
		gunModel[210] = new ModelRendererTurbo(this, 12, 149, textureX, textureY); // Scope ring
		gunModel[211] = new ModelRendererTurbo(this, 80, 153, textureX, textureY); // Scope ring
		gunModel[212] = new ModelRendererTurbo(this, 10, 159, textureX, textureY); // Mount screw
		gunModel[213] = new ModelRendererTurbo(this, 34, 159, textureX, textureY); // Mount screw
		gunModel[214] = new ModelRendererTurbo(this, 44, 159, textureX, textureY); // Mount screw
		gunModel[215] = new ModelRendererTurbo(this, 48, 148, textureX, textureY); // Scope ring
		gunModel[216] = new ModelRendererTurbo(this, 14, 124, textureX, textureY); // Scope ring
		gunModel[217] = new ModelRendererTurbo(this, 102, 124, textureX, textureY); // Scope ring
		gunModel[218] = new ModelRendererTurbo(this, 174, 127, textureX, textureY); // Scope ring
		gunModel[219] = new ModelRendererTurbo(this, 12, 149, textureX, textureY); // Scope ring
		gunModel[220] = new ModelRendererTurbo(this, 80, 153, textureX, textureY); // Scope ring
		gunModel[221] = new ModelRendererTurbo(this, 10, 159, textureX, textureY); // Mount screw
		gunModel[222] = new ModelRendererTurbo(this, 34, 159, textureX, textureY); // Mount screw
		gunModel[223] = new ModelRendererTurbo(this, 176, 159, textureX, textureY); // Mount screw
		gunModel[224] = new ModelRendererTurbo(this, 150, 144, textureX, textureY); // Scope turret
		gunModel[225] = new ModelRendererTurbo(this, 136, 103, textureX, textureY); // Scope turret
		gunModel[226] = new ModelRendererTurbo(this, 152, 103, textureX, textureY); // Scope turret
		gunModel[227] = new ModelRendererTurbo(this, 192, 104, textureX, textureY); // Scope turret
		gunModel[228] = new ModelRendererTurbo(this, 162, 144, textureX, textureY); // Scope turret
		gunModel[229] = new ModelRendererTurbo(this, 188, 127, textureX, textureY); // Scope turret
		gunModel[230] = new ModelRendererTurbo(this, 190, 19, textureX, textureY); // Scope turret
		gunModel[231] = new ModelRendererTurbo(this, 122, 81, textureX, textureY); // Scope turret
		gunModel[232] = new ModelRendererTurbo(this, 140, 82, textureX, textureY); // Scope turret
		gunModel[233] = new ModelRendererTurbo(this, 28, 128, textureX, textureY); // Scope turret
		gunModel[234] = new ModelRendererTurbo(this, 174, 144, textureX, textureY); // Scope turret
		gunModel[235] = new ModelRendererTurbo(this, 32, 105, textureX, textureY); // Scope turret
		gunModel[236] = new ModelRendererTurbo(this, 168, 106, textureX, textureY); // Scope turret
		gunModel[237] = new ModelRendererTurbo(this, 98, 107, textureX, textureY); // Scope turret
		gunModel[238] = new ModelRendererTurbo(this, 186, 144, textureX, textureY); // Scope turret
		gunModel[239] = new ModelRendererTurbo(this, 196, 159, textureX, textureY); // Turret cap
		gunModel[240] = new ModelRendererTurbo(this, 0, 160, textureX, textureY); // Turret cap
		gunModel[241] = new ModelRendererTurbo(this, 196, 159, textureX, textureY); // Turret cap
		gunModel[242] = new ModelRendererTurbo(this, 78, 149, textureX, textureY); // Scope tube
		gunModel[243] = new ModelRendererTurbo(this, 130, 129, textureX, textureY); // Scope tube
		gunModel[244] = new ModelRendererTurbo(this, 14, 130, textureX, textureY); // Scope tube
		gunModel[245] = new ModelRendererTurbo(this, 98, 130, textureX, textureY); // Scope tube
		gunModel[246] = new ModelRendererTurbo(this, 90, 149, textureX, textureY); // Scope tube
		gunModel[247] = new ModelRendererTurbo(this, 22, 75, textureX, textureY); // Sight block
		gunModel[248] = new ModelRendererTurbo(this, 140, 72, textureX, textureY); // Sight block
		gunModel[249] = new ModelRendererTurbo(this, 66, 145, textureX, textureY); // Sight block
		gunModel[250] = new ModelRendererTurbo(this, 38, 92, textureX, textureY); // Sight block
		gunModel[251] = new ModelRendererTurbo(this, 158, 82, textureX, textureY); // Sight block
		gunModel[252] = new ModelRendererTurbo(this, 90, 153, textureX, textureY); // Sight block
		gunModel[253] = new ModelRendererTurbo(this, 198, 112, textureX, textureY); // Sight block
		gunModel[254] = new ModelRendererTurbo(this, 96, 59, textureX, textureY); // Sight block
		gunModel[255] = new ModelRendererTurbo(this, 150, 137, textureX, textureY); // Sight block
		gunModel[256] = new ModelRendererTurbo(this, 32, 113, textureX, textureY); // Sight block
		gunModel[257] = new ModelRendererTurbo(this, 66, 67, textureX, textureY); // Sight block
		gunModel[258] = new ModelRendererTurbo(this, 16, 109, textureX, textureY); // Sight block
		gunModel[259] = new ModelRendererTurbo(this, 150, 128, textureX, textureY); // Emitter
		gunModel[260] = new ModelRendererTurbo(this, 50, 68, textureX, textureY); // Emitter
		gunModel[261] = new ModelRendererTurbo(this, 48, 109, textureX, textureY); // Emitter
		gunModel[262] = new ModelRendererTurbo(this, 64, 109, textureX, textureY); // Emitter
		gunModel[263] = new ModelRendererTurbo(this, 0, 129, textureX, textureY); // Emitter
		gunModel[264] = new ModelRendererTurbo(this, 112, 151, textureX, textureY); // Emitter
		gunModel[265] = new ModelRendererTurbo(this, 162, 137, textureX, textureY); // Emitter
		gunModel[266] = new ModelRendererTurbo(this, 174, 137, textureX, textureY); // Emitter
		gunModel[267] = new ModelRendererTurbo(this, 186, 137, textureX, textureY); // Emitter
		gunModel[268] = new ModelRendererTurbo(this, 34, 153, textureX, textureY); // Emitter
		gunModel[269] = new ModelRendererTurbo(this, 192, 40, textureX, textureY); // Emitter rod
		gunModel[270] = new ModelRendererTurbo(this, 112, 134, textureX, textureY); // Emitter rod
		gunModel[271] = new ModelRendererTurbo(this, 126, 134, textureX, textureY); // Emitter rod
		gunModel[272] = new ModelRendererTurbo(this, 140, 134, textureX, textureY); // Emitter rod
		gunModel[273] = new ModelRendererTurbo(this, 84, 79, textureX, textureY); // Emitter rod
		gunModel[274] = new ModelRendererTurbo(this, 40, 80, textureX, textureY); // Emitter rod
		gunModel[275] = new ModelRendererTurbo(this, 162, 80, textureX, textureY); // Emitter rod
		gunModel[276] = new ModelRendererTurbo(this, 102, 145, textureX, textureY); // Stock block
		gunModel[277] = new ModelRendererTurbo(this, 12, 135, textureX, textureY); // Stock block
		gunModel[278] = new ModelRendererTurbo(this, 114, 145, textureX, textureY); // Stock block
		gunModel[279] = new ModelRendererTurbo(this, 180, 59, textureX, textureY); // Stock block
		gunModel[280] = new ModelRendererTurbo(this, 0, 56, textureX, textureY); // Stock block
		gunModel[281] = new ModelRendererTurbo(this, 124, 65, textureX, textureY); // Stock block
		gunModel[282] = new ModelRendererTurbo(this, 114, 111, textureX, textureY); // Stock block
		gunModel[283] = new ModelRendererTurbo(this, 176, 92, textureX, textureY); // Stock block
		gunModel[284] = new ModelRendererTurbo(this, 114, 137, textureX, textureY); // Stock block
		gunModel[285] = new ModelRendererTurbo(this, 82, 87, textureX, textureY); // Stock block
		gunModel[286] = new ModelRendererTurbo(this, 44, 79, textureX, textureY); // Stock block
		gunModel[287] = new ModelRendererTurbo(this, 66, 135, textureX, textureY); // Stock block
		gunModel[288] = new ModelRendererTurbo(this, 42, 129, textureX, textureY); // Stock block
		gunModel[289] = new ModelRendererTurbo(this, 146, 111, textureX, textureY); // Stock block
		gunModel[290] = new ModelRendererTurbo(this, 56, 129, textureX, textureY); // Stock block
		gunModel[291] = new ModelRendererTurbo(this, 24, 150, textureX, textureY); // Stock
		gunModel[292] = new ModelRendererTurbo(this, 34, 49, textureX, textureY); // Stock
		gunModel[293] = new ModelRendererTurbo(this, 12, 154, textureX, textureY); // Stock
		gunModel[294] = new ModelRendererTurbo(this, 44, 153, textureX, textureY); // Stock
		gunModel[295] = new ModelRendererTurbo(this, 0, 135, textureX, textureY); // Stock
		gunModel[296] = new ModelRendererTurbo(this, 0, 155, textureX, textureY); // Stock
		gunModel[297] = new ModelRendererTurbo(this, 136, 150, textureX, textureY); // Stock
		gunModel[298] = new ModelRendererTurbo(this, 178, 65, textureX, textureY); // Stock
		gunModel[299] = new ModelRendererTurbo(this, 146, 150, textureX, textureY); // Stock
		gunModel[300] = new ModelRendererTurbo(this, 166, 150, textureX, textureY); // Stock
		gunModel[301] = new ModelRendererTurbo(this, 96, 66, textureX, textureY); // Stock
		gunModel[302] = new ModelRendererTurbo(this, 156, 150, textureX, textureY); // Stock
		gunModel[303] = new ModelRendererTurbo(this, 38, 86, textureX, textureY); // Trigger guard
		gunModel[304] = new ModelRendererTurbo(this, 118, 66, textureX, textureY); // Trigger guard
		gunModel[305] = new ModelRendererTurbo(this, 134, 29, textureX, textureY); // Trigger guard
		gunModel[306] = new ModelRendererTurbo(this, 154, 134, textureX, textureY); // Trigger guard
		gunModel[307] = new ModelRendererTurbo(this, 28, 64, textureX, textureY); // Trigger guard
		gunModel[308] = new ModelRendererTurbo(this, 204, 14, textureX, textureY); // Trigger
		gunModel[309] = new ModelRendererTurbo(this, 204, 27, textureX, textureY); // Trigger
		gunModel[310] = new ModelRendererTurbo(this, 204, 48, textureX, textureY); // Trigger
		gunModel[311] = new ModelRendererTurbo(this, 184, 106, textureX, textureY); // Grip
		gunModel[312] = new ModelRendererTurbo(this, 122, 117, textureX, textureY); // Grip
		gunModel[313] = new ModelRendererTurbo(this, 70, 129, textureX, textureY); // Grip
		gunModel[314] = new ModelRendererTurbo(this, 200, 73, textureX, textureY); // Grip
		gunModel[315] = new ModelRendererTurbo(this, 118, 161, textureX, textureY); // Grip
		gunModel[316] = new ModelRendererTurbo(this, 0, 87, textureX, textureY); // Grip
		gunModel[317] = new ModelRendererTurbo(this, 136, 161, textureX, textureY); // Grip
		gunModel[318] = new ModelRendererTurbo(this, 144, 161, textureX, textureY); // Grip
		gunModel[319] = new ModelRendererTurbo(this, 122, 89, textureX, textureY); // Grip
		gunModel[320] = new ModelRendererTurbo(this, 94, 161, textureX, textureY); // Grip
		gunModel[321] = new ModelRendererTurbo(this, 152, 161, textureX, textureY); // Grip
		gunModel[322] = new ModelRendererTurbo(this, 64, 79, textureX, textureY); // Grip
		gunModel[323] = new ModelRendererTurbo(this, 102, 161, textureX, textureY); // Grip
		gunModel[324] = new ModelRendererTurbo(this, 64, 162, textureX, textureY); // Grip
		gunModel[325] = new ModelRendererTurbo(this, 28, 68, textureX, textureY); // Grip
		gunModel[326] = new ModelRendererTurbo(this, 10, 163, textureX, textureY); // Grip
		gunModel[327] = new ModelRendererTurbo(this, 34, 163, textureX, textureY); // Grip
		gunModel[328] = new ModelRendererTurbo(this, 140, 78, textureX, textureY); // Grip
		gunModel[329] = new ModelRendererTurbo(this, 110, 161, textureX, textureY); // Grip
		gunModel[330] = new ModelRendererTurbo(this, 42, 163, textureX, textureY); // Grip
		gunModel[331] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Grip
		gunModel[332] = new ModelRendererTurbo(this, 72, 162, textureX, textureY); // Grip
		gunModel[333] = new ModelRendererTurbo(this, 176, 163, textureX, textureY); // Grip
		gunModel[334] = new ModelRendererTurbo(this, 84, 129, textureX, textureY); // Grip
		gunModel[335] = new ModelRendererTurbo(this, 166, 160, textureX, textureY); // Grip ring
		gunModel[336] = new ModelRendererTurbo(this, 186, 160, textureX, textureY); // Grip ring
		gunModel[337] = new ModelRendererTurbo(this, 54, 161, textureX, textureY); // Grip ring

		gunModel[0].addShapeBox(18.31F, -3.606F, -0.082F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -0.873F, -0.041F, -0.803F, -0.873F, -0.041F, -0.803F, -0.873F, -0.877F, 0F, -0.873F, -0.877F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(18.31F, -3.606F, 0.041F, 1, 1, 1, 0F, 0F, 0F, -0.041F, -0.803F, 0F, -0.041F, -0.803F, -0.097F, -0.825F, 0F, -0.097F, -0.825F, 0F, -0.873F, 0F, -0.803F, -0.873F, 0F, -0.803F, -0.824F, -0.933F, 0F, -0.824F, -0.933F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(18.31F, -3.509F, 0.108F, 1, 1, 1, 0F, 0F, 0F, -0.108F, -0.803F, 0F, -0.108F, -0.803F, -0.157F, -0.841F, 0F, -0.157F, -0.841F, 0F, -0.921F, 0F, -0.803F, -0.921F, 0F, -0.803F, -0.843F, -0.975F, 0F, -0.843F, -0.975F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(18.31F, -3.352F, 0.108F, 1, 1, 1, 0F, 0F, 0F, -0.159F, -0.803F, 0F, -0.159F, -0.803F, -0.157F, -0.892F, 0F, -0.157F, -0.892F, 0F, -1F, -0.025F, -0.803F, -1F, -0.025F, -0.803F, -0.922F, -1F, 0F, -0.922F, -1F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(18.31F, -3.274F, 0.041F, 1, 1, 1, 0F, 0F, -0.079F, -0.175F, -0.803F, -0.079F, -0.175F, -0.803F, -0.175F, -0.959F, 0F, -0.175F, -0.959F, 0F, -1F, -0.067F, -0.803F, -1F, -0.067F, -0.803F, -0.951F, -1F, 0F, -0.951F, -1F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(18.31F, -3.225F, -0.082F, 1, 1, 1, 0F, 0F, -0.126F, -0.164F, -0.803F, -0.126F, -0.164F, -0.803F, -0.126F, -1F, 0F, -0.126F, -1F, 0F, -1F, -0.123F, -0.803F, -1F, -0.123F, -0.803F, -1F, -0.959F, 0F, -1F, -0.959F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(18.31F, -3.274F, -0.216F, 1, 1, 1, 0F, 0F, -0.175F, -0.134F, -0.803F, -0.175F, -0.134F, -0.803F, -0.079F, -1F, 0F, -0.079F, -1F, 0F, -0.951F, -0.175F, -0.803F, -0.951F, -0.175F, -0.803F, -1F, -0.892F, 0F, -1F, -0.892F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(18.31F, -3.352F, -0.267F, 1, 1, 1, 0F, 0F, -0.157F, -0.051F, -0.803F, -0.157F, -0.051F, -0.803F, 0F, -1F, 0F, 0F, -1F, 0F, -0.922F, -0.159F, -0.803F, -0.922F, -0.159F, -0.803F, -1F, -0.866F, 0F, -1F, -0.866F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(18.31F, -3.509F, -0.267F, 1, 1, 1, 0F, 0F, -0.157F, 0F, -0.803F, -0.157F, 0F, -0.803F, 0F, -0.949F, 0F, 0F, -0.949F, 0F, -0.843F, -0.134F, -0.803F, -0.843F, -0.134F, -0.803F, -0.921F, -0.841F, 0F, -0.921F, -0.841F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(18.31F, -3.606F, -0.216F, 1, 1, 1, 0F, 0F, -0.097F, 0F, -0.803F, -0.097F, 0F, -0.803F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -0.824F, -0.108F, -0.803F, -0.824F, -0.108F, -0.803F, -0.873F, -0.825F, 0F, -0.873F, -0.825F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(18.31F, -3.493F, -0.141F, 1, 1, 2, 0F, 0F, 0F, -0.083F, -0.916F, 0F, -0.083F, -0.916F, 0F, -1.801F, 0F, 0F, -1.801F, 0F, -0.917F, 0F, -0.916F, -0.917F, 0F, -0.916F, -0.917F, -1.718F, 0F, -0.917F, -1.718F); // Bore
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(18.31F, -3.41F, -0.141F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.916F, 0F, 0F, -0.916F, 0F, -1.718F, 0F, 0F, -1.718F, 0F, -0.884F, 0F, -0.916F, -0.884F, 0F, -0.916F, -0.884F, -1.718F, 0F, -0.884F, -1.718F); // Bore
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(18.31F, -3.294F, -0.141F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.916F, 0F, 0F, -0.916F, 0F, -1.718F, 0F, 0F, -1.718F, 0F, -0.917F, -0.083F, -0.916F, -0.917F, -0.083F, -0.916F, -0.917F, -1.801F, 0F, -0.917F, -1.801F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(18.113F, -3.678F, -0.276F, 2, 2, 3, 0F, 0F, 0F, -0.163F, -1.775F, 0F, -0.163F, -1.775F, 0F, -2.612F, 0F, 0F, -2.612F, 0F, -1.882F, 0F, -1.775F, -1.882F, 0F, -1.775F, -1.882F, -2.449F, 0F, -1.882F, -2.449F); // Muzzle
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(18.113F, -3.55F, -0.345F, 2, 2, 4, 0F, 0F, 0F, -0.062F, -1.775F, 0F, -0.062F, -1.775F, 0F, -3.372F, 0F, 0F, -3.372F, 0F, -1.808F, 0F, -1.775F, -1.808F, 0F, -1.775F, -1.808F, -3.31F, 0F, -1.808F, -3.31F); // Muzzle
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(18.113F, -3.346F, -0.345F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.775F, 0F, 0F, -1.775F, 0F, -3.31F, 0F, 0F, -3.31F, 0F, -1.809F, -0.062F, -1.775F, -1.809F, -0.062F, -1.775F, -1.809F, -3.372F, 0F, -1.809F, -3.372F); // Muzzle
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(18.113F, -3.145F, -0.276F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.775F, 0F, 0F, -1.775F, 0F, -2.448F, 0F, 0F, -2.448F, 0F, -1.861F, -0.163F, -1.775F, -1.861F, -0.163F, -1.775F, -1.861F, -2.611F, 0F, -1.861F, -2.611F); // Muzzle
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(17.127F, -3.662F, -0.264F, 6, 2, 3, 0F, 0F, 0F, -0.163F, -4.986F, 0F, -0.163F, -4.986F, 0F, -2.635F, 0F, 0F, -2.635F, 0F, -1.882F, 0F, -4.986F, -1.882F, 0F, -4.986F, -1.882F, -2.472F, 0F, -1.882F, -2.472F); // Front sight base
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(17.127F, -3.544F, -0.326F, 6, 2, 4, 0F, 0F, 0F, -0.062F, -4.986F, 0F, -0.062F, -4.986F, 0F, -3.41F, 0F, 0F, -3.41F, 0F, -1.808F, 0F, -4.986F, -1.808F, 0F, -4.986F, -1.808F, -3.348F, 0F, -1.808F, -3.348F); // Front sight base
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(17.127F, -3.352F, -0.326F, 6, 2, 4, 0F, 0F, 0F, 0F, -4.986F, 0F, 0F, -4.986F, 0F, -3.348F, 0F, 0F, -3.348F, 0F, -1.809F, -0.062F, -4.986F, -1.809F, -0.062F, -4.986F, -1.809F, -3.41F, 0F, -1.809F, -3.41F); // Front sight base
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(17.127F, -3.161F, -0.264F, 6, 2, 3, 0F, 0F, 0F, 0F, -4.986F, 0F, 0F, -4.986F, 0F, -2.472F, 0F, 0F, -2.472F, 0F, -1.881F, -0.163F, -4.986F, -1.881F, -0.163F, -4.986F, -1.881F, -2.635F, 0F, -1.881F, -2.635F); // Front sight base
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(17.239F, -4.451F, -0.101F, 4, 5, 2, 0F, 0F, -0.676F, 0F, -3.69F, 0F, 0F, -3.69F, 0F, -1.798F, 0F, -0.676F, -1.798F, 0F, -4.098F, 0F, -3.69F, -4.098F, 0F, -3.69F, -4.098F, -1.798F, 0F, -4.098F, -1.798F); // Front sight
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(17.549F, -4.592F, -0.101F, 2, 6, 2, 0F, 0F, -0.141F, 0F, -1.831F, 0F, 0F, -1.831F, 0F, -1.798F, 0F, -0.141F, -1.798F, 0F, -4.957F, 0F, -1.831F, -4.957F, 0F, -1.831F, -4.957F, -1.798F, 0F, -4.957F, -1.798F); // Front sight
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(17.718F, -4.592F, -0.101F, 2, 6, 2, 0F, 0F, 0F, 0F, -1.718F, 0F, 0F, -1.718F, 0F, -1.798F, 0F, 0F, -1.798F, 0F, -4.957F, 0F, -1.718F, -4.957F, 0F, -1.718F, -4.957F, -1.798F, 0F, -4.957F, -1.798F); // Front sight
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(18F, -4.592F, -0.101F, 1, 6, 2, 0F, 0F, 0F, 0F, -0.887F, -0.141F, 0F, -0.887F, -0.141F, -1.798F, 0F, 0F, -1.798F, 0F, -4.957F, 0F, -0.887F, -4.957F, 0F, -0.887F, -4.957F, -1.798F, 0F, -4.957F, -1.798F); // Front sight
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(18.113F, -4.451F, -0.101F, 5, 5, 2, 0F, 0F, 0F, 0F, -4.986F, -0.845F, 0F, -4.986F, -0.845F, -1.798F, 0F, 0F, -1.798F, 0F, -4.098F, 0F, -4.986F, -4.098F, 0F, -4.986F, -4.098F, -1.798F, 0F, -4.098F, -1.798F); // Front sight
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(14.141F, -3.577F, -0.18F, 16, 1, 2, 0F, 0F, 0F, -0.111F, -12.958F, 0F, -0.111F, -12.958F, 0F, -1.751F, 0F, 0F, -1.751F, 0F, -0.92F, 0F, -12.958F, -0.92F, 0F, -12.958F, -0.92F, -1.64F, 0F, -0.92F, -1.64F); // Barrel
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(14.141F, -3.497F, -0.222F, 16, 1, 3, 0F, 0F, 0F, -0.042F, -12.958F, 0F, -0.042F, -12.958F, 0F, -2.598F, 0F, 0F, -2.598F, 0F, -0.869F, 0F, -12.958F, -0.869F, 0F, -12.958F, -0.869F, -2.556F, 0F, -0.869F, -2.556F); // Barrel
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(14.141F, -3.366F, -0.222F, 16, 1, 3, 0F, 0F, 0F, 0F, -12.958F, 0F, 0F, -12.958F, 0F, -2.556F, 0F, 0F, -2.556F, 0F, -0.87F, -0.042F, -12.958F, -0.87F, -0.042F, -12.958F, -0.87F, -2.598F, 0F, -0.87F, -2.598F); // Barrel
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(14.141F, -3.236F, -0.18F, 16, 1, 2, 0F, 0F, 0F, 0F, -12.958F, 0F, 0F, -12.958F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -0.919F, -0.111F, -12.958F, -0.919F, -0.111F, -12.958F, -0.919F, -1.751F, 0F, -0.919F, -1.751F); // Barrel
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(7.718F, -3.521F, -0.24F, 33, 1, 3, 0F, 0F, 0F, -0.148F, -26.521F, 0F, -0.148F, -26.521F, 0F, -2.668F, 0F, 0F, -2.668F, 0F, -0.893F, 0F, -26.521F, -0.893F, 0F, -26.521F, -0.893F, -2.52F, 0F, -0.893F, -2.52F); // Barrel shroud
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(7.718F, -3.414F, -0.296F, 33, 1, 3, 0F, 0F, 0F, -0.056F, -26.521F, 0F, -0.056F, -26.521F, 0F, -2.464F, 0F, 0F, -2.464F, 0F, -0.825F, 0F, -26.521F, -0.825F, 0F, -26.521F, -0.825F, -2.408F, 0F, -0.825F, -2.408F); // Barrel shroud
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(7.718F, -3.239F, -0.296F, 33, 1, 3, 0F, 0F, 0F, 0F, -26.521F, 0F, 0F, -26.521F, 0F, -2.408F, 0F, 0F, -2.408F, 0F, -0.826F, -0.056F, -26.521F, -0.826F, -0.056F, -26.521F, -0.826F, -2.464F, 0F, -0.826F, -2.464F); // Barrel shroud
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(7.718F, -3.065F, -0.24F, 33, 1, 3, 0F, 0F, 0F, 0F, -26.521F, 0F, 0F, -26.521F, 0F, -2.52F, 0F, 0F, -2.52F, 0F, -0.893F, -0.148F, -26.521F, -0.893F, -0.148F, -26.521F, -0.893F, -2.668F, 0F, -0.893F, -2.668F); // Barrel shroud
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(5.352F, -4.18F, -0.194F, 49, 1, 2, 0F, 0F, 0F, -0.123F, -39.31F, 0F, -0.123F, -39.31F, 0F, -1.735F, 0F, 0F, -1.735F, 0F, -0.929F, 0F, -39.31F, -0.929F, 0F, -39.31F, -0.929F, -1.612F, 0F, -0.929F, -1.612F); // Upper tube
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(5.352F, -4.109F, -0.265F, 49, 1, 3, 0F, 0F, 0F, -0.071F, -39.31F, 0F, -0.071F, -39.31F, 0F, -2.541F, 0F, 0F, -2.541F, 0F, -0.877F, 0F, -39.31F, -0.877F, 0F, -39.31F, -0.877F, -2.47F, 0F, -0.877F, -2.47F); // Upper tube
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(5.352F, -3.986F, -0.265F, 49, 1, 3, 0F, 0F, 0F, 0F, -39.31F, 0F, 0F, -39.31F, 0F, -2.47F, 0F, 0F, -2.47F, 0F, -0.859F, 0F, -39.31F, -0.859F, 0F, -39.31F, -0.859F, -2.47F, 0F, -0.859F, -2.47F); // Upper tube
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(5.352F, -3.845F, -0.265F, 49, 1, 3, 0F, 0F, 0F, 0F, -39.31F, 0F, 0F, -39.31F, 0F, -2.47F, 0F, 0F, -2.47F, 0F, -0.877F, -0.071F, -39.31F, -0.877F, -0.071F, -39.31F, -0.877F, -2.541F, 0F, -0.877F, -2.541F); // Upper tube
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(5.352F, -3.722F, -0.194F, 49, 1, 2, 0F, 0F, 0F, 0F, -39.31F, 0F, 0F, -39.31F, 0F, -1.612F, 0F, 0F, -1.612F, 0F, -0.929F, -0.123F, -39.31F, -0.929F, -0.123F, -39.31F, -0.929F, -1.735F, 0F, -0.929F, -1.735F); // Upper tube
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(15.042F, -4.18F, -0.194F, 2, 1, 2, 0F, 0F, 0F, -0.123F, -1.803F, -0.039F, -0.134F, -1.803F, -0.039F, -1.746F, 0F, 0F, -1.735F, 0F, -0.929F, 0F, -1.803F, -0.9F, -0.029F, -1.803F, -0.9F, -1.641F, 0F, -0.929F, -1.612F); // Upper tube
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(15.042F, -4.109F, -0.265F, 2, 1, 3, 0F, 0F, 0F, -0.071F, -1.803F, -0.029F, -0.1F, -1.803F, -0.029F, -2.57F, 0F, 0F, -2.541F, 0F, -0.877F, 0F, -1.803F, -0.867F, -0.04F, -1.803F, -0.867F, -2.51F, 0F, -0.877F, -2.47F); // Upper tube
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(15.042F, -3.986F, -0.265F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.803F, -0.01F, -0.04F, -1.803F, -0.01F, -2.51F, 0F, 0F, -2.47F, 0F, -0.859F, 0F, -1.803F, -0.869F, -0.04F, -1.803F, -0.869F, -2.51F, 0F, -0.859F, -2.47F); // Upper tube
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(15.042F, -3.855F, -0.265F, 2, 1, 3, 0F, 0F, -0.01F, 0F, -1.803F, 0F, -0.04F, -1.803F, 0F, -2.51F, 0F, -0.01F, -2.47F, 0F, -0.867F, -0.071F, -1.803F, -0.896F, -0.1F, -1.803F, -0.896F, -2.57F, 0F, -0.867F, -2.541F); // Upper tube
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(15.042F, -3.751F, -0.194F, 2, 1, 2, 0F, 0F, -0.029F, 0F, -1.803F, 0F, -0.029F, -1.803F, 0F, -1.641F, 0F, -0.029F, -1.612F, 0F, -0.9F, -0.123F, -1.803F, -0.939F, -0.134F, -1.803F, -0.939F, -1.746F, 0F, -0.9F, -1.735F); // Upper tube
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(6.028F, -3.718F, -0.141F, 39, 2, 2, 0F, 0F, 0F, 0F, -31.338F, 0F, 0F, -31.338F, 0F, -1.718F, 0F, 0F, -1.718F, 0F, -1.747F, 0F, -31.338F, -1.747F, 0F, -31.338F, -1.747F, -1.718F, 0F, -1.747F, -1.718F); // Tube bridge
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(7.775F, -3.352F, -0.351F, 10, 2, 4, 0F, 0F, 0F, -0.223F, -8.029F, 0F, -0.223F, -8.029F, 0F, -3.521F, 0F, 0F, -3.521F, 0F, -1.872F, 0F, -8.029F, -1.872F, 0F, -8.029F, -1.872F, -3.298F, 0F, -1.872F, -3.298F); // Hand guard
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(7.775F, -3.224F, -0.479F, 10, 2, 5, 0F, 0F, 0F, -0.128F, -8.029F, 0F, -0.128F, -8.029F, 0F, -4.17F, 0F, 0F, -4.17F, 0F, -1.778F, 0F, -8.029F, -1.778F, 0F, -8.029F, -1.778F, -4.042F, 0F, -1.778F, -4.042F); // Hand guard
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(7.775F, -3.002F, -0.479F, 10, 2, 5, 0F, 0F, 0F, 0F, -8.029F, 0F, 0F, -8.029F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.743F, 0F, -8.029F, -1.743F, 0F, -8.029F, -1.743F, -4.042F, 0F, -1.743F, -4.042F); // Hand guard
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(7.775F, -2.745F, -0.479F, 10, 2, 5, 0F, 0F, 0F, 0F, -8.029F, 0F, 0F, -8.029F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.778F, -0.128F, -8.029F, -1.778F, -0.128F, -8.029F, -1.778F, -4.17F, 0F, -1.778F, -4.17F); // Hand guard
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(7.775F, -2.523F, -0.351F, 10, 2, 4, 0F, 0F, 0F, 0F, -8.029F, 0F, 0F, -8.029F, 0F, -3.298F, 0F, 0F, -3.298F, 0F, -1.871F, -0.223F, -8.029F, -1.871F, -0.223F, -8.029F, -1.871F, -3.521F, 0F, -1.871F, -3.521F); // Hand guard
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(9.634F, -3.254F, -0.361F, 19, 2, 4, 0F, 0F, 0F, -0.229F, -15.282F, 0F, -0.229F, -15.282F, 0F, -3.507F, 0F, 0F, -3.507F, 0F, -1.867F, 0F, -15.282F, -1.867F, 0F, -15.282F, -1.867F, -3.278F, 0F, -1.867F, -3.278F); // Fore grip
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(9.634F, -3.121F, -0.493F, 19, 2, 5, 0F, 0F, 0F, -0.132F, -15.282F, 0F, -0.132F, -15.282F, 0F, -4.146F, 0F, 0F, -4.146F, 0F, -1.772F, 0F, -15.282F, -1.772F, 0F, -15.282F, -1.772F, -4.014F, 0F, -1.772F, -4.014F); // Fore grip
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(9.634F, -2.893F, -0.493F, 19, 2, 5, 0F, 0F, 0F, 0F, -15.282F, 0F, 0F, -15.282F, 0F, -4.014F, 0F, 0F, -4.014F, 0F, -1.735F, 0F, -15.282F, -1.735F, 0F, -15.282F, -1.735F, -4.014F, 0F, -1.735F, -4.014F); // Fore grip
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(9.634F, -2.628F, -0.493F, 19, 2, 5, 0F, 0F, 0F, 0F, -15.282F, 0F, 0F, -15.282F, 0F, -4.014F, 0F, 0F, -4.014F, 0F, -1.772F, -0.132F, -15.282F, -1.772F, -0.132F, -15.282F, -1.772F, -4.146F, 0F, -1.772F, -4.146F); // Fore grip
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(9.634F, -2.4F, -0.361F, 19, 2, 4, 0F, 0F, 0F, 0F, -15.282F, 0F, 0F, -15.282F, 0F, -3.278F, 0F, 0F, -3.278F, 0F, -1.868F, -0.229F, -15.282F, -1.868F, -0.229F, -15.282F, -1.868F, -3.507F, 0F, -1.868F, -3.507F); // Fore grip
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(9.69F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(9.69F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(9.69F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(9.69F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(9.69F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(10.059F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(10.059F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(10.059F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(10.059F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(10.059F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(10.428F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(10.428F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(10.428F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(10.428F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(10.428F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(10.797F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(10.797F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(10.797F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(10.797F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(10.797F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(11.166F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(11.166F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(11.166F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(11.166F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(11.166F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(11.535F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(11.535F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(11.535F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(11.535F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(11.535F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(11.904F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(11.904F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(11.904F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(11.904F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(11.904F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(12.273F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(12.273F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(12.273F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(12.273F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(12.273F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(12.642F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(12.642F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(12.642F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(12.642F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(12.642F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(13.011F, -3.361F, -0.439F, 2, 2, 5, 0F, 0F, 0F, -0.278F, -1.76F, 0F, -0.278F, -1.76F, 0F, -4.4F, 0F, 0F, -4.4F, 0F, -1.839F, 0F, -1.76F, -1.839F, 0F, -1.76F, -1.839F, -4.122F, 0F, -1.839F, -4.122F); // Fore grip ring
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(13.011F, -3.2F, -0.6F, 2, 2, 6, 0F, 0F, 0F, -0.161F, -1.76F, 0F, -0.161F, -1.76F, 0F, -4.961F, 0F, 0F, -4.961F, 0F, -1.721F, 0F, -1.76F, -1.721F, 0F, -1.76F, -1.721F, -4.8F, 0F, -1.721F, -4.8F); // Fore grip ring
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(13.011F, -2.921F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.679F, 0F, -1.76F, -1.679F, 0F, -1.76F, -1.679F, -4.8F, 0F, -1.679F, -4.8F); // Fore grip ring
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(13.011F, -2.6F, -0.6F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -1.721F, -0.161F, -1.76F, -1.721F, -0.161F, -1.76F, -1.721F, -4.961F, 0F, -1.721F, -4.961F); // Fore grip ring
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(13.011F, -2.321F, -0.439F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.76F, 0F, 0F, -1.76F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.84F, -0.278F, -1.76F, -1.84F, -0.278F, -1.76F, -1.84F, -4.4F, 0F, -1.84F, -4.4F); // Fore grip ring
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(13.662F, -3.07F, -0.113F, 2, 1, 2, 0F, -0.082F, 0F, 0F, -1.801F, 0F, 0F, -1.801F, 0F, -1.774F, -0.082F, 0F, -1.774F, 0F, -0.918F, 0F, -1.718F, -0.918F, 0F, -1.718F, -0.918F, -1.774F, 0F, -0.918F, -1.774F); // Sling stud
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(13.662F, -2.988F, -0.113F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.718F, 0F, 0F, -1.718F, 0F, -1.774F, 0F, 0F, -1.774F, 0F, -0.883F, 0F, -1.718F, -0.883F, 0F, -1.718F, -0.883F, -1.774F, 0F, -0.883F, -1.774F); // Sling stud
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(13.662F, -2.871F, -0.113F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.718F, 0F, 0F, -1.718F, 0F, -1.774F, 0F, 0F, -1.774F, -0.082F, -0.918F, 0F, -1.801F, -0.918F, 0F, -1.801F, -0.918F, -1.774F, -0.082F, -0.918F, -1.774F); // Sling stud
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(5.07F, -3.408F, -0.451F, 13, 1, 5, 0F, 0F, 0F, -0.068F, -10.408F, 0F, -0.068F, -10.408F, 0F, -4.166F, 0F, 0F, -4.166F, 0F, -0.916F, 0F, -10.408F, -0.916F, 0F, -10.408F, -0.916F, -4.098F, 0F, -0.916F, -4.098F); // Hand guard block
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(5.07F, -3.324F, -0.451F, 13, 8, 5, 0F, 0F, 0F, 0F, -10.408F, 0F, 0F, -10.408F, 0F, -4.098F, 0F, 0F, -4.098F, 0F, -6.535F, 0F, -10.408F, -6.479F, 0F, -10.408F, -6.479F, -4.098F, 0F, -6.535F, -4.098F); // Hand guard block
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(5.07F, -1.859F, -0.451F, 13, 1, 5, 0F, 0F, 0F, 0F, -10.408F, -0.056F, 0F, -10.408F, -0.056F, -4.098F, 0F, 0F, -4.098F, 0F, -0.916F, -0.068F, -10.408F, -0.859F, -0.068F, -10.408F, -0.859F, -4.166F, 0F, -0.916F, -4.166F); // Hand guard block
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(7.662F, -3.408F, -0.451F, 1, 1, 5, 0F, 0F, 0F, -0.068F, -0.859F, -0.084F, -0.068F, -0.859F, -0.084F, -4.166F, 0F, 0F, -4.166F, 0F, -0.916F, 0F, -0.859F, -0.831F, 0F, -0.859F, -0.831F, -4.098F, 0F, -0.916F, -4.098F); // Hand guard block
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(7.662F, -3.324F, -0.451F, 1, 8, 5, 0F, 0F, 0F, 0F, -0.859F, -0.085F, 0F, -0.859F, -0.085F, -4.098F, 0F, 0F, -4.098F, 0F, -6.479F, 0F, -0.859F, -6.535F, 0F, -0.859F, -6.535F, -4.098F, 0F, -6.479F, -4.098F); // Hand guard block
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(7.662F, -1.859F, -0.451F, 1, 1, 5, 0F, 0F, -0.056F, 0F, -0.859F, 0F, 0F, -0.859F, 0F, -4.098F, 0F, -0.056F, -4.098F, 0F, -0.859F, -0.068F, -0.859F, -0.916F, -0.068F, -0.859F, -0.916F, -4.166F, 0F, -0.859F, -4.166F); // Hand guard block
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(6.113F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.916F, 0F, 0F, -0.916F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.916F, -2.296F, 0F, -0.916F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(6.256F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.915F, 0F, 0F, -0.915F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.915F, -2.296F, 0F, -0.915F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(6.4F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.915F, 0F, 0F, -0.915F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.915F, -2.296F, 0F, -0.915F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(6.544F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.916F, 0F, 0F, -0.916F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.916F, -2.296F, 0F, -0.916F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(6.687F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.915F, 0F, 0F, -0.915F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.915F, -2.296F, 0F, -0.915F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(6.831F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.916F, 0F, 0F, -0.916F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.916F, -2.296F, 0F, -0.916F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(6.975F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.916F, 0F, 0F, -0.916F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.916F, -2.296F, 0F, -0.916F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(7.118F, -2.732F, -0.507F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.915F, 0F, 0F, -0.915F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -2.296F, 0F, -0.915F, -2.296F, 0F, -0.915F, -2.296F, -3.986F, 0F, -2.296F, -3.986F); // Cooling rib
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(-0.479F, -3.69F, -0.38F, 4, 1, 4, 0F, 0F, -0.056F, -0.056F, -3.352F, 0F, -0.056F, -3.352F, 0F, -3.296F, 0F, -0.056F, -3.296F, 0F, -0.873F, 0F, -3.352F, -0.93F, 0F, -3.352F, -0.93F, -3.24F, 0F, -0.873F, -3.24F); // Receiver
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(-0.479F, -3.62F, -0.38F, 4, 8, 4, 0F, 0F, -0.057F, 0F, -3.352F, 0F, 0F, -3.352F, 0F, -3.24F, 0F, -0.057F, -3.24F, 0F, -6.76F, 0F, -3.352F, -6.479F, 0F, -3.352F, -6.479F, -3.24F, 0F, -6.76F, -3.24F); // Receiver
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(-0.479F, -2.38F, -0.38F, 1, 4, 4, 0F, 0F, -0.07F, -0.056F, -1F, 0F, 0F, -1F, 0F, -3.24F, 0F, -0.07F, -3.296F, -0.648F, -3.648F, -0.056F, -0.352F, -3.719F, 0F, -0.352F, -3.719F, -3.24F, -0.648F, -3.648F, -3.296F); // Receiver
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(0.169F, -3.69F, -0.38F, 1, 1, 4, 0F, 0F, 0F, -0.056F, -0.831F, 0F, -0.056F, -0.831F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -0.93F, 0F, -0.831F, -0.93F, 0F, -0.831F, -0.93F, -3.24F, 0F, -0.93F, -3.24F); // Receiver
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(0.169F, -3.62F, -0.38F, 2, 9, 4, 0F, 0F, 0F, 0F, -1.831F, 0F, 0F, -1.831F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -7.479F, 0F, -1.831F, -7.281F, 0F, -1.831F, -7.281F, -3.24F, 0F, -7.479F, -3.24F); // Receiver
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(0.169F, -2.099F, -0.38F, 1, 2, 4, 0F, 0F, -0.071F, -0.056F, -1F, 0F, 0F, -1F, 0F, -3.24F, 0F, -0.071F, -3.296F, -0.169F, -1.732F, -0.056F, -0.831F, -1.802F, 0F, -0.831F, -1.802F, -3.24F, -0.169F, -1.732F, -3.296F); // Receiver
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(0.338F, -3.69F, -0.38F, 13, 1, 4, 0F, 0F, 0F, -0.056F, -10.577F, 0F, -0.056F, -10.577F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -0.93F, 0F, -10.577F, -0.93F, 0F, -10.577F, -0.93F, -3.24F, 0F, -0.93F, -3.24F); // Receiver
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(0.338F, -3.62F, -0.38F, 13, 9, 4, 0F, 0F, 0F, 0F, -10.577F, 0F, 0F, -10.577F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -7.281F, 0F, -10.577F, -7.281F, 0F, -10.577F, -7.281F, -3.24F, 0F, -7.281F, -3.24F); // Receiver
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(0.338F, -1.901F, -0.38F, 13, 1, 4, 0F, 0F, 0F, 0F, -10.577F, 0F, 0F, -10.577F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -0.93F, -0.056F, -10.577F, -0.93F, -0.056F, -10.577F, -0.93F, -3.296F, 0F, -0.93F, -3.296F); // Receiver
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(2.761F, -3.69F, -0.38F, 2, 1, 4, 0F, 0F, 0F, -0.056F, -1.747F, 0F, -0.056F, -1.747F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -0.93F, 0F, -1.747F, -0.93F, 0F, -1.747F, -0.93F, -3.24F, 0F, -0.93F, -3.24F); // Receiver
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(2.761F, -3.62F, -0.38F, 5, 14, 4, 0F, 0F, 0F, 0F, -4.747F, 0F, 0F, -4.747F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -12.281F, 0F, -4.747F, -11.38F, 0F, -4.747F, -11.38F, -3.24F, 0F, -12.281F, -3.24F); // Receiver
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(2.761F, -1.901F, -0.38F, 1, 5, 4, 0F, 0F, -0.07F, -0.056F, -1F, 0F, 0F, -1F, 0F, -3.24F, 0F, -0.07F, -3.296F, -0.253F, -4.029F, -0.056F, -0.747F, -4.099F, 0F, -0.747F, -4.099F, -3.24F, -0.253F, -4.029F, -3.296F); // Receiver
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(3.014F, -3.69F, -0.38F, 11, 1, 4, 0F, 0F, 0F, -0.056F, -8.944F, 0F, -0.056F, -8.944F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -0.93F, 0F, -8.944F, -0.93F, 0F, -8.944F, -0.93F, -3.24F, 0F, -0.93F, -3.24F); // Receiver
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(3.014F, -3.62F, -0.38F, 11, 14, 4, 0F, 0F, 0F, 0F, -8.944F, 0F, 0F, -8.944F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -11.38F, 0F, -8.944F, -11.718F, 0F, -8.944F, -11.718F, -3.24F, 0F, -11.38F, -3.24F); // Receiver
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(3.014F, -1.338F, -0.38F, 1, 11, 4, 0F, -2.056F, 0F, 0F, 1.056F, -0.07F, -0.056F, 1.056F, -0.07F, -3.296F, -2.056F, 0F, -3.24F, 0F, -10.662F, 0F, -1F, -10.592F, -0.056F, -1F, -10.592F, -3.296F, 0F, -10.662F, -3.24F); // Receiver
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(0.845F, -2.423F, -0.423F, 2, 3, 5, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -4.154F, 0F, 0F, -4.154F, 0F, -2.388F, 0F, -1.634F, -2.388F, 0F, -1.634F, -2.388F, -4.154F, 0F, -2.388F, -4.154F); // Fire selector
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(3.437F, -3.831F, -0.417F, 6, 1, 5, 0F, 0F, 0F, -0.045F, -4.958F, 0F, -0.045F, -4.958F, 0F, -4.211F, 0F, 0F, -4.211F, 0F, -0.944F, 0F, -4.958F, -0.944F, 0F, -4.958F, -0.944F, -4.166F, 0F, -0.944F, -4.166F); // Ejection port
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(3.437F, -3.775F, -0.417F, 6, 2, 5, 0F, 0F, 0F, 0F, -4.958F, 0F, 0F, -4.958F, 0F, -4.166F, 0F, 0F, -4.166F, 0F, -1.746F, 0F, -4.958F, -1.746F, 0F, -4.958F, -1.746F, -4.166F, 0F, -1.746F, -4.166F); // Ejection port
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(3.437F, -3.521F, -0.417F, 6, 1, 5, 0F, 0F, 0F, 0F, -4.958F, 0F, 0F, -4.958F, 0F, -4.166F, 0F, 0F, -4.166F, 0F, -0.944F, -0.045F, -4.958F, -0.944F, -0.045F, -4.958F, -0.944F, -4.211F, 0F, -0.944F, -4.211F); // Ejection port
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(2.254F, -3.549F, -0.417F, 2, 1, 5, 0F, -0.066F, 0F, 0F, -1.841F, 0F, 0F, -1.841F, 0F, -4.166F, -0.066F, 0F, -4.166F, 0F, -0.934F, 0F, -1.775F, -0.934F, 0F, -1.775F, -0.934F, -4.166F, 0F, -0.934F, -4.166F); // Forward assist
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(2.254F, -3.483F, -0.417F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.775F, 0F, 0F, -1.775F, 0F, -4.166F, 0F, 0F, -4.166F, 0F, -0.907F, 0F, -1.775F, -0.907F, 0F, -1.775F, -0.907F, -4.166F, 0F, -0.907F, -4.166F); // Forward assist
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(2.254F, -3.39F, -0.417F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.775F, 0F, 0F, -1.775F, 0F, -4.166F, 0F, 0F, -4.166F, -0.066F, -0.934F, 0F, -1.841F, -0.934F, 0F, -1.841F, -0.934F, -4.166F, -0.066F, -0.934F, -4.166F); // Forward assist
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(2.732F, -2.93F, -0.437F, 2, 1, 5, 0F, -0.099F, 0F, 0F, -1.761F, 0F, 0F, -1.761F, 0F, -4.126F, -0.099F, 0F, -4.126F, 0F, -0.901F, 0F, -1.662F, -0.901F, 0F, -1.662F, -0.901F, -4.126F, 0F, -0.901F, -4.126F); // Bolt catch
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(2.732F, -2.831F, -0.437F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.662F, 0F, 0F, -1.662F, 0F, -4.126F, 0F, 0F, -4.126F, 0F, -0.86F, 0F, -1.662F, -0.86F, 0F, -1.662F, -0.86F, -4.126F, 0F, -0.86F, -4.126F); // Bolt catch
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(2.732F, -2.691F, -0.437F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.662F, 0F, 0F, -1.662F, 0F, -4.126F, 0F, 0F, -4.126F, -0.099F, -0.901F, 0F, -1.761F, -0.901F, 0F, -1.761F, -0.901F, -4.126F, -0.099F, -0.901F, -4.126F); // Bolt catch
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(-0.451F, -3.803F, -0.282F, 4, 2, 3, 0F, 0F, -0.057F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -2.436F, 0F, -0.057F, -2.436F, 0F, -1.746F, 0F, -3.38F, -1.746F, 0F, -3.38F, -1.746F, -2.436F, 0F, -1.746F, -2.436F); // Upper receiver
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(0.169F, -3.803F, -0.282F, 27, 2, 3, 0F, 0F, 0F, 0F, -21.704F, 0F, 0F, -21.704F, 0F, -2.436F, 0F, 0F, -2.436F, 0F, -1.746F, 0F, -21.704F, -1.746F, 0F, -21.704F, -1.746F, -2.436F, 0F, -1.746F, -2.436F); // Upper receiver
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(-0.028F, -4.07F, -0.183F, 5, 1, 2, 0F, 0F, -0.014F, -0.045F, -4.183F, 0F, -0.045F, -4.183F, 0F, -1.679F, 0F, -0.014F, -1.679F, 0F, -0.93F, 0F, -4.183F, -0.944F, 0F, -4.183F, -0.944F, -1.634F, 0F, -0.93F, -1.634F); // Carry rail
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(-0.028F, -4.014F, -0.183F, 5, 2, 2, 0F, 0F, -0.014F, 0F, -4.183F, 0F, 0F, -4.183F, 0F, -1.634F, 0F, -0.014F, -1.634F, 0F, -1.761F, 0F, -4.183F, -1.761F, 0F, -4.183F, -1.761F, -1.634F, 0F, -1.761F, -1.634F); // Carry rail
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(-0.028F, -3.775F, -0.183F, 5, 1, 2, 0F, 0F, 0F, 0F, -4.183F, 0F, 0F, -4.183F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -0.943F, -0.045F, -4.183F, -0.943F, -0.045F, -4.183F, -0.943F, -1.679F, 0F, -0.943F, -1.679F); // Carry rail
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(0.789F, -4.07F, -0.183F, 24, 1, 2, 0F, 0F, 0F, -0.045F, -19.324F, 0F, -0.045F, -19.324F, 0F, -1.679F, 0F, 0F, -1.679F, 0F, -0.944F, 0F, -19.324F, -0.944F, 0F, -19.324F, -0.944F, -1.634F, 0F, -0.944F, -1.634F); // Carry rail
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(0.789F, -4.014F, -0.183F, 24, 2, 2, 0F, 0F, 0F, 0F, -19.324F, 0F, 0F, -19.324F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -1.761F, 0F, -19.324F, -1.761F, 0F, -19.324F, -1.761F, -1.634F, 0F, -1.761F, -1.634F); // Carry rail
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(0.789F, -3.775F, -0.183F, 24, 1, 2, 0F, 0F, 0F, 0F, -19.324F, 0F, 0F, -19.324F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -0.943F, -0.045F, -19.324F, -0.943F, -0.045F, -19.324F, -0.943F, -1.679F, 0F, -0.943F, -1.679F); // Carry rail
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(0.001F, -3.787F, -0.411F, 1, 3, 5, 0F, 0F, -0.025F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -4.178F, 0F, -0.025F, -4.178F, -0.115F, -2.458F, 0F, -0.779F, -2.503F, 0F, -0.779F, -2.503F, -4.178F, -0.115F, -2.458F, -4.178F); // Charging handle
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(0.116F, -3.29F, -0.411F, 1, 2, 5, 0F, 0F, -0.045F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -4.178F, 0F, -0.045F, -4.178F, -0.245F, -1.647F, 0F, -0.688F, -1.745F, 0F, -0.688F, -1.745F, -4.178F, -0.245F, -1.647F, -4.178F); // Charging handle
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(0.361F, -3.035F, -0.411F, 2, 1, 5, 0F, -0.067F, 0F, 0F, -1.642F, -0.079F, 0F, -1.642F, -0.079F, -4.178F, -0.067F, 0F, -4.178F, 0F, -0.902F, 0F, -1.672F, -0.812F, 0F, -1.672F, -0.812F, -4.178F, 0F, -0.902F, -4.178F); // Charging handle
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(-0.028F, -4.746F, -0.217F, 2, 1, 3, 0F, 0F, 0F, -0.138F, -1.634F, 0F, -0.138F, -1.634F, 0F, -2.704F, 0F, 0F, -2.704F, 0F, -0.921F, 0F, -1.634F, -0.921F, 0F, -1.634F, -0.921F, -2.566F, 0F, -0.921F, -2.566F); // Sight tube
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(-0.028F, -4.667F, -0.296F, 2, 1, 3, 0F, 0F, 0F, -0.079F, -1.634F, 0F, -0.079F, -1.634F, 0F, -2.487F, 0F, 0F, -2.487F, 0F, -0.863F, 0F, -1.634F, -0.863F, 0F, -1.634F, -0.863F, -2.408F, 0F, -0.863F, -2.408F); // Sight tube
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(-0.028F, -4.53F, -0.296F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -2.408F, 0F, 0F, -2.408F, 0F, -0.841F, 0F, -1.634F, -0.841F, 0F, -1.634F, -0.841F, -2.408F, 0F, -0.841F, -2.408F); // Sight tube
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(-0.028F, -4.371F, -0.296F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -2.408F, 0F, 0F, -2.408F, 0F, -0.863F, -0.079F, -1.634F, -0.863F, -0.079F, -1.634F, -0.863F, -2.487F, 0F, -0.863F, -2.487F); // Sight tube
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(-0.028F, -4.234F, -0.217F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -2.566F, 0F, 0F, -2.566F, 0F, -0.921F, -0.138F, -1.634F, -0.921F, -0.138F, -1.634F, -0.921F, -2.704F, 0F, -0.921F, -2.704F); // Sight tube
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(0.338F, -4.78F, -0.252F, 14, 1, 3, 0F, 0F, 0F, -0.16F, -11.352F, 0F, -0.16F, -11.352F, 0F, -2.656F, 0F, 0F, -2.656F, 0F, -0.908F, 0F, -11.352F, -0.908F, 0F, -11.352F, -0.908F, -2.496F, 0F, -0.908F, -2.496F); // Sight tube
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(0.338F, -4.688F, -0.344F, 14, 1, 4, 0F, 0F, 0F, -0.092F, -11.352F, 0F, -0.092F, -11.352F, 0F, -3.404F, 0F, 0F, -3.404F, 0F, -0.841F, 0F, -11.352F, -0.841F, 0F, -11.352F, -0.841F, -3.312F, 0F, -0.841F, -3.312F); // Sight tube
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(0.338F, -4.529F, -0.344F, 14, 1, 4, 0F, 0F, 0F, 0F, -11.352F, 0F, 0F, -11.352F, 0F, -3.312F, 0F, 0F, -3.312F, 0F, -0.816F, 0F, -11.352F, -0.816F, 0F, -11.352F, -0.816F, -3.312F, 0F, -0.816F, -3.312F); // Sight tube
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(0.338F, -4.345F, -0.344F, 14, 1, 4, 0F, 0F, 0F, 0F, -11.352F, 0F, 0F, -11.352F, 0F, -3.312F, 0F, 0F, -3.312F, 0F, -0.84F, -0.092F, -11.352F, -0.84F, -0.092F, -11.352F, -0.84F, -3.404F, 0F, -0.84F, -3.404F); // Sight tube
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(0.338F, -4.185F, -0.252F, 14, 1, 3, 0F, 0F, 0F, 0F, -11.352F, 0F, 0F, -11.352F, 0F, -2.496F, 0F, 0F, -2.496F, 0F, -0.908F, -0.16F, -11.352F, -0.908F, -0.16F, -11.352F, -0.908F, -2.656F, 0F, -0.908F, -2.656F); // Sight tube
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(0.056F, -4.169F, -0.254F, 4, 1, 3, 0F, 0F, 0F, -0.046F, -3.267F, 0F, -0.046F, -3.267F, 0F, -2.538F, 0F, 0F, -2.538F, 0F, -0.944F, 0F, -3.267F, -0.944F, 0F, -3.267F, -0.944F, -2.492F, 0F, -0.944F, -2.492F); // Sight mount
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(0.056F, -4.113F, -0.254F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.267F, 0F, 0F, -3.267F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -0.887F, 0F, -3.267F, -0.887F, 0F, -3.267F, -0.887F, -2.492F, 0F, -0.887F, -2.492F); // Sight mount
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(0.056F, -4F, -0.254F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.267F, 0F, 0F, -3.267F, 0F, -2.492F, 0F, 0F, -2.492F, 0F, -0.944F, -0.046F, -3.267F, -0.944F, -0.046F, -3.267F, -0.944F, -2.538F, 0F, -0.944F, -2.538F); // Sight mount
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(4.93F, -4.479F, -0.225F, 14, 1, 3, 0F, 0F, 0F, -0.045F, -11.324F, 0F, -0.045F, -11.324F, 0F, -2.595F, 0F, 0F, -2.595F, 0F, -0.944F, 0F, -11.324F, -0.944F, 0F, -11.324F, -0.944F, -2.55F, 0F, -0.944F, -2.55F); // Scope mount
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(4.93F, -4.423F, -0.225F, 14, 2, 3, 0F, 0F, 0F, 0F, -11.324F, 0F, 0F, -11.324F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -1.69F, 0F, -11.324F, -1.69F, 0F, -11.324F, -1.69F, -2.55F, 0F, -1.69F, -2.55F); // Scope mount
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(4.93F, -4.113F, -0.225F, 14, 1, 3, 0F, 0F, 0F, 0F, -11.324F, 0F, 0F, -11.324F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -0.943F, -0.045F, -11.324F, -0.943F, -0.045F, -11.324F, -0.943F, -2.595F, 0F, -0.943F, -2.595F); // Scope mount
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(4.028F, -5.662F, -0.128F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.831F, 0F, 0F, -0.831F, 0F, -1.744F, 0F, 0F, -1.744F, 0F, -0.887F, -0.03F, -0.831F, -0.887F, -0.03F, -0.831F, -0.887F, -1.774F, 0F, -0.887F, -1.774F); // Scope objective
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(4.028F, -5.662F, 0.098F, 1, 1, 2, 0F, 0F, 0F, -0.03F, -0.831F, 0F, -0.03F, -0.831F, -0.128F, -1.747F, 0F, -0.128F, -1.747F, 0F, -0.887F, 0F, -0.831F, -0.887F, 0F, -0.831F, -0.789F, -1.83F, 0F, -0.789F, -1.83F); // Scope objective
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(4.028F, -5.534F, 0.268F, 1, 1, 2, 0F, 0F, 0F, -0.083F, -0.831F, 0F, -0.083F, -0.831F, -0.223F, -1.789F, 0F, -0.223F, -1.789F, 0F, -0.917F, 0F, -0.831F, -0.917F, 0F, -0.831F, -0.747F, -1.902F, 0F, -0.747F, -1.902F); // Scope objective
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(4.028F, -5.311F, 0.366F, 1, 1, 2, 0F, 0F, 0F, -0.113F, -0.831F, 0F, -0.113F, -0.831F, -0.256F, -1.887F, 0F, -0.256F, -1.887F, 0F, -0.97F, 0F, -0.831F, -0.97F, 0F, -0.831F, -0.774F, -2F, 0F, -0.774F, -2F); // Scope objective
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(4.028F, -5.085F, 0.268F, 1, 1, 2, 0F, 0F, -0.03F, -0.211F, -0.831F, -0.03F, -0.211F, -0.831F, -0.252F, -1.917F, 0F, -0.252F, -1.917F, 0F, -1F, -0.098F, -0.831F, -1F, -0.098F, -0.831F, -0.83F, -2F, 0F, -0.83F, -2F); // Scope objective
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(4.028F, -4.915F, 0.098F, 1, 1, 2, 0F, 0F, -0.082F, -0.253F, -0.831F, -0.082F, -0.253F, -0.831F, -0.211F, -1.97F, 0F, -0.211F, -1.97F, 0F, -1F, -0.17F, -0.831F, -1F, -0.17F, -0.831F, -0.902F, -2F, 0F, -0.902F, -2F); // Scope objective
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(4.028F, -4.817F, -0.128F, 1, 1, 2, 0F, 0F, -0.113F, -0.256F, -0.831F, -0.113F, -0.256F, -0.831F, -0.113F, -2F, 0F, -0.113F, -2F, 0F, -1F, -0.226F, -0.831F, -1F, -0.226F, -0.831F, -1F, -1.97F, 0F, -1F, -1.97F); // Scope objective
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(4.028F, -4.915F, -0.351F, 1, 1, 2, 0F, 0F, -0.211F, -0.223F, -0.831F, -0.211F, -0.223F, -0.831F, -0.082F, -2F, 0F, -0.082F, -2F, 0F, -0.902F, -0.253F, -0.831F, -0.902F, -0.253F, -0.831F, -1F, -1.917F, 0F, -1F, -1.917F); // Scope objective
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(4.028F, -5.085F, -0.479F, 1, 1, 2, 0F, 0F, -0.252F, -0.128F, -0.831F, -0.252F, -0.128F, -0.831F, -0.03F, -2F, 0F, -0.03F, -2F, 0F, -0.83F, -0.211F, -0.831F, -0.83F, -0.211F, -0.831F, -1F, -1.887F, 0F, -1F, -1.887F); // Scope objective
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(4.028F, -5.311F, -0.479F, 1, 1, 2, 0F, 0F, -0.256F, 0F, -0.831F, -0.256F, 0F, -0.831F, 0F, -2F, 0F, 0F, -2F, 0F, -0.774F, -0.113F, -0.831F, -0.774F, -0.113F, -0.831F, -0.97F, -1.887F, 0F, -0.97F, -1.887F); // Scope objective
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(4.028F, -5.534F, -0.479F, 1, 1, 2, 0F, 0F, -0.223F, 0F, -0.831F, -0.223F, 0F, -0.831F, 0F, -1.872F, 0F, 0F, -1.872F, 0F, -0.747F, -0.113F, -0.831F, -0.747F, -0.113F, -0.831F, -0.917F, -1.789F, 0F, -0.917F, -1.789F); // Scope objective
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(4.028F, -5.662F, -0.351F, 1, 1, 2, 0F, 0F, -0.128F, 0F, -0.831F, -0.128F, 0F, -0.831F, 0F, -1.777F, 0F, 0F, -1.777F, 0F, -0.789F, -0.083F, -0.831F, -0.789F, -0.083F, -0.831F, -0.887F, -1.747F, 0F, -0.887F, -1.747F); // Scope objective
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(4.113F, -5.561F, -0.276F, 1, 2, 3, 0F, 0F, 0F, -0.175F, -0.859F, 0F, -0.175F, -0.859F, 0F, -2.623F, 0F, 0F, -2.623F, 0F, -1.898F, 0F, -0.859F, -1.898F, 0F, -0.859F, -1.898F, -2.448F, 0F, -1.898F, -2.448F); // Scope lens
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(4.113F, -5.459F, -0.377F, 1, 2, 4, 0F, 0F, 0F, -0.101F, -0.859F, 0F, -0.101F, -0.859F, 0F, -3.347F, 0F, 0F, -3.347F, 0F, -1.825F, 0F, -0.859F, -1.825F, 0F, -0.859F, -1.825F, -3.246F, 0F, -1.825F, -3.246F); // Scope lens
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(4.113F, -5.284F, -0.377F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.859F, 0F, 0F, -0.859F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -1.798F, 0F, -0.859F, -1.798F, 0F, -0.859F, -1.798F, -3.246F, 0F, -1.798F, -3.246F); // Scope lens
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(4.113F, -5.082F, -0.377F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.859F, 0F, 0F, -0.859F, 0F, -3.246F, 0F, 0F, -3.246F, 0F, -1.825F, -0.101F, -0.859F, -1.825F, -0.101F, -0.859F, -1.825F, -3.347F, 0F, -1.825F, -3.347F); // Scope lens
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(4.113F, -4.907F, -0.276F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.859F, 0F, 0F, -0.859F, 0F, -2.448F, 0F, 0F, -2.448F, 0F, -1.899F, -0.175F, -0.859F, -1.899F, -0.175F, -0.859F, -1.899F, -2.623F, 0F, -1.899F, -2.623F); // Scope lens
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(4.197F, -5.662F, -0.351F, 4, 2, 4, 0F, 0F, 0F, -0.223F, -3.352F, 0F, -0.223F, -3.352F, 0F, -3.521F, 0F, 0F, -3.521F, 0F, -1.872F, 0F, -3.352F, -1.872F, 0F, -3.352F, -1.872F, -3.298F, 0F, -1.872F, -3.298F); // Scope objective
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(4.197F, -5.534F, -0.479F, 4, 2, 5, 0F, 0F, 0F, -0.128F, -3.352F, 0F, -0.128F, -3.352F, 0F, -4.17F, 0F, 0F, -4.17F, 0F, -1.777F, 0F, -3.352F, -1.777F, 0F, -3.352F, -1.777F, -4.042F, 0F, -1.777F, -4.042F); // Scope objective
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(4.197F, -5.311F, -0.479F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.352F, 0F, 0F, -3.352F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.744F, 0F, -3.352F, -1.744F, 0F, -3.352F, -1.744F, -4.042F, 0F, -1.744F, -4.042F); // Scope objective
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(4.197F, -5.055F, -0.479F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.352F, 0F, 0F, -3.352F, 0F, -4.042F, 0F, 0F, -4.042F, 0F, -1.778F, -0.128F, -3.352F, -1.778F, -0.128F, -3.352F, -1.778F, -4.17F, 0F, -1.778F, -4.17F); // Scope objective
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(4.197F, -4.833F, -0.351F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.352F, 0F, 0F, -3.352F, 0F, -3.298F, 0F, 0F, -3.298F, 0F, -1.871F, -0.223F, -3.352F, -1.871F, -0.223F, -3.352F, -1.871F, -3.521F, 0F, -1.871F, -3.521F); // Scope objective
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(4.845F, -5.662F, -0.351F, 2, 2, 4, 0F, 0F, 0F, -0.223F, -1.718F, -0.169F, -0.268F, -1.718F, -0.169F, -3.566F, 0F, 0F, -3.521F, 0F, -1.872F, 0F, -1.718F, -1.748F, -0.124F, -1.718F, -1.748F, -3.422F, 0F, -1.872F, -3.298F); // Scope objective
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(4.845F, -5.534F, -0.479F, 2, 2, 5, 0F, 0F, 0F, -0.128F, -1.718F, -0.124F, -0.252F, -1.718F, -0.124F, -4.294F, 0F, 0F, -4.17F, 0F, -1.777F, 0F, -1.718F, -1.732F, -0.169F, -1.718F, -1.732F, -4.211F, 0F, -1.777F, -4.042F); // Scope objective
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(4.845F, -5.311F, -0.479F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.718F, -0.045F, -0.169F, -1.718F, -0.045F, -4.211F, 0F, 0F, -4.042F, 0F, -1.744F, 0F, -1.718F, -1.789F, -0.169F, -1.718F, -1.789F, -4.211F, 0F, -1.744F, -4.042F); // Scope objective
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(4.845F, -5.1F, -0.479F, 2, 2, 5, 0F, 0F, -0.045F, 0F, -1.718F, 0F, -0.169F, -1.718F, 0F, -4.211F, 0F, -0.045F, -4.042F, 0F, -1.733F, -0.128F, -1.718F, -1.856F, -0.252F, -1.718F, -1.856F, -4.294F, 0F, -1.733F, -4.17F); // Scope objective
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(4.845F, -4.956F, -0.351F, 2, 2, 4, 0F, 0F, -0.123F, 0F, -1.718F, 0F, -0.124F, -1.718F, 0F, -3.422F, 0F, -0.123F, -3.298F, 0F, -1.748F, -0.223F, -1.718F, -1.917F, -0.268F, -1.718F, -1.917F, -3.566F, 0F, -1.748F, -3.521F); // Scope objective
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(5.127F, -5.493F, -0.206F, 8, 1, 3, 0F, 0F, 0F, -0.131F, -6.423F, 0F, -0.131F, -6.423F, 0F, -2.719F, 0F, 0F, -2.719F, 0F, -0.924F, 0F, -6.423F, -0.924F, 0F, -6.423F, -0.924F, -2.588F, 0F, -0.924F, -2.588F); // Scope tube
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(5.127F, -5.417F, -0.282F, 8, 1, 3, 0F, 0F, 0F, -0.076F, -6.423F, 0F, -0.076F, -6.423F, 0F, -2.512F, 0F, 0F, -2.512F, 0F, -0.87F, 0F, -6.423F, -0.87F, 0F, -6.423F, -0.87F, -2.436F, 0F, -0.87F, -2.436F); // Scope tube
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(5.127F, -5.287F, -0.282F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.423F, 0F, 0F, -6.423F, 0F, -2.436F, 0F, 0F, -2.436F, 0F, -0.849F, 0F, -6.423F, -0.849F, 0F, -6.423F, -0.849F, -2.436F, 0F, -0.849F, -2.436F); // Scope tube
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(5.127F, -5.136F, -0.282F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.423F, 0F, 0F, -6.423F, 0F, -2.436F, 0F, 0F, -2.436F, 0F, -0.869F, -0.076F, -6.423F, -0.869F, -0.076F, -6.423F, -0.869F, -2.512F, 0F, -0.869F, -2.512F); // Scope tube
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(5.127F, -5.005F, -0.206F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.423F, 0F, 0F, -6.423F, 0F, -2.588F, 0F, 0F, -2.588F, 0F, -0.925F, -0.131F, -6.423F, -0.925F, -0.131F, -6.423F, -0.925F, -2.719F, 0F, -0.925F, -2.719F); // Scope tube
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(5.099F, -5.606F, -0.289F, 3, 2, 3, 0F, 0F, 0F, -0.183F, -2.55F, 0F, -0.183F, -2.55F, 0F, -2.605F, 0F, 0F, -2.605F, 0F, -1.894F, 0F, -2.55F, -1.894F, 0F, -2.55F, -1.894F, -2.422F, 0F, -1.894F, -2.422F); // Scope ring
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(5.099F, -5.5F, -0.394F, 3, 2, 4, 0F, 0F, 0F, -0.105F, -2.55F, 0F, -0.105F, -2.55F, 0F, -3.317F, 0F, 0F, -3.317F, 0F, -1.817F, 0F, -2.55F, -1.817F, 0F, -2.55F, -1.817F, -3.212F, 0F, -1.817F, -3.212F); // Scope ring
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(5.099F, -5.317F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.789F, 0F, -2.55F, -1.789F, 0F, -2.55F, -1.789F, -3.212F, 0F, -1.789F, -3.212F); // Scope ring
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(5.099F, -5.106F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.817F, -0.105F, -2.55F, -1.817F, -0.105F, -2.55F, -1.817F, -3.317F, 0F, -1.817F, -3.317F); // Scope ring
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(5.079F, -4.923F, -0.289F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.51F, 0F, 0F, -2.51F, 0F, -2.422F, 0F, 0F, -2.422F, 0F, -1.894F, -0.183F, -2.51F, -1.894F, -0.183F, -2.51F, -1.894F, -2.605F, 0F, -1.894F, -2.605F); // Scope ring
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(5.099F, -4.901F, -0.197F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.55F, 0F, -2.55F, -2.55F, 0F, -2.55F, -2.55F, -1.606F, 0F, -2.55F, -1.606F); // Scope ring
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(5.127F, -4.901F, -0.268F, 2, 1, 3, 0F, -0.115F, 0F, 0F, -1.721F, 0F, 0F, -1.721F, 0F, -2.464F, -0.115F, 0F, -2.464F, 0F, -0.885F, 0F, -1.606F, -0.885F, 0F, -1.606F, -0.885F, -2.464F, 0F, -0.885F, -2.464F); // Mount screw
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(5.127F, -4.786F, -0.268F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.464F, 0F, 0F, -2.464F, 0F, -0.837F, 0F, -1.606F, -0.837F, 0F, -1.606F, -0.837F, -2.464F, 0F, -0.837F, -2.464F); // Mount screw
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(5.127F, -4.623F, -0.268F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.464F, 0F, 0F, -2.464F, -0.115F, -0.884F, 0F, -1.721F, -0.884F, 0F, -1.721F, -0.884F, -2.464F, -0.115F, -0.884F, -2.464F); // Mount screw
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(6.113F, -5.606F, -0.289F, 3, 2, 3, 0F, 0F, 0F, -0.183F, -2.55F, 0F, -0.183F, -2.55F, 0F, -2.605F, 0F, 0F, -2.605F, 0F, -1.894F, 0F, -2.55F, -1.894F, 0F, -2.55F, -1.894F, -2.422F, 0F, -1.894F, -2.422F); // Scope ring
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(6.113F, -5.5F, -0.394F, 3, 2, 4, 0F, 0F, 0F, -0.105F, -2.55F, 0F, -0.105F, -2.55F, 0F, -3.317F, 0F, 0F, -3.317F, 0F, -1.817F, 0F, -2.55F, -1.817F, 0F, -2.55F, -1.817F, -3.212F, 0F, -1.817F, -3.212F); // Scope ring
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(6.113F, -5.317F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.789F, 0F, -2.55F, -1.789F, 0F, -2.55F, -1.789F, -3.212F, 0F, -1.789F, -3.212F); // Scope ring
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(6.113F, -5.106F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.817F, -0.105F, -2.55F, -1.817F, -0.105F, -2.55F, -1.817F, -3.317F, 0F, -1.817F, -3.317F); // Scope ring
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(6.093F, -4.923F, -0.289F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.51F, 0F, 0F, -2.51F, 0F, -2.422F, 0F, 0F, -2.422F, 0F, -1.894F, -0.183F, -2.51F, -1.894F, -0.183F, -2.51F, -1.894F, -2.605F, 0F, -1.894F, -2.605F); // Scope ring
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(6.113F, -4.901F, -0.197F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.55F, 0F, -2.55F, -2.55F, 0F, -2.55F, -2.55F, -1.606F, 0F, -2.55F, -1.606F); // Scope ring
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(6.141F, -4.901F, -0.268F, 2, 1, 3, 0F, -0.115F, 0F, 0F, -1.721F, 0F, 0F, -1.721F, 0F, -2.464F, -0.115F, 0F, -2.464F, 0F, -0.885F, 0F, -1.606F, -0.885F, 0F, -1.606F, -0.885F, -2.464F, 0F, -0.885F, -2.464F); // Mount screw
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(6.141F, -4.786F, -0.268F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.464F, 0F, 0F, -2.464F, 0F, -0.837F, 0F, -1.606F, -0.837F, 0F, -1.606F, -0.837F, -2.464F, 0F, -0.837F, -2.464F); // Mount screw
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(6.141F, -4.623F, -0.268F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -2.464F, 0F, 0F, -2.464F, -0.115F, -0.884F, 0F, -1.721F, -0.884F, 0F, -1.721F, -0.884F, -2.464F, -0.115F, -0.884F, -2.464F); // Mount screw
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(6.535F, -5.746F, -0.371F, 2, 2, 4, 0F, 0F, -0.169F, -0.28F, -1.774F, 0F, -0.235F, -1.774F, 0F, -3.493F, 0F, -0.169F, -3.538F, 0F, -1.741F, -0.124F, -1.774F, -1.865F, 0F, -1.774F, -1.865F, -3.258F, 0F, -1.741F, -3.382F); // Scope turret
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(6.535F, -5.611F, -0.507F, 2, 2, 6, 0F, 0F, -0.124F, -0.26F, -1.774F, 0F, -0.136F, -1.774F, 0F, -5.122F, 0F, -0.124F, -5.246F, 0F, -1.719F, -0.169F, -1.774F, -1.764F, 0F, -1.774F, -1.764F, -4.986F, 0F, -1.719F, -5.155F); // Scope turret
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(6.535F, -5.375F, -0.507F, 2, 2, 6, 0F, 0F, -0.045F, -0.169F, -1.774F, 0F, 0F, -1.774F, 0F, -4.986F, 0F, -0.045F, -5.155F, 0F, -1.774F, -0.169F, -1.774F, -1.729F, 0F, -1.774F, -1.729F, -4.986F, 0F, -1.774F, -5.155F); // Scope turret
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(6.535F, -5.149F, -0.507F, 2, 2, 6, 0F, 0F, 0F, -0.169F, -1.774F, -0.045F, 0F, -1.774F, -0.045F, -4.986F, 0F, 0F, -5.155F, 0F, -1.843F, -0.26F, -1.774F, -1.719F, -0.136F, -1.774F, -1.719F, -5.122F, 0F, -1.843F, -5.246F); // Scope turret
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(6.535F, -4.992F, -0.371F, 2, 2, 4, 0F, 0F, 0F, -0.124F, -1.774F, -0.124F, 0F, -1.774F, -0.124F, -3.258F, 0F, 0F, -3.382F, 0F, -1.909F, -0.28F, -1.774F, -1.74F, -0.235F, -1.774F, -1.74F, -3.493F, 0F, -1.909F, -3.538F); // Scope turret
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(6.761F, -5.746F, -0.371F, 3, 2, 4, 0F, 0F, 0F, -0.235F, -2.493F, 0F, -0.235F, -2.493F, 0F, -3.493F, 0F, 0F, -3.493F, 0F, -1.865F, 0F, -2.493F, -1.865F, 0F, -2.493F, -1.865F, -3.258F, 0F, -1.865F, -3.258F); // Scope turret
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(6.761F, -5.611F, -0.507F, 3, 2, 6, 0F, 0F, 0F, -0.136F, -2.493F, 0F, -0.136F, -2.493F, 0F, -5.122F, 0F, 0F, -5.122F, 0F, -1.764F, 0F, -2.493F, -1.764F, 0F, -2.493F, -1.764F, -4.986F, 0F, -1.764F, -4.986F); // Scope turret
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(6.761F, -5.375F, -0.507F, 3, 2, 6, 0F, 0F, 0F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -4.986F, 0F, 0F, -4.986F, 0F, -1.729F, 0F, -2.493F, -1.729F, 0F, -2.493F, -1.729F, -4.986F, 0F, -1.729F, -4.986F); // Scope turret
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		gunModel[232].addShapeBox(6.761F, -5.104F, -0.507F, 3, 2, 6, 0F, 0F, 0F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -4.986F, 0F, 0F, -4.986F, 0F, -1.764F, -0.136F, -2.493F, -1.764F, -0.136F, -2.493F, -1.764F, -5.122F, 0F, -1.764F, -5.122F); // Scope turret
		gunModel[232].setRotationPoint(0F, 0F, 0F);

		gunModel[233].addShapeBox(6.761F, -4.868F, -0.371F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -3.258F, 0F, 0F, -3.258F, 0F, -1.864F, -0.235F, -2.493F, -1.864F, -0.235F, -2.493F, -1.864F, -3.493F, 0F, -1.864F, -3.493F); // Scope turret
		gunModel[233].setRotationPoint(0F, 0F, 0F);

		gunModel[234].addShapeBox(7.268F, -5.746F, -0.371F, 2, 2, 4, 0F, 0F, 0F, -0.235F, -1.719F, -0.14F, -0.273F, -1.719F, -0.14F, -3.531F, 0F, 0F, -3.493F, 0F, -1.865F, 0F, -1.719F, -1.762F, -0.103F, -1.719F, -1.762F, -3.361F, 0F, -1.865F, -3.258F); // Scope turret
		gunModel[234].setRotationPoint(0F, 0F, 0F);

		gunModel[235].addShapeBox(7.268F, -5.611F, -0.507F, 2, 2, 6, 0F, 0F, 0F, -0.136F, -1.719F, -0.103F, -0.239F, -1.719F, -0.103F, -5.225F, 0F, 0F, -5.122F, 0F, -1.764F, 0F, -1.719F, -1.727F, -0.141F, -1.719F, -1.727F, -5.127F, 0F, -1.764F, -4.986F); // Scope turret
		gunModel[235].setRotationPoint(0F, 0F, 0F);

		gunModel[236].addShapeBox(7.268F, -5.375F, -0.507F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.719F, -0.037F, -0.141F, -1.719F, -0.037F, -5.127F, 0F, 0F, -4.986F, 0F, -1.729F, 0F, -1.719F, -1.766F, -0.141F, -1.719F, -1.766F, -5.127F, 0F, -1.729F, -4.986F); // Scope turret
		gunModel[236].setRotationPoint(0F, 0F, 0F);

		gunModel[237].addShapeBox(7.268F, -5.141F, -0.507F, 2, 2, 6, 0F, 0F, -0.037F, 0F, -1.719F, 0F, -0.141F, -1.719F, 0F, -5.127F, 0F, -0.037F, -4.986F, 0F, -1.727F, -0.136F, -1.719F, -1.83F, -0.239F, -1.719F, -1.83F, -5.225F, 0F, -1.727F, -5.122F); // Scope turret
		gunModel[237].setRotationPoint(0F, 0F, 0F);

		gunModel[238].addShapeBox(7.268F, -4.971F, -0.371F, 2, 2, 4, 0F, 0F, -0.103F, 0F, -1.719F, 0F, -0.103F, -1.719F, 0F, -3.361F, 0F, -0.103F, -3.258F, 0F, -1.761F, -0.235F, -1.719F, -1.902F, -0.273F, -1.719F, -1.902F, -3.531F, 0F, -1.761F, -3.493F); // Scope turret
		gunModel[238].setRotationPoint(0F, 0F, 0F);

		gunModel[239].addShapeBox(6.873F, -5.859F, -0.225F, 2, 1, 3, 0F, -0.099F, 0F, 0F, -1.761F, 0F, 0F, -1.761F, 0F, -2.55F, -0.099F, 0F, -2.55F, 0F, -0.901F, 0F, -1.662F, -0.901F, 0F, -1.662F, -0.901F, -2.55F, 0F, -0.901F, -2.55F); // Turret cap
		gunModel[239].setRotationPoint(0F, 0F, 0F);

		gunModel[240].addShapeBox(6.873F, -5.76F, -0.225F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.662F, 0F, 0F, -1.662F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -0.86F, 0F, -1.662F, -0.86F, 0F, -1.662F, -0.86F, -2.55F, 0F, -0.86F, -2.55F); // Turret cap
		gunModel[240].setRotationPoint(0F, 0F, 0F);

		gunModel[241].addShapeBox(6.873F, -5.62F, -0.225F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.662F, 0F, 0F, -1.662F, 0F, -2.55F, 0F, 0F, -2.55F, -0.099F, -0.901F, 0F, -1.761F, -0.901F, 0F, -1.761F, -0.901F, -2.55F, -0.099F, -0.901F, -2.55F); // Turret cap
		gunModel[241].setRotationPoint(0F, 0F, 0F);

		gunModel[242].addShapeBox(7.493F, -5.606F, -0.268F, 3, 1, 3, 0F, 0F, 0F, -0.17F, -2.437F, 0F, -0.17F, -2.437F, 0F, -2.634F, 0F, 0F, -2.634F, 0F, -0.902F, 0F, -2.437F, -0.902F, 0F, -2.437F, -0.902F, -2.464F, 0F, -0.902F, -2.464F); // Scope tube
		gunModel[242].setRotationPoint(0F, 0F, 0F);

		gunModel[243].addShapeBox(7.493F, -5.508F, -0.366F, 3, 1, 4, 0F, 0F, 0F, -0.098F, -2.437F, 0F, -0.098F, -2.437F, 0F, -3.366F, 0F, 0F, -3.366F, 0F, -0.83F, 0F, -2.437F, -0.83F, 0F, -2.437F, -0.83F, -3.268F, 0F, -0.83F, -3.268F); // Scope tube
		gunModel[243].setRotationPoint(0F, 0F, 0F);

		gunModel[244].addShapeBox(7.493F, -5.338F, -0.366F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -0.803F, 0F, -2.437F, -0.803F, 0F, -2.437F, -0.803F, -3.268F, 0F, -0.803F, -3.268F); // Scope tube
		gunModel[244].setRotationPoint(0F, 0F, 0F);

		gunModel[245].addShapeBox(7.493F, -5.141F, -0.366F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -0.83F, -0.098F, -2.437F, -0.83F, -0.098F, -2.437F, -0.83F, -3.366F, 0F, -0.83F, -3.366F); // Scope tube
		gunModel[245].setRotationPoint(0F, 0F, 0F);

		gunModel[246].addShapeBox(7.493F, -4.971F, -0.268F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -2.464F, 0F, 0F, -2.464F, 0F, -0.902F, -0.17F, -2.437F, -0.902F, -0.17F, -2.437F, -0.902F, -2.634F, 0F, -0.902F, -2.634F); // Scope tube
		gunModel[246].setRotationPoint(0F, 0F, 0F);

		gunModel[247].addShapeBox(8F, -6.085F, -0.366F, 7, 1, 4, 0F, 0F, 0F, -0.045F, -5.789F, 0F, -0.045F, -5.789F, 0F, -3.313F, 0F, 0F, -3.313F, 0F, -0.943F, 0F, -5.789F, -0.943F, 0F, -5.789F, -0.943F, -3.268F, 0F, -0.943F, -3.268F); // Sight block
		gunModel[247].setRotationPoint(0F, 0F, 0F);

		gunModel[248].addShapeBox(8F, -6.028F, -0.366F, 7, 2, 4, 0F, 0F, 0F, 0F, -5.789F, 0F, 0F, -5.789F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -1.606F, 0F, -5.789F, -1.606F, 0F, -5.789F, -1.606F, -3.268F, 0F, -1.606F, -3.268F); // Sight block
		gunModel[248].setRotationPoint(0F, 0F, 0F);

		gunModel[249].addShapeBox(8F, -5.634F, -0.366F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.662F, 0F, 0F, -1.662F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -1.662F, 0F, -1.662F, -1.662F, 0F, -1.662F, -1.662F, -3.268F, 0F, -1.662F, -3.268F); // Sight block
		gunModel[249].setRotationPoint(0F, 0F, 0F);

		gunModel[250].addShapeBox(9.211F, -6.085F, -0.366F, 5, 1, 4, 0F, 0F, 0F, -0.045F, -4.183F, 0F, -0.045F, -4.183F, 0F, -3.313F, 0F, 0F, -3.313F, 0F, -0.943F, 0F, -4.183F, -0.943F, 0F, -4.183F, -0.943F, -3.268F, 0F, -0.943F, -3.268F); // Sight block
		gunModel[250].setRotationPoint(0F, 0F, 0F);

		gunModel[251].addShapeBox(9.211F, -6.028F, -0.366F, 5, 4, 4, 0F, 0F, 0F, 0F, -4.183F, 0F, 0F, -4.183F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -3.268F, 0F, -4.183F, -3.268F, 0F, -4.183F, -3.268F, -3.268F, 0F, -3.268F, -3.268F); // Sight block
		gunModel[251].setRotationPoint(0F, 0F, 0F);

		gunModel[252].addShapeBox(10.028F, -6.085F, -0.366F, 1, 1, 4, 0F, 0F, -0.057F, 0F, -1F, 0F, -0.045F, -1F, 0F, -3.313F, 0F, -0.057F, -3.268F, -0.169F, -0.859F, 0F, -0.831F, -0.915F, -0.045F, -0.831F, -0.915F, -3.313F, -0.169F, -0.859F, -3.268F); // Sight block
		gunModel[252].setRotationPoint(0F, 0F, 0F);

		gunModel[253].addShapeBox(10.028F, -6.028F, -0.366F, 1, 4, 4, 0F, 0F, 0F, 0F, -0.831F, -0.084F, 0F, -0.831F, -0.084F, -3.268F, 0F, 0F, -3.268F, 0F, -3.248F, 0F, -0.831F, -3.248F, 0F, -0.831F, -3.248F, -3.268F, 0F, -3.248F, -3.268F); // Sight block
		gunModel[253].setRotationPoint(0F, 0F, 0F);

		gunModel[254].addShapeBox(8F, -5.296F, -0.386F, 10, 3, 4, 0F, 0F, 0F, 0F, -8.141F, 0F, 0F, -8.141F, 0F, -3.228F, 0F, 0F, -3.228F, 0F, -2.549F, 0F, -8.141F, -2.549F, 0F, -8.141F, -2.549F, -3.228F, 0F, -2.549F, -3.228F); // Sight block
		gunModel[254].setRotationPoint(0F, 0F, 0F);

		gunModel[255].addShapeBox(9.859F, -5.296F, -0.366F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.887F, 0F, 0F, -1.887F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -2.549F, 0F, -1.887F, -2.718F, 0F, -1.887F, -2.718F, -3.268F, 0F, -2.549F, -3.268F); // Sight block
		gunModel[255].setRotationPoint(0F, 0F, 0F);

		gunModel[256].addShapeBox(7.577F, -4.901F, -0.366F, 3, 4, 4, 0F, 0F, 0F, 0F, -2.577F, 0F, 0F, -2.577F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -3.296F, 0F, -2.577F, -3.296F, 0F, -2.577F, -3.296F, -3.268F, 0F, -3.296F, -3.268F); // Sight block
		gunModel[256].setRotationPoint(0F, 0F, 0F);

		gunModel[257].addShapeBox(8F, -4.901F, -0.366F, 7, 4, 4, 0F, 0F, 0F, 0F, -5.648F, -0.056F, 0F, -5.648F, -0.056F, -3.268F, 0F, 0F, -3.268F, 0F, -3.296F, 0F, -5.648F, -3.296F, 0F, -5.648F, -3.296F, -3.268F, 0F, -3.296F, -3.268F); // Sight block
		gunModel[257].setRotationPoint(0F, 0F, 0F);

		gunModel[258].addShapeBox(9.352F, -4.859F, -0.366F, 4, 4, 4, 0F, 0F, -0.014F, 0F, -3.473F, 0F, 0F, -3.473F, 0F, -3.268F, 0F, -0.014F, -3.268F, 0F, -3.338F, 0F, -3.473F, -3.93F, 0F, -3.473F, -3.93F, -3.268F, 0F, -3.338F, -3.268F); // Sight block
		gunModel[258].setRotationPoint(0F, 0F, 0F);

		gunModel[259].addShapeBox(10.141F, -6.085F, -0.33F, 3, 2, 4, 0F, 0F, 0F, -0.209F, -2.437F, 0F, -0.209F, -2.437F, 0F, -3.549F, 0F, 0F, -3.549F, 0F, -1.879F, 0F, -2.437F, -1.879F, 0F, -2.437F, -1.879F, -3.34F, 0F, -1.879F, -3.34F); // Emitter
		gunModel[259].setRotationPoint(0F, 0F, 0F);

		gunModel[260].addShapeBox(10.141F, -5.964F, -0.451F, 3, 2, 5, 0F, 0F, 0F, -0.121F, -2.437F, 0F, -0.121F, -2.437F, 0F, -4.219F, 0F, 0F, -4.219F, 0F, -1.791F, 0F, -2.437F, -1.791F, 0F, -2.437F, -1.791F, -4.098F, 0F, -1.791F, -4.098F); // Emitter
		gunModel[260].setRotationPoint(0F, 0F, 0F);

		gunModel[261].addShapeBox(10.141F, -5.755F, -0.451F, 3, 2, 5, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -4.098F, 0F, 0F, -4.098F, 0F, -1.758F, 0F, -2.437F, -1.758F, 0F, -2.437F, -1.758F, -4.098F, 0F, -1.758F, -4.098F); // Emitter
		gunModel[261].setRotationPoint(0F, 0F, 0F);

		gunModel[262].addShapeBox(10.141F, -5.513F, -0.451F, 3, 2, 5, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -4.098F, 0F, 0F, -4.098F, 0F, -1.791F, -0.121F, -2.437F, -1.791F, -0.121F, -2.437F, -1.791F, -4.219F, 0F, -1.791F, -4.219F); // Emitter
		gunModel[262].setRotationPoint(0F, 0F, 0F);

		gunModel[263].addShapeBox(10.141F, -5.304F, -0.33F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -3.34F, 0F, 0F, -3.34F, 0F, -1.879F, -0.209F, -2.437F, -1.879F, -0.209F, -2.437F, -1.879F, -3.549F, 0F, -1.879F, -3.549F); // Emitter
		gunModel[263].setRotationPoint(0F, 0F, 0F);

		gunModel[264].addShapeBox(10.704F, -6.085F, -0.33F, 1, 2, 4, 0F, 0F, 0F, -0.209F, -0.915F, -0.085F, -0.232F, -0.915F, -0.085F, -3.572F, 0F, 0F, -3.549F, 0F, -1.879F, 0F, -0.915F, -1.817F, -0.062F, -0.915F, -1.817F, -3.402F, 0F, -1.879F, -3.34F); // Emitter
		gunModel[264].setRotationPoint(0F, 0F, 0F);

		gunModel[265].addShapeBox(10.704F, -5.964F, -0.451F, 1, 2, 5, 0F, 0F, 0F, -0.121F, -0.915F, -0.062F, -0.183F, -0.915F, -0.062F, -4.281F, 0F, 0F, -4.219F, 0F, -1.791F, 0F, -0.915F, -1.768F, -0.085F, -0.915F, -1.768F, -4.183F, 0F, -1.791F, -4.098F); // Emitter
		gunModel[265].setRotationPoint(0F, 0F, 0F);

		gunModel[266].addShapeBox(10.704F, -5.755F, -0.451F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.915F, -0.023F, -0.085F, -0.915F, -0.023F, -4.183F, 0F, 0F, -4.098F, 0F, -1.758F, 0F, -0.915F, -1.781F, -0.085F, -0.915F, -1.781F, -4.183F, 0F, -1.758F, -4.098F); // Emitter
		gunModel[266].setRotationPoint(0F, 0F, 0F);

		gunModel[267].addShapeBox(10.704F, -5.536F, -0.451F, 1, 2, 5, 0F, 0F, -0.023F, 0F, -0.915F, 0F, -0.085F, -0.915F, 0F, -4.183F, 0F, -0.023F, -4.098F, 0F, -1.768F, -0.121F, -0.915F, -1.83F, -0.183F, -0.915F, -1.83F, -4.281F, 0F, -1.768F, -4.219F); // Emitter
		gunModel[267].setRotationPoint(0F, 0F, 0F);

		gunModel[268].addShapeBox(10.704F, -5.366F, -0.33F, 1, 2, 4, 0F, 0F, -0.062F, 0F, -0.915F, 0F, -0.062F, -0.915F, 0F, -3.402F, 0F, -0.062F, -3.34F, 0F, -1.817F, -0.209F, -0.915F, -1.902F, -0.232F, -0.915F, -1.902F, -3.572F, 0F, -1.817F, -3.549F); // Emitter
		gunModel[268].setRotationPoint(0F, 0F, 0F);

		gunModel[269].addShapeBox(10.761F, -5.848F, -0.158F, 5, 1, 2, 0F, 0F, 0F, -0.098F, -4.043F, 0F, -0.098F, -4.043F, 0F, -1.782F, 0F, 0F, -1.782F, 0F, -0.929F, 0F, -4.043F, -0.929F, 0F, -4.043F, -0.929F, -1.684F, 0F, -0.929F, -1.684F); // Emitter rod
		gunModel[269].setRotationPoint(0F, 0F, 0F);

		gunModel[270].addShapeBox(10.761F, -5.777F, -0.195F, 5, 1, 2, 0F, 0F, 0F, -0.037F, -4.043F, 0F, -0.037F, -4.043F, 0F, -1.647F, 0F, 0F, -1.647F, 0F, -0.885F, 0F, -4.043F, -0.885F, 0F, -4.043F, -0.885F, -1.61F, 0F, -0.885F, -1.61F); // Emitter rod
		gunModel[270].setRotationPoint(0F, 0F, 0F);

		gunModel[271].addShapeBox(10.761F, -5.662F, -0.195F, 5, 1, 2, 0F, 0F, 0F, 0F, -4.043F, 0F, 0F, -4.043F, 0F, -1.61F, 0F, 0F, -1.61F, 0F, -0.885F, -0.037F, -4.043F, -0.885F, -0.037F, -4.043F, -0.885F, -1.647F, 0F, -0.885F, -1.647F); // Emitter rod
		gunModel[271].setRotationPoint(0F, 0F, 0F);

		gunModel[272].addShapeBox(10.761F, -5.547F, -0.158F, 5, 1, 2, 0F, 0F, 0F, 0F, -4.043F, 0F, 0F, -4.043F, 0F, -1.684F, 0F, 0F, -1.684F, 0F, -0.929F, -0.098F, -4.043F, -0.929F, -0.098F, -4.043F, -0.929F, -1.782F, 0F, -0.929F, -1.782F); // Emitter rod
		gunModel[272].setRotationPoint(0F, 0F, 0F);

		gunModel[273].addShapeBox(11.718F, -5.758F, -0.096F, 1, 1, 1, 0F, 0F, 0F, -0.056F, -0.831F, 0F, -0.056F, -0.831F, 0F, -0.864F, 0F, 0F, -0.864F, 0F, -0.944F, 0F, -0.831F, -0.944F, 0F, -0.831F, -0.944F, -0.808F, 0F, -0.944F, -0.808F); // Emitter rod
		gunModel[273].setRotationPoint(0F, 0F, 0F);

		gunModel[274].addShapeBox(11.718F, -5.702F, -0.096F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.831F, 0F, 0F, -0.831F, 0F, -0.808F, 0F, 0F, -0.808F, 0F, -0.92F, 0F, -0.831F, -0.92F, 0F, -0.831F, -0.92F, -0.808F, 0F, -0.92F, -0.808F); // Emitter rod
		gunModel[274].setRotationPoint(0F, 0F, 0F);

		gunModel[275].addShapeBox(11.718F, -5.622F, -0.096F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.831F, 0F, 0F, -0.831F, 0F, -0.808F, 0F, 0F, -0.808F, 0F, -0.944F, -0.056F, -0.831F, -0.944F, -0.056F, -0.831F, -0.944F, -0.864F, 0F, -0.944F, -0.864F); // Emitter rod
		gunModel[275].setRotationPoint(0F, 0F, 0F);

		gunModel[276].addShapeBox(-3.887F, -3.718F, -0.423F, 1, 1, 5, 0F, 0F, -0.084F, -0.091F, -0.831F, 0F, -0.091F, -0.831F, 0F, -4.245F, 0F, -0.084F, -4.245F, 0F, -0.803F, 0F, -0.831F, -0.888F, 0F, -0.831F, -0.888F, -4.154F, 0F, -0.803F, -4.154F); // Stock block
		gunModel[276].setRotationPoint(0F, 0F, 0F);

		gunModel[277].addShapeBox(-3.887F, -3.606F, -0.423F, 1, 9, 5, 0F, 0F, -0.085F, 0F, -0.831F, 0F, 0F, -0.831F, 0F, -4.154F, 0F, -0.085F, -4.154F, 0F, -7.422F, 0F, -0.831F, -7.366F, 0F, -0.831F, -7.366F, -4.154F, 0F, -7.422F, -4.154F); // Stock block
		gunModel[277].setRotationPoint(0F, 0F, 0F);

		gunModel[278].addShapeBox(-3.887F, -2.028F, -0.423F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.831F, -0.056F, 0F, -0.831F, -0.056F, -4.154F, 0F, 0F, -4.154F, 0F, -0.887F, -0.091F, -0.831F, -0.831F, -0.091F, -0.831F, -0.831F, -4.245F, 0F, -0.887F, -4.245F); // Stock block
		gunModel[278].setRotationPoint(0F, 0F, 0F);

		gunModel[279].addShapeBox(-3.718F, -3.718F, -0.423F, 9, 1, 5, 0F, 0F, 0F, -0.091F, -7.31F, -0.028F, -0.091F, -7.31F, -0.028F, -4.245F, 0F, 0F, -4.245F, 0F, -0.888F, 0F, -7.31F, -0.859F, 0F, -7.31F, -0.859F, -4.154F, 0F, -0.888F, -4.154F); // Stock block
		gunModel[279].setRotationPoint(0F, 0F, 0F);

		gunModel[280].addShapeBox(-3.718F, -3.606F, -0.423F, 9, 9, 5, 0F, 0F, 0F, 0F, -7.31F, -0.029F, 0F, -7.31F, -0.029F, -4.154F, 0F, 0F, -4.154F, 0F, -7.366F, 0F, -7.31F, -7.366F, 0F, -7.31F, -7.366F, -4.154F, 0F, -7.366F, -4.154F); // Stock block
		gunModel[280].setRotationPoint(0F, 0F, 0F);

		gunModel[281].addShapeBox(-3.718F, -1.972F, -0.423F, 9, 1, 5, 0F, 0F, 0F, 0F, -7.31F, 0F, 0F, -7.31F, 0F, -4.154F, 0F, 0F, -4.154F, 0F, -0.887F, -0.091F, -7.31F, -0.887F, -0.091F, -7.31F, -0.887F, -4.245F, 0F, -0.887F, -4.245F); // Stock block
		gunModel[281].setRotationPoint(0F, 0F, 0F);

		gunModel[282].addShapeBox(-2.028F, -3.69F, -0.423F, 3, 1, 5, 0F, 0F, 0F, -0.091F, -2.437F, 0F, -0.091F, -2.437F, 0F, -4.245F, 0F, 0F, -4.245F, 0F, -0.887F, 0F, -2.437F, -0.887F, 0F, -2.437F, -0.887F, -4.154F, 0F, -0.887F, -4.154F); // Stock block
		gunModel[282].setRotationPoint(0F, 0F, 0F);

		gunModel[283].addShapeBox(-2.028F, -3.577F, -0.423F, 3, 9, 5, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -4.154F, 0F, 0F, -4.154F, 0F, -7.395F, 0F, -2.437F, -7.592F, 0F, -2.437F, -7.592F, -4.154F, 0F, -7.395F, -4.154F); // Stock block
		gunModel[283].setRotationPoint(0F, 0F, 0F);

		gunModel[284].addShapeBox(-2.028F, -2.169F, -0.423F, 1, 3, 5, 0F, -0.563F, 0F, 0F, -0.437F, -0.113F, -0.091F, -0.437F, -0.113F, -4.245F, -0.563F, 0F, -4.154F, 0F, -2.803F, 0F, -1F, -2.69F, -0.091F, -1F, -2.69F, -4.245F, 0F, -2.803F, -4.154F); // Stock block
		gunModel[284].setRotationPoint(0F, 0F, 0F);

		gunModel[285].addShapeBox(-1.465F, -3.69F, -0.423F, 4, 1, 5, 0F, 0F, 0F, -0.091F, -3.211F, 0F, -0.091F, -3.211F, 0F, -4.245F, 0F, 0F, -4.245F, 0F, -0.887F, 0F, -3.211F, -0.887F, 0F, -3.211F, -0.887F, -4.154F, 0F, -0.887F, -4.154F); // Stock block
		gunModel[285].setRotationPoint(0F, 0F, 0F);

		gunModel[286].addShapeBox(-1.465F, -3.577F, -0.423F, 5, 8, 5, 0F, 0F, 0F, 0F, -4.211F, 0F, 0F, -4.211F, 0F, -4.154F, 0F, 0F, -4.154F, 0F, -6.592F, 0F, -4.211F, -6.789F, 0F, -4.211F, -6.789F, -4.154F, 0F, -6.592F, -4.154F); // Stock block
		gunModel[286].setRotationPoint(0F, 0F, 0F);

		gunModel[287].addShapeBox(-1.465F, -2.366F, -0.423F, 1, 5, 5, 0F, -0.789F, 0F, 0F, -0.211F, -0.112F, -0.091F, -0.211F, -0.112F, -4.245F, -0.789F, 0F, -4.154F, 0F, -4.803F, 0F, -1F, -4.69F, -0.091F, -1F, -4.69F, -4.245F, 0F, -4.803F, -4.154F); // Stock block
		gunModel[287].setRotationPoint(0F, 0F, 0F);

		gunModel[288].addShapeBox(-0.676F, -3.69F, -0.423F, 2, 1, 5, 0F, 0F, 0F, -0.091F, -1.747F, -0.056F, -0.091F, -1.747F, -0.056F, -4.245F, 0F, 0F, -4.245F, 0F, -0.887F, 0F, -1.747F, -0.831F, 0F, -1.747F, -0.831F, -4.154F, 0F, -0.887F, -4.154F); // Stock block
		gunModel[288].setRotationPoint(0F, 0F, 0F);

		gunModel[289].addShapeBox(-0.676F, -3.577F, -0.423F, 2, 7, 5, 0F, 0F, 0F, 0F, -1.747F, -0.056F, 0F, -1.747F, -0.056F, -4.154F, 0F, 0F, -4.154F, 0F, -5.789F, 0F, -1.747F, -5.846F, 0F, -1.747F, -5.846F, -4.154F, 0F, -5.789F, -4.154F); // Stock block
		gunModel[289].setRotationPoint(0F, 0F, 0F);

		gunModel[290].addShapeBox(-0.676F, -2.423F, -0.423F, 2, 1, 5, 0F, 0F, -0.057F, 0F, -1.747F, 0F, 0F, -1.747F, 0F, -4.154F, 0F, -0.057F, -4.154F, 0F, -0.831F, -0.091F, -1.747F, -0.887F, -0.091F, -1.747F, -0.887F, -4.245F, 0F, -0.831F, -4.245F); // Stock block
		gunModel[290].setRotationPoint(0F, 0F, 0F);

		gunModel[291].addShapeBox(-6.457F, -4.057F, -0.338F, 1, 12, 4, 0F, -0.127F, 0F, -0.09F, -0.853F, -0.113F, 0F, -0.853F, -0.113F, -3.324F, -0.127F, 0F, -3.414F, 0F, -9.803F, -0.09F, -0.98F, -9.689F, 0F, -0.98F, -9.689F, -3.324F, 0F, -9.803F, -3.414F); // Stock
		gunModel[291].setRotationPoint(0F, 0F, 0F);

		gunModel[292].addShapeBox(-6.437F, -3.944F, -0.338F, 12, 15, 4, 0F, 0F, -2.198F, 0F, -11.873F, 0F, 0F, -11.873F, 0F, -3.324F, 0F, -2.198F, -3.324F, 0F, -12.155F, 0F, -11.873F, -12.042F, 0F, -11.873F, -12.042F, -3.324F, 0F, -12.155F, -3.324F); // Stock
		gunModel[292].setRotationPoint(0F, 0F, 0F);

		gunModel[293].addShapeBox(-6.437F, -1.099F, -0.338F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.873F, -0.113F, 0F, -0.873F, -0.113F, -3.324F, 0F, 0F, -3.324F, 0F, -0.887F, -0.09F, -0.873F, -0.774F, -0.09F, -0.873F, -0.774F, -3.414F, 0F, -0.887F, -3.414F); // Stock
		gunModel[293].setRotationPoint(0F, 0F, 0F);

		gunModel[294].addShapeBox(-6.31F, -4.254F, -0.338F, 1, 2, 4, 0F, -0.197F, 0F, -0.09F, -0.803F, -0.113F, 0F, -0.803F, -0.113F, -3.324F, -0.197F, 0F, -3.414F, 0F, -1.802F, -0.09F, -1F, -1.69F, 0F, -1F, -1.69F, -3.324F, 0F, -1.802F, -3.414F); // Stock
		gunModel[294].setRotationPoint(0F, 0F, 0F);

		gunModel[295].addShapeBox(-6.31F, -4.141F, -0.338F, 2, 16, 4, 0F, 0F, -0.197F, 0F, -1.803F, 0F, 0F, -1.803F, 0F, -3.324F, 0F, -0.197F, -3.324F, 0F, -12.845F, 0F, -1.803F, -12.845F, 0F, -1.803F, -12.845F, -3.324F, 0F, -12.845F, -3.324F); // Stock
		gunModel[295].setRotationPoint(0F, 0F, 0F);

		gunModel[296].addShapeBox(-6.31F, -0.986F, -0.338F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -3.324F, 0F, 0F, -3.324F, 0F, -0.887F, -0.09F, -0.803F, -0.887F, -0.09F, -0.803F, -0.887F, -3.414F, 0F, -0.887F, -3.414F); // Stock
		gunModel[296].setRotationPoint(0F, 0F, 0F);

		gunModel[297].addShapeBox(-6.113F, -4.254F, -0.338F, 1, 7, 4, 0F, 0F, -0.113F, 0F, -1F, 0F, -0.09F, -1F, 0F, -3.414F, 0F, -0.113F, -3.324F, -1.155F, -6.408F, 0F, 0.155F, -6.521F, -0.09F, 0.155F, -6.521F, -3.414F, -1.155F, -6.408F, -3.324F); // Stock
		gunModel[297].setRotationPoint(0F, 0F, 0F);

		gunModel[298].addShapeBox(-6.113F, -4.141F, -0.338F, 7, 16, 4, 0F, 0F, 0F, 0F, -5.845F, -0.479F, 0F, -5.845F, -0.479F, -3.324F, 0F, 0F, -3.324F, 0F, -12.845F, 0F, -5.845F, -13.408F, 0F, -5.845F, -13.408F, -3.324F, 0F, -12.845F, -3.324F); // Stock
		gunModel[298].setRotationPoint(0F, 0F, 0F);

		gunModel[299].addShapeBox(-6.113F, -1.549F, -0.338F, 1, 7, 4, 0F, -1.155F, 0F, 0F, 0.155F, -0.112F, -0.09F, 0.155F, -0.112F, -3.414F, -1.155F, 0F, -3.324F, 0F, -6.437F, 0F, -1F, -6.324F, -0.09F, -1F, -6.324F, -3.414F, 0F, -6.437F, -3.324F); // Stock
		gunModel[299].setRotationPoint(0F, 0F, 0F);

		gunModel[300].addShapeBox(-4.958F, -3.775F, -0.338F, 1, 6, 4, 0F, 0F, -0.113F, 0F, -1F, 0F, -0.09F, -1F, 0F, -3.414F, 0F, -0.113F, -3.324F, -1.099F, -5.408F, 0F, 0.099F, -5.521F, -0.09F, 0.099F, -5.521F, -3.414F, -1.099F, -5.408F, -3.324F); // Stock
		gunModel[300].setRotationPoint(0F, 0F, 0F);

		gunModel[301].addShapeBox(-4.958F, -3.662F, -0.338F, 7, 11, 4, 0F, 0F, 0F, 0F, -5.901F, -0.479F, 0F, -5.901F, -0.479F, -3.324F, 0F, 0F, -3.324F, 0F, -8.887F, 0F, -5.901F, -9.479F, 0F, -5.901F, -9.479F, -3.324F, 0F, -8.887F, -3.324F); // Stock
		gunModel[301].setRotationPoint(0F, 0F, 0F);

		gunModel[302].addShapeBox(-4.958F, -2.141F, -0.338F, 1, 7, 4, 0F, -1.099F, 0F, 0F, 0.099F, -0.113F, -0.09F, 0.099F, -0.113F, -3.414F, -1.099F, 0F, -3.324F, 0F, -6.408F, 0F, -1F, -6.296F, -0.09F, -1F, -6.296F, -3.414F, 0F, -6.408F, -3.324F); // Stock
		gunModel[302].setRotationPoint(0F, 0F, 0F);

		gunModel[303].addShapeBox(1.296F, -1.862F, -0.141F, 1, 4, 2, 0F, 0F, -0.005F, 0F, -0.888F, 0F, 0F, -0.888F, 0F, -1.718F, 0F, -0.005F, -1.718F, -0.029F, -3.361F, 0F, -0.86F, -3.394F, 0F, -0.86F, -3.394F, -1.718F, -0.029F, -3.361F, -1.718F); // Trigger guard
		gunModel[303].setRotationPoint(0F, 0F, 0F);

		gunModel[304].addShapeBox(1.325F, -1.256F, -0.141F, 1, 3, 2, 0F, 0F, -0.033F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -1.718F, 0F, -0.033F, -1.718F, -0.281F, -2.588F, 0F, -0.664F, -2.703F, 0F, -0.664F, -2.703F, -1.718F, -0.281F, -2.588F, -1.718F); // Trigger guard
		gunModel[304].setRotationPoint(0F, 0F, 0F);

		gunModel[305].addShapeBox(1.606F, -0.959F, -0.141F, 3, 1, 2, 0F, -0.055F, 0F, 0F, -2.407F, -0.057F, 0F, -2.407F, -0.057F, -1.718F, -0.055F, 0F, -1.718F, 0F, -0.885F, 0F, -2.41F, -0.83F, 0F, -2.41F, -0.83F, -1.718F, 0F, -0.885F, -1.718F); // Trigger guard
		gunModel[305].setRotationPoint(0F, 0F, 0F);

		gunModel[306].addShapeBox(2.196F, -0.929F, -0.141F, 3, 1, 2, 0F, -0.003F, -0.027F, 0F, -2.455F, 0F, 0F, -2.455F, 0F, -1.718F, -0.003F, -0.027F, -1.718F, 0F, -0.86F, 0F, -2.416F, -0.889F, 0F, -2.416F, -0.889F, -1.718F, 0F, -0.86F, -1.718F); // Trigger guard
		gunModel[306].setRotationPoint(0F, 0F, 0F);

		gunModel[307].addShapeBox(2.741F, -1.167F, -0.141F, 1, 2, 2, 0F, -0.233F, 0F, 0F, -0.687F, -0.08F, 0F, -0.687F, -0.08F, -1.718F, -0.233F, 0F, -1.718F, 0F, -1.762F, 0F, -0.961F, -1.651F, 0F, -0.961F, -1.651F, -1.718F, 0F, -1.762F, -1.718F); // Trigger guard
		gunModel[307].setRotationPoint(0F, 0F, 0F);

		gunModel[308].addShapeBox(1.787F, -1.86F, -0.085F, 1, 2, 1, 0F, -0.091F, 0F, 0F, -0.721F, -0.058F, 0F, -0.721F, -0.058F, -0.83F, -0.091F, 0F, -0.83F, 0F, -1.611F, 0F, -0.856F, -1.599F, 0F, -0.856F, -1.599F, -0.83F, 0F, -1.611F, -0.83F); // Trigger
		gunModel[308].setRotationPoint(0F, 0F, 0F);

		gunModel[309].addShapeBox(1.787F, -1.471F, -0.085F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.856F, -0.012F, 0F, -0.856F, -0.012F, -0.83F, 0F, 0F, -0.83F, -0.075F, -1.693F, 0F, -0.818F, -1.731F, 0F, -0.818F, -1.731F, -0.83F, -0.075F, -1.693F, -0.83F); // Trigger
		gunModel[309].setRotationPoint(0F, 0F, 0F);

		gunModel[310].addShapeBox(1.862F, -1.202F, -0.085F, 1, 2, 1, 0F, 0F, -0.038F, 0F, -0.893F, 0F, 0F, -0.893F, 0F, -0.83F, 0F, -0.038F, -0.83F, -0.129F, -1.763F, 0F, -0.797F, -1.805F, 0F, -0.797F, -1.805F, -0.83F, -0.129F, -1.763F, -0.83F); // Trigger
		gunModel[310].setRotationPoint(0F, 0F, 0F);

		gunModel[311].addShapeBox(0.225F, -1.859F, -0.268F, 1, 3, 3, 0F, -0.057F, 0F, -0.099F, -0.802F, 0F, 0F, -0.802F, 0F, -2.464F, -0.057F, 0F, -2.563F, 0F, -2.493F, -0.099F, -0.859F, -2.493F, 0F, -0.859F, -2.493F, -2.464F, 0F, -2.493F, -2.563F); // Grip
		gunModel[311].setRotationPoint(0F, 0F, 0F);

		gunModel[312].addShapeBox(1.155F, -1.859F, -0.268F, 1, 3, 3, 0F, 0F, 0F, 0F, -0.859F, 0F, -0.099F, -0.859F, 0F, -2.563F, 0F, 0F, -2.464F, 0F, -2.493F, 0F, -0.859F, -2.493F, -0.099F, -0.859F, -2.493F, -2.563F, 0F, -2.493F, -2.464F); // Grip
		gunModel[312].setRotationPoint(0F, 0F, 0F);

		gunModel[313].addShapeBox(0.366F, -1.859F, -0.268F, 4, 3, 3, 0F, -0.057F, 0F, 0F, -3.211F, 0F, 0F, -3.211F, 0F, -2.464F, -0.057F, 0F, -2.464F, 0F, -2.493F, 0F, -3.211F, -2.493F, 0F, -3.211F, -2.493F, -2.464F, 0F, -2.493F, -2.464F); // Grip
		gunModel[313].setRotationPoint(0F, 0F, 0F);

		gunModel[314].addShapeBox(-0.141F, -1.352F, -0.268F, 1, 4, 3, 0F, -0.366F, 0F, -0.099F, -0.493F, 0F, 0F, -0.493F, 0F, -2.464F, -0.366F, 0F, -2.563F, 0F, -3.493F, -0.099F, -0.859F, -3.493F, 0F, -0.859F, -3.493F, -2.464F, 0F, -3.493F, -2.563F); // Grip
		gunModel[314].setRotationPoint(0F, 0F, 0F);

		gunModel[315].addShapeBox(1.099F, -1.352F, -0.268F, 1, 3, 3, 0F, -0.056F, 0F, 0F, -0.803F, 0F, -0.099F, -0.803F, 0F, -2.563F, -0.056F, 0F, -2.464F, 0F, -2.493F, 0F, -0.86F, -2.493F, -0.099F, -0.86F, -2.493F, -2.563F, 0F, -2.493F, -2.464F); // Grip
		gunModel[315].setRotationPoint(0F, 0F, 0F);

		gunModel[316].addShapeBox(0F, -1.352F, -0.268F, 6, 4, 3, 0F, -0.366F, 0F, 0F, -4.845F, 0F, 0F, -4.845F, 0F, -2.464F, -0.366F, 0F, -2.464F, 0F, -3.493F, 0F, -4.901F, -3.493F, 0F, -4.901F, -3.493F, -2.464F, 0F, -3.493F, -2.464F); // Grip
		gunModel[316].setRotationPoint(0F, 0F, 0F);

		gunModel[317].addShapeBox(-0.479F, -0.845F, -0.268F, 1, 3, 3, 0F, -0.338F, 0F, -0.099F, -0.521F, 0F, 0F, -0.521F, 0F, -2.464F, -0.338F, 0F, -2.563F, 0F, -2.549F, -0.099F, -0.859F, -2.549F, 0F, -0.859F, -2.549F, -2.464F, 0F, -2.549F, -2.563F); // Grip
		gunModel[317].setRotationPoint(0F, 0F, 0F);

		gunModel[318].addShapeBox(0.845F, -0.845F, -0.268F, 1, 3, 3, 0F, -0.254F, 0F, 0F, -0.606F, 0F, -0.099F, -0.606F, 0F, -2.563F, -0.254F, 0F, -2.464F, 0F, -2.549F, 0F, -0.859F, -2.549F, -0.099F, -0.859F, -2.549F, -2.563F, 0F, -2.549F, -2.464F); // Grip
		gunModel[318].setRotationPoint(0F, 0F, 0F);

		gunModel[319].addShapeBox(-0.338F, -0.845F, -0.268F, 6, 3, 3, 0F, -0.338F, 0F, 0F, -4.563F, 0F, 0F, -4.563F, 0F, -2.464F, -0.338F, 0F, -2.464F, 0F, -2.549F, 0F, -4.817F, -2.549F, 0F, -4.817F, -2.549F, -2.464F, 0F, -2.549F, -2.464F); // Grip
		gunModel[319].setRotationPoint(0F, 0F, 0F);

		gunModel[320].addShapeBox(-0.845F, -0.394F, -0.268F, 1, 4, 3, 0F, -0.366F, 0F, -0.099F, -0.493F, 0F, 0F, -0.493F, 0F, -2.464F, -0.366F, 0F, -2.563F, 0F, -3.493F, -0.099F, -0.859F, -3.493F, 0F, -0.859F, -3.493F, -2.464F, 0F, -3.493F, -2.563F); // Grip
		gunModel[320].setRotationPoint(0F, 0F, 0F);

		gunModel[321].addShapeBox(0.592F, -0.394F, -0.268F, 1, 3, 3, 0F, -0.253F, 0F, 0F, -0.606F, 0F, -0.099F, -0.606F, 0F, -2.563F, -0.253F, 0F, -2.464F, 0F, -2.493F, 0F, -0.86F, -2.493F, -0.099F, -0.86F, -2.493F, -2.563F, 0F, -2.493F, -2.464F); // Grip
		gunModel[321].setRotationPoint(0F, 0F, 0F);

		gunModel[322].addShapeBox(-0.704F, -0.394F, -0.268F, 7, 4, 3, 0F, -0.366F, 0F, 0F, -5.451F, 0F, 0F, -5.451F, 0F, -2.464F, -0.366F, 0F, -2.464F, 0F, -3.493F, 0F, -5.704F, -3.493F, 0F, -5.704F, -3.493F, -2.464F, 0F, -3.493F, -2.464F); // Grip
		gunModel[322].setRotationPoint(0F, 0F, 0F);

		gunModel[323].addShapeBox(-1.239F, 0.113F, -0.268F, 1, 4, 3, 0F, -0.394F, 0F, -0.099F, -0.465F, 0F, 0F, -0.465F, 0F, -2.464F, -0.394F, 0F, -2.563F, 0F, -3.493F, -0.099F, -0.86F, -3.493F, 0F, -0.86F, -3.493F, -2.464F, 0F, -3.493F, -2.563F); // Grip
		gunModel[323].setRotationPoint(0F, 0F, 0F);

		gunModel[324].addShapeBox(0.338F, 0.113F, -0.268F, 1, 3, 3, 0F, -0.254F, 0F, 0F, -0.606F, 0F, -0.099F, -0.606F, 0F, -2.563F, -0.254F, 0F, -2.464F, 0F, -2.493F, 0F, -0.859F, -2.493F, -0.099F, -0.859F, -2.493F, -2.563F, 0F, -2.493F, -2.464F); // Grip
		gunModel[324].setRotationPoint(0F, 0F, 0F);

		gunModel[325].addShapeBox(-1.099F, 0.113F, -0.268F, 8, 4, 3, 0F, -0.395F, 0F, 0F, -6.309F, 0F, 0F, -6.309F, 0F, -2.464F, -0.395F, 0F, -2.464F, 0F, -3.493F, 0F, -6.563F, -3.493F, 0F, -6.563F, -3.493F, -2.464F, 0F, -3.493F, -2.464F); // Grip
		gunModel[325].setRotationPoint(0F, 0F, 0F);

		gunModel[326].addShapeBox(-1.268F, 0.62F, -0.268F, 1, 1, 3, 0F, -0.029F, 0F, -0.099F, -0.831F, 0F, 0F, -0.831F, 0F, -2.464F, -0.029F, 0F, -2.563F, 0F, -0.831F, -0.099F, -0.859F, -0.831F, 0F, -0.859F, -0.831F, -2.464F, 0F, -0.831F, -2.563F); // Grip
		gunModel[326].setRotationPoint(0F, 0F, 0F);

		gunModel[327].addShapeBox(0.254F, 0.62F, -0.268F, 1, 1, 3, 0F, -0.084F, 0F, 0F, -0.775F, 0F, -0.099F, -0.775F, 0F, -2.563F, -0.084F, 0F, -2.464F, 0F, -0.831F, 0F, -0.86F, -0.831F, -0.099F, -0.86F, -0.831F, -2.563F, 0F, -0.831F, -2.464F); // Grip
		gunModel[327].setRotationPoint(0F, 0F, 0F);

		gunModel[328].addShapeBox(-1.127F, 0.62F, -0.268F, 8, 1, 3, 0F, -0.028F, 0F, 0F, -6.535F, 0F, 0F, -6.535F, 0F, -2.464F, -0.028F, 0F, -2.464F, 0F, -0.831F, 0F, -6.619F, -0.831F, 0F, -6.619F, -0.831F, -2.464F, 0F, -0.831F, -2.464F); // Grip
		gunModel[328].setRotationPoint(0F, 0F, 0F);

		gunModel[329].addShapeBox(-1.268F, 0.789F, -0.268F, 1, 4, 3, 0F, 0F, 0F, -0.099F, -0.859F, 0F, 0F, -0.859F, 0F, -2.464F, 0F, 0F, -2.563F, -0.592F, -3.831F, -0.099F, -0.267F, -3.831F, 0F, -0.267F, -3.831F, -2.464F, -0.592F, -3.831F, -2.563F); // Grip
		gunModel[329].setRotationPoint(0F, 0F, 0F);

		gunModel[330].addShapeBox(0.169F, 0.789F, -0.268F, 1, 1, 3, 0F, -0.085F, 0F, 0F, -0.775F, 0F, -0.099F, -0.775F, 0F, -2.563F, -0.085F, 0F, -2.464F, 0F, -0.831F, 0F, -0.859F, -0.831F, -0.099F, -0.859F, -0.831F, -2.563F, 0F, -0.831F, -2.464F); // Grip
		gunModel[330].setRotationPoint(0F, 0F, 0F);

		gunModel[331].addShapeBox(-1.127F, 0.789F, -0.268F, 7, 4, 3, 0F, 0F, 0F, 0F, -5.619F, 0F, 0F, -5.619F, 0F, -2.464F, 0F, 0F, -2.464F, -0.592F, -3.831F, 0F, -5.704F, -3.831F, 0F, -5.704F, -3.831F, -2.464F, -0.592F, -3.831F, -2.464F); // Grip
		gunModel[331].setRotationPoint(0F, 0F, 0F);

		gunModel[332].addShapeBox(-0.676F, 0.958F, -0.268F, 1, 3, 3, 0F, 0F, 0F, -0.099F, -0.859F, 0F, 0F, -0.859F, 0F, -2.464F, 0F, 0F, -2.563F, -0.507F, -2.839F, -0.099F, -0.352F, -2.839F, 0F, -0.352F, -2.839F, -2.464F, -0.507F, -2.839F, -2.563F); // Grip
		gunModel[332].setRotationPoint(0F, 0F, 0F);

		gunModel[333].addShapeBox(0.085F, 0.958F, -0.268F, 1, 1, 3, 0F, -0.084F, 0F, 0F, -0.775F, 0F, -0.099F, -0.775F, 0F, -2.563F, -0.084F, 0F, -2.464F, 0F, -0.859F, 0F, -0.86F, -0.859F, -0.099F, -0.86F, -0.859F, -2.563F, 0F, -0.859F, -2.464F); // Grip
		gunModel[333].setRotationPoint(0F, 0F, 0F);

		gunModel[334].addShapeBox(-0.535F, 0.958F, -0.268F, 4, 3, 3, 0F, 0F, 0F, 0F, -3.296F, 0F, 0F, -3.296F, 0F, -2.464F, 0F, 0F, -2.464F, -0.507F, -2.859F, 0F, -3.38F, -2.859F, 0F, -3.38F, -2.859F, -2.464F, -0.507F, -2.859F, -2.464F); // Grip
		gunModel[334].setRotationPoint(0F, 0F, 0F);

		gunModel[335].addShapeBox(-0.07F, 0.831F, -0.225F, 2, 1, 3, 0F, -0.107F, 0F, 0F, -1.741F, 0F, 0F, -1.741F, 0F, -2.55F, -0.107F, 0F, -2.55F, 0F, -0.893F, 0F, -1.634F, -0.893F, 0F, -1.634F, -0.893F, -2.55F, 0F, -0.893F, -2.55F); // Grip ring
		gunModel[335].setRotationPoint(0F, 0F, 0F);

		gunModel[336].addShapeBox(-0.07F, 0.938F, -0.225F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -0.848F, 0F, -1.634F, -0.848F, 0F, -1.634F, -0.848F, -2.55F, 0F, -0.848F, -2.55F); // Grip ring
		gunModel[336].setRotationPoint(0F, 0F, 0F);

		gunModel[337].addShapeBox(-0.07F, 1.09F, -0.225F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -2.55F, 0F, 0F, -2.55F, -0.107F, -0.893F, 0F, -1.741F, -0.893F, 0F, -1.741F, -0.893F, -2.55F, -0.107F, -0.893F, -2.55F); // Grip ring
		gunModel[337].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[5];
		ammoModel[0] = new ModelRendererTurbo(this, 88, 75, textureX, textureY); // Magazine
		ammoModel[1] = new ModelRendererTurbo(this, 152, 65, textureX, textureY); // Magazine
		ammoModel[2] = new ModelRendererTurbo(this, 156, 38, textureX, textureY); // Power pack
		ammoModel[3] = new ModelRendererTurbo(this, 46, 32, textureX, textureY); // Power pack
		ammoModel[4] = new ModelRendererTurbo(this, 198, 137, textureX, textureY); // Power pack

		ammoModel[0].addShapeBox(3.127F, -1.014F, -0.268F, 1, 3, 3, 0F, 0F, -0.056F, 0F, -0.831F, 0F, 0F, -0.831F, 0F, -2.464F, 0F, -0.056F, -2.464F, 0F, -2.465F, 0F, -0.831F, -2.409F, 0F, -0.831F, -2.409F, -2.464F, 0F, -2.465F, -2.464F); // Magazine
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(3.296F, -1.352F, -0.268F, 10, 4, 3, 0F, 0F, -0.338F, 0F, -8.226F, 0F, 0F, -8.226F, 0F, -2.464F, 0F, -0.338F, -2.464F, 0F, -3.071F, 0F, -8.226F, -3.268F, 0F, -8.226F, -3.268F, -2.464F, 0F, -3.071F, -2.464F); // Magazine
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(5.07F, -1.775F, -0.338F, 14, 1, 4, 0F, 0F, 0F, -0.045F, -11.38F, 0F, -0.045F, -11.38F, 0F, -3.369F, 0F, 0F, -3.369F, 0F, -0.943F, 0F, -11.38F, -0.943F, 0F, -11.38F, -0.943F, -3.324F, 0F, -0.943F, -3.324F); // Power pack
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(5.07F, -1.718F, -0.338F, 14, 5, 4, 0F, 0F, 0F, 0F, -11.38F, 0F, 0F, -11.38F, 0F, -3.324F, 0F, 0F, -3.324F, 0F, -4.043F, 0F, -11.38F, -4.465F, 0F, -11.38F, -4.465F, -3.324F, 0F, -4.043F, -3.324F); // Power pack
		ammoModel[3].setRotationPoint(0F, 0F, 0F);

		ammoModel[4].addShapeBox(5.07F, -1.183F, -0.338F, 1, 14, 4, 0F, -2.62F, 0F, 0F, 1.62F, -0.056F, -0.045F, 1.62F, -0.056F, -3.369F, -2.62F, 0F, -3.324F, 0F, -13.578F, 0F, -1F, -13.521F, -0.045F, -1F, -13.521F, -3.369F, 0F, -13.578F, -3.324F); // Power pack
		ammoModel[4].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(18.507F / 16F, 3.352F / 16F, 0F);

		barrelAttachPoint = new Vector3f(18.507F / 16F, 3.352F / 16F, 0F);
		scopeAttachPoint = new Vector3f(6.31F / 16F, 4.479F / 16F, 0F);
		gripAttachPoint = new Vector3f(8.732F / 16F, 2.394F / 16F, 0F);
		stockAttachPoint = new Vector3f(-3.887F / 16F, 2.789F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
