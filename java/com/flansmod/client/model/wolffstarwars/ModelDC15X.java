// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DC15X

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDC15X extends ModelGun //Same as Filename
{
	int textureX = 224;
	int textureY = 224;

	public ModelDC15X() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[211];
		gunModel[0] = new ModelRendererTurbo(this, 134, 75, textureX, textureY); // Muzzle brake
		gunModel[1] = new ModelRendererTurbo(this, 54, 77, textureX, textureY); // Muzzle brake
		gunModel[2] = new ModelRendererTurbo(this, 202, 77, textureX, textureY); // Muzzle brake
		gunModel[3] = new ModelRendererTurbo(this, 172, 78, textureX, textureY); // Muzzle brake
		gunModel[4] = new ModelRendererTurbo(this, 152, 80, textureX, textureY); // Muzzle brake
		gunModel[5] = new ModelRendererTurbo(this, 0, 81, textureX, textureY); // Muzzle brake
		gunModel[6] = new ModelRendererTurbo(this, 112, 97, textureX, textureY); // Bore
		gunModel[7] = new ModelRendererTurbo(this, 0, 99, textureX, textureY); // Bore
		gunModel[8] = new ModelRendererTurbo(this, 204, 12, textureX, textureY); // Muzzle ports
		gunModel[9] = new ModelRendererTurbo(this, 134, 66, textureX, textureY); // Muzzle ports
		gunModel[10] = new ModelRendererTurbo(this, 134, 52, textureX, textureY); // Muzzle housing
		gunModel[11] = new ModelRendererTurbo(this, 158, 52, textureX, textureY); // Muzzle housing
		gunModel[12] = new ModelRendererTurbo(this, 174, 23, textureX, textureY); // Muzzle housing
		gunModel[13] = new ModelRendererTurbo(this, 0, 27, textureX, textureY); // Muzzle housing
		gunModel[14] = new ModelRendererTurbo(this, 196, 48, textureX, textureY); // Housing collar
		gunModel[15] = new ModelRendererTurbo(this, 30, 50, textureX, textureY); // Housing collar
		gunModel[16] = new ModelRendererTurbo(this, 44, 27, textureX, textureY); // Barrel block
		gunModel[17] = new ModelRendererTurbo(this, 78, 27, textureX, textureY); // Barrel block
		gunModel[18] = new ModelRendererTurbo(this, 110, 50, textureX, textureY); // Collar ring
		gunModel[19] = new ModelRendererTurbo(this, 0, 52, textureX, textureY); // Collar ring
		gunModel[20] = new ModelRendererTurbo(this, 110, 50, textureX, textureY); // Collar ring
		gunModel[21] = new ModelRendererTurbo(this, 0, 52, textureX, textureY); // Collar ring
		gunModel[22] = new ModelRendererTurbo(this, 0, 12, textureX, textureY); // Barrel
		gunModel[23] = new ModelRendererTurbo(this, 102, 12, textureX, textureY); // Barrel
		gunModel[24] = new ModelRendererTurbo(this, 0, 18, textureX, textureY); // Barrel
		gunModel[25] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel rail
		gunModel[26] = new ModelRendererTurbo(this, 104, 0, textureX, textureY); // Barrel rail
		gunModel[27] = new ModelRendererTurbo(this, 0, 6, textureX, textureY); // Barrel rail
		gunModel[28] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Barrel rail
		gunModel[29] = new ModelRendererTurbo(this, 104, 6, textureX, textureY); // Barrel rail
		gunModel[30] = new ModelRendererTurbo(this, 0, 6, textureX, textureY); // Barrel rail
		gunModel[31] = new ModelRendererTurbo(this, 154, 73, textureX, textureY); // Barrel bridge
		gunModel[32] = new ModelRendererTurbo(this, 98, 72, textureX, textureY); // Barrel bridge
		gunModel[33] = new ModelRendererTurbo(this, 18, 74, textureX, textureY); // Barrel bridge
		gunModel[34] = new ModelRendererTurbo(this, 154, 73, textureX, textureY); // Barrel bridge
		gunModel[35] = new ModelRendererTurbo(this, 116, 72, textureX, textureY); // Barrel bridge
		gunModel[36] = new ModelRendererTurbo(this, 18, 74, textureX, textureY); // Barrel bridge
		gunModel[37] = new ModelRendererTurbo(this, 154, 73, textureX, textureY); // Barrel bridge
		gunModel[38] = new ModelRendererTurbo(this, 98, 72, textureX, textureY); // Barrel bridge
		gunModel[39] = new ModelRendererTurbo(this, 18, 74, textureX, textureY); // Barrel bridge
		gunModel[40] = new ModelRendererTurbo(this, 154, 73, textureX, textureY); // Barrel bridge
		gunModel[41] = new ModelRendererTurbo(this, 116, 72, textureX, textureY); // Barrel bridge
		gunModel[42] = new ModelRendererTurbo(this, 18, 74, textureX, textureY); // Barrel bridge
		gunModel[43] = new ModelRendererTurbo(this, 154, 73, textureX, textureY); // Barrel bridge
		gunModel[44] = new ModelRendererTurbo(this, 116, 72, textureX, textureY); // Barrel bridge
		gunModel[45] = new ModelRendererTurbo(this, 18, 74, textureX, textureY); // Barrel bridge
		gunModel[46] = new ModelRendererTurbo(this, 154, 73, textureX, textureY); // Barrel bridge
		gunModel[47] = new ModelRendererTurbo(this, 98, 72, textureX, textureY); // Barrel bridge
		gunModel[48] = new ModelRendererTurbo(this, 18, 74, textureX, textureY); // Barrel bridge
		gunModel[49] = new ModelRendererTurbo(this, 102, 18, textureX, textureY); // Heat shield
		gunModel[50] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[51] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[52] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[53] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[54] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[55] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[56] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[57] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[58] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[59] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[60] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[61] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[62] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[63] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[64] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[65] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[66] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[67] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[68] = new ModelRendererTurbo(this, 0, 93, textureX, textureY); // Heat shield rib
		gunModel[69] = new ModelRendererTurbo(this, 32, 87, textureX, textureY); // Bipod mount
		gunModel[70] = new ModelRendererTurbo(this, 150, 86, textureX, textureY); // Bipod mount
		gunModel[71] = new ModelRendererTurbo(this, 52, 108, textureX, textureY); // Bipod mount
		gunModel[72] = new ModelRendererTurbo(this, 48, 90, textureX, textureY); // Bipod mount
		gunModel[73] = new ModelRendererTurbo(this, 0, 87, textureX, textureY); // Bipod mount
		gunModel[74] = new ModelRendererTurbo(this, 64, 90, textureX, textureY); // Bipod mount
		gunModel[75] = new ModelRendererTurbo(this, 126, 67, textureX, textureY); // Bipod mount
		gunModel[76] = new ModelRendererTurbo(this, 214, 37, textureX, textureY); // Bipod mount
		gunModel[77] = new ModelRendererTurbo(this, 102, 41, textureX, textureY); // Bipod mount
		gunModel[78] = new ModelRendererTurbo(this, 0, 24, textureX, textureY); // Folded bipod
		gunModel[79] = new ModelRendererTurbo(this, 102, 23, textureX, textureY); // Folded bipod
		gunModel[80] = new ModelRendererTurbo(this, 138, 108, textureX, textureY); // Folded bipod
		gunModel[81] = new ModelRendererTurbo(this, 92, 24, textureX, textureY); // Folded bipod
		gunModel[82] = new ModelRendererTurbo(this, 218, 21, textureX, textureY); // Folded bipod
		gunModel[83] = new ModelRendererTurbo(this, 218, 26, textureX, textureY); // Folded bipod
		gunModel[84] = new ModelRendererTurbo(this, 186, 90, textureX, textureY); // Coil housing
		gunModel[85] = new ModelRendererTurbo(this, 202, 65, textureX, textureY); // Coil housing
		gunModel[86] = new ModelRendererTurbo(this, 36, 74, textureX, textureY); // Coil housing
		gunModel[87] = new ModelRendererTurbo(this, 146, 27, textureX, textureY); // Coil housing
		gunModel[88] = new ModelRendererTurbo(this, 58, 50, textureX, textureY); // Coil housing
		gunModel[89] = new ModelRendererTurbo(this, 84, 50, textureX, textureY); // Coil housing
		gunModel[90] = new ModelRendererTurbo(this, 154, 66, textureX, textureY); // Coil housing
		gunModel[91] = new ModelRendererTurbo(this, 182, 65, textureX, textureY); // Coil housing
		gunModel[92] = new ModelRendererTurbo(this, 24, 67, textureX, textureY); // Coil housing
		gunModel[93] = new ModelRendererTurbo(this, 200, 90, textureX, textureY); // Coil housing
		gunModel[94] = new ModelRendererTurbo(this, 0, 69, textureX, textureY); // Coil housing
		gunModel[95] = new ModelRendererTurbo(this, 54, 83, textureX, textureY); // Coil housing
		gunModel[96] = new ModelRendererTurbo(this, 146, 37, textureX, textureY); // Receiver collar
		gunModel[97] = new ModelRendererTurbo(this, 180, 37, textureX, textureY); // Receiver collar
		gunModel[98] = new ModelRendererTurbo(this, 84, 57, textureX, textureY); // Collar ring
		gunModel[99] = new ModelRendererTurbo(this, 58, 63, textureX, textureY); // Collar ring
		gunModel[100] = new ModelRendererTurbo(this, 46, 94, textureX, textureY); // Receiver
		gunModel[101] = new ModelRendererTurbo(this, 182, 52, textureX, textureY); // Receiver
		gunModel[102] = new ModelRendererTurbo(this, 60, 94, textureX, textureY); // Receiver
		gunModel[103] = new ModelRendererTurbo(this, 112, 39, textureX, textureY); // Receiver
		gunModel[104] = new ModelRendererTurbo(this, 112, 27, textureX, textureY); // Receiver
		gunModel[105] = new ModelRendererTurbo(this, 0, 41, textureX, textureY); // Receiver
		gunModel[106] = new ModelRendererTurbo(this, 12, 99, textureX, textureY); // Receiver
		gunModel[107] = new ModelRendererTurbo(this, 134, 90, textureX, textureY); // Receiver
		gunModel[108] = new ModelRendererTurbo(this, 24, 99, textureX, textureY); // Receiver
		gunModel[109] = new ModelRendererTurbo(this, 18, 81, textureX, textureY); // Receiver
		gunModel[110] = new ModelRendererTurbo(this, 80, 71, textureX, textureY); // Receiver
		gunModel[111] = new ModelRendererTurbo(this, 100, 94, textureX, textureY); // Receiver
		gunModel[112] = new ModelRendererTurbo(this, 204, 21, textureX, textureY); // Cell latch
		gunModel[113] = new ModelRendererTurbo(this, 190, 83, textureX, textureY); // Screw
		gunModel[114] = new ModelRendererTurbo(this, 206, 83, textureX, textureY); // Screw
		gunModel[115] = new ModelRendererTurbo(this, 170, 84, textureX, textureY); // Screw
		gunModel[116] = new ModelRendererTurbo(this, 136, 48, textureX, textureY); // Scope mount
		gunModel[117] = new ModelRendererTurbo(this, 0, 47, textureX, textureY); // Scope mount
		gunModel[118] = new ModelRendererTurbo(this, 166, 48, textureX, textureY); // Scope mount
		gunModel[119] = new ModelRendererTurbo(this, 172, 99, textureX, textureY); // Scope ring
		gunModel[120] = new ModelRendererTurbo(this, 44, 67, textureX, textureY); // Scope ring
		gunModel[121] = new ModelRendererTurbo(this, 16, 92, textureX, textureY); // Scope ring
		gunModel[122] = new ModelRendererTurbo(this, 148, 92, textureX, textureY); // Scope ring
		gunModel[123] = new ModelRendererTurbo(this, 200, 99, textureX, textureY); // Scope ring
		gunModel[124] = new ModelRendererTurbo(this, 172, 99, textureX, textureY); // Scope ring
		gunModel[125] = new ModelRendererTurbo(this, 44, 67, textureX, textureY); // Scope ring
		gunModel[126] = new ModelRendererTurbo(this, 16, 92, textureX, textureY); // Scope ring
		gunModel[127] = new ModelRendererTurbo(this, 148, 92, textureX, textureY); // Scope ring
		gunModel[128] = new ModelRendererTurbo(this, 200, 99, textureX, textureY); // Scope ring
		gunModel[129] = new ModelRendererTurbo(this, 34, 46, textureX, textureY); // Scope
		gunModel[130] = new ModelRendererTurbo(this, 34, 41, textureX, textureY); // Scope
		gunModel[131] = new ModelRendererTurbo(this, 68, 41, textureX, textureY); // Scope
		gunModel[132] = new ModelRendererTurbo(this, 102, 45, textureX, textureY); // Scope
		gunModel[133] = new ModelRendererTurbo(this, 66, 46, textureX, textureY); // Scope
		gunModel[134] = new ModelRendererTurbo(this, 212, 99, textureX, textureY); // Scope
		gunModel[135] = new ModelRendererTurbo(this, 72, 82, textureX, textureY); // Scope
		gunModel[136] = new ModelRendererTurbo(this, 88, 82, textureX, textureY); // Scope
		gunModel[137] = new ModelRendererTurbo(this, 104, 82, textureX, textureY); // Scope
		gunModel[138] = new ModelRendererTurbo(this, 36, 100, textureX, textureY); // Scope
		gunModel[139] = new ModelRendererTurbo(this, 136, 45, textureX, textureY); // Scope objective
		gunModel[140] = new ModelRendererTurbo(this, 214, 96, textureX, textureY); // Scope objective
		gunModel[141] = new ModelRendererTurbo(this, 134, 102, textureX, textureY); // Scope objective
		gunModel[142] = new ModelRendererTurbo(this, 100, 103, textureX, textureY); // Scope objective
		gunModel[143] = new ModelRendererTurbo(this, 124, 103, textureX, textureY); // Scope objective
		gunModel[144] = new ModelRendererTurbo(this, 48, 105, textureX, textureY); // Scope objective
		gunModel[145] = new ModelRendererTurbo(this, 58, 105, textureX, textureY); // Scope objective
		gunModel[146] = new ModelRendererTurbo(this, 110, 105, textureX, textureY); // Scope objective
		gunModel[147] = new ModelRendererTurbo(this, 134, 105, textureX, textureY); // Scope objective
		gunModel[148] = new ModelRendererTurbo(this, 172, 105, textureX, textureY); // Scope objective
		gunModel[149] = new ModelRendererTurbo(this, 182, 105, textureX, textureY); // Scope objective
		gunModel[150] = new ModelRendererTurbo(this, 192, 105, textureX, textureY); // Scope objective
		gunModel[151] = new ModelRendererTurbo(this, 202, 105, textureX, textureY); // Scope eyepiece
		gunModel[152] = new ModelRendererTurbo(this, 212, 105, textureX, textureY); // Scope eyepiece
		gunModel[153] = new ModelRendererTurbo(this, 12, 106, textureX, textureY); // Scope eyepiece
		gunModel[154] = new ModelRendererTurbo(this, 22, 106, textureX, textureY); // Scope eyepiece
		gunModel[155] = new ModelRendererTurbo(this, 32, 106, textureX, textureY); // Scope eyepiece
		gunModel[156] = new ModelRendererTurbo(this, 68, 106, textureX, textureY); // Scope eyepiece
		gunModel[157] = new ModelRendererTurbo(this, 78, 106, textureX, textureY); // Scope eyepiece
		gunModel[158] = new ModelRendererTurbo(this, 100, 106, textureX, textureY); // Scope eyepiece
		gunModel[159] = new ModelRendererTurbo(this, 120, 106, textureX, textureY); // Scope eyepiece
		gunModel[160] = new ModelRendererTurbo(this, 144, 106, textureX, textureY); // Scope eyepiece
		gunModel[161] = new ModelRendererTurbo(this, 154, 106, textureX, textureY); // Scope eyepiece
		gunModel[162] = new ModelRendererTurbo(this, 0, 107, textureX, textureY); // Scope eyepiece
		gunModel[163] = new ModelRendererTurbo(this, 214, 90, textureX, textureY); // Scope lens
		gunModel[164] = new ModelRendererTurbo(this, 74, 99, textureX, textureY); // Scope lens
		gunModel[165] = new ModelRendererTurbo(this, 148, 99, textureX, textureY); // Scope lens
		gunModel[166] = new ModelRendererTurbo(this, 160, 99, textureX, textureY); // Scope lens
		gunModel[167] = new ModelRendererTurbo(this, 124, 97, textureX, textureY); // Scope lens
		gunModel[168] = new ModelRendererTurbo(this, 26, 109, textureX, textureY); // Scope lens
		gunModel[169] = new ModelRendererTurbo(this, 214, 43, textureX, textureY); // Scope lens
		gunModel[170] = new ModelRendererTurbo(this, 172, 73, textureX, textureY); // Scope lens
		gunModel[171] = new ModelRendererTurbo(this, 190, 78, textureX, textureY); // Scope lens
		gunModel[172] = new ModelRendererTurbo(this, 34, 109, textureX, textureY); // Scope lens
		gunModel[173] = new ModelRendererTurbo(this, 166, 34, textureX, textureY); // Scope turret
		gunModel[174] = new ModelRendererTurbo(this, 68, 109, textureX, textureY); // Scope turret
		gunModel[175] = new ModelRendererTurbo(this, 76, 109, textureX, textureY); // Scope turret
		gunModel[176] = new ModelRendererTurbo(this, 196, 108, textureX, textureY); // Grip
		gunModel[177] = new ModelRendererTurbo(this, 204, 108, textureX, textureY); // Grip
		gunModel[178] = new ModelRendererTurbo(this, 36, 81, textureX, textureY); // Grip
		gunModel[179] = new ModelRendererTurbo(this, 60, 108, textureX, textureY); // Grip
		gunModel[180] = new ModelRendererTurbo(this, 110, 108, textureX, textureY); // Grip
		gunModel[181] = new ModelRendererTurbo(this, 32, 91, textureX, textureY); // Grip
		gunModel[182] = new ModelRendererTurbo(this, 130, 108, textureX, textureY); // Grip
		gunModel[183] = new ModelRendererTurbo(this, 172, 108, textureX, textureY); // Grip
		gunModel[184] = new ModelRendererTurbo(this, 166, 91, textureX, textureY); // Grip
		gunModel[185] = new ModelRendererTurbo(this, 72, 77, textureX, textureY); // Grip
		gunModel[186] = new ModelRendererTurbo(this, 18, 109, textureX, textureY); // Grip
		gunModel[187] = new ModelRendererTurbo(this, 74, 94, textureX, textureY); // Grip
		gunModel[188] = new ModelRendererTurbo(this, 16, 87, textureX, textureY); // Grip cap
		gunModel[189] = new ModelRendererTurbo(this, 48, 100, textureX, textureY); // Screw
		gunModel[190] = new ModelRendererTurbo(this, 58, 100, textureX, textureY); // Screw
		gunModel[191] = new ModelRendererTurbo(this, 184, 100, textureX, textureY); // Screw
		gunModel[192] = new ModelRendererTurbo(this, 218, 31, textureX, textureY); // Trigger guard
		gunModel[193] = new ModelRendererTurbo(this, 24, 52, textureX, textureY); // Trigger guard
		gunModel[194] = new ModelRendererTurbo(this, 42, 108, textureX, textureY); // Trigger guard
		gunModel[195] = new ModelRendererTurbo(this, 100, 109, textureX, textureY); // Trigger guard
		gunModel[196] = new ModelRendererTurbo(this, 98, 46, textureX, textureY); // Trigger
		gunModel[197] = new ModelRendererTurbo(this, 30, 47, textureX, textureY); // Trigger
		gunModel[198] = new ModelRendererTurbo(this, 80, 90, textureX, textureY); // Stock neck
		gunModel[199] = new ModelRendererTurbo(this, 134, 81, textureX, textureY); // Stock neck
		gunModel[200] = new ModelRendererTurbo(this, 96, 90, textureX, textureY); // Stock neck
		gunModel[201] = new ModelRendererTurbo(this, 180, 108, textureX, textureY); // Stock
		gunModel[202] = new ModelRendererTurbo(this, 208, 0, textureX, textureY); // Stock
		gunModel[203] = new ModelRendererTurbo(this, 174, 66, textureX, textureY); // Stock
		gunModel[204] = new ModelRendererTurbo(this, 112, 90, textureX, textureY); // Stock
		gunModel[205] = new ModelRendererTurbo(this, 120, 82, textureX, textureY); // Stock
		gunModel[206] = new ModelRendererTurbo(this, 188, 108, textureX, textureY); // Stock
		gunModel[207] = new ModelRendererTurbo(this, 212, 108, textureX, textureY); // Stock
		gunModel[208] = new ModelRendererTurbo(this, 88, 94, textureX, textureY); // Stock
		gunModel[209] = new ModelRendererTurbo(this, 10, 109, textureX, textureY); // Stock
		gunModel[210] = new ModelRendererTurbo(this, 164, 106, textureX, textureY); // Butt plate

		gunModel[0].addShapeBox(26.157F, -3.554F, -0.414F, 5, 2, 4, 0F, 0F, 0F, 0F, -3.815F, 0F, 0F, -3.815F, 0F, -3.172F, 0F, 0F, -3.172F, 0F, -1.724F, -0.16F, -3.815F, -1.724F, -0.16F, -3.815F, -1.724F, -3.332F, 0F, -1.724F, -3.332F); // Muzzle brake
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(26.157F, -3.554F, 0.254F, 5, 2, 4, 0F, 0F, 0F, -0.16F, -3.815F, 0F, -0.16F, -3.815F, -0.717F, -3.427F, 0F, -0.717F, -3.427F, 0F, -1.724F, 0F, -3.815F, -1.724F, 0F, -3.815F, -1.283F, -3.745F, 0F, -1.283F, -3.745F); // Muzzle brake
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(26.157F, -2.837F, 0.254F, 5, 2, 4, 0F, 0F, 0F, -0.573F, -3.815F, 0F, -0.573F, -3.815F, -0.716F, -3.84F, 0F, -0.716F, -3.84F, 0F, -2F, -0.255F, -3.815F, -2F, -0.255F, -3.815F, -1.56F, -4F, 0F, -1.56F, -4F); // Muzzle brake
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(26.157F, -2.397F, -0.414F, 5, 2, 4, 0F, 0F, -0.276F, -0.828F, -3.815F, -0.276F, -0.828F, -3.815F, -0.276F, -4F, 0F, -0.276F, -4F, 0F, -2F, -0.668F, -3.815F, -2F, -0.668F, -3.815F, -2F, -3.84F, 0F, -2F, -3.84F); // Muzzle brake
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(26.157F, -2.837F, -0.827F, 5, 2, 4, 0F, 0F, -0.716F, -0.413F, -3.815F, -0.716F, -0.413F, -3.815F, 0F, -4F, 0F, 0F, -4F, 0F, -1.56F, -0.573F, -3.815F, -1.56F, -0.573F, -3.815F, -2F, -3.682F, 0F, -2F, -3.682F); // Muzzle brake
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(26.157F, -3.554F, -0.827F, 5, 2, 4, 0F, 0F, -0.717F, 0F, -3.815F, -0.717F, 0F, -3.815F, 0F, -3.587F, 0F, 0F, -3.587F, 0F, -1.283F, -0.318F, -3.815F, -1.283F, -0.318F, -3.815F, -1.724F, -3.427F, 0F, -1.724F, -3.427F); // Muzzle brake
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(26.129F, -3.306F, -0.541F, 1, 3, 5, 0F, 0F, 0F, -0.271F, -0.944F, 0F, -0.271F, -0.944F, 0F, -4.189F, 0F, 0F, -4.189F, 0F, -2.531F, 0F, -0.944F, -2.531F, 0F, -0.944F, -2.531F, -3.918F, 0F, -2.531F, -3.918F); // Bore
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(26.129F, -2.837F, -0.541F, 1, 3, 5, 0F, 0F, 0F, 0F, -0.944F, 0F, 0F, -0.944F, 0F, -3.918F, 0F, 0F, -3.918F, 0F, -2.532F, -0.271F, -0.944F, -2.532F, -0.271F, -0.944F, -2.532F, -4.189F, 0F, -2.532F, -4.189F); // Bore
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(25.248F, -3.457F, -0.716F, 4, 3, 6, 0F, 0F, 0F, -0.358F, -3.091F, 0F, -0.358F, -3.091F, 0F, -4.926F, 0F, 0F, -4.926F, 0F, -2.38F, 0F, -3.091F, -2.38F, 0F, -3.091F, -2.38F, -4.568F, 0F, -2.38F, -4.568F); // Muzzle ports
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(25.248F, -2.837F, -0.716F, 4, 3, 6, 0F, 0F, 0F, 0F, -3.091F, 0F, 0F, -3.091F, 0F, -4.568F, 0F, 0F, -4.568F, 0F, -2.381F, -0.358F, -3.091F, -2.381F, -0.358F, -3.091F, -2.381F, -4.926F, 0F, -2.381F, -4.926F); // Muzzle ports
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(24.642F, -3.747F, -1.05F, 3, 5, 9, 0F, 0F, 0F, -0.525F, -2.394F, -0.276F, -0.684F, -2.394F, -0.276F, -7.584F, 0F, 0F, -7.425F, 0F, -4.09F, 0F, -2.394F, -4.09F, -0.318F, -2.394F, -4.09F, -7.218F, 0F, -4.09F, -6.9F); // Muzzle housing
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(24.642F, -2.837F, -1.05F, 3, 5, 9, 0F, 0F, 0F, 0F, -2.394F, 0F, -0.318F, -2.394F, 0F, -7.218F, 0F, 0F, -6.9F, 0F, -4.091F, -0.525F, -2.394F, -4.367F, -0.684F, -2.394F, -4.367F, -7.584F, 0F, -4.091F, -7.425F); // Muzzle housing
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(21.501F, -3.747F, -1.05F, 13, 5, 9, 0F, 0F, 0F, -0.525F, -9.859F, 0F, -0.525F, -9.859F, 0F, -7.425F, 0F, 0F, -7.425F, 0F, -4.09F, 0F, -9.859F, -4.09F, 0F, -9.859F, -4.09F, -6.9F, 0F, -4.09F, -6.9F); // Muzzle housing
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(21.501F, -2.837F, -1.05F, 13, 5, 9, 0F, 0F, 0F, 0F, -9.859F, 0F, 0F, -9.859F, 0F, -6.9F, 0F, 0F, -6.9F, 0F, -4.091F, -0.525F, -9.859F, -4.091F, -0.525F, -9.859F, -4.091F, -7.425F, 0F, -4.091F, -7.425F); // Muzzle housing
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(20.793F, -3.939F, -1.272F, 3, 6, 11, 0F, 0F, 0F, -0.636F, -2.272F, 0F, -0.636F, -2.272F, 0F, -9.092F, 0F, 0F, -9.092F, 0F, -4.898F, 0F, -2.272F, -4.898F, 0F, -2.272F, -4.898F, -8.456F, 0F, -4.898F, -8.456F); // Housing collar
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(20.793F, -2.837F, -1.272F, 3, 6, 11, 0F, 0F, 0F, 0F, -2.272F, 0F, 0F, -2.272F, 0F, -8.456F, 0F, 0F, -8.456F, 0F, -4.899F, -0.636F, -2.272F, -4.899F, -0.636F, -2.272F, -4.899F, -9.092F, 0F, -4.899F, -9.092F); // Housing collar
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(18.994F, -3.802F, -1.113F, 8, 5, 9, 0F, 0F, 0F, -0.556F, -6.181F, 0F, -0.556F, -6.181F, 0F, -7.33F, 0F, 0F, -7.33F, 0F, -4.035F, 0F, -6.181F, -4.035F, 0F, -6.181F, -4.035F, -6.774F, 0F, -4.035F, -6.774F); // Barrel block
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(18.994F, -2.837F, -1.113F, 8, 5, 9, 0F, 0F, 0F, 0F, -6.181F, 0F, 0F, -6.181F, 0F, -6.774F, 0F, 0F, -6.774F, 0F, -4.036F, -0.556F, -6.181F, -4.036F, -0.556F, -6.181F, -4.036F, -7.33F, 0F, -4.036F, -7.33F); // Barrel block
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(21.364F, -3.981F, -1.32F, 1, 6, 11, 0F, 0F, 0F, -0.66F, -0.863F, 0F, -0.66F, -0.863F, 0F, -9.02F, 0F, 0F, -9.02F, 0F, -4.856F, 0F, -0.863F, -4.856F, 0F, -0.863F, -4.856F, -8.36F, 0F, -4.856F, -8.36F); // Collar ring
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(21.364F, -2.837F, -1.32F, 1, 6, 11, 0F, 0F, 0F, 0F, -0.863F, 0F, 0F, -0.863F, 0F, -8.36F, 0F, 0F, -8.36F, 0F, -4.857F, -0.66F, -0.863F, -4.857F, -0.66F, -0.863F, -4.857F, -9.02F, 0F, -4.857F, -9.02F); // Collar ring
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(20.813F, -3.981F, -1.32F, 1, 6, 11, 0F, 0F, 0F, -0.66F, -0.863F, 0F, -0.66F, -0.863F, 0F, -9.02F, 0F, 0F, -9.02F, 0F, -4.856F, 0F, -0.863F, -4.856F, 0F, -0.863F, -4.856F, -8.36F, 0F, -4.856F, -8.36F); // Collar ring
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(20.813F, -2.837F, -1.32F, 1, 6, 11, 0F, 0F, 0F, 0F, -0.863F, 0F, 0F, -0.863F, 0F, -8.36F, 0F, 0F, -8.36F, 0F, -4.857F, -0.66F, -0.863F, -4.857F, -0.66F, -0.863F, -4.857F, -9.02F, 0F, -4.857F, -9.02F); // Collar ring
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(7.369F, -3.251F, -0.413F, 47, 2, 4, 0F, 0F, 0F, -0.242F, -35.375F, 0F, -0.242F, -35.375F, 0F, -3.416F, 0F, 0F, -3.416F, 0F, -1.758F, 0F, -35.375F, -1.758F, 0F, -35.375F, -1.758F, -3.174F, 0F, -1.758F, -3.174F); // Barrel
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(7.369F, -3.009F, -0.413F, 47, 2, 4, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.174F, 0F, 0F, -3.174F, 0F, -1.657F, 0F, -35.375F, -1.657F, 0F, -35.375F, -1.657F, -3.174F, 0F, -1.657F, -3.174F); // Barrel
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(7.369F, -2.666F, -0.413F, 47, 2, 4, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.174F, 0F, 0F, -3.174F, 0F, -1.758F, -0.242F, -35.375F, -1.758F, -0.242F, -35.375F, -1.758F, -3.416F, 0F, -1.758F, -3.416F); // Barrel
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(7.369F, -3.278F, -0.62F, 47, 1, 5, 0F, 0F, 0F, -0.044F, -35.375F, 0F, -0.044F, -35.375F, 0F, -3.804F, 0F, 0F, -3.804F, 0F, -0.945F, 0F, -35.375F, -0.945F, 0F, -35.375F, -0.945F, -3.76F, 0F, -0.945F, -3.76F); // Barrel rail
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(7.369F, -3.223F, -0.62F, 47, 1, 5, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.76F, 0F, 0F, -3.76F, 0F, -0.917F, 0F, -35.375F, -0.917F, 0F, -35.375F, -0.917F, -3.76F, 0F, -0.917F, -3.76F); // Barrel rail
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(7.369F, -3.14F, -0.62F, 47, 1, 5, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.76F, 0F, 0F, -3.76F, 0F, -0.945F, -0.044F, -35.375F, -0.945F, -0.044F, -35.375F, -0.945F, -3.804F, 0F, -0.945F, -3.804F); // Barrel rail
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(7.369F, -2.534F, -0.62F, 47, 1, 5, 0F, 0F, 0F, -0.044F, -35.375F, 0F, -0.044F, -35.375F, 0F, -3.804F, 0F, 0F, -3.804F, 0F, -0.945F, 0F, -35.375F, -0.945F, 0F, -35.375F, -0.945F, -3.76F, 0F, -0.945F, -3.76F); // Barrel rail
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(7.369F, -2.479F, -0.62F, 47, 1, 5, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.76F, 0F, 0F, -3.76F, 0F, -0.89F, 0F, -35.375F, -0.89F, 0F, -35.375F, -0.89F, -3.76F, 0F, -0.89F, -3.76F); // Barrel rail
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(7.369F, -2.369F, -0.62F, 47, 1, 5, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.76F, 0F, 0F, -3.76F, 0F, -0.945F, -0.044F, -35.375F, -0.945F, -0.044F, -35.375F, -0.945F, -3.804F, 0F, -0.945F, -3.804F); // Barrel rail
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(18.457F, -3.298F, -0.647F, 3, 1, 6, 0F, 0F, 0F, -0.044F, -2.463F, 0F, -0.044F, -2.463F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -0.925F, 0F, -2.463F, -0.925F, 0F, -2.463F, -0.925F, -4.706F, 0F, -0.925F, -4.706F); // Barrel bridge
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(18.457F, -3.223F, -0.647F, 3, 4, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -3.146F, 0F, -2.463F, -3.146F, 0F, -2.463F, -3.146F, -4.706F, 0F, -3.146F, -4.706F); // Barrel bridge
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(18.457F, -2.369F, -0.647F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -0.925F, -0.044F, -2.463F, -0.925F, -0.044F, -2.463F, -0.925F, -4.75F, 0F, -0.925F, -4.75F); // Barrel bridge
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(16.24F, -3.298F, -0.647F, 3, 1, 6, 0F, 0F, 0F, -0.044F, -2.463F, 0F, -0.044F, -2.463F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -0.925F, 0F, -2.463F, -0.925F, 0F, -2.463F, -0.925F, -4.706F, 0F, -0.925F, -4.706F); // Barrel bridge
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(16.24F, -3.223F, -0.647F, 3, 4, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -3.146F, 0F, -2.463F, -3.146F, 0F, -2.463F, -3.146F, -4.706F, 0F, -3.146F, -4.706F); // Barrel bridge
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(16.24F, -2.369F, -0.647F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -0.925F, -0.044F, -2.463F, -0.925F, -0.044F, -2.463F, -0.925F, -4.75F, 0F, -0.925F, -4.75F); // Barrel bridge
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(14.022F, -3.298F, -0.647F, 3, 1, 6, 0F, 0F, 0F, -0.044F, -2.463F, 0F, -0.044F, -2.463F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -0.925F, 0F, -2.463F, -0.925F, 0F, -2.463F, -0.925F, -4.706F, 0F, -0.925F, -4.706F); // Barrel bridge
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(14.022F, -3.223F, -0.647F, 3, 4, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -3.146F, 0F, -2.463F, -3.146F, 0F, -2.463F, -3.146F, -4.706F, 0F, -3.146F, -4.706F); // Barrel bridge
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(14.022F, -2.369F, -0.647F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -0.925F, -0.044F, -2.463F, -0.925F, -0.044F, -2.463F, -0.925F, -4.75F, 0F, -0.925F, -4.75F); // Barrel bridge
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(11.804F, -3.298F, -0.647F, 3, 1, 6, 0F, 0F, 0F, -0.044F, -2.462F, 0F, -0.044F, -2.462F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -0.925F, 0F, -2.462F, -0.925F, 0F, -2.462F, -0.925F, -4.706F, 0F, -0.925F, -4.706F); // Barrel bridge
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(11.804F, -3.223F, -0.647F, 3, 4, 6, 0F, 0F, 0F, 0F, -2.462F, 0F, 0F, -2.462F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -3.146F, 0F, -2.462F, -3.146F, 0F, -2.462F, -3.146F, -4.706F, 0F, -3.146F, -4.706F); // Barrel bridge
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(11.804F, -2.369F, -0.647F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.462F, 0F, 0F, -2.462F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -0.925F, -0.044F, -2.462F, -0.925F, -0.044F, -2.462F, -0.925F, -4.75F, 0F, -0.925F, -4.75F); // Barrel bridge
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(9.587F, -3.298F, -0.647F, 3, 1, 6, 0F, 0F, 0F, -0.044F, -2.463F, 0F, -0.044F, -2.463F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -0.925F, 0F, -2.463F, -0.925F, 0F, -2.463F, -0.925F, -4.706F, 0F, -0.925F, -4.706F); // Barrel bridge
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(9.587F, -3.223F, -0.647F, 3, 4, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -3.146F, 0F, -2.463F, -3.146F, 0F, -2.463F, -3.146F, -4.706F, 0F, -3.146F, -4.706F); // Barrel bridge
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(9.587F, -2.369F, -0.647F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -0.925F, -0.044F, -2.463F, -0.925F, -0.044F, -2.463F, -0.925F, -4.75F, 0F, -0.925F, -4.75F); // Barrel bridge
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(7.369F, -3.298F, -0.647F, 3, 1, 6, 0F, 0F, 0F, -0.044F, -2.463F, 0F, -0.044F, -2.463F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -0.925F, 0F, -2.463F, -0.925F, 0F, -2.463F, -0.925F, -4.706F, 0F, -0.925F, -4.706F); // Barrel bridge
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(7.369F, -3.223F, -0.647F, 3, 4, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -3.146F, 0F, -2.463F, -3.146F, 0F, -2.463F, -3.146F, -4.706F, 0F, -3.146F, -4.706F); // Barrel bridge
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(7.369F, -2.369F, -0.647F, 3, 1, 6, 0F, 0F, 0F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -4.706F, 0F, 0F, -4.706F, 0F, -0.925F, -0.044F, -2.463F, -0.925F, -0.044F, -2.463F, -0.925F, -4.75F, 0F, -0.925F, -4.75F); // Barrel bridge
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(7.369F, -3.444F, -0.496F, 47, 1, 4, 0F, 0F, 0F, 0F, -35.375F, 0F, 0F, -35.375F, 0F, -3.008F, 0F, 0F, -3.008F, 0F, -0.807F, 0F, -35.375F, -0.807F, 0F, -35.375F, -0.807F, -3.008F, 0F, -0.807F, -3.008F); // Heat shield
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(18.306F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(17.707F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.137F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.137F, -0.793F, -3.98F); // Heat shield rib
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(17.107F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.531F, -0.793F, 0F, -1.531F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(16.508F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.531F, -0.793F, 0F, -1.531F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(15.909F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(15.31F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(14.711F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.137F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.137F, -0.793F, -3.98F); // Heat shield rib
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(14.112F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.137F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.137F, -0.793F, -3.98F); // Heat shield rib
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(13.512F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.531F, -0.793F, 0F, -1.531F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(12.913F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.531F, -0.793F, 0F, -1.531F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(12.314F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(11.715F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(11.116F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.137F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.137F, -0.793F, -3.98F); // Heat shield rib
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(10.517F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.137F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.137F, -0.793F, -3.98F); // Heat shield rib
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(9.917F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.531F, -0.793F, 0F, -1.531F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(9.318F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.531F, -0.793F, 0F, -1.531F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(8.719F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.669F, 0F, 0F, -1.669F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(8.12F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.138F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.138F, -0.793F, -3.98F); // Heat shield rib
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(7.521F, -3.595F, -0.51F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.67F, 0F, 0F, -1.67F, 0F, -3.98F, 0F, 0F, -3.98F, -0.137F, -0.793F, 0F, -1.532F, -0.793F, 0F, -1.532F, -0.793F, -3.98F, -0.137F, -0.793F, -3.98F); // Heat shield rib
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(20.179F, -2.011F, -0.331F, 5, 1, 3, 0F, 0F, 0F, -0.056F, -3.898F, 0F, -0.056F, -3.898F, 0F, -2.394F, 0F, 0F, -2.394F, 0F, -0.931F, 0F, -3.898F, -0.931F, 0F, -3.898F, -0.931F, -2.338F, 0F, -0.931F, -2.338F); // Bipod mount
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(20.179F, -1.942F, -0.331F, 5, 3, 3, 0F, 0F, 0F, 0F, -3.898F, 0F, 0F, -3.898F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -2.408F, 0F, -3.898F, -2.89F, 0F, -3.898F, -2.89F, -2.338F, 0F, -2.408F, -2.338F); // Bipod mount
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(20.179F, -1.832F, -0.331F, 1, 5, 3, 0F, -1.102F, 0F, 0F, 0.102F, -0.069F, -0.056F, 0.102F, -0.069F, -2.394F, -1.102F, 0F, -2.338F, 0F, -4.518F, 0F, -1F, -4.449F, -0.056F, -1F, -4.449F, -2.394F, 0F, -4.518F, -2.338F); // Bipod mount
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(18.994F, -2.011F, -0.331F, 5, 1, 3, 0F, 0F, 0F, -0.056F, -3.815F, 0F, -0.056F, -3.815F, 0F, -2.394F, 0F, 0F, -2.394F, 0F, -0.931F, 0F, -3.815F, -0.931F, 0F, -3.815F, -0.931F, -2.338F, 0F, -0.931F, -2.338F); // Bipod mount
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(18.994F, -1.942F, -0.331F, 5, 3, 3, 0F, 0F, 0F, 0F, -3.815F, 0F, 0F, -3.815F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -2.408F, 0F, -3.815F, -2.408F, 0F, -3.815F, -2.408F, -2.338F, 0F, -2.408F, -2.338F); // Bipod mount
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(18.994F, -1.35F, -0.331F, 5, 1, 3, 0F, 0F, 0F, 0F, -3.815F, 0F, 0F, -3.815F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.931F, -0.056F, -3.815F, -0.931F, -0.056F, -3.815F, -0.931F, -2.394F, 0F, -0.931F, -2.394F); // Bipod mount
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(18.526F, -2.011F, -0.331F, 1, 2, 3, 0F, -0.468F, 0F, -0.056F, -0.532F, -0.069F, 0F, -0.532F, -0.069F, -2.338F, -0.468F, 0F, -2.394F, 0F, -1.835F, -0.056F, -1F, -1.766F, 0F, -1F, -1.766F, -2.338F, 0F, -1.835F, -2.394F); // Bipod mount
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(18.526F, -1.942F, -0.331F, 2, 3, 3, 0F, 0F, -0.165F, 0F, -1.532F, 0F, 0F, -1.532F, 0F, -2.338F, 0F, -0.165F, -2.338F, 0F, -2.408F, 0F, -1.532F, -2.408F, 0F, -1.532F, -2.408F, -2.338F, 0F, -2.408F, -2.338F); // Bipod mount
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(18.526F, -1.35F, -0.331F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.532F, 0F, 0F, -1.532F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.931F, -0.056F, -1.532F, -0.931F, -0.056F, -1.532F, -0.931F, -2.394F, 0F, -0.931F, -2.394F); // Bipod mount
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(10.468F, -1.818F, -0.248F, 34, 1, 2, 0F, 0F, 0F, -0.077F, -25.666F, 0F, -0.077F, -25.666F, 0F, -1.581F, 0F, 0F, -1.581F, 0F, -0.904F, 0F, -25.666F, -0.904F, 0F, -25.666F, -0.904F, -1.504F, 0F, -0.904F, -1.504F); // Folded bipod
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(10.468F, -1.722F, -0.248F, 34, 2, 2, 0F, 0F, 0F, 0F, -25.666F, 0F, 0F, -25.666F, 0F, -1.504F, 0F, 0F, -1.504F, 0F, -1.779F, 0F, -25.666F, -1.683F, 0F, -25.666F, -1.683F, -1.504F, 0F, -1.779F, -1.504F); // Folded bipod
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(10.468F, -1.501F, -0.248F, 1, 34, 2, 0F, 0F, -0.096F, -0.077F, -1F, 0F, 0F, -1F, 0F, -1.504F, 0F, -0.096F, -1.581F, -8.334F, -33.808F, -0.077F, 7.334F, -33.904F, 0F, 7.334F, -33.904F, -1.504F, -8.334F, -33.808F, -1.581F); // Folded bipod
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(9.801F, -1.818F, -0.248F, 3, 1, 2, 0F, 0F, -0.082F, -0.077F, -2.333F, 0F, -0.077F, -2.333F, 0F, -1.581F, 0F, -0.082F, -1.581F, 0F, -0.821F, 0F, -2.333F, -0.904F, 0F, -2.333F, -0.904F, -1.504F, 0F, -0.821F, -1.504F); // Folded bipod
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(9.821F, -1.749F, -0.248F, 1, 3, 2, 0F, 0F, 0F, 0F, -1F, -0.11F, 0F, -1F, -0.11F, -1.504F, 0F, 0F, -1.504F, -0.647F, -2.752F, 0F, -0.353F, -2.973F, 0F, -0.353F, -2.973F, -1.504F, -0.647F, -2.752F, -1.504F); // Folded bipod
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(9.774F, -1.749F, -0.248F, 1, 3, 2, 0F, 0F, -0.096F, -0.077F, -1F, 0F, 0F, -1F, 0F, -1.504F, 0F, -0.096F, -1.581F, -0.694F, -2.656F, -0.077F, -0.306F, -2.752F, 0F, -0.306F, -2.752F, -1.504F, -0.694F, -2.656F, -1.581F); // Folded bipod
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(6.928F, -3.994F, -0.716F, 1, 4, 6, 0F, 0F, -0.192F, 0F, -1F, 0F, -0.154F, -1F, 0F, -4.722F, 0F, -0.192F, -4.568F, -0.579F, -3.202F, 0F, -0.421F, -3.394F, -0.154F, -0.421F, -3.394F, -4.722F, -0.579F, -3.202F, -4.568F); // Coil housing
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(6.928F, -3.802F, -0.716F, 4, 6, 6, 0F, 0F, 0F, 0F, -3.421F, -0.606F, 0F, -3.421F, -0.606F, -4.568F, 0F, 0F, -4.568F, 0F, -4.512F, 0F, -3.421F, -4.595F, 0F, -3.421F, -4.595F, -4.568F, 0F, -4.512F, -4.568F); // Coil housing
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(6.928F, -2.397F, -0.716F, 3, 1, 6, 0F, 0F, -0.083F, 0F, -2.421F, 0F, 0F, -2.421F, 0F, -4.568F, 0F, -0.083F, -4.568F, 0F, -0.724F, -0.154F, -2.421F, -0.807F, -0.154F, -2.421F, -0.807F, -4.722F, 0F, -0.724F, -4.722F); // Coil housing
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(5.303F, -4.132F, -0.716F, 7, 1, 6, 0F, 0F, 0F, -0.154F, -5.375F, -0.138F, -0.154F, -5.375F, -0.138F, -4.722F, 0F, 0F, -4.722F, 0F, -0.807F, 0F, -5.375F, -0.67F, 0F, -5.375F, -0.67F, -4.568F, 0F, -0.807F, -4.568F); // Coil housing
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(5.303F, -3.939F, -0.716F, 7, 7, 6, 0F, 0F, 0F, 0F, -5.375F, -0.137F, 0F, -5.375F, -0.137F, -4.568F, 0F, 0F, -4.568F, 0F, -5.375F, 0F, -5.375F, -5.375F, 0F, -5.375F, -5.375F, -4.568F, 0F, -5.375F, -4.568F); // Coil housing
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(5.303F, -2.314F, -0.716F, 7, 1, 6, 0F, 0F, 0F, 0F, -5.375F, 0F, 0F, -5.375F, 0F, -4.568F, 0F, 0F, -4.568F, 0F, -0.807F, -0.154F, -5.375F, -0.807F, -0.154F, -5.375F, -0.807F, -4.722F, 0F, -0.807F, -4.722F); // Coil housing
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(4.449F, -4.132F, -0.716F, 4, 1, 6, 0F, 0F, -0.193F, -0.154F, -3.146F, 0F, -0.154F, -3.146F, 0F, -4.722F, 0F, -0.193F, -4.722F, 0F, -0.615F, 0F, -3.146F, -0.807F, 0F, -3.146F, -0.807F, -4.568F, 0F, -0.615F, -4.568F); // Coil housing
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(4.449F, -3.939F, -0.716F, 4, 7, 6, 0F, 0F, -0.192F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -4.568F, 0F, -0.192F, -4.568F, 0F, -5.375F, 0F, -3.146F, -5.375F, 0F, -3.146F, -5.375F, -4.568F, 0F, -5.375F, -4.568F); // Coil housing
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(4.449F, -2.314F, -0.716F, 4, 1, 6, 0F, 0F, 0F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -4.568F, 0F, 0F, -4.568F, 0F, -0.807F, -0.154F, -3.146F, -0.807F, -0.154F, -3.146F, -0.807F, -4.722F, 0F, -0.807F, -4.722F); // Coil housing
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(4.008F, -3.939F, -0.716F, 1, 3, 6, 0F, -0.441F, 0F, -0.154F, -0.559F, -0.192F, 0F, -0.559F, -0.192F, -4.568F, -0.441F, 0F, -4.722F, 0F, -2.587F, -0.154F, -1F, -2.394F, 0F, -1F, -2.394F, -4.568F, 0F, -2.587F, -4.722F); // Coil housing
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(4.008F, -3.747F, -0.716F, 3, 6, 6, 0F, 0F, -0.414F, 0F, -2.559F, 0F, 0F, -2.559F, 0F, -4.568F, 0F, -0.414F, -4.568F, 0F, -4.595F, 0F, -2.559F, -4.567F, 0F, -2.559F, -4.567F, -4.568F, 0F, -4.595F, -4.568F); // Coil housing
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(4.008F, -2.342F, -0.716F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.559F, -0.028F, 0F, -1.559F, -0.028F, -4.568F, 0F, 0F, -4.568F, 0F, -0.807F, -0.154F, -1.559F, -0.779F, -0.154F, -1.559F, -0.779F, -4.722F, 0F, -0.807F, -4.722F); // Coil housing
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(1.694F, -3.581F, -0.859F, 10, 4, 7, 0F, 0F, 0F, -0.43F, -7.631F, 0F, -0.43F, -7.631F, 0F, -5.712F, 0F, 0F, -5.712F, 0F, -3.256F, 0F, -7.631F, -3.256F, 0F, -7.631F, -3.256F, -5.282F, 0F, -3.256F, -5.282F); // Receiver collar
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(1.694F, -2.837F, -0.859F, 10, 4, 7, 0F, 0F, 0F, 0F, -7.631F, 0F, 0F, -7.631F, 0F, -5.282F, 0F, 0F, -5.282F, 0F, -3.257F, -0.43F, -7.631F, -3.257F, -0.43F, -7.631F, -3.257F, -5.712F, 0F, -3.257F, -5.712F); // Receiver collar
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(1.915F, -3.705F, -1.002F, 2, 5, 9, 0F, 0F, 0F, -0.501F, -1.725F, 0F, -0.501F, -1.725F, 0F, -7.497F, 0F, 0F, -7.497F, 0F, -4.132F, 0F, -1.725F, -4.132F, 0F, -1.725F, -4.132F, -6.996F, 0F, -4.132F, -6.996F); // Collar ring
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(1.915F, -2.837F, -1.002F, 2, 5, 9, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -6.996F, 0F, 0F, -6.996F, 0F, -4.133F, -0.501F, -1.725F, -4.133F, -0.501F, -1.725F, -4.133F, -7.497F, 0F, -4.133F, -7.497F); // Collar ring
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(1.612F, -3.939F, -0.606F, 2, 1, 5, 0F, 0F, 0F, -0.099F, -1.752F, -0.11F, -0.099F, -1.752F, -0.11F, -3.887F, 0F, 0F, -3.887F, 0F, -0.876F, 0F, -1.752F, -0.766F, 0F, -1.752F, -0.766F, -3.788F, 0F, -0.876F, -3.788F); // Receiver
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(1.612F, -3.815F, -0.606F, 2, 7, 5, 0F, 0F, 0F, 0F, -1.752F, -0.11F, 0F, -1.752F, -0.11F, -3.788F, 0F, 0F, -3.788F, 0F, -5.265F, 0F, -1.752F, -5.32F, 0F, -1.752F, -5.32F, -3.788F, 0F, -5.265F, -3.788F); // Receiver
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(1.612F, -2.135F, -0.606F, 2, 1, 5, 0F, 0F, -0.055F, 0F, -1.752F, 0F, 0F, -1.752F, 0F, -3.788F, 0F, -0.055F, -3.788F, 0F, -0.821F, -0.099F, -1.752F, -0.876F, -0.099F, -1.752F, -0.876F, -3.887F, 0F, -0.821F, -3.887F); // Receiver
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(-1.364F, -3.939F, -0.606F, 12, 1, 5, 0F, 0F, 0F, -0.099F, -9.024F, 0F, -0.099F, -9.024F, 0F, -3.887F, 0F, 0F, -3.887F, 0F, -0.876F, 0F, -9.024F, -0.876F, 0F, -9.024F, -0.876F, -3.788F, 0F, -0.876F, -3.788F); // Receiver
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(-1.364F, -3.815F, -0.606F, 12, 7, 5, 0F, 0F, 0F, 0F, -9.024F, 0F, 0F, -9.024F, 0F, -3.788F, 0F, 0F, -3.788F, 0F, -5.265F, 0F, -9.024F, -5.265F, 0F, -9.024F, -5.265F, -3.788F, 0F, -5.265F, -3.788F); // Receiver
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(-1.364F, -2.08F, -0.606F, 12, 1, 5, 0F, 0F, 0F, 0F, -9.024F, 0F, 0F, -9.024F, 0F, -3.788F, 0F, 0F, -3.788F, 0F, -0.876F, -0.099F, -9.024F, -0.876F, -0.099F, -9.024F, -0.876F, -3.887F, 0F, -0.876F, -3.887F); // Receiver
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(-1.612F, -3.939F, -0.606F, 1, 2, 5, 0F, -0.248F, 0F, -0.099F, -0.752F, -0.124F, 0F, -0.752F, -0.124F, -3.788F, -0.248F, 0F, -3.887F, 0F, -1.752F, -0.099F, -1F, -1.628F, 0F, -1F, -1.628F, -3.788F, 0F, -1.752F, -3.887F); // Receiver
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(-1.612F, -3.815F, -0.606F, 2, 7, 5, 0F, 0F, -0.248F, 0F, -1.752F, 0F, 0F, -1.752F, 0F, -3.788F, 0F, -0.248F, -3.788F, 0F, -5.403F, 0F, -1.752F, -5.265F, 0F, -1.752F, -5.265F, -3.788F, 0F, -5.403F, -3.788F); // Receiver
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(-1.612F, -2.218F, -0.606F, 1, 2, 5, 0F, 0F, -0.124F, -0.099F, -1F, 0F, 0F, -1F, 0F, -3.788F, 0F, -0.124F, -3.887F, -0.248F, -1.738F, -0.099F, -0.752F, -1.862F, 0F, -0.752F, -1.862F, -3.788F, -0.248F, -1.738F, -3.887F); // Receiver
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(-2.548F, -3.691F, -0.606F, 4, 1, 5, 0F, 0F, -0.082F, -0.099F, -3.064F, 0F, -0.099F, -3.064F, 0F, -3.887F, 0F, -0.082F, -3.887F, 0F, -0.794F, 0F, -3.064F, -0.876F, 0F, -3.064F, -0.876F, -3.788F, 0F, -0.794F, -3.788F); // Receiver
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(-2.548F, -3.567F, -0.606F, 4, 6, 5, 0F, 0F, -0.082F, 0F, -3.064F, 0F, 0F, -3.064F, 0F, -3.788F, 0F, -0.082F, -3.788F, 0F, -4.788F, 0F, -3.064F, -4.651F, 0F, -3.064F, -4.651F, -3.788F, 0F, -4.788F, -3.788F); // Receiver
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(-2.548F, -2.355F, -0.606F, 1, 4, 5, 0F, 0F, -0.124F, -0.099F, -1F, 0F, 0F, -1F, 0F, -3.788F, 0F, -0.124F, -3.887F, -0.936F, -3.739F, -0.099F, -0.064F, -3.863F, 0F, -0.064F, -3.863F, -3.788F, -0.936F, -3.739F, -3.887F); // Receiver
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(-0.207F, -3.471F, 0.579F, 6, 1, 1, 0F, 0F, 0F, 0F, -4.567F, 0F, 0F, -4.567F, 0F, -0.78F, 0F, 0F, -0.78F, 0F, -0.862F, 0F, -4.567F, -0.862F, 0F, -4.567F, -0.862F, -0.78F, 0F, -0.862F, -0.78F); // Cell latch
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(-1.171F, -2.397F, -0.634F, 2, 1, 6, 0F, -0.081F, 0F, 0F, -1.805F, 0F, 0F, -1.805F, 0F, -4.732F, -0.081F, 0F, -4.732F, 0F, -0.919F, 0F, -1.724F, -0.919F, 0F, -1.724F, -0.919F, -4.732F, 0F, -0.919F, -4.732F); // Screw
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(-1.171F, -2.316F, -0.634F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -4.732F, 0F, 0F, -4.732F, 0F, -0.886F, 0F, -1.724F, -0.886F, 0F, -1.724F, -0.886F, -4.732F, 0F, -0.886F, -4.732F); // Screw
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(-1.171F, -2.202F, -0.634F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.724F, 0F, 0F, -1.724F, 0F, -4.732F, 0F, 0F, -4.732F, -0.081F, -0.919F, 0F, -1.805F, -0.919F, 0F, -1.805F, -0.919F, -4.732F, -0.081F, -0.919F, -4.732F); // Screw
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(-0.895F, -4.38F, -0.331F, 12, 1, 3, 0F, 0F, 0F, -0.056F, -9.08F, 0F, -0.056F, -9.08F, 0F, -2.394F, 0F, 0F, -2.394F, 0F, -0.931F, 0F, -9.08F, -0.931F, 0F, -9.08F, -0.931F, -2.338F, 0F, -0.931F, -2.338F); // Scope mount
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(-0.895F, -4.311F, -0.331F, 12, 2, 3, 0F, 0F, 0F, 0F, -9.08F, 0F, 0F, -9.08F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -1.642F, 0F, -9.08F, -1.642F, 0F, -9.08F, -1.642F, -2.338F, 0F, -1.642F, -2.338F); // Scope mount
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(-0.895F, -3.953F, -0.331F, 12, 1, 3, 0F, 0F, 0F, 0F, -9.08F, 0F, 0F, -9.08F, 0F, -2.338F, 0F, 0F, -2.338F, 0F, -0.931F, -0.056F, -9.08F, -0.931F, -0.056F, -9.08F, -0.931F, -2.394F, 0F, -0.931F, -2.394F); // Scope mount
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(1.088F, -5.427F, -0.383F, 2, 2, 4, 0F, 0F, 0F, -0.243F, -1.642F, 0F, -0.243F, -1.642F, 0F, -3.477F, 0F, 0F, -3.477F, 0F, -1.86F, 0F, -1.642F, -1.86F, 0F, -1.642F, -1.86F, -3.234F, 0F, -1.86F, -3.234F); // Scope ring
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(1.088F, -5.287F, -0.523F, 2, 2, 5, 0F, 0F, 0F, -0.14F, -1.642F, 0F, -0.14F, -1.642F, 0F, -4.094F, 0F, 0F, -4.094F, 0F, -1.757F, 0F, -1.642F, -1.757F, 0F, -1.642F, -1.757F, -3.954F, 0F, -1.757F, -3.954F); // Scope ring
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(1.088F, -5.044F, -0.523F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.954F, 0F, 0F, -3.954F, 0F, -1.719F, 0F, -1.642F, -1.719F, 0F, -1.642F, -1.719F, -3.954F, 0F, -1.719F, -3.954F); // Scope ring
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(1.088F, -4.763F, -0.523F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.954F, 0F, 0F, -3.954F, 0F, -1.757F, -0.14F, -1.642F, -1.757F, -0.14F, -1.642F, -1.757F, -4.094F, 0F, -1.757F, -4.094F); // Scope ring
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(1.088F, -4.52F, -0.383F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.234F, 0F, 0F, -3.234F, 0F, -1.86F, -0.243F, -1.642F, -1.86F, -0.243F, -1.642F, -1.86F, -3.477F, 0F, -1.86F, -3.477F); // Scope ring
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(-0.565F, -5.427F, -0.383F, 2, 2, 4, 0F, 0F, 0F, -0.243F, -1.642F, 0F, -0.243F, -1.642F, 0F, -3.477F, 0F, 0F, -3.477F, 0F, -1.86F, 0F, -1.642F, -1.86F, 0F, -1.642F, -1.86F, -3.234F, 0F, -1.86F, -3.234F); // Scope ring
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(-0.565F, -5.287F, -0.523F, 2, 2, 5, 0F, 0F, 0F, -0.14F, -1.642F, 0F, -0.14F, -1.642F, 0F, -4.094F, 0F, 0F, -4.094F, 0F, -1.757F, 0F, -1.642F, -1.757F, 0F, -1.642F, -1.757F, -3.954F, 0F, -1.757F, -3.954F); // Scope ring
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(-0.565F, -5.044F, -0.523F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.954F, 0F, 0F, -3.954F, 0F, -1.719F, 0F, -1.642F, -1.719F, 0F, -1.642F, -1.719F, -3.954F, 0F, -1.719F, -3.954F); // Scope ring
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(-0.565F, -4.763F, -0.523F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.954F, 0F, 0F, -3.954F, 0F, -1.757F, -0.14F, -1.642F, -1.757F, -0.14F, -1.642F, -1.757F, -4.094F, 0F, -1.757F, -4.094F); // Scope ring
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(-0.565F, -4.52F, -0.383F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -3.234F, 0F, 0F, -3.234F, 0F, -1.86F, -0.243F, -1.642F, -1.86F, -0.243F, -1.642F, -1.86F, -3.477F, 0F, -1.86F, -3.477F); // Scope ring
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(-1.033F, -5.331F, -0.313F, 13, 1, 3, 0F, 0F, 0F, -0.199F, -9.915F, 0F, -0.199F, -9.915F, 0F, -2.573F, 0F, 0F, -2.573F, 0F, -0.885F, 0F, -9.915F, -0.885F, 0F, -9.915F, -0.885F, -2.374F, 0F, -0.885F, -2.374F); // Scope
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(-1.033F, -5.216F, -0.427F, 13, 1, 4, 0F, 0F, 0F, -0.114F, -9.915F, 0F, -0.114F, -9.915F, 0F, -3.26F, 0F, 0F, -3.26F, 0F, -0.802F, 0F, -9.915F, -0.802F, 0F, -9.915F, -0.802F, -3.146F, 0F, -0.802F, -3.146F); // Scope
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(-1.033F, -5.018F, -0.427F, 13, 1, 4, 0F, 0F, 0F, 0F, -9.915F, 0F, 0F, -9.915F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -0.771F, 0F, -9.915F, -0.771F, 0F, -9.915F, -0.771F, -3.146F, 0F, -0.771F, -3.146F); // Scope
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(-1.033F, -4.789F, -0.427F, 13, 1, 4, 0F, 0F, 0F, 0F, -9.915F, 0F, 0F, -9.915F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -0.802F, -0.114F, -9.915F, -0.802F, -0.114F, -9.915F, -0.802F, -3.26F, 0F, -0.802F, -3.26F); // Scope
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(-1.033F, -4.591F, -0.313F, 13, 1, 3, 0F, 0F, 0F, 0F, -9.915F, 0F, 0F, -9.915F, 0F, -2.374F, 0F, 0F, -2.374F, 0F, -0.886F, -0.199F, -9.915F, -0.886F, -0.199F, -9.915F, -0.886F, -2.573F, 0F, -0.886F, -2.573F); // Scope
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(2.025F, -5.537F, -0.464F, 2, 2, 4, 0F, 0F, -0.179F, -0.342F, -1.587F, 0F, -0.294F, -1.587F, 0F, -3.366F, 0F, -0.179F, -3.414F, 0F, -1.699F, -0.131F, -1.587F, -1.83F, 0F, -1.587F, -1.83F, -3.072F, 0F, -1.699F, -3.203F); // Scope
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(2.025F, -5.367F, -0.634F, 2, 2, 6, 0F, 0F, -0.131F, -0.301F, -1.587F, 0F, -0.17F, -1.587F, 0F, -4.902F, 0F, -0.131F, -5.033F, 0F, -1.658F, -0.179F, -1.587F, -1.706F, 0F, -1.587F, -1.706F, -4.732F, 0F, -1.658F, -4.911F); // Scope
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(2.025F, -5.073F, -0.634F, 2, 2, 6, 0F, 0F, -0.048F, -0.179F, -1.587F, 0F, 0F, -1.587F, 0F, -4.732F, 0F, -0.048F, -4.911F, 0F, -1.709F, -0.179F, -1.587F, -1.661F, 0F, -1.587F, -1.661F, -4.732F, 0F, -1.709F, -4.911F); // Scope
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(2.025F, -4.782F, -0.634F, 2, 2, 6, 0F, 0F, 0F, -0.179F, -1.587F, -0.048F, 0F, -1.587F, -0.048F, -4.732F, 0F, 0F, -4.911F, 0F, -1.789F, -0.301F, -1.587F, -1.658F, -0.17F, -1.587F, -1.658F, -4.902F, 0F, -1.789F, -5.033F); // Scope
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(2.025F, -4.571F, -0.464F, 2, 2, 4, 0F, 0F, 0F, -0.131F, -1.587F, -0.131F, 0F, -1.587F, -0.131F, -3.072F, 0F, 0F, -3.203F, 0F, -1.878F, -0.342F, -1.587F, -1.699F, -0.294F, -1.587F, -1.699F, -3.366F, 0F, -1.878F, -3.414F); // Scope
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(2.41F, -5.565F, -0.177F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.256F, 0F, 0F, -2.256F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.862F, -0.037F, -2.256F, -0.862F, -0.037F, -2.256F, -0.862F, -1.683F, 0F, -0.862F, -1.683F); // Scope objective
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(2.41F, -5.565F, 0.14F, 3, 1, 2, 0F, 0F, 0F, -0.037F, -2.256F, 0F, -0.037F, -2.256F, -0.177F, -1.656F, 0F, -0.177F, -1.656F, 0F, -0.862F, 0F, -2.256F, -0.862F, 0F, -2.256F, -0.722F, -1.757F, 0F, -0.722F, -1.757F); // Scope objective
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(2.41F, -5.388F, 0.383F, 3, 1, 2, 0F, 0F, 0F, -0.101F, -2.256F, 0F, -0.101F, -2.256F, -0.307F, -1.722F, 0F, -0.307F, -1.722F, 0F, -0.899F, 0F, -2.256F, -0.899F, 0F, -2.256F, -0.656F, -1.86F, 0F, -0.656F, -1.86F); // Scope objective
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(2.41F, -5.081F, 0.523F, 3, 1, 2, 0F, 0F, 0F, -0.138F, -2.256F, 0F, -0.138F, -2.256F, -0.355F, -1.862F, 0F, -0.355F, -1.862F, 0F, -0.963F, 0F, -2.256F, -0.963F, 0F, -2.256F, -0.682F, -2F, 0F, -0.682F, -2F); // Scope objective
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(2.41F, -4.763F, 0.383F, 3, 1, 2, 0F, 0F, -0.037F, -0.278F, -2.256F, -0.037F, -0.278F, -2.256F, -0.343F, -1.899F, 0F, -0.343F, -1.899F, 0F, -1F, -0.14F, -2.256F, -1F, -0.14F, -2.256F, -0.757F, -2F, 0F, -0.757F, -2F); // Scope objective
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(2.41F, -4.52F, 0.14F, 3, 1, 2, 0F, 0F, -0.1F, -0.344F, -2.256F, -0.1F, -0.344F, -2.256F, -0.278F, -1.963F, 0F, -0.278F, -1.963F, 0F, -1F, -0.243F, -2.256F, -1F, -0.243F, -2.256F, -0.86F, -2F, 0F, -0.86F, -2F); // Scope objective
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(2.41F, -4.38F, -0.177F, 3, 1, 2, 0F, 0F, -0.138F, -0.354F, -2.256F, -0.138F, -0.354F, -2.256F, -0.138F, -2F, 0F, -0.138F, -2F, 0F, -1F, -0.317F, -2.256F, -1F, -0.317F, -2.256F, -1F, -1.963F, 0F, -1F, -1.963F); // Scope objective
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(2.41F, -4.52F, -0.484F, 3, 1, 2, 0F, 0F, -0.278F, -0.307F, -2.256F, -0.278F, -0.307F, -2.256F, -0.1F, -2F, 0F, -0.1F, -2F, 0F, -0.86F, -0.344F, -2.256F, -0.86F, -0.344F, -2.256F, -1F, -1.899F, 0F, -1F, -1.899F); // Scope objective
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(2.41F, -4.763F, -0.661F, 3, 1, 2, 0F, 0F, -0.343F, -0.177F, -2.256F, -0.343F, -0.177F, -2.256F, -0.037F, -2F, 0F, -0.037F, -2F, 0F, -0.757F, -0.278F, -2.256F, -0.757F, -0.278F, -2.256F, -1F, -1.862F, 0F, -1F, -1.862F); // Scope objective
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(2.41F, -5.081F, -0.661F, 3, 1, 2, 0F, 0F, -0.355F, 0F, -2.256F, -0.355F, 0F, -2.256F, 0F, -2F, 0F, 0F, -2F, 0F, -0.682F, -0.138F, -2.256F, -0.682F, -0.138F, -2.256F, -0.963F, -1.862F, 0F, -0.963F, -1.862F); // Scope objective
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(2.41F, -5.388F, -0.661F, 3, 1, 2, 0F, 0F, -0.307F, 0F, -2.256F, -0.307F, 0F, -2.256F, 0F, -1.823F, 0F, 0F, -1.823F, 0F, -0.656F, -0.138F, -2.256F, -0.656F, -0.138F, -2.256F, -0.899F, -1.722F, 0F, -0.899F, -1.722F); // Scope objective
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(2.41F, -5.565F, -0.484F, 3, 1, 2, 0F, 0F, -0.177F, 0F, -2.256F, -0.177F, 0F, -2.256F, 0F, -1.693F, 0F, 0F, -1.693F, 0F, -0.722F, -0.101F, -2.256F, -0.722F, -0.101F, -2.256F, -0.862F, -1.656F, 0F, -0.862F, -1.656F); // Scope objective
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(-1.749F, -5.455F, -0.148F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.284F, 0F, 0F, -2.284F, 0F, -1.704F, 0F, 0F, -1.704F, 0F, -0.862F, -0.037F, -2.284F, -0.862F, -0.037F, -2.284F, -0.862F, -1.741F, 0F, -0.862F, -1.741F); // Scope eyepiece
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(-1.749F, -5.455F, 0.111F, 3, 1, 2, 0F, 0F, 0F, -0.037F, -2.284F, 0F, -0.037F, -2.284F, -0.148F, -1.708F, 0F, -0.148F, -1.708F, 0F, -0.862F, 0F, -2.284F, -0.862F, 0F, -2.284F, -0.751F, -1.808F, 0F, -0.751F, -1.808F); // Scope eyepiece
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(-1.749F, -5.307F, 0.303F, 3, 1, 2, 0F, 0F, 0F, -0.1F, -2.284F, 0F, -0.1F, -2.284F, -0.256F, -1.752F, 0F, -0.256F, -1.752F, 0F, -0.899F, 0F, -2.284F, -0.899F, 0F, -2.284F, -0.707F, -1.89F, 0F, -0.707F, -1.89F); // Scope eyepiece
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(-1.749F, -5.051F, 0.413F, 3, 1, 2, 0F, 0F, 0F, -0.138F, -2.284F, 0F, -0.138F, -2.284F, -0.295F, -1.862F, 0F, -0.295F, -1.862F, 0F, -0.963F, 0F, -2.284F, -0.963F, 0F, -2.284F, -0.742F, -2F, 0F, -0.742F, -2F); // Scope eyepiece
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(-1.749F, -4.793F, 0.303F, 3, 1, 2, 0F, 0F, -0.037F, -0.248F, -2.284F, -0.037F, -0.248F, -2.284F, -0.293F, -1.9F, 0F, -0.293F, -1.9F, 0F, -1F, -0.11F, -2.284F, -1F, -0.11F, -2.284F, -0.808F, -2F, 0F, -0.808F, -2F); // Scope eyepiece
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(-1.749F, -4.601F, 0.111F, 3, 1, 2, 0F, 0F, -0.101F, -0.292F, -2.284F, -0.101F, -0.292F, -2.284F, -0.248F, -1.963F, 0F, -0.248F, -1.963F, 0F, -1F, -0.192F, -2.284F, -1F, -0.192F, -2.284F, -0.889F, -2F, 0F, -0.889F, -2F); // Scope eyepiece
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(-1.749F, -4.49F, -0.148F, 3, 1, 2, 0F, 0F, -0.137F, -0.296F, -2.284F, -0.137F, -0.296F, -2.284F, -0.137F, -2F, 0F, -0.137F, -2F, 0F, -1F, -0.259F, -2.284F, -1F, -0.259F, -2.284F, -1F, -1.963F, 0F, -1F, -1.963F); // Scope eyepiece
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(-1.749F, -4.601F, -0.403F, 3, 1, 2, 0F, 0F, -0.248F, -0.255F, -2.284F, -0.248F, -0.255F, -2.284F, -0.101F, -2F, 0F, -0.101F, -2F, 0F, -0.889F, -0.292F, -2.284F, -0.889F, -0.292F, -2.284F, -1F, -1.9F, 0F, -1F, -1.9F); // Scope eyepiece
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(-1.749F, -4.793F, -0.551F, 3, 1, 2, 0F, 0F, -0.293F, -0.148F, -2.284F, -0.293F, -0.148F, -2.284F, -0.037F, -2F, 0F, -0.037F, -2F, 0F, -0.808F, -0.248F, -2.284F, -0.808F, -0.248F, -2.284F, -1F, -1.862F, 0F, -1F, -1.862F); // Scope eyepiece
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(-1.749F, -5.051F, -0.551F, 3, 1, 2, 0F, 0F, -0.295F, 0F, -2.284F, -0.295F, 0F, -2.284F, 0F, -2F, 0F, 0F, -2F, 0F, -0.742F, -0.138F, -2.284F, -0.742F, -0.138F, -2.284F, -0.963F, -1.862F, 0F, -0.963F, -1.862F); // Scope eyepiece
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(-1.749F, -5.307F, -0.551F, 3, 1, 2, 0F, 0F, -0.256F, 0F, -2.284F, -0.256F, 0F, -2.284F, 0F, -1.852F, 0F, 0F, -1.852F, 0F, -0.707F, -0.138F, -2.284F, -0.707F, -0.138F, -2.284F, -0.899F, -1.752F, 0F, -0.899F, -1.752F); // Scope eyepiece
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(-1.749F, -5.455F, -0.403F, 3, 1, 2, 0F, 0F, -0.148F, 0F, -2.284F, -0.148F, 0F, -2.284F, 0F, -1.745F, 0F, 0F, -1.745F, 0F, -0.751F, -0.1F, -2.284F, -0.751F, -0.1F, -2.284F, -0.862F, -1.708F, 0F, -0.862F, -1.708F); // Scope eyepiece
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(2.906F, -5.434F, -0.388F, 1, 2, 4, 0F, 0F, 0F, -0.246F, -0.917F, 0F, -0.246F, -0.917F, 0F, -3.47F, 0F, 0F, -3.47F, 0F, -1.858F, 0F, -0.917F, -1.858F, 0F, -0.917F, -1.858F, -3.224F, 0F, -1.858F, -3.224F); // Scope lens
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(2.906F, -5.292F, -0.53F, 1, 2, 5, 0F, 0F, 0F, -0.142F, -0.917F, 0F, -0.142F, -0.917F, 0F, -4.082F, 0F, 0F, -4.082F, 0F, -1.754F, 0F, -0.917F, -1.754F, 0F, -0.917F, -1.754F, -3.94F, 0F, -1.754F, -3.94F); // Scope lens
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(2.906F, -5.046F, -0.53F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.917F, 0F, 0F, -0.917F, 0F, -3.94F, 0F, 0F, -3.94F, 0F, -1.715F, 0F, -0.917F, -1.715F, 0F, -0.917F, -1.715F, -3.94F, 0F, -1.715F, -3.94F); // Scope lens
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(2.906F, -4.761F, -0.53F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.917F, 0F, 0F, -0.917F, 0F, -3.94F, 0F, 0F, -3.94F, 0F, -1.754F, -0.142F, -0.917F, -1.754F, -0.142F, -0.917F, -1.754F, -4.082F, 0F, -1.754F, -4.082F); // Scope lens
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(2.906F, -4.515F, -0.388F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.917F, 0F, 0F, -0.917F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -1.858F, -0.246F, -0.917F, -1.858F, -0.246F, -0.917F, -1.858F, -3.47F, 0F, -1.858F, -3.47F); // Scope lens
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(-1.501F, -5.331F, -0.313F, 1, 1, 3, 0F, 0F, 0F, -0.199F, -0.918F, 0F, -0.199F, -0.918F, 0F, -2.573F, 0F, 0F, -2.573F, 0F, -0.885F, 0F, -0.918F, -0.885F, 0F, -0.918F, -0.885F, -2.374F, 0F, -0.885F, -2.374F); // Scope lens
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(-1.501F, -5.216F, -0.427F, 1, 1, 4, 0F, 0F, 0F, -0.114F, -0.918F, 0F, -0.114F, -0.918F, 0F, -3.26F, 0F, 0F, -3.26F, 0F, -0.802F, 0F, -0.918F, -0.802F, 0F, -0.918F, -0.802F, -3.146F, 0F, -0.802F, -3.146F); // Scope lens
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(-1.501F, -5.018F, -0.427F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.918F, 0F, 0F, -0.918F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -0.771F, 0F, -0.918F, -0.771F, 0F, -0.918F, -0.771F, -3.146F, 0F, -0.771F, -3.146F); // Scope lens
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(-1.501F, -4.789F, -0.427F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.918F, 0F, 0F, -0.918F, 0F, -3.146F, 0F, 0F, -3.146F, 0F, -0.802F, -0.114F, -0.918F, -0.802F, -0.114F, -0.918F, -0.802F, -3.26F, 0F, -0.802F, -3.26F); // Scope lens
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(-1.501F, -4.591F, -0.313F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.918F, 0F, 0F, -0.918F, 0F, -2.374F, 0F, 0F, -2.374F, 0F, -0.886F, -0.199F, -0.918F, -0.886F, -0.199F, -0.918F, -0.886F, -2.573F, 0F, -0.886F, -2.573F); // Scope lens
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(0.317F, -5.62F, -0.193F, 2, 1, 2, 0F, 0F, 0F, -0.113F, -1.642F, 0F, -0.113F, -1.642F, 0F, -1.727F, 0F, 0F, -1.727F, 0F, -0.887F, 0F, -1.642F, -0.887F, 0F, -1.642F, -0.887F, -1.614F, 0F, -0.887F, -1.614F); // Scope turret
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(0.317F, -5.507F, -0.193F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -1.614F, 0F, 0F, -1.614F, 0F, -0.84F, 0F, -1.642F, -0.84F, 0F, -1.642F, -0.84F, -1.614F, 0F, -0.84F, -1.614F); // Scope turret
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(0.317F, -5.347F, -0.193F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.642F, 0F, 0F, -1.642F, 0F, -1.614F, 0F, 0F, -1.614F, 0F, -0.887F, -0.113F, -1.642F, -0.887F, -0.113F, -1.642F, -0.887F, -1.727F, 0F, -0.887F, -1.727F); // Scope turret
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(0.758F, -2.011F, -0.344F, 1, 3, 3, 0F, -0.179F, 0F, 0F, -0.656F, 0F, -0.115F, -0.656F, 0F, -2.427F, -0.179F, 0F, -2.312F, 0F, -2.311F, 0F, -0.835F, -2.311F, -0.115F, -0.835F, -2.311F, -2.427F, 0F, -2.311F, -2.312F); // Grip
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(-0.537F, -2.011F, -0.344F, 1, 3, 3, 0F, 0F, 0F, -0.115F, -0.835F, 0F, 0F, -0.835F, 0F, -2.312F, 0F, 0F, -2.427F, -0.138F, -2.311F, -0.115F, -0.697F, -2.311F, 0F, -0.697F, -2.311F, -2.312F, -0.138F, -2.311F, -2.427F); // Grip
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(-0.372F, -2.011F, -0.344F, 6, 3, 3, 0F, 0F, 0F, 0F, -4.691F, 0F, 0F, -4.691F, 0F, -2.312F, 0F, 0F, -2.312F, -0.138F, -2.311F, 0F, -4.87F, -2.311F, 0F, -4.87F, -2.311F, -2.312F, -0.138F, -2.311F, -2.312F); // Grip
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(0.427F, -1.322F, -0.344F, 1, 5, 3, 0F, -0.331F, 0F, 0F, -0.504F, 0F, -0.115F, -0.504F, 0F, -2.427F, -0.331F, 0F, -2.312F, 0F, -3.898F, 0F, -0.835F, -3.898F, -0.115F, -0.835F, -3.898F, -2.427F, 0F, -3.898F, -2.312F); // Grip
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(-0.675F, -1.322F, -0.344F, 1, 5, 3, 0F, -0.276F, 0F, -0.115F, -0.559F, 0F, 0F, -0.559F, 0F, -2.312F, -0.276F, 0F, -2.427F, 0F, -3.898F, -0.115F, -0.835F, -3.898F, 0F, -0.835F, -3.898F, -2.312F, 0F, -3.898F, -2.427F); // Grip
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(-0.51F, -1.322F, -0.344F, 4, 5, 3, 0F, -0.276F, 0F, 0F, -2.732F, 0F, 0F, -2.732F, 0F, -2.312F, -0.276F, 0F, -2.312F, 0F, -3.898F, 0F, -3.063F, -3.898F, 0F, -3.063F, -3.898F, -2.312F, 0F, -3.898F, -2.312F); // Grip
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(0.11F, -0.22F, -0.344F, 1, 5, 3, 0F, -0.317F, 0F, 0F, -0.518F, 0F, -0.115F, -0.518F, 0F, -2.427F, -0.317F, 0F, -2.312F, 0F, -4.009F, 0F, -0.835F, -4.009F, -0.115F, -0.835F, -4.009F, -2.427F, 0F, -4.009F, -2.312F); // Grip
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(-1.006F, -0.22F, -0.344F, 1, 5, 3, 0F, -0.331F, 0F, -0.115F, -0.504F, 0F, 0F, -0.504F, 0F, -2.312F, -0.331F, 0F, -2.427F, 0F, -4.009F, -0.115F, -0.834F, -4.009F, 0F, -0.834F, -4.009F, -2.312F, 0F, -4.009F, -2.427F); // Grip
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(-0.84F, -0.22F, -0.344F, 4, 5, 3, 0F, -0.33F, 0F, 0F, -2.733F, 0F, 0F, -2.733F, 0F, -2.312F, -0.33F, 0F, -2.312F, 0F, -4.009F, 0F, -3.05F, -4.009F, 0F, -3.05F, -4.009F, -2.312F, 0F, -4.009F, -2.312F); // Grip
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(-0.096F, 0.771F, -0.344F, 1, 2, 3, 0F, -0.206F, 0F, 0F, -0.629F, 0F, -0.115F, -0.629F, 0F, -2.427F, -0.206F, 0F, -2.312F, 0F, -1.669F, 0F, -0.835F, -1.669F, -0.115F, -0.835F, -1.669F, -2.427F, 0F, -1.669F, -2.312F); // Grip
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(-1.006F, 0.771F, -0.344F, 1, 2, 3, 0F, 0F, 0F, -0.115F, -0.834F, 0F, 0F, -0.834F, 0F, -2.312F, 0F, 0F, -2.427F, -0.028F, -1.669F, -0.115F, -0.807F, -1.669F, 0F, -0.807F, -1.669F, -2.312F, -0.028F, -1.669F, -2.427F); // Grip
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(-0.84F, 0.771F, -0.344F, 4, 2, 3, 0F, 0F, 0F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -2.312F, 0F, 0F, -2.312F, -0.027F, -1.669F, 0F, -3.256F, -1.669F, 0F, -3.256F, -1.669F, -2.312F, -0.027F, -1.669F, -2.312F); // Grip
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(-1.033F, 1.019F, -0.372F, 5, 2, 3, 0F, 0F, 0F, 0F, -3.802F, 0F, 0F, -3.802F, 0F, -2.256F, 0F, 0F, -2.256F, -0.027F, -1.779F, 0F, -3.953F, -1.779F, 0F, -3.953F, -1.779F, -2.256F, -0.027F, -1.779F, -2.256F); // Grip cap
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(0.11F, -1.722F, -0.379F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.824F, 0F, 0F, -0.824F, 0F, -3.242F, -0.073F, 0F, -3.242F, 0F, -0.927F, 0F, -0.752F, -0.927F, 0F, -0.752F, -0.927F, -3.242F, 0F, -0.927F, -3.242F); // Screw
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(0.11F, -1.649F, -0.379F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.242F, 0F, 0F, -3.242F, 0F, -0.897F, 0F, -0.752F, -0.897F, 0F, -0.752F, -0.897F, -3.242F, 0F, -0.897F, -3.242F); // Screw
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(0.11F, -1.546F, -0.379F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.752F, 0F, 0F, -0.752F, 0F, -3.242F, 0F, 0F, -3.242F, -0.073F, -0.928F, 0F, -0.824F, -0.928F, 0F, -0.824F, -0.928F, -3.242F, -0.073F, -0.928F, -3.242F); // Screw
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(1.799F, -2.015F, -0.165F, 1, 3, 2, 0F, -0.019F, 0F, 0F, -0.788F, -0.008F, 0F, -0.788F, -0.008F, -1.67F, -0.019F, 0F, -1.67F, 0F, -2.387F, 0F, -0.823F, -2.338F, 0F, -0.823F, -2.338F, -1.67F, 0F, -2.387F, -1.67F); // Trigger guard
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(1.63F, -1.402F, -0.165F, 1, 2, 2, 0F, -0.169F, 0F, 0F, -0.654F, -0.049F, 0F, -0.654F, -0.049F, -1.67F, -0.169F, 0F, -1.67F, 0F, -1.822F, 0F, -0.927F, -1.633F, 0F, -0.927F, -1.633F, -1.67F, 0F, -1.822F, -1.67F); // Trigger guard
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(1.168F, -1.224F, -0.165F, 3, 1, 2, 0F, -0.006F, -0.032F, 0F, -2.538F, 0F, 0F, -2.538F, 0F, -1.67F, -0.006F, -0.032F, -1.67F, 0F, -0.788F, 0F, -2.465F, -0.811F, 0F, -2.465F, -0.811F, -1.67F, 0F, -0.788F, -1.67F); // Trigger guard
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(0.796F, -1.266F, -0.165F, 2, 1, 2, 0F, -0.033F, 0F, 0F, -1.622F, -0.074F, 0F, -1.622F, -0.074F, -1.67F, -0.033F, 0F, -1.67F, 0F, -0.782F, 0F, -1.628F, -0.746F, 0F, -1.628F, -0.746F, -1.67F, 0F, -0.782F, -1.67F); // Trigger guard
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(1.135F, -2.047F, -0.096F, 1, 2, 1, 0F, 0F, -0.072F, 0F, -0.763F, 0F, 0F, -0.763F, 0F, -0.808F, 0F, -0.072F, -0.808F, -0.136F, -1.602F, 0F, -0.679F, -1.61F, 0F, -0.679F, -1.61F, -0.808F, -0.136F, -1.602F, -0.808F); // Trigger
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(1.228F, -1.657F, -0.096F, 1, 2, 1, 0F, -0.043F, -0.008F, 0F, -0.772F, 0F, 0F, -0.772F, 0F, -0.808F, -0.043F, -0.008F, -0.808F, 0F, -1.707F, 0F, -0.894F, -1.678F, 0F, -0.894F, -1.678F, -0.808F, 0F, -1.707F, -0.808F); // Trigger
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(-3.457F, -3.664F, -0.331F, 5, 1, 3, 0F, 0F, 0F, -0.089F, -3.816F, -0.083F, -0.089F, -3.816F, -0.083F, -2.427F, 0F, 0F, -2.427F, 0F, -0.89F, 0F, -3.816F, -0.807F, 0F, -3.816F, -0.807F, -2.338F, 0F, -0.89F, -2.338F); // Stock neck
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(-3.457F, -3.554F, -0.331F, 5, 6, 3, 0F, 0F, 0F, 0F, -3.816F, -0.083F, 0F, -3.816F, -0.083F, -2.338F, 0F, 0F, -2.338F, 0F, -4.733F, 0F, -3.816F, -4.815F, 0F, -3.816F, -4.815F, -2.338F, 0F, -4.733F, -2.338F); // Stock neck
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(-3.457F, -2.369F, -0.331F, 5, 1, 3, 0F, 0F, -0.082F, 0F, -3.816F, 0F, 0F, -3.816F, 0F, -2.338F, 0F, -0.082F, -2.338F, 0F, -0.807F, -0.089F, -3.816F, -0.89F, -0.089F, -3.816F, -0.89F, -2.427F, 0F, -0.807F, -2.427F); // Stock neck
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(-4.339F, -4.187F, -0.344F, 1, 5, 3, 0F, 0F, -0.137F, 0F, -1F, 0F, -0.11F, -1F, 0F, -2.422F, 0F, -0.137F, -2.312F, -0.909F, -4.339F, 0F, -0.091F, -4.477F, -0.11F, -0.091F, -4.477F, -2.422F, -0.909F, -4.339F, -2.312F); // Stock
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(-4.339F, -4.05F, -0.344F, 5, 9, 3, 0F, 0F, 0F, 0F, -4.091F, -0.524F, 0F, -4.091F, -0.524F, -2.312F, 0F, 0F, -2.312F, 0F, -6.851F, 0F, -4.091F, -7.264F, 0F, -4.091F, -7.264F, -2.312F, 0F, -6.851F, -2.312F); // Stock
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(-4.339F, -2.314F, -0.344F, 1, 4, 3, 0F, -0.909F, 0F, 0F, -0.091F, -0.138F, -0.11F, -0.091F, -0.138F, -2.422F, -0.909F, 0F, -2.312F, 0F, -3.587F, 0F, -1F, -3.449F, -0.11F, -1F, -3.449F, -2.422F, 0F, -3.587F, -2.312F); // Stock
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(-5.11F, -4.545F, -0.344F, 1, 4, 3, 0F, 0F, -0.137F, 0F, -1F, 0F, -0.11F, -1F, 0F, -2.422F, 0F, -0.137F, -2.312F, -0.771F, -3.505F, 0F, -0.229F, -3.642F, -0.11F, -0.229F, -3.642F, -2.422F, -0.771F, -3.505F, -2.312F); // Stock
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(-5.11F, -4.408F, -0.344F, 4, 12, 3, 0F, 0F, 0F, 0F, -3.229F, -0.358F, 0F, -3.229F, -0.358F, -2.312F, 0F, 0F, -2.312F, 0F, -9.08F, 0F, -3.229F, -9.493F, 0F, -3.229F, -9.493F, -2.312F, 0F, -9.08F, -2.312F); // Stock
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(-5.11F, -1.901F, -0.344F, 1, 4, 3, 0F, -0.771F, 0F, 0F, -0.229F, -0.138F, -0.11F, -0.229F, -0.138F, -2.422F, -0.771F, 0F, -2.312F, 0F, -3.587F, 0F, -1F, -3.449F, -0.11F, -1F, -3.449F, -2.422F, 0F, -3.587F, -2.312F); // Stock
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(-5.606F, -4.683F, -0.344F, 1, 3, 3, 0F, 0F, -0.138F, 0F, -1F, 0F, -0.11F, -1F, 0F, -2.422F, 0F, -0.138F, -2.312F, -0.496F, -2.725F, 0F, -0.504F, -2.862F, -0.11F, -0.504F, -2.862F, -2.422F, -0.496F, -2.725F, -2.312F); // Stock
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(-5.606F, -4.545F, -0.344F, 3, 14, 3, 0F, 0F, 0F, 0F, -2.504F, -0.137F, 0F, -2.504F, -0.137F, -2.312F, 0F, 0F, -2.312F, 0F, -10.722F, 0F, -2.504F, -10.943F, 0F, -2.504F, -10.943F, -2.312F, 0F, -10.722F, -2.312F); // Stock
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(-5.606F, -1.488F, -0.344F, 1, 3, 3, 0F, -0.496F, 0F, 0F, -0.504F, -0.138F, -0.11F, -0.504F, -0.138F, -2.422F, -0.496F, 0F, -2.312F, 0F, -2.779F, 0F, -1F, -2.641F, -0.11F, -1F, -2.641F, -2.422F, 0F, -2.779F, -2.312F); // Stock
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(-5.771F, -4.711F, -0.358F, 1, 15, 3, 0F, 0F, -0.028F, 0F, -0.835F, 0F, 0F, -0.835F, 0F, -2.284F, 0F, -0.028F, -2.284F, 0F, -11.391F, 0F, -0.835F, -11.391F, 0F, -0.835F, -11.391F, -2.284F, 0F, -11.391F, -2.284F); // Butt plate
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[3];
		ammoModel[0] = new ModelRendererTurbo(this, 72, 24, textureX, textureY); // Power cell
		ammoModel[1] = new ModelRendererTurbo(this, 106, 67, textureX, textureY); // Power cell
		ammoModel[2] = new ModelRendererTurbo(this, 146, 34, textureX, textureY); // Power cell

		ammoModel[0].addShapeBox(-0.372F, -3.333F, 0.551F, 8, 1, 2, 0F, 0F, 0F, -0.088F, -6.237F, 0F, -0.088F, -6.237F, 0F, -1.703F, 0F, 0F, -1.703F, 0F, -0.89F, 0F, -6.237F, -0.89F, 0F, -6.237F, -0.89F, -1.614F, 0F, -0.89F, -1.614F); // Power cell
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(-0.372F, -3.223F, 0.551F, 8, 3, 2, 0F, 0F, 0F, 0F, -6.237F, 0F, 0F, -6.237F, 0F, -1.614F, 0F, 0F, -1.614F, 0F, -2.367F, 0F, -6.237F, -2.367F, 0F, -6.237F, -2.367F, -1.614F, 0F, -2.367F, -1.614F); // Power cell
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(-0.372F, -2.59F, 0.551F, 8, 1, 2, 0F, 0F, 0F, 0F, -6.237F, 0F, 0F, -6.237F, 0F, -1.614F, 0F, 0F, -1.614F, 0F, -0.889F, -0.088F, -6.237F, -0.889F, -0.088F, -6.237F, -0.889F, -1.703F, 0F, -0.889F, -1.703F); // Power cell
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(27.342F / 16F, 2.837F / 16F, 0F);

		barrelAttachPoint = new Vector3f(27.342F / 16F, 2.837F / 16F, 0F);
		scopeAttachPoint = new Vector3f(0.62F / 16F, 4.38F / 16F, 0F);
		gripAttachPoint = new Vector3f(13.567F / 16F, 2.259F / 16F, 0F);
		stockAttachPoint = new Vector3f(-5.771F / 16F, 2.975F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
