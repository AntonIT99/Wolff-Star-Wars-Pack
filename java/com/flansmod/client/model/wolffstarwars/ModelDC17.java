// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DC17

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelDC17 extends ModelGun //Same as Filename
{
	int textureX = 176;
	int textureY = 176;

	public ModelDC17() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[148];
		gunModel[0] = new ModelRendererTurbo(this, 88, 141, textureX, textureY); // Muzzle
		gunModel[1] = new ModelRendererTurbo(this, 0, 142, textureX, textureY); // Muzzle
		gunModel[2] = new ModelRendererTurbo(this, 48, 142, textureX, textureY); // Muzzle
		gunModel[3] = new ModelRendererTurbo(this, 58, 142, textureX, textureY); // Muzzle
		gunModel[4] = new ModelRendererTurbo(this, 118, 142, textureX, textureY); // Muzzle
		gunModel[5] = new ModelRendererTurbo(this, 128, 142, textureX, textureY); // Muzzle
		gunModel[6] = new ModelRendererTurbo(this, 138, 142, textureX, textureY); // Muzzle
		gunModel[7] = new ModelRendererTurbo(this, 148, 142, textureX, textureY); // Muzzle
		gunModel[8] = new ModelRendererTurbo(this, 158, 142, textureX, textureY); // Muzzle
		gunModel[9] = new ModelRendererTurbo(this, 98, 143, textureX, textureY); // Muzzle
		gunModel[10] = new ModelRendererTurbo(this, 108, 143, textureX, textureY); // Muzzle
		gunModel[11] = new ModelRendererTurbo(this, 24, 144, textureX, textureY); // Muzzle
		gunModel[12] = new ModelRendererTurbo(this, 168, 132, textureX, textureY); // Bore
		gunModel[13] = new ModelRendererTurbo(this, 68, 144, textureX, textureY); // Bore
		gunModel[14] = new ModelRendererTurbo(this, 88, 144, textureX, textureY); // Bore
		gunModel[15] = new ModelRendererTurbo(this, 0, 145, textureX, textureY); // Bore
		gunModel[16] = new ModelRendererTurbo(this, 8, 145, textureX, textureY); // Bore
		gunModel[17] = new ModelRendererTurbo(this, 172, 15, textureX, textureY); // Emitter
		gunModel[18] = new ModelRendererTurbo(this, 172, 17, textureX, textureY); // Emitter
		gunModel[19] = new ModelRendererTurbo(this, 172, 19, textureX, textureY); // Emitter
		gunModel[20] = new ModelRendererTurbo(this, 0, 98, textureX, textureY); // Slide front
		gunModel[21] = new ModelRendererTurbo(this, 72, 93, textureX, textureY); // Slide front
		gunModel[22] = new ModelRendererTurbo(this, 126, 98, textureX, textureY); // Slide front
		gunModel[23] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Slide
		gunModel[24] = new ModelRendererTurbo(this, 46, 116, textureX, textureY); // Slide ramp
		gunModel[25] = new ModelRendererTurbo(this, 128, 87, textureX, textureY); // Slide ramp
		gunModel[26] = new ModelRendererTurbo(this, 156, 15, textureX, textureY); // Slide ramp
		gunModel[27] = new ModelRendererTurbo(this, 114, 79, textureX, textureY); // Slide top
		gunModel[28] = new ModelRendererTurbo(this, 128, 68, textureX, textureY); // Slide top
		gunModel[29] = new ModelRendererTurbo(this, 56, 106, textureX, textureY); // Slide top
		gunModel[30] = new ModelRendererTurbo(this, 90, 93, textureX, textureY); // Slide top
		gunModel[31] = new ModelRendererTurbo(this, 92, 33, textureX, textureY); // Slide top
		gunModel[32] = new ModelRendererTurbo(this, 92, 21, textureX, textureY); // Slide top
		gunModel[33] = new ModelRendererTurbo(this, 40, 106, textureX, textureY); // Slide top
		gunModel[34] = new ModelRendererTurbo(this, 142, 86, textureX, textureY); // Slide top
		gunModel[35] = new ModelRendererTurbo(this, 144, 98, textureX, textureY); // Slide top
		gunModel[36] = new ModelRendererTurbo(this, 108, 96, textureX, textureY); // Slide top
		gunModel[37] = new ModelRendererTurbo(this, 0, 106, textureX, textureY); // Slide top
		gunModel[38] = new ModelRendererTurbo(this, 0, 86, textureX, textureY); // Slide top
		gunModel[39] = new ModelRendererTurbo(this, 158, 0, textureX, textureY); // Cooling fin
		gunModel[40] = new ModelRendererTurbo(this, 158, 0, textureX, textureY); // Cooling fin
		gunModel[41] = new ModelRendererTurbo(this, 22, 93, textureX, textureY); // Cooling fin
		gunModel[42] = new ModelRendererTurbo(this, 0, 24, textureX, textureY); // Slide rail
		gunModel[43] = new ModelRendererTurbo(this, 0, 14, textureX, textureY); // Slide rail
		gunModel[44] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Slide rail
		gunModel[45] = new ModelRendererTurbo(this, 108, 87, textureX, textureY); // Slide rail
		gunModel[46] = new ModelRendererTurbo(this, 156, 68, textureX, textureY); // Slide rail
		gunModel[47] = new ModelRendererTurbo(this, 52, 88, textureX, textureY); // Slide rail
		gunModel[48] = new ModelRendererTurbo(this, 84, 128, textureX, textureY); // Frame
		gunModel[49] = new ModelRendererTurbo(this, 126, 106, textureX, textureY); // Frame
		gunModel[50] = new ModelRendererTurbo(this, 28, 125, textureX, textureY); // Frame
		gunModel[51] = new ModelRendererTurbo(this, 158, 106, textureX, textureY); // Frame
		gunModel[52] = new ModelRendererTurbo(this, 72, 106, textureX, textureY); // Frame
		gunModel[53] = new ModelRendererTurbo(this, 42, 125, textureX, textureY); // Frame
		gunModel[54] = new ModelRendererTurbo(this, 142, 79, textureX, textureY); // Frame
		gunModel[55] = new ModelRendererTurbo(this, 58, 72, textureX, textureY); // Frame
		gunModel[56] = new ModelRendererTurbo(this, 58, 81, textureX, textureY); // Frame
		gunModel[57] = new ModelRendererTurbo(this, 90, 105, textureX, textureY); // Frame
		gunModel[58] = new ModelRendererTurbo(this, 40, 97, textureX, textureY); // Frame
		gunModel[59] = new ModelRendererTurbo(this, 58, 97, textureX, textureY); // Frame
		gunModel[60] = new ModelRendererTurbo(this, 0, 42, textureX, textureY); // Frame
		gunModel[61] = new ModelRendererTurbo(this, 92, 41, textureX, textureY); // Frame
		gunModel[62] = new ModelRendererTurbo(this, 44, 42, textureX, textureY); // Frame
		gunModel[63] = new ModelRendererTurbo(this, 38, 49, textureX, textureY); // Frame
		gunModel[64] = new ModelRendererTurbo(this, 0, 49, textureX, textureY); // Frame
		gunModel[65] = new ModelRendererTurbo(this, 162, 86, textureX, textureY); // Frame
		gunModel[66] = new ModelRendererTurbo(this, 94, 0, textureX, textureY); // Frame rail
		gunModel[67] = new ModelRendererTurbo(this, 94, 7, textureX, textureY); // Frame rail
		gunModel[68] = new ModelRendererTurbo(this, 92, 14, textureX, textureY); // Frame rail
		gunModel[69] = new ModelRendererTurbo(this, 0, 63, textureX, textureY); // Accessory rail
		gunModel[70] = new ModelRendererTurbo(this, 104, 63, textureX, textureY); // Accessory rail
		gunModel[71] = new ModelRendererTurbo(this, 66, 67, textureX, textureY); // Accessory rail
		gunModel[72] = new ModelRendererTurbo(this, 140, 129, textureX, textureY); // Rail bracket
		gunModel[73] = new ModelRendererTurbo(this, 140, 121, textureX, textureY); // Rail bracket
		gunModel[74] = new ModelRendererTurbo(this, 154, 129, textureX, textureY); // Rail bracket
		gunModel[75] = new ModelRendererTurbo(this, 14, 135, textureX, textureY); // Rear block
		gunModel[76] = new ModelRendererTurbo(this, 56, 115, textureX, textureY); // Rear block
		gunModel[77] = new ModelRendererTurbo(this, 84, 135, textureX, textureY); // Rear block
		gunModel[78] = new ModelRendererTurbo(this, 56, 136, textureX, textureY); // Rear knob
		gunModel[79] = new ModelRendererTurbo(this, 98, 130, textureX, textureY); // Rear knob
		gunModel[80] = new ModelRendererTurbo(this, 112, 130, textureX, textureY); // Rear knob
		gunModel[81] = new ModelRendererTurbo(this, 126, 130, textureX, textureY); // Rear knob
		gunModel[82] = new ModelRendererTurbo(this, 140, 136, textureX, textureY); // Rear knob
		gunModel[83] = new ModelRendererTurbo(this, 72, 88, textureX, textureY); // Beavertail
		gunModel[84] = new ModelRendererTurbo(this, 28, 133, textureX, textureY); // Beavertail
		gunModel[85] = new ModelRendererTurbo(this, 166, 120, textureX, textureY); // Beavertail
		gunModel[86] = new ModelRendererTurbo(this, 86, 72, textureX, textureY); // Beavertail
		gunModel[87] = new ModelRendererTurbo(this, 152, 136, textureX, textureY); // Beavertail
		gunModel[88] = new ModelRendererTurbo(this, 98, 137, textureX, textureY); // Beavertail
		gunModel[89] = new ModelRendererTurbo(this, 118, 137, textureX, textureY); // Beavertail
		gunModel[90] = new ModelRendererTurbo(this, 164, 136, textureX, textureY); // Beavertail
		gunModel[91] = new ModelRendererTurbo(this, 108, 137, textureX, textureY); // Beavertail
		gunModel[92] = new ModelRendererTurbo(this, 70, 115, textureX, textureY); // Grip
		gunModel[93] = new ModelRendererTurbo(this, 32, 116, textureX, textureY); // Grip
		gunModel[94] = new ModelRendererTurbo(this, 146, 32, textureX, textureY); // Grip
		gunModel[95] = new ModelRendererTurbo(this, 0, 118, textureX, textureY); // Grip
		gunModel[96] = new ModelRendererTurbo(this, 14, 118, textureX, textureY); // Grip
		gunModel[97] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Grip
		gunModel[98] = new ModelRendererTurbo(this, 84, 119, textureX, textureY); // Grip
		gunModel[99] = new ModelRendererTurbo(this, 152, 120, textureX, textureY); // Grip
		gunModel[100] = new ModelRendererTurbo(this, 0, 68, textureX, textureY); // Grip
		gunModel[101] = new ModelRendererTurbo(this, 98, 121, textureX, textureY); // Grip
		gunModel[102] = new ModelRendererTurbo(this, 112, 121, textureX, textureY); // Grip
		gunModel[103] = new ModelRendererTurbo(this, 72, 58, textureX, textureY); // Grip
		gunModel[104] = new ModelRendererTurbo(this, 126, 121, textureX, textureY); // Grip
		gunModel[105] = new ModelRendererTurbo(this, 70, 124, textureX, textureY); // Grip
		gunModel[106] = new ModelRendererTurbo(this, 76, 49, textureX, textureY); // Grip
		gunModel[107] = new ModelRendererTurbo(this, 0, 127, textureX, textureY); // Grip
		gunModel[108] = new ModelRendererTurbo(this, 14, 127, textureX, textureY); // Grip
		gunModel[109] = new ModelRendererTurbo(this, 110, 49, textureX, textureY); // Grip
		gunModel[110] = new ModelRendererTurbo(this, 98, 68, textureX, textureY); // Grip panel
		gunModel[111] = new ModelRendererTurbo(this, 146, 21, textureX, textureY); // Grip panel
		gunModel[112] = new ModelRendererTurbo(this, 144, 49, textureX, textureY); // Grip panel
		gunModel[113] = new ModelRendererTurbo(this, 144, 59, textureX, textureY); // Grip panel
		gunModel[114] = new ModelRendererTurbo(this, 34, 62, textureX, textureY); // Grip panel
		gunModel[115] = new ModelRendererTurbo(this, 42, 133, textureX, textureY); // Screw
		gunModel[116] = new ModelRendererTurbo(this, 70, 133, textureX, textureY); // Screw
		gunModel[117] = new ModelRendererTurbo(this, 0, 135, textureX, textureY); // Screw
		gunModel[118] = new ModelRendererTurbo(this, 136, 41, textureX, textureY); // Grip base
		gunModel[119] = new ModelRendererTurbo(this, 128, 137, textureX, textureY); // Guard post
		gunModel[120] = new ModelRendererTurbo(this, 136, 63, textureX, textureY); // Guard post
		gunModel[121] = new ModelRendererTurbo(this, 16, 145, textureX, textureY); // Guard post
		gunModel[122] = new ModelRendererTurbo(this, 40, 93, textureX, textureY); // Guard eye
		gunModel[123] = new ModelRendererTurbo(this, 28, 140, textureX, textureY); // Guard eye
		gunModel[124] = new ModelRendererTurbo(this, 38, 140, textureX, textureY); // Guard eye
		gunModel[125] = new ModelRendererTurbo(this, 68, 140, textureX, textureY); // Trigger guard
		gunModel[126] = new ModelRendererTurbo(this, 16, 115, textureX, textureY); // Trigger guard
		gunModel[127] = new ModelRendererTurbo(this, 104, 58, textureX, textureY); // Trigger guard
		gunModel[128] = new ModelRendererTurbo(this, 66, 62, textureX, textureY); // Trigger guard
		gunModel[129] = new ModelRendererTurbo(this, 32, 108, textureX, textureY); // Trigger guard
		gunModel[130] = new ModelRendererTurbo(this, 168, 127, textureX, textureY); // Trigger
		gunModel[131] = new ModelRendererTurbo(this, 168, 142, textureX, textureY); // Trigger
		gunModel[132] = new ModelRendererTurbo(this, 34, 144, textureX, textureY); // Trigger
		gunModel[133] = new ModelRendererTurbo(this, 108, 107, textureX, textureY); // Frame pin
		gunModel[134] = new ModelRendererTurbo(this, 16, 108, textureX, textureY); // Frame pin
		gunModel[135] = new ModelRendererTurbo(this, 88, 112, textureX, textureY); // Frame pin
		gunModel[136] = new ModelRendererTurbo(this, 14, 141, textureX, textureY); // Guard stud
		gunModel[137] = new ModelRendererTurbo(this, 78, 141, textureX, textureY); // Guard stud
		gunModel[138] = new ModelRendererTurbo(this, 14, 141, textureX, textureY); // Guard stud
		gunModel[139] = new ModelRendererTurbo(this, 158, 113, textureX, textureY); // Grip stud
		gunModel[140] = new ModelRendererTurbo(this, 104, 114, textureX, textureY); // Grip stud
		gunModel[141] = new ModelRendererTurbo(this, 158, 113, textureX, textureY); // Grip stud
		gunModel[142] = new ModelRendererTurbo(this, 120, 114, textureX, textureY); // Safety pin
		gunModel[143] = new ModelRendererTurbo(this, 136, 114, textureX, textureY); // Safety pin
		gunModel[144] = new ModelRendererTurbo(this, 120, 114, textureX, textureY); // Safety pin
		gunModel[145] = new ModelRendererTurbo(this, 86, 86, textureX, textureY); // Safety lever
		gunModel[146] = new ModelRendererTurbo(this, 56, 128, textureX, textureY); // Safety lever
		gunModel[147] = new ModelRendererTurbo(this, 142, 106, textureX, textureY); // Safety lever

		gunModel[0].addShapeBox(6.945F, -4.155F, -0.119F, 3, 1, 2, 0F, 0F, 0F, 0F, -2.563F, 0F, 0F, -2.563F, 0F, -1.762F, 0F, 0F, -1.762F, 0F, -0.827F, -0.046F, -2.563F, -0.827F, -0.046F, -2.563F, -0.827F, -1.808F, 0F, -0.827F, -1.808F); // Muzzle
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(6.945F, -4.155F, 0.073F, 3, 1, 2, 0F, 0F, 0F, -0.046F, -2.563F, 0F, -0.046F, -2.563F, -0.12F, -1.747F, 0F, -0.12F, -1.747F, 0F, -0.827F, 0F, -2.563F, -0.827F, 0F, -2.563F, -0.754F, -1.873F, 0F, -0.754F, -1.873F); // Muzzle
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(6.945F, -4.035F, 0.2F, 3, 1, 2, 0F, 0F, 0F, -0.126F, -2.563F, 0F, -0.126F, -2.563F, -0.207F, -1.755F, 0F, -0.207F, -1.755F, 0F, -0.874F, 0F, -2.563F, -0.874F, 0F, -2.563F, -0.747F, -1.927F, 0F, -0.747F, -1.927F); // Muzzle
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(6.945F, -3.828F, 0.273F, 3, 1, 2, 0F, 0F, 0F, -0.172F, -2.563F, 0F, -0.172F, -2.563F, -0.238F, -1.828F, 0F, -0.238F, -1.828F, 0F, -0.954F, 0F, -2.563F, -0.954F, 0F, -2.563F, -0.808F, -2F, 0F, -0.808F, -2F); // Muzzle
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(6.945F, -3.636F, 0.2F, 3, 1, 2, 0F, 0F, -0.046F, -0.245F, -2.563F, -0.046F, -0.245F, -2.563F, -0.253F, -1.874F, 0F, -0.253F, -1.874F, 0F, -1F, -0.073F, -2.563F, -1F, -0.073F, -2.563F, -0.873F, -2F, 0F, -0.873F, -2F); // Muzzle
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(6.945F, -3.509F, 0.073F, 3, 1, 2, 0F, 0F, -0.126F, -0.253F, -2.563F, -0.126F, -0.253F, -2.563F, -0.245F, -1.954F, 0F, -0.245F, -1.954F, 0F, -1F, -0.127F, -2.563F, -1F, -0.127F, -2.563F, -0.927F, -2F, 0F, -0.927F, -2F); // Muzzle
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(6.945F, -3.436F, -0.119F, 3, 1, 2, 0F, 0F, -0.172F, -0.238F, -2.563F, -0.172F, -0.238F, -2.563F, -0.172F, -2F, 0F, -0.172F, -2F, 0F, -1F, -0.192F, -2.563F, -1F, -0.192F, -2.563F, -1F, -1.954F, 0F, -1F, -1.954F); // Muzzle
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(6.945F, -3.509F, -0.326F, 3, 1, 2, 0F, 0F, -0.245F, -0.207F, -2.563F, -0.245F, -0.207F, -2.563F, -0.126F, -2F, 0F, -0.126F, -2F, 0F, -0.927F, -0.253F, -2.563F, -0.927F, -0.253F, -2.563F, -1F, -1.874F, 0F, -1F, -1.874F); // Muzzle
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(6.945F, -3.636F, -0.445F, 3, 1, 2, 0F, 0F, -0.253F, -0.119F, -2.563F, -0.253F, -0.119F, -2.563F, -0.046F, -2F, 0F, -0.046F, -2F, 0F, -0.873F, -0.245F, -2.563F, -0.873F, -0.245F, -2.563F, -1F, -1.828F, 0F, -1F, -1.828F); // Muzzle
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(6.945F, -3.828F, -0.445F, 3, 1, 2, 0F, 0F, -0.238F, 0F, -2.563F, -0.238F, 0F, -2.563F, 0F, -2F, 0F, 0F, -2F, 0F, -0.808F, -0.172F, -2.563F, -0.808F, -0.172F, -2.563F, -0.954F, -1.828F, 0F, -0.954F, -1.828F); // Muzzle
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(6.945F, -4.035F, -0.445F, 3, 1, 2, 0F, 0F, -0.207F, 0F, -2.563F, -0.207F, 0F, -2.563F, 0F, -1.881F, 0F, 0F, -1.881F, 0F, -0.747F, -0.172F, -2.563F, -0.747F, -0.172F, -2.563F, -0.874F, -1.755F, 0F, -0.874F, -1.755F); // Muzzle
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(6.945F, -4.155F, -0.326F, 3, 1, 2, 0F, 0F, -0.12F, 0F, -2.563F, -0.12F, 0F, -2.563F, 0F, -1.793F, 0F, 0F, -1.793F, 0F, -0.754F, -0.126F, -2.563F, -0.754F, -0.126F, -2.563F, -0.827F, -1.747F, 0F, -0.827F, -1.747F); // Muzzle
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(7.073F, -3.991F, -0.206F, 1, 1, 3, 0F, 0F, 0F, -0.13F, -0.964F, 0F, -0.13F, -0.964F, 0F, -2.718F, 0F, 0F, -2.718F, 0F, -0.924F, 0F, -0.964F, -0.924F, 0F, -0.964F, -0.924F, -2.588F, 0F, -0.924F, -2.588F); // Bore
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(7.073F, -3.915F, -0.282F, 1, 1, 3, 0F, 0F, 0F, -0.076F, -0.964F, 0F, -0.076F, -0.964F, 0F, -2.512F, 0F, 0F, -2.512F, 0F, -0.87F, 0F, -0.964F, -0.87F, 0F, -0.964F, -0.87F, -2.436F, 0F, -0.87F, -2.436F); // Bore
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(7.073F, -3.785F, -0.282F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.964F, 0F, 0F, -0.964F, 0F, -2.436F, 0F, 0F, -2.436F, 0F, -0.849F, 0F, -0.964F, -0.849F, 0F, -0.964F, -0.849F, -2.436F, 0F, -0.849F, -2.436F); // Bore
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(7.073F, -3.634F, -0.282F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.964F, 0F, 0F, -0.964F, 0F, -2.436F, 0F, 0F, -2.436F, 0F, -0.869F, -0.076F, -0.964F, -0.869F, -0.076F, -0.964F, -0.869F, -2.512F, 0F, -0.869F, -2.512F); // Bore
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(7.073F, -3.503F, -0.206F, 1, 1, 3, 0F, 0F, 0F, 0F, -0.964F, 0F, 0F, -0.964F, 0F, -2.588F, 0F, 0F, -2.588F, 0F, -0.924F, -0.13F, -0.964F, -0.924F, -0.13F, -0.964F, -0.924F, -2.718F, 0F, -0.924F, -2.718F); // Bore
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(7.091F, -3.791F, -0.082F, 1, 1, 1, 0F, 0F, 0F, -0.048F, -0.818F, 0F, -0.048F, -0.818F, 0F, -0.884F, 0F, 0F, -0.884F, 0F, -0.952F, 0F, -0.818F, -0.952F, 0F, -0.818F, -0.952F, -0.836F, 0F, -0.952F, -0.836F); // Emitter
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(7.091F, -3.743F, -0.082F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.818F, 0F, 0F, -0.818F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -0.932F, 0F, -0.818F, -0.932F, 0F, -0.818F, -0.932F, -0.836F, 0F, -0.932F, -0.836F); // Emitter
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(7.091F, -3.675F, -0.082F, 1, 1, 1, 0F, 0F, 0F, 0F, -0.818F, 0F, 0F, -0.818F, 0F, -0.836F, 0F, 0F, -0.836F, 0F, -0.952F, -0.048F, -0.818F, -0.952F, -0.048F, -0.818F, -0.952F, -0.884F, 0F, -0.952F, -0.884F); // Emitter
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(6.745F, -4.491F, -0.655F, 2, 1, 7, 0F, 0F, 0F, -0.037F, -1.763F, 0F, -0.037F, -1.763F, 0F, -5.727F, 0F, 0F, -5.727F, 0F, -0.954F, 0F, -1.763F, -0.954F, 0F, -1.763F, -0.954F, -5.69F, 0F, -0.954F, -5.69F); // Slide front
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(6.745F, -4.445F, -0.655F, 2, 6, 7, 0F, 0F, 0F, 0F, -1.763F, 0F, 0F, -1.763F, 0F, -5.69F, 0F, 0F, -5.69F, 0F, -4.855F, 0F, -1.763F, -4.855F, 0F, -1.763F, -4.855F, -5.69F, 0F, -4.855F, -5.69F); // Slide front
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(6.745F, -3.3F, -0.655F, 2, 1, 7, 0F, 0F, 0F, 0F, -1.763F, 0F, 0F, -1.763F, 0F, -5.69F, 0F, 0F, -5.69F, 0F, -0.955F, -0.037F, -1.763F, -0.955F, -0.037F, -1.763F, -0.955F, -5.727F, 0F, -0.955F, -5.727F); // Slide front
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(-1.082F, -4.473F, -0.627F, 40, 7, 7, 0F, 0F, 0F, 0F, -32.173F, 0F, 0F, -32.173F, 0F, -5.746F, 0F, 0F, -5.746F, 0F, -5.782F, 0F, -32.173F, -5.782F, 0F, -32.173F, -5.782F, -5.746F, 0F, -5.782F, -5.746F); // Slide
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(5.636F, -5.118F, -0.4F, 1, 5, 4, 0F, 0F, -0.045F, 0F, -1F, 0F, -0.036F, -1F, 0F, -3.236F, 0F, -0.045F, -3.2F, -0.682F, -4.355F, 0F, -0.318F, -4.4F, -0.036F, -0.318F, -4.4F, -3.236F, -0.682F, -4.355F, -3.2F); // Slide ramp
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(5.636F, -5.073F, -0.4F, 3, 5, 4, 0F, 0F, -0.564F, 0F, -3F, 0F, 0F, -3F, 0F, -3.2F, 0F, -0.564F, -3.2F, -0.729F, -4.436F, 0F, -2.271F, -4.4F, 0F, -2.271F, -4.4F, -3.2F, -0.729F, -4.436F, -3.2F); // Slide ramp
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(5.636F, -4.509F, -0.4F, 4, 1, 4, 0F, 0F, 0F, 0F, -3.298F, 0F, 0F, -3.298F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -0.955F, -0.036F, -3.298F, -0.955F, -0.036F, -3.298F, -0.955F, -3.236F, 0F, -0.955F, -3.236F); // Slide ramp
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(4.255F, -5.355F, -0.627F, 7, 1, 7, 0F, 0F, 0F, -0.116F, -5.619F, 0F, -0.116F, -5.619F, 0F, -5.862F, 0F, 0F, -5.862F, 0F, -0.854F, 0F, -5.619F, -0.854F, 0F, -5.619F, -0.854F, -5.746F, 0F, -0.854F, -5.746F); // Slide top
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(4.255F, -5.209F, -0.627F, 7, 4, 7, 0F, 0F, 0F, 0F, -5.619F, 0F, 0F, -5.619F, 0F, -5.746F, 0F, 0F, -5.746F, 0F, -3.255F, 0F, -5.619F, -3.255F, 0F, -5.619F, -3.255F, -5.746F, 0F, -3.255F, -5.746F); // Slide top
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(4.073F, -5.536F, -0.627F, 1, 2, 7, 0F, 0F, -0.145F, 0F, -1F, 0F, -0.116F, -1F, 0F, -5.862F, 0F, -0.145F, -5.746F, -0.182F, -1.673F, 0F, -0.818F, -1.819F, -0.116F, -0.818F, -1.819F, -5.862F, -0.182F, -1.673F, -5.746F); // Slide top
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(4.073F, -5.391F, -0.627F, 2, 5, 7, 0F, 0F, 0F, 0F, -1.818F, -0.182F, 0F, -1.818F, -0.182F, -5.746F, 0F, 0F, -5.746F, 0F, -4.073F, 0F, -1.818F, -4.073F, 0F, -1.818F, -4.073F, -5.746F, 0F, -4.073F, -5.746F); // Slide top
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(0.273F, -5.536F, -0.627F, 20, 1, 7, 0F, 0F, -0.036F, -0.116F, -16.2F, 0F, -0.116F, -16.2F, 0F, -5.862F, 0F, -0.036F, -5.862F, 0F, -0.819F, 0F, -16.2F, -0.855F, 0F, -16.2F, -0.855F, -5.746F, 0F, -0.819F, -5.746F); // Slide top
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(0.273F, -5.391F, -0.627F, 20, 5, 7, 0F, 0F, -0.036F, 0F, -16.2F, 0F, 0F, -16.2F, 0F, -5.746F, 0F, -0.036F, -5.746F, 0F, -4.073F, 0F, -16.2F, -4.073F, 0F, -16.2F, -4.073F, -5.746F, 0F, -4.073F, -5.746F); // Slide top
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(-0.2F, -5.5F, -0.627F, 1, 3, 7, 0F, -0.473F, 0F, -0.116F, -0.527F, -0.145F, 0F, -0.527F, -0.145F, -5.746F, -0.473F, 0F, -5.862F, 0F, -2.836F, -0.116F, -1F, -2.691F, 0F, -1F, -2.691F, -5.746F, 0F, -2.836F, -5.862F); // Slide top
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(-0.2F, -5.355F, -0.627F, 3, 5, 7, 0F, 0F, -0.164F, 0F, -2.527F, 0F, 0F, -2.527F, 0F, -5.746F, 0F, -0.164F, -5.746F, 0F, -4.109F, 0F, -2.527F, -4.109F, 0F, -2.527F, -4.109F, -5.746F, 0F, -4.109F, -5.746F); // Slide top
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(-0.5F, -5.336F, -0.627F, 2, 1, 7, 0F, 0F, -0.027F, -0.116F, -1.7F, 0F, -0.116F, -1.7F, 0F, -5.862F, 0F, -0.027F, -5.862F, 0F, -0.828F, 0F, -1.7F, -0.855F, 0F, -1.7F, -0.855F, -5.746F, 0F, -0.828F, -5.746F); // Slide top
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(-0.5F, -5.191F, -0.627F, 2, 4, 7, 0F, 0F, -0.027F, 0F, -1.7F, 0F, 0F, -1.7F, 0F, -5.746F, 0F, -0.027F, -5.746F, 0F, -3.273F, 0F, -1.7F, -3.273F, 0F, -1.7F, -3.273F, -5.746F, 0F, -3.273F, -5.746F); // Slide top
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(-1.102F, -5.309F, -0.627F, 1, 5, 7, 0F, -0.602F, 0F, -0.116F, -0.398F, -0.145F, 0F, -0.398F, -0.145F, -5.746F, -0.602F, 0F, -5.862F, 0F, -4.191F, -0.116F, -1F, -4.046F, 0F, -1F, -4.046F, -5.746F, 0F, -4.191F, -5.862F); // Slide top
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(-1.129F, -5.164F, -0.647F, 4, 5, 7, 0F, -0.629F, 0F, 0F, -3.371F, -0.7F, 0F, -3.371F, -0.7F, -5.706F, -0.629F, 0F, -5.706F, 0F, -4.191F, 0F, -4F, -4.291F, 0F, -4F, -4.291F, -5.706F, 0F, -4.191F, -5.706F); // Slide top
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(0.309F, -5.051F, -0.664F, 2, 8, 7, 0F, -0.618F, 0F, 0F, -1.2F, -0.084F, 0F, -1.2F, -0.084F, -5.672F, -0.618F, 0F, -5.672F, 0F, -6.654F, 0F, -1.818F, -6.571F, 0F, -1.818F, -6.571F, -5.672F, 0F, -6.654F, -5.672F); // Cooling fin
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(-0.218F, -5.051F, -0.664F, 2, 8, 7, 0F, -0.618F, 0F, 0F, -1.2F, -0.084F, 0F, -1.2F, -0.084F, -5.672F, -0.618F, 0F, -5.672F, 0F, -6.654F, 0F, -1.818F, -6.571F, 0F, -1.818F, -6.571F, -5.672F, 0F, -6.654F, -5.672F); // Cooling fin
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(-0.745F, -5.051F, -0.664F, 2, 8, 7, 0F, -0.618F, 0F, 0F, -1.2F, -0.084F, 0F, -1.2F, -0.084F, -5.672F, -0.618F, 0F, -5.672F, 0F, -6.654F, 0F, -1.819F, -6.571F, 0F, -1.819F, -6.571F, -5.672F, 0F, -6.654F, -5.672F); // Cooling fin
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(-0.727F, -3.618F, -0.718F, 38, 1, 8, 0F, 0F, 0F, -0.043F, -30.528F, 0F, -0.043F, -30.528F, 0F, -6.607F, 0F, 0F, -6.607F, 0F, -0.946F, 0F, -30.528F, -0.946F, 0F, -30.528F, -0.946F, -6.564F, 0F, -0.946F, -6.564F); // Slide rail
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(-0.727F, -3.564F, -0.718F, 38, 2, 8, 0F, 0F, 0F, 0F, -30.528F, 0F, 0F, -30.528F, 0F, -6.564F, 0F, 0F, -6.564F, 0F, -1.781F, 0F, -30.528F, -1.781F, 0F, -30.528F, -1.781F, -6.564F, 0F, -1.781F, -6.564F); // Slide rail
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(-0.727F, -3.345F, -0.718F, 38, 1, 8, 0F, 0F, 0F, 0F, -30.528F, 0F, 0F, -30.528F, 0F, -6.564F, 0F, 0F, -6.564F, 0F, -0.946F, -0.043F, -30.528F, -0.946F, -0.043F, -30.528F, -0.946F, -6.607F, 0F, -0.946F, -6.607F); // Slide rail
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(-1.093F, -3.618F, -0.718F, 2, 1, 8, 0F, 0F, -0.045F, -0.043F, -1.634F, 0F, -0.043F, -1.634F, 0F, -6.607F, 0F, -0.045F, -6.607F, 0F, -0.9F, 0F, -1.634F, -0.946F, 0F, -1.634F, -0.946F, -6.564F, 0F, -0.9F, -6.564F); // Slide rail
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(-1.093F, -3.564F, -0.718F, 2, 2, 8, 0F, 0F, -0.046F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -6.564F, 0F, -0.046F, -6.564F, 0F, -1.781F, 0F, -1.634F, -1.781F, 0F, -1.634F, -1.781F, -6.564F, 0F, -1.781F, -6.564F); // Slide rail
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(-1.093F, -3.345F, -0.718F, 2, 1, 8, 0F, 0F, 0F, 0F, -1.634F, 0F, 0F, -1.634F, 0F, -6.564F, 0F, 0F, -6.564F, 0F, -0.946F, -0.043F, -1.634F, -0.946F, -0.043F, -1.634F, -0.946F, -6.607F, 0F, -0.946F, -6.607F); // Slide rail
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(6.927F, -3.255F, -0.545F, 1, 1, 6, 0F, 0F, 0F, -0.05F, -0.927F, 0F, -0.05F, -0.927F, 0F, -4.96F, 0F, 0F, -4.96F, 0F, -0.936F, 0F, -0.927F, -0.936F, 0F, -0.927F, -0.936F, -4.91F, 0F, -0.936F, -4.91F); // Frame
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(6.927F, -3.191F, -0.545F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.927F, 0F, 0F, -1.927F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -1.645F, 0F, -1.927F, -1.845F, 0F, -1.927F, -1.845F, -4.91F, 0F, -1.645F, -4.91F); // Frame
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(6.927F, -3.036F, -0.545F, 1, 2, 6, 0F, -0.073F, 0F, 0F, -0.927F, -0.063F, -0.05F, -0.927F, -0.063F, -4.96F, -0.073F, 0F, -4.91F, 0F, -1.8F, 0F, -1F, -1.737F, -0.05F, -1F, -1.737F, -4.96F, 0F, -1.8F, -4.91F); // Frame
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(6.682F, -3.255F, -0.545F, 2, 1, 6, 0F, 0F, 0F, -0.05F, -1.755F, 0F, -0.05F, -1.755F, 0F, -4.96F, 0F, 0F, -4.96F, 0F, -0.936F, 0F, -1.755F, -0.936F, 0F, -1.755F, -0.936F, -4.91F, 0F, -0.936F, -4.91F); // Frame
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(6.682F, -3.191F, -0.545F, 2, 3, 6, 0F, 0F, 0F, 0F, -1.755F, 0F, 0F, -1.755F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -2.509F, 0F, -1.755F, -2.645F, 0F, -1.755F, -2.645F, -4.91F, 0F, -2.509F, -4.91F); // Frame
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(6.682F, -2.836F, -0.545F, 1, 2, 6, 0F, -0.245F, 0F, 0F, -0.755F, -0.063F, -0.05F, -0.755F, -0.063F, -4.96F, -0.245F, 0F, -4.91F, 0F, -1.864F, 0F, -1F, -1.8F, -0.05F, -1F, -1.8F, -4.96F, 0F, -1.864F, -4.91F); // Frame
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(5.091F, -3.255F, -0.545F, 8, 1, 6, 0F, 0F, 0F, -0.05F, -6.409F, 0F, -0.05F, -6.409F, 0F, -4.96F, 0F, 0F, -4.96F, 0F, -0.936F, 0F, -6.409F, -0.936F, 0F, -6.409F, -0.936F, -4.91F, 0F, -0.936F, -4.91F); // Frame
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(5.091F, -3.191F, -0.545F, 8, 3, 6, 0F, 0F, 0F, 0F, -6.409F, 0F, 0F, -6.409F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -2.473F, 0F, -6.409F, -2.509F, 0F, -6.409F, -2.509F, -4.91F, 0F, -2.473F, -4.91F); // Frame
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(5.091F, -2.7F, -0.545F, 8, 1, 6, 0F, 0F, -0.036F, 0F, -6.409F, 0F, 0F, -6.409F, 0F, -4.91F, 0F, -0.036F, -4.91F, 0F, -0.9F, -0.05F, -6.409F, -0.936F, -0.05F, -6.409F, -0.936F, -4.96F, 0F, -0.9F, -4.96F); // Frame
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(4.636F, -3.255F, -0.545F, 3, 1, 6, 0F, 0F, 0F, -0.05F, -2.545F, 0F, -0.05F, -2.545F, 0F, -4.96F, 0F, 0F, -4.96F, 0F, -0.936F, 0F, -2.545F, -0.936F, 0F, -2.545F, -0.936F, -4.91F, 0F, -0.936F, -4.91F); // Frame
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(4.636F, -3.191F, -0.545F, 3, 3, 6, 0F, 0F, 0F, 0F, -2.545F, 0F, 0F, -2.545F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -2.627F, 0F, -2.545F, -2.473F, 0F, -2.545F, -2.473F, -4.91F, 0F, -2.627F, -4.91F); // Frame
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(4.636F, -2.818F, -0.545F, 1, 3, 6, 0F, 0F, -0.063F, -0.05F, -1F, 0F, 0F, -1F, 0F, -4.91F, 0F, -0.063F, -4.96F, -0.455F, -2.782F, -0.05F, -0.545F, -2.846F, 0F, -0.545F, -2.846F, -4.91F, -0.455F, -2.782F, -4.96F); // Frame
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(1.455F, -3.255F, -0.545F, 16, 1, 6, 0F, 0F, 0F, -0.05F, -12.819F, 0F, -0.05F, -12.819F, 0F, -4.96F, 0F, 0F, -4.96F, 0F, -0.936F, 0F, -12.819F, -0.936F, 0F, -12.819F, -0.936F, -4.91F, 0F, -0.936F, -4.91F); // Frame
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(1.455F, -3.191F, -0.545F, 16, 2, 6, 0F, 0F, 0F, 0F, -12.819F, 0F, 0F, -12.819F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -1.645F, 0F, -12.819F, -1.627F, 0F, -12.819F, -1.627F, -4.91F, 0F, -1.645F, -4.91F); // Frame
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(1.455F, -2.836F, -0.545F, 16, 1, 6, 0F, 0F, 0F, 0F, -12.819F, -0.018F, 0F, -12.819F, -0.018F, -4.91F, 0F, 0F, -4.91F, 0F, -0.937F, -0.05F, -12.819F, -0.919F, -0.05F, -12.819F, -0.919F, -4.96F, 0F, -0.937F, -4.96F); // Frame
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(-1.127F, -3.255F, -0.545F, 13, 1, 6, 0F, 0F, 0F, -0.05F, -10.418F, 0F, -0.05F, -10.418F, 0F, -4.96F, 0F, 0F, -4.96F, 0F, -0.936F, 0F, -10.418F, -0.936F, 0F, -10.418F, -0.936F, -4.91F, 0F, -0.936F, -4.91F); // Frame
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(-1.127F, -3.191F, -0.545F, 13, 2, 6, 0F, 0F, 0F, 0F, -10.418F, 0F, 0F, -10.418F, 0F, -4.91F, 0F, 0F, -4.91F, 0F, -1.773F, 0F, -10.418F, -1.645F, 0F, -10.418F, -1.645F, -4.91F, 0F, -1.773F, -4.91F); // Frame
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(-1.127F, -2.964F, -0.545F, 1, 13, 6, 0F, 0F, -0.064F, -0.05F, -1F, 0F, 0F, -1F, 0F, -4.91F, 0F, -0.064F, -4.96F, -2.582F, -12.809F, -0.05F, 1.582F, -12.872F, 0F, 1.582F, -12.872F, -4.91F, -2.582F, -12.809F, -4.96F); // Frame
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(-1.091F, -3.209F, -0.582F, 26, 1, 6, 0F, 0F, 0F, -0.029F, -20.8F, 0F, -0.029F, -20.8F, 0F, -4.865F, 0F, 0F, -4.865F, 0F, -0.964F, 0F, -20.8F, -0.964F, 0F, -20.8F, -0.964F, -4.836F, 0F, -0.964F, -4.836F); // Frame rail
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(-1.091F, -3.173F, -0.582F, 26, 1, 6, 0F, 0F, 0F, 0F, -20.8F, 0F, 0F, -20.8F, 0F, -4.836F, 0F, 0F, -4.836F, 0F, -0.809F, 0F, -20.8F, -0.809F, 0F, -20.8F, -0.809F, -4.836F, 0F, -0.809F, -4.836F); // Frame rail
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(-1.091F, -2.982F, -0.582F, 26, 1, 6, 0F, 0F, 0F, 0F, -20.8F, 0F, 0F, -20.8F, 0F, -4.836F, 0F, 0F, -4.836F, 0F, -0.963F, -0.029F, -20.8F, -0.963F, -0.029F, -20.8F, -0.963F, -4.865F, 0F, -0.963F, -4.865F); // Frame rail
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(4.164F, -2.627F, -0.309F, 12, 1, 4, 0F, 0F, 0F, -0.036F, -9.709F, 0F, -0.036F, -9.709F, 0F, -3.418F, 0F, 0F, -3.418F, 0F, -0.955F, 0F, -9.709F, -0.955F, 0F, -9.709F, -0.955F, -3.382F, 0F, -0.955F, -3.382F); // Accessory rail
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(4.164F, -2.582F, -0.309F, 12, 1, 4, 0F, 0F, 0F, 0F, -9.709F, 0F, 0F, -9.709F, 0F, -3.382F, 0F, 0F, -3.382F, 0F, -0.845F, 0F, -9.709F, -0.845F, 0F, -9.709F, -0.845F, -3.382F, 0F, -0.845F, -3.382F); // Accessory rail
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(4.164F, -2.427F, -0.309F, 12, 1, 4, 0F, 0F, 0F, 0F, -9.709F, 0F, 0F, -9.709F, 0F, -3.382F, 0F, 0F, -3.382F, 0F, -0.955F, -0.036F, -9.709F, -0.955F, -0.036F, -9.709F, -0.955F, -3.418F, 0F, -0.955F, -3.418F); // Accessory rail
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		gunModel[72].addShapeBox(5.636F, -2.591F, -0.4F, 3, 3, 4, 0F, 0F, 0F, 0F, -2.636F, 0F, 0F, -2.636F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -2.554F, 0F, -2.636F, -2.836F, 0F, -2.636F, -2.836F, -3.2F, 0F, -2.554F, -3.2F); // Rail bracket
		gunModel[72].setRotationPoint(0F, 0F, 0F);

		gunModel[73].addShapeBox(5.345F, -2.591F, -0.4F, 2, 3, 4, 0F, 0F, 0F, 0F, -1.709F, 0F, 0F, -1.709F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -2.545F, 0F, -1.709F, -2.554F, 0F, -1.709F, -2.554F, -3.2F, 0F, -2.545F, -3.2F); // Rail bracket
		gunModel[73].setRotationPoint(0F, 0F, 0F);

		gunModel[74].addShapeBox(5.036F, -2.591F, -0.4F, 3, 3, 4, 0F, 0F, 0F, 0F, -2.691F, 0F, 0F, -2.691F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -2.8F, 0F, -2.691F, -2.545F, 0F, -2.691F, -2.545F, -3.2F, 0F, -2.8F, -3.2F); // Rail bracket
		gunModel[74].setRotationPoint(0F, 0F, 0F);

		gunModel[75].addShapeBox(-1.382F, -4.445F, -0.436F, 2, 1, 5, 0F, 0F, -0.054F, -0.058F, -1.673F, 0F, -0.058F, -1.673F, 0F, -4.186F, 0F, -0.054F, -4.186F, 0F, -0.873F, 0F, -1.673F, -0.928F, 0F, -1.673F, -0.928F, -4.128F, 0F, -0.873F, -4.128F); // Rear block
		gunModel[75].setRotationPoint(0F, 0F, 0F);

		gunModel[76].addShapeBox(-1.382F, -4.373F, -0.436F, 2, 8, 5, 0F, 0F, -0.055F, 0F, -1.673F, 0F, 0F, -1.673F, 0F, -4.128F, 0F, -0.055F, -4.128F, 0F, -6.582F, 0F, -1.673F, -6.582F, 0F, -1.673F, -6.582F, -4.128F, 0F, -6.582F, -4.128F); // Rear block
		gunModel[76].setRotationPoint(0F, 0F, 0F);

		gunModel[77].addShapeBox(-1.382F, -2.955F, -0.436F, 2, 1, 5, 0F, 0F, 0F, 0F, -1.673F, 0F, 0F, -1.673F, 0F, -4.128F, 0F, 0F, -4.128F, 0F, -0.927F, -0.058F, -1.673F, -0.927F, -0.058F, -1.673F, -0.927F, -4.186F, 0F, -0.927F, -4.186F); // Rear block
		gunModel[77].setRotationPoint(0F, 0F, 0F);

		gunModel[78].addShapeBox(-1.764F, -4.127F, -0.306F, 2, 2, 4, 0F, 0F, 0F, -0.194F, -1.618F, 0F, -0.194F, -1.618F, 0F, -3.582F, 0F, 0F, -3.582F, 0F, -1.888F, 0F, -1.618F, -1.888F, 0F, -1.618F, -1.888F, -3.388F, 0F, -1.888F, -3.388F); // Rear knob
		gunModel[78].setRotationPoint(0F, 0F, 0F);

		gunModel[79].addShapeBox(-1.764F, -4.015F, -0.418F, 2, 2, 5, 0F, 0F, 0F, -0.112F, -1.618F, 0F, -0.112F, -1.618F, 0F, -4.276F, 0F, 0F, -4.276F, 0F, -1.806F, 0F, -1.618F, -1.806F, 0F, -1.618F, -1.806F, -4.164F, 0F, -1.806F, -4.164F); // Rear knob
		gunModel[79].setRotationPoint(0F, 0F, 0F);

		gunModel[80].addShapeBox(-1.764F, -3.821F, -0.418F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.618F, 0F, 0F, -1.618F, 0F, -4.164F, 0F, 0F, -4.164F, 0F, -1.776F, 0F, -1.618F, -1.776F, 0F, -1.618F, -1.776F, -4.164F, 0F, -1.776F, -4.164F); // Rear knob
		gunModel[80].setRotationPoint(0F, 0F, 0F);

		gunModel[81].addShapeBox(-1.764F, -3.597F, -0.418F, 2, 2, 5, 0F, 0F, 0F, 0F, -1.618F, 0F, 0F, -1.618F, 0F, -4.164F, 0F, 0F, -4.164F, 0F, -1.806F, -0.112F, -1.618F, -1.806F, -0.112F, -1.618F, -1.806F, -4.276F, 0F, -1.806F, -4.276F); // Rear knob
		gunModel[81].setRotationPoint(0F, 0F, 0F);

		gunModel[82].addShapeBox(-1.764F, -3.403F, -0.306F, 2, 2, 4, 0F, 0F, 0F, 0F, -1.618F, 0F, 0F, -1.618F, 0F, -3.388F, 0F, 0F, -3.388F, 0F, -1.888F, -0.194F, -1.618F, -1.888F, -0.194F, -1.618F, -1.888F, -3.582F, 0F, -1.888F, -3.582F); // Rear knob
		gunModel[82].setRotationPoint(0F, 0F, 0F);

		gunModel[83].addShapeBox(-1.136F, -2.918F, -0.364F, 3, 1, 4, 0F, 0F, 0F, -0.044F, -2.5F, 0F, -0.044F, -2.5F, 0F, -3.316F, 0F, 0F, -3.316F, 0F, -0.946F, 0F, -2.5F, -0.946F, 0F, -2.5F, -0.946F, -3.272F, 0F, -0.946F, -3.272F); // Beavertail
		gunModel[83].setRotationPoint(0F, 0F, 0F);

		gunModel[84].addShapeBox(-1.136F, -2.864F, -0.364F, 3, 3, 4, 0F, 0F, 0F, 0F, -2.5F, 0F, 0F, -2.5F, 0F, -3.272F, 0F, 0F, -3.272F, 0F, -2.636F, 0F, -2.5F, -2.418F, 0F, -2.5F, -2.418F, -3.272F, 0F, -2.636F, -3.272F); // Beavertail
		gunModel[84].setRotationPoint(0F, 0F, 0F);

		gunModel[85].addShapeBox(-1.136F, -2.5F, -0.364F, 1, 3, 4, 0F, 0F, -0.055F, -0.044F, -1F, 0F, 0F, -1F, 0F, -3.272F, 0F, -0.055F, -3.316F, -0.5F, -2.727F, -0.044F, -0.5F, -2.782F, 0F, -0.5F, -2.782F, -3.272F, -0.5F, -2.727F, -3.316F); // Beavertail
		gunModel[85].setRotationPoint(0F, 0F, 0F);

		gunModel[86].addShapeBox(-1.364F, -2.918F, -0.364F, 2, 1, 4, 0F, 0F, -0.018F, -0.044F, -1.772F, 0F, -0.044F, -1.772F, 0F, -3.316F, 0F, -0.018F, -3.316F, 0F, -0.927F, 0F, -1.772F, -0.946F, 0F, -1.772F, -0.946F, -3.272F, 0F, -0.927F, -3.272F); // Beavertail
		gunModel[86].setRotationPoint(0F, 0F, 0F);

		gunModel[87].addShapeBox(-1.364F, -2.864F, -0.364F, 2, 2, 4, 0F, 0F, -0.019F, 0F, -1.772F, 0F, 0F, -1.772F, 0F, -3.272F, 0F, -0.019F, -3.272F, 0F, -1.709F, 0F, -1.772F, -1.636F, 0F, -1.772F, -1.636F, -3.272F, 0F, -1.709F, -3.272F); // Beavertail
		gunModel[87].setRotationPoint(0F, 0F, 0F);

		gunModel[88].addShapeBox(-1.364F, -2.573F, -0.364F, 1, 2, 4, 0F, 0F, -0.055F, -0.044F, -1F, 0F, 0F, -1F, 0F, -3.272F, 0F, -0.055F, -3.316F, -0.228F, -1.872F, -0.044F, -0.772F, -1.927F, 0F, -0.772F, -1.927F, -3.272F, -0.228F, -1.872F, -3.316F); // Beavertail
		gunModel[88].setRotationPoint(0F, 0F, 0F);

		gunModel[89].addShapeBox(-1.418F, -2.9F, -0.364F, 1, 1, 4, 0F, 0F, -0.018F, -0.044F, -0.946F, 0F, -0.044F, -0.946F, 0F, -3.316F, 0F, -0.018F, -3.316F, 0F, -0.927F, 0F, -0.946F, -0.945F, 0F, -0.946F, -0.945F, -3.272F, 0F, -0.927F, -3.272F); // Beavertail
		gunModel[89].setRotationPoint(0F, 0F, 0F);

		gunModel[90].addShapeBox(-1.418F, -2.845F, -0.364F, 2, 2, 4, 0F, 0F, -0.018F, 0F, -1.946F, 0F, 0F, -1.946F, 0F, -3.272F, 0F, -0.018F, -3.272F, 0F, -1.964F, 0F, -1.946F, -1.728F, 0F, -1.946F, -1.728F, -3.272F, 0F, -1.964F, -3.272F); // Beavertail
		gunModel[90].setRotationPoint(0F, 0F, 0F);

		gunModel[91].addShapeBox(-1.418F, -2.809F, -0.364F, 1, 2, 4, 0F, 0F, -0.054F, -0.044F, -1F, 0F, 0F, -1F, 0F, -3.272F, 0F, -0.054F, -3.316F, -0.054F, -1.709F, -0.044F, -0.946F, -1.764F, 0F, -0.946F, -1.764F, -3.272F, -0.054F, -1.709F, -3.316F); // Beavertail
		gunModel[91].setRotationPoint(0F, 0F, 0F);

		gunModel[92].addShapeBox(1.145F, -2.918F, -0.491F, 2, 4, 5, 0F, -0.082F, 0F, 0F, -1.736F, 0F, -0.127F, -1.736F, 0F, -4.145F, -0.082F, 0F, -4.018F, 0F, -3.4F, 0F, -1.818F, -3.4F, -0.127F, -1.818F, -3.4F, -4.145F, 0F, -3.4F, -4.018F); // Grip
		gunModel[92].setRotationPoint(0F, 0F, 0F);

		gunModel[93].addShapeBox(-0.927F, -2.918F, -0.491F, 2, 4, 5, 0F, 0F, 0F, -0.127F, -1.818F, 0F, 0F, -1.818F, 0F, -4.018F, 0F, 0F, -4.145F, -0.236F, -3.4F, -0.127F, -1.582F, -3.4F, 0F, -1.582F, -3.4F, -4.018F, -0.236F, -3.4F, -4.145F); // Grip
		gunModel[93].setRotationPoint(0F, 0F, 0F);

		gunModel[94].addShapeBox(-0.745F, -2.918F, -0.491F, 10, 4, 5, 0F, 0F, 0F, 0F, -8.028F, 0F, 0F, -8.028F, 0F, -4.018F, 0F, 0F, -4.018F, -0.236F, -3.4F, 0F, -8.11F, -3.4F, 0F, -8.11F, -3.4F, -4.018F, -0.236F, -3.4F, -4.018F); // Grip
		gunModel[94].setRotationPoint(0F, 0F, 0F);

		gunModel[95].addShapeBox(1.045F, -2.318F, -0.491F, 2, 4, 5, 0F, -0.1F, 0F, 0F, -1.718F, 0F, -0.127F, -1.718F, 0F, -4.145F, -0.1F, 0F, -4.018F, 0F, -3.273F, 0F, -1.818F, -3.273F, -0.127F, -1.818F, -3.273F, -4.145F, 0F, -3.273F, -4.018F); // Grip
		gunModel[95].setRotationPoint(0F, 0F, 0F);

		gunModel[96].addShapeBox(-0.709F, -2.318F, -0.491F, 2, 4, 5, 0F, -0.018F, 0F, -0.127F, -1.8F, 0F, 0F, -1.8F, 0F, -4.018F, -0.018F, 0F, -4.145F, 0F, -3.273F, -0.127F, -1.818F, -3.273F, 0F, -1.818F, -3.273F, -4.018F, 0F, -3.273F, -4.145F); // Grip
		gunModel[96].setRotationPoint(0F, 0F, 0F);

		gunModel[97].addShapeBox(-0.527F, -2.318F, -0.491F, 9, 4, 5, 0F, -0.018F, 0F, 0F, -7.328F, 0F, 0F, -7.328F, 0F, -4.018F, -0.018F, 0F, -4.018F, 0F, -3.273F, 0F, -7.428F, -3.273F, 0F, -7.428F, -3.273F, -4.018F, 0F, -3.273F, -4.018F); // Grip
		gunModel[97].setRotationPoint(0F, 0F, 0F);

		gunModel[98].addShapeBox(1.045F, -1.591F, -0.491F, 2, 4, 5, 0F, 0F, 0F, 0F, -1.818F, 0F, -0.127F, -1.818F, 0F, -4.145F, 0F, 0F, -4.018F, -0.119F, -3.273F, 0F, -1.7F, -3.273F, -0.127F, -1.7F, -3.273F, -4.145F, -0.119F, -3.273F, -4.018F); // Grip
		gunModel[98].setRotationPoint(0F, 0F, 0F);

		gunModel[99].addShapeBox(-0.964F, -1.591F, -0.491F, 2, 4, 5, 0F, -0.255F, 0F, -0.127F, -1.563F, 0F, 0F, -1.563F, 0F, -4.018F, -0.255F, 0F, -4.145F, 0F, -3.273F, -0.127F, -1.818F, -3.273F, 0F, -1.818F, -3.273F, -4.018F, 0F, -3.273F, -4.145F); // Grip
		gunModel[99].setRotationPoint(0F, 0F, 0F);

		gunModel[100].addShapeBox(-0.782F, -1.591F, -0.491F, 10, 4, 5, 0F, -0.255F, 0F, 0F, -8.173F, 0F, 0F, -8.173F, 0F, -4.018F, -0.255F, 0F, -4.018F, 0F, -3.273F, 0F, -8.054F, -3.273F, 0F, -8.054F, -3.273F, -4.018F, 0F, -3.273F, -4.018F); // Grip
		gunModel[100].setRotationPoint(0F, 0F, 0F);

		gunModel[101].addShapeBox(1.091F, -0.864F, -0.491F, 2, 4, 5, 0F, -0.073F, 0F, 0F, -1.746F, 0F, -0.127F, -1.746F, 0F, -4.145F, -0.073F, 0F, -4.018F, 0F, -3.272F, 0F, -1.818F, -3.272F, -0.127F, -1.818F, -3.272F, -4.145F, 0F, -3.272F, -4.018F); // Grip
		gunModel[101].setRotationPoint(0F, 0F, 0F);

		gunModel[102].addShapeBox(-1.255F, -0.864F, -0.491F, 2, 4, 5, 0F, -0.291F, 0F, -0.127F, -1.527F, 0F, 0F, -1.527F, 0F, -4.018F, -0.291F, 0F, -4.145F, 0F, -3.272F, -0.127F, -1.818F, -3.272F, 0F, -1.818F, -3.272F, -4.018F, 0F, -3.272F, -4.145F); // Grip
		gunModel[102].setRotationPoint(0F, 0F, 0F);

		gunModel[103].addShapeBox(-1.073F, -0.864F, -0.491F, 11, 4, 5, 0F, -0.291F, 0F, 0F, -8.763F, 0F, 0F, -8.763F, 0F, -4.018F, -0.291F, 0F, -4.018F, 0F, -3.272F, 0F, -8.836F, -3.272F, 0F, -8.836F, -3.272F, -4.018F, 0F, -3.272F, -4.018F); // Grip
		gunModel[103].setRotationPoint(0F, 0F, 0F);

		gunModel[104].addShapeBox(0.982F, -0.136F, -0.491F, 2, 4, 5, 0F, -0.109F, 0F, 0F, -1.709F, 0F, -0.127F, -1.709F, 0F, -4.145F, -0.109F, 0F, -4.018F, 0F, -3.273F, 0F, -1.818F, -3.273F, -0.127F, -1.818F, -3.273F, -4.145F, 0F, -3.273F, -4.018F); // Grip
		gunModel[104].setRotationPoint(0F, 0F, 0F);

		gunModel[105].addShapeBox(-1.527F, -0.136F, -0.491F, 2, 4, 5, 0F, -0.272F, 0F, -0.127F, -1.546F, 0F, 0F, -1.546F, 0F, -4.018F, -0.272F, 0F, -4.145F, 0F, -3.273F, -0.127F, -1.818F, -3.273F, 0F, -1.818F, -3.273F, -4.018F, 0F, -3.273F, -4.145F); // Grip
		gunModel[105].setRotationPoint(0F, 0F, 0F);

		gunModel[106].addShapeBox(-1.345F, -0.136F, -0.491F, 12, 4, 5, 0F, -0.272F, 0F, 0F, -9.564F, 0F, 0F, -9.564F, 0F, -4.018F, -0.272F, 0F, -4.018F, 0F, -3.273F, 0F, -9.673F, -3.273F, 0F, -9.673F, -3.273F, -4.018F, 0F, -3.273F, -4.018F); // Grip
		gunModel[106].setRotationPoint(0F, 0F, 0F);

		gunModel[107].addShapeBox(0.927F, 0.591F, -0.491F, 2, 3, 5, 0F, -0.055F, 0F, 0F, -1.763F, 0F, -0.127F, -1.763F, 0F, -4.145F, -0.055F, 0F, -4.018F, 0F, -2.436F, 0F, -1.818F, -2.436F, -0.127F, -1.818F, -2.436F, -4.145F, 0F, -2.436F, -4.018F); // Grip
		gunModel[107].setRotationPoint(0F, 0F, 0F);

		gunModel[108].addShapeBox(-1.591F, 0.591F, -0.491F, 2, 3, 5, 0F, -0.064F, 0F, -0.127F, -1.754F, 0F, 0F, -1.754F, 0F, -4.018F, -0.064F, 0F, -4.145F, 0F, -2.436F, -0.127F, -1.818F, -2.436F, 0F, -1.818F, -2.436F, -4.018F, 0F, -2.436F, -4.145F); // Grip
		gunModel[108].setRotationPoint(0F, 0F, 0F);

		gunModel[109].addShapeBox(-1.409F, 0.591F, -0.491F, 12, 3, 5, 0F, -0.064F, 0F, 0F, -9.609F, 0F, 0F, -9.609F, 0F, -4.018F, -0.064F, 0F, -4.018F, 0F, -2.436F, 0F, -9.664F, -2.436F, 0F, -9.664F, -2.436F, -4.018F, 0F, -2.436F, -4.018F); // Grip
		gunModel[109].setRotationPoint(0F, 0F, 0F);

		gunModel[110].addShapeBox(-0.727F, -2.1F, -0.545F, 9, 3, 6, 0F, -0.318F, 0F, 0F, -7.109F, 0F, 0F, -7.109F, 0F, -4.91F, -0.318F, 0F, -4.91F, 0F, -2.582F, 0F, -7.2F, -2.582F, 0F, -7.2F, -2.582F, -4.91F, 0F, -2.582F, -4.91F); // Grip panel
		gunModel[110].setRotationPoint(0F, 0F, 0F);

		gunModel[111].addShapeBox(-0.891F, -1.682F, -0.545F, 9, 5, 6, 0F, -0.164F, 0F, 0F, -7.036F, 0F, 0F, -7.036F, 0F, -4.91F, -0.164F, 0F, -4.91F, 0F, -4.182F, 0F, -7.218F, -4.182F, 0F, -7.218F, -4.182F, -4.91F, 0F, -4.182F, -4.91F); // Grip panel
		gunModel[111].setRotationPoint(0F, 0F, 0F);

		gunModel[112].addShapeBox(-1.091F, -0.864F, -0.545F, 10, 4, 6, 0F, -0.2F, 0F, 0F, -8.018F, 0F, 0F, -8.018F, 0F, -4.91F, -0.2F, 0F, -4.91F, 0F, -3.272F, 0F, -8.164F, -3.272F, 0F, -8.164F, -3.272F, -4.91F, 0F, -3.272F, -4.91F); // Grip panel
		gunModel[112].setRotationPoint(0F, 0F, 0F);

		gunModel[113].addShapeBox(-1.273F, -0.136F, -0.545F, 10, 3, 6, 0F, -0.182F, 0F, 0F, -7.982F, 0F, 0F, -7.982F, 0F, -4.91F, -0.182F, 0F, -4.91F, 0F, -2.455F, 0F, -8.072F, -2.455F, 0F, -8.072F, -2.455F, -4.91F, 0F, -2.455F, -4.91F); // Grip panel
		gunModel[113].setRotationPoint(0F, 0F, 0F);

		gunModel[114].addShapeBox(-1.327F, 0.409F, -0.545F, 10, 3, 6, 0F, -0.054F, 0F, 0F, -8.018F, 0F, 0F, -8.018F, 0F, -4.91F, -0.054F, 0F, -4.91F, 0F, -2.527F, 0F, -8.128F, -2.527F, 0F, -8.128F, -2.527F, -4.91F, 0F, -2.527F, -4.91F); // Grip panel
		gunModel[114].setRotationPoint(0F, 0F, 0F);

		gunModel[115].addShapeBox(-0.936F, -0.273F, -0.564F, 1, 1, 6, 0F, -0.053F, 0F, 0F, -0.872F, 0F, 0F, -0.872F, 0F, -4.872F, -0.053F, 0F, -4.872F, 0F, -0.946F, 0F, -0.819F, -0.946F, 0F, -0.819F, -0.946F, -4.872F, 0F, -0.946F, -4.872F); // Screw
		gunModel[115].setRotationPoint(0F, 0F, 0F);

		gunModel[116].addShapeBox(-0.936F, -0.219F, -0.564F, 1, 1, 6, 0F, 0F, 0F, 0F, -0.819F, 0F, 0F, -0.819F, 0F, -4.872F, 0F, 0F, -4.872F, 0F, -0.925F, 0F, -0.819F, -0.925F, 0F, -0.819F, -0.925F, -4.872F, 0F, -0.925F, -4.872F); // Screw
		gunModel[116].setRotationPoint(0F, 0F, 0F);

		gunModel[117].addShapeBox(-0.936F, -0.144F, -0.564F, 1, 1, 6, 0F, 0F, 0F, 0F, -0.819F, 0F, 0F, -0.819F, 0F, -4.872F, 0F, 0F, -4.872F, -0.053F, -0.947F, 0F, -0.872F, -0.947F, 0F, -0.872F, -0.947F, -4.872F, -0.053F, -0.947F, -4.872F); // Screw
		gunModel[117].setRotationPoint(0F, 0F, 0F);

		gunModel[118].addShapeBox(-1.6F, 1.136F, -0.527F, 14, 2, 6, 0F, 0F, 0F, 0F, -11.218F, 0F, 0F, -11.218F, 0F, -4.946F, 0F, 0F, -4.946F, -0.091F, -1.763F, 0F, -11.182F, -1.763F, 0F, -11.182F, -1.763F, -4.946F, -0.091F, -1.763F, -4.946F); // Grip base
		gunModel[118].setRotationPoint(0F, 0F, 0F);

		gunModel[119].addShapeBox(3.473F, -2.685F, -0.2F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.582F, -0.007F, 0F, -2.582F, -0.007F, -1.6F, 0F, 0F, -1.6F, -0.091F, -2.452F, 0F, -2.691F, -2.45F, 0F, -2.691F, -2.45F, -1.6F, -0.091F, -2.452F, -1.6F); // Guard post
		gunModel[119].setRotationPoint(0F, 0F, 0F);

		gunModel[120].addShapeBox(3.564F, -2.137F, -0.2F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.782F, -0.002F, 0F, -1.782F, -0.002F, -1.6F, 0F, 0F, -1.6F, 0F, -2.558F, 0F, -1.782F, -2.532F, 0F, -1.782F, -2.532F, -1.6F, 0F, -2.558F, -1.6F); // Guard post
		gunModel[120].setRotationPoint(0F, 0F, 0F);

		gunModel[121].addShapeBox(3.433F, -1.695F, -0.2F, 2, 2, 2, 0F, -0.131F, 0F, 0F, -1.651F, -0.026F, 0F, -1.651F, -0.026F, -1.6F, -0.131F, 0F, -1.6F, 0F, -1.711F, 0F, -1.703F, -1.626F, 0F, -1.703F, -1.626F, -1.6F, 0F, -1.711F, -1.6F); // Guard post
		gunModel[121].setRotationPoint(0F, 0F, 0F);

		gunModel[122].addShapeBox(3.3F, -1.509F, -0.182F, 3, 2, 2, 0F, -0.144F, 0F, 0F, -2.653F, 0F, 0F, -2.653F, 0F, -1.636F, -0.144F, 0F, -1.636F, 0F, -1.856F, 0F, -2.509F, -1.856F, 0F, -2.509F, -1.856F, -1.636F, 0F, -1.856F, -1.636F); // Guard eye
		gunModel[122].setRotationPoint(0F, 0F, 0F);

		gunModel[123].addShapeBox(3.3F, -1.365F, -0.202F, 3, 2, 2, 0F, 0F, 0F, 0F, -2.509F, 0F, 0F, -2.509F, 0F, -1.596F, 0F, 0F, -1.596F, 0F, -1.797F, 0F, -2.509F, -1.797F, 0F, -2.509F, -1.797F, -1.596F, 0F, -1.797F, -1.596F); // Guard eye
		gunModel[123].setRotationPoint(0F, 0F, 0F);

		gunModel[124].addShapeBox(3.3F, -1.162F, -0.202F, 3, 2, 2, 0F, 0F, 0F, 0F, -2.509F, 0F, 0F, -2.509F, 0F, -1.596F, 0F, 0F, -1.596F, -0.144F, -1.856F, 0F, -2.653F, -1.856F, 0F, -2.653F, -1.856F, -1.596F, -0.144F, -1.856F, -1.596F); // Guard eye
		gunModel[124].setRotationPoint(0F, 0F, 0F);

		gunModel[125].addShapeBox(2.909F, -1.364F, -0.182F, 3, 2, 2, 0F, 0F, -0.096F, 0F, -2.515F, 0F, 0F, -2.515F, 0F, -1.636F, 0F, -0.096F, -1.636F, 0F, -1.75F, 0F, -2.503F, -1.691F, 0F, -2.503F, -1.691F, -1.636F, 0F, -1.75F, -1.636F); // Trigger guard
		gunModel[125].setRotationPoint(0F, 0F, 0F);

		gunModel[126].addShapeBox(1.853F, -1.282F, -0.182F, 6, 1, 2, 0F, -0.022F, 0F, 0F, -4.944F, -0.014F, 0F, -4.944F, -0.014F, -1.636F, -0.022F, 0F, -1.636F, 0F, -0.855F, 0F, -4.944F, -0.832F, 0F, -4.944F, -0.832F, -1.636F, 0F, -0.855F, -1.636F); // Trigger guard
		gunModel[126].setRotationPoint(0F, 0F, 0F);

		gunModel[127].addShapeBox(1.387F, -1.467F, -0.182F, 1, 3, 2, 0F, 0F, -0.116F, 0F, -0.865F, 0F, 0F, -0.865F, 0F, -1.636F, 0F, -0.116F, -1.636F, -0.466F, -2.67F, 0F, -0.512F, -2.815F, 0F, -0.512F, -2.815F, -1.636F, -0.466F, -2.67F, -1.636F); // Trigger guard
		gunModel[127].setRotationPoint(0F, 0F, 0F);

		gunModel[128].addShapeBox(1.254F, -1.826F, -0.182F, 1, 3, 2, 0F, 0F, -0.016F, 0F, -0.835F, 0F, 0F, -0.835F, 0F, -1.636F, 0F, -0.016F, -1.636F, -0.133F, -2.525F, 0F, -0.732F, -2.641F, 0F, -0.732F, -2.641F, -1.636F, -0.133F, -2.525F, -1.636F); // Trigger guard
		gunModel[128].setRotationPoint(0F, 0F, 0F);

		gunModel[129].addShapeBox(1.254F, -2.324F, -0.182F, 2, 3, 2, 0F, -0.001F, 0F, 0F, -1.781F, -0.012F, 0F, -1.781F, -0.012F, -1.636F, -0.001F, 0F, -1.636F, 0F, -2.486F, 0F, -1.835F, -2.502F, 0F, -1.835F, -2.502F, -1.636F, 0F, -2.486F, -1.636F); // Trigger guard
		gunModel[129].setRotationPoint(0F, 0F, 0F);

		gunModel[130].addShapeBox(1.772F, -2.781F, -0.118F, 2, 3, 2, 0F, -0.039F, 0F, 0F, -1.619F, -0.053F, 0F, -1.619F, -0.053F, -1.764F, -0.039F, 0F, -1.764F, 0F, -2.45F, 0F, -1.744F, -2.443F, 0F, -1.744F, -2.443F, -1.764F, 0F, -2.45F, -1.764F); // Trigger
		gunModel[130].setRotationPoint(0F, 0F, 0F);

		gunModel[131].addShapeBox(1.772F, -2.231F, -0.118F, 2, 3, 2, 0F, 0F, 0F, 0F, -1.744F, -0.007F, 0F, -1.744F, -0.007F, -1.764F, 0F, 0F, -1.764F, -0.087F, -2.55F, 0F, -1.722F, -2.625F, 0F, -1.722F, -2.625F, -1.764F, -0.087F, -2.55F, -1.764F); // Trigger
		gunModel[131].setRotationPoint(0F, 0F, 0F);

		gunModel[132].addShapeBox(1.859F, -1.856F, -0.118F, 2, 3, 2, 0F, 0F, -0.075F, 0F, -1.809F, 0F, 0F, -1.809F, 0F, -1.764F, 0F, -0.075F, -1.764F, -0.304F, -2.582F, 0F, -1.622F, -2.634F, 0F, -1.622F, -2.634F, -1.764F, -0.304F, -2.582F, -1.764F); // Trigger
		gunModel[132].setRotationPoint(0F, 0F, 0F);

		gunModel[133].addShapeBox(3.536F, -2.918F, -0.582F, 2, 1, 6, 0F, -0.08F, 0F, 0F, -1.807F, 0F, 0F, -1.807F, 0F, -4.836F, -0.08F, 0F, -4.836F, 0F, -0.92F, 0F, -1.727F, -0.92F, 0F, -1.727F, -0.92F, -4.836F, 0F, -0.92F, -4.836F); // Frame pin
		gunModel[133].setRotationPoint(0F, 0F, 0F);

		gunModel[134].addShapeBox(3.536F, -2.838F, -0.582F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.727F, 0F, 0F, -1.727F, 0F, -4.836F, 0F, 0F, -4.836F, 0F, -0.887F, 0F, -1.727F, -0.887F, 0F, -1.727F, -0.887F, -4.836F, 0F, -0.887F, -4.836F); // Frame pin
		gunModel[134].setRotationPoint(0F, 0F, 0F);

		gunModel[135].addShapeBox(3.536F, -2.725F, -0.582F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.727F, 0F, 0F, -1.727F, 0F, -4.836F, 0F, 0F, -4.836F, -0.08F, -0.92F, 0F, -1.807F, -0.92F, 0F, -1.807F, -0.92F, -4.836F, -0.08F, -0.92F, -4.836F); // Frame pin
		gunModel[135].setRotationPoint(0F, 0F, 0F);

		gunModel[136].addShapeBox(3.518F, -2.609F, -0.236F, 2, 1, 3, 0F, -0.091F, 0F, 0F, -1.781F, 0F, 0F, -1.781F, 0F, -2.528F, -0.091F, 0F, -2.528F, 0F, -0.91F, 0F, -1.691F, -0.91F, 0F, -1.691F, -0.91F, -2.528F, 0F, -0.91F, -2.528F); // Guard stud
		gunModel[136].setRotationPoint(0F, 0F, 0F);

		gunModel[137].addShapeBox(3.518F, -2.519F, -0.236F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.691F, 0F, 0F, -1.691F, 0F, -2.528F, 0F, 0F, -2.528F, 0F, -0.872F, 0F, -1.691F, -0.872F, 0F, -1.691F, -0.872F, -2.528F, 0F, -0.872F, -2.528F); // Guard stud
		gunModel[137].setRotationPoint(0F, 0F, 0F);

		gunModel[138].addShapeBox(3.518F, -2.391F, -0.236F, 2, 1, 3, 0F, 0F, 0F, 0F, -1.691F, 0F, 0F, -1.691F, 0F, -2.528F, 0F, 0F, -2.528F, -0.091F, -0.909F, 0F, -1.781F, -0.909F, 0F, -1.781F, -0.909F, -2.528F, -0.091F, -0.909F, -2.528F); // Guard stud
		gunModel[138].setRotationPoint(0F, 0F, 0F);

		gunModel[139].addShapeBox(1.264F, -1.573F, -0.509F, 2, 1, 6, 0F, -0.074F, 0F, 0F, -1.82F, 0F, 0F, -1.82F, 0F, -4.982F, -0.074F, 0F, -4.982F, 0F, -0.925F, 0F, -1.746F, -0.925F, 0F, -1.746F, -0.925F, -4.982F, 0F, -0.925F, -4.982F); // Grip stud
		gunModel[139].setRotationPoint(0F, 0F, 0F);

		gunModel[140].addShapeBox(1.264F, -1.498F, -0.509F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -4.982F, 0F, 0F, -4.982F, 0F, -0.895F, 0F, -1.746F, -0.895F, 0F, -1.746F, -0.895F, -4.982F, 0F, -0.895F, -4.982F); // Grip stud
		gunModel[140].setRotationPoint(0F, 0F, 0F);

		gunModel[141].addShapeBox(1.264F, -1.393F, -0.509F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.746F, 0F, 0F, -1.746F, 0F, -4.982F, 0F, 0F, -4.982F, -0.074F, -0.925F, 0F, -1.82F, -0.925F, 0F, -1.82F, -0.925F, -4.982F, -0.074F, -0.925F, -4.982F); // Grip stud
		gunModel[141].setRotationPoint(0F, 0F, 0F);

		gunModel[142].addShapeBox(1.6F, -2.745F, -0.6F, 2, 1, 6, 0F, -0.064F, 0F, 0F, -1.846F, 0F, 0F, -1.846F, 0F, -4.8F, -0.064F, 0F, -4.8F, 0F, -0.937F, 0F, -1.782F, -0.937F, 0F, -1.782F, -0.937F, -4.8F, 0F, -0.937F, -4.8F); // Safety pin
		gunModel[142].setRotationPoint(0F, 0F, 0F);

		gunModel[143].addShapeBox(1.6F, -2.682F, -0.6F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.782F, 0F, 0F, -1.782F, 0F, -4.8F, 0F, 0F, -4.8F, 0F, -0.909F, 0F, -1.782F, -0.909F, 0F, -1.782F, -0.909F, -4.8F, 0F, -0.909F, -4.8F); // Safety pin
		gunModel[143].setRotationPoint(0F, 0F, 0F);

		gunModel[144].addShapeBox(1.6F, -2.591F, -0.6F, 2, 1, 6, 0F, 0F, 0F, 0F, -1.782F, 0F, 0F, -1.782F, 0F, -4.8F, 0F, 0F, -4.8F, -0.064F, -0.936F, 0F, -1.846F, -0.936F, 0F, -1.846F, -0.936F, -4.8F, -0.064F, -0.936F, -4.8F); // Safety pin
		gunModel[144].setRotationPoint(0F, 0F, 0F);

		gunModel[145].addShapeBox(0.636F, -2.709F, -0.573F, 5, 1, 6, 0F, 0F, 0F, 0F, -4.018F, 0F, 0F, -4.018F, 0F, -4.854F, 0F, 0F, -4.854F, 0F, -0.809F, 0F, -4.018F, -0.809F, 0F, -4.018F, -0.809F, -4.854F, 0F, -0.809F, -4.854F); // Safety lever
		gunModel[145].setRotationPoint(0F, 0F, 0F);

		gunModel[146].addShapeBox(0.618F, -2.836F, -0.573F, 1, 2, 6, 0F, 0F, 0F, 0F, -0.982F, -0.127F, 0F, -0.982F, -0.127F, -4.854F, 0F, 0F, -4.854F, 0F, -1.664F, 0F, -0.982F, -1.682F, 0F, -0.982F, -1.682F, -4.854F, 0F, -1.664F, -4.854F); // Safety lever
		gunModel[146].setRotationPoint(0F, 0F, 0F);

		gunModel[147].addShapeBox(0.273F, -2.836F, -0.573F, 2, 2, 6, 0F, 0F, 0F, 0F, -1.655F, 0F, 0F, -1.655F, 0F, -4.854F, 0F, 0F, -4.854F, 0F, -1.664F, 0F, -1.655F, -1.664F, 0F, -1.655F, -1.664F, -4.854F, 0F, -1.664F, -4.854F); // Safety lever
		gunModel[147].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[6];
		ammoModel[0] = new ModelRendererTurbo(this, 28, 82, textureX, textureY); // Power clip
		ammoModel[1] = new ModelRendererTurbo(this, 30, 71, textureX, textureY); // Power clip
		ammoModel[2] = new ModelRendererTurbo(this, 86, 77, textureX, textureY); // Power clip
		ammoModel[3] = new ModelRendererTurbo(this, 38, 56, textureX, textureY); // Power clip
		ammoModel[4] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Power clip
		ammoModel[5] = new ModelRendererTurbo(this, 110, 57, textureX, textureY); // Power clip

		ammoModel[0].addShapeBox(-0.636F, -2.136F, -0.309F, 8, 7, 4, 0F, -0.272F, 0F, 0F, -6.382F, 0F, 0F, -6.382F, 0F, -3.382F, -0.272F, 0F, -3.382F, 0F, -5.728F, 0F, -6.564F, -5.728F, 0F, -6.564F, -5.728F, -3.382F, 0F, -5.728F, -3.382F); // Power clip
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(-1.182F, -0.864F, -0.309F, 10, 7, 4, 0F, -0.546F, 0F, 0F, -8.018F, 0F, 0F, -8.018F, 0F, -3.382F, -0.546F, 0F, -3.382F, 0F, -5.727F, 0F, -8.182F, -5.727F, 0F, -8.182F, -5.727F, -3.382F, 0F, -5.727F, -3.382F); // Power clip
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(-1.182F, 0.409F, -0.309F, 10, 5, 4, 0F, 0F, 0F, 0F, -8.182F, 0F, 0F, -8.182F, 0F, -3.382F, 0F, 0F, -3.382F, -0.046F, -4.036F, 0F, -8.254F, -4.036F, 0F, -8.254F, -4.036F, -3.382F, -0.046F, -4.036F, -3.382F); // Power clip
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(-1.145F, 1.373F, -0.418F, 12, 1, 5, 0F, 0F, 0F, -0.036F, -9.619F, 0F, -0.036F, -9.619F, 0F, -4.2F, 0F, 0F, -4.2F, 0F, -0.955F, 0F, -9.619F, -0.955F, 0F, -9.619F, -0.955F, -4.164F, 0F, -0.955F, -4.164F); // Power clip
		ammoModel[3].setRotationPoint(0F, 0F, 0F);

		ammoModel[4].addShapeBox(-1.145F, 1.418F, -0.418F, 12, 1, 5, 0F, 0F, 0F, 0F, -9.619F, 0F, 0F, -9.619F, 0F, -4.164F, 0F, 0F, -4.164F, 0F, -0.909F, 0F, -9.619F, -0.909F, 0F, -9.619F, -0.909F, -4.164F, 0F, -0.909F, -4.164F); // Power clip
		ammoModel[4].setRotationPoint(0F, 0F, 0F);

		ammoModel[5].addShapeBox(-1.145F, 1.509F, -0.418F, 12, 1, 5, 0F, 0F, 0F, 0F, -9.619F, 0F, 0F, -9.619F, 0F, -4.164F, 0F, 0F, -4.164F, 0F, -0.954F, -0.036F, -9.619F, -0.954F, -0.036F, -9.619F, -0.954F, -4.2F, 0F, -0.954F, -4.2F); // Power clip
		ammoModel[5].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.PISTOL_CLIP;
		hasFlash = true;
		muzzleFlashPoint = new Vector3f(7.382F / 16F, 3.709F / 16F, 0F);

		barrelAttachPoint = new Vector3f(7.382F / 16F, 3.709F / 16F, 0F);
		scopeAttachPoint = new Vector3f(2.182F / 16F, 5.536F / 16F, 0F);
		gripAttachPoint = new Vector3f(5.318F / 16F, 2.382F / 16F, 0F);
		stockAttachPoint = new Vector3f(-1.418F / 16F, 3.709F / 16F, 0F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
