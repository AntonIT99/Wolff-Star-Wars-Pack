// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SuperBattleDroidHA

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelSuperBattleDroidHA extends ModelSuperBattleDroid //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelSuperBattleDroidHA() //Same as Filename
	{
		rightForearmModel = new ModelRendererTurbo[16];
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

		leftForearmModel = new ModelRendererTurbo[60];
		leftForearmModel[0] = new ModelRendererTurbo(this, 26, 40, textureX, textureY); // Launcher elbow
		leftForearmModel[1] = new ModelRendererTurbo(this, 31, 40, textureX, textureY); // Launcher elbow
		leftForearmModel[2] = new ModelRendererTurbo(this, 36, 40, textureX, textureY); // Launcher elbow
		leftForearmModel[3] = new ModelRendererTurbo(this, 41, 40, textureX, textureY); // Launcher drum
		leftForearmModel[4] = new ModelRendererTurbo(this, 46, 40, textureX, textureY); // Launcher drum
		leftForearmModel[5] = new ModelRendererTurbo(this, 51, 40, textureX, textureY); // Launcher drum
		leftForearmModel[6] = new ModelRendererTurbo(this, 56, 40, textureX, textureY); // Launcher drum
		leftForearmModel[7] = new ModelRendererTurbo(this, 61, 40, textureX, textureY); // Launcher drum
		leftForearmModel[8] = new ModelRendererTurbo(this, 66, 40, textureX, textureY); // Launcher drum
		leftForearmModel[9] = new ModelRendererTurbo(this, 71, 40, textureX, textureY); // Launcher drum
		leftForearmModel[10] = new ModelRendererTurbo(this, 76, 40, textureX, textureY); // Launcher drum
		leftForearmModel[11] = new ModelRendererTurbo(this, 81, 40, textureX, textureY); // Launcher drum
		leftForearmModel[12] = new ModelRendererTurbo(this, 86, 40, textureX, textureY); // Launcher crest
		leftForearmModel[13] = new ModelRendererTurbo(this, 91, 40, textureX, textureY); // Launcher crest plate
		leftForearmModel[14] = new ModelRendererTurbo(this, 96, 40, textureX, textureY); // Launcher barrel
		leftForearmModel[15] = new ModelRendererTurbo(this, 101, 40, textureX, textureY); // Launcher barrel
		leftForearmModel[16] = new ModelRendererTurbo(this, 106, 40, textureX, textureY); // Launcher barrel
		leftForearmModel[17] = new ModelRendererTurbo(this, 111, 40, textureX, textureY); // Launcher barrel vent
		leftForearmModel[18] = new ModelRendererTurbo(this, 116, 40, textureX, textureY); // Launcher barrel vent
		leftForearmModel[19] = new ModelRendererTurbo(this, 121, 40, textureX, textureY); // Launcher barrel vent
		leftForearmModel[20] = new ModelRendererTurbo(this, 1, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[21] = new ModelRendererTurbo(this, 6, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[22] = new ModelRendererTurbo(this, 11, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[23] = new ModelRendererTurbo(this, 16, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[24] = new ModelRendererTurbo(this, 21, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[25] = new ModelRendererTurbo(this, 26, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[26] = new ModelRendererTurbo(this, 31, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[27] = new ModelRendererTurbo(this, 36, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[28] = new ModelRendererTurbo(this, 41, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[29] = new ModelRendererTurbo(this, 46, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[30] = new ModelRendererTurbo(this, 51, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[31] = new ModelRendererTurbo(this, 56, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[32] = new ModelRendererTurbo(this, 61, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[33] = new ModelRendererTurbo(this, 66, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[34] = new ModelRendererTurbo(this, 71, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[35] = new ModelRendererTurbo(this, 76, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[36] = new ModelRendererTurbo(this, 81, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[37] = new ModelRendererTurbo(this, 86, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[38] = new ModelRendererTurbo(this, 91, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[39] = new ModelRendererTurbo(this, 96, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[40] = new ModelRendererTurbo(this, 101, 43, textureX, textureY); // Launcher barrel vent
		leftForearmModel[41] = new ModelRendererTurbo(this, 106, 43, textureX, textureY); // Launcher muzzle ring
		leftForearmModel[42] = new ModelRendererTurbo(this, 111, 43, textureX, textureY); // Launcher muzzle ring
		leftForearmModel[43] = new ModelRendererTurbo(this, 116, 43, textureX, textureY); // Launcher muzzle ring
		leftForearmModel[44] = new ModelRendererTurbo(this, 121, 43, textureX, textureY); // Launcher muzzle
		leftForearmModel[45] = new ModelRendererTurbo(this, 1, 46, textureX, textureY); // Launcher muzzle
		leftForearmModel[46] = new ModelRendererTurbo(this, 6, 46, textureX, textureY); // Launcher muzzle
		leftForearmModel[47] = new ModelRendererTurbo(this, 11, 46, textureX, textureY); // Launcher bore
		leftForearmModel[48] = new ModelRendererTurbo(this, 16, 46, textureX, textureY); // Launcher bore
		leftForearmModel[49] = new ModelRendererTurbo(this, 21, 46, textureX, textureY); // Launcher bore
		leftForearmModel[50] = new ModelRendererTurbo(this, 26, 46, textureX, textureY); // Launcher second barrel
		leftForearmModel[51] = new ModelRendererTurbo(this, 31, 46, textureX, textureY); // Launcher second barrel
		leftForearmModel[52] = new ModelRendererTurbo(this, 36, 46, textureX, textureY); // Launcher second barrel
		leftForearmModel[53] = new ModelRendererTurbo(this, 41, 46, textureX, textureY); // Launcher second muzzle
		leftForearmModel[54] = new ModelRendererTurbo(this, 46, 46, textureX, textureY); // Launcher second muzzle
		leftForearmModel[55] = new ModelRendererTurbo(this, 51, 46, textureX, textureY); // Launcher second muzzle
		leftForearmModel[56] = new ModelRendererTurbo(this, 56, 46, textureX, textureY); // Launcher second bore
		leftForearmModel[57] = new ModelRendererTurbo(this, 61, 46, textureX, textureY); // Launcher second bore
		leftForearmModel[58] = new ModelRendererTurbo(this, 66, 46, textureX, textureY); // Launcher second bore
		leftForearmModel[59] = new ModelRendererTurbo(this, 71, 46, textureX, textureY); // Launcher barrel clamp

		leftForearmModel[0].addShapeBox(0F, -3F, -2F, 1, 1, 1, 0F, -1.33F, -0.6F, -1F, 1.17F, -0.6F, -1F, 1.75F, -0.6F, 0.58F, -0.75F, -0.6F, 0.58F, -1.225F, 1.3F, -0.75F, 1.275F, 1.3F, -0.75F, 2F, 1.3F, 0.475F, -0.5F, 1.3F, 0.475F); // Launcher elbow
		leftForearmModel[0].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[1].addShapeBox(0F, -3F, -1F, 1, 1, 1, 0F, -0.75F, -0.6F, -0.58F, 1.75F, -0.6F, -0.58F, 1.75F, -0.6F, 0.42F, -0.75F, -0.6F, 0.42F, -0.5F, 1.3F, -0.475F, 2F, 1.3F, -0.475F, 2F, 1.3F, 0.525F, -0.5F, 1.3F, 0.525F); // Launcher elbow
		leftForearmModel[1].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[2].addShapeBox(0F, -3F, 0F, 1, 1, 1, 0F, -0.75F, -0.6F, -0.42F, 1.75F, -0.6F, -0.42F, 1.17F, -0.6F, 0F, -1.33F, -0.6F, 0F, -0.5F, 1.3F, -0.525F, 2F, 1.3F, -0.525F, 1.275F, 1.3F, 0.25F, -1.225F, 1.3F, 0.25F); // Launcher elbow
		leftForearmModel[2].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[3].addShapeBox(-1F, -2F, -3F, 1, 1, 1, 0F, -2.12F, -0.7F, -1.5F, 2.38F, -0.7F, -1.5F, 3.25F, -0.7F, 1.37F, -1.25F, -0.7F, 1.37F, -1.763F, 0.8F, -0.65F, 2.737F, 0.8F, -0.65F, 4.1F, 0.8F, 1.013F, -0.4F, 0.8F, 1.013F); // Launcher drum
		leftForearmModel[3].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[4].addShapeBox(-1F, -2F, -1F, 1, 1, 1, 0F, -1.25F, -0.7F, -0.37F, 3.25F, -0.7F, -0.37F, 3.25F, -0.7F, 0.63F, -1.25F, -0.7F, 0.63F, -0.4F, 0.8F, -0.013F, 4.1F, 0.8F, -0.013F, 4.1F, 0.8F, 0.987F, -0.4F, 0.8F, 0.987F); // Launcher drum
		leftForearmModel[4].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[5].addShapeBox(-1F, -2F, 0F, 1, 1, 1, 0F, -1.25F, -0.7F, -0.63F, 3.25F, -0.7F, -0.63F, 2.38F, -0.7F, 0.5F, -2.12F, -0.7F, 0.5F, -0.4F, 0.8F, -0.987F, 4.1F, 0.8F, -0.987F, 2.737F, 0.8F, 1.35F, -1.763F, 0.8F, 1.35F); // Launcher drum
		leftForearmModel[5].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[6].addShapeBox(-1F, -1F, -3F, 1, 1, 1, 0F, -1.763F, -0.8F, -0.65F, 2.737F, -0.8F, -0.65F, 4.1F, -0.8F, 1.013F, -0.4F, -0.8F, 1.013F, -1.721F, 2F, -0.55F, 2.779F, 2F, -0.55F, 4.2F, 2F, 0.971F, -0.3F, 2F, 0.971F); // Launcher drum
		leftForearmModel[6].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[7].addShapeBox(-1F, -1F, -2F, 1, 1, 1, 0F, -0.4F, -0.8F, -1.013F, 4.1F, -0.8F, -1.013F, 4.1F, -0.8F, 1.987F, -0.4F, -0.8F, 1.987F, -0.3F, 2F, -0.971F, 4.2F, 2F, -0.971F, 4.2F, 2F, 2.029F, -0.3F, 2F, 2.029F); // Launcher drum
		leftForearmModel[7].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[8].addShapeBox(-1F, -1F, 0F, 1, 1, 1, 0F, -0.4F, -0.8F, -0.987F, 4.1F, -0.8F, -0.987F, 2.737F, -0.8F, 1.35F, -1.763F, -0.8F, 1.35F, -0.3F, 2F, -1.029F, 4.2F, 2F, -1.029F, 2.779F, 2F, 1.45F, -1.721F, 2F, 1.45F); // Launcher drum
		leftForearmModel[8].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[9].addShapeBox(-1F, 2F, -3F, 1, 1, 1, 0F, -1.721F, 0F, -0.55F, 2.779F, 0F, -0.55F, 4.2F, 0F, 0.971F, -0.3F, 0F, 0.971F, -1.994F, -0.1F, -1.2F, 2.506F, -0.1F, -1.2F, 3.55F, -0.1F, 1.244F, -0.95F, -0.1F, 1.244F); // Launcher drum
		leftForearmModel[9].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[10].addShapeBox(-1F, 2F, -2F, 1, 1, 1, 0F, -0.3F, 0F, -0.971F, 4.2F, 0F, -0.971F, 4.2F, 0F, 2.029F, -0.3F, 0F, 2.029F, -0.95F, -0.1F, -1.244F, 3.55F, -0.1F, -1.244F, 3.55F, -0.1F, 1.756F, -0.95F, -0.1F, 1.756F); // Launcher drum
		leftForearmModel[10].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[11].addShapeBox(-1F, 2F, 0F, 1, 1, 1, 0F, -0.3F, 0F, -1.029F, 4.2F, 0F, -1.029F, 2.779F, 0F, 1.45F, -1.721F, 0F, 1.45F, -0.95F, -0.1F, -0.756F, 3.55F, -0.1F, -0.756F, 2.506F, -0.1F, 0.8F, -1.994F, -0.1F, 0.8F); // Launcher drum
		leftForearmModel[11].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[12].addShapeBox(0F, -1F, -3F, 1, 1, 1, 0F, -0.7F, -0.9F, 0F, 1.8F, -0.9F, 0F, 1.8F, 0F, 0F, -0.7F, 0F, 0F, -0.7F, 1.9F, 0F, 1.8F, 1.9F, 0F, 1.8F, 2.7F, 0F, -0.7F, 2.7F, 0F); // Launcher crest
		leftForearmModel[12].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[13].addShapeBox(1F, 0F, -4F, 1, 1, 1, 0F, 0F, -0.7F, -0.85F, 0.5F, -0.7F, -0.85F, 0.5F, -0.7F, 1F, 0F, -0.7F, 1F, 0F, 1.35F, -0.85F, 0.5F, 1.35F, -0.85F, 0.5F, 1.95F, 1F, 0F, 1.95F, 1F); // Launcher crest plate
		leftForearmModel[13].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[14].addShapeBox(0F, 2F, -2F, 1, 1, 1, 0F, -1.204F, -0.7F, -0.35F, 1.296F, -0.7F, -0.35F, 2.05F, -0.7F, 0.104F, -0.45F, -0.7F, 0.104F, -1.225F, 4.3F, -0.4F, 1.275F, 4.3F, -0.4F, 2F, 4.3F, 0.125F, -0.5F, 4.3F, 0.125F); // Launcher barrel
		leftForearmModel[14].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[15].addShapeBox(0F, 2F, -1F, 1, 1, 1, 0F, -0.45F, -0.7F, -0.104F, 2.05F, -0.7F, -0.104F, 2.05F, -0.7F, 0.196F, -0.45F, -0.7F, 0.196F, -0.5F, 4.3F, -0.125F, 2F, 4.3F, -0.125F, 2F, 4.3F, 0.175F, -0.5F, 4.3F, 0.175F); // Launcher barrel
		leftForearmModel[15].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[16].addShapeBox(0F, 2F, 0F, 1, 1, 1, 0F, -0.45F, -0.7F, -0.196F, 2.05F, -0.7F, -0.196F, 1.296F, -0.7F, -0.05F, -1.204F, -0.7F, -0.05F, -0.5F, 4.3F, -0.175F, 2F, 4.3F, -0.175F, 1.275F, 4.3F, -0.1F, -1.225F, 4.3F, -0.1F); // Launcher barrel
		leftForearmModel[16].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[17].addShapeBox(1F, 3F, -2F, 1, 1, 1, 0F, -0.21F, -0.45F, -0.32F, -0.57F, -0.45F, -0.32F, -0.57F, -0.45F, -0.4F, -0.21F, -0.45F, -0.4F, -0.21F, -0.13F, -0.32F, -0.57F, -0.13F, -0.32F, -0.57F, -0.13F, -0.4F, -0.21F, -0.13F, -0.4F); // Launcher barrel vent
		leftForearmModel[17].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[18].addShapeBox(1F, 3F, -2F, 1, 1, 1, 0F, -0.83F, -0.45F, -0.32F, 0.05F, -0.45F, -0.32F, 0.05F, -0.45F, -0.4F, -0.83F, -0.45F, -0.4F, -0.83F, -0.13F, -0.32F, 0.05F, -0.13F, -0.32F, 0.05F, -0.13F, -0.4F, -0.83F, -0.13F, -0.4F); // Launcher barrel vent
		leftForearmModel[18].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[19].addShapeBox(0F, 3F, -1F, 1, 1, 1, 0F, -0.42F, -0.45F, -0.2F, -0.35F, -0.45F, -0.2F, -0.35F, -0.45F, -0.58F, -0.42F, -0.45F, -0.58F, -0.42F, -0.13F, -0.2F, -0.35F, -0.13F, -0.2F, -0.35F, -0.13F, -0.58F, -0.42F, -0.13F, -0.58F); // Launcher barrel vent
		leftForearmModel[19].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[20].addShapeBox(2F, 3F, -1F, 1, 1, 1, 0F, -0.85F, -0.45F, -0.2F, 0.08F, -0.45F, -0.2F, 0.08F, -0.45F, -0.58F, -0.85F, -0.45F, -0.58F, -0.85F, -0.13F, -0.2F, 0.08F, -0.13F, -0.2F, 0.08F, -0.13F, -0.58F, -0.85F, -0.13F, -0.58F); // Launcher barrel vent
		leftForearmModel[20].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[21].addShapeBox(0F, 3F, -1F, 1, 1, 1, 0F, -0.42F, -0.45F, -0.75F, -0.35F, -0.45F, -0.75F, -0.35F, -0.45F, -0.03F, -0.42F, -0.45F, -0.03F, -0.42F, -0.13F, -0.75F, -0.35F, -0.13F, -0.75F, -0.35F, -0.13F, -0.03F, -0.42F, -0.13F, -0.03F); // Launcher barrel vent
		leftForearmModel[21].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[22].addShapeBox(2F, 3F, -1F, 1, 1, 1, 0F, -0.85F, -0.45F, -0.75F, 0.08F, -0.45F, -0.75F, 0.08F, -0.45F, -0.03F, -0.85F, -0.45F, -0.03F, -0.85F, -0.13F, -0.75F, 0.08F, -0.13F, -0.75F, 0.08F, -0.13F, -0.03F, -0.85F, -0.13F, -0.03F); // Launcher barrel vent
		leftForearmModel[22].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[23].addShapeBox(1F, 4F, -2F, 1, 1, 1, 0F, -0.41F, -0.3F, -0.32F, -0.37F, -0.3F, -0.32F, -0.37F, -0.3F, -0.4F, -0.41F, -0.3F, -0.4F, -0.41F, -0.28F, -0.32F, -0.37F, -0.28F, -0.32F, -0.37F, -0.28F, -0.4F, -0.41F, -0.28F, -0.4F); // Launcher barrel vent
		leftForearmModel[23].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[24].addShapeBox(2F, 4F, -2F, 1, 1, 1, 0F, -0.03F, -0.3F, -0.32F, -0.75F, -0.3F, -0.32F, -0.75F, -0.3F, -0.4F, -0.03F, -0.3F, -0.4F, -0.03F, -0.28F, -0.32F, -0.75F, -0.28F, -0.32F, -0.75F, -0.28F, -0.4F, -0.03F, -0.28F, -0.4F); // Launcher barrel vent
		leftForearmModel[24].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[25].addShapeBox(0F, 4F, -1F, 1, 1, 1, 0F, -0.42F, -0.3F, -0.35F, -0.35F, -0.3F, -0.35F, -0.35F, -0.3F, -0.43F, -0.42F, -0.3F, -0.43F, -0.42F, -0.28F, -0.35F, -0.35F, -0.28F, -0.35F, -0.35F, -0.28F, -0.43F, -0.42F, -0.28F, -0.43F); // Launcher barrel vent
		leftForearmModel[25].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[26].addShapeBox(2F, 4F, -1F, 1, 1, 1, 0F, -0.85F, -0.3F, -0.35F, 0.08F, -0.3F, -0.35F, 0.08F, -0.3F, -0.43F, -0.85F, -0.3F, -0.43F, -0.85F, -0.28F, -0.35F, 0.08F, -0.28F, -0.35F, 0.08F, -0.28F, -0.43F, -0.85F, -0.28F, -0.43F); // Launcher barrel vent
		leftForearmModel[26].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[27].addShapeBox(0F, 4F, -1F, 1, 1, 1, 0F, -0.42F, -0.3F, -0.9F, -0.35F, -0.3F, -0.9F, -0.35F, -0.3F, 0.12F, -0.42F, -0.3F, 0.12F, -0.42F, -0.28F, -0.9F, -0.35F, -0.28F, -0.9F, -0.35F, -0.28F, 0.12F, -0.42F, -0.28F, 0.12F); // Launcher barrel vent
		leftForearmModel[27].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[28].addShapeBox(2F, 4F, -1F, 1, 1, 1, 0F, -0.85F, -0.3F, -0.9F, 0.08F, -0.3F, -0.9F, 0.08F, -0.3F, 0.12F, -0.85F, -0.3F, 0.12F, -0.85F, -0.28F, -0.9F, 0.08F, -0.28F, -0.9F, 0.08F, -0.28F, 0.12F, -0.85F, -0.28F, 0.12F); // Launcher barrel vent
		leftForearmModel[28].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[29].addShapeBox(1F, 5F, -2F, 1, 1, 1, 0F, -0.21F, -0.15F, -0.32F, -0.57F, -0.15F, -0.32F, -0.57F, -0.15F, -0.4F, -0.21F, -0.15F, -0.4F, -0.21F, -0.43F, -0.32F, -0.57F, -0.43F, -0.32F, -0.57F, -0.43F, -0.4F, -0.21F, -0.43F, -0.4F); // Launcher barrel vent
		leftForearmModel[29].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[30].addShapeBox(1F, 5F, -2F, 1, 1, 1, 0F, -0.83F, -0.15F, -0.32F, 0.05F, -0.15F, -0.32F, 0.05F, -0.15F, -0.4F, -0.83F, -0.15F, -0.4F, -0.83F, -0.43F, -0.32F, 0.05F, -0.43F, -0.32F, 0.05F, -0.43F, -0.4F, -0.83F, -0.43F, -0.4F); // Launcher barrel vent
		leftForearmModel[30].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[31].addShapeBox(0F, 5F, -1F, 1, 1, 1, 0F, -0.42F, -0.15F, -0.2F, -0.35F, -0.15F, -0.2F, -0.35F, -0.15F, -0.58F, -0.42F, -0.15F, -0.58F, -0.42F, -0.43F, -0.2F, -0.35F, -0.43F, -0.2F, -0.35F, -0.43F, -0.58F, -0.42F, -0.43F, -0.58F); // Launcher barrel vent
		leftForearmModel[31].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[32].addShapeBox(2F, 5F, -1F, 1, 1, 1, 0F, -0.85F, -0.15F, -0.2F, 0.08F, -0.15F, -0.2F, 0.08F, -0.15F, -0.58F, -0.85F, -0.15F, -0.58F, -0.85F, -0.43F, -0.2F, 0.08F, -0.43F, -0.2F, 0.08F, -0.43F, -0.58F, -0.85F, -0.43F, -0.58F); // Launcher barrel vent
		leftForearmModel[32].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[33].addShapeBox(0F, 5F, -1F, 1, 1, 1, 0F, -0.42F, -0.15F, -0.75F, -0.35F, -0.15F, -0.75F, -0.35F, -0.15F, -0.03F, -0.42F, -0.15F, -0.03F, -0.42F, -0.43F, -0.75F, -0.35F, -0.43F, -0.75F, -0.35F, -0.43F, -0.03F, -0.42F, -0.43F, -0.03F); // Launcher barrel vent
		leftForearmModel[33].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[34].addShapeBox(2F, 5F, -1F, 1, 1, 1, 0F, -0.85F, -0.15F, -0.75F, 0.08F, -0.15F, -0.75F, 0.08F, -0.15F, -0.03F, -0.85F, -0.15F, -0.03F, -0.85F, -0.43F, -0.75F, 0.08F, -0.43F, -0.75F, 0.08F, -0.43F, -0.03F, -0.85F, -0.43F, -0.03F); // Launcher barrel vent
		leftForearmModel[34].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[35].addShapeBox(1F, 6F, -2F, 1, 1, 1, 0F, -0.41F, 0F, -0.32F, -0.37F, 0F, -0.32F, -0.37F, 0F, -0.4F, -0.41F, 0F, -0.4F, -0.41F, -0.58F, -0.32F, -0.37F, -0.58F, -0.32F, -0.37F, -0.58F, -0.4F, -0.41F, -0.58F, -0.4F); // Launcher barrel vent
		leftForearmModel[35].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[36].addShapeBox(2F, 6F, -2F, 1, 1, 1, 0F, -0.03F, 0F, -0.32F, -0.75F, 0F, -0.32F, -0.75F, 0F, -0.4F, -0.03F, 0F, -0.4F, -0.03F, -0.58F, -0.32F, -0.75F, -0.58F, -0.32F, -0.75F, -0.58F, -0.4F, -0.03F, -0.58F, -0.4F); // Launcher barrel vent
		leftForearmModel[36].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[37].addShapeBox(0F, 6F, -1F, 1, 1, 1, 0F, -0.42F, 0F, -0.35F, -0.35F, 0F, -0.35F, -0.35F, 0F, -0.43F, -0.42F, 0F, -0.43F, -0.42F, -0.58F, -0.35F, -0.35F, -0.58F, -0.35F, -0.35F, -0.58F, -0.43F, -0.42F, -0.58F, -0.43F); // Launcher barrel vent
		leftForearmModel[37].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[38].addShapeBox(2F, 6F, -1F, 1, 1, 1, 0F, -0.85F, 0F, -0.35F, 0.08F, 0F, -0.35F, 0.08F, 0F, -0.43F, -0.85F, 0F, -0.43F, -0.85F, -0.58F, -0.35F, 0.08F, -0.58F, -0.35F, 0.08F, -0.58F, -0.43F, -0.85F, -0.58F, -0.43F); // Launcher barrel vent
		leftForearmModel[38].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[39].addShapeBox(0F, 6F, -1F, 1, 1, 1, 0F, -0.42F, 0F, -0.9F, -0.35F, 0F, -0.9F, -0.35F, 0F, 0.12F, -0.42F, 0F, 0.12F, -0.42F, -0.58F, -0.9F, -0.35F, -0.58F, -0.9F, -0.35F, -0.58F, 0.12F, -0.42F, -0.58F, 0.12F); // Launcher barrel vent
		leftForearmModel[39].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[40].addShapeBox(2F, 6F, -1F, 1, 1, 1, 0F, -0.85F, 0F, -0.9F, 0.08F, 0F, -0.9F, 0.08F, 0F, 0.12F, -0.85F, 0F, 0.12F, -0.85F, -0.58F, -0.9F, 0.08F, -0.58F, -0.9F, 0.08F, -0.58F, 0.12F, -0.85F, -0.58F, 0.12F); // Launcher barrel vent
		leftForearmModel[40].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[41].addShapeBox(0F, 7F, -2F, 1, 1, 1, 0F, -1.162F, -0.1F, -0.25F, 1.338F, -0.1F, -0.25F, 2.15F, -0.1F, 0.062F, -0.35F, -0.1F, 0.062F, -1.162F, -0.5F, -0.25F, 1.338F, -0.5F, -0.25F, 2.15F, -0.5F, 0.062F, -0.35F, -0.5F, 0.062F); // Launcher muzzle ring
		leftForearmModel[41].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[42].addShapeBox(0F, 7F, -1F, 1, 1, 1, 0F, -0.35F, -0.1F, -0.062F, 2.15F, -0.1F, -0.062F, 2.15F, -0.1F, 0.238F, -0.35F, -0.1F, 0.238F, -0.35F, -0.5F, -0.062F, 2.15F, -0.5F, -0.062F, 2.15F, -0.5F, 0.238F, -0.35F, -0.5F, 0.238F); // Launcher muzzle ring
		leftForearmModel[42].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[43].addShapeBox(0F, 7F, 0F, 1, 1, 1, 0F, -0.35F, -0.1F, -0.238F, 2.15F, -0.1F, -0.238F, 1.338F, -0.1F, 0.05F, -1.162F, -0.1F, 0.05F, -0.35F, -0.5F, -0.238F, 2.15F, -0.5F, -0.238F, 1.338F, -0.5F, 0.05F, -1.162F, -0.5F, 0.05F); // Launcher muzzle ring
		leftForearmModel[43].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[44].addShapeBox(0F, 7F, -2F, 1, 1, 1, 0F, -1.099F, -0.5F, -0.1F, 1.401F, -0.5F, -0.1F, 2.3F, -0.5F, -0.001F, -0.2F, -0.5F, -0.001F, -1.162F, 1.2F, -0.25F, 1.338F, 1.2F, -0.25F, 2.15F, 1.2F, 0.062F, -0.35F, 1.2F, 0.062F); // Launcher muzzle
		leftForearmModel[44].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[45].addShapeBox(0F, 7F, -2F, 1, 1, 1, 0F, -0.2F, -0.5F, -0.999F, 2.3F, -0.5F, -0.999F, 2.3F, -0.5F, 1.301F, -0.2F, -0.5F, 1.301F, -0.35F, 1.2F, -1.062F, 2.15F, 1.2F, -1.062F, 2.15F, 1.2F, 1.238F, -0.35F, 1.2F, 1.238F); // Launcher muzzle
		leftForearmModel[45].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[46].addShapeBox(0F, 7F, 0F, 1, 1, 1, 0F, -0.2F, -0.5F, -0.301F, 2.3F, -0.5F, -0.301F, 1.401F, -0.5F, 0.2F, -1.099F, -0.5F, 0.2F, -0.35F, 1.2F, -0.238F, 2.15F, 1.2F, -0.238F, 1.338F, 1.2F, 0.05F, -1.162F, 1.2F, 0.05F); // Launcher muzzle
		leftForearmModel[46].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[47].addShapeBox(0F, 9F, -2F, 1, 1, 1, 0F, -1.33F, -0.1F, -0.65F, 1.17F, -0.1F, -0.65F, 1.75F, -0.1F, 0.23F, -0.75F, -0.1F, 0.23F, -1.33F, -0.75F, -0.65F, 1.17F, -0.75F, -0.65F, 1.75F, -0.75F, 0.23F, -0.75F, -0.75F, 0.23F); // Launcher bore
		leftForearmModel[47].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[48].addShapeBox(0F, 9F, -1F, 1, 1, 1, 0F, -0.75F, -0.1F, -0.23F, 1.75F, -0.1F, -0.23F, 1.75F, -0.1F, 0.07F, -0.75F, -0.1F, 0.07F, -0.75F, -0.75F, -0.23F, 1.75F, -0.75F, -0.23F, 1.75F, -0.75F, 0.07F, -0.75F, -0.75F, 0.07F); // Launcher bore
		leftForearmModel[48].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[49].addShapeBox(0F, 9F, 0F, 1, 1, 1, 0F, -0.75F, -0.1F, -0.07F, 1.75F, -0.1F, -0.07F, 1.17F, -0.1F, -0.35F, -1.33F, -0.1F, -0.35F, -0.75F, -0.75F, -0.07F, 1.75F, -0.75F, -0.07F, 1.17F, -0.75F, -0.35F, -1.33F, -0.75F, -0.35F); // Launcher bore
		leftForearmModel[49].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[50].addShapeBox(1F, 2F, 1F, 1, 1, 1, 0F, -0.54F, -0.2F, -0.25F, -0.04F, -0.2F, -0.25F, 0.25F, -0.2F, -0.46F, -0.25F, -0.2F, -0.46F, -0.561F, 4.6F, -0.3F, -0.061F, 4.6F, -0.3F, 0.2F, 4.6F, -0.439F, -0.3F, 4.6F, -0.439F); // Launcher second barrel
		leftForearmModel[50].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[51].addShapeBox(1F, 2F, 1F, 1, 1, 1, 0F, -0.25F, -0.2F, -0.54F, 0.25F, -0.2F, -0.54F, 0.25F, -0.2F, -0.04F, -0.25F, -0.2F, -0.04F, -0.3F, 4.6F, -0.561F, 0.2F, 4.6F, -0.561F, 0.2F, 4.6F, -0.061F, -0.3F, 4.6F, -0.061F); // Launcher second barrel
		leftForearmModel[51].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[52].addShapeBox(1F, 2F, 1F, 1, 1, 1, 0F, -0.25F, -0.2F, -0.96F, 0.25F, -0.2F, -0.96F, -0.04F, -0.2F, 0.25F, -0.54F, -0.2F, 0.25F, -0.3F, 4.6F, -0.939F, 0.2F, 4.6F, -0.939F, -0.061F, 4.6F, 0.2F, -0.561F, 4.6F, 0.2F); // Launcher second barrel
		leftForearmModel[52].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[53].addShapeBox(1F, 7F, 1F, 1, 1, 1, 0F, -0.506F, -0.6F, -0.17F, -0.006F, -0.6F, -0.17F, 0.33F, -0.6F, -0.494F, -0.17F, -0.6F, -0.494F, -0.532F, 0.5F, -0.23F, -0.032F, 0.5F, -0.23F, 0.27F, 0.5F, -0.468F, -0.23F, 0.5F, -0.468F); // Launcher second muzzle
		leftForearmModel[53].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[54].addShapeBox(1F, 7F, 1F, 1, 1, 1, 0F, -0.17F, -0.6F, -0.506F, 0.33F, -0.6F, -0.506F, 0.33F, -0.6F, -0.006F, -0.17F, -0.6F, -0.006F, -0.23F, 0.5F, -0.532F, 0.27F, 0.5F, -0.532F, 0.27F, 0.5F, -0.032F, -0.23F, 0.5F, -0.032F); // Launcher second muzzle
		leftForearmModel[54].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[55].addShapeBox(1F, 7F, 1F, 1, 1, 1, 0F, -0.17F, -0.6F, -0.994F, 0.33F, -0.6F, -0.994F, -0.006F, -0.6F, 0.33F, -0.506F, -0.6F, 0.33F, -0.23F, 0.5F, -0.968F, 0.27F, 0.5F, -0.968F, -0.032F, 0.5F, 0.27F, -0.532F, 0.5F, 0.27F); // Launcher second muzzle
		leftForearmModel[55].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[56].addShapeBox(1F, 8F, 1F, 1, 1, 1, 0F, -0.624F, -0.4F, -0.45F, -0.124F, -0.4F, -0.45F, 0.05F, -0.4F, -0.376F, -0.45F, -0.4F, -0.376F, -0.624F, -0.45F, -0.45F, -0.124F, -0.45F, -0.45F, 0.05F, -0.45F, -0.376F, -0.45F, -0.45F, -0.376F); // Launcher second bore
		leftForearmModel[56].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[57].addShapeBox(1F, 8F, 1F, 1, 1, 1, 0F, -0.45F, -0.4F, -0.624F, 0.05F, -0.4F, -0.624F, 0.05F, -0.4F, -0.124F, -0.45F, -0.4F, -0.124F, -0.45F, -0.45F, -0.624F, 0.05F, -0.45F, -0.624F, 0.05F, -0.45F, -0.124F, -0.45F, -0.45F, -0.124F); // Launcher second bore
		leftForearmModel[57].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[58].addShapeBox(1F, 8F, 1F, 1, 1, 1, 0F, -0.45F, -0.4F, -0.876F, 0.05F, -0.4F, -0.876F, -0.124F, -0.4F, 0.05F, -0.624F, -0.4F, 0.05F, -0.45F, -0.45F, -0.876F, 0.05F, -0.45F, -0.876F, -0.124F, -0.45F, 0.05F, -0.624F, -0.45F, 0.05F); // Launcher second bore
		leftForearmModel[58].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[59].addShapeBox(1F, 6F, 0F, 1, 1, 1, 0F, -0.45F, -0.2F, -0.7F, 0.05F, -0.2F, -0.7F, 0.05F, -0.2F, 0.5F, -0.45F, -0.2F, 0.5F, -0.45F, -0.3F, -0.7F, 0.05F, -0.3F, -0.7F, 0.05F, -0.3F, 0.5F, -0.45F, -0.3F, 0.5F); // Launcher barrel clamp
		leftForearmModel[59].setRotationPoint(0F, 0F, 0F);
	}
}
