// This file is for Flan's Flying Mod Version 4.0.x+

// Model: B2HARocketLauncher
// The launcher lines up with the left arm of ModelSuperBattleDroidHA in third person

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelB2HARocketLauncher extends ModelGun //Same as Filename
{
	int textureX = 128;
	int textureY = 64;

	public ModelB2HARocketLauncher() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[72];
		gunModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Launcher elbow
		gunModel[1] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Launcher elbow
		gunModel[2] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Launcher elbow
		gunModel[3] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Launcher drum
		gunModel[4] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Launcher drum
		gunModel[5] = new ModelRendererTurbo(this, 26, 1, textureX, textureY); // Launcher drum
		gunModel[6] = new ModelRendererTurbo(this, 31, 1, textureX, textureY); // Launcher drum
		gunModel[7] = new ModelRendererTurbo(this, 36, 1, textureX, textureY); // Launcher drum
		gunModel[8] = new ModelRendererTurbo(this, 41, 1, textureX, textureY); // Launcher drum
		gunModel[9] = new ModelRendererTurbo(this, 46, 1, textureX, textureY); // Launcher drum
		gunModel[10] = new ModelRendererTurbo(this, 51, 1, textureX, textureY); // Launcher drum
		gunModel[11] = new ModelRendererTurbo(this, 56, 1, textureX, textureY); // Launcher drum
		gunModel[12] = new ModelRendererTurbo(this, 61, 1, textureX, textureY); // Launcher crest
		gunModel[13] = new ModelRendererTurbo(this, 66, 1, textureX, textureY); // Launcher crest plate
		gunModel[14] = new ModelRendererTurbo(this, 71, 1, textureX, textureY); // Launcher barrel
		gunModel[15] = new ModelRendererTurbo(this, 76, 1, textureX, textureY); // Launcher barrel
		gunModel[16] = new ModelRendererTurbo(this, 81, 1, textureX, textureY); // Launcher barrel
		gunModel[17] = new ModelRendererTurbo(this, 86, 1, textureX, textureY); // Launcher barrel vent
		gunModel[18] = new ModelRendererTurbo(this, 91, 1, textureX, textureY); // Launcher barrel vent
		gunModel[19] = new ModelRendererTurbo(this, 96, 1, textureX, textureY); // Launcher barrel vent
		gunModel[20] = new ModelRendererTurbo(this, 101, 1, textureX, textureY); // Launcher barrel vent
		gunModel[21] = new ModelRendererTurbo(this, 106, 1, textureX, textureY); // Launcher barrel vent
		gunModel[22] = new ModelRendererTurbo(this, 111, 1, textureX, textureY); // Launcher barrel vent
		gunModel[23] = new ModelRendererTurbo(this, 116, 1, textureX, textureY); // Launcher barrel vent
		gunModel[24] = new ModelRendererTurbo(this, 121, 1, textureX, textureY); // Launcher barrel vent
		gunModel[25] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Launcher barrel vent
		gunModel[26] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Launcher barrel vent
		gunModel[27] = new ModelRendererTurbo(this, 11, 4, textureX, textureY); // Launcher barrel vent
		gunModel[28] = new ModelRendererTurbo(this, 16, 4, textureX, textureY); // Launcher barrel vent
		gunModel[29] = new ModelRendererTurbo(this, 21, 4, textureX, textureY); // Launcher barrel vent
		gunModel[30] = new ModelRendererTurbo(this, 26, 4, textureX, textureY); // Launcher barrel vent
		gunModel[31] = new ModelRendererTurbo(this, 31, 4, textureX, textureY); // Launcher barrel vent
		gunModel[32] = new ModelRendererTurbo(this, 36, 4, textureX, textureY); // Launcher barrel vent
		gunModel[33] = new ModelRendererTurbo(this, 41, 4, textureX, textureY); // Launcher barrel vent
		gunModel[34] = new ModelRendererTurbo(this, 46, 4, textureX, textureY); // Launcher barrel vent
		gunModel[35] = new ModelRendererTurbo(this, 51, 4, textureX, textureY); // Launcher barrel vent
		gunModel[36] = new ModelRendererTurbo(this, 56, 4, textureX, textureY); // Launcher barrel vent
		gunModel[37] = new ModelRendererTurbo(this, 61, 4, textureX, textureY); // Launcher barrel vent
		gunModel[38] = new ModelRendererTurbo(this, 66, 4, textureX, textureY); // Launcher barrel vent
		gunModel[39] = new ModelRendererTurbo(this, 71, 4, textureX, textureY); // Launcher barrel vent
		gunModel[40] = new ModelRendererTurbo(this, 76, 4, textureX, textureY); // Launcher barrel vent
		gunModel[41] = new ModelRendererTurbo(this, 81, 4, textureX, textureY); // Launcher muzzle ring
		gunModel[42] = new ModelRendererTurbo(this, 86, 4, textureX, textureY); // Launcher muzzle ring
		gunModel[43] = new ModelRendererTurbo(this, 91, 4, textureX, textureY); // Launcher muzzle ring
		gunModel[44] = new ModelRendererTurbo(this, 96, 4, textureX, textureY); // Launcher second barrel
		gunModel[45] = new ModelRendererTurbo(this, 101, 4, textureX, textureY); // Launcher second barrel
		gunModel[46] = new ModelRendererTurbo(this, 106, 4, textureX, textureY); // Launcher second barrel
		gunModel[47] = new ModelRendererTurbo(this, 111, 4, textureX, textureY); // Launcher barrel clamp
		gunModel[48] = new ModelRendererTurbo(this, 116, 4, textureX, textureY); // Launcher muzzle
		gunModel[49] = new ModelRendererTurbo(this, 121, 4, textureX, textureY); // Launcher muzzle
		gunModel[50] = new ModelRendererTurbo(this, 1, 7, textureX, textureY); // Launcher muzzle
		gunModel[51] = new ModelRendererTurbo(this, 6, 7, textureX, textureY); // Launcher muzzle
		gunModel[52] = new ModelRendererTurbo(this, 11, 7, textureX, textureY); // Launcher muzzle
		gunModel[53] = new ModelRendererTurbo(this, 16, 7, textureX, textureY); // Launcher muzzle
		gunModel[54] = new ModelRendererTurbo(this, 21, 7, textureX, textureY); // Launcher muzzle
		gunModel[55] = new ModelRendererTurbo(this, 26, 7, textureX, textureY); // Launcher muzzle
		gunModel[56] = new ModelRendererTurbo(this, 31, 7, textureX, textureY); // Launcher bore
		gunModel[57] = new ModelRendererTurbo(this, 36, 7, textureX, textureY); // Launcher bore
		gunModel[58] = new ModelRendererTurbo(this, 41, 7, textureX, textureY); // Launcher bore
		gunModel[59] = new ModelRendererTurbo(this, 46, 7, textureX, textureY); // Launcher second muzzle
		gunModel[60] = new ModelRendererTurbo(this, 51, 7, textureX, textureY); // Launcher second muzzle
		gunModel[61] = new ModelRendererTurbo(this, 56, 7, textureX, textureY); // Launcher second muzzle
		gunModel[62] = new ModelRendererTurbo(this, 61, 7, textureX, textureY); // Launcher second muzzle
		gunModel[63] = new ModelRendererTurbo(this, 66, 7, textureX, textureY); // Launcher second muzzle
		gunModel[64] = new ModelRendererTurbo(this, 71, 7, textureX, textureY); // Launcher second muzzle
		gunModel[65] = new ModelRendererTurbo(this, 76, 7, textureX, textureY); // Launcher second muzzle
		gunModel[66] = new ModelRendererTurbo(this, 81, 7, textureX, textureY); // Launcher second muzzle
		gunModel[67] = new ModelRendererTurbo(this, 86, 7, textureX, textureY); // Launcher second bore
		gunModel[68] = new ModelRendererTurbo(this, 91, 7, textureX, textureY); // Launcher second bore
		gunModel[69] = new ModelRendererTurbo(this, 96, 7, textureX, textureY); // Launcher second bore
		gunModel[70] = new ModelRendererTurbo(this, 101, 7, textureX, textureY); // Targeting eye housing
		gunModel[71] = new ModelRendererTurbo(this, 106, 7, textureX, textureY); // Targeting eye

		gunModel[0].addShapeBox(-2F, -3F, -2F, 1, 1, 1, 0F, -0.539F, -0.511F, -1.14F, 1.416F, -0.245F, -1.028F, 1.416F, -0.245F, 1.212F, -0.539F, -0.511F, 1.1F, -0.539F, 0.194F, -0.522F, 1.416F, 0.082F, -0.255F, 1.416F, 0.082F, 1.986F, -0.539F, 0.194F, 1.719F); // Launcher elbow
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(-2F, -2F, -2F, 1, 1, 1, 0F, -0.539F, -0.13F, -0.522F, 1.416F, -0.018F, -0.255F, 1.416F, -0.018F, 1.986F, -0.539F, -0.13F, 1.719F, -0.539F, 0.09F, -0.522F, 1.416F, 0.202F, -0.255F, 1.416F, 0.202F, 1.986F, -0.539F, 0.09F, 1.719F); // Launcher elbow
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(-2F, -1F, -2F, 1, 1, 1, 0F, -0.539F, -0.026F, -0.522F, 1.416F, -0.138F, -0.255F, 1.416F, -0.138F, 1.986F, -0.539F, -0.026F, 1.719F, -0.539F, -0.291F, -1.14F, 1.416F, -0.025F, -1.028F, 1.416F, -0.025F, 1.212F, -0.539F, -0.291F, 1.1F); // Launcher elbow
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(-1F, -4F, -3F, 1, 1, 1, 0F, -0.712F, -0.978F, -1.916F, 0.95F, -0.071F, -1.535F, 0.95F, -0.071F, 2.705F, -0.712F, -0.978F, 2.324F, -0.712F, 0.97F, -0.988F, 0.95F, 0.589F, -0.082F, 0.95F, 0.589F, 4.159F, -0.712F, 0.97F, 3.252F); // Launcher drum
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(-1F, -3F, -3F, 1, 1, 1, 0F, -0.712F, -0.906F, -0.988F, 0.95F, -0.525F, -0.082F, 0.95F, -0.525F, 4.159F, -0.712F, -0.906F, 3.252F, -0.712F, 1.314F, -0.988F, 0.95F, 1.695F, -0.082F, 0.95F, 1.695F, 4.159F, -0.712F, 1.314F, 3.252F); // Launcher drum
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(-1F, -1F, -3F, 1, 1, 1, 0F, -0.712F, -0.25F, -0.988F, 0.95F, -0.631F, -0.082F, 0.95F, -0.631F, 4.159F, -0.712F, -0.25F, 3.252F, -0.712F, 0.242F, -1.916F, 0.95F, 1.149F, -1.535F, 0.95F, 1.149F, 2.705F, -0.712F, 0.242F, 2.324F); // Launcher drum
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(0F, -5F, -4F, 1, 1, 1, 0F, -0.886F, -1.071F, -2.535F, 2.296F, -0.965F, -2.491F, 2.296F, -0.965F, 3.75F, -0.886F, -1.071F, 3.705F, -0.886F, 1.589F, -1.082F, 2.296F, 1.544F, -0.975F, 2.296F, 1.544F, 5.266F, -0.886F, 1.589F, 5.159F); // Launcher drum
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(0F, -3F, -4F, 1, 1, 1, 0F, -0.886F, -0.525F, -1.082F, 2.296F, -0.48F, -0.975F, 2.296F, -0.48F, 5.266F, -0.886F, -0.525F, 5.159F, -0.886F, 1.695F, -1.082F, 2.296F, 1.739F, -0.975F, 2.296F, 1.739F, 5.266F, -0.886F, 1.695F, 5.159F); // Launcher drum
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(0F, -1F, -4F, 1, 1, 1, 0F, -0.886F, -0.631F, -1.082F, 2.296F, -0.675F, -0.975F, 2.296F, -0.675F, 5.266F, -0.886F, -0.631F, 5.159F, -0.886F, 1.149F, -2.535F, 2.296F, 1.255F, -2.491F, 2.296F, 1.255F, 3.75F, -0.886F, 1.149F, 3.705F); // Launcher drum
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(3F, -5F, -4F, 1, 1, 1, 0F, -0.232F, -0.965F, -2.491F, 0.256F, -1.658F, -2.782F, 0.256F, -1.658F, 3.459F, -0.232F, -0.965F, 3.75F, -0.232F, 1.544F, -0.975F, 0.256F, 1.835F, -1.668F, 0.256F, 1.835F, 4.572F, -0.232F, 1.544F, 5.266F); // Launcher drum
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(3F, -3F, -4F, 1, 1, 1, 0F, -0.232F, -0.48F, -0.975F, 0.256F, -0.771F, -1.668F, 0.256F, -0.771F, 4.572F, -0.232F, -0.48F, 5.266F, -0.232F, 1.739F, -0.975F, 0.256F, 1.448F, -1.668F, 0.256F, 1.448F, 4.572F, -0.232F, 1.739F, 5.266F); // Launcher drum
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(3F, -1F, -4F, 1, 1, 1, 0F, -0.232F, -0.675F, -0.975F, 0.256F, -0.384F, -1.668F, 0.256F, -0.384F, 4.572F, -0.232F, -0.675F, 5.266F, -0.232F, 1.255F, -2.491F, 0.256F, 0.562F, -2.782F, 0.256F, 0.562F, 3.459F, -0.232F, 1.255F, 3.75F); // Launcher drum
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(0F, -5F, -2F, 1, 1, 1, 0F, -0.992F, -0.378F, -0.468F, 2.19F, -0.378F, -0.468F, 2.19F, -0.378F, 1.772F, -0.992F, -0.378F, 1.772F, -0.032F, 0.509F, -0.468F, 3.043F, 0.509F, -0.468F, 3.043F, 0.509F, 1.772F, -0.032F, 0.509F, 1.772F); // Launcher crest
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(1F, -5F, -2F, 1, 1, 1, 0F, -0.846F, -0.218F, -0.788F, 1.67F, -0.218F, -0.788F, 1.67F, -0.218F, 1.452F, -0.846F, -0.218F, 1.452F, -0.846F, 0.509F, -0.788F, 2.31F, 0.509F, -0.788F, 2.31F, 0.509F, 1.452F, -0.846F, 0.509F, 1.452F); // Launcher crest plate
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(3F, -4F, -2F, 1, 1, 1, 0F, -0.979F, -0.818F, -1.006F, 4.95F, -0.871F, -1.028F, 4.95F, -0.871F, 1.212F, -0.979F, -0.818F, 1.235F, -0.979F, 0.686F, -0.202F, 4.95F, 0.709F, -0.255F, 4.95F, 0.709F, 1.986F, -0.979F, 0.686F, 2.039F); // Launcher barrel
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(3F, -3F, -2F, 1, 1, 1, 0F, -0.979F, -0.622F, -0.202F, 4.95F, -0.645F, -0.255F, 4.95F, -0.645F, 1.986F, -0.979F, -0.622F, 2.039F, -0.979F, 0.851F, -0.202F, 4.95F, 0.829F, -0.255F, 4.95F, 0.829F, 1.986F, -0.979F, 0.851F, 2.039F); // Launcher barrel
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(3F, -2F, -2F, 1, 1, 1, 0F, -0.979F, -0.787F, -0.202F, 4.95F, -0.765F, -0.255F, 4.95F, -0.765F, 1.986F, -0.979F, -0.787F, 2.039F, -0.979F, 0.655F, -1.006F, 4.95F, 0.602F, -1.028F, 4.95F, 0.602F, 1.212F, -0.979F, 0.655F, 1.235F); // Launcher barrel
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(4F, -4F, -1F, 1, 1, 1, 0F, -0.779F, -0.786F, -0.93F, 0.291F, -0.786F, -0.93F, 0.291F, -0.786F, 0.228F, -0.779F, -0.786F, 0.228F, -0.779F, 0.149F, -0.93F, 0.291F, 0.149F, -0.93F, 0.291F, 0.149F, 0.228F, -0.779F, 0.149F, 0.228F); // Launcher barrel vent
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(4F, -4F, -1F, 1, 1, 1, 0F, -0.779F, -0.786F, -0.268F, 0.291F, -0.786F, -0.268F, 0.291F, -0.786F, -0.433F, -0.779F, -0.786F, -0.433F, -0.779F, 0.149F, -0.268F, 0.291F, 0.149F, -0.268F, 0.291F, 0.149F, -0.433F, -0.779F, 0.149F, -0.433F); // Launcher barrel vent
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(4F, -3F, 0F, 1, 1, 1, 0F, -0.779F, -0.725F, -0.762F, 0.291F, -0.725F, -0.762F, 0.291F, -0.725F, 0.071F, -0.779F, -0.725F, 0.071F, -0.779F, 0.023F, -0.762F, 0.291F, 0.023F, -0.762F, 0.291F, 0.023F, 0.071F, -0.779F, 0.023F, 0.071F); // Launcher barrel vent
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(4F, -3F, -2F, 1, 1, 1, 0F, -0.779F, -0.725F, -0.17F, 0.291F, -0.725F, -0.17F, 0.291F, -0.725F, -0.521F, -0.779F, -0.725F, -0.521F, -0.779F, 0.023F, -0.17F, 0.291F, 0.023F, -0.17F, 0.291F, 0.023F, -0.521F, -0.779F, 0.023F, -0.521F); // Launcher barrel vent
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(4F, -2F, 0F, 1, 1, 1, 0F, -0.779F, -0.311F, -0.762F, 0.291F, -0.311F, -0.762F, 0.291F, -0.311F, 0.071F, -0.779F, -0.311F, 0.071F, -0.779F, -0.39F, -0.762F, 0.291F, -0.39F, -0.762F, 0.291F, -0.39F, 0.071F, -0.779F, -0.39F, 0.071F); // Launcher barrel vent
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(4F, -2F, -2F, 1, 1, 1, 0F, -0.779F, -0.311F, -0.17F, 0.291F, -0.311F, -0.17F, 0.291F, -0.311F, -0.521F, -0.779F, -0.311F, -0.521F, -0.779F, -0.39F, -0.17F, 0.291F, -0.39F, -0.17F, 0.291F, -0.39F, -0.521F, -0.779F, -0.39F, -0.521F); // Launcher barrel vent
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(5F, -4F, -1F, 1, 1, 1, 0F, -0.686F, -0.786F, -0.716F, 0.198F, -0.786F, -0.716F, 0.198F, -0.786F, 0.015F, -0.686F, -0.786F, 0.015F, -0.686F, 0.149F, -0.716F, 0.198F, 0.149F, -0.716F, 0.198F, 0.149F, 0.015F, -0.686F, 0.149F, 0.015F); // Launcher barrel vent
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(5F, -4F, -1F, 1, 1, 1, 0F, -0.686F, -0.786F, -0.055F, 0.198F, -0.786F, -0.055F, 0.198F, -0.786F, -0.646F, -0.686F, -0.786F, -0.646F, -0.686F, 0.149F, -0.055F, 0.198F, 0.149F, -0.055F, 0.198F, 0.149F, -0.646F, -0.686F, 0.149F, -0.646F); // Launcher barrel vent
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(5F, -3F, 0F, 1, 1, 1, 0F, -0.686F, -0.885F, -0.762F, 0.198F, -0.885F, -0.762F, 0.198F, -0.885F, 0.071F, -0.686F, -0.885F, 0.071F, -0.686F, 0.183F, -0.762F, 0.198F, 0.183F, -0.762F, 0.198F, 0.183F, 0.071F, -0.686F, 0.183F, 0.071F); // Launcher barrel vent
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(5F, -3F, -2F, 1, 1, 1, 0F, -0.686F, -0.885F, -0.17F, 0.198F, -0.885F, -0.17F, 0.198F, -0.885F, -0.521F, -0.686F, -0.885F, -0.521F, -0.686F, 0.183F, -0.17F, 0.198F, 0.183F, -0.17F, 0.198F, 0.183F, -0.521F, -0.686F, 0.183F, -0.521F); // Launcher barrel vent
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(5F, -2F, 0F, 1, 1, 1, 0F, -0.686F, -0.471F, -0.762F, 0.198F, -0.471F, -0.762F, 0.198F, -0.471F, 0.071F, -0.686F, -0.471F, 0.071F, -0.686F, -0.23F, -0.762F, 0.198F, -0.23F, -0.762F, 0.198F, -0.23F, 0.071F, -0.686F, -0.23F, 0.071F); // Launcher barrel vent
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(5F, -2F, -2F, 1, 1, 1, 0F, -0.686F, -0.471F, -0.17F, 0.198F, -0.471F, -0.17F, 0.198F, -0.471F, -0.521F, -0.686F, -0.471F, -0.521F, -0.686F, -0.23F, -0.17F, 0.198F, -0.23F, -0.17F, 0.198F, -0.23F, -0.521F, -0.686F, -0.23F, -0.521F); // Launcher barrel vent
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.592F, -0.786F, -0.93F, 0.104F, -0.786F, -0.93F, 0.104F, -0.786F, 0.228F, -0.592F, -0.786F, 0.228F, -0.592F, 0.149F, -0.93F, 0.104F, 0.149F, -0.93F, 0.104F, 0.149F, 0.228F, -0.592F, 0.149F, 0.228F); // Launcher barrel vent
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.592F, -0.786F, -0.268F, 0.104F, -0.786F, -0.268F, 0.104F, -0.786F, -0.433F, -0.592F, -0.786F, -0.433F, -0.592F, 0.149F, -0.268F, 0.104F, 0.149F, -0.268F, 0.104F, 0.149F, -0.433F, -0.592F, 0.149F, -0.433F); // Launcher barrel vent
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(6F, -3F, 0F, 1, 1, 1, 0F, -0.592F, -0.725F, -0.762F, 0.104F, -0.725F, -0.762F, 0.104F, -0.725F, 0.071F, -0.592F, -0.725F, 0.071F, -0.592F, 0.023F, -0.762F, 0.104F, 0.023F, -0.762F, 0.104F, 0.023F, 0.071F, -0.592F, 0.023F, 0.071F); // Launcher barrel vent
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(6F, -3F, -2F, 1, 1, 1, 0F, -0.592F, -0.725F, -0.17F, 0.104F, -0.725F, -0.17F, 0.104F, -0.725F, -0.521F, -0.592F, -0.725F, -0.521F, -0.592F, 0.023F, -0.17F, 0.104F, 0.023F, -0.17F, 0.104F, 0.023F, -0.521F, -0.592F, 0.023F, -0.521F); // Launcher barrel vent
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(6F, -2F, 0F, 1, 1, 1, 0F, -0.592F, -0.311F, -0.762F, 0.104F, -0.311F, -0.762F, 0.104F, -0.311F, 0.071F, -0.592F, -0.311F, 0.071F, -0.592F, -0.39F, -0.762F, 0.104F, -0.39F, -0.762F, 0.104F, -0.39F, 0.071F, -0.592F, -0.39F, 0.071F); // Launcher barrel vent
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(6F, -2F, -2F, 1, 1, 1, 0F, -0.592F, -0.311F, -0.17F, 0.104F, -0.311F, -0.17F, 0.104F, -0.311F, -0.521F, -0.592F, -0.311F, -0.521F, -0.592F, -0.39F, -0.17F, 0.104F, -0.39F, -0.17F, 0.104F, -0.39F, -0.521F, -0.592F, -0.39F, -0.521F); // Launcher barrel vent
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(7F, -4F, -1F, 1, 1, 1, 0F, -0.499F, -0.786F, -0.716F, 0.011F, -0.786F, -0.716F, 0.011F, -0.786F, 0.015F, -0.499F, -0.786F, 0.015F, -0.499F, 0.149F, -0.716F, 0.011F, 0.149F, -0.716F, 0.011F, 0.149F, 0.015F, -0.499F, 0.149F, 0.015F); // Launcher barrel vent
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(7F, -4F, -1F, 1, 1, 1, 0F, -0.499F, -0.786F, -0.055F, 0.011F, -0.786F, -0.055F, 0.011F, -0.786F, -0.646F, -0.499F, -0.786F, -0.646F, -0.499F, 0.149F, -0.055F, 0.011F, 0.149F, -0.055F, 0.011F, 0.149F, -0.646F, -0.499F, 0.149F, -0.646F); // Launcher barrel vent
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(7F, -3F, 0F, 1, 1, 1, 0F, -0.499F, -0.885F, -0.762F, 0.011F, -0.885F, -0.762F, 0.011F, -0.885F, 0.071F, -0.499F, -0.885F, 0.071F, -0.499F, 0.183F, -0.762F, 0.011F, 0.183F, -0.762F, 0.011F, 0.183F, 0.071F, -0.499F, 0.183F, 0.071F); // Launcher barrel vent
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(7F, -3F, -2F, 1, 1, 1, 0F, -0.499F, -0.885F, -0.17F, 0.011F, -0.885F, -0.17F, 0.011F, -0.885F, -0.521F, -0.499F, -0.885F, -0.521F, -0.499F, 0.183F, -0.17F, 0.011F, 0.183F, -0.17F, 0.011F, 0.183F, -0.521F, -0.499F, 0.183F, -0.521F); // Launcher barrel vent
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(7F, -2F, 0F, 1, 1, 1, 0F, -0.499F, -0.471F, -0.762F, 0.011F, -0.471F, -0.762F, 0.011F, -0.471F, 0.071F, -0.499F, -0.471F, 0.071F, -0.499F, -0.23F, -0.762F, 0.011F, -0.23F, -0.762F, 0.011F, -0.23F, 0.071F, -0.499F, -0.23F, 0.071F); // Launcher barrel vent
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(7F, -2F, -2F, 1, 1, 1, 0F, -0.499F, -0.471F, -0.17F, 0.011F, -0.471F, -0.17F, 0.011F, -0.471F, -0.521F, -0.499F, -0.471F, -0.521F, -0.499F, -0.23F, -0.17F, 0.011F, -0.23F, -0.17F, 0.011F, -0.23F, -0.521F, -0.499F, -0.23F, -0.521F); // Launcher barrel vent
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(8F, -4F, -2F, 1, 1, 1, 0F, -0.672F, -0.711F, -0.961F, 0.163F, -0.711F, -0.961F, 0.163F, -0.711F, 1.279F, -0.672F, -0.711F, 1.279F, -0.672F, 0.641F, -0.095F, 0.163F, 0.641F, -0.095F, 0.163F, 0.641F, 2.146F, -0.672F, 0.641F, 2.146F); // Launcher muzzle ring
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(8F, -3F, -2F, 1, 1, 1, 0F, -0.672F, -0.577F, -0.095F, 0.163F, -0.577F, -0.095F, 0.163F, -0.577F, 2.146F, -0.672F, -0.577F, 2.146F, -0.672F, 0.896F, -0.095F, 0.163F, 0.896F, -0.095F, 0.163F, 0.896F, 2.146F, -0.672F, 0.896F, 2.146F); // Launcher muzzle ring
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(8F, -2F, -2F, 1, 1, 1, 0F, -0.672F, -0.832F, -0.095F, 0.163F, -0.832F, -0.095F, 0.163F, -0.832F, 2.146F, -0.672F, -0.832F, 2.146F, -0.672F, 0.762F, -0.961F, 0.163F, 0.762F, -0.961F, 0.163F, 0.762F, 1.279F, -0.672F, 0.762F, 1.279F); // Launcher muzzle ring
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		gunModel[44].addShapeBox(3F, -1F, -1F, 1, 1, 1, 0F, -0.446F, -0.911F, -0.364F, 5.27F, -0.965F, -0.387F, 5.27F, -0.965F, -0.146F, -0.446F, -0.911F, -0.124F, -0.446F, 0.285F, -0.055F, 5.27F, 0.307F, -0.108F, 5.27F, 0.307F, 0.132F, -0.446F, 0.285F, 0.186F); // Launcher second barrel
		gunModel[44].setRotationPoint(0F, 0F, 0F);

		gunModel[45].addShapeBox(3F, 0F, -1F, 1, 1, 1, 0F, -0.446F, -0.221F, -0.055F, 5.27F, -0.243F, -0.108F, 5.27F, -0.243F, 0.132F, -0.446F, -0.221F, 0.186F, -0.446F, -0.267F, -0.055F, 5.27F, -0.29F, -0.108F, 5.27F, -0.29F, 0.132F, -0.446F, -0.267F, 0.186F); // Launcher second barrel
		gunModel[45].setRotationPoint(0F, 0F, 0F);

		gunModel[46].addShapeBox(3F, 0F, -1F, 1, 1, 1, 0F, -0.446F, -0.669F, -0.055F, 5.27F, -0.646F, -0.108F, 5.27F, -0.646F, 0.132F, -0.446F, -0.669F, 0.186F, -0.446F, 0.042F, -0.364F, 5.27F, -0.011F, -0.387F, 5.27F, -0.011F, -0.146F, -0.446F, 0.042F, -0.124F); // Launcher second barrel
		gunModel[46].setRotationPoint(0F, 0F, 0F);

		gunModel[47].addShapeBox(7F, -1F, -1F, 1, 1, 1, 0F, -0.712F, -0.325F, -0.268F, 0.31F, -0.325F, -0.268F, 0.31F, -0.325F, -0.028F, -0.712F, -0.325F, -0.028F, -0.712F, 0.242F, -0.268F, 0.31F, 0.242F, -0.268F, 0.31F, 0.242F, -0.028F, -0.712F, 0.242F, -0.028F); // Launcher barrel clamp
		gunModel[47].setRotationPoint(0F, 0F, 0F);

		gunModel[48].addShapeBox(9F, -4F, -2F, 1, 1, 1, 0F, -0.131F, -0.551F, -0.912F, 0.976F, -0.711F, -0.98F, 0.976F, -0.711F, 1.261F, -0.131F, -0.551F, 1.328F, -0.131F, 0.085F, -1.136F, 0.976F, 0.149F, -1.163F, 0.976F, 0.149F, 1.077F, -0.131F, 0.085F, 1.104F); // Launcher muzzle
		gunModel[48].setRotationPoint(0F, 0F, 0F);

		gunModel[49].addShapeBox(9F, -4F, -3F, 1, 1, 1, 0F, -0.131F, -1.529F, -0.935F, 0.976F, -1.596F, -1.095F, 0.976F, -0.711F, 0.98F, -0.131F, -0.551F, 0.912F, -0.131F, 0.753F, -1.468F, 0.976F, 0.78F, -1.532F, 0.976F, 0.149F, 1.163F, -0.131F, 0.085F, 1.136F); // Launcher muzzle
		gunModel[49].setRotationPoint(0F, 0F, 0F);

		gunModel[50].addShapeBox(9F, -3F, -3F, 1, 1, 1, 0F, -0.131F, -1.944F, -0.935F, 0.976F, -1.877F, -1.095F, 0.976F, -0.596F, 0.095F, -0.131F, -0.529F, -0.065F, -0.131F, 0.72F, -1.468F, 0.976F, 0.693F, -1.532F, 0.976F, -0.22F, 0.532F, -0.131F, -0.247F, 0.468F); // Launcher muzzle
		gunModel[50].setRotationPoint(0F, 0F, 0F);

		gunModel[51].addShapeBox(9F, -2F, -3F, 1, 1, 1, 0F, -0.131F, -1.922F, -1.912F, 0.976F, -1.762F, -1.98F, 0.976F, -0.877F, 0.095F, -0.131F, -0.944F, -0.065F, -0.131F, 0.389F, -2.136F, 0.976F, 0.325F, -2.163F, 0.976F, -0.307F, 0.532F, -0.131F, -0.28F, 0.468F); // Launcher muzzle
		gunModel[51].setRotationPoint(0F, 0F, 0F);

		gunModel[52].addShapeBox(9F, -1F, -2F, 1, 1, 1, 0F, -0.131F, -0.922F, -2.328F, 0.976F, -0.762F, -2.261F, 0.976F, -0.762F, -0.02F, -0.131F, -0.922F, -0.088F, -0.131F, -0.611F, -2.104F, 0.976F, -0.675F, -2.077F, 0.976F, -0.675F, 0.163F, -0.131F, -0.611F, 0.136F); // Launcher muzzle
		gunModel[52].setRotationPoint(0F, 0F, 0F);

		gunModel[53].addShapeBox(9F, -2F, 0F, 1, 1, 1, 0F, -0.131F, -0.944F, -1.306F, 0.976F, -0.877F, -1.146F, 0.976F, -1.762F, -0.739F, -0.131F, -1.922F, -0.672F, -0.131F, -0.28F, -0.772F, 0.976F, -0.307F, -0.708F, 0.976F, 0.325F, -0.923F, -0.131F, 0.389F, -0.896F); // Launcher muzzle
		gunModel[53].setRotationPoint(0F, 0F, 0F);

		gunModel[54].addShapeBox(9F, -3F, 0F, 1, 1, 1, 0F, -0.131F, -0.529F, -1.306F, 0.976F, -0.596F, -1.146F, 0.976F, -1.877F, 0.146F, -0.131F, -1.944F, 0.306F, -0.131F, -0.247F, -0.772F, 0.976F, -0.22F, -0.708F, 0.976F, 0.693F, -0.292F, -0.131F, 0.72F, -0.228F); // Launcher muzzle
		gunModel[54].setRotationPoint(0F, 0F, 0F);

		gunModel[55].addShapeBox(9F, -4F, 0F, 1, 1, 1, 0F, -0.131F, -0.551F, -0.328F, 0.976F, -0.711F, -0.261F, 0.976F, -1.596F, 0.146F, -0.131F, -1.529F, 0.306F, -0.131F, 0.085F, -0.104F, 0.976F, 0.149F, -0.077F, 0.976F, 0.78F, -0.292F, -0.131F, 0.753F, -0.228F); // Launcher muzzle
		gunModel[55].setRotationPoint(0F, 0F, 0F);

		gunModel[56].addShapeBox(9F, -4F, -2F, 1, 1, 1, 0F, -0.078F, -0.957F, -1.083F, -0.656F, -0.957F, -1.083F, -0.656F, -0.957F, 1.158F, -0.078F, -0.957F, 1.158F, -0.078F, 0.699F, -0.34F, -0.656F, 0.699F, -0.34F, -0.656F, 0.699F, 1.9F, -0.078F, 0.699F, 1.9F); // Launcher bore
		gunModel[56].setRotationPoint(0F, 0F, 0F);

		gunModel[57].addShapeBox(9F, -3F, -2F, 1, 1, 1, 0F, -0.078F, -0.699F, -0.34F, -0.656F, -0.699F, -0.34F, -0.656F, -0.699F, 1.9F, -0.078F, -0.699F, 1.9F, -0.078F, 0.774F, -0.34F, -0.656F, 0.774F, -0.34F, -0.656F, 0.774F, 1.9F, -0.078F, 0.774F, 1.9F); // Launcher bore
		gunModel[57].setRotationPoint(0F, 0F, 0F);

		gunModel[58].addShapeBox(9F, -2F, -2F, 1, 1, 1, 0F, -0.078F, -0.774F, -0.34F, -0.656F, -0.774F, -0.34F, -0.656F, -0.774F, 1.9F, -0.078F, -0.774F, 1.9F, -0.078F, 0.517F, -1.083F, -0.656F, 0.517F, -1.083F, -0.656F, 0.517F, 1.158F, -0.078F, 0.517F, 1.158F); // Launcher bore
		gunModel[58].setRotationPoint(0F, 0F, 0F);

		gunModel[59].addShapeBox(9F, -1F, -1F, 1, 1, 1, 0F, -0.238F, -0.826F, -0.347F, 0.23F, -0.89F, -0.374F, 0.23F, -0.89F, -0.133F, -0.238F, -0.826F, -0.106F, -0.238F, 0.093F, -0.459F, 0.23F, 0.114F, -0.468F, 0.23F, 0.114F, -0.227F, -0.238F, 0.093F, -0.218F); // Launcher second muzzle
		gunModel[59].setRotationPoint(0F, 0F, 0F);

		gunModel[60].addShapeBox(9F, -1F, -2F, 1, 1, 1, 0F, -0.238F, -1.203F, -0.97F, 0.23F, -1.23F, -1.034F, 0.23F, -0.89F, 0.374F, -0.238F, -0.826F, 0.347F, -0.238F, 0.315F, -1.236F, 0.23F, 0.324F, -1.258F, 0.23F, 0.114F, 0.468F, -0.238F, 0.093F, 0.459F); // Launcher second muzzle
		gunModel[60].setRotationPoint(0F, 0F, 0F);

		gunModel[61].addShapeBox(9F, 0F, -2F, 1, 1, 1, 0F, -0.238F, -0.75F, -0.97F, 0.23F, -0.723F, -1.034F, 0.23F, -0.23F, 0.034F, -0.238F, -0.203F, -0.03F, -0.238F, -0.362F, -1.236F, 0.23F, -0.371F, -1.258F, 0.23F, -0.676F, 0.258F, -0.238F, -0.685F, 0.236F); // Launcher second muzzle
		gunModel[61].setRotationPoint(0F, 0F, 0F);

		gunModel[62].addShapeBox(9F, 0F, -2F, 1, 1, 1, 0F, -0.238F, -1.127F, -1.347F, 0.23F, -1.063F, -1.374F, 0.23F, -0.723F, 0.034F, -0.238F, -0.75F, -0.03F, -0.238F, -0.139F, -1.459F, 0.23F, -0.161F, -1.468F, 0.23F, -0.371F, 0.258F, -0.238F, -0.362F, 0.236F); // Launcher second muzzle
		gunModel[62].setRotationPoint(0F, 0F, 0F);

		gunModel[63].addShapeBox(9F, 0F, -1F, 1, 1, 1, 0F, -0.238F, -1.127F, -0.894F, 0.23F, -1.063F, -0.867F, 0.23F, -1.063F, -0.626F, -0.238F, -1.127F, -0.653F, -0.238F, -0.139F, -0.782F, 0.23F, -0.161F, -0.773F, 0.23F, -0.161F, -0.532F, -0.238F, -0.139F, -0.541F); // Launcher second muzzle
		gunModel[63].setRotationPoint(0F, 0F, 0F);

		gunModel[64].addShapeBox(9F, 0F, -1F, 1, 1, 1, 0F, -0.238F, -0.75F, -1.271F, 0.23F, -0.723F, -1.207F, 0.23F, -1.063F, -0.133F, -0.238F, -1.127F, -0.106F, -0.238F, -0.362F, -1.004F, 0.23F, -0.371F, -0.983F, 0.23F, -0.161F, -0.227F, -0.238F, -0.139F, -0.218F); // Launcher second muzzle
		gunModel[64].setRotationPoint(0F, 0F, 0F);

		gunModel[65].addShapeBox(9F, 0F, -1F, 1, 1, 1, 0F, -0.238F, -0.203F, -1.271F, 0.23F, -0.23F, -1.207F, 0.23F, -0.723F, 0.207F, -0.238F, -0.75F, 0.271F, -0.238F, -0.685F, -1.004F, 0.23F, -0.676F, -0.983F, 0.23F, -0.371F, -0.017F, -0.238F, -0.362F, 0.004F); // Launcher second muzzle
		gunModel[65].setRotationPoint(0F, 0F, 0F);

		gunModel[66].addShapeBox(9F, -1F, -1F, 1, 1, 1, 0F, -0.238F, -0.826F, -0.894F, 0.23F, -0.89F, -0.867F, 0.23F, -1.23F, 0.207F, -0.238F, -1.203F, 0.271F, -0.238F, 0.093F, -0.782F, 0.23F, 0.114F, -0.773F, 0.23F, 0.324F, -0.017F, -0.238F, 0.315F, 0.004F); // Launcher second muzzle
		gunModel[66].setRotationPoint(0F, 0F, 0F);

		gunModel[67].addShapeBox(9F, -1F, -1F, 1, 1, 1, 0F, -0.184F, -0.997F, -0.419F, -0.602F, -0.997F, -0.419F, -0.602F, -0.997F, -0.178F, -0.184F, -0.997F, -0.178F, -0.184F, 0.275F, -0.14F, -0.602F, 0.275F, -0.14F, -0.602F, 0.275F, 0.1F, -0.184F, 0.275F, 0.1F); // Launcher second bore
		gunModel[67].setRotationPoint(0F, 0F, 0F);

		gunModel[68].addShapeBox(9F, 0F, -1F, 1, 1, 1, 0F, -0.184F, -0.275F, -0.14F, -0.602F, -0.275F, -0.14F, -0.602F, -0.275F, 0.1F, -0.184F, -0.275F, 0.1F, -0.184F, -0.322F, -0.14F, -0.602F, -0.322F, -0.14F, -0.602F, -0.322F, 0.1F, -0.184F, -0.322F, 0.1F); // Launcher second bore
		gunModel[68].setRotationPoint(0F, 0F, 0F);

		gunModel[69].addShapeBox(9F, 0F, -1F, 1, 1, 1, 0F, -0.184F, -0.678F, -0.14F, -0.602F, -0.678F, -0.14F, -0.602F, -0.678F, 0.1F, -0.184F, -0.678F, 0.1F, -0.184F, -0.043F, -0.419F, -0.602F, -0.043F, -0.419F, -0.602F, -0.043F, -0.178F, -0.184F, -0.043F, -0.178F); // Launcher second bore
		gunModel[69].setRotationPoint(0F, 0F, 0F);

		gunModel[70].addShapeBox(2F, -6F, -1F, 1, 1, 1, 0F, -0.838F, -0.749F, -0.14F, 0.798F, -0.749F, -0.14F, 0.798F, -0.749F, 0.1F, -0.838F, -0.749F, 0.1F, -0.838F, 0.517F, -0.14F, 0.798F, 0.517F, -0.14F, 0.798F, 0.517F, 0.1F, -0.838F, 0.517F, 0.1F); // Targeting eye housing
		gunModel[70].setRotationPoint(0F, 0F, 0F);

		gunModel[71].addShapeBox(3F, -6F, -1F, 1, 1, 1, 0F, -0.744F, -0.898F, -0.386F, -0.117F, -0.898F, -0.386F, -0.117F, -0.898F, -0.145F, -0.744F, -0.898F, -0.145F, -0.744F, 0.357F, -0.386F, -0.117F, 0.357F, -0.386F, -0.117F, 0.357F, -0.145F, -0.744F, 0.357F, -0.145F); // Targeting eye
		gunModel[71].setRotationPoint(0F, 0F, 0F);

		ammoModel = new ModelRendererTurbo[12];
		ammoModel[0] = new ModelRendererTurbo(this, 111, 7, textureX, textureY); // Rocket body
		ammoModel[1] = new ModelRendererTurbo(this, 116, 7, textureX, textureY); // Rocket body
		ammoModel[2] = new ModelRendererTurbo(this, 121, 7, textureX, textureY); // Rocket body
		ammoModel[3] = new ModelRendererTurbo(this, 1, 10, textureX, textureY); // Rocket band
		ammoModel[4] = new ModelRendererTurbo(this, 6, 10, textureX, textureY); // Rocket band
		ammoModel[5] = new ModelRendererTurbo(this, 11, 10, textureX, textureY); // Rocket band
		ammoModel[6] = new ModelRendererTurbo(this, 16, 10, textureX, textureY); // Rocket nose
		ammoModel[7] = new ModelRendererTurbo(this, 21, 10, textureX, textureY); // Rocket nose
		ammoModel[8] = new ModelRendererTurbo(this, 26, 10, textureX, textureY); // Rocket nose
		ammoModel[9] = new ModelRendererTurbo(this, 31, 10, textureX, textureY); // Rocket seeker
		ammoModel[10] = new ModelRendererTurbo(this, 36, 10, textureX, textureY); // Rocket seeker
		ammoModel[11] = new ModelRendererTurbo(this, 41, 10, textureX, textureY); // Rocket seeker

		ammoModel[0].addShapeBox(8F, -3F, -2F, 1, 1, 1, 0F, -0.171F, -0.319F, -1.235F, 1.624F, -0.319F, -1.235F, 1.624F, -0.319F, 1.006F, -0.171F, -0.319F, 1.006F, -0.171F, -0.149F, -0.703F, 1.624F, -0.149F, -0.703F, 1.624F, -0.149F, 1.538F, -0.171F, -0.149F, 1.538F); // Rocket body
		ammoModel[0].setRotationPoint(0F, 0F, 0F);

		ammoModel[1].addShapeBox(8F, -3F, -2F, 1, 1, 1, 0F, -0.171F, -0.851F, -0.703F, 1.624F, -0.851F, -0.703F, 1.624F, -0.851F, 1.538F, -0.171F, -0.851F, 1.538F, -0.171F, 0.622F, -0.703F, 1.624F, 0.622F, -0.703F, 1.624F, 0.622F, 1.538F, -0.171F, 0.622F, 1.538F); // Rocket body
		ammoModel[1].setRotationPoint(0F, 0F, 0F);

		ammoModel[2].addShapeBox(8F, -2F, -2F, 1, 1, 1, 0F, -0.171F, -0.622F, -0.703F, 1.624F, -0.622F, -0.703F, 1.624F, -0.622F, 1.538F, -0.171F, -0.622F, 1.538F, -0.171F, 0.154F, -1.235F, 1.624F, 0.154F, -1.235F, 1.624F, 0.154F, 1.006F, -0.171F, 0.154F, 1.006F); // Rocket body
		ammoModel[2].setRotationPoint(0F, 0F, 0F);

		ammoModel[3].addShapeBox(10F, -3F, -2F, 1, 1, 1, 0F, -0.624F, -0.277F, -1.217F, -0.109F, -0.277F, -1.217F, -0.109F, -0.277F, 1.023F, -0.624F, -0.277F, 1.023F, -0.624F, -0.167F, -0.66F, -0.109F, -0.167F, -0.66F, -0.109F, -0.167F, 1.58F, -0.624F, -0.167F, 1.58F); // Rocket band
		ammoModel[3].setRotationPoint(0F, 0F, 0F);

		ammoModel[4].addShapeBox(10F, -3F, -2F, 1, 1, 1, 0F, -0.624F, -0.833F, -0.66F, -0.109F, -0.833F, -0.66F, -0.109F, -0.833F, 1.58F, -0.624F, -0.833F, 1.58F, -0.624F, 0.64F, -0.66F, -0.109F, 0.64F, -0.66F, -0.109F, 0.64F, 1.58F, -0.624F, 0.64F, 1.58F); // Rocket band
		ammoModel[4].setRotationPoint(0F, 0F, 0F);

		ammoModel[5].addShapeBox(10F, -2F, -2F, 1, 1, 1, 0F, -0.624F, -0.64F, -0.66F, -0.109F, -0.64F, -0.66F, -0.109F, -0.64F, 1.58F, -0.624F, -0.64F, 1.58F, -0.624F, 0.197F, -1.217F, -0.109F, 0.197F, -1.217F, -0.109F, 0.197F, 1.023F, -0.624F, 0.197F, 1.023F); // Rocket band
		ammoModel[5].setRotationPoint(0F, 0F, 0F);

		ammoModel[6].addShapeBox(10F, -3F, -2F, 1, 1, 1, 0F, -0.891F, -0.319F, -1.235F, 0.638F, -0.81F, -1.441F, 0.638F, -0.81F, 0.799F, -0.891F, -0.319F, 1.006F, -0.891F, -0.149F, -0.703F, 0.638F, 0.057F, -1.194F, 0.638F, 0.057F, 1.047F, -0.891F, -0.149F, 1.538F); // Rocket nose
		ammoModel[6].setRotationPoint(0F, 0F, 0F);

		ammoModel[7].addShapeBox(10F, -3F, -2F, 1, 1, 1, 0F, -0.891F, -0.851F, -0.703F, 0.638F, -1.057F, -1.194F, 0.638F, -1.057F, 1.047F, -0.891F, -0.851F, 1.538F, -0.891F, 0.622F, -0.703F, 0.638F, 0.416F, -1.194F, 0.638F, 0.416F, 1.047F, -0.891F, 0.622F, 1.538F); // Rocket nose
		ammoModel[7].setRotationPoint(0F, 0F, 0F);

		ammoModel[8].addShapeBox(10F, -2F, -2F, 1, 1, 1, 0F, -0.891F, -0.622F, -0.703F, 0.638F, -0.416F, -1.194F, 0.638F, -0.416F, 1.047F, -0.891F, -0.622F, 1.538F, -0.891F, 0.154F, -1.235F, 0.638F, -0.337F, -1.441F, 0.638F, -0.337F, 0.799F, -0.891F, 0.154F, 1.006F); // Rocket nose
		ammoModel[8].setRotationPoint(0F, 0F, 0F);

		ammoModel[9].addShapeBox(11F, -3F, -1F, 1, 1, 1, 0F, -0.638F, -0.81F, -0.441F, -0.149F, -1.023F, -0.531F, -0.149F, -1.023F, -0.29F, -0.638F, -0.81F, -0.201F, -0.638F, 0.057F, -0.194F, -0.149F, 0.147F, -0.407F, -0.149F, 0.147F, -0.166F, -0.638F, 0.057F, 0.047F); // Rocket seeker
		ammoModel[9].setRotationPoint(0F, 0F, 0F);

		ammoModel[10].addShapeBox(11F, -2F, -1F, 1, 1, 1, 0F, -0.638F, -0.057F, -0.194F, -0.149F, -0.147F, -0.407F, -0.149F, -0.147F, -0.166F, -0.638F, -0.057F, 0.047F, -0.638F, -0.584F, -0.194F, -0.149F, -0.674F, -0.407F, -0.149F, -0.674F, -0.166F, -0.638F, -0.584F, 0.047F); // Rocket seeker
		ammoModel[10].setRotationPoint(0F, 0F, 0F);

		ammoModel[11].addShapeBox(11F, -2F, -1F, 1, 1, 1, 0F, -0.638F, -0.416F, -0.194F, -0.149F, -0.326F, -0.407F, -0.149F, -0.326F, -0.166F, -0.638F, -0.416F, 0.047F, -0.638F, -0.337F, -0.441F, -0.149F, -0.55F, -0.531F, -0.149F, -0.55F, -0.29F, -0.638F, -0.337F, -0.201F); // Rocket seeker
		ammoModel[11].setRotationPoint(0F, 0F, 0F);

		animationType = EnumAnimationType.END_LOADED;
		endLoadedAmmoDistance = 0.6F;

		hasFlash = true;
		muzzleFlashPoint = new Vector3f(11.051F /16F, 1.763F /16F, 0.38F /16F);
		thirdPersonOffset = new Vector3f(-5.313F /16F, -2.079F /16F, -0.422F /16F);
		aimOffset = new Vector3f(-4F, 0.4F, -0.38F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
