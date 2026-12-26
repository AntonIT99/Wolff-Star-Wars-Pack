// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DC19

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDC19 extends ModelGun //Same as Filename
{
	int textureX = 192;
	int textureY = 192;

	public ModelDC19() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[232];
		gunModel[0] = new ModelRendererTurbo(this, 180, 0, textureX, textureY); // Receiver
		gunModel[1] = new ModelRendererTurbo(this, 180, 46, textureX, textureY); // Receiver
		gunModel[2] = new ModelRendererTurbo(this, 12, 75, textureX, textureY); // Receiver
		gunModel[3] = new ModelRendererTurbo(this, 72, 70, textureX, textureY); // Receiver
		gunModel[4] = new ModelRendererTurbo(this, 76, 51, textureX, textureY); // Receiver
		gunModel[5] = new ModelRendererTurbo(this, 52, 75, textureX, textureY); // Receiver
		gunModel[6] = new ModelRendererTurbo(this, 118, 36, textureX, textureY); // Receiver
		gunModel[7] = new ModelRendererTurbo(this, 92, 58, textureX, textureY); // Receiver
		gunModel[8] = new ModelRendererTurbo(this, 44, 68, textureX, textureY); // Receiver
		gunModel[9] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Receiver
		gunModel[10] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Receiver
		gunModel[11] = new ModelRendererTurbo(this, 120, 0, textureX, textureY); // Receiver
		gunModel[12] = new ModelRendererTurbo(this, 60, 84, textureX, textureY); // Top cover
		gunModel[13] = new ModelRendererTurbo(this, 108, 78, textureX, textureY); // Top cover
		gunModel[14] = new ModelRendererTurbo(this, 0, 79, textureX, textureY); // Top cover
		gunModel[15] = new ModelRendererTurbo(this, 118, 6, textureX, textureY); // Top cover
		gunModel[16] = new ModelRendererTurbo(this, 60, 6, textureX, textureY); // Top cover
		gunModel[17] = new ModelRendererTurbo(this, 0, 11, textureX, textureY); // Top cover
		gunModel[18] = new ModelRendererTurbo(this, 50, 86, textureX, textureY); // Top cover
		gunModel[19] = new ModelRendererTurbo(this, 156, 84, textureX, textureY); // Top cover
		gunModel[20] = new ModelRendererTurbo(this, 70, 86, textureX, textureY); // Top cover
		gunModel[21] = new ModelRendererTurbo(this, 58, 51, textureX, textureY); // Front block
		gunModel[22] = new ModelRendererTurbo(this, 40, 44, textureX, textureY); // Front block
		gunModel[23] = new ModelRendererTurbo(this, 18, 52, textureX, textureY); // Front block
		gunModel[24] = new ModelRendererTurbo(this, 134, 68, textureX, textureY); // Screw
		gunModel[25] = new ModelRendererTurbo(this, 148, 68, textureX, textureY); // Screw
		gunModel[26] = new ModelRendererTurbo(this, 162, 68, textureX, textureY); // Screw
		gunModel[27] = new ModelRendererTurbo(this, 80, 86, textureX, textureY); // Lower frame
		gunModel[28] = new ModelRendererTurbo(this, 90, 86, textureX, textureY); // Lower frame
		gunModel[29] = new ModelRendererTurbo(this, 120, 86, textureX, textureY); // Lower frame
		gunModel[30] = new ModelRendererTurbo(this, 118, 11, textureX, textureY); // Lower frame
		gunModel[31] = new ModelRendererTurbo(this, 58, 12, textureX, textureY); // Lower frame
		gunModel[32] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Lower frame
		gunModel[33] = new ModelRendererTurbo(this, 36, 54, textureX, textureY); // Lower frame
		gunModel[34] = new ModelRendererTurbo(this, 156, 55, textureX, textureY); // Lower frame
		gunModel[35] = new ModelRendererTurbo(this, 174, 55, textureX, textureY); // Lower frame
		gunModel[36] = new ModelRendererTurbo(this, 144, 57, textureX, textureY); // Cell latch
		gunModel[37] = new ModelRendererTurbo(this, 156, 81, textureX, textureY); // Cell latch
		gunModel[38] = new ModelRendererTurbo(this, 168, 81, textureX, textureY); // Cell latch
		gunModel[39] = new ModelRendererTurbo(this, 110, 12, textureX, textureY); // Front sight
		gunModel[40] = new ModelRendererTurbo(this, 186, 60, textureX, textureY); // Front sight
		gunModel[41] = new ModelRendererTurbo(this, 186, 64, textureX, textureY); // Sight ear
		gunModel[42] = new ModelRendererTurbo(this, 186, 64, textureX, textureY); // Sight ear
		gunModel[43] = new ModelRendererTurbo(this, 46, 21, textureX, textureY); // Rear sight
		gunModel[44] = new ModelRendererTurbo(this, 46, 21, textureX, textureY); // Rear sight
		gunModel[45] = new ModelRendererTurbo(this, 132, 28, textureX, textureY); // Barrel collar
		gunModel[46] = new ModelRendererTurbo(this, 32, 59, textureX, textureY); // Barrel collar
		gunModel[47] = new ModelRendererTurbo(this, 144, 60, textureX, textureY); // Barrel collar
		gunModel[48] = new ModelRendererTurbo(this, 158, 60, textureX, textureY); // Barrel collar
		gunModel[49] = new ModelRendererTurbo(this, 112, 71, textureX, textureY); // Barrel collar
		gunModel[50] = new ModelRendererTurbo(this, 144, 21, textureX, textureY); // Barrel
		gunModel[51] = new ModelRendererTurbo(this, 52, 17, textureX, textureY); // Barrel
		gunModel[52] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Barrel
		gunModel[53] = new ModelRendererTurbo(this, 98, 21, textureX, textureY); // Barrel
		gunModel[54] = new ModelRendererTurbo(this, 46, 24, textureX, textureY); // Barrel
		gunModel[55] = new ModelRendererTurbo(this, 0, 39, textureX, textureY); // Rib
		gunModel[56] = new ModelRendererTurbo(this, 72, 39, textureX, textureY); // Rib
		gunModel[57] = new ModelRendererTurbo(this, 36, 40, textureX, textureY); // Rib
		gunModel[58] = new ModelRendererTurbo(this, 0, 41, textureX, textureY); // Rib
		gunModel[59] = new ModelRendererTurbo(this, 72, 41, textureX, textureY); // Rib
		gunModel[60] = new ModelRendererTurbo(this, 36, 42, textureX, textureY); // Rib
		gunModel[61] = new ModelRendererTurbo(this, 72, 41, textureX, textureY); // Rib
		gunModel[62] = new ModelRendererTurbo(this, 0, 41, textureX, textureY); // Rib
		gunModel[63] = new ModelRendererTurbo(this, 36, 40, textureX, textureY); // Rib
		gunModel[64] = new ModelRendererTurbo(this, 72, 39, textureX, textureY); // Rib
		gunModel[65] = new ModelRendererTurbo(this, 186, 27, textureX, textureY); // Lever
		gunModel[66] = new ModelRendererTurbo(this, 188, 21, textureX, textureY); // Lever
		gunModel[67] = new ModelRendererTurbo(this, 24, 75, textureX, textureY); // Lever
		gunModel[68] = new ModelRendererTurbo(this, 174, 90, textureX, textureY); // Lever
		gunModel[69] = new ModelRendererTurbo(this, 42, 28, textureX, textureY); // Lever pin
		gunModel[70] = new ModelRendererTurbo(this, 78, 37, textureX, textureY); // Lever pin
		gunModel[71] = new ModelRendererTurbo(this, 42, 28, textureX, textureY); // Lever pin
		gunModel[72] = new ModelRendererTurbo(this, 120, 61, textureX, textureY); // Lever arm
		gunModel[73] = new ModelRendererTurbo(this, 72, 37, textureX, textureY); // Orange button
		gunModel[74] = new ModelRendererTurbo(this, 172, 40, textureX, textureY); // Orange button
		gunModel[75] = new ModelRendererTurbo(this, 72, 37, textureX, textureY); // Orange button
		gunModel[76] = new ModelRendererTurbo(this, 58, 44, textureX, textureY); // Muzzle ring
		gunModel[77] = new ModelRendererTurbo(this, 162, 46, textureX, textureY); // Muzzle ring
		gunModel[78] = new ModelRendererTurbo(this, 138, 48, textureX, textureY); // Muzzle ring
		gunModel[79] = new ModelRendererTurbo(this, 92, 49, textureX, textureY); // Muzzle ring
		gunModel[80] = new ModelRendererTurbo(this, 16, 64, textureX, textureY); // Muzzle ring
		gunModel[81] = new ModelRendererTurbo(this, 110, 49, textureX, textureY); // Muzzle
		gunModel[82] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Muzzle
		gunModel[83] = new ModelRendererTurbo(this, 72, 43, textureX, textureY); // Muzzle
		gunModel[84] = new ModelRendererTurbo(this, 20, 44, textureX, textureY); // Muzzle
		gunModel[85] = new ModelRendererTurbo(this, 0, 51, textureX, textureY); // Muzzle
		gunModel[86] = new ModelRendererTurbo(this, 166, 84, textureX, textureY); // Suppressor
		gunModel[87] = new ModelRendererTurbo(this, 0, 72, textureX, textureY); // Suppressor
		gunModel[88] = new ModelRendererTurbo(this, 28, 74, textureX, textureY); // Suppressor
		gunModel[89] = new ModelRendererTurbo(this, 40, 74, textureX, textureY); // Suppressor
		gunModel[90] = new ModelRendererTurbo(this, 144, 85, textureX, textureY); // Suppressor
		gunModel[91] = new ModelRendererTurbo(this, 42, 30, textureX, textureY); // Suppressor
		gunModel[92] = new ModelRendererTurbo(this, 144, 27, textureX, textureY); // Suppressor
		gunModel[93] = new ModelRendererTurbo(this, 0, 28, textureX, textureY); // Suppressor
		gunModel[94] = new ModelRendererTurbo(this, 90, 28, textureX, textureY); // Suppressor
		gunModel[95] = new ModelRendererTurbo(this, 132, 35, textureX, textureY); // Suppressor
		gunModel[96] = new ModelRendererTurbo(this, 84, 74, textureX, textureY); // Suppressor ring
		gunModel[97] = new ModelRendererTurbo(this, 172, 60, textureX, textureY); // Suppressor ring
		gunModel[98] = new ModelRendererTurbo(this, 106, 61, textureX, textureY); // Suppressor ring
		gunModel[99] = new ModelRendererTurbo(this, 70, 62, textureX, textureY); // Suppressor ring
		gunModel[100] = new ModelRendererTurbo(this, 96, 74, textureX, textureY); // Suppressor ring
		gunModel[101] = new ModelRendererTurbo(this, 84, 74, textureX, textureY); // Suppressor ring
		gunModel[102] = new ModelRendererTurbo(this, 172, 60, textureX, textureY); // Suppressor ring
		gunModel[103] = new ModelRendererTurbo(this, 106, 61, textureX, textureY); // Suppressor ring
		gunModel[104] = new ModelRendererTurbo(this, 70, 62, textureX, textureY); // Suppressor ring
		gunModel[105] = new ModelRendererTurbo(this, 96, 74, textureX, textureY); // Suppressor ring
		gunModel[106] = new ModelRendererTurbo(this, 90, 24, textureX, textureY); // Muzzle
		gunModel[107] = new ModelRendererTurbo(this, 134, 64, textureX, textureY); // Muzzle
		gunModel[108] = new ModelRendererTurbo(this, 168, 95, textureX, textureY); // Muzzle
		gunModel[109] = new ModelRendererTurbo(this, 0, 96, textureX, textureY); // Muzzle
		gunModel[110] = new ModelRendererTurbo(this, 50, 96, textureX, textureY); // Muzzle
		gunModel[111] = new ModelRendererTurbo(this, 68, 96, textureX, textureY); // Muzzle
		gunModel[112] = new ModelRendererTurbo(this, 76, 96, textureX, textureY); // Muzzle
		gunModel[113] = new ModelRendererTurbo(this, 84, 96, textureX, textureY); // Muzzle
		gunModel[114] = new ModelRendererTurbo(this, 92, 96, textureX, textureY); // Muzzle
		gunModel[115] = new ModelRendererTurbo(this, 176, 96, textureX, textureY); // Muzzle
		gunModel[116] = new ModelRendererTurbo(this, 184, 96, textureX, textureY); // Muzzle
		gunModel[117] = new ModelRendererTurbo(this, 18, 97, textureX, textureY); // Muzzle
		gunModel[118] = new ModelRendererTurbo(this, 186, 32, textureX, textureY); // Bore
		gunModel[119] = new ModelRendererTurbo(this, 26, 97, textureX, textureY); // Bore
		gunModel[120] = new ModelRendererTurbo(this, 34, 97, textureX, textureY); // Bore
		gunModel[121] = new ModelRendererTurbo(this, 42, 97, textureX, textureY); // Bore
		gunModel[122] = new ModelRendererTurbo(this, 124, 71, textureX, textureY); // Bore
		gunModel[123] = new ModelRendererTurbo(this, 0, 36, textureX, textureY); // Stygium gas cell
		gunModel[124] = new ModelRendererTurbo(this, 82, 36, textureX, textureY); // Stygium gas cell
		gunModel[125] = new ModelRendererTurbo(this, 36, 37, textureX, textureY); // Stygium gas cell
		gunModel[126] = new ModelRendererTurbo(this, 100, 97, textureX, textureY); // Gas cell clamp
		gunModel[127] = new ModelRendererTurbo(this, 136, 97, textureX, textureY); // Gas cell clamp
		gunModel[128] = new ModelRendererTurbo(this, 144, 97, textureX, textureY); // Gas cell clamp
		gunModel[129] = new ModelRendererTurbo(this, 100, 97, textureX, textureY); // Gas cell clamp
		gunModel[130] = new ModelRendererTurbo(this, 136, 97, textureX, textureY); // Gas cell clamp
		gunModel[131] = new ModelRendererTurbo(this, 144, 97, textureX, textureY); // Gas cell clamp
		gunModel[132] = new ModelRendererTurbo(this, 100, 97, textureX, textureY); // Gas cell clamp
		gunModel[133] = new ModelRendererTurbo(this, 136, 97, textureX, textureY); // Gas cell clamp
		gunModel[134] = new ModelRendererTurbo(this, 144, 97, textureX, textureY); // Gas cell clamp
		gunModel[135] = new ModelRendererTurbo(this, 54, 54, textureX, textureY); // Gas cell clamp
		gunModel[136] = new ModelRendererTurbo(this, 54, 54, textureX, textureY); // Gas cell clamp
		gunModel[137] = new ModelRendererTurbo(this, 178, 40, textureX, textureY); // Gas line
		gunModel[138] = new ModelRendererTurbo(this, 106, 58, textureX, textureY); // Gas line
		gunModel[139] = new ModelRendererTurbo(this, 36, 52, textureX, textureY); // Gas line
		gunModel[140] = new ModelRendererTurbo(this, 14, 71, textureX, textureY); // Gas gauge
		gunModel[141] = new ModelRendererTurbo(this, 8, 98, textureX, textureY); // Stock hinge
		gunModel[142] = new ModelRendererTurbo(this, 46, 59, textureX, textureY); // Stock hinge
		gunModel[143] = new ModelRendererTurbo(this, 118, 98, textureX, textureY); // Stock hinge
		gunModel[144] = new ModelRendererTurbo(this, 98, 17, textureX, textureY); // Stock hinge
		gunModel[145] = new ModelRendererTurbo(this, 124, 74, textureX, textureY); // Stock hinge
		gunModel[146] = new ModelRendererTurbo(this, 144, 81, textureX, textureY); // Stock hinge
		gunModel[147] = new ModelRendererTurbo(this, 18, 92, textureX, textureY); // Stock hinge
		gunModel[148] = new ModelRendererTurbo(this, 128, 49, textureX, textureY); // Stock hinge
		gunModel[149] = new ModelRendererTurbo(this, 126, 98, textureX, textureY); // Stock hinge
		gunModel[150] = new ModelRendererTurbo(this, 12, 81, textureX, textureY); // Screw
		gunModel[151] = new ModelRendererTurbo(this, 24, 81, textureX, textureY); // Screw
		gunModel[152] = new ModelRendererTurbo(this, 36, 81, textureX, textureY); // Screw
		gunModel[153] = new ModelRendererTurbo(this, 168, 99, textureX, textureY); // Folded stock
		gunModel[154] = new ModelRendererTurbo(this, 110, 16, textureX, textureY); // Folded stock
		gunModel[155] = new ModelRendererTurbo(this, 0, 100, textureX, textureY); // Folded stock
		gunModel[156] = new ModelRendererTurbo(this, 50, 100, textureX, textureY); // Folded stock
		gunModel[157] = new ModelRendererTurbo(this, 110, 56, textureX, textureY); // Folded stock
		gunModel[158] = new ModelRendererTurbo(this, 56, 100, textureX, textureY); // Folded stock
		gunModel[159] = new ModelRendererTurbo(this, 130, 86, textureX, textureY); // Shoulder plate
		gunModel[160] = new ModelRendererTurbo(this, 136, 74, textureX, textureY); // Shoulder plate
		gunModel[161] = new ModelRendererTurbo(this, 10, 86, textureX, textureY); // Shoulder plate
		gunModel[162] = new ModelRendererTurbo(this, 100, 83, textureX, textureY); // Shoulder plate
		gunModel[163] = new ModelRendererTurbo(this, 108, 42, textureX, textureY); // Shoulder plate
		gunModel[164] = new ModelRendererTurbo(this, 180, 81, textureX, textureY); // Shoulder plate
		gunModel[165] = new ModelRendererTurbo(this, 110, 83, textureX, textureY); // Shoulder plate
		gunModel[166] = new ModelRendererTurbo(this, 120, 64, textureX, textureY); // Shoulder plate
		gunModel[167] = new ModelRendererTurbo(this, 0, 84, textureX, textureY); // Shoulder plate
		gunModel[168] = new ModelRendererTurbo(this, 20, 86, textureX, textureY); // Shoulder plate
		gunModel[169] = new ModelRendererTurbo(this, 148, 74, textureX, textureY); // Shoulder plate
		gunModel[170] = new ModelRendererTurbo(this, 48, 81, textureX, textureY); // Shoulder plate
		gunModel[171] = new ModelRendererTurbo(this, 30, 86, textureX, textureY); // Shoulder plate
		gunModel[172] = new ModelRendererTurbo(this, 160, 74, textureX, textureY); // Shoulder plate
		gunModel[173] = new ModelRendererTurbo(this, 76, 81, textureX, textureY); // Shoulder plate
		gunModel[174] = new ModelRendererTurbo(this, 40, 86, textureX, textureY); // Shoulder plate
		gunModel[175] = new ModelRendererTurbo(this, 172, 74, textureX, textureY); // Shoulder plate
		gunModel[176] = new ModelRendererTurbo(this, 60, 90, textureX, textureY); // Shoulder plate
		gunModel[177] = new ModelRendererTurbo(this, 88, 81, textureX, textureY); // Orange button
		gunModel[178] = new ModelRendererTurbo(this, 120, 81, textureX, textureY); // Orange button
		gunModel[179] = new ModelRendererTurbo(this, 88, 81, textureX, textureY); // Orange button
		gunModel[180] = new ModelRendererTurbo(this, 26, 92, textureX, textureY); // Grip
		gunModel[181] = new ModelRendererTurbo(this, 82, 30, textureX, textureY); // Grip
		gunModel[182] = new ModelRendererTurbo(this, 138, 42, textureX, textureY); // Grip
		gunModel[183] = new ModelRendererTurbo(this, 34, 92, textureX, textureY); // Grip
		gunModel[184] = new ModelRendererTurbo(this, 42, 92, textureX, textureY); // Grip
		gunModel[185] = new ModelRendererTurbo(this, 172, 35, textureX, textureY); // Grip
		gunModel[186] = new ModelRendererTurbo(this, 184, 40, textureX, textureY); // Grip
		gunModel[187] = new ModelRendererTurbo(this, 136, 91, textureX, textureY); // Grip
		gunModel[188] = new ModelRendererTurbo(this, 92, 43, textureX, textureY); // Grip
		gunModel[189] = new ModelRendererTurbo(this, 84, 62, textureX, textureY); // Grip
		gunModel[190] = new ModelRendererTurbo(this, 184, 74, textureX, textureY); // Grip
		gunModel[191] = new ModelRendererTurbo(this, 0, 65, textureX, textureY); // Grip
		gunModel[192] = new ModelRendererTurbo(this, 120, 91, textureX, textureY); // Grip
		gunModel[193] = new ModelRendererTurbo(this, 128, 91, textureX, textureY); // Grip
		gunModel[194] = new ModelRendererTurbo(this, 30, 67, textureX, textureY); // Grip
		gunModel[195] = new ModelRendererTurbo(this, 60, 95, textureX, textureY); // Grip
		gunModel[196] = new ModelRendererTurbo(this, 110, 95, textureX, textureY); // Grip
		gunModel[197] = new ModelRendererTurbo(this, 176, 6, textureX, textureY); // Grip
		gunModel[198] = new ModelRendererTurbo(this, 144, 91, textureX, textureY); // Grip
		gunModel[199] = new ModelRendererTurbo(this, 152, 95, textureX, textureY); // Grip
		gunModel[200] = new ModelRendererTurbo(this, 176, 68, textureX, textureY); // Grip
		gunModel[201] = new ModelRendererTurbo(this, 10, 92, textureX, textureY); // Grip
		gunModel[202] = new ModelRendererTurbo(this, 160, 95, textureX, textureY); // Grip
		gunModel[203] = new ModelRendererTurbo(this, 64, 78, textureX, textureY); // Grip
		gunModel[204] = new ModelRendererTurbo(this, 128, 57, textureX, textureY); // Grip panel
		gunModel[205] = new ModelRendererTurbo(this, 16, 58, textureX, textureY); // Grip panel
		gunModel[206] = new ModelRendererTurbo(this, 54, 57, textureX, textureY); // Grip panel
		gunModel[207] = new ModelRendererTurbo(this, 0, 58, textureX, textureY); // Grip panel
		gunModel[208] = new ModelRendererTurbo(this, 84, 69, textureX, textureY); // Sling stud
		gunModel[209] = new ModelRendererTurbo(this, 98, 69, textureX, textureY); // Sling stud
		gunModel[210] = new ModelRendererTurbo(this, 58, 70, textureX, textureY); // Sling stud
		gunModel[211] = new ModelRendererTurbo(this, 132, 81, textureX, textureY); // Stud mount
		gunModel[212] = new ModelRendererTurbo(this, 110, 90, textureX, textureY); // Screw
		gunModel[213] = new ModelRendererTurbo(this, 154, 90, textureX, textureY); // Screw
		gunModel[214] = new ModelRendererTurbo(this, 164, 90, textureX, textureY); // Screw
		gunModel[215] = new ModelRendererTurbo(this, 0, 91, textureX, textureY); // Screw
		gunModel[216] = new ModelRendererTurbo(this, 50, 91, textureX, textureY); // Screw
		gunModel[217] = new ModelRendererTurbo(this, 164, 90, textureX, textureY); // Screw
		gunModel[218] = new ModelRendererTurbo(this, 70, 91, textureX, textureY); // Screw
		gunModel[219] = new ModelRendererTurbo(this, 80, 91, textureX, textureY); // Screw
		gunModel[220] = new ModelRendererTurbo(this, 90, 91, textureX, textureY); // Screw
		gunModel[221] = new ModelRendererTurbo(this, 0, 91, textureX, textureY); // Screw
		gunModel[222] = new ModelRendererTurbo(this, 50, 91, textureX, textureY); // Screw
		gunModel[223] = new ModelRendererTurbo(this, 164, 90, textureX, textureY); // Screw
		gunModel[224] = new ModelRendererTurbo(this, 64, 75, textureX, textureY); // Trigger
		gunModel[225] = new ModelRendererTurbo(this, 130, 71, textureX, textureY); // Trigger
		gunModel[226] = new ModelRendererTurbo(this, 108, 74, textureX, textureY); // Trigger
		gunModel[227] = new ModelRendererTurbo(this, 156, 48, textureX, textureY); // Trigger guard
		gunModel[228] = new ModelRendererTurbo(this, 70, 57, textureX, textureY); // Trigger guard
		gunModel[229] = new ModelRendererTurbo(this, 62, 100, textureX, textureY); // Trigger guard
		gunModel[230] = new ModelRendererTurbo(this, 108, 39, textureX, textureY); // Trigger guard
		gunModel[231] = new ModelRendererTurbo(this, 182, 17, textureX, textureY); // Trigger guard

		gunModel[0].addShapeBox(-2.962F, -3.55F, -0.55F, 1, 1, 5, 0F, -0.187F, 0F, -0.1F, -0.813F, -0.125F, 0F, -0.813F, -0.125F, -3.9F, -0.187F, 0F, -4F, 0F, -0.862F, -0.1F, -1F, -0.738F, 0F, -1F, -0.738F, -3.9F, 0F, -0.862F, -4F); // Receiver
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(-2.962F, -3.425F, -0.55F, 1, 3, 5, 0F, 0F, -0.137F, 0F, -0.813F, 0F, 0F, -0.813F, 0F, -3.9F, 0F, -0.137F, -3.9F, 0F, -2.537F, 0F, -0.813F, -2.45F, 0F, -0.813F, -2.45F, -3.9F, 0F, -2.537F, -3.9F); // Receiver
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(-2.962F, -2.962F, -0.55F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.813F, -0.087F, 0F, -0.813F, -0.087F, -3.9F, 0F, 0F, -3.9F, 0F, -0.876F, -0.1F, -0.813F, -0.788F, -0.1F, -0.813F, -0.788F, -4F, 0F, -0.876F, -4F); // Receiver
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(-2.775F, -4.25F, -0.55F, 1, 3, 5, 0F, -0.175F, 0F, -0.1F, -0.825F, -0.125F, 0F, -0.825F, -0.125F, -3.9F, -0.175F, 0F, -4F, 0F, -2.3F, -0.1F, -1F, -2.175F, 0F, -1F, -2.175F, -3.9F, 0F, -2.3F, -4F); // Receiver
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(-2.775F, -4.125F, -0.55F, 3, 6, 5, 0F, 0F, -0.7F, 0F, -2.825F, 0F, 0F, -2.825F, 0F, -3.9F, 0F, -0.7F, -3.9F, 0F, -4.75F, 0F, -2.825F, -4.725F, 0F, -2.825F, -4.725F, -3.9F, 0F, -4.75F, -3.9F); // Receiver
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(-2.775F, -2.875F, -0.55F, 1, 1, 5, 0F, 0F, 0F, 0F, -0.825F, -0.025F, 0F, -0.825F, -0.025F, -3.9F, 0F, 0F, -3.9F, 0F, -0.875F, -0.1F, -0.825F, -0.85F, -0.1F, -0.825F, -0.85F, -4F, 0F, -0.875F, -4F); // Receiver
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(-2.6F, -4.3F, -0.55F, 2, 1, 5, 0F, 0F, -0.05F, -0.1F, -1.575F, 0F, -0.1F, -1.575F, 0F, -4F, 0F, -0.05F, -4F, 0F, -0.825F, 0F, -1.575F, -0.875F, 0F, -1.575F, -0.875F, -3.9F, 0F, -0.825F, -3.9F); // Receiver
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(-2.6F, -4.175F, -0.55F, 2, 6, 5, 0F, 0F, -0.05F, 0F, -1.575F, 0F, 0F, -1.575F, 0F, -3.9F, 0F, -0.05F, -3.9F, 0F, -4.675F, 0F, -1.575F, -4.675F, 0F, -1.575F, -4.675F, -3.9F, 0F, -4.675F, -3.9F); // Receiver
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(-2.6F, -2.85F, -0.55F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.575F, 0F, 0F, -1.575F, 0F, -3.9F, 0F, 0F, -3.9F, 0F, -0.875F, -0.1F, -1.575F, -0.875F, -0.1F, -1.575F, -0.875F, -4F, 0F, -0.875F, -4F); // Receiver
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(-2.175F, -4.3F, -0.55F, 25, 1, 5, 0F, 0F, 0F, -0.1F, -18.85F, 0F, -0.1F, -18.85F, 0F, -4F, 0F, 0F, -4F, 0F, -0.875F, 0F, -18.85F, -0.875F, 0F, -18.85F, -0.875F, -3.9F, 0F, -0.875F, -3.9F); // Receiver
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(-2.175F, -4.175F, -0.55F, 25, 6, 5, 0F, 0F, 0F, 0F, -18.85F, 0F, 0F, -18.85F, 0F, -3.9F, 0F, 0F, -3.9F, 0F, -4.675F, 0F, -18.85F, -4.675F, 0F, -18.85F, -4.675F, -3.9F, 0F, -4.675F, -3.9F); // Receiver
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(-2.175F, -2.85F, -0.55F, 25, 1, 5, 0F, 0F, 0F, 0F, -18.85F, 0F, 0F, -18.85F, 0F, -3.9F, 0F, 0F, -3.9F, 0F, -0.875F, -0.1F, -18.85F, -0.875F, -0.1F, -18.85F, -0.875F, -4F, 0F, -0.875F, -4F); // Receiver
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(-2.425F, -4.488F, -0.388F, 1, 2, 4, 0F, -0.275F, 0F, -0.07F, -0.725F, -0.088F, 0F, -0.725F, -0.088F, -3.224F, -0.275F, 0F, -3.294F, 0F, -1.9F, -0.07F, -1F, -1.812F, 0F, -1F, -1.812F, -3.224F, 0F, -1.9F, -3.294F); // Top cover
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(-2.425F, -4.4F, -0.388F, 2, 1, 4, 0F, 0F, -0.1F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.224F, 0F, -0.1F, -3.224F, 0F, -0.812F, 0F, -1.725F, -0.812F, 0F, -1.725F, -0.812F, -3.224F, 0F, -0.812F, -3.224F); // Top cover
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(-2.425F, -4.212F, -0.388F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.913F, -0.07F, -1.725F, -0.913F, -0.07F, -1.725F, -0.913F, -3.294F, 0F, -0.913F, -3.294F); // Top cover
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(-2.15F, -4.562F, -0.388F, 25, 1, 4, 0F, 0F, -0.074F, -0.07F, -18.9F, 0F, -0.07F, -18.9F, 0F, -3.294F, 0F, -0.074F, -3.294F, 0F, -0.838F, 0F, -18.9F, -0.913F, 0F, -18.9F, -0.913F, -3.224F, 0F, -0.838F, -3.224F); // Top cover
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(-2.15F, -4.475F, -0.388F, 25, 2, 4, 0F, 0F, -0.075F, 0F, -18.9F, 0F, 0F, -18.9F, 0F, -3.224F, 0F, -0.075F, -3.224F, 0F, -1.737F, 0F, -18.9F, -1.737F, 0F, -18.9F, -1.737F, -3.224F, 0F, -1.737F, -3.224F); // Top cover
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(-2.15F, -4.212F, -0.388F, 25, 1, 4, 0F, 0F, 0F, 0F, -18.9F, 0F, 0F, -18.9F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.913F, -0.07F, -18.9F, -0.913F, -0.07F, -18.9F, -0.913F, -3.294F, 0F, -0.913F, -3.294F); // Top cover
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(3.95F, -4.562F, -0.388F, 1, 1, 4, 0F, 0F, 0F, -0.07F, -0.925F, -0.087F, -0.07F, -0.925F, -0.087F, -3.294F, 0F, 0F, -3.294F, 0F, -0.913F, 0F, -0.925F, -0.826F, 0F, -0.925F, -0.826F, -3.224F, 0F, -0.913F, -3.224F); // Top cover
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(3.95F, -4.475F, -0.388F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.925F, -0.087F, 0F, -0.925F, -0.087F, -3.224F, 0F, 0F, -3.224F, 0F, -1.737F, 0F, -0.925F, -1.737F, 0F, -0.925F, -1.737F, -3.224F, 0F, -1.737F, -3.224F); // Top cover
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(3.95F, -4.212F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.925F, 0F, 0F, -0.925F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.913F, -0.07F, -0.925F, -0.913F, -0.07F, -0.925F, -0.913F, -3.294F, 0F, -0.913F, -3.294F); // Top cover
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(3.975F, -4.275F, -0.588F, 4, 1, 5, 0F, 0F, 0F, -0.091F, -3.137F, -0.025F, -0.091F, -3.137F, -0.025F, -3.915F, 0F, 0F, -3.915F, 0F, -0.887F, 0F, -3.137F, -0.863F, 0F, -3.137F, -0.863F, -3.824F, 0F, -0.887F, -3.824F); // Front block
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(3.975F, -4.162F, -0.588F, 4, 5, 5, 0F, 0F, 0F, 0F, -3.137F, -0.024F, 0F, -3.137F, -0.024F, -3.824F, 0F, 0F, -3.824F, 0F, -3.75F, 0F, -3.137F, -3.826F, 0F, -3.137F, -3.826F, -3.824F, 0F, -3.75F, -3.824F); // Front block
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(3.975F, -2.988F, -0.588F, 4, 1, 5, 0F, 0F, -0.076F, 0F, -3.137F, 0F, 0F, -3.137F, 0F, -3.824F, 0F, -0.076F, -3.824F, 0F, -0.812F, -0.091F, -3.137F, -0.887F, -0.091F, -3.137F, -0.887F, -3.915F, 0F, -0.812F, -3.915F); // Front block
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(0.212F, -3.338F, -0.594F, 2, 1, 5, 0F, -0.14F, 0F, 0F, -1.664F, 0F, 0F, -1.664F, 0F, -3.812F, -0.14F, 0F, -3.812F, 0F, -0.86F, 0F, -1.524F, -0.86F, 0F, -1.524F, -0.86F, -3.812F, 0F, -0.86F, -3.812F); // Screw
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(0.212F, -3.198F, -0.594F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.524F, 0F, 0F, -1.524F, 0F, -3.812F, 0F, 0F, -3.812F, 0F, -0.804F, 0F, -1.524F, -0.804F, 0F, -1.524F, -0.804F, -3.812F, 0F, -0.804F, -3.812F); // Screw
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(0.212F, -3.002F, -0.594F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.524F, 0F, 0F, -1.524F, 0F, -3.812F, 0F, 0F, -3.812F, -0.14F, -0.86F, 0F, -1.664F, -0.86F, 0F, -1.664F, -0.86F, -3.812F, -0.14F, -0.86F, -3.812F); // Screw
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(-2.6F, -2.75F, -0.475F, 1, 1, 4, 0F, 0F, 0F, -0.05F, -0.8F, 0F, -0.05F, -0.8F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.938F, 0F, -0.8F, -0.938F, 0F, -0.8F, -0.938F, -3.05F, 0F, -0.938F, -3.05F); // Lower frame
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(-2.6F, -2.688F, -0.475F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.8F, 0F, 0F, -0.8F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -0.974F, 0F, -0.8F, -0.887F, 0F, -0.8F, -0.887F, -3.05F, 0F, -0.974F, -3.05F); // Lower frame
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(-2.6F, -2.662F, -0.475F, 1, 1, 4, 0F, 0F, -0.062F, -0.05F, -1F, 0F, 0F, -1F, 0F, -3.05F, 0F, -0.062F, -3.1F, -0.2F, -0.85F, -0.05F, -0.8F, -0.913F, 0F, -0.8F, -0.913F, -3.05F, -0.2F, -0.85F, -3.1F); // Lower frame
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(-2.4F, -2.75F, -0.475F, 22, 1, 4, 0F, 0F, 0F, -0.05F, -16.725F, 0F, -0.05F, -16.725F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.938F, 0F, -16.725F, -0.938F, 0F, -16.725F, -0.938F, -3.05F, 0F, -0.938F, -3.05F); // Lower frame
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(-2.4F, -2.688F, -0.475F, 22, 1, 4, 0F, 0F, 0F, 0F, -16.725F, 0F, 0F, -16.725F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -0.887F, 0F, -16.725F, -0.924F, 0F, -16.725F, -0.924F, -3.05F, 0F, -0.887F, -3.05F); // Lower frame
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(-2.4F, -2.612F, -0.475F, 22, 1, 4, 0F, 0F, -0.037F, 0F, -16.725F, 0F, 0F, -16.725F, 0F, -3.05F, 0F, -0.037F, -3.05F, 0F, -0.9F, -0.05F, -16.725F, -0.938F, -0.05F, -16.725F, -0.938F, -3.1F, 0F, -0.9F, -3.1F); // Lower frame
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(2.875F, -2.75F, -0.475F, 5, 1, 4, 0F, 0F, 0F, -0.05F, -3.875F, 0F, -0.05F, -3.875F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -0.938F, 0F, -3.875F, -0.938F, 0F, -3.875F, -0.938F, -3.05F, 0F, -0.938F, -3.05F); // Lower frame
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(2.875F, -2.688F, -0.475F, 5, 1, 4, 0F, 0F, 0F, 0F, -3.875F, 0F, 0F, -3.875F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -0.924F, 0F, -3.875F, -0.974F, 0F, -3.875F, -0.974F, -3.05F, 0F, -0.924F, -3.05F); // Lower frame
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(2.875F, -2.662F, -0.475F, 5, 1, 4, 0F, 0F, -0.05F, 0F, -3.875F, 0F, 0F, -3.875F, 0F, -3.05F, 0F, -0.05F, -3.05F, 0F, -0.888F, -0.05F, -3.875F, -0.938F, -0.05F, -3.875F, -0.938F, -3.1F, 0F, -0.888F, -3.1F); // Lower frame
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(3.25F, -3.875F, -0.825F, 4, 1, 2, 0F, 0F, 0F, -0.04F, -3.062F, 0F, -0.04F, -3.062F, 0F, -1.765F, 0F, 0F, -1.765F, 0F, -0.95F, 0F, -3.062F, -0.95F, 0F, -3.062F, -0.95F, -1.725F, 0F, -0.95F, -1.725F); // Cell latch
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(3.25F, -3.825F, -0.825F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.062F, 0F, 0F, -3.062F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -0.85F, 0F, -3.062F, -0.85F, 0F, -3.062F, -0.85F, -1.725F, 0F, -0.85F, -1.725F); // Cell latch
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(3.25F, -3.675F, -0.825F, 4, 1, 2, 0F, 0F, 0F, 0F, -3.062F, 0F, 0F, -3.062F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -0.95F, -0.04F, -3.062F, -0.95F, -0.04F, -3.062F, -0.95F, -1.765F, 0F, -0.95F, -1.765F); // Cell latch
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(4.162F, -4.962F, -0.125F, 3, 3, 1, 0F, 0F, -0.587F, 0F, -2.612F, 0F, 0F, -2.612F, 0F, -0.75F, 0F, -0.587F, -0.75F, 0F, -2.263F, 0F, -2.612F, -2.263F, 0F, -2.612F, -2.263F, -0.75F, 0F, -2.263F, -0.75F); // Front sight
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(4.55F, -4.962F, -0.125F, 2, 3, 1, 0F, 0F, 0F, 0F, -1.738F, 0F, 0F, -1.738F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.263F, 0F, -1.738F, -2.263F, 0F, -1.738F, -2.263F, -0.75F, 0F, -2.263F, -0.75F); // Front sight
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(4.4F, -4.825F, -0.325F, 2, 3, 1, 0F, 0F, -0.225F, 0F, -1.588F, 0F, 0F, -1.588F, 0F, -0.887F, 0F, -0.225F, -0.887F, 0F, -2.4F, 0F, -1.588F, -2.4F, 0F, -1.588F, -2.4F, -0.887F, 0F, -2.4F, -0.887F); // Sight ear
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(4.4F, -4.825F, 0.212F, 2, 3, 1, 0F, 0F, -0.225F, 0F, -1.588F, 0F, 0F, -1.588F, 0F, -0.887F, 0F, -0.225F, -0.887F, 0F, -2.4F, 0F, -1.588F, -2.4F, 0F, -1.588F, -2.4F, -0.887F, 0F, -2.4F, -0.887F); // Sight ear
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(-1.975F, -4.725F, -0.25F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.65F, 0F, 0F, -1.65F, 0F, -0.862F, 0F, 0F, -0.862F, 0F, -1.737F, 0F, -1.65F, -1.737F, 0F, -1.65F, -1.737F, -0.862F, 0F, -1.737F, -0.862F); // Rear sight
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(-1.975F, -4.725F, 0.112F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.65F, 0F, 0F, -1.65F, 0F, -0.862F, 0F, 0F, -0.862F, 0F, -1.737F, 0F, -1.65F, -1.737F, 0F, -1.65F, -1.737F, -0.862F, 0F, -1.737F, -0.862F); // Rear sight
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(4.812F, -4.362F, -0.522F, 1, 2, 5, 0F, 0F, 0F, -0.331F, -0.837F, 0F, -0.331F, -0.837F, 0F, -4.287F, 0F, 0F, -4.287F, 0F, -1.81F, 0F, -0.837F, -1.81F, 0F, -0.837F, -1.81F, -3.956F, 0F, -1.81F, -3.956F); // Barrel collar
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(4.812F, -4.172F, -0.712F, 1, 2, 6, 0F, 0F, 0F, -0.19F, -0.837F, 0F, -0.19F, -0.837F, 0F, -4.766F, 0F, 0F, -4.766F, 0F, -1.669F, 0F, -0.837F, -1.669F, 0F, -0.837F, -1.669F, -4.576F, 0F, -1.669F, -4.576F); // Barrel collar
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(4.812F, -3.841F, -0.712F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.837F, 0F, 0F, -0.837F, 0F, -4.576F, 0F, 0F, -4.576F, 0F, -1.618F, 0F, -0.837F, -1.618F, 0F, -0.837F, -1.618F, -4.576F, 0F, -1.618F, -4.576F); // Barrel collar
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(4.812F, -3.459F, -0.712F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.837F, 0F, 0F, -0.837F, 0F, -4.576F, 0F, 0F, -4.576F, 0F, -1.669F, -0.19F, -0.837F, -1.669F, -0.19F, -0.837F, -1.669F, -4.766F, 0F, -1.669F, -4.766F); // Barrel collar
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(4.812F, -3.128F, -0.522F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.837F, 0F, 0F, -0.837F, 0F, -3.956F, 0F, 0F, -3.956F, 0F, -1.81F, -0.331F, -0.837F, -1.81F, -0.331F, -0.837F, -1.81F, -4.287F, 0F, -1.81F, -4.287F); // Barrel collar
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(4.975F, -4.212F, -0.412F, 18, 2, 4, 0F, 0F, 0F, -0.261F, -13.7F, 0F, -0.261F, -13.7F, 0F, -3.437F, 0F, 0F, -3.437F, 0F, -1.85F, 0F, -13.7F, -1.85F, 0F, -13.7F, -1.85F, -3.176F, 0F, -1.85F, -3.176F); // Barrel
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(4.975F, -4.062F, -0.562F, 18, 2, 5, 0F, 0F, 0F, -0.15F, -13.7F, 0F, -0.15F, -13.7F, 0F, -4.026F, 0F, 0F, -4.026F, 0F, -1.739F, 0F, -13.7F, -1.739F, 0F, -13.7F, -1.739F, -3.876F, 0F, -1.739F, -3.876F); // Barrel
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(4.975F, -3.801F, -0.562F, 18, 2, 5, 0F, 0F, 0F, 0F, -13.7F, 0F, 0F, -13.7F, 0F, -3.876F, 0F, 0F, -3.876F, 0F, -1.698F, 0F, -13.7F, -1.698F, 0F, -13.7F, -1.698F, -3.876F, 0F, -1.698F, -3.876F); // Barrel
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(4.975F, -3.499F, -0.562F, 18, 2, 5, 0F, 0F, 0F, 0F, -13.7F, 0F, 0F, -13.7F, 0F, -3.876F, 0F, 0F, -3.876F, 0F, -1.739F, -0.15F, -13.7F, -1.739F, -0.15F, -13.7F, -1.739F, -4.026F, 0F, -1.739F, -4.026F); // Barrel
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(4.975F, -3.238F, -0.412F, 18, 2, 4, 0F, 0F, 0F, 0F, -13.7F, 0F, 0F, -13.7F, 0F, -3.176F, 0F, 0F, -3.176F, 0F, -1.85F, -0.261F, -13.7F, -1.85F, -0.261F, -13.7F, -1.85F, -3.437F, 0F, -1.85F, -3.437F); // Barrel
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(4.975F, -4.388F, -0.106F, 17, 1, 1, 0F, -0.063F, 0F, 0F, -12.813F, 0F, 0F, -12.813F, 0F, -0.788F, -0.063F, 0F, -0.788F, 0F, -0.762F, 0F, -12.75F, -0.762F, 0F, -12.75F, -0.762F, -0.788F, 0F, -0.762F, -0.788F); // Rib
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(4.975F, -4.309F, 0.208F, 17, 1, 1, 0F, -0.063F, 0F, -0.14F, -12.813F, 0F, -0.14F, -12.813F, -0.125F, -0.689F, -0.063F, -0.125F, -0.689F, 0F, -0.808F, 0F, -12.75F, -0.808F, 0F, -12.75F, -0.683F, -0.828F, 0F, -0.683F, -0.828F); // Rib
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(4.975F, -3.979F, 0.443F, 17, 1, 1, 0F, -0.063F, 0F, -0.226F, -12.813F, 0F, -0.226F, -12.813F, -0.202F, -0.709F, -0.063F, -0.202F, -0.709F, 0F, -0.927F, 0F, -12.75F, -0.927F, 0F, -12.75F, -0.724F, -0.935F, 0F, -0.724F, -0.935F); // Rib
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(4.975F, -3.597F, 0.443F, 17, 1, 1, 0F, -0.063F, -0.074F, -0.291F, -12.813F, -0.074F, -0.291F, -12.813F, -0.276F, -0.774F, -0.063F, -0.276F, -0.774F, 0F, -1F, -0.065F, -12.75F, -1F, -0.065F, -12.75F, -0.797F, -1F, 0F, -0.797F, -1F); // Rib
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(4.975F, -3.308F, 0.208F, 17, 1, 1, 0F, -0.063F, -0.192F, -0.311F, -12.813F, -0.192F, -0.311F, -12.813F, -0.317F, -0.86F, -0.063F, -0.317F, -0.86F, 0F, -1F, -0.172F, -12.75F, -1F, -0.172F, -12.75F, -0.875F, -1F, 0F, -0.875F, -1F); // Rib
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(4.975F, -3.15F, -0.106F, 17, 1, 1, 0F, -0.063F, -0.238F, -0.212F, -12.813F, -0.238F, -0.212F, -12.813F, -0.238F, -1F, -0.063F, -0.238F, -1F, 0F, -1F, -0.212F, -12.75F, -1F, -0.212F, -12.75F, -1F, -1F, 0F, -1F, -1F); // Rib
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(4.975F, -3.308F, -0.519F, 17, 1, 1, 0F, -0.063F, -0.317F, -0.171F, -12.813F, -0.317F, -0.171F, -12.813F, -0.192F, -1F, -0.063F, -0.192F, -1F, 0F, -0.875F, -0.311F, -12.75F, -0.875F, -0.311F, -12.75F, -1F, -0.861F, 0F, -1F, -0.861F); // Rib
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(4.975F, -3.597F, -0.734F, 17, 1, 1, 0F, -0.063F, -0.276F, -0.065F, -12.813F, -0.276F, -0.065F, -12.813F, -0.074F, -1F, -0.063F, -0.074F, -1F, 0F, -0.797F, -0.291F, -12.75F, -0.797F, -0.291F, -12.75F, -1F, -0.774F, 0F, -1F, -0.774F); // Rib
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(4.975F, -3.979F, -0.734F, 17, 1, 1, 0F, -0.063F, -0.202F, 0F, -12.813F, -0.202F, 0F, -12.813F, 0F, -0.935F, -0.063F, 0F, -0.935F, 0F, -0.724F, -0.226F, -12.75F, -0.724F, -0.226F, -12.75F, -0.927F, -0.709F, 0F, -0.927F, -0.709F); // Rib
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(4.975F, -4.309F, -0.519F, 17, 1, 1, 0F, -0.063F, -0.125F, 0F, -12.813F, -0.125F, 0F, -12.813F, 0F, -0.829F, -0.063F, 0F, -0.829F, 0F, -0.683F, -0.139F, -12.75F, -0.683F, -0.139F, -12.75F, -0.808F, -0.689F, 0F, -0.808F, -0.689F); // Rib
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(6.812F, -4.125F, -0.85F, 2, 4, 1, 0F, 0F, -0.375F, 0F, -1.887F, 0F, 0F, -1.887F, 0F, -0.85F, 0F, -0.375F, -0.85F, 0F, -3.35F, 0F, -1.887F, -3.2F, 0F, -1.887F, -3.2F, -0.85F, 0F, -3.35F, -0.85F); // Lever
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(6.925F, -4.238F, -0.85F, 1, 4, 1, 0F, 0F, -0.113F, 0F, -0.875F, 0F, 0F, -0.875F, 0F, -0.85F, 0F, -0.113F, -0.85F, 0F, -3.087F, 0F, -0.875F, -3.037F, 0F, -0.875F, -3.037F, -0.85F, 0F, -3.087F, -0.85F); // Lever
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(7.05F, -4.238F, -0.85F, 1, 4, 1, 0F, 0F, 0F, 0F, -0.85F, -0.188F, 0F, -0.85F, -0.188F, -0.85F, 0F, 0F, -0.85F, 0F, -3.037F, 0F, -0.85F, -3.087F, 0F, -0.85F, -3.087F, -0.85F, 0F, -3.037F, -0.85F); // Lever
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(7.2F, -4.05F, -0.85F, 2, 3, 1, 0F, 0F, 0F, 0F, -1.925F, -0.375F, 0F, -1.925F, -0.375F, -0.85F, 0F, 0F, -0.85F, 0F, -2.275F, 0F, -1.925F, -2.375F, 0F, -1.925F, -2.375F, -0.85F, 0F, -2.275F, -0.85F); // Lever
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(6.925F, -3.65F, -0.912F, 1, 1, 1, 0F, -0.066F, 0F, 0F, -0.841F, 0F, 0F, -0.841F, 0F, -0.913F, -0.066F, 0F, -0.913F, 0F, -0.934F, 0F, -0.775F, -0.934F, 0F, -0.775F, -0.934F, -0.913F, 0F, -0.934F, -0.913F); // Lever pin
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(6.925F, -3.584F, -0.912F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -0.913F, 0F, 0F, -0.913F, 0F, -0.907F, 0F, -0.775F, -0.907F, 0F, -0.775F, -0.907F, -0.913F, 0F, -0.907F, -0.913F); // Lever pin
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(6.925F, -3.491F, -0.912F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -0.913F, 0F, 0F, -0.913F, -0.066F, -0.934F, 0F, -0.841F, -0.934F, 0F, -0.841F, -0.934F, -0.913F, -0.066F, -0.934F, -0.913F); // Lever pin
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(7.135F, -3.873F, -0.8F, 3, 2, 1, 0F, 0F, -0.26F, 0F, -2.528F, 0F, 0F, -2.528F, 0F, -0.888F, 0F, -0.26F, -0.888F, -0.105F, -1.514F, 0F, -2.392F, -1.704F, 0F, -2.392F, -1.704F, -0.888F, -0.105F, -1.514F, -0.888F); // Lever arm
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(7.538F, -3.862F, -0.875F, 2, 1, 1, 0F, -0.08F, 0F, 0F, -1.806F, 0F, 0F, -1.806F, 0F, -0.9F, -0.08F, 0F, -0.9F, 0F, -0.92F, 0F, -1.726F, -0.92F, 0F, -1.726F, -0.92F, -0.9F, 0F, -0.92F, -0.9F); // Orange button
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(7.538F, -3.782F, -0.875F, 2, 1, 1, 0F, 0F, 0F, 0F, -1.726F, 0F, 0F, -1.726F, 0F, -0.9F, 0F, 0F, -0.9F, 0F, -0.886F, 0F, -1.726F, -0.886F, 0F, -1.726F, -0.886F, -0.9F, 0F, -0.886F, -0.9F); // Orange button
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(7.538F, -3.668F, -0.875F, 2, 1, 1, 0F, 0F, 0F, 0F, -1.726F, 0F, 0F, -1.726F, 0F, -0.9F, 0F, 0F, -0.9F, -0.08F, -0.92F, 0F, -1.806F, -0.92F, 0F, -1.806F, -0.92F, -0.9F, -0.08F, -0.92F, -0.9F); // Orange button
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(9.2F, -4.438F, -0.576F, 2, 2, 5, 0F, 0F, 0F, -0.365F, -1.7F, 0F, -0.365F, -1.7F, 0F, -4.213F, 0F, 0F, -4.213F, 0F, -1.788F, 0F, -1.7F, -1.788F, 0F, -1.7F, -1.788F, -3.848F, 0F, -1.788F, -3.848F); // Muzzle ring
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(9.2F, -4.226F, -0.788F, 2, 2, 7, 0F, 0F, 0F, -0.212F, -1.7F, 0F, -0.212F, -1.7F, 0F, -5.636F, 0F, 0F, -5.636F, 0F, -1.635F, 0F, -1.7F, -1.635F, 0F, -1.7F, -1.635F, -5.424F, 0F, -1.635F, -5.424F); // Muzzle ring
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(9.2F, -3.861F, -0.788F, 2, 2, 7, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -5.424F, 0F, 0F, -5.424F, 0F, -1.578F, 0F, -1.7F, -1.578F, 0F, -1.7F, -1.578F, -5.424F, 0F, -1.578F, -5.424F); // Muzzle ring
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(9.2F, -3.439F, -0.788F, 2, 2, 7, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -5.424F, 0F, 0F, -5.424F, 0F, -1.635F, -0.212F, -1.7F, -1.635F, -0.212F, -1.7F, -1.635F, -5.636F, 0F, -1.635F, -5.636F); // Muzzle ring
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(9.2F, -3.074F, -0.576F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -3.848F, 0F, 0F, -3.848F, 0F, -1.788F, -0.365F, -1.7F, -1.788F, -0.365F, -1.7F, -1.788F, -4.213F, 0F, -1.788F, -4.213F); // Muzzle ring
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(9.5F, -4.362F, -0.522F, 4, 2, 5, 0F, 0F, 0F, -0.331F, -3.125F, 0F, -0.331F, -3.125F, 0F, -4.287F, 0F, 0F, -4.287F, 0F, -1.81F, 0F, -3.125F, -1.81F, 0F, -3.125F, -1.81F, -3.956F, 0F, -1.81F, -3.956F); // Muzzle
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(9.5F, -4.172F, -0.712F, 4, 2, 6, 0F, 0F, 0F, -0.19F, -3.125F, 0F, -0.19F, -3.125F, 0F, -4.766F, 0F, 0F, -4.766F, 0F, -1.669F, 0F, -3.125F, -1.669F, 0F, -3.125F, -1.669F, -4.576F, 0F, -1.669F, -4.576F); // Muzzle
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(9.5F, -3.841F, -0.712F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.125F, 0F, 0F, -3.125F, 0F, -4.576F, 0F, 0F, -4.576F, 0F, -1.618F, 0F, -3.125F, -1.618F, 0F, -3.125F, -1.618F, -4.576F, 0F, -1.618F, -4.576F); // Muzzle
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(9.5F, -3.459F, -0.712F, 4, 2, 6, 0F, 0F, 0F, 0F, -3.125F, 0F, 0F, -3.125F, 0F, -4.576F, 0F, 0F, -4.576F, 0F, -1.669F, -0.19F, -3.125F, -1.669F, -0.19F, -3.125F, -1.669F, -4.766F, 0F, -1.669F, -4.766F); // Muzzle
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(9.5F, -3.128F, -0.522F, 4, 2, 5, 0F, 0F, 0F, 0F, -3.125F, 0F, 0F, -3.125F, 0F, -3.956F, 0F, 0F, -3.956F, 0F, -1.81F, -0.331F, -3.125F, -1.81F, -0.331F, -3.125F, -1.81F, -4.287F, 0F, -1.81F, -4.287F); // Muzzle
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(10.375F, -4.275F, -0.458F, 1, 2, 4, 0F, 0F, 0F, -0.291F, -0.775F, 0F, -0.291F, -0.775F, 0F, -3.375F, 0F, 0F, -3.375F, 0F, -1.833F, 0F, -0.775F, -1.833F, 0F, -0.775F, -1.833F, -3.084F, 0F, -1.833F, -3.084F); // Suppressor
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(10.375F, -4.108F, -0.625F, 1, 2, 5, 0F, 0F, 0F, -0.167F, -0.775F, 0F, -0.167F, -0.775F, 0F, -3.917F, 0F, 0F, -3.917F, 0F, -1.709F, 0F, -0.775F, -1.709F, 0F, -0.775F, -1.709F, -3.75F, 0F, -1.709F, -3.75F); // Suppressor
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(10.375F, -3.817F, -0.625F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -3.75F, 0F, 0F, -3.75F, 0F, -1.666F, 0F, -0.775F, -1.666F, 0F, -0.775F, -1.666F, -3.75F, 0F, -1.666F, -3.75F); // Suppressor
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(10.375F, -3.483F, -0.625F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -3.75F, 0F, 0F, -3.75F, 0F, -1.709F, -0.167F, -0.775F, -1.709F, -0.167F, -0.775F, -1.709F, -3.917F, 0F, -1.709F, -3.917F); // Suppressor
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(10.375F, -3.192F, -0.458F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -3.084F, 0F, 0F, -3.084F, 0F, -1.833F, -0.291F, -0.775F, -1.833F, -0.291F, -0.775F, -1.833F, -3.375F, 0F, -1.833F, -3.375F); // Suppressor
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(10.6F, -4.35F, -0.512F, 15, 2, 5, 0F, 0F, 0F, -0.324F, -11.475F, 0F, -0.324F, -11.475F, 0F, -4.3F, 0F, 0F, -4.3F, 0F, -1.812F, 0F, -11.475F, -1.812F, 0F, -11.475F, -1.812F, -3.976F, 0F, -1.812F, -3.976F); // Suppressor
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(10.6F, -4.162F, -0.7F, 15, 2, 6, 0F, 0F, 0F, -0.188F, -11.475F, 0F, -0.188F, -11.475F, 0F, -4.788F, 0F, 0F, -4.788F, 0F, -1.676F, 0F, -11.475F, -1.676F, 0F, -11.475F, -1.676F, -4.6F, 0F, -1.676F, -4.6F); // Suppressor
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(10.6F, -3.838F, -0.7F, 15, 2, 6, 0F, 0F, 0F, 0F, -11.475F, 0F, 0F, -11.475F, 0F, -4.6F, 0F, 0F, -4.6F, 0F, -1.624F, 0F, -11.475F, -1.624F, 0F, -11.475F, -1.624F, -4.6F, 0F, -1.624F, -4.6F); // Suppressor
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(10.6F, -3.462F, -0.7F, 15, 2, 6, 0F, 0F, 0F, 0F, -11.475F, 0F, 0F, -11.475F, 0F, -4.6F, 0F, 0F, -4.6F, 0F, -1.676F, -0.188F, -11.475F, -1.676F, -0.188F, -11.475F, -1.676F, -4.788F, 0F, -1.676F, -4.788F); // Suppressor
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(10.6F, -3.138F, -0.512F, 15, 2, 5, 0F, 0F, 0F, 0F, -11.475F, 0F, 0F, -11.475F, 0F, -3.976F, 0F, 0F, -3.976F, 0F, -1.812F, -0.324F, -11.475F, -1.812F, -0.324F, -11.475F, -1.812F, -4.3F, 0F, -1.812F, -4.3F); // Suppressor
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(10.65F, -4.4F, -0.549F, 1, 2, 5, 0F, 0F, 0F, -0.348F, -0.85F, 0F, -0.348F, -0.85F, 0F, -4.25F, 0F, 0F, -4.25F, 0F, -1.799F, 0F, -0.85F, -1.799F, 0F, -0.85F, -1.799F, -3.902F, 0F, -1.799F, -3.902F); // Suppressor ring
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(10.65F, -4.199F, -0.75F, 1, 2, 6, 0F, 0F, 0F, -0.201F, -0.85F, 0F, -0.201F, -0.85F, 0F, -4.701F, 0F, 0F, -4.701F, 0F, -1.652F, 0F, -0.85F, -1.652F, 0F, -0.85F, -1.652F, -4.5F, 0F, -1.652F, -4.5F); // Suppressor ring
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(10.65F, -3.851F, -0.75F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -4.5F, 0F, 0F, -4.5F, 0F, -1.598F, 0F, -0.85F, -1.598F, 0F, -0.85F, -1.598F, -4.5F, 0F, -1.598F, -4.5F); // Suppressor ring
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(10.65F, -3.449F, -0.75F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -4.5F, 0F, 0F, -4.5F, 0F, -1.652F, -0.201F, -0.85F, -1.652F, -0.201F, -0.85F, -1.652F, -4.701F, 0F, -1.652F, -4.701F); // Suppressor ring
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(10.65F, -3.101F, -0.549F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -3.902F, 0F, 0F, -3.902F, 0F, -1.799F, -0.348F, -0.85F, -1.799F, -0.348F, -0.85F, -1.799F, -4.25F, 0F, -1.799F, -4.25F); // Suppressor ring
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(13.95F, -4.4F, -0.549F, 1, 2, 5, 0F, 0F, 0F, -0.348F, -0.85F, 0F, -0.348F, -0.85F, 0F, -4.25F, 0F, 0F, -4.25F, 0F, -1.799F, 0F, -0.85F, -1.799F, 0F, -0.85F, -1.799F, -3.902F, 0F, -1.799F, -3.902F); // Suppressor ring
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(13.95F, -4.199F, -0.75F, 1, 2, 6, 0F, 0F, 0F, -0.201F, -0.85F, 0F, -0.201F, -0.85F, 0F, -4.701F, 0F, 0F, -4.701F, 0F, -1.652F, 0F, -0.85F, -1.652F, 0F, -0.85F, -1.652F, -4.5F, 0F, -1.652F, -4.5F); // Suppressor ring
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(13.95F, -3.851F, -0.75F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -4.5F, 0F, 0F, -4.5F, 0F, -1.598F, 0F, -0.85F, -1.598F, 0F, -0.85F, -1.598F, -4.5F, 0F, -1.598F, -4.5F); // Suppressor ring
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(13.95F, -3.449F, -0.75F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -4.5F, 0F, 0F, -4.5F, 0F, -1.652F, -0.201F, -0.85F, -1.652F, -0.201F, -0.85F, -1.652F, -4.701F, 0F, -1.652F, -4.701F); // Suppressor ring
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(13.95F, -3.101F, -0.549F, 1, 2, 5, 0F, 0F, 0F, 0F, -0.85F, 0F, 0F, -0.85F, 0F, -3.902F, 0F, 0F, -3.902F, 0F, -1.799F, -0.348F, -0.85F, -1.799F, -0.348F, -0.85F, -1.799F, -4.25F, 0F, -1.799F, -4.25F); // Suppressor ring
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(14.125F, -4.275F, -0.167F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -1.666F, 0F, 0F, -1.666F, 0F, -1.7F, -0.08F, -1.7F, -1.7F, -0.08F, -1.7F, -1.7F, -1.746F, 0F, -1.7F, -1.746F); // Muzzle
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(14.125F, -4.275F, 0.087F, 2, 2, 2, 0F, 0F, 0F, -0.08F, -1.7F, 0F, -0.08F, -1.7F, -0.167F, -1.629F, 0F, -0.167F, -1.629F, 0F, -1.7F, 0F, -1.7F, -1.7F, 0F, -1.7F, -1.613F, -1.849F, 0F, -1.613F, -1.849F); // Muzzle
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(14.125F, -4.108F, 0.238F, 2, 2, 2, 0F, 0F, 0F, -0.22F, -1.7F, 0F, -0.22F, -1.7F, -0.291F, -1.613F, 0F, -0.291F, -1.613F, 0F, -1.78F, 0F, -1.7F, -1.78F, 0F, -1.7F, -1.629F, -1.913F, 0F, -1.629F, -1.913F); // Muzzle
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(14.125F, -3.817F, 0.325F, 2, 2, 2, 0F, 0F, 0F, -0.3F, -1.7F, 0F, -0.3F, -1.7F, -0.334F, -1.7F, 0F, -0.334F, -1.7F, 0F, -1.92F, 0F, -1.7F, -1.92F, 0F, -1.7F, -1.746F, -2F, 0F, -1.746F, -2F); // Muzzle
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(14.125F, -3.563F, 0.238F, 2, 2, 2, 0F, 0F, -0.08F, -0.387F, -1.7F, -0.08F, -0.387F, -1.7F, -0.371F, -1.78F, 0F, -0.371F, -1.78F, 0F, -2F, -0.087F, -1.7F, -2F, -0.087F, -1.7F, -1.849F, -2F, 0F, -1.849F, -2F); // Muzzle
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(14.125F, -3.412F, 0.087F, 2, 2, 2, 0F, 0F, -0.22F, -0.371F, -1.7F, -0.22F, -0.371F, -1.7F, -0.387F, -1.92F, 0F, -0.387F, -1.92F, 0F, -2F, -0.151F, -1.7F, -2F, -0.151F, -1.7F, -1.913F, -2F, 0F, -1.913F, -2F); // Muzzle
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(14.125F, -3.325F, -0.167F, 2, 2, 2, 0F, 0F, -0.3F, -0.334F, -1.7F, -0.3F, -0.334F, -1.7F, -0.3F, -2F, 0F, -0.3F, -2F, 0F, -2F, -0.254F, -1.7F, -2F, -0.254F, -1.7F, -2F, -1.92F, 0F, -2F, -1.92F); // Muzzle
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(14.125F, -3.412F, -0.458F, 2, 2, 2, 0F, 0F, -0.387F, -0.291F, -1.7F, -0.387F, -0.291F, -1.7F, -0.22F, -2F, 0F, -0.22F, -2F, 0F, -1.913F, -0.371F, -1.7F, -1.913F, -0.371F, -1.7F, -2F, -1.78F, 0F, -2F, -1.78F); // Muzzle
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(14.125F, -3.563F, -0.625F, 2, 2, 2, 0F, 0F, -0.371F, -0.167F, -1.7F, -0.371F, -0.167F, -1.7F, -0.08F, -2F, 0F, -0.08F, -2F, 0F, -1.849F, -0.387F, -1.7F, -1.849F, -0.387F, -1.7F, -2F, -1.7F, 0F, -2F, -1.7F); // Muzzle
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(14.125F, -3.817F, -0.625F, 2, 2, 2, 0F, 0F, -0.334F, 0F, -1.7F, -0.334F, 0F, -1.7F, 0F, -2F, 0F, 0F, -2F, 0F, -1.746F, -0.3F, -1.7F, -1.746F, -0.3F, -1.7F, -1.92F, -1.7F, 0F, -1.92F, -1.7F); // Muzzle
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(14.125F, -4.108F, -0.625F, 2, 2, 2, 0F, 0F, -0.291F, 0F, -1.7F, -0.291F, 0F, -1.7F, 0F, -1.833F, 0F, 0F, -1.833F, 0F, -1.629F, -0.3F, -1.7F, -1.629F, -0.3F, -1.7F, -1.78F, -1.613F, 0F, -1.78F, -1.613F); // Muzzle
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(14.125F, -4.275F, -0.458F, 2, 2, 2, 0F, 0F, -0.167F, 0F, -1.7F, -0.167F, 0F, -1.7F, 0F, -1.709F, 0F, 0F, -1.709F, 0F, -1.613F, -0.22F, -1.7F, -1.613F, -0.22F, -1.7F, -1.7F, -1.629F, 0F, -1.7F, -1.629F); // Muzzle
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(14.1F, -3.988F, -0.247F, 1, 1, 2, 0F, 0F, 0F, -0.157F, -0.962F, 0F, -0.157F, -0.962F, 0F, -1.663F, 0F, 0F, -1.663F, 0F, -0.909F, 0F, -0.962F, -0.909F, 0F, -0.962F, -0.909F, -1.506F, 0F, -0.909F, -1.506F); // Bore
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(14.1F, -3.897F, -0.338F, 1, 1, 3, 0F, 0F, 0F, -0.091F, -0.962F, 0F, -0.091F, -0.962F, 0F, -2.415F, 0F, 0F, -2.415F, 0F, -0.843F, 0F, -0.962F, -0.843F, 0F, -0.962F, -0.843F, -2.324F, 0F, -0.843F, -2.324F); // Bore
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(14.1F, -3.74F, -0.338F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.962F, 0F, 0F, -0.962F, 0F, -2.324F, 0F, 0F, -2.324F, 0F, -0.82F, 0F, -0.962F, -0.82F, 0F, -0.962F, -0.82F, -2.324F, 0F, -0.82F, -2.324F); // Bore
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(14.1F, -3.56F, -0.338F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.962F, 0F, 0F, -0.962F, 0F, -2.324F, 0F, 0F, -2.324F, 0F, -0.843F, -0.091F, -0.962F, -0.843F, -0.091F, -0.962F, -0.843F, -2.415F, 0F, -0.843F, -2.415F); // Bore
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(14.1F, -3.403F, -0.247F, 1, 1, 2, 0F, 0F, 0F, 0F, -0.962F, 0F, 0F, -0.962F, 0F, -1.506F, 0F, 0F, -1.506F, 0F, -0.909F, -0.157F, -0.962F, -0.909F, -0.157F, -0.962F, -0.909F, -1.663F, 0F, -0.909F, -1.663F); // Bore
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(5.025F, -4.9F, -0.25F, 16, 1, 2, 0F, 0F, 0F, -0.146F, -12.13F, 0F, -0.146F, -12.13F, 0F, -1.646F, 0F, 0F, -1.646F, 0F, -0.854F, 0F, -12.13F, -0.854F, 0F, -12.13F, -0.854F, -1.5F, 0F, -0.854F, -1.5F); // Stygium gas cell
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(5.025F, -4.754F, -0.25F, 16, 1, 2, 0F, 0F, 0F, 0F, -12.13F, 0F, 0F, -12.13F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.792F, 0F, -12.13F, -0.792F, 0F, -12.13F, -0.792F, -1.5F, 0F, -0.792F, -1.5F); // Stygium gas cell
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(5.025F, -4.546F, -0.25F, 16, 1, 2, 0F, 0F, 0F, 0F, -12.13F, 0F, 0F, -12.13F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -0.854F, -0.146F, -12.13F, -0.854F, -0.146F, -12.13F, -0.854F, -1.646F, 0F, -0.854F, -1.646F); // Stygium gas cell
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(4.95F, -4.95F, -0.3F, 1, 1, 3, 0F, 0F, 0F, -0.176F, -0.75F, 0F, -0.176F, -0.75F, 0F, -2.576F, 0F, 0F, -2.576F, 0F, -0.824F, 0F, -0.75F, -0.824F, 0F, -0.75F, -0.824F, -2.4F, 0F, -0.824F, -2.4F); // Gas cell clamp
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(4.95F, -4.774F, -0.3F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.752F, 0F, -0.75F, -0.752F, 0F, -0.75F, -0.752F, -2.4F, 0F, -0.752F, -2.4F); // Gas cell clamp
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(4.95F, -4.526F, -0.3F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.824F, -0.176F, -0.75F, -0.824F, -0.176F, -0.75F, -0.824F, -2.576F, 0F, -0.824F, -2.576F); // Gas cell clamp
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(6.8F, -4.95F, -0.3F, 1, 1, 3, 0F, 0F, 0F, -0.176F, -0.75F, 0F, -0.176F, -0.75F, 0F, -2.576F, 0F, 0F, -2.576F, 0F, -0.824F, 0F, -0.75F, -0.824F, 0F, -0.75F, -0.824F, -2.4F, 0F, -0.824F, -2.4F); // Gas cell clamp
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(6.8F, -4.774F, -0.3F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.752F, 0F, -0.75F, -0.752F, 0F, -0.75F, -0.752F, -2.4F, 0F, -0.752F, -2.4F); // Gas cell clamp
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(6.8F, -4.526F, -0.3F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.824F, -0.176F, -0.75F, -0.824F, -0.176F, -0.75F, -0.824F, -2.576F, 0F, -0.824F, -2.576F); // Gas cell clamp
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(8.625F, -4.95F, -0.3F, 1, 1, 3, 0F, 0F, 0F, -0.176F, -0.75F, 0F, -0.176F, -0.75F, 0F, -2.576F, 0F, 0F, -2.576F, 0F, -0.824F, 0F, -0.75F, -0.824F, 0F, -0.75F, -0.824F, -2.4F, 0F, -0.824F, -2.4F); // Gas cell clamp
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(8.625F, -4.774F, -0.3F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.752F, 0F, -0.75F, -0.752F, 0F, -0.75F, -0.752F, -2.4F, 0F, -0.752F, -2.4F); // Gas cell clamp
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(8.625F, -4.526F, -0.3F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -0.824F, -0.176F, -0.75F, -0.824F, -0.176F, -0.75F, -0.824F, -2.576F, 0F, -0.824F, -2.576F); // Gas cell clamp
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(5.175F, -4.475F, -0.12F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -1.7F, 0F, -0.775F, -1.7F, 0F, -0.775F, -1.7F, -0.76F, 0F, -1.7F, -0.76F); // Gas cell clamp
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(8.575F, -4.475F, -0.12F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -0.76F, 0F, 0F, -0.76F, 0F, -1.7F, 0F, -0.775F, -1.7F, 0F, -0.775F, -1.7F, -0.76F, 0F, -1.7F, -0.76F); // Gas cell clamp
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(8.875F, -4.712F, -0.062F, 2, 1, 1, 0F, 0F, 0F, 0F, -1.603F, 0F, 0F, -1.603F, 0F, -0.876F, 0F, 0F, -0.876F, 0F, -0.876F, 0F, -1.647F, -0.876F, 0F, -1.647F, -0.876F, -0.876F, 0F, -0.876F, -0.876F); // Gas line
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(9.228F, -4.712F, -0.062F, 1, 2, 1, 0F, 0F, -0.124F, 0F, -0.956F, 0F, 0F, -0.956F, 0F, -0.876F, 0F, -0.124F, -0.876F, -0.226F, -1.67F, 0F, -0.682F, -1.756F, 0F, -0.682F, -1.756F, -0.876F, -0.226F, -1.67F, -0.876F); // Gas line
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(9.454F, -4.468F, -0.062F, 1, 1, 1, 0F, 0F, -0.086F, 0F, -0.908F, 0F, 0F, -0.908F, 0F, -0.876F, 0F, -0.086F, -0.876F, -0.067F, -0.8F, 0F, -0.825F, -0.864F, 0F, -0.825F, -0.864F, -0.876F, -0.067F, -0.8F, -0.876F); // Gas line
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(5.75F, -4.725F, -0.294F, 4, 1, 3, 0F, 0F, 0F, 0F, -3.125F, 0F, 0F, -3.125F, 0F, -2.412F, 0F, 0F, -2.412F, 0F, -0.85F, 0F, -3.125F, -0.85F, 0F, -3.125F, -0.85F, -2.412F, 0F, -0.85F, -2.412F); // Gas gauge
		gunModel[140].setRotationPoint(0F, 0F, 0F);
		gunModel[140].glow = true;

		gunModel[141].addShapeBox(3.088F, -2.6F, -0.375F, 1, 1, 3, 0F, 0F, 0F, -0.05F, -0.838F, 0F, -0.05F, -0.838F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -0.938F, 0F, -0.838F, -0.938F, 0F, -0.838F, -0.938F, -2.25F, 0F, -0.938F, -2.25F); // Stock hinge
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(3.088F, -2.538F, -0.375F, 1, 4, 3, 0F, 0F, 0F, 0F, -0.838F, 0F, 0F, -0.838F, 0F, -2.25F, 0F, 0F, -2.25F, 0F, -3.187F, 0F, -0.838F, -3.1F, 0F, -0.838F, -3.1F, -2.25F, 0F, -3.187F, -2.25F); // Stock hinge
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(3.088F, -1.725F, -0.375F, 1, 1, 3, 0F, 0F, -0.063F, -0.05F, -1F, 0F, 0F, -1F, 0F, -2.25F, 0F, -0.063F, -2.3F, -0.162F, -0.85F, -0.05F, -0.838F, -0.913F, 0F, -0.838F, -0.913F, -2.25F, -0.162F, -0.85F, -2.3F); // Stock hinge
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(3.25F, -2.6F, -0.375F, 3, 1, 3, 0F, 0F, 0F, -0.05F, -2.438F, -0.05F, -0.05F, -2.438F, -0.05F, -2.3F, 0F, 0F, -2.3F, 0F, -0.938F, 0F, -2.438F, -0.888F, 0F, -2.438F, -0.888F, -2.25F, 0F, -0.938F, -2.25F); // Stock hinge
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(3.25F, -2.538F, -0.375F, 3, 4, 3, 0F, 0F, 0F, 0F, -2.438F, -0.05F, 0F, -2.438F, -0.05F, -2.25F, 0F, 0F, -2.25F, 0F, -3.1F, 0F, -2.438F, -3.124F, 0F, -2.438F, -3.124F, -2.25F, 0F, -3.1F, -2.25F); // Stock hinge
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(3.25F, -1.662F, -0.375F, 3, 1, 3, 0F, 0F, -0.024F, 0F, -2.438F, 0F, 0F, -2.438F, 0F, -2.25F, 0F, -0.024F, -2.25F, 0F, -0.913F, -0.05F, -2.438F, -0.938F, -0.05F, -2.438F, -0.938F, -2.3F, 0F, -0.913F, -2.3F); // Stock hinge
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(3.812F, -2.55F, -0.375F, 1, 2, 3, 0F, 0F, -0.062F, 0F, -1F, 0F, -0.05F, -1F, 0F, -2.3F, 0F, -0.062F, -2.25F, -0.188F, -1.638F, 0F, -0.812F, -1.7F, -0.05F, -0.812F, -1.7F, -2.3F, -0.188F, -1.638F, -2.25F); // Stock hinge
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(3.812F, -2.488F, -0.375F, 2, 4, 3, 0F, 0F, 0F, 0F, -1.812F, -0.3F, 0F, -1.812F, -0.3F, -2.25F, 0F, 0F, -2.25F, 0F, -3.174F, 0F, -1.812F, -3.274F, 0F, -1.812F, -3.274F, -2.25F, 0F, -3.174F, -2.25F); // Stock hinge
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(3.812F, -1.762F, -0.375F, 1, 1, 3, 0F, -0.188F, 0F, 0F, -0.812F, -0.062F, -0.05F, -0.812F, -0.062F, -2.3F, -0.188F, 0F, -2.25F, 0F, -0.9F, 0F, -1F, -0.838F, -0.05F, -1F, -0.838F, -2.3F, 0F, -0.9F, -2.25F); // Stock hinge
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(3.2F, -2.062F, -0.425F, 2, 1, 4, 0F, -0.11F, 0F, 0F, -1.735F, 0F, 0F, -1.735F, 0F, -3.15F, -0.11F, 0F, -3.15F, 0F, -0.891F, 0F, -1.625F, -0.891F, 0F, -1.625F, -0.891F, -3.15F, 0F, -0.891F, -3.15F); // Screw
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(3.2F, -1.953F, -0.425F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.625F, 0F, 0F, -1.625F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -0.844F, 0F, -1.625F, -0.844F, 0F, -1.625F, -0.844F, -3.15F, 0F, -0.844F, -3.15F); // Screw
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(3.2F, -1.797F, -0.425F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.625F, 0F, 0F, -1.625F, 0F, -3.15F, 0F, 0F, -3.15F, -0.11F, -0.891F, 0F, -1.735F, -0.891F, 0F, -1.735F, -0.891F, -3.15F, -0.11F, -0.891F, -3.15F); // Screw
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(3.75F, -2.862F, -0.238F, 1, 23, 2, 0F, -5.5F, 0F, -0.06F, 4.5F, -0.074F, 0F, 4.5F, -0.074F, -1.524F, -5.5F, 0F, -1.584F, 0F, -22.538F, -0.06F, -1F, -22.463F, 0F, -1F, -22.463F, -1.524F, 0F, -22.538F, -1.584F); // Folded stock
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(3.75F, -2.788F, -0.238F, 23, 3, 2, 0F, 0F, -0.463F, 0F, -17.5F, 0F, 0F, -17.5F, 0F, -1.524F, 0F, -0.463F, -1.524F, 0F, -1.962F, 0F, -17.5F, -2.262F, 0F, -17.5F, -2.262F, -1.524F, 0F, -1.962F, -1.524F); // Folded stock
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(3.75F, -2.05F, -0.238F, 1, 23, 2, 0F, -5.5F, 0F, 0F, 4.5F, -0.075F, -0.06F, 4.5F, -0.075F, -1.584F, -5.5F, 0F, -1.524F, 0F, -22.7F, 0F, -1F, -22.625F, -0.06F, -1F, -22.625F, -1.584F, 0F, -22.7F, -1.524F); // Folded stock
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(9.125F, -2.95F, -0.238F, 1, 7, 2, 0F, -1.5F, 0F, -0.06F, 0.5F, -0.075F, 0F, 0.5F, -0.075F, -1.524F, -1.5F, 0F, -1.584F, 0F, -6.9F, -0.06F, -1F, -6.825F, 0F, -1F, -6.825F, -1.524F, 0F, -6.9F, -1.584F); // Folded stock
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(9.125F, -2.875F, -0.258F, 7, 3, 2, 0F, 0F, -0.1F, 0F, -5.5F, 0F, 0F, -5.5F, 0F, -1.484F, 0F, -0.1F, -1.484F, 0F, -2.163F, 0F, -5.5F, -2.325F, 0F, -5.5F, -2.325F, -1.484F, 0F, -2.163F, -1.484F); // Folded stock
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(9.125F, -2.2F, -0.238F, 1, 7, 2, 0F, -1.5F, 0F, 0F, 0.5F, -0.075F, -0.06F, 0.5F, -0.075F, -1.584F, -1.5F, 0F, -1.524F, 0F, -6.838F, 0F, -1F, -6.762F, -0.06F, -1F, -6.762F, -1.584F, 0F, -6.838F, -1.524F); // Folded stock
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(7.25F, -2.025F, -0.388F, 1, 1, 4, 0F, 0F, -0.037F, -0.06F, -0.8F, 0F, -0.06F, -0.8F, 0F, -3.284F, 0F, -0.037F, -3.284F, 0F, -0.887F, 0F, -0.8F, -0.925F, 0F, -0.8F, -0.925F, -3.224F, 0F, -0.887F, -3.224F); // Shoulder plate
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(7.25F, -1.95F, -0.388F, 2, 3, 4, 0F, 0F, -0.038F, 0F, -1.8F, 0F, 0F, -1.8F, 0F, -3.224F, 0F, -0.038F, -3.224F, 0F, -2.625F, 0F, -1.8F, -2.462F, 0F, -1.8F, -2.462F, -3.224F, 0F, -2.625F, -3.224F); // Shoulder plate
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(7.25F, -1.575F, -0.388F, 1, 2, 4, 0F, 0F, -0.075F, -0.06F, -1F, 0F, 0F, -1F, 0F, -3.224F, 0F, -0.075F, -3.284F, -0.2F, -1.763F, -0.06F, -0.8F, -1.837F, 0F, -0.8F, -1.837F, -3.224F, -0.2F, -1.763F, -3.284F); // Shoulder plate
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(7.45F, -2.4F, -0.388F, 1, 10, 4, 0F, -2.45F, 0F, -0.06F, 1.45F, -0.075F, 0F, 1.45F, -0.075F, -3.224F, -2.45F, 0F, -3.284F, 0F, -9.625F, -0.06F, -1F, -9.55F, 0F, -1F, -9.55F, -3.224F, 0F, -9.625F, -3.284F); // Shoulder plate
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(7.45F, -2.325F, -0.388F, 11, 3, 4, 0F, 0F, -0.375F, 0F, -8.55F, 0F, 0F, -8.55F, 0F, -3.224F, 0F, -0.375F, -3.224F, 0F, -2.087F, 0F, -8.55F, -2.625F, 0F, -8.55F, -2.625F, -3.224F, 0F, -2.087F, -3.224F); // Shoulder plate
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(7.45F, -1.95F, -0.388F, 1, 11, 4, 0F, -2.45F, 0F, 0F, 1.45F, -0.075F, -0.06F, 1.45F, -0.075F, -3.284F, -2.45F, 0F, -3.224F, 0F, -10.462F, 0F, -1F, -10.388F, -0.06F, -1F, -10.388F, -3.284F, 0F, -10.462F, -3.224F); // Shoulder plate
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(9.9F, -2.8F, -0.388F, 1, 3, 4, 0F, -0.575F, 0F, -0.06F, -0.425F, -0.075F, 0F, -0.425F, -0.075F, -3.224F, -0.575F, 0F, -3.284F, 0F, -2.6F, -0.06F, -1F, -2.525F, 0F, -1F, -2.525F, -3.224F, 0F, -2.6F, -3.284F); // Shoulder plate
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(9.9F, -2.725F, -0.388F, 3, 3, 4, 0F, 0F, -0.4F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -3.224F, 0F, -0.4F, -3.224F, 0F, -2.225F, 0F, -2.425F, -2.363F, 0F, -2.425F, -2.363F, -3.224F, 0F, -2.225F, -3.224F); // Shoulder plate
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(9.9F, -2.088F, -0.388F, 1, 3, 4, 0F, -0.575F, 0F, 0F, -0.425F, -0.075F, -0.06F, -0.425F, -0.075F, -3.284F, -0.575F, 0F, -3.224F, 0F, -2.862F, 0F, -1F, -2.787F, -0.06F, -1F, -2.787F, -3.284F, 0F, -2.862F, -3.224F); // Shoulder plate
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(10.475F, -2.925F, -0.388F, 1, 2, 4, 0F, -0.275F, 0F, -0.06F, -0.725F, -0.075F, 0F, -0.725F, -0.075F, -3.224F, -0.275F, 0F, -3.284F, 0F, -1.875F, -0.06F, -1F, -1.8F, 0F, -1F, -1.8F, -3.224F, 0F, -1.875F, -3.284F); // Shoulder plate
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(10.475F, -2.85F, -0.388F, 2, 3, 4, 0F, 0F, -0.125F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.224F, 0F, -0.125F, -3.224F, 0F, -2.238F, 0F, -1.725F, -2.3F, 0F, -1.725F, -2.3F, -3.224F, 0F, -2.238F, -3.224F); // Shoulder plate
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(10.475F, -2.15F, -0.388F, 2, 1, 4, 0F, 0F, -0.062F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.224F, 0F, -0.062F, -3.224F, 0F, -0.863F, -0.06F, -1.725F, -0.925F, -0.06F, -1.725F, -0.925F, -3.284F, 0F, -0.863F, -3.284F); // Shoulder plate
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(10.75F, -2.925F, -0.388F, 1, 2, 4, 0F, 0F, -0.075F, 0F, -1F, 0F, -0.06F, -1F, 0F, -3.284F, 0F, -0.075F, -3.224F, -0.375F, -1.813F, 0F, -0.625F, -1.887F, -0.06F, -0.625F, -1.887F, -3.284F, -0.375F, -1.813F, -3.224F); // Shoulder plate
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(10.75F, -2.85F, -0.388F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.625F, -0.112F, 0F, -1.625F, -0.112F, -3.224F, 0F, 0F, -3.224F, 0F, -2.3F, 0F, -1.625F, -2.375F, 0F, -1.625F, -2.375F, -3.224F, 0F, -2.3F, -3.224F); // Shoulder plate
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(10.75F, -2.225F, -0.388F, 2, 1, 4, 0F, 0F, -0.075F, 0F, -1.625F, 0F, 0F, -1.625F, 0F, -3.224F, 0F, -0.075F, -3.224F, 0F, -0.85F, -0.06F, -1.625F, -0.925F, -0.06F, -1.625F, -0.925F, -3.284F, 0F, -0.85F, -3.284F); // Shoulder plate
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(11.125F, -2.812F, -0.388F, 1, 2, 4, 0F, 0F, -0.074F, 0F, -1F, 0F, -0.06F, -1F, 0F, -3.284F, 0F, -0.074F, -3.224F, -0.087F, -1.638F, 0F, -0.913F, -1.713F, -0.06F, -0.913F, -1.713F, -3.284F, -0.087F, -1.638F, -3.224F); // Shoulder plate
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(11.125F, -2.738F, -0.388F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.913F, -0.288F, 0F, -1.913F, -0.288F, -3.224F, 0F, 0F, -3.224F, 0F, -2.487F, 0F, -1.913F, -2.562F, 0F, -1.913F, -2.562F, -3.224F, 0F, -2.487F, -3.224F); // Shoulder plate
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(11.125F, -2.3F, -0.388F, 1, 1, 4, 0F, 0F, -0.075F, 0F, -0.913F, 0F, 0F, -0.913F, 0F, -3.224F, 0F, -0.075F, -3.224F, 0F, -0.85F, -0.06F, -0.913F, -0.925F, -0.06F, -0.913F, -0.925F, -3.284F, 0F, -0.85F, -3.284F); // Shoulder plate
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(10.438F, -2.612F, -0.431F, 2, 1, 4, 0F, -0.095F, 0F, 0F, -1.771F, 0F, 0F, -1.771F, 0F, -3.138F, -0.095F, 0F, -3.138F, 0F, -0.905F, 0F, -1.676F, -0.905F, 0F, -1.676F, -0.905F, -3.138F, 0F, -0.905F, -3.138F); // Orange button
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(10.438F, -2.517F, -0.431F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.676F, 0F, 0F, -1.676F, 0F, -3.138F, 0F, 0F, -3.138F, 0F, -0.866F, 0F, -1.676F, -0.866F, 0F, -1.676F, -0.866F, -3.138F, 0F, -0.866F, -3.138F); // Orange button
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(10.438F, -2.383F, -0.431F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.676F, 0F, 0F, -1.676F, 0F, -3.138F, 0F, 0F, -3.138F, -0.095F, -0.905F, 0F, -1.771F, -0.905F, 0F, -1.771F, -0.905F, -3.138F, -0.095F, -0.905F, -3.138F); // Orange button
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(-0.562F, -2.6F, -0.338F, 1, 2, 3, 0F, 0F, 0F, -0.123F, -0.826F, 0F, 0F, -0.826F, 0F, -2.324F, 0F, 0F, -2.447F, -0.137F, -1.65F, -0.123F, -0.688F, -1.65F, 0F, -0.688F, -1.65F, -2.324F, -0.137F, -1.65F, -2.447F); // Grip
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(1.35F, -2.6F, -0.338F, 1, 3, 3, 0F, -0.475F, 0F, 0F, -0.35F, 0F, -0.123F, -0.35F, 0F, -2.447F, -0.475F, 0F, -2.324F, 0F, -2.65F, 0F, -0.825F, -2.65F, -0.123F, -0.825F, -2.65F, -2.447F, 0F, -2.65F, -2.324F); // Grip
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(-0.388F, -2.6F, -0.338F, 9, 3, 3, 0F, 0F, 0F, 0F, -6.787F, 0F, 0F, -6.787F, 0F, -2.324F, 0F, 0F, -2.324F, -0.138F, -2.65F, 0F, -7.262F, -2.65F, 0F, -7.262F, -2.65F, -2.324F, -0.138F, -2.65F, -2.324F); // Grip
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(-0.425F, -2.25F, -0.338F, 1, 2, 3, 0F, 0F, 0F, -0.123F, -0.825F, 0F, 0F, -0.825F, 0F, -2.324F, 0F, 0F, -2.447F, -0.175F, -1.725F, -0.123F, -0.65F, -1.725F, 0F, -0.65F, -1.725F, -2.324F, -0.175F, -1.725F, -2.447F); // Grip
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(1.175F, -2.25F, -0.338F, 1, 2, 3, 0F, -0.175F, 0F, 0F, -0.65F, 0F, -0.123F, -0.65F, 0F, -2.447F, -0.175F, 0F, -2.324F, 0F, -1.725F, 0F, -0.825F, -1.725F, -0.123F, -0.825F, -1.725F, -2.447F, 0F, -1.725F, -2.324F); // Grip
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(-0.25F, -2.25F, -0.338F, 7, 2, 3, 0F, 0F, 0F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -2.324F, 0F, 0F, -2.324F, -0.175F, -1.725F, 0F, -5.575F, -1.725F, 0F, -5.575F, -1.725F, -2.324F, -0.175F, -1.725F, -2.324F); // Grip
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(-0.275F, -1.975F, -0.338F, 1, 3, 3, 0F, -0.025F, 0F, -0.123F, -0.8F, 0F, 0F, -0.8F, 0F, -2.324F, -0.025F, 0F, -2.447F, 0F, -2.4F, -0.123F, -0.825F, -2.4F, 0F, -0.825F, -2.4F, -2.324F, 0F, -2.4F, -2.447F); // Grip
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(0.85F, -1.975F, -0.338F, 1, 3, 3, 0F, -0.325F, 0F, 0F, -0.5F, 0F, -0.123F, -0.5F, 0F, -2.447F, -0.325F, 0F, -2.324F, 0F, -2.4F, 0F, -0.825F, -2.4F, -0.123F, -0.825F, -2.4F, -2.447F, 0F, -2.4F, -2.324F); // Grip
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(-0.1F, -1.975F, -0.338F, 5, 3, 3, 0F, -0.025F, 0F, 0F, -3.725F, 0F, 0F, -3.725F, 0F, -2.324F, -0.025F, 0F, -2.324F, 0F, -2.4F, 0F, -4.05F, -2.4F, 0F, -4.05F, -2.4F, -2.324F, 0F, -2.4F, -2.324F); // Grip
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(-0.662F, -1.375F, -0.338F, 1, 4, 3, 0F, -0.387F, 0F, -0.123F, -0.438F, 0F, 0F, -0.438F, 0F, -2.324F, -0.387F, 0F, -2.447F, 0F, -3.125F, -0.123F, -0.826F, -3.125F, 0F, -0.826F, -3.125F, -2.324F, 0F, -3.125F, -2.447F); // Grip
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(0.45F, -1.375F, -0.338F, 1, 4, 3, 0F, -0.4F, 0F, 0F, -0.425F, 0F, -0.123F, -0.425F, 0F, -2.447F, -0.4F, 0F, -2.324F, 0F, -3.125F, 0F, -0.825F, -3.125F, -0.123F, -0.825F, -3.125F, -2.447F, 0F, -3.125F, -2.324F); // Grip
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(-0.488F, -1.375F, -0.338F, 4, 4, 3, 0F, -0.388F, 0F, 0F, -2.662F, 0F, 0F, -2.662F, 0F, -2.324F, -0.388F, 0F, -2.324F, 0F, -3.125F, 0F, -3.062F, -3.125F, 0F, -3.062F, -3.125F, -2.324F, 0F, -3.125F, -2.324F); // Grip
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(-1.075F, -0.5F, -0.338F, 1, 4, 3, 0F, -0.413F, 0F, -0.123F, -0.413F, 0F, 0F, -0.413F, 0F, -2.324F, -0.413F, 0F, -2.447F, 0F, -3.25F, -0.123F, -0.825F, -3.25F, 0F, -0.825F, -3.25F, -2.324F, 0F, -3.25F, -2.447F); // Grip
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(0.038F, -0.5F, -0.338F, 1, 4, 3, 0F, -0.412F, 0F, 0F, -0.413F, 0F, -0.123F, -0.413F, 0F, -2.447F, -0.412F, 0F, -2.324F, 0F, -3.25F, 0F, -0.826F, -3.25F, -0.123F, -0.826F, -3.25F, -2.447F, 0F, -3.25F, -2.324F); // Grip
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(-0.9F, -0.5F, -0.338F, 4, 4, 3, 0F, -0.412F, 0F, 0F, -2.65F, 0F, 0F, -2.65F, 0F, -2.324F, -0.412F, 0F, -2.324F, 0F, -3.25F, 0F, -3.062F, -3.25F, 0F, -3.062F, -3.25F, -2.324F, 0F, -3.25F, -2.324F); // Grip
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(-1.075F, 0.25F, -0.338F, 1, 2, 3, 0F, 0F, 0F, -0.123F, -0.825F, 0F, 0F, -0.825F, 0F, -2.324F, 0F, 0F, -2.447F, -0.013F, -1.625F, -0.123F, -0.813F, -1.625F, 0F, -0.813F, -1.625F, -2.324F, -0.013F, -1.625F, -2.447F); // Grip
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(0.038F, 0.25F, -0.338F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.826F, 0F, -0.123F, -0.826F, 0F, -2.447F, 0F, 0F, -2.324F, -0.037F, -1.625F, 0F, -0.788F, -1.625F, -0.123F, -0.788F, -1.625F, -2.447F, -0.037F, -1.625F, -2.324F); // Grip
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(-0.9F, 0.25F, -0.338F, 4, 2, 3, 0F, 0F, 0F, 0F, -3.062F, 0F, 0F, -3.062F, 0F, -2.324F, 0F, 0F, -2.324F, -0.012F, -1.625F, 0F, -3.025F, -1.625F, 0F, -3.025F, -1.625F, -2.324F, -0.012F, -1.625F, -2.324F); // Grip
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(-1.062F, 0.625F, -0.338F, 1, 3, 3, 0F, 0F, 0F, -0.123F, -0.826F, 0F, 0F, -0.826F, 0F, -2.324F, 0F, 0F, -2.447F, -0.412F, -2.65F, -0.123F, -0.413F, -2.65F, 0F, -0.413F, -2.65F, -2.324F, -0.412F, -2.65F, -2.447F); // Grip
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(0.075F, 0.625F, -0.338F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.825F, 0F, -0.123F, -0.825F, 0F, -2.447F, 0F, 0F, -2.324F, -0.013F, -1.65F, 0F, -0.813F, -1.65F, -0.123F, -0.813F, -1.65F, -2.447F, -0.013F, -1.65F, -2.324F); // Grip
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(-0.888F, 0.625F, -0.338F, 4, 3, 3, 0F, 0F, 0F, 0F, -3.037F, 0F, 0F, -3.037F, 0F, -2.324F, 0F, 0F, -2.324F, -0.413F, -2.65F, 0F, -3.024F, -2.65F, 0F, -3.024F, -2.65F, -2.324F, -0.413F, -2.65F, -2.324F); // Grip
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(-0.65F, 0.975F, -0.338F, 1, 3, 3, 0F, 0F, 0F, -0.123F, -0.825F, 0F, 0F, -0.825F, 0F, -2.324F, 0F, 0F, -2.447F, -0.488F, -2.617F, -0.123F, -0.338F, -2.617F, 0F, -0.338F, -2.617F, -2.324F, -0.488F, -2.617F, -2.447F); // Grip
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(-0.038F, 0.975F, -0.338F, 1, 2, 3, 0F, -0.126F, 0F, 0F, -0.7F, 0F, -0.123F, -0.7F, 0F, -2.447F, -0.126F, 0F, -2.324F, 0F, -1.637F, 0F, -0.824F, -1.637F, -0.123F, -0.824F, -1.637F, -2.447F, 0F, -1.637F, -2.324F); // Grip
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(-0.475F, 0.975F, -0.338F, 3, 3, 3, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -2.324F, 0F, 0F, -2.324F, -0.487F, -2.59F, 0F, -2.563F, -2.59F, 0F, -2.563F, -2.59F, -2.324F, -0.487F, -2.59F, -2.324F); // Grip
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(-0.112F, -1.962F, -0.412F, 4, 3, 4, 0F, -0.012F, 0F, 0F, -3.713F, 0F, 0F, -3.713F, 0F, -3.176F, -0.012F, 0F, -3.176F, 0F, -2.713F, 0F, -3.2F, -2.713F, 0F, -3.2F, -2.713F, -3.176F, 0F, -2.713F, -3.176F); // Grip panel
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(-0.162F, -1.675F, -0.412F, 4, 2, 4, 0F, -0.05F, 0F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -3.176F, -0.05F, 0F, -3.176F, 0F, -1.675F, 0F, -3.188F, -1.675F, 0F, -3.188F, -1.675F, -3.176F, 0F, -1.675F, -3.176F); // Grip panel
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(-0.8F, -1.35F, -0.412F, 4, 7, 4, 0F, -0.638F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -3.176F, -0.638F, 0F, -3.176F, 0F, -5.5F, 0F, -3.112F, -5.5F, 0F, -3.112F, -5.5F, -3.176F, 0F, -5.5F, -3.176F); // Grip panel
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(-0.8F, 0.15F, -0.412F, 4, 3, 4, 0F, 0F, 0F, 0F, -3.112F, 0F, 0F, -3.112F, 0F, -3.176F, 0F, 0F, -3.176F, -0.462F, -2.562F, 0F, -3.288F, -2.562F, 0F, -3.288F, -2.562F, -3.176F, -0.462F, -2.562F, -3.176F); // Grip panel
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(-1.512F, -2.5F, -0.412F, 3, 1, 4, 0F, -0.153F, 0F, 0F, -2.629F, 0F, 0F, -2.629F, 0F, -3.176F, -0.153F, 0F, -3.176F, 0F, -0.846F, 0F, -2.476F, -0.846F, 0F, -2.476F, -0.846F, -3.176F, 0F, -0.846F, -3.176F); // Sling stud
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		gunModel[209].addShapeBox(-1.512F, -2.346F, -0.412F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -3.176F, 0F, 0F, -3.176F, 0F, -0.783F, 0F, -2.476F, -0.783F, 0F, -2.476F, -0.783F, -3.176F, 0F, -0.783F, -3.176F); // Sling stud
		gunModel[209].setRotationPoint(0F, 0F, 0F);

		gunModel[210].addShapeBox(-1.512F, -2.129F, -0.412F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -3.176F, 0F, 0F, -3.176F, -0.153F, -0.846F, 0F, -2.629F, -0.846F, 0F, -2.629F, -0.846F, -3.176F, -0.153F, -0.846F, -3.176F); // Sling stud
		gunModel[210].setRotationPoint(0F, 0F, 0F);

		gunModel[211].addShapeBox(-1.5F, -2.6F, -0.275F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -1.675F, 0F, -2.425F, -1.65F, 0F, -2.425F, -1.65F, -2.45F, 0F, -1.675F, -2.45F); // Stud mount
		gunModel[211].setRotationPoint(0F, 0F, 0F);

		gunModel[212].addShapeBox(-0.225F, -2.438F, -0.388F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.823F, 0F, 0F, -0.823F, 0F, -3.224F, -0.073F, 0F, -3.224F, 0F, -0.926F, 0F, -0.75F, -0.926F, 0F, -0.75F, -0.926F, -3.224F, 0F, -0.926F, -3.224F); // Screw
		gunModel[212].setRotationPoint(0F, 0F, 0F);

		gunModel[213].addShapeBox(-0.225F, -2.364F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.897F, 0F, -0.75F, -0.897F, 0F, -0.75F, -0.897F, -3.224F, 0F, -0.897F, -3.224F); // Screw
		gunModel[213].setRotationPoint(0F, 0F, 0F);

		gunModel[214].addShapeBox(-0.225F, -2.261F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.073F, -0.927F, 0F, -0.823F, -0.927F, 0F, -0.823F, -0.927F, -3.224F, -0.073F, -0.927F, -3.224F); // Screw
		gunModel[214].setRotationPoint(0F, 0F, 0F);

		gunModel[215].addShapeBox(0.788F, -2.438F, -0.388F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.824F, 0F, 0F, -0.824F, 0F, -3.224F, -0.073F, 0F, -3.224F, 0F, -0.926F, 0F, -0.75F, -0.926F, 0F, -0.75F, -0.926F, -3.224F, 0F, -0.926F, -3.224F); // Screw
		gunModel[215].setRotationPoint(0F, 0F, 0F);

		gunModel[216].addShapeBox(0.788F, -2.364F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.897F, 0F, -0.75F, -0.897F, 0F, -0.75F, -0.897F, -3.224F, 0F, -0.897F, -3.224F); // Screw
		gunModel[216].setRotationPoint(0F, 0F, 0F);

		gunModel[217].addShapeBox(0.788F, -2.261F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.073F, -0.927F, 0F, -0.824F, -0.927F, 0F, -0.824F, -0.927F, -3.224F, -0.073F, -0.927F, -3.224F); // Screw
		gunModel[217].setRotationPoint(0F, 0F, 0F);

		gunModel[218].addShapeBox(-1.038F, 0.25F, -0.388F, 1, 1, 4, 0F, -0.074F, 0F, 0F, -0.823F, 0F, 0F, -0.823F, 0F, -3.224F, -0.074F, 0F, -3.224F, 0F, -0.927F, 0F, -0.75F, -0.927F, 0F, -0.75F, -0.927F, -3.224F, 0F, -0.927F, -3.224F); // Screw
		gunModel[218].setRotationPoint(0F, 0F, 0F);

		gunModel[219].addShapeBox(-1.038F, 0.323F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.896F, 0F, -0.75F, -0.896F, 0F, -0.75F, -0.896F, -3.224F, 0F, -0.896F, -3.224F); // Screw
		gunModel[219].setRotationPoint(0F, 0F, 0F);

		gunModel[220].addShapeBox(-1.038F, 0.427F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.074F, -0.927F, 0F, -0.823F, -0.927F, 0F, -0.823F, -0.927F, -3.224F, -0.074F, -0.927F, -3.224F); // Screw
		gunModel[220].setRotationPoint(0F, 0F, 0F);

		gunModel[221].addShapeBox(-0.212F, 0.912F, -0.388F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.824F, 0F, 0F, -0.824F, 0F, -3.224F, -0.073F, 0F, -3.224F, 0F, -0.926F, 0F, -0.75F, -0.926F, 0F, -0.75F, -0.926F, -3.224F, 0F, -0.926F, -3.224F); // Screw
		gunModel[221].setRotationPoint(0F, 0F, 0F);

		gunModel[222].addShapeBox(-0.212F, 0.986F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.897F, 0F, -0.75F, -0.897F, 0F, -0.75F, -0.897F, -3.224F, 0F, -0.897F, -3.224F); // Screw
		gunModel[222].setRotationPoint(0F, 0F, 0F);

		gunModel[223].addShapeBox(-0.212F, 1.089F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.073F, -0.927F, 0F, -0.824F, -0.927F, 0F, -0.824F, -0.927F, -3.224F, -0.073F, -0.927F, -3.224F); // Screw
		gunModel[223].setRotationPoint(0F, 0F, 0F);

		gunModel[224].addShapeBox(1.367F, -2.643F, -0.112F, 2, 2, 1, 0F, -0.103F, 0F, 0F, -1.637F, -0.086F, 0F, -1.637F, -0.086F, -0.776F, -0.103F, 0F, -0.776F, 0F, -1.594F, 0F, -1.784F, -1.57F, 0F, -1.784F, -1.57F, -0.776F, 0F, -1.594F, -0.776F); // Trigger
		gunModel[224].setRotationPoint(0F, 0F, 0F);

		gunModel[225].addShapeBox(1.367F, -2.237F, -0.112F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.784F, -0.024F, 0F, -0.784F, -0.024F, -0.776F, 0F, 0F, -0.776F, -0.074F, -1.632F, 0F, -0.758F, -1.694F, 0F, -0.758F, -1.694F, -0.776F, -0.074F, -1.632F, -0.776F); // Trigger
		gunModel[225].setRotationPoint(0F, 0F, 0F);

		gunModel[226].addShapeBox(1.441F, -1.931F, -0.112F, 1, 2, 1, 0F, 0F, -0.062F, 0F, -0.832F, 0F, 0F, -0.832F, 0F, -0.776F, 0F, -0.062F, -0.776F, -0.177F, -1.759F, 0F, -0.734F, -1.829F, 0F, -0.734F, -1.829F, -0.776F, -0.177F, -1.759F, -0.776F); // Trigger
		gunModel[226].setRotationPoint(0F, 0F, 0F);

		gunModel[227].addShapeBox(2.618F, -2.696F, -0.175F, 1, 3, 2, 0F, -0.147F, 0F, 0F, -0.683F, -0.042F, 0F, -0.683F, -0.042F, -1.65F, -0.147F, 0F, -1.65F, 0F, -2.411F, 0F, -0.836F, -2.347F, 0F, -0.836F, -2.347F, -1.65F, 0F, -2.411F, -1.65F); // Trigger guard
		gunModel[227].setRotationPoint(0F, 0F, 0F);

		gunModel[228].addShapeBox(2.384F, -2.107F, -0.175F, 1, 3, 2, 0F, -0.234F, 0F, 0F, -0.602F, -0.064F, 0F, -0.602F, -0.064F, -1.65F, -0.234F, 0F, -1.65F, 0F, -2.604F, 0F, -0.868F, -2.482F, 0F, -0.868F, -2.482F, -1.65F, 0F, -2.604F, -1.65F); // Trigger guard
		gunModel[228].setRotationPoint(0F, 0F, 0F);

		gunModel[229].addShapeBox(2.042F, -1.711F, -0.175F, 1, 2, 2, 0F, -0.342F, 0F, 0F, -0.526F, -0.122F, 0F, -0.526F, -0.122F, -1.65F, -0.342F, 0F, -1.65F, 0F, -1.78F, 0F, -0.934F, -1.598F, 0F, -0.934F, -1.598F, -1.65F, 0F, -1.78F, -1.65F); // Trigger guard
		gunModel[229].setRotationPoint(0F, 0F, 0F);

		gunModel[230].addShapeBox(1.535F, -1.491F, -0.175F, 3, 1, 2, 0F, -0.03F, -0.063F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -1.65F, -0.03F, -0.063F, -1.65F, 0F, -0.731F, 0F, -2.427F, -0.818F, 0F, -2.427F, -0.818F, -1.65F, 0F, -0.731F, -1.65F); // Trigger guard
		gunModel[230].setRotationPoint(0F, 0F, 0F);

		gunModel[231].addShapeBox(1.011F, -1.686F, -0.175F, 3, 2, 2, 0F, -0.128F, 0F, 0F, -2.446F, -0.258F, 0F, -2.446F, -0.258F, -1.65F, -0.128F, 0F, -1.65F, 0F, -1.728F, 0F, -2.476F, -1.536F, 0F, -2.476F, -1.536F, -1.65F, 0F, -1.728F, -1.65F); // Trigger guard
		gunModel[231].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[3];
		ammoModel[0] = new ModelRendererTurbo(this, 160, 17, textureX, textureY); // Power cell
		ammoModel[1] = new ModelRendererTurbo(this, 170, 11, textureX, textureY); // Power cell
		ammoModel[2] = new ModelRendererTurbo(this, 162, 42, textureX, textureY); // Power cell

		ammoModel[0].addShapeBox(2.85F, -3.65F, -1.075F, 8, 1, 3, 0F, 0F, 0F, -0.09F, -6.225F, 0F, -0.09F, -6.225F, 0F, -2.553F, 0F, 0F, -2.553F, 0F, -0.888F, 0F, -6.225F, -0.888F, 0F, -6.225F, -0.888F, -2.463F, 0F, -0.888F, -2.463F); // Power cell
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(2.85F, -3.538F, -1.075F, 8, 3, 3, 0F, 0F, 0F, 0F, -6.225F, 0F, 0F, -6.225F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -2.324F, 0F, -6.225F, -2.324F, 0F, -6.225F, -2.324F, -2.463F, 0F, -2.324F, -2.463F); // Power cell
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(2.85F, -2.862F, -1.075F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.225F, 0F, 0F, -6.225F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -0.888F, -0.09F, -6.225F, -0.888F, -0.09F, -6.225F, -0.888F, -2.553F, 0F, -0.888F, -2.553F); // Power cell
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(14.425F / 16F, 3.65F / 16F, 0F);

		barrelAttachPoint = new Vector3f(14.425F / 16F, 3.65F / 16F, 0F);
		scopeAttachPoint = new Vector3f(0.75F / 16F, 4.562F / 16F, 0F);
		gripAttachPoint = new Vector3f(6.375F / 16F, 2.125F / 16F, 0F);
		stockAttachPoint = new Vector3f(-2.962F / 16F, 3.188F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
