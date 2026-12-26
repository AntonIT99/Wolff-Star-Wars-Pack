// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DC15A

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDC15A extends ModelGun //Same as Filename
{
	int textureX = 224;
	int textureY = 224;

	public ModelDC15A() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[311];
		gunModel[0] = new ModelRendererTurbo(this, 30, 36, textureX, textureY); // Muzzle emitter
		gunModel[1] = new ModelRendererTurbo(this, 34, 36, textureX, textureY); // Muzzle emitter
		gunModel[2] = new ModelRendererTurbo(this, 86, 44, textureX, textureY); // Muzzle emitter
		gunModel[3] = new ModelRendererTurbo(this, 90, 44, textureX, textureY); // Muzzle emitter
		gunModel[4] = new ModelRendererTurbo(this, 94, 44, textureX, textureY); // Muzzle emitter
		gunModel[5] = new ModelRendererTurbo(this, 98, 44, textureX, textureY); // Muzzle emitter
		gunModel[6] = new ModelRendererTurbo(this, 102, 44, textureX, textureY); // Muzzle emitter
		gunModel[7] = new ModelRendererTurbo(this, 54, 50, textureX, textureY); // Muzzle emitter
		gunModel[8] = new ModelRendererTurbo(this, 218, 41, textureX, textureY); // Bore
		gunModel[9] = new ModelRendererTurbo(this, 158, 73, textureX, textureY); // Bore
		gunModel[10] = new ModelRendererTurbo(this, 122, 93, textureX, textureY); // Bore
		gunModel[11] = new ModelRendererTurbo(this, 144, 126, textureX, textureY); // Muzzle
		gunModel[12] = new ModelRendererTurbo(this, 144, 107, textureX, textureY); // Muzzle
		gunModel[13] = new ModelRendererTurbo(this, 156, 107, textureX, textureY); // Muzzle
		gunModel[14] = new ModelRendererTurbo(this, 168, 107, textureX, textureY); // Muzzle
		gunModel[15] = new ModelRendererTurbo(this, 154, 126, textureX, textureY); // Muzzle
		gunModel[16] = new ModelRendererTurbo(this, 12, 112, textureX, textureY); // Muzzle
		gunModel[17] = new ModelRendererTurbo(this, 154, 78, textureX, textureY); // Muzzle
		gunModel[18] = new ModelRendererTurbo(this, 170, 78, textureX, textureY); // Muzzle
		gunModel[19] = new ModelRendererTurbo(this, 16, 79, textureX, textureY); // Muzzle
		gunModel[20] = new ModelRendererTurbo(this, 144, 114, textureX, textureY); // Muzzle
		gunModel[21] = new ModelRendererTurbo(this, 164, 126, textureX, textureY); // Muzzle ring
		gunModel[22] = new ModelRendererTurbo(this, 68, 79, textureX, textureY); // Muzzle ring
		gunModel[23] = new ModelRendererTurbo(this, 14, 93, textureX, textureY); // Muzzle ring
		gunModel[24] = new ModelRendererTurbo(this, 28, 93, textureX, textureY); // Muzzle ring
		gunModel[25] = new ModelRendererTurbo(this, 58, 127, textureX, textureY); // Muzzle ring
		gunModel[26] = new ModelRendererTurbo(this, 22, 57, textureX, textureY); // Sling ring
		gunModel[27] = new ModelRendererTurbo(this, 96, 58, textureX, textureY); // Sling ring
		gunModel[28] = new ModelRendererTurbo(this, 206, 59, textureX, textureY); // Sling ring
		gunModel[29] = new ModelRendererTurbo(this, 210, 59, textureX, textureY); // Sling ring
		gunModel[30] = new ModelRendererTurbo(this, 0, 7, textureX, textureY); // Barrel
		gunModel[31] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel
		gunModel[32] = new ModelRendererTurbo(this, 70, 0, textureX, textureY); // Barrel
		gunModel[33] = new ModelRendererTurbo(this, 140, 0, textureX, textureY); // Barrel
		gunModel[34] = new ModelRendererTurbo(this, 68, 7, textureX, textureY); // Barrel
		gunModel[35] = new ModelRendererTurbo(this, 62, 24, textureX, textureY); // Rib
		gunModel[36] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Rib
		gunModel[37] = new ModelRendererTurbo(this, 62, 26, textureX, textureY); // Rib
		gunModel[38] = new ModelRendererTurbo(this, 124, 26, textureX, textureY); // Rib
		gunModel[39] = new ModelRendererTurbo(this, 0, 27, textureX, textureY); // Rib
		gunModel[40] = new ModelRendererTurbo(this, 62, 28, textureX, textureY); // Rib
		gunModel[41] = new ModelRendererTurbo(this, 0, 27, textureX, textureY); // Rib
		gunModel[42] = new ModelRendererTurbo(this, 124, 26, textureX, textureY); // Rib
		gunModel[43] = new ModelRendererTurbo(this, 62, 26, textureX, textureY); // Rib
		gunModel[44] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Rib
		gunModel[45] = new ModelRendererTurbo(this, 210, 0, textureX, textureY); // Barrel collar
		gunModel[46] = new ModelRendererTurbo(this, 52, 79, textureX, textureY); // Barrel collar
		gunModel[47] = new ModelRendererTurbo(this, 98, 79, textureX, textureY); // Barrel collar
		gunModel[48] = new ModelRendererTurbo(this, 114, 81, textureX, textureY); // Barrel collar
		gunModel[49] = new ModelRendererTurbo(this, 184, 93, textureX, textureY); // Barrel collar
		gunModel[50] = new ModelRendererTurbo(this, 62, 20, textureX, textureY); // Top rail
		gunModel[51] = new ModelRendererTurbo(this, 0, 20, textureX, textureY); // Top rail
		gunModel[52] = new ModelRendererTurbo(this, 124, 22, textureX, textureY); // Top rail
		gunModel[53] = new ModelRendererTurbo(this, 108, 36, textureX, textureY); // Front rail
		gunModel[54] = new ModelRendererTurbo(this, 116, 30, textureX, textureY); // Front rail
		gunModel[55] = new ModelRendererTurbo(this, 204, 107, textureX, textureY); // Front rail
		gunModel[56] = new ModelRendererTurbo(this, 180, 61, textureX, textureY); // Front rail
		gunModel[57] = new ModelRendererTurbo(this, 0, 61, textureX, textureY); // Front rail
		gunModel[58] = new ModelRendererTurbo(this, 202, 61, textureX, textureY); // Front rail
		gunModel[59] = new ModelRendererTurbo(this, 168, 40, textureX, textureY); // Front rail
		gunModel[60] = new ModelRendererTurbo(this, 60, 38, textureX, textureY); // Front rail
		gunModel[61] = new ModelRendererTurbo(this, 36, 74, textureX, textureY); // Front rail
		gunModel[62] = new ModelRendererTurbo(this, 160, 46, textureX, textureY); // Front rail
		gunModel[63] = new ModelRendererTurbo(this, 156, 114, textureX, textureY); // Front rail
		gunModel[64] = new ModelRendererTurbo(this, 84, 104, textureX, textureY); // Front rail
		gunModel[65] = new ModelRendererTurbo(this, 124, 122, textureX, textureY); // Front rail
		gunModel[66] = new ModelRendererTurbo(this, 44, 59, textureX, textureY); // Front rail
		gunModel[67] = new ModelRendererTurbo(this, 10, 138, textureX, textureY); // Front rail
		gunModel[68] = new ModelRendererTurbo(this, 92, 133, textureX, textureY); // Screw
		gunModel[69] = new ModelRendererTurbo(this, 102, 133, textureX, textureY); // Screw
		gunModel[70] = new ModelRendererTurbo(this, 112, 133, textureX, textureY); // Screw
		gunModel[71] = new ModelRendererTurbo(this, 64, 87, textureX, textureY); // Receiver
		gunModel[72] = new ModelRendererTurbo(this, 0, 87, textureX, textureY); // Receiver
		gunModel[73] = new ModelRendererTurbo(this, 80, 87, textureX, textureY); // Receiver
		gunModel[74] = new ModelRendererTurbo(this, 56, 96, textureX, textureY); // Receiver
		gunModel[75] = new ModelRendererTurbo(this, 200, 77, textureX, textureY); // Receiver
		gunModel[76] = new ModelRendererTurbo(this, 42, 93, textureX, textureY); // Receiver
		gunModel[77] = new ModelRendererTurbo(this, 0, 13, textureX, textureY); // Receiver
		gunModel[78] = new ModelRendererTurbo(this, 136, 7, textureX, textureY); // Receiver
		gunModel[79] = new ModelRendererTurbo(this, 62, 13, textureX, textureY); // Receiver
		gunModel[80] = new ModelRendererTurbo(this, 0, 126, textureX, textureY); // Carry hump
		gunModel[81] = new ModelRendererTurbo(this, 0, 44, textureX, textureY); // Carry hump
		gunModel[82] = new ModelRendererTurbo(this, 198, 17, textureX, textureY); // Carry hump
		gunModel[83] = new ModelRendererTurbo(this, 122, 56, textureX, textureY); // Carry hump
		gunModel[84] = new ModelRendererTurbo(this, 128, 92, textureX, textureY); // Carry hump
		gunModel[85] = new ModelRendererTurbo(this, 56, 103, textureX, textureY); // Carry hump
		gunModel[86] = new ModelRendererTurbo(this, 48, 126, textureX, textureY); // Carry hump
		gunModel[87] = new ModelRendererTurbo(this, 184, 52, textureX, textureY); // Carry hump
		gunModel[88] = new ModelRendererTurbo(this, 214, 92, textureX, textureY); // Carry hump
		gunModel[89] = new ModelRendererTurbo(this, 54, 74, textureX, textureY); // Carry hump
		gunModel[90] = new ModelRendererTurbo(this, 92, 127, textureX, textureY); // Carry hump
		gunModel[91] = new ModelRendererTurbo(this, 202, 128, textureX, textureY); // Carry hump
		gunModel[92] = new ModelRendererTurbo(this, 70, 96, textureX, textureY); // Carry hump
		gunModel[93] = new ModelRendererTurbo(this, 134, 126, textureX, textureY); // Carry hump
		gunModel[94] = new ModelRendererTurbo(this, 102, 127, textureX, textureY); // Carry hump
		gunModel[95] = new ModelRendererTurbo(this, 112, 127, textureX, textureY); // Carry hump
		gunModel[96] = new ModelRendererTurbo(this, 10, 128, textureX, textureY); // Carry hump
		gunModel[97] = new ModelRendererTurbo(this, 212, 128, textureX, textureY); // Carry hump
		gunModel[98] = new ModelRendererTurbo(this, 70, 104, textureX, textureY); // Sight pivot
		gunModel[99] = new ModelRendererTurbo(this, 14, 107, textureX, textureY); // Sight pivot
		gunModel[100] = new ModelRendererTurbo(this, 70, 104, textureX, textureY); // Sight pivot
		gunModel[101] = new ModelRendererTurbo(this, 168, 114, textureX, textureY); // Sight pivot
		gunModel[102] = new ModelRendererTurbo(this, 180, 114, textureX, textureY); // Sight pivot
		gunModel[103] = new ModelRendererTurbo(this, 192, 114, textureX, textureY); // Sight pivot
		gunModel[104] = new ModelRendererTurbo(this, 220, 44, textureX, textureY); // Sight arm
		gunModel[105] = new ModelRendererTurbo(this, 220, 44, textureX, textureY); // Sight arm
		gunModel[106] = new ModelRendererTurbo(this, 0, 115, textureX, textureY); // Fore grip
		gunModel[107] = new ModelRendererTurbo(this, 52, 58, textureX, textureY); // Fore grip
		gunModel[108] = new ModelRendererTurbo(this, 52, 115, textureX, textureY); // Fore grip
		gunModel[109] = new ModelRendererTurbo(this, 104, 64, textureX, textureY); // Fore grip
		gunModel[110] = new ModelRendererTurbo(this, 122, 66, textureX, textureY); // Fore grip
		gunModel[111] = new ModelRendererTurbo(this, 116, 35, textureX, textureY); // Receiver tube
		gunModel[112] = new ModelRendererTurbo(this, 124, 28, textureX, textureY); // Receiver tube
		gunModel[113] = new ModelRendererTurbo(this, 164, 28, textureX, textureY); // Receiver tube
		gunModel[114] = new ModelRendererTurbo(this, 0, 29, textureX, textureY); // Receiver tube
		gunModel[115] = new ModelRendererTurbo(this, 152, 35, textureX, textureY); // Receiver tube
		gunModel[116] = new ModelRendererTurbo(this, 204, 71, textureX, textureY); // Tube collar
		gunModel[117] = new ModelRendererTurbo(this, 0, 53, textureX, textureY); // Tube collar
		gunModel[118] = new ModelRendererTurbo(this, 136, 53, textureX, textureY); // Tube collar
		gunModel[119] = new ModelRendererTurbo(this, 100, 56, textureX, textureY); // Tube collar
		gunModel[120] = new ModelRendererTurbo(this, 84, 72, textureX, textureY); // Tube collar
		gunModel[121] = new ModelRendererTurbo(this, 186, 22, textureX, textureY); // Lower shell
		gunModel[122] = new ModelRendererTurbo(this, 40, 30, textureX, textureY); // Lower shell
		gunModel[123] = new ModelRendererTurbo(this, 78, 30, textureX, textureY); // Lower shell
		gunModel[124] = new ModelRendererTurbo(this, 14, 101, textureX, textureY); // Lower shell
		gunModel[125] = new ModelRendererTurbo(this, 108, 93, textureX, textureY); // Lower shell
		gunModel[126] = new ModelRendererTurbo(this, 180, 107, textureX, textureY); // Lower shell
		gunModel[127] = new ModelRendererTurbo(this, 76, 115, textureX, textureY); // Lower shell
		gunModel[128] = new ModelRendererTurbo(this, 192, 107, textureX, textureY); // Lower shell
		gunModel[129] = new ModelRendererTurbo(this, 0, 108, textureX, textureY); // Lower shell
		gunModel[130] = new ModelRendererTurbo(this, 0, 78, textureX, textureY); // Selector
		gunModel[131] = new ModelRendererTurbo(this, 36, 78, textureX, textureY); // Selector
		gunModel[132] = new ModelRendererTurbo(this, 82, 78, textureX, textureY); // Selector
		gunModel[133] = new ModelRendererTurbo(this, 142, 93, textureX, textureY); // Selector
		gunModel[134] = new ModelRendererTurbo(this, 88, 115, textureX, textureY); // Stud
		gunModel[135] = new ModelRendererTurbo(this, 132, 115, textureX, textureY); // Stud
		gunModel[136] = new ModelRendererTurbo(this, 88, 115, textureX, textureY); // Stud
		gunModel[137] = new ModelRendererTurbo(this, 64, 116, textureX, textureY); // Stud
		gunModel[138] = new ModelRendererTurbo(this, 120, 116, textureX, textureY); // Stud
		gunModel[139] = new ModelRendererTurbo(this, 64, 116, textureX, textureY); // Stud
		gunModel[140] = new ModelRendererTurbo(this, 28, 101, textureX, textureY); // Stud
		gunModel[141] = new ModelRendererTurbo(this, 42, 101, textureX, textureY); // Stud
		gunModel[142] = new ModelRendererTurbo(this, 28, 101, textureX, textureY); // Stud
		gunModel[143] = new ModelRendererTurbo(this, 24, 117, textureX, textureY); // Stud
		gunModel[144] = new ModelRendererTurbo(this, 24, 117, textureX, textureY); // Stud
		gunModel[145] = new ModelRendererTurbo(this, 24, 117, textureX, textureY); // Stud
		gunModel[146] = new ModelRendererTurbo(this, 156, 93, textureX, textureY); // Stud plate
		gunModel[147] = new ModelRendererTurbo(this, 132, 107, textureX, textureY); // Stud plate
		gunModel[148] = new ModelRendererTurbo(this, 170, 93, textureX, textureY); // Stud plate
		gunModel[149] = new ModelRendererTurbo(this, 72, 126, textureX, textureY); // Canister clamp
		gunModel[150] = new ModelRendererTurbo(this, 82, 126, textureX, textureY); // Canister clamp
		gunModel[151] = new ModelRendererTurbo(this, 124, 126, textureX, textureY); // Canister clamp
		gunModel[152] = new ModelRendererTurbo(this, 122, 96, textureX, textureY); // Canister valve
		gunModel[153] = new ModelRendererTurbo(this, 178, 101, textureX, textureY); // Canister valve
		gunModel[154] = new ModelRendererTurbo(this, 178, 104, textureX, textureY); // Canister valve
		gunModel[155] = new ModelRendererTurbo(this, 56, 93, textureX, textureY); // Canister valve
		gunModel[156] = new ModelRendererTurbo(this, 216, 125, textureX, textureY); // Canister valve
		gunModel[157] = new ModelRendererTurbo(this, 0, 140, textureX, textureY); // Canister valve
		gunModel[158] = new ModelRendererTurbo(this, 164, 72, textureX, textureY); // Gas canister
		gunModel[159] = new ModelRendererTurbo(this, 204, 28, textureX, textureY); // Gas canister
		gunModel[160] = new ModelRendererTurbo(this, 164, 65, textureX, textureY); // Gas canister
		gunModel[161] = new ModelRendererTurbo(this, 184, 65, textureX, textureY); // Gas canister
		gunModel[162] = new ModelRendererTurbo(this, 182, 72, textureX, textureY); // Gas canister
		gunModel[163] = new ModelRendererTurbo(this, 134, 133, textureX, textureY); // Gas canister
		gunModel[164] = new ModelRendererTurbo(this, 180, 120, textureX, textureY); // Gas canister
		gunModel[165] = new ModelRendererTurbo(this, 192, 120, textureX, textureY); // Gas canister
		gunModel[166] = new ModelRendererTurbo(this, 0, 121, textureX, textureY); // Gas canister
		gunModel[167] = new ModelRendererTurbo(this, 202, 133, textureX, textureY); // Gas canister
		gunModel[168] = new ModelRendererTurbo(this, 206, 52, textureX, textureY); // Gas canister
		gunModel[169] = new ModelRendererTurbo(this, 84, 64, textureX, textureY); // Gas canister
		gunModel[170] = new ModelRendererTurbo(this, 22, 65, textureX, textureY); // Gas canister
		gunModel[171] = new ModelRendererTurbo(this, 144, 65, textureX, textureY); // Gas canister
		gunModel[172] = new ModelRendererTurbo(this, 0, 71, textureX, textureY); // Gas canister
		gunModel[173] = new ModelRendererTurbo(this, 136, 46, textureX, textureY); // Gas canister
		gunModel[174] = new ModelRendererTurbo(this, 60, 44, textureX, textureY); // Gas canister
		gunModel[175] = new ModelRendererTurbo(this, 168, 44, textureX, textureY); // Gas canister
		gunModel[176] = new ModelRendererTurbo(this, 194, 44, textureX, textureY); // Gas canister
		gunModel[177] = new ModelRendererTurbo(this, 28, 52, textureX, textureY); // Gas canister
		gunModel[178] = new ModelRendererTurbo(this, 20, 128, textureX, textureY); // Gas canister
		gunModel[179] = new ModelRendererTurbo(this, 52, 108, textureX, textureY); // Gas canister
		gunModel[180] = new ModelRendererTurbo(this, 84, 108, textureX, textureY); // Gas canister
		gunModel[181] = new ModelRendererTurbo(this, 96, 108, textureX, textureY); // Gas canister
		gunModel[182] = new ModelRendererTurbo(this, 30, 128, textureX, textureY); // Gas canister
		gunModel[183] = new ModelRendererTurbo(this, 112, 89, textureX, textureY); // Rear sight
		gunModel[184] = new ModelRendererTurbo(this, 96, 87, textureX, textureY); // Rear sight
		gunModel[185] = new ModelRendererTurbo(this, 64, 92, textureX, textureY); // Rear sight
		gunModel[186] = new ModelRendererTurbo(this, 18, 138, textureX, textureY); // Rear sight
		gunModel[187] = new ModelRendererTurbo(this, 112, 117, textureX, textureY); // Rear sight
		gunModel[188] = new ModelRendererTurbo(this, 26, 138, textureX, textureY); // Rear sight
		gunModel[189] = new ModelRendererTurbo(this, 212, 133, textureX, textureY); // Rear sight
		gunModel[190] = new ModelRendererTurbo(this, 174, 129, textureX, textureY); // Rear sight
		gunModel[191] = new ModelRendererTurbo(this, 10, 134, textureX, textureY); // Rear sight
		gunModel[192] = new ModelRendererTurbo(this, 100, 52, textureX, textureY); // Rear sight
		gunModel[193] = new ModelRendererTurbo(this, 36, 117, textureX, textureY); // Rear sight
		gunModel[194] = new ModelRendererTurbo(this, 100, 123, textureX, textureY); // Rear sight
		gunModel[195] = new ModelRendererTurbo(this, 130, 81, textureX, textureY); // Rear sight
		gunModel[196] = new ModelRendererTurbo(this, 100, 117, textureX, textureY); // Rear sight
		gunModel[197] = new ModelRendererTurbo(this, 20, 134, textureX, textureY); // Rear sight
		gunModel[198] = new ModelRendererTurbo(this, 12, 118, textureX, textureY); // Rear receiver
		gunModel[199] = new ModelRendererTurbo(this, 212, 101, textureX, textureY); // Rear receiver
		gunModel[200] = new ModelRendererTurbo(this, 204, 118, textureX, textureY); // Rear receiver
		gunModel[201] = new ModelRendererTurbo(this, 28, 46, textureX, textureY); // Rear receiver
		gunModel[202] = new ModelRendererTurbo(this, 198, 7, textureX, textureY); // Rear receiver
		gunModel[203] = new ModelRendererTurbo(this, 86, 46, textureX, textureY); // Rear receiver
		gunModel[204] = new ModelRendererTurbo(this, 52, 52, textureX, textureY); // Rear receiver
		gunModel[205] = new ModelRendererTurbo(this, 112, 46, textureX, textureY); // Rear receiver
		gunModel[206] = new ModelRendererTurbo(this, 76, 52, textureX, textureY); // Rear receiver
		gunModel[207] = new ModelRendererTurbo(this, 144, 120, textureX, textureY); // Rear receiver
		gunModel[208] = new ModelRendererTurbo(this, 28, 107, textureX, textureY); // Rear receiver
		gunModel[209] = new ModelRendererTurbo(this, 156, 120, textureX, textureY); // Rear receiver
		gunModel[210] = new ModelRendererTurbo(this, 40, 107, textureX, textureY); // Rear receiver
		gunModel[211] = new ModelRendererTurbo(this, 64, 64, textureX, textureY); // Rear receiver
		gunModel[212] = new ModelRendererTurbo(this, 204, 65, textureX, textureY); // Rear receiver
		gunModel[213] = new ModelRendererTurbo(this, 74, 58, textureX, textureY); // Rear receiver
		gunModel[214] = new ModelRendererTurbo(this, 158, 57, textureX, textureY); // Rear receiver
		gunModel[215] = new ModelRendererTurbo(this, 22, 59, textureX, textureY); // Rear receiver
		gunModel[216] = new ModelRendererTurbo(this, 168, 120, textureX, textureY); // Rear receiver
		gunModel[217] = new ModelRendererTurbo(this, 124, 13, textureX, textureY); // Rear receiver
		gunModel[218] = new ModelRendererTurbo(this, 156, 120, textureX, textureY); // Rear receiver
		gunModel[219] = new ModelRendererTurbo(this, 108, 101, textureX, textureY); // Rear receiver
		gunModel[220] = new ModelRendererTurbo(this, 200, 92, textureX, textureY); // Rear receiver
		gunModel[221] = new ModelRendererTurbo(this, 122, 101, textureX, textureY); // Rear receiver
		gunModel[222] = new ModelRendererTurbo(this, 64, 109, textureX, textureY); // Rear receiver
		gunModel[223] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Rear receiver
		gunModel[224] = new ModelRendererTurbo(this, 156, 120, textureX, textureY); // Rear receiver
		gunModel[225] = new ModelRendererTurbo(this, 136, 101, textureX, textureY); // Rear receiver
		gunModel[226] = new ModelRendererTurbo(this, 184, 100, textureX, textureY); // Rear receiver
		gunModel[227] = new ModelRendererTurbo(this, 150, 101, textureX, textureY); // Rear receiver
		gunModel[228] = new ModelRendererTurbo(this, 108, 40, textureX, textureY); // Receiver plate
		gunModel[229] = new ModelRendererTurbo(this, 30, 38, textureX, textureY); // Receiver plate
		gunModel[230] = new ModelRendererTurbo(this, 138, 40, textureX, textureY); // Receiver plate
		gunModel[231] = new ModelRendererTurbo(this, 144, 61, textureX, textureY); // Charging slot
		gunModel[232] = new ModelRendererTurbo(this, 130, 87, textureX, textureY); // Lower rail
		gunModel[233] = new ModelRendererTurbo(this, 144, 132, textureX, textureY); // Lower rail
		gunModel[234] = new ModelRendererTurbo(this, 160, 52, textureX, textureY); // Lower rail
		gunModel[235] = new ModelRendererTurbo(this, 164, 101, textureX, textureY); // Screw
		gunModel[236] = new ModelRendererTurbo(this, 198, 101, textureX, textureY); // Screw
		gunModel[237] = new ModelRendererTurbo(this, 0, 102, textureX, textureY); // Screw
		gunModel[238] = new ModelRendererTurbo(this, 12, 124, textureX, textureY); // Stud mount
		gunModel[239] = new ModelRendererTurbo(this, 30, 134, textureX, textureY); // Sling stud
		gunModel[240] = new ModelRendererTurbo(this, 174, 134, textureX, textureY); // Sling stud
		gunModel[241] = new ModelRendererTurbo(this, 40, 137, textureX, textureY); // Sling stud
		gunModel[242] = new ModelRendererTurbo(this, 132, 137, textureX, textureY); // Grip
		gunModel[243] = new ModelRendererTurbo(this, 140, 137, textureX, textureY); // Grip
		gunModel[244] = new ModelRendererTurbo(this, 122, 61, textureX, textureY); // Grip
		gunModel[245] = new ModelRendererTurbo(this, 148, 137, textureX, textureY); // Grip
		gunModel[246] = new ModelRendererTurbo(this, 156, 137, textureX, textureY); // Grip
		gunModel[247] = new ModelRendererTurbo(this, 0, 66, textureX, textureY); // Grip
		gunModel[248] = new ModelRendererTurbo(this, 146, 87, textureX, textureY); // Grip
		gunModel[249] = new ModelRendererTurbo(this, 76, 109, textureX, textureY); // Grip
		gunModel[250] = new ModelRendererTurbo(this, 16, 87, textureX, textureY); // Grip
		gunModel[251] = new ModelRendererTurbo(this, 216, 77, textureX, textureY); // Grip
		gunModel[252] = new ModelRendererTurbo(this, 216, 84, textureX, textureY); // Grip
		gunModel[253] = new ModelRendererTurbo(this, 154, 86, textureX, textureY); // Grip
		gunModel[254] = new ModelRendererTurbo(this, 164, 137, textureX, textureY); // Grip
		gunModel[255] = new ModelRendererTurbo(this, 58, 138, textureX, textureY); // Grip
		gunModel[256] = new ModelRendererTurbo(this, 140, 73, textureX, textureY); // Grip
		gunModel[257] = new ModelRendererTurbo(this, 202, 137, textureX, textureY); // Grip
		gunModel[258] = new ModelRendererTurbo(this, 184, 136, textureX, textureY); // Grip
		gunModel[259] = new ModelRendererTurbo(this, 18, 73, textureX, textureY); // Grip
		gunModel[260] = new ModelRendererTurbo(this, 210, 137, textureX, textureY); // Grip
		gunModel[261] = new ModelRendererTurbo(this, 50, 137, textureX, textureY); // Grip
		gunModel[262] = new ModelRendererTurbo(this, 94, 102, textureX, textureY); // Grip
		gunModel[263] = new ModelRendererTurbo(this, 32, 87, textureX, textureY); // Grip panel
		gunModel[264] = new ModelRendererTurbo(this, 48, 87, textureX, textureY); // Grip panel
		gunModel[265] = new ModelRendererTurbo(this, 138, 78, textureX, textureY); // Grip panel
		gunModel[266] = new ModelRendererTurbo(this, 170, 86, textureX, textureY); // Grip panel
		gunModel[267] = new ModelRendererTurbo(this, 48, 121, textureX, textureY); // Screw
		gunModel[268] = new ModelRendererTurbo(this, 76, 121, textureX, textureY); // Screw
		gunModel[269] = new ModelRendererTurbo(this, 88, 121, textureX, textureY); // Screw
		gunModel[270] = new ModelRendererTurbo(this, 48, 121, textureX, textureY); // Screw
		gunModel[271] = new ModelRendererTurbo(this, 132, 121, textureX, textureY); // Screw
		gunModel[272] = new ModelRendererTurbo(this, 60, 122, textureX, textureY); // Screw
		gunModel[273] = new ModelRendererTurbo(this, 154, 132, textureX, textureY); // Screw
		gunModel[274] = new ModelRendererTurbo(this, 164, 132, textureX, textureY); // Screw
		gunModel[275] = new ModelRendererTurbo(this, 58, 133, textureX, textureY); // Screw
		gunModel[276] = new ModelRendererTurbo(this, 112, 122, textureX, textureY); // Screw
		gunModel[277] = new ModelRendererTurbo(this, 24, 123, textureX, textureY); // Screw
		gunModel[278] = new ModelRendererTurbo(this, 36, 123, textureX, textureY); // Screw
		gunModel[279] = new ModelRendererTurbo(this, 218, 35, textureX, textureY); // Trigger guard
		gunModel[280] = new ModelRendererTurbo(this, 54, 46, textureX, textureY); // Trigger guard
		gunModel[281] = new ModelRendererTurbo(this, 98, 140, textureX, textureY); // Trigger guard
		gunModel[282] = new ModelRendererTurbo(this, 98, 137, textureX, textureY); // Trigger guard
		gunModel[283] = new ModelRendererTurbo(this, 22, 53, textureX, textureY); // Trigger guard
		gunModel[284] = new ModelRendererTurbo(this, 172, 138, textureX, textureY); // Trigger guard
		gunModel[285] = new ModelRendererTurbo(this, 174, 126, textureX, textureY); // Trigger
		gunModel[286] = new ModelRendererTurbo(this, 220, 49, textureX, textureY); // Trigger
		gunModel[287] = new ModelRendererTurbo(this, 180, 57, textureX, textureY); // Trigger
		gunModel[288] = new ModelRendererTurbo(this, 102, 75, textureX, textureY); // Stock
		gunModel[289] = new ModelRendererTurbo(this, 64, 73, textureX, textureY); // Stock
		gunModel[290] = new ModelRendererTurbo(this, 120, 77, textureX, textureY); // Stock
		gunModel[291] = new ModelRendererTurbo(this, 108, 137, textureX, textureY); // Stock
		gunModel[292] = new ModelRendererTurbo(this, 204, 111, textureX, textureY); // Stock
		gunModel[293] = new ModelRendererTurbo(this, 204, 124, textureX, textureY); // Stock
		gunModel[294] = new ModelRendererTurbo(this, 68, 137, textureX, textureY); // Stock
		gunModel[295] = new ModelRendererTurbo(this, 120, 107, textureX, textureY); // Stock
		gunModel[296] = new ModelRendererTurbo(this, 116, 137, textureX, textureY); // Stock
		gunModel[297] = new ModelRendererTurbo(this, 124, 137, textureX, textureY); // Stock
		gunModel[298] = new ModelRendererTurbo(this, 108, 107, textureX, textureY); // Stock
		gunModel[299] = new ModelRendererTurbo(this, 180, 125, textureX, textureY); // Stock
		gunModel[300] = new ModelRendererTurbo(this, 216, 111, textureX, textureY); // Stock
		gunModel[301] = new ModelRendererTurbo(this, 80, 92, textureX, textureY); // Stock
		gunModel[302] = new ModelRendererTurbo(this, 216, 118, textureX, textureY); // Stock
		gunModel[303] = new ModelRendererTurbo(this, 40, 128, textureX, textureY); // Stock
		gunModel[304] = new ModelRendererTurbo(this, 186, 78, textureX, textureY); // Stock
		gunModel[305] = new ModelRendererTurbo(this, 184, 129, textureX, textureY); // Stock
		gunModel[306] = new ModelRendererTurbo(this, 78, 137, textureX, textureY); // Stock
		gunModel[307] = new ModelRendererTurbo(this, 192, 125, textureX, textureY); // Stock
		gunModel[308] = new ModelRendererTurbo(this, 88, 137, textureX, textureY); // Stock
		gunModel[309] = new ModelRendererTurbo(this, 94, 92, textureX, textureY); // Butt plate
		gunModel[310] = new ModelRendererTurbo(this, 44, 64, textureX, textureY); // Butt plate

		gunModel[0].addShapeBox(23.209F, -2.906F, -0.114F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.779F, 0F, 0F, -0.779F, 0F, -0.772F, 0F, 0F, -0.772F, 0F, -0.876F, -0.051F, -0.779F, -0.876F, -0.051F, -0.779F, -0.876F, -0.823F, 0F, -0.876F, -0.823F); // Muzzle emitter
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(23.209F, -2.906F, 0.063F, 1, 1, 1, 0F, 0F, 0F, -0.051F, -0.779F, 0F, -0.051F, -0.779F, -0.161F, -0.788F, 0F, -0.161F, -0.788F, 0F, -0.876F, 0F, -0.779F, -0.876F, 0F, -0.779F, -0.788F, -0.911F, 0F, -0.788F, -0.911F); // Muzzle emitter
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(23.209F, -2.745F, 0.152F, 1, 1, 1, 0F, 0F, 0F, -0.123F, -0.779F, 0F, -0.123F, -0.779F, -0.228F, -0.877F, 0F, -0.228F, -0.877F, 0F, -0.949F, 0F, -0.779F, -0.949F, 0F, -0.779F, -0.823F, -1F, 0F, -0.823F, -1F); // Muzzle emitter
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(23.209F, -2.568F, 0.063F, 1, 1, 1, 0F, 0F, -0.051F, -0.212F, -0.779F, -0.051F, -0.212F, -0.779F, -0.213F, -0.949F, 0F, -0.213F, -0.949F, 0F, -1F, -0.089F, -0.779F, -1F, -0.089F, -0.779F, -0.911F, -1F, 0F, -0.911F, -1F); // Muzzle emitter
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(23.209F, -2.479F, -0.114F, 1, 1, 1, 0F, 0F, -0.124F, -0.228F, -0.779F, -0.124F, -0.228F, -0.779F, -0.124F, -1F, 0F, -0.124F, -1F, 0F, -1F, -0.177F, -0.779F, -1F, -0.177F, -0.779F, -1F, -0.949F, 0F, -1F, -0.949F); // Muzzle emitter
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(23.209F, -2.568F, -0.275F, 1, 1, 1, 0F, 0F, -0.213F, -0.161F, -0.779F, -0.213F, -0.161F, -0.779F, -0.051F, -1F, 0F, -0.051F, -1F, 0F, -0.911F, -0.212F, -0.779F, -0.911F, -0.212F, -0.779F, -1F, -0.877F, 0F, -1F, -0.877F); // Muzzle emitter
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(23.209F, -2.745F, -0.275F, 1, 1, 1, 0F, 0F, -0.228F, 0F, -0.779F, -0.228F, 0F, -0.779F, 0F, -1F, 0F, 0F, -1F, 0F, -0.823F, -0.123F, -0.779F, -0.823F, -0.123F, -0.779F, -0.949F, -0.877F, 0F, -0.949F, -0.877F); // Muzzle emitter
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(23.209F, -2.906F, -0.275F, 1, 1, 1, 0F, 0F, -0.161F, 0F, -0.779F, -0.161F, 0F, -0.779F, 0F, -0.839F, 0F, 0F, -0.839F, 0F, -0.788F, -0.123F, -0.779F, -0.788F, -0.123F, -0.779F, -0.876F, -0.788F, 0F, -0.876F, -0.788F); // Muzzle emitter
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(23.209F, -2.796F, -0.165F, 1, 1, 2, 0F, 0F, 0F, -0.097F, -0.972F, 0F, -0.097F, -0.972F, 0F, -1.767F, 0F, 0F, -1.767F, 0F, -0.903F, 0F, -0.972F, -0.903F, 0F, -0.972F, -0.903F, -1.67F, 0F, -0.903F, -1.67F); // Bore
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(23.209F, -2.699F, -0.165F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.972F, 0F, 0F, -0.972F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -0.863F, 0F, -0.972F, -0.863F, 0F, -0.972F, -0.863F, -1.67F, 0F, -0.863F, -1.67F); // Bore
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(23.209F, -2.562F, -0.165F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.972F, 0F, 0F, -0.972F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -0.904F, -0.097F, -0.972F, -0.904F, -0.097F, -0.972F, -0.904F, -1.767F, 0F, -0.904F, -1.767F); // Bore
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(23.099F, -3.251F, -0.454F, 1, 2, 4, 0F, 0F, 0F, -0.288F, -0.807F, -0.111F, -0.317F, -0.807F, -0.111F, -3.409F, 0F, 0F, -3.38F, 0F, -1.834F, 0F, -0.807F, -1.753F, -0.081F, -0.807F, -1.753F, -3.173F, 0F, -1.834F, -3.092F); // Muzzle
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(23.099F, -3.085F, -0.62F, 1, 2, 5, 0F, 0F, 0F, -0.166F, -0.807F, -0.081F, -0.247F, -0.807F, -0.081F, -4.007F, 0F, 0F, -3.926F, 0F, -1.712F, 0F, -0.807F, -1.682F, -0.11F, -0.807F, -1.682F, -3.87F, 0F, -1.712F, -3.76F); // Muzzle
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(23.099F, -2.797F, -0.62F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.807F, -0.03F, -0.11F, -0.807F, -0.03F, -3.87F, 0F, 0F, -3.76F, 0F, -1.668F, 0F, -0.807F, -1.697F, -0.11F, -0.807F, -1.697F, -3.87F, 0F, -1.668F, -3.76F); // Muzzle
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(23.099F, -2.494F, -0.62F, 1, 2, 5, 0F, 0F, -0.029F, 0F, -0.807F, 0F, -0.11F, -0.807F, 0F, -3.87F, 0F, -0.029F, -3.76F, 0F, -1.683F, -0.166F, -0.807F, -1.764F, -0.247F, -0.807F, -1.764F, -4.007F, 0F, -1.683F, -3.926F); // Muzzle
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(23.099F, -2.258F, -0.454F, 1, 2, 4, 0F, 0F, -0.081F, 0F, -0.807F, 0F, -0.081F, -0.807F, 0F, -3.173F, 0F, -0.081F, -3.092F, 0F, -1.753F, -0.288F, -0.807F, -1.863F, -0.317F, -0.807F, -1.863F, -3.409F, 0F, -1.753F, -3.38F); // Muzzle
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(22.824F, -3.264F, -0.464F, 2, 2, 4, 0F, 0F, 0F, -0.294F, -1.725F, 0F, -0.294F, -1.725F, 0F, -3.366F, 0F, 0F, -3.366F, 0F, -1.831F, 0F, -1.725F, -1.831F, 0F, -1.725F, -1.831F, -3.072F, 0F, -1.831F, -3.072F); // Muzzle
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(22.824F, -3.095F, -0.634F, 2, 2, 6, 0F, 0F, 0F, -0.17F, -1.725F, 0F, -0.17F, -1.725F, 0F, -4.902F, 0F, 0F, -4.902F, 0F, -1.706F, 0F, -1.725F, -1.706F, 0F, -1.725F, -1.706F, -4.732F, 0F, -1.706F, -4.732F); // Muzzle
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(22.824F, -2.801F, -0.634F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -1.66F, 0F, -1.725F, -1.66F, 0F, -1.725F, -1.66F, -4.732F, 0F, -1.66F, -4.732F); // Muzzle
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(22.824F, -2.461F, -0.634F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -1.706F, -0.17F, -1.725F, -1.706F, -0.17F, -1.725F, -1.706F, -4.902F, 0F, -1.706F, -4.902F); // Muzzle
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(22.824F, -2.167F, -0.464F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.072F, 0F, 0F, -3.072F, 0F, -1.83F, -0.294F, -1.725F, -1.83F, -0.294F, -1.725F, -1.83F, -3.366F, 0F, -1.83F, -3.366F); // Muzzle
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(22.713F, -3.292F, -0.484F, 1, 2, 4, 0F, 0F, 0F, -0.307F, -0.889F, 0F, -0.307F, -0.889F, 0F, -3.339F, 0F, 0F, -3.339F, 0F, -1.823F, 0F, -0.889F, -1.823F, 0F, -0.889F, -1.823F, -3.032F, 0F, -1.823F, -3.032F); // Muzzle ring
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(22.713F, -3.115F, -0.661F, 1, 2, 6, 0F, 0F, 0F, -0.177F, -0.889F, 0F, -0.177F, -0.889F, 0F, -4.855F, 0F, 0F, -4.855F, 0F, -1.693F, 0F, -0.889F, -1.693F, 0F, -0.889F, -1.693F, -4.678F, 0F, -1.693F, -4.678F); // Muzzle ring
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(22.713F, -2.808F, -0.661F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -4.678F, 0F, 0F, -4.678F, 0F, -1.646F, 0F, -0.889F, -1.646F, 0F, -0.889F, -1.646F, -4.678F, 0F, -1.646F, -4.678F); // Muzzle ring
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(22.713F, -2.454F, -0.661F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -4.678F, 0F, 0F, -4.678F, 0F, -1.693F, -0.177F, -0.889F, -1.693F, -0.177F, -0.889F, -1.693F, -4.855F, 0F, -1.693F, -4.855F); // Muzzle ring
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(22.713F, -2.147F, -0.484F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.889F, 0F, 0F, -0.889F, 0F, -3.032F, 0F, 0F, -3.032F, 0F, -1.823F, -0.307F, -0.889F, -1.823F, -0.307F, -0.889F, -1.823F, -3.339F, 0F, -1.823F, -3.339F); // Muzzle ring
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(23.056F, -2.033F, -0.069F, 1, 1, 1, 0F, -0.023F, 0F, 0F, -0.882F, -0.016F, 0F, -0.882F, -0.016F, -0.862F, -0.023F, 0F, -0.862F, 0F, -0.859F, 0F, -0.913F, -0.794F, 0F, -0.913F, -0.794F, -0.862F, 0F, -0.859F, -0.862F); // Sling ring
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(22.961F, -1.892F, -0.069F, 1, 1, 1, 0F, 0F, -0.036F, 0F, -0.905F, 0F, 0F, -0.905F, 0F, -0.862F, 0F, -0.036F, -0.862F, 0F, -0.86F, 0F, -0.818F, -0.935F, 0F, -0.818F, -0.935F, -0.862F, 0F, -0.86F, -0.862F); // Sling ring
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(22.783F, -1.895F, -0.069F, 1, 1, 1, 0F, -0.081F, 0F, 0F, -0.822F, -0.039F, 0F, -0.822F, -0.039F, -0.862F, -0.081F, 0F, -0.862F, 0F, -0.929F, 0F, -0.822F, -0.857F, 0F, -0.822F, -0.857F, -0.862F, 0F, -0.929F, -0.862F); // Sling ring
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(22.723F, -2.04F, -0.069F, 1, 1, 1, 0F, 0F, -0.03F, 0F, -0.909F, 0F, 0F, -0.909F, 0F, -0.862F, 0F, -0.03F, -0.862F, -0.06F, -0.784F, 0F, -0.859F, -0.855F, 0F, -0.859F, -0.855F, -0.862F, -0.06F, -0.784F, -0.862F); // Sling ring
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(15.22F, -3.182F, -0.403F, 30, 2, 4, 0F, 0F, 0F, -0.255F, -22.507F, 0F, -0.255F, -22.507F, 0F, -3.449F, 0F, 0F, -3.449F, 0F, -1.852F, 0F, -22.507F, -1.852F, 0F, -22.507F, -1.852F, -3.194F, 0F, -1.852F, -3.194F); // Barrel
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(15.22F, -3.034F, -0.551F, 30, 2, 5, 0F, 0F, 0F, -0.148F, -22.507F, 0F, -0.148F, -22.507F, 0F, -4.046F, 0F, 0F, -4.046F, 0F, -1.744F, 0F, -22.507F, -1.744F, 0F, -22.507F, -1.744F, -3.898F, 0F, -1.744F, -3.898F); // Barrel
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(15.22F, -2.778F, -0.551F, 30, 2, 5, 0F, 0F, 0F, 0F, -22.507F, 0F, 0F, -22.507F, 0F, -3.898F, 0F, 0F, -3.898F, 0F, -1.705F, 0F, -22.507F, -1.705F, 0F, -22.507F, -1.705F, -3.898F, 0F, -1.705F, -3.898F); // Barrel
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(15.22F, -2.483F, -0.551F, 30, 2, 5, 0F, 0F, 0F, 0F, -22.507F, 0F, 0F, -22.507F, 0F, -3.898F, 0F, 0F, -3.898F, 0F, -1.745F, -0.148F, -22.507F, -1.745F, -0.148F, -22.507F, -1.745F, -4.046F, 0F, -1.745F, -4.046F); // Barrel
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(15.22F, -2.228F, -0.403F, 30, 2, 4, 0F, 0F, 0F, 0F, -22.507F, 0F, 0F, -22.507F, 0F, -3.194F, 0F, 0F, -3.194F, 0F, -1.852F, -0.255F, -22.507F, -1.852F, -0.255F, -22.507F, -1.852F, -3.449F, 0F, -1.852F, -3.449F); // Barrel
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(15.248F, -3.333F, -0.103F, 30, 1, 1, 0F, -0.055F, 0F, 0F, -22.617F, 0F, 0F, -22.617F, 0F, -0.794F, -0.055F, 0F, -0.794F, 0F, -0.794F, 0F, -22.562F, -0.794F, 0F, -22.562F, -0.794F, -0.794F, 0F, -0.794F, -0.794F); // Rib
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(15.248F, -3.26F, 0.208F, 30, 1, 1, 0F, -0.055F, 0F, -0.121F, -22.617F, 0F, -0.121F, -22.617F, -0.122F, -0.712F, -0.055F, -0.122F, -0.712F, 0F, -0.833F, 0F, -22.562F, -0.833F, 0F, -22.562F, -0.711F, -0.833F, 0F, -0.711F, -0.833F); // Rib
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(15.248F, -2.946F, 0.44F, 30, 1, 1, 0F, -0.055F, 0F, -0.196F, -22.617F, 0F, -0.196F, -22.617F, -0.196F, -0.74F, -0.055F, -0.196F, -0.74F, 0F, -0.936F, 0F, -22.562F, -0.936F, 0F, -22.562F, -0.74F, -0.936F, 0F, -0.74F, -0.936F); // Rib
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(15.248F, -2.576F, 0.44F, 30, 1, 1, 0F, -0.055F, -0.064F, -0.26F, -22.617F, -0.064F, -0.26F, -22.617F, -0.26F, -0.804F, -0.055F, -0.26F, -0.804F, 0F, -1F, -0.064F, -22.562F, -1F, -0.064F, -22.562F, -0.803F, -1F, 0F, -0.803F, -1F); // Rib
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(15.248F, -2.29F, 0.208F, 30, 1, 1, 0F, -0.055F, -0.167F, -0.288F, -22.617F, -0.167F, -0.288F, -22.617F, -0.288F, -0.879F, -0.055F, -0.288F, -0.879F, 0F, -1F, -0.167F, -22.562F, -1F, -0.167F, -22.562F, -0.879F, -1F, 0F, -0.879F, -1F); // Rib
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(15.248F, -2.135F, -0.103F, 30, 1, 1, 0F, -0.055F, -0.207F, -0.206F, -22.617F, -0.207F, -0.206F, -22.617F, -0.207F, -1F, -0.055F, -0.207F, -1F, 0F, -1F, -0.206F, -22.562F, -1F, -0.206F, -22.562F, -1F, -1F, 0F, -1F, -1F); // Rib
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(15.248F, -2.29F, -0.496F, 30, 1, 1, 0F, -0.055F, -0.288F, -0.167F, -22.617F, -0.288F, -0.167F, -22.617F, -0.167F, -1F, -0.055F, -0.167F, -1F, 0F, -0.879F, -0.288F, -22.562F, -0.879F, -0.288F, -22.562F, -1F, -0.879F, 0F, -1F, -0.879F); // Rib
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(15.248F, -2.576F, -0.7F, 30, 1, 1, 0F, -0.055F, -0.26F, -0.064F, -22.617F, -0.26F, -0.064F, -22.617F, -0.064F, -1F, -0.055F, -0.064F, -1F, 0F, -0.803F, -0.26F, -22.562F, -0.803F, -0.26F, -22.562F, -1F, -0.804F, 0F, -1F, -0.804F); // Rib
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(15.248F, -2.946F, -0.7F, 30, 1, 1, 0F, -0.055F, -0.196F, 0F, -22.617F, -0.196F, 0F, -22.617F, 0F, -0.936F, -0.055F, 0F, -0.936F, 0F, -0.74F, -0.196F, -22.562F, -0.74F, -0.196F, -22.562F, -0.936F, -0.74F, 0F, -0.936F, -0.74F); // Rib
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(15.248F, -3.26F, -0.496F, 30, 1, 1, 0F, -0.055F, -0.122F, 0F, -22.617F, -0.122F, 0F, -22.617F, 0F, -0.833F, -0.055F, 0F, -0.833F, 0F, -0.711F, -0.121F, -22.562F, -0.711F, -0.121F, -22.562F, -0.833F, -0.712F, 0F, -0.833F, -0.712F); // Rib
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(15.055F, -3.361F, -0.534F, 2, 2, 5, 0F, 0F, 0F, -0.338F, -1.724F, 0F, -0.338F, -1.724F, 0F, -4.27F, 0F, 0F, -4.27F, 0F, -1.804F, 0F, -1.724F, -1.804F, 0F, -1.724F, -1.804F, -3.932F, 0F, -1.804F, -3.932F); // Barrel collar
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(15.055F, -3.165F, -0.73F, 2, 2, 6, 0F, 0F, 0F, -0.196F, -1.724F, 0F, -0.196F, -1.724F, 0F, -4.736F, 0F, 0F, -4.736F, 0F, -1.661F, 0F, -1.724F, -1.661F, 0F, -1.724F, -1.661F, -4.54F, 0F, -1.661F, -4.54F); // Barrel collar
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(15.055F, -2.826F, -0.73F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -4.54F, 0F, 0F, -4.54F, 0F, -1.609F, 0F, -1.724F, -1.609F, 0F, -1.724F, -1.609F, -4.54F, 0F, -1.609F, -4.54F); // Barrel collar
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(15.055F, -2.435F, -0.73F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -4.54F, 0F, 0F, -4.54F, 0F, -1.661F, -0.196F, -1.724F, -1.661F, -0.196F, -1.724F, -1.661F, -4.736F, 0F, -1.661F, -4.736F); // Barrel collar
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(15.055F, -2.096F, -0.534F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -3.932F, 0F, 0F, -3.932F, 0F, -1.805F, -0.338F, -1.724F, -1.805F, -0.338F, -1.724F, -1.805F, -4.27F, 0F, -1.805F, -4.27F); // Barrel collar
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(15.771F, -3.829F, -0.262F, 28, 1, 3, 0F, 0F, 0F, -0.055F, -21.113F, 0F, -0.055F, -21.113F, 0F, -2.531F, 0F, 0F, -2.531F, 0F, -0.931F, 0F, -21.113F, -0.931F, 0F, -21.113F, -0.931F, -2.476F, 0F, -0.931F, -2.476F); // Top rail
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(15.771F, -3.76F, -0.262F, 28, 2, 3, 0F, 0F, 0F, 0F, -21.113F, 0F, 0F, -21.113F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -1.601F, 0F, -21.113F, -1.601F, 0F, -21.113F, -1.601F, -2.476F, 0F, -1.601F, -2.476F); // Top rail
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(15.771F, -3.361F, -0.262F, 28, 1, 3, 0F, 0F, 0F, 0F, -21.113F, 0F, 0F, -21.113F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -0.931F, -0.055F, -21.113F, -0.931F, -0.055F, -21.113F, -0.931F, -2.531F, 0F, -0.931F, -2.531F); // Top rail
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(23.416F, -4.229F, -0.331F, 1, 1, 3, 0F, 0F, -0.055F, 0F, -1F, 0F, -0.044F, -1F, 0F, -2.382F, 0F, -0.055F, -2.338F, -0.11F, -0.848F, 0F, -0.89F, -0.903F, -0.044F, -0.89F, -0.903F, -2.382F, -0.11F, -0.848F, -2.338F); // Front rail
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(23.416F, -4.174F, -0.331F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.89F, -0.097F, 0F, -0.89F, -0.097F, -2.338F, 0F, 0F, -2.338F, 0F, -1.697F, 0F, -0.89F, -1.793F, 0F, -0.89F, -1.793F, -2.338F, 0F, -1.697F, -2.338F); // Front rail
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(23.416F, -3.967F, -0.331F, 1, 1, 3, 0F, -0.11F, 0F, 0F, -0.89F, -0.055F, -0.044F, -0.89F, -0.055F, -2.382F, -0.11F, 0F, -2.338F, 0F, -0.904F, 0F, -1F, -0.848F, -0.044F, -1F, -0.848F, -2.382F, 0F, -0.904F, -2.338F); // Front rail
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(21.556F, -4.229F, -0.331F, 8, 1, 3, 0F, 0F, 0F, -0.044F, -6.14F, 0F, -0.044F, -6.14F, 0F, -2.382F, 0F, 0F, -2.382F, 0F, -0.945F, 0F, -6.14F, -0.945F, 0F, -6.14F, -0.945F, -2.338F, 0F, -0.945F, -2.338F); // Front rail
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(21.556F, -4.174F, -0.331F, 8, 2, 3, 0F, 0F, 0F, 0F, -6.14F, 0F, 0F, -6.14F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -1.697F, 0F, -6.14F, -1.697F, 0F, -6.14F, -1.697F, -2.338F, 0F, -1.697F, -2.338F); // Front rail
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(21.556F, -3.871F, -0.331F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.14F, 0F, 0F, -6.14F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.944F, -0.044F, -6.14F, -0.944F, -0.044F, -6.14F, -0.944F, -2.382F, 0F, -0.944F, -2.382F); // Front rail
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(20.289F, -4.284F, -0.344F, 6, 1, 3, 0F, 0F, 0F, -0.055F, -4.733F, 0F, -0.055F, -4.733F, 0F, -2.367F, 0F, 0F, -2.367F, 0F, -0.931F, 0F, -4.733F, -0.931F, 0F, -4.733F, -0.931F, -2.312F, 0F, -0.931F, -2.312F); // Front rail
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(20.289F, -4.215F, -0.344F, 6, 3, 3, 0F, 0F, 0F, 0F, -4.733F, 0F, 0F, -4.733F, 0F, -2.312F, 0F, 0F, -2.312F, 0F, -2.297F, 0F, -4.733F, -2.297F, 0F, -4.733F, -2.297F, -2.312F, 0F, -2.297F, -2.312F); // Front rail
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(20.289F, -3.512F, -0.344F, 6, 1, 3, 0F, 0F, 0F, 0F, -4.733F, 0F, 0F, -4.733F, 0F, -2.312F, 0F, 0F, -2.312F, 0F, -0.932F, -0.055F, -4.733F, -0.932F, -0.055F, -4.733F, -0.932F, -2.367F, 0F, -0.932F, -2.367F); // Front rail
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(19.835F, -4.284F, -0.344F, 1, 3, 3, 0F, -0.454F, 0F, -0.055F, -0.546F, -0.069F, 0F, -0.546F, -0.069F, -2.312F, -0.454F, 0F, -2.367F, 0F, -2.724F, -0.055F, -1F, -2.655F, 0F, -1F, -2.655F, -2.312F, 0F, -2.724F, -2.367F); // Front rail
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(19.835F, -4.215F, -0.344F, 3, 3, 3, 0F, 0F, -0.276F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -2.312F, 0F, -0.276F, -2.312F, 0F, -2.297F, 0F, -2.546F, -2.297F, 0F, -2.546F, -2.297F, -2.312F, 0F, -2.297F, -2.312F); // Front rail
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(19.835F, -3.512F, -0.344F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.546F, 0F, 0F, -1.546F, 0F, -2.312F, 0F, 0F, -2.312F, 0F, -0.932F, -0.055F, -1.546F, -0.932F, -0.055F, -1.546F, -0.932F, -2.367F, 0F, -0.932F, -2.367F); // Front rail
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(19.725F, -4.008F, -0.344F, 1, 1, 3, 0F, -0.11F, 0F, -0.055F, -0.89F, -0.069F, 0F, -0.89F, -0.069F, -2.312F, -0.11F, 0F, -2.367F, 0F, -0.821F, -0.055F, -1F, -0.752F, 0F, -1F, -0.752F, -2.312F, 0F, -0.821F, -2.367F); // Front rail
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(19.725F, -3.939F, -0.344F, 1, 2, 3, 0F, 0F, -0.179F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -2.312F, 0F, -0.179F, -2.312F, 0F, -1.573F, 0F, -0.89F, -1.573F, 0F, -0.89F, -1.573F, -2.312F, 0F, -1.573F, -2.312F); // Front rail
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(19.725F, -3.512F, -0.344F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -2.312F, 0F, 0F, -2.312F, 0F, -0.932F, -0.055F, -0.89F, -0.932F, -0.055F, -0.89F, -0.932F, -2.367F, 0F, -0.932F, -2.367F); // Front rail
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(23.196F, -4.187F, -0.372F, 2, 1, 3, 0F, -0.088F, 0F, 0F, -1.786F, 0F, 0F, -1.786F, 0F, -2.256F, -0.088F, 0F, -2.256F, 0F, -0.912F, 0F, -1.697F, -0.912F, 0F, -1.697F, -0.912F, -2.256F, 0F, -0.912F, -2.256F); // Screw
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(23.196F, -4.099F, -0.372F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -2.256F, 0F, 0F, -2.256F, 0F, -0.874F, 0F, -1.697F, -0.874F, 0F, -1.697F, -0.874F, -2.256F, 0F, -0.874F, -2.256F); // Screw
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(23.196F, -3.973F, -0.372F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -2.256F, 0F, 0F, -2.256F, -0.088F, -0.911F, 0F, -1.786F, -0.911F, 0F, -1.786F, -0.911F, -2.256F, -0.088F, -0.911F, -2.256F); // Screw
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(15.055F, -3.939F, -0.468F, 4, 1, 4, 0F, 0F, 0F, -0.066F, -3.146F, 0F, -0.066F, -3.146F, 0F, -3.13F, 0F, 0F, -3.13F, 0F, -0.918F, 0F, -3.146F, -0.918F, 0F, -3.146F, -0.918F, -3.064F, 0F, -0.918F, -3.064F); // Receiver
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(15.055F, -3.857F, -0.468F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -3.064F, 0F, 0F, -3.064F, 0F, -1.518F, 0F, -3.146F, -1.518F, 0F, -3.146F, -1.518F, -3.064F, 0F, -1.518F, -3.064F); // Receiver
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(15.055F, -3.375F, -0.468F, 4, 1, 4, 0F, 0F, 0F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -3.064F, 0F, 0F, -3.064F, 0F, -0.897F, -0.066F, -3.146F, -0.897F, -0.066F, -3.146F, -0.897F, -3.13F, 0F, -0.897F, -3.13F); // Receiver
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(14.835F, -3.912F, -0.634F, 1, 1, 6, 0F, 0F, 0F, -0.1F, -0.752F, 0F, -0.1F, -0.752F, 0F, -4.832F, 0F, 0F, -4.832F, 0F, -0.876F, 0F, -0.752F, -0.876F, 0F, -0.752F, -0.876F, -4.732F, 0F, -0.876F, -4.732F); // Receiver
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(14.835F, -3.788F, -0.634F, 2, 9, 6, 0F, 0F, 0F, 0F, -1.752F, 0F, 0F, -1.752F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -6.81F, 0F, -1.752F, -7.03F, 0F, -1.752F, -7.03F, -4.732F, 0F, -6.81F, -4.732F); // Receiver
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(14.835F, -1.818F, -0.634F, 1, 2, 6, 0F, -0.248F, 0F, 0F, -0.752F, -0.124F, -0.1F, -0.752F, -0.124F, -4.832F, -0.248F, 0F, -4.732F, 0F, -1.78F, 0F, -1F, -1.656F, -0.1F, -1F, -1.656F, -4.832F, 0F, -1.78F, -4.732F); // Receiver
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(8.719F, -3.912F, -0.634F, 25, 1, 6, 0F, 0F, -0.097F, -0.1F, -18.884F, 0F, -0.1F, -18.884F, 0F, -4.832F, 0F, -0.097F, -4.832F, 0F, -0.779F, 0F, -18.884F, -0.876F, 0F, -18.884F, -0.876F, -4.732F, 0F, -0.779F, -4.732F); // Receiver
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(8.719F, -3.788F, -0.634F, 25, 9, 6, 0F, 0F, -0.097F, 0F, -18.884F, 0F, 0F, -18.884F, 0F, -4.732F, 0F, -0.097F, -4.732F, 0F, -6.81F, 0F, -18.884F, -6.81F, 0F, -18.884F, -6.81F, -4.732F, 0F, -6.81F, -4.732F); // Receiver
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(8.719F, -1.598F, -0.634F, 25, 1, 6, 0F, 0F, 0F, 0F, -18.884F, 0F, 0F, -18.884F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -0.876F, -0.1F, -18.884F, -0.876F, -0.1F, -18.884F, -0.876F, -4.832F, 0F, -0.876F, -4.832F); // Receiver
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(10.468F, -4.972F, -0.399F, 1, 10, 4, 0F, 0F, -0.096F, 0F, -1F, 0F, -0.077F, -1F, 0F, -3.279F, 0F, -0.096F, -3.202F, -2.025F, -8.761F, 0F, 1.025F, -8.857F, -0.077F, 1.025F, -8.857F, -3.279F, -2.025F, -8.761F, -3.202F); // Carry hump
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(10.468F, -4.876F, -0.399F, 10, 5, 4, 0F, 0F, 0F, 0F, -7.975F, -1.143F, 0F, -7.975F, -1.143F, -3.202F, 0F, 0F, -3.202F, 0F, -3.843F, 0F, -7.975F, -3.843F, 0F, -7.975F, -3.843F, -3.202F, 0F, -3.843F, -3.202F); // Carry hump
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(10.468F, -3.719F, -0.399F, 9, 1, 4, 0F, 0F, 0F, 0F, -6.975F, 0F, 0F, -6.975F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -0.904F, -0.077F, -6.975F, -0.904F, -0.077F, -6.975F, -0.904F, -3.279F, 0F, -0.904F, -3.279F); // Carry hump
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(9.89F, -4.972F, -0.399F, 3, 1, 4, 0F, 0F, 0F, -0.077F, -2.422F, 0F, -0.077F, -2.422F, 0F, -3.279F, 0F, 0F, -3.279F, 0F, -0.904F, 0F, -2.422F, -0.904F, 0F, -2.422F, -0.904F, -3.202F, 0F, -0.904F, -3.202F); // Carry hump
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(9.89F, -4.876F, -0.399F, 3, 5, 4, 0F, 0F, 0F, 0F, -2.422F, 0F, 0F, -2.422F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -3.843F, 0F, -2.422F, -3.843F, 0F, -2.422F, -3.843F, -3.202F, 0F, -3.843F, -3.202F); // Carry hump
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(9.89F, -3.719F, -0.399F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.422F, 0F, 0F, -2.422F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -0.904F, -0.077F, -2.422F, -0.904F, -0.077F, -2.422F, -0.904F, -3.279F, 0F, -0.904F, -3.279F); // Carry hump
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(8.678F, -4.972F, -0.399F, 1, 7, 4, 0F, -1.212F, 0F, -0.077F, 0.212F, -0.096F, 0F, 0.212F, -0.096F, -3.202F, -1.212F, 0F, -3.279F, 0F, -6.064F, -0.077F, -1F, -5.967F, 0F, -1F, -5.967F, -3.202F, 0F, -6.064F, -3.279F); // Carry hump
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(8.678F, -4.876F, -0.399F, 7, 5, 4, 0F, 0F, -0.937F, 0F, -5.788F, 0F, 0F, -5.788F, 0F, -3.202F, 0F, -0.937F, -3.202F, 0F, -3.609F, 0F, -5.788F, -3.843F, 0F, -5.788F, -3.843F, -3.202F, 0F, -3.609F, -3.202F); // Carry hump
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(8.678F, -3.719F, -0.399F, 1, 5, 4, 0F, -1.212F, 0F, 0F, 0.212F, -0.096F, -0.077F, 0.212F, -0.096F, -3.279F, -1.212F, 0F, -3.202F, 0F, -4.766F, 0F, -1F, -4.669F, -0.077F, -1F, -4.669F, -3.279F, 0F, -4.766F, -3.202F); // Carry hump
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(8.636F, -4.036F, -0.399F, 1, 1, 4, 0F, -0.042F, 0F, -0.077F, -0.958F, -0.097F, 0F, -0.958F, -0.097F, -3.202F, -0.042F, 0F, -3.279F, 0F, -0.779F, -0.077F, -1F, -0.683F, 0F, -1F, -0.683F, -3.202F, 0F, -0.779F, -3.279F); // Carry hump
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(8.636F, -3.939F, -0.399F, 1, 2, 4, 0F, 0F, -0.22F, 0F, -0.958F, 0F, 0F, -0.958F, 0F, -3.202F, 0F, -0.22F, -3.202F, 0F, -1.546F, 0F, -0.958F, -1.546F, 0F, -0.958F, -1.546F, -3.202F, 0F, -1.546F, -3.202F); // Carry hump
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(8.636F, -3.485F, -0.399F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.958F, 0F, 0F, -0.958F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -0.903F, -0.077F, -0.958F, -0.903F, -0.077F, -0.958F, -0.903F, -3.279F, 0F, -0.903F, -3.279F); // Carry hump
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(8.196F, -3.815F, -0.399F, 1, 3, 4, 0F, -0.44F, 0F, -0.077F, -0.56F, -0.096F, 0F, -0.56F, -0.096F, -3.202F, -0.44F, 0F, -3.279F, 0F, -2.697F, -0.077F, -1F, -2.601F, 0F, -1F, -2.601F, -3.202F, 0F, -2.697F, -3.279F); // Carry hump
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(8.196F, -3.719F, -0.399F, 1, 3, 4, 0F, -0.44F, 0F, 0F, -0.56F, -0.234F, 0F, -0.56F, -0.234F, -3.202F, -0.44F, 0F, -3.202F, 0F, -2.697F, 0F, -1F, -2.532F, 0F, -1F, -2.532F, -3.202F, 0F, -2.697F, -3.202F); // Carry hump
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(8.196F, -3.485F, -0.399F, 1, 2, 4, 0F, -0.44F, 0F, 0F, -0.56F, -0.097F, -0.077F, -0.56F, -0.097F, -3.279F, -0.44F, 0F, -3.202F, 0F, -1.766F, 0F, -1F, -1.669F, -0.077F, -1F, -1.669F, -3.279F, 0F, -1.766F, -3.202F); // Carry hump
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(7.955F, -3.512F, -0.399F, 1, 2, 4, 0F, -0.241F, 0F, -0.077F, -0.759F, -0.096F, 0F, -0.759F, -0.096F, -3.202F, -0.241F, 0F, -3.279F, 0F, -1.67F, -0.077F, -1F, -1.573F, 0F, -1F, -1.573F, -3.202F, 0F, -1.67F, -3.279F); // Carry hump
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(7.975F, -3.416F, -0.399F, 1, 2, 4, 0F, -0.221F, 0F, 0F, -0.779F, -0.165F, 0F, -0.779F, -0.165F, -3.202F, -0.221F, 0F, -3.202F, 0F, -1.669F, 0F, -1F, -1.807F, 0F, -1F, -1.807F, -3.202F, 0F, -1.669F, -3.202F); // Carry hump
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(7.928F, -3.251F, -0.399F, 1, 1, 4, 0F, 0F, -0.028F, 0F, -0.732F, 0F, 0F, -0.732F, 0F, -3.202F, 0F, -0.028F, -3.202F, 0F, -0.876F, -0.077F, -0.732F, -0.903F, -0.077F, -0.732F, -0.903F, -3.279F, 0F, -0.876F, -3.279F); // Carry hump
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(9.959F, -4.945F, -0.455F, 3, 1, 4, 0F, -0.153F, 0F, 0F, -2.63F, 0F, 0F, -2.63F, 0F, -3.09F, -0.153F, 0F, -3.09F, 0F, -0.847F, 0F, -2.477F, -0.847F, 0F, -2.477F, -0.847F, -3.09F, 0F, -0.847F, -3.09F); // Sight pivot
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(9.959F, -4.792F, -0.455F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.477F, 0F, 0F, -2.477F, 0F, -3.09F, 0F, 0F, -3.09F, 0F, -0.783F, 0F, -2.477F, -0.783F, 0F, -2.477F, -0.783F, -3.09F, 0F, -0.783F, -3.09F); // Sight pivot
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(9.959F, -4.575F, -0.455F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.477F, 0F, 0F, -2.477F, 0F, -3.09F, 0F, 0F, -3.09F, -0.153F, -0.846F, 0F, -2.63F, -0.846F, 0F, -2.63F, -0.846F, -3.09F, -0.153F, -0.846F, -3.09F); // Sight pivot
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(10.096F, -4.807F, -0.51F, 1, 1, 5, 0F, -0.073F, 0F, 0F, -0.824F, 0F, 0F, -0.824F, 0F, -3.98F, -0.073F, 0F, -3.98F, 0F, -0.928F, 0F, -0.752F, -0.928F, 0F, -0.752F, -0.928F, -3.98F, 0F, -0.928F, -3.98F); // Sight pivot
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(10.096F, -4.735F, -0.51F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.897F, 0F, -0.752F, -0.897F, 0F, -0.752F, -0.897F, -3.98F, 0F, -0.897F, -3.98F); // Sight pivot
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(10.096F, -4.632F, -0.51F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.98F, 0F, 0F, -3.98F, -0.073F, -0.927F, 0F, -0.824F, -0.927F, 0F, -0.824F, -0.927F, -3.98F, -0.073F, -0.927F, -3.98F); // Sight pivot
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(10.203F, -4.66F, 0.427F, 1, 4, 1, 0F, 0F, -0.063F, 0F, -0.91F, 0F, 0F, -0.91F, 0F, -0.931F, 0F, -0.063F, -0.931F, -0.564F, -3.124F, 0F, -0.345F, -3.187F, 0F, -0.345F, -3.187F, -0.931F, -0.564F, -3.124F, -0.931F); // Sight arm
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(10.203F, -4.66F, -0.496F, 1, 4, 1, 0F, 0F, -0.063F, 0F, -0.91F, 0F, 0F, -0.91F, 0F, -0.931F, 0F, -0.063F, -0.931F, -0.564F, -3.124F, 0F, -0.345F, -3.187F, 0F, -0.345F, -3.187F, -0.931F, -0.564F, -3.124F, -0.931F); // Sight arm
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(14.008F, -1.501F, -0.468F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.821F, 0F, 0F, -1.821F, 0F, -3.064F, 0F, 0F, -3.064F, 0F, -1.628F, 0F, -1.821F, -1.945F, 0F, -1.821F, -1.945F, -3.064F, 0F, -1.628F, -3.064F); // Fore grip
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(12.328F, -1.501F, -0.468F, 7, 2, 4, 0F, 0F, 0F, 0F, -5.32F, 0F, 0F, -5.32F, 0F, -3.064F, 0F, 0F, -3.064F, 0F, -1.628F, 0F, -5.32F, -1.628F, 0F, -5.32F, -1.628F, -3.064F, 0F, -1.628F, -3.064F); // Fore grip
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(12.231F, -1.501F, -0.468F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.903F, 0F, 0F, -1.903F, 0F, -3.064F, 0F, 0F, -3.064F, 0F, -1.945F, 0F, -1.903F, -1.628F, 0F, -1.903F, -1.628F, -3.064F, 0F, -1.945F, -3.064F); // Fore grip
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(13.361F, -1.722F, -0.675F, 3, 5, 6, 0F, 0F, 0F, 0F, -2.546F, 0F, 0F, -2.546F, 0F, -4.65F, 0F, 0F, -4.65F, 0F, -3.98F, 0F, -2.546F, -4.421F, 0F, -2.546F, -4.421F, -4.65F, 0F, -3.98F, -4.65F); // Fore grip
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(12.906F, -1.722F, -0.675F, 3, 5, 6, 0F, 0F, 0F, 0F, -2.545F, 0F, 0F, -2.545F, 0F, -4.65F, 0F, 0F, -4.65F, 0F, -4.421F, 0F, -2.545F, -3.98F, 0F, -2.545F, -3.98F, -4.65F, 0F, -4.421F, -4.65F); // Fore grip
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(5.193F, -3.168F, -0.373F, 15, 2, 3, 0F, 0F, 0F, -0.236F, -11.419F, 0F, -0.236F, -11.419F, 0F, -2.49F, 0F, 0F, -2.49F, 0F, -1.863F, 0F, -11.419F, -1.863F, 0F, -11.419F, -1.863F, -2.254F, 0F, -1.863F, -2.254F); // Receiver tube
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(5.193F, -3.031F, -0.51F, 15, 2, 5, 0F, 0F, 0F, -0.137F, -11.419F, 0F, -0.137F, -11.419F, 0F, -4.117F, 0F, 0F, -4.117F, 0F, -1.764F, 0F, -11.419F, -1.764F, 0F, -11.419F, -1.764F, -3.98F, 0F, -1.764F, -3.98F); // Receiver tube
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(5.193F, -2.795F, -0.51F, 15, 2, 5, 0F, 0F, 0F, 0F, -11.419F, 0F, 0F, -11.419F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -1.727F, 0F, -11.419F, -1.727F, 0F, -11.419F, -1.727F, -3.98F, 0F, -1.727F, -3.98F); // Receiver tube
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(5.193F, -2.522F, -0.51F, 15, 2, 5, 0F, 0F, 0F, 0F, -11.419F, 0F, 0F, -11.419F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -1.763F, -0.137F, -11.419F, -1.763F, -0.137F, -11.419F, -1.763F, -4.117F, 0F, -1.763F, -4.117F); // Receiver tube
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(5.193F, -2.285F, -0.373F, 15, 2, 3, 0F, 0F, 0F, 0F, -11.419F, 0F, 0F, -11.419F, 0F, -2.254F, 0F, 0F, -2.254F, 0F, -1.864F, -0.236F, -11.419F, -1.864F, -0.236F, -11.419F, -1.864F, -2.49F, 0F, -1.864F, -2.49F); // Receiver tube
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(4.118F, -3.264F, -0.464F, 5, 2, 4, 0F, 0F, 0F, -0.294F, -3.843F, 0F, -0.294F, -3.843F, 0F, -3.366F, 0F, 0F, -3.366F, 0F, -1.831F, 0F, -3.843F, -1.831F, 0F, -3.843F, -1.831F, -3.072F, 0F, -1.831F, -3.072F); // Tube collar
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(4.118F, -3.095F, -0.634F, 5, 2, 6, 0F, 0F, 0F, -0.17F, -3.843F, 0F, -0.17F, -3.843F, 0F, -4.902F, 0F, 0F, -4.902F, 0F, -1.706F, 0F, -3.843F, -1.706F, 0F, -3.843F, -1.706F, -4.732F, 0F, -1.706F, -4.732F); // Tube collar
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(4.118F, -2.801F, -0.634F, 5, 2, 6, 0F, 0F, 0F, 0F, -3.843F, 0F, 0F, -3.843F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -1.66F, 0F, -3.843F, -1.66F, 0F, -3.843F, -1.66F, -4.732F, 0F, -1.66F, -4.732F); // Tube collar
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(4.118F, -2.461F, -0.634F, 5, 2, 6, 0F, 0F, 0F, 0F, -3.843F, 0F, 0F, -3.843F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -1.706F, -0.17F, -3.843F, -1.706F, -0.17F, -3.843F, -1.706F, -4.902F, 0F, -1.706F, -4.902F); // Tube collar
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(4.118F, -2.167F, -0.464F, 5, 2, 4, 0F, 0F, 0F, 0F, -3.843F, 0F, 0F, -3.843F, 0F, -3.072F, 0F, 0F, -3.072F, 0F, -1.83F, -0.294F, -3.843F, -1.83F, -0.294F, -3.843F, -1.83F, -3.366F, 0F, -1.83F, -3.366F); // Tube collar
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(5.496F, -2.19F, -0.523F, 14, 1, 5, 0F, 0F, 0F, -0.077F, -10.722F, 0F, -0.077F, -10.722F, 0F, -4.031F, 0F, 0F, -4.031F, 0F, -0.904F, 0F, -10.722F, -0.904F, 0F, -10.722F, -0.904F, -3.954F, 0F, -0.904F, -3.954F); // Lower shell
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(5.496F, -2.094F, -0.523F, 14, 3, 5, 0F, 0F, 0F, 0F, -10.722F, 0F, 0F, -10.722F, 0F, -3.954F, 0F, 0F, -3.954F, 0F, -2.476F, 0F, -10.722F, -2.476F, 0F, -10.722F, -2.476F, -3.954F, 0F, -2.476F, -3.954F); // Lower shell
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(5.496F, -1.57F, -0.523F, 14, 1, 5, 0F, 0F, 0F, 0F, -10.722F, 0F, 0F, -10.722F, 0F, -3.954F, 0F, 0F, -3.954F, 0F, -0.904F, -0.077F, -10.722F, -0.904F, -0.077F, -10.722F, -0.904F, -4.031F, 0F, -0.904F, -4.031F); // Lower shell
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(5.22F, -2.19F, -0.523F, 2, 1, 5, 0F, 0F, -0.055F, -0.077F, -1.724F, 0F, -0.077F, -1.724F, 0F, -4.031F, 0F, -0.055F, -4.031F, 0F, -0.849F, 0F, -1.724F, -0.904F, 0F, -1.724F, -0.904F, -3.954F, 0F, -0.849F, -3.954F); // Lower shell
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(5.22F, -2.094F, -0.523F, 2, 3, 5, 0F, 0F, -0.055F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -3.954F, 0F, -0.055F, -3.954F, 0F, -2.724F, 0F, -1.724F, -2.476F, 0F, -1.724F, -2.476F, -3.954F, 0F, -2.724F, -3.954F); // Lower shell
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(5.22F, -1.818F, -0.523F, 1, 2, 5, 0F, 0F, -0.096F, -0.077F, -1F, 0F, 0F, -1F, 0F, -3.954F, 0F, -0.096F, -4.031F, -0.276F, -1.656F, -0.077F, -0.724F, -1.752F, 0F, -0.724F, -1.752F, -3.954F, -0.276F, -1.656F, -4.031F); // Lower shell
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(5.145F, -2.135F, -0.523F, 1, 1, 5, 0F, 0F, 0F, -0.077F, -0.925F, 0F, -0.077F, -0.925F, 0F, -4.031F, 0F, 0F, -4.031F, 0F, -0.904F, 0F, -0.925F, -0.904F, 0F, -0.925F, -0.904F, -3.954F, 0F, -0.904F, -3.954F); // Lower shell
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(5.118F, -2.121F, -0.523F, 1, 2, 5, 0F, 0F, 0F, 0F, -1F, -0.082F, 0F, -1F, -0.082F, -3.954F, 0F, 0F, -3.954F, -0.102F, -1.697F, 0F, -0.898F, -1.918F, 0F, -0.898F, -1.918F, -3.954F, -0.102F, -1.697F, -3.954F); // Lower shell
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(5.165F, -2.121F, -0.523F, 1, 2, 5, 0F, 0F, -0.096F, -0.077F, -1F, 0F, 0F, -1F, 0F, -3.954F, 0F, -0.096F, -4.031F, -0.055F, -1.601F, -0.077F, -0.945F, -1.697F, 0F, -0.945F, -1.697F, -3.954F, -0.055F, -1.601F, -4.031F); // Lower shell
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(8.664F, -3.361F, -0.647F, 2, 3, 6, 0F, 0F, 0F, 0F, -1.738F, -0.152F, 0F, -1.738F, -0.152F, -4.706F, 0F, 0F, -4.706F, 0F, -2.49F, 0F, -1.738F, -2.628F, 0F, -1.738F, -2.628F, -4.706F, 0F, -2.49F, -4.706F); // Selector
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(8.306F, -3.416F, -0.647F, 2, 3, 6, 0F, 0F, 0F, 0F, -1.642F, -0.055F, 0F, -1.642F, -0.055F, -4.706F, 0F, 0F, -4.706F, 0F, -2.38F, 0F, -1.642F, -2.435F, 0F, -1.642F, -2.435F, -4.706F, 0F, -2.38F, -4.706F); // Selector
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(8.058F, -3.416F, -0.647F, 2, 3, 6, 0F, 0F, -0.179F, 0F, -1.752F, 0F, 0F, -1.752F, 0F, -4.706F, 0F, -0.179F, -4.706F, 0F, -2.49F, 0F, -1.752F, -2.38F, 0F, -1.752F, -2.38F, -4.706F, 0F, -2.49F, -4.706F); // Selector
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(7.948F, -3.237F, -0.647F, 1, 2, 6, 0F, 0F, -0.138F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -4.706F, 0F, -0.138F, -4.706F, 0F, -1.807F, 0F, -0.89F, -1.669F, 0F, -0.89F, -1.669F, -4.706F, 0F, -1.807F, -4.706F); // Selector
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(7.7F, -2.755F, -0.592F, 1, 1, 5, 0F, -0.064F, 0F, 0F, -0.844F, 0F, 0F, -0.844F, 0F, -3.816F, -0.064F, 0F, -3.816F, 0F, -0.935F, 0F, -0.78F, -0.935F, 0F, -0.78F, -0.935F, -3.816F, 0F, -0.935F, -3.816F); // Stud
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(7.7F, -2.69F, -0.592F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.78F, 0F, 0F, -0.78F, 0F, -3.816F, 0F, 0F, -3.816F, 0F, -0.909F, 0F, -0.78F, -0.909F, 0F, -0.78F, -0.909F, -3.816F, 0F, -0.909F, -3.816F); // Stud
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(7.7F, -2.599F, -0.592F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.78F, 0F, 0F, -0.78F, 0F, -3.816F, 0F, 0F, -3.816F, -0.064F, -0.935F, 0F, -0.844F, -0.935F, 0F, -0.844F, -0.935F, -3.816F, -0.064F, -0.935F, -3.816F); // Stud
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(7.948F, -2.548F, -0.592F, 1, 1, 5, 0F, -0.064F, 0F, 0F, -0.845F, 0F, 0F, -0.845F, 0F, -3.816F, -0.064F, 0F, -3.816F, 0F, -0.936F, 0F, -0.78F, -0.936F, 0F, -0.78F, -0.936F, -3.816F, 0F, -0.936F, -3.816F); // Stud
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(7.948F, -2.484F, -0.592F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.78F, 0F, 0F, -0.78F, 0F, -3.816F, 0F, 0F, -3.816F, 0F, -0.908F, 0F, -0.78F, -0.908F, 0F, -0.78F, -0.908F, -3.816F, 0F, -0.908F, -3.816F); // Stud
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(7.948F, -2.392F, -0.592F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.78F, 0F, 0F, -0.78F, 0F, -3.816F, 0F, 0F, -3.816F, -0.064F, -0.936F, 0F, -0.845F, -0.936F, 0F, -0.845F, -0.936F, -3.816F, -0.064F, -0.936F, -3.816F); // Stud
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(7.094F, -2.727F, -0.592F, 2, 1, 5, 0F, -0.08F, 0F, 0F, -1.806F, 0F, 0F, -1.806F, 0F, -3.816F, -0.08F, 0F, -3.816F, 0F, -0.92F, 0F, -1.725F, -0.92F, 0F, -1.725F, -0.92F, -3.816F, 0F, -0.92F, -3.816F); // Stud
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(7.094F, -2.647F, -0.592F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.816F, 0F, 0F, -3.816F, 0F, -0.885F, 0F, -1.725F, -0.885F, 0F, -1.725F, -0.885F, -3.816F, 0F, -0.885F, -3.816F); // Stud
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(7.094F, -2.532F, -0.592F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.816F, 0F, 0F, -3.816F, -0.08F, -0.92F, 0F, -1.806F, -0.92F, 0F, -1.806F, -0.92F, -3.816F, -0.08F, -0.92F, -3.816F); // Stud
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(6.446F, -2.7F, -0.551F, 1, 1, 5, 0F, -0.057F, 0F, 0F, -0.863F, 0F, 0F, -0.863F, 0F, -3.898F, -0.057F, 0F, -3.898F, 0F, -0.943F, 0F, -0.807F, -0.943F, 0F, -0.807F, -0.943F, -3.898F, 0F, -0.943F, -3.898F); // Stud
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(6.446F, -2.643F, -0.551F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.807F, 0F, 0F, -0.807F, 0F, -3.898F, 0F, 0F, -3.898F, 0F, -0.92F, 0F, -0.807F, -0.92F, 0F, -0.807F, -0.92F, -3.898F, 0F, -0.92F, -3.898F); // Stud
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(6.446F, -2.563F, -0.551F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.807F, 0F, 0F, -0.807F, 0F, -3.898F, 0F, 0F, -3.898F, -0.057F, -0.944F, 0F, -0.863F, -0.944F, 0F, -0.863F, -0.944F, -3.898F, -0.057F, -0.944F, -3.898F); // Stud
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(7.204F, -2.975F, -0.544F, 2, 3, 5, 0F, 0F, 0F, 0F, -1.697F, -0.206F, 0F, -1.697F, -0.206F, -3.912F, 0F, 0F, -3.912F, 0F, -2.27F, 0F, -1.697F, -2.353F, 0F, -1.697F, -2.353F, -3.912F, 0F, -2.27F, -3.912F); // Stud plate
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(6.983F, -2.975F, -0.544F, 1, 3, 5, 0F, 0F, -0.041F, 0F, -0.779F, 0F, 0F, -0.779F, 0F, -3.912F, 0F, -0.041F, -3.912F, 0F, -2.353F, 0F, -0.779F, -2.27F, 0F, -0.779F, -2.27F, -3.912F, 0F, -2.353F, -3.912F); // Stud plate
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(6.873F, -2.934F, -0.544F, 2, 3, 5, 0F, 0F, -0.248F, 0F, -1.89F, 0F, 0F, -1.89F, 0F, -3.912F, 0F, -0.248F, -3.912F, 0F, -2.504F, 0F, -1.89F, -2.394F, 0F, -1.89F, -2.394F, -3.912F, 0F, -2.504F, -3.912F); // Stud plate
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(10.179F, -1.639F, -0.427F, 1, 7, 4, 0F, 0F, 0F, 0F, -0.89F, -0.055F, 0F, -0.89F, -0.055F, -3.146F, 0F, 0F, -3.146F, 0F, -5.361F, 0F, -0.89F, -5.485F, 0F, -0.89F, -5.485F, -3.146F, 0F, -5.361F, -3.146F); // Canister clamp
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(9.931F, -1.639F, -0.427F, 1, 7, 4, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -5.361F, 0F, -0.752F, -5.361F, 0F, -0.752F, -5.361F, -3.146F, 0F, -5.361F, -3.146F); // Canister clamp
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(9.835F, -1.639F, -0.427F, 1, 7, 4, 0F, 0F, -0.055F, 0F, -0.904F, 0F, 0F, -0.904F, 0F, -3.146F, 0F, -0.055F, -3.146F, 0F, -5.485F, 0F, -0.904F, -5.361F, 0F, -0.904F, -5.361F, -3.146F, 0F, -5.485F, -3.146F); // Canister clamp
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(12.163F, -1.047F, -0.193F, 1, 1, 2, 0F, 0F, -0.069F, -0.142F, -0.835F, 0F, -0.113F, -0.835F, 0F, -1.727F, 0F, -0.069F, -1.756F, 0F, -0.858F, -0.069F, -0.835F, -0.887F, 0F, -0.835F, -0.887F, -1.614F, 0F, -0.858F, -1.683F); // Canister valve
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(12.163F, -0.934F, -0.193F, 1, 1, 2, 0F, 0F, -0.029F, -0.069F, -0.835F, 0F, 0F, -0.835F, 0F, -1.614F, 0F, -0.029F, -1.683F, 0F, -0.869F, -0.069F, -0.835F, -0.84F, 0F, -0.835F, -0.84F, -1.614F, 0F, -0.869F, -1.683F); // Canister valve
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(12.163F, -0.803F, -0.193F, 1, 1, 2, 0F, 0F, 0F, -0.069F, -0.835F, -0.029F, 0F, -0.835F, -0.029F, -1.614F, 0F, 0F, -1.683F, 0F, -0.927F, -0.142F, -0.835F, -0.858F, -0.113F, -0.835F, -0.858F, -1.727F, 0F, -0.927F, -1.756F); // Canister valve
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(11.818F, -1.047F, -0.193F, 2, 1, 2, 0F, 0F, 0F, -0.113F, -1.655F, -0.069F, -0.142F, -1.655F, -0.069F, -1.756F, 0F, 0F, -1.727F, 0F, -0.887F, 0F, -1.655F, -0.858F, -0.069F, -1.655F, -0.858F, -1.683F, 0F, -0.887F, -1.614F); // Canister valve
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(11.818F, -0.934F, -0.193F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.655F, -0.029F, -0.069F, -1.655F, -0.029F, -1.683F, 0F, 0F, -1.614F, 0F, -0.84F, 0F, -1.655F, -0.869F, -0.069F, -1.655F, -0.869F, -1.683F, 0F, -0.84F, -1.614F); // Canister valve
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(11.818F, -0.803F, -0.193F, 2, 1, 2, 0F, 0F, -0.029F, 0F, -1.655F, 0F, -0.069F, -1.655F, 0F, -1.683F, 0F, -0.029F, -1.614F, 0F, -0.858F, -0.113F, -1.655F, -0.927F, -0.142F, -1.655F, -0.927F, -1.756F, 0F, -0.858F, -1.727F); // Canister valve
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(10.606F, -1.212F, -0.444F, 5, 2, 4, 0F, 0F, 0F, -0.282F, -3.774F, 0F, -0.282F, -3.774F, 0F, -3.394F, 0F, 0F, -3.394F, 0F, -1.838F, 0F, -3.774F, -1.838F, 0F, -3.774F, -1.838F, -3.112F, 0F, -1.838F, -3.112F); // Gas canister
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(10.606F, -1.05F, -0.606F, 5, 2, 5, 0F, 0F, 0F, -0.162F, -3.774F, 0F, -0.162F, -3.774F, 0F, -3.95F, 0F, 0F, -3.95F, 0F, -1.718F, 0F, -3.774F, -1.718F, 0F, -3.774F, -1.718F, -3.788F, 0F, -1.718F, -3.788F); // Gas canister
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(10.606F, -0.768F, -0.606F, 5, 2, 5, 0F, 0F, 0F, 0F, -3.774F, 0F, 0F, -3.774F, 0F, -3.788F, 0F, 0F, -3.788F, 0F, -1.676F, 0F, -3.774F, -1.676F, 0F, -3.774F, -1.676F, -3.788F, 0F, -1.676F, -3.788F); // Gas canister
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(10.606F, -0.444F, -0.606F, 5, 2, 5, 0F, 0F, 0F, 0F, -3.774F, 0F, 0F, -3.774F, 0F, -3.788F, 0F, 0F, -3.788F, 0F, -1.718F, -0.162F, -3.774F, -1.718F, -0.162F, -3.774F, -1.718F, -3.95F, 0F, -1.718F, -3.95F); // Gas canister
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(10.606F, -0.162F, -0.444F, 5, 2, 4, 0F, 0F, 0F, 0F, -3.774F, 0F, 0F, -3.774F, 0F, -3.112F, 0F, 0F, -3.112F, 0F, -1.838F, -0.282F, -3.774F, -1.838F, -0.282F, -3.774F, -1.838F, -3.394F, 0F, -1.838F, -3.394F); // Gas canister
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(10.262F, -1.061F, -0.333F, 2, 1, 3, 0F, 0F, 0F, -0.211F, -1.656F, 0F, -0.211F, -1.656F, 0F, -2.545F, 0F, 0F, -2.545F, 0F, -0.878F, 0F, -1.656F, -0.878F, 0F, -1.656F, -0.878F, -2.334F, 0F, -0.878F, -2.334F); // Gas canister
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(10.262F, -0.939F, -0.455F, 2, 1, 4, 0F, 0F, 0F, -0.122F, -1.656F, 0F, -0.122F, -1.656F, 0F, -3.212F, 0F, 0F, -3.212F, 0F, -0.789F, 0F, -1.656F, -0.789F, 0F, -1.656F, -0.789F, -3.09F, 0F, -0.789F, -3.09F); // Gas canister
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(10.262F, -0.728F, -0.455F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.656F, 0F, 0F, -1.656F, 0F, -3.09F, 0F, 0F, -3.09F, 0F, -0.756F, 0F, -1.656F, -0.756F, 0F, -1.656F, -0.756F, -3.09F, 0F, -0.756F, -3.09F); // Gas canister
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(10.262F, -0.484F, -0.455F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.656F, 0F, 0F, -1.656F, 0F, -3.09F, 0F, 0F, -3.09F, 0F, -0.789F, -0.122F, -1.656F, -0.789F, -0.122F, -1.656F, -0.789F, -3.212F, 0F, -0.789F, -3.212F); // Gas canister
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(10.262F, -0.273F, -0.333F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.656F, 0F, 0F, -1.656F, 0F, -2.334F, 0F, 0F, -2.334F, 0F, -0.879F, -0.211F, -1.656F, -0.879F, -0.211F, -1.656F, -0.879F, -2.545F, 0F, -0.879F, -2.545F); // Gas canister
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(9.091F, -1.322F, -0.524F, 4, 2, 5, 0F, 0F, 0F, -0.332F, -3.243F, -0.261F, -0.402F, -3.243F, -0.261F, -4.354F, 0F, 0F, -4.284F, 0F, -1.808F, 0F, -3.243F, -1.617F, -0.191F, -3.243F, -1.617F, -4.143F, 0F, -1.808F, -3.952F); // Gas canister
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(9.091F, -1.13F, -0.716F, 4, 2, 6, 0F, 0F, 0F, -0.192F, -3.243F, -0.191F, -0.383F, -3.243F, -0.191F, -4.951F, 0F, 0F, -4.76F, 0F, -1.668F, 0F, -3.243F, -1.598F, -0.261F, -3.243F, -1.598F, -4.829F, 0F, -1.668F, -4.568F); // Gas canister
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(9.091F, -0.798F, -0.716F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.243F, -0.07F, -0.261F, -3.243F, -0.07F, -4.829F, 0F, 0F, -4.568F, 0F, -1.616F, 0F, -3.243F, -1.686F, -0.261F, -3.243F, -1.686F, -4.829F, 0F, -1.616F, -4.568F); // Gas canister
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(9.091F, -0.484F, -0.716F, 4, 2, 6, 0F, 0F, -0.07F, 0F, -3.243F, 0F, -0.261F, -3.243F, 0F, -4.829F, 0F, -0.07F, -4.568F, 0F, -1.598F, -0.192F, -3.243F, -1.789F, -0.383F, -3.243F, -1.789F, -4.951F, 0F, -1.598F, -4.76F); // Gas canister
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(9.091F, -0.273F, -0.524F, 4, 2, 5, 0F, 0F, -0.191F, 0F, -3.243F, 0F, -0.191F, -3.243F, 0F, -4.143F, 0F, -0.191F, -3.952F, 0F, -1.617F, -0.332F, -3.243F, -1.879F, -0.402F, -3.243F, -1.879F, -4.354F, 0F, -1.617F, -4.284F); // Gas canister
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(7.452F, -1.322F, -0.524F, 7, 2, 5, 0F, 0F, 0F, -0.332F, -5.361F, 0F, -0.332F, -5.361F, 0F, -4.284F, 0F, 0F, -4.284F, 0F, -1.808F, 0F, -5.361F, -1.808F, 0F, -5.361F, -1.808F, -3.952F, 0F, -1.808F, -3.952F); // Gas canister
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(7.452F, -1.13F, -0.716F, 7, 2, 6, 0F, 0F, 0F, -0.192F, -5.361F, 0F, -0.192F, -5.361F, 0F, -4.76F, 0F, 0F, -4.76F, 0F, -1.668F, 0F, -5.361F, -1.668F, 0F, -5.361F, -1.668F, -4.568F, 0F, -1.668F, -4.568F); // Gas canister
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(7.452F, -0.798F, -0.716F, 7, 2, 6, 0F, 0F, 0F, 0F, -5.361F, 0F, 0F, -5.361F, 0F, -4.568F, 0F, 0F, -4.568F, 0F, -1.616F, 0F, -5.361F, -1.616F, 0F, -5.361F, -1.616F, -4.568F, 0F, -1.616F, -4.568F); // Gas canister
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(7.452F, -0.414F, -0.716F, 7, 2, 6, 0F, 0F, 0F, 0F, -5.361F, 0F, 0F, -5.361F, 0F, -4.568F, 0F, 0F, -4.568F, 0F, -1.668F, -0.192F, -5.361F, -1.668F, -0.192F, -5.361F, -1.668F, -4.76F, 0F, -1.668F, -4.76F); // Gas canister
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(7.452F, -0.082F, -0.524F, 7, 2, 5, 0F, 0F, 0F, 0F, -5.361F, 0F, 0F, -5.361F, 0F, -3.952F, 0F, 0F, -3.952F, 0F, -1.808F, -0.332F, -5.361F, -1.808F, -0.332F, -5.361F, -1.808F, -4.284F, 0F, -1.808F, -4.284F); // Gas canister
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(7.342F, -1.226F, -0.454F, 1, 2, 4, 0F, 0F, 0F, -0.288F, -0.89F, 0F, -0.288F, -0.89F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -1.834F, 0F, -0.89F, -1.834F, 0F, -0.89F, -1.834F, -3.092F, 0F, -1.834F, -3.092F); // Gas canister
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(7.342F, -1.06F, -0.62F, 1, 2, 5, 0F, 0F, 0F, -0.166F, -0.89F, 0F, -0.166F, -0.89F, 0F, -3.926F, 0F, 0F, -3.926F, 0F, -1.712F, 0F, -0.89F, -1.712F, 0F, -0.89F, -1.712F, -3.76F, 0F, -1.712F, -3.76F); // Gas canister
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(7.342F, -0.772F, -0.62F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -3.76F, 0F, 0F, -3.76F, 0F, -1.668F, 0F, -0.89F, -1.668F, 0F, -0.89F, -1.668F, -3.76F, 0F, -1.668F, -3.76F); // Gas canister
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(7.342F, -0.44F, -0.62F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -3.76F, 0F, 0F, -3.76F, 0F, -1.712F, -0.166F, -0.89F, -1.712F, -0.166F, -0.89F, -1.712F, -3.926F, 0F, -1.712F, -3.926F); // Gas canister
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(7.342F, -0.152F, -0.454F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -3.092F, 0F, 0F, -3.092F, 0F, -1.834F, -0.288F, -0.89F, -1.834F, -0.288F, -0.89F, -1.834F, -3.38F, 0F, -1.834F, -3.38F); // Gas canister
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(5.647F, -3.636F, -0.275F, 5, 1, 3, 0F, 0F, -0.055F, -0.055F, -3.967F, 0F, -0.055F, -3.967F, 0F, -2.505F, 0F, -0.055F, -2.505F, 0F, -0.876F, 0F, -3.967F, -0.931F, 0F, -3.967F, -0.931F, -2.45F, 0F, -0.876F, -2.45F); // Rear sight
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(5.647F, -3.567F, -0.275F, 5, 2, 3, 0F, 0F, -0.055F, 0F, -3.967F, 0F, 0F, -3.967F, 0F, -2.45F, 0F, -0.055F, -2.45F, 0F, -1.601F, 0F, -3.967F, -1.601F, 0F, -3.967F, -1.601F, -2.45F, 0F, -1.601F, -2.45F); // Rear sight
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(5.647F, -3.168F, -0.275F, 5, 1, 3, 0F, 0F, 0F, 0F, -3.967F, 0F, 0F, -3.967F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -0.931F, -0.055F, -3.967F, -0.931F, -0.055F, -3.967F, -0.931F, -2.505F, 0F, -0.931F, -2.505F); // Rear sight
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(5.62F, -3.581F, -0.275F, 1, 1, 3, 0F, -0.027F, 0F, -0.055F, -0.973F, -0.069F, 0F, -0.973F, -0.069F, -2.45F, -0.027F, 0F, -2.505F, 0F, -0.918F, -0.055F, -1F, -0.849F, 0F, -1F, -0.849F, -2.45F, 0F, -0.918F, -2.505F); // Rear sight
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(5.62F, -3.512F, -0.275F, 1, 2, 3, 0F, 0F, -0.082F, 0F, -0.973F, 0F, 0F, -0.973F, 0F, -2.45F, 0F, -0.082F, -2.45F, 0F, -1.656F, 0F, -0.973F, -1.656F, 0F, -0.973F, -1.656F, -2.45F, 0F, -1.656F, -2.45F); // Rear sight
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(5.62F, -3.168F, -0.275F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.973F, 0F, 0F, -0.973F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -0.931F, -0.055F, -0.973F, -0.931F, -0.055F, -0.973F, -0.931F, -2.505F, 0F, -0.931F, -2.505F); // Rear sight
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(5.289F, -3.499F, -0.275F, 2, 1, 3, 0F, 0F, 0F, -0.055F, -1.669F, 0F, -0.055F, -1.669F, 0F, -2.505F, 0F, 0F, -2.505F, 0F, -0.931F, 0F, -1.669F, -0.931F, 0F, -1.669F, -0.931F, -2.45F, 0F, -0.931F, -2.45F); // Rear sight
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(5.289F, -3.43F, -0.275F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -1.738F, 0F, -1.669F, -1.738F, 0F, -1.669F, -1.738F, -2.45F, 0F, -1.738F, -2.45F); // Rear sight
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(5.289F, -3.168F, -0.275F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -0.931F, -0.055F, -1.669F, -0.931F, -0.055F, -1.669F, -0.931F, -2.505F, 0F, -0.931F, -2.505F); // Rear sight
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(4.601F, -3.871F, -0.331F, 3, 1, 3, 0F, 0F, 0F, -0.056F, -2.312F, 0F, -0.056F, -2.312F, 0F, -2.394F, 0F, 0F, -2.394F, 0F, -0.931F, 0F, -2.312F, -0.931F, 0F, -2.312F, -0.931F, -2.338F, 0F, -0.931F, -2.338F); // Rear sight
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(4.601F, -3.802F, -0.331F, 3, 3, 3, 0F, 0F, 0F, 0F, -2.312F, 0F, 0F, -2.312F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -2.449F, 0F, -2.312F, -2.449F, 0F, -2.312F, -2.449F, -2.338F, 0F, -2.449F, -2.338F); // Rear sight
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(4.601F, -3.251F, -0.331F, 3, 1, 3, 0F, 0F, 0F, 0F, -2.312F, 0F, 0F, -2.312F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.931F, -0.056F, -2.312F, -0.931F, -0.056F, -2.312F, -0.931F, -2.394F, 0F, -0.931F, -2.394F); // Rear sight
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(4.187F, -3.871F, -0.331F, 1, 3, 3, 0F, -0.414F, 0F, -0.056F, -0.586F, -0.069F, 0F, -0.586F, -0.069F, -2.338F, -0.414F, 0F, -2.394F, 0F, -2.407F, -0.056F, -1F, -2.338F, 0F, -1F, -2.338F, -2.338F, 0F, -2.407F, -2.394F); // Rear sight
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(4.14F, -3.802F, -0.331F, 3, 3, 3, 0F, -0.461F, 0F, 0F, -2.539F, -0.551F, 0F, -2.539F, -0.551F, -2.338F, -0.461F, 0F, -2.338F, 0F, -2.407F, 0F, -3F, -2.449F, 0F, -3F, -2.449F, -2.338F, 0F, -2.407F, -2.338F); // Rear sight
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(4.167F, -3.251F, -0.331F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.566F, 0F, 0F, -1.566F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.931F, -0.056F, -1.566F, -0.931F, -0.056F, -1.566F, -0.931F, -2.394F, 0F, -0.931F, -2.394F); // Rear sight
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(3.981F, -3.32F, -0.51F, 1, 1, 5, 0F, 0F, 0F, -0.089F, -0.863F, -0.083F, -0.089F, -0.863F, -0.083F, -4.069F, 0F, 0F, -4.069F, 0F, -0.889F, 0F, -0.863F, -0.807F, 0F, -0.863F, -0.807F, -3.98F, 0F, -0.889F, -3.98F); // Rear receiver
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(3.981F, -3.209F, -0.51F, 1, 5, 5, 0F, 0F, 0F, 0F, -0.863F, -0.082F, 0F, -0.863F, -0.082F, -3.98F, 0F, 0F, -3.98F, 0F, -3.898F, 0F, -0.863F, -3.981F, 0F, -0.863F, -3.981F, -3.98F, 0F, -3.898F, -3.98F); // Rear receiver
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(3.981F, -2.19F, -0.51F, 1, 1, 5, 0F, 0F, -0.083F, 0F, -0.863F, 0F, 0F, -0.863F, 0F, -3.98F, 0F, -0.083F, -3.98F, 0F, -0.807F, -0.089F, -0.863F, -0.89F, -0.089F, -0.863F, -0.89F, -4.069F, 0F, -0.807F, -4.069F); // Rear receiver
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(1.997F, -3.32F, -0.51F, 8, 1, 5, 0F, 0F, 0F, -0.089F, -6.016F, 0F, -0.089F, -6.016F, 0F, -4.069F, 0F, 0F, -4.069F, 0F, -0.889F, 0F, -6.016F, -0.889F, 0F, -6.016F, -0.889F, -3.98F, 0F, -0.889F, -3.98F); // Rear receiver
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(1.997F, -3.209F, -0.51F, 8, 5, 5, 0F, 0F, 0F, 0F, -6.016F, 0F, 0F, -6.016F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -3.898F, 0F, -6.016F, -3.898F, 0F, -6.016F, -3.898F, -3.98F, 0F, -3.898F, -3.98F); // Rear receiver
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(1.997F, -2.107F, -0.51F, 8, 1, 5, 0F, 0F, 0F, 0F, -6.016F, 0F, 0F, -6.016F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -6.016F, -0.89F, -0.089F, -6.016F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(0.455F, -3.32F, -0.51F, 7, 1, 5, 0F, 0F, -0.083F, -0.089F, -5.458F, 0F, -0.089F, -5.458F, 0F, -4.069F, 0F, -0.083F, -4.069F, 0F, -0.807F, 0F, -5.458F, -0.889F, 0F, -5.458F, -0.889F, -3.98F, 0F, -0.807F, -3.98F); // Rear receiver
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(0.455F, -3.209F, -0.51F, 7, 5, 5, 0F, 0F, -0.082F, 0F, -5.458F, 0F, 0F, -5.458F, 0F, -3.98F, 0F, -0.082F, -3.98F, 0F, -3.898F, 0F, -5.458F, -3.898F, 0F, -5.458F, -3.898F, -3.98F, 0F, -3.898F, -3.98F); // Rear receiver
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(0.455F, -2.107F, -0.51F, 7, 1, 5, 0F, 0F, 0F, 0F, -5.458F, 0F, 0F, -5.458F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -5.458F, -0.89F, -0.089F, -5.458F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(0.427F, -3.237F, -0.51F, 1, 1, 5, 0F, -0.028F, 0F, -0.089F, -0.972F, -0.11F, 0F, -0.972F, -0.11F, -3.98F, -0.028F, 0F, -4.069F, 0F, -0.835F, -0.089F, -1F, -0.724F, 0F, -1F, -0.724F, -3.98F, 0F, -0.835F, -4.069F); // Rear receiver
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(0.427F, -3.127F, -0.51F, 1, 5, 5, 0F, 0F, -0.166F, 0F, -0.972F, 0F, 0F, -0.972F, 0F, -3.98F, 0F, -0.166F, -3.98F, 0F, -3.98F, 0F, -0.972F, -3.98F, 0F, -0.972F, -3.98F, -3.98F, 0F, -3.98F, -3.98F); // Rear receiver
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(0.427F, -2.107F, -0.51F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.972F, 0F, 0F, -0.972F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -0.972F, -0.89F, -0.089F, -0.972F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(-0.758F, -3.072F, -0.51F, 1, 5, 5, 0F, -1.185F, 0F, -0.089F, 0.185F, -0.111F, 0F, 0.185F, -0.111F, -3.98F, -1.185F, 0F, -4.069F, 0F, -4.876F, -0.089F, -1F, -4.765F, 0F, -1F, -4.765F, -3.98F, 0F, -4.876F, -4.069F); // Rear receiver
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(-0.758F, -2.961F, -0.51F, 5, 4, 5, 0F, 0F, -0.124F, 0F, -3.815F, 0F, 0F, -3.815F, 0F, -3.98F, 0F, -0.124F, -3.98F, 0F, -3.146F, 0F, -3.815F, -3.146F, 0F, -3.815F, -3.146F, -3.98F, 0F, -3.146F, -3.98F); // Rear receiver
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(-0.758F, -2.107F, -0.51F, 5, 1, 5, 0F, 0F, 0F, 0F, -3.815F, 0F, 0F, -3.815F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -3.815F, -0.89F, -0.089F, -3.815F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(-2.245F, -2.961F, -0.51F, 6, 1, 5, 0F, 0F, 0F, -0.089F, -4.513F, -0.013F, -0.089F, -4.513F, -0.013F, -4.069F, 0F, 0F, -4.069F, 0F, -0.89F, 0F, -4.513F, -0.876F, 0F, -4.513F, -0.876F, -3.98F, 0F, -0.89F, -3.98F); // Rear receiver
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(-2.245F, -2.851F, -0.51F, 6, 3, 5, 0F, 0F, 0F, 0F, -4.513F, -0.014F, 0F, -4.513F, -0.014F, -3.98F, 0F, 0F, -3.98F, 0F, -2.256F, 0F, -4.513F, -2.256F, 0F, -4.513F, -2.256F, -3.98F, 0F, -2.256F, -3.98F); // Rear receiver
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(-2.245F, -2.107F, -0.51F, 6, 1, 5, 0F, 0F, 0F, 0F, -4.513F, 0F, 0F, -4.513F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -4.513F, -0.89F, -0.089F, -4.513F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(-2.383F, -3.017F, -0.51F, 1, 1, 5, 0F, 0F, 0F, -0.089F, -0.862F, -0.056F, -0.089F, -0.862F, -0.056F, -4.069F, 0F, 0F, -4.069F, 0F, -0.889F, 0F, -0.862F, -0.834F, 0F, -0.862F, -0.834F, -3.98F, 0F, -0.889F, -3.98F); // Rear receiver
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(-2.383F, -2.906F, -0.51F, 1, 4, 5, 0F, 0F, 0F, 0F, -0.862F, -0.055F, 0F, -0.862F, -0.055F, -3.98F, 0F, 0F, -3.98F, 0F, -3.201F, 0F, -0.862F, -3.201F, 0F, -0.862F, -3.201F, -3.98F, 0F, -3.201F, -3.98F); // Rear receiver
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(-2.383F, -2.107F, -0.51F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.862F, 0F, 0F, -0.862F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -0.862F, -0.89F, -0.089F, -0.862F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(-2.824F, -3.017F, -0.51F, 2, 1, 5, 0F, 0F, 0F, -0.089F, -1.559F, 0F, -0.089F, -1.559F, 0F, -4.069F, 0F, 0F, -4.069F, 0F, -0.889F, 0F, -1.559F, -0.889F, 0F, -1.559F, -0.889F, -3.98F, 0F, -0.889F, -3.98F); // Rear receiver
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(-2.824F, -2.906F, -0.51F, 2, 4, 5, 0F, 0F, 0F, 0F, -1.559F, 0F, 0F, -1.559F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -3.201F, 0F, -1.559F, -3.201F, 0F, -1.559F, -3.201F, -3.98F, 0F, -3.201F, -3.98F); // Rear receiver
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(-2.824F, -2.107F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.559F, 0F, 0F, -1.559F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -1.559F, -0.89F, -0.089F, -1.559F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(-2.934F, -3.017F, -0.51F, 1, 2, 5, 0F, -0.11F, 0F, -0.089F, -0.89F, -0.111F, 0F, -0.89F, -0.111F, -3.98F, -0.11F, 0F, -4.069F, 0F, -1.614F, -0.089F, -1F, -1.504F, 0F, -1F, -1.504F, -3.98F, 0F, -1.614F, -4.069F); // Rear receiver
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(-2.934F, -2.906F, -0.51F, 2, 4, 5, 0F, 0F, -0.385F, 0F, -1.89F, 0F, 0F, -1.89F, 0F, -3.98F, 0F, -0.385F, -3.98F, 0F, -3.201F, 0F, -1.89F, -3.201F, 0F, -1.89F, -3.201F, -3.98F, 0F, -3.201F, -3.98F); // Rear receiver
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(-2.934F, -2.107F, -0.51F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -0.89F, -0.89F, -0.089F, -0.89F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(-3.237F, -2.631F, -0.51F, 2, 1, 5, 0F, 0F, -0.028F, -0.089F, -1.697F, 0F, -0.089F, -1.697F, 0F, -4.069F, 0F, -0.028F, -4.069F, 0F, -0.862F, 0F, -1.697F, -0.89F, 0F, -1.697F, -0.89F, -3.98F, 0F, -0.862F, -3.98F); // Rear receiver
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(-3.237F, -2.521F, -0.51F, 2, 2, 5, 0F, 0F, -0.028F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -3.98F, 0F, -0.028F, -3.98F, 0F, -1.586F, 0F, -1.697F, -1.586F, 0F, -1.697F, -1.586F, -3.98F, 0F, -1.586F, -3.98F); // Rear receiver
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(-3.237F, -2.107F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -3.98F, 0F, 0F, -3.98F, 0F, -0.89F, -0.089F, -1.697F, -0.89F, -0.089F, -1.697F, -0.89F, -4.069F, 0F, -0.89F, -4.069F); // Rear receiver
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(1.708F, -3.14F, -0.579F, 10, 1, 5, 0F, 0F, 0F, -0.045F, -7.7F, 0F, -0.045F, -7.7F, 0F, -3.887F, 0F, 0F, -3.887F, 0F, -0.945F, 0F, -7.7F, -0.945F, 0F, -7.7F, -0.945F, -3.842F, 0F, -0.945F, -3.842F); // Receiver plate
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(1.708F, -3.085F, -0.579F, 10, 3, 5, 0F, 0F, 0F, 0F, -7.7F, 0F, 0F, -7.7F, 0F, -3.842F, 0F, 0F, -3.842F, 0F, -2.463F, 0F, -7.7F, -2.463F, 0F, -7.7F, -2.463F, -3.842F, 0F, -2.463F, -3.842F); // Receiver plate
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(1.708F, -2.548F, -0.579F, 10, 1, 5, 0F, 0F, 0F, 0F, -7.7F, 0F, 0F, -7.7F, 0F, -3.842F, 0F, 0F, -3.842F, 0F, -0.945F, -0.045F, -7.7F, -0.945F, -0.045F, -7.7F, -0.945F, -3.887F, 0F, -0.945F, -3.887F); // Receiver plate
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(2.314F, -3.375F, -0.165F, 5, 1, 2, 0F, 0F, 0F, 0F, -3.994F, 0F, 0F, -3.994F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -0.917F, 0F, -3.994F, -0.917F, 0F, -3.994F, -0.917F, -1.67F, 0F, -0.917F, -1.67F); // Charging slot
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		gunModel[232].addShapeBox(3.237F, -2.025F, -0.399F, 4, 1, 4, 0F, 0F, 0F, 0F, -3.243F, 0F, 0F, -3.243F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -0.779F, 0F, -3.243F, -0.876F, 0F, -3.243F, -0.876F, -3.202F, 0F, -0.779F, -3.202F); // Lower rail
		gunModel[232].setRotationPoint(0F, 0F, 0F);

		gunModel[233].addShapeBox(3.127F, -2.025F, -0.399F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -0.876F, 0F, -0.89F, -0.779F, 0F, -0.89F, -0.779F, -3.202F, 0F, -0.876F, -3.202F); // Lower rail
		gunModel[233].setRotationPoint(0F, 0F, 0F);

		gunModel[234].addShapeBox(1.171F, -2.025F, -0.399F, 8, 1, 4, 0F, 0F, 0F, 0F, -6.044F, 0F, 0F, -6.044F, 0F, -3.202F, 0F, 0F, -3.202F, 0F, -0.876F, 0F, -6.044F, -0.876F, 0F, -6.044F, -0.876F, -3.202F, 0F, -0.876F, -3.202F); // Lower rail
		gunModel[234].setRotationPoint(0F, 0F, 0F);

		gunModel[235].addShapeBox(0.455F, -2.452F, -0.579F, 2, 1, 5, 0F, -0.137F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.842F, -0.137F, 0F, -3.842F, 0F, -0.863F, 0F, -1.532F, -0.863F, 0F, -1.532F, -0.863F, -3.842F, 0F, -0.863F, -3.842F); // Screw
		gunModel[235].setRotationPoint(0F, 0F, 0F);

		gunModel[236].addShapeBox(0.455F, -2.315F, -0.579F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.532F, 0F, 0F, -1.532F, 0F, -3.842F, 0F, 0F, -3.842F, 0F, -0.806F, 0F, -1.532F, -0.806F, 0F, -1.532F, -0.806F, -3.842F, 0F, -0.806F, -3.842F); // Screw
		gunModel[236].setRotationPoint(0F, 0F, 0F);

		gunModel[237].addShapeBox(0.455F, -2.121F, -0.579F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.532F, 0F, 0F, -1.532F, 0F, -3.842F, 0F, 0F, -3.842F, -0.137F, -0.862F, 0F, -1.669F, -0.862F, 0F, -1.669F, -0.862F, -3.842F, -0.137F, -0.862F, -3.842F); // Screw
		gunModel[237].setRotationPoint(0F, 0F, 0F);

		gunModel[238].addShapeBox(-1.86F, -2.025F, -0.22F, 4, 2, 2, 0F, 0F, 0F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -1.56F, 0F, 0F, -1.56F, 0F, -1.614F, 0F, -3.146F, -1.614F, 0F, -3.146F, -1.614F, -1.56F, 0F, -1.614F, -1.56F); // Stud mount
		gunModel[238].setRotationPoint(0F, 0F, 0F);

		gunModel[239].addShapeBox(-1.763F, -1.887F, -0.331F, 2, 1, 3, 0F, -0.145F, 0F, 0F, -1.649F, 0F, 0F, -1.649F, 0F, -2.338F, -0.145F, 0F, -2.338F, 0F, -0.855F, 0F, -1.504F, -0.855F, 0F, -1.504F, -0.855F, -2.338F, 0F, -0.855F, -2.338F); // Sling stud
		gunModel[239].setRotationPoint(0F, 0F, 0F);

		gunModel[240].addShapeBox(-1.763F, -1.742F, -0.331F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.504F, 0F, 0F, -1.504F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.794F, 0F, -1.504F, -0.794F, 0F, -1.504F, -0.794F, -2.338F, 0F, -0.794F, -2.338F); // Sling stud
		gunModel[240].setRotationPoint(0F, 0F, 0F);

		gunModel[241].addShapeBox(-1.763F, -1.536F, -0.331F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.504F, 0F, 0F, -1.504F, 0F, -2.338F, 0F, 0F, -2.338F, -0.145F, -0.855F, 0F, -1.649F, -0.855F, 0F, -1.649F, -0.855F, -2.338F, -0.145F, -0.855F, -2.338F); // Sling stud
		gunModel[241].setRotationPoint(0F, 0F, 0F);

		gunModel[242].addShapeBox(1.061F, -2.025F, -0.372F, 1, 2, 3, 0F, -0.206F, 0F, 0F, -0.615F, 0F, -0.125F, -0.615F, 0F, -2.381F, -0.206F, 0F, -2.256F, 0F, -1.669F, 0F, -0.821F, -1.669F, -0.125F, -0.821F, -1.669F, -2.381F, 0F, -1.669F, -2.256F); // Grip
		gunModel[242].setRotationPoint(0F, 0F, 0F);

		gunModel[243].addShapeBox(-0.758F, -2.025F, -0.372F, 1, 2, 3, 0F, 0F, 0F, -0.125F, -0.821F, 0F, 0F, -0.821F, 0F, -2.256F, 0F, 0F, -2.381F, -0.083F, -1.669F, -0.125F, -0.738F, -1.669F, 0F, -0.738F, -1.669F, -2.256F, -0.083F, -1.669F, -2.381F); // Grip
		gunModel[243].setRotationPoint(0F, 0F, 0F);

		gunModel[244].addShapeBox(-0.579F, -2.025F, -0.372F, 8, 2, 3, 0F, 0F, 0F, 0F, -6.154F, 0F, 0F, -6.154F, 0F, -2.256F, 0F, 0F, -2.256F, -0.083F, -1.669F, 0F, -6.36F, -1.669F, 0F, -6.36F, -1.669F, -2.256F, -0.083F, -1.669F, -2.256F); // Grip
		gunModel[244].setRotationPoint(0F, 0F, 0F);

		gunModel[245].addShapeBox(0.84F, -1.694F, -0.372F, 1, 2, 3, 0F, -0.221F, 0F, 0F, -0.6F, 0F, -0.125F, -0.6F, 0F, -2.381F, -0.221F, 0F, -2.256F, 0F, -1.559F, 0F, -0.821F, -1.559F, -0.125F, -0.821F, -1.559F, -2.381F, 0F, -1.559F, -2.256F); // Grip
		gunModel[245].setRotationPoint(0F, 0F, 0F);

		gunModel[246].addShapeBox(-0.675F, -1.694F, -0.372F, 1, 2, 3, 0F, 0F, 0F, -0.125F, -0.821F, 0F, 0F, -0.821F, 0F, -2.256F, 0F, 0F, -2.381F, -0.11F, -1.559F, -0.125F, -0.711F, -1.559F, 0F, -0.711F, -1.559F, -2.256F, -0.11F, -1.559F, -2.381F); // Grip
		gunModel[246].setRotationPoint(0F, 0F, 0F);

		gunModel[247].addShapeBox(-0.496F, -1.694F, -0.372F, 7, 2, 3, 0F, 0F, 0F, 0F, -5.443F, 0F, 0F, -5.443F, 0F, -2.256F, 0F, 0F, -2.256F, -0.11F, -1.559F, 0F, -5.664F, -1.559F, 0F, -5.664F, -1.559F, -2.256F, -0.11F, -1.559F, -2.256F); // Grip
		gunModel[247].setRotationPoint(0F, 0F, 0F);

		gunModel[248].addShapeBox(0.579F, -1.253F, -0.372F, 1, 3, 3, 0F, -0.261F, 0F, 0F, -0.56F, 0F, -0.125F, -0.56F, 0F, -2.381F, -0.261F, 0F, -2.256F, 0F, -2.449F, 0F, -0.821F, -2.449F, -0.125F, -0.821F, -2.449F, -2.381F, 0F, -2.449F, -2.256F); // Grip
		gunModel[248].setRotationPoint(0F, 0F, 0F);

		gunModel[249].addShapeBox(-0.758F, -1.253F, -0.372F, 1, 3, 3, 0F, -0.193F, 0F, -0.125F, -0.628F, 0F, 0F, -0.628F, 0F, -2.256F, -0.193F, 0F, -2.381F, 0F, -2.449F, -0.125F, -0.821F, -2.449F, 0F, -0.821F, -2.449F, -2.256F, 0F, -2.449F, -2.381F); // Grip
		gunModel[249].setRotationPoint(0F, 0F, 0F);

		gunModel[250].addShapeBox(-0.579F, -1.253F, -0.372F, 5, 3, 3, 0F, -0.193F, 0F, 0F, -3.581F, 0F, 0F, -3.581F, 0F, -2.256F, -0.193F, 0F, -2.256F, 0F, -2.449F, 0F, -3.842F, -2.449F, 0F, -3.842F, -2.449F, -2.256F, 0F, -2.449F, -2.256F); // Grip
		gunModel[250].setRotationPoint(0F, 0F, 0F);

		gunModel[251].addShapeBox(0.22F, -0.702F, -0.372F, 1, 4, 3, 0F, -0.359F, 0F, 0F, -0.462F, 0F, -0.125F, -0.462F, 0F, -2.381F, -0.359F, 0F, -2.256F, 0F, -3.243F, 0F, -0.821F, -3.243F, -0.125F, -0.821F, -3.243F, -2.381F, 0F, -3.243F, -2.256F); // Grip
		gunModel[251].setRotationPoint(0F, 0F, 0F);

		gunModel[252].addShapeBox(-1.129F, -0.702F, -0.372F, 1, 4, 3, 0F, -0.371F, 0F, -0.125F, -0.45F, 0F, 0F, -0.45F, 0F, -2.256F, -0.371F, 0F, -2.381F, 0F, -3.243F, -0.125F, -0.821F, -3.243F, 0F, -0.821F, -3.243F, -2.256F, 0F, -3.243F, -2.381F); // Grip
		gunModel[252].setRotationPoint(0F, 0F, 0F);

		gunModel[253].addShapeBox(-0.95F, -0.702F, -0.372F, 5, 4, 3, 0F, -0.371F, 0F, 0F, -3.471F, 0F, 0F, -3.471F, 0F, -2.256F, -0.371F, 0F, -2.256F, 0F, -3.243F, 0F, -3.83F, -3.243F, 0F, -3.83F, -3.243F, -2.256F, 0F, -3.243F, -2.256F); // Grip
		gunModel[253].setRotationPoint(0F, 0F, 0F);

		gunModel[254].addShapeBox(0.22F, 0.055F, -0.372F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.821F, 0F, -0.125F, -0.821F, 0F, -2.381F, 0F, 0F, -2.256F, -0.124F, -1.766F, 0F, -0.697F, -1.766F, -0.125F, -0.697F, -1.766F, -2.381F, -0.124F, -1.766F, -2.256F); // Grip
		gunModel[254].setRotationPoint(0F, 0F, 0F);

		gunModel[255].addShapeBox(-1.129F, 0.055F, -0.372F, 1, 1, 3, 0F, 0F, 0F, -0.125F, -0.821F, 0F, 0F, -0.821F, 0F, -2.256F, 0F, 0F, -2.381F, -0.013F, -0.766F, -0.125F, -0.808F, -0.766F, 0F, -0.808F, -0.766F, -2.256F, -0.013F, -0.766F, -2.381F); // Grip
		gunModel[255].setRotationPoint(0F, 0F, 0F);

		gunModel[256].addShapeBox(-0.95F, 0.055F, -0.372F, 6, 2, 3, 0F, 0F, 0F, 0F, -4.83F, 0F, 0F, -4.83F, 0F, -2.256F, 0F, 0F, -2.256F, -0.013F, -1.766F, 0F, -4.706F, -1.766F, 0F, -4.706F, -1.766F, -2.256F, -0.013F, -1.766F, -2.256F); // Grip
		gunModel[256].setRotationPoint(0F, 0F, 0F);

		gunModel[257].addShapeBox(0.344F, 0.289F, -0.372F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.821F, 0F, -0.125F, -0.821F, 0F, -2.381F, 0F, 0F, -2.256F, -0.055F, -1.724F, 0F, -0.765F, -1.724F, -0.125F, -0.765F, -1.724F, -2.381F, -0.055F, -1.724F, -2.256F); // Grip
		gunModel[257].setRotationPoint(0F, 0F, 0F);

		gunModel[258].addShapeBox(-1.116F, 0.289F, -0.372F, 1, 3, 3, 0F, 0F, 0F, -0.125F, -0.821F, 0F, 0F, -0.821F, 0F, -2.256F, 0F, 0F, -2.381F, -0.496F, -2.724F, -0.125F, -0.325F, -2.724F, 0F, -0.325F, -2.724F, -2.256F, -0.496F, -2.724F, -2.381F); // Grip
		gunModel[258].setRotationPoint(0F, 0F, 0F);

		gunModel[259].addShapeBox(-0.937F, 0.289F, -0.372F, 6, 3, 3, 0F, 0F, 0F, 0F, -4.719F, 0F, 0F, -4.719F, 0F, -2.256F, 0F, 0F, -2.256F, -0.496F, -2.724F, 0F, -4.664F, -2.724F, 0F, -4.664F, -2.724F, -2.256F, -0.496F, -2.724F, -2.256F); // Grip
		gunModel[259].setRotationPoint(0F, 0F, 0F);

		gunModel[260].addShapeBox(0.138F, 0.565F, -0.372F, 1, 2, 3, 0F, -0.261F, 0F, 0F, -0.559F, 0F, -0.125F, -0.559F, 0F, -2.381F, -0.261F, 0F, -2.256F, 0F, -1.615F, 0F, -0.821F, -1.615F, -0.125F, -0.821F, -1.615F, -2.381F, 0F, -1.615F, -2.256F); // Grip
		gunModel[260].setRotationPoint(0F, 0F, 0F);

		gunModel[261].addShapeBox(-0.62F, 0.565F, -0.372F, 1, 3, 3, 0F, 0F, 0F, -0.125F, -0.821F, 0F, 0F, -0.821F, 0F, -2.256F, 0F, 0F, -2.381F, -0.551F, -2.615F, -0.125F, -0.27F, -2.615F, 0F, -0.27F, -2.615F, -2.256F, -0.551F, -2.615F, -2.381F); // Grip
		gunModel[261].setRotationPoint(0F, 0F, 0F);

		gunModel[262].addShapeBox(-0.441F, 0.565F, -0.372F, 4, 3, 3, 0F, 0F, 0F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -2.256F, 0F, 0F, -2.256F, -0.551F, -2.615F, 0F, -3.421F, -2.615F, 0F, -3.421F, -2.615F, -2.256F, -0.551F, -2.615F, -2.256F); // Grip
		gunModel[262].setRotationPoint(0F, 0F, 0F);

		gunModel[263].addShapeBox(0.055F, -1.639F, -0.441F, 4, 2, 4, 0F, -0.097F, 0F, 0F, -3.6F, 0F, 0F, -3.6F, 0F, -3.118F, -0.097F, 0F, -3.118F, 0F, -1.807F, 0F, -3.242F, -1.807F, 0F, -3.242F, -1.807F, -3.118F, 0F, -1.807F, -3.118F); // Grip panel
		gunModel[263].setRotationPoint(0F, 0F, 0F);

		gunModel[264].addShapeBox(-0.11F, -1.446F, -0.441F, 4, 2, 4, 0F, -0.165F, 0F, 0F, -3.077F, 0F, 0F, -3.077F, 0F, -3.118F, -0.165F, 0F, -3.118F, 0F, -1.67F, 0F, -3.229F, -1.67F, 0F, -3.229F, -1.67F, -3.118F, 0F, -1.67F, -3.118F); // Grip panel
		gunModel[264].setRotationPoint(0F, 0F, 0F);

		gunModel[265].addShapeBox(-0.523F, -1.116F, -0.441F, 4, 5, 4, 0F, -0.413F, 0F, 0F, -2.816F, 0F, 0F, -2.816F, 0F, -3.118F, -0.413F, 0F, -3.118F, 0F, -4.063F, 0F, -3.229F, -4.063F, 0F, -3.229F, -4.063F, -3.118F, 0F, -4.063F, -3.118F); // Grip panel
		gunModel[265].setRotationPoint(0F, 0F, 0F);

		gunModel[266].addShapeBox(-0.523F, -0.179F, -0.441F, 4, 3, 4, 0F, 0F, 0F, 0F, -3.229F, 0F, 0F, -3.229F, 0F, -3.118F, 0F, 0F, -3.118F, -0.399F, -2.656F, 0F, -3.394F, -2.656F, 0F, -3.394F, -2.656F, -3.118F, -0.399F, -2.656F, -3.118F); // Grip panel
		gunModel[266].setRotationPoint(0F, 0F, 0F);

		gunModel[267].addShapeBox(0.799F, -1.915F, -0.42F, 2, 1, 4, 0F, -0.081F, 0F, 0F, -1.805F, 0F, 0F, -1.805F, 0F, -3.16F, -0.081F, 0F, -3.16F, 0F, -0.919F, 0F, -1.725F, -0.919F, 0F, -1.725F, -0.919F, -3.16F, 0F, -0.919F, -3.16F); // Screw
		gunModel[267].setRotationPoint(0F, 0F, 0F);

		gunModel[268].addShapeBox(0.799F, -1.834F, -0.42F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -0.886F, 0F, -1.725F, -0.886F, 0F, -1.725F, -0.886F, -3.16F, 0F, -0.886F, -3.16F); // Screw
		gunModel[268].setRotationPoint(0F, 0F, 0F);

		gunModel[269].addShapeBox(0.799F, -1.72F, -0.42F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.16F, 0F, 0F, -3.16F, -0.081F, -0.919F, 0F, -1.805F, -0.919F, 0F, -1.805F, -0.919F, -3.16F, -0.081F, -0.919F, -3.16F); // Screw
		gunModel[269].setRotationPoint(0F, 0F, 0F);

		gunModel[270].addShapeBox(-0.372F, -1.915F, -0.42F, 2, 1, 4, 0F, -0.081F, 0F, 0F, -1.805F, 0F, 0F, -1.805F, 0F, -3.16F, -0.081F, 0F, -3.16F, 0F, -0.919F, 0F, -1.724F, -0.919F, 0F, -1.724F, -0.919F, -3.16F, 0F, -0.919F, -3.16F); // Screw
		gunModel[270].setRotationPoint(0F, 0F, 0F);

		gunModel[271].addShapeBox(-0.372F, -1.834F, -0.42F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -0.886F, 0F, -1.724F, -0.886F, 0F, -1.724F, -0.886F, -3.16F, 0F, -0.886F, -3.16F); // Screw
		gunModel[271].setRotationPoint(0F, 0F, 0F);

		gunModel[272].addShapeBox(-0.372F, -1.72F, -0.42F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -3.16F, 0F, 0F, -3.16F, -0.081F, -0.919F, 0F, -1.805F, -0.919F, 0F, -1.805F, -0.919F, -3.16F, -0.081F, -0.919F, -3.16F); // Screw
		gunModel[272].setRotationPoint(0F, 0F, 0F);

		gunModel[273].addShapeBox(-0.909F, -0.138F, -0.42F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.825F, 0F, 0F, -0.825F, 0F, -3.16F, -0.073F, 0F, -3.16F, 0F, -0.927F, 0F, -0.752F, -0.927F, 0F, -0.752F, -0.927F, -3.16F, 0F, -0.927F, -3.16F); // Screw
		gunModel[273].setRotationPoint(0F, 0F, 0F);

		gunModel[274].addShapeBox(-0.909F, -0.065F, -0.42F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -0.897F, 0F, -0.752F, -0.897F, 0F, -0.752F, -0.897F, -3.16F, 0F, -0.897F, -3.16F); // Screw
		gunModel[274].setRotationPoint(0F, 0F, 0F);

		gunModel[275].addShapeBox(-0.909F, 0.038F, -0.42F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.16F, 0F, 0F, -3.16F, -0.073F, -0.928F, 0F, -0.825F, -0.928F, 0F, -0.825F, -0.928F, -3.16F, -0.073F, -0.928F, -3.16F); // Screw
		gunModel[275].setRotationPoint(0F, 0F, 0F);

		gunModel[276].addShapeBox(-0.014F, 0.386F, -0.42F, 2, 1, 4, 0F, -0.089F, 0F, 0F, -1.785F, 0F, 0F, -1.785F, 0F, -3.16F, -0.089F, 0F, -3.16F, 0F, -0.912F, 0F, -1.697F, -0.912F, 0F, -1.697F, -0.912F, -3.16F, 0F, -0.912F, -3.16F); // Screw
		gunModel[276].setRotationPoint(0F, 0F, 0F);

		gunModel[277].addShapeBox(-0.014F, 0.474F, -0.42F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -0.874F, 0F, -1.697F, -0.874F, 0F, -1.697F, -0.874F, -3.16F, 0F, -0.874F, -3.16F); // Screw
		gunModel[277].setRotationPoint(0F, 0F, 0F);

		gunModel[278].addShapeBox(-0.014F, 0.6F, -0.42F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.697F, 0F, 0F, -1.697F, 0F, -3.16F, 0F, 0F, -3.16F, -0.089F, -0.911F, 0F, -1.785F, -0.911F, 0F, -1.785F, -0.911F, -3.16F, -0.089F, -0.911F, -3.16F); // Screw
		gunModel[278].setRotationPoint(0F, 0F, 0F);

		gunModel[279].addShapeBox(2.169F, -1.97F, -0.179F, 1, 4, 2, 0F, 0F, 0F, 0F, -0.793F, 0F, 0F, -0.793F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.159F, 0F, -0.793F, -3.133F, 0F, -0.793F, -3.133F, -1.642F, 0F, -3.159F, -1.642F); // Trigger guard
		gunModel[279].setRotationPoint(0F, 0F, 0F);

		gunModel[280].addShapeBox(2.068F, -1.129F, -0.179F, 1, 2, 2, 0F, -0.101F, 0F, 0F, -0.692F, -0.026F, 0F, -0.692F, -0.026F, -1.642F, -0.101F, 0F, -1.642F, 0F, -1.843F, 0F, -0.866F, -1.662F, 0F, -0.866F, -1.662F, -1.642F, 0F, -1.843F, -1.642F); // Trigger guard
		gunModel[280].setRotationPoint(0F, 0F, 0F);

		gunModel[281].addShapeBox(1.801F, -0.972F, -0.179F, 2, 1, 2, 0F, 0F, -0.093F, 0F, -1.733F, 0F, 0F, -1.733F, 0F, -1.642F, 0F, -0.093F, -1.642F, -0.007F, -0.692F, 0F, -1.599F, -0.819F, 0F, -1.599F, -0.819F, -1.642F, -0.007F, -0.692F, -1.642F); // Trigger guard
		gunModel[281].setRotationPoint(0F, 0F, 0F);

		gunModel[282].addShapeBox(1.295F, -0.952F, -0.179F, 3, 1, 2, 0F, -0.083F, 0F, 0F, -2.494F, -0.073F, 0F, -2.494F, -0.073F, -1.642F, -0.083F, 0F, -1.642F, 0F, -0.804F, 0F, -2.487F, -0.712F, 0F, -2.487F, -0.712F, -1.642F, 0F, -0.804F, -1.642F); // Trigger guard
		gunModel[282].setRotationPoint(0F, 0F, 0F);

		gunModel[283].addShapeBox(1.039F, -1.205F, -0.179F, 1, 2, 2, 0F, 0F, -0.234F, 0F, -0.957F, 0F, 0F, -0.957F, 0F, -1.642F, 0F, -0.234F, -1.642F, -0.256F, -1.551F, 0F, -0.661F, -1.747F, 0F, -0.661F, -1.747F, -1.642F, -0.256F, -1.551F, -1.642F); // Trigger guard
		gunModel[283].setRotationPoint(0F, 0F, 0F);

		gunModel[284].addShapeBox(0.739F, -1.205F, -0.179F, 2, 2, 2, 0F, 0F, -0.122F, 0F, -1.657F, 0F, 0F, -1.657F, 0F, -1.642F, 0F, -0.122F, -1.642F, -0.147F, -1.613F, 0F, -1.7F, -1.766F, 0F, -1.7F, -1.766F, -1.642F, -0.147F, -1.613F, -1.642F); // Trigger guard
		gunModel[284].setRotationPoint(0F, 0F, 0F);

		gunModel[285].addShapeBox(1.316F, -1.987F, -0.11F, 2, 2, 1, 0F, 0F, -0.09F, 0F, -1.739F, 0F, 0F, -1.739F, 0F, -0.78F, 0F, -0.09F, -0.78F, -0.178F, -1.498F, 0F, -1.615F, -1.531F, 0F, -1.615F, -1.531F, -0.78F, -0.178F, -1.498F, -0.78F); // Trigger
		gunModel[285].setRotationPoint(0F, 0F, 0F);

		gunModel[286].addShapeBox(1.469F, -1.518F, -0.11F, 1, 2, 1, 0F, -0.025F, -0.033F, 0F, -0.768F, 0F, 0F, -0.768F, 0F, -0.78F, -0.025F, -0.033F, -0.78F, 0F, -1.715F, 0F, -0.825F, -1.756F, 0F, -0.825F, -1.756F, -0.78F, 0F, -1.715F, -0.78F); // Trigger
		gunModel[286].setRotationPoint(0F, 0F, 0F);

		gunModel[287].addShapeBox(1.469F, -1.274F, -0.11F, 1, 2, 1, 0F, 0F, -0.041F, 0F, -0.825F, 0F, 0F, -0.825F, 0F, -0.78F, 0F, -0.041F, -0.78F, -0.194F, -1.728F, 0F, -0.716F, -1.79F, 0F, -0.716F, -1.79F, -0.78F, -0.194F, -1.728F, -0.78F); // Trigger
		gunModel[287].setRotationPoint(0F, 0F, 0F);

		gunModel[288].addShapeBox(-4.339F, -3.03F, -0.331F, 6, 1, 3, 0F, 0F, 0F, -0.122F, -4.622F, -0.082F, -0.122F, -4.622F, -0.082F, -2.46F, 0F, 0F, -2.46F, 0F, -0.849F, 0F, -4.622F, -0.766F, 0F, -4.622F, -0.766F, -2.338F, 0F, -0.849F, -2.338F); // Stock
		gunModel[288].setRotationPoint(0F, 0F, 0F);

		gunModel[289].addShapeBox(-4.339F, -2.879F, -0.331F, 6, 3, 3, 0F, 0F, 0F, 0F, -4.622F, -0.083F, 0F, -4.622F, -0.083F, -2.338F, 0F, 0F, -2.338F, 0F, -2.325F, 0F, -4.622F, -2.352F, 0F, -4.622F, -2.352F, -2.338F, 0F, -2.325F, -2.338F); // Stock
		gunModel[289].setRotationPoint(0F, 0F, 0F);

		gunModel[290].addShapeBox(-4.339F, -2.231F, -0.331F, 6, 1, 3, 0F, 0F, -0.027F, 0F, -4.622F, 0F, 0F, -4.622F, 0F, -2.338F, 0F, -0.027F, -2.338F, 0F, -0.821F, -0.122F, -4.622F, -0.849F, -0.122F, -4.622F, -0.849F, -2.46F, 0F, -0.821F, -2.46F); // Stock
		gunModel[290].setRotationPoint(0F, 0F, 0F);

		gunModel[291].addShapeBox(-5.055F, -3.182F, -0.331F, 1, 3, 3, 0F, 0F, -0.152F, 0F, -1F, 0F, -0.122F, -1F, 0F, -2.46F, 0F, -0.152F, -2.338F, -0.716F, -2.697F, 0F, -0.284F, -2.848F, -0.122F, -0.284F, -2.848F, -2.46F, -0.716F, -2.697F, -2.338F); // Stock
		gunModel[291].setRotationPoint(0F, 0F, 0F);

		gunModel[292].addShapeBox(-5.055F, -3.03F, -0.331F, 3, 4, 3, 0F, 0F, 0F, 0F, -2.284F, -0.151F, 0F, -2.284F, -0.151F, -2.338F, 0F, 0F, -2.338F, 0F, -3.064F, 0F, -2.284F, -3.174F, 0F, -2.284F, -3.174F, -2.338F, 0F, -3.064F, -2.338F); // Stock
		gunModel[292].setRotationPoint(0F, 0F, 0F);

		gunModel[293].addShapeBox(-5.055F, -2.204F, -0.331F, 3, 1, 3, 0F, 0F, -0.11F, 0F, -2.284F, 0F, 0F, -2.284F, 0F, -2.338F, 0F, -0.11F, -2.338F, 0F, -0.738F, -0.122F, -2.284F, -0.848F, -0.122F, -2.284F, -0.848F, -2.46F, 0F, -0.738F, -2.46F); // Stock
		gunModel[293].setRotationPoint(0F, 0F, 0F);

		gunModel[294].addShapeBox(-5.441F, -3.278F, -0.331F, 2, 1, 3, 0F, 0F, 0F, -0.122F, -1.614F, -0.096F, -0.122F, -1.614F, -0.096F, -2.46F, 0F, 0F, -2.46F, 0F, -0.849F, 0F, -1.614F, -0.752F, 0F, -1.614F, -0.752F, -2.338F, 0F, -0.849F, -2.338F); // Stock
		gunModel[294].setRotationPoint(0F, 0F, 0F);

		gunModel[295].addShapeBox(-5.441F, -3.127F, -0.331F, 3, 6, 3, 0F, 0F, 0F, 0F, -2.614F, -0.097F, 0F, -2.614F, -0.097F, -2.338F, 0F, 0F, -2.338F, 0F, -4.622F, 0F, -2.614F, -4.967F, 0F, -2.614F, -4.967F, -2.338F, 0F, -4.622F, -2.338F); // Stock
		gunModel[295].setRotationPoint(0F, 0F, 0F);

		gunModel[296].addShapeBox(-5.441F, -2.094F, -0.331F, 1, 3, 3, 0F, -0.386F, 0F, 0F, -0.614F, -0.152F, -0.122F, -0.614F, -0.152F, -2.46F, -0.386F, 0F, -2.338F, 0F, -2.655F, 0F, -1F, -2.504F, -0.122F, -1F, -2.504F, -2.46F, 0F, -2.655F, -2.338F); // Stock
		gunModel[296].setRotationPoint(0F, 0F, 0F);

		gunModel[297].addShapeBox(-5.992F, -3.485F, -0.331F, 1, 3, 3, 0F, 0F, -0.152F, 0F, -1F, 0F, -0.122F, -1F, 0F, -2.46F, 0F, -0.152F, -2.338F, -0.551F, -2.642F, 0F, -0.449F, -2.793F, -0.122F, -0.449F, -2.793F, -2.46F, -0.551F, -2.642F, -2.338F); // Stock
		gunModel[297].setRotationPoint(0F, 0F, 0F);

		gunModel[298].addShapeBox(-5.992F, -3.333F, -0.331F, 3, 7, 3, 0F, 0F, 0F, 0F, -2.449F, -0.206F, 0F, -2.449F, -0.206F, -2.338F, 0F, 0F, -2.338F, 0F, -5.375F, 0F, -2.449F, -5.416F, 0F, -2.449F, -5.416F, -2.338F, 0F, -5.375F, -2.338F); // Stock
		gunModel[298].setRotationPoint(0F, 0F, 0F);

		gunModel[299].addShapeBox(-5.992F, -1.749F, -0.331F, 3, 1, 3, 0F, 0F, -0.041F, 0F, -2.449F, 0F, 0F, -2.449F, 0F, -2.338F, 0F, -0.041F, -2.338F, 0F, -0.807F, -0.122F, -2.449F, -0.849F, -0.122F, -2.449F, -0.849F, -2.46F, 0F, -0.807F, -2.46F); // Stock
		gunModel[299].setRotationPoint(0F, 0F, 0F);

		gunModel[300].addShapeBox(-6.749F, -3.788F, -0.331F, 1, 4, 3, 0F, 0F, -0.152F, 0F, -1F, 0F, -0.122F, -1F, 0F, -2.46F, 0F, -0.152F, -2.338F, -0.757F, -3.545F, 0F, -0.243F, -3.697F, -0.122F, -0.243F, -3.697F, -2.46F, -0.757F, -3.545F, -2.338F); // Stock
		gunModel[300].setRotationPoint(0F, 0F, 0F);

		gunModel[301].addShapeBox(-6.749F, -3.636F, -0.331F, 4, 9, 3, 0F, 0F, 0F, 0F, -3.243F, -0.303F, 0F, -3.243F, -0.303F, -2.338F, 0F, 0F, -2.338F, 0F, -6.797F, 0F, -3.243F, -7.072F, 0F, -3.243F, -7.072F, -2.338F, 0F, -6.797F, -2.338F); // Stock
		gunModel[301].setRotationPoint(0F, 0F, 0F);

		gunModel[302].addShapeBox(-6.749F, -1.708F, -0.331F, 1, 4, 3, 0F, -0.757F, 0F, 0F, -0.243F, -0.152F, -0.122F, -0.243F, -0.152F, -2.46F, -0.757F, 0F, -2.338F, 0F, -3.725F, 0F, -1F, -3.573F, -0.122F, -1F, -3.573F, -2.46F, 0F, -3.725F, -2.338F); // Stock
		gunModel[302].setRotationPoint(0F, 0F, 0F);

		gunModel[303].addShapeBox(-7.507F, -4.036F, -0.331F, 1, 4, 3, 0F, 0F, -0.152F, 0F, -1F, 0F, -0.122F, -1F, 0F, -2.46F, 0F, -0.152F, -2.338F, -0.758F, -3.6F, 0F, -0.242F, -3.752F, -0.122F, -0.242F, -3.752F, -2.46F, -0.758F, -3.6F, -2.338F); // Stock
		gunModel[303].setRotationPoint(0F, 0F, 0F);

		gunModel[304].addShapeBox(-7.507F, -3.884F, -0.331F, 4, 12, 3, 0F, 0F, 0F, 0F, -3.242F, -0.248F, 0F, -3.242F, -0.248F, -2.338F, 0F, 0F, -2.338F, 0F, -9.19F, 0F, -3.242F, -9.549F, 0F, -3.242F, -9.549F, -2.338F, 0F, -9.19F, -2.338F); // Stock
		gunModel[304].setRotationPoint(0F, 0F, 0F);

		gunModel[305].addShapeBox(-7.507F, -1.433F, -0.331F, 1, 4, 3, 0F, -0.758F, 0F, 0F, -0.242F, -0.152F, -0.122F, -0.242F, -0.152F, -2.46F, -0.758F, 0F, -2.338F, 0F, -3.641F, 0F, -1F, -3.49F, -0.122F, -1F, -3.49F, -2.46F, 0F, -3.641F, -2.338F); // Stock
		gunModel[305].setRotationPoint(0F, 0F, 0F);

		gunModel[306].addShapeBox(-7.975F, -4.16F, -0.331F, 2, 1, 3, 0F, 0F, 0F, -0.122F, -1.532F, -0.124F, -0.122F, -1.532F, -0.124F, -2.46F, 0F, 0F, -2.46F, 0F, -0.848F, 0F, -1.532F, -0.724F, 0F, -1.532F, -0.724F, -2.338F, 0F, -0.848F, -2.338F); // Stock
		gunModel[306].setRotationPoint(0F, 0F, 0F);

		gunModel[307].addShapeBox(-7.975F, -4.008F, -0.331F, 2, 13, 3, 0F, 0F, 0F, 0F, -1.532F, -0.124F, 0F, -1.532F, -0.124F, -2.338F, 0F, 0F, -2.338F, 0F, -9.929F, 0F, -1.532F, -10.066F, 0F, -1.532F, -10.066F, -2.338F, 0F, -9.929F, -2.338F); // Stock
		gunModel[307].setRotationPoint(0F, 0F, 0F);

		gunModel[308].addShapeBox(-7.975F, -1.074F, -0.331F, 2, 1, 3, 0F, 0F, -0.137F, 0F, -1.532F, 0F, 0F, -1.532F, 0F, -2.338F, 0F, -0.137F, -2.338F, 0F, -0.711F, -0.122F, -1.532F, -0.849F, -0.122F, -1.532F, -0.849F, -2.46F, 0F, -0.711F, -2.46F); // Stock
		gunModel[308].setRotationPoint(0F, 0F, 0F);

		gunModel[309].addShapeBox(-8.526F, -4.256F, -0.303F, 4, 7, 3, 0F, 0F, 0F, 0F, -3.422F, -0.096F, 0F, -3.422F, -0.096F, -2.394F, 0F, 0F, -2.394F, -0.358F, -6.064F, 0F, -3.422F, -5.237F, 0F, -3.422F, -5.237F, -2.394F, -0.358F, -6.064F, -2.394F); // Butt plate
		gunModel[309].setRotationPoint(0F, 0F, 0F);

		gunModel[310].addShapeBox(-8.168F, -3.32F, -0.303F, 7, 7, 3, 0F, -0.124F, -0.827F, 0F, -7F, 0F, 0F, -7F, 0F, -2.394F, -0.124F, -0.827F, -2.394F, -0.151F, -4.493F, 0F, -6.78F, -6.173F, 0F, -6.78F, -6.173F, -2.394F, -0.151F, -4.493F, -2.394F); // Butt plate
		gunModel[310].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[3];
		ammoModel[0] = new ModelRendererTurbo(this, 0, 36, textureX, textureY); // Gas cell
		ammoModel[1] = new ModelRendererTurbo(this, 188, 35, textureX, textureY); // Gas cell
		ammoModel[2] = new ModelRendererTurbo(this, 78, 36, textureX, textureY); // Gas cell

		ammoModel[0].addShapeBox(11.226F, -3.127F, -0.716F, 9, 2, 6, 0F, 0F, -0.083F, -0.176F, -6.824F, 0F, -0.176F, -6.824F, 0F, -4.744F, 0F, -0.083F, -4.744F, 0F, -1.697F, 0F, -6.824F, -1.779F, 0F, -6.824F, -1.779F, -4.568F, 0F, -1.697F, -4.568F); // Gas cell
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(11.226F, -2.906F, -0.716F, 9, 3, 6, 0F, 0F, -0.082F, 0F, -6.824F, 0F, 0F, -6.824F, 0F, -4.568F, 0F, -0.082F, -4.568F, 0F, -2.339F, 0F, -6.824F, -2.339F, 0F, -6.824F, -2.339F, -4.568F, 0F, -2.339F, -4.568F); // Gas cell
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(11.226F, -2.245F, -0.716F, 9, 2, 6, 0F, 0F, 0F, 0F, -6.824F, 0F, 0F, -6.824F, 0F, -4.568F, 0F, 0F, -4.568F, 0F, -1.78F, -0.176F, -6.824F, -1.78F, -0.176F, -6.824F, -1.78F, -4.744F, 0F, -1.78F, -4.744F); // Gas cell
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(23.485F / 16F, 2.631F / 16F, 0F);

		barrelAttachPoint = new Vector3f(23.485F / 16F, 2.631F / 16F, 0F);
		scopeAttachPoint = new Vector3f(6.129F / 16F, 3.636F / 16F, 0F);
		gripAttachPoint = new Vector3f(13.154F / 16F, 1.116F / 16F, 0F);
		stockAttachPoint = new Vector3f(-8.058F / 16F, 2.631F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
