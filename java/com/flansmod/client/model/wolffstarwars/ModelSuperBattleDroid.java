// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SuperBattleDroid

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;
import org.joml.Vector3f;

public class ModelSuperBattleDroid extends ModelBattleDroidBase //Same as Filename
{
	// The head is sunk into the chest, so the torso turns at the waist instead
	private static final Frame B2 = new Frame(new Vector3f(0F, -8F, 0F), new Vector3f(5.6F, -7.3F, 0F), new Vector3f(6.7F, -0.7F, 0F), new Vector3f(3.4F, 4.3F, 0F),
			new Vector3f(3.6F, 12.9F, 0F), new Vector3f(3.7F, 21.6F, 0F), 7.5F, 2.5F, 0.35F, 0.12F, 0.3F, 0.55F, 0.6F, new Vector3f(0.7F, -4.8F, -0.6F));

	int textureX = 128;
	int textureY = 128;

	public ModelSuperBattleDroid() //Same as Filename
	{
		super(B2);

		bodyModel = new ModelRendererTurbo[160];
		bodyModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Chest
		bodyModel[1] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Chest
		bodyModel[2] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Chest
		bodyModel[3] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Chest
		bodyModel[4] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Chest
		bodyModel[5] = new ModelRendererTurbo(this, 26, 1, textureX, textureY); // Chest
		bodyModel[6] = new ModelRendererTurbo(this, 31, 1, textureX, textureY); // Chest
		bodyModel[7] = new ModelRendererTurbo(this, 36, 1, textureX, textureY); // Chest
		bodyModel[8] = new ModelRendererTurbo(this, 41, 1, textureX, textureY); // Back
		bodyModel[9] = new ModelRendererTurbo(this, 46, 1, textureX, textureY); // Back
		bodyModel[10] = new ModelRendererTurbo(this, 51, 1, textureX, textureY); // Back
		bodyModel[11] = new ModelRendererTurbo(this, 56, 1, textureX, textureY); // Back
		bodyModel[12] = new ModelRendererTurbo(this, 61, 1, textureX, textureY); // Back
		bodyModel[13] = new ModelRendererTurbo(this, 66, 1, textureX, textureY); // Back
		bodyModel[14] = new ModelRendererTurbo(this, 71, 1, textureX, textureY); // Back
		bodyModel[15] = new ModelRendererTurbo(this, 76, 1, textureX, textureY); // Back
		bodyModel[16] = new ModelRendererTurbo(this, 81, 1, textureX, textureY); // Back
		bodyModel[17] = new ModelRendererTurbo(this, 86, 1, textureX, textureY); // Back
		bodyModel[18] = new ModelRendererTurbo(this, 91, 1, textureX, textureY); // Back
		bodyModel[19] = new ModelRendererTurbo(this, 96, 1, textureX, textureY); // Back
		bodyModel[20] = new ModelRendererTurbo(this, 101, 1, textureX, textureY); // Chest arch
		bodyModel[21] = new ModelRendererTurbo(this, 106, 1, textureX, textureY); // Chest arch
		bodyModel[22] = new ModelRendererTurbo(this, 111, 1, textureX, textureY); // Chest arch
		bodyModel[23] = new ModelRendererTurbo(this, 116, 1, textureX, textureY); // Chest arch
		bodyModel[24] = new ModelRendererTurbo(this, 121, 1, textureX, textureY); // Chest arch seam
		bodyModel[25] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Chest arch seam
		bodyModel[26] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Chest arch seam
		bodyModel[27] = new ModelRendererTurbo(this, 11, 4, textureX, textureY); // Belly plate
		bodyModel[28] = new ModelRendererTurbo(this, 16, 4, textureX, textureY); // Belly plate
		bodyModel[29] = new ModelRendererTurbo(this, 21, 4, textureX, textureY); // Belly plate
		bodyModel[30] = new ModelRendererTurbo(this, 26, 4, textureX, textureY); // Shoulder plate seam
		bodyModel[31] = new ModelRendererTurbo(this, 31, 4, textureX, textureY); // Shoulder plate
		bodyModel[32] = new ModelRendererTurbo(this, 36, 4, textureX, textureY); // Shoulder plate seam
		bodyModel[33] = new ModelRendererTurbo(this, 41, 4, textureX, textureY); // Shoulder plate
		bodyModel[34] = new ModelRendererTurbo(this, 46, 4, textureX, textureY); // Shoulder plate seam
		bodyModel[35] = new ModelRendererTurbo(this, 51, 4, textureX, textureY); // Shoulder plate
		bodyModel[36] = new ModelRendererTurbo(this, 56, 4, textureX, textureY); // Collar seam
		bodyModel[37] = new ModelRendererTurbo(this, 61, 4, textureX, textureY); // Collar
		bodyModel[38] = new ModelRendererTurbo(this, 66, 4, textureX, textureY); // Collar seam
		bodyModel[39] = new ModelRendererTurbo(this, 71, 4, textureX, textureY); // Collar
		bodyModel[40] = new ModelRendererTurbo(this, 76, 4, textureX, textureY); // Collar seam
		bodyModel[41] = new ModelRendererTurbo(this, 81, 4, textureX, textureY); // Collar
		bodyModel[42] = new ModelRendererTurbo(this, 86, 4, textureX, textureY); // Rear shoulder plate seam
		bodyModel[43] = new ModelRendererTurbo(this, 91, 4, textureX, textureY); // Rear shoulder plate
		bodyModel[44] = new ModelRendererTurbo(this, 96, 4, textureX, textureY); // Rear shoulder plate seam
		bodyModel[45] = new ModelRendererTurbo(this, 101, 4, textureX, textureY); // Rear shoulder plate
		bodyModel[46] = new ModelRendererTurbo(this, 106, 4, textureX, textureY); // Rear collar seam
		bodyModel[47] = new ModelRendererTurbo(this, 111, 4, textureX, textureY); // Rear collar
		bodyModel[48] = new ModelRendererTurbo(this, 116, 4, textureX, textureY); // Rear collar seam
		bodyModel[49] = new ModelRendererTurbo(this, 121, 4, textureX, textureY); // Rear collar
		bodyModel[50] = new ModelRendererTurbo(this, 1, 7, textureX, textureY); // Chest
		bodyModel[51] = new ModelRendererTurbo(this, 6, 7, textureX, textureY); // Chest
		bodyModel[52] = new ModelRendererTurbo(this, 11, 7, textureX, textureY); // Chest
		bodyModel[53] = new ModelRendererTurbo(this, 16, 7, textureX, textureY); // Chest
		bodyModel[54] = new ModelRendererTurbo(this, 21, 7, textureX, textureY); // Chest
		bodyModel[55] = new ModelRendererTurbo(this, 26, 7, textureX, textureY); // Chest
		bodyModel[56] = new ModelRendererTurbo(this, 31, 7, textureX, textureY); // Chest
		bodyModel[57] = new ModelRendererTurbo(this, 36, 7, textureX, textureY); // Chest
		bodyModel[58] = new ModelRendererTurbo(this, 41, 7, textureX, textureY); // Back
		bodyModel[59] = new ModelRendererTurbo(this, 46, 7, textureX, textureY); // Back
		bodyModel[60] = new ModelRendererTurbo(this, 51, 7, textureX, textureY); // Back
		bodyModel[61] = new ModelRendererTurbo(this, 56, 7, textureX, textureY); // Back
		bodyModel[62] = new ModelRendererTurbo(this, 61, 7, textureX, textureY); // Back
		bodyModel[63] = new ModelRendererTurbo(this, 66, 7, textureX, textureY); // Back
		bodyModel[64] = new ModelRendererTurbo(this, 71, 7, textureX, textureY); // Back
		bodyModel[65] = new ModelRendererTurbo(this, 76, 7, textureX, textureY); // Back
		bodyModel[66] = new ModelRendererTurbo(this, 81, 7, textureX, textureY); // Back
		bodyModel[67] = new ModelRendererTurbo(this, 86, 7, textureX, textureY); // Back
		bodyModel[68] = new ModelRendererTurbo(this, 91, 7, textureX, textureY); // Back
		bodyModel[69] = new ModelRendererTurbo(this, 96, 7, textureX, textureY); // Back
		bodyModel[70] = new ModelRendererTurbo(this, 101, 7, textureX, textureY); // Chest arch
		bodyModel[71] = new ModelRendererTurbo(this, 106, 7, textureX, textureY); // Chest arch
		bodyModel[72] = new ModelRendererTurbo(this, 111, 7, textureX, textureY); // Chest arch
		bodyModel[73] = new ModelRendererTurbo(this, 116, 7, textureX, textureY); // Chest arch
		bodyModel[74] = new ModelRendererTurbo(this, 121, 7, textureX, textureY); // Chest arch seam
		bodyModel[75] = new ModelRendererTurbo(this, 1, 10, textureX, textureY); // Chest arch seam
		bodyModel[76] = new ModelRendererTurbo(this, 6, 10, textureX, textureY); // Chest arch seam
		bodyModel[77] = new ModelRendererTurbo(this, 11, 10, textureX, textureY); // Belly plate
		bodyModel[78] = new ModelRendererTurbo(this, 16, 10, textureX, textureY); // Belly plate
		bodyModel[79] = new ModelRendererTurbo(this, 21, 10, textureX, textureY); // Belly plate
		bodyModel[80] = new ModelRendererTurbo(this, 26, 10, textureX, textureY); // Shoulder plate seam
		bodyModel[81] = new ModelRendererTurbo(this, 31, 10, textureX, textureY); // Shoulder plate
		bodyModel[82] = new ModelRendererTurbo(this, 36, 10, textureX, textureY); // Shoulder plate seam
		bodyModel[83] = new ModelRendererTurbo(this, 41, 10, textureX, textureY); // Shoulder plate
		bodyModel[84] = new ModelRendererTurbo(this, 46, 10, textureX, textureY); // Shoulder plate seam
		bodyModel[85] = new ModelRendererTurbo(this, 51, 10, textureX, textureY); // Shoulder plate
		bodyModel[86] = new ModelRendererTurbo(this, 56, 10, textureX, textureY); // Collar seam
		bodyModel[87] = new ModelRendererTurbo(this, 61, 10, textureX, textureY); // Collar
		bodyModel[88] = new ModelRendererTurbo(this, 66, 10, textureX, textureY); // Collar seam
		bodyModel[89] = new ModelRendererTurbo(this, 71, 10, textureX, textureY); // Collar
		bodyModel[90] = new ModelRendererTurbo(this, 76, 10, textureX, textureY); // Collar seam
		bodyModel[91] = new ModelRendererTurbo(this, 81, 10, textureX, textureY); // Collar
		bodyModel[92] = new ModelRendererTurbo(this, 86, 10, textureX, textureY); // Rear shoulder plate seam
		bodyModel[93] = new ModelRendererTurbo(this, 91, 10, textureX, textureY); // Rear shoulder plate
		bodyModel[94] = new ModelRendererTurbo(this, 96, 10, textureX, textureY); // Rear shoulder plate seam
		bodyModel[95] = new ModelRendererTurbo(this, 101, 10, textureX, textureY); // Rear shoulder plate
		bodyModel[96] = new ModelRendererTurbo(this, 106, 10, textureX, textureY); // Rear collar seam
		bodyModel[97] = new ModelRendererTurbo(this, 111, 10, textureX, textureY); // Rear collar
		bodyModel[98] = new ModelRendererTurbo(this, 116, 10, textureX, textureY); // Rear collar seam
		bodyModel[99] = new ModelRendererTurbo(this, 121, 10, textureX, textureY); // Rear collar
		bodyModel[100] = new ModelRendererTurbo(this, 1, 13, textureX, textureY); // Spine
		bodyModel[101] = new ModelRendererTurbo(this, 6, 13, textureX, textureY); // Spine
		bodyModel[102] = new ModelRendererTurbo(this, 11, 13, textureX, textureY); // Spine
		bodyModel[103] = new ModelRendererTurbo(this, 16, 13, textureX, textureY); // Spine
		bodyModel[104] = new ModelRendererTurbo(this, 21, 13, textureX, textureY); // Head
		bodyModel[105] = new ModelRendererTurbo(this, 26, 13, textureX, textureY); // Snout
		bodyModel[106] = new ModelRendererTurbo(this, 31, 13, textureX, textureY); // Snout seam
		bodyModel[107] = new ModelRendererTurbo(this, 36, 13, textureX, textureY); // Snout seam
		bodyModel[108] = new ModelRendererTurbo(this, 41, 13, textureX, textureY); // Snout cheek
		bodyModel[109] = new ModelRendererTurbo(this, 46, 13, textureX, textureY); // Snout cheek
		bodyModel[110] = new ModelRendererTurbo(this, 51, 13, textureX, textureY); // Snout opening
		bodyModel[111] = new ModelRendererTurbo(this, 56, 13, textureX, textureY); // Sensor dome
		bodyModel[112] = new ModelRendererTurbo(this, 61, 13, textureX, textureY); // Sensor dome
		bodyModel[113] = new ModelRendererTurbo(this, 66, 13, textureX, textureY); // Sensor dome
		bodyModel[114] = new ModelRendererTurbo(this, 71, 13, textureX, textureY); // Sensor dome
		bodyModel[115] = new ModelRendererTurbo(this, 76, 13, textureX, textureY); // Chest light rim
		bodyModel[116] = new ModelRendererTurbo(this, 81, 13, textureX, textureY); // Chest light
		bodyModel[117] = new ModelRendererTurbo(this, 86, 13, textureX, textureY); // Belly nub
		bodyModel[118] = new ModelRendererTurbo(this, 91, 13, textureX, textureY); // Abdomen
		bodyModel[119] = new ModelRendererTurbo(this, 96, 13, textureX, textureY); // Abdomen
		bodyModel[120] = new ModelRendererTurbo(this, 101, 13, textureX, textureY); // Abdomen
		bodyModel[121] = new ModelRendererTurbo(this, 106, 13, textureX, textureY); // Abdomen
		bodyModel[122] = new ModelRendererTurbo(this, 111, 13, textureX, textureY); // Abdomen
		bodyModel[123] = new ModelRendererTurbo(this, 116, 13, textureX, textureY); // Abdomen
		bodyModel[124] = new ModelRendererTurbo(this, 121, 13, textureX, textureY); // Abdomen
		bodyModel[125] = new ModelRendererTurbo(this, 1, 16, textureX, textureY); // Abdomen
		bodyModel[126] = new ModelRendererTurbo(this, 6, 16, textureX, textureY); // Abdomen
		bodyModel[127] = new ModelRendererTurbo(this, 11, 16, textureX, textureY); // Abdomen
		bodyModel[128] = new ModelRendererTurbo(this, 16, 16, textureX, textureY); // Abdomen
		bodyModel[129] = new ModelRendererTurbo(this, 21, 16, textureX, textureY); // Abdomen
		bodyModel[130] = new ModelRendererTurbo(this, 26, 16, textureX, textureY); // Abdomen
		bodyModel[131] = new ModelRendererTurbo(this, 31, 16, textureX, textureY); // Abdomen
		bodyModel[132] = new ModelRendererTurbo(this, 36, 16, textureX, textureY); // Abdomen
		bodyModel[133] = new ModelRendererTurbo(this, 41, 16, textureX, textureY); // Abdomen
		bodyModel[134] = new ModelRendererTurbo(this, 46, 16, textureX, textureY); // Abdomen rib
		bodyModel[135] = new ModelRendererTurbo(this, 51, 16, textureX, textureY); // Abdomen rib
		bodyModel[136] = new ModelRendererTurbo(this, 56, 16, textureX, textureY); // Abdomen rib
		bodyModel[137] = new ModelRendererTurbo(this, 61, 16, textureX, textureY); // Abdomen rib
		bodyModel[138] = new ModelRendererTurbo(this, 66, 16, textureX, textureY); // Abdomen rib
		bodyModel[139] = new ModelRendererTurbo(this, 71, 16, textureX, textureY); // Abdomen rib
		bodyModel[140] = new ModelRendererTurbo(this, 76, 16, textureX, textureY); // Abdomen rib
		bodyModel[141] = new ModelRendererTurbo(this, 81, 16, textureX, textureY); // Abdomen rib
		bodyModel[142] = new ModelRendererTurbo(this, 86, 16, textureX, textureY); // Abdomen rib
		bodyModel[143] = new ModelRendererTurbo(this, 91, 16, textureX, textureY); // Abdomen rib
		bodyModel[144] = new ModelRendererTurbo(this, 96, 16, textureX, textureY); // Abdomen rib
		bodyModel[145] = new ModelRendererTurbo(this, 101, 16, textureX, textureY); // Abdomen rib
		bodyModel[146] = new ModelRendererTurbo(this, 106, 16, textureX, textureY); // Abdomen rib
		bodyModel[147] = new ModelRendererTurbo(this, 111, 16, textureX, textureY); // Abdomen rib
		bodyModel[148] = new ModelRendererTurbo(this, 116, 16, textureX, textureY); // Abdomen rib
		bodyModel[149] = new ModelRendererTurbo(this, 121, 16, textureX, textureY); // Abdomen rib
		bodyModel[150] = new ModelRendererTurbo(this, 1, 19, textureX, textureY); // Abdomen rib
		bodyModel[151] = new ModelRendererTurbo(this, 6, 19, textureX, textureY); // Abdomen rib
		bodyModel[152] = new ModelRendererTurbo(this, 11, 19, textureX, textureY); // Abdomen rib
		bodyModel[153] = new ModelRendererTurbo(this, 16, 19, textureX, textureY); // Abdomen rib
		bodyModel[154] = new ModelRendererTurbo(this, 21, 19, textureX, textureY); // Abdomen rib
		bodyModel[155] = new ModelRendererTurbo(this, 26, 19, textureX, textureY); // Abdomen rib
		bodyModel[156] = new ModelRendererTurbo(this, 31, 19, textureX, textureY); // Abdomen rib
		bodyModel[157] = new ModelRendererTurbo(this, 36, 19, textureX, textureY); // Abdomen rib
		bodyModel[158] = new ModelRendererTurbo(this, 41, 19, textureX, textureY); // Abdomen center
		bodyModel[159] = new ModelRendererTurbo(this, 46, 19, textureX, textureY); // Abdomen center

		bodyModel[0].addShapeBox(0F, -11F, -3F, 1, 1, 1, 0F, 0F, -0.807F, -1.385F, 0.012F, -0.807F, -1.575F, 0.012F, -0.807F, 2F, 0F, -0.807F, 2F, 0F, 0.807F, -0.34F, 0.771F, 0.807F, -0.625F, 0.771F, 0.807F, 2F, 0F, 0.807F, 2F); // Chest
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(1F, -11F, -3F, 1, 1, 1, 0F, -0.012F, -0.807F, -1.575F, -0.16F, -0.807F, -2.335F, -0.16F, -0.807F, 2F, -0.012F, -0.807F, 2F, -0.771F, 0.807F, -0.625F, 1.22F, 0.807F, -1.765F, 1.22F, 0.807F, 2F, -0.771F, 0.807F, 2F); // Chest
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(0F, -10F, -4F, 1, 1, 1, 0F, 0F, -0.807F, -1.34F, 0.771F, -0.807F, -1.625F, 0.771F, -0.807F, 3F, 0F, -0.807F, 3F, 0F, 1.268F, -0.77F, 1.53F, 1.268F, -1.15F, 1.53F, 1.268F, 3F, 0F, 1.268F, 3F); // Chest
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(1F, -10F, -3F, 1, 1, 1, 0F, -0.771F, -0.807F, -0.625F, 1.22F, -0.807F, -1.765F, 1.22F, -0.807F, 2F, -0.771F, -0.807F, 2F, -1.53F, 1.268F, -0.15F, 2.6F, 1.268F, -1.385F, 2.6F, 1.268F, 2F, -1.53F, 1.268F, 2F); // Chest
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(0F, -8F, -4F, 1, 1, 1, 0F, 0F, -0.268F, -0.77F, 1.53F, -0.268F, -1.15F, 1.53F, -0.268F, 3F, 0F, -0.268F, 3F, 0F, 1.345F, -0.485F, 1.505F, 1.345F, -0.865F, 1.505F, 1.345F, 3F, 0F, 1.345F, 3F); // Chest
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(2F, -8F, -4F, 1, 1, 1, 0F, -0.53F, -0.268F, -1.15F, 1.6F, -0.268F, -2.385F, 1.6F, -0.268F, 3F, -0.53F, -0.268F, 3F, -0.505F, 1.345F, -0.865F, 1.554F, 1.345F, -2.1F, 1.554F, 1.345F, 3F, -0.505F, 1.345F, 3F); // Chest
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(0F, -6F, -4F, 1, 1, 1, 0F, 0F, -0.345F, -0.485F, 1.505F, -0.345F, -0.865F, 1.505F, -0.345F, 3F, 0F, -0.345F, 3F, 0F, 0.729F, -0.58F, 1.378F, 0.729F, -0.96F, 1.378F, 0.729F, 3F, 0F, 0.729F, 3F); // Chest
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(2F, -6F, -4F, 1, 1, 1, 0F, -0.505F, -0.345F, -0.865F, 1.554F, -0.345F, -2.1F, 1.554F, -0.345F, 3F, -0.505F, -0.345F, 3F, -0.378F, 0.729F, -0.96F, 1.324F, 0.729F, -2.1F, 1.324F, 0.729F, 3F, -0.378F, 0.729F, 3F); // Chest
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(0F, -11F, 0F, 1, 1, 1, 0F, 0F, -0.807F, 0F, 0.012F, -0.807F, 0F, 0.012F, -0.807F, 0.045F, 0F, -0.807F, 0.235F, 0F, 0.807F, 0F, 0.771F, 0.807F, 0F, 0.771F, 0.807F, 1.09F, 0F, 0.807F, 1.375F); // Back
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(1F, -11F, 0F, 1, 1, 1, 0F, -0.012F, -0.807F, 0F, -0.16F, -0.807F, 0F, -0.16F, -0.807F, -0.525F, -0.012F, -0.807F, 0.045F, -0.771F, 0.807F, 0F, 1.22F, 0.807F, 0F, 1.22F, 0.807F, 0.14F, -0.771F, 0.807F, 1.09F); // Back
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(0F, -10F, 0F, 1, 1, 1, 0F, 0F, -0.807F, 0F, 0.771F, -0.807F, 0F, 0.771F, -0.807F, 1.09F, 0F, -0.807F, 1.375F, 0F, 1.268F, 0F, 1.53F, 1.268F, 0F, 1.53F, 1.268F, 1.66F, 0F, 1.268F, 2.04F); // Back
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(1F, -10F, 0F, 1, 1, 1, 0F, -0.771F, -0.807F, 0F, 1.22F, -0.807F, 0F, 1.22F, -0.807F, 0.14F, -0.771F, -0.807F, 1.09F, -1.53F, 1.268F, 0F, 2.6F, 1.268F, 0F, 2.6F, 1.268F, 0.615F, -1.53F, 1.268F, 1.66F); // Back
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(0F, -8F, 0F, 1, 1, 1, 0F, 0F, -0.268F, 0F, 1.53F, -0.268F, 0F, 1.53F, -0.268F, 1.66F, 0F, -0.268F, 2.04F, 0F, 1.345F, 0F, 1.505F, 1.345F, 0F, 1.505F, 1.345F, 1.755F, 0F, 1.345F, 2.135F); // Back
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(2F, -8F, 0F, 1, 1, 1, 0F, -0.53F, -0.268F, 0F, 1.6F, -0.268F, 0F, 1.6F, -0.268F, 0.615F, -0.53F, -0.268F, 1.66F, -0.505F, 1.345F, 0F, 1.554F, 1.345F, 0F, 1.554F, 1.345F, 0.805F, -0.505F, 1.345F, 1.755F); // Back
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(0F, -6F, 0F, 1, 1, 1, 0F, 0F, -0.345F, 0F, 1.505F, -0.345F, 0F, 1.505F, -0.345F, 1.755F, 0F, -0.345F, 2.135F, 0F, 0.729F, 0F, 1.378F, 0.729F, 0F, 1.378F, 0.729F, 1.565F, 0F, 0.729F, 1.945F); // Back
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(2F, -6F, 0F, 1, 1, 1, 0F, -0.505F, -0.345F, 0F, 1.554F, -0.345F, 0F, 1.554F, -0.345F, 0.805F, -0.505F, -0.345F, 1.755F, -0.378F, 0.729F, 0F, 1.324F, 0.729F, 0F, 1.324F, 0.729F, 0.71F, -0.378F, 0.729F, 1.565F); // Back
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(0F, -5F, 0F, 1, 1, 1, 0F, 0F, -0.729F, 0F, 1.378F, -0.729F, 0F, 1.378F, -0.729F, 1.565F, 0F, -0.729F, 1.945F, 0F, 1.267F, 0F, 1.125F, 1.267F, 0F, 1.125F, 1.267F, 1.185F, 0F, 1.267F, 1.47F); // Back
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(2F, -5F, 0F, 1, 1, 1, 0F, -0.378F, -0.729F, 0F, 1.324F, -0.729F, 0F, 1.324F, -0.729F, 0.71F, -0.378F, -0.729F, 1.565F, -0.125F, 1.267F, 0F, 0.864F, 1.267F, 0F, 0.864F, 1.267F, 0.52F, -0.125F, 1.267F, 1.185F); // Back
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(0F, -3F, 0F, 1, 1, 1, 0F, 0F, -0.267F, 0F, 1.125F, -0.267F, 0F, 1.125F, -0.267F, 1.185F, 0F, -0.267F, 1.47F, 0F, 0.805F, 0F, 0.771F, 0.805F, 0F, 0.771F, 0.805F, 0.71F, 0F, 0.805F, 0.805F); // Back
		bodyModel[18].setRotationPoint(0F, 0F, 0F);

		bodyModel[19].addShapeBox(1F, -3F, 0F, 1, 1, 1, 0F, -1.125F, -0.267F, 0F, 1.864F, -0.267F, 0F, 1.864F, -0.267F, 0.52F, -1.125F, -0.267F, 1.185F, -0.771F, 0.805F, 0F, 1.22F, 0.805F, 0F, 1.22F, 0.805F, 0.33F, -0.771F, 0.805F, 0.71F); // Back
		bodyModel[19].setRotationPoint(0F, 0F, 0F);

		bodyModel[20].addShapeBox(0F, -5F, -4F, 1, 1, 1, 0F, 0F, -0.729F, -0.58F, 0.288F, -0.729F, -0.786F, 0.288F, -0.729F, 0.641F, 0F, -0.729F, 0.435F, 0F, -0.156F, -0.616F, 0.288F, -0.002F, -0.864F, 0.288F, -0.002F, 0.719F, 0F, -0.156F, 0.471F); // Chest arch
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(1F, -5F, -4F, 1, 1, 1, 0F, -0.288F, -0.729F, -0.786F, 0.484F, -0.729F, -1.022F, 0.484F, -0.729F, 0.877F, -0.288F, -0.729F, 0.641F, -0.288F, -0.002F, -0.864F, 0.484F, 0.805F, -1.384F, 0.484F, 0.805F, 1.239F, -0.288F, -0.002F, 0.719F); // Chest arch
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(2F, -5F, -3F, 1, 1, 1, 0F, -0.484F, -0.729F, -0.022F, 1.324F, -0.729F, -1.1F, 1.324F, -0.729F, 2F, -0.484F, -0.729F, 2F, -0.484F, 0.805F, -0.384F, 0.864F, 1.267F, -1.29F, 0.864F, 1.267F, 2F, -0.484F, 0.805F, 2F); // Chest arch
		bodyModel[22].setRotationPoint(0F, 0F, 0F);

		bodyModel[23].addShapeBox(2F, -4F, -3F, 1, 1, 1, 0F, -0.484F, -0.805F, -0.384F, 0.864F, -1.267F, -1.29F, 0.864F, -1.267F, 2F, -0.484F, -0.805F, 2F, -1.128F, 0.882F, -1.146F, 0.22F, 1.805F, -1.575F, 0.22F, 1.805F, 2F, -1.128F, 0.882F, 2F); // Chest arch
		bodyModel[23].setRotationPoint(0F, 0F, 0F);

		bodyModel[24].addShapeBox(0F, -5F, -4F, 1, 1, 1, 0F, 0F, -0.729F, -0.789F, 0.288F, -0.729F, -0.995F, 0.288F, -0.729F, 3F, 0F, -0.729F, 3F, 0F, 0.036F, -0.884F, 0.288F, 0.19F, -1.128F, 0.288F, 0.19F, 3F, 0F, 0.036F, 3F); // Chest arch seam
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(1F, -5F, -4F, 1, 1, 1, 0F, -0.196F, -0.729F, -0.98F, 0.392F, -0.729F, -1.177F, 0.392F, -0.729F, 3F, -0.196F, -0.729F, 3F, -0.196F, 0.19F, -1.114F, 0.346F, 0.998F, -1.58F, 0.346F, 0.998F, 3F, -0.196F, 0.19F, 3F); // Chest arch seam
		bodyModel[25].setRotationPoint(0F, 0F, 0F);

		bodyModel[26].addShapeBox(2F, -4F, -3F, 1, 1, 1, 0F, -0.3F, -0.805F, -0.49F, 0.496F, -1.267F, -1.298F, 0.496F, -1.267F, 2F, -0.3F, -0.805F, 2F, -0.76F, 0.959F, -1.19F, 0.082F, 1.651F, -1.649F, 0.082F, 1.651F, 2F, -0.76F, 0.959F, 2F); // Chest arch seam
		bodyModel[26].setRotationPoint(0F, 0F, 0F);

		bodyModel[27].addShapeBox(0F, -5F, -4F, 1, 1, 1, 0F, 0F, -0.652F, -0.907F, 0.38F, -0.806F, -1.155F, 0.38F, -0.806F, 3.19F, 0F, -0.652F, 3.19F, 0F, 1.19F, -1.364F, 0.38F, 1.344F, -1.6F, 0.38F, 1.344F, 3.19F, 0F, 1.19F, 3.19F); // Belly plate
		bodyModel[27].setRotationPoint(0F, 0F, 0F);

		bodyModel[28].addShapeBox(1F, -5F, -3F, 1, 1, 1, 0F, -0.38F, -0.806F, -0.155F, 0.76F, -1.805F, -0.871F, 0.76F, -1.805F, 2.19F, -0.38F, -0.806F, 2.19F, -0.38F, 1.344F, -0.6F, 0.668F, 1.882F, -1.231F, 0.668F, 1.882F, 2.19F, -0.38F, 1.344F, 2.19F); // Belly plate
		bodyModel[28].setRotationPoint(0F, 0F, 0F);

		bodyModel[29].addShapeBox(2F, -4F, -3F, 1, 1, 1, 0F, -0.76F, -0.805F, -0.871F, 0.45F, -1.728F, -1.589F, 0.45F, -1.728F, 2.19F, -0.76F, -0.805F, 2.19F, -0.668F, 0.882F, -1.231F, 0.22F, 1.574F, -1.814F, 0.22F, 1.574F, 2.19F, -0.668F, 0.882F, 2.19F); // Belly plate
		bodyModel[29].setRotationPoint(0F, 0F, 0F);

		bodyModel[30].addShapeBox(2F, -10F, -4F, 1, 1, 1, 0F, -1.22F, -0.884F, -2.275F, 1.646F, -2.23F, -1.981F, 1.646F, -2.23F, 3F, -1.22F, -0.884F, 3F, -0.576F, 1.345F, -0.754F, 1.646F, 2.422F, -1.813F, 1.646F, 2.422F, 3F, -0.576F, 1.345F, 3F); // Shoulder plate seam
		bodyModel[30].setRotationPoint(0F, 0F, 0F);

		bodyModel[31].addShapeBox(2F, -10F, -4F, 1, 1, 1, 0F, -1.312F, -0.769F, -2.259F, 1.738F, -2.153F, -1.887F, 1.738F, -2.153F, 3F, -1.312F, -0.769F, 3F, -0.76F, 1.268F, -0.76F, 1.738F, 2.422F, -1.699F, 1.738F, 2.422F, 3F, -0.76F, 1.268F, 3F); // Shoulder plate
		bodyModel[31].setRotationPoint(0F, 0F, 0F);

		bodyModel[32].addShapeBox(2F, -8F, -4F, 1, 1, 1, 0F, -0.668F, -0.384F, -0.804F, 1.646F, -1.499F, -1.802F, 1.646F, -1.499F, 3F, -0.668F, -0.384F, 3F, -0.99F, 0.729F, -0.823F, 1.646F, 1.498F, -1.686F, 1.646F, 1.498F, 3F, -0.99F, 0.729F, 3F); // Shoulder plate seam
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		bodyModel[33].addShapeBox(2F, -8F, -4F, 1, 1, 1, 0F, -0.76F, -0.268F, -0.76F, 1.738F, -1.422F, -1.699F, 1.738F, -1.422F, 3F, -0.76F, -0.268F, 3F, -1.174F, 0.652F, -0.829F, 1.738F, 1.498F, -1.572F, 1.738F, 1.498F, 3F, -1.174F, 0.652F, 3F); // Shoulder plate
		bodyModel[33].setRotationPoint(0F, 0F, 0F);

		bodyModel[34].addShapeBox(2F, -7F, -4F, 1, 1, 1, 0F, -0.99F, -0.729F, -0.823F, 1.646F, -1.498F, -1.686F, 1.646F, -1.498F, 3F, -0.99F, -0.729F, 3F, -1.266F, 1.19F, -1.006F, 1.646F, 1.729F, -1.686F, 1.646F, 1.729F, 3F, -1.266F, 1.19F, 3F); // Shoulder plate seam
		bodyModel[34].setRotationPoint(0F, 0F, 0F);

		bodyModel[35].addShapeBox(3F, -7F, -4F, 1, 1, 1, 0F, -0.174F, -0.652F, -0.829F, 0.738F, -1.498F, -1.572F, 0.738F, -1.498F, 3F, -0.174F, -0.652F, 3F, -0.45F, 1.037F, -0.984F, 0.738F, 1.575F, -1.572F, 0.738F, 1.575F, 3F, -0.45F, 1.037F, 3F); // Shoulder plate
		bodyModel[35].setRotationPoint(0F, 0F, 0F);

		bodyModel[36].addShapeBox(0F, -11F, -4F, 1, 1, 1, 0F, -0.92F, -0.9F, -1.839F, 0.84F, -0.9F, -2.55F, 0.84F, -0.9F, 3F, -0.92F, -0.9F, 3F, -0.92F, 0.922F, -0.824F, 2.606F, 0.976F, -2.103F, 2.606F, 0.976F, 3F, -0.92F, 0.922F, 3F); // Collar seam
		bodyModel[36].setRotationPoint(0F, 0F, 0F);

		bodyModel[37].addShapeBox(0F, -11F, -4F, 1, 1, 1, 0F, -0.92F, -0.807F, -1.826F, 0.886F, -0.807F, -2.603F, 0.886F, -0.807F, 3F, -0.92F, -0.807F, 3F, -0.92F, 0.922F, -0.71F, 2.496F, 0.884F, -2.013F, 2.496F, 0.884F, 3F, -0.92F, 0.922F, 3F); // Collar
		bodyModel[37].setRotationPoint(0F, 0F, 0F);

		bodyModel[38].addShapeBox(0F, -10F, -4F, 1, 1, 1, 0F, -0.92F, -1.015F, -0.787F, 2.45F, -0.976F, -2.103F, 2.45F, -0.976F, 3F, -0.92F, -1.015F, 3F, -0.92F, 1.345F, -0.28F, 1.502F, 1.053F, -0.654F, 1.502F, 1.053F, 3F, -0.92F, 1.345F, 3F); // Collar seam
		bodyModel[38].setRotationPoint(0F, 0F, 0F);

		bodyModel[39].addShapeBox(0F, -10F, -4F, 1, 1, 1, 0F, -0.92F, -0.922F, -0.71F, 2.496F, -0.884F, -2.013F, 2.496F, -0.884F, 3F, -0.92F, -0.922F, 3F, -0.92F, 1.345F, -0.166F, 1.392F, 0.961F, -0.531F, 1.392F, 0.961F, 3F, -0.92F, 1.345F, 3F); // Collar
		bodyModel[39].setRotationPoint(0F, 0F, 0F);

		bodyModel[40].addShapeBox(0F, -8F, -4F, 1, 1, 1, 0F, -0.92F, -0.345F, -0.28F, 1.502F, -0.053F, -0.654F, 1.502F, -0.053F, 3F, -0.92F, -0.345F, 3F, -0.92F, 0.114F, -0.174F, 0.84F, -0.193F, -0.355F, 0.84F, -0.193F, 3F, -0.92F, 0.114F, 3F); // Collar seam
		bodyModel[40].setRotationPoint(0F, 0F, 0F);

		bodyModel[41].addShapeBox(0F, -9F, -4F, 1, 1, 1, 0F, -0.92F, -1.345F, -0.166F, 1.392F, -0.961F, -0.531F, 1.392F, -0.961F, 3F, -0.92F, -1.345F, 3F, -0.92F, 0.96F, -0.081F, 0.748F, 0.653F, -0.248F, 0.748F, 0.653F, 3F, -0.92F, 0.96F, 3F); // Collar
		bodyModel[41].setRotationPoint(0F, 0F, 0F);

		bodyModel[42].addShapeBox(2F, -10F, 0F, 1, 1, 1, 0F, -1.22F, -0.884F, 0F, 1.646F, -2.23F, 0F, 1.646F, -2.23F, 1.044F, -1.22F, -0.884F, 0.654F, -0.484F, 1.345F, 0F, 1.646F, 2.422F, 0F, 1.646F, 2.422F, 1.162F, -0.484F, 1.345F, 2.112F); // Rear shoulder plate seam
		bodyModel[42].setRotationPoint(0F, 0F, 0F);

		bodyModel[43].addShapeBox(2F, -10F, 0F, 1, 1, 1, 0F, -1.312F, -0.769F, 0F, 1.738F, -2.153F, 0F, 1.738F, -2.153F, 1.133F, -1.312F, -0.769F, 0.67F, -0.668F, 1.268F, 0F, 1.738F, 2.422F, 0F, 1.738F, 2.422F, 1.276F, -0.668F, 1.268F, 2.146F); // Rear shoulder plate
		bodyModel[43].setRotationPoint(0F, 0F, 0F);

		bodyModel[44].addShapeBox(2F, -8F, 0F, 1, 1, 1, 0F, -0.484F, -0.345F, 0F, 1.646F, -1.422F, 0F, 1.646F, -1.422F, 1.162F, -0.484F, -0.345F, 2.112F, -0.944F, 1.806F, 0F, 1.646F, 2.729F, 0F, 1.646F, 2.729F, 1.152F, -0.944F, 1.806F, 1.914F); // Rear shoulder plate seam
		bodyModel[44].setRotationPoint(0F, 0F, 0F);

		bodyModel[45].addShapeBox(2F, -8F, 0F, 1, 1, 1, 0F, -0.668F, -0.268F, 0F, 1.738F, -1.422F, 0F, 1.738F, -1.422F, 1.276F, -0.668F, -0.268F, 2.146F, -1.128F, 1.652F, 0F, 1.738F, 2.575F, 0F, 1.738F, 2.575F, 1.276F, -1.128F, 1.652F, 1.97F); // Rear shoulder plate
		bodyModel[45].setRotationPoint(0F, 0F, 0F);

		bodyModel[46].addShapeBox(0F, -11F, 0F, 1, 1, 1, 0F, 0F, -0.861F, 0F, 0.84F, -0.9F, 0F, 0.84F, -0.9F, 0.205F, 0F, -0.861F, 0.878F, 0F, 0.922F, 0F, 2.606F, 0.976F, 0F, 2.606F, 0.976F, 0.777F, 0F, 0.922F, 2.009F); // Rear collar seam
		bodyModel[46].setRotationPoint(0F, 0F, 0F);

		bodyModel[47].addShapeBox(0F, -11F, 0F, 1, 1, 1, 0F, 0F, -0.769F, 0F, 0.886F, -0.807F, 0F, 0.886F, -0.807F, 0.171F, 0F, -0.769F, 0.931F, 0F, 0.922F, 0F, 2.496F, 0.884F, 0F, 2.496F, 0.884F, 0.861F, 0F, 0.922F, 2.123F); // Rear collar
		bodyModel[47].setRotationPoint(0F, 0F, 0F);

		bodyModel[48].addShapeBox(0F, -10F, 0F, 1, 1, 1, 0F, 0F, -0.922F, 0F, 2.606F, -0.976F, 0F, 2.606F, -0.976F, 0.777F, 0F, -0.922F, 2.009F, 0F, 1.576F, 0F, 1.392F, 1.268F, 0F, 1.392F, 1.268F, 2.262F, 0F, 1.576F, 2.636F); // Rear collar seam
		bodyModel[48].setRotationPoint(0F, 0F, 0F);

		bodyModel[49].addShapeBox(0F, -10F, 0F, 1, 1, 1, 0F, 0F, -0.922F, 0F, 2.496F, -0.884F, 0F, 2.496F, -0.884F, 0.861F, 0F, -0.922F, 2.123F, 0F, 1.422F, 0F, 1.3F, 1.114F, 0F, 1.3F, 1.114F, 2.318F, 0F, 1.422F, 2.743F); // Rear collar
		bodyModel[49].setRotationPoint(0F, 0F, 0F);

		bodyModel[50].addShapeBox(-2F, -11F, -3F, 1, 1, 1, 0F, -0.988F, -0.807F, -1.575F, 1F, -0.807F, -1.385F, 1F, -0.807F, 2F, -0.988F, -0.807F, 2F, -0.229F, 0.807F, -0.625F, 1F, 0.807F, -0.34F, 1F, 0.807F, 2F, -0.229F, 0.807F, 2F); // Chest
		bodyModel[50].setRotationPoint(0F, 0F, 0F);

		bodyModel[51].addShapeBox(-4F, -11F, -3F, 1, 1, 1, 0F, -2.16F, -0.807F, -2.335F, 1.988F, -0.807F, -1.575F, 1.988F, -0.807F, 2F, -2.16F, -0.807F, 2F, -0.78F, 0.807F, -1.765F, 1.229F, 0.807F, -0.625F, 1.229F, 0.807F, 2F, -0.78F, 0.807F, 2F); // Chest
		bodyModel[51].setRotationPoint(0F, 0F, 0F);

		bodyModel[52].addShapeBox(-3F, -10F, -4F, 1, 1, 1, 0F, -1.229F, -0.807F, -1.625F, 2F, -0.807F, -1.34F, 2F, -0.807F, 3F, -1.229F, -0.807F, 3F, -0.47F, 1.268F, -1.15F, 2F, 1.268F, -0.77F, 2F, 1.268F, 3F, -0.47F, 1.268F, 3F); // Chest
		bodyModel[52].setRotationPoint(0F, 0F, 0F);

		bodyModel[53].addShapeBox(-5F, -10F, -3F, 1, 1, 1, 0F, -1.78F, -0.807F, -1.765F, 2.229F, -0.807F, -0.625F, 2.229F, -0.807F, 2F, -1.78F, -0.807F, 2F, -0.4F, 1.268F, -1.385F, 1.47F, 1.268F, -0.15F, 1.47F, 1.268F, 2F, -0.4F, 1.268F, 2F); // Chest
		bodyModel[53].setRotationPoint(0F, 0F, 0F);

		bodyModel[54].addShapeBox(-3F, -8F, -4F, 1, 1, 1, 0F, -0.47F, -0.268F, -1.15F, 2F, -0.268F, -0.77F, 2F, -0.268F, 3F, -0.47F, -0.268F, 3F, -0.495F, 1.345F, -0.865F, 2F, 1.345F, -0.485F, 2F, 1.345F, 3F, -0.495F, 1.345F, 3F); // Chest
		bodyModel[54].setRotationPoint(0F, 0F, 0F);

		bodyModel[55].addShapeBox(-5F, -8F, -4F, 1, 1, 1, 0F, -0.4F, -0.268F, -2.385F, 1.47F, -0.268F, -1.15F, 1.47F, -0.268F, 3F, -0.4F, -0.268F, 3F, -0.446F, 1.345F, -2.1F, 1.495F, 1.345F, -0.865F, 1.495F, 1.345F, 3F, -0.446F, 1.345F, 3F); // Chest
		bodyModel[55].setRotationPoint(0F, 0F, 0F);

		bodyModel[56].addShapeBox(-3F, -6F, -4F, 1, 1, 1, 0F, -0.495F, -0.345F, -0.865F, 2F, -0.345F, -0.485F, 2F, -0.345F, 3F, -0.495F, -0.345F, 3F, -0.622F, 0.729F, -0.96F, 2F, 0.729F, -0.58F, 2F, 0.729F, 3F, -0.622F, 0.729F, 3F); // Chest
		bodyModel[56].setRotationPoint(0F, 0F, 0F);

		bodyModel[57].addShapeBox(-5F, -6F, -4F, 1, 1, 1, 0F, -0.446F, -0.345F, -2.1F, 1.495F, -0.345F, -0.865F, 1.495F, -0.345F, 3F, -0.446F, -0.345F, 3F, -0.676F, 0.729F, -2.1F, 1.622F, 0.729F, -0.96F, 1.622F, 0.729F, 3F, -0.676F, 0.729F, 3F); // Chest
		bodyModel[57].setRotationPoint(0F, 0F, 0F);

		bodyModel[58].addShapeBox(-2F, -11F, 0F, 1, 1, 1, 0F, -0.988F, -0.807F, 0F, 1F, -0.807F, 0F, 1F, -0.807F, 0.235F, -0.988F, -0.807F, 0.045F, -0.229F, 0.807F, 0F, 1F, 0.807F, 0F, 1F, 0.807F, 1.375F, -0.229F, 0.807F, 1.09F); // Back
		bodyModel[58].setRotationPoint(0F, 0F, 0F);

		bodyModel[59].addShapeBox(-4F, -11F, 0F, 1, 1, 1, 0F, -2.16F, -0.807F, 0F, 1.988F, -0.807F, 0F, 1.988F, -0.807F, 0.045F, -2.16F, -0.807F, -0.525F, -0.78F, 0.807F, 0F, 1.229F, 0.807F, 0F, 1.229F, 0.807F, 1.09F, -0.78F, 0.807F, 0.14F); // Back
		bodyModel[59].setRotationPoint(0F, 0F, 0F);

		bodyModel[60].addShapeBox(-3F, -10F, 0F, 1, 1, 1, 0F, -1.229F, -0.807F, 0F, 2F, -0.807F, 0F, 2F, -0.807F, 1.375F, -1.229F, -0.807F, 1.09F, -0.47F, 1.268F, 0F, 2F, 1.268F, 0F, 2F, 1.268F, 2.04F, -0.47F, 1.268F, 1.66F); // Back
		bodyModel[60].setRotationPoint(0F, 0F, 0F);

		bodyModel[61].addShapeBox(-5F, -10F, 0F, 1, 1, 1, 0F, -1.78F, -0.807F, 0F, 2.229F, -0.807F, 0F, 2.229F, -0.807F, 1.09F, -1.78F, -0.807F, 0.14F, -0.4F, 1.268F, 0F, 1.47F, 1.268F, 0F, 1.47F, 1.268F, 1.66F, -0.4F, 1.268F, 0.615F); // Back
		bodyModel[61].setRotationPoint(0F, 0F, 0F);

		bodyModel[62].addShapeBox(-3F, -8F, 0F, 1, 1, 1, 0F, -0.47F, -0.268F, 0F, 2F, -0.268F, 0F, 2F, -0.268F, 2.04F, -0.47F, -0.268F, 1.66F, -0.495F, 1.345F, 0F, 2F, 1.345F, 0F, 2F, 1.345F, 2.135F, -0.495F, 1.345F, 1.755F); // Back
		bodyModel[62].setRotationPoint(0F, 0F, 0F);

		bodyModel[63].addShapeBox(-5F, -8F, 0F, 1, 1, 1, 0F, -0.4F, -0.268F, 0F, 1.47F, -0.268F, 0F, 1.47F, -0.268F, 1.66F, -0.4F, -0.268F, 0.615F, -0.446F, 1.345F, 0F, 1.495F, 1.345F, 0F, 1.495F, 1.345F, 1.755F, -0.446F, 1.345F, 0.805F); // Back
		bodyModel[63].setRotationPoint(0F, 0F, 0F);

		bodyModel[64].addShapeBox(-3F, -6F, 0F, 1, 1, 1, 0F, -0.495F, -0.345F, 0F, 2F, -0.345F, 0F, 2F, -0.345F, 2.135F, -0.495F, -0.345F, 1.755F, -0.622F, 0.729F, 0F, 2F, 0.729F, 0F, 2F, 0.729F, 1.945F, -0.622F, 0.729F, 1.565F); // Back
		bodyModel[64].setRotationPoint(0F, 0F, 0F);

		bodyModel[65].addShapeBox(-5F, -6F, 0F, 1, 1, 1, 0F, -0.446F, -0.345F, 0F, 1.495F, -0.345F, 0F, 1.495F, -0.345F, 1.755F, -0.446F, -0.345F, 0.805F, -0.676F, 0.729F, 0F, 1.622F, 0.729F, 0F, 1.622F, 0.729F, 1.565F, -0.676F, 0.729F, 0.71F); // Back
		bodyModel[65].setRotationPoint(0F, 0F, 0F);

		bodyModel[66].addShapeBox(-3F, -5F, 0F, 1, 1, 1, 0F, -0.622F, -0.729F, 0F, 2F, -0.729F, 0F, 2F, -0.729F, 1.945F, -0.622F, -0.729F, 1.565F, -0.875F, 1.267F, 0F, 2F, 1.267F, 0F, 2F, 1.267F, 1.47F, -0.875F, 1.267F, 1.185F); // Back
		bodyModel[66].setRotationPoint(0F, 0F, 0F);

		bodyModel[67].addShapeBox(-5F, -5F, 0F, 1, 1, 1, 0F, -0.676F, -0.729F, 0F, 1.622F, -0.729F, 0F, 1.622F, -0.729F, 1.565F, -0.676F, -0.729F, 0.71F, -1.136F, 1.267F, 0F, 1.875F, 1.267F, 0F, 1.875F, 1.267F, 1.185F, -1.136F, 1.267F, 0.52F); // Back
		bodyModel[67].setRotationPoint(0F, 0F, 0F);

		bodyModel[68].addShapeBox(-3F, -3F, 0F, 1, 1, 1, 0F, -0.875F, -0.267F, 0F, 2F, -0.267F, 0F, 2F, -0.267F, 1.47F, -0.875F, -0.267F, 1.185F, -1.229F, 0.805F, 0F, 2F, 0.805F, 0F, 2F, 0.805F, 0.805F, -1.229F, 0.805F, 0.71F); // Back
		bodyModel[68].setRotationPoint(0F, 0F, 0F);

		bodyModel[69].addShapeBox(-4F, -3F, 0F, 1, 1, 1, 0F, -0.136F, -0.267F, 0F, 0.875F, -0.267F, 0F, 0.875F, -0.267F, 1.185F, -0.136F, -0.267F, 0.52F, -0.78F, 0.805F, 0F, 1.229F, 0.805F, 0F, 1.229F, 0.805F, 0.71F, -0.78F, 0.805F, 0.33F); // Back
		bodyModel[69].setRotationPoint(0F, 0F, 0F);

		bodyModel[70].addShapeBox(-2F, -5F, -4F, 1, 1, 1, 0F, -0.712F, -0.729F, -0.786F, 1F, -0.729F, -0.58F, 1F, -0.729F, 0.435F, -0.712F, -0.729F, 0.641F, -0.712F, -0.002F, -0.864F, 1F, -0.156F, -0.616F, 1F, -0.156F, 0.471F, -0.712F, -0.002F, 0.719F); // Chest arch
		bodyModel[70].setRotationPoint(0F, 0F, 0F);

		bodyModel[71].addShapeBox(-3F, -5F, -4F, 1, 1, 1, 0F, -0.516F, -0.729F, -1.022F, 0.712F, -0.729F, -0.786F, 0.712F, -0.729F, 0.641F, -0.516F, -0.729F, 0.877F, -0.516F, 0.805F, -1.384F, 0.712F, -0.002F, -0.864F, 0.712F, -0.002F, 0.719F, -0.516F, 0.805F, 1.239F); // Chest arch
		bodyModel[71].setRotationPoint(0F, 0F, 0F);

		bodyModel[72].addShapeBox(-5F, -5F, -3F, 1, 1, 1, 0F, -0.676F, -0.729F, -1.1F, 1.516F, -0.729F, -0.022F, 1.516F, -0.729F, 2F, -0.676F, -0.729F, 2F, -1.136F, 1.267F, -1.29F, 1.516F, 0.805F, -0.384F, 1.516F, 0.805F, 2F, -1.136F, 1.267F, 2F); // Chest arch
		bodyModel[72].setRotationPoint(0F, 0F, 0F);

		bodyModel[73].addShapeBox(-4F, -4F, -3F, 1, 1, 1, 0F, -0.136F, -1.267F, -1.29F, 0.516F, -0.805F, -0.384F, 0.516F, -0.805F, 2F, -0.136F, -1.267F, 2F, -0.78F, 1.805F, -1.575F, -0.128F, 0.882F, -1.146F, -0.128F, 0.882F, 2F, -0.78F, 1.805F, 2F); // Chest arch
		bodyModel[73].setRotationPoint(0F, 0F, 0F);

		bodyModel[74].addShapeBox(-2F, -5F, -4F, 1, 1, 1, 0F, -0.712F, -0.729F, -0.995F, 1F, -0.729F, -0.789F, 1F, -0.729F, 3F, -0.712F, -0.729F, 3F, -0.712F, 0.19F, -1.128F, 1F, 0.036F, -0.884F, 1F, 0.036F, 3F, -0.712F, 0.19F, 3F); // Chest arch seam
		bodyModel[74].setRotationPoint(0F, 0F, 0F);

		bodyModel[75].addShapeBox(-3F, -5F, -4F, 1, 1, 1, 0F, -0.608F, -0.729F, -1.177F, 0.804F, -0.729F, -0.98F, 0.804F, -0.729F, 3F, -0.608F, -0.729F, 3F, -0.654F, 0.998F, -1.58F, 0.804F, 0.19F, -1.114F, 0.804F, 0.19F, 3F, -0.654F, 0.998F, 3F); // Chest arch seam
		bodyModel[75].setRotationPoint(0F, 0F, 0F);

		bodyModel[76].addShapeBox(-4F, -4F, -3F, 1, 1, 1, 0F, -0.504F, -1.267F, -1.298F, 0.7F, -0.805F, -0.49F, 0.7F, -0.805F, 2F, -0.504F, -1.267F, 2F, -0.918F, 1.651F, -1.649F, 0.24F, 0.959F, -1.19F, 0.24F, 0.959F, 2F, -0.918F, 1.651F, 2F); // Chest arch seam
		bodyModel[76].setRotationPoint(0F, 0F, 0F);

		bodyModel[77].addShapeBox(-2F, -5F, -4F, 1, 1, 1, 0F, -0.62F, -0.806F, -1.155F, 1F, -0.652F, -0.907F, 1F, -0.652F, 3.19F, -0.62F, -0.806F, 3.19F, -0.62F, 1.344F, -1.6F, 1F, 1.19F, -1.364F, 1F, 1.19F, 3.19F, -0.62F, 1.344F, 3.19F); // Belly plate
		bodyModel[77].setRotationPoint(0F, 0F, 0F);

		bodyModel[78].addShapeBox(-3F, -5F, -3F, 1, 1, 1, 0F, -0.24F, -1.805F, -0.871F, 0.62F, -0.806F, -0.155F, 0.62F, -0.806F, 2.19F, -0.24F, -1.805F, 2.19F, -0.332F, 1.882F, -1.231F, 0.62F, 1.344F, -0.6F, 0.62F, 1.344F, 2.19F, -0.332F, 1.882F, 2.19F); // Belly plate
		bodyModel[78].setRotationPoint(0F, 0F, 0F);

		bodyModel[79].addShapeBox(-4F, -4F, -3F, 1, 1, 1, 0F, -0.55F, -1.728F, -1.589F, 0.24F, -0.805F, -0.871F, 0.24F, -0.805F, 2.19F, -0.55F, -1.728F, 2.19F, -0.78F, 1.574F, -1.814F, 0.332F, 0.882F, -1.231F, 0.332F, 0.882F, 2.19F, -0.78F, 1.574F, 2.19F); // Belly plate
		bodyModel[79].setRotationPoint(0F, 0F, 0F);

		bodyModel[80].addShapeBox(-5F, -10F, -4F, 1, 1, 1, 0F, -0.354F, -2.23F, -1.981F, 0.78F, -0.884F, -2.275F, 0.78F, -0.884F, 3F, -0.354F, -2.23F, 3F, -0.354F, 2.422F, -1.813F, 1.424F, 1.345F, -0.754F, 1.424F, 1.345F, 3F, -0.354F, 2.422F, 3F); // Shoulder plate seam
		bodyModel[80].setRotationPoint(0F, 0F, 0F);

		bodyModel[81].addShapeBox(-5F, -10F, -4F, 1, 1, 1, 0F, -0.262F, -2.153F, -1.887F, 0.688F, -0.769F, -2.259F, 0.688F, -0.769F, 3F, -0.262F, -2.153F, 3F, -0.262F, 2.422F, -1.699F, 1.24F, 1.268F, -0.76F, 1.24F, 1.268F, 3F, -0.262F, 2.422F, 3F); // Shoulder plate
		bodyModel[81].setRotationPoint(0F, 0F, 0F);

		bodyModel[82].addShapeBox(-5F, -8F, -4F, 1, 1, 1, 0F, -0.354F, -1.499F, -1.802F, 1.332F, -0.384F, -0.804F, 1.332F, -0.384F, 3F, -0.354F, -1.499F, 3F, -0.354F, 1.498F, -1.686F, 1.01F, 0.729F, -0.823F, 1.01F, 0.729F, 3F, -0.354F, 1.498F, 3F); // Shoulder plate seam
		bodyModel[82].setRotationPoint(0F, 0F, 0F);

		bodyModel[83].addShapeBox(-5F, -8F, -4F, 1, 1, 1, 0F, -0.262F, -1.422F, -1.699F, 1.24F, -0.268F, -0.76F, 1.24F, -0.268F, 3F, -0.262F, -1.422F, 3F, -0.262F, 1.498F, -1.572F, 0.826F, 0.652F, -0.829F, 0.826F, 0.652F, 3F, -0.262F, 1.498F, 3F); // Shoulder plate
		bodyModel[83].setRotationPoint(0F, 0F, 0F);

		bodyModel[84].addShapeBox(-5F, -7F, -4F, 1, 1, 1, 0F, -0.354F, -1.498F, -1.686F, 1.01F, -0.729F, -0.823F, 1.01F, -0.729F, 3F, -0.354F, -1.498F, 3F, -0.354F, 1.729F, -1.686F, 0.734F, 1.19F, -1.006F, 0.734F, 1.19F, 3F, -0.354F, 1.729F, 3F); // Shoulder plate seam
		bodyModel[84].setRotationPoint(0F, 0F, 0F);

		bodyModel[85].addShapeBox(-5F, -7F, -4F, 1, 1, 1, 0F, -0.262F, -1.498F, -1.572F, 0.826F, -0.652F, -0.829F, 0.826F, -0.652F, 3F, -0.262F, -1.498F, 3F, -0.262F, 1.575F, -1.572F, 0.55F, 1.037F, -0.984F, 0.55F, 1.037F, 3F, -0.262F, 1.575F, 3F); // Shoulder plate
		bodyModel[85].setRotationPoint(0F, 0F, 0F);

		bodyModel[86].addShapeBox(-4F, -11F, -4F, 1, 1, 1, 0F, -2.16F, -0.9F, -2.55F, 2.08F, -0.9F, -1.839F, 2.08F, -0.9F, 3F, -2.16F, -0.9F, 3F, -0.394F, 0.976F, -2.103F, 2.08F, 0.922F, -0.824F, 2.08F, 0.922F, 3F, -0.394F, 0.976F, 3F); // Collar seam
		bodyModel[86].setRotationPoint(0F, 0F, 0F);

		bodyModel[87].addShapeBox(-4F, -11F, -4F, 1, 1, 1, 0F, -2.114F, -0.807F, -2.603F, 2.08F, -0.807F, -1.826F, 2.08F, -0.807F, 3F, -2.114F, -0.807F, 3F, -0.504F, 0.884F, -2.013F, 2.08F, 0.922F, -0.71F, 2.08F, 0.922F, 3F, -0.504F, 0.884F, 3F); // Collar
		bodyModel[87].setRotationPoint(0F, 0F, 0F);

		bodyModel[88].addShapeBox(-4F, -10F, -4F, 1, 1, 1, 0F, -0.55F, -0.976F, -2.103F, 2.08F, -1.015F, -0.787F, 2.08F, -1.015F, 3F, -0.55F, -0.976F, 3F, -1.498F, 1.053F, -0.654F, 2.08F, 1.345F, -0.28F, 2.08F, 1.345F, 3F, -1.498F, 1.053F, 3F); // Collar seam
		bodyModel[88].setRotationPoint(0F, 0F, 0F);

		bodyModel[89].addShapeBox(-4F, -10F, -4F, 1, 1, 1, 0F, -0.504F, -0.884F, -2.013F, 2.08F, -0.922F, -0.71F, 2.08F, -0.922F, 3F, -0.504F, -0.884F, 3F, -1.608F, 0.961F, -0.531F, 2.08F, 1.345F, -0.166F, 2.08F, 1.345F, 3F, -1.608F, 0.961F, 3F); // Collar
		bodyModel[89].setRotationPoint(0F, 0F, 0F);

		bodyModel[90].addShapeBox(-3F, -8F, -4F, 1, 1, 1, 0F, -0.498F, -0.053F, -0.654F, 1.08F, -0.345F, -0.28F, 1.08F, -0.345F, 3F, -0.498F, -0.053F, 3F, -1.16F, -0.193F, -0.355F, 1.08F, 0.114F, -0.174F, 1.08F, 0.114F, 3F, -1.16F, -0.193F, 3F); // Collar seam
		bodyModel[90].setRotationPoint(0F, 0F, 0F);

		bodyModel[91].addShapeBox(-3F, -9F, -4F, 1, 1, 1, 0F, -0.608F, -0.961F, -0.531F, 1.08F, -1.345F, -0.166F, 1.08F, -1.345F, 3F, -0.608F, -0.961F, 3F, -1.252F, 0.653F, -0.248F, 1.08F, 0.96F, -0.081F, 1.08F, 0.96F, 3F, -1.252F, 0.653F, 3F); // Collar
		bodyModel[91].setRotationPoint(0F, 0F, 0F);

		bodyModel[92].addShapeBox(-5F, -10F, 0F, 1, 1, 1, 0F, -0.354F, -2.23F, 0F, 0.78F, -0.884F, 0F, 0.78F, -0.884F, 0.654F, -0.354F, -2.23F, 1.044F, -0.354F, 2.422F, 0F, 1.516F, 1.345F, 0F, 1.516F, 1.345F, 2.112F, -0.354F, 2.422F, 1.162F); // Rear shoulder plate seam
		bodyModel[92].setRotationPoint(0F, 0F, 0F);

		bodyModel[93].addShapeBox(-5F, -10F, 0F, 1, 1, 1, 0F, -0.262F, -2.153F, 0F, 0.688F, -0.769F, 0F, 0.688F, -0.769F, 0.67F, -0.262F, -2.153F, 1.133F, -0.262F, 2.422F, 0F, 1.332F, 1.268F, 0F, 1.332F, 1.268F, 2.146F, -0.262F, 2.422F, 1.276F); // Rear shoulder plate
		bodyModel[93].setRotationPoint(0F, 0F, 0F);

		bodyModel[94].addShapeBox(-5F, -8F, 0F, 1, 1, 1, 0F, -0.354F, -1.422F, 0F, 1.516F, -0.345F, 0F, 1.516F, -0.345F, 2.112F, -0.354F, -1.422F, 1.162F, -0.354F, 2.729F, 0F, 1.056F, 1.806F, 0F, 1.056F, 1.806F, 1.914F, -0.354F, 2.729F, 1.152F); // Rear shoulder plate seam
		bodyModel[94].setRotationPoint(0F, 0F, 0F);

		bodyModel[95].addShapeBox(-5F, -8F, 0F, 1, 1, 1, 0F, -0.262F, -1.422F, 0F, 1.332F, -0.268F, 0F, 1.332F, -0.268F, 2.146F, -0.262F, -1.422F, 1.276F, -0.262F, 2.575F, 0F, 0.872F, 1.652F, 0F, 0.872F, 1.652F, 1.97F, -0.262F, 2.575F, 1.276F); // Rear shoulder plate
		bodyModel[95].setRotationPoint(0F, 0F, 0F);

		bodyModel[96].addShapeBox(-4F, -11F, 0F, 1, 1, 1, 0F, -2.16F, -0.9F, 0F, 3F, -0.861F, 0F, 3F, -0.861F, 0.878F, -2.16F, -0.9F, 0.205F, -0.394F, 0.976F, 0F, 3F, 0.922F, 0F, 3F, 0.922F, 2.009F, -0.394F, 0.976F, 0.777F); // Rear collar seam
		bodyModel[96].setRotationPoint(0F, 0F, 0F);

		bodyModel[97].addShapeBox(-4F, -11F, 0F, 1, 1, 1, 0F, -2.114F, -0.807F, 0F, 3F, -0.769F, 0F, 3F, -0.769F, 0.931F, -2.114F, -0.807F, 0.171F, -0.504F, 0.884F, 0F, 3F, 0.922F, 0F, 3F, 0.922F, 2.123F, -0.504F, 0.884F, 0.861F); // Rear collar
		bodyModel[97].setRotationPoint(0F, 0F, 0F);

		bodyModel[98].addShapeBox(-4F, -10F, 0F, 1, 1, 1, 0F, -0.394F, -0.976F, 0F, 3F, -0.922F, 0F, 3F, -0.922F, 2.009F, -0.394F, -0.976F, 0.777F, -1.608F, 1.268F, 0F, 3F, 1.576F, 0F, 3F, 1.576F, 2.636F, -1.608F, 1.268F, 2.262F); // Rear collar seam
		bodyModel[98].setRotationPoint(0F, 0F, 0F);

		bodyModel[99].addShapeBox(-4F, -10F, 0F, 1, 1, 1, 0F, -0.504F, -0.884F, 0F, 3F, -0.922F, 0F, 3F, -0.922F, 2.123F, -0.504F, -0.884F, 0.861F, -1.7F, 1.114F, 0F, 3F, 1.422F, 0F, 3F, 1.422F, 2.743F, -1.7F, 1.114F, 2.318F); // Rear collar
		bodyModel[99].setRotationPoint(0F, 0F, 0F);

		bodyModel[100].addShapeBox(-1F, -8F, 0F, 1, 1, 1, 0F, -0.172F, -0.499F, 0F, 0.828F, -0.499F, 0F, 0.828F, -0.499F, 2.336F, -0.172F, -0.499F, 2.336F, -0.172F, 1.345F, 0F, 0.828F, 1.345F, 0F, 0.828F, 1.345F, 2.42F, -0.172F, 1.345F, 2.42F); // Spine
		bodyModel[100].setRotationPoint(0F, 0F, 0F);

		bodyModel[101].addShapeBox(-1F, -6F, 0F, 1, 1, 1, 0F, -0.172F, -0.345F, 0F, 0.828F, -0.345F, 0F, 0.828F, -0.345F, 2.42F, -0.172F, -0.345F, 2.42F, -0.264F, 0.729F, 0F, 0.736F, 0.729F, 0F, 0.736F, 0.729F, 2.23F, -0.264F, 0.729F, 2.23F); // Spine
		bodyModel[101].setRotationPoint(0F, 0F, 0F);

		bodyModel[102].addShapeBox(-1F, -5F, 0F, 1, 1, 1, 0F, -0.264F, -0.729F, 0F, 0.736F, -0.729F, 0F, 0.736F, -0.729F, 2.23F, -0.264F, -0.729F, 2.23F, -0.356F, 1.267F, 0F, 0.644F, 1.267F, 0F, 0.644F, 1.267F, 1.755F, -0.356F, 1.267F, 1.755F); // Spine
		bodyModel[102].setRotationPoint(0F, 0F, 0F);

		bodyModel[103].addShapeBox(-1F, -3F, 0F, 1, 1, 1, 0F, -0.356F, -0.267F, 0F, 0.644F, -0.267F, 0F, 0.644F, -0.267F, 1.755F, -0.356F, -0.267F, 1.755F, -0.54F, 0.805F, 0F, 0.46F, 0.805F, 0F, 0.46F, 0.805F, 1.09F, -0.54F, 0.805F, 1.09F); // Spine
		bodyModel[103].setRotationPoint(0F, 0F, 0F);

		bodyModel[104].addShapeBox(-2F, -11F, -4F, 1, 1, 1, 0F, -0.942F, -0.423F, -2.1F, 2.058F, -0.423F, -2.1F, 2.058F, -0.423F, 3.57F, -0.942F, -0.423F, 3.57F, -0.804F, 0.884F, -0.438F, 2.196F, 0.884F, -0.438F, 2.196F, 0.884F, 3.57F, -0.804F, 0.884F, 3.57F); // Head
		bodyModel[104].setRotationPoint(0F, 0F, 0F);

		bodyModel[105].addShapeBox(-2F, -10F, -5F, 1, 1, 1, 0F, -0.804F, -0.884F, -1.438F, 2.196F, -0.884F, -1.438F, 2.196F, -0.884F, 3.05F, -0.804F, -0.884F, 3.05F, -0.988F, 2.422F, -0.678F, 2.012F, 2.422F, -0.678F, 2.012F, 2.422F, 1.625F, -0.988F, 2.422F, 1.625F); // Snout
		bodyModel[105].setRotationPoint(0F, 0F, 0F);

		bodyModel[106].addShapeBox(-2F, -10F, -4F, 1, 1, 1, 0F, -0.694F, -0.807F, -0.58F, 2.306F, -0.807F, -0.58F, 2.306F, -0.807F, 2.05F, -0.694F, -0.807F, 2.05F, -0.786F, 1.345F, -0.086F, 2.214F, 1.345F, -0.086F, 2.214F, 1.345F, 2.05F, -0.786F, 1.345F, 2.05F); // Snout seam
		bodyModel[106].setRotationPoint(0F, 0F, 0F);

		bodyModel[107].addShapeBox(-2F, -8F, -4F, 1, 1, 1, 0F, -0.786F, -0.345F, -0.086F, 2.214F, -0.345F, -0.086F, 2.214F, -0.345F, 2.05F, -0.786F, -0.345F, 2.05F, -0.878F, 1.206F, -0.333F, 2.122F, 1.206F, -0.333F, 2.122F, 1.206F, 2.05F, -0.878F, 1.206F, 2.05F); // Snout seam
		bodyModel[107].setRotationPoint(0F, 0F, 0F);

		bodyModel[108].addShapeBox(-2F, -7F, -5F, 1, 1, 1, 0F, -0.988F, -0.422F, -0.678F, 0.356F, -0.422F, -0.678F, 0.356F, -0.422F, 1.15F, -0.988F, -0.422F, 1.15F, -0.988F, 0.114F, -0.63F, 0.264F, 0.114F, -0.63F, 0.264F, 0.114F, 1.15F, -0.988F, 0.114F, 1.15F); // Snout cheek
		bodyModel[108].setRotationPoint(0F, 0F, 0F);

		bodyModel[109].addShapeBox(0F, -7F, -5F, 1, 1, 1, 0F, -0.644F, -0.422F, -0.678F, 0.012F, -0.422F, -0.678F, 0.012F, -0.422F, 1.15F, -0.644F, -0.422F, 1.15F, -0.736F, 0.114F, -0.63F, 0.012F, 0.114F, -0.63F, 0.012F, 0.114F, 1.15F, -0.736F, 0.114F, 1.15F); // Snout cheek
		bodyModel[109].setRotationPoint(0F, 0F, 0F);

		bodyModel[110].addShapeBox(-1F, -7F, -5F, 1, 1, 1, 0F, -0.264F, -0.422F, -0.963F, 0.736F, -0.422F, -0.963F, 0.736F, -0.422F, 1.15F, -0.264F, -0.422F, 1.15F, -0.264F, 0.037F, -0.963F, 0.736F, 0.037F, -0.963F, 0.736F, 0.037F, 1.15F, -0.264F, 0.037F, 1.15F); // Snout opening
		bodyModel[110].setRotationPoint(0F, 0F, 0F);

		bodyModel[111].addShapeBox(-1F, -11F, -3F, 1, 1, 1, 0F, -0.494F, 0F, -1.385F, 0.506F, 0F, -1.385F, 0.506F, 0F, 1.62F, -0.494F, 0F, 1.62F, -0.172F, -0.654F, -0.768F, 0.828F, -0.654F, -0.768F, 0.828F, -0.654F, 2F, -0.172F, -0.654F, 2F); // Sensor dome
		bodyModel[111].setRotationPoint(0F, 0F, 0F);

		bodyModel[112].addShapeBox(-1F, -11F, -3F, 1, 1, 1, 0F, -0.172F, -0.346F, -0.768F, 0.828F, -0.346F, -0.768F, 0.828F, -0.346F, 2F, -0.172F, -0.346F, 2F, -0.08F, -0.039F, -0.055F, 0.92F, -0.039F, -0.055F, 0.92F, -0.039F, 2.095F, -0.08F, -0.039F, 2.095F); // Sensor dome
		bodyModel[112].setRotationPoint(0F, 0F, 0F);

		bodyModel[113].addShapeBox(-1F, -11F, -4F, 1, 1, 1, 0F, -0.08F, -0.961F, -1.055F, 0.92F, -0.961F, -1.055F, 0.92F, -0.961F, 3.095F, -0.08F, -0.961F, 3.095F, -0.264F, 0.576F, -0.466F, 0.736F, 0.576F, -0.466F, 0.736F, 0.576F, 3F, -0.264F, 0.576F, 3F); // Sensor dome
		bodyModel[113].setRotationPoint(0F, 0F, 0F);

		bodyModel[114].addShapeBox(-1F, -10F, -4F, 1, 1, 1, 0F, -0.264F, -0.576F, -0.466F, 0.736F, -0.576F, -0.466F, 0.736F, -0.576F, 3F, -0.264F, -0.576F, 3F, -0.586F, -0.116F, -0.248F, 0.414F, -0.116F, -0.248F, 0.414F, -0.116F, 3F, -0.586F, -0.116F, 3F); // Sensor dome
		bodyModel[114].setRotationPoint(0F, 0F, 0F);

		bodyModel[115].addShapeBox(3F, -8F, -4F, 1, 1, 1, 0F, -0.496F, -0.576F, -0.965F, 0.14F, -0.768F, -1.326F, 0.14F, -0.768F, 3F, -0.496F, -0.576F, 3F, -0.496F, 0.153F, -0.892F, 0.14F, 0.229F, -1.268F, 0.14F, 0.229F, 3F, -0.496F, 0.153F, 3F); // Chest light rim
		bodyModel[115].setRotationPoint(0F, 0F, 0F);

		bodyModel[116].addShapeBox(3F, -8F, -4F, 1, 1, 1, 0F, -0.634F, -0.73F, -0.952F, 0.002F, -0.845F, -1.158F, 0.002F, -0.845F, 3F, -0.634F, -0.73F, 3F, -0.634F, 0.037F, -0.913F, 0.002F, 0.114F, -1.124F, 0.002F, 0.114F, 3F, -0.634F, 0.037F, 3F); // Chest light
		bodyModel[116].setRotationPoint(0F, 0F, 0F);

		bodyModel[117].addShapeBox(-1F, -4F, -4F, 1, 1, 1, 0F, -0.678F, -0.036F, -0.675F, 0.322F, -0.036F, -0.675F, 0.322F, -0.036F, 1.1F, -0.678F, -0.036F, 1.1F, -0.264F, 0.228F, -0.723F, 0.736F, 0.228F, -0.723F, 0.736F, 0.228F, 1.1F, -0.264F, 0.228F, 1.1F); // Belly nub
		bodyModel[117].setRotationPoint(0F, 0F, 0F);

		bodyModel[118].addShapeBox(0F, -3F, -3F, 1, 1, 1, 0F, 0F, 0F, -0.7F, 0.86F, 0F, -0.861F, 0.86F, 0F, 3.7F, 0F, 0F, 3.7F, 0F, 0.6F, -0.8F, 0.8F, 0.6F, -0.954F, 0.8F, 0.6F, 3.65F, 0F, 0.6F, 3.65F); // Abdomen
		bodyModel[118].setRotationPoint(0F, 0F, 0F);

		bodyModel[119].addShapeBox(1F, -3F, -3F, 1, 1, 1, 0F, -0.86F, 0F, -0.861F, 1.1F, 0F, -1.965F, 1.1F, 0F, 3.02F, -0.86F, 0F, 3.7F, -0.8F, 0.6F, -0.954F, 1F, 0.6F, -2.01F, 1F, 0.6F, 2.99F, -0.8F, 0.6F, 3.65F); // Abdomen
		bodyModel[119].setRotationPoint(0F, 0F, 0F);

		bodyModel[120].addShapeBox(-2F, -3F, -3F, 1, 1, 1, 0F, -0.14F, 0F, -0.861F, 1F, 0F, -0.7F, 1F, 0F, 3.7F, -0.14F, 0F, 3.7F, -0.2F, 0.6F, -0.954F, 1F, 0.6F, -0.8F, 1F, 0.6F, 3.65F, -0.2F, 0.6F, 3.65F); // Abdomen
		bodyModel[120].setRotationPoint(0F, 0F, 0F);

		bodyModel[121].addShapeBox(-4F, -3F, -3F, 1, 1, 1, 0F, -0.9F, 0F, -1.965F, 1.14F, 0F, -0.861F, 1.14F, 0F, 3.7F, -0.9F, 0F, 3.02F, -1F, 0.6F, -2.01F, 1.2F, 0.6F, -0.954F, 1.2F, 0.6F, 3.65F, -1F, 0.6F, 2.99F); // Abdomen
		bodyModel[121].setRotationPoint(0F, 0F, 0F);

		bodyModel[122].addShapeBox(0F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.6F, -0.8F, 0.8F, -0.6F, -0.954F, 0.8F, -0.6F, 3.65F, 0F, -0.6F, 3.65F, 0F, 1F, -1F, 0.65F, 1F, -1.14F, 0.65F, 1F, 3.6F, 0F, 1F, 3.6F); // Abdomen
		bodyModel[122].setRotationPoint(0F, 0F, 0F);

		bodyModel[123].addShapeBox(1F, -2F, -3F, 1, 1, 1, 0F, -0.8F, -0.6F, -0.954F, 1F, -0.6F, -2.01F, 1F, -0.6F, 2.99F, -0.8F, -0.6F, 3.65F, -0.65F, 1F, -1.14F, 0.75F, 1F, -2.1F, 0.75F, 1F, 2.96F, -0.65F, 1F, 3.6F); // Abdomen
		bodyModel[123].setRotationPoint(0F, 0F, 0F);

		bodyModel[124].addShapeBox(-2F, -2F, -3F, 1, 1, 1, 0F, -0.2F, -0.6F, -0.954F, 1F, -0.6F, -0.8F, 1F, -0.6F, 3.65F, -0.2F, -0.6F, 3.65F, -0.35F, 1F, -1.14F, 1F, 1F, -1F, 1F, 1F, 3.6F, -0.35F, 1F, 3.6F); // Abdomen
		bodyModel[124].setRotationPoint(0F, 0F, 0F);

		bodyModel[125].addShapeBox(-3F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.6F, -2.01F, 0.2F, -0.6F, -0.954F, 0.2F, -0.6F, 3.65F, 0F, -0.6F, 2.99F, -0.25F, 1F, -2.1F, 0.35F, 1F, -1.14F, 0.35F, 1F, 3.6F, -0.25F, 1F, 2.96F); // Abdomen
		bodyModel[125].setRotationPoint(0F, 0F, 0F);

		bodyModel[126].addShapeBox(0F, 0F, -2F, 1, 1, 1, 0F, 0F, 0F, 0F, 0.65F, 0F, -0.14F, 0.65F, 0F, 2.6F, 0F, 0F, 2.6F, 0F, 0.4F, -0.2F, 0.5F, 0.4F, -0.326F, 0.5F, 0.4F, 2.45F, 0F, 0.4F, 2.45F); // Abdomen
		bodyModel[126].setRotationPoint(0F, 0F, 0F);

		bodyModel[127].addShapeBox(1F, 0F, -2F, 1, 1, 1, 0F, -0.65F, 0F, -0.14F, 0.75F, 0F, -1.1F, 0.75F, 0F, 1.96F, -0.65F, 0F, 2.6F, -0.5F, 0.4F, -0.326F, 0.5F, 0.4F, -1.19F, 0.5F, 0.4F, 1.87F, -0.5F, 0.4F, 2.45F); // Abdomen
		bodyModel[127].setRotationPoint(0F, 0F, 0F);

		bodyModel[128].addShapeBox(-2F, 0F, -2F, 1, 1, 1, 0F, -0.35F, 0F, -0.14F, 1F, 0F, 0F, 1F, 0F, 2.6F, -0.35F, 0F, 2.6F, -0.5F, 0.4F, -0.326F, 1F, 0.4F, -0.2F, 1F, 0.4F, 2.45F, -0.5F, 0.4F, 2.45F); // Abdomen
		bodyModel[128].setRotationPoint(0F, 0F, 0F);

		bodyModel[129].addShapeBox(-3F, 0F, -2F, 1, 1, 1, 0F, -0.25F, 0F, -1.1F, 0.35F, 0F, -0.14F, 0.35F, 0F, 2.6F, -0.25F, 0F, 1.96F, -0.5F, 0.4F, -1.19F, 0.5F, 0.4F, -0.326F, 0.5F, 0.4F, 2.45F, -0.5F, 0.4F, 1.87F); // Abdomen
		bodyModel[129].setRotationPoint(0F, 0F, 0F);

		bodyModel[130].addShapeBox(0F, 1F, -2F, 1, 1, 1, 0F, 0F, -0.4F, -0.2F, 0.5F, -0.4F, -0.326F, 0.5F, -0.4F, 2.45F, 0F, -0.4F, 2.45F, 0F, 0.7F, -0.45F, 0.38F, 0.7F, -0.558F, 0.38F, 0.7F, 2.25F, 0F, 0.7F, 2.25F); // Abdomen
		bodyModel[130].setRotationPoint(0F, 0F, 0F);

		bodyModel[131].addShapeBox(1F, 1F, -2F, 1, 1, 1, 0F, -0.5F, -0.4F, -0.326F, 0.5F, -0.4F, -1.19F, 0.5F, -0.4F, 1.87F, -0.5F, -0.4F, 2.45F, -0.38F, 0.7F, -0.558F, 0.3F, 0.7F, -1.302F, 0.3F, 0.7F, 1.75F, -0.38F, 0.7F, 2.25F); // Abdomen
		bodyModel[131].setRotationPoint(0F, 0F, 0F);

		bodyModel[132].addShapeBox(-2F, 1F, -2F, 1, 1, 1, 0F, -0.5F, -0.4F, -0.326F, 1F, -0.4F, -0.2F, 1F, -0.4F, 2.45F, -0.5F, -0.4F, 2.45F, -0.62F, 0.7F, -0.558F, 1F, 0.7F, -0.45F, 1F, 0.7F, 2.25F, -0.62F, 0.7F, 2.25F); // Abdomen
		bodyModel[132].setRotationPoint(0F, 0F, 0F);

		bodyModel[133].addShapeBox(-3F, 1F, -2F, 1, 1, 1, 0F, -0.5F, -0.4F, -1.19F, 0.5F, -0.4F, -0.326F, 0.5F, -0.4F, 2.45F, -0.5F, -0.4F, 1.87F, -0.7F, 0.7F, -1.302F, 0.62F, 0.7F, -0.558F, 0.62F, 0.7F, 2.25F, -0.7F, 0.7F, 1.75F); // Abdomen
		bodyModel[133].setRotationPoint(0F, 0F, 0F);

		bodyModel[134].addShapeBox(0F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.05F, -0.666F, 0.881F, -0.05F, -0.829F, 0.881F, -0.05F, 3.767F, 0F, -0.05F, 3.767F, 0F, -0.6F, -0.687F, 0.868F, -0.6F, -0.849F, 0.868F, -0.6F, 3.756F, 0F, -0.6F, 3.756F); // Abdomen rib
		bodyModel[134].setRotationPoint(0F, 0F, 0F);

		bodyModel[135].addShapeBox(1F, -2F, -3F, 1, 1, 1, 0F, -0.881F, -0.05F, -0.829F, 1.134F, -0.05F, -1.95F, 1.134F, -0.05F, 3.06F, -0.881F, -0.05F, 3.767F, -0.868F, -0.6F, -0.849F, 1.113F, -0.6F, -1.959F, 1.113F, -0.6F, 3.054F, -0.868F, -0.6F, 3.756F); // Abdomen rib
		bodyModel[135].setRotationPoint(0F, 0F, 0F);

		bodyModel[136].addShapeBox(-2F, -2F, -3F, 1, 1, 1, 0F, -0.119F, -0.05F, -0.829F, 1F, -0.05F, -0.666F, 1F, -0.05F, 3.767F, -0.119F, -0.05F, 3.767F, -0.132F, -0.6F, -0.849F, 1F, -0.6F, -0.687F, 1F, -0.6F, 3.756F, -0.132F, -0.6F, 3.756F); // Abdomen rib
		bodyModel[136].setRotationPoint(0F, 0F, 0F);

		bodyModel[137].addShapeBox(-4F, -2F, -3F, 1, 1, 1, 0F, -0.866F, -0.05F, -1.95F, 1.119F, -0.05F, -0.829F, 1.119F, -0.05F, 3.767F, -0.866F, -0.05F, 3.06F, -0.887F, -0.6F, -1.959F, 1.132F, -0.6F, -0.849F, 1.132F, -0.6F, 3.756F, -0.887F, -0.6F, 3.054F); // Abdomen rib
		bodyModel[137].setRotationPoint(0F, 0F, 0F);

		bodyModel[138].addShapeBox(0F, -2F, -3F, 1, 1, 1, 0F, 0F, -0.79F, -0.727F, 0.84F, -0.79F, -0.886F, 0.84F, -0.79F, 3.743F, 0F, -0.79F, 3.743F, 0F, 0.14F, -0.777F, 0.802F, 0.14F, -0.933F, 0.802F, 0.14F, 3.731F, 0F, 0.14F, 3.731F); // Abdomen rib
		bodyModel[138].setRotationPoint(0F, 0F, 0F);

		bodyModel[139].addShapeBox(1F, -2F, -3F, 1, 1, 1, 0F, -0.84F, -0.79F, -0.886F, 1.066F, -0.79F, -1.977F, 1.066F, -0.79F, 3.046F, -0.84F, -0.79F, 3.743F, -0.802F, 0.14F, -0.933F, 1.004F, 0.14F, -2F, 1.004F, 0.14F, 3.038F, -0.802F, 0.14F, 3.731F); // Abdomen rib
		bodyModel[139].setRotationPoint(0F, 0F, 0F);

		bodyModel[140].addShapeBox(-2F, -2F, -3F, 1, 1, 1, 0F, -0.16F, -0.79F, -0.886F, 1F, -0.79F, -0.727F, 1F, -0.79F, 3.743F, -0.16F, -0.79F, 3.743F, -0.198F, 0.14F, -0.933F, 1F, 0.14F, -0.777F, 1F, 0.14F, 3.731F, -0.198F, 0.14F, 3.731F); // Abdomen rib
		bodyModel[140].setRotationPoint(0F, 0F, 0F);

		bodyModel[141].addShapeBox(-4F, -2F, -3F, 1, 1, 1, 0F, -0.934F, -0.79F, -1.977F, 1.16F, -0.79F, -0.886F, 1.16F, -0.79F, 3.743F, -0.934F, -0.79F, 3.046F, -0.996F, 0.14F, -2F, 1.198F, 0.14F, -0.933F, 1.198F, 0.14F, 3.731F, -0.996F, 0.14F, 3.038F); // Abdomen rib
		bodyModel[141].setRotationPoint(0F, 0F, 0F);

		bodyModel[142].addShapeBox(0F, -1F, -3F, 1, 1, 1, 0F, 0F, -0.53F, -0.833F, 0.76F, -0.53F, -0.985F, 0.76F, -0.53F, 3.717F, 0F, -0.53F, 3.717F, 0F, -0.12F, -0.883F, 0.723F, -0.12F, -1.031F, 0.723F, -0.12F, 3.704F, 0F, -0.12F, 3.704F); // Abdomen rib
		bodyModel[142].setRotationPoint(0F, 0F, 0F);

		bodyModel[143].addShapeBox(1F, -1F, -3F, 1, 1, 1, 0F, -0.76F, -0.53F, -0.985F, 0.934F, -0.53F, -2.025F, 0.934F, -0.53F, 3.03F, -0.76F, -0.53F, 3.717F, -0.723F, -0.12F, -1.031F, 0.871F, -0.12F, -2.047F, 0.871F, -0.12F, 3.023F, -0.723F, -0.12F, 3.704F); // Abdomen rib
		bodyModel[143].setRotationPoint(0F, 0F, 0F);

		bodyModel[144].addShapeBox(-2F, -1F, -3F, 1, 1, 1, 0F, -0.24F, -0.53F, -0.985F, 1F, -0.53F, -0.833F, 1F, -0.53F, 3.717F, -0.24F, -0.53F, 3.717F, -0.277F, -0.12F, -1.031F, 1F, -0.12F, -0.883F, 1F, -0.12F, 3.704F, -0.277F, -0.12F, 3.704F); // Abdomen rib
		bodyModel[144].setRotationPoint(0F, 0F, 0F);

		bodyModel[145].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.066F, -0.53F, -2.025F, 0.24F, -0.53F, -0.985F, 0.24F, -0.53F, 3.717F, -0.066F, -0.53F, 3.03F, -0.129F, -0.12F, -2.047F, 0.277F, -0.12F, -1.031F, 0.277F, -0.12F, 3.704F, -0.129F, -0.12F, 3.023F); // Abdomen rib
		bodyModel[145].setRotationPoint(0F, 0F, 0F);

		bodyModel[146].addShapeBox(0F, 0F, -3F, 1, 1, 1, 0F, 0F, -0.27F, -0.939F, 0.681F, -0.27F, -1.083F, 0.681F, -0.27F, 3.671F, 0F, -0.27F, 3.671F, 0F, -0.38F, -0.989F, 0.644F, -0.38F, -1.129F, 0.644F, -0.38F, 3.634F, 0F, -0.38F, 3.634F); // Abdomen rib
		bodyModel[146].setRotationPoint(0F, 0F, 0F);

		bodyModel[147].addShapeBox(1F, 0F, -2F, 1, 1, 1, 0F, -0.681F, -0.27F, -0.083F, 0.802F, -0.27F, -1.072F, 0.802F, -0.27F, 2.003F, -0.681F, -0.27F, 2.671F, -0.644F, -0.38F, -0.129F, 0.739F, -0.38F, -1.095F, 0.739F, -0.38F, 1.98F, -0.644F, -0.38F, 2.634F); // Abdomen rib
		bodyModel[147].setRotationPoint(0F, 0F, 0F);

		bodyModel[148].addShapeBox(-2F, 0F, -3F, 1, 1, 1, 0F, -0.319F, -0.27F, -1.083F, 1F, -0.27F, -0.939F, 1F, -0.27F, 3.671F, -0.319F, -0.27F, 3.671F, -0.356F, -0.38F, -1.129F, 1F, -0.38F, -0.989F, 1F, -0.38F, 3.634F, -0.356F, -0.38F, 3.634F); // Abdomen rib
		bodyModel[148].setRotationPoint(0F, 0F, 0F);

		bodyModel[149].addShapeBox(-3F, 0F, -2F, 1, 1, 1, 0F, -0.198F, -0.27F, -1.072F, 0.319F, -0.27F, -0.083F, 0.319F, -0.27F, 2.671F, -0.198F, -0.27F, 2.003F, -0.261F, -0.38F, -1.095F, 0.356F, -0.38F, -0.129F, 0.356F, -0.38F, 2.634F, -0.261F, -0.38F, 1.98F); // Abdomen rib
		bodyModel[149].setRotationPoint(0F, 0F, 0F);

		bodyModel[150].addShapeBox(0F, 1F, -2F, 1, 1, 1, 0F, 0F, -0.01F, -0.044F, 0.602F, -0.01F, -0.181F, 0.602F, -0.01F, 2.592F, 0F, -0.01F, 2.592F, 0F, -0.64F, -0.094F, 0.564F, -0.64F, -0.228F, 0.564F, -0.64F, 2.554F, 0F, -0.64F, 2.554F); // Abdomen rib
		bodyModel[150].setRotationPoint(0F, 0F, 0F);

		bodyModel[151].addShapeBox(1F, 1F, -2F, 1, 1, 1, 0F, -0.602F, -0.01F, -0.181F, 0.67F, -0.01F, -1.12F, 0.67F, -0.01F, 1.955F, -0.602F, -0.01F, 2.592F, -0.564F, -0.64F, -0.228F, 0.607F, -0.64F, -1.142F, 0.607F, -0.64F, 1.933F, -0.564F, -0.64F, 2.554F); // Abdomen rib
		bodyModel[151].setRotationPoint(0F, 0F, 0F);

		bodyModel[152].addShapeBox(-2F, 1F, -2F, 1, 1, 1, 0F, -0.398F, -0.01F, -0.181F, 1F, -0.01F, -0.044F, 1F, -0.01F, 2.592F, -0.398F, -0.01F, 2.592F, -0.436F, -0.64F, -0.228F, 1F, -0.64F, -0.094F, 1F, -0.64F, 2.554F, -0.436F, -0.64F, 2.554F); // Abdomen rib
		bodyModel[152].setRotationPoint(0F, 0F, 0F);

		bodyModel[153].addShapeBox(-3F, 1F, -2F, 1, 1, 1, 0F, -0.33F, -0.01F, -1.12F, 0.398F, -0.01F, -0.181F, 0.398F, -0.01F, 2.592F, -0.33F, -0.01F, 1.955F, -0.393F, -0.64F, -1.142F, 0.436F, -0.64F, -0.228F, 0.436F, -0.64F, 2.554F, -0.393F, -0.64F, 1.933F); // Abdomen rib
		bodyModel[153].setRotationPoint(0F, 0F, 0F);

		bodyModel[154].addShapeBox(0F, 1F, -2F, 1, 1, 1, 0F, 0F, -0.75F, -0.167F, 0.528F, -0.75F, -0.296F, 0.528F, -0.75F, 2.496F, 0F, -0.75F, 2.496F, 0F, 0.1F, -0.235F, 0.495F, 0.1F, -0.358F, 0.495F, 0.1F, 2.442F, 0F, 0.1F, 2.442F); // Abdomen rib
		bodyModel[154].setRotationPoint(0F, 0F, 0F);

		bodyModel[155].addShapeBox(1F, 1F, -2F, 1, 1, 1, 0F, -0.528F, -0.75F, -0.296F, 0.546F, -0.75F, -1.175F, 0.546F, -0.75F, 1.898F, -0.528F, -0.75F, 2.496F, -0.495F, 0.1F, -0.358F, 0.492F, 0.1F, -1.206F, 0.492F, 0.1F, 1.865F, -0.495F, 0.1F, 2.442F); // Abdomen rib
		bodyModel[155].setRotationPoint(0F, 0F, 0F);

		bodyModel[156].addShapeBox(-2F, 1F, -2F, 1, 1, 1, 0F, -0.472F, -0.75F, -0.296F, 1F, -0.75F, -0.167F, 1F, -0.75F, 2.496F, -0.472F, -0.75F, 2.496F, -0.505F, 0.1F, -0.358F, 1F, 0.1F, -0.235F, 1F, 0.1F, 2.442F, -0.505F, 0.1F, 2.442F); // Abdomen rib
		bodyModel[156].setRotationPoint(0F, 0F, 0F);

		bodyModel[157].addShapeBox(-3F, 1F, -2F, 1, 1, 1, 0F, -0.454F, -0.75F, -1.175F, 0.472F, -0.75F, -0.296F, 0.472F, -0.75F, 2.496F, -0.454F, -0.75F, 1.898F, -0.508F, 0.1F, -1.206F, 0.505F, 0.1F, -0.358F, 0.505F, 0.1F, 2.442F, -0.508F, 0.1F, 1.865F); // Abdomen rib
		bodyModel[157].setRotationPoint(0F, 0F, 0F);

		bodyModel[158].addShapeBox(-1F, -3F, -3F, 1, 1, 1, 0F, -0.58F, -0.4F, -0.475F, 0.42F, -0.4F, -0.475F, 0.42F, -0.4F, 1F, -0.58F, -0.4F, 1F, -0.62F, 2F, -0.75F, 0.38F, 2F, -0.75F, 0.38F, 2F, 1F, -0.62F, 2F, 1F); // Abdomen center
		bodyModel[158].setRotationPoint(0F, 0F, 0F);

		bodyModel[159].addShapeBox(-1F, 0F, -3F, 1, 1, 1, 0F, -0.58F, 0F, -0.75F, 0.42F, 0F, -0.75F, 0.42F, 0F, 1F, -0.58F, 0F, 1F, -0.62F, 1.4F, -1.142F, 0.38F, 1.4F, -1.142F, 0.38F, 1.4F, 1F, -0.62F, 1.4F, 1F); // Abdomen center
		bodyModel[159].setRotationPoint(0F, 0F, 0F);

		hipModel = new ModelRendererTurbo[36];
		hipModel[0] = new ModelRendererTurbo(this, 51, 19, textureX, textureY); // Pelvis
		hipModel[1] = new ModelRendererTurbo(this, 56, 19, textureX, textureY); // Pelvis sprocket
		hipModel[2] = new ModelRendererTurbo(this, 61, 19, textureX, textureY); // Pelvis sprocket
		hipModel[3] = new ModelRendererTurbo(this, 66, 19, textureX, textureY); // Pelvis sprocket
		hipModel[4] = new ModelRendererTurbo(this, 71, 19, textureX, textureY); // Pelvis side
		hipModel[5] = new ModelRendererTurbo(this, 76, 19, textureX, textureY); // Hip axle
		hipModel[6] = new ModelRendererTurbo(this, 81, 19, textureX, textureY); // Hip axle
		hipModel[7] = new ModelRendererTurbo(this, 86, 19, textureX, textureY); // Hip axle
		hipModel[8] = new ModelRendererTurbo(this, 91, 19, textureX, textureY); // Hip ring
		hipModel[9] = new ModelRendererTurbo(this, 96, 19, textureX, textureY); // Hip ring
		hipModel[10] = new ModelRendererTurbo(this, 101, 19, textureX, textureY); // Hip ring
		hipModel[11] = new ModelRendererTurbo(this, 106, 19, textureX, textureY); // Hip joint
		hipModel[12] = new ModelRendererTurbo(this, 111, 19, textureX, textureY); // Hip joint
		hipModel[13] = new ModelRendererTurbo(this, 116, 19, textureX, textureY); // Hip joint
		hipModel[14] = new ModelRendererTurbo(this, 121, 19, textureX, textureY); // Hip ring outer
		hipModel[15] = new ModelRendererTurbo(this, 1, 22, textureX, textureY); // Hip ring outer
		hipModel[16] = new ModelRendererTurbo(this, 6, 22, textureX, textureY); // Hip ring outer
		hipModel[17] = new ModelRendererTurbo(this, 11, 22, textureX, textureY); // Hip bearing
		hipModel[18] = new ModelRendererTurbo(this, 16, 22, textureX, textureY); // Hip bearing
		hipModel[19] = new ModelRendererTurbo(this, 21, 22, textureX, textureY); // Hip bearing
		hipModel[20] = new ModelRendererTurbo(this, 26, 22, textureX, textureY); // Pelvis side
		hipModel[21] = new ModelRendererTurbo(this, 31, 22, textureX, textureY); // Hip axle
		hipModel[22] = new ModelRendererTurbo(this, 36, 22, textureX, textureY); // Hip axle
		hipModel[23] = new ModelRendererTurbo(this, 41, 22, textureX, textureY); // Hip axle
		hipModel[24] = new ModelRendererTurbo(this, 46, 22, textureX, textureY); // Hip ring
		hipModel[25] = new ModelRendererTurbo(this, 51, 22, textureX, textureY); // Hip ring
		hipModel[26] = new ModelRendererTurbo(this, 56, 22, textureX, textureY); // Hip ring
		hipModel[27] = new ModelRendererTurbo(this, 61, 22, textureX, textureY); // Hip joint
		hipModel[28] = new ModelRendererTurbo(this, 66, 22, textureX, textureY); // Hip joint
		hipModel[29] = new ModelRendererTurbo(this, 71, 22, textureX, textureY); // Hip joint
		hipModel[30] = new ModelRendererTurbo(this, 76, 22, textureX, textureY); // Hip ring outer
		hipModel[31] = new ModelRendererTurbo(this, 81, 22, textureX, textureY); // Hip ring outer
		hipModel[32] = new ModelRendererTurbo(this, 86, 22, textureX, textureY); // Hip ring outer
		hipModel[33] = new ModelRendererTurbo(this, 91, 22, textureX, textureY); // Hip bearing
		hipModel[34] = new ModelRendererTurbo(this, 96, 22, textureX, textureY); // Hip bearing
		hipModel[35] = new ModelRendererTurbo(this, 101, 22, textureX, textureY); // Hip bearing

		hipModel[0].addShapeBox(-1F, 2F, -2F, 1, 1, 1, 0F, -0.1F, -0.3F, -0.05F, 0.9F, -0.3F, -0.05F, 0.9F, -0.3F, 2.6F, -0.1F, -0.3F, 2.6F, -0.3F, 0.8F, -0.05F, 0.7F, 0.8F, -0.05F, 0.7F, 0.8F, 2.6F, -0.3F, 0.8F, 2.6F); // Pelvis
		hipModel[0].setRotationPoint(0F, 0F, 0F);

		hipModel[1].addShapeBox(-1F, 2F, -2F, 1, 1, 1, 0F, -0.58F, -0.7F, -1.244F, 0.42F, -0.7F, -1.244F, 0.42F, -0.7F, 1.756F, -0.58F, -0.7F, 1.756F, -0.58F, 0.744F, -0.2F, 0.42F, 0.744F, -0.2F, 0.42F, 0.744F, 2.8F, -0.58F, 0.744F, 2.8F); // Pelvis sprocket
		hipModel[1].setRotationPoint(0F, 0F, 0F);

		hipModel[2].addShapeBox(-1F, 3F, -2F, 1, 1, 1, 0F, -0.58F, -0.744F, -0.2F, 0.42F, -0.744F, -0.2F, 0.42F, -0.744F, 2.8F, -0.58F, -0.744F, 2.8F, -0.58F, 1.256F, -0.2F, 0.42F, 1.256F, -0.2F, 0.42F, 1.256F, 2.8F, -0.58F, 1.256F, 2.8F); // Pelvis sprocket
		hipModel[2].setRotationPoint(0F, 0F, 0F);

		hipModel[3].addShapeBox(-1F, 5F, -2F, 1, 1, 1, 0F, -0.58F, -0.256F, -0.2F, 0.42F, -0.256F, -0.2F, 0.42F, -0.256F, 2.8F, -0.58F, -0.256F, 2.8F, -0.58F, 0.3F, -1.244F, 0.42F, 0.3F, -1.244F, 0.42F, 0.3F, 1.756F, -0.58F, 0.3F, 1.756F); // Pelvis sprocket
		hipModel[3].setRotationPoint(0F, 0F, 0F);

		hipModel[4].addShapeBox(0F, 2F, -2F, 1, 1, 1, 0F, -0.8F, -0.3F, -0.2F, 1.55F, 0F, -0.2F, 1.55F, 0F, 2.5F, -0.8F, -0.3F, 2.5F, -0.7F, 0.7F, -0.2F, 1.55F, -0.35F, -0.2F, 1.55F, -0.35F, 2.5F, -0.7F, 0.7F, 2.5F); // Pelvis side
		hipModel[4].setRotationPoint(0F, 0F, 0F);

		hipModel[5].addShapeBox(0F, 3F, -1F, 1, 1, 1, 0F, -0.42F, -0.5F, -0.664F, 0.4F, -0.5F, -0.664F, 0.4F, -0.5F, 0.336F, -0.42F, -0.5F, 0.336F, -0.42F, -0.036F, -0.2F, 0.4F, -0.036F, -0.2F, 0.4F, -0.036F, 0.8F, -0.42F, -0.036F, 0.8F); // Hip axle
		hipModel[5].setRotationPoint(0F, 0F, 0F);

		hipModel[6].addShapeBox(0F, 3F, -1F, 1, 1, 1, 0F, -0.42F, -0.964F, -0.2F, 0.4F, -0.964F, -0.2F, 0.4F, -0.964F, 0.8F, -0.42F, -0.964F, 0.8F, -0.42F, 0.636F, -0.2F, 0.4F, 0.636F, -0.2F, 0.4F, 0.636F, 0.8F, -0.42F, 0.636F, 0.8F); // Hip axle
		hipModel[6].setRotationPoint(0F, 0F, 0F);

		hipModel[7].addShapeBox(0F, 4F, -1F, 1, 1, 1, 0F, -0.42F, -0.636F, -0.2F, 0.4F, -0.636F, -0.2F, 0.4F, -0.636F, 0.8F, -0.42F, -0.636F, 0.8F, -0.42F, 0.1F, -0.664F, 0.4F, 0.1F, -0.664F, 0.4F, 0.1F, 0.336F, -0.42F, 0.1F, 0.336F); // Hip axle
		hipModel[7].setRotationPoint(0F, 0F, 0F);

		hipModel[8].addShapeBox(1F, 3F, -2F, 1, 1, 1, 0F, -0.15F, -0.1F, -1.496F, -0.5F, -0.1F, -1.496F, -0.5F, -0.1F, 1.504F, -0.15F, -0.1F, 1.504F, -0.15F, -0.204F, -0.8F, -0.5F, -0.204F, -0.8F, -0.5F, -0.204F, 2.2F, -0.15F, -0.204F, 2.2F); // Hip ring
		hipModel[8].setRotationPoint(0F, 0F, 0F);

		hipModel[9].addShapeBox(1F, 3F, -2F, 1, 1, 1, 0F, -0.15F, -0.796F, -0.8F, -0.5F, -0.796F, -0.8F, -0.5F, -0.796F, 2.2F, -0.15F, -0.796F, 2.2F, -0.15F, 0.804F, -0.8F, -0.5F, 0.804F, -0.8F, -0.5F, 0.804F, 2.2F, -0.15F, 0.804F, 2.2F); // Hip ring
		hipModel[9].setRotationPoint(0F, 0F, 0F);

		hipModel[10].addShapeBox(1F, 4F, -2F, 1, 1, 1, 0F, -0.15F, -0.804F, -0.8F, -0.5F, -0.804F, -0.8F, -0.5F, -0.804F, 2.2F, -0.15F, -0.804F, 2.2F, -0.15F, 0.5F, -1.496F, -0.5F, 0.5F, -1.496F, -0.5F, 0.5F, 1.504F, -0.15F, 0.5F, 1.504F); // Hip ring
		hipModel[10].setRotationPoint(0F, 0F, 0F);

		hipModel[11].addShapeBox(1F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.25F, -1.559F, 0.1F, -0.25F, -1.559F, 0.1F, -0.25F, 1.441F, -0.5F, -0.25F, 1.441F, -0.5F, -0.141F, -0.95F, 0.1F, -0.141F, -0.95F, 0.1F, -0.141F, 2.05F, -0.5F, -0.141F, 2.05F); // Hip joint
		hipModel[11].setRotationPoint(0F, 0F, 0F);

		hipModel[12].addShapeBox(1F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.859F, -0.95F, 0.1F, -0.859F, -0.95F, 0.1F, -0.859F, 2.05F, -0.5F, -0.859F, 2.05F, -0.5F, 0.741F, -0.95F, 0.1F, 0.741F, -0.95F, 0.1F, 0.741F, 2.05F, -0.5F, 0.741F, 2.05F); // Hip joint
		hipModel[12].setRotationPoint(0F, 0F, 0F);

		hipModel[13].addShapeBox(1F, 4F, -2F, 1, 1, 1, 0F, -0.5F, -0.741F, -0.95F, 0.1F, -0.741F, -0.95F, 0.1F, -0.741F, 2.05F, -0.5F, -0.741F, 2.05F, -0.5F, 0.35F, -1.559F, 0.1F, 0.35F, -1.559F, 0.1F, 0.35F, 1.441F, -0.5F, 0.35F, 1.441F); // Hip joint
		hipModel[13].setRotationPoint(0F, 0F, 0F);

		hipModel[14].addShapeBox(2F, 2F, -2F, 1, 1, 1, 0F, -0.1F, -0.8F, -1.37F, -0.5F, -0.8F, -1.37F, -0.5F, -0.8F, 1.63F, -0.1F, -0.8F, 1.63F, -0.1F, 0.67F, -0.5F, -0.5F, 0.67F, -0.5F, -0.5F, 0.67F, 2.5F, -0.1F, 0.67F, 2.5F); // Hip ring outer
		hipModel[14].setRotationPoint(0F, 0F, 0F);

		hipModel[15].addShapeBox(2F, 3F, -2F, 1, 1, 1, 0F, -0.1F, -0.67F, -0.5F, -0.5F, -0.67F, -0.5F, -0.5F, -0.67F, 2.5F, -0.1F, -0.67F, 2.5F, -0.1F, 0.93F, -0.5F, -0.5F, 0.93F, -0.5F, -0.5F, 0.93F, 2.5F, -0.1F, 0.93F, 2.5F); // Hip ring outer
		hipModel[15].setRotationPoint(0F, 0F, 0F);

		hipModel[16].addShapeBox(2F, 4F, -2F, 1, 1, 1, 0F, -0.1F, -0.93F, -0.5F, -0.5F, -0.93F, -0.5F, -0.5F, -0.93F, 2.5F, -0.1F, -0.93F, 2.5F, -0.1F, 0.8F, -1.37F, -0.5F, 0.8F, -1.37F, -0.5F, 0.8F, 1.63F, -0.1F, 0.8F, 1.63F); // Hip ring outer
		hipModel[16].setRotationPoint(0F, 0F, 0F);

		hipModel[17].addShapeBox(2F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.1F, -1.496F, -0.2F, -0.1F, -1.496F, -0.2F, -0.1F, 1.504F, -0.5F, -0.1F, 1.504F, -0.5F, -0.204F, -0.8F, -0.2F, -0.204F, -0.8F, -0.2F, -0.204F, 2.2F, -0.5F, -0.204F, 2.2F); // Hip bearing
		hipModel[17].setRotationPoint(0F, 0F, 0F);

		hipModel[18].addShapeBox(2F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.796F, -0.8F, -0.2F, -0.796F, -0.8F, -0.2F, -0.796F, 2.2F, -0.5F, -0.796F, 2.2F, -0.5F, 0.804F, -0.8F, -0.2F, 0.804F, -0.8F, -0.2F, 0.804F, 2.2F, -0.5F, 0.804F, 2.2F); // Hip bearing
		hipModel[18].setRotationPoint(0F, 0F, 0F);

		hipModel[19].addShapeBox(2F, 4F, -2F, 1, 1, 1, 0F, -0.5F, -0.804F, -0.8F, -0.2F, -0.804F, -0.8F, -0.2F, -0.804F, 2.2F, -0.5F, -0.804F, 2.2F, -0.5F, 0.5F, -1.496F, -0.2F, 0.5F, -1.496F, -0.2F, 0.5F, 1.504F, -0.5F, 0.5F, 1.504F); // Hip bearing
		hipModel[19].setRotationPoint(0F, 0F, 0F);

		hipModel[20].addShapeBox(-3F, 2F, -2F, 1, 1, 1, 0F, -0.45F, 0F, -0.2F, 1.2F, -0.3F, -0.2F, 1.2F, -0.3F, 2.5F, -0.45F, 0F, 2.5F, -0.45F, -0.35F, -0.2F, 1.3F, 0.7F, -0.2F, 1.3F, 0.7F, 2.5F, -0.45F, -0.35F, 2.5F); // Pelvis side
		hipModel[20].setRotationPoint(0F, 0F, 0F);

		hipModel[21].addShapeBox(-2F, 3F, -1F, 1, 1, 1, 0F, -0.6F, -0.5F, -0.664F, 0.58F, -0.5F, -0.664F, 0.58F, -0.5F, 0.336F, -0.6F, -0.5F, 0.336F, -0.6F, -0.036F, -0.2F, 0.58F, -0.036F, -0.2F, 0.58F, -0.036F, 0.8F, -0.6F, -0.036F, 0.8F); // Hip axle
		hipModel[21].setRotationPoint(0F, 0F, 0F);

		hipModel[22].addShapeBox(-2F, 3F, -1F, 1, 1, 1, 0F, -0.6F, -0.964F, -0.2F, 0.58F, -0.964F, -0.2F, 0.58F, -0.964F, 0.8F, -0.6F, -0.964F, 0.8F, -0.6F, 0.636F, -0.2F, 0.58F, 0.636F, -0.2F, 0.58F, 0.636F, 0.8F, -0.6F, 0.636F, 0.8F); // Hip axle
		hipModel[22].setRotationPoint(0F, 0F, 0F);

		hipModel[23].addShapeBox(-2F, 4F, -1F, 1, 1, 1, 0F, -0.6F, -0.636F, -0.2F, 0.58F, -0.636F, -0.2F, 0.58F, -0.636F, 0.8F, -0.6F, -0.636F, 0.8F, -0.6F, 0.1F, -0.664F, 0.58F, 0.1F, -0.664F, 0.58F, 0.1F, 0.336F, -0.6F, 0.1F, 0.336F); // Hip axle
		hipModel[23].setRotationPoint(0F, 0F, 0F);

		hipModel[24].addShapeBox(-2F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.1F, -1.496F, -0.15F, -0.1F, -1.496F, -0.15F, -0.1F, 1.504F, -0.5F, -0.1F, 1.504F, -0.5F, -0.204F, -0.8F, -0.15F, -0.204F, -0.8F, -0.15F, -0.204F, 2.2F, -0.5F, -0.204F, 2.2F); // Hip ring
		hipModel[24].setRotationPoint(0F, 0F, 0F);

		hipModel[25].addShapeBox(-2F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.796F, -0.8F, -0.15F, -0.796F, -0.8F, -0.15F, -0.796F, 2.2F, -0.5F, -0.796F, 2.2F, -0.5F, 0.804F, -0.8F, -0.15F, 0.804F, -0.8F, -0.15F, 0.804F, 2.2F, -0.5F, 0.804F, 2.2F); // Hip ring
		hipModel[25].setRotationPoint(0F, 0F, 0F);

		hipModel[26].addShapeBox(-2F, 4F, -2F, 1, 1, 1, 0F, -0.5F, -0.804F, -0.8F, -0.15F, -0.804F, -0.8F, -0.15F, -0.804F, 2.2F, -0.5F, -0.804F, 2.2F, -0.5F, 0.5F, -1.496F, -0.15F, 0.5F, -1.496F, -0.15F, 0.5F, 1.504F, -0.5F, 0.5F, 1.504F); // Hip ring
		hipModel[26].setRotationPoint(0F, 0F, 0F);

		hipModel[27].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.9F, -0.25F, -1.559F, 0.5F, -0.25F, -1.559F, 0.5F, -0.25F, 1.441F, -0.9F, -0.25F, 1.441F, -0.9F, -0.141F, -0.95F, 0.5F, -0.141F, -0.95F, 0.5F, -0.141F, 2.05F, -0.9F, -0.141F, 2.05F); // Hip joint
		hipModel[27].setRotationPoint(0F, 0F, 0F);

		hipModel[28].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.9F, -0.859F, -0.95F, 0.5F, -0.859F, -0.95F, 0.5F, -0.859F, 2.05F, -0.9F, -0.859F, 2.05F, -0.9F, 0.741F, -0.95F, 0.5F, 0.741F, -0.95F, 0.5F, 0.741F, 2.05F, -0.9F, 0.741F, 2.05F); // Hip joint
		hipModel[28].setRotationPoint(0F, 0F, 0F);

		hipModel[29].addShapeBox(-3F, 4F, -2F, 1, 1, 1, 0F, -0.9F, -0.741F, -0.95F, 0.5F, -0.741F, -0.95F, 0.5F, -0.741F, 2.05F, -0.9F, -0.741F, 2.05F, -0.9F, 0.35F, -1.559F, 0.5F, 0.35F, -1.559F, 0.5F, 0.35F, 1.441F, -0.9F, 0.35F, 1.441F); // Hip joint
		hipModel[29].setRotationPoint(0F, 0F, 0F);

		hipModel[30].addShapeBox(-3F, 2F, -2F, 1, 1, 1, 0F, -0.5F, -0.8F, -1.37F, -0.1F, -0.8F, -1.37F, -0.1F, -0.8F, 1.63F, -0.5F, -0.8F, 1.63F, -0.5F, 0.67F, -0.5F, -0.1F, 0.67F, -0.5F, -0.1F, 0.67F, 2.5F, -0.5F, 0.67F, 2.5F); // Hip ring outer
		hipModel[30].setRotationPoint(0F, 0F, 0F);

		hipModel[31].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.5F, -0.67F, -0.5F, -0.1F, -0.67F, -0.5F, -0.1F, -0.67F, 2.5F, -0.5F, -0.67F, 2.5F, -0.5F, 0.93F, -0.5F, -0.1F, 0.93F, -0.5F, -0.1F, 0.93F, 2.5F, -0.5F, 0.93F, 2.5F); // Hip ring outer
		hipModel[31].setRotationPoint(0F, 0F, 0F);

		hipModel[32].addShapeBox(-3F, 4F, -2F, 1, 1, 1, 0F, -0.5F, -0.93F, -0.5F, -0.1F, -0.93F, -0.5F, -0.1F, -0.93F, 2.5F, -0.5F, -0.93F, 2.5F, -0.5F, 0.8F, -1.37F, -0.1F, 0.8F, -1.37F, -0.1F, 0.8F, 1.63F, -0.5F, 0.8F, 1.63F); // Hip ring outer
		hipModel[32].setRotationPoint(0F, 0F, 0F);

		hipModel[33].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.2F, -0.1F, -1.496F, -0.5F, -0.1F, -1.496F, -0.5F, -0.1F, 1.504F, -0.2F, -0.1F, 1.504F, -0.2F, -0.204F, -0.8F, -0.5F, -0.204F, -0.8F, -0.5F, -0.204F, 2.2F, -0.2F, -0.204F, 2.2F); // Hip bearing
		hipModel[33].setRotationPoint(0F, 0F, 0F);

		hipModel[34].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.2F, -0.796F, -0.8F, -0.5F, -0.796F, -0.8F, -0.5F, -0.796F, 2.2F, -0.2F, -0.796F, 2.2F, -0.2F, 0.804F, -0.8F, -0.5F, 0.804F, -0.8F, -0.5F, 0.804F, 2.2F, -0.2F, 0.804F, 2.2F); // Hip bearing
		hipModel[34].setRotationPoint(0F, 0F, 0F);

		hipModel[35].addShapeBox(-3F, 4F, -2F, 1, 1, 1, 0F, -0.2F, -0.804F, -0.8F, -0.5F, -0.804F, -0.8F, -0.5F, -0.804F, 2.2F, -0.2F, -0.804F, 2.2F, -0.2F, 0.5F, -1.496F, -0.5F, 0.5F, -1.496F, -0.5F, 0.5F, 1.504F, -0.2F, 0.5F, 1.504F); // Hip bearing
		hipModel[35].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[20];
		leftArmModel[0] = new ModelRendererTurbo(this, 106, 22, textureX, textureY); // Shoulder joint
		leftArmModel[1] = new ModelRendererTurbo(this, 111, 22, textureX, textureY); // Shoulder joint
		leftArmModel[2] = new ModelRendererTurbo(this, 116, 22, textureX, textureY); // Shoulder joint
		leftArmModel[3] = new ModelRendererTurbo(this, 121, 22, textureX, textureY); // Shoulder cap
		leftArmModel[4] = new ModelRendererTurbo(this, 1, 25, textureX, textureY); // Shoulder cap
		leftArmModel[5] = new ModelRendererTurbo(this, 6, 25, textureX, textureY); // Shoulder cap
		leftArmModel[6] = new ModelRendererTurbo(this, 11, 25, textureX, textureY); // Shoulder cap outer
		leftArmModel[7] = new ModelRendererTurbo(this, 16, 25, textureX, textureY); // Shoulder cap outer
		leftArmModel[8] = new ModelRendererTurbo(this, 21, 25, textureX, textureY); // Shoulder cap outer
		leftArmModel[9] = new ModelRendererTurbo(this, 26, 25, textureX, textureY); // Upper arm shell
		leftArmModel[10] = new ModelRendererTurbo(this, 31, 25, textureX, textureY); // Upper arm core
		leftArmModel[11] = new ModelRendererTurbo(this, 36, 25, textureX, textureY); // Upper arm piston
		leftArmModel[12] = new ModelRendererTurbo(this, 41, 25, textureX, textureY); // Upper arm piston
		leftArmModel[13] = new ModelRendererTurbo(this, 46, 25, textureX, textureY); // Upper arm piston base
		leftArmModel[14] = new ModelRendererTurbo(this, 51, 25, textureX, textureY); // Elbow
		leftArmModel[15] = new ModelRendererTurbo(this, 56, 25, textureX, textureY); // Elbow
		leftArmModel[16] = new ModelRendererTurbo(this, 61, 25, textureX, textureY); // Elbow
		leftArmModel[17] = new ModelRendererTurbo(this, 66, 25, textureX, textureY); // Elbow cap
		leftArmModel[18] = new ModelRendererTurbo(this, 71, 25, textureX, textureY); // Elbow cap
		leftArmModel[19] = new ModelRendererTurbo(this, 76, 25, textureX, textureY); // Elbow cap

		leftArmModel[0].addShapeBox(-1F, -11F, -2F, 1, 1, 1, 0F, -0.3F, -0.4F, -1.454F, -0.15F, -0.4F, -1.454F, -0.15F, -0.4F, 1.546F, -0.3F, -0.4F, 1.546F, -0.3F, 0.154F, -0.7F, -0.15F, 0.154F, -0.7F, -0.15F, 0.154F, 2.3F, -0.3F, 0.154F, 2.3F); // Shoulder joint
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-1F, -10F, -2F, 1, 1, 1, 0F, -0.3F, -0.154F, -0.7F, -0.15F, -0.154F, -0.7F, -0.15F, -0.154F, 2.3F, -0.3F, -0.154F, 2.3F, -0.3F, 0.246F, -0.7F, -0.15F, 0.246F, -0.7F, -0.15F, 0.246F, 2.3F, -0.3F, 0.246F, 2.3F); // Shoulder joint
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1F, -9F, -2F, 1, 1, 1, 0F, -0.3F, -0.246F, -0.7F, -0.15F, -0.246F, -0.7F, -0.15F, -0.246F, 2.3F, -0.3F, -0.246F, 2.3F, -0.3F, 0F, -1.454F, -0.15F, 0F, -1.454F, -0.15F, 0F, 1.546F, -0.3F, 0F, 1.546F); // Shoulder joint
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(-1F, -12F, -2F, 1, 1, 1, 0F, -0.8F, -0.7F, -1.202F, 1F, -0.7F, -1.202F, 1F, -0.7F, 1.798F, -0.8F, -0.7F, 1.798F, -0.8F, 0.802F, -0.1F, 1F, 0.802F, -0.1F, 1F, 0.802F, 2.9F, -0.8F, 0.802F, 2.9F); // Shoulder cap
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(-1F, -11F, -2F, 1, 1, 1, 0F, -0.8F, -0.802F, -0.1F, 1F, -0.802F, -0.1F, 1F, -0.802F, 2.9F, -0.8F, -0.802F, 2.9F, -0.8F, 1.398F, -0.1F, 1F, 1.398F, -0.1F, 1F, 1.398F, 2.9F, -0.8F, 1.398F, 2.9F); // Shoulder cap
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(-1F, -9F, -2F, 1, 1, 1, 0F, -0.8F, -0.398F, -0.1F, 1F, -0.398F, -0.1F, 1F, -0.398F, 2.9F, -0.8F, -0.398F, 2.9F, -0.8F, 0.5F, -1.202F, 1F, 0.5F, -1.202F, 1F, 0.5F, 1.798F, -0.8F, 0.5F, 1.798F); // Shoulder cap
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		leftArmModel[6].addShapeBox(1F, -12F, -2F, 1, 1, 1, 0F, 0F, -0.7F, -1.202F, -0.05F, -1.45F, -1.517F, -0.05F, -1.45F, 1.483F, 0F, -0.7F, 1.798F, 0F, 0.802F, -0.1F, -0.05F, 1.117F, -0.85F, -0.05F, 1.117F, 2.15F, 0F, 0.802F, 2.9F); // Shoulder cap outer
		leftArmModel[6].setRotationPoint(0F, 0F, 0F);

		leftArmModel[7].addShapeBox(1F, -11F, -2F, 1, 1, 1, 0F, 0F, -0.802F, -0.1F, -0.05F, -1.117F, -0.85F, -0.05F, -1.117F, 2.15F, 0F, -0.802F, 2.9F, 0F, 1.398F, -0.1F, -0.05F, 1.083F, -0.85F, -0.05F, 1.083F, 2.15F, 0F, 1.398F, 2.9F); // Shoulder cap outer
		leftArmModel[7].setRotationPoint(0F, 0F, 0F);

		leftArmModel[8].addShapeBox(1F, -9F, -2F, 1, 1, 1, 0F, 0F, -0.398F, -0.1F, -0.05F, -0.083F, -0.85F, -0.05F, -0.083F, 2.15F, 0F, -0.398F, 2.9F, 0F, 0.5F, -1.202F, -0.05F, -0.25F, -1.517F, -0.05F, -0.25F, 1.483F, 0F, 0.5F, 1.798F); // Shoulder cap outer
		leftArmModel[8].setRotationPoint(0F, 0F, 0F);

		leftArmModel[9].addShapeBox(0F, -9F, -1F, 1, 1, 1, 0F, -0.7F, -1F, 0F, 0.95F, -0.5F, 0F, 0.95F, -0.5F, 1F, -0.7F, -1F, 1F, -1.7F, 4.5F, 0F, 1.75F, 3.9F, 0F, 1.75F, 3.9F, 1F, -1.7F, 4.5F, 1F); // Upper arm shell
		leftArmModel[9].setRotationPoint(0F, 0F, 0F);

		leftArmModel[10].addShapeBox(0F, -9F, -1F, 1, 1, 1, 0F, -0.1F, -0.8F, -0.4F, 0.2F, -0.8F, -0.4F, 0.2F, -0.8F, 0.6F, -0.1F, -0.8F, 0.6F, -0.9F, 4.8F, -0.4F, 0.95F, 4.8F, -0.4F, 0.95F, 4.8F, 0.6F, -0.9F, 4.8F, 0.6F); // Upper arm core
		leftArmModel[10].setRotationPoint(0F, 0F, 0F);

		leftArmModel[11].addShapeBox(-1F, -8F, -1F, 1, 1, 1, 0F, -0.85F, -0.3F, -0.2F, 0.3F, -0.3F, -0.2F, 0.3F, -0.3F, -0.35F, -0.85F, -0.3F, -0.35F, -1.45F, 2.5F, -0.2F, 0.9F, 2.5F, -0.2F, 0.9F, 2.5F, -0.35F, -1.45F, 2.5F, -0.35F); // Upper arm piston
		leftArmModel[11].setRotationPoint(0F, 0F, 0F);

		leftArmModel[12].addShapeBox(-1F, -8F, 0F, 1, 1, 1, 0F, -0.85F, -0.3F, -0.35F, 0.3F, -0.3F, -0.35F, 0.3F, -0.3F, -0.2F, -0.85F, -0.3F, -0.2F, -1.45F, 2.5F, -0.35F, 0.9F, 2.5F, -0.35F, 0.9F, 2.5F, -0.2F, -1.45F, 2.5F, -0.2F); // Upper arm piston
		leftArmModel[12].setRotationPoint(0F, 0F, 0F);

		leftArmModel[13].addShapeBox(0F, -5F, -1F, 1, 1, 1, 0F, -0.3F, -0.1F, -0.05F, 0.1F, -0.1F, -0.05F, 0.1F, -0.1F, 0.95F, -0.3F, -0.1F, 0.95F, -0.55F, 0.5F, -0.05F, 0.35F, 0.5F, -0.05F, 0.35F, 0.5F, 0.95F, -0.55F, 0.5F, 0.95F); // Upper arm piston base
		leftArmModel[13].setRotationPoint(0F, 0F, 0F);

		leftArmModel[14].addShapeBox(0F, -4F, -2F, 1, 1, 1, 0F, -0.5F, -0.15F, -1.517F, 1.9F, -0.15F, -1.517F, 1.9F, -0.15F, 1.483F, -0.5F, -0.15F, 1.483F, -0.5F, -0.183F, -0.85F, 1.9F, -0.183F, -0.85F, 1.9F, -0.183F, 2.15F, -0.5F, -0.183F, 2.15F); // Elbow
		leftArmModel[14].setRotationPoint(0F, 0F, 0F);

		leftArmModel[15].addShapeBox(0F, -4F, -2F, 1, 1, 1, 0F, -0.5F, -0.817F, -0.85F, 1.9F, -0.817F, -0.85F, 1.9F, -0.817F, 2.15F, -0.5F, -0.817F, 2.15F, -0.5F, 0.783F, -0.85F, 1.9F, 0.783F, -0.85F, 1.9F, 0.783F, 2.15F, -0.5F, 0.783F, 2.15F); // Elbow
		leftArmModel[15].setRotationPoint(0F, 0F, 0F);

		leftArmModel[16].addShapeBox(0F, -3F, -2F, 1, 1, 1, 0F, -0.5F, -0.783F, -0.85F, 1.9F, -0.783F, -0.85F, 1.9F, -0.783F, 2.15F, -0.5F, -0.783F, 2.15F, -0.5F, 0.45F, -1.517F, 1.9F, 0.45F, -1.517F, 1.9F, 0.45F, 1.483F, -0.5F, 0.45F, 1.483F); // Elbow
		leftArmModel[16].setRotationPoint(0F, 0F, 0F);

		leftArmModel[17].addShapeBox(0F, -4F, -1F, 1, 1, 1, 0F, -0.35F, -0.6F, -0.706F, 2.05F, -0.6F, -0.706F, 2.05F, -0.6F, 0.294F, -0.35F, -0.6F, 0.294F, -0.35F, 0.006F, -0.3F, 2.05F, 0.006F, -0.3F, 2.05F, 0.006F, 0.7F, -0.35F, 0.006F, 0.7F); // Elbow cap
		leftArmModel[17].setRotationPoint(0F, 0F, 0F);

		leftArmModel[18].addShapeBox(0F, -3F, -1F, 1, 1, 1, 0F, -0.35F, -0.006F, -0.3F, 2.05F, -0.006F, -0.3F, 2.05F, -0.006F, 0.7F, -0.35F, -0.006F, 0.7F, -0.35F, -0.406F, -0.3F, 2.05F, -0.406F, -0.3F, 2.05F, -0.406F, 0.7F, -0.35F, -0.406F, 0.7F); // Elbow cap
		leftArmModel[18].setRotationPoint(0F, 0F, 0F);

		leftArmModel[19].addShapeBox(0F, -3F, -1F, 1, 1, 1, 0F, -0.35F, -0.594F, -0.3F, 2.05F, -0.594F, -0.3F, 2.05F, -0.594F, 0.7F, -0.35F, -0.594F, 0.7F, -0.35F, 0F, -0.706F, 2.05F, 0F, -0.706F, 2.05F, 0F, 0.294F, -0.35F, 0F, 0.294F); // Elbow cap
		leftArmModel[19].setRotationPoint(0F, 0F, 0F);

		leftForearmModel = new ModelRendererTurbo[16];
		leftForearmModel[0] = new ModelRendererTurbo(this, 81, 25, textureX, textureY); // Gauntlet
		leftForearmModel[1] = new ModelRendererTurbo(this, 86, 25, textureX, textureY); // Gauntlet
		leftForearmModel[2] = new ModelRendererTurbo(this, 91, 25, textureX, textureY); // Gauntlet cuff
		leftForearmModel[3] = new ModelRendererTurbo(this, 96, 25, textureX, textureY); // Gauntlet cuff side
		leftForearmModel[4] = new ModelRendererTurbo(this, 101, 25, textureX, textureY); // Gauntlet hole
		leftForearmModel[5] = new ModelRendererTurbo(this, 106, 25, textureX, textureY); // Gauntlet hole
		leftForearmModel[6] = new ModelRendererTurbo(this, 111, 25, textureX, textureY); // Gauntlet hole
		leftForearmModel[7] = new ModelRendererTurbo(this, 116, 25, textureX, textureY); // Gauntlet recess
		leftForearmModel[8] = new ModelRendererTurbo(this, 121, 25, textureX, textureY); // Wrist
		leftForearmModel[9] = new ModelRendererTurbo(this, 1, 28, textureX, textureY); // Wrist
		leftForearmModel[10] = new ModelRendererTurbo(this, 6, 28, textureX, textureY); // Wrist
		leftForearmModel[11] = new ModelRendererTurbo(this, 11, 28, textureX, textureY); // Hand
		leftForearmModel[12] = new ModelRendererTurbo(this, 16, 28, textureX, textureY); // Fingers front
		leftForearmModel[13] = new ModelRendererTurbo(this, 21, 28, textureX, textureY); // Fingers rear
		leftForearmModel[14] = new ModelRendererTurbo(this, 26, 28, textureX, textureY); // Thumb
		leftForearmModel[15] = new ModelRendererTurbo(this, 31, 28, textureX, textureY); // Hand seam

		leftForearmModel[0].addShapeBox(0F, -3F, -2F, 1, 1, 1, 0F, -0.525F, -1.605F, -0.661F, 1.975F, -1.605F, -0.661F, 1.975F, -0.88F, 2.545F, -0.525F, -0.88F, 2.545F, -0.525F, 2.78F, -0.352F, 1.975F, 2.78F, -0.352F, 1.975F, 2.78F, 2.7F, -0.525F, 2.78F, 2.7F); // Gauntlet
		leftForearmModel[0].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[1].addShapeBox(0F, 0F, -2F, 1, 1, 1, 0F, -0.623F, -0.78F, -0.352F, 1.926F, -0.78F, -0.352F, 1.926F, -0.78F, 2.7F, -0.623F, -0.78F, 2.7F, -0.623F, 1.955F, -0.816F, 1.926F, 1.955F, -0.816F, 1.926F, 1.955F, 2.133F, -0.623F, 1.955F, 2.133F); // Gauntlet
		leftForearmModel[1].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[2].addShapeBox(0F, -5F, 0F, 1, 1, 1, 0F, -0.819F, -1.285F, -0.927F, 1.926F, -1.285F, -0.927F, 1.926F, -0.85F, 0.596F, -0.819F, -0.85F, 0.596F, -0.819F, 2.46F, -0.721F, 1.926F, 2.46F, -0.721F, 1.926F, 2.17F, 0.7F, -0.819F, 2.17F, 0.7F); // Gauntlet cuff
		leftForearmModel[2].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[3].addShapeBox(2F, -4F, -2F, 1, 1, 1, 0F, -0.779F, -0.575F, -0.764F, 0.22F, -0.14F, -0.764F, 0.22F, -0.14F, 2.391F, -0.779F, -0.575F, 2.391F, -0.779F, 2.62F, -0.764F, 0.22F, 2.62F, -0.764F, 0.22F, 2.62F, 2.391F, -0.779F, 2.62F, 2.391F); // Gauntlet cuff side
		leftForearmModel[3].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[4].addShapeBox(2F, -2F, -1F, 1, 1, 1, 0F, -0.828F, -0.75F, -0.228F, 0.249F, -0.75F, -0.228F, 0.249F, -0.75F, -0.464F, -0.828F, -0.75F, -0.464F, -0.828F, 0.185F, -0.228F, 0.249F, 0.185F, -0.228F, 0.249F, 0.185F, -0.464F, -0.828F, 0.185F, -0.464F); // Gauntlet hole
		leftForearmModel[4].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[5].addShapeBox(2F, -2F, -1F, 1, 1, 1, 0F, -0.828F, -0.75F, -0.845F, 0.249F, -0.75F, -0.845F, 0.249F, -0.75F, 0.154F, -0.828F, -0.75F, 0.154F, -0.828F, 0.185F, -0.845F, 0.249F, 0.185F, -0.845F, 0.249F, 0.185F, 0.154F, -0.828F, 0.185F, 0.154F); // Gauntlet hole
		leftForearmModel[5].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[6].addShapeBox(2F, -2F, 0F, 1, 1, 1, 0F, -0.828F, -0.75F, -0.463F, 0.249F, -0.75F, -0.463F, 0.249F, -0.75F, -0.228F, -0.828F, -0.75F, -0.228F, -0.828F, 0.185F, -0.463F, 0.249F, 0.185F, -0.463F, 0.249F, 0.185F, -0.228F, -0.828F, 0.185F, -0.228F); // Gauntlet hole
		leftForearmModel[6].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[7].addShapeBox(2F, 0F, -1F, 1, 1, 1, 0F, -0.779F, -0.345F, -0.279F, 0.093F, -0.345F, -0.279F, 0.093F, -0.345F, 0.721F, -0.779F, -0.345F, 0.721F, -0.779F, 1.375F, -0.485F, 0.093F, 1.375F, -0.485F, 0.093F, 1.375F, 0.515F, -0.779F, 1.375F, 0.515F); // Gauntlet recess
		leftForearmModel[7].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[8].addShapeBox(0F, 1F, -1F, 1, 1, 1, 0F, -0.95F, -0.7F, -0.643F, 2F, -0.7F, -0.643F, 2F, -0.7F, 0.357F, -0.95F, -0.7F, 0.357F, -0.95F, 0.193F, -0.15F, 2F, 0.193F, -0.15F, 2F, 0.193F, 0.85F, -0.95F, 0.193F, 0.85F); // Wrist
		leftForearmModel[8].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[9].addShapeBox(0F, 2F, -1F, 1, 1, 1, 0F, -0.95F, -0.193F, -0.15F, 2F, -0.193F, -0.15F, 2F, -0.193F, 0.85F, -0.95F, -0.193F, 0.85F, -0.95F, -0.093F, -0.15F, 2F, -0.093F, -0.15F, 2F, -0.093F, 0.85F, -0.95F, -0.093F, 0.85F); // Wrist
		leftForearmModel[9].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[10].addShapeBox(0F, 2F, -1F, 1, 1, 1, 0F, -0.95F, -0.907F, -0.15F, 2F, -0.907F, -0.15F, 2F, -0.907F, 0.85F, -0.95F, -0.907F, 0.85F, -0.95F, 0.4F, -0.643F, 2F, 0.4F, -0.643F, 2F, 0.4F, 0.357F, -0.95F, 0.4F, 0.357F); // Wrist
		leftForearmModel[10].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[11].addShapeBox(0F, 3F, -2F, 1, 1, 1, 0F, -0.77F, -0.1F, -0.867F, 1.681F, -0.1F, -0.867F, 1.681F, -0.1F, 2.133F, -0.77F, -0.1F, 2.133F, -0.77F, 0.695F, -0.867F, 1.681F, 0.695F, -0.867F, 1.681F, 0.695F, 2.133F, -0.77F, 0.695F, 2.133F); // Hand
		leftForearmModel[11].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[12].addShapeBox(0F, 4F, -2F, 1, 1, 1, 0F, -0.868F, -0.695F, -0.918F, 1.583F, -0.695F, -0.918F, 1.583F, -0.695F, 0.897F, -0.868F, -0.695F, 0.897F, -0.868F, 0.855F, -0.918F, 1.583F, 0.855F, -0.918F, 1.583F, 0.855F, 0.897F, -0.868F, 0.855F, 0.897F); // Fingers front
		leftForearmModel[12].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[13].addShapeBox(0F, 4F, 0F, 1, 1, 1, 0F, -0.868F, -0.695F, -0.103F, 1.583F, -0.695F, -0.103F, 1.583F, -0.695F, 0.082F, -0.868F, -0.695F, 0.082F, -0.868F, 0.855F, -0.103F, 1.583F, 0.855F, -0.103F, 1.583F, 0.855F, 0.082F, -0.868F, 0.855F, 0.082F); // Fingers rear
		leftForearmModel[13].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[14].addShapeBox(0F, 3F, -2F, 1, 1, 1, 0F, -0.427F, -0.535F, -0.97F, -0.181F, -0.535F, -0.97F, -0.181F, -0.535F, 0.691F, -0.427F, -0.535F, 0.691F, -0.427F, 1.42F, -0.97F, -0.181F, 1.42F, -0.97F, -0.181F, 1.42F, 0.691F, -0.427F, 1.42F, 0.691F); // Thumb
		leftForearmModel[14].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[15].addShapeBox(2F, 3F, -2F, 1, 1, 1, 0F, -0.583F, -0.825F, -0.816F, -0.221F, -0.825F, -0.816F, -0.221F, -0.825F, 2.184F, -0.583F, -0.825F, 2.184F, -0.583F, 0.188F, -0.816F, -0.221F, 0.188F, -0.816F, -0.221F, 0.188F, 2.184F, -0.583F, 0.188F, 2.184F); // Hand seam
		leftForearmModel[15].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[20];
		rightArmModel[0] = new ModelRendererTurbo(this, 36, 28, textureX, textureY); // Shoulder joint
		rightArmModel[1] = new ModelRendererTurbo(this, 41, 28, textureX, textureY); // Shoulder joint
		rightArmModel[2] = new ModelRendererTurbo(this, 46, 28, textureX, textureY); // Shoulder joint
		rightArmModel[3] = new ModelRendererTurbo(this, 51, 28, textureX, textureY); // Shoulder cap
		rightArmModel[4] = new ModelRendererTurbo(this, 56, 28, textureX, textureY); // Shoulder cap
		rightArmModel[5] = new ModelRendererTurbo(this, 61, 28, textureX, textureY); // Shoulder cap
		rightArmModel[6] = new ModelRendererTurbo(this, 66, 28, textureX, textureY); // Shoulder cap outer
		rightArmModel[7] = new ModelRendererTurbo(this, 71, 28, textureX, textureY); // Shoulder cap outer
		rightArmModel[8] = new ModelRendererTurbo(this, 76, 28, textureX, textureY); // Shoulder cap outer
		rightArmModel[9] = new ModelRendererTurbo(this, 81, 28, textureX, textureY); // Upper arm shell
		rightArmModel[10] = new ModelRendererTurbo(this, 86, 28, textureX, textureY); // Upper arm core
		rightArmModel[11] = new ModelRendererTurbo(this, 91, 28, textureX, textureY); // Upper arm piston
		rightArmModel[12] = new ModelRendererTurbo(this, 96, 28, textureX, textureY); // Upper arm piston
		rightArmModel[13] = new ModelRendererTurbo(this, 101, 28, textureX, textureY); // Upper arm piston base
		rightArmModel[14] = new ModelRendererTurbo(this, 106, 28, textureX, textureY); // Elbow
		rightArmModel[15] = new ModelRendererTurbo(this, 111, 28, textureX, textureY); // Elbow
		rightArmModel[16] = new ModelRendererTurbo(this, 116, 28, textureX, textureY); // Elbow
		rightArmModel[17] = new ModelRendererTurbo(this, 121, 28, textureX, textureY); // Elbow cap
		rightArmModel[18] = new ModelRendererTurbo(this, 1, 31, textureX, textureY); // Elbow cap
		rightArmModel[19] = new ModelRendererTurbo(this, 6, 31, textureX, textureY); // Elbow cap

		rightArmModel[0].addShapeBox(0F, -11F, -2F, 1, 1, 1, 0F, -0.15F, -0.4F, -1.454F, -0.3F, -0.4F, -1.454F, -0.3F, -0.4F, 1.546F, -0.15F, -0.4F, 1.546F, -0.15F, 0.154F, -0.7F, -0.3F, 0.154F, -0.7F, -0.3F, 0.154F, 2.3F, -0.15F, 0.154F, 2.3F); // Shoulder joint
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(0F, -10F, -2F, 1, 1, 1, 0F, -0.15F, -0.154F, -0.7F, -0.3F, -0.154F, -0.7F, -0.3F, -0.154F, 2.3F, -0.15F, -0.154F, 2.3F, -0.15F, 0.246F, -0.7F, -0.3F, 0.246F, -0.7F, -0.3F, 0.246F, 2.3F, -0.15F, 0.246F, 2.3F); // Shoulder joint
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(0F, -9F, -2F, 1, 1, 1, 0F, -0.15F, -0.246F, -0.7F, -0.3F, -0.246F, -0.7F, -0.3F, -0.246F, 2.3F, -0.15F, -0.246F, 2.3F, -0.15F, 0F, -1.454F, -0.3F, 0F, -1.454F, -0.3F, 0F, 1.546F, -0.15F, 0F, 1.546F); // Shoulder joint
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-1F, -12F, -2F, 1, 1, 1, 0F, 0F, -0.7F, -1.202F, 0.2F, -0.7F, -1.202F, 0.2F, -0.7F, 1.798F, 0F, -0.7F, 1.798F, 0F, 0.802F, -0.1F, 0.2F, 0.802F, -0.1F, 0.2F, 0.802F, 2.9F, 0F, 0.802F, 2.9F); // Shoulder cap
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-1F, -11F, -2F, 1, 1, 1, 0F, 0F, -0.802F, -0.1F, 0.2F, -0.802F, -0.1F, 0.2F, -0.802F, 2.9F, 0F, -0.802F, 2.9F, 0F, 1.398F, -0.1F, 0.2F, 1.398F, -0.1F, 0.2F, 1.398F, 2.9F, 0F, 1.398F, 2.9F); // Shoulder cap
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-1F, -9F, -2F, 1, 1, 1, 0F, 0F, -0.398F, -0.1F, 0.2F, -0.398F, -0.1F, 0.2F, -0.398F, 2.9F, 0F, -0.398F, 2.9F, 0F, 0.5F, -1.202F, 0.2F, 0.5F, -1.202F, 0.2F, 0.5F, 1.798F, 0F, 0.5F, 1.798F); // Shoulder cap
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel[6].addShapeBox(-2F, -12F, -2F, 1, 1, 1, 0F, -0.05F, -1.45F, -1.517F, 0F, -0.7F, -1.202F, 0F, -0.7F, 1.798F, -0.05F, -1.45F, 1.483F, -0.05F, 1.117F, -0.85F, 0F, 0.802F, -0.1F, 0F, 0.802F, 2.9F, -0.05F, 1.117F, 2.15F); // Shoulder cap outer
		rightArmModel[6].setRotationPoint(0F, 0F, 0F);

		rightArmModel[7].addShapeBox(-2F, -11F, -2F, 1, 1, 1, 0F, -0.05F, -1.117F, -0.85F, 0F, -0.802F, -0.1F, 0F, -0.802F, 2.9F, -0.05F, -1.117F, 2.15F, -0.05F, 1.083F, -0.85F, 0F, 1.398F, -0.1F, 0F, 1.398F, 2.9F, -0.05F, 1.083F, 2.15F); // Shoulder cap outer
		rightArmModel[7].setRotationPoint(0F, 0F, 0F);

		rightArmModel[8].addShapeBox(-2F, -9F, -2F, 1, 1, 1, 0F, -0.05F, -0.083F, -0.85F, 0F, -0.398F, -0.1F, 0F, -0.398F, 2.9F, -0.05F, -0.083F, 2.15F, -0.05F, -0.25F, -1.517F, 0F, 0.5F, -1.202F, 0F, 0.5F, 1.798F, -0.05F, -0.25F, 1.483F); // Shoulder cap outer
		rightArmModel[8].setRotationPoint(0F, 0F, 0F);

		rightArmModel[9].addShapeBox(-3F, -9F, -1F, 1, 1, 1, 0F, -1.05F, -0.5F, 0F, 1.3F, -1F, 0F, 1.3F, -1F, 1F, -1.05F, -0.5F, 1F, -0.25F, 3.9F, 0F, 0.3F, 4.5F, 0F, 0.3F, 4.5F, 1F, -0.25F, 3.9F, 1F); // Upper arm shell
		rightArmModel[9].setRotationPoint(0F, 0F, 0F);

		rightArmModel[10].addShapeBox(-2F, -9F, -1F, 1, 1, 1, 0F, -0.8F, -0.8F, -0.4F, 0.9F, -0.8F, -0.4F, 0.9F, -0.8F, 0.6F, -0.8F, -0.8F, 0.6F, -0.05F, 4.8F, -0.4F, 0.1F, 4.8F, -0.4F, 0.1F, 4.8F, 0.6F, -0.05F, 4.8F, 0.6F); // Upper arm core
		rightArmModel[10].setRotationPoint(0F, 0F, 0F);

		rightArmModel[11].addShapeBox(-1F, -8F, -1F, 1, 1, 1, 0F, -0.7F, -0.3F, -0.2F, 0.15F, -0.3F, -0.2F, 0.15F, -0.3F, -0.35F, -0.7F, -0.3F, -0.35F, -0.1F, 2.5F, -0.2F, -0.45F, 2.5F, -0.2F, -0.45F, 2.5F, -0.35F, -0.1F, 2.5F, -0.35F); // Upper arm piston
		rightArmModel[11].setRotationPoint(0F, 0F, 0F);

		rightArmModel[12].addShapeBox(-1F, -8F, 0F, 1, 1, 1, 0F, -0.7F, -0.3F, -0.35F, 0.15F, -0.3F, -0.35F, 0.15F, -0.3F, -0.2F, -0.7F, -0.3F, -0.2F, -0.1F, 2.5F, -0.35F, -0.45F, 2.5F, -0.35F, -0.45F, 2.5F, -0.2F, -0.1F, 2.5F, -0.2F); // Upper arm piston
		rightArmModel[12].setRotationPoint(0F, 0F, 0F);

		rightArmModel[13].addShapeBox(-2F, -5F, -1F, 1, 1, 1, 0F, -0.9F, -0.1F, -0.05F, 0.7F, -0.1F, -0.05F, 0.7F, -0.1F, 0.95F, -0.9F, -0.1F, 0.95F, -0.65F, 0.5F, -0.05F, 0.45F, 0.5F, -0.05F, 0.45F, 0.5F, 0.95F, -0.65F, 0.5F, 0.95F); // Upper arm piston base
		rightArmModel[13].setRotationPoint(0F, 0F, 0F);

		rightArmModel[14].addShapeBox(-3F, -4F, -2F, 1, 1, 1, 0F, -0.1F, -0.15F, -1.517F, 1.5F, -0.15F, -1.517F, 1.5F, -0.15F, 1.483F, -0.1F, -0.15F, 1.483F, -0.1F, -0.183F, -0.85F, 1.5F, -0.183F, -0.85F, 1.5F, -0.183F, 2.15F, -0.1F, -0.183F, 2.15F); // Elbow
		rightArmModel[14].setRotationPoint(0F, 0F, 0F);

		rightArmModel[15].addShapeBox(-3F, -4F, -2F, 1, 1, 1, 0F, -0.1F, -0.817F, -0.85F, 1.5F, -0.817F, -0.85F, 1.5F, -0.817F, 2.15F, -0.1F, -0.817F, 2.15F, -0.1F, 0.783F, -0.85F, 1.5F, 0.783F, -0.85F, 1.5F, 0.783F, 2.15F, -0.1F, 0.783F, 2.15F); // Elbow
		rightArmModel[15].setRotationPoint(0F, 0F, 0F);

		rightArmModel[16].addShapeBox(-3F, -3F, -2F, 1, 1, 1, 0F, -0.1F, -0.783F, -0.85F, 1.5F, -0.783F, -0.85F, 1.5F, -0.783F, 2.15F, -0.1F, -0.783F, 2.15F, -0.1F, 0.45F, -1.517F, 1.5F, 0.45F, -1.517F, 1.5F, 0.45F, 1.483F, -0.1F, 0.45F, 1.483F); // Elbow
		rightArmModel[16].setRotationPoint(0F, 0F, 0F);

		rightArmModel[17].addShapeBox(-4F, -4F, -1F, 1, 1, 1, 0F, -0.95F, -0.6F, -0.706F, 2.65F, -0.6F, -0.706F, 2.65F, -0.6F, 0.294F, -0.95F, -0.6F, 0.294F, -0.95F, 0.006F, -0.3F, 2.65F, 0.006F, -0.3F, 2.65F, 0.006F, 0.7F, -0.95F, 0.006F, 0.7F); // Elbow cap
		rightArmModel[17].setRotationPoint(0F, 0F, 0F);

		rightArmModel[18].addShapeBox(-4F, -3F, -1F, 1, 1, 1, 0F, -0.95F, -0.006F, -0.3F, 2.65F, -0.006F, -0.3F, 2.65F, -0.006F, 0.7F, -0.95F, -0.006F, 0.7F, -0.95F, -0.406F, -0.3F, 2.65F, -0.406F, -0.3F, 2.65F, -0.406F, 0.7F, -0.95F, -0.406F, 0.7F); // Elbow cap
		rightArmModel[18].setRotationPoint(0F, 0F, 0F);

		rightArmModel[19].addShapeBox(-4F, -3F, -1F, 1, 1, 1, 0F, -0.95F, -0.594F, -0.3F, 2.65F, -0.594F, -0.3F, 2.65F, -0.594F, 0.7F, -0.95F, -0.594F, 0.7F, -0.95F, 0F, -0.706F, 2.65F, 0F, -0.706F, 2.65F, 0F, 0.294F, -0.95F, 0F, 0.294F); // Elbow cap
		rightArmModel[19].setRotationPoint(0F, 0F, 0F);

		rightForearmModel = new ModelRendererTurbo[24];
		rightForearmModel[0] = new ModelRendererTurbo(this, 11, 31, textureX, textureY); // Gauntlet
		rightForearmModel[1] = new ModelRendererTurbo(this, 16, 31, textureX, textureY); // Gauntlet
		rightForearmModel[2] = new ModelRendererTurbo(this, 21, 31, textureX, textureY); // Gauntlet cuff
		rightForearmModel[3] = new ModelRendererTurbo(this, 26, 31, textureX, textureY); // Gauntlet cuff side
		rightForearmModel[4] = new ModelRendererTurbo(this, 31, 31, textureX, textureY); // Gauntlet hole
		rightForearmModel[5] = new ModelRendererTurbo(this, 36, 31, textureX, textureY); // Gauntlet hole
		rightForearmModel[6] = new ModelRendererTurbo(this, 41, 31, textureX, textureY); // Gauntlet hole
		rightForearmModel[7] = new ModelRendererTurbo(this, 46, 31, textureX, textureY); // Gauntlet recess
		rightForearmModel[8] = new ModelRendererTurbo(this, 51, 31, textureX, textureY); // Wrist
		rightForearmModel[9] = new ModelRendererTurbo(this, 56, 31, textureX, textureY); // Wrist
		rightForearmModel[10] = new ModelRendererTurbo(this, 61, 31, textureX, textureY); // Wrist
		rightForearmModel[11] = new ModelRendererTurbo(this, 66, 31, textureX, textureY); // Hand
		rightForearmModel[12] = new ModelRendererTurbo(this, 71, 31, textureX, textureY); // Fingers front
		rightForearmModel[13] = new ModelRendererTurbo(this, 76, 31, textureX, textureY); // Fingers rear
		rightForearmModel[14] = new ModelRendererTurbo(this, 81, 31, textureX, textureY); // Thumb
		rightForearmModel[15] = new ModelRendererTurbo(this, 86, 31, textureX, textureY); // Hand seam
		rightForearmModel[16] = new ModelRendererTurbo(this, 91, 31, textureX, textureY); // Blaster housing
		rightForearmModel[17] = new ModelRendererTurbo(this, 96, 31, textureX, textureY); // Blaster housing ridge
		rightForearmModel[18] = new ModelRendererTurbo(this, 101, 31, textureX, textureY); // Blaster barrel
		rightForearmModel[19] = new ModelRendererTurbo(this, 106, 31, textureX, textureY); // Blaster muzzle
		rightForearmModel[20] = new ModelRendererTurbo(this, 111, 31, textureX, textureY); // Blaster barrel clamp
		rightForearmModel[21] = new ModelRendererTurbo(this, 116, 31, textureX, textureY); // Blaster barrel
		rightForearmModel[22] = new ModelRendererTurbo(this, 121, 31, textureX, textureY); // Blaster muzzle
		rightForearmModel[23] = new ModelRendererTurbo(this, 1, 34, textureX, textureY); // Blaster barrel clamp

		rightForearmModel[0].addShapeBox(-3F, -3F, -2F, 1, 1, 1, 0F, -0.025F, -1.605F, -0.661F, 1.475F, -1.605F, -0.661F, 1.475F, -0.88F, 2.545F, -0.025F, -0.88F, 2.545F, -0.025F, 2.78F, -0.352F, 1.475F, 2.78F, -0.352F, 1.475F, 2.78F, 2.7F, -0.025F, 2.78F, 2.7F); // Gauntlet
		rightForearmModel[0].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[1].addShapeBox(-3F, 0F, -2F, 1, 1, 1, 0F, -0.074F, -0.78F, -0.352F, 1.377F, -0.78F, -0.352F, 1.377F, -0.78F, 2.7F, -0.074F, -0.78F, 2.7F, -0.074F, 1.955F, -0.816F, 1.377F, 1.955F, -0.816F, 1.377F, 1.955F, 2.133F, -0.074F, 1.955F, 2.133F); // Gauntlet
		rightForearmModel[1].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[2].addShapeBox(-3F, -5F, 0F, 1, 1, 1, 0F, -0.074F, -1.285F, -0.927F, 1.181F, -1.285F, -0.927F, 1.181F, -0.85F, 0.596F, -0.074F, -0.85F, 0.596F, -0.074F, 2.46F, -0.721F, 1.181F, 2.46F, -0.721F, 1.181F, 2.17F, 0.7F, -0.074F, 2.17F, 0.7F); // Gauntlet cuff
		rightForearmModel[2].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[3].addShapeBox(-4F, -4F, -2F, 1, 1, 1, 0F, -0.78F, -0.14F, -0.764F, 0.221F, -0.575F, -0.764F, 0.221F, -0.575F, 2.391F, -0.78F, -0.14F, 2.391F, -0.78F, 2.62F, -0.764F, 0.221F, 2.62F, -0.764F, 0.221F, 2.62F, 2.391F, -0.78F, 2.62F, 2.391F); // Gauntlet cuff side
		rightForearmModel[3].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[4].addShapeBox(-4F, -2F, -1F, 1, 1, 1, 0F, -0.751F, -0.75F, -0.228F, 0.172F, -0.75F, -0.228F, 0.172F, -0.75F, -0.464F, -0.751F, -0.75F, -0.464F, -0.751F, 0.185F, -0.228F, 0.172F, 0.185F, -0.228F, 0.172F, 0.185F, -0.464F, -0.751F, 0.185F, -0.464F); // Gauntlet hole
		rightForearmModel[4].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[5].addShapeBox(-4F, -2F, -1F, 1, 1, 1, 0F, -0.751F, -0.75F, -0.845F, 0.172F, -0.75F, -0.845F, 0.172F, -0.75F, 0.154F, -0.751F, -0.75F, 0.154F, -0.751F, 0.185F, -0.845F, 0.172F, 0.185F, -0.845F, 0.172F, 0.185F, 0.154F, -0.751F, 0.185F, 0.154F); // Gauntlet hole
		rightForearmModel[5].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[6].addShapeBox(-4F, -2F, 0F, 1, 1, 1, 0F, -0.751F, -0.75F, -0.463F, 0.172F, -0.75F, -0.463F, 0.172F, -0.75F, -0.228F, -0.751F, -0.75F, -0.228F, -0.751F, 0.185F, -0.463F, 0.172F, 0.185F, -0.463F, 0.172F, 0.185F, -0.228F, -0.751F, 0.185F, -0.228F); // Gauntlet hole
		rightForearmModel[6].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[7].addShapeBox(-4F, 0F, -1F, 1, 1, 1, 0F, -0.907F, -0.345F, -0.279F, 0.221F, -0.345F, -0.279F, 0.221F, -0.345F, 0.721F, -0.907F, -0.345F, 0.721F, -0.907F, 1.375F, -0.485F, 0.221F, 1.375F, -0.485F, 0.221F, 1.375F, 0.515F, -0.907F, 1.375F, 0.515F); // Gauntlet recess
		rightForearmModel[7].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[8].addShapeBox(-3F, 1F, -1F, 1, 1, 1, 0F, 0F, -0.7F, -0.643F, 1.05F, -0.7F, -0.643F, 1.05F, -0.7F, 0.357F, 0F, -0.7F, 0.357F, 0F, 0.193F, -0.15F, 1.05F, 0.193F, -0.15F, 1.05F, 0.193F, 0.85F, 0F, 0.193F, 0.85F); // Wrist
		rightForearmModel[8].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[9].addShapeBox(-3F, 2F, -1F, 1, 1, 1, 0F, 0F, -0.193F, -0.15F, 1.05F, -0.193F, -0.15F, 1.05F, -0.193F, 0.85F, 0F, -0.193F, 0.85F, 0F, -0.093F, -0.15F, 1.05F, -0.093F, -0.15F, 1.05F, -0.093F, 0.85F, 0F, -0.093F, 0.85F); // Wrist
		rightForearmModel[9].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[10].addShapeBox(-3F, 2F, -1F, 1, 1, 1, 0F, 0F, -0.907F, -0.15F, 1.05F, -0.907F, -0.15F, 1.05F, -0.907F, 0.85F, 0F, -0.907F, 0.85F, 0F, 0.4F, -0.643F, 1.05F, 0.4F, -0.643F, 1.05F, 0.4F, 0.357F, 0F, 0.4F, 0.357F); // Wrist
		rightForearmModel[10].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[11].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.319F, -0.1F, -0.867F, 1.23F, -0.1F, -0.867F, 1.23F, -0.1F, 2.133F, -0.319F, -0.1F, 2.133F, -0.319F, 0.695F, -0.867F, 1.23F, 0.695F, -0.867F, 1.23F, 0.695F, 2.133F, -0.319F, 0.695F, 2.133F); // Hand
		rightForearmModel[11].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[12].addShapeBox(-3F, 4F, -2F, 1, 1, 1, 0F, -0.417F, -0.695F, -0.918F, 1.132F, -0.695F, -0.918F, 1.132F, -0.695F, 0.897F, -0.417F, -0.695F, 0.897F, -0.417F, 0.855F, -0.918F, 1.132F, 0.855F, -0.918F, 1.132F, 0.855F, 0.897F, -0.417F, 0.855F, 0.897F); // Fingers front
		rightForearmModel[12].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[13].addShapeBox(-3F, 4F, 0F, 1, 1, 1, 0F, -0.417F, -0.695F, -0.103F, 1.132F, -0.695F, -0.103F, 1.132F, -0.695F, 0.082F, -0.417F, -0.695F, 0.082F, -0.417F, 0.855F, -0.103F, 1.132F, 0.855F, -0.103F, 1.132F, 0.855F, 0.082F, -0.417F, 0.855F, 0.082F); // Fingers rear
		rightForearmModel[13].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[14].addShapeBox(-1F, 3F, -2F, 1, 1, 1, 0F, -0.181F, -0.535F, -0.97F, -0.427F, -0.535F, -0.97F, -0.427F, -0.535F, 0.691F, -0.181F, -0.535F, 0.691F, -0.181F, 1.42F, -0.97F, -0.427F, 1.42F, -0.97F, -0.427F, 1.42F, 0.691F, -0.181F, 1.42F, 0.691F); // Thumb
		rightForearmModel[14].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[15].addShapeBox(-3F, 3F, -2F, 1, 1, 1, 0F, -0.221F, -0.825F, -0.816F, -0.583F, -0.825F, -0.816F, -0.583F, -0.825F, 2.184F, -0.221F, -0.825F, 2.184F, -0.221F, 0.188F, -0.816F, -0.583F, 0.188F, -0.816F, -0.583F, 0.188F, 2.184F, -0.221F, 0.188F, 2.184F); // Hand seam
		rightForearmModel[15].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[16].addShapeBox(-3F, -1F, -2F, 1, 1, 1, 0F, -0.319F, -0.04F, -0.043F, 1.181F, -0.04F, -0.043F, 1.181F, -0.04F, -0.03F, -0.319F, -0.04F, -0.03F, -0.319F, 2.23F, -0.043F, 1.181F, 2.23F, -0.043F, 1.181F, 2.23F, -0.03F, -0.319F, 2.23F, -0.03F); // Blaster housing
		rightForearmModel[16].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[17].addShapeBox(-3F, -1F, -3F, 1, 1, 1, 0F, -0.956F, -0.33F, -1.043F, 0.544F, -0.33F, -1.043F, 0.544F, -0.33F, 0.455F, -0.956F, -0.33F, 0.455F, -0.956F, 0.635F, -0.683F, 0.544F, 0.635F, -0.683F, 0.544F, 1.07F, 0.455F, -0.956F, 1.07F, 0.455F); // Blaster housing ridge
		rightForearmModel[17].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[18].addShapeBox(-3F, 0F, -3F, 1, 1, 1, 0F, -0.564F, -0.78F, -0.889F, 0.054F, -0.78F, -0.889F, 0.054F, -0.78F, 0.403F, -0.564F, -0.78F, 0.403F, -0.564F, 4.565F, -0.889F, 0.054F, 4.565F, -0.889F, 0.054F, 4.565F, 0.403F, -0.564F, 4.565F, 0.403F); // Blaster barrel
		rightForearmModel[18].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[19].addShapeBox(-3F, 4F, -3F, 1, 1, 1, 0F, -0.505F, -0.985F, -0.827F, 0.113F, -0.985F, -0.827F, 0.113F, -0.985F, 0.465F, -0.505F, -0.985F, 0.465F, -0.505F, 0.638F, -0.827F, 0.113F, 0.638F, -0.827F, 0.113F, 0.638F, 0.465F, -0.505F, 0.638F, 0.465F); // Blaster muzzle
		rightForearmModel[19].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[20].addShapeBox(-3F, 2F, -3F, 1, 1, 1, 0F, -0.505F, -0.23F, -0.827F, 0.113F, -0.23F, -0.827F, 0.113F, -0.23F, 0.867F, -0.505F, -0.23F, 0.867F, -0.505F, -0.19F, -0.827F, 0.113F, -0.19F, -0.827F, 0.113F, -0.19F, 0.867F, -0.505F, -0.19F, 0.867F); // Blaster barrel clamp
		rightForearmModel[20].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[21].addShapeBox(-2F, 0F, -3F, 1, 1, 1, 0F, -0.446F, -0.78F, -0.889F, -0.064F, -0.78F, -0.889F, -0.064F, -0.78F, 0.403F, -0.446F, -0.78F, 0.403F, -0.446F, 4.565F, -0.889F, -0.064F, 4.565F, -0.889F, -0.064F, 4.565F, 0.403F, -0.446F, 4.565F, 0.403F); // Blaster barrel
		rightForearmModel[21].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[22].addShapeBox(-2F, 4F, -3F, 1, 1, 1, 0F, -0.387F, -0.985F, -0.827F, -0.005F, -0.985F, -0.827F, -0.005F, -0.985F, 0.465F, -0.387F, -0.985F, 0.465F, -0.387F, 0.638F, -0.827F, -0.005F, 0.638F, -0.827F, -0.005F, 0.638F, 0.465F, -0.387F, 0.638F, 0.465F); // Blaster muzzle
		rightForearmModel[22].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[23].addShapeBox(-2F, 2F, -3F, 1, 1, 1, 0F, -0.387F, -0.23F, -0.827F, -0.005F, -0.23F, -0.827F, -0.005F, -0.23F, 0.867F, -0.387F, -0.23F, 0.867F, -0.387F, -0.19F, -0.827F, -0.005F, -0.19F, -0.827F, -0.005F, -0.19F, 0.867F, -0.387F, -0.19F, 0.867F); // Blaster barrel clamp
		rightForearmModel[23].setRotationPoint(0F, 0F, 0F);

		leftLegModel = new ModelRendererTurbo[16];
		leftLegModel[0] = new ModelRendererTurbo(this, 6, 34, textureX, textureY); // Thigh top
		leftLegModel[1] = new ModelRendererTurbo(this, 11, 34, textureX, textureY); // Thigh top
		leftLegModel[2] = new ModelRendererTurbo(this, 16, 34, textureX, textureY); // Thigh top
		leftLegModel[3] = new ModelRendererTurbo(this, 21, 34, textureX, textureY); // Thigh top outer
		leftLegModel[4] = new ModelRendererTurbo(this, 26, 34, textureX, textureY); // Thigh top outer
		leftLegModel[5] = new ModelRendererTurbo(this, 31, 34, textureX, textureY); // Thigh top outer
		leftLegModel[6] = new ModelRendererTurbo(this, 36, 34, textureX, textureY); // Thigh
		leftLegModel[7] = new ModelRendererTurbo(this, 41, 34, textureX, textureY); // Thigh lower
		leftLegModel[8] = new ModelRendererTurbo(this, 46, 34, textureX, textureY); // Thigh piston housing
		leftLegModel[9] = new ModelRendererTurbo(this, 51, 34, textureX, textureY); // Thigh piston
		leftLegModel[10] = new ModelRendererTurbo(this, 56, 34, textureX, textureY); // Knee
		leftLegModel[11] = new ModelRendererTurbo(this, 61, 34, textureX, textureY); // Knee
		leftLegModel[12] = new ModelRendererTurbo(this, 66, 34, textureX, textureY); // Knee
		leftLegModel[13] = new ModelRendererTurbo(this, 71, 34, textureX, textureY); // Knee cap
		leftLegModel[14] = new ModelRendererTurbo(this, 76, 34, textureX, textureY); // Knee cap
		leftLegModel[15] = new ModelRendererTurbo(this, 81, 34, textureX, textureY); // Knee cap

		leftLegModel[0].addShapeBox(0F, -10F, -2F, 1, 1, 1, 0F, -0.85F, -0.45F, -1.223F, 1.1F, -0.45F, -1.223F, 1.1F, -0.45F, 1.777F, -0.85F, -0.45F, 1.777F, -0.85F, 0.523F, -0.15F, 1.1F, 0.523F, -0.15F, 1.1F, 0.523F, 2.85F, -0.85F, 0.523F, 2.85F); // Thigh top
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(0F, -9F, -2F, 1, 1, 1, 0F, -0.85F, -0.523F, -0.15F, 1.1F, -0.523F, -0.15F, 1.1F, -0.523F, 2.85F, -0.85F, -0.523F, 2.85F, -0.85F, 1.077F, -0.15F, 1.1F, 1.077F, -0.15F, 1.1F, 1.077F, 2.85F, -0.85F, 1.077F, 2.85F); // Thigh top
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(0F, -7F, -2F, 1, 1, 1, 0F, -0.85F, -0.077F, -0.15F, 1.1F, -0.077F, -0.15F, 1.1F, -0.077F, 2.85F, -0.85F, -0.077F, 2.85F, -0.85F, 0.15F, -1.223F, 1.1F, 0.15F, -1.223F, 1.1F, 0.15F, 1.777F, -0.85F, 0.15F, 1.777F); // Thigh top
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		leftLegModel[3].addShapeBox(2F, -10F, -2F, 1, 1, 1, 0F, -0.1F, -0.45F, -1.223F, -0.4F, -0.95F, -1.433F, -0.4F, -0.95F, 1.567F, -0.1F, -0.45F, 1.777F, -0.1F, 0.523F, -0.15F, -0.4F, 0.733F, -0.65F, -0.4F, 0.733F, 2.35F, -0.1F, 0.523F, 2.85F); // Thigh top outer
		leftLegModel[3].setRotationPoint(0F, 0F, 0F);

		leftLegModel[4].addShapeBox(2F, -9F, -2F, 1, 1, 1, 0F, -0.1F, -0.523F, -0.15F, -0.4F, -0.733F, -0.65F, -0.4F, -0.733F, 2.35F, -0.1F, -0.523F, 2.85F, -0.1F, 1.077F, -0.15F, -0.4F, 0.867F, -0.65F, -0.4F, 0.867F, 2.35F, -0.1F, 1.077F, 2.85F); // Thigh top outer
		leftLegModel[4].setRotationPoint(0F, 0F, 0F);

		leftLegModel[5].addShapeBox(2F, -8F, -2F, 1, 1, 1, 0F, -0.1F, -1.077F, -0.15F, -0.4F, -0.867F, -0.65F, -0.4F, -0.867F, 2.35F, -0.1F, -1.077F, 2.85F, -0.1F, 1.15F, -1.223F, -0.4F, 0.65F, -1.433F, -0.4F, 0.65F, 1.567F, -0.1F, 1.15F, 1.777F); // Thigh top outer
		leftLegModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel[6].addShapeBox(1F, -7F, -2F, 1, 1, 1, 0F, 0F, 0F, -0.3F, 0.55F, 0F, -0.3F, 0.55F, 0F, 2.7F, 0F, 0F, 2.7F, -0.05F, 2.6F, -0.55F, 0.6F, 2.6F, -0.55F, 0.6F, 2.6F, 2.4F, -0.05F, 2.6F, 2.4F); // Thigh
		leftLegModel[6].setRotationPoint(0F, 0F, 0F);

		leftLegModel[7].addShapeBox(1F, -4F, -2F, 1, 1, 1, 0F, -0.05F, -0.6F, -0.55F, 0.6F, -0.6F, -0.55F, 0.6F, -0.6F, 2.4F, -0.05F, -0.6F, 2.4F, -0.15F, 3.2F, -1.05F, 0.4F, 3.2F, -1.05F, 0.4F, 3.2F, 1.95F, -0.15F, 3.2F, 1.95F); // Thigh lower
		leftLegModel[7].setRotationPoint(0F, 0F, 0F);

		leftLegModel[8].addShapeBox(0F, -6F, -1F, 1, 1, 1, 0F, -0.35F, -0.6F, -0.25F, 0.1F, -0.6F, -0.25F, 0.1F, -0.6F, 0.75F, -0.35F, -0.6F, 0.75F, -0.35F, 2.6F, -0.25F, 0.1F, 2.6F, -0.25F, 0.1F, 2.6F, 0.75F, -0.35F, 2.6F, 0.75F); // Thigh piston housing
		leftLegModel[8].setRotationPoint(0F, 0F, 0F);

		leftLegModel[9].addShapeBox(0F, -3F, -1F, 1, 1, 1, 0F, -0.55F, -0.6F, -0.65F, -0.05F, -0.6F, -0.65F, -0.05F, -0.6F, 0.35F, -0.55F, -0.6F, 0.35F, -0.55F, 2.2F, -0.65F, -0.05F, 2.2F, -0.65F, -0.05F, 2.2F, 0.35F, -0.55F, 2.2F, 0.35F); // Thigh piston
		leftLegModel[9].setRotationPoint(0F, 0F, 0F);

		leftLegModel[10].addShapeBox(0F, -1F, -2F, 1, 1, 1, 0F, -0.75F, -0.45F, -1.391F, 1.75F, -0.45F, -1.391F, 1.75F, -0.45F, 1.609F, -0.75F, -0.45F, 1.609F, -0.75F, 0.291F, -0.55F, 1.75F, 0.291F, -0.55F, 1.75F, 0.291F, 2.45F, -0.75F, 0.291F, 2.45F); // Knee
		leftLegModel[10].setRotationPoint(0F, 0F, 0F);

		leftLegModel[11].addShapeBox(0F, 0F, -2F, 1, 1, 1, 0F, -0.75F, -0.291F, -0.55F, 1.75F, -0.291F, -0.55F, 1.75F, -0.291F, 2.45F, -0.75F, -0.291F, 2.45F, -0.75F, 0.509F, -0.55F, 1.75F, 0.509F, -0.55F, 1.75F, 0.509F, 2.45F, -0.75F, 0.509F, 2.45F); // Knee
		leftLegModel[11].setRotationPoint(0F, 0F, 0F);

		leftLegModel[12].addShapeBox(0F, 1F, -2F, 1, 1, 1, 0F, -0.75F, -0.509F, -0.55F, 1.75F, -0.509F, -0.55F, 1.75F, -0.509F, 2.45F, -0.75F, -0.509F, 2.45F, -0.75F, 0.35F, -1.391F, 1.75F, 0.35F, -1.391F, 1.75F, 0.35F, 1.609F, -0.75F, 0.35F, 1.609F); // Knee
		leftLegModel[12].setRotationPoint(0F, 0F, 0F);

		leftLegModel[13].addShapeBox(0F, -1F, -1F, 1, 1, 1, 0F, -0.6F, -0.95F, -0.601F, 1.9F, -0.95F, -0.601F, 1.9F, -0.95F, 0.399F, -0.6F, -0.95F, 0.399F, -0.6F, 0.501F, -0.05F, 1.9F, 0.501F, -0.05F, 1.9F, 0.501F, 0.95F, -0.6F, 0.501F, 0.95F); // Knee cap
		leftLegModel[13].setRotationPoint(0F, 0F, 0F);

		leftLegModel[14].addShapeBox(0F, 0F, -1F, 1, 1, 1, 0F, -0.6F, -0.501F, -0.05F, 1.9F, -0.501F, -0.05F, 1.9F, -0.501F, 0.95F, -0.6F, -0.501F, 0.95F, -0.6F, 0.299F, -0.05F, 1.9F, 0.299F, -0.05F, 1.9F, 0.299F, 0.95F, -0.6F, 0.299F, 0.95F); // Knee cap
		leftLegModel[14].setRotationPoint(0F, 0F, 0F);

		leftLegModel[15].addShapeBox(0F, 1F, -1F, 1, 1, 1, 0F, -0.6F, -0.299F, -0.05F, 1.9F, -0.299F, -0.05F, 1.9F, -0.299F, 0.95F, -0.6F, -0.299F, 0.95F, -0.6F, -0.15F, -0.601F, 1.9F, -0.15F, -0.601F, 1.9F, -0.15F, 0.399F, -0.6F, -0.15F, 0.399F); // Knee cap
		leftLegModel[15].setRotationPoint(0F, 0F, 0F);

		leftShinModel = new ModelRendererTurbo[7];
		leftShinModel[0] = new ModelRendererTurbo(this, 86, 34, textureX, textureY); // Shin
		leftShinModel[1] = new ModelRendererTurbo(this, 91, 34, textureX, textureY); // Shin lower
		leftShinModel[2] = new ModelRendererTurbo(this, 96, 34, textureX, textureY); // Calf
		leftShinModel[3] = new ModelRendererTurbo(this, 101, 34, textureX, textureY); // Shin inner plate
		leftShinModel[4] = new ModelRendererTurbo(this, 106, 34, textureX, textureY); // Ankle
		leftShinModel[5] = new ModelRendererTurbo(this, 111, 34, textureX, textureY); // Ankle
		leftShinModel[6] = new ModelRendererTurbo(this, 116, 34, textureX, textureY); // Ankle

		leftShinModel[0].addShapeBox(1F, 1F, -2F, 1, 1, 1, 0F, -0.05F, -0.6F, -0.95F, 0.45F, -0.6F, -0.95F, 0.45F, -0.6F, 2.1F, -0.05F, -0.6F, 2.1F, -0.15F, 4F, -1.2F, 0.4F, 4F, -1.2F, 0.4F, 4F, 1.8F, -0.15F, 4F, 1.8F); // Shin
		leftShinModel[0].setRotationPoint(0F, 0F, 0F);

		leftShinModel[1].addShapeBox(1F, 6F, -1F, 1, 1, 1, 0F, -0.15F, 0F, -0.2F, 0.4F, 0F, -0.2F, 0.4F, 0F, 0.8F, -0.15F, 0F, 0.8F, -0.3F, 2.5F, -0.45F, 0.3F, 2.5F, -0.45F, 0.3F, 2.5F, 0.5F, -0.3F, 2.5F, 0.5F); // Shin lower
		leftShinModel[1].setRotationPoint(0F, 0F, 0F);

		leftShinModel[2].addShapeBox(0F, 2F, 0F, 1, 1, 1, 0F, -0.95F, 0F, -0.7F, 1.3F, 0F, -0.7F, 1.3F, -0.8F, 1.15F, -0.95F, -0.8F, 1.15F, -0.95F, 3.6F, -0.6F, 1.3F, 3.6F, -0.6F, 1.3F, 2.3F, 0.6F, -0.95F, 2.3F, 0.6F); // Calf
		leftShinModel[2].setRotationPoint(0F, 0F, 0F);

		leftShinModel[3].addShapeBox(0F, 1F, -1F, 1, 1, 1, 0F, -0.05F, -1.4F, -0.25F, 0.1F, -0.7F, -0.25F, 0.1F, -0.7F, 1.35F, -0.05F, -1.4F, 1.35F, -0.6F, 3.8F, -0.25F, 0.1F, 4.3F, -0.25F, 0.1F, 4.3F, 1.35F, -0.6F, 3.8F, 1.35F); // Shin inner plate
		leftShinModel[3].setRotationPoint(0F, 0F, 0F);

		leftShinModel[4].addShapeBox(1F, 8F, -1F, 1, 1, 1, 0F, 0F, -0.8F, -0.664F, 0.6F, -0.8F, -0.664F, 0.6F, -0.8F, 0.336F, 0F, -0.8F, 0.336F, 0F, 0.264F, -0.2F, 0.6F, 0.264F, -0.2F, 0.6F, 0.264F, 0.8F, 0F, 0.264F, 0.8F); // Ankle
		leftShinModel[4].setRotationPoint(0F, 0F, 0F);

		leftShinModel[5].addShapeBox(1F, 9F, -1F, 1, 1, 1, 0F, 0F, -0.264F, -0.2F, 0.6F, -0.264F, -0.2F, 0.6F, -0.264F, 0.8F, 0F, -0.264F, 0.8F, 0F, -0.064F, -0.2F, 0.6F, -0.064F, -0.2F, 0.6F, -0.064F, 0.8F, 0F, -0.064F, 0.8F); // Ankle
		leftShinModel[5].setRotationPoint(0F, 0F, 0F);

		leftShinModel[6].addShapeBox(1F, 9F, -1F, 1, 1, 1, 0F, 0F, -0.936F, -0.2F, 0.6F, -0.936F, -0.2F, 0.6F, -0.936F, 0.8F, 0F, -0.936F, 0.8F, 0F, 0.4F, -0.664F, 0.6F, 0.4F, -0.664F, 0.6F, 0.4F, 0.336F, 0F, 0.4F, 0.336F); // Ankle
		leftShinModel[6].setRotationPoint(0F, 0F, 0F);

		leftFootModel = new ModelRendererTurbo[4];
		leftFootModel[0] = new ModelRendererTurbo(this, 121, 34, textureX, textureY); // Foot
		leftFootModel[1] = new ModelRendererTurbo(this, 1, 37, textureX, textureY); // Toe
		leftFootModel[2] = new ModelRendererTurbo(this, 6, 37, textureX, textureY); // Sole
		leftFootModel[3] = new ModelRendererTurbo(this, 11, 37, textureX, textureY); // Sole front

		leftFootModel[0].addShapeBox(0F, 9F, -3F, 1, 1, 1, 0F, -1.05F, -0.3F, -1.85F, 1.55F, -0.3F, -1.85F, 1.55F, -0.3F, 3.15F, -1.05F, -0.3F, 3.15F, -0.8F, 1.6F, -0.6F, 1.85F, 1.6F, -0.6F, 1.85F, 1.6F, 3.6F, -0.8F, 1.6F, 3.6F); // Foot
		leftFootModel[0].setRotationPoint(0F, 0F, 0F);

		leftFootModel[1].addShapeBox(0F, 10F, -4F, 1, 1, 1, 0F, -1F, -0.35F, -2.3F, 1.7F, -0.35F, -2.3F, 1.7F, -0.35F, 2.2F, -1F, -0.35F, 2.2F, -0.9F, 0.6F, -0.1F, 2.05F, 0.6F, -0.1F, 2.05F, 0.6F, 2.2F, -0.9F, 0.6F, 2.2F); // Toe
		leftFootModel[1].setRotationPoint(0F, 0F, 0F);

		leftFootModel[2].addShapeBox(0F, 11F, -1F, 1, 1, 1, 0F, -0.8F, -0.6F, 0F, 1.9F, -0.6F, 0F, 1.9F, -0.6F, 1.65F, -0.8F, -0.6F, 1.65F, -0.8F, 0F, 0F, 1.9F, 0F, 0F, 1.9F, 0F, 1.65F, -0.8F, 0F, 1.65F); // Sole
		leftFootModel[2].setRotationPoint(0F, 0F, 0F);

		leftFootModel[3].addShapeBox(0F, 11F, -5F, 1, 1, 1, 0F, -0.85F, -0.6F, -1F, 2.1F, -0.6F, -1F, 2.1F, -0.6F, 3F, -0.85F, -0.6F, 3F, -0.85F, 0F, -0.95F, 2.1F, 0F, -0.95F, 2.1F, 0F, 3F, -0.85F, 0F, 3F); // Sole front
		leftFootModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[16];
		rightLegModel[0] = new ModelRendererTurbo(this, 16, 37, textureX, textureY); // Thigh top
		rightLegModel[1] = new ModelRendererTurbo(this, 21, 37, textureX, textureY); // Thigh top
		rightLegModel[2] = new ModelRendererTurbo(this, 26, 37, textureX, textureY); // Thigh top
		rightLegModel[3] = new ModelRendererTurbo(this, 31, 37, textureX, textureY); // Thigh top outer
		rightLegModel[4] = new ModelRendererTurbo(this, 36, 37, textureX, textureY); // Thigh top outer
		rightLegModel[5] = new ModelRendererTurbo(this, 41, 37, textureX, textureY); // Thigh top outer
		rightLegModel[6] = new ModelRendererTurbo(this, 46, 37, textureX, textureY); // Thigh
		rightLegModel[7] = new ModelRendererTurbo(this, 51, 37, textureX, textureY); // Thigh lower
		rightLegModel[8] = new ModelRendererTurbo(this, 56, 37, textureX, textureY); // Thigh piston housing
		rightLegModel[9] = new ModelRendererTurbo(this, 61, 37, textureX, textureY); // Thigh piston
		rightLegModel[10] = new ModelRendererTurbo(this, 66, 37, textureX, textureY); // Knee
		rightLegModel[11] = new ModelRendererTurbo(this, 71, 37, textureX, textureY); // Knee
		rightLegModel[12] = new ModelRendererTurbo(this, 76, 37, textureX, textureY); // Knee
		rightLegModel[13] = new ModelRendererTurbo(this, 81, 37, textureX, textureY); // Knee cap
		rightLegModel[14] = new ModelRendererTurbo(this, 86, 37, textureX, textureY); // Knee cap
		rightLegModel[15] = new ModelRendererTurbo(this, 91, 37, textureX, textureY); // Knee cap

		rightLegModel[0].addShapeBox(-3F, -10F, -2F, 1, 1, 1, 0F, -0.9F, -0.45F, -1.223F, 1.15F, -0.45F, -1.223F, 1.15F, -0.45F, 1.777F, -0.9F, -0.45F, 1.777F, -0.9F, 0.523F, -0.15F, 1.15F, 0.523F, -0.15F, 1.15F, 0.523F, 2.85F, -0.9F, 0.523F, 2.85F); // Thigh top
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3F, -9F, -2F, 1, 1, 1, 0F, -0.9F, -0.523F, -0.15F, 1.15F, -0.523F, -0.15F, 1.15F, -0.523F, 2.85F, -0.9F, -0.523F, 2.85F, -0.9F, 1.077F, -0.15F, 1.15F, 1.077F, -0.15F, 1.15F, 1.077F, 2.85F, -0.9F, 1.077F, 2.85F); // Thigh top
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-3F, -7F, -2F, 1, 1, 1, 0F, -0.9F, -0.077F, -0.15F, 1.15F, -0.077F, -0.15F, 1.15F, -0.077F, 2.85F, -0.9F, -0.077F, 2.85F, -0.9F, 0.15F, -1.223F, 1.15F, 0.15F, -1.223F, 1.15F, 0.15F, 1.777F, -0.9F, 0.15F, 1.777F); // Thigh top
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel[3].addShapeBox(-3F, -10F, -2F, 1, 1, 1, 0F, -0.4F, -0.95F, -1.433F, -0.1F, -0.45F, -1.223F, -0.1F, -0.45F, 1.777F, -0.4F, -0.95F, 1.567F, -0.4F, 0.733F, -0.65F, -0.1F, 0.523F, -0.15F, -0.1F, 0.523F, 2.85F, -0.4F, 0.733F, 2.35F); // Thigh top outer
		rightLegModel[3].setRotationPoint(0F, 0F, 0F);

		rightLegModel[4].addShapeBox(-3F, -9F, -2F, 1, 1, 1, 0F, -0.4F, -0.733F, -0.65F, -0.1F, -0.523F, -0.15F, -0.1F, -0.523F, 2.85F, -0.4F, -0.733F, 2.35F, -0.4F, 0.867F, -0.65F, -0.1F, 1.077F, -0.15F, -0.1F, 1.077F, 2.85F, -0.4F, 0.867F, 2.35F); // Thigh top outer
		rightLegModel[4].setRotationPoint(0F, 0F, 0F);

		rightLegModel[5].addShapeBox(-3F, -8F, -2F, 1, 1, 1, 0F, -0.4F, -0.867F, -0.65F, -0.1F, -1.077F, -0.15F, -0.1F, -1.077F, 2.85F, -0.4F, -0.867F, 2.35F, -0.4F, 0.65F, -1.433F, -0.1F, 1.15F, -1.223F, -0.1F, 1.15F, 1.777F, -0.4F, 0.65F, 1.567F); // Thigh top outer
		rightLegModel[5].setRotationPoint(0F, 0F, 0F);

		rightLegModel[6].addShapeBox(-3F, -7F, -2F, 1, 1, 1, 0F, -0.45F, 0F, -0.3F, 1F, 0F, -0.3F, 1F, 0F, 2.7F, -0.45F, 0F, 2.7F, -0.4F, 2.6F, -0.55F, 0.95F, 2.6F, -0.55F, 0.95F, 2.6F, 2.4F, -0.4F, 2.6F, 2.4F); // Thigh
		rightLegModel[6].setRotationPoint(0F, 0F, 0F);

		rightLegModel[7].addShapeBox(-3F, -4F, -2F, 1, 1, 1, 0F, -0.4F, -0.6F, -0.55F, 0.95F, -0.6F, -0.55F, 0.95F, -0.6F, 2.4F, -0.4F, -0.6F, 2.4F, -0.6F, 3.2F, -1.05F, 0.85F, 3.2F, -1.05F, 0.85F, 3.2F, 1.95F, -0.6F, 3.2F, 1.95F); // Thigh lower
		rightLegModel[7].setRotationPoint(0F, 0F, 0F);

		rightLegModel[8].addShapeBox(-2F, -6F, -1F, 1, 1, 1, 0F, -0.9F, -0.6F, -0.25F, 0.65F, -0.6F, -0.25F, 0.65F, -0.6F, 0.75F, -0.9F, -0.6F, 0.75F, -0.9F, 2.6F, -0.25F, 0.65F, 2.6F, -0.25F, 0.65F, 2.6F, 0.75F, -0.9F, 2.6F, 0.75F); // Thigh piston housing
		rightLegModel[8].setRotationPoint(0F, 0F, 0F);

		rightLegModel[9].addShapeBox(-1F, -3F, -1F, 1, 1, 1, 0F, -0.05F, -0.6F, -0.65F, -0.55F, -0.6F, -0.65F, -0.55F, -0.6F, 0.35F, -0.05F, -0.6F, 0.35F, -0.05F, 2.2F, -0.65F, -0.55F, 2.2F, -0.65F, -0.55F, 2.2F, 0.35F, -0.05F, 2.2F, 0.35F); // Thigh piston
		rightLegModel[9].setRotationPoint(0F, 0F, 0F);

		rightLegModel[10].addShapeBox(-3F, -1F, -2F, 1, 1, 1, 0F, -0.25F, -0.45F, -1.391F, 1.25F, -0.45F, -1.391F, 1.25F, -0.45F, 1.609F, -0.25F, -0.45F, 1.609F, -0.25F, 0.291F, -0.55F, 1.25F, 0.291F, -0.55F, 1.25F, 0.291F, 2.45F, -0.25F, 0.291F, 2.45F); // Knee
		rightLegModel[10].setRotationPoint(0F, 0F, 0F);

		rightLegModel[11].addShapeBox(-3F, 0F, -2F, 1, 1, 1, 0F, -0.25F, -0.291F, -0.55F, 1.25F, -0.291F, -0.55F, 1.25F, -0.291F, 2.45F, -0.25F, -0.291F, 2.45F, -0.25F, 0.509F, -0.55F, 1.25F, 0.509F, -0.55F, 1.25F, 0.509F, 2.45F, -0.25F, 0.509F, 2.45F); // Knee
		rightLegModel[11].setRotationPoint(0F, 0F, 0F);

		rightLegModel[12].addShapeBox(-3F, 1F, -2F, 1, 1, 1, 0F, -0.25F, -0.509F, -0.55F, 1.25F, -0.509F, -0.55F, 1.25F, -0.509F, 2.45F, -0.25F, -0.509F, 2.45F, -0.25F, 0.35F, -1.391F, 1.25F, 0.35F, -1.391F, 1.25F, 0.35F, 1.609F, -0.25F, 0.35F, 1.609F); // Knee
		rightLegModel[12].setRotationPoint(0F, 0F, 0F);

		rightLegModel[13].addShapeBox(-3F, -1F, -1F, 1, 1, 1, 0F, -0.1F, -0.95F, -0.601F, 1.4F, -0.95F, -0.601F, 1.4F, -0.95F, 0.399F, -0.1F, -0.95F, 0.399F, -0.1F, 0.501F, -0.05F, 1.4F, 0.501F, -0.05F, 1.4F, 0.501F, 0.95F, -0.1F, 0.501F, 0.95F); // Knee cap
		rightLegModel[13].setRotationPoint(0F, 0F, 0F);

		rightLegModel[14].addShapeBox(-3F, 0F, -1F, 1, 1, 1, 0F, -0.1F, -0.501F, -0.05F, 1.4F, -0.501F, -0.05F, 1.4F, -0.501F, 0.95F, -0.1F, -0.501F, 0.95F, -0.1F, 0.299F, -0.05F, 1.4F, 0.299F, -0.05F, 1.4F, 0.299F, 0.95F, -0.1F, 0.299F, 0.95F); // Knee cap
		rightLegModel[14].setRotationPoint(0F, 0F, 0F);

		rightLegModel[15].addShapeBox(-3F, 1F, -1F, 1, 1, 1, 0F, -0.1F, -0.299F, -0.05F, 1.4F, -0.299F, -0.05F, 1.4F, -0.299F, 0.95F, -0.1F, -0.299F, 0.95F, -0.1F, -0.15F, -0.601F, 1.4F, -0.15F, -0.601F, 1.4F, -0.15F, 0.399F, -0.1F, -0.15F, 0.399F); // Knee cap
		rightLegModel[15].setRotationPoint(0F, 0F, 0F);

		rightShinModel = new ModelRendererTurbo[7];
		rightShinModel[0] = new ModelRendererTurbo(this, 96, 37, textureX, textureY); // Shin
		rightShinModel[1] = new ModelRendererTurbo(this, 101, 37, textureX, textureY); // Shin lower
		rightShinModel[2] = new ModelRendererTurbo(this, 106, 37, textureX, textureY); // Calf
		rightShinModel[3] = new ModelRendererTurbo(this, 111, 37, textureX, textureY); // Shin inner plate
		rightShinModel[4] = new ModelRendererTurbo(this, 116, 37, textureX, textureY); // Ankle
		rightShinModel[5] = new ModelRendererTurbo(this, 121, 37, textureX, textureY); // Ankle
		rightShinModel[6] = new ModelRendererTurbo(this, 1, 40, textureX, textureY); // Ankle

		rightShinModel[0].addShapeBox(-3F, 1F, -2F, 1, 1, 1, 0F, -0.55F, -0.6F, -0.95F, 0.95F, -0.6F, -0.95F, 0.95F, -0.6F, 2.1F, -0.55F, -0.6F, 2.1F, -0.6F, 4F, -1.2F, 0.85F, 4F, -1.2F, 0.85F, 4F, 1.8F, -0.6F, 4F, 1.8F); // Shin
		rightShinModel[0].setRotationPoint(0F, 0F, 0F);

		rightShinModel[1].addShapeBox(-3F, 6F, -1F, 1, 1, 1, 0F, -0.6F, 0F, -0.2F, 0.85F, 0F, -0.2F, 0.85F, 0F, 0.8F, -0.6F, 0F, 0.8F, -0.7F, 2.5F, -0.45F, 0.7F, 2.5F, -0.45F, 0.7F, 2.5F, 0.5F, -0.7F, 2.5F, 0.5F); // Shin lower
		rightShinModel[1].setRotationPoint(0F, 0F, 0F);

		rightShinModel[2].addShapeBox(-3F, 2F, 0F, 1, 1, 1, 0F, -0.7F, 0F, -0.7F, 1.05F, 0F, -0.7F, 1.05F, -0.8F, 1.15F, -0.7F, -0.8F, 1.15F, -0.7F, 3.6F, -0.6F, 1.05F, 3.6F, -0.6F, 1.05F, 2.3F, 0.6F, -0.7F, 2.3F, 0.6F); // Calf
		rightShinModel[2].setRotationPoint(0F, 0F, 0F);

		rightShinModel[3].addShapeBox(-2F, 1F, -1F, 1, 1, 1, 0F, -0.9F, -0.7F, -0.25F, 0.95F, -1.4F, -0.25F, 0.95F, -1.4F, 1.35F, -0.9F, -0.7F, 1.35F, -0.9F, 4.3F, -0.25F, 0.4F, 3.8F, -0.25F, 0.4F, 3.8F, 1.35F, -0.9F, 4.3F, 1.35F); // Shin inner plate
		rightShinModel[3].setRotationPoint(0F, 0F, 0F);

		rightShinModel[4].addShapeBox(-3F, 8F, -1F, 1, 1, 1, 0F, -0.4F, -0.8F, -0.664F, 1F, -0.8F, -0.664F, 1F, -0.8F, 0.336F, -0.4F, -0.8F, 0.336F, -0.4F, 0.264F, -0.2F, 1F, 0.264F, -0.2F, 1F, 0.264F, 0.8F, -0.4F, 0.264F, 0.8F); // Ankle
		rightShinModel[4].setRotationPoint(0F, 0F, 0F);

		rightShinModel[5].addShapeBox(-3F, 9F, -1F, 1, 1, 1, 0F, -0.4F, -0.264F, -0.2F, 1F, -0.264F, -0.2F, 1F, -0.264F, 0.8F, -0.4F, -0.264F, 0.8F, -0.4F, -0.064F, -0.2F, 1F, -0.064F, -0.2F, 1F, -0.064F, 0.8F, -0.4F, -0.064F, 0.8F); // Ankle
		rightShinModel[5].setRotationPoint(0F, 0F, 0F);

		rightShinModel[6].addShapeBox(-3F, 9F, -1F, 1, 1, 1, 0F, -0.4F, -0.936F, -0.2F, 1F, -0.936F, -0.2F, 1F, -0.936F, 0.8F, -0.4F, -0.936F, 0.8F, -0.4F, 0.4F, -0.664F, 1F, 0.4F, -0.664F, 1F, 0.4F, 0.336F, -0.4F, 0.4F, 0.336F); // Ankle
		rightShinModel[6].setRotationPoint(0F, 0F, 0F);

		rightFootModel = new ModelRendererTurbo[4];
		rightFootModel[0] = new ModelRendererTurbo(this, 6, 40, textureX, textureY); // Foot
		rightFootModel[1] = new ModelRendererTurbo(this, 11, 40, textureX, textureY); // Toe
		rightFootModel[2] = new ModelRendererTurbo(this, 16, 40, textureX, textureY); // Sole
		rightFootModel[3] = new ModelRendererTurbo(this, 21, 40, textureX, textureY); // Sole front

		rightFootModel[0].addShapeBox(-3F, 9F, -3F, 1, 1, 1, 0F, -0.45F, -0.3F, -1.85F, 0.95F, -0.3F, -1.85F, 0.95F, -0.3F, 3.15F, -0.45F, -0.3F, 3.15F, -0.15F, 1.6F, -0.6F, 1.2F, 1.6F, -0.6F, 1.2F, 1.6F, 3.6F, -0.15F, 1.6F, 3.6F); // Foot
		rightFootModel[0].setRotationPoint(0F, 0F, 0F);

		rightFootModel[1].addShapeBox(-4F, 10F, -4F, 1, 1, 1, 0F, -1.3F, -0.35F, -2.3F, 2F, -0.35F, -2.3F, 2F, -0.35F, 2.2F, -1.3F, -0.35F, 2.2F, -0.95F, 0.6F, -0.1F, 2.1F, 0.6F, -0.1F, 2.1F, 0.6F, 2.2F, -0.95F, 0.6F, 2.2F); // Toe
		rightFootModel[1].setRotationPoint(0F, 0F, 0F);

		rightFootModel[2].addShapeBox(-3F, 11F, -1F, 1, 1, 1, 0F, -0.1F, -0.6F, 0F, 1.2F, -0.6F, 0F, 1.2F, -0.6F, 1.65F, -0.1F, -0.6F, 1.65F, -0.1F, 0F, 0F, 1.2F, 0F, 0F, 1.2F, 0F, 1.65F, -0.1F, 0F, 1.65F); // Sole
		rightFootModel[2].setRotationPoint(0F, 0F, 0F);

		rightFootModel[3].addShapeBox(-4F, 11F, -5F, 1, 1, 1, 0F, -0.9F, -0.6F, -1F, 2.15F, -0.6F, -1F, 2.15F, -0.6F, 3F, -0.9F, -0.6F, 3F, -0.9F, 0F, -0.95F, 2.15F, 0F, -0.95F, 2.15F, 0F, 3F, -0.9F, 0F, 3F); // Sole front
		rightFootModel[3].setRotationPoint(0F, 0F, 0F);
	}
}
