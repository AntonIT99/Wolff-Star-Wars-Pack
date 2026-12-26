// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DH17

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDH17 extends ModelGun //Same as Filename
{
	int textureX = 176;
	int textureY = 176;

	public ModelDH17() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[293];
		gunModel[0] = new ModelRendererTurbo(this, 18, 50, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 170, 74, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 168, 82, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 172, 82, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 70, 92, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 82, 94, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 86, 94, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 78, 101, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 106, 102, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 110, 102, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 126, 38, textureX, textureY); // Bore
		gunModel[11] = new ModelRendererTurbo(this, 42, 76, textureX, textureY); // Bore
		gunModel[12] = new ModelRendererTurbo(this, 78, 78, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 122, 41, textureX, textureY); // Barrel cone
		gunModel[14] = new ModelRendererTurbo(this, 26, 39, textureX, textureY); // Barrel cone
		gunModel[15] = new ModelRendererTurbo(this, 50, 40, textureX, textureY); // Barrel cone
		gunModel[16] = new ModelRendererTurbo(this, 74, 40, textureX, textureY); // Barrel cone
		gunModel[17] = new ModelRendererTurbo(this, 144, 41, textureX, textureY); // Barrel cone
		gunModel[18] = new ModelRendererTurbo(this, 72, 55, textureX, textureY); // Barrel cone
		gunModel[19] = new ModelRendererTurbo(this, 162, 34, textureX, textureY); // Barrel cone
		gunModel[20] = new ModelRendererTurbo(this, 84, 47, textureX, textureY); // Barrel cone
		gunModel[21] = new ModelRendererTurbo(this, 78, 81, textureX, textureY); // Barrel cone
		gunModel[22] = new ModelRendererTurbo(this, 116, 98, textureX, textureY); // Barrel cone
		gunModel[23] = new ModelRendererTurbo(this, 118, 28, textureX, textureY); // Barrel sleeve
		gunModel[24] = new ModelRendererTurbo(this, 84, 27, textureX, textureY); // Barrel sleeve
		gunModel[25] = new ModelRendererTurbo(this, 0, 28, textureX, textureY); // Barrel sleeve
		gunModel[26] = new ModelRendererTurbo(this, 34, 28, textureX, textureY); // Barrel sleeve
		gunModel[27] = new ModelRendererTurbo(this, 68, 34, textureX, textureY); // Barrel sleeve
		gunModel[28] = new ModelRendererTurbo(this, 0, 35, textureX, textureY); // Barrel flute
		gunModel[29] = new ModelRendererTurbo(this, 26, 35, textureX, textureY); // Barrel flute
		gunModel[30] = new ModelRendererTurbo(this, 0, 37, textureX, textureY); // Barrel flute
		gunModel[31] = new ModelRendererTurbo(this, 26, 37, textureX, textureY); // Barrel flute
		gunModel[32] = new ModelRendererTurbo(this, 100, 38, textureX, textureY); // Barrel flute
		gunModel[33] = new ModelRendererTurbo(this, 0, 39, textureX, textureY); // Barrel flute
		gunModel[34] = new ModelRendererTurbo(this, 0, 39, textureX, textureY); // Barrel flute
		gunModel[35] = new ModelRendererTurbo(this, 100, 38, textureX, textureY); // Barrel flute
		gunModel[36] = new ModelRendererTurbo(this, 26, 37, textureX, textureY); // Barrel flute
		gunModel[37] = new ModelRendererTurbo(this, 0, 37, textureX, textureY); // Barrel flute
		gunModel[38] = new ModelRendererTurbo(this, 26, 35, textureX, textureY); // Barrel flute
		gunModel[39] = new ModelRendererTurbo(this, 0, 35, textureX, textureY); // Barrel flute
		gunModel[40] = new ModelRendererTurbo(this, 128, 98, textureX, textureY); // Barrel collar
		gunModel[41] = new ModelRendererTurbo(this, 62, 82, textureX, textureY); // Barrel collar
		gunModel[42] = new ModelRendererTurbo(this, 42, 83, textureX, textureY); // Barrel collar
		gunModel[43] = new ModelRendererTurbo(this, 28, 84, textureX, textureY); // Barrel collar
		gunModel[44] = new ModelRendererTurbo(this, 140, 98, textureX, textureY); // Barrel collar
		gunModel[45] = new ModelRendererTurbo(this, 166, 41, textureX, textureY); // Barrel collar
		gunModel[46] = new ModelRendererTurbo(this, 14, 73, textureX, textureY); // Barrel collar
		gunModel[47] = new ModelRendererTurbo(this, 84, 73, textureX, textureY); // Barrel collar
		gunModel[48] = new ModelRendererTurbo(this, 64, 74, textureX, textureY); // Barrel collar
		gunModel[49] = new ModelRendererTurbo(this, 94, 96, textureX, textureY); // Barrel collar
		gunModel[50] = new ModelRendererTurbo(this, 80, 7, textureX, textureY); // Receiver
		gunModel[51] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Receiver
		gunModel[52] = new ModelRendererTurbo(this, 80, 0, textureX, textureY); // Receiver
		gunModel[53] = new ModelRendererTurbo(this, 0, 7, textureX, textureY); // Receiver
		gunModel[54] = new ModelRendererTurbo(this, 80, 13, textureX, textureY); // Receiver
		gunModel[55] = new ModelRendererTurbo(this, 136, 61, textureX, textureY); // Chamber window
		gunModel[56] = new ModelRendererTurbo(this, 152, 61, textureX, textureY); // Chamber window
		gunModel[57] = new ModelRendererTurbo(this, 0, 41, textureX, textureY); // Chamber window
		gunModel[58] = new ModelRendererTurbo(this, 0, 71, textureX, textureY); // Chamber window
		gunModel[59] = new ModelRendererTurbo(this, 48, 75, textureX, textureY); // Chamber window
		gunModel[60] = new ModelRendererTurbo(this, 68, 28, textureX, textureY); // End cap
		gunModel[61] = new ModelRendererTurbo(this, 98, 46, textureX, textureY); // End cap
		gunModel[62] = new ModelRendererTurbo(this, 44, 47, textureX, textureY); // End cap
		gunModel[63] = new ModelRendererTurbo(this, 64, 47, textureX, textureY); // End cap
		gunModel[64] = new ModelRendererTurbo(this, 102, 54, textureX, textureY); // End cap
		gunModel[65] = new ModelRendererTurbo(this, 72, 108, textureX, textureY); // End cap
		gunModel[66] = new ModelRendererTurbo(this, 28, 76, textureX, textureY); // End cap
		gunModel[67] = new ModelRendererTurbo(this, 98, 76, textureX, textureY); // End cap
		gunModel[68] = new ModelRendererTurbo(this, 112, 76, textureX, textureY); // End cap
		gunModel[69] = new ModelRendererTurbo(this, 130, 108, textureX, textureY); // End cap
		gunModel[70] = new ModelRendererTurbo(this, 118, 91, textureX, textureY); // End cap ring
		gunModel[71] = new ModelRendererTurbo(this, 126, 76, textureX, textureY); // End cap ring
		gunModel[72] = new ModelRendererTurbo(this, 140, 76, textureX, textureY); // End cap ring
		gunModel[73] = new ModelRendererTurbo(this, 154, 76, textureX, textureY); // End cap ring
		gunModel[74] = new ModelRendererTurbo(this, 130, 91, textureX, textureY); // End cap ring
		gunModel[75] = new ModelRendererTurbo(this, 42, 79, textureX, textureY); // End latch
		gunModel[76] = new ModelRendererTurbo(this, 170, 19, textureX, textureY); // End latch
		gunModel[77] = new ModelRendererTurbo(this, 92, 81, textureX, textureY); // End latch
		gunModel[78] = new ModelRendererTurbo(this, 56, 83, textureX, textureY); // End latch
		gunModel[79] = new ModelRendererTurbo(this, 84, 67, textureX, textureY); // End latch
		gunModel[80] = new ModelRendererTurbo(this, 56, 86, textureX, textureY); // End latch
		gunModel[81] = new ModelRendererTurbo(this, 36, 52, textureX, textureY); // End latch
		gunModel[82] = new ModelRendererTurbo(this, 154, 91, textureX, textureY); // End latch
		gunModel[83] = new ModelRendererTurbo(this, 168, 67, textureX, textureY); // End latch
		gunModel[84] = new ModelRendererTurbo(this, 70, 89, textureX, textureY); // End latch
		gunModel[85] = new ModelRendererTurbo(this, 170, 70, textureX, textureY); // End latch
		gunModel[86] = new ModelRendererTurbo(this, 36, 96, textureX, textureY); // End latch
		gunModel[87] = new ModelRendererTurbo(this, 98, 73, textureX, textureY); // End latch
		gunModel[88] = new ModelRendererTurbo(this, 132, 120, textureX, textureY); // End latch
		gunModel[89] = new ModelRendererTurbo(this, 78, 74, textureX, textureY); // End latch
		gunModel[90] = new ModelRendererTurbo(this, 0, 19, textureX, textureY); // Top rail
		gunModel[91] = new ModelRendererTurbo(this, 0, 14, textureX, textureY); // Top rail
		gunModel[92] = new ModelRendererTurbo(this, 64, 19, textureX, textureY); // Top rail
		gunModel[93] = new ModelRendererTurbo(this, 50, 123, textureX, textureY); // Top rail
		gunModel[94] = new ModelRendererTurbo(this, 70, 120, textureX, textureY); // Rear sight
		gunModel[95] = new ModelRendererTurbo(this, 100, 109, textureX, textureY); // Rear sight
		gunModel[96] = new ModelRendererTurbo(this, 80, 120, textureX, textureY); // Rear sight
		gunModel[97] = new ModelRendererTurbo(this, 110, 109, textureX, textureY); // Rear sight
		gunModel[98] = new ModelRendererTurbo(this, 142, 91, textureX, textureY); // Rear sight
		gunModel[99] = new ModelRendererTurbo(this, 122, 120, textureX, textureY); // Rear sight
		gunModel[100] = new ModelRendererTurbo(this, 90, 61, textureX, textureY); // Rear sight
		gunModel[101] = new ModelRendererTurbo(this, 0, 94, textureX, textureY); // Rear sight
		gunModel[102] = new ModelRendererTurbo(this, 36, 102, textureX, textureY); // Rear sight
		gunModel[103] = new ModelRendererTurbo(this, 120, 109, textureX, textureY); // Rear sight
		gunModel[104] = new ModelRendererTurbo(this, 70, 94, textureX, textureY); // Rear sight
		gunModel[105] = new ModelRendererTurbo(this, 122, 120, textureX, textureY); // Rear sight
		gunModel[106] = new ModelRendererTurbo(this, 150, 120, textureX, textureY); // Rear sight
		gunModel[107] = new ModelRendererTurbo(this, 0, 111, textureX, textureY); // Rear sight
		gunModel[108] = new ModelRendererTurbo(this, 122, 120, textureX, textureY); // Rear sight
		gunModel[109] = new ModelRendererTurbo(this, 50, 127, textureX, textureY); // Front sight
		gunModel[110] = new ModelRendererTurbo(this, 168, 61, textureX, textureY); // Front sight
		gunModel[111] = new ModelRendererTurbo(this, 58, 127, textureX, textureY); // Front sight
		gunModel[112] = new ModelRendererTurbo(this, 130, 127, textureX, textureY); // Front sight
		gunModel[113] = new ModelRendererTurbo(this, 168, 76, textureX, textureY); // Front sight
		gunModel[114] = new ModelRendererTurbo(this, 0, 128, textureX, textureY); // Front sight
		gunModel[115] = new ModelRendererTurbo(this, 122, 115, textureX, textureY); // Front sight
		gunModel[116] = new ModelRendererTurbo(this, 32, 111, textureX, textureY); // Front sight
		gunModel[117] = new ModelRendererTurbo(this, 0, 128, textureX, textureY); // Front sight
		gunModel[118] = new ModelRendererTurbo(this, 142, 123, textureX, textureY); // Front sight
		gunModel[119] = new ModelRendererTurbo(this, 160, 120, textureX, textureY); // Front sight
		gunModel[120] = new ModelRendererTurbo(this, 26, 128, textureX, textureY); // Front sight
		gunModel[121] = new ModelRendererTurbo(this, 106, 66, textureX, textureY); // Rail clamp
		gunModel[122] = new ModelRendererTurbo(this, 42, 90, textureX, textureY); // Rail clamp
		gunModel[123] = new ModelRendererTurbo(this, 104, 91, textureX, textureY); // Rail clamp
		gunModel[124] = new ModelRendererTurbo(this, 34, 128, textureX, textureY); // Rail contact
		gunModel[125] = new ModelRendererTurbo(this, 42, 128, textureX, textureY); // Rail contact
		gunModel[126] = new ModelRendererTurbo(this, 42, 128, textureX, textureY); // Rail contact
		gunModel[127] = new ModelRendererTurbo(this, 138, 128, textureX, textureY); // Rail contact
		gunModel[128] = new ModelRendererTurbo(this, 42, 128, textureX, textureY); // Rail contact
		gunModel[129] = new ModelRendererTurbo(this, 150, 125, textureX, textureY); // Rail contact
		gunModel[130] = new ModelRendererTurbo(this, 42, 128, textureX, textureY); // Rail contact
		gunModel[131] = new ModelRendererTurbo(this, 66, 129, textureX, textureY); // Rail contact
		gunModel[132] = new ModelRendererTurbo(this, 158, 125, textureX, textureY); // Rail contact
		gunModel[133] = new ModelRendererTurbo(this, 42, 128, textureX, textureY); // Rail contact
		gunModel[134] = new ModelRendererTurbo(this, 34, 128, textureX, textureY); // Rail contact
		gunModel[135] = new ModelRendererTurbo(this, 160, 0, textureX, textureY); // Selector
		gunModel[136] = new ModelRendererTurbo(this, 36, 62, textureX, textureY); // Selector
		gunModel[137] = new ModelRendererTurbo(this, 52, 62, textureX, textureY); // Selector
		gunModel[138] = new ModelRendererTurbo(this, 0, 64, textureX, textureY); // Meter
		gunModel[139] = new ModelRendererTurbo(this, 120, 60, textureX, textureY); // Meter
		gunModel[140] = new ModelRendererTurbo(this, 16, 66, textureX, textureY); // Meter
		gunModel[141] = new ModelRendererTurbo(this, 158, 7, textureX, textureY); // Bolt lever
		gunModel[142] = new ModelRendererTurbo(this, 92, 84, textureX, textureY); // Bolt lever
		gunModel[143] = new ModelRendererTurbo(this, 132, 34, textureX, textureY); // Bolt lever
		gunModel[144] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Bolt lever
		gunModel[145] = new ModelRendererTurbo(this, 14, 81, textureX, textureY); // Bolt lever
		gunModel[146] = new ModelRendererTurbo(this, 90, 66, textureX, textureY); // Bolt lever
		gunModel[147] = new ModelRendererTurbo(this, 36, 99, textureX, textureY); // Scope eyepiece
		gunModel[148] = new ModelRendererTurbo(this, 60, 102, textureX, textureY); // Scope eyepiece
		gunModel[149] = new ModelRendererTurbo(this, 170, 114, textureX, textureY); // Scope eyepiece
		gunModel[150] = new ModelRendererTurbo(this, 170, 117, textureX, textureY); // Scope eyepiece
		gunModel[151] = new ModelRendererTurbo(this, 170, 120, textureX, textureY); // Scope eyepiece
		gunModel[152] = new ModelRendererTurbo(this, 114, 126, textureX, textureY); // Scope eyepiece
		gunModel[153] = new ModelRendererTurbo(this, 166, 129, textureX, textureY); // Scope eyepiece
		gunModel[154] = new ModelRendererTurbo(this, 8, 130, textureX, textureY); // Scope eyepiece
		gunModel[155] = new ModelRendererTurbo(this, 14, 130, textureX, textureY); // Scope eyepiece
		gunModel[156] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Scope eyepiece
		gunModel[157] = new ModelRendererTurbo(this, 90, 130, textureX, textureY); // Scope eyepiece
		gunModel[158] = new ModelRendererTurbo(this, 96, 130, textureX, textureY); // Scope eyepiece
		gunModel[159] = new ModelRendererTurbo(this, 74, 129, textureX, textureY); // Scope lens
		gunModel[160] = new ModelRendererTurbo(this, 10, 121, textureX, textureY); // Scope lens
		gunModel[161] = new ModelRendererTurbo(this, 20, 121, textureX, textureY); // Scope lens
		gunModel[162] = new ModelRendererTurbo(this, 90, 121, textureX, textureY); // Scope lens
		gunModel[163] = new ModelRendererTurbo(this, 82, 129, textureX, textureY); // Scope lens
		gunModel[164] = new ModelRendererTurbo(this, 48, 69, textureX, textureY); // Scope eyepiece
		gunModel[165] = new ModelRendererTurbo(this, 138, 47, textureX, textureY); // Scope eyepiece
		gunModel[166] = new ModelRendererTurbo(this, 156, 47, textureX, textureY); // Scope eyepiece
		gunModel[167] = new ModelRendererTurbo(this, 0, 50, textureX, textureY); // Scope eyepiece
		gunModel[168] = new ModelRendererTurbo(this, 106, 70, textureX, textureY); // Scope eyepiece
		gunModel[169] = new ModelRendererTurbo(this, 0, 101, textureX, textureY); // Scope eyepiece
		gunModel[170] = new ModelRendererTurbo(this, 106, 84, textureX, textureY); // Scope eyepiece
		gunModel[171] = new ModelRendererTurbo(this, 120, 84, textureX, textureY); // Scope eyepiece
		gunModel[172] = new ModelRendererTurbo(this, 134, 84, textureX, textureY); // Scope eyepiece
		gunModel[173] = new ModelRendererTurbo(this, 66, 101, textureX, textureY); // Scope eyepiece
		gunModel[174] = new ModelRendererTurbo(this, 84, 23, textureX, textureY); // Scope tube
		gunModel[175] = new ModelRendererTurbo(this, 128, 19, textureX, textureY); // Scope tube
		gunModel[176] = new ModelRendererTurbo(this, 0, 23, textureX, textureY); // Scope tube
		gunModel[177] = new ModelRendererTurbo(this, 42, 23, textureX, textureY); // Scope tube
		gunModel[178] = new ModelRendererTurbo(this, 124, 24, textureX, textureY); // Scope tube
		gunModel[179] = new ModelRendererTurbo(this, 48, 102, textureX, textureY); // Scope ring
		gunModel[180] = new ModelRendererTurbo(this, 162, 84, textureX, textureY); // Scope ring
		gunModel[181] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Scope ring
		gunModel[182] = new ModelRendererTurbo(this, 76, 88, textureX, textureY); // Scope ring
		gunModel[183] = new ModelRendererTurbo(this, 94, 102, textureX, textureY); // Scope ring
		gunModel[184] = new ModelRendererTurbo(this, 48, 102, textureX, textureY); // Scope ring
		gunModel[185] = new ModelRendererTurbo(this, 162, 84, textureX, textureY); // Scope ring
		gunModel[186] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Scope ring
		gunModel[187] = new ModelRendererTurbo(this, 76, 88, textureX, textureY); // Scope ring
		gunModel[188] = new ModelRendererTurbo(this, 94, 102, textureX, textureY); // Scope ring
		gunModel[189] = new ModelRendererTurbo(this, 42, 111, textureX, textureY); // Scope turret
		gunModel[190] = new ModelRendererTurbo(this, 12, 95, textureX, textureY); // Scope turret
		gunModel[191] = new ModelRendererTurbo(this, 42, 95, textureX, textureY); // Scope turret
		gunModel[192] = new ModelRendererTurbo(this, 54, 95, textureX, textureY); // Scope turret
		gunModel[193] = new ModelRendererTurbo(this, 52, 111, textureX, textureY); // Scope turret
		gunModel[194] = new ModelRendererTurbo(this, 122, 70, textureX, textureY); // Scope turret
		gunModel[195] = new ModelRendererTurbo(this, 18, 52, textureX, textureY); // Scope turret
		gunModel[196] = new ModelRendererTurbo(this, 118, 53, textureX, textureY); // Scope turret
		gunModel[197] = new ModelRendererTurbo(this, 84, 54, textureX, textureY); // Scope turret
		gunModel[198] = new ModelRendererTurbo(this, 138, 70, textureX, textureY); // Scope turret
		gunModel[199] = new ModelRendererTurbo(this, 62, 111, textureX, textureY); // Scope turret
		gunModel[200] = new ModelRendererTurbo(this, 104, 95, textureX, textureY); // Scope turret
		gunModel[201] = new ModelRendererTurbo(this, 154, 95, textureX, textureY); // Scope turret
		gunModel[202] = new ModelRendererTurbo(this, 24, 96, textureX, textureY); // Scope turret
		gunModel[203] = new ModelRendererTurbo(this, 140, 111, textureX, textureY); // Scope turret
		gunModel[204] = new ModelRendererTurbo(this, 68, 67, textureX, textureY); // Turret cap
		gunModel[205] = new ModelRendererTurbo(this, 136, 54, textureX, textureY); // Turret cap
		gunModel[206] = new ModelRendererTurbo(this, 154, 54, textureX, textureY); // Turret cap
		gunModel[207] = new ModelRendererTurbo(this, 32, 69, textureX, textureY); // Turret cap
		gunModel[208] = new ModelRendererTurbo(this, 60, 123, textureX, textureY); // Scope objective
		gunModel[209] = new ModelRendererTurbo(this, 152, 102, textureX, textureY); // Scope objective
		gunModel[210] = new ModelRendererTurbo(this, 164, 102, textureX, textureY); // Scope objective
		gunModel[211] = new ModelRendererTurbo(this, 24, 103, textureX, textureY); // Scope objective
		gunModel[212] = new ModelRendererTurbo(this, 132, 123, textureX, textureY); // Scope objective
		gunModel[213] = new ModelRendererTurbo(this, 164, 24, textureX, textureY); // Scope objective
		gunModel[214] = new ModelRendererTurbo(this, 162, 90, textureX, textureY); // Scope objective
		gunModel[215] = new ModelRendererTurbo(this, 28, 91, textureX, textureY); // Scope objective
		gunModel[216] = new ModelRendererTurbo(this, 90, 91, textureX, textureY); // Scope objective
		gunModel[217] = new ModelRendererTurbo(this, 130, 104, textureX, textureY); // Scope objective
		gunModel[218] = new ModelRendererTurbo(this, 102, 130, textureX, textureY); // Scope lens
		gunModel[219] = new ModelRendererTurbo(this, 108, 130, textureX, textureY); // Scope lens
		gunModel[220] = new ModelRendererTurbo(this, 146, 130, textureX, textureY); // Scope lens
		gunModel[221] = new ModelRendererTurbo(this, 114, 129, textureX, textureY); // Scope mount
		gunModel[222] = new ModelRendererTurbo(this, 100, 34, textureX, textureY); // Scope mount
		gunModel[223] = new ModelRendererTurbo(this, 122, 129, textureX, textureY); // Scope mount
		gunModel[224] = new ModelRendererTurbo(this, 70, 125, textureX, textureY); // Scope mount
		gunModel[225] = new ModelRendererTurbo(this, 80, 125, textureX, textureY); // Mount screw
		gunModel[226] = new ModelRendererTurbo(this, 0, 107, textureX, textureY); // Mount screw
		gunModel[227] = new ModelRendererTurbo(this, 36, 107, textureX, textureY); // Mount screw
		gunModel[228] = new ModelRendererTurbo(this, 120, 125, textureX, textureY); // Mount screw
		gunModel[229] = new ModelRendererTurbo(this, 70, 125, textureX, textureY); // Scope mount
		gunModel[230] = new ModelRendererTurbo(this, 80, 125, textureX, textureY); // Mount screw
		gunModel[231] = new ModelRendererTurbo(this, 48, 107, textureX, textureY); // Mount screw
		gunModel[232] = new ModelRendererTurbo(this, 60, 107, textureX, textureY); // Mount screw
		gunModel[233] = new ModelRendererTurbo(this, 120, 125, textureX, textureY); // Mount screw
		gunModel[234] = new ModelRendererTurbo(this, 82, 108, textureX, textureY); // Trigger frame
		gunModel[235] = new ModelRendererTurbo(this, 148, 84, textureX, textureY); // Trigger frame
		gunModel[236] = new ModelRendererTurbo(this, 166, 95, textureX, textureY); // Trigger frame
		gunModel[237] = new ModelRendererTurbo(this, 142, 104, textureX, textureY); // Trigger frame
		gunModel[238] = new ModelRendererTurbo(this, 82, 96, textureX, textureY); // Trigger frame
		gunModel[239] = new ModelRendererTurbo(this, 14, 89, textureX, textureY); // Trigger frame
		gunModel[240] = new ModelRendererTurbo(this, 100, 121, textureX, textureY); // Trigger frame
		gunModel[241] = new ModelRendererTurbo(this, 172, 58, textureX, textureY); // Trigger guard
		gunModel[242] = new ModelRendererTurbo(this, 22, 41, textureX, textureY); // Trigger guard
		gunModel[243] = new ModelRendererTurbo(this, 32, 66, textureX, textureY); // Trigger guard
		gunModel[244] = new ModelRendererTurbo(this, 172, 54, textureX, textureY); // Trigger guard
		gunModel[245] = new ModelRendererTurbo(this, 68, 62, textureX, textureY); // Trigger guard
		gunModel[246] = new ModelRendererTurbo(this, 64, 69, textureX, textureY); // Trigger guard
		gunModel[247] = new ModelRendererTurbo(this, 28, 73, textureX, textureY); // Trigger guard
		gunModel[248] = new ModelRendererTurbo(this, 152, 130, textureX, textureY); // Trigger
		gunModel[249] = new ModelRendererTurbo(this, 66, 95, textureX, textureY); // Trigger
		gunModel[250] = new ModelRendererTurbo(this, 66, 98, textureX, textureY); // Trigger
		gunModel[251] = new ModelRendererTurbo(this, 72, 114, textureX, textureY); // Grip
		gunModel[252] = new ModelRendererTurbo(this, 110, 121, textureX, textureY); // Grip
		gunModel[253] = new ModelRendererTurbo(this, 150, 28, textureX, textureY); // Grip
		gunModel[254] = new ModelRendererTurbo(this, 82, 114, textureX, textureY); // Grip
		gunModel[255] = new ModelRendererTurbo(this, 130, 114, textureX, textureY); // Grip
		gunModel[256] = new ModelRendererTurbo(this, 98, 40, textureX, textureY); // Grip
		gunModel[257] = new ModelRendererTurbo(this, 150, 114, textureX, textureY); // Grip
		gunModel[258] = new ModelRendererTurbo(this, 160, 114, textureX, textureY); // Grip
		gunModel[259] = new ModelRendererTurbo(this, 22, 46, textureX, textureY); // Grip
		gunModel[260] = new ModelRendererTurbo(this, 10, 115, textureX, textureY); // Grip
		gunModel[261] = new ModelRendererTurbo(this, 20, 115, textureX, textureY); // Grip
		gunModel[262] = new ModelRendererTurbo(this, 118, 47, textureX, textureY); // Grip
		gunModel[263] = new ModelRendererTurbo(this, 92, 115, textureX, textureY); // Grip
		gunModel[264] = new ModelRendererTurbo(this, 90, 107, textureX, textureY); // Grip
		gunModel[265] = new ModelRendererTurbo(this, 36, 55, textureX, textureY); // Grip
		gunModel[266] = new ModelRendererTurbo(this, 102, 115, textureX, textureY); // Grip
		gunModel[267] = new ModelRendererTurbo(this, 152, 107, textureX, textureY); // Grip
		gunModel[268] = new ModelRendererTurbo(this, 54, 55, textureX, textureY); // Grip
		gunModel[269] = new ModelRendererTurbo(this, 162, 107, textureX, textureY); // Grip
		gunModel[270] = new ModelRendererTurbo(this, 152, 107, textureX, textureY); // Grip
		gunModel[271] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Grip
		gunModel[272] = new ModelRendererTurbo(this, 12, 108, textureX, textureY); // Grip
		gunModel[273] = new ModelRendererTurbo(this, 22, 108, textureX, textureY); // Grip
		gunModel[274] = new ModelRendererTurbo(this, 18, 59, textureX, textureY); // Grip
		gunModel[275] = new ModelRendererTurbo(this, 112, 115, textureX, textureY); // Grip
		gunModel[276] = new ModelRendererTurbo(this, 0, 117, textureX, textureY); // Grip
		gunModel[277] = new ModelRendererTurbo(this, 102, 60, textureX, textureY); // Grip
		gunModel[278] = new ModelRendererTurbo(this, 30, 117, textureX, textureY); // Grip
		gunModel[279] = new ModelRendererTurbo(this, 40, 117, textureX, textureY); // Grip
		gunModel[280] = new ModelRendererTurbo(this, 72, 61, textureX, textureY); // Grip
		gunModel[281] = new ModelRendererTurbo(this, 50, 117, textureX, textureY); // Grip
		gunModel[282] = new ModelRendererTurbo(this, 0, 123, textureX, textureY); // Grip
		gunModel[283] = new ModelRendererTurbo(this, 154, 70, textureX, textureY); // Grip
		gunModel[284] = new ModelRendererTurbo(this, 60, 117, textureX, textureY); // Grip
		gunModel[285] = new ModelRendererTurbo(this, 30, 123, textureX, textureY); // Grip
		gunModel[286] = new ModelRendererTurbo(this, 56, 89, textureX, textureY); // Grip
		gunModel[287] = new ModelRendererTurbo(this, 140, 117, textureX, textureY); // Grip
		gunModel[288] = new ModelRendererTurbo(this, 40, 123, textureX, textureY); // Grip
		gunModel[289] = new ModelRendererTurbo(this, 12, 102, textureX, textureY); // Grip
		gunModel[290] = new ModelRendererTurbo(this, 78, 103, textureX, textureY); // Screw
		gunModel[291] = new ModelRendererTurbo(this, 106, 104, textureX, textureY); // Screw
		gunModel[292] = new ModelRendererTurbo(this, 118, 104, textureX, textureY); // Screw

		gunModel[0].addShapeBox(9.242F, -2.53F, -0.059F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.803F, 0F, 0F, -0.803F, 0F, -0.882F, 0F, 0F, -0.882F, 0F, -0.917F, -0.027F, -0.803F, -0.917F, -0.027F, -0.803F, -0.917F, -0.909F, 0F, -0.917F, -0.909F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(9.242F, -2.53F, 0.032F, 1, 1, 1, 0F, 0F, 0F, -0.027F, -0.803F, 0F, -0.027F, -0.803F, -0.069F, -0.877F, 0F, -0.069F, -0.877F, 0F, -0.917F, 0F, -0.803F, -0.917F, 0F, -0.803F, -0.879F, -0.948F, 0F, -0.879F, -0.948F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(9.242F, -2.461F, 0.084F, 1, 1, 1, 0F, 0F, 0F, -0.071F, -0.803F, 0F, -0.071F, -0.803F, -0.113F, -0.893F, 0F, -0.113F, -0.893F, 0F, -0.948F, 0F, -0.803F, -0.948F, 0F, -0.803F, -0.887F, -0.98F, 0F, -0.887F, -0.98F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(9.242F, -2.348F, 0.084F, 1, 1, 1, 0F, 0F, 0F, -0.107F, -0.803F, 0F, -0.107F, -0.803F, -0.112F, -0.929F, 0F, -0.112F, -0.929F, 0F, -1F, -0.02F, -0.803F, -1F, -0.02F, -0.803F, -0.94F, -1F, 0F, -0.94F, -1F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(9.242F, -2.288F, 0.032F, 1, 1, 1, 0F, 0F, -0.052F, -0.123F, -0.803F, -0.052F, -0.123F, -0.803F, -0.121F, -0.973F, 0F, -0.121F, -0.973F, 0F, -1F, -0.052F, -0.803F, -1F, -0.052F, -0.803F, -0.962F, -1F, 0F, -0.962F, -1F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(9.242F, -2.25F, -0.059F, 1, 1, 1, 0F, 0F, -0.083F, -0.118F, -0.803F, -0.083F, -0.118F, -0.803F, -0.083F, -1F, 0F, -0.083F, -1F, 0F, -1F, -0.091F, -0.803F, -1F, -0.091F, -0.803F, -1F, -0.973F, 0F, -1F, -0.973F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(9.242F, -2.288F, -0.155F, 1, 1, 1, 0F, 0F, -0.121F, -0.096F, -0.803F, -0.121F, -0.096F, -0.803F, -0.052F, -1F, 0F, -0.052F, -1F, 0F, -0.962F, -0.123F, -0.803F, -0.962F, -0.123F, -0.803F, -1F, -0.929F, 0F, -1F, -0.929F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(9.242F, -2.348F, -0.191F, 1, 1, 1, 0F, 0F, -0.112F, -0.036F, -0.803F, -0.112F, -0.036F, -0.803F, 0F, -1F, 0F, 0F, -1F, 0F, -0.94F, -0.107F, -0.803F, -0.94F, -0.107F, -0.803F, -1F, -0.913F, 0F, -1F, -0.913F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(9.242F, -2.461F, -0.191F, 1, 1, 1, 0F, 0F, -0.113F, 0F, -0.803F, -0.113F, 0F, -0.803F, 0F, -0.964F, 0F, 0F, -0.964F, 0F, -0.887F, -0.087F, -0.803F, -0.887F, -0.087F, -0.803F, -0.948F, -0.893F, 0F, -0.948F, -0.893F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(9.242F, -2.53F, -0.155F, 1, 1, 1, 0F, 0F, -0.069F, 0F, -0.803F, -0.069F, 0F, -0.803F, 0F, -0.904F, 0F, 0F, -0.904F, 0F, -0.879F, -0.071F, -0.803F, -0.879F, -0.071F, -0.803F, -0.917F, -0.877F, 0F, -0.917F, -0.877F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(9.242F, -2.47F, -0.121F, 1, 1, 2, 0F, 0F, 0F, -0.071F, -0.939F, 0F, -0.071F, -0.939F, 0F, -1.829F, 0F, 0F, -1.829F, 0F, -0.929F, 0F, -0.939F, -0.929F, 0F, -0.939F, -0.929F, -1.758F, 0F, -0.929F, -1.758F); // Bore
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(9.242F, -2.399F, -0.121F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -1.758F, 0F, 0F, -1.758F, 0F, -0.899F, 0F, -0.939F, -0.899F, 0F, -0.939F, -0.899F, -1.758F, 0F, -0.899F, -1.758F); // Bore
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(9.242F, -2.298F, -0.121F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -1.758F, 0F, 0F, -1.758F, 0F, -0.929F, -0.071F, -0.939F, -0.929F, -0.071F, -0.939F, -0.929F, -1.829F, 0F, -0.929F, -1.829F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(8.091F, -2.833F, -0.355F, 7, 2, 4, 0F, 0F, 0F, -0.225F, -5.818F, -0.212F, -0.282F, -5.818F, -0.212F, -3.572F, 0F, 0F, -3.515F, 0F, -1.87F, 0F, -5.818F, -1.715F, -0.155F, -5.818F, -1.715F, -3.445F, 0F, -1.87F, -3.29F); // Barrel cone
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(8.091F, -2.703F, -0.485F, 7, 2, 5, 0F, 0F, 0F, -0.13F, -5.818F, -0.155F, -0.285F, -5.818F, -0.155F, -4.315F, 0F, 0F, -4.16F, 0F, -1.775F, 0F, -5.818F, -1.719F, -0.212F, -5.818F, -1.719F, -4.242F, 0F, -1.775F, -4.03F); // Barrel cone
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(8.091F, -2.478F, -0.485F, 7, 2, 5, 0F, 0F, 0F, 0F, -5.818F, -0.056F, -0.212F, -5.818F, -0.056F, -4.242F, 0F, 0F, -4.03F, 0F, -1.741F, 0F, -5.818F, -1.797F, -0.212F, -5.818F, -1.797F, -4.242F, 0F, -1.741F, -4.03F); // Barrel cone
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(8.091F, -2.275F, -0.485F, 7, 2, 5, 0F, 0F, -0.056F, 0F, -5.818F, 0F, -0.212F, -5.818F, 0F, -4.242F, 0F, -0.056F, -4.03F, 0F, -1.719F, -0.13F, -5.818F, -1.874F, -0.285F, -5.818F, -1.874F, -4.315F, 0F, -1.719F, -4.16F); // Barrel cone
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(8.091F, -2.149F, -0.355F, 7, 2, 4, 0F, 0F, -0.155F, 0F, -5.818F, 0F, -0.155F, -5.818F, 0F, -3.445F, 0F, -0.155F, -3.29F, 0F, -1.715F, -0.225F, -5.818F, -1.927F, -0.282F, -5.818F, -1.927F, -3.572F, 0F, -1.715F, -3.515F); // Barrel cone
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(7.848F, -2.848F, -0.366F, 2, 2, 4, 0F, 0F, 0F, -0.232F, -1.742F, 0F, -0.232F, -1.742F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -1.867F, 0F, -1.742F, -1.867F, 0F, -1.742F, -1.867F, -3.268F, 0F, -1.867F, -3.268F); // Barrel cone
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(7.848F, -2.715F, -0.5F, 2, 2, 5, 0F, 0F, 0F, -0.134F, -1.742F, 0F, -0.134F, -1.742F, 0F, -4.134F, 0F, 0F, -4.134F, 0F, -1.767F, 0F, -1.742F, -1.767F, 0F, -1.742F, -1.767F, -4F, 0F, -1.767F, -4F); // Barrel cone
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(7.848F, -2.482F, -0.5F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.742F, 0F, 0F, -1.742F, 0F, -4F, 0F, 0F, -4F, 0F, -1.733F, 0F, -1.742F, -1.733F, 0F, -1.742F, -1.733F, -4F, 0F, -1.733F, -4F); // Barrel cone
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(7.848F, -2.215F, -0.5F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.742F, 0F, 0F, -1.742F, 0F, -4F, 0F, 0F, -4F, 0F, -1.767F, -0.134F, -1.742F, -1.767F, -0.134F, -1.742F, -1.767F, -4.134F, 0F, -1.767F, -4.134F); // Barrel cone
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(7.848F, -1.982F, -0.366F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.742F, 0F, 0F, -1.742F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -1.866F, -0.232F, -1.742F, -1.866F, -0.232F, -1.742F, -1.866F, -3.5F, 0F, -1.866F, -3.5F); // Barrel cone
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(5.485F, -2.811F, -0.338F, 12, 2, 4, 0F, 0F, 0F, -0.214F, -9.606F, 0F, -0.214F, -9.606F, 0F, -3.538F, 0F, 0F, -3.538F, 0F, -1.876F, 0F, -9.606F, -1.876F, 0F, -9.606F, -1.876F, -3.324F, 0F, -1.876F, -3.324F); // Barrel sleeve
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(5.485F, -2.687F, -0.462F, 12, 2, 5, 0F, 0F, 0F, -0.124F, -9.606F, 0F, -0.124F, -9.606F, 0F, -4.2F, 0F, 0F, -4.2F, 0F, -1.785F, 0F, -9.606F, -1.785F, 0F, -9.606F, -1.785F, -4.076F, 0F, -1.785F, -4.076F); // Barrel sleeve
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(5.485F, -2.472F, -0.462F, 12, 2, 5, 0F, 0F, 0F, 0F, -9.606F, 0F, 0F, -9.606F, 0F, -4.076F, 0F, 0F, -4.076F, 0F, -1.753F, 0F, -9.606F, -1.753F, 0F, -9.606F, -1.753F, -4.076F, 0F, -1.753F, -4.076F); // Barrel sleeve
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(5.485F, -2.225F, -0.462F, 12, 2, 5, 0F, 0F, 0F, 0F, -9.606F, 0F, 0F, -9.606F, 0F, -4.076F, 0F, 0F, -4.076F, 0F, -1.785F, -0.124F, -9.606F, -1.785F, -0.124F, -9.606F, -1.785F, -4.2F, 0F, -1.785F, -4.2F); // Barrel sleeve
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(5.485F, -2.01F, -0.338F, 12, 2, 4, 0F, 0F, 0F, 0F, -9.606F, 0F, 0F, -9.606F, 0F, -3.324F, 0F, 0F, -3.324F, 0F, -1.876F, -0.214F, -9.606F, -1.876F, -0.214F, -9.606F, -1.876F, -3.538F, 0F, -1.876F, -3.538F); // Barrel sleeve
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(5.515F, -2.891F, 0.026F, 12, 1, 1, 0F, -0.046F, 0F, -0.029F, -9.742F, 0F, -0.029F, -9.742F, -0.046F, -0.803F, -0.046F, -0.046F, -0.803F, 0F, -0.89F, 0F, -9.697F, -0.89F, 0F, -9.697F, -0.845F, -0.832F, 0F, -0.845F, -0.832F); // Barrel flute
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(5.515F, -2.79F, 0.238F, 12, 1, 1, 0F, -0.046F, 0F, -0.081F, -9.742F, 0F, -0.081F, -9.742F, -0.123F, -0.796F, -0.046F, -0.123F, -0.796F, 0F, -0.92F, 0F, -9.697F, -0.92F, 0F, -9.697F, -0.797F, -0.876F, 0F, -0.797F, -0.876F); // Barrel flute
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(5.515F, -2.572F, 0.387F, 12, 1, 1, 0F, -0.046F, 0F, -0.11F, -9.742F, 0F, -0.11F, -9.742F, -0.168F, -0.845F, -0.046F, -0.168F, -0.845F, 0F, -0.97F, 0F, -9.697F, -0.97F, 0F, -9.697F, -0.802F, -0.955F, 0F, -0.802F, -0.955F); // Barrel flute
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(5.515F, -2.323F, 0.387F, 12, 1, 1, 0F, -0.046F, -0.03F, -0.155F, -9.742F, -0.03F, -0.155F, -9.742F, -0.198F, -0.89F, -0.046F, -0.198F, -0.89F, 0F, -1F, -0.045F, -9.697F, -1F, -0.045F, -9.697F, -0.832F, -1F, 0F, -0.832F, -1F); // Barrel flute
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(5.515F, -2.11F, 0.238F, 12, 1, 1, 0F, -0.046F, -0.08F, -0.204F, -9.742F, -0.08F, -0.204F, -9.742F, -0.203F, -0.919F, -0.046F, -0.203F, -0.919F, 0F, -1F, -0.124F, -9.697F, -1F, -0.124F, -9.697F, -0.877F, -1F, 0F, -0.877F, -1F); // Barrel flute
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(5.515F, -1.961F, 0.026F, 12, 1, 1, 0F, -0.046F, -0.11F, -0.197F, -9.742F, -0.11F, -0.197F, -9.742F, -0.155F, -0.971F, -0.046F, -0.155F, -0.971F, 0F, -1F, -0.168F, -9.697F, -1F, -0.168F, -9.697F, -0.955F, -1F, 0F, -0.955F, -1F); // Barrel flute
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(5.515F, -1.961F, -0.223F, 12, 1, 1, 0F, -0.046F, -0.155F, -0.168F, -9.742F, -0.155F, -0.168F, -9.742F, -0.11F, -1F, -0.046F, -0.11F, -1F, 0F, -0.955F, -0.197F, -9.697F, -0.955F, -0.197F, -9.697F, -1F, -0.971F, 0F, -1F, -0.971F); // Barrel flute
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(5.515F, -2.11F, -0.442F, 12, 1, 1, 0F, -0.046F, -0.203F, -0.123F, -9.742F, -0.203F, -0.123F, -9.742F, -0.08F, -1F, -0.046F, -0.08F, -1F, 0F, -0.877F, -0.204F, -9.697F, -0.877F, -0.204F, -9.697F, -1F, -0.92F, 0F, -1F, -0.92F); // Barrel flute
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(5.515F, -2.323F, -0.542F, 12, 1, 1, 0F, -0.046F, -0.198F, -0.045F, -9.742F, -0.198F, -0.045F, -9.742F, -0.03F, -1F, -0.046F, -0.03F, -1F, 0F, -0.832F, -0.155F, -9.697F, -0.832F, -0.155F, -9.697F, -1F, -0.89F, 0F, -1F, -0.89F); // Barrel flute
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(5.515F, -2.572F, -0.542F, 12, 1, 1, 0F, -0.046F, -0.168F, 0F, -9.742F, -0.168F, 0F, -9.742F, 0F, -0.955F, -0.046F, 0F, -0.955F, 0F, -0.802F, -0.11F, -9.697F, -0.802F, -0.11F, -9.697F, -0.97F, -0.845F, 0F, -0.97F, -0.845F); // Barrel flute
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(5.515F, -2.79F, -0.442F, 12, 1, 1, 0F, -0.046F, -0.123F, 0F, -9.742F, -0.123F, 0F, -9.742F, 0F, -0.877F, -0.046F, 0F, -0.877F, 0F, -0.797F, -0.08F, -9.697F, -0.797F, -0.08F, -9.697F, -0.92F, -0.796F, 0F, -0.92F, -0.796F); // Barrel flute
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(5.515F, -2.891F, -0.223F, 12, 1, 1, 0F, -0.046F, -0.046F, 0F, -9.742F, -0.046F, 0F, -9.742F, 0F, -0.832F, -0.046F, 0F, -0.832F, 0F, -0.845F, -0.029F, -9.697F, -0.845F, -0.029F, -9.697F, -0.89F, -0.803F, 0F, -0.89F, -0.803F); // Barrel flute
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(5.152F, -2.833F, -0.355F, 2, 2, 4, 0F, 0F, 0F, -0.225F, -1.637F, 0F, -0.225F, -1.637F, 0F, -3.515F, 0F, 0F, -3.515F, 0F, -1.87F, 0F, -1.637F, -1.87F, 0F, -1.637F, -1.87F, -3.29F, 0F, -1.87F, -3.29F); // Barrel collar
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(5.152F, -2.703F, -0.485F, 2, 2, 5, 0F, 0F, 0F, -0.13F, -1.637F, 0F, -0.13F, -1.637F, 0F, -4.16F, 0F, 0F, -4.16F, 0F, -1.775F, 0F, -1.637F, -1.775F, 0F, -1.637F, -1.775F, -4.03F, 0F, -1.775F, -4.03F); // Barrel collar
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(5.152F, -2.478F, -0.485F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.637F, 0F, 0F, -1.637F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -1.741F, 0F, -1.637F, -1.741F, 0F, -1.637F, -1.741F, -4.03F, 0F, -1.741F, -4.03F); // Barrel collar
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(5.152F, -2.219F, -0.485F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.637F, 0F, 0F, -1.637F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -1.775F, -0.13F, -1.637F, -1.775F, -0.13F, -1.637F, -1.775F, -4.16F, 0F, -1.775F, -4.16F); // Barrel collar
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(5.152F, -1.994F, -0.355F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.637F, 0F, 0F, -1.637F, 0F, -3.29F, 0F, 0F, -3.29F, 0F, -1.87F, -0.225F, -1.637F, -1.87F, -0.225F, -1.637F, -1.87F, -3.515F, 0F, -1.87F, -3.515F); // Barrel collar
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(5.03F, -2.879F, -0.388F, 1, 2, 4, 0F, 0F, 0F, -0.246F, -0.848F, 0F, -0.246F, -0.848F, 0F, -3.47F, 0F, 0F, -3.47F, 0F, -1.858F, 0F, -0.848F, -1.858F, 0F, -0.848F, -1.858F, -3.224F, 0F, -1.858F, -3.224F); // Barrel collar
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(5.03F, -2.737F, -0.53F, 1, 2, 6, 0F, 0F, 0F, -0.142F, -0.848F, 0F, -0.142F, -0.848F, 0F, -5.082F, 0F, 0F, -5.082F, 0F, -1.754F, 0F, -0.848F, -1.754F, 0F, -0.848F, -1.754F, -4.94F, 0F, -1.754F, -4.94F); // Barrel collar
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(5.03F, -2.491F, -0.53F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -4.94F, 0F, 0F, -4.94F, 0F, -1.715F, 0F, -0.848F, -1.715F, 0F, -0.848F, -1.715F, -4.94F, 0F, -1.715F, -4.94F); // Barrel collar
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(5.03F, -2.206F, -0.53F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -4.94F, 0F, 0F, -4.94F, 0F, -1.754F, -0.142F, -0.848F, -1.754F, -0.142F, -0.848F, -1.754F, -5.082F, 0F, -1.754F, -5.082F); // Barrel collar
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(5.03F, -1.96F, -0.388F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.848F, 0F, 0F, -0.848F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -1.858F, -0.246F, -0.848F, -1.858F, -0.246F, -0.848F, -1.858F, -3.47F, 0F, -1.858F, -3.47F); // Barrel collar
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(-1.879F, -2.848F, -0.366F, 35, 2, 4, 0F, 0F, 0F, -0.232F, -28.06F, 0F, -0.232F, -28.06F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -1.867F, 0F, -28.06F, -1.867F, 0F, -28.06F, -1.867F, -3.268F, 0F, -1.867F, -3.268F); // Receiver
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(-1.879F, -2.715F, -0.5F, 35, 2, 5, 0F, 0F, 0F, -0.134F, -28.06F, 0F, -0.134F, -28.06F, 0F, -4.134F, 0F, 0F, -4.134F, 0F, -1.767F, 0F, -28.06F, -1.767F, 0F, -28.06F, -1.767F, -4F, 0F, -1.767F, -4F); // Receiver
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(-1.879F, -2.482F, -0.5F, 35, 2, 5, 0F, 0F, 0F, 0F, -28.06F, 0F, 0F, -28.06F, 0F, -4F, 0F, 0F, -4F, 0F, -1.733F, 0F, -28.06F, -1.733F, 0F, -28.06F, -1.733F, -4F, 0F, -1.733F, -4F); // Receiver
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(-1.879F, -2.215F, -0.5F, 35, 2, 5, 0F, 0F, 0F, 0F, -28.06F, 0F, 0F, -28.06F, 0F, -4F, 0F, 0F, -4F, 0F, -1.767F, -0.134F, -28.06F, -1.767F, -0.134F, -28.06F, -1.767F, -4.134F, 0F, -1.767F, -4.134F); // Receiver
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(-1.879F, -1.982F, -0.366F, 35, 2, 4, 0F, 0F, 0F, 0F, -28.06F, 0F, 0F, -28.06F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -1.866F, -0.232F, -28.06F, -1.866F, -0.232F, -28.06F, -1.866F, -3.5F, 0F, -1.866F, -3.5F); // Receiver
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(2.924F, -2.485F, -0.512F, 2, 3, 6, 0F, 0F, -0.227F, 0F, -1.894F, 0F, 0F, -1.894F, 0F, -4.976F, 0F, -0.227F, -4.976F, 0F, -2.606F, 0F, -1.894F, -2.591F, 0F, -1.894F, -2.591F, -4.976F, 0F, -2.606F, -4.976F); // Chamber window
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(3.03F, -2.561F, -0.512F, 2, 3, 6, 0F, 0F, -0.076F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -4.976F, 0F, -0.076F, -4.976F, 0F, -2.515F, 0F, -1.788F, -2.515F, 0F, -1.788F, -2.515F, -4.976F, 0F, -2.515F, -4.976F); // Chamber window
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(3.242F, -2.561F, -0.512F, 5, 3, 6, 0F, 0F, 0F, 0F, -4.121F, 0F, 0F, -4.121F, 0F, -4.976F, 0F, 0F, -4.976F, 0F, -2.515F, 0F, -4.121F, -2.515F, 0F, -4.121F, -2.515F, -4.976F, 0F, -2.515F, -4.976F); // Chamber window
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(4.121F, -2.561F, -0.512F, 1, 3, 6, 0F, 0F, 0F, 0F, -0.863F, -0.106F, 0F, -0.863F, -0.106F, -4.976F, 0F, 0F, -4.976F, 0F, -2.515F, 0F, -0.863F, -2.606F, 0F, -0.863F, -2.606F, -4.976F, 0F, -2.515F, -4.976F); // Chamber window
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(4.258F, -2.455F, -0.512F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.97F, -0.091F, 0F, -0.97F, -0.091F, -4.976F, 0F, 0F, -4.976F, 0F, -1.712F, 0F, -0.97F, -1.818F, 0F, -0.97F, -1.818F, -4.976F, 0F, -1.712F, -4.976F); // Chamber window
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(-2.636F, -2.909F, -0.399F, 4, 2, 4, 0F, 0F, 0F, -0.253F, -3.243F, 0F, -0.253F, -3.243F, 0F, -3.455F, 0F, 0F, -3.455F, 0F, -1.854F, 0F, -3.243F, -1.854F, 0F, -3.243F, -1.854F, -3.202F, 0F, -1.854F, -3.202F); // End cap
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(-2.636F, -2.763F, -0.545F, 4, 2, 6, 0F, 0F, 0F, -0.146F, -3.243F, 0F, -0.146F, -3.243F, 0F, -5.056F, 0F, 0F, -5.056F, 0F, -1.747F, 0F, -3.243F, -1.747F, 0F, -3.243F, -1.747F, -4.91F, 0F, -1.747F, -4.91F); // End cap
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(-2.636F, -2.51F, -0.545F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.243F, 0F, 0F, -3.243F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -1.707F, 0F, -3.243F, -1.707F, 0F, -3.243F, -1.707F, -4.91F, 0F, -1.707F, -4.91F); // End cap
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(-2.636F, -2.217F, -0.545F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.243F, 0F, 0F, -3.243F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -1.747F, -0.146F, -3.243F, -1.747F, -0.146F, -3.243F, -1.747F, -5.056F, 0F, -1.747F, -5.056F); // End cap
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(-2.636F, -1.964F, -0.399F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.243F, 0F, 0F, -3.243F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -1.854F, -0.253F, -3.243F, -1.854F, -0.253F, -3.243F, -1.854F, -3.455F, 0F, -1.854F, -3.455F); // End cap
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(-2.758F, -2.909F, -0.399F, 1, 2, 4, 0F, 0F, -0.106F, -0.281F, -0.863F, 0F, -0.253F, -0.863F, 0F, -3.455F, 0F, -0.106F, -3.483F, 0F, -1.776F, -0.077F, -0.863F, -1.854F, 0F, -0.863F, -1.854F, -3.202F, 0F, -1.776F, -3.279F); // End cap
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(-2.758F, -2.763F, -0.545F, 1, 2, 6, 0F, 0F, -0.078F, -0.223F, -0.863F, 0F, -0.146F, -0.863F, 0F, -5.056F, 0F, -0.078F, -5.133F, 0F, -1.718F, -0.106F, -0.863F, -1.747F, 0F, -0.863F, -1.747F, -4.91F, 0F, -1.718F, -5.016F); // End cap
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(-2.758F, -2.51F, -0.545F, 1, 2, 6, 0F, 0F, -0.029F, -0.106F, -0.863F, 0F, 0F, -0.863F, 0F, -4.91F, 0F, -0.029F, -5.016F, 0F, -1.736F, -0.106F, -0.863F, -1.707F, 0F, -0.863F, -1.707F, -4.91F, 0F, -1.736F, -5.016F); // End cap
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(-2.758F, -2.246F, -0.545F, 1, 2, 6, 0F, 0F, 0F, -0.106F, -0.863F, -0.029F, 0F, -0.863F, -0.029F, -4.91F, 0F, 0F, -5.016F, 0F, -1.796F, -0.223F, -0.863F, -1.718F, -0.146F, -0.863F, -1.718F, -5.056F, 0F, -1.796F, -5.133F); // End cap
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(-2.758F, -2.042F, -0.399F, 1, 2, 4, 0F, 0F, 0F, -0.077F, -0.863F, -0.078F, 0F, -0.863F, -0.078F, -3.202F, 0F, 0F, -3.279F, 0F, -1.882F, -0.281F, -0.863F, -1.776F, -0.253F, -0.863F, -1.776F, -3.455F, 0F, -1.882F, -3.483F); // End cap
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(-1.939F, -2.939F, -0.421F, 1, 2, 5, 0F, 0F, 0F, -0.267F, -0.894F, 0F, -0.267F, -0.894F, 0F, -4.425F, 0F, 0F, -4.425F, 0F, -1.846F, 0F, -0.894F, -1.846F, 0F, -0.894F, -1.846F, -4.158F, 0F, -1.846F, -4.158F); // End cap ring
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(-1.939F, -2.785F, -0.576F, 1, 2, 6, 0F, 0F, 0F, -0.155F, -0.894F, 0F, -0.155F, -0.894F, 0F, -5.003F, 0F, 0F, -5.003F, 0F, -1.733F, 0F, -0.894F, -1.733F, 0F, -0.894F, -1.733F, -4.848F, 0F, -1.733F, -4.848F); // End cap ring
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(-1.939F, -2.518F, -0.576F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -4.848F, 0F, 0F, -4.848F, 0F, -1.691F, 0F, -0.894F, -1.691F, 0F, -0.894F, -1.691F, -4.848F, 0F, -1.691F, -4.848F); // End cap ring
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(-1.939F, -2.209F, -0.576F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -4.848F, 0F, 0F, -4.848F, 0F, -1.733F, -0.155F, -0.894F, -1.733F, -0.155F, -0.894F, -1.733F, -5.003F, 0F, -1.733F, -5.003F); // End cap ring
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(-1.939F, -1.942F, -0.421F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -4.158F, 0F, 0F, -4.158F, 0F, -1.846F, -0.267F, -0.894F, -1.846F, -0.267F, -0.894F, -1.846F, -4.425F, 0F, -1.846F, -4.425F); // End cap ring
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(-2.955F, -2.47F, -0.152F, 1, 1, 2, 0F, -0.061F, 0F, -0.025F, -0.939F, -0.031F, 0F, -0.939F, -0.031F, -1.696F, -0.061F, 0F, -1.721F, 0F, -0.954F, -0.025F, -1F, -0.924F, 0F, -1F, -0.924F, -1.696F, 0F, -0.954F, -1.721F); // End latch
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(-2.955F, -2.439F, -0.152F, 1, 3, 2, 0F, 0F, -0.045F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -1.696F, 0F, -0.045F, -1.696F, 0F, -2.47F, 0F, -0.939F, -2.44F, 0F, -0.939F, -2.44F, -1.696F, 0F, -2.47F, -1.696F); // End latch
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(-2.955F, -1.909F, -0.152F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.939F, -0.03F, 0F, -0.939F, -0.03F, -1.696F, 0F, 0F, -1.696F, 0F, -0.97F, -0.025F, -0.939F, -0.939F, -0.025F, -0.939F, -0.939F, -1.721F, 0F, -0.97F, -1.721F); // End latch
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(-2.894F, -2.47F, -0.152F, 1, 1, 2, 0F, 0F, 0F, -0.025F, -0.833F, 0F, -0.025F, -0.833F, 0F, -1.721F, 0F, 0F, -1.721F, 0F, -0.969F, 0F, -0.833F, -0.969F, 0F, -0.833F, -0.969F, -1.696F, 0F, -0.969F, -1.696F); // End latch
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(-2.894F, -2.439F, -0.152F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.833F, 0F, 0F, -0.833F, 0F, -1.696F, 0F, 0F, -1.696F, 0F, -2.44F, 0F, -0.833F, -2.44F, 0F, -0.833F, -2.44F, -1.696F, 0F, -2.44F, -1.696F); // End latch
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(-2.894F, -1.879F, -0.152F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.833F, 0F, 0F, -0.833F, 0F, -1.696F, 0F, 0F, -1.696F, 0F, -0.969F, -0.025F, -0.833F, -0.969F, -0.025F, -0.833F, -0.969F, -1.721F, 0F, -0.969F, -1.721F); // End latch
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(-2.697F, -1.879F, -0.197F, 2, 1, 2, 0F, 0F, 0F, -0.036F, -1.727F, 0F, -0.036F, -1.727F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -0.954F, 0F, -1.727F, -0.954F, 0F, -1.727F, -0.954F, -1.606F, 0F, -0.954F, -1.606F); // End latch
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(-2.697F, -1.833F, -0.197F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.727F, 0F, 0F, -1.727F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -1.773F, 0F, -1.727F, -1.773F, 0F, -1.727F, -1.773F, -1.606F, 0F, -1.773F, -1.606F); // End latch
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(-2.697F, -1.606F, -0.197F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.727F, 0F, 0F, -1.727F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -0.955F, -0.036F, -1.727F, -0.955F, -0.036F, -1.727F, -0.955F, -1.642F, 0F, -0.955F, -1.642F); // End latch
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(-2.424F, -1.879F, -0.197F, 1, 1, 2, 0F, 0F, 0F, -0.036F, -0.849F, 0F, -0.036F, -0.849F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -0.954F, 0F, -0.849F, -0.954F, 0F, -0.849F, -0.954F, -1.606F, 0F, -0.954F, -1.606F); // End latch
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(-2.424F, -1.833F, -0.197F, 1, 2, 2, 0F, 0F, 0F, 0F, -0.849F, 0F, 0F, -0.849F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -1.773F, 0F, -0.849F, -1.879F, 0F, -0.849F, -1.879F, -1.606F, 0F, -1.773F, -1.606F); // End latch
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(-2.424F, -1.712F, -0.197F, 1, 1, 2, 0F, -0.151F, 0F, 0F, -0.849F, -0.045F, -0.036F, -0.849F, -0.045F, -1.642F, -0.151F, 0F, -1.606F, 0F, -0.894F, 0F, -1F, -0.849F, -0.036F, -1F, -0.849F, -1.642F, 0F, -0.894F, -1.606F); // End latch
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(-2.273F, -1.879F, -0.197F, 2, 1, 2, 0F, 0F, 0F, -0.036F, -1.727F, 0F, -0.036F, -1.727F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -0.954F, 0F, -1.727F, -0.954F, 0F, -1.727F, -0.954F, -1.606F, 0F, -0.954F, -1.606F); // End latch
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(-2.273F, -1.833F, -0.197F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.727F, 0F, 0F, -1.727F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -0.879F, 0F, -1.727F, -0.97F, 0F, -1.727F, -0.97F, -1.606F, 0F, -0.879F, -1.606F); // End latch
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(-2.273F, -1.803F, -0.197F, 1, 2, 2, 0F, -0.273F, 0F, 0F, -0.727F, -0.045F, -0.036F, -0.727F, -0.045F, -1.642F, -0.273F, 0F, -1.606F, 0F, -1.909F, 0F, -1F, -1.864F, -0.036F, -1F, -1.864F, -1.642F, 0F, -1.909F, -1.606F); // End latch
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(-1.303F, -3.318F, -0.258F, 29, 1, 3, 0F, 0F, 0F, -0.049F, -23.242F, 0F, -0.049F, -23.242F, 0F, -2.533F, 0F, 0F, -2.533F, 0F, -0.94F, 0F, -23.242F, -0.94F, 0F, -23.242F, -0.94F, -2.484F, 0F, -0.94F, -2.484F); // Top rail
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(-1.303F, -3.258F, -0.258F, 29, 2, 3, 0F, 0F, 0F, 0F, -23.242F, 0F, 0F, -23.242F, 0F, -2.484F, 0F, 0F, -2.484F, 0F, -1.621F, 0F, -23.242F, -1.621F, 0F, -23.242F, -1.621F, -2.484F, 0F, -1.621F, -2.484F); // Top rail
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(-1.303F, -2.879F, -0.258F, 29, 1, 3, 0F, 0F, 0F, 0F, -23.242F, 0F, 0F, -23.242F, 0F, -2.484F, 0F, 0F, -2.484F, 0F, -0.939F, -0.049F, -23.242F, -0.939F, -0.049F, -23.242F, -0.939F, -2.533F, 0F, -0.939F, -2.533F); // Top rail
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(3.97F, -3.303F, -0.28F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.667F, 0F, 0F, -1.667F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -0.833F, 0F, -1.667F, -0.833F, 0F, -1.667F, -0.833F, -2.44F, 0F, -0.833F, -2.44F); // Top rail
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(-1.924F, -3.273F, -0.318F, 1, 1, 4, 0F, -0.076F, 0F, -0.036F, -0.924F, -0.046F, 0F, -0.924F, -0.046F, -3.364F, -0.076F, 0F, -3.4F, 0F, -0.818F, -0.036F, -1F, -0.772F, 0F, -1F, -0.772F, -3.364F, 0F, -0.818F, -3.4F); // Rear sight
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(-1.924F, -3.227F, -0.318F, 1, 2, 4, 0F, 0F, -0.182F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -3.364F, 0F, -0.182F, -3.364F, 0F, -1.606F, 0F, -0.924F, -1.606F, 0F, -0.924F, -1.606F, -3.364F, 0F, -1.606F, -3.364F); // Rear sight
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(-1.924F, -2.833F, -0.318F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -3.364F, 0F, 0F, -3.364F, 0F, -0.955F, -0.036F, -0.924F, -0.955F, -0.036F, -0.924F, -0.955F, -3.4F, 0F, -0.955F, -3.4F); // Rear sight
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(-1.848F, -3.379F, -0.318F, 1, 2, 4, 0F, -0.181F, 0F, -0.036F, -0.819F, -0.046F, 0F, -0.819F, -0.046F, -3.364F, -0.181F, 0F, -3.4F, 0F, -1.894F, -0.036F, -1F, -1.848F, 0F, -1F, -1.848F, -3.364F, 0F, -1.894F, -3.4F); // Rear sight
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(-1.848F, -3.333F, -0.318F, 2, 3, 4, 0F, 0F, -0.106F, 0F, -1.819F, 0F, 0F, -1.819F, 0F, -3.364F, 0F, -0.106F, -3.364F, 0F, -2.5F, 0F, -1.819F, -2.5F, 0F, -1.819F, -2.5F, -3.364F, 0F, -2.5F, -3.364F); // Rear sight
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(-1.848F, -2.833F, -0.318F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.819F, 0F, 0F, -0.819F, 0F, -3.364F, 0F, 0F, -3.364F, 0F, -0.955F, -0.036F, -0.819F, -0.955F, -0.036F, -0.819F, -0.955F, -3.4F, 0F, -0.955F, -3.4F); // Rear sight
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(-1.667F, -3.379F, -0.318F, 2, 1, 4, 0F, 0F, 0F, -0.036F, -1.788F, 0F, -0.036F, -1.788F, 0F, -3.4F, 0F, 0F, -3.4F, 0F, -0.954F, 0F, -1.788F, -0.954F, 0F, -1.788F, -0.954F, -3.364F, 0F, -0.954F, -3.364F); // Rear sight
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(-1.667F, -3.333F, -0.318F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -3.364F, 0F, 0F, -3.364F, 0F, -2.5F, 0F, -1.788F, -2.5F, 0F, -1.788F, -2.5F, -3.364F, 0F, -2.5F, -3.364F); // Rear sight
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(-1.667F, -2.833F, -0.318F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -3.364F, 0F, 0F, -3.364F, 0F, -0.955F, -0.036F, -1.788F, -0.955F, -0.036F, -1.788F, -0.955F, -3.4F, 0F, -0.955F, -3.4F); // Rear sight
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(-1.455F, -3.379F, -0.318F, 1, 2, 4, 0F, 0F, -0.046F, 0F, -1F, 0F, -0.036F, -1F, 0F, -3.4F, 0F, -0.046F, -3.364F, -0.182F, -1.833F, 0F, -0.818F, -1.879F, -0.036F, -0.818F, -1.879F, -3.4F, -0.182F, -1.833F, -3.364F); // Rear sight
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(-1.455F, -3.333F, -0.318F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.818F, -0.121F, 0F, -1.818F, -0.121F, -3.364F, 0F, 0F, -3.364F, 0F, -2.5F, 0F, -1.818F, -2.5F, 0F, -1.818F, -2.5F, -3.364F, 0F, -2.5F, -3.364F); // Rear sight
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(-1.455F, -2.833F, -0.318F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.818F, 0F, 0F, -0.818F, 0F, -3.364F, 0F, 0F, -3.364F, 0F, -0.955F, -0.036F, -0.818F, -0.955F, -0.036F, -0.818F, -0.955F, -3.4F, 0F, -0.955F, -3.4F); // Rear sight
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(-1.273F, -3.258F, -0.318F, 1, 1, 4, 0F, 0F, -0.046F, 0F, -1F, 0F, -0.036F, -1F, 0F, -3.4F, 0F, -0.046F, -3.364F, -0.076F, -0.787F, 0F, -0.924F, -0.833F, -0.036F, -0.924F, -0.833F, -3.4F, -0.076F, -0.787F, -3.364F); // Rear sight
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(-1.273F, -3.212F, -0.318F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.924F, -0.167F, 0F, -0.924F, -0.167F, -3.364F, 0F, 0F, -3.364F, 0F, -1.621F, 0F, -0.924F, -1.621F, 0F, -0.924F, -1.621F, -3.364F, 0F, -1.621F, -3.364F); // Rear sight
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(-1.273F, -2.833F, -0.318F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -3.364F, 0F, 0F, -3.364F, 0F, -0.955F, -0.036F, -0.924F, -0.955F, -0.036F, -0.924F, -0.955F, -3.4F, 0F, -0.955F, -3.4F); // Rear sight
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(4.424F, -3.394F, -0.288F, 1, 1, 3, 0F, -0.061F, 0F, -0.036F, -0.939F, -0.046F, 0F, -0.939F, -0.046F, -2.424F, -0.061F, 0F, -2.46F, 0F, -0.939F, -0.036F, -1F, -0.894F, 0F, -1F, -0.894F, -2.424F, 0F, -0.939F, -2.46F); // Front sight
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(4.424F, -3.348F, -0.288F, 1, 3, 3, 0F, 0F, -0.06F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -2.424F, 0F, -0.06F, -2.424F, 0F, -2.485F, 0F, -0.939F, -2.485F, 0F, -0.939F, -2.485F, -2.424F, 0F, -2.485F, -2.424F); // Front sight
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(4.424F, -2.833F, -0.288F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -0.955F, -0.036F, -0.939F, -0.955F, -0.036F, -0.939F, -0.955F, -2.46F, 0F, -0.955F, -2.46F); // Front sight
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(4.485F, -3.394F, -0.288F, 1, 1, 3, 0F, 0F, 0F, -0.036F, -0.879F, 0F, -0.036F, -0.879F, 0F, -2.46F, 0F, 0F, -2.46F, 0F, -0.954F, 0F, -0.879F, -0.954F, 0F, -0.879F, -0.954F, -2.424F, 0F, -0.954F, -2.424F); // Front sight
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(4.485F, -3.348F, -0.288F, 1, 3, 3, 0F, 0F, 0F, 0F, -0.879F, 0F, 0F, -0.879F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -2.485F, 0F, -0.879F, -2.485F, 0F, -0.879F, -2.485F, -2.424F, 0F, -2.485F, -2.424F); // Front sight
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(4.485F, -2.833F, -0.288F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.879F, 0F, 0F, -0.879F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -0.955F, -0.036F, -0.879F, -0.955F, -0.036F, -0.879F, -0.955F, -2.46F, 0F, -0.955F, -2.46F); // Front sight
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(4.606F, -3.394F, -0.288F, 1, 2, 3, 0F, 0F, -0.046F, 0F, -1F, 0F, -0.036F, -1F, 0F, -2.46F, 0F, -0.046F, -2.424F, -0.167F, -1.697F, 0F, -0.833F, -1.742F, -0.036F, -0.833F, -1.742F, -2.46F, -0.167F, -1.697F, -2.424F); // Front sight
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(4.606F, -3.348F, -0.288F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.833F, -0.257F, 0F, -1.833F, -0.257F, -2.424F, 0F, 0F, -2.424F, 0F, -2.485F, 0F, -1.833F, -2.485F, 0F, -1.833F, -2.485F, -2.424F, 0F, -2.485F, -2.424F); // Front sight
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(4.606F, -2.833F, -0.288F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.833F, 0F, 0F, -0.833F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -0.955F, -0.036F, -0.833F, -0.955F, -0.036F, -0.833F, -0.955F, -2.46F, 0F, -0.955F, -2.46F); // Front sight
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(4.773F, -3.139F, -0.288F, 1, 2, 3, 0F, 0F, -0.048F, 0F, -0.98F, 0F, -0.036F, -0.98F, 0F, -2.46F, 0F, -0.048F, -2.424F, -0.045F, -1.634F, 0F, -0.935F, -1.682F, -0.036F, -0.935F, -1.682F, -2.46F, -0.045F, -1.634F, -2.424F); // Front sight
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(4.773F, -3.091F, -0.288F, 2, 2, 3, 0F, 0F, -0.258F, 0F, -2F, 0F, 0F, -2F, 0F, -2.424F, 0F, -0.258F, -2.424F, -0.045F, -1.742F, 0F, -1.955F, -1.682F, 0F, -1.955F, -1.682F, -2.424F, -0.045F, -1.742F, -2.424F); // Front sight
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(4.773F, -2.833F, -0.288F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.935F, 0F, 0F, -0.935F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -0.955F, -0.036F, -0.935F, -0.955F, -0.036F, -0.935F, -0.955F, -2.46F, 0F, -0.955F, -2.46F); // Front sight
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(-1.182F, -3.303F, -0.295F, 4, 1, 3, 0F, 0F, 0F, -0.024F, -3.273F, 0F, -0.024F, -3.273F, 0F, -2.434F, 0F, 0F, -2.434F, 0F, -0.97F, 0F, -3.273F, -0.97F, 0F, -3.273F, -0.97F, -2.41F, 0F, -0.97F, -2.41F); // Rail clamp
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(-1.182F, -3.273F, -0.295F, 4, 2, 3, 0F, 0F, 0F, 0F, -3.273F, 0F, 0F, -3.273F, 0F, -2.41F, 0F, 0F, -2.41F, 0F, -1.727F, 0F, -3.273F, -1.727F, 0F, -3.273F, -1.727F, -2.41F, 0F, -1.727F, -2.41F); // Rail clamp
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(-1.182F, -3F, -0.295F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.273F, 0F, 0F, -3.273F, 0F, -2.41F, 0F, 0F, -2.41F, 0F, -0.97F, -0.024F, -3.273F, -0.97F, -0.024F, -3.273F, -0.97F, -2.434F, 0F, -0.97F, -2.434F); // Rail clamp
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(-0.311F, -3.015F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.788F, 0F, -0.894F, -0.788F, 0F, -0.894F, -0.788F, -2.304F, 0F, -0.788F, -2.304F); // Rail contact
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(-0.106F, -2.97F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.878F, 0F, -0.909F, -0.878F, 0F, -0.909F, -0.878F, -2.304F, 0F, -0.878F, -2.304F); // Rail contact
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(0.061F, -2.97F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.878F, 0F, -0.909F, -0.878F, 0F, -0.909F, -0.878F, -2.304F, 0F, -0.878F, -2.304F); // Rail contact
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(0.227F, -3.008F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.879F, 0F, 0F, -0.879F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.803F, 0F, -0.879F, -0.803F, 0F, -0.879F, -0.803F, -2.304F, 0F, -0.803F, -2.304F); // Rail contact
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(0.439F, -2.97F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.878F, 0F, -0.909F, -0.878F, 0F, -0.909F, -0.878F, -2.304F, 0F, -0.878F, -2.304F); // Rail contact
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(0.591F, -3.038F, -0.348F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.879F, 0F, 0F, -0.879F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -1.742F, 0F, -0.879F, -1.742F, 0F, -0.879F, -1.742F, -2.304F, 0F, -1.742F, -2.304F); // Rail contact
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(0.818F, -2.97F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.878F, 0F, -0.909F, -0.878F, 0F, -0.909F, -0.878F, -2.304F, 0F, -0.878F, -2.304F); // Rail contact
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(0.985F, -2.985F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.879F, 0F, 0F, -0.879F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.848F, 0F, -0.879F, -0.848F, 0F, -0.879F, -0.848F, -2.304F, 0F, -0.848F, -2.304F); // Rail contact
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(1.136F, -3.038F, -0.348F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -1.742F, 0F, -0.909F, -1.742F, 0F, -0.909F, -1.742F, -2.304F, 0F, -1.742F, -2.304F); // Rail contact
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(1.333F, -2.97F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.878F, 0F, -0.909F, -0.878F, 0F, -0.909F, -0.878F, -2.304F, 0F, -0.878F, -2.304F); // Rail contact
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(1.492F, -3.015F, -0.348F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -2.304F, 0F, 0F, -2.304F, 0F, -0.788F, 0F, -0.894F, -0.788F, 0F, -0.894F, -0.788F, -2.304F, 0F, -0.788F, -2.304F); // Rail contact
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(-1.197F, -2.621F, -0.53F, 2, 1, 6, 0F, -0.089F, 0F, 0F, -1.786F, 0F, 0F, -1.786F, 0F, -4.94F, -0.089F, 0F, -4.94F, 0F, -0.911F, 0F, -1.697F, -0.911F, 0F, -1.697F, -0.911F, -4.94F, 0F, -0.911F, -4.94F); // Selector
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(-1.197F, -2.532F, -0.53F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -4.94F, 0F, 0F, -4.94F, 0F, -0.875F, 0F, -1.697F, -0.875F, 0F, -1.697F, -0.875F, -4.94F, 0F, -0.875F, -4.94F); // Selector
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(-1.197F, -2.407F, -0.53F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -4.94F, 0F, 0F, -4.94F, -0.089F, -0.911F, 0F, -1.786F, -0.911F, 0F, -1.786F, -0.911F, -4.94F, -0.089F, -0.911F, -4.94F); // Selector
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(-1.697F, -2.727F, -0.512F, 2, 1, 6, 0F, 0F, 0F, -0.024F, -1.742F, 0F, -0.024F, -1.742F, 0F, -5F, 0F, 0F, -5F, 0F, -0.97F, 0F, -1.742F, -0.97F, 0F, -1.742F, -0.97F, -4.976F, 0F, -0.97F, -4.976F); // Meter
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(-1.697F, -2.697F, -0.512F, 2, 4, 6, 0F, 0F, 0F, 0F, -1.742F, 0F, 0F, -1.742F, 0F, -4.976F, 0F, 0F, -4.976F, 0F, -3.333F, 0F, -1.742F, -3.333F, 0F, -1.742F, -3.333F, -4.976F, 0F, -3.333F, -4.976F); // Meter
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(-1.697F, -2.03F, -0.512F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.742F, 0F, 0F, -1.742F, 0F, -4.976F, 0F, 0F, -4.976F, 0F, -0.97F, -0.024F, -1.742F, -0.97F, -0.024F, -1.742F, -0.97F, -5F, 0F, -0.97F, -5F); // Meter
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(-0.742F, -2.545F, -0.538F, 3, 2, 6, 0F, 0F, 0F, 0F, -2.591F, -0.045F, 0F, -2.591F, -0.045F, -4.924F, 0F, 0F, -4.924F, 0F, -1.728F, 0F, -2.591F, -1.788F, 0F, -2.591F, -1.788F, -4.924F, 0F, -1.728F, -4.924F); // Bolt lever
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(-0.333F, -2.5F, -0.538F, 1, 1, 6, 0F, 0F, 0F, 0F, -0.879F, -0.045F, 0F, -0.879F, -0.045F, -4.924F, 0F, 0F, -4.924F, 0F, -0.833F, 0F, -0.879F, -0.879F, 0F, -0.879F, -0.879F, -4.924F, 0F, -0.833F, -4.924F); // Bolt lever
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(-0.212F, -2.455F, -0.538F, 9, 1, 6, 0F, 0F, 0F, 0F, -7.364F, 0F, 0F, -7.364F, 0F, -4.924F, 0F, 0F, -4.924F, 0F, -0.924F, 0F, -7.364F, -0.924F, 0F, -7.364F, -0.924F, -4.924F, 0F, -0.924F, -4.924F); // Bolt lever
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(1.394F, -2.53F, -0.538F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -4.924F, 0F, 0F, -4.924F, 0F, -1.773F, 0F, -0.909F, -1.773F, 0F, -0.909F, -1.773F, -4.924F, 0F, -1.773F, -4.924F); // Bolt lever
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(1.485F, -2.53F, -0.538F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.818F, -0.075F, 0F, -0.818F, -0.075F, -4.924F, 0F, 0F, -4.924F, 0F, -1.773F, 0F, -0.818F, -1.849F, 0F, -0.818F, -1.849F, -4.924F, 0F, -1.773F, -4.924F); // Bolt lever
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(1.667F, -2.455F, -0.538F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.667F, 0F, 0F, -1.667F, 0F, -4.924F, 0F, 0F, -4.924F, 0F, -0.924F, 0F, -1.667F, -0.924F, 0F, -1.667F, -0.924F, -4.924F, 0F, -0.924F, -4.924F); // Bolt lever
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(-2.5F, -4.515F, -0.126F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.864F, 0F, 0F, -0.864F, 0F, -1.748F, 0F, 0F, -1.748F, 0F, -0.894F, -0.029F, -0.864F, -0.894F, -0.029F, -0.864F, -0.894F, -1.777F, 0F, -0.894F, -1.777F); // Scope eyepiece
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(-2.5F, -4.515F, 0.097F, 1, 1, 2, 0F, 0F, 0F, -0.029F, -0.864F, 0F, -0.029F, -0.864F, -0.126F, -1.753F, 0F, -0.126F, -1.753F, 0F, -0.894F, 0F, -0.864F, -0.894F, 0F, -0.864F, -0.797F, -1.831F, 0F, -0.797F, -1.831F); // Scope eyepiece
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(-2.5F, -4.389F, 0.266F, 1, 1, 2, 0F, 0F, 0F, -0.078F, -0.864F, 0F, -0.078F, -0.864F, -0.218F, -1.796F, 0F, -0.218F, -1.796F, 0F, -0.923F, 0F, -0.864F, -0.923F, 0F, -0.864F, -0.754F, -1.902F, 0F, -0.754F, -1.902F); // Scope eyepiece
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(-2.5F, -4.171F, 0.364F, 1, 1, 2, 0F, 0F, 0F, -0.106F, -0.864F, 0F, -0.106F, -0.864F, -0.251F, -1.894F, 0F, -0.251F, -1.894F, 0F, -0.972F, 0F, -0.864F, -0.972F, 0F, -0.864F, -0.777F, -2F, 0F, -0.777F, -2F); // Scope eyepiece
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(-2.5F, -3.948F, 0.266F, 1, 1, 2, 0F, 0F, -0.028F, -0.204F, -0.864F, -0.028F, -0.204F, -0.864F, -0.246F, -1.922F, 0F, -0.246F, -1.922F, 0F, -1F, -0.098F, -0.864F, -1F, -0.098F, -0.864F, -0.831F, -2F, 0F, -0.831F, -2F); // Scope eyepiece
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(-2.5F, -3.779F, 0.097F, 1, 1, 2, 0F, 0F, -0.077F, -0.247F, -0.864F, -0.077F, -0.247F, -0.864F, -0.203F, -1.971F, 0F, -0.203F, -1.971F, 0F, -1F, -0.169F, -0.864F, -1F, -0.169F, -0.864F, -0.903F, -2F, 0F, -0.903F, -2F); // Scope eyepiece
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(-2.5F, -3.682F, -0.126F, 1, 1, 2, 0F, 0F, -0.106F, -0.252F, -0.864F, -0.106F, -0.252F, -0.864F, -0.106F, -2F, 0F, -0.106F, -2F, 0F, -1F, -0.223F, -0.864F, -1F, -0.223F, -0.864F, -1F, -1.971F, 0F, -1F, -1.971F); // Scope eyepiece
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(-2.5F, -3.779F, -0.344F, 1, 1, 2, 0F, 0F, -0.203F, -0.218F, -0.864F, -0.203F, -0.218F, -0.864F, -0.077F, -2F, 0F, -0.077F, -2F, 0F, -0.903F, -0.247F, -0.864F, -0.903F, -0.247F, -0.864F, -1F, -1.922F, 0F, -1F, -1.922F); // Scope eyepiece
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(-2.5F, -3.948F, -0.47F, 1, 1, 2, 0F, 0F, -0.246F, -0.126F, -0.864F, -0.246F, -0.126F, -0.864F, -0.028F, -2F, 0F, -0.028F, -2F, 0F, -0.831F, -0.204F, -0.864F, -0.831F, -0.204F, -0.864F, -1F, -1.894F, 0F, -1F, -1.894F); // Scope eyepiece
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(-2.5F, -4.171F, -0.47F, 1, 1, 2, 0F, 0F, -0.251F, 0F, -0.864F, -0.251F, 0F, -0.864F, 0F, -2F, 0F, 0F, -2F, 0F, -0.777F, -0.106F, -0.864F, -0.777F, -0.106F, -0.864F, -0.972F, -1.894F, 0F, -0.972F, -1.894F); // Scope eyepiece
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(-2.5F, -4.389F, -0.47F, 1, 1, 2, 0F, 0F, -0.218F, 0F, -0.864F, -0.218F, 0F, -0.864F, 0F, -1.874F, 0F, 0F, -1.874F, 0F, -0.754F, -0.106F, -0.864F, -0.754F, -0.106F, -0.864F, -0.923F, -1.796F, 0F, -0.923F, -1.796F); // Scope eyepiece
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(-2.5F, -4.515F, -0.344F, 1, 1, 2, 0F, 0F, -0.126F, 0F, -0.864F, -0.126F, 0F, -0.864F, 0F, -1.782F, 0F, 0F, -1.782F, 0F, -0.797F, -0.078F, -0.864F, -0.797F, -0.078F, -0.864F, -0.894F, -1.753F, 0F, -0.894F, -1.753F); // Scope eyepiece
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(-2.424F, -4.417F, -0.272F, 1, 1, 3, 0F, 0F, 0F, -0.173F, -0.909F, 0F, -0.173F, -0.909F, 0F, -2.629F, 0F, 0F, -2.629F, 0F, -0.9F, 0F, -0.909F, -0.9F, 0F, -0.909F, -0.9F, -2.456F, 0F, -0.9F, -2.456F); // Scope lens
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(-2.424F, -4.317F, -0.371F, 1, 1, 4, 0F, 0F, 0F, -0.099F, -0.909F, 0F, -0.099F, -0.909F, 0F, -3.357F, 0F, 0F, -3.357F, 0F, -0.828F, 0F, -0.909F, -0.828F, 0F, -0.909F, -0.828F, -3.258F, 0F, -0.828F, -3.258F); // Scope lens
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(-2.424F, -4.145F, -0.371F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -3.258F, 0F, 0F, -3.258F, 0F, -0.801F, 0F, -0.909F, -0.801F, 0F, -0.909F, -0.801F, -3.258F, 0F, -0.801F, -3.258F); // Scope lens
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(-2.424F, -3.946F, -0.371F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -3.258F, 0F, 0F, -3.258F, 0F, -0.828F, -0.099F, -0.909F, -0.828F, -0.099F, -0.909F, -0.828F, -3.357F, 0F, -0.828F, -3.357F); // Scope lens
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(-2.424F, -3.774F, -0.272F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -2.456F, 0F, 0F, -2.456F, 0F, -0.9F, -0.173F, -0.909F, -0.9F, -0.173F, -0.909F, -0.9F, -2.629F, 0F, -0.9F, -2.629F); // Scope lens
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(-2.364F, -4.515F, -0.344F, 4, 2, 4, 0F, 0F, 0F, -0.218F, -3.303F, 0F, -0.218F, -3.303F, 0F, -3.53F, 0F, 0F, -3.53F, 0F, -1.874F, 0F, -3.303F, -1.874F, 0F, -3.303F, -1.874F, -3.312F, 0F, -1.874F, -3.312F); // Scope eyepiece
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(-2.364F, -4.389F, -0.47F, 4, 2, 5, 0F, 0F, 0F, -0.126F, -3.303F, 0F, -0.126F, -3.303F, 0F, -4.186F, 0F, 0F, -4.186F, 0F, -1.782F, 0F, -3.303F, -1.782F, 0F, -3.303F, -1.782F, -4.06F, 0F, -1.782F, -4.06F); // Scope eyepiece
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(-2.364F, -4.171F, -0.47F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.303F, 0F, 0F, -3.303F, 0F, -4.06F, 0F, 0F, -4.06F, 0F, -1.749F, 0F, -3.303F, -1.749F, 0F, -3.303F, -1.749F, -4.06F, 0F, -1.749F, -4.06F); // Scope eyepiece
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(-2.364F, -3.92F, -0.47F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.303F, 0F, 0F, -3.303F, 0F, -4.06F, 0F, 0F, -4.06F, 0F, -1.782F, -0.126F, -3.303F, -1.782F, -0.126F, -3.303F, -1.782F, -4.186F, 0F, -1.782F, -4.186F); // Scope eyepiece
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(-2.364F, -3.702F, -0.344F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.303F, 0F, 0F, -3.303F, 0F, -3.312F, 0F, 0F, -3.312F, 0F, -1.874F, -0.218F, -3.303F, -1.874F, -0.218F, -3.303F, -1.874F, -3.53F, 0F, -1.874F, -3.53F); // Scope eyepiece
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(-1.667F, -4.515F, -0.344F, 2, 2, 4, 0F, 0F, 0F, -0.218F, -1.788F, -0.121F, -0.251F, -1.788F, -0.121F, -3.563F, 0F, 0F, -3.53F, 0F, -1.874F, 0F, -1.788F, -1.786F, -0.089F, -1.788F, -1.786F, -3.401F, 0F, -1.874F, -3.312F); // Scope eyepiece
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(-1.667F, -4.389F, -0.47F, 2, 2, 5, 0F, 0F, 0F, -0.126F, -1.788F, -0.088F, -0.215F, -1.788F, -0.088F, -4.275F, 0F, 0F, -4.186F, 0F, -1.782F, 0F, -1.788F, -1.75F, -0.122F, -1.788F, -1.75F, -4.182F, 0F, -1.782F, -4.06F); // Scope eyepiece
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(-1.667F, -4.171F, -0.47F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.788F, -0.032F, -0.122F, -1.788F, -0.032F, -4.182F, 0F, 0F, -4.06F, 0F, -1.749F, 0F, -1.788F, -1.781F, -0.122F, -1.788F, -1.781F, -4.182F, 0F, -1.749F, -4.06F); // Scope eyepiece
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(-1.667F, -3.952F, -0.47F, 2, 2, 5, 0F, 0F, -0.032F, 0F, -1.788F, 0F, -0.122F, -1.788F, 0F, -4.182F, 0F, -0.032F, -4.06F, 0F, -1.75F, -0.126F, -1.788F, -1.838F, -0.215F, -1.788F, -1.838F, -4.275F, 0F, -1.75F, -4.186F); // Scope eyepiece
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(-1.667F, -3.79F, -0.344F, 2, 2, 4, 0F, 0F, -0.088F, 0F, -1.788F, 0F, -0.089F, -1.788F, 0F, -3.401F, 0F, -0.088F, -3.312F, 0F, -1.786F, -0.218F, -1.788F, -1.907F, -0.251F, -1.788F, -1.907F, -3.563F, 0F, -1.786F, -3.53F); // Scope eyepiece
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(-1.455F, -4.379F, -0.244F, 17, 1, 3, 0F, 0F, 0F, -0.155F, -13.697F, 0F, -0.155F, -13.697F, 0F, -2.667F, 0F, 0F, -2.667F, 0F, -0.91F, 0F, -13.697F, -0.91F, 0F, -13.697F, -0.91F, -2.512F, 0F, -0.91F, -2.512F); // Scope tube
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(-1.455F, -4.289F, -0.333F, 17, 1, 4, 0F, 0F, 0F, -0.089F, -13.697F, 0F, -0.089F, -13.697F, 0F, -3.423F, 0F, 0F, -3.423F, 0F, -0.846F, 0F, -13.697F, -0.846F, 0F, -13.697F, -0.846F, -3.334F, 0F, -0.846F, -3.334F); // Scope tube
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(-1.455F, -4.135F, -0.333F, 17, 1, 4, 0F, 0F, 0F, 0F, -13.697F, 0F, 0F, -13.697F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -0.821F, 0F, -13.697F, -0.821F, 0F, -13.697F, -0.821F, -3.334F, 0F, -0.821F, -3.334F); // Scope tube
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(-1.455F, -3.956F, -0.333F, 17, 1, 4, 0F, 0F, 0F, 0F, -13.697F, 0F, 0F, -13.697F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -0.845F, -0.089F, -13.697F, -0.845F, -0.089F, -13.697F, -0.845F, -3.423F, 0F, -0.845F, -3.423F); // Scope tube
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(-1.455F, -3.801F, -0.244F, 17, 1, 3, 0F, 0F, 0F, 0F, -13.697F, 0F, 0F, -13.697F, 0F, -2.512F, 0F, 0F, -2.512F, 0F, -0.911F, -0.155F, -13.697F, -0.911F, -0.155F, -13.697F, -0.911F, -2.667F, 0F, -0.911F, -2.667F); // Scope tube
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(-0.848F, -4.439F, -0.288F, 3, 2, 3, 0F, 0F, 0F, -0.182F, -2.425F, 0F, -0.182F, -2.425F, 0F, -2.606F, 0F, 0F, -2.606F, 0F, -1.895F, 0F, -2.425F, -1.895F, 0F, -2.425F, -1.895F, -2.424F, 0F, -1.895F, -2.424F); // Scope ring
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(-0.848F, -4.334F, -0.394F, 3, 2, 4, 0F, 0F, 0F, -0.106F, -2.425F, 0F, -0.106F, -2.425F, 0F, -3.318F, 0F, 0F, -3.318F, 0F, -1.817F, 0F, -2.425F, -1.817F, 0F, -2.425F, -1.817F, -3.212F, 0F, -1.817F, -3.212F); // Scope ring
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(-0.848F, -4.151F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.789F, 0F, -2.425F, -1.789F, 0F, -2.425F, -1.789F, -3.212F, 0F, -1.789F, -3.212F); // Scope ring
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(-0.848F, -3.94F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.817F, -0.106F, -2.425F, -1.817F, -0.106F, -2.425F, -1.817F, -3.318F, 0F, -1.817F, -3.318F); // Scope ring
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(-0.848F, -3.757F, -0.288F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -1.895F, -0.182F, -2.425F, -1.895F, -0.182F, -2.425F, -1.895F, -2.606F, 0F, -1.895F, -2.606F); // Scope ring
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(1.167F, -4.439F, -0.288F, 3, 2, 3, 0F, 0F, 0F, -0.182F, -2.425F, 0F, -0.182F, -2.425F, 0F, -2.606F, 0F, 0F, -2.606F, 0F, -1.895F, 0F, -2.425F, -1.895F, 0F, -2.425F, -1.895F, -2.424F, 0F, -1.895F, -2.424F); // Scope ring
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(1.167F, -4.334F, -0.394F, 3, 2, 4, 0F, 0F, 0F, -0.106F, -2.425F, 0F, -0.106F, -2.425F, 0F, -3.318F, 0F, 0F, -3.318F, 0F, -1.817F, 0F, -2.425F, -1.817F, 0F, -2.425F, -1.817F, -3.212F, 0F, -1.817F, -3.212F); // Scope ring
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(1.167F, -4.151F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.789F, 0F, -2.425F, -1.789F, 0F, -2.425F, -1.789F, -3.212F, 0F, -1.789F, -3.212F); // Scope ring
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(1.167F, -3.94F, -0.394F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -1.817F, -0.106F, -2.425F, -1.817F, -0.106F, -2.425F, -1.817F, -3.318F, 0F, -1.817F, -3.318F); // Scope ring
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(1.167F, -3.757F, -0.288F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -2.424F, 0F, 0F, -2.424F, 0F, -1.895F, -0.182F, -2.425F, -1.895F, -0.182F, -2.425F, -1.895F, -2.606F, 0F, -1.895F, -2.606F); // Scope ring
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(-0.076F, -4.545F, -0.366F, 1, 2, 4, 0F, 0F, -0.136F, -0.269F, -0.863F, 0F, -0.232F, -0.863F, 0F, -3.5F, 0F, -0.136F, -3.537F, 0F, -1.767F, -0.1F, -0.863F, -1.866F, 0F, -0.863F, -1.866F, -3.268F, 0F, -1.767F, -3.368F); // Scope turret
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(-0.076F, -4.411F, -0.5F, 1, 2, 5, 0F, 0F, -0.099F, -0.234F, -0.863F, 0F, -0.134F, -0.863F, 0F, -4.134F, 0F, -0.099F, -4.234F, 0F, -1.732F, -0.136F, -0.863F, -1.768F, 0F, -0.863F, -1.768F, -4F, 0F, -1.732F, -4.136F); // Scope turret
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(-0.076F, -4.179F, -0.5F, 1, 2, 5, 0F, 0F, -0.036F, -0.136F, -0.863F, 0F, 0F, -0.863F, 0F, -4F, 0F, -0.036F, -4.136F, 0F, -1.769F, -0.136F, -0.863F, -1.732F, 0F, -0.863F, -1.732F, -4F, 0F, -1.769F, -4.136F); // Scope turret
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(-0.076F, -3.948F, -0.5F, 1, 2, 5, 0F, 0F, 0F, -0.136F, -0.863F, -0.037F, 0F, -0.863F, -0.037F, -4F, 0F, 0F, -4.136F, 0F, -1.831F, -0.234F, -0.863F, -1.731F, -0.134F, -0.863F, -1.731F, -4.134F, 0F, -1.831F, -4.234F); // Scope turret
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(-0.076F, -3.779F, -0.366F, 1, 2, 4, 0F, 0F, 0F, -0.1F, -0.863F, -0.1F, 0F, -0.863F, -0.1F, -3.268F, 0F, 0F, -3.368F, 0F, -1.903F, -0.269F, -0.863F, -1.766F, -0.232F, -0.863F, -1.766F, -3.5F, 0F, -1.903F, -3.537F); // Scope turret
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(0.061F, -4.545F, -0.366F, 4, 2, 4, 0F, 0F, 0F, -0.232F, -3.334F, 0F, -0.232F, -3.334F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -1.866F, 0F, -3.334F, -1.866F, 0F, -3.334F, -1.866F, -3.268F, 0F, -1.866F, -3.268F); // Scope turret
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(0.061F, -4.411F, -0.5F, 4, 2, 5, 0F, 0F, 0F, -0.134F, -3.334F, 0F, -0.134F, -3.334F, 0F, -4.134F, 0F, 0F, -4.134F, 0F, -1.768F, 0F, -3.334F, -1.768F, 0F, -3.334F, -1.768F, -4F, 0F, -1.768F, -4F); // Scope turret
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(0.061F, -4.179F, -0.5F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4F, 0F, 0F, -4F, 0F, -1.732F, 0F, -3.334F, -1.732F, 0F, -3.334F, -1.732F, -4F, 0F, -1.732F, -4F); // Scope turret
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(0.061F, -3.911F, -0.5F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -4F, 0F, 0F, -4F, 0F, -1.768F, -0.134F, -3.334F, -1.768F, -0.134F, -3.334F, -1.768F, -4.134F, 0F, -1.768F, -4.134F); // Scope turret
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(0.061F, -3.679F, -0.366F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.334F, 0F, 0F, -3.334F, 0F, -3.268F, 0F, 0F, -3.268F, 0F, -1.866F, -0.232F, -3.334F, -1.866F, -0.232F, -3.334F, -1.866F, -3.5F, 0F, -1.866F, -3.5F); // Scope turret
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(0.727F, -4.545F, -0.366F, 1, 2, 4, 0F, 0F, 0F, -0.232F, -0.863F, -0.136F, -0.269F, -0.863F, -0.136F, -3.537F, 0F, 0F, -3.5F, 0F, -1.866F, 0F, -0.863F, -1.767F, -0.1F, -0.863F, -1.767F, -3.368F, 0F, -1.866F, -3.268F); // Scope turret
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(0.727F, -4.411F, -0.5F, 1, 2, 5, 0F, 0F, 0F, -0.134F, -0.863F, -0.099F, -0.234F, -0.863F, -0.099F, -4.234F, 0F, 0F, -4.134F, 0F, -1.768F, 0F, -0.863F, -1.732F, -0.136F, -0.863F, -1.732F, -4.136F, 0F, -1.768F, -4F); // Scope turret
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(0.727F, -4.179F, -0.5F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.863F, -0.036F, -0.136F, -0.863F, -0.036F, -4.136F, 0F, 0F, -4F, 0F, -1.732F, 0F, -0.863F, -1.769F, -0.136F, -0.863F, -1.769F, -4.136F, 0F, -1.732F, -4F); // Scope turret
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(0.727F, -3.948F, -0.5F, 1, 2, 5, 0F, 0F, -0.037F, 0F, -0.863F, 0F, -0.136F, -0.863F, 0F, -4.136F, 0F, -0.037F, -4F, 0F, -1.731F, -0.134F, -0.863F, -1.831F, -0.234F, -0.863F, -1.831F, -4.234F, 0F, -1.731F, -4.134F); // Scope turret
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(0.727F, -3.779F, -0.366F, 1, 2, 4, 0F, 0F, -0.1F, 0F, -0.863F, 0F, -0.1F, -0.863F, 0F, -3.368F, 0F, -0.1F, -3.268F, 0F, -1.766F, -0.232F, -0.863F, -1.903F, -0.269F, -0.863F, -1.903F, -3.537F, 0F, -1.766F, -3.5F); // Scope turret
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(0.201F, -4.576F, -0.508F, 2, 1, 6, 0F, -0.119F, 0F, 0F, -1.733F, 0F, 0F, -1.733F, 0F, -4.984F, -0.119F, 0F, -4.984F, 0F, -0.913F, 0F, -1.614F, -0.913F, 0F, -1.614F, -0.913F, -4.984F, 0F, -0.913F, -4.984F); // Turret cap
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(0.155F, -4.489F, -0.508F, 3, 1, 6, 0F, -0.046F, 0F, 0F, -2.568F, 0F, 0F, -2.568F, 0F, -4.984F, -0.046F, 0F, -4.984F, 0F, -0.859F, 0F, -2.522F, -0.859F, 0F, -2.522F, -0.859F, -4.984F, 0F, -0.859F, -4.984F); // Turret cap
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(0.155F, -4.348F, -0.508F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.522F, 0F, 0F, -2.522F, 0F, -4.984F, 0F, 0F, -4.984F, -0.046F, -0.86F, 0F, -2.568F, -0.86F, 0F, -2.568F, -0.86F, -4.984F, -0.046F, -0.86F, -4.984F); // Turret cap
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(0.201F, -4.208F, -0.528F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.614F, 0F, 0F, -1.614F, 0F, -4.944F, 0F, 0F, -4.944F, -0.119F, -0.913F, 0F, -1.733F, -0.913F, 0F, -1.733F, -0.913F, -4.944F, -0.119F, -0.913F, -4.944F); // Turret cap
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(1.818F, -4.394F, -0.255F, 2, 1, 3, 0F, 0F, 0F, -0.162F, -1.666F, -0.03F, -0.17F, -1.666F, -0.03F, -2.66F, 0F, 0F, -2.652F, 0F, -0.907F, 0F, -1.666F, -0.884F, -0.022F, -1.666F, -0.884F, -2.512F, 0F, -0.907F, -2.49F); // Scope objective
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(1.818F, -4.301F, -0.348F, 2, 1, 4, 0F, 0F, 0F, -0.093F, -1.666F, -0.023F, -0.115F, -1.666F, -0.023F, -3.419F, 0F, 0F, -3.397F, 0F, -0.838F, 0F, -1.666F, -0.83F, -0.03F, -1.666F, -0.83F, -3.334F, 0F, -0.838F, -3.304F); // Scope objective
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(1.818F, -4.139F, -0.348F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.666F, -0.008F, -0.03F, -1.666F, -0.008F, -3.334F, 0F, 0F, -3.304F, 0F, -0.813F, 0F, -1.666F, -0.821F, -0.03F, -1.666F, -0.821F, -3.334F, 0F, -0.813F, -3.304F); // Scope objective
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(1.818F, -3.96F, -0.348F, 2, 1, 4, 0F, 0F, -0.008F, 0F, -1.666F, 0F, -0.03F, -1.666F, 0F, -3.334F, 0F, -0.008F, -3.304F, 0F, -0.83F, -0.093F, -1.666F, -0.853F, -0.115F, -1.666F, -0.853F, -3.419F, 0F, -0.83F, -3.397F); // Scope objective
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(1.818F, -3.813F, -0.255F, 2, 1, 3, 0F, 0F, -0.023F, 0F, -1.666F, 0F, -0.022F, -1.666F, 0F, -2.512F, 0F, -0.023F, -2.49F, 0F, -0.884F, -0.162F, -1.666F, -0.914F, -0.17F, -1.666F, -0.914F, -2.66F, 0F, -0.884F, -2.652F); // Scope objective
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(2.152F, -4.364F, -0.233F, 3, 1, 3, 0F, 0F, 0F, -0.148F, -2.41F, -0.076F, -0.168F, -2.41F, -0.076F, -2.702F, 0F, 0F, -2.682F, 0F, -0.914F, 0F, -2.41F, -0.859F, -0.056F, -2.41F, -0.859F, -2.59F, 0F, -0.914F, -2.534F); // Scope objective
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(2.152F, -4.278F, -0.318F, 3, 1, 4, 0F, 0F, 0F, -0.085F, -2.41F, -0.055F, -0.141F, -2.41F, -0.055F, -3.505F, 0F, 0F, -3.449F, 0F, -0.853F, 0F, -2.41F, -0.832F, -0.076F, -2.41F, -0.832F, -3.44F, 0F, -0.853F, -3.364F); // Scope objective
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(2.152F, -4.131F, -0.318F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.41F, -0.021F, -0.076F, -2.41F, -0.021F, -3.44F, 0F, 0F, -3.364F, 0F, -0.829F, 0F, -2.41F, -0.849F, -0.076F, -2.41F, -0.849F, -3.44F, 0F, -0.829F, -3.364F); // Scope objective
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(2.152F, -3.98F, -0.318F, 3, 1, 4, 0F, 0F, -0.02F, 0F, -2.41F, 0F, -0.076F, -2.41F, 0F, -3.44F, 0F, -0.02F, -3.364F, 0F, -0.833F, -0.085F, -2.41F, -0.888F, -0.141F, -2.41F, -0.888F, -3.505F, 0F, -0.833F, -3.449F); // Scope objective
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(2.152F, -3.868F, -0.233F, 3, 1, 3, 0F, 0F, -0.055F, 0F, -2.41F, 0F, -0.056F, -2.41F, 0F, -2.59F, 0F, -0.055F, -2.534F, 0F, -0.859F, -0.148F, -2.41F, -0.935F, -0.168F, -2.41F, -0.935F, -2.702F, 0F, -0.859F, -2.682F); // Scope objective
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(2.697F, -4.212F, -0.167F, 1, 1, 2, 0F, 0F, 0F, -0.098F, -0.939F, 0F, -0.098F, -0.939F, 0F, -1.764F, 0F, 0F, -1.764F, 0F, -0.902F, 0F, -0.939F, -0.902F, 0F, -0.939F, -0.902F, -1.666F, 0F, -0.902F, -1.666F); // Scope lens
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(2.697F, -4.114F, -0.167F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -1.666F, 0F, 0F, -1.666F, 0F, -0.862F, 0F, -0.939F, -0.862F, 0F, -0.939F, -0.862F, -1.666F, 0F, -0.862F, -1.666F); // Scope lens
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(2.697F, -3.976F, -0.167F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.939F, 0F, 0F, -0.939F, 0F, -1.666F, 0F, 0F, -1.666F, 0F, -0.903F, -0.098F, -0.939F, -0.903F, -0.098F, -0.939F, -0.903F, -1.764F, 0F, -0.903F, -1.764F); // Scope lens
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(-0.97F, -3.5F, -0.227F, 1, 1, 3, 0F, 0F, -0.03F, 0F, -0.878F, 0F, 0F, -0.878F, 0F, -2.546F, 0F, -0.03F, -2.546F, 0F, -0.803F, 0F, -0.878F, -0.803F, 0F, -0.878F, -0.803F, -2.546F, 0F, -0.803F, -2.546F); // Scope mount
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(-0.848F, -3.5F, -0.227F, 13, 1, 3, 0F, 0F, 0F, 0F, -10.485F, 0F, 0F, -10.485F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -0.803F, 0F, -10.485F, -0.803F, 0F, -10.485F, -0.803F, -2.546F, 0F, -0.803F, -2.546F); // Scope mount
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(1.667F, -3.5F, -0.227F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.894F, -0.03F, 0F, -0.894F, -0.03F, -2.546F, 0F, 0F, -2.546F, 0F, -0.803F, 0F, -0.894F, -0.803F, 0F, -0.894F, -0.803F, -2.546F, 0F, -0.803F, -2.546F); // Scope mount
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(-0.818F, -3.758F, -0.197F, 3, 2, 2, 0F, 0F, 0F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -1.712F, 0F, -2.546F, -1.712F, 0F, -2.546F, -1.712F, -1.606F, 0F, -1.712F, -1.606F); // Scope mount
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(-0.758F, -3.742F, -0.288F, 2, 1, 3, 0F, -0.103F, 0F, 0F, -1.769F, 0F, 0F, -1.769F, 0F, -2.424F, -0.103F, 0F, -2.424F, 0F, -0.925F, 0F, -1.665F, -0.925F, 0F, -1.665F, -0.925F, -2.424F, 0F, -0.925F, -2.424F); // Mount screw
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(-0.798F, -3.667F, -0.288F, 3, 1, 3, 0F, -0.04F, 0F, 0F, -2.625F, 0F, 0F, -2.625F, 0F, -2.424F, -0.04F, 0F, -2.424F, 0F, -0.878F, 0F, -2.586F, -0.878F, 0F, -2.586F, -0.878F, -2.424F, 0F, -0.878F, -2.424F); // Mount screw
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(-0.798F, -3.545F, -0.288F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.586F, 0F, 0F, -2.586F, 0F, -2.424F, 0F, 0F, -2.424F, -0.04F, -0.879F, 0F, -2.625F, -0.879F, 0F, -2.625F, -0.879F, -2.424F, -0.04F, -0.879F, -2.424F); // Mount screw
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(-0.758F, -3.424F, -0.288F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.665F, 0F, 0F, -1.665F, 0F, -2.424F, 0F, 0F, -2.424F, -0.103F, -0.924F, 0F, -1.769F, -0.924F, 0F, -1.769F, -0.924F, -2.424F, -0.103F, -0.924F, -2.424F); // Mount screw
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(1.227F, -3.758F, -0.197F, 3, 2, 2, 0F, 0F, 0F, 0F, -2.545F, 0F, 0F, -2.545F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -1.712F, 0F, -2.545F, -1.712F, 0F, -2.545F, -1.712F, -1.606F, 0F, -1.712F, -1.606F); // Scope mount
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(1.287F, -3.742F, -0.288F, 2, 1, 3, 0F, -0.104F, 0F, 0F, -1.768F, 0F, 0F, -1.768F, 0F, -2.424F, -0.104F, 0F, -2.424F, 0F, -0.925F, 0F, -1.665F, -0.925F, 0F, -1.665F, -0.925F, -2.424F, 0F, -0.925F, -2.424F); // Mount screw
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(1.247F, -3.667F, -0.288F, 3, 1, 3, 0F, -0.04F, 0F, 0F, -2.625F, 0F, 0F, -2.625F, 0F, -2.424F, -0.04F, 0F, -2.424F, 0F, -0.878F, 0F, -2.585F, -0.878F, 0F, -2.585F, -0.878F, -2.424F, 0F, -0.878F, -2.424F); // Mount screw
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		gunModel[232].addShapeBox(1.247F, -3.545F, -0.288F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.585F, 0F, 0F, -2.585F, 0F, -2.424F, 0F, 0F, -2.424F, -0.04F, -0.879F, 0F, -2.625F, -0.879F, 0F, -2.625F, -0.879F, -2.424F, -0.04F, -0.879F, -2.424F); // Mount screw
		gunModel[232].setRotationPoint(0F, 0F, 0F);

		gunModel[233].addShapeBox(1.287F, -3.424F, -0.288F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.665F, 0F, 0F, -1.665F, 0F, -2.424F, 0F, 0F, -2.424F, -0.104F, -0.924F, 0F, -1.768F, -0.924F, 0F, -1.768F, -0.924F, -2.424F, -0.104F, -0.924F, -2.424F); // Mount screw
		gunModel[233].setRotationPoint(0F, 0F, 0F);

		gunModel[234].addShapeBox(0.955F, -1.03F, -0.258F, 1, 3, 3, 0F, -0.348F, 0F, 0F, -0.652F, -0.182F, 0F, -0.652F, -0.182F, -2.484F, -0.348F, 0F, -2.484F, 0F, -2.697F, 0F, -1F, -2.606F, 0F, -1F, -2.606F, -2.484F, 0F, -2.697F, -2.484F); // Trigger frame
		gunModel[234].setRotationPoint(0F, 0F, 0F);

		gunModel[235].addShapeBox(1.303F, -1.636F, -0.258F, 4, 4, 3, 0F, 0F, -0.606F, 0F, -3.758F, 0F, 0F, -3.758F, 0F, -2.484F, 0F, -0.606F, -2.484F, 0F, -3.212F, 0F, -3.758F, -3.379F, 0F, -3.758F, -3.379F, -2.484F, 0F, -3.212F, -2.484F); // Trigger frame
		gunModel[235].setRotationPoint(0F, 0F, 0F);

		gunModel[236].addShapeBox(1.545F, -1.879F, -0.258F, 2, 4, 3, 0F, 0F, -0.243F, 0F, -1.818F, 0F, 0F, -1.818F, 0F, -2.484F, 0F, -0.243F, -2.484F, 0F, -3.136F, 0F, -1.818F, -3.227F, 0F, -1.818F, -3.227F, -2.484F, 0F, -3.136F, -2.484F); // Trigger frame
		gunModel[236].setRotationPoint(0F, 0F, 0F);

		gunModel[237].addShapeBox(1.727F, -1.879F, -0.258F, 2, 4, 3, 0F, 0F, 0F, 0F, -1.666F, 0F, 0F, -1.666F, 0F, -2.484F, 0F, 0F, -2.484F, 0F, -3.227F, 0F, -1.666F, -3.333F, 0F, -1.666F, -3.333F, -2.484F, 0F, -3.227F, -2.484F); // Trigger frame
		gunModel[237].setRotationPoint(0F, 0F, 0F);

		gunModel[238].addShapeBox(2.061F, -1.879F, -0.258F, 3, 4, 3, 0F, 0F, 0F, 0F, -2.576F, 0F, 0F, -2.576F, 0F, -2.484F, 0F, 0F, -2.484F, 0F, -3.333F, 0F, -2.576F, -3.576F, 0F, -2.576F, -3.576F, -2.484F, 0F, -3.333F, -2.484F); // Trigger frame
		gunModel[238].setRotationPoint(0F, 0F, 0F);

		gunModel[239].addShapeBox(2.485F, -1.879F, -0.258F, 4, 3, 3, 0F, 0F, 0F, 0F, -3.394F, 0F, 0F, -3.394F, 0F, -2.484F, 0F, 0F, -2.484F, 0F, -2.576F, 0F, -3.394F, -2.666F, 0F, -3.394F, -2.666F, -2.484F, 0F, -2.576F, -2.484F); // Trigger frame
		gunModel[239].setRotationPoint(0F, 0F, 0F);

		gunModel[240].addShapeBox(3.091F, -1.879F, -0.258F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.758F, 0F, 0F, -1.758F, 0F, -2.484F, 0F, 0F, -2.484F, 0F, -1.666F, 0F, -1.758F, -1.969F, 0F, -1.758F, -1.969F, -2.484F, 0F, -1.666F, -2.484F); // Trigger frame
		gunModel[240].setRotationPoint(0F, 0F, 0F);

		gunModel[241].addShapeBox(1.605F, -1.074F, -0.091F, 1, 2, 1, 0F, 0F, -0.027F, 0F, -0.937F, 0F, 0F, -0.937F, 0F, -0.818F, 0F, -0.027F, -0.818F, -0.155F, -1.617F, 0F, -0.789F, -1.659F, 0F, -0.789F, -1.659F, -0.818F, -0.155F, -1.617F, -0.818F); // Trigger guard
		gunModel[241].setRotationPoint(0F, 0F, 0F);

		gunModel[242].addShapeBox(1.76F, -0.733F, -0.091F, 1, 3, 1, 0F, 0F, -0.042F, 0F, -0.944F, 0F, 0F, -0.944F, 0F, -0.818F, 0F, -0.042F, -0.818F, -0.315F, -2.675F, 0F, -0.653F, -2.738F, 0F, -0.653F, -2.738F, -0.818F, -0.315F, -2.675F, -0.818F); // Trigger guard
		gunModel[242].setRotationPoint(0F, 0F, 0F);

		gunModel[243].addShapeBox(2.075F, -0.471F, -0.091F, 1, 2, 1, 0F, 0F, -0.063F, 0F, -0.968F, 0F, 0F, -0.968F, 0F, -0.818F, 0F, -0.063F, -0.818F, -0.381F, -1.858F, 0F, -0.622F, -1.928F, 0F, -0.622F, -1.928F, -0.818F, -0.381F, -1.858F, -0.818F); // Trigger guard
		gunModel[243].setRotationPoint(0F, 0F, 0F);

		gunModel[244].addShapeBox(2.453F, -0.5F, -0.091F, 1, 3, 1, 0F, -0.376F, 0F, 0F, -0.585F, -0.06F, 0F, -0.585F, -0.06F, -0.818F, -0.376F, 0F, -0.818F, 0F, -2.899F, 0F, -0.997F, -2.829F, 0F, -0.997F, -2.829F, -0.818F, 0F, -2.899F, -0.818F); // Trigger guard
		gunModel[244].setRotationPoint(0F, 0F, 0F);

		gunModel[245].addShapeBox(2.829F, -0.8F, -0.091F, 1, 3, 1, 0F, -0.228F, 0F, 0F, -0.705F, -0.024F, 0F, -0.705F, -0.024F, -0.818F, -0.228F, 0F, -0.818F, 0F, -2.7F, 0F, -0.961F, -2.64F, 0F, -0.961F, -2.64F, -0.818F, 0F, -2.7F, -0.818F); // Trigger guard
		gunModel[245].setRotationPoint(0F, 0F, 0F);

		gunModel[246].addShapeBox(3.057F, -1.212F, -0.091F, 1, 3, 1, 0F, -0.03F, 0F, 0F, -0.902F, 0F, 0F, -0.902F, 0F, -0.818F, -0.03F, 0F, -0.818F, 0F, -2.588F, 0F, -0.933F, -2.564F, 0F, -0.933F, -2.564F, -0.818F, 0F, -2.588F, -0.818F); // Trigger guard
		gunModel[246].setRotationPoint(0F, 0F, 0F);

		gunModel[247].addShapeBox(3.057F, -1.579F, -0.091F, 1, 2, 1, 0F, 0F, -0.006F, 0F, -0.932F, 0F, 0F, -0.932F, 0F, -0.818F, 0F, -0.006F, -0.818F, -0.03F, -1.633F, 0F, -0.902F, -1.633F, 0F, -0.902F, -1.633F, -0.818F, -0.03F, -1.633F, -0.818F); // Trigger guard
		gunModel[247].setRotationPoint(0F, 0F, 0F);

		gunModel[248].addShapeBox(2.166F, -1.501F, -0.091F, 2, 2, 1, 0F, -0.017F, 0F, 0F, -1.743F, -0.032F, 0F, -1.743F, -0.032F, -0.818F, -0.017F, 0F, -0.818F, 0F, -1.633F, 0F, -1.816F, -1.638F, 0F, -1.816F, -1.638F, -0.818F, 0F, -1.633F, -0.818F); // Trigger
		gunModel[248].setRotationPoint(0F, 0F, 0F);

		gunModel[249].addShapeBox(2.166F, -1.139F, -0.091F, 1, 2, 1, 0F, 0F, -0.005F, 0F, -0.816F, 0F, 0F, -0.816F, 0F, -0.818F, 0F, -0.005F, -0.818F, -0.088F, -1.717F, 0F, -0.783F, -1.763F, 0F, -0.783F, -1.763F, -0.818F, -0.088F, -1.717F, -0.818F); // Trigger
		gunModel[249].setRotationPoint(0F, 0F, 0F);

		gunModel[250].addShapeBox(2.254F, -0.902F, -0.091F, 1, 2, 1, 0F, 0F, -0.046F, 0F, -0.871F, 0F, 0F, -0.871F, 0F, -0.818F, 0F, -0.046F, -0.818F, -0.151F, -1.703F, 0F, -0.78F, -1.735F, 0F, -0.78F, -1.735F, -0.818F, -0.151F, -1.703F, -0.818F); // Trigger
		gunModel[250].setRotationPoint(0F, 0F, 0F);

		gunModel[251].addShapeBox(-0.212F, -1.879F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.212F, -1.818F, -0.074F, -0.682F, -1.818F, 0F, -0.682F, -1.818F, -3.334F, -0.212F, -1.818F, -3.408F); // Grip
		gunModel[251].setRotationPoint(0F, 0F, 0F);

		gunModel[252].addShapeBox(1.606F, -1.899F, -0.333F, 1, 1, 4, 0F, -0.046F, 0F, 0F, -0.848F, 0F, -0.074F, -0.848F, 0F, -3.408F, -0.046F, 0F, -3.334F, 0F, -0.798F, 0F, -0.894F, -0.798F, -0.074F, -0.894F, -0.798F, -3.408F, 0F, -0.798F, -3.334F); // Grip
		gunModel[252].setRotationPoint(0F, 0F, 0F);

		gunModel[253].addShapeBox(-0.106F, -1.879F, -0.333F, 9, 2, 4, 0F, 0F, 0F, 0F, -7.242F, 0F, 0F, -7.242F, 0F, -3.334F, 0F, 0F, -3.334F, -0.212F, -1.818F, 0F, -7.288F, -1.818F, 0F, -7.288F, -1.818F, -3.334F, -0.212F, -1.818F, -3.334F); // Grip
		gunModel[253].setRotationPoint(0F, 0F, 0F);

		gunModel[254].addShapeBox(0F, -1.697F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.152F, -1.788F, -0.074F, -0.742F, -1.788F, 0F, -0.742F, -1.788F, -3.334F, -0.152F, -1.788F, -3.408F); // Grip
		gunModel[254].setRotationPoint(0F, 0F, 0F);

		gunModel[255].addShapeBox(1.53F, -1.697F, -0.333F, 1, 2, 4, 0F, -0.076F, 0F, 0F, -0.818F, 0F, -0.074F, -0.818F, 0F, -3.408F, -0.076F, 0F, -3.334F, 0F, -1.788F, 0F, -0.894F, -1.788F, -0.074F, -0.894F, -1.788F, -3.408F, 0F, -1.788F, -3.334F); // Grip
		gunModel[255].setRotationPoint(0F, 0F, 0F);

		gunModel[256].addShapeBox(0.106F, -1.697F, -0.333F, 8, 2, 4, 0F, 0F, 0F, 0F, -6.5F, 0F, 0F, -6.5F, 0F, -3.334F, 0F, 0F, -3.334F, -0.152F, -1.788F, 0F, -6.576F, -1.788F, 0F, -6.576F, -1.788F, -3.334F, -0.152F, -1.788F, -3.334F); // Grip
		gunModel[256].setRotationPoint(0F, 0F, 0F);

		gunModel[257].addShapeBox(0.152F, -1.485F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.015F, -1.727F, -0.074F, -0.879F, -1.727F, 0F, -0.879F, -1.727F, -3.334F, -0.015F, -1.727F, -3.408F); // Grip
		gunModel[257].setRotationPoint(0F, 0F, 0F);

		gunModel[258].addShapeBox(1.333F, -1.485F, -0.333F, 1, 2, 4, 0F, -0.197F, 0F, 0F, -0.697F, 0F, -0.074F, -0.697F, 0F, -3.408F, -0.197F, 0F, -3.334F, 0F, -1.727F, 0F, -0.894F, -1.727F, -0.074F, -0.894F, -1.727F, -3.408F, 0F, -1.727F, -3.334F); // Grip
		gunModel[258].setRotationPoint(0F, 0F, 0F);

		gunModel[259].addShapeBox(0.258F, -1.485F, -0.333F, 7, 2, 4, 0F, 0F, 0F, 0F, -5.728F, 0F, 0F, -5.728F, 0F, -3.334F, 0F, 0F, -3.334F, -0.015F, -1.727F, 0F, -5.925F, -1.727F, 0F, -5.925F, -1.727F, -3.334F, -0.015F, -1.727F, -3.334F); // Grip
		gunModel[259].setRotationPoint(0F, 0F, 0F);

		gunModel[260].addShapeBox(0.03F, -1.212F, -0.333F, 1, 2, 4, 0F, -0.137F, 0F, -0.074F, -0.757F, 0F, 0F, -0.757F, 0F, -3.334F, -0.137F, 0F, -3.408F, 0F, -1.727F, -0.074F, -0.894F, -1.727F, 0F, -0.894F, -1.727F, -3.334F, 0F, -1.727F, -3.408F); // Grip
		gunModel[260].setRotationPoint(0F, 0F, 0F);

		gunModel[261].addShapeBox(1.106F, -1.212F, -0.333F, 1, 2, 4, 0F, -0.227F, 0F, 0F, -0.667F, 0F, -0.074F, -0.667F, 0F, -3.408F, -0.227F, 0F, -3.334F, 0F, -1.727F, 0F, -0.894F, -1.727F, -0.074F, -0.894F, -1.727F, -3.408F, 0F, -1.727F, -3.334F); // Grip
		gunModel[261].setRotationPoint(0F, 0F, 0F);

		gunModel[262].addShapeBox(0.136F, -1.212F, -0.333F, 6, 2, 4, 0F, -0.137F, 0F, 0F, -4.803F, 0F, 0F, -4.803F, 0F, -3.334F, -0.137F, 0F, -3.334F, 0F, -1.727F, 0F, -5.03F, -1.727F, 0F, -5.03F, -1.727F, -3.334F, 0F, -1.727F, -3.334F); // Grip
		gunModel[262].setRotationPoint(0F, 0F, 0F);

		gunModel[263].addShapeBox(-0.197F, -0.939F, -0.333F, 1, 2, 4, 0F, -0.227F, 0F, -0.074F, -0.667F, 0F, 0F, -0.667F, 0F, -3.334F, -0.227F, 0F, -3.408F, 0F, -1.697F, -0.074F, -0.894F, -1.697F, 0F, -0.894F, -1.697F, -3.334F, 0F, -1.697F, -3.408F); // Grip
		gunModel[263].setRotationPoint(0F, 0F, 0F);

		gunModel[264].addShapeBox(0.833F, -0.939F, -0.333F, 1, 3, 4, 0F, -0.273F, 0F, 0F, -0.621F, 0F, -0.074F, -0.621F, 0F, -3.408F, -0.273F, 0F, -3.334F, 0F, -2.697F, 0F, -0.894F, -2.697F, -0.074F, -0.894F, -2.697F, -3.408F, 0F, -2.697F, -3.334F); // Grip
		gunModel[264].setRotationPoint(0F, 0F, 0F);

		gunModel[265].addShapeBox(-0.091F, -0.939F, -0.333F, 5, 3, 4, 0F, -0.227F, 0F, 0F, -3.803F, 0F, 0F, -3.803F, 0F, -3.334F, -0.227F, 0F, -3.334F, 0F, -2.697F, 0F, -4.076F, -2.697F, 0F, -4.076F, -2.697F, -3.334F, 0F, -2.697F, -3.334F); // Grip
		gunModel[265].setRotationPoint(0F, 0F, 0F);

		gunModel[266].addShapeBox(-0.409F, -0.636F, -0.333F, 1, 2, 4, 0F, -0.212F, 0F, -0.074F, -0.682F, 0F, 0F, -0.682F, 0F, -3.334F, -0.212F, 0F, -3.408F, 0F, -1.667F, -0.074F, -0.894F, -1.667F, 0F, -0.894F, -1.667F, -3.334F, 0F, -1.667F, -3.408F); // Grip
		gunModel[266].setRotationPoint(0F, 0F, 0F);

		gunModel[267].addShapeBox(0.606F, -0.636F, -0.333F, 1, 3, 4, 0F, -0.227F, 0F, 0F, -0.667F, 0F, -0.074F, -0.667F, 0F, -3.408F, -0.227F, 0F, -3.334F, 0F, -2.667F, 0F, -0.894F, -2.667F, -0.074F, -0.894F, -2.667F, -3.408F, 0F, -2.667F, -3.334F); // Grip
		gunModel[267].setRotationPoint(0F, 0F, 0F);

		gunModel[268].addShapeBox(-0.303F, -0.636F, -0.333F, 5, 3, 4, 0F, -0.212F, 0F, 0F, -3.864F, 0F, 0F, -3.864F, 0F, -3.334F, -0.212F, 0F, -3.334F, 0F, -2.667F, 0F, -4.091F, -2.667F, 0F, -4.091F, -2.667F, -3.334F, 0F, -2.667F, -3.334F); // Grip
		gunModel[268].setRotationPoint(0F, 0F, 0F);

		gunModel[269].addShapeBox(-0.636F, -0.303F, -0.333F, 1, 3, 4, 0F, -0.227F, 0F, -0.074F, -0.667F, 0F, 0F, -0.667F, 0F, -3.334F, -0.227F, 0F, -3.408F, 0F, -2.621F, -0.074F, -0.894F, -2.621F, 0F, -0.894F, -2.621F, -3.334F, 0F, -2.621F, -3.408F); // Grip
		gunModel[269].setRotationPoint(0F, 0F, 0F);

		gunModel[270].addShapeBox(0.364F, -0.303F, -0.333F, 1, 3, 4, 0F, -0.242F, 0F, 0F, -0.652F, 0F, -0.074F, -0.652F, 0F, -3.408F, -0.242F, 0F, -3.334F, 0F, -2.621F, 0F, -0.894F, -2.621F, -0.074F, -0.894F, -2.621F, -3.408F, 0F, -2.621F, -3.334F); // Grip
		gunModel[270].setRotationPoint(0F, 0F, 0F);

		gunModel[271].addShapeBox(-0.53F, -0.303F, -0.333F, 5, 3, 4, 0F, -0.227F, 0F, 0F, -3.864F, 0F, 0F, -3.864F, 0F, -3.334F, -0.227F, 0F, -3.334F, 0F, -2.621F, 0F, -4.106F, -2.621F, 0F, -4.106F, -2.621F, -3.334F, 0F, -2.621F, -3.334F); // Grip
		gunModel[271].setRotationPoint(0F, 0F, 0F);

		gunModel[272].addShapeBox(-0.848F, 0.076F, -0.333F, 1, 3, 4, 0F, -0.212F, 0F, -0.074F, -0.682F, 0F, 0F, -0.682F, 0F, -3.334F, -0.212F, 0F, -3.408F, 0F, -2.652F, -0.074F, -0.894F, -2.652F, 0F, -0.894F, -2.652F, -3.334F, 0F, -2.652F, -3.408F); // Grip
		gunModel[272].setRotationPoint(0F, 0F, 0F);

		gunModel[273].addShapeBox(0.152F, 0.076F, -0.333F, 1, 3, 4, 0F, -0.212F, 0F, 0F, -0.682F, 0F, -0.074F, -0.682F, 0F, -3.408F, -0.212F, 0F, -3.334F, 0F, -2.652F, 0F, -0.894F, -2.652F, -0.074F, -0.894F, -2.652F, -3.408F, 0F, -2.652F, -3.334F); // Grip
		gunModel[273].setRotationPoint(0F, 0F, 0F);

		gunModel[274].addShapeBox(-0.742F, 0.076F, -0.333F, 5, 3, 4, 0F, -0.212F, 0F, 0F, -3.894F, 0F, 0F, -3.894F, 0F, -3.334F, -0.212F, 0F, -3.334F, 0F, -2.652F, 0F, -4.106F, -2.652F, 0F, -4.106F, -2.652F, -3.334F, 0F, -2.652F, -3.334F); // Grip
		gunModel[274].setRotationPoint(0F, 0F, 0F);

		gunModel[275].addShapeBox(-0.924F, 0.424F, -0.333F, 1, 2, 4, 0F, -0.076F, 0F, -0.074F, -0.818F, 0F, 0F, -0.818F, 0F, -3.334F, -0.076F, 0F, -3.408F, 0F, -1.788F, -0.074F, -0.894F, -1.788F, 0F, -0.894F, -1.788F, -3.334F, 0F, -1.788F, -3.408F); // Grip
		gunModel[275].setRotationPoint(0F, 0F, 0F);

		gunModel[276].addShapeBox(0.015F, 0.424F, -0.333F, 1, 2, 4, 0F, -0.137F, 0F, 0F, -0.757F, 0F, -0.074F, -0.757F, 0F, -3.408F, -0.137F, 0F, -3.334F, 0F, -1.788F, 0F, -0.894F, -1.788F, -0.074F, -0.894F, -1.788F, -3.408F, 0F, -1.788F, -3.334F); // Grip
		gunModel[276].setRotationPoint(0F, 0F, 0F);

		gunModel[277].addShapeBox(-0.818F, 0.424F, -0.333F, 5, 2, 4, 0F, -0.076F, 0F, 0F, -4.03F, 0F, 0F, -4.03F, 0F, -3.334F, -0.076F, 0F, -3.334F, 0F, -1.788F, 0F, -4.167F, -1.788F, 0F, -4.167F, -1.788F, -3.334F, 0F, -1.788F, -3.334F); // Grip
		gunModel[277].setRotationPoint(0F, 0F, 0F);

		gunModel[278].addShapeBox(-0.924F, 0.636F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.091F, -1.788F, -0.074F, -0.803F, -1.788F, 0F, -0.803F, -1.788F, -3.334F, -0.091F, -1.788F, -3.408F); // Grip
		gunModel[278].setRotationPoint(0F, 0F, 0F);

		gunModel[279].addShapeBox(-0.045F, 0.636F, -0.333F, 1, 2, 4, 0F, -0.06F, 0F, 0F, -0.834F, 0F, -0.074F, -0.834F, 0F, -3.408F, -0.06F, 0F, -3.334F, 0F, -1.788F, 0F, -0.894F, -1.788F, -0.074F, -0.894F, -1.788F, -3.408F, 0F, -1.788F, -3.334F); // Grip
		gunModel[279].setRotationPoint(0F, 0F, 0F);

		gunModel[280].addShapeBox(-0.818F, 0.636F, -0.333F, 5, 2, 4, 0F, 0F, 0F, 0F, -4.167F, 0F, 0F, -4.167F, 0F, -3.334F, 0F, 0F, -3.334F, -0.091F, -1.788F, 0F, -4.227F, -1.788F, 0F, -4.227F, -1.788F, -3.334F, -0.091F, -1.788F, -3.334F); // Grip
		gunModel[280].setRotationPoint(0F, 0F, 0F);

		gunModel[281].addShapeBox(-0.833F, 0.848F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.272F, -1.818F, -0.074F, -0.622F, -1.818F, 0F, -0.622F, -1.818F, -3.334F, -0.272F, -1.818F, -3.408F); // Grip
		gunModel[281].setRotationPoint(0F, 0F, 0F);

		gunModel[282].addShapeBox(-0.045F, 0.848F, -0.333F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.894F, 0F, -0.074F, -0.894F, 0F, -3.408F, 0F, 0F, -3.334F, -0.03F, -0.818F, 0F, -0.864F, -0.818F, -0.074F, -0.864F, -0.818F, -3.408F, -0.03F, -0.818F, -3.334F); // Grip
		gunModel[282].setRotationPoint(0F, 0F, 0F);

		gunModel[283].addShapeBox(-0.727F, 0.848F, -0.333F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.318F, 0F, 0F, -3.318F, 0F, -3.334F, 0F, 0F, -3.334F, -0.272F, -1.818F, 0F, -3.288F, -1.818F, 0F, -3.288F, -1.818F, -3.334F, -0.272F, -1.818F, -3.334F); // Grip
		gunModel[283].setRotationPoint(0F, 0F, 0F);

		gunModel[284].addShapeBox(-0.561F, 1.03F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.228F, -1.863F, -0.074F, -0.666F, -1.863F, 0F, -0.666F, -1.863F, -3.334F, -0.228F, -1.863F, -3.408F); // Grip
		gunModel[284].setRotationPoint(0F, 0F, 0F);

		gunModel[285].addShapeBox(-0.015F, 1.03F, -0.333F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.894F, 0F, -0.074F, -0.894F, 0F, -3.408F, 0F, 0F, -3.334F, 0F, -0.863F, 0F, -0.894F, -0.863F, -0.074F, -0.894F, -0.863F, -3.408F, 0F, -0.863F, -3.334F); // Grip
		gunModel[285].setRotationPoint(0F, 0F, 0F);

		gunModel[286].addShapeBox(-0.455F, 1.03F, -0.333F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.56F, 0F, 0F, -2.56F, 0F, -3.334F, 0F, 0F, -3.334F, -0.228F, -1.863F, 0F, -2.56F, -1.863F, 0F, -2.56F, -1.863F, -3.334F, -0.228F, -1.863F, -3.334F); // Grip
		gunModel[286].setRotationPoint(0F, 0F, 0F);

		gunModel[287].addShapeBox(-0.333F, 1.167F, -0.333F, 1, 2, 4, 0F, 0F, 0F, -0.074F, -0.894F, 0F, 0F, -0.894F, 0F, -3.334F, 0F, 0F, -3.408F, -0.181F, -1.909F, -0.074F, -0.712F, -1.909F, 0F, -0.712F, -1.909F, -3.334F, -0.181F, -1.909F, -3.408F); // Grip
		gunModel[287].setRotationPoint(0F, 0F, 0F);

		gunModel[288].addShapeBox(-0.061F, 1.167F, -0.333F, 1, 1, 4, 0F, -0.046F, 0F, 0F, -0.848F, 0F, -0.074F, -0.848F, 0F, -3.408F, -0.046F, 0F, -3.334F, 0F, -0.889F, 0F, -0.894F, -0.889F, -0.074F, -0.894F, -0.889F, -3.408F, 0F, -0.889F, -3.334F); // Grip
		gunModel[288].setRotationPoint(0F, 0F, 0F);

		gunModel[289].addShapeBox(-0.227F, 1.167F, -0.333F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.788F, 0F, 0F, -1.788F, 0F, -3.334F, 0F, 0F, -3.334F, -0.182F, -1.862F, 0F, -1.834F, -1.862F, 0F, -1.834F, -1.862F, -3.334F, -0.182F, -1.862F, -3.334F); // Grip
		gunModel[289].setRotationPoint(0F, 0F, 0F);

		gunModel[290].addShapeBox(0.455F, -1.076F, -0.364F, 2, 1, 4, 0F, -0.079F, 0F, 0F, -1.808F, 0F, 0F, -1.808F, 0F, -3.272F, -0.079F, 0F, -3.272F, 0F, -0.92F, 0F, -1.728F, -0.92F, 0F, -1.728F, -0.92F, -3.272F, 0F, -0.92F, -3.272F); // Screw
		gunModel[290].setRotationPoint(0F, 0F, 0F);

		gunModel[291].addShapeBox(0.455F, -0.996F, -0.364F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.728F, 0F, 0F, -1.728F, 0F, -3.272F, 0F, 0F, -3.272F, 0F, -0.887F, 0F, -1.728F, -0.887F, 0F, -1.728F, -0.887F, -3.272F, 0F, -0.887F, -3.272F); // Screw
		gunModel[291].setRotationPoint(0F, 0F, 0F);

		gunModel[292].addShapeBox(0.455F, -0.883F, -0.364F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.728F, 0F, 0F, -1.728F, 0F, -3.272F, 0F, 0F, -3.272F, -0.079F, -0.92F, 0F, -1.808F, -0.92F, 0F, -1.808F, -0.92F, -3.272F, -0.079F, -0.92F, -3.272F); // Screw
		gunModel[292].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[9];
		ammoModel[0] = new ModelRendererTurbo(this, 166, 125, textureX, textureY); // Power pack
		ammoModel[1] = new ModelRendererTurbo(this, 10, 126, textureX, textureY); // Power pack
		ammoModel[2] = new ModelRendererTurbo(this, 18, 126, textureX, textureY); // Power pack
		ammoModel[3] = new ModelRendererTurbo(this, 64, 14, textureX, textureY); // Power pack
		ammoModel[4] = new ModelRendererTurbo(this, 158, 15, textureX, textureY); // Power pack
		ammoModel[5] = new ModelRendererTurbo(this, 52, 35, textureX, textureY); // Power pack
		ammoModel[6] = new ModelRendererTurbo(this, 90, 126, textureX, textureY); // Power pack
		ammoModel[7] = new ModelRendererTurbo(this, 98, 126, textureX, textureY); // Power pack
		ammoModel[8] = new ModelRendererTurbo(this, 106, 126, textureX, textureY); // Power pack

		ammoModel[0].addShapeBox(-1.864F, -1.848F, -0.227F, 1, 1, 3, 0F, 0F, -0.015F, -0.036F, -0.924F, 0F, -0.036F, -0.924F, 0F, -2.582F, 0F, -0.015F, -2.582F, 0F, -0.94F, 0F, -0.924F, -0.955F, 0F, -0.924F, -0.955F, -2.546F, 0F, -0.94F, -2.546F); // Power pack
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(-1.864F, -1.803F, -0.227F, 1, 1, 3, 0F, 0F, -0.015F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -2.546F, 0F, -0.015F, -2.546F, 0F, -0.879F, 0F, -0.924F, -0.849F, 0F, -0.924F, -0.849F, -2.546F, 0F, -0.879F, -2.546F); // Power pack
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(-1.864F, -1.682F, -0.227F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.924F, -0.03F, 0F, -0.924F, -0.03F, -2.546F, 0F, 0F, -2.546F, 0F, -0.954F, -0.036F, -0.924F, -0.924F, -0.036F, -0.924F, -0.924F, -2.582F, 0F, -0.954F, -2.582F); // Power pack
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(-1.788F, -1.848F, -0.227F, 5, 1, 3, 0F, 0F, 0F, -0.036F, -4.182F, 0F, -0.036F, -4.182F, 0F, -2.582F, 0F, 0F, -2.582F, 0F, -0.955F, 0F, -4.182F, -0.955F, 0F, -4.182F, -0.955F, -2.546F, 0F, -0.955F, -2.546F); // Power pack
		ammoModel[3].setRotationPoint(0F, 0F, 0F);

		ammoModel[4].addShapeBox(-1.788F, -1.803F, -0.227F, 5, 1, 3, 0F, 0F, 0F, 0F, -4.182F, 0F, 0F, -4.182F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -0.849F, 0F, -4.182F, -0.849F, 0F, -4.182F, -0.849F, -2.546F, 0F, -0.849F, -2.546F); // Power pack
		ammoModel[4].setRotationPoint(0F, 0F, 0F);

		ammoModel[5].addShapeBox(-1.788F, -1.652F, -0.227F, 5, 1, 3, 0F, 0F, 0F, 0F, -4.182F, 0F, 0F, -4.182F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -0.954F, -0.036F, -4.182F, -0.954F, -0.036F, -4.182F, -0.954F, -2.582F, 0F, -0.954F, -2.582F); // Power pack
		ammoModel[5].setRotationPoint(0F, 0F, 0F);

		ammoModel[6].addShapeBox(-0.97F, -1.848F, -0.227F, 1, 1, 3, 0F, 0F, 0F, -0.036F, -0.924F, -0.015F, -0.036F, -0.924F, -0.015F, -2.582F, 0F, 0F, -2.582F, 0F, -0.955F, 0F, -0.924F, -0.94F, 0F, -0.924F, -0.94F, -2.546F, 0F, -0.955F, -2.546F); // Power pack
		ammoModel[6].setRotationPoint(0F, 0F, 0F);

		ammoModel[7].addShapeBox(-0.97F, -1.803F, -0.227F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.924F, -0.015F, 0F, -0.924F, -0.015F, -2.546F, 0F, 0F, -2.546F, 0F, -0.849F, 0F, -0.924F, -0.879F, 0F, -0.924F, -0.879F, -2.546F, 0F, -0.849F, -2.546F); // Power pack
		ammoModel[7].setRotationPoint(0F, 0F, 0F);

		ammoModel[8].addShapeBox(-0.97F, -1.682F, -0.227F, 1, 1, 3, 0F, 0F, -0.03F, 0F, -0.924F, 0F, 0F, -0.924F, 0F, -2.546F, 0F, -0.03F, -2.546F, 0F, -0.924F, -0.036F, -0.924F, -0.954F, -0.036F, -0.924F, -0.954F, -2.582F, 0F, -0.924F, -2.582F); // Power pack
		ammoModel[8].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(9.439F / 16F, 2.348F / 16F, 0F);

		barrelAttachPoint = new Vector3f(9.439F / 16F, 2.348F / 16F, 0F);
		scopeAttachPoint = new Vector3f(0.394F / 16F, 3.333F / 16F, 0F);
		gripAttachPoint = new Vector3f(4.606F / 16F, 1.848F / 16F, 0F);
		stockAttachPoint = new Vector3f(-2.758F / 16F, 2.348F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
