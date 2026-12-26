// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DC15S

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDC15S extends ModelGun //Same as Filename
{
	int textureX = 192;
	int textureY = 192;

	public ModelDC15S() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[209];
		gunModel[0] = new ModelRendererTurbo(this, 180, 0, textureX, textureY); // Receiver
		gunModel[1] = new ModelRendererTurbo(this, 142, 59, textureX, textureY); // Receiver
		gunModel[2] = new ModelRendererTurbo(this, 26, 64, textureX, textureY); // Receiver
		gunModel[3] = new ModelRendererTurbo(this, 14, 60, textureX, textureY); // Receiver
		gunModel[4] = new ModelRendererTurbo(this, 176, 36, textureX, textureY); // Receiver
		gunModel[5] = new ModelRendererTurbo(this, 110, 64, textureX, textureY); // Receiver
		gunModel[6] = new ModelRendererTurbo(this, 114, 53, textureX, textureY); // Receiver
		gunModel[7] = new ModelRendererTurbo(this, 168, 47, textureX, textureY); // Receiver
		gunModel[8] = new ModelRendererTurbo(this, 72, 56, textureX, textureY); // Receiver
		gunModel[9] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Receiver
		gunModel[10] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Receiver
		gunModel[11] = new ModelRendererTurbo(this, 120, 0, textureX, textureY); // Receiver
		gunModel[12] = new ModelRendererTurbo(this, 158, 52, textureX, textureY); // Top cover
		gunModel[13] = new ModelRendererTurbo(this, 86, 48, textureX, textureY); // Top cover
		gunModel[14] = new ModelRendererTurbo(this, 154, 64, textureX, textureY); // Top cover
		gunModel[15] = new ModelRendererTurbo(this, 118, 6, textureX, textureY); // Top cover
		gunModel[16] = new ModelRendererTurbo(this, 60, 6, textureX, textureY); // Top cover
		gunModel[17] = new ModelRendererTurbo(this, 0, 11, textureX, textureY); // Top cover
		gunModel[18] = new ModelRendererTurbo(this, 62, 57, textureX, textureY); // Top cover
		gunModel[19] = new ModelRendererTurbo(this, 0, 71, textureX, textureY); // Top cover
		gunModel[20] = new ModelRendererTurbo(this, 10, 73, textureX, textureY); // Top cover
		gunModel[21] = new ModelRendererTurbo(this, 134, 39, textureX, textureY); // Front block
		gunModel[22] = new ModelRendererTurbo(this, 158, 36, textureX, textureY); // Front block
		gunModel[23] = new ModelRendererTurbo(this, 0, 40, textureX, textureY); // Front block
		gunModel[24] = new ModelRendererTurbo(this, 48, 57, textureX, textureY); // Screw
		gunModel[25] = new ModelRendererTurbo(this, 28, 58, textureX, textureY); // Screw
		gunModel[26] = new ModelRendererTurbo(this, 128, 58, textureX, textureY); // Screw
		gunModel[27] = new ModelRendererTurbo(this, 20, 73, textureX, textureY); // Lower frame
		gunModel[28] = new ModelRendererTurbo(this, 30, 73, textureX, textureY); // Lower frame
		gunModel[29] = new ModelRendererTurbo(this, 40, 73, textureX, textureY); // Lower frame
		gunModel[30] = new ModelRendererTurbo(this, 118, 11, textureX, textureY); // Lower frame
		gunModel[31] = new ModelRendererTurbo(this, 58, 12, textureX, textureY); // Lower frame
		gunModel[32] = new ModelRendererTurbo(this, 0, 16, textureX, textureY); // Lower frame
		gunModel[33] = new ModelRendererTurbo(this, 58, 41, textureX, textureY); // Lower frame
		gunModel[34] = new ModelRendererTurbo(this, 134, 45, textureX, textureY); // Lower frame
		gunModel[35] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Lower frame
		gunModel[36] = new ModelRendererTurbo(this, 80, 36, textureX, textureY); // Cell latch
		gunModel[37] = new ModelRendererTurbo(this, 24, 70, textureX, textureY); // Cell latch
		gunModel[38] = new ModelRendererTurbo(this, 36, 70, textureX, textureY); // Cell latch
		gunModel[39] = new ModelRendererTurbo(this, 110, 12, textureX, textureY); // Front sight
		gunModel[40] = new ModelRendererTurbo(this, 42, 58, textureX, textureY); // Front sight
		gunModel[41] = new ModelRendererTurbo(this, 166, 64, textureX, textureY); // Sight ear
		gunModel[42] = new ModelRendererTurbo(this, 166, 64, textureX, textureY); // Sight ear
		gunModel[43] = new ModelRendererTurbo(this, 46, 21, textureX, textureY); // Rear sight
		gunModel[44] = new ModelRendererTurbo(this, 46, 21, textureX, textureY); // Rear sight
		gunModel[45] = new ModelRendererTurbo(this, 86, 60, textureX, textureY); // Barrel collar
		gunModel[46] = new ModelRendererTurbo(this, 72, 48, textureX, textureY); // Barrel collar
		gunModel[47] = new ModelRendererTurbo(this, 130, 50, textureX, textureY); // Barrel collar
		gunModel[48] = new ModelRendererTurbo(this, 0, 51, textureX, textureY); // Barrel collar
		gunModel[49] = new ModelRendererTurbo(this, 98, 60, textureX, textureY); // Barrel collar
		gunModel[50] = new ModelRendererTurbo(this, 144, 21, textureX, textureY); // Barrel
		gunModel[51] = new ModelRendererTurbo(this, 52, 17, textureX, textureY); // Barrel
		gunModel[52] = new ModelRendererTurbo(this, 0, 21, textureX, textureY); // Barrel
		gunModel[53] = new ModelRendererTurbo(this, 98, 21, textureX, textureY); // Barrel
		gunModel[54] = new ModelRendererTurbo(this, 46, 24, textureX, textureY); // Barrel
		gunModel[55] = new ModelRendererTurbo(this, 144, 27, textureX, textureY); // Rib
		gunModel[56] = new ModelRendererTurbo(this, 0, 28, textureX, textureY); // Rib
		gunModel[57] = new ModelRendererTurbo(this, 90, 28, textureX, textureY); // Rib
		gunModel[58] = new ModelRendererTurbo(this, 126, 29, textureX, textureY); // Rib
		gunModel[59] = new ModelRendererTurbo(this, 0, 30, textureX, textureY); // Rib
		gunModel[60] = new ModelRendererTurbo(this, 36, 30, textureX, textureY); // Rib
		gunModel[61] = new ModelRendererTurbo(this, 0, 30, textureX, textureY); // Rib
		gunModel[62] = new ModelRendererTurbo(this, 126, 29, textureX, textureY); // Rib
		gunModel[63] = new ModelRendererTurbo(this, 90, 28, textureX, textureY); // Rib
		gunModel[64] = new ModelRendererTurbo(this, 0, 28, textureX, textureY); // Rib
		gunModel[65] = new ModelRendererTurbo(this, 152, 39, textureX, textureY); // Lever
		gunModel[66] = new ModelRendererTurbo(this, 188, 21, textureX, textureY); // Lever
		gunModel[67] = new ModelRendererTurbo(this, 158, 31, textureX, textureY); // Lever
		gunModel[68] = new ModelRendererTurbo(this, 104, 78, textureX, textureY); // Lever
		gunModel[69] = new ModelRendererTurbo(this, 42, 28, textureX, textureY); // Lever pin
		gunModel[70] = new ModelRendererTurbo(this, 152, 44, textureX, textureY); // Lever pin
		gunModel[71] = new ModelRendererTurbo(this, 42, 28, textureX, textureY); // Lever pin
		gunModel[72] = new ModelRendererTurbo(this, 134, 64, textureX, textureY); // Lever arm
		gunModel[73] = new ModelRendererTurbo(this, 180, 27, textureX, textureY); // Orange button
		gunModel[74] = new ModelRendererTurbo(this, 186, 27, textureX, textureY); // Orange button
		gunModel[75] = new ModelRendererTurbo(this, 180, 27, textureX, textureY); // Orange button
		gunModel[76] = new ModelRendererTurbo(this, 34, 51, textureX, textureY); // Muzzle ring
		gunModel[77] = new ModelRendererTurbo(this, 40, 37, textureX, textureY); // Muzzle ring
		gunModel[78] = new ModelRendererTurbo(this, 20, 38, textureX, textureY); // Muzzle ring
		gunModel[79] = new ModelRendererTurbo(this, 80, 39, textureX, textureY); // Muzzle ring
		gunModel[80] = new ModelRendererTurbo(this, 144, 52, textureX, textureY); // Muzzle ring
		gunModel[81] = new ModelRendererTurbo(this, 98, 39, textureX, textureY); // Muzzle
		gunModel[82] = new ModelRendererTurbo(this, 118, 31, textureX, textureY); // Muzzle
		gunModel[83] = new ModelRendererTurbo(this, 138, 31, textureX, textureY); // Muzzle
		gunModel[84] = new ModelRendererTurbo(this, 0, 32, textureX, textureY); // Muzzle
		gunModel[85] = new ModelRendererTurbo(this, 116, 39, textureX, textureY); // Muzzle
		gunModel[86] = new ModelRendererTurbo(this, 90, 24, textureX, textureY); // Muzzle
		gunModel[87] = new ModelRendererTurbo(this, 70, 74, textureX, textureY); // Muzzle
		gunModel[88] = new ModelRendererTurbo(this, 24, 83, textureX, textureY); // Muzzle
		gunModel[89] = new ModelRendererTurbo(this, 32, 83, textureX, textureY); // Muzzle
		gunModel[90] = new ModelRendererTurbo(this, 40, 83, textureX, textureY); // Muzzle
		gunModel[91] = new ModelRendererTurbo(this, 66, 83, textureX, textureY); // Muzzle
		gunModel[92] = new ModelRendererTurbo(this, 120, 84, textureX, textureY); // Muzzle
		gunModel[93] = new ModelRendererTurbo(this, 146, 84, textureX, textureY); // Muzzle
		gunModel[94] = new ModelRendererTurbo(this, 154, 84, textureX, textureY); // Muzzle
		gunModel[95] = new ModelRendererTurbo(this, 162, 84, textureX, textureY); // Muzzle
		gunModel[96] = new ModelRendererTurbo(this, 48, 85, textureX, textureY); // Muzzle
		gunModel[97] = new ModelRendererTurbo(this, 56, 85, textureX, textureY); // Muzzle
		gunModel[98] = new ModelRendererTurbo(this, 74, 85, textureX, textureY); // Bore
		gunModel[99] = new ModelRendererTurbo(this, 50, 74, textureX, textureY); // Bore
		gunModel[100] = new ModelRendererTurbo(this, 60, 74, textureX, textureY); // Bore
		gunModel[101] = new ModelRendererTurbo(this, 140, 74, textureX, textureY); // Bore
		gunModel[102] = new ModelRendererTurbo(this, 82, 85, textureX, textureY); // Bore
		gunModel[103] = new ModelRendererTurbo(this, 78, 69, textureX, textureY); // Emitter
		gunModel[104] = new ModelRendererTurbo(this, 128, 85, textureX, textureY); // Emitter
		gunModel[105] = new ModelRendererTurbo(this, 136, 85, textureX, textureY); // Emitter
		gunModel[106] = new ModelRendererTurbo(this, 40, 32, textureX, textureY); // Muzzle foot
		gunModel[107] = new ModelRendererTurbo(this, 20, 32, textureX, textureY); // Muzzle foot
		gunModel[108] = new ModelRendererTurbo(this, 96, 34, textureX, textureY); // Muzzle foot
		gunModel[109] = new ModelRendererTurbo(this, 92, 36, textureX, textureY); // Cable loop
		gunModel[110] = new ModelRendererTurbo(this, 76, 41, textureX, textureY); // Cable loop
		gunModel[111] = new ModelRendererTurbo(this, 76, 44, textureX, textureY); // Cable loop
		gunModel[112] = new ModelRendererTurbo(this, 36, 28, textureX, textureY); // Cable loop
		gunModel[113] = new ModelRendererTurbo(this, 130, 46, textureX, textureY); // Cable loop
		gunModel[114] = new ModelRendererTurbo(this, 34, 47, textureX, textureY); // Cable loop
		gunModel[115] = new ModelRendererTurbo(this, 154, 59, textureX, textureY); // Cable loop
		gunModel[116] = new ModelRendererTurbo(this, 72, 46, textureX, textureY); // Cable socket
		gunModel[117] = new ModelRendererTurbo(this, 72, 46, textureX, textureY); // Cable socket
		gunModel[118] = new ModelRendererTurbo(this, 90, 85, textureX, textureY); // Stock hinge
		gunModel[119] = new ModelRendererTurbo(this, 184, 63, textureX, textureY); // Stock hinge
		gunModel[120] = new ModelRendererTurbo(this, 98, 85, textureX, textureY); // Stock hinge
		gunModel[121] = new ModelRendererTurbo(this, 98, 17, textureX, textureY); // Stock hinge
		gunModel[122] = new ModelRendererTurbo(this, 62, 62, textureX, textureY); // Stock hinge
		gunModel[123] = new ModelRendererTurbo(this, 60, 32, textureX, textureY); // Stock hinge
		gunModel[124] = new ModelRendererTurbo(this, 146, 79, textureX, textureY); // Stock hinge
		gunModel[125] = new ModelRendererTurbo(this, 182, 47, textureX, textureY); // Stock hinge
		gunModel[126] = new ModelRendererTurbo(this, 106, 85, textureX, textureY); // Stock hinge
		gunModel[127] = new ModelRendererTurbo(this, 86, 67, textureX, textureY); // Screw
		gunModel[128] = new ModelRendererTurbo(this, 98, 67, textureX, textureY); // Screw
		gunModel[129] = new ModelRendererTurbo(this, 134, 67, textureX, textureY); // Screw
		gunModel[130] = new ModelRendererTurbo(this, 186, 82, textureX, textureY); // Folded stock
		gunModel[131] = new ModelRendererTurbo(this, 110, 16, textureX, textureY); // Folded stock
		gunModel[132] = new ModelRendererTurbo(this, 114, 85, textureX, textureY); // Folded stock
		gunModel[133] = new ModelRendererTurbo(this, 0, 87, textureX, textureY); // Folded stock
		gunModel[134] = new ModelRendererTurbo(this, 38, 46, textureX, textureY); // Folded stock
		gunModel[135] = new ModelRendererTurbo(this, 24, 87, textureX, textureY); // Folded stock
		gunModel[136] = new ModelRendererTurbo(this, 150, 74, textureX, textureY); // Shoulder plate
		gunModel[137] = new ModelRendererTurbo(this, 74, 62, textureX, textureY); // Shoulder plate
		gunModel[138] = new ModelRendererTurbo(this, 78, 72, textureX, textureY); // Shoulder plate
		gunModel[139] = new ModelRendererTurbo(this, 120, 70, textureX, textureY); // Shoulder plate
		gunModel[140] = new ModelRendererTurbo(this, 162, 29, textureX, textureY); // Shoulder plate
		gunModel[141] = new ModelRendererTurbo(this, 110, 70, textureX, textureY); // Shoulder plate
		gunModel[142] = new ModelRendererTurbo(this, 170, 70, textureX, textureY); // Shoulder plate
		gunModel[143] = new ModelRendererTurbo(this, 14, 53, textureX, textureY); // Shoulder plate
		gunModel[144] = new ModelRendererTurbo(this, 180, 70, textureX, textureY); // Shoulder plate
		gunModel[145] = new ModelRendererTurbo(this, 88, 72, textureX, textureY); // Shoulder plate
		gunModel[146] = new ModelRendererTurbo(this, 42, 63, textureX, textureY); // Shoulder plate
		gunModel[147] = new ModelRendererTurbo(this, 12, 68, textureX, textureY); // Shoulder plate
		gunModel[148] = new ModelRendererTurbo(this, 98, 72, textureX, textureY); // Shoulder plate
		gunModel[149] = new ModelRendererTurbo(this, 172, 63, textureX, textureY); // Shoulder plate
		gunModel[150] = new ModelRendererTurbo(this, 54, 69, textureX, textureY); // Shoulder plate
		gunModel[151] = new ModelRendererTurbo(this, 130, 72, textureX, textureY); // Shoulder plate
		gunModel[152] = new ModelRendererTurbo(this, 0, 64, textureX, textureY); // Shoulder plate
		gunModel[153] = new ModelRendererTurbo(this, 160, 74, textureX, textureY); // Shoulder plate
		gunModel[154] = new ModelRendererTurbo(this, 66, 69, textureX, textureY); // Orange button
		gunModel[155] = new ModelRendererTurbo(this, 146, 69, textureX, textureY); // Orange button
		gunModel[156] = new ModelRendererTurbo(this, 66, 69, textureX, textureY); // Orange button
		gunModel[157] = new ModelRendererTurbo(this, 154, 79, textureX, textureY); // Grip
		gunModel[158] = new ModelRendererTurbo(this, 48, 51, textureX, textureY); // Grip
		gunModel[159] = new ModelRendererTurbo(this, 72, 30, textureX, textureY); // Grip
		gunModel[160] = new ModelRendererTurbo(this, 162, 79, textureX, textureY); // Grip
		gunModel[161] = new ModelRendererTurbo(this, 0, 82, textureX, textureY); // Grip
		gunModel[162] = new ModelRendererTurbo(this, 60, 36, textureX, textureY); // Grip
		gunModel[163] = new ModelRendererTurbo(this, 54, 63, textureX, textureY); // Grip
		gunModel[164] = new ModelRendererTurbo(this, 50, 79, textureX, textureY); // Grip
		gunModel[165] = new ModelRendererTurbo(this, 152, 46, textureX, textureY); // Grip
		gunModel[166] = new ModelRendererTurbo(this, 80, 78, textureX, textureY); // Grip
		gunModel[167] = new ModelRendererTurbo(this, 88, 78, textureX, textureY); // Grip
		gunModel[168] = new ModelRendererTurbo(this, 86, 53, textureX, textureY); // Grip
		gunModel[169] = new ModelRendererTurbo(this, 96, 78, textureX, textureY); // Grip
		gunModel[170] = new ModelRendererTurbo(this, 130, 78, textureX, textureY); // Grip
		gunModel[171] = new ModelRendererTurbo(this, 100, 53, textureX, textureY); // Grip
		gunModel[172] = new ModelRendererTurbo(this, 170, 82, textureX, textureY); // Grip
		gunModel[173] = new ModelRendererTurbo(this, 178, 82, textureX, textureY); // Grip
		gunModel[174] = new ModelRendererTurbo(this, 176, 6, textureX, textureY); // Grip
		gunModel[175] = new ModelRendererTurbo(this, 58, 79, textureX, textureY); // Grip
		gunModel[176] = new ModelRendererTurbo(this, 8, 83, textureX, textureY); // Grip
		gunModel[177] = new ModelRendererTurbo(this, 158, 58, textureX, textureY); // Grip
		gunModel[178] = new ModelRendererTurbo(this, 138, 79, textureX, textureY); // Grip
		gunModel[179] = new ModelRendererTurbo(this, 16, 83, textureX, textureY); // Grip
		gunModel[180] = new ModelRendererTurbo(this, 122, 64, textureX, textureY); // Grip
		gunModel[181] = new ModelRendererTurbo(this, 98, 46, textureX, textureY); // Grip panel
		gunModel[182] = new ModelRendererTurbo(this, 18, 47, textureX, textureY); // Grip panel
		gunModel[183] = new ModelRendererTurbo(this, 56, 46, textureX, textureY); // Grip panel
		gunModel[184] = new ModelRendererTurbo(this, 114, 46, textureX, textureY); // Grip panel
		gunModel[185] = new ModelRendererTurbo(this, 172, 58, textureX, textureY); // Sling stud
		gunModel[186] = new ModelRendererTurbo(this, 0, 59, textureX, textureY); // Sling stud
		gunModel[187] = new ModelRendererTurbo(this, 114, 59, textureX, textureY); // Sling stud
		gunModel[188] = new ModelRendererTurbo(this, 158, 69, textureX, textureY); // Stud mount
		gunModel[189] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Screw
		gunModel[190] = new ModelRendererTurbo(this, 170, 77, textureX, textureY); // Screw
		gunModel[191] = new ModelRendererTurbo(this, 180, 77, textureX, textureY); // Screw
		gunModel[192] = new ModelRendererTurbo(this, 10, 78, textureX, textureY); // Screw
		gunModel[193] = new ModelRendererTurbo(this, 20, 78, textureX, textureY); // Screw
		gunModel[194] = new ModelRendererTurbo(this, 180, 77, textureX, textureY); // Screw
		gunModel[195] = new ModelRendererTurbo(this, 30, 78, textureX, textureY); // Screw
		gunModel[196] = new ModelRendererTurbo(this, 40, 78, textureX, textureY); // Screw
		gunModel[197] = new ModelRendererTurbo(this, 70, 78, textureX, textureY); // Screw
		gunModel[198] = new ModelRendererTurbo(this, 10, 78, textureX, textureY); // Screw
		gunModel[199] = new ModelRendererTurbo(this, 20, 78, textureX, textureY); // Screw
		gunModel[200] = new ModelRendererTurbo(this, 180, 77, textureX, textureY); // Screw
		gunModel[201] = new ModelRendererTurbo(this, 48, 70, textureX, textureY); // Trigger
		gunModel[202] = new ModelRendererTurbo(this, 110, 60, textureX, textureY); // Trigger
		gunModel[203] = new ModelRendererTurbo(this, 38, 64, textureX, textureY); // Trigger
		gunModel[204] = new ModelRendererTurbo(this, 28, 53, textureX, textureY); // Trigger guard
		gunModel[205] = new ModelRendererTurbo(this, 186, 57, textureX, textureY); // Trigger guard
		gunModel[206] = new ModelRendererTurbo(this, 30, 87, textureX, textureY); // Trigger guard
		gunModel[207] = new ModelRendererTurbo(this, 182, 54, textureX, textureY); // Trigger guard
		gunModel[208] = new ModelRendererTurbo(this, 182, 17, textureX, textureY); // Trigger guard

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

		gunModel[86].addShapeBox(10.375F, -4.4F, -0.201F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.5F, 0F, 0F, -1.5F, 0F, -1.598F, 0F, 0F, -1.598F, 0F, -1.7F, -0.08F, -1.5F, -1.7F, -0.08F, -1.5F, -1.7F, -1.678F, 0F, -1.7F, -1.678F); // Muzzle
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(10.375F, -4.4F, 0.121F, 2, 2, 2, 0F, 0F, 0F, -0.08F, -1.5F, 0F, -0.08F, -1.5F, -0.201F, -1.572F, 0F, -0.201F, -1.572F, 0F, -1.7F, 0F, -1.5F, -1.7F, 0F, -1.5F, -1.579F, -1.792F, 0F, -1.579F, -1.792F); // Muzzle
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(10.375F, -4.199F, 0.329F, 2, 2, 2, 0F, 0F, 0F, -0.22F, -1.5F, 0F, -0.22F, -1.5F, -0.348F, -1.579F, 0F, -0.348F, -1.579F, 0F, -1.78F, 0F, -1.5F, -1.78F, 0F, -1.5F, -1.572F, -1.879F, 0F, -1.572F, -1.879F); // Muzzle
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(10.375F, -3.851F, 0.45F, 2, 2, 2, 0F, 0F, 0F, -0.3F, -1.5F, 0F, -0.3F, -1.5F, -0.402F, -1.7F, 0F, -0.402F, -1.7F, 0F, -1.92F, 0F, -1.5F, -1.92F, 0F, -1.5F, -1.678F, -2F, 0F, -1.678F, -2F); // Muzzle
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(10.375F, -3.529F, 0.329F, 2, 2, 2, 0F, 0F, -0.08F, -0.421F, -1.5F, -0.08F, -0.421F, -1.5F, -0.428F, -1.78F, 0F, -0.428F, -1.78F, 0F, -2F, -0.121F, -1.5F, -2F, -0.121F, -1.5F, -1.792F, -2F, 0F, -1.792F, -2F); // Muzzle
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(10.375F, -3.321F, 0.121F, 2, 2, 2, 0F, 0F, -0.22F, -0.428F, -1.5F, -0.22F, -0.428F, -1.5F, -0.421F, -1.92F, 0F, -0.421F, -1.92F, 0F, -2F, -0.208F, -1.5F, -2F, -0.208F, -1.5F, -1.879F, -2F, 0F, -1.879F, -2F); // Muzzle
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(10.375F, -3.2F, -0.201F, 2, 2, 2, 0F, 0F, -0.3F, -0.402F, -1.5F, -0.3F, -0.402F, -1.5F, -0.3F, -2F, 0F, -0.3F, -2F, 0F, -2F, -0.322F, -1.5F, -2F, -0.322F, -1.5F, -2F, -1.92F, 0F, -2F, -1.92F); // Muzzle
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(10.375F, -3.321F, -0.549F, 2, 2, 2, 0F, 0F, -0.421F, -0.348F, -1.5F, -0.421F, -0.348F, -1.5F, -0.22F, -2F, 0F, -0.22F, -2F, 0F, -1.879F, -0.428F, -1.5F, -1.879F, -0.428F, -1.5F, -2F, -1.78F, 0F, -2F, -1.78F); // Muzzle
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(10.375F, -3.529F, -0.75F, 2, 2, 2, 0F, 0F, -0.428F, -0.201F, -1.5F, -0.428F, -0.201F, -1.5F, -0.08F, -2F, 0F, -0.08F, -2F, 0F, -1.792F, -0.421F, -1.5F, -1.792F, -0.421F, -1.5F, -2F, -1.7F, 0F, -2F, -1.7F); // Muzzle
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(10.375F, -3.851F, -0.75F, 2, 2, 2, 0F, 0F, -0.402F, 0F, -1.5F, -0.402F, 0F, -1.5F, 0F, -2F, 0F, 0F, -2F, 0F, -1.678F, -0.3F, -1.5F, -1.678F, -0.3F, -1.5F, -1.92F, -1.7F, 0F, -1.92F, -1.7F); // Muzzle
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(10.375F, -4.199F, -0.75F, 2, 2, 2, 0F, 0F, -0.348F, 0F, -1.5F, -0.348F, 0F, -1.5F, 0F, -1.799F, 0F, 0F, -1.799F, 0F, -1.572F, -0.3F, -1.5F, -1.572F, -0.3F, -1.5F, -1.78F, -1.579F, 0F, -1.78F, -1.579F); // Muzzle
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(10.375F, -4.4F, -0.549F, 2, 2, 2, 0F, 0F, -0.201F, 0F, -1.5F, -0.201F, 0F, -1.5F, 0F, -1.652F, 0F, 0F, -1.652F, 0F, -1.579F, -0.22F, -1.5F, -1.579F, -0.22F, -1.5F, -1.7F, -1.572F, 0F, -1.7F, -1.572F); // Muzzle
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(10.35F, -4.112F, -0.339F, 1, 1, 3, 0F, 0F, 0F, -0.215F, -0.962F, 0F, -0.215F, -0.962F, 0F, -2.537F, 0F, 0F, -2.537F, 0F, -0.877F, 0F, -0.962F, -0.877F, 0F, -0.962F, -0.877F, -2.322F, 0F, -0.877F, -2.322F); // Bore
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(10.35F, -3.989F, -0.462F, 1, 1, 4, 0F, 0F, 0F, -0.123F, -0.962F, 0F, -0.123F, -0.962F, 0F, -3.199F, 0F, 0F, -3.199F, 0F, -0.785F, 0F, -0.962F, -0.785F, 0F, -0.962F, -0.785F, -3.076F, 0F, -0.785F, -3.076F); // Bore
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(10.35F, -3.774F, -0.462F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.962F, 0F, 0F, -0.962F, 0F, -3.076F, 0F, 0F, -3.076F, 0F, -0.752F, 0F, -0.962F, -0.752F, 0F, -0.962F, -0.752F, -3.076F, 0F, -0.752F, -3.076F); // Bore
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(10.35F, -3.526F, -0.462F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.962F, 0F, 0F, -0.962F, 0F, -3.076F, 0F, 0F, -3.076F, 0F, -0.785F, -0.123F, -0.962F, -0.785F, -0.123F, -0.962F, -0.785F, -3.199F, 0F, -0.785F, -3.199F); // Bore
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(10.35F, -3.311F, -0.339F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.962F, 0F, 0F, -0.962F, 0F, -2.322F, 0F, 0F, -2.322F, 0F, -0.877F, -0.215F, -0.962F, -0.877F, -0.215F, -0.962F, -0.877F, -2.537F, 0F, -0.877F, -2.537F); // Bore
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(10.375F, -3.812F, -0.162F, 2, 1, 2, 0F, 0F, 0F, -0.095F, -1.7F, 0F, -0.095F, -1.7F, 0F, -1.771F, 0F, 0F, -1.771F, 0F, -0.905F, 0F, -1.7F, -0.905F, 0F, -1.7F, -0.905F, -1.676F, 0F, -0.905F, -1.676F); // Emitter
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(10.375F, -3.717F, -0.162F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -1.676F, 0F, 0F, -1.676F, 0F, -0.866F, 0F, -1.7F, -0.866F, 0F, -1.7F, -0.866F, -1.676F, 0F, -0.866F, -1.676F); // Emitter
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(10.375F, -3.583F, -0.162F, 2, 1, 2, 0F, 0F, 0F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -1.676F, 0F, 0F, -1.676F, 0F, -0.905F, -0.095F, -1.7F, -0.905F, -0.095F, -1.7F, -0.905F, -1.771F, 0F, -0.905F, -1.771F); // Emitter
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(9.275F, -3.325F, -0.475F, 6, 1, 4, 0F, 0F, 0F, -0.06F, -4.575F, 0F, -0.06F, -4.575F, 0F, -3.11F, 0F, 0F, -3.11F, 0F, -0.925F, 0F, -4.575F, -0.925F, 0F, -4.575F, -0.925F, -3.05F, 0F, -0.925F, -3.05F); // Muzzle foot
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(9.275F, -3.25F, -0.475F, 6, 2, 4, 0F, 0F, 0F, 0F, -4.575F, 0F, 0F, -4.575F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -1.725F, 0F, -4.575F, -1.725F, 0F, -4.575F, -1.725F, -3.05F, 0F, -1.725F, -3.05F); // Muzzle foot
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(9.275F, -2.975F, -0.475F, 6, 1, 4, 0F, 0F, 0F, 0F, -4.575F, 0F, 0F, -4.575F, 0F, -3.05F, 0F, 0F, -3.05F, 0F, -0.925F, -0.06F, -4.575F, -0.925F, -0.06F, -4.575F, -0.925F, -3.11F, 0F, -0.925F, -3.11F); // Muzzle foot
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(9.445F, -4.696F, -0.069F, 1, 2, 1, 0F, -0.077F, 0F, 0F, -0.817F, -0.042F, 0F, -0.817F, -0.042F, -0.862F, -0.077F, 0F, -0.862F, 0F, -1.667F, 0F, -0.89F, -1.641F, 0F, -0.89F, -1.641F, -0.862F, 0F, -1.667F, -0.862F); // Cable loop
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(9.522F, -5.084F, -0.069F, 1, 2, 1, 0F, -0.208F, 0F, 0F, -0.702F, -0.068F, 0F, -0.702F, -0.068F, -0.862F, -0.208F, 0F, -0.862F, 0F, -1.612F, 0F, -0.894F, -1.57F, 0F, -0.894F, -1.57F, -0.862F, 0F, -1.612F, -0.862F); // Cable loop
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(9.73F, -5.353F, -0.069F, 1, 2, 1, 0F, -0.295F, 0F, 0F, -0.655F, -0.106F, 0F, -0.655F, -0.106F, -0.862F, -0.295F, 0F, -0.862F, 0F, -1.731F, 0F, -0.91F, -1.663F, 0F, -0.91F, -1.663F, -0.862F, 0F, -1.731F, -0.862F); // Cable loop
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(10.025F, -5.356F, -0.069F, 2, 1, 1, 0F, 0F, -0.003F, 0F, -1.698F, 0F, 0F, -1.698F, 0F, -0.862F, 0F, -0.003F, -0.862F, -0.05F, -0.891F, 0F, -1.752F, -0.888F, 0F, -1.752F, -0.888F, -0.862F, -0.05F, -0.891F, -0.862F); // Cable loop
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(10.273F, -5.356F, -0.069F, 1, 2, 1, 0F, 0F, -0.112F, 0F, -0.946F, 0F, 0F, -0.946F, 0F, -0.862F, 0F, -0.112F, -0.862F, -0.201F, -1.69F, 0F, -0.697F, -1.748F, 0F, -0.697F, -1.748F, -0.862F, -0.201F, -1.69F, -0.862F); // Cable loop
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(10.474F, -5.104F, -0.069F, 1, 2, 1, 0F, 0F, -0.058F, 0F, -0.898F, 0F, 0F, -0.898F, 0F, -0.862F, 0F, -0.058F, -0.862F, -0.096F, -1.61F, 0F, -0.794F, -1.632F, 0F, -0.794F, -1.632F, -0.862F, -0.096F, -1.61F, -0.862F); // Cable loop
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(10.57F, -4.736F, -0.069F, 1, 2, 1, 0F, 0F, -0.022F, 0F, -0.89F, 0F, 0F, -0.89F, 0F, -0.862F, 0F, -0.022F, -0.862F, -0.037F, -1.608F, 0F, -0.852F, -1.62F, 0F, -0.852F, -1.62F, -0.862F, -0.037F, -1.608F, -0.862F); // Cable loop
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(9.388F, -4.575F, -0.112F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.776F, 0F, 0F, -0.776F, 0F, -0.776F, 0F, 0F, -0.776F, 0F, -0.775F, 0F, -0.776F, -0.775F, 0F, -0.776F, -0.775F, -0.776F, 0F, -0.775F, -0.776F); // Cable socket
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(10.55F, -4.575F, -0.112F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.775F, 0F, 0F, -0.775F, 0F, -0.776F, 0F, 0F, -0.776F, 0F, -0.775F, 0F, -0.775F, -0.775F, 0F, -0.775F, -0.775F, -0.776F, 0F, -0.775F, -0.776F); // Cable socket
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(3.088F, -2.6F, -0.375F, 1, 1, 3, 0F, 0F, 0F, -0.05F, -0.838F, 0F, -0.05F, -0.838F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -0.938F, 0F, -0.838F, -0.938F, 0F, -0.838F, -0.938F, -2.25F, 0F, -0.938F, -2.25F); // Stock hinge
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(3.088F, -2.538F, -0.375F, 1, 4, 3, 0F, 0F, 0F, 0F, -0.838F, 0F, 0F, -0.838F, 0F, -2.25F, 0F, 0F, -2.25F, 0F, -3.187F, 0F, -0.838F, -3.1F, 0F, -0.838F, -3.1F, -2.25F, 0F, -3.187F, -2.25F); // Stock hinge
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(3.088F, -1.725F, -0.375F, 1, 1, 3, 0F, 0F, -0.063F, -0.05F, -1F, 0F, 0F, -1F, 0F, -2.25F, 0F, -0.063F, -2.3F, -0.162F, -0.85F, -0.05F, -0.838F, -0.913F, 0F, -0.838F, -0.913F, -2.25F, -0.162F, -0.85F, -2.3F); // Stock hinge
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(3.25F, -2.6F, -0.375F, 3, 1, 3, 0F, 0F, 0F, -0.05F, -2.438F, -0.05F, -0.05F, -2.438F, -0.05F, -2.3F, 0F, 0F, -2.3F, 0F, -0.938F, 0F, -2.438F, -0.888F, 0F, -2.438F, -0.888F, -2.25F, 0F, -0.938F, -2.25F); // Stock hinge
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(3.25F, -2.538F, -0.375F, 3, 4, 3, 0F, 0F, 0F, 0F, -2.438F, -0.05F, 0F, -2.438F, -0.05F, -2.25F, 0F, 0F, -2.25F, 0F, -3.1F, 0F, -2.438F, -3.124F, 0F, -2.438F, -3.124F, -2.25F, 0F, -3.1F, -2.25F); // Stock hinge
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(3.25F, -1.662F, -0.375F, 3, 1, 3, 0F, 0F, -0.024F, 0F, -2.438F, 0F, 0F, -2.438F, 0F, -2.25F, 0F, -0.024F, -2.25F, 0F, -0.913F, -0.05F, -2.438F, -0.938F, -0.05F, -2.438F, -0.938F, -2.3F, 0F, -0.913F, -2.3F); // Stock hinge
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(3.812F, -2.55F, -0.375F, 1, 2, 3, 0F, 0F, -0.062F, 0F, -1F, 0F, -0.05F, -1F, 0F, -2.3F, 0F, -0.062F, -2.25F, -0.188F, -1.638F, 0F, -0.812F, -1.7F, -0.05F, -0.812F, -1.7F, -2.3F, -0.188F, -1.638F, -2.25F); // Stock hinge
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(3.812F, -2.488F, -0.375F, 2, 4, 3, 0F, 0F, 0F, 0F, -1.812F, -0.3F, 0F, -1.812F, -0.3F, -2.25F, 0F, 0F, -2.25F, 0F, -3.174F, 0F, -1.812F, -3.274F, 0F, -1.812F, -3.274F, -2.25F, 0F, -3.174F, -2.25F); // Stock hinge
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(3.812F, -1.762F, -0.375F, 1, 1, 3, 0F, -0.188F, 0F, 0F, -0.812F, -0.062F, -0.05F, -0.812F, -0.062F, -2.3F, -0.188F, 0F, -2.25F, 0F, -0.9F, 0F, -1F, -0.838F, -0.05F, -1F, -0.838F, -2.3F, 0F, -0.9F, -2.25F); // Stock hinge
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(3.2F, -2.062F, -0.425F, 2, 1, 4, 0F, -0.11F, 0F, 0F, -1.735F, 0F, 0F, -1.735F, 0F, -3.15F, -0.11F, 0F, -3.15F, 0F, -0.891F, 0F, -1.625F, -0.891F, 0F, -1.625F, -0.891F, -3.15F, 0F, -0.891F, -3.15F); // Screw
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(3.2F, -1.953F, -0.425F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.625F, 0F, 0F, -1.625F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -0.844F, 0F, -1.625F, -0.844F, 0F, -1.625F, -0.844F, -3.15F, 0F, -0.844F, -3.15F); // Screw
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(3.2F, -1.797F, -0.425F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.625F, 0F, 0F, -1.625F, 0F, -3.15F, 0F, 0F, -3.15F, -0.11F, -0.891F, 0F, -1.735F, -0.891F, 0F, -1.735F, -0.891F, -3.15F, -0.11F, -0.891F, -3.15F); // Screw
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(3.75F, -2.862F, -0.238F, 1, 23, 2, 0F, -5.5F, 0F, -0.06F, 4.5F, -0.074F, 0F, 4.5F, -0.074F, -1.524F, -5.5F, 0F, -1.584F, 0F, -22.538F, -0.06F, -1F, -22.463F, 0F, -1F, -22.463F, -1.524F, 0F, -22.538F, -1.584F); // Folded stock
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(3.75F, -2.788F, -0.238F, 23, 3, 2, 0F, 0F, -0.463F, 0F, -17.5F, 0F, 0F, -17.5F, 0F, -1.524F, 0F, -0.463F, -1.524F, 0F, -1.962F, 0F, -17.5F, -2.262F, 0F, -17.5F, -2.262F, -1.524F, 0F, -1.962F, -1.524F); // Folded stock
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(3.75F, -2.05F, -0.238F, 1, 23, 2, 0F, -5.5F, 0F, 0F, 4.5F, -0.075F, -0.06F, 4.5F, -0.075F, -1.584F, -5.5F, 0F, -1.524F, 0F, -22.7F, 0F, -1F, -22.625F, -0.06F, -1F, -22.625F, -1.584F, 0F, -22.7F, -1.524F); // Folded stock
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(9.125F, -2.95F, -0.238F, 1, 7, 2, 0F, -1.5F, 0F, -0.06F, 0.5F, -0.075F, 0F, 0.5F, -0.075F, -1.524F, -1.5F, 0F, -1.584F, 0F, -6.9F, -0.06F, -1F, -6.825F, 0F, -1F, -6.825F, -1.524F, 0F, -6.9F, -1.584F); // Folded stock
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(9.125F, -2.875F, -0.258F, 7, 3, 2, 0F, 0F, -0.1F, 0F, -5.5F, 0F, 0F, -5.5F, 0F, -1.484F, 0F, -0.1F, -1.484F, 0F, -2.163F, 0F, -5.5F, -2.325F, 0F, -5.5F, -2.325F, -1.484F, 0F, -2.163F, -1.484F); // Folded stock
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(9.125F, -2.2F, -0.238F, 1, 7, 2, 0F, -1.5F, 0F, 0F, 0.5F, -0.075F, -0.06F, 0.5F, -0.075F, -1.584F, -1.5F, 0F, -1.524F, 0F, -6.838F, 0F, -1F, -6.762F, -0.06F, -1F, -6.762F, -1.584F, 0F, -6.838F, -1.524F); // Folded stock
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(7.25F, -2.025F, -0.388F, 1, 1, 4, 0F, 0F, -0.037F, -0.06F, -0.8F, 0F, -0.06F, -0.8F, 0F, -3.284F, 0F, -0.037F, -3.284F, 0F, -0.887F, 0F, -0.8F, -0.925F, 0F, -0.8F, -0.925F, -3.224F, 0F, -0.887F, -3.224F); // Shoulder plate
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(7.25F, -1.95F, -0.388F, 2, 3, 4, 0F, 0F, -0.038F, 0F, -1.8F, 0F, 0F, -1.8F, 0F, -3.224F, 0F, -0.038F, -3.224F, 0F, -2.625F, 0F, -1.8F, -2.462F, 0F, -1.8F, -2.462F, -3.224F, 0F, -2.625F, -3.224F); // Shoulder plate
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(7.25F, -1.575F, -0.388F, 1, 2, 4, 0F, 0F, -0.075F, -0.06F, -1F, 0F, 0F, -1F, 0F, -3.224F, 0F, -0.075F, -3.284F, -0.2F, -1.763F, -0.06F, -0.8F, -1.837F, 0F, -0.8F, -1.837F, -3.224F, -0.2F, -1.763F, -3.284F); // Shoulder plate
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(7.45F, -2.4F, -0.388F, 1, 10, 4, 0F, -2.45F, 0F, -0.06F, 1.45F, -0.075F, 0F, 1.45F, -0.075F, -3.224F, -2.45F, 0F, -3.284F, 0F, -9.625F, -0.06F, -1F, -9.55F, 0F, -1F, -9.55F, -3.224F, 0F, -9.625F, -3.284F); // Shoulder plate
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(7.45F, -2.325F, -0.388F, 11, 3, 4, 0F, 0F, -0.375F, 0F, -8.55F, 0F, 0F, -8.55F, 0F, -3.224F, 0F, -0.375F, -3.224F, 0F, -2.087F, 0F, -8.55F, -2.625F, 0F, -8.55F, -2.625F, -3.224F, 0F, -2.087F, -3.224F); // Shoulder plate
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(7.45F, -1.95F, -0.388F, 1, 11, 4, 0F, -2.45F, 0F, 0F, 1.45F, -0.075F, -0.06F, 1.45F, -0.075F, -3.284F, -2.45F, 0F, -3.224F, 0F, -10.462F, 0F, -1F, -10.388F, -0.06F, -1F, -10.388F, -3.284F, 0F, -10.462F, -3.224F); // Shoulder plate
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(9.9F, -2.8F, -0.388F, 1, 3, 4, 0F, -0.575F, 0F, -0.06F, -0.425F, -0.075F, 0F, -0.425F, -0.075F, -3.224F, -0.575F, 0F, -3.284F, 0F, -2.6F, -0.06F, -1F, -2.525F, 0F, -1F, -2.525F, -3.224F, 0F, -2.6F, -3.284F); // Shoulder plate
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(9.9F, -2.725F, -0.388F, 3, 3, 4, 0F, 0F, -0.4F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -3.224F, 0F, -0.4F, -3.224F, 0F, -2.225F, 0F, -2.425F, -2.363F, 0F, -2.425F, -2.363F, -3.224F, 0F, -2.225F, -3.224F); // Shoulder plate
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(9.9F, -2.088F, -0.388F, 1, 3, 4, 0F, -0.575F, 0F, 0F, -0.425F, -0.075F, -0.06F, -0.425F, -0.075F, -3.284F, -0.575F, 0F, -3.224F, 0F, -2.862F, 0F, -1F, -2.787F, -0.06F, -1F, -2.787F, -3.284F, 0F, -2.862F, -3.224F); // Shoulder plate
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(10.475F, -2.925F, -0.388F, 1, 2, 4, 0F, -0.275F, 0F, -0.06F, -0.725F, -0.075F, 0F, -0.725F, -0.075F, -3.224F, -0.275F, 0F, -3.284F, 0F, -1.875F, -0.06F, -1F, -1.8F, 0F, -1F, -1.8F, -3.224F, 0F, -1.875F, -3.284F); // Shoulder plate
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(10.475F, -2.85F, -0.388F, 2, 3, 4, 0F, 0F, -0.125F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.224F, 0F, -0.125F, -3.224F, 0F, -2.238F, 0F, -1.725F, -2.3F, 0F, -1.725F, -2.3F, -3.224F, 0F, -2.238F, -3.224F); // Shoulder plate
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(10.475F, -2.15F, -0.388F, 2, 1, 4, 0F, 0F, -0.062F, 0F, -1.725F, 0F, 0F, -1.725F, 0F, -3.224F, 0F, -0.062F, -3.224F, 0F, -0.863F, -0.06F, -1.725F, -0.925F, -0.06F, -1.725F, -0.925F, -3.284F, 0F, -0.863F, -3.284F); // Shoulder plate
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		gunModel[148].addShapeBox(10.75F, -2.925F, -0.388F, 1, 2, 4, 0F, 0F, -0.075F, 0F, -1F, 0F, -0.06F, -1F, 0F, -3.284F, 0F, -0.075F, -3.224F, -0.375F, -1.813F, 0F, -0.625F, -1.887F, -0.06F, -0.625F, -1.887F, -3.284F, -0.375F, -1.813F, -3.224F); // Shoulder plate
		gunModel[148].setRotationPoint(0F, 0F, 0F);

		gunModel[149].addShapeBox(10.75F, -2.85F, -0.388F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.625F, -0.112F, 0F, -1.625F, -0.112F, -3.224F, 0F, 0F, -3.224F, 0F, -2.3F, 0F, -1.625F, -2.375F, 0F, -1.625F, -2.375F, -3.224F, 0F, -2.3F, -3.224F); // Shoulder plate
		gunModel[149].setRotationPoint(0F, 0F, 0F);

		gunModel[150].addShapeBox(10.75F, -2.225F, -0.388F, 2, 1, 4, 0F, 0F, -0.075F, 0F, -1.625F, 0F, 0F, -1.625F, 0F, -3.224F, 0F, -0.075F, -3.224F, 0F, -0.85F, -0.06F, -1.625F, -0.925F, -0.06F, -1.625F, -0.925F, -3.284F, 0F, -0.85F, -3.284F); // Shoulder plate
		gunModel[150].setRotationPoint(0F, 0F, 0F);

		gunModel[151].addShapeBox(11.125F, -2.812F, -0.388F, 1, 2, 4, 0F, 0F, -0.074F, 0F, -1F, 0F, -0.06F, -1F, 0F, -3.284F, 0F, -0.074F, -3.224F, -0.087F, -1.638F, 0F, -0.913F, -1.713F, -0.06F, -0.913F, -1.713F, -3.284F, -0.087F, -1.638F, -3.224F); // Shoulder plate
		gunModel[151].setRotationPoint(0F, 0F, 0F);

		gunModel[152].addShapeBox(11.125F, -2.738F, -0.388F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.913F, -0.288F, 0F, -1.913F, -0.288F, -3.224F, 0F, 0F, -3.224F, 0F, -2.487F, 0F, -1.913F, -2.562F, 0F, -1.913F, -2.562F, -3.224F, 0F, -2.487F, -3.224F); // Shoulder plate
		gunModel[152].setRotationPoint(0F, 0F, 0F);

		gunModel[153].addShapeBox(11.125F, -2.3F, -0.388F, 1, 1, 4, 0F, 0F, -0.075F, 0F, -0.913F, 0F, 0F, -0.913F, 0F, -3.224F, 0F, -0.075F, -3.224F, 0F, -0.85F, -0.06F, -0.913F, -0.925F, -0.06F, -0.913F, -0.925F, -3.284F, 0F, -0.85F, -3.284F); // Shoulder plate
		gunModel[153].setRotationPoint(0F, 0F, 0F);

		gunModel[154].addShapeBox(10.438F, -2.612F, -0.431F, 2, 1, 4, 0F, -0.095F, 0F, 0F, -1.771F, 0F, 0F, -1.771F, 0F, -3.138F, -0.095F, 0F, -3.138F, 0F, -0.905F, 0F, -1.676F, -0.905F, 0F, -1.676F, -0.905F, -3.138F, 0F, -0.905F, -3.138F); // Orange button
		gunModel[154].setRotationPoint(0F, 0F, 0F);

		gunModel[155].addShapeBox(10.438F, -2.517F, -0.431F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.676F, 0F, 0F, -1.676F, 0F, -3.138F, 0F, 0F, -3.138F, 0F, -0.866F, 0F, -1.676F, -0.866F, 0F, -1.676F, -0.866F, -3.138F, 0F, -0.866F, -3.138F); // Orange button
		gunModel[155].setRotationPoint(0F, 0F, 0F);

		gunModel[156].addShapeBox(10.438F, -2.383F, -0.431F, 2, 1, 4, 0F, 0F, 0F, 0F, -1.676F, 0F, 0F, -1.676F, 0F, -3.138F, 0F, 0F, -3.138F, -0.095F, -0.905F, 0F, -1.771F, -0.905F, 0F, -1.771F, -0.905F, -3.138F, -0.095F, -0.905F, -3.138F); // Orange button
		gunModel[156].setRotationPoint(0F, 0F, 0F);

		gunModel[157].addShapeBox(-0.562F, -2.6F, -0.338F, 1, 2, 3, 0F, 0F, 0F, -0.123F, -0.826F, 0F, 0F, -0.826F, 0F, -2.324F, 0F, 0F, -2.447F, -0.137F, -1.65F, -0.123F, -0.688F, -1.65F, 0F, -0.688F, -1.65F, -2.324F, -0.137F, -1.65F, -2.447F); // Grip
		gunModel[157].setRotationPoint(0F, 0F, 0F);

		gunModel[158].addShapeBox(1.35F, -2.6F, -0.338F, 1, 3, 3, 0F, -0.475F, 0F, 0F, -0.35F, 0F, -0.123F, -0.35F, 0F, -2.447F, -0.475F, 0F, -2.324F, 0F, -2.65F, 0F, -0.825F, -2.65F, -0.123F, -0.825F, -2.65F, -2.447F, 0F, -2.65F, -2.324F); // Grip
		gunModel[158].setRotationPoint(0F, 0F, 0F);

		gunModel[159].addShapeBox(-0.388F, -2.6F, -0.338F, 9, 3, 3, 0F, 0F, 0F, 0F, -6.787F, 0F, 0F, -6.787F, 0F, -2.324F, 0F, 0F, -2.324F, -0.138F, -2.65F, 0F, -7.262F, -2.65F, 0F, -7.262F, -2.65F, -2.324F, -0.138F, -2.65F, -2.324F); // Grip
		gunModel[159].setRotationPoint(0F, 0F, 0F);

		gunModel[160].addShapeBox(-0.425F, -2.25F, -0.338F, 1, 2, 3, 0F, 0F, 0F, -0.123F, -0.825F, 0F, 0F, -0.825F, 0F, -2.324F, 0F, 0F, -2.447F, -0.175F, -1.725F, -0.123F, -0.65F, -1.725F, 0F, -0.65F, -1.725F, -2.324F, -0.175F, -1.725F, -2.447F); // Grip
		gunModel[160].setRotationPoint(0F, 0F, 0F);

		gunModel[161].addShapeBox(1.175F, -2.25F, -0.338F, 1, 2, 3, 0F, -0.175F, 0F, 0F, -0.65F, 0F, -0.123F, -0.65F, 0F, -2.447F, -0.175F, 0F, -2.324F, 0F, -1.725F, 0F, -0.825F, -1.725F, -0.123F, -0.825F, -1.725F, -2.447F, 0F, -1.725F, -2.324F); // Grip
		gunModel[161].setRotationPoint(0F, 0F, 0F);

		gunModel[162].addShapeBox(-0.25F, -2.25F, -0.338F, 7, 2, 3, 0F, 0F, 0F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -2.324F, 0F, 0F, -2.324F, -0.175F, -1.725F, 0F, -5.575F, -1.725F, 0F, -5.575F, -1.725F, -2.324F, -0.175F, -1.725F, -2.324F); // Grip
		gunModel[162].setRotationPoint(0F, 0F, 0F);

		gunModel[163].addShapeBox(-0.275F, -1.975F, -0.338F, 1, 3, 3, 0F, -0.025F, 0F, -0.123F, -0.8F, 0F, 0F, -0.8F, 0F, -2.324F, -0.025F, 0F, -2.447F, 0F, -2.4F, -0.123F, -0.825F, -2.4F, 0F, -0.825F, -2.4F, -2.324F, 0F, -2.4F, -2.447F); // Grip
		gunModel[163].setRotationPoint(0F, 0F, 0F);

		gunModel[164].addShapeBox(0.85F, -1.975F, -0.338F, 1, 3, 3, 0F, -0.325F, 0F, 0F, -0.5F, 0F, -0.123F, -0.5F, 0F, -2.447F, -0.325F, 0F, -2.324F, 0F, -2.4F, 0F, -0.825F, -2.4F, -0.123F, -0.825F, -2.4F, -2.447F, 0F, -2.4F, -2.324F); // Grip
		gunModel[164].setRotationPoint(0F, 0F, 0F);

		gunModel[165].addShapeBox(-0.1F, -1.975F, -0.338F, 5, 3, 3, 0F, -0.025F, 0F, 0F, -3.725F, 0F, 0F, -3.725F, 0F, -2.324F, -0.025F, 0F, -2.324F, 0F, -2.4F, 0F, -4.05F, -2.4F, 0F, -4.05F, -2.4F, -2.324F, 0F, -2.4F, -2.324F); // Grip
		gunModel[165].setRotationPoint(0F, 0F, 0F);

		gunModel[166].addShapeBox(-0.662F, -1.375F, -0.338F, 1, 4, 3, 0F, -0.387F, 0F, -0.123F, -0.438F, 0F, 0F, -0.438F, 0F, -2.324F, -0.387F, 0F, -2.447F, 0F, -3.125F, -0.123F, -0.826F, -3.125F, 0F, -0.826F, -3.125F, -2.324F, 0F, -3.125F, -2.447F); // Grip
		gunModel[166].setRotationPoint(0F, 0F, 0F);

		gunModel[167].addShapeBox(0.45F, -1.375F, -0.338F, 1, 4, 3, 0F, -0.4F, 0F, 0F, -0.425F, 0F, -0.123F, -0.425F, 0F, -2.447F, -0.4F, 0F, -2.324F, 0F, -3.125F, 0F, -0.825F, -3.125F, -0.123F, -0.825F, -3.125F, -2.447F, 0F, -3.125F, -2.324F); // Grip
		gunModel[167].setRotationPoint(0F, 0F, 0F);

		gunModel[168].addShapeBox(-0.488F, -1.375F, -0.338F, 4, 4, 3, 0F, -0.388F, 0F, 0F, -2.662F, 0F, 0F, -2.662F, 0F, -2.324F, -0.388F, 0F, -2.324F, 0F, -3.125F, 0F, -3.062F, -3.125F, 0F, -3.062F, -3.125F, -2.324F, 0F, -3.125F, -2.324F); // Grip
		gunModel[168].setRotationPoint(0F, 0F, 0F);

		gunModel[169].addShapeBox(-1.075F, -0.5F, -0.338F, 1, 4, 3, 0F, -0.413F, 0F, -0.123F, -0.413F, 0F, 0F, -0.413F, 0F, -2.324F, -0.413F, 0F, -2.447F, 0F, -3.25F, -0.123F, -0.825F, -3.25F, 0F, -0.825F, -3.25F, -2.324F, 0F, -3.25F, -2.447F); // Grip
		gunModel[169].setRotationPoint(0F, 0F, 0F);

		gunModel[170].addShapeBox(0.038F, -0.5F, -0.338F, 1, 4, 3, 0F, -0.412F, 0F, 0F, -0.413F, 0F, -0.123F, -0.413F, 0F, -2.447F, -0.412F, 0F, -2.324F, 0F, -3.25F, 0F, -0.826F, -3.25F, -0.123F, -0.826F, -3.25F, -2.447F, 0F, -3.25F, -2.324F); // Grip
		gunModel[170].setRotationPoint(0F, 0F, 0F);

		gunModel[171].addShapeBox(-0.9F, -0.5F, -0.338F, 4, 4, 3, 0F, -0.412F, 0F, 0F, -2.65F, 0F, 0F, -2.65F, 0F, -2.324F, -0.412F, 0F, -2.324F, 0F, -3.25F, 0F, -3.062F, -3.25F, 0F, -3.062F, -3.25F, -2.324F, 0F, -3.25F, -2.324F); // Grip
		gunModel[171].setRotationPoint(0F, 0F, 0F);

		gunModel[172].addShapeBox(-1.075F, 0.25F, -0.338F, 1, 2, 3, 0F, 0F, 0F, -0.123F, -0.825F, 0F, 0F, -0.825F, 0F, -2.324F, 0F, 0F, -2.447F, -0.013F, -1.625F, -0.123F, -0.813F, -1.625F, 0F, -0.813F, -1.625F, -2.324F, -0.013F, -1.625F, -2.447F); // Grip
		gunModel[172].setRotationPoint(0F, 0F, 0F);

		gunModel[173].addShapeBox(0.038F, 0.25F, -0.338F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.826F, 0F, -0.123F, -0.826F, 0F, -2.447F, 0F, 0F, -2.324F, -0.037F, -1.625F, 0F, -0.788F, -1.625F, -0.123F, -0.788F, -1.625F, -2.447F, -0.037F, -1.625F, -2.324F); // Grip
		gunModel[173].setRotationPoint(0F, 0F, 0F);

		gunModel[174].addShapeBox(-0.9F, 0.25F, -0.338F, 4, 2, 3, 0F, 0F, 0F, 0F, -3.062F, 0F, 0F, -3.062F, 0F, -2.324F, 0F, 0F, -2.324F, -0.012F, -1.625F, 0F, -3.025F, -1.625F, 0F, -3.025F, -1.625F, -2.324F, -0.012F, -1.625F, -2.324F); // Grip
		gunModel[174].setRotationPoint(0F, 0F, 0F);

		gunModel[175].addShapeBox(-1.062F, 0.625F, -0.338F, 1, 3, 3, 0F, 0F, 0F, -0.123F, -0.826F, 0F, 0F, -0.826F, 0F, -2.324F, 0F, 0F, -2.447F, -0.412F, -2.65F, -0.123F, -0.413F, -2.65F, 0F, -0.413F, -2.65F, -2.324F, -0.412F, -2.65F, -2.447F); // Grip
		gunModel[175].setRotationPoint(0F, 0F, 0F);

		gunModel[176].addShapeBox(0.075F, 0.625F, -0.338F, 1, 2, 3, 0F, 0F, 0F, 0F, -0.825F, 0F, -0.123F, -0.825F, 0F, -2.447F, 0F, 0F, -2.324F, -0.013F, -1.65F, 0F, -0.813F, -1.65F, -0.123F, -0.813F, -1.65F, -2.447F, -0.013F, -1.65F, -2.324F); // Grip
		gunModel[176].setRotationPoint(0F, 0F, 0F);

		gunModel[177].addShapeBox(-0.888F, 0.625F, -0.338F, 4, 3, 3, 0F, 0F, 0F, 0F, -3.037F, 0F, 0F, -3.037F, 0F, -2.324F, 0F, 0F, -2.324F, -0.413F, -2.65F, 0F, -3.024F, -2.65F, 0F, -3.024F, -2.65F, -2.324F, -0.413F, -2.65F, -2.324F); // Grip
		gunModel[177].setRotationPoint(0F, 0F, 0F);

		gunModel[178].addShapeBox(-0.65F, 0.975F, -0.338F, 1, 3, 3, 0F, 0F, 0F, -0.123F, -0.825F, 0F, 0F, -0.825F, 0F, -2.324F, 0F, 0F, -2.447F, -0.488F, -2.617F, -0.123F, -0.338F, -2.617F, 0F, -0.338F, -2.617F, -2.324F, -0.488F, -2.617F, -2.447F); // Grip
		gunModel[178].setRotationPoint(0F, 0F, 0F);

		gunModel[179].addShapeBox(-0.038F, 0.975F, -0.338F, 1, 2, 3, 0F, -0.126F, 0F, 0F, -0.7F, 0F, -0.123F, -0.7F, 0F, -2.447F, -0.126F, 0F, -2.324F, 0F, -1.637F, 0F, -0.824F, -1.637F, -0.123F, -0.824F, -1.637F, -2.447F, 0F, -1.637F, -2.324F); // Grip
		gunModel[179].setRotationPoint(0F, 0F, 0F);

		gunModel[180].addShapeBox(-0.475F, 0.975F, -0.338F, 3, 3, 3, 0F, 0F, 0F, 0F, -2.437F, 0F, 0F, -2.437F, 0F, -2.324F, 0F, 0F, -2.324F, -0.487F, -2.59F, 0F, -2.563F, -2.59F, 0F, -2.563F, -2.59F, -2.324F, -0.487F, -2.59F, -2.324F); // Grip
		gunModel[180].setRotationPoint(0F, 0F, 0F);

		gunModel[181].addShapeBox(-0.112F, -1.962F, -0.412F, 4, 3, 4, 0F, -0.012F, 0F, 0F, -3.713F, 0F, 0F, -3.713F, 0F, -3.176F, -0.012F, 0F, -3.176F, 0F, -2.713F, 0F, -3.2F, -2.713F, 0F, -3.2F, -2.713F, -3.176F, 0F, -2.713F, -3.176F); // Grip panel
		gunModel[181].setRotationPoint(0F, 0F, 0F);

		gunModel[182].addShapeBox(-0.162F, -1.675F, -0.412F, 4, 2, 4, 0F, -0.05F, 0F, 0F, -3.15F, 0F, 0F, -3.15F, 0F, -3.176F, -0.05F, 0F, -3.176F, 0F, -1.675F, 0F, -3.188F, -1.675F, 0F, -3.188F, -1.675F, -3.176F, 0F, -1.675F, -3.176F); // Grip panel
		gunModel[182].setRotationPoint(0F, 0F, 0F);

		gunModel[183].addShapeBox(-0.8F, -1.35F, -0.412F, 4, 7, 4, 0F, -0.638F, 0F, 0F, -2.55F, 0F, 0F, -2.55F, 0F, -3.176F, -0.638F, 0F, -3.176F, 0F, -5.5F, 0F, -3.112F, -5.5F, 0F, -3.112F, -5.5F, -3.176F, 0F, -5.5F, -3.176F); // Grip panel
		gunModel[183].setRotationPoint(0F, 0F, 0F);

		gunModel[184].addShapeBox(-0.8F, 0.15F, -0.412F, 4, 3, 4, 0F, 0F, 0F, 0F, -3.112F, 0F, 0F, -3.112F, 0F, -3.176F, 0F, 0F, -3.176F, -0.462F, -2.562F, 0F, -3.288F, -2.562F, 0F, -3.288F, -2.562F, -3.176F, -0.462F, -2.562F, -3.176F); // Grip panel
		gunModel[184].setRotationPoint(0F, 0F, 0F);

		gunModel[185].addShapeBox(-1.512F, -2.5F, -0.412F, 3, 1, 4, 0F, -0.153F, 0F, 0F, -2.629F, 0F, 0F, -2.629F, 0F, -3.176F, -0.153F, 0F, -3.176F, 0F, -0.846F, 0F, -2.476F, -0.846F, 0F, -2.476F, -0.846F, -3.176F, 0F, -0.846F, -3.176F); // Sling stud
		gunModel[185].setRotationPoint(0F, 0F, 0F);

		gunModel[186].addShapeBox(-1.512F, -2.346F, -0.412F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -3.176F, 0F, 0F, -3.176F, 0F, -0.783F, 0F, -2.476F, -0.783F, 0F, -2.476F, -0.783F, -3.176F, 0F, -0.783F, -3.176F); // Sling stud
		gunModel[186].setRotationPoint(0F, 0F, 0F);

		gunModel[187].addShapeBox(-1.512F, -2.129F, -0.412F, 3, 1, 4, 0F, 0F, 0F, 0F, -2.476F, 0F, 0F, -2.476F, 0F, -3.176F, 0F, 0F, -3.176F, -0.153F, -0.846F, 0F, -2.629F, -0.846F, 0F, -2.629F, -0.846F, -3.176F, -0.153F, -0.846F, -3.176F); // Sling stud
		gunModel[187].setRotationPoint(0F, 0F, 0F);

		gunModel[188].addShapeBox(-1.5F, -2.6F, -0.275F, 3, 2, 3, 0F, 0F, 0F, 0F, -2.425F, 0F, 0F, -2.425F, 0F, -2.45F, 0F, 0F, -2.45F, 0F, -1.675F, 0F, -2.425F, -1.65F, 0F, -2.425F, -1.65F, -2.45F, 0F, -1.675F, -2.45F); // Stud mount
		gunModel[188].setRotationPoint(0F, 0F, 0F);

		gunModel[189].addShapeBox(-0.225F, -2.438F, -0.388F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.823F, 0F, 0F, -0.823F, 0F, -3.224F, -0.073F, 0F, -3.224F, 0F, -0.926F, 0F, -0.75F, -0.926F, 0F, -0.75F, -0.926F, -3.224F, 0F, -0.926F, -3.224F); // Screw
		gunModel[189].setRotationPoint(0F, 0F, 0F);

		gunModel[190].addShapeBox(-0.225F, -2.364F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.897F, 0F, -0.75F, -0.897F, 0F, -0.75F, -0.897F, -3.224F, 0F, -0.897F, -3.224F); // Screw
		gunModel[190].setRotationPoint(0F, 0F, 0F);

		gunModel[191].addShapeBox(-0.225F, -2.261F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.073F, -0.927F, 0F, -0.823F, -0.927F, 0F, -0.823F, -0.927F, -3.224F, -0.073F, -0.927F, -3.224F); // Screw
		gunModel[191].setRotationPoint(0F, 0F, 0F);

		gunModel[192].addShapeBox(0.788F, -2.438F, -0.388F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.824F, 0F, 0F, -0.824F, 0F, -3.224F, -0.073F, 0F, -3.224F, 0F, -0.926F, 0F, -0.75F, -0.926F, 0F, -0.75F, -0.926F, -3.224F, 0F, -0.926F, -3.224F); // Screw
		gunModel[192].setRotationPoint(0F, 0F, 0F);

		gunModel[193].addShapeBox(0.788F, -2.364F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.897F, 0F, -0.75F, -0.897F, 0F, -0.75F, -0.897F, -3.224F, 0F, -0.897F, -3.224F); // Screw
		gunModel[193].setRotationPoint(0F, 0F, 0F);

		gunModel[194].addShapeBox(0.788F, -2.261F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.073F, -0.927F, 0F, -0.824F, -0.927F, 0F, -0.824F, -0.927F, -3.224F, -0.073F, -0.927F, -3.224F); // Screw
		gunModel[194].setRotationPoint(0F, 0F, 0F);

		gunModel[195].addShapeBox(-1.038F, 0.25F, -0.388F, 1, 1, 4, 0F, -0.074F, 0F, 0F, -0.823F, 0F, 0F, -0.823F, 0F, -3.224F, -0.074F, 0F, -3.224F, 0F, -0.927F, 0F, -0.75F, -0.927F, 0F, -0.75F, -0.927F, -3.224F, 0F, -0.927F, -3.224F); // Screw
		gunModel[195].setRotationPoint(0F, 0F, 0F);

		gunModel[196].addShapeBox(-1.038F, 0.323F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.896F, 0F, -0.75F, -0.896F, 0F, -0.75F, -0.896F, -3.224F, 0F, -0.896F, -3.224F); // Screw
		gunModel[196].setRotationPoint(0F, 0F, 0F);

		gunModel[197].addShapeBox(-1.038F, 0.427F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.074F, -0.927F, 0F, -0.823F, -0.927F, 0F, -0.823F, -0.927F, -3.224F, -0.074F, -0.927F, -3.224F); // Screw
		gunModel[197].setRotationPoint(0F, 0F, 0F);

		gunModel[198].addShapeBox(-0.212F, 0.912F, -0.388F, 1, 1, 4, 0F, -0.073F, 0F, 0F, -0.824F, 0F, 0F, -0.824F, 0F, -3.224F, -0.073F, 0F, -3.224F, 0F, -0.926F, 0F, -0.75F, -0.926F, 0F, -0.75F, -0.926F, -3.224F, 0F, -0.926F, -3.224F); // Screw
		gunModel[198].setRotationPoint(0F, 0F, 0F);

		gunModel[199].addShapeBox(-0.212F, 0.986F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, 0F, -0.897F, 0F, -0.75F, -0.897F, 0F, -0.75F, -0.897F, -3.224F, 0F, -0.897F, -3.224F); // Screw
		gunModel[199].setRotationPoint(0F, 0F, 0F);

		gunModel[200].addShapeBox(-0.212F, 1.089F, -0.388F, 1, 1, 4, 0F, 0F, 0F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -3.224F, 0F, 0F, -3.224F, -0.073F, -0.927F, 0F, -0.824F, -0.927F, 0F, -0.824F, -0.927F, -3.224F, -0.073F, -0.927F, -3.224F); // Screw
		gunModel[200].setRotationPoint(0F, 0F, 0F);

		gunModel[201].addShapeBox(1.367F, -2.643F, -0.112F, 2, 2, 1, 0F, -0.103F, 0F, 0F, -1.637F, -0.086F, 0F, -1.637F, -0.086F, -0.776F, -0.103F, 0F, -0.776F, 0F, -1.594F, 0F, -1.784F, -1.57F, 0F, -1.784F, -1.57F, -0.776F, 0F, -1.594F, -0.776F); // Trigger
		gunModel[201].setRotationPoint(0F, 0F, 0F);

		gunModel[202].addShapeBox(1.367F, -2.237F, -0.112F, 1, 2, 1, 0F, 0F, 0F, 0F, -0.784F, -0.024F, 0F, -0.784F, -0.024F, -0.776F, 0F, 0F, -0.776F, -0.074F, -1.632F, 0F, -0.758F, -1.694F, 0F, -0.758F, -1.694F, -0.776F, -0.074F, -1.632F, -0.776F); // Trigger
		gunModel[202].setRotationPoint(0F, 0F, 0F);

		gunModel[203].addShapeBox(1.441F, -1.931F, -0.112F, 1, 2, 1, 0F, 0F, -0.062F, 0F, -0.832F, 0F, 0F, -0.832F, 0F, -0.776F, 0F, -0.062F, -0.776F, -0.177F, -1.759F, 0F, -0.734F, -1.829F, 0F, -0.734F, -1.829F, -0.776F, -0.177F, -1.759F, -0.776F); // Trigger
		gunModel[203].setRotationPoint(0F, 0F, 0F);

		gunModel[204].addShapeBox(2.618F, -2.696F, -0.175F, 1, 3, 2, 0F, -0.147F, 0F, 0F, -0.683F, -0.042F, 0F, -0.683F, -0.042F, -1.65F, -0.147F, 0F, -1.65F, 0F, -2.411F, 0F, -0.836F, -2.347F, 0F, -0.836F, -2.347F, -1.65F, 0F, -2.411F, -1.65F); // Trigger guard
		gunModel[204].setRotationPoint(0F, 0F, 0F);

		gunModel[205].addShapeBox(2.384F, -2.107F, -0.175F, 1, 3, 2, 0F, -0.234F, 0F, 0F, -0.602F, -0.064F, 0F, -0.602F, -0.064F, -1.65F, -0.234F, 0F, -1.65F, 0F, -2.604F, 0F, -0.868F, -2.482F, 0F, -0.868F, -2.482F, -1.65F, 0F, -2.604F, -1.65F); // Trigger guard
		gunModel[205].setRotationPoint(0F, 0F, 0F);

		gunModel[206].addShapeBox(2.042F, -1.711F, -0.175F, 1, 2, 2, 0F, -0.342F, 0F, 0F, -0.526F, -0.122F, 0F, -0.526F, -0.122F, -1.65F, -0.342F, 0F, -1.65F, 0F, -1.78F, 0F, -0.934F, -1.598F, 0F, -0.934F, -1.598F, -1.65F, 0F, -1.78F, -1.65F); // Trigger guard
		gunModel[206].setRotationPoint(0F, 0F, 0F);

		gunModel[207].addShapeBox(1.535F, -1.491F, -0.175F, 3, 1, 2, 0F, -0.03F, -0.063F, 0F, -2.493F, 0F, 0F, -2.493F, 0F, -1.65F, -0.03F, -0.063F, -1.65F, 0F, -0.731F, 0F, -2.427F, -0.818F, 0F, -2.427F, -0.818F, -1.65F, 0F, -0.731F, -1.65F); // Trigger guard
		gunModel[207].setRotationPoint(0F, 0F, 0F);

		gunModel[208].addShapeBox(1.011F, -1.686F, -0.175F, 3, 2, 2, 0F, -0.128F, 0F, 0F, -2.446F, -0.258F, 0F, -2.446F, -0.258F, -1.65F, -0.128F, 0F, -1.65F, 0F, -1.728F, 0F, -2.476F, -1.536F, 0F, -2.476F, -1.536F, -1.65F, 0F, -1.728F, -1.65F); // Trigger guard
		gunModel[208].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[3];
		ammoModel[0] = new ModelRendererTurbo(this, 160, 17, textureX, textureY); // Power cell
		ammoModel[1] = new ModelRendererTurbo(this, 170, 11, textureX, textureY); // Power cell
		ammoModel[2] = new ModelRendererTurbo(this, 96, 30, textureX, textureY); // Power cell

		ammoModel[0].addShapeBox(2.85F, -3.65F, -1.075F, 8, 1, 3, 0F, 0F, 0F, -0.09F, -6.225F, 0F, -0.09F, -6.225F, 0F, -2.553F, 0F, 0F, -2.553F, 0F, -0.888F, 0F, -6.225F, -0.888F, 0F, -6.225F, -0.888F, -2.463F, 0F, -0.888F, -2.463F); // Power cell
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(2.85F, -3.538F, -1.075F, 8, 3, 3, 0F, 0F, 0F, 0F, -6.225F, 0F, 0F, -6.225F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -2.324F, 0F, -6.225F, -2.324F, 0F, -6.225F, -2.324F, -2.463F, 0F, -2.324F, -2.463F); // Power cell
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(2.85F, -2.862F, -1.075F, 8, 1, 3, 0F, 0F, 0F, 0F, -6.225F, 0F, 0F, -6.225F, 0F, -2.463F, 0F, 0F, -2.463F, 0F, -0.888F, -0.09F, -6.225F, -0.888F, -0.09F, -6.225F, -0.888F, -2.553F, 0F, -0.888F, -2.553F); // Power cell
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.RIFLE;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(10.875F / 16F, 3.65F / 16F, 0F);

		barrelAttachPoint = new Vector3f(10.875F / 16F, 3.65F / 16F, 0F);
		scopeAttachPoint = new Vector3f(0.75F / 16F, 4.562F / 16F, 0F);
		gripAttachPoint = new Vector3f(6.375F / 16F, 2.125F / 16F, 0F);
		stockAttachPoint = new Vector3f(-2.962F / 16F, 3.188F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
