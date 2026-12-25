// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SuperBattleDroidGrapple

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelSuperBattleDroidGrapple extends ModelSuperBattleDroid //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelSuperBattleDroidGrapple() //Same as Filename
	{
		leftForearmModel = new ModelRendererTurbo[26];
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
		leftForearmModel[16] = new ModelRendererTurbo(this, 26, 40, textureX, textureY); // Claw guard
		leftForearmModel[17] = new ModelRendererTurbo(this, 31, 40, textureX, textureY); // Claw guard
		leftForearmModel[18] = new ModelRendererTurbo(this, 36, 40, textureX, textureY); // Claw light
		leftForearmModel[19] = new ModelRendererTurbo(this, 41, 40, textureX, textureY); // Claw guard
		leftForearmModel[20] = new ModelRendererTurbo(this, 46, 40, textureX, textureY); // Claw blade
		leftForearmModel[21] = new ModelRendererTurbo(this, 51, 40, textureX, textureY); // Claw blade
		leftForearmModel[22] = new ModelRendererTurbo(this, 56, 40, textureX, textureY); // Claw tip
		leftForearmModel[23] = new ModelRendererTurbo(this, 61, 40, textureX, textureY); // Claw blade
		leftForearmModel[24] = new ModelRendererTurbo(this, 66, 40, textureX, textureY); // Claw blade
		leftForearmModel[25] = new ModelRendererTurbo(this, 71, 40, textureX, textureY); // Claw tip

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

		leftForearmModel[16].addShapeBox(3F, -5F, -2F, 1, 1, 1, 0F, -0.35F, 0F, -1.1F, -0.25F, 0F, -1.1F, -0.25F, 0F, 1.9F, -0.35F, 0F, 1.9F, -0.1F, 1.2F, -0.05F, 0.15F, 1.2F, -0.05F, 0.15F, 1.2F, 2.95F, -0.1F, 1.2F, 2.95F); // Claw guard
		leftForearmModel[16].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[17].addShapeBox(3F, -3F, -3F, 1, 1, 1, 0F, -0.1F, -0.2F, -1.05F, 0.15F, -0.2F, -1.05F, 0.15F, -0.2F, 3.95F, -0.1F, -0.2F, 3.95F, 0F, 2.4F, -0.85F, 0.45F, 2.4F, -0.85F, 0.45F, 2.4F, 4.15F, 0F, 2.4F, 4.15F); // Claw guard
		leftForearmModel[17].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[18].addShapeBox(3F, 0F, -3F, 1, 1, 1, 0F, 0F, -0.4F, -0.8F, 0.5F, -0.4F, -0.8F, 0.5F, -0.4F, 4.2F, 0F, -0.4F, 4.2F, 0F, -0.15F, -0.8F, 0.5F, -0.15F, -0.8F, 0.5F, -0.15F, 4.2F, 0F, -0.15F, 4.2F); // Claw light
		leftForearmModel[18].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[19].addShapeBox(2F, 0F, -3F, 1, 1, 1, 0F, -1F, -0.85F, -0.85F, 1.45F, -0.85F, -0.85F, 1.45F, -0.85F, 4.15F, -1F, -0.85F, 4.15F, -0.95F, 1.3F, -0.9F, 1.35F, 1.3F, -0.9F, 1.35F, 1.3F, 4.1F, -0.95F, 1.3F, 4.1F); // Claw guard
		leftForearmModel[19].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[20].addShapeBox(2F, 2F, -3F, 1, 1, 1, 0F, -0.95F, -0.3F, -0.95F, 1.3F, -0.3F, -0.95F, 1.3F, -0.3F, 1.88F, -0.95F, -0.3F, 1.88F, -1F, 2.6F, -1.15F, 1.05F, 2.6F, -1.15F, 1.05F, 2.6F, 1.8F, -1F, 2.6F, 1.8F); // Claw blade
		leftForearmModel[20].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[21].addShapeBox(2F, 5F, -2F, 1, 1, 1, 0F, -1F, -0.6F, -0.15F, 1.05F, -0.6F, -0.15F, 1.05F, -0.6F, 0.8F, -1F, -0.6F, 0.8F, -0.65F, 2.2F, -0.6F, 0.4F, 2.2F, -0.6F, 0.4F, 2.2F, 0.65F, -0.65F, 2.2F, 0.65F); // Claw blade
		leftForearmModel[21].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[22].addShapeBox(1F, 8F, -2F, 1, 1, 1, 0F, -1.65F, -0.2F, -0.6F, 1.4F, -0.2F, -0.6F, 1.4F, -0.2F, 0.65F, -1.65F, -0.2F, 0.65F, -0.95F, 1.3F, -1.2F, 0.15F, 1.3F, -1.2F, 0.15F, 1.3F, 0.4F, -0.95F, 1.3F, 0.4F); // Claw tip
		leftForearmModel[22].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[23].addShapeBox(2F, 2F, 0F, 1, 1, 1, 0F, -0.95F, -0.3F, -0.12F, 1.3F, -0.3F, -0.12F, 1.3F, -0.3F, 1.05F, -0.95F, -0.3F, 1.05F, -1F, 2.6F, -0.2F, 1.05F, 2.6F, -0.2F, 1.05F, 2.6F, 0.85F, -1F, 2.6F, 0.85F); // Claw blade
		leftForearmModel[23].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[24].addShapeBox(2F, 5F, 0F, 1, 1, 1, 0F, -1F, -0.6F, -0.2F, 1.05F, -0.6F, -0.2F, 1.05F, -0.6F, 0.85F, -1F, -0.6F, 0.85F, -0.65F, 2.2F, -0.35F, 0.4F, 2.2F, -0.35F, 0.4F, 2.2F, 0.4F, -0.65F, 2.2F, 0.4F); // Claw blade
		leftForearmModel[24].setRotationPoint(0F, 0F, 0F);

		leftForearmModel[25].addShapeBox(1F, 8F, 0F, 1, 1, 1, 0F, -1.65F, -0.2F, -0.35F, 1.4F, -0.2F, -0.35F, 1.4F, -0.2F, 0.4F, -1.65F, -0.2F, 0.4F, -0.95F, 1.3F, -0.6F, 0.15F, 1.3F, -0.6F, 0.15F, 1.3F, -0.2F, -0.95F, 1.3F, -0.2F); // Claw tip
		leftForearmModel[25].setRotationPoint(0F, 0F, 0F);

		rightForearmModel = new ModelRendererTurbo[26];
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
		rightForearmModel[16] = new ModelRendererTurbo(this, 76, 40, textureX, textureY); // Claw guard
		rightForearmModel[17] = new ModelRendererTurbo(this, 81, 40, textureX, textureY); // Claw guard
		rightForearmModel[18] = new ModelRendererTurbo(this, 86, 40, textureX, textureY); // Claw light
		rightForearmModel[19] = new ModelRendererTurbo(this, 91, 40, textureX, textureY); // Claw guard
		rightForearmModel[20] = new ModelRendererTurbo(this, 96, 40, textureX, textureY); // Claw blade
		rightForearmModel[21] = new ModelRendererTurbo(this, 101, 40, textureX, textureY); // Claw blade
		rightForearmModel[22] = new ModelRendererTurbo(this, 106, 40, textureX, textureY); // Claw tip
		rightForearmModel[23] = new ModelRendererTurbo(this, 111, 40, textureX, textureY); // Claw blade
		rightForearmModel[24] = new ModelRendererTurbo(this, 116, 40, textureX, textureY); // Claw blade
		rightForearmModel[25] = new ModelRendererTurbo(this, 121, 40, textureX, textureY); // Claw tip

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

		rightForearmModel[16].addShapeBox(-5F, -5F, -2F, 1, 1, 1, 0F, -1.25F, 0F, -1.1F, 0.65F, 0F, -1.1F, 0.65F, 0F, 1.9F, -1.25F, 0F, 1.9F, -0.85F, 1.2F, -0.05F, 0.9F, 1.2F, -0.05F, 0.9F, 1.2F, 2.95F, -0.85F, 1.2F, 2.95F); // Claw guard
		rightForearmModel[16].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[17].addShapeBox(-5F, -3F, -3F, 1, 1, 1, 0F, -0.85F, -0.2F, -1.05F, 0.9F, -0.2F, -1.05F, 0.9F, -0.2F, 3.95F, -0.85F, -0.2F, 3.95F, -0.55F, 2.4F, -0.85F, 1F, 2.4F, -0.85F, 1F, 2.4F, 4.15F, -0.55F, 2.4F, 4.15F); // Claw guard
		rightForearmModel[17].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[18].addShapeBox(-5F, 0F, -3F, 1, 1, 1, 0F, -0.5F, -0.4F, -0.8F, 1F, -0.4F, -0.8F, 1F, -0.4F, 4.2F, -0.5F, -0.4F, 4.2F, -0.5F, -0.15F, -0.8F, 1F, -0.15F, -0.8F, 1F, -0.15F, 4.2F, -0.5F, -0.15F, 4.2F); // Claw light
		rightForearmModel[18].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[19].addShapeBox(-5F, 0F, -3F, 1, 1, 1, 0F, -0.55F, -0.85F, -0.85F, 1F, -0.85F, -0.85F, 1F, -0.85F, 4.15F, -0.55F, -0.85F, 4.15F, -0.65F, 1.3F, -0.9F, 1.05F, 1.3F, -0.9F, 1.05F, 1.3F, 4.1F, -0.65F, 1.3F, 4.1F); // Claw guard
		rightForearmModel[19].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[20].addShapeBox(-5F, 2F, -3F, 1, 1, 1, 0F, -0.7F, -0.3F, -0.95F, 1.05F, -0.3F, -0.95F, 1.05F, -0.3F, 1.88F, -0.7F, -0.3F, 1.88F, -0.95F, 2.6F, -1.15F, 1F, 2.6F, -1.15F, 1F, 2.6F, 1.8F, -0.95F, 2.6F, 1.8F); // Claw blade
		rightForearmModel[20].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[21].addShapeBox(-5F, 5F, -2F, 1, 1, 1, 0F, -0.95F, -0.6F, -0.15F, 1F, -0.6F, -0.15F, 1F, -0.6F, 0.8F, -0.95F, -0.6F, 0.8F, -1.6F, 2.2F, -0.6F, 1.35F, 2.2F, -0.6F, 1.35F, 2.2F, 0.65F, -1.6F, 2.2F, 0.65F); // Claw blade
		rightForearmModel[21].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[22].addShapeBox(-4F, 8F, -2F, 1, 1, 1, 0F, -0.6F, -0.2F, -0.6F, 0.35F, -0.2F, -0.6F, 0.35F, -0.2F, 0.65F, -0.6F, -0.2F, 0.65F, -1.85F, 1.3F, -1.2F, 1.05F, 1.3F, -1.2F, 1.05F, 1.3F, 0.4F, -1.85F, 1.3F, 0.4F); // Claw tip
		rightForearmModel[22].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[23].addShapeBox(-5F, 2F, 0F, 1, 1, 1, 0F, -0.7F, -0.3F, -0.12F, 1.05F, -0.3F, -0.12F, 1.05F, -0.3F, 1.05F, -0.7F, -0.3F, 1.05F, -0.95F, 2.6F, -0.2F, 1F, 2.6F, -0.2F, 1F, 2.6F, 0.85F, -0.95F, 2.6F, 0.85F); // Claw blade
		rightForearmModel[23].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[24].addShapeBox(-5F, 5F, 0F, 1, 1, 1, 0F, -0.95F, -0.6F, -0.2F, 1F, -0.6F, -0.2F, 1F, -0.6F, 0.85F, -0.95F, -0.6F, 0.85F, -1.6F, 2.2F, -0.35F, 1.35F, 2.2F, -0.35F, 1.35F, 2.2F, 0.4F, -1.6F, 2.2F, 0.4F); // Claw blade
		rightForearmModel[24].setRotationPoint(0F, 0F, 0F);

		rightForearmModel[25].addShapeBox(-4F, 8F, 0F, 1, 1, 1, 0F, -0.6F, -0.2F, -0.35F, 0.35F, -0.2F, -0.35F, 0.35F, -0.2F, 0.4F, -0.6F, -0.2F, 0.4F, -1.85F, 1.3F, -0.6F, 1.05F, 1.3F, -0.6F, 1.05F, 1.3F, -0.2F, -1.85F, 1.3F, -0.2F); // Claw tip
		rightForearmModel[25].setRotationPoint(0F, 0F, 0F);
	}
}
