// This file is for Flan's Flying Mod Version 4.0.x+

// Model: E11

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelE11 extends ModelGun //Same as Filename
{
	int textureX = 192;
	int textureY = 192;

	public ModelE11() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[281];
		gunModel[0] = new ModelRendererTurbo(this, 138, 34, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 164, 47, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 168, 47, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 24, 62, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 152, 65, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 20, 73, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 56, 83, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 186, 90, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 0, 91, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 4, 91, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 8, 91, textureX, textureY); // Muzzle
		gunModel[11] = new ModelRendererTurbo(this, 12, 91, textureX, textureY); // Muzzle
		gunModel[12] = new ModelRendererTurbo(this, 146, 79, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 172, 87, textureX, textureY); // Bore
		gunModel[14] = new ModelRendererTurbo(this, 178, 87, textureX, textureY); // Bore
		gunModel[15] = new ModelRendererTurbo(this, 184, 20, textureX, textureY); // Muzzle
		gunModel[16] = new ModelRendererTurbo(this, 108, 55, textureX, textureY); // Muzzle
		gunModel[17] = new ModelRendererTurbo(this, 120, 55, textureX, textureY); // Muzzle
		gunModel[18] = new ModelRendererTurbo(this, 164, 55, textureX, textureY); // Muzzle
		gunModel[19] = new ModelRendererTurbo(this, 142, 82, textureX, textureY); // Muzzle
		gunModel[20] = new ModelRendererTurbo(this, 182, 25, textureX, textureY); // Muzzle ring
		gunModel[21] = new ModelRendererTurbo(this, 80, 56, textureX, textureY); // Muzzle ring
		gunModel[22] = new ModelRendererTurbo(this, 28, 57, textureX, textureY); // Muzzle ring
		gunModel[23] = new ModelRendererTurbo(this, 40, 57, textureX, textureY); // Muzzle ring
		gunModel[24] = new ModelRendererTurbo(this, 70, 68, textureX, textureY); // Muzzle ring
		gunModel[25] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Barrel jacket
		gunModel[26] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel jacket
		gunModel[27] = new ModelRendererTurbo(this, 0, 7, textureX, textureY); // Barrel jacket
		gunModel[28] = new ModelRendererTurbo(this, 0, 14, textureX, textureY); // Barrel jacket
		gunModel[29] = new ModelRendererTurbo(this, 0, 27, textureX, textureY); // Barrel jacket
		gunModel[30] = new ModelRendererTurbo(this, 120, 9, textureX, textureY); // Cooling fin
		gunModel[31] = new ModelRendererTurbo(this, 120, 12, textureX, textureY); // Cooling fin
		gunModel[32] = new ModelRendererTurbo(this, 120, 12, textureX, textureY); // Cooling fin
		gunModel[33] = new ModelRendererTurbo(this, 120, 15, textureX, textureY); // Cooling fin
		gunModel[34] = new ModelRendererTurbo(this, 120, 18, textureX, textureY); // Cooling fin
		gunModel[35] = new ModelRendererTurbo(this, 132, 55, textureX, textureY); // Front sight
		gunModel[36] = new ModelRendererTurbo(this, 52, 57, textureX, textureY); // Front sight
		gunModel[37] = new ModelRendererTurbo(this, 188, 58, textureX, textureY); // Front sight
		gunModel[38] = new ModelRendererTurbo(this, 16, 91, textureX, textureY); // Front sight
		gunModel[39] = new ModelRendererTurbo(this, 28, 50, textureX, textureY); // Front sight
		gunModel[40] = new ModelRendererTurbo(this, 132, 55, textureX, textureY); // Front sight
		gunModel[41] = new ModelRendererTurbo(this, 52, 57, textureX, textureY); // Front sight
		gunModel[42] = new ModelRendererTurbo(this, 188, 58, textureX, textureY); // Front sight
		gunModel[43] = new ModelRendererTurbo(this, 16, 91, textureX, textureY); // Front sight
		gunModel[44] = new ModelRendererTurbo(this, 28, 50, textureX, textureY); // Front sight
		gunModel[45] = new ModelRendererTurbo(this, 24, 59, textureX, textureY); // Front sight
		gunModel[46] = new ModelRendererTurbo(this, 60, 79, textureX, textureY); // Front sight
		gunModel[47] = new ModelRendererTurbo(this, 70, 79, textureX, textureY); // Front sight
		gunModel[48] = new ModelRendererTurbo(this, 80, 79, textureX, textureY); // Front sight
		gunModel[49] = new ModelRendererTurbo(this, 120, 5, textureX, textureY); // Folded stock
		gunModel[50] = new ModelRendererTurbo(this, 120, 0, textureX, textureY); // Folded stock
		gunModel[51] = new ModelRendererTurbo(this, 80, 82, textureX, textureY); // Folded stock
		gunModel[52] = new ModelRendererTurbo(this, 172, 74, textureX, textureY); // Stock clip
		gunModel[53] = new ModelRendererTurbo(this, 182, 74, textureX, textureY); // Stock clip
		gunModel[54] = new ModelRendererTurbo(this, 20, 75, textureX, textureY); // Stock clip
		gunModel[55] = new ModelRendererTurbo(this, 60, 64, textureX, textureY); // Stock arm
		gunModel[56] = new ModelRendererTurbo(this, 162, 82, textureX, textureY); // Stock arm
		gunModel[57] = new ModelRendererTurbo(this, 56, 85, textureX, textureY); // Stock arm
		gunModel[58] = new ModelRendererTurbo(this, 30, 75, textureX, textureY); // Stock arm
		gunModel[59] = new ModelRendererTurbo(this, 90, 70, textureX, textureY); // Stock arm
		gunModel[60] = new ModelRendererTurbo(this, 40, 75, textureX, textureY); // Stock arm
		gunModel[61] = new ModelRendererTurbo(this, 88, 82, textureX, textureY); // Stock arm
		gunModel[62] = new ModelRendererTurbo(this, 112, 34, textureX, textureY); // Stock arm
		gunModel[63] = new ModelRendererTurbo(this, 90, 36, textureX, textureY); // Stock arm
		gunModel[64] = new ModelRendererTurbo(this, 60, 68, textureX, textureY); // Stock butt
		gunModel[65] = new ModelRendererTurbo(this, 136, 47, textureX, textureY); // Stock butt
		gunModel[66] = new ModelRendererTurbo(this, 104, 62, textureX, textureY); // Stock butt
		gunModel[67] = new ModelRendererTurbo(this, 178, 49, textureX, textureY); // Stock butt
		gunModel[68] = new ModelRendererTurbo(this, 150, 47, textureX, textureY); // Stock butt
		gunModel[69] = new ModelRendererTurbo(this, 14, 50, textureX, textureY); // Stock butt
		gunModel[70] = new ModelRendererTurbo(this, 80, 68, textureX, textureY); // Stock butt
		gunModel[71] = new ModelRendererTurbo(this, 176, 58, textureX, textureY); // Stock butt
		gunModel[72] = new ModelRendererTurbo(this, 126, 68, textureX, textureY); // Stock butt
		gunModel[73] = new ModelRendererTurbo(this, 100, 70, textureX, textureY); // Stock butt
		gunModel[74] = new ModelRendererTurbo(this, 136, 68, textureX, textureY); // Stock butt
		gunModel[75] = new ModelRendererTurbo(this, 70, 74, textureX, textureY); // Stock butt
		gunModel[76] = new ModelRendererTurbo(this, 50, 75, textureX, textureY); // Stock pivot
		gunModel[77] = new ModelRendererTurbo(this, 60, 75, textureX, textureY); // Stock pivot
		gunModel[78] = new ModelRendererTurbo(this, 90, 75, textureX, textureY); // Stock pivot
		gunModel[79] = new ModelRendererTurbo(this, 90, 79, textureX, textureY); // Stock tube
		gunModel[80] = new ModelRendererTurbo(this, 100, 79, textureX, textureY); // Stock tube
		gunModel[81] = new ModelRendererTurbo(this, 126, 79, textureX, textureY); // Stock tube
		gunModel[82] = new ModelRendererTurbo(this, 74, 50, textureX, textureY); // Magazine housing
		gunModel[83] = new ModelRendererTurbo(this, 162, 68, textureX, textureY); // Magazine housing
		gunModel[84] = new ModelRendererTurbo(this, 136, 79, textureX, textureY); // Magazine housing
		gunModel[85] = new ModelRendererTurbo(this, 20, 91, textureX, textureY); // Magazine hinge
		gunModel[86] = new ModelRendererTurbo(this, 20, 91, textureX, textureY); // Magazine hinge
		gunModel[87] = new ModelRendererTurbo(this, 132, 36, textureX, textureY); // Power cylinder
		gunModel[88] = new ModelRendererTurbo(this, 152, 36, textureX, textureY); // Power cylinder
		gunModel[89] = new ModelRendererTurbo(this, 172, 36, textureX, textureY); // Power cylinder
		gunModel[90] = new ModelRendererTurbo(this, 184, 87, textureX, textureY); // Power cylinder
		gunModel[91] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Power cylinder
		gunModel[92] = new ModelRendererTurbo(this, 6, 88, textureX, textureY); // Power cylinder
		gunModel[93] = new ModelRendererTurbo(this, 184, 87, textureX, textureY); // Power cylinder
		gunModel[94] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Power cylinder
		gunModel[95] = new ModelRendererTurbo(this, 6, 88, textureX, textureY); // Power cylinder
		gunModel[96] = new ModelRendererTurbo(this, 132, 36, textureX, textureY); // Power cylinder
		gunModel[97] = new ModelRendererTurbo(this, 152, 36, textureX, textureY); // Power cylinder
		gunModel[98] = new ModelRendererTurbo(this, 172, 36, textureX, textureY); // Power cylinder
		gunModel[99] = new ModelRendererTurbo(this, 184, 87, textureX, textureY); // Power cylinder
		gunModel[100] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Power cylinder
		gunModel[101] = new ModelRendererTurbo(this, 6, 88, textureX, textureY); // Power cylinder
		gunModel[102] = new ModelRendererTurbo(this, 184, 87, textureX, textureY); // Power cylinder
		gunModel[103] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Power cylinder
		gunModel[104] = new ModelRendererTurbo(this, 6, 88, textureX, textureY); // Power cylinder
		gunModel[105] = new ModelRendererTurbo(this, 12, 88, textureX, textureY); // Cylinder bracket
		gunModel[106] = new ModelRendererTurbo(this, 54, 69, textureX, textureY); // Cylinder bracket
		gunModel[107] = new ModelRendererTurbo(this, 18, 88, textureX, textureY); // Cylinder bracket
		gunModel[108] = new ModelRendererTurbo(this, 12, 88, textureX, textureY); // Cylinder bracket
		gunModel[109] = new ModelRendererTurbo(this, 54, 69, textureX, textureY); // Cylinder bracket
		gunModel[110] = new ModelRendererTurbo(this, 18, 88, textureX, textureY); // Cylinder bracket
		gunModel[111] = new ModelRendererTurbo(this, 104, 59, textureX, textureY); // Rail wire
		gunModel[112] = new ModelRendererTurbo(this, 158, 21, textureX, textureY); // Rail wire
		gunModel[113] = new ModelRendererTurbo(this, 168, 18, textureX, textureY); // Rail wire
		gunModel[114] = new ModelRendererTurbo(this, 158, 23, textureX, textureY); // Rail wire
		gunModel[115] = new ModelRendererTurbo(this, 52, 60, textureX, textureY); // Rail wire
		gunModel[116] = new ModelRendererTurbo(this, 188, 61, textureX, textureY); // Rail wire
		gunModel[117] = new ModelRendererTurbo(this, 24, 91, textureX, textureY); // Scope eyepiece
		gunModel[118] = new ModelRendererTurbo(this, 28, 91, textureX, textureY); // Scope eyepiece
		gunModel[119] = new ModelRendererTurbo(this, 32, 91, textureX, textureY); // Scope eyepiece
		gunModel[120] = new ModelRendererTurbo(this, 36, 91, textureX, textureY); // Scope eyepiece
		gunModel[121] = new ModelRendererTurbo(this, 40, 91, textureX, textureY); // Scope eyepiece
		gunModel[122] = new ModelRendererTurbo(this, 44, 91, textureX, textureY); // Scope eyepiece
		gunModel[123] = new ModelRendererTurbo(this, 48, 91, textureX, textureY); // Scope eyepiece
		gunModel[124] = new ModelRendererTurbo(this, 104, 91, textureX, textureY); // Scope eyepiece
		gunModel[125] = new ModelRendererTurbo(this, 108, 91, textureX, textureY); // Scope eyepiece
		gunModel[126] = new ModelRendererTurbo(this, 112, 91, textureX, textureY); // Scope eyepiece
		gunModel[127] = new ModelRendererTurbo(this, 116, 91, textureX, textureY); // Scope eyepiece
		gunModel[128] = new ModelRendererTurbo(this, 126, 91, textureX, textureY); // Scope eyepiece
		gunModel[129] = new ModelRendererTurbo(this, 156, 59, textureX, textureY); // Scope eyepiece
		gunModel[130] = new ModelRendererTurbo(this, 100, 75, textureX, textureY); // Scope eyepiece
		gunModel[131] = new ModelRendererTurbo(this, 0, 76, textureX, textureY); // Scope eyepiece
		gunModel[132] = new ModelRendererTurbo(this, 10, 76, textureX, textureY); // Scope eyepiece
		gunModel[133] = new ModelRendererTurbo(this, 168, 62, textureX, textureY); // Scope eyepiece
		gunModel[134] = new ModelRendererTurbo(this, 24, 88, textureX, textureY); // Scope lens
		gunModel[135] = new ModelRendererTurbo(this, 30, 88, textureX, textureY); // Scope lens
		gunModel[136] = new ModelRendererTurbo(this, 36, 88, textureX, textureY); // Scope lens
		gunModel[137] = new ModelRendererTurbo(this, 170, 82, textureX, textureY); // Scope
		gunModel[138] = new ModelRendererTurbo(this, 172, 68, textureX, textureY); // Scope
		gunModel[139] = new ModelRendererTurbo(this, 182, 68, textureX, textureY); // Scope
		gunModel[140] = new ModelRendererTurbo(this, 24, 69, textureX, textureY); // Scope
		gunModel[141] = new ModelRendererTurbo(this, 178, 82, textureX, textureY); // Scope
		gunModel[142] = new ModelRendererTurbo(this, 60, 50, textureX, textureY); // Scope
		gunModel[143] = new ModelRendererTurbo(this, 174, 39, textureX, textureY); // Scope
		gunModel[144] = new ModelRendererTurbo(this, 78, 40, textureX, textureY); // Scope
		gunModel[145] = new ModelRendererTurbo(this, 94, 40, textureX, textureY); // Scope
		gunModel[146] = new ModelRendererTurbo(this, 0, 54, textureX, textureY); // Scope
		gunModel[147] = new ModelRendererTurbo(this, 24, 33, textureX, textureY); // Scope
		gunModel[148] = new ModelRendererTurbo(this, 142, 31, textureX, textureY); // Scope
		gunModel[149] = new ModelRendererTurbo(this, 166, 31, textureX, textureY); // Scope
		gunModel[150] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Scope
		gunModel[151] = new ModelRendererTurbo(this, 46, 33, textureX, textureY); // Scope
		gunModel[152] = new ModelRendererTurbo(this, 116, 62, textureX, textureY); // Scope
		gunModel[153] = new ModelRendererTurbo(this, 0, 48, textureX, textureY); // Scope
		gunModel[154] = new ModelRendererTurbo(this, 94, 54, textureX, textureY); // Scope
		gunModel[155] = new ModelRendererTurbo(this, 136, 54, textureX, textureY); // Scope
		gunModel[156] = new ModelRendererTurbo(this, 156, 62, textureX, textureY); // Scope
		gunModel[157] = new ModelRendererTurbo(this, 130, 91, textureX, textureY); // Scope objective
		gunModel[158] = new ModelRendererTurbo(this, 42, 88, textureX, textureY); // Scope objective
		gunModel[159] = new ModelRendererTurbo(this, 48, 88, textureX, textureY); // Scope objective
		gunModel[160] = new ModelRendererTurbo(this, 134, 91, textureX, textureY); // Scope objective
		gunModel[161] = new ModelRendererTurbo(this, 138, 91, textureX, textureY); // Scope objective
		gunModel[162] = new ModelRendererTurbo(this, 134, 88, textureX, textureY); // Scope objective
		gunModel[163] = new ModelRendererTurbo(this, 142, 91, textureX, textureY); // Scope objective
		gunModel[164] = new ModelRendererTurbo(this, 54, 89, textureX, textureY); // Scope objective
		gunModel[165] = new ModelRendererTurbo(this, 146, 91, textureX, textureY); // Scope objective
		gunModel[166] = new ModelRendererTurbo(this, 150, 91, textureX, textureY); // Scope objective
		gunModel[167] = new ModelRendererTurbo(this, 60, 89, textureX, textureY); // Scope objective
		gunModel[168] = new ModelRendererTurbo(this, 66, 89, textureX, textureY); // Scope objective
		gunModel[169] = new ModelRendererTurbo(this, 64, 85, textureX, textureY); // Scope lens
		gunModel[170] = new ModelRendererTurbo(this, 80, 74, textureX, textureY); // Scope lens
		gunModel[171] = new ModelRendererTurbo(this, 126, 74, textureX, textureY); // Scope lens
		gunModel[172] = new ModelRendererTurbo(this, 136, 74, textureX, textureY); // Scope lens
		gunModel[173] = new ModelRendererTurbo(this, 72, 85, textureX, textureY); // Scope lens
		gunModel[174] = new ModelRendererTurbo(this, 146, 68, textureX, textureY); // Scope mount
		gunModel[175] = new ModelRendererTurbo(this, 68, 33, textureX, textureY); // Scope mount
		gunModel[176] = new ModelRendererTurbo(this, 90, 33, textureX, textureY); // Scope mount
		gunModel[177] = new ModelRendererTurbo(this, 132, 34, textureX, textureY); // Counter shaft
		gunModel[178] = new ModelRendererTurbo(this, 132, 34, textureX, textureY); // Counter shaft
		gunModel[179] = new ModelRendererTurbo(this, 112, 87, textureX, textureY); // Counter
		gunModel[180] = new ModelRendererTurbo(this, 96, 82, textureX, textureY); // Counter
		gunModel[181] = new ModelRendererTurbo(this, 142, 87, textureX, textureY); // Counter
		gunModel[182] = new ModelRendererTurbo(this, 178, 54, textureX, textureY); // Counter
		gunModel[183] = new ModelRendererTurbo(this, 80, 46, textureX, textureY); // Counter
		gunModel[184] = new ModelRendererTurbo(this, 14, 55, textureX, textureY); // Counter
		gunModel[185] = new ModelRendererTurbo(this, 32, 45, textureX, textureY); // Counter
		gunModel[186] = new ModelRendererTurbo(this, 0, 38, textureX, textureY); // Counter
		gunModel[187] = new ModelRendererTurbo(this, 48, 45, textureX, textureY); // Counter
		gunModel[188] = new ModelRendererTurbo(this, 162, 79, textureX, textureY); // Rear sight
		gunModel[189] = new ModelRendererTurbo(this, 78, 37, textureX, textureY); // Rear sight
		gunModel[190] = new ModelRendererTurbo(this, 128, 65, textureX, textureY); // Rear sight
		gunModel[191] = new ModelRendererTurbo(this, 140, 65, textureX, textureY); // Rear sight
		gunModel[192] = new ModelRendererTurbo(this, 0, 80, textureX, textureY); // Rear sight
		gunModel[193] = new ModelRendererTurbo(this, 168, 65, textureX, textureY); // Rear sight
		gunModel[194] = new ModelRendererTurbo(this, 180, 65, textureX, textureY); // Rear sight
		gunModel[195] = new ModelRendererTurbo(this, 104, 67, textureX, textureY); // Rear sight
		gunModel[196] = new ModelRendererTurbo(this, 34, 69, textureX, textureY); // End cap
		gunModel[197] = new ModelRendererTurbo(this, 94, 46, textureX, textureY); // End cap
		gunModel[198] = new ModelRendererTurbo(this, 108, 47, textureX, textureY); // End cap
		gunModel[199] = new ModelRendererTurbo(this, 122, 47, textureX, textureY); // End cap
		gunModel[200] = new ModelRendererTurbo(this, 44, 69, textureX, textureY); // End cap
		gunModel[201] = new ModelRendererTurbo(this, 32, 49, textureX, textureY); // End cap
		gunModel[202] = new ModelRendererTurbo(this, 24, 37, textureX, textureY); // End cap
		gunModel[203] = new ModelRendererTurbo(this, 42, 37, textureX, textureY); // End cap
		gunModel[204] = new ModelRendererTurbo(this, 60, 37, textureX, textureY); // End cap
		gunModel[205] = new ModelRendererTurbo(this, 46, 49, textureX, textureY); // End cap
		gunModel[206] = new ModelRendererTurbo(this, 92, 59, textureX, textureY); // End cap
		gunModel[207] = new ModelRendererTurbo(this, 110, 39, textureX, textureY); // End cap
		gunModel[208] = new ModelRendererTurbo(this, 126, 39, textureX, textureY); // End cap
		gunModel[209] = new ModelRendererTurbo(this, 142, 39, textureX, textureY); // End cap
		gunModel[210] = new ModelRendererTurbo(this, 132, 59, textureX, textureY); // End cap
		gunModel[211] = new ModelRendererTurbo(this, 10, 80, textureX, textureY); // End latch
		gunModel[212] = new ModelRendererTurbo(this, 60, 82, textureX, textureY); // End latch
		gunModel[213] = new ModelRendererTurbo(this, 70, 82, textureX, textureY); // End latch
		gunModel[214] = new ModelRendererTurbo(this, 154, 91, textureX, textureY); // Sling ring
		gunModel[215] = new ModelRendererTurbo(this, 128, 62, textureX, textureY); // Sling ring
		gunModel[216] = new ModelRendererTurbo(this, 20, 70, textureX, textureY); // Sling ring
		gunModel[217] = new ModelRendererTurbo(this, 158, 91, textureX, textureY); // Sling ring
		gunModel[218] = new ModelRendererTurbo(this, 162, 91, textureX, textureY); // Sling bar
		gunModel[219] = new ModelRendererTurbo(this, 112, 80, textureX, textureY); // Sling bar
		gunModel[220] = new ModelRendererTurbo(this, 166, 91, textureX, textureY); // Sling bar
		gunModel[221] = new ModelRendererTurbo(this, 28, 55, textureX, textureY); // Sling bar
		gunModel[222] = new ModelRendererTurbo(this, 142, 28, textureX, textureY); // Sling bar
		gunModel[223] = new ModelRendererTurbo(this, 42, 55, textureX, textureY); // Sling bar
		gunModel[224] = new ModelRendererTurbo(this, 116, 67, textureX, textureY); // Trigger frame
		gunModel[225] = new ModelRendererTurbo(this, 118, 21, textureX, textureY); // Trigger frame
		gunModel[226] = new ModelRendererTurbo(this, 152, 67, textureX, textureY); // Trigger frame
		gunModel[227] = new ModelRendererTurbo(this, 68, 63, textureX, textureY); // Trigger frame
		gunModel[228] = new ModelRendererTurbo(this, 144, 59, textureX, textureY); // Trigger frame
		gunModel[229] = new ModelRendererTurbo(this, 0, 70, textureX, textureY); // Trigger frame
		gunModel[230] = new ModelRendererTurbo(this, 172, 78, textureX, textureY); // Trigger frame
		gunModel[231] = new ModelRendererTurbo(this, 182, 78, textureX, textureY); // Trigger frame
		gunModel[232] = new ModelRendererTurbo(this, 0, 83, textureX, textureY); // Trigger frame
		gunModel[233] = new ModelRendererTurbo(this, 20, 79, textureX, textureY); // Trigger frame
		gunModel[234] = new ModelRendererTurbo(this, 10, 70, textureX, textureY); // Trigger frame
		gunModel[235] = new ModelRendererTurbo(this, 8, 83, textureX, textureY); // Trigger frame
		gunModel[236] = new ModelRendererTurbo(this, 20, 79, textureX, textureY); // Trigger frame
		gunModel[237] = new ModelRendererTurbo(this, 68, 55, textureX, textureY); // Trigger frame
		gunModel[238] = new ModelRendererTurbo(this, 16, 38, textureX, textureY); // Trigger frame
		gunModel[239] = new ModelRendererTurbo(this, 174, 45, textureX, textureY); // Trigger frame
		gunModel[240] = new ModelRendererTurbo(this, 158, 39, textureX, textureY); // Trigger frame
		gunModel[241] = new ModelRendererTurbo(this, 64, 46, textureX, textureY); // Trigger frame
		gunModel[242] = new ModelRendererTurbo(this, 80, 63, textureX, textureY); // Screw
		gunModel[243] = new ModelRendererTurbo(this, 24, 64, textureX, textureY); // Screw
		gunModel[244] = new ModelRendererTurbo(this, 36, 64, textureX, textureY); // Screw
		gunModel[245] = new ModelRendererTurbo(this, 48, 64, textureX, textureY); // Frame pin
		gunModel[246] = new ModelRendererTurbo(this, 0, 65, textureX, textureY); // Frame pin
		gunModel[247] = new ModelRendererTurbo(this, 48, 64, textureX, textureY); // Frame pin
		gunModel[248] = new ModelRendererTurbo(this, 112, 83, textureX, textureY); // Selector
		gunModel[249] = new ModelRendererTurbo(this, 178, 90, textureX, textureY); // Selector
		gunModel[250] = new ModelRendererTurbo(this, 112, 83, textureX, textureY); // Selector
		gunModel[251] = new ModelRendererTurbo(this, 178, 90, textureX, textureY); // Selector
		gunModel[252] = new ModelRendererTurbo(this, 12, 65, textureX, textureY); // Selector
		gunModel[253] = new ModelRendererTurbo(this, 92, 65, textureX, textureY); // Selector
		gunModel[254] = new ModelRendererTurbo(this, 12, 65, textureX, textureY); // Selector
		gunModel[255] = new ModelRendererTurbo(this, 166, 87, textureX, textureY); // Trigger guard
		gunModel[256] = new ModelRendererTurbo(this, 110, 70, textureX, textureY); // Trigger guard
		gunModel[257] = new ModelRendererTurbo(this, 110, 75, textureX, textureY); // Trigger guard
		gunModel[258] = new ModelRendererTurbo(this, 186, 82, textureX, textureY); // Trigger guard
		gunModel[259] = new ModelRendererTurbo(this, 120, 87, textureX, textureY); // Trigger guard
		gunModel[260] = new ModelRendererTurbo(this, 72, 89, textureX, textureY); // Trigger
		gunModel[261] = new ModelRendererTurbo(this, 172, 90, textureX, textureY); // Trigger
		gunModel[262] = new ModelRendererTurbo(this, 182, 90, textureX, textureY); // Trigger
		gunModel[263] = new ModelRendererTurbo(this, 16, 83, textureX, textureY); // Grip
		gunModel[264] = new ModelRendererTurbo(this, 24, 83, textureX, textureY); // Grip
		gunModel[265] = new ModelRendererTurbo(this, 150, 54, textureX, textureY); // Grip
		gunModel[266] = new ModelRendererTurbo(this, 104, 82, textureX, textureY); // Grip
		gunModel[267] = new ModelRendererTurbo(this, 126, 82, textureX, textureY); // Grip
		gunModel[268] = new ModelRendererTurbo(this, 176, 0, textureX, textureY); // Grip
		gunModel[269] = new ModelRendererTurbo(this, 32, 83, textureX, textureY); // Grip
		gunModel[270] = new ModelRendererTurbo(this, 150, 87, textureX, textureY); // Grip
		gunModel[271] = new ModelRendererTurbo(this, 16, 45, textureX, textureY); // Grip
		gunModel[272] = new ModelRendererTurbo(this, 40, 83, textureX, textureY); // Grip
		gunModel[273] = new ModelRendererTurbo(this, 134, 82, textureX, textureY); // Grip
		gunModel[274] = new ModelRendererTurbo(this, 164, 49, textureX, textureY); // Grip
		gunModel[275] = new ModelRendererTurbo(this, 48, 83, textureX, textureY); // Grip
		gunModel[276] = new ModelRendererTurbo(this, 158, 87, textureX, textureY); // Grip
		gunModel[277] = new ModelRendererTurbo(this, 162, 74, textureX, textureY); // Grip
		gunModel[278] = new ModelRendererTurbo(this, 30, 79, textureX, textureY); // Screw
		gunModel[279] = new ModelRendererTurbo(this, 40, 79, textureX, textureY); // Screw
		gunModel[280] = new ModelRendererTurbo(this, 50, 79, textureX, textureY); // Screw

		gunModel[0].addShapeBox(10.373F, -3.653F, -0.093F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.786F, 0F, 0F, -0.786F, 0F, -0.814F, 0F, 0F, -0.814F, 0F, -0.854F, -0.039F, -0.786F, -0.854F, -0.039F, -0.786F, -0.854F, -0.853F, 0F, -0.854F, -0.853F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(10.373F, -3.653F, 0.054F, 1, 1, 1, 0F, 0F, 0F, -0.039F, -0.786F, 0F, -0.039F, -0.786F, -0.093F, -0.8F, 0F, -0.093F, -0.8F, 0F, -0.854F, 0F, -0.786F, -0.854F, 0F, -0.786F, -0.8F, -0.908F, 0F, -0.8F, -0.908F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(10.373F, -3.56F, 0.146F, 1, 1, 1, 0F, 0F, 0F, -0.108F, -0.786F, 0F, -0.108F, -0.786F, -0.16F, -0.799F, 0F, -0.16F, -0.799F, 0F, -0.893F, 0F, -0.786F, -0.893F, 0F, -0.786F, -0.8F, -0.946F, 0F, -0.8F, -0.946F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(10.373F, -3.4F, 0.2F, 1, 1, 1, 0F, 0F, 0F, -0.147F, -0.786F, 0F, -0.147F, -0.786F, -0.186F, -0.853F, 0F, -0.186F, -0.853F, 0F, -0.96F, 0F, -0.786F, -0.96F, 0F, -0.786F, -0.853F, -1F, 0F, -0.853F, -1F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(10.373F, -3.253F, 0.146F, 1, 1, 1, 0F, 0F, -0.039F, -0.201F, -0.786F, -0.039F, -0.201F, -0.786F, -0.2F, -0.892F, 0F, -0.2F, -0.892F, 0F, -1F, -0.054F, -0.786F, -1F, -0.054F, -0.786F, -0.907F, -1F, 0F, -0.907F, -1F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(10.373F, -3.16F, 0.054F, 1, 1, 1, 0F, 0F, -0.107F, -0.2F, -0.786F, -0.107F, -0.2F, -0.786F, -0.2F, -0.961F, 0F, -0.2F, -0.961F, 0F, -1F, -0.092F, -0.786F, -1F, -0.092F, -0.786F, -0.947F, -1F, 0F, -0.947F, -1F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(10.373F, -3.107F, -0.093F, 1, 1, 1, 0F, 0F, -0.147F, -0.186F, -0.786F, -0.147F, -0.186F, -0.786F, -0.147F, -1F, 0F, -0.147F, -1F, 0F, -1F, -0.147F, -0.786F, -1F, -0.147F, -0.786F, -1F, -0.961F, 0F, -1F, -0.961F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(10.373F, -3.16F, -0.254F, 1, 1, 1, 0F, 0F, -0.2F, -0.161F, -0.786F, -0.2F, -0.161F, -0.786F, -0.107F, -1F, 0F, -0.107F, -1F, 0F, -0.947F, -0.2F, -0.786F, -0.947F, -0.2F, -0.786F, -1F, -0.892F, 0F, -1F, -0.892F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(10.373F, -3.253F, -0.347F, 1, 1, 1, 0F, 0F, -0.2F, -0.093F, -0.786F, -0.2F, -0.093F, -0.786F, -0.039F, -1F, 0F, -0.039F, -1F, 0F, -0.907F, -0.201F, -0.786F, -0.907F, -0.201F, -0.786F, -1F, -0.853F, 0F, -1F, -0.853F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(10.373F, -3.4F, -0.347F, 1, 1, 1, 0F, 0F, -0.186F, 0F, -0.786F, -0.186F, 0F, -0.786F, 0F, -1F, 0F, 0F, -1F, 0F, -0.853F, -0.147F, -0.786F, -0.853F, -0.147F, -0.786F, -0.96F, -0.853F, 0F, -0.96F, -0.853F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(10.373F, -3.56F, -0.347F, 1, 1, 1, 0F, 0F, -0.16F, 0F, -0.786F, -0.16F, 0F, -0.786F, 0F, -0.907F, 0F, 0F, -0.907F, 0F, -0.8F, -0.147F, -0.786F, -0.8F, -0.147F, -0.786F, -0.893F, -0.799F, 0F, -0.893F, -0.799F); // Muzzle
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(10.373F, -3.653F, -0.254F, 1, 1, 1, 0F, 0F, -0.093F, 0F, -0.786F, -0.093F, 0F, -0.786F, 0F, -0.839F, 0F, 0F, -0.839F, 0F, -0.8F, -0.108F, -0.786F, -0.8F, -0.108F, -0.786F, -0.854F, -0.8F, 0F, -0.854F, -0.8F); // Muzzle
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(10.347F, -3.52F, -0.213F, 1, 1, 2, 0F, 0F, 0F, -0.125F, -0.947F, 0F, -0.125F, -0.947F, 0F, -1.699F, 0F, 0F, -1.699F, 0F, -0.875F, 0F, -0.947F, -0.875F, 0F, -0.947F, -0.875F, -1.574F, 0F, -0.875F, -1.574F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(10.347F, -3.395F, -0.213F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.947F, 0F, 0F, -0.947F, 0F, -1.574F, 0F, 0F, -1.574F, 0F, -0.823F, 0F, -0.947F, -0.823F, 0F, -0.947F, -0.823F, -1.574F, 0F, -0.823F, -1.574F); // Bore
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(10.347F, -3.218F, -0.213F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.947F, 0F, 0F, -0.947F, 0F, -1.574F, 0F, 0F, -1.574F, 0F, -0.875F, -0.125F, -0.947F, -0.875F, -0.125F, -0.947F, -0.875F, -1.699F, 0F, -0.875F, -1.699F); // Bore
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(10.187F, -3.853F, -0.371F, 1, 2, 3, 0F, 0F, 0F, -0.235F, -0.814F, 0F, -0.235F, -0.814F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -1.865F, 0F, -0.814F, -1.865F, 0F, -0.814F, -1.865F, -2.258F, 0F, -1.865F, -2.258F); // Muzzle
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(10.187F, -3.718F, -0.507F, 1, 2, 5, 0F, 0F, 0F, -0.136F, -0.814F, 0F, -0.136F, -0.814F, 0F, -4.122F, 0F, 0F, -4.122F, 0F, -1.764F, 0F, -0.814F, -1.764F, 0F, -0.814F, -1.764F, -3.986F, 0F, -1.764F, -3.986F); // Muzzle
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(10.187F, -3.482F, -0.507F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.814F, 0F, 0F, -0.814F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -1.729F, 0F, -0.814F, -1.729F, 0F, -0.814F, -1.729F, -3.986F, 0F, -1.729F, -3.986F); // Muzzle
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(10.187F, -3.211F, -0.507F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.814F, 0F, 0F, -0.814F, 0F, -3.986F, 0F, 0F, -3.986F, 0F, -1.765F, -0.136F, -0.814F, -1.765F, -0.136F, -0.814F, -1.765F, -4.122F, 0F, -1.765F, -4.122F); // Muzzle
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(10.187F, -2.976F, -0.371F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.814F, 0F, 0F, -0.814F, 0F, -2.258F, 0F, 0F, -2.258F, 0F, -1.864F, -0.235F, -0.814F, -1.864F, -0.235F, -0.814F, -1.864F, -2.493F, 0F, -1.864F, -2.493F); // Muzzle
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(10.053F, -3.933F, -0.429F, 1, 2, 4, 0F, 0F, 0F, -0.272F, -0.866F, 0F, -0.272F, -0.866F, 0F, -3.414F, 0F, 0F, -3.414F, 0F, -1.843F, 0F, -0.866F, -1.843F, 0F, -0.866F, -1.843F, -3.142F, 0F, -1.843F, -3.142F); // Muzzle ring
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(10.053F, -3.776F, -0.587F, 1, 2, 5, 0F, 0F, 0F, -0.158F, -0.866F, 0F, -0.158F, -0.866F, 0F, -3.984F, 0F, 0F, -3.984F, 0F, -1.728F, 0F, -0.866F, -1.728F, 0F, -0.866F, -1.728F, -3.826F, 0F, -1.728F, -3.826F); // Muzzle ring
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(10.053F, -3.504F, -0.587F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -3.826F, 0F, 0F, -3.826F, 0F, -1.685F, 0F, -0.866F, -1.685F, 0F, -0.866F, -1.685F, -3.826F, 0F, -1.685F, -3.826F); // Muzzle ring
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(10.053F, -3.189F, -0.587F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -3.826F, 0F, 0F, -3.826F, 0F, -1.728F, -0.158F, -0.866F, -1.728F, -0.158F, -0.866F, -1.728F, -3.984F, 0F, -1.728F, -3.984F); // Muzzle ring
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(10.053F, -2.917F, -0.429F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -3.142F, 0F, 0F, -3.142F, 0F, -1.843F, -0.272F, -0.866F, -1.843F, -0.272F, -0.866F, -1.843F, -3.414F, 0F, -1.843F, -3.414F); // Muzzle ring
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(-3.547F, -3.893F, -0.4F, 55, 2, 4, 0F, 0F, 0F, -0.254F, -41.4F, 0F, -0.254F, -41.4F, 0F, -3.454F, 0F, 0F, -3.454F, 0F, -1.854F, 0F, -41.4F, -1.854F, 0F, -41.4F, -1.854F, -3.2F, 0F, -1.854F, -3.2F); // Barrel jacket
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(-3.547F, -3.747F, -0.547F, 55, 2, 5, 0F, 0F, 0F, -0.147F, -41.4F, 0F, -0.147F, -41.4F, 0F, -4.053F, 0F, 0F, -4.053F, 0F, -1.746F, 0F, -41.4F, -1.746F, 0F, -41.4F, -1.746F, -3.906F, 0F, -1.746F, -3.906F); // Barrel jacket
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(-3.547F, -3.493F, -0.547F, 55, 2, 5, 0F, 0F, 0F, 0F, -41.4F, 0F, 0F, -41.4F, 0F, -3.906F, 0F, 0F, -3.906F, 0F, -1.707F, 0F, -41.4F, -1.707F, 0F, -41.4F, -1.707F, -3.906F, 0F, -1.707F, -3.906F); // Barrel jacket
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(-3.547F, -3.2F, -0.547F, 55, 2, 5, 0F, 0F, 0F, 0F, -41.4F, 0F, 0F, -41.4F, 0F, -3.906F, 0F, 0F, -3.906F, 0F, -1.746F, -0.147F, -41.4F, -1.746F, -0.147F, -41.4F, -1.746F, -4.053F, 0F, -1.746F, -4.053F); // Barrel jacket
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(-3.547F, -2.946F, -0.4F, 55, 2, 4, 0F, 0F, 0F, 0F, -41.4F, 0F, 0F, -41.4F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -1.854F, -0.254F, -41.4F, -1.854F, -0.254F, -41.4F, -1.854F, -3.454F, 0F, -1.854F, -3.454F); // Barrel jacket
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(3.813F, -4.12F, -0.06F, 23, 2, 1, 0F, -0.214F, 0F, 0F, -17.64F, 0F, 0F, -17.64F, 0F, -0.88F, -0.214F, 0F, -0.88F, 0F, -1.733F, 0F, -17.426F, -1.733F, 0F, -17.426F, -1.733F, -0.88F, 0F, -1.733F, -0.88F); // Cooling fin
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(3.813F, -3.993F, 0.265F, 23, 2, 1, 0F, -0.214F, 0F, -0.164F, -17.64F, 0F, -0.164F, -17.64F, -0.074F, -0.742F, -0.214F, -0.074F, -0.742F, 0F, -1.79F, 0F, -17.426F, -1.79F, 0F, -17.426F, -1.716F, -0.906F, 0F, -1.716F, -0.906F); // Cooling fin
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(3.813F, -3.993F, -0.523F, 23, 2, 1, 0F, -0.214F, -0.074F, 0F, -17.64F, -0.074F, 0F, -17.64F, 0F, -0.906F, -0.214F, 0F, -0.906F, 0F, -1.716F, -0.164F, -17.426F, -1.716F, -0.164F, -17.426F, -1.79F, -0.742F, 0F, -1.79F, -0.742F); // Cooling fin
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(3.813F, -3.566F, 0.483F, 23, 2, 1, 0F, -0.214F, 0F, -0.261F, -17.64F, 0F, -0.261F, -17.64F, -0.117F, -0.714F, -0.214F, -0.117F, -0.714F, 0F, -1.945F, 0F, -17.426F, -1.945F, 0F, -17.426F, -1.827F, -0.975F, 0F, -1.827F, -0.975F); // Cooling fin
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(3.813F, -3.566F, -0.769F, 23, 2, 1, 0F, -0.214F, -0.117F, 0F, -17.64F, -0.117F, 0F, -17.64F, 0F, -0.975F, -0.214F, 0F, -0.975F, 0F, -1.827F, -0.261F, -17.426F, -1.827F, -0.261F, -17.426F, -1.945F, -0.714F, 0F, -1.945F, -0.714F); // Cooling fin
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(9.967F, -4.145F, 0.107F, 1, 2, 1, 0F, -0.006F, -0.024F, 0F, -0.887F, 0F, 0F, -0.887F, 0F, -0.934F, -0.006F, -0.024F, -0.934F, 0F, -1.668F, 0F, -0.88F, -1.668F, 0F, -0.88F, -1.668F, -0.934F, 0F, -1.668F, -0.934F); // Front sight
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(9.857F, -4.432F, 0.107F, 1, 2, 1, 0F, 0F, -0.064F, 0F, -0.928F, 0F, 0F, -0.928F, 0F, -0.934F, 0F, -0.064F, -0.934F, -0.116F, -1.689F, 0F, -0.777F, -1.713F, 0F, -0.777F, -1.713F, -0.934F, -0.116F, -1.689F, -0.934F); // Front sight
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(9.702F, -4.548F, 0.107F, 1, 2, 1, 0F, -0.009F, -0.109F, 0F, -1F, 0F, 0F, -1F, 0F, -0.934F, -0.009F, -0.109F, -0.934F, -0.155F, -1.82F, 0F, -0.773F, -1.884F, 0F, -0.773F, -1.884F, -0.934F, -0.155F, -1.82F, -0.934F); // Front sight
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(9.512F, -4.548F, 0.107F, 1, 1, 1, 0F, -0.19F, 0F, 0F, -0.801F, -0.109F, 0F, -0.801F, -0.109F, -0.934F, -0.19F, 0F, -0.934F, 0F, -0.842F, 0F, -0.877F, -0.809F, 0F, -0.877F, -0.809F, -0.934F, 0F, -0.842F, -0.934F); // Front sight
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(9.474F, -4.39F, 0.107F, 1, 3, 1, 0F, -0.038F, 0F, 0F, -0.839F, -0.033F, 0F, -0.839F, -0.033F, -0.934F, -0.038F, 0F, -0.934F, 0F, -2.454F, 0F, -0.881F, -2.446F, 0F, -0.881F, -2.446F, -0.934F, 0F, -2.454F, -0.934F); // Front sight
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(9.967F, -4.145F, -0.173F, 1, 2, 1, 0F, -0.006F, -0.024F, 0F, -0.887F, 0F, 0F, -0.887F, 0F, -0.934F, -0.006F, -0.024F, -0.934F, 0F, -1.668F, 0F, -0.88F, -1.668F, 0F, -0.88F, -1.668F, -0.934F, 0F, -1.668F, -0.934F); // Front sight
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(9.857F, -4.432F, -0.173F, 1, 2, 1, 0F, 0F, -0.064F, 0F, -0.928F, 0F, 0F, -0.928F, 0F, -0.934F, 0F, -0.064F, -0.934F, -0.116F, -1.689F, 0F, -0.777F, -1.713F, 0F, -0.777F, -1.713F, -0.934F, -0.116F, -1.689F, -0.934F); // Front sight
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(9.702F, -4.548F, -0.173F, 1, 2, 1, 0F, -0.009F, -0.109F, 0F, -1F, 0F, 0F, -1F, 0F, -0.934F, -0.009F, -0.109F, -0.934F, -0.155F, -1.82F, 0F, -0.773F, -1.884F, 0F, -0.773F, -1.884F, -0.934F, -0.155F, -1.82F, -0.934F); // Front sight
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(9.512F, -4.548F, -0.173F, 1, 1, 1, 0F, -0.19F, 0F, 0F, -0.801F, -0.109F, 0F, -0.801F, -0.109F, -0.934F, -0.19F, 0F, -0.934F, 0F, -0.842F, 0F, -0.877F, -0.809F, 0F, -0.877F, -0.809F, -0.934F, 0F, -0.842F, -0.934F); // Front sight
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(9.474F, -4.39F, -0.173F, 1, 3, 1, 0F, -0.038F, 0F, 0F, -0.839F, -0.033F, 0F, -0.839F, -0.033F, -0.934F, -0.038F, 0F, -0.934F, 0F, -2.454F, 0F, -0.881F, -2.446F, 0F, -0.881F, -2.446F, -0.934F, 0F, -2.454F, -0.934F); // Front sight
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(9.733F, -4.293F, -0.053F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -0.894F, 0F, 0F, -0.894F, 0F, -1.52F, 0F, -0.866F, -1.52F, 0F, -0.866F, -1.52F, -0.894F, 0F, -1.52F, -0.894F); // Front sight
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(9.493F, -3.973F, -0.2F, 3, 1, 2, 0F, 0F, 0F, -0.032F, -2.413F, 0F, -0.032F, -2.413F, 0F, -1.632F, 0F, 0F, -1.632F, 0F, -0.96F, 0F, -2.413F, -0.96F, 0F, -2.413F, -0.96F, -1.6F, 0F, -0.96F, -1.6F); // Front sight
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(9.493F, -3.933F, -0.2F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.413F, 0F, 0F, -2.413F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -0.894F, 0F, -2.413F, -0.894F, 0F, -2.413F, -0.894F, -1.6F, 0F, -0.894F, -1.6F); // Front sight
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(9.493F, -3.827F, -0.2F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.413F, 0F, 0F, -2.413F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -0.96F, -0.032F, -2.413F, -0.96F, -0.032F, -2.413F, -0.96F, -1.632F, 0F, -0.96F, -1.632F); // Front sight
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(3.693F, -2.747F, -0.28F, 25, 1, 3, 0F, 0F, -0.027F, -0.053F, -18.906F, 0F, -0.053F, -18.906F, 0F, -2.493F, 0F, -0.027F, -2.493F, 0F, -0.906F, 0F, -18.906F, -0.933F, 0F, -18.906F, -0.933F, -2.44F, 0F, -0.906F, -2.44F); // Folded stock
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(3.693F, -2.68F, -0.28F, 25, 2, 3, 0F, 0F, -0.027F, 0F, -18.906F, 0F, 0F, -18.906F, 0F, -2.44F, 0F, -0.027F, -2.44F, 0F, -1.547F, 0F, -18.906F, -1.627F, 0F, -18.906F, -1.627F, -2.44F, 0F, -1.547F, -2.44F); // Folded stock
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(3.693F, -2.307F, -0.28F, 1, 25, 3, 0F, -6.094F, 0F, 0F, 5.094F, -0.067F, -0.053F, 5.094F, -0.067F, -2.493F, -6.094F, 0F, -2.44F, 0F, -24.92F, 0F, -1F, -24.853F, -0.053F, -1F, -24.853F, -2.493F, 0F, -24.92F, -2.44F); // Folded stock
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(7.867F, -2.84F, -0.36F, 2, 1, 3, 0F, 0F, 0F, -0.043F, -1.64F, 0F, -0.043F, -1.64F, 0F, -2.323F, 0F, 0F, -2.323F, 0F, -0.947F, 0F, -1.64F, -0.947F, 0F, -1.64F, -0.947F, -2.28F, 0F, -0.947F, -2.28F); // Stock clip
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(7.867F, -2.787F, -0.36F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -2.28F, 0F, 0F, -2.28F, 0F, -0.853F, 0F, -1.64F, -0.853F, 0F, -1.64F, -0.853F, -2.28F, 0F, -0.853F, -2.28F); // Stock clip
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(7.867F, -2.64F, -0.36F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.64F, 0F, 0F, -1.64F, 0F, -2.28F, 0F, 0F, -2.28F, 0F, -0.947F, -0.043F, -1.64F, -0.947F, -0.043F, -1.64F, -0.947F, -2.323F, 0F, -0.947F, -2.323F); // Stock clip
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(10.64F, -2.48F, -0.32F, 1, 1, 3, 0F, 0F, -0.067F, 0F, -1F, 0F, -0.053F, -1F, 0F, -2.413F, 0F, -0.067F, -2.36F, -0.16F, -0.827F, 0F, -0.84F, -0.893F, -0.053F, -0.84F, -0.893F, -2.413F, -0.16F, -0.827F, -2.36F); // Stock arm
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(10.64F, -2.413F, -0.32F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.84F, -0.106F, 0F, -0.84F, -0.106F, -2.36F, 0F, 0F, -2.36F, 0F, -1.654F, 0F, -0.84F, -1.787F, 0F, -0.84F, -1.787F, -2.36F, 0F, -1.654F, -2.36F); // Stock arm
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(10.64F, -2.2F, -0.32F, 1, 1, 3, 0F, -0.16F, 0F, 0F, -0.84F, -0.067F, -0.053F, -0.84F, -0.067F, -2.413F, -0.16F, 0F, -2.36F, 0F, -0.867F, 0F, -1F, -0.8F, -0.053F, -1F, -0.8F, -2.413F, 0F, -0.867F, -2.36F); // Stock arm
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(10.16F, -2.48F, -0.32F, 2, 1, 3, 0F, 0F, -0.027F, -0.053F, -1.52F, 0F, -0.053F, -1.52F, 0F, -2.413F, 0F, -0.027F, -2.413F, 0F, -0.907F, 0F, -1.52F, -0.933F, 0F, -1.52F, -0.933F, -2.36F, 0F, -0.907F, -2.36F); // Stock arm
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(10.16F, -2.413F, -0.32F, 2, 2, 3, 0F, 0F, -0.026F, 0F, -1.52F, 0F, 0F, -1.52F, 0F, -2.36F, 0F, -0.026F, -2.36F, 0F, -1.6F, 0F, -1.52F, -1.654F, 0F, -1.52F, -1.654F, -2.36F, 0F, -1.6F, -2.36F); // Stock arm
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(10.16F, -2.067F, -0.32F, 2, 1, 3, 0F, 0F, -0.054F, 0F, -1.52F, 0F, 0F, -1.52F, 0F, -2.36F, 0F, -0.054F, -2.36F, 0F, -0.88F, -0.053F, -1.52F, -0.933F, -0.053F, -1.52F, -0.933F, -2.413F, 0F, -0.88F, -2.413F); // Stock arm
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(8.533F, -2.453F, -0.32F, 1, 7, 3, 0F, -1.627F, 0F, -0.053F, 0.627F, -0.066F, 0F, 0.627F, -0.066F, -2.36F, -1.627F, 0F, -2.413F, 0F, -6.84F, -0.053F, -1F, -6.774F, 0F, -1F, -6.774F, -2.36F, 0F, -6.84F, -2.413F); // Stock arm
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(8.533F, -2.387F, -0.32F, 7, 2, 3, 0F, 0F, -0.16F, 0F, -5.373F, 0F, 0F, -5.373F, 0F, -2.36F, 0F, -0.16F, -2.36F, 0F, -1.573F, 0F, -5.373F, -1.626F, 0F, -5.373F, -1.626F, -2.36F, 0F, -1.573F, -2.36F); // Stock arm
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(8.533F, -2.013F, -0.32F, 7, 1, 3, 0F, 0F, -0.053F, 0F, -5.373F, 0F, 0F, -5.373F, 0F, -2.36F, 0F, -0.053F, -2.36F, 0F, -0.88F, -0.053F, -5.373F, -0.934F, -0.053F, -5.373F, -0.934F, -2.413F, 0F, -0.88F, -2.413F); // Stock arm
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(8.24F, -2.52F, -0.387F, 1, 3, 4, 0F, 0F, -0.067F, 0F, -1F, 0F, -0.054F, -1F, 0F, -3.28F, 0F, -0.067F, -3.226F, -0.48F, -2.787F, 0F, -0.52F, -2.853F, -0.054F, -0.52F, -2.853F, -3.28F, -0.48F, -2.787F, -3.226F); // Stock butt
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(8.24F, -2.453F, -0.387F, 3, 3, 4, 0F, 0F, 0F, 0F, -2.52F, -0.146F, 0F, -2.52F, -0.146F, -3.226F, 0F, 0F, -3.226F, 0F, -2.44F, 0F, -2.52F, -2.507F, 0F, -2.52F, -2.507F, -3.226F, 0F, -2.44F, -3.226F); // Stock butt
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(8.24F, -1.96F, -0.387F, 2, 1, 4, 0F, 0F, -0.067F, 0F, -1.52F, 0F, 0F, -1.52F, 0F, -3.226F, 0F, -0.067F, -3.226F, 0F, -0.867F, -0.054F, -1.52F, -0.933F, -0.054F, -1.52F, -0.933F, -3.28F, 0F, -0.867F, -3.28F); // Stock butt
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(7.733F, -2.56F, -0.387F, 3, 1, 4, 0F, 0F, 0F, -0.054F, -2.493F, -0.04F, -0.054F, -2.493F, -0.04F, -3.28F, 0F, 0F, -3.28F, 0F, -0.933F, 0F, -2.493F, -0.893F, 0F, -2.493F, -0.893F, -3.226F, 0F, -0.933F, -3.226F); // Stock butt
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(7.733F, -2.493F, -0.387F, 3, 3, 4, 0F, 0F, 0F, 0F, -2.493F, -0.04F, 0F, -2.493F, -0.04F, -3.226F, 0F, 0F, -3.226F, 0F, -2.414F, 0F, -2.493F, -2.4F, 0F, -2.493F, -2.4F, -3.226F, 0F, -2.414F, -3.226F); // Stock butt
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(7.733F, -1.907F, -0.387F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.493F, -0.014F, 0F, -2.493F, -0.014F, -3.226F, 0F, 0F, -3.226F, 0F, -0.933F, -0.054F, -2.493F, -0.92F, -0.054F, -2.493F, -0.92F, -3.28F, 0F, -0.933F, -3.28F); // Stock butt
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(7.387F, -2.56F, -0.387F, 1, 2, 4, 0F, -0.346F, 0F, -0.054F, -0.654F, -0.067F, 0F, -0.654F, -0.067F, -3.226F, -0.346F, 0F, -3.28F, 0F, -1.893F, -0.054F, -1F, -1.827F, 0F, -1F, -1.827F, -3.226F, 0F, -1.893F, -3.28F); // Stock butt
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(7.387F, -2.493F, -0.387F, 2, 3, 4, 0F, 0F, -0.106F, 0F, -1.654F, 0F, 0F, -1.654F, 0F, -3.226F, 0F, -0.106F, -3.226F, 0F, -2.507F, 0F, -1.654F, -2.414F, 0F, -1.654F, -2.414F, -3.226F, 0F, -2.507F, -3.226F); // Stock butt
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(7.387F, -2F, -0.387F, 1, 2, 4, 0F, 0F, -0.067F, -0.054F, -1F, 0F, 0F, -1F, 0F, -3.226F, 0F, -0.067F, -3.28F, -0.346F, -1.84F, -0.054F, -0.654F, -1.907F, 0F, -0.654F, -1.907F, -3.226F, -0.346F, -1.84F, -3.28F); // Stock butt
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(7.24F, -2.453F, -0.387F, 1, 1, 4, 0F, -0.147F, 0F, -0.054F, -0.853F, -0.066F, 0F, -0.853F, -0.066F, -3.226F, -0.147F, 0F, -3.28F, 0F, -0.827F, -0.054F, -1F, -0.76F, 0F, -1F, -0.76F, -3.226F, 0F, -0.827F, -3.28F); // Stock butt
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(7.24F, -2.387F, -0.387F, 1, 2, 4, 0F, 0F, -0.174F, 0F, -0.853F, 0F, 0F, -0.853F, 0F, -3.226F, 0F, -0.174F, -3.226F, 0F, -1.76F, 0F, -0.853F, -1.613F, 0F, -0.853F, -1.613F, -3.226F, 0F, -1.76F, -3.226F); // Stock butt
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(7.24F, -2.147F, -0.387F, 1, 1, 4, 0F, 0F, -0.067F, -0.054F, -1F, 0F, 0F, -1F, 0F, -3.226F, 0F, -0.067F, -3.28F, -0.147F, -0.786F, -0.054F, -0.853F, -0.853F, 0F, -0.853F, -0.853F, -3.226F, -0.147F, -0.786F, -3.28F); // Stock butt
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(10.307F, -2.52F, -0.373F, 2, 1, 3, 0F, -0.132F, 0F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -2.254F, -0.132F, 0F, -2.254F, 0F, -0.867F, 0F, -1.547F, -0.867F, 0F, -1.547F, -0.867F, -2.254F, 0F, -0.867F, -2.254F); // Stock pivot
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(10.307F, -2.387F, -0.373F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -2.254F, 0F, 0F, -2.254F, 0F, -0.812F, 0F, -1.547F, -0.812F, 0F, -1.547F, -0.812F, -2.254F, 0F, -0.812F, -2.254F); // Stock pivot
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(10.307F, -2.199F, -0.373F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -2.254F, 0F, 0F, -2.254F, -0.132F, -0.868F, 0F, -1.68F, -0.868F, 0F, -1.68F, -0.868F, -2.254F, -0.132F, -0.868F, -2.254F); // Stock pivot
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(9.733F, -2.707F, -0.147F, 3, 1, 2, 0F, 0F, 0F, -0.086F, -2.493F, 0F, -0.086F, -2.493F, 0F, -1.792F, 0F, 0F, -1.792F, 0F, -0.914F, 0F, -2.493F, -0.914F, 0F, -2.493F, -0.914F, -1.706F, 0F, -0.914F, -1.706F); // Stock tube
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(9.733F, -2.621F, -0.147F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -1.706F, 0F, 0F, -1.706F, 0F, -0.878F, 0F, -2.493F, -0.878F, 0F, -2.493F, -0.878F, -1.706F, 0F, -0.878F, -1.706F); // Stock tube
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(9.733F, -2.499F, -0.147F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -1.706F, 0F, 0F, -1.706F, 0F, -0.914F, -0.086F, -2.493F, -0.914F, -0.086F, -2.493F, -0.914F, -1.792F, 0F, -0.914F, -1.792F); // Stock tube
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(2.4F, -3.68F, 0.373F, 1, 3, 2, 0F, 0F, -0.067F, 0F, -1F, 0F, -0.054F, -1F, 0F, -1.573F, 0F, -0.067F, -1.52F, -0.72F, -2.827F, 0F, -0.28F, -2.893F, -0.054F, -0.28F, -2.893F, -1.573F, -0.72F, -2.827F, -1.52F); // Magazine housing
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(2.4F, -3.613F, 0.373F, 3, 4, 2, 0F, 0F, 0F, 0F, -2.28F, -0.106F, 0F, -2.28F, -0.106F, -1.52F, 0F, 0F, -1.52F, 0F, -3.04F, 0F, -2.28F, -3.04F, 0F, -2.28F, -3.04F, -1.52F, 0F, -3.04F, -1.52F); // Magazine housing
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(2.4F, -2.653F, 0.373F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.28F, 0F, 0F, -2.28F, 0F, -1.52F, 0F, 0F, -1.52F, 0F, -0.934F, -0.054F, -2.28F, -0.934F, -0.054F, -2.28F, -0.934F, -1.573F, 0F, -0.934F, -1.573F); // Magazine housing
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(3.067F, -3.013F, 0.773F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.787F, 0F, 0F, -0.787F, 0F, -0.813F, 0F, 0F, -0.813F, 0F, -0.867F, 0F, -0.787F, -0.867F, 0F, -0.787F, -0.867F, -0.813F, 0F, -0.867F, -0.813F); // Magazine hinge
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(3.067F, -2.747F, 0.773F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.787F, 0F, 0F, -0.787F, 0F, -0.813F, 0F, 0F, -0.813F, 0F, -0.866F, 0F, -0.787F, -0.866F, 0F, -0.787F, -0.866F, -0.813F, 0F, -0.866F, -0.813F); // Magazine hinge
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(2.613F, -3.827F, 0.493F, 8, 1, 2, 0F, 0F, 0F, -0.086F, -6.186F, 0F, -0.086F, -6.186F, 0F, -1.792F, 0F, 0F, -1.792F, 0F, -0.914F, 0F, -6.186F, -0.914F, 0F, -6.186F, -0.914F, -1.706F, 0F, -0.914F, -1.706F); // Power cylinder
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(2.613F, -3.741F, 0.493F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.186F, 0F, 0F, -6.186F, 0F, -1.706F, 0F, 0F, -1.706F, 0F, -0.878F, 0F, -6.186F, -0.878F, 0F, -6.186F, -0.878F, -1.706F, 0F, -0.878F, -1.706F); // Power cylinder
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(2.613F, -3.619F, 0.493F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.186F, 0F, 0F, -6.186F, 0F, -1.706F, 0F, 0F, -1.706F, 0F, -0.914F, -0.086F, -6.186F, -0.914F, -0.086F, -6.186F, -0.914F, -1.792F, 0F, -0.914F, -1.792F); // Power cylinder
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(4.293F, -3.867F, 0.453F, 1, 1, 2, 0F, 0F, 0F, -0.11F, -0.786F, 0F, -0.11F, -0.786F, 0F, -1.736F, 0F, 0F, -1.736F, 0F, -0.89F, 0F, -0.786F, -0.89F, 0F, -0.786F, -0.89F, -1.626F, 0F, -0.89F, -1.626F); // Power cylinder
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(4.293F, -3.757F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.786F, 0F, 0F, -0.786F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.846F, 0F, -0.786F, -0.846F, 0F, -0.786F, -0.846F, -1.626F, 0F, -0.846F, -1.626F); // Power cylinder
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(4.293F, -3.603F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.786F, 0F, 0F, -0.786F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.89F, -0.11F, -0.786F, -0.89F, -0.11F, -0.786F, -0.89F, -1.736F, 0F, -0.89F, -1.736F); // Power cylinder
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(2.587F, -3.867F, 0.453F, 1, 1, 2, 0F, 0F, 0F, -0.11F, -0.787F, 0F, -0.11F, -0.787F, 0F, -1.736F, 0F, 0F, -1.736F, 0F, -0.89F, 0F, -0.787F, -0.89F, 0F, -0.787F, -0.89F, -1.626F, 0F, -0.89F, -1.626F); // Power cylinder
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(2.587F, -3.757F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.787F, 0F, 0F, -0.787F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.846F, 0F, -0.787F, -0.846F, 0F, -0.787F, -0.846F, -1.626F, 0F, -0.846F, -1.626F); // Power cylinder
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(2.587F, -3.603F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.787F, 0F, 0F, -0.787F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.89F, -0.11F, -0.787F, -0.89F, -0.11F, -0.787F, -0.89F, -1.736F, 0F, -0.89F, -1.736F); // Power cylinder
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(2.613F, -4.147F, 0.493F, 8, 1, 2, 0F, 0F, 0F, -0.086F, -6.186F, 0F, -0.086F, -6.186F, 0F, -1.792F, 0F, 0F, -1.792F, 0F, -0.914F, 0F, -6.186F, -0.914F, 0F, -6.186F, -0.914F, -1.706F, 0F, -0.914F, -1.706F); // Power cylinder
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(2.613F, -4.061F, 0.493F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.186F, 0F, 0F, -6.186F, 0F, -1.706F, 0F, 0F, -1.706F, 0F, -0.878F, 0F, -6.186F, -0.878F, 0F, -6.186F, -0.878F, -1.706F, 0F, -0.878F, -1.706F); // Power cylinder
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(2.613F, -3.939F, 0.493F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.186F, 0F, 0F, -6.186F, 0F, -1.706F, 0F, 0F, -1.706F, 0F, -0.914F, -0.086F, -6.186F, -0.914F, -0.086F, -6.186F, -0.914F, -1.792F, 0F, -0.914F, -1.792F); // Power cylinder
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(4.293F, -4.187F, 0.453F, 1, 1, 2, 0F, 0F, 0F, -0.11F, -0.786F, 0F, -0.11F, -0.786F, 0F, -1.736F, 0F, 0F, -1.736F, 0F, -0.89F, 0F, -0.786F, -0.89F, 0F, -0.786F, -0.89F, -1.626F, 0F, -0.89F, -1.626F); // Power cylinder
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(4.293F, -4.077F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.786F, 0F, 0F, -0.786F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.846F, 0F, -0.786F, -0.846F, 0F, -0.786F, -0.846F, -1.626F, 0F, -0.846F, -1.626F); // Power cylinder
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(4.293F, -3.923F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.766F, 0F, 0F, -0.766F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.89F, -0.11F, -0.766F, -0.89F, -0.11F, -0.766F, -0.89F, -1.736F, 0F, -0.89F, -1.736F); // Power cylinder
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(2.587F, -4.187F, 0.453F, 1, 1, 2, 0F, 0F, 0F, -0.11F, -0.787F, 0F, -0.11F, -0.787F, 0F, -1.736F, 0F, 0F, -1.736F, 0F, -0.89F, 0F, -0.787F, -0.89F, 0F, -0.787F, -0.89F, -1.626F, 0F, -0.89F, -1.626F); // Power cylinder
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(2.587F, -4.077F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.787F, 0F, 0F, -0.787F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.846F, 0F, -0.787F, -0.846F, 0F, -0.787F, -0.846F, -1.626F, 0F, -0.846F, -1.626F); // Power cylinder
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(2.567F, -3.923F, 0.453F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.747F, 0F, 0F, -0.747F, 0F, -1.626F, 0F, 0F, -1.626F, 0F, -0.89F, -0.11F, -0.747F, -0.89F, -0.11F, -0.747F, -0.89F, -1.736F, 0F, -0.89F, -1.736F); // Power cylinder
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(4.16F, -4.187F, 0.4F, 1, 1, 2, 0F, 0F, 0F, -0.043F, -0.867F, 0F, -0.043F, -0.867F, 0F, -1.589F, 0F, 0F, -1.589F, 0F, -0.946F, 0F, -0.867F, -0.946F, 0F, -0.867F, -0.946F, -1.547F, 0F, -0.946F, -1.547F); // Cylinder bracket
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(4.16F, -4.133F, 0.4F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.867F, 0F, 0F, -0.867F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -2.387F, 0F, -0.867F, -2.387F, 0F, -0.867F, -2.387F, -1.547F, 0F, -2.387F, -1.547F); // Cylinder bracket
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(4.16F, -3.52F, 0.4F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.867F, 0F, 0F, -0.867F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -0.947F, -0.043F, -0.867F, -0.947F, -0.043F, -0.867F, -0.947F, -1.589F, 0F, -0.947F, -1.589F); // Cylinder bracket
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(2.88F, -4.187F, 0.4F, 1, 1, 2, 0F, 0F, 0F, -0.043F, -0.867F, 0F, -0.043F, -0.867F, 0F, -1.589F, 0F, 0F, -1.589F, 0F, -0.946F, 0F, -0.867F, -0.946F, 0F, -0.867F, -0.946F, -1.547F, 0F, -0.946F, -1.547F); // Cylinder bracket
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(2.88F, -4.133F, 0.4F, 1, 3, 2, 0F, 0F, 0F, 0F, -0.867F, 0F, 0F, -0.867F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -2.387F, 0F, -0.867F, -2.387F, 0F, -0.867F, -2.387F, -1.547F, 0F, -2.387F, -1.547F); // Cylinder bracket
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(2.88F, -3.52F, 0.4F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.867F, 0F, 0F, -0.867F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -0.947F, -0.043F, -0.867F, -0.947F, -0.043F, -0.867F, -0.947F, -1.589F, 0F, -0.947F, -1.589F); // Cylinder bracket
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(4.447F, -4.375F, -0.033F, 1, 2, 1, 0F, -0.026F, -0.11F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -0.934F, -0.026F, -0.11F, -0.934F, 0F, -1.518F, 0F, -0.934F, -1.518F, 0F, -0.934F, -1.518F, -0.934F, 0F, -1.518F, -0.934F); // Rail wire
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(1.626F, -4.375F, -0.033F, 12, 1, 1, 0F, 0F, -0.102F, 0F, -9.139F, 0F, 0F, -9.139F, 0F, -0.934F, 0F, -0.102F, -0.934F, -0.001F, -0.832F, 0F, -9.153F, -0.89F, 0F, -9.153F, -0.89F, -0.934F, -0.001F, -0.832F, -0.934F); // Rail wire
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(-1.04F, -4.273F, -0.033F, 11, 1, 1, 0F, 0F, -0.026F, 0F, -8.334F, 0F, 0F, -8.334F, 0F, -0.934F, 0F, -0.026F, -0.934F, 0F, -0.907F, 0F, -8.333F, -0.934F, 0F, -8.333F, -0.934F, -0.934F, 0F, -0.907F, -0.934F); // Rail wire
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(-3.948F, -4.313F, -0.033F, 12, 1, 1, 0F, 0F, 0F, 0F, -9.092F, -0.066F, 0F, -9.092F, -0.066F, -0.934F, 0F, 0F, -0.934F, -0.003F, -0.934F, 0F, -9.092F, -0.867F, 0F, -9.092F, -0.867F, -0.934F, -0.003F, -0.934F, -0.934F); // Rail wire
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(-4.183F, -4.313F, -0.033F, 1, 2, 1, 0F, -0.235F, 0F, 0F, -0.762F, -0.066F, 0F, -0.762F, -0.066F, -0.934F, -0.235F, 0F, -0.934F, 0F, -1.791F, 0F, -0.954F, -1.743F, 0F, -0.954F, -1.743F, -0.934F, 0F, -1.791F, -0.934F); // Rail wire
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(1.653F, -4.24F, -0.06F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.893F, 0F, 0F, -0.893F, 0F, -0.88F, 0F, 0F, -0.88F, 0F, -1.573F, 0F, -0.893F, -1.573F, 0F, -0.893F, -1.573F, -0.88F, 0F, -1.573F, -0.88F); // Rail wire
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(2.72F, -4.893F, -0.075F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.827F, 0F, 0F, -0.827F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -0.92F, -0.021F, -0.827F, -0.92F, -0.021F, -0.827F, -0.92F, -0.871F, 0F, -0.92F, -0.871F); // Scope eyepiece
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(2.72F, -4.893F, 0.054F, 1, 1, 1, 0F, 0F, 0F, -0.021F, -0.827F, 0F, -0.021F, -0.827F, -0.075F, -0.849F, 0F, -0.075F, -0.849F, 0F, -0.92F, 0F, -0.827F, -0.92F, 0F, -0.827F, -0.867F, -0.908F, 0F, -0.867F, -0.908F); // Scope eyepiece
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(2.72F, -4.818F, 0.146F, 1, 1, 1, 0F, 0F, 0F, -0.059F, -0.827F, 0F, -0.059F, -0.827F, -0.13F, -0.866F, 0F, -0.13F, -0.866F, 0F, -0.942F, 0F, -0.827F, -0.942F, 0F, -0.827F, -0.849F, -0.946F, 0F, -0.849F, -0.946F); // Scope eyepiece
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(2.72F, -4.688F, 0.2F, 1, 1, 1, 0F, 0F, 0F, -0.08F, -0.827F, 0F, -0.08F, -0.827F, -0.15F, -0.92F, 0F, -0.15F, -0.92F, 0F, -0.979F, 0F, -0.827F, -0.979F, 0F, -0.827F, -0.872F, -1F, 0F, -0.872F, -1F); // Scope eyepiece
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(2.72F, -4.56F, 0.146F, 1, 1, 1, 0F, 0F, -0.022F, -0.134F, -0.827F, -0.022F, -0.134F, -0.827F, -0.152F, -0.941F, 0F, -0.152F, -0.941F, 0F, -1F, -0.054F, -0.827F, -1F, -0.054F, -0.827F, -0.907F, -1F, 0F, -0.907F, -1F); // Scope eyepiece
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(2.72F, -4.467F, 0.054F, 1, 1, 1, 0F, 0F, -0.059F, -0.151F, -0.827F, -0.059F, -0.151F, -0.827F, -0.134F, -0.979F, 0F, -0.134F, -0.979F, 0F, -1F, -0.092F, -0.827F, -1F, -0.092F, -0.827F, -0.946F, -1F, 0F, -0.946F, -1F); // Scope eyepiece
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(2.72F, -4.413F, -0.075F, 1, 1, 1, 0F, 0F, -0.08F, -0.15F, -0.827F, -0.08F, -0.15F, -0.827F, -0.08F, -1F, 0F, -0.08F, -1F, 0F, -1F, -0.129F, -0.827F, -1F, -0.129F, -0.827F, -1F, -0.979F, 0F, -1F, -0.979F); // Scope eyepiece
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(2.72F, -4.467F, -0.205F, 1, 1, 1, 0F, 0F, -0.134F, -0.13F, -0.827F, -0.134F, -0.13F, -0.827F, -0.059F, -1F, 0F, -0.059F, -1F, 0F, -0.946F, -0.151F, -0.827F, -0.946F, -0.151F, -0.827F, -1F, -0.941F, 0F, -1F, -0.941F); // Scope eyepiece
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(2.72F, -4.56F, -0.28F, 1, 1, 1, 0F, 0F, -0.152F, -0.075F, -0.827F, -0.152F, -0.075F, -0.827F, -0.022F, -1F, 0F, -0.022F, -1F, 0F, -0.907F, -0.134F, -0.827F, -0.907F, -0.134F, -0.827F, -1F, -0.92F, 0F, -1F, -0.92F); // Scope eyepiece
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(2.72F, -4.688F, -0.28F, 1, 1, 1, 0F, 0F, -0.15F, 0F, -0.827F, -0.15F, 0F, -0.827F, 0F, -1F, 0F, 0F, -1F, 0F, -0.872F, -0.08F, -0.827F, -0.872F, -0.08F, -0.827F, -0.979F, -0.92F, 0F, -0.979F, -0.92F); // Scope eyepiece
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(2.72F, -4.818F, -0.28F, 1, 1, 1, 0F, 0F, -0.13F, 0F, -0.827F, -0.13F, 0F, -0.827F, 0F, -0.925F, 0F, 0F, -0.925F, 0F, -0.849F, -0.08F, -0.827F, -0.849F, -0.08F, -0.827F, -0.942F, -0.866F, 0F, -0.942F, -0.866F); // Scope eyepiece
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(2.72F, -4.893F, -0.205F, 1, 1, 1, 0F, 0F, -0.075F, 0F, -0.827F, -0.075F, 0F, -0.827F, 0F, -0.87F, 0F, 0F, -0.87F, 0F, -0.867F, -0.059F, -0.827F, -0.867F, -0.059F, -0.827F, -0.92F, -0.849F, 0F, -0.92F, -0.849F); // Scope eyepiece
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(2.293F, -4.893F, -0.205F, 2, 1, 2, 0F, 0F, 0F, -0.13F, -1.546F, 0F, -0.13F, -1.546F, 0F, -1.72F, 0F, 0F, -1.72F, 0F, -0.925F, 0F, -1.546F, -0.925F, 0F, -1.546F, -0.925F, -1.59F, 0F, -0.925F, -1.59F); // Scope eyepiece
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(2.293F, -4.818F, -0.28F, 2, 1, 3, 0F, 0F, 0F, -0.075F, -1.546F, 0F, -0.075F, -1.546F, 0F, -2.515F, 0F, 0F, -2.515F, 0F, -0.87F, 0F, -1.546F, -0.87F, 0F, -1.546F, -0.87F, -2.44F, 0F, -0.87F, -2.44F); // Scope eyepiece
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(2.293F, -4.688F, -0.28F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.546F, 0F, 0F, -1.546F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -0.85F, 0F, -1.546F, -0.85F, 0F, -1.546F, -0.85F, -2.44F, 0F, -0.85F, -2.44F); // Scope eyepiece
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(2.293F, -4.538F, -0.28F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.546F, 0F, 0F, -1.546F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -0.87F, -0.075F, -1.546F, -0.87F, -0.075F, -1.546F, -0.87F, -2.515F, 0F, -0.87F, -2.515F); // Scope eyepiece
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(2.293F, -4.408F, -0.205F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.546F, 0F, 0F, -1.546F, 0F, -1.59F, 0F, 0F, -1.59F, 0F, -0.925F, -0.13F, -1.546F, -0.925F, -0.13F, -1.546F, -0.925F, -1.72F, 0F, -0.925F, -1.72F); // Scope eyepiece
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(2.733F, -4.82F, -0.207F, 1, 1, 2, 0F, 0F, 0F, -0.121F, -0.946F, 0F, -0.121F, -0.946F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -0.879F, 0F, -0.946F, -0.879F, 0F, -0.946F, -0.879F, -1.586F, 0F, -0.879F, -1.586F); // Scope lens
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(2.733F, -4.699F, -0.207F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.946F, 0F, 0F, -0.946F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.829F, 0F, -0.946F, -0.829F, 0F, -0.946F, -0.829F, -1.586F, 0F, -0.829F, -1.586F); // Scope lens
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(2.733F, -4.528F, -0.207F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.946F, 0F, 0F, -0.946F, 0F, -1.586F, 0F, 0F, -1.586F, 0F, -0.879F, -0.121F, -0.946F, -0.879F, -0.121F, -0.946F, -0.879F, -1.707F, 0F, -0.879F, -1.707F); // Scope lens
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(2.107F, -5.24F, -0.361F, 1, 2, 3, 0F, 0F, 0F, -0.229F, -0.76F, 0F, -0.229F, -0.76F, 0F, -2.507F, 0F, 0F, -2.507F, 0F, -1.868F, 0F, -0.76F, -1.868F, 0F, -0.76F, -1.868F, -2.278F, 0F, -1.868F, -2.278F); // Scope
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(2.107F, -5.108F, -0.493F, 1, 2, 4, 0F, 0F, 0F, -0.132F, -0.76F, 0F, -0.132F, -0.76F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -1.771F, 0F, -0.76F, -1.771F, 0F, -0.76F, -1.771F, -3.014F, 0F, -1.771F, -3.014F); // Scope
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(2.107F, -4.879F, -0.493F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -3.014F, 0F, 0F, -3.014F, 0F, -1.735F, 0F, -0.76F, -1.735F, 0F, -0.76F, -1.735F, -3.014F, 0F, -1.735F, -3.014F); // Scope
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(2.107F, -4.614F, -0.493F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -3.014F, 0F, 0F, -3.014F, 0F, -1.772F, -0.132F, -0.76F, -1.772F, -0.132F, -0.76F, -1.772F, -3.146F, 0F, -1.772F, -3.146F); // Scope
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(2.107F, -4.386F, -0.361F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -2.278F, 0F, 0F, -2.278F, 0F, -1.867F, -0.229F, -0.76F, -1.867F, -0.229F, -0.76F, -1.867F, -2.507F, 0F, -1.867F, -2.507F); // Scope
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(1.333F, -5.227F, -0.351F, 4, 2, 3, 0F, 0F, 0F, -0.222F, -3.226F, 0F, -0.222F, -3.226F, 0F, -2.52F, 0F, 0F, -2.52F, 0F, -1.871F, 0F, -3.226F, -1.871F, 0F, -3.226F, -1.871F, -2.298F, 0F, -1.871F, -2.298F); // Scope
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(1.333F, -5.098F, -0.48F, 4, 2, 4, 0F, 0F, 0F, -0.129F, -3.226F, 0F, -0.129F, -3.226F, 0F, -3.169F, 0F, 0F, -3.169F, 0F, -1.777F, 0F, -3.226F, -1.777F, 0F, -3.226F, -1.777F, -3.04F, 0F, -1.777F, -3.04F); // Scope
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(1.333F, -4.875F, -0.48F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.226F, 0F, 0F, -3.226F, 0F, -3.04F, 0F, 0F, -3.04F, 0F, -1.743F, 0F, -3.226F, -1.743F, 0F, -3.226F, -1.743F, -3.04F, 0F, -1.743F, -3.04F); // Scope
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(1.333F, -4.618F, -0.48F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.226F, 0F, 0F, -3.226F, 0F, -3.04F, 0F, 0F, -3.04F, 0F, -1.777F, -0.129F, -3.226F, -1.777F, -0.129F, -3.226F, -1.777F, -3.169F, 0F, -1.777F, -3.169F); // Scope
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(1.333F, -4.395F, -0.351F, 4, 2, 3, 0F, 0F, 0F, 0F, -3.226F, 0F, 0F, -3.226F, 0F, -2.298F, 0F, 0F, -2.298F, 0F, -1.872F, -0.222F, -3.226F, -1.872F, -0.222F, -3.226F, -1.872F, -2.52F, 0F, -1.872F, -2.52F); // Scope
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(-0.613F, -5.307F, -0.332F, 8, 1, 3, 0F, 0F, 0F, -0.211F, -6.054F, -0.134F, -0.218F, -6.054F, -0.134F, -2.554F, 0F, 0F, -2.547F, 0F, -0.878F, 0F, -6.054F, -0.752F, -0.02F, -6.054F, -0.752F, -2.356F, 0F, -0.878F, -2.336F); // Scope
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(-0.613F, -5.185F, -0.453F, 8, 1, 4, 0F, 0F, 0F, -0.121F, -6.054F, -0.126F, -0.141F, -6.054F, -0.126F, -3.235F, 0F, 0F, -3.215F, 0F, -0.79F, 0F, -6.054F, -0.676F, -0.026F, -6.054F, -0.676F, -3.12F, 0F, -0.79F, -3.094F); // Scope
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(-0.613F, -4.975F, -0.453F, 8, 1, 4, 0F, 0F, 0F, 0F, -6.054F, -0.114F, -0.026F, -6.054F, -0.114F, -3.12F, 0F, 0F, -3.094F, 0F, -0.757F, 0F, -6.054F, -0.657F, -0.026F, -6.054F, -0.657F, -3.12F, 0F, -0.757F, -3.094F); // Scope
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(-0.613F, -4.732F, -0.453F, 8, 1, 4, 0F, 0F, 0F, 0F, -6.054F, -0.1F, -0.026F, -6.054F, -0.1F, -3.12F, 0F, 0F, -3.094F, 0F, -0.789F, -0.121F, -6.054F, -0.702F, -0.141F, -6.054F, -0.702F, -3.235F, 0F, -0.789F, -3.215F); // Scope
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(-0.613F, -4.521F, -0.332F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.054F, -0.087F, -0.02F, -6.054F, -0.087F, -2.356F, 0F, 0F, -2.336F, 0F, -0.879F, -0.211F, -6.054F, -0.799F, -0.218F, -6.054F, -0.799F, -2.554F, 0F, -0.879F, -2.547F); // Scope
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(-1.147F, -5.32F, -0.342F, 3, 2, 3, 0F, 0F, 0F, -0.217F, -2.44F, 0F, -0.217F, -2.44F, 0F, -2.533F, 0F, 0F, -2.533F, 0F, -1.875F, 0F, -2.44F, -1.875F, 0F, -2.44F, -1.875F, -2.316F, 0F, -1.875F, -2.316F); // Scope
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(-1.147F, -5.195F, -0.467F, 3, 2, 4, 0F, 0F, 0F, -0.125F, -2.44F, 0F, -0.125F, -2.44F, 0F, -3.191F, 0F, 0F, -3.191F, 0F, -1.783F, 0F, -2.44F, -1.783F, 0F, -2.44F, -1.783F, -3.066F, 0F, -1.783F, -3.066F); // Scope
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(-1.147F, -4.978F, -0.467F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -3.066F, 0F, 0F, -3.066F, 0F, -0.75F, 0F, -2.44F, -0.75F, 0F, -2.44F, -0.75F, -3.066F, 0F, -0.75F, -3.066F); // Scope
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(-1.147F, -4.728F, -0.467F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -3.066F, 0F, 0F, -3.066F, 0F, -0.784F, -0.125F, -2.44F, -0.784F, -0.125F, -2.44F, -0.784F, -3.191F, 0F, -0.784F, -3.191F); // Scope
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(-1.147F, -4.512F, -0.342F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.44F, 0F, 0F, -2.44F, 0F, -2.316F, 0F, 0F, -2.316F, 0F, -1.875F, -0.217F, -2.44F, -1.875F, -0.217F, -2.44F, -1.875F, -2.533F, 0F, -1.875F, -2.533F); // Scope
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(-1.333F, -5.32F, -0.125F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.814F, 0F, 0F, -0.814F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -0.907F, -0.025F, -0.814F, -0.907F, -0.025F, -0.814F, -0.907F, -0.775F, 0F, -0.907F, -0.775F); // Scope objective
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(-1.333F, -5.32F, 0.1F, 1, 1, 2, 0F, 0F, 0F, -0.025F, -0.814F, 0F, -0.025F, -0.814F, -0.125F, -1.758F, 0F, -0.125F, -1.758F, 0F, -0.907F, 0F, -0.814F, -0.907F, 0F, -0.814F, -0.807F, -1.827F, 0F, -0.807F, -1.827F); // Scope objective
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(-1.333F, -5.195F, 0.273F, 1, 1, 2, 0F, 0F, 0F, -0.069F, -0.814F, 0F, -0.069F, -0.814F, -0.217F, -1.806F, 0F, -0.217F, -1.806F, 0F, -0.932F, 0F, -0.814F, -0.932F, 0F, -0.814F, -0.758F, -1.9F, 0F, -0.758F, -1.9F); // Scope objective
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(-1.333F, -4.978F, 0.373F, 1, 1, 1, 0F, 0F, 0F, -0.094F, -0.814F, 0F, -0.094F, -0.814F, -0.25F, -0.906F, 0F, -0.25F, -0.906F, 0F, -0.975F, 0F, -0.814F, -0.975F, 0F, -0.814F, -0.775F, -1F, 0F, -0.775F, -1F); // Scope objective
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(-1.333F, -4.753F, 0.273F, 1, 1, 1, 0F, 0F, -0.025F, -0.194F, -0.814F, -0.025F, -0.194F, -0.814F, -0.241F, -0.931F, 0F, -0.241F, -0.931F, 0F, -1F, -0.1F, -0.814F, -1F, -0.1F, -0.814F, -0.827F, -1F, 0F, -0.827F, -1F); // Scope objective
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(-1.333F, -4.58F, 0.1F, 1, 1, 2, 0F, 0F, -0.068F, -0.242F, -0.814F, -0.068F, -0.242F, -0.814F, -0.193F, -1.975F, 0F, -0.193F, -1.975F, 0F, -1F, -0.173F, -0.814F, -1F, -0.173F, -0.814F, -0.9F, -2F, 0F, -0.9F, -2F); // Scope objective
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(-1.333F, -4.48F, -0.125F, 1, 1, 1, 0F, 0F, -0.093F, -0.25F, -0.814F, -0.093F, -0.25F, -0.814F, -0.093F, -1F, 0F, -0.093F, -1F, 0F, -1F, -0.225F, -0.814F, -1F, -0.225F, -0.814F, -1F, -0.975F, 0F, -1F, -0.975F); // Scope objective
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(-1.333F, -4.58F, -0.342F, 1, 1, 2, 0F, 0F, -0.193F, -0.217F, -0.814F, -0.193F, -0.217F, -0.814F, -0.068F, -2F, 0F, -0.068F, -2F, 0F, -0.9F, -0.242F, -0.814F, -0.9F, -0.242F, -0.814F, -1F, -1.931F, 0F, -1F, -1.931F); // Scope objective
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(-1.333F, -4.753F, -0.467F, 1, 1, 1, 0F, 0F, -0.241F, -0.125F, -0.814F, -0.241F, -0.125F, -0.814F, -0.025F, -1F, 0F, -0.025F, -1F, 0F, -0.827F, -0.194F, -0.814F, -0.827F, -0.194F, -0.814F, -1F, -0.906F, 0F, -1F, -0.906F); // Scope objective
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(-1.333F, -4.978F, -0.467F, 1, 1, 1, 0F, 0F, -0.25F, 0F, -0.814F, -0.25F, 0F, -0.814F, 0F, -1F, 0F, 0F, -1F, 0F, -0.775F, -0.094F, -0.814F, -0.775F, -0.094F, -0.814F, -0.975F, -0.906F, 0F, -0.975F, -0.906F); // Scope objective
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(-1.333F, -5.195F, -0.467F, 1, 1, 2, 0F, 0F, -0.217F, 0F, -0.814F, -0.217F, 0F, -0.814F, 0F, -1.875F, 0F, 0F, -1.875F, 0F, -0.758F, -0.094F, -0.814F, -0.758F, -0.094F, -0.814F, -0.932F, -1.806F, 0F, -0.932F, -1.806F); // Scope objective
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(-1.333F, -5.32F, -0.342F, 1, 1, 2, 0F, 0F, -0.125F, 0F, -0.814F, -0.125F, 0F, -0.814F, 0F, -1.783F, 0F, 0F, -1.783F, 0F, -0.807F, -0.069F, -0.814F, -0.807F, -0.069F, -0.814F, -0.907F, -1.758F, 0F, -0.907F, -1.758F); // Scope objective
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(-1.2F, -5.233F, -0.278F, 1, 1, 3, 0F, 0F, 0F, -0.176F, -0.96F, 0F, -0.176F, -0.96F, 0F, -2.62F, 0F, 0F, -2.62F, 0F, -0.899F, 0F, -0.96F, -0.899F, 0F, -0.96F, -0.899F, -2.444F, 0F, -0.899F, -2.444F); // Scope lens
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(-1.2F, -5.132F, -0.38F, 1, 1, 4, 0F, 0F, 0F, -0.102F, -0.96F, 0F, -0.102F, -0.96F, 0F, -3.342F, 0F, 0F, -3.342F, 0F, -0.823F, 0F, -0.96F, -0.823F, 0F, -0.96F, -0.823F, -3.24F, 0F, -0.823F, -3.24F); // Scope lens
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(-1.2F, -4.955F, -0.38F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -0.797F, 0F, -0.96F, -0.797F, 0F, -0.96F, -0.797F, -3.24F, 0F, -0.797F, -3.24F); // Scope lens
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(-1.2F, -4.752F, -0.38F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -3.24F, 0F, 0F, -3.24F, 0F, -0.823F, -0.102F, -0.96F, -0.823F, -0.102F, -0.96F, -0.823F, -3.342F, 0F, -0.823F, -3.342F); // Scope lens
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(-1.2F, -4.575F, -0.278F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.96F, 0F, 0F, -0.96F, 0F, -2.444F, 0F, 0F, -2.444F, 0F, -0.898F, -0.176F, -0.96F, -0.898F, -0.176F, -0.96F, -0.898F, -2.62F, 0F, -0.898F, -2.62F); // Scope lens
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(-0.8F, -4.427F, -0.173F, 1, 9, 2, 0F, 0F, -0.054F, 0F, -1F, 0F, -0.042F, -1F, 0F, -1.696F, 0F, -0.054F, -1.654F, -2.16F, -8.893F, 0F, 1.16F, -8.946F, -0.042F, 1.16F, -8.946F, -1.696F, -2.16F, -8.893F, -1.654F); // Scope mount
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(-0.8F, -4.373F, -0.173F, 9, 2, 2, 0F, 0F, 0F, 0F, -6.84F, -0.053F, 0F, -6.84F, -0.053F, -1.654F, 0F, 0F, -1.654F, 0F, -1.52F, 0F, -6.84F, -1.52F, 0F, -6.84F, -1.52F, -1.654F, 0F, -1.52F, -1.654F); // Scope mount
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(-0.8F, -3.893F, -0.173F, 9, 1, 2, 0F, 0F, 0F, 0F, -6.84F, 0F, 0F, -6.84F, 0F, -1.654F, 0F, 0F, -1.654F, 0F, -0.947F, -0.042F, -6.84F, -0.947F, -0.042F, -6.84F, -0.947F, -1.696F, 0F, -0.947F, -1.696F); // Scope mount
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(1.333F, -4.72F, 0.4F, 2, 1, 1, 0F, 0F, 0F, 0F, -1.573F, 0F, 0F, -1.573F, 0F, -0.813F, 0F, 0F, -0.813F, 0F, -0.893F, 0F, -1.573F, -0.893F, 0F, -1.573F, -0.893F, -0.813F, 0F, -0.893F, -0.813F); // Counter shaft
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(1.333F, -4.56F, 0.4F, 2, 1, 1, 0F, 0F, 0F, 0F, -1.573F, 0F, 0F, -1.573F, 0F, -0.813F, 0F, 0F, -0.813F, 0F, -0.893F, 0F, -1.573F, -0.893F, 0F, -1.573F, -0.893F, -0.813F, 0F, -0.893F, -0.813F); // Counter shaft
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(1.253F, -4.907F, 0.373F, 1, 1, 3, 0F, 0F, -0.067F, 0F, -1F, 0F, -0.054F, -1F, 0F, -2.466F, 0F, -0.067F, -2.413F, -0.134F, -0.853F, 0F, -0.866F, -0.92F, -0.054F, -0.866F, -0.92F, -2.466F, -0.134F, -0.853F, -2.413F); // Counter
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(1.253F, -4.84F, 0.373F, 1, 7, 3, 0F, 0F, 0F, 0F, -0.866F, -0.08F, 0F, -0.866F, -0.08F, -2.413F, 0F, 0F, -2.413F, 0F, -5.427F, 0F, -0.866F, -5.427F, 0F, -0.866F, -5.427F, -2.413F, 0F, -5.427F, -2.413F); // Counter
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(1.253F, -3.267F, 0.373F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.866F, 0F, 0F, -0.866F, 0F, -2.413F, 0F, 0F, -2.413F, 0F, -0.933F, -0.054F, -0.866F, -0.933F, -0.054F, -0.866F, -0.933F, -2.466F, 0F, -0.933F, -2.466F); // Counter
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(0.347F, -4.907F, 0.373F, 4, 1, 3, 0F, 0F, 0F, -0.054F, -3.094F, 0F, -0.054F, -3.094F, 0F, -2.466F, 0F, 0F, -2.466F, 0F, -0.933F, 0F, -3.094F, -0.933F, 0F, -3.094F, -0.933F, -2.413F, 0F, -0.933F, -2.413F); // Counter
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(0.347F, -4.84F, 0.373F, 4, 7, 3, 0F, 0F, 0F, 0F, -3.094F, 0F, 0F, -3.094F, 0F, -2.413F, 0F, 0F, -2.413F, 0F, -5.427F, 0F, -3.094F, -5.427F, 0F, -3.094F, -5.427F, -2.413F, 0F, -5.427F, -2.413F); // Counter
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(0.347F, -3.267F, 0.373F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.094F, 0F, 0F, -3.094F, 0F, -2.413F, 0F, 0F, -2.413F, 0F, -0.933F, -0.054F, -3.094F, -0.933F, -0.054F, -3.094F, -0.933F, -2.466F, 0F, -0.933F, -2.466F); // Counter
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(-0.88F, -4.88F, 0.373F, 5, 1, 3, 0F, 0F, -0.053F, -0.064F, -3.773F, 0F, -0.064F, -3.773F, 0F, -2.317F, 0F, -0.053F, -2.317F, 0F, -0.867F, 0F, -3.773F, -0.92F, 0F, -3.773F, -0.92F, -2.253F, 0F, -0.867F, -2.253F); // Counter
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(-0.88F, -4.8F, 0.373F, 5, 7, 3, 0F, 0F, -0.053F, 0F, -3.773F, 0F, 0F, -3.773F, 0F, -2.253F, 0F, -0.053F, -2.253F, 0F, -5.467F, 0F, -3.773F, -5.467F, 0F, -3.773F, -5.467F, -2.253F, 0F, -5.467F, -2.253F); // Counter
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(-0.88F, -3.267F, 0.373F, 5, 1, 3, 0F, 0F, 0F, 0F, -3.773F, 0F, 0F, -3.773F, 0F, -2.253F, 0F, 0F, -2.253F, 0F, -0.92F, -0.064F, -3.773F, -0.92F, -0.064F, -3.773F, -0.92F, -2.317F, 0F, -0.92F, -2.317F); // Counter
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(-3.51F, -4.387F, -0.16F, 3, 1, 2, 0F, -0.18F, 0F, 0F, -2.613F, 0F, 0F, -2.613F, 0F, -1.68F, -0.18F, 0F, -1.68F, 0F, -0.896F, 0F, -2.434F, -0.896F, 0F, -2.434F, -0.896F, -1.68F, 0F, -0.896F, -1.68F); // Rear sight
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(-3.613F, -4.283F, -0.16F, 4, 1, 2, 0F, -0.103F, 0F, 0F, -3.331F, 0F, 0F, -3.331F, 0F, -1.68F, -0.103F, 0F, -1.68F, 0F, -0.821F, 0F, -3.227F, -0.821F, 0F, -3.227F, -0.821F, -1.68F, 0F, -0.821F, -1.68F); // Rear sight
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(-3.613F, -4.104F, -0.16F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.227F, 0F, 0F, -3.227F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -0.792F, 0F, -3.227F, -0.792F, 0F, -3.227F, -0.792F, -1.68F, 0F, -0.792F, -1.68F); // Rear sight
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(-3.613F, -3.896F, -0.16F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.227F, 0F, 0F, -3.227F, 0F, -1.68F, 0F, 0F, -1.68F, -0.103F, -0.821F, 0F, -3.331F, -0.821F, 0F, -3.331F, -0.821F, -1.68F, -0.103F, -0.821F, -1.68F); // Rear sight
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(-3.51F, -3.717F, -0.16F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.434F, 0F, 0F, -2.434F, 0F, -1.68F, 0F, 0F, -1.68F, -0.18F, -0.896F, 0F, -2.613F, -0.896F, 0F, -2.613F, -0.896F, -1.68F, -0.18F, -0.896F, -1.68F); // Rear sight
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(-3.653F, -4.08F, -0.213F, 4, 1, 2, 0F, 0F, 0F, -0.032F, -3.067F, 0F, -0.032F, -3.067F, 0F, -1.606F, 0F, 0F, -1.606F, 0F, -0.96F, 0F, -3.067F, -0.96F, 0F, -3.067F, -0.96F, -1.574F, 0F, -0.96F, -1.574F); // Rear sight
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(-3.653F, -4.04F, -0.213F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.067F, 0F, 0F, -3.067F, 0F, -1.574F, 0F, 0F, -1.574F, 0F, -0.84F, 0F, -3.067F, -0.84F, 0F, -3.067F, -0.84F, -1.574F, 0F, -0.84F, -1.574F); // Rear sight
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(-3.653F, -3.88F, -0.213F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.067F, 0F, 0F, -3.067F, 0F, -1.574F, 0F, 0F, -1.574F, 0F, -0.96F, -0.032F, -3.067F, -0.96F, -0.032F, -3.067F, -0.96F, -1.606F, 0F, -0.96F, -1.606F); // Rear sight
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(-3.733F, -3.973F, -0.459F, 1, 2, 4, 0F, 0F, 0F, -0.291F, -0.76F, 0F, -0.291F, -0.76F, 0F, -3.373F, 0F, 0F, -3.373F, 0F, -1.832F, 0F, -0.76F, -1.832F, 0F, -0.76F, -1.832F, -3.082F, 0F, -1.832F, -3.082F); // End cap
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(-3.733F, -3.805F, -0.627F, 1, 2, 6, 0F, 0F, 0F, -0.168F, -0.76F, 0F, -0.168F, -0.76F, 0F, -4.914F, 0F, 0F, -4.914F, 0F, -1.71F, 0F, -0.76F, -1.71F, 0F, -0.76F, -1.71F, -4.746F, 0F, -1.71F, -4.746F); // End cap
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(-3.733F, -3.515F, -0.627F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -4.746F, 0F, 0F, -4.746F, 0F, -1.664F, 0F, -0.76F, -1.664F, 0F, -0.76F, -1.664F, -4.746F, 0F, -1.664F, -4.746F); // End cap
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(-3.733F, -3.179F, -0.627F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -4.746F, 0F, 0F, -4.746F, 0F, -1.709F, -0.168F, -0.76F, -1.709F, -0.168F, -0.76F, -1.709F, -4.914F, 0F, -1.709F, -4.914F); // End cap
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(-3.733F, -2.888F, -0.459F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -3.082F, 0F, 0F, -3.082F, 0F, -1.832F, -0.291F, -0.76F, -1.832F, -0.291F, -0.76F, -1.832F, -3.373F, 0F, -1.832F, -3.373F); // End cap
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(-4.4F, -4.013F, -0.488F, 3, 2, 4, 0F, 0F, 0F, -0.309F, -2.333F, 0F, -0.309F, -2.333F, 0F, -3.333F, 0F, 0F, -3.333F, 0F, -1.822F, 0F, -2.333F, -1.822F, 0F, -2.333F, -1.822F, -3.024F, 0F, -1.822F, -3.024F); // End cap
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(-4.4F, -3.835F, -0.667F, 3, 2, 6, 0F, 0F, 0F, -0.179F, -2.333F, 0F, -0.179F, -2.333F, 0F, -4.845F, 0F, 0F, -4.845F, 0F, -1.69F, 0F, -2.333F, -1.69F, 0F, -2.333F, -1.69F, -4.666F, 0F, -1.69F, -4.666F); // End cap
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(-4.4F, -3.525F, -0.667F, 3, 2, 6, 0F, 0F, 0F, 0F, -2.333F, 0F, 0F, -2.333F, 0F, -4.666F, 0F, 0F, -4.666F, 0F, -1.643F, 0F, -2.333F, -1.643F, 0F, -2.333F, -1.643F, -4.666F, 0F, -1.643F, -4.666F); // End cap
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(-4.4F, -3.168F, -0.667F, 3, 2, 6, 0F, 0F, 0F, 0F, -2.333F, 0F, 0F, -2.333F, 0F, -4.666F, 0F, 0F, -4.666F, 0F, -1.691F, -0.179F, -2.333F, -1.691F, -0.179F, -2.333F, -1.691F, -4.845F, 0F, -1.691F, -4.845F); // End cap
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(-4.4F, -2.859F, -0.488F, 3, 2, 4, 0F, 0F, 0F, 0F, -2.333F, 0F, 0F, -2.333F, 0F, -3.024F, 0F, 0F, -3.024F, 0F, -1.821F, -0.309F, -2.333F, -1.821F, -0.309F, -2.333F, -1.821F, -3.333F, 0F, -1.821F, -3.333F); // End cap
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(-4.693F, -4.013F, -0.488F, 2, 2, 4, 0F, 0F, -0.213F, -0.367F, -1.707F, 0F, -0.309F, -1.707F, 0F, -3.333F, 0F, -0.213F, -3.391F, 0F, -1.666F, -0.156F, -1.707F, -1.822F, 0F, -1.707F, -1.822F, -3.024F, 0F, -1.666F, -3.18F); // End cap
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(-4.693F, -3.835F, -0.667F, 2, 2, 6, 0F, 0F, -0.156F, -0.335F, -1.707F, 0F, -0.179F, -1.707F, 0F, -4.845F, 0F, -0.156F, -5.001F, 0F, -1.633F, -0.214F, -1.707F, -1.69F, 0F, -1.707F, -1.69F, -4.666F, 0F, -1.633F, -4.88F); // End cap
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(-4.693F, -3.525F, -0.667F, 2, 2, 6, 0F, 0F, -0.057F, -0.214F, -1.707F, 0F, 0F, -1.707F, 0F, -4.666F, 0F, -0.057F, -4.88F, 0F, -1.7F, -0.214F, -1.707F, -1.643F, 0F, -1.707F, -1.643F, -4.666F, 0F, -1.7F, -4.88F); // End cap
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(-4.693F, -3.225F, -0.667F, 2, 2, 6, 0F, 0F, 0F, -0.214F, -1.707F, -0.057F, 0F, -1.707F, -0.057F, -4.666F, 0F, 0F, -4.88F, 0F, -1.79F, -0.335F, -1.707F, -1.634F, -0.179F, -1.707F, -1.634F, -4.845F, 0F, -1.79F, -5.001F); // End cap
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(-4.693F, -3.015F, -0.488F, 2, 2, 4, 0F, 0F, 0F, -0.156F, -1.707F, -0.156F, 0F, -1.707F, -0.156F, -3.024F, 0F, 0F, -3.18F, 0F, -1.878F, -0.367F, -1.707F, -1.665F, -0.309F, -1.707F, -1.665F, -3.333F, 0F, -1.878F, -3.391F); // End cap
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(-4.507F, -2.72F, -0.16F, 3, 1, 2, 0F, 0F, 0F, -0.032F, -2.333F, 0F, -0.032F, -2.333F, 0F, -1.712F, 0F, 0F, -1.712F, 0F, -0.96F, 0F, -2.333F, -0.96F, 0F, -2.333F, -0.96F, -1.68F, 0F, -0.96F, -1.68F); // End latch
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(-4.507F, -2.68F, -0.16F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.333F, 0F, 0F, -2.333F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -0.787F, 0F, -2.333F, -0.813F, 0F, -2.333F, -0.813F, -1.68F, 0F, -0.787F, -1.68F); // End latch
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(-4.507F, -2.493F, -0.16F, 3, 1, 2, 0F, 0F, -0.026F, 0F, -2.333F, 0F, 0F, -2.333F, 0F, -1.68F, 0F, -0.026F, -1.68F, 0F, -0.934F, -0.032F, -2.333F, -0.96F, -0.032F, -2.333F, -0.96F, -1.712F, 0F, -0.934F, -1.712F); // End latch
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(-4.854F, -3.365F, -0.053F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.795F, -0.103F, 0F, -0.795F, -0.103F, -0.894F, 0F, 0F, -0.894F, -0.055F, -0.883F, 0F, -0.831F, -0.826F, 0F, -0.831F, -0.826F, -0.894F, -0.055F, -0.883F, -0.894F); // Sling ring
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(-4.936F, -3.365F, -0.053F, 1, 2, 1, 0F, -0.082F, 0F, 0F, -0.863F, -0.117F, 0F, -0.863F, -0.117F, -0.894F, -0.082F, 0F, -0.894F, 0F, -1.755F, 0F, -0.915F, -1.755F, 0F, -0.915F, -1.755F, -0.894F, 0F, -1.755F, -0.894F); // Sling ring
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(-4.936F, -3.12F, -0.053F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.915F, 0F, 0F, -0.915F, 0F, -0.894F, 0F, 0F, -0.894F, -0.085F, -1.762F, 0F, -0.867F, -1.865F, 0F, -0.867F, -1.865F, -0.894F, -0.085F, -1.762F, -0.894F); // Sling ring
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(-4.851F, -3.049F, -0.053F, 1, 1, 1, 0F, -0.048F, -0.064F, 0F, -0.834F, 0F, 0F, -0.834F, 0F, -0.894F, -0.048F, -0.064F, -0.894F, 0F, -0.833F, 0F, -0.798F, -0.929F, 0F, -0.798F, -0.929F, -0.894F, 0F, -0.833F, -0.894F); // Sling ring
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(-2.293F, -2.827F, -0.12F, 1, 1, 1, 0F, 0F, 0F, -0.032F, -0.92F, 0F, -0.032F, -0.92F, 0F, -0.792F, 0F, 0F, -0.792F, 0F, -0.96F, 0F, -0.92F, -0.96F, 0F, -0.92F, -0.96F, -0.76F, 0F, -0.96F, -0.76F); // Sling bar
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(-2.293F, -2.787F, -0.12F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.92F, 0F, 0F, -0.92F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -1.653F, 0F, -0.92F, -1.706F, 0F, -0.92F, -1.706F, -0.76F, 0F, -1.653F, -0.76F); // Sling bar
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(-2.293F, -2.493F, -0.12F, 1, 1, 1, 0F, -0.08F, 0F, 0F, -0.92F, -0.04F, -0.032F, -0.92F, -0.04F, -0.792F, -0.08F, 0F, -0.76F, 0F, -0.947F, 0F, -1F, -0.907F, -0.032F, -1F, -0.907F, -0.792F, 0F, -0.947F, -0.76F); // Sling bar
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(-3.547F, -2.827F, -0.12F, 6, 1, 1, 0F, 0F, 0F, -0.032F, -4.746F, 0F, -0.032F, -4.746F, 0F, -0.792F, 0F, 0F, -0.792F, 0F, -0.96F, 0F, -4.746F, -0.96F, 0F, -4.746F, -0.96F, -0.76F, 0F, -0.96F, -0.76F); // Sling bar
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(-3.547F, -2.787F, -0.12F, 6, 2, 1, 0F, 0F, 0F, 0F, -4.746F, 0F, 0F, -4.746F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -1.653F, 0F, -4.746F, -1.653F, 0F, -4.746F, -1.653F, -0.76F, 0F, -1.653F, -0.76F); // Sling bar
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(-3.547F, -2.44F, -0.12F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.746F, 0F, 0F, -4.746F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -0.96F, -0.032F, -4.746F, -0.96F, -0.032F, -4.746F, -0.96F, -0.792F, 0F, -0.96F, -0.792F); // Sling bar
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(-0.24F, -2.88F, -0.413F, 1, 16, 4, 0F, 0F, -0.067F, 0F, -1F, 0F, -0.053F, -1F, 0F, -3.227F, 0F, -0.067F, -3.174F, -3.933F, -15.8F, 0F, 2.933F, -15.867F, -0.053F, 2.933F, -15.867F, -3.227F, -3.933F, -15.8F, -3.174F); // Trigger frame
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(-0.24F, -2.813F, -0.413F, 16, 3, 4, 0F, 0F, 0F, 0F, -12.067F, -0.133F, 0F, -12.067F, -0.133F, -3.174F, 0F, 0F, -3.174F, 0F, -2.534F, 0F, -12.067F, -2.334F, 0F, -12.067F, -2.334F, -3.174F, 0F, -2.534F, -3.174F); // Trigger frame
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(-0.24F, -2.347F, -0.413F, 1, 16, 4, 0F, 0F, -0.067F, -0.053F, -1F, 0F, 0F, -1F, 0F, -3.174F, 0F, -0.067F, -3.227F, -3.933F, -15.733F, -0.053F, 2.933F, -15.8F, 0F, 2.933F, -15.8F, -3.174F, -3.933F, -15.733F, -3.227F); // Trigger frame
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(-0.667F, -2.88F, -0.413F, 2, 1, 4, 0F, 0F, -0.053F, -0.053F, -1.573F, 0F, -0.053F, -1.573F, 0F, -3.227F, 0F, -0.053F, -3.227F, 0F, -0.88F, 0F, -1.573F, -0.933F, 0F, -1.573F, -0.933F, -3.174F, 0F, -0.88F, -3.174F); // Trigger frame
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(-0.667F, -2.813F, -0.413F, 2, 2, 4, 0F, 0F, -0.053F, 0F, -1.573F, 0F, 0F, -1.573F, 0F, -3.174F, 0F, -0.053F, -3.174F, 0F, -1.654F, 0F, -1.573F, -1.534F, 0F, -1.573F, -1.534F, -3.174F, 0F, -1.654F, -3.174F); // Trigger frame
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(-0.667F, -2.467F, -0.413F, 1, 2, 4, 0F, 0F, -0.067F, -0.053F, -1F, 0F, 0F, -1F, 0F, -3.174F, 0F, -0.067F, -3.227F, -0.427F, -1.813F, -0.053F, -0.573F, -1.88F, 0F, -0.573F, -1.88F, -3.174F, -0.427F, -1.813F, -3.227F); // Trigger frame
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(2.107F, -2.213F, -0.333F, 2, 1, 3, 0F, 0F, 0F, -0.042F, -1.627F, -0.026F, -0.042F, -1.627F, -0.026F, -2.376F, 0F, 0F, -2.376F, 0F, -0.947F, 0F, -1.627F, -0.92F, 0F, -1.627F, -0.92F, -2.334F, 0F, -0.947F, -2.334F); // Trigger frame
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(2.107F, -2.16F, -0.333F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.627F, -0.027F, 0F, -1.627F, -0.027F, -2.334F, 0F, 0F, -2.334F, 0F, -0.773F, 0F, -1.627F, -0.973F, 0F, -1.627F, -0.973F, -2.334F, 0F, -0.773F, -2.334F); // Trigger frame
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		gunModel[232].addShapeBox(2.107F, -2.133F, -0.333F, 1, 2, 3, 0F, -0.373F, 0F, 0F, -0.627F, -0.053F, -0.042F, -0.627F, -0.053F, -2.376F, -0.373F, 0F, -2.334F, 0F, -1.8F, 0F, -1F, -1.747F, -0.042F, -1F, -1.747F, -2.376F, 0F, -1.8F, -2.334F); // Trigger frame
		gunModel[232].setRotationPoint(0F, 0F, 0F);

		gunModel[233].addShapeBox(1.76F, -2.24F, -0.333F, 2, 1, 3, 0F, 0F, 0F, -0.042F, -1.653F, -0.027F, -0.042F, -1.653F, -0.027F, -2.376F, 0F, 0F, -2.376F, 0F, -0.947F, 0F, -1.653F, -0.92F, 0F, -1.653F, -0.92F, -2.334F, 0F, -0.947F, -2.334F); // Trigger frame
		gunModel[233].setRotationPoint(0F, 0F, 0F);

		gunModel[234].addShapeBox(1.76F, -2.187F, -0.333F, 2, 3, 3, 0F, 0F, 0F, 0F, -1.653F, -0.027F, 0F, -1.653F, -0.027F, -2.334F, 0F, 0F, -2.334F, 0F, -2.44F, 0F, -1.653F, -2.746F, 0F, -1.653F, -2.746F, -2.334F, 0F, -2.44F, -2.334F); // Trigger frame
		gunModel[234].setRotationPoint(0F, 0F, 0F);

		gunModel[235].addShapeBox(1.76F, -1.933F, -0.333F, 1, 2, 3, 0F, -0.347F, 0F, 0F, -0.653F, -0.053F, -0.042F, -0.653F, -0.053F, -2.376F, -0.347F, 0F, -2.334F, 0F, -1.694F, 0F, -1F, -1.64F, -0.042F, -1F, -1.64F, -2.376F, 0F, -1.694F, -2.334F); // Trigger frame
		gunModel[235].setRotationPoint(0F, 0F, 0F);

		gunModel[236].addShapeBox(1.307F, -2.267F, -0.333F, 2, 1, 3, 0F, 0F, 0F, -0.042F, -1.547F, -0.027F, -0.042F, -1.547F, -0.027F, -2.376F, 0F, 0F, -2.376F, 0F, -0.946F, 0F, -1.547F, -0.92F, 0F, -1.547F, -0.92F, -2.334F, 0F, -0.946F, -2.334F); // Trigger frame
		gunModel[236].setRotationPoint(0F, 0F, 0F);

		gunModel[237].addShapeBox(1.307F, -2.213F, -0.333F, 3, 5, 3, 0F, 0F, 0F, 0F, -2.547F, -0.026F, 0F, -2.547F, -0.026F, -2.334F, 0F, 0F, -2.334F, 0F, -3.96F, 0F, -2.547F, -4.414F, 0F, -2.547F, -4.414F, -2.334F, 0F, -3.96F, -2.334F); // Trigger frame
		gunModel[237].setRotationPoint(0F, 0F, 0F);

		gunModel[238].addShapeBox(1.307F, -1.627F, -0.333F, 1, 3, 3, 0F, -0.453F, 0F, 0F, -0.547F, -0.054F, -0.042F, -0.547F, -0.054F, -2.376F, -0.453F, 0F, -2.334F, 0F, -2.546F, 0F, -1F, -2.493F, -0.042F, -1F, -2.493F, -2.376F, 0F, -2.546F, -2.334F); // Trigger frame
		gunModel[238].setRotationPoint(0F, 0F, 0F);

		gunModel[239].addShapeBox(0.133F, -2.293F, -0.333F, 5, 1, 3, 0F, 0F, 0F, -0.042F, -3.826F, -0.026F, -0.042F, -3.826F, -0.026F, -2.376F, 0F, 0F, -2.376F, 0F, -0.947F, 0F, -3.826F, -0.92F, 0F, -3.826F, -0.92F, -2.334F, 0F, -0.947F, -2.334F); // Trigger frame
		gunModel[239].setRotationPoint(0F, 0F, 0F);

		gunModel[240].addShapeBox(0.133F, -2.24F, -0.333F, 5, 5, 3, 0F, 0F, 0F, 0F, -3.826F, -0.027F, 0F, -3.826F, -0.027F, -2.334F, 0F, 0F, -2.334F, 0F, -3.933F, 0F, -3.826F, -3.933F, 0F, -3.826F, -3.933F, -2.334F, 0F, -3.933F, -2.334F); // Trigger frame
		gunModel[240].setRotationPoint(0F, 0F, 0F);

		gunModel[241].addShapeBox(0.133F, -1.173F, -0.333F, 5, 1, 3, 0F, 0F, 0F, 0F, -3.826F, 0F, 0F, -3.826F, 0F, -2.334F, 0F, 0F, -2.334F, 0F, -0.947F, -0.042F, -3.826F, -0.947F, -0.042F, -3.826F, -0.947F, -2.376F, 0F, -0.947F, -2.376F); // Trigger frame
		gunModel[241].setRotationPoint(0F, 0F, 0F);

		gunModel[242].addShapeBox(-0.693F, -2.853F, -0.453F, 2, 1, 4, 0F, -0.132F, 0F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -3.094F, -0.132F, 0F, -3.094F, 0F, -0.868F, 0F, -1.547F, -0.868F, 0F, -1.547F, -0.868F, -3.094F, 0F, -0.868F, -3.094F); // Screw
		gunModel[242].setRotationPoint(0F, 0F, 0F);

		gunModel[243].addShapeBox(-0.693F, -2.721F, -0.453F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -3.094F, 0F, 0F, -3.094F, 0F, -0.812F, 0F, -1.547F, -0.812F, 0F, -1.547F, -0.812F, -3.094F, 0F, -0.812F, -3.094F); // Screw
		gunModel[243].setRotationPoint(0F, 0F, 0F);

		gunModel[244].addShapeBox(-0.693F, -2.533F, -0.453F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.547F, 0F, 0F, -1.547F, 0F, -3.094F, 0F, 0F, -3.094F, -0.132F, -0.867F, 0F, -1.68F, -0.867F, 0F, -1.68F, -0.867F, -3.094F, -0.132F, -0.867F, -3.094F); // Screw
		gunModel[244].setRotationPoint(0F, 0F, 0F);

		gunModel[245].addShapeBox(-0.28F, -2.747F, -0.44F, 2, 1, 4, 0F, -0.078F, 0F, 0F, -1.811F, 0F, 0F, -1.811F, 0F, -3.12F, -0.078F, 0F, -3.12F, 0F, -0.922F, 0F, -1.733F, -0.922F, 0F, -1.733F, -0.922F, -3.12F, 0F, -0.922F, -3.12F); // Frame pin
		gunModel[245].setRotationPoint(0F, 0F, 0F);

		gunModel[246].addShapeBox(-0.28F, -2.669F, -0.44F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.733F, 0F, 0F, -1.733F, 0F, -3.12F, 0F, 0F, -3.12F, 0F, -0.889F, 0F, -1.733F, -0.889F, 0F, -1.733F, -0.889F, -3.12F, 0F, -0.889F, -3.12F); // Frame pin
		gunModel[246].setRotationPoint(0F, 0F, 0F);

		gunModel[247].addShapeBox(-0.28F, -2.558F, -0.44F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.733F, 0F, 0F, -1.733F, 0F, -3.12F, 0F, 0F, -3.12F, -0.078F, -0.922F, 0F, -1.811F, -0.922F, 0F, -1.811F, -0.922F, -3.12F, -0.078F, -0.922F, -3.12F); // Frame pin
		gunModel[247].setRotationPoint(0F, 0F, 0F);

		gunModel[248].addShapeBox(1.233F, -1.886F, 0.333F, 1, 2, 1, 0F, 0F, -0.092F, 0F, -0.853F, 0F, 0F, -0.853F, 0F, -0.893F, 0F, -0.092F, -0.893F, -0.168F, -1.58F, 0F, -0.648F, -1.688F, 0F, -0.648F, -1.688F, -0.893F, -0.168F, -1.58F, -0.893F); // Selector
		gunModel[248].setRotationPoint(0F, 0F, 0F);

		gunModel[249].addShapeBox(1.032F, -2.201F, 0.333F, 1, 2, 1, 0F, 0F, -0.082F, 0F, -0.878F, 0F, 0F, -0.878F, 0F, -0.893F, 0F, -0.082F, -0.893F, -0.201F, -1.593F, 0F, -0.652F, -1.685F, 0F, -0.652F, -1.685F, -0.893F, -0.201F, -1.593F, -0.893F); // Selector
		gunModel[249].setRotationPoint(0F, 0F, 0F);

		gunModel[250].addShapeBox(1.233F, -1.886F, -0.44F, 1, 2, 1, 0F, 0F, -0.092F, 0F, -0.853F, 0F, 0F, -0.853F, 0F, -0.893F, 0F, -0.092F, -0.893F, -0.168F, -1.58F, 0F, -0.648F, -1.688F, 0F, -0.648F, -1.688F, -0.893F, -0.168F, -1.58F, -0.893F); // Selector
		gunModel[250].setRotationPoint(0F, 0F, 0F);

		gunModel[251].addShapeBox(1.032F, -2.201F, -0.44F, 1, 2, 1, 0F, 0F, -0.082F, 0F, -0.878F, 0F, 0F, -0.878F, 0F, -0.893F, 0F, -0.082F, -0.893F, -0.201F, -1.593F, 0F, -0.652F, -1.685F, 0F, -0.652F, -1.685F, -0.893F, -0.201F, -1.593F, -0.893F); // Selector
		gunModel[251].setRotationPoint(0F, 0F, 0F);

		gunModel[252].addShapeBox(1.267F, -1.747F, -0.413F, 2, 1, 4, 0F, -0.101F, 0F, 0F, -1.755F, 0F, 0F, -1.755F, 0F, -3.174F, -0.101F, 0F, -3.174F, 0F, -0.898F, 0F, -1.654F, -0.898F, 0F, -1.654F, -0.898F, -3.174F, 0F, -0.898F, -3.174F); // Selector
		gunModel[252].setRotationPoint(0F, 0F, 0F);

		gunModel[253].addShapeBox(1.267F, -1.645F, -0.413F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.654F, 0F, 0F, -1.654F, 0F, -3.174F, 0F, 0F, -3.174F, 0F, -0.857F, 0F, -1.654F, -0.857F, 0F, -1.654F, -0.857F, -3.174F, 0F, -0.857F, -3.174F); // Selector
		gunModel[253].setRotationPoint(0F, 0F, 0F);

		gunModel[254].addShapeBox(1.267F, -1.502F, -0.413F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.654F, 0F, 0F, -1.654F, 0F, -3.174F, 0F, 0F, -3.174F, -0.101F, -0.898F, 0F, -1.755F, -0.898F, 0F, -1.755F, -0.898F, -3.174F, -0.101F, -0.898F, -3.174F); // Selector
		gunModel[254].setRotationPoint(0F, 0F, 0F);

		gunModel[255].addShapeBox(3.443F, -2.163F, -0.147F, 1, 2, 2, 0F, 0F, -0.006F, 0F, -0.926F, 0F, 0F, -0.926F, 0F, -1.706F, 0F, -0.006F, -1.706F, -0.039F, -1.58F, 0F, -0.885F, -1.56F, 0F, -0.885F, -1.56F, -1.706F, -0.039F, -1.58F, -1.706F); // Trigger guard
		gunModel[255].setRotationPoint(0F, 0F, 0F);

		gunModel[256].addShapeBox(3.228F, -1.743F, -0.147F, 1, 3, 2, 0F, -0.254F, 0F, 0F, -0.67F, -0.02F, 0F, -0.67F, -0.02F, -1.706F, -0.254F, 0F, -1.706F, 0F, -2.593F, 0F, -0.95F, -2.535F, 0F, -0.95F, -2.535F, -1.706F, 0F, -2.593F, -1.706F); // Trigger guard
		gunModel[256].setRotationPoint(0F, 0F, 0F);

		gunModel[257].addShapeBox(2.741F, -1.336F, -0.147F, 1, 3, 2, 0F, -0.487F, 0F, 0F, -0.463F, -0.058F, 0F, -0.463F, -0.058F, -1.706F, -0.487F, 0F, -1.706F, 0F, -2.768F, 0F, -0.989F, -2.693F, 0F, -0.989F, -2.693F, -1.706F, 0F, -2.768F, -1.706F); // Trigger guard
		gunModel[257].setRotationPoint(0F, 0F, 0F);

		gunModel[258].addShapeBox(2.198F, -1.181F, -0.147F, 1, 3, 2, 0F, 0F, -0.069F, 0F, -0.969F, 0F, 0F, -0.969F, 0F, -1.706F, 0F, -0.069F, -1.706F, -0.554F, -2.848F, 0F, -0.457F, -2.923F, 0F, -0.457F, -2.923F, -1.706F, -0.554F, -2.848F, -1.706F); // Trigger guard
		gunModel[258].setRotationPoint(0F, 0F, 0F);

		gunModel[259].addShapeBox(1.685F, -1.55F, -0.147F, 1, 3, 2, 0F, 0F, -0.06F, 0F, -0.957F, 0F, 0F, -0.957F, 0F, -1.706F, 0F, -0.06F, -1.706F, -0.513F, -2.562F, 0F, -0.456F, -2.631F, 0F, -0.456F, -2.631F, -1.706F, -0.513F, -2.562F, -1.706F); // Trigger guard
		gunModel[259].setRotationPoint(0F, 0F, 0F);

		gunModel[260].addShapeBox(2.031F, -2.128F, -0.107F, 2, 2, 1, 0F, -0.069F, 0F, 0F, -1.598F, -0.096F, 0F, -1.598F, -0.096F, -0.786F, -0.069F, 0F, -0.786F, 0F, -1.562F, 0F, -1.742F, -1.595F, 0F, -1.742F, -1.595F, -0.786F, 0F, -1.562F, -0.786F); // Trigger
		gunModel[260].setRotationPoint(0F, 0F, 0F);

		gunModel[261].addShapeBox(2.031F, -1.723F, -0.107F, 2, 2, 1, 0F, 0F, -0.033F, 0F, -1.742F, 0F, 0F, -1.742F, 0F, -0.786F, 0F, -0.033F, -0.786F, -0.262F, -1.642F, 0F, -1.631F, -1.792F, 0F, -1.631F, -1.792F, -0.786F, -0.262F, -1.642F, -0.786F); // Trigger
		gunModel[261].setRotationPoint(0F, 0F, 0F);

		gunModel[262].addShapeBox(2.293F, -1.515F, -0.107F, 1, 2, 1, 0F, 0F, -0.15F, 0F, -0.893F, 0F, 0F, -0.893F, 0F, -0.786F, 0F, -0.15F, -0.786F, -0.411F, -1.748F, 0F, -0.557F, -1.836F, 0F, -0.557F, -1.836F, -0.786F, -0.411F, -1.748F, -0.786F); // Trigger
		gunModel[262].setRotationPoint(0F, 0F, 0F);

		gunModel[263].addShapeBox(1.027F, -1.173F, -0.36F, 1, 2, 3, 0F, -0.16F, 0F, 0F, -0.694F, 0F, -0.103F, -0.694F, 0F, -2.383F, -0.16F, 0F, -2.28F, 0F, -1.787F, 0F, -0.854F, -1.787F, -0.103F, -0.854F, -1.787F, -2.383F, 0F, -1.787F, -2.28F); // Grip
		gunModel[263].setRotationPoint(0F, 0F, 0F);

		gunModel[264].addShapeBox(0F, -1.173F, -0.36F, 1, 2, 3, 0F, -0.147F, 0F, -0.103F, -0.707F, 0F, 0F, -0.707F, 0F, -2.28F, -0.147F, 0F, -2.383F, 0F, -1.787F, -0.103F, -0.853F, -1.787F, 0F, -0.853F, -1.787F, -2.28F, 0F, -1.787F, -2.383F); // Grip
		gunModel[264].setRotationPoint(0F, 0F, 0F);

		gunModel[265].addShapeBox(0.147F, -1.173F, -0.36F, 4, 2, 3, 0F, -0.146F, 0F, 0F, -2.96F, 0F, 0F, -2.96F, 0F, -2.28F, -0.146F, 0F, -2.28F, 0F, -1.787F, 0F, -3.12F, -1.787F, 0F, -3.12F, -1.787F, -2.28F, 0F, -1.787F, -2.28F); // Grip
		gunModel[265].setRotationPoint(0F, 0F, 0F);

		gunModel[266].addShapeBox(0.253F, -0.96F, -0.36F, 1, 6, 3, 0F, -0.774F, 0F, 0F, -0.08F, 0F, -0.103F, -0.08F, 0F, -2.383F, -0.774F, 0F, -2.28F, 0F, -5.013F, 0F, -0.853F, -5.013F, -0.103F, -0.853F, -5.013F, -2.383F, 0F, -5.013F, -2.28F); // Grip
		gunModel[266].setRotationPoint(0F, 0F, 0F);

		gunModel[267].addShapeBox(-0.96F, -0.96F, -0.36F, 1, 6, 3, 0F, -0.96F, 0F, -0.103F, 0.107F, 0F, 0F, 0.107F, 0F, -2.28F, -0.96F, 0F, -2.383F, 0F, -5.013F, -0.103F, -0.853F, -5.013F, 0F, -0.853F, -5.013F, -2.28F, 0F, -5.013F, -2.383F); // Grip
		gunModel[267].setRotationPoint(0F, 0F, 0F);

		gunModel[268].addShapeBox(-0.813F, -0.96F, -0.36F, 5, 6, 3, 0F, -0.96F, 0F, 0F, -3.16F, 0F, 0F, -3.16F, 0F, -2.28F, -0.96F, 0F, -2.28F, 0F, -5.013F, 0F, -3.934F, -5.013F, 0F, -3.934F, -5.013F, -2.28F, 0F, -5.013F, -2.28F); // Grip
		gunModel[268].setRotationPoint(0F, 0F, 0F);

		gunModel[269].addShapeBox(0.067F, 0.027F, -0.36F, 1, 2, 3, 0F, -0.186F, 0F, 0F, -0.667F, 0F, -0.103F, -0.667F, 0F, -2.383F, -0.186F, 0F, -2.28F, 0F, -1.787F, 0F, -0.854F, -1.787F, -0.103F, -0.854F, -1.787F, -2.383F, 0F, -1.787F, -2.28F); // Grip
		gunModel[269].setRotationPoint(0F, 0F, 0F);

		gunModel[270].addShapeBox(-0.96F, 0.027F, -0.36F, 1, 1, 3, 0F, 0F, 0F, -0.103F, -0.853F, 0F, 0F, -0.853F, 0F, -2.28F, 0F, 0F, -2.383F, -0.067F, -0.787F, -0.103F, -0.787F, -0.787F, 0F, -0.787F, -0.787F, -2.28F, -0.067F, -0.787F, -2.383F); // Grip
		gunModel[270].setRotationPoint(0F, 0F, 0F);

		gunModel[271].addShapeBox(-0.813F, 0.027F, -0.36F, 5, 2, 3, 0F, 0F, 0F, 0F, -3.934F, 0F, 0F, -3.934F, 0F, -2.28F, 0F, 0F, -2.28F, -0.066F, -1.787F, 0F, -4.12F, -1.787F, 0F, -4.12F, -1.787F, -2.28F, -0.066F, -1.787F, -2.28F); // Grip
		gunModel[271].setRotationPoint(0F, 0F, 0F);

		gunModel[272].addShapeBox(0.04F, 0.24F, -0.36F, 1, 2, 3, 0F, -0.027F, 0F, 0F, -0.827F, 0F, -0.103F, -0.827F, 0F, -2.383F, -0.027F, 0F, -2.28F, 0F, -1.573F, 0F, -0.853F, -1.573F, -0.103F, -0.853F, -1.573F, -2.383F, 0F, -1.573F, -2.28F); // Grip
		gunModel[272].setRotationPoint(0F, 0F, 0F);

		gunModel[273].addShapeBox(-0.893F, 0.24F, -0.36F, 1, 3, 3, 0F, 0F, 0F, -0.103F, -0.854F, 0F, 0F, -0.854F, 0F, -2.28F, 0F, 0F, -2.383F, -0.493F, -2.573F, -0.103F, -0.36F, -2.573F, 0F, -0.36F, -2.573F, -2.28F, -0.493F, -2.573F, -2.383F); // Grip
		gunModel[273].setRotationPoint(0F, 0F, 0F);

		gunModel[274].addShapeBox(-0.747F, 0.24F, -0.36F, 4, 3, 3, 0F, 0F, 0F, 0F, -3.186F, 0F, 0F, -3.186F, 0F, -2.28F, 0F, 0F, -2.28F, -0.494F, -2.573F, 0F, -3.213F, -2.573F, 0F, -3.213F, -2.573F, -2.28F, -0.494F, -2.573F, -2.28F); // Grip
		gunModel[274].setRotationPoint(0F, 0F, 0F);

		gunModel[275].addShapeBox(-0.173F, 0.667F, -0.36F, 1, 2, 3, 0F, -0.213F, 0F, 0F, -0.64F, 0F, -0.103F, -0.64F, 0F, -2.383F, -0.213F, 0F, -2.28F, 0F, -1.847F, 0F, -0.854F, -1.847F, -0.103F, -0.854F, -1.847F, -2.383F, 0F, -1.847F, -2.28F); // Grip
		gunModel[275].setRotationPoint(0F, 0F, 0F);

		gunModel[276].addShapeBox(-0.4F, 0.667F, -0.36F, 1, 1, 3, 0F, 0F, 0F, -0.103F, -0.853F, 0F, 0F, -0.853F, 0F, -2.28F, 0F, 0F, -2.383F, -0.16F, -0.867F, -0.103F, -0.693F, -0.867F, 0F, -0.693F, -0.867F, -2.28F, -0.16F, -0.867F, -2.383F); // Grip
		gunModel[276].setRotationPoint(0F, 0F, 0F);

		gunModel[277].addShapeBox(-0.253F, 0.667F, -0.36F, 2, 2, 3, 0F, 0F, 0F, 0F, -1.707F, 0F, 0F, -1.707F, 0F, -2.28F, 0F, 0F, -2.28F, -0.16F, -1.82F, 0F, -1.92F, -1.82F, 0F, -1.92F, -1.82F, -2.28F, -0.16F, -1.82F, -2.28F); // Grip
		gunModel[277].setRotationPoint(0F, 0F, 0F);

		gunModel[278].addShapeBox(0.72F, -1.627F, -0.36F, 2, 1, 3, 0F, -0.078F, 0F, 0F, -1.811F, 0F, 0F, -1.811F, 0F, -2.28F, -0.078F, 0F, -2.28F, 0F, -0.922F, 0F, -1.733F, -0.922F, 0F, -1.733F, -0.922F, -2.28F, 0F, -0.922F, -2.28F); // Screw
		gunModel[278].setRotationPoint(0F, 0F, 0F);

		gunModel[279].addShapeBox(0.72F, -1.549F, -0.36F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.733F, 0F, 0F, -1.733F, 0F, -2.28F, 0F, 0F, -2.28F, 0F, -0.889F, 0F, -1.733F, -0.889F, 0F, -1.733F, -0.889F, -2.28F, 0F, -0.889F, -2.28F); // Screw
		gunModel[279].setRotationPoint(0F, 0F, 0F);

		gunModel[280].addShapeBox(0.72F, -1.438F, -0.36F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.733F, 0F, 0F, -1.733F, 0F, -2.28F, 0F, 0F, -2.28F, -0.078F, -0.922F, 0F, -1.811F, -0.922F, 0F, -1.811F, -0.922F, -2.28F, -0.078F, -0.922F, -2.28F); // Screw
		gunModel[280].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[6];
		ammoModel[0] = new ModelRendererTurbo(this, 0, 59, textureX, textureY); // Magazine
		ammoModel[1] = new ModelRendererTurbo(this, 56, 55, textureX, textureY); // Magazine
		ammoModel[2] = new ModelRendererTurbo(this, 12, 59, textureX, textureY); // Magazine
		ammoModel[3] = new ModelRendererTurbo(this, 158, 25, textureX, textureY); // Magazine
		ammoModel[4] = new ModelRendererTurbo(this, 168, 9, textureX, textureY); // Magazine
		ammoModel[5] = new ModelRendererTurbo(this, 118, 28, textureX, textureY); // Magazine

		ammoModel[0].addShapeBox(4.693F, -3.227F, 0.453F, 1, 1, 5, 0F, 0F, 0F, -0.075F, -0.813F, -0.054F, -0.075F, -0.813F, -0.054F, -4.034F, 0F, 0F, -4.034F, 0F, -0.906F, 0F, -0.813F, -0.853F, 0F, -0.813F, -0.853F, -3.96F, 0F, -0.906F, -3.96F); // Magazine
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(4.693F, -3.133F, 0.453F, 1, 4, 5, 0F, 0F, 0F, 0F, -0.813F, -0.053F, 0F, -0.813F, -0.053F, -3.96F, 0F, 0F, -3.96F, 0F, -3.014F, 0F, -0.813F, -3.04F, 0F, -0.813F, -3.04F, -3.96F, 0F, -3.014F, -3.96F); // Magazine
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(4.693F, -2.173F, 0.453F, 1, 1, 5, 0F, 0F, -0.026F, 0F, -0.813F, 0F, 0F, -0.813F, 0F, -3.96F, 0F, -0.026F, -3.96F, 0F, -0.88F, -0.075F, -0.813F, -0.907F, -0.075F, -0.813F, -0.907F, -4.034F, 0F, -0.88F, -4.034F); // Magazine
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(3.093F, -3.227F, 0.453F, 7, 1, 5, 0F, 0F, -0.027F, -0.075F, -5.4F, 0F, -0.075F, -5.4F, 0F, -4.034F, 0F, -0.027F, -4.034F, 0F, -0.88F, 0F, -5.4F, -0.906F, 0F, -5.4F, -0.906F, -3.96F, 0F, -0.88F, -3.96F); // Magazine
		ammoModel[3].setRotationPoint(0F, 0F, 0F);

		ammoModel[4].addShapeBox(3.093F, -3.133F, 0.453F, 7, 4, 5, 0F, 0F, -0.026F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -3.96F, 0F, -0.026F, -3.96F, 0F, -3.014F, 0F, -5.4F, -3.014F, 0F, -5.4F, -3.014F, -3.96F, 0F, -3.014F, -3.96F); // Magazine
		ammoModel[4].setRotationPoint(0F, 0F, 0F);

		ammoModel[5].addShapeBox(3.093F, -2.147F, 0.453F, 7, 1, 5, 0F, 0F, 0F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -3.96F, 0F, 0F, -3.96F, 0F, -0.906F, -0.075F, -5.4F, -0.906F, -0.075F, -5.4F, -0.906F, -4.034F, 0F, -0.906F, -4.034F); // Magazine
		ammoModel[5].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(10.587F / 16F, 3.307F / 16F, 0F);

		barrelAttachPoint = new Vector3f(10.587F / 16F, 3.307F / 16F, 0F);
		scopeAttachPoint = new Vector3f(-1.84F / 16F, 3.893F / 16F, 0F);
		gripAttachPoint = new Vector3f(5.627F / 16F, 2.187F / 16F, 0F);
		stockAttachPoint = new Vector3f(-4.693F / 16F, 3.347F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
