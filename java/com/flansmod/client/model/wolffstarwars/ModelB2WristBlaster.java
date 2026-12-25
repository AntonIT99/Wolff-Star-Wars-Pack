// This file is for Flan's Flying Mod Version 4.0.x+

// Model: B2WristBlaster
// The forearm lines up with the right arm of ModelSuperBattleDroid in third person

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

public class ModelB2WristBlaster extends ModelGun //Same as Filename
{
	int textureX = 32;
	int textureY = 32;

	public ModelB2WristBlaster() //Same as Filename
	{
		gunModel = new ModelRendererTurbo[44];
		gunModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Elbow
		gunModel[1] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Elbow
		gunModel[2] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Elbow
		gunModel[3] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Elbow cap
		gunModel[4] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Elbow cap
		gunModel[5] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Elbow cap
		gunModel[6] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Gauntlet
		gunModel[7] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Gauntlet
		gunModel[8] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Gauntlet cuff
		gunModel[9] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Gauntlet cuff side
		gunModel[10] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Gauntlet hole
		gunModel[11] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Gauntlet hole
		gunModel[12] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Gauntlet hole
		gunModel[13] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Gauntlet recess
		gunModel[14] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Wrist
		gunModel[15] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Wrist
		gunModel[16] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Wrist
		gunModel[17] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Hand
		gunModel[18] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Fingers front
		gunModel[19] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Fingers rear
		gunModel[20] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Thumb
		gunModel[21] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Hand seam
		gunModel[22] = new ModelRendererTurbo(this, 26, 1, textureX, textureY); // Blaster housing
		gunModel[23] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster housing ridge
		gunModel[24] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster cooling rib
		gunModel[25] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster cooling rib
		gunModel[26] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster cooling rib
		gunModel[27] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Blaster charge light
		gunModel[28] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Blaster barrel
		gunModel[29] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster barrel clamp
		gunModel[30] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Blaster barrel ring
		gunModel[31] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle top
		gunModel[32] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle bottom
		gunModel[33] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle side
		gunModel[34] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle side
		gunModel[35] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Blaster emitter
		gunModel[36] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Blaster barrel
		gunModel[37] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster barrel clamp
		gunModel[38] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Blaster barrel ring
		gunModel[39] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle top
		gunModel[40] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle bottom
		gunModel[41] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle side
		gunModel[42] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Blaster muzzle side
		gunModel[43] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Blaster emitter

		gunModel[0].addShapeBox(-1F, -3F, -2F, 1, 1, 1, 0F, -0.933F, -1.069F, -0.57F, 0.615F, -0.45F, -0.57F, 0.615F, -0.45F, 1.714F, -0.933F, -1.069F, 1.714F, -0.933F, 1.029F, -0.57F, 0.615F, 1.648F, -0.57F, 0.615F, 1.648F, 1.714F, -0.933F, 1.029F, 1.714F); // Elbow
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(0F, -3F, -2F, 1, 1, 1, 0F, -0.551F, -0.45F, -0.57F, 0.511F, -0.45F, -0.57F, 0.511F, -0.45F, 1.714F, -0.551F, -0.45F, 1.714F, -0.551F, 1.648F, -0.57F, 0.511F, 1.648F, -0.57F, 0.511F, 1.648F, 1.714F, -0.551F, 1.648F, 1.714F); // Elbow
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(1F, -3F, -2F, 1, 1, 1, 0F, -0.447F, -0.45F, -0.57F, 0.13F, -1.069F, -0.57F, 0.13F, -1.069F, 1.714F, -0.447F, -0.45F, 1.714F, -0.447F, 1.648F, -0.57F, 0.13F, 1.029F, -0.57F, 0.13F, 1.029F, 1.714F, -0.447F, 1.648F, 1.714F); // Elbow
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(0F, -3F, -2F, 1, 1, 1, 0F, -0.359F, -1.248F, -0.41F, -0.206F, -0.877F, -0.41F, -0.206F, -0.877F, 1.874F, -0.359F, -1.248F, 1.874F, -0.359F, 0.85F, -0.41F, -0.206F, 1.221F, -0.41F, -0.206F, 1.221F, 1.874F, -0.359F, 0.85F, 1.874F); // Elbow cap
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(0F, -3F, -2F, 1, 1, 1, 0F, -0.73F, -0.877F, -0.41F, 0.332F, -0.877F, -0.41F, 0.332F, -0.877F, 1.874F, -0.73F, -0.877F, 1.874F, -0.73F, 1.221F, -0.41F, 0.332F, 1.221F, -0.41F, 0.332F, 1.221F, 1.874F, -0.73F, 1.221F, 1.874F); // Elbow cap
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(1F, -3F, -2F, 1, 1, 1, 0F, -0.268F, -0.877F, -0.41F, -0.297F, -1.248F, -0.41F, -0.297F, -1.248F, 1.874F, -0.268F, -0.877F, 1.874F, -0.268F, 1.221F, -0.41F, -0.297F, 0.85F, -0.41F, -0.297F, 0.85F, 1.874F, -0.268F, 1.221F, 1.874F); // Elbow cap
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(1F, -4F, -2F, 1, 1, 1, 0F, -0.959F, -1.13F, -0.25F, 1.623F, -0.81F, -0.25F, 1.623F, -0.81F, 1.981F, -0.959F, -1.13F, 1.981F, -0.426F, 3.181F, -0.25F, 1.623F, 3.341F, -0.25F, 1.623F, 3.341F, 1.981F, -0.426F, 3.181F, 1.981F); // Gauntlet
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(3F, -4F, -2F, 1, 1, 1, 0F, -0.559F, -0.81F, -0.304F, 1.223F, -1.29F, -0.304F, 1.223F, -1.29F, 1.874F, -0.559F, -0.81F, 1.874F, -0.559F, 3.341F, -0.304F, 1.223F, 2.754F, -0.304F, 1.223F, 2.754F, 1.874F, -0.559F, 3.341F, 1.874F); // Gauntlet
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(-1F, -1F, -2F, 1, 1, 1, 0F, -1.253F, -0.477F, -0.304F, 1.917F, -0.264F, -0.304F, 1.917F, -0.264F, 1.661F, -1.253F, -0.477F, 1.661F, -0.933F, 0.234F, -0.304F, 1.703F, 0.341F, -0.304F, 1.703F, 0.341F, 1.661F, -0.933F, 0.234F, 1.661F); // Gauntlet cuff
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(0F, -3F, -3F, 1, 1, 1, 0F, -0.146F, -0.237F, -0.984F, 1.77F, -0.237F, -0.984F, 1.77F, -0.237F, 0.528F, -0.466F, -0.237F, 0.528F, -0.146F, 2.021F, -0.984F, 1.77F, 2.021F, -0.984F, 1.77F, 2.021F, 0.528F, -0.466F, 2.021F, 0.528F); // Gauntlet cuff side
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(2F, -3F, -3F, 1, 1, 1, 0F, -0.066F, -0.717F, -0.952F, -0.55F, -0.717F, -0.952F, -0.55F, -0.717F, 0.474F, -0.066F, -0.717F, 0.474F, -0.066F, 0.101F, -0.952F, -0.55F, 0.101F, -0.952F, -0.55F, 0.101F, 0.474F, -0.066F, 0.101F, 0.474F); // Gauntlet hole
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(2F, -2F, -3F, 1, 1, 1, 0F, -0.066F, -0.357F, -0.952F, -0.55F, -0.357F, -0.952F, -0.55F, -0.357F, 0.474F, -0.066F, -0.357F, 0.474F, -0.066F, -0.259F, -0.952F, -0.55F, -0.259F, -0.952F, -0.55F, -0.259F, 0.474F, -0.066F, -0.259F, 0.474F); // Gauntlet hole
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(2F, -2F, -3F, 1, 1, 1, 0F, -0.066F, -0.997F, -0.952F, -0.55F, -0.997F, -0.952F, -0.55F, -0.997F, 0.474F, -0.066F, -0.997F, 0.474F, -0.066F, 0.381F, -0.952F, -0.55F, 0.381F, -0.952F, -0.55F, 0.381F, 0.474F, -0.066F, 0.381F, 0.474F); // Gauntlet hole
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(3F, -3F, -2F, 1, 1, 1, 0F, -0.239F, -0.77F, -0.122F, 0.797F, -0.984F, -0.122F, 0.797F, -0.984F, -0.472F, -0.239F, -0.77F, -0.472F, -0.239F, 1.328F, -0.122F, 0.797F, 1.114F, -0.122F, 0.797F, 1.114F, -0.472F, -0.239F, 1.328F, -0.472F); // Gauntlet recess
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(4F, -3F, -2F, 1, 1, 1, 0F, -0.199F, -1.203F, -0.197F, -0.304F, -0.77F, -0.197F, -0.304F, -0.77F, 1.448F, -0.199F, -1.203F, 1.448F, -0.199F, 0.894F, -0.197F, -0.304F, 1.328F, -0.197F, -0.304F, 1.328F, 1.448F, -0.199F, 0.894F, 1.448F); // Wrist
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(4F, -3F, -2F, 1, 1, 1, 0F, -0.632F, -0.77F, -0.197F, 0.324F, -0.77F, -0.197F, 0.324F, -0.77F, 1.448F, -0.632F, -0.77F, 1.448F, -0.632F, 1.328F, -0.197F, 0.324F, 1.328F, -0.197F, 0.324F, 1.328F, 1.448F, -0.632F, 1.328F, 1.448F); // Wrist
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(5F, -3F, -2F, 1, 1, 1, 0F, -0.26F, -0.77F, -0.197F, -0.243F, -1.203F, -0.197F, -0.243F, -1.203F, 1.448F, -0.26F, -0.77F, 1.448F, -0.26F, 1.328F, -0.197F, -0.243F, 0.894F, -0.197F, -0.243F, 0.894F, 1.448F, -0.26F, 1.328F, 1.448F); // Wrist
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(5F, -3F, -2F, 1, 1, 1, 0F, -0.266F, -0.344F, -0.57F, 0.503F, -0.344F, -0.57F, 0.503F, -0.344F, 1.714F, -0.266F, -0.344F, 1.714F, -0.266F, 1.754F, -0.57F, 0.503F, 1.754F, -0.57F, 0.503F, 1.754F, 1.714F, -0.266F, 1.754F, 1.714F); // Hand
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(6F, -3F, -2F, 1, 1, 1, 0F, -0.439F, -0.397F, -0.677F, 0.357F, -0.397F, -0.677F, 0.357F, -0.397F, 1.608F, -0.439F, -0.397F, 1.608F, -0.439F, 0.474F, -0.677F, 0.357F, 0.474F, -0.677F, 0.357F, 0.474F, 1.608F, -0.439F, 0.474F, 1.608F); // Fingers front
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(6F, -2F, -2F, 1, 1, 1, 0F, -0.439F, -0.624F, -0.677F, 0.357F, -0.624F, -0.677F, 0.357F, -0.624F, 1.608F, -0.439F, -0.624F, 1.608F, -0.439F, 0.701F, -0.677F, 0.357F, 0.701F, -0.677F, 0.357F, 0.701F, 1.608F, -0.439F, 0.701F, 1.608F); // Fingers rear
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(5F, -3F, 0F, 1, 1, 1, 0F, -0.586F, -0.45F, -0.597F, 1.037F, -0.45F, -0.597F, 1.037F, -0.45F, 0.088F, -0.586F, -0.45F, 0.088F, -0.586F, 0.261F, -0.597F, 1.037F, 0.261F, -0.597F, 1.037F, 0.261F, 0.088F, -0.586F, 0.261F, 0.088F); // Thumb
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(5F, -3F, -2F, 1, 1, 1, 0F, -0.799F, -0.29F, -0.464F, 0.13F, -0.29F, -0.464F, 0.13F, -0.29F, -0.259F, -0.799F, -0.29F, -0.259F, -0.799F, 1.808F, -0.464F, 0.13F, 1.808F, -0.464F, 0.13F, 1.808F, -0.259F, -0.799F, 1.808F, -0.259F); // Hand seam
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(2F, -4F, -2F, 1, 1, 1, 0F, -0.269F, -0.48F, -0.56F, 1.701F, -0.48F, -0.56F, 1.701F, -0.48F, 1.672F, -0.269F, -0.48F, 1.672F, -0.269F, 0.482F, -0.56F, 1.701F, 0.482F, -0.56F, 1.701F, 0.482F, 1.672F, -0.269F, 0.482F, 1.672F); // Blaster housing
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(2F, -4F, -1F, 1, 1, 1, 0F, -0.482F, -0.522F, -0.253F, 0.485F, -0.106F, -0.253F, 0.485F, -0.106F, -0.022F, -0.482F, -0.522F, -0.022F, -0.482F, -0.051F, -0.253F, 0.805F, -0.051F, -0.253F, 0.805F, -0.051F, -0.022F, -0.482F, -0.051F, -0.022F); // Blaster housing ridge
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(2F, -4F, -2F, 1, 1, 1, 0F, -0.685F, -0.682F, -0.506F, -0.102F, -0.682F, -0.506F, -0.102F, -0.682F, 1.725F, -0.685F, -0.682F, 1.725F, -0.685F, 0.109F, -0.506F, -0.102F, 0.109F, -0.506F, -0.102F, 0.109F, 1.725F, -0.685F, 0.109F, 1.725F); // Blaster cooling rib
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(3F, -4F, -2F, 1, 1, 1, 0F, -0.218F, -0.682F, -0.506F, -0.569F, -0.682F, -0.506F, -0.569F, -0.682F, 1.725F, -0.218F, -0.682F, 1.725F, -0.218F, 0.109F, -0.506F, -0.569F, 0.109F, -0.506F, -0.569F, 0.109F, 1.725F, -0.218F, 0.109F, 1.725F); // Blaster cooling rib
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(3F, -4F, -2F, 1, 1, 1, 0F, -0.751F, -0.682F, -0.506F, -0.035F, -0.682F, -0.506F, -0.035F, -0.682F, 1.725F, -0.751F, -0.682F, 1.725F, -0.751F, 0.109F, -0.506F, -0.035F, 0.109F, -0.506F, -0.035F, 0.109F, 1.725F, -0.751F, 0.109F, 1.725F); // Blaster cooling rib
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(3F, -4F, -1F, 1, 1, 1, 0F, -0.645F, -0.426F, -0.456F, -0.089F, -0.426F, -0.456F, -0.089F, -0.426F, -0.224F, -0.645F, -0.426F, -0.224F, -0.645F, -0.158F, -0.456F, -0.089F, -0.158F, -0.456F, -0.089F, -0.158F, -0.224F, -0.645F, -0.158F, -0.224F); // Blaster charge light
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(3F, -4F, -2F, 1, 1, 1, 0F, -0.591F, -0.32F, -0.826F, 2.685F, -0.32F, -0.826F, 2.685F, -0.32F, 0.445F, -0.591F, -0.32F, 0.445F, -0.591F, -0.062F, -0.826F, 2.685F, -0.062F, -0.826F, 2.685F, -0.062F, 0.445F, -0.591F, -0.062F, 0.445F); // Blaster barrel
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(4F, -4F, -2F, 1, 1, 1, 0F, -0.615F, -0.256F, -0.762F, 0.127F, -0.256F, -0.762F, 0.127F, -0.256F, 0.509F, -0.615F, -0.256F, 0.509F, -0.615F, 0.376F, -0.762F, 0.127F, 0.376F, -0.762F, 0.127F, 0.376F, 0.509F, -0.615F, 0.376F, 0.509F); // Blaster barrel clamp
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(5F, -4F, -2F, 1, 1, 1, 0F, -0.831F, -0.256F, -0.762F, 0.045F, -0.256F, -0.762F, 0.045F, -0.256F, 0.509F, -0.831F, -0.256F, 0.509F, -0.831F, 0.002F, -0.762F, 0.045F, 0.002F, -0.762F, 0.045F, 0.002F, 0.509F, -0.831F, 0.002F, 0.509F); // Blaster barrel ring
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.685F, -0.256F, -0.762F, 0.218F, -0.256F, -0.762F, 0.218F, -0.256F, 0.509F, -0.685F, -0.256F, 0.509F, -0.685F, -0.584F, -0.762F, 0.218F, -0.584F, -0.762F, 0.218F, -0.584F, 0.509F, -0.685F, -0.584F, 0.509F); // Blaster muzzle top
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.685F, -0.842F, -0.762F, 0.218F, -0.842F, -0.762F, 0.218F, -0.842F, 0.509F, -0.685F, -0.842F, 0.509F, -0.685F, 0.002F, -0.762F, 0.218F, 0.002F, -0.762F, 0.218F, 0.002F, 0.509F, -0.685F, 0.002F, 0.509F); // Blaster muzzle bottom
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.685F, -0.416F, -0.762F, 0.218F, -0.416F, -0.762F, 0.218F, -0.416F, -0.078F, -0.685F, -0.416F, -0.078F, -0.685F, -0.158F, -0.762F, 0.218F, -0.158F, -0.762F, 0.218F, -0.158F, -0.078F, -0.685F, -0.158F, -0.078F); // Blaster muzzle side
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.685F, -0.416F, -0.349F, 0.218F, -0.416F, -0.349F, 0.218F, -0.416F, -0.491F, -0.685F, -0.416F, -0.491F, -0.685F, -0.158F, -0.349F, 0.218F, -0.158F, -0.349F, 0.218F, -0.158F, -0.491F, -0.685F, -0.158F, -0.491F); // Blaster muzzle side
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.685F, -0.416F, -0.922F, -0.187F, -0.416F, -0.922F, -0.187F, -0.416F, 0.349F, -0.685F, -0.416F, 0.349F, -0.685F, -0.158F, -0.922F, -0.187F, -0.158F, -0.922F, -0.187F, -0.158F, 0.349F, -0.685F, -0.158F, 0.349F); // Blaster emitter
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(3F, -4F, -1F, 1, 1, 1, 0F, -0.591F, -0.32F, -0.786F, 2.685F, -0.32F, -0.786F, 2.685F, -0.32F, 0.405F, -0.591F, -0.32F, 0.405F, -0.591F, -0.062F, -0.786F, 2.685F, -0.062F, -0.786F, 2.685F, -0.062F, 0.405F, -0.591F, -0.062F, 0.405F); // Blaster barrel
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(4F, -4F, -1F, 1, 1, 1, 0F, -0.615F, -0.256F, -0.722F, 0.127F, -0.256F, -0.722F, 0.127F, -0.256F, 0.469F, -0.615F, -0.256F, 0.469F, -0.615F, 0.376F, -0.722F, 0.127F, 0.376F, -0.722F, 0.127F, 0.376F, 0.469F, -0.615F, 0.376F, 0.469F); // Blaster barrel clamp
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		gunModel[38].addShapeBox(5F, -4F, -1F, 1, 1, 1, 0F, -0.831F, -0.256F, -0.722F, 0.045F, -0.256F, -0.722F, 0.045F, -0.256F, 0.469F, -0.831F, -0.256F, 0.469F, -0.831F, 0.002F, -0.722F, 0.045F, 0.002F, -0.722F, 0.045F, 0.002F, 0.469F, -0.831F, 0.002F, 0.469F); // Blaster barrel ring
		gunModel[38].setRotationPoint(0F, 0F, 0F);

		gunModel[39].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.685F, -0.256F, -0.722F, 0.218F, -0.256F, -0.722F, 0.218F, -0.256F, 0.469F, -0.685F, -0.256F, 0.469F, -0.685F, -0.584F, -0.722F, 0.218F, -0.584F, -0.722F, 0.218F, -0.584F, 0.469F, -0.685F, -0.584F, 0.469F); // Blaster muzzle top
		gunModel[39].setRotationPoint(0F, 0F, 0F);

		gunModel[40].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.685F, -0.842F, -0.722F, 0.218F, -0.842F, -0.722F, 0.218F, -0.842F, 0.469F, -0.685F, -0.842F, 0.469F, -0.685F, 0.002F, -0.722F, 0.218F, 0.002F, -0.722F, 0.218F, 0.002F, 0.469F, -0.685F, 0.002F, 0.469F); // Blaster muzzle bottom
		gunModel[40].setRotationPoint(0F, 0F, 0F);

		gunModel[41].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.685F, -0.416F, -0.722F, 0.218F, -0.416F, -0.722F, 0.218F, -0.416F, -0.118F, -0.685F, -0.416F, -0.118F, -0.685F, -0.158F, -0.722F, 0.218F, -0.158F, -0.722F, 0.218F, -0.158F, -0.118F, -0.685F, -0.158F, -0.118F); // Blaster muzzle side
		gunModel[41].setRotationPoint(0F, 0F, 0F);

		gunModel[42].addShapeBox(6F, -4F, 0F, 1, 1, 1, 0F, -0.685F, -0.416F, -0.309F, 0.218F, -0.416F, -0.309F, 0.218F, -0.416F, -0.531F, -0.685F, -0.416F, -0.531F, -0.685F, -0.158F, -0.309F, 0.218F, -0.158F, -0.309F, 0.218F, -0.158F, -0.531F, -0.685F, -0.158F, -0.531F); // Blaster muzzle side
		gunModel[42].setRotationPoint(0F, 0F, 0F);

		gunModel[43].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.685F, -0.416F, -0.882F, -0.187F, -0.416F, -0.882F, -0.187F, -0.416F, 0.309F, -0.685F, -0.416F, 0.309F, -0.685F, -0.158F, -0.882F, -0.187F, -0.158F, -0.882F, -0.187F, -0.158F, 0.309F, -0.685F, -0.158F, 0.309F); // Blaster emitter
		gunModel[43].setRotationPoint(0F, 0F, 0F);

		hasFlash = true;
		muzzleFlashPoint = new Vector3f(7.218F /16F, 3.371F /16F, 0.384F /16F);
		thirdPersonOffset = new Vector3f(-5F /16F, -1.5F /16F, 0F /16F);
		aimOffset = new Vector3f(-4F, 0.4F, -0.38F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
