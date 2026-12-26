// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthVaderHelmet

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthVaderHelmet extends ModelCustomArmour //Same as Filename
{
	int textureX = 256;
	int textureY = 128;

	public ModelDarthVaderHelmet() //Same as Filename
	{
		headModel = new ModelRendererTurbo[90];
		headModel[0] = new ModelRendererTurbo(this, 126, 0, textureX, textureY); // Inner shell
		headModel[1] = new ModelRendererTurbo(this, 86, 61, textureX, textureY); // Dome 1
		headModel[2] = new ModelRendererTurbo(this, 172, 77, textureX, textureY); // Dome front 1
		headModel[3] = new ModelRendererTurbo(this, 202, 77, textureX, textureY); // Dome back 1
		headModel[4] = new ModelRendererTurbo(this, 56, 38, textureX, textureY); // Dome 2
		headModel[5] = new ModelRendererTurbo(this, 0, 65, textureX, textureY); // Dome front 2
		headModel[6] = new ModelRendererTurbo(this, 126, 66, textureX, textureY); // Dome back 2
		headModel[7] = new ModelRendererTurbo(this, 64, 0, textureX, textureY); // Dome 3
		headModel[8] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Dome front 3
		headModel[9] = new ModelRendererTurbo(this, 142, 58, textureX, textureY); // Dome back 3
		headModel[10] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Dome 4
		headModel[11] = new ModelRendererTurbo(this, 50, 53, textureX, textureY); // Dome front 4
		headModel[12] = new ModelRendererTurbo(this, 96, 53, textureX, textureY); // Dome back 4
		headModel[13] = new ModelRendererTurbo(this, 186, 0, textureX, textureY); // Dome base
		headModel[14] = new ModelRendererTurbo(this, 44, 61, textureX, textureY); // Dome base back
		headModel[15] = new ModelRendererTurbo(this, 232, 75, textureX, textureY); // Seam filler
		headModel[16] = new ModelRendererTurbo(this, 232, 75, textureX, textureY); // Seam filler
		headModel[17] = new ModelRendererTurbo(this, 186, 58, textureX, textureY); // Crest top
		headModel[18] = new ModelRendererTurbo(this, 0, 117, textureX, textureY); // Crest front 1
		headModel[19] = new ModelRendererTurbo(this, 0, 117, textureX, textureY); // Crest back 1
		headModel[20] = new ModelRendererTurbo(this, 14, 117, textureX, textureY); // Crest front 2
		headModel[21] = new ModelRendererTurbo(this, 14, 117, textureX, textureY); // Crest back 2
		headModel[22] = new ModelRendererTurbo(this, 98, 117, textureX, textureY); // Crest front 3
		headModel[23] = new ModelRendererTurbo(this, 98, 117, textureX, textureY); // Crest back 3
		headModel[24] = new ModelRendererTurbo(this, 112, 117, textureX, textureY); // Crest front 4
		headModel[25] = new ModelRendererTurbo(this, 112, 117, textureX, textureY); // Crest back 4
		headModel[26] = new ModelRendererTurbo(this, 0, 117, textureX, textureY); // Crest back base
		headModel[27] = new ModelRendererTurbo(this, 112, 74, textureX, textureY); // Skirt 1 side
		headModel[28] = new ModelRendererTurbo(this, 142, 74, textureX, textureY); // Skirt 1 side
		headModel[29] = new ModelRendererTurbo(this, 112, 17, textureX, textureY); // Skirt 1 rear side
		headModel[30] = new ModelRendererTurbo(this, 242, 17, textureX, textureY); // Skirt 1 rear side
		headModel[31] = new ModelRendererTurbo(this, 162, 113, textureX, textureY); // Skirt 1 rear corner
		headModel[32] = new ModelRendererTurbo(this, 176, 113, textureX, textureY); // Skirt 1 rear corner
		headModel[33] = new ModelRendererTurbo(this, 224, 103, textureX, textureY); // Skirt 1 back
		headModel[34] = new ModelRendererTurbo(this, 228, 57, textureX, textureY); // Skirt 2 side
		headModel[35] = new ModelRendererTurbo(this, 34, 79, textureX, textureY); // Skirt 2 side
		headModel[36] = new ModelRendererTurbo(this, 224, 108, textureX, textureY); // Skirt 2 rear side
		headModel[37] = new ModelRendererTurbo(this, 240, 108, textureX, textureY); // Skirt 2 rear side
		headModel[38] = new ModelRendererTurbo(this, 50, 114, textureX, textureY); // Skirt 2 rear corner
		headModel[39] = new ModelRendererTurbo(this, 84, 114, textureX, textureY); // Skirt 2 rear corner
		headModel[40] = new ModelRendererTurbo(this, 56, 99, textureX, textureY); // Skirt 2 back
		headModel[41] = new ModelRendererTurbo(this, 0, 81, textureX, textureY); // Skirt 3 side
		headModel[42] = new ModelRendererTurbo(this, 172, 84, textureX, textureY); // Skirt 3 side
		headModel[43] = new ModelRendererTurbo(this, 0, 105, textureX, textureY); // Skirt 3 rear side
		headModel[44] = new ModelRendererTurbo(this, 144, 105, textureX, textureY); // Skirt 3 rear side
		headModel[45] = new ModelRendererTurbo(this, 190, 114, textureX, textureY); // Skirt 3 rear corner
		headModel[46] = new ModelRendererTurbo(this, 204, 114, textureX, textureY); // Skirt 3 rear corner
		headModel[47] = new ModelRendererTurbo(this, 34, 74, textureX, textureY); // Skirt 3 back
		headModel[48] = new ModelRendererTurbo(this, 84, 103, textureX, textureY); // Brow 1
		headModel[49] = new ModelRendererTurbo(this, 198, 103, textureX, textureY); // Brow 1
		headModel[50] = new ModelRendererTurbo(this, 62, 88, textureX, textureY); // Brow 2
		headModel[51] = new ModelRendererTurbo(this, 90, 92, textureX, textureY); // Brow 2
		headModel[52] = new ModelRendererTurbo(this, 200, 84, textureX, textureY); // Brow 3
		headModel[53] = new ModelRendererTurbo(this, 228, 84, textureX, textureY); // Brow 3
		headModel[54] = new ModelRendererTurbo(this, 118, 99, textureX, textureY); // Brow 4
		headModel[55] = new ModelRendererTurbo(this, 172, 101, textureX, textureY); // Brow 4
		headModel[56] = new ModelRendererTurbo(this, 220, 33, textureX, textureY); // Eye panel
		headModel[57] = new ModelRendererTurbo(this, 220, 41, textureX, textureY); // Eye rim
		headModel[58] = new ModelRendererTurbo(this, 220, 41, textureX, textureY); // Eye rim
		headModel[59] = new ModelRendererTurbo(this, 220, 49, textureX, textureY); // Eye rim
		headModel[60] = new ModelRendererTurbo(this, 220, 49, textureX, textureY); // Eye rim
		headModel[61] = new ModelRendererTurbo(this, 0, 73, textureX, textureY); // Eye rim
		headModel[62] = new ModelRendererTurbo(this, 0, 73, textureX, textureY); // Eye rim
		headModel[63] = new ModelRendererTurbo(this, 118, 92, textureX, textureY); // Lens
		headModel[64] = new ModelRendererTurbo(this, 200, 96, textureX, textureY); // Lens
		headModel[65] = new ModelRendererTurbo(this, 228, 96, textureX, textureY); // Lens
		headModel[66] = new ModelRendererTurbo(this, 28, 97, textureX, textureY); // Lens
		headModel[67] = new ModelRendererTurbo(this, 0, 98, textureX, textureY); // Lens
		headModel[68] = new ModelRendererTurbo(this, 0, 98, textureX, textureY); // Lens
		headModel[69] = new ModelRendererTurbo(this, 28, 104, textureX, textureY); // Nose bridge
		headModel[70] = new ModelRendererTurbo(this, 80, 73, textureX, textureY); // Nose
		headModel[71] = new ModelRendererTurbo(this, 50, 104, textureX, textureY); // Nose tip
		headModel[72] = new ModelRendererTurbo(this, 112, 28, textureX, textureY); // Cheek plate
		headModel[73] = new ModelRendererTurbo(this, 166, 33, textureX, textureY); // Cheek plate
		headModel[74] = new ModelRendererTurbo(this, 70, 104, textureX, textureY); // Mouth tube
		headModel[75] = new ModelRendererTurbo(this, 126, 111, textureX, textureY); // Mouth tube
		headModel[76] = new ModelRendererTurbo(this, 56, 17, textureX, textureY); // Mouth grille
		headModel[77] = new ModelRendererTurbo(this, 40, 69, textureX, textureY); // Mouth bar
		headModel[78] = new ModelRendererTurbo(this, 146, 92, textureX, textureY); // Side tube
		headModel[79] = new ModelRendererTurbo(this, 146, 92, textureX, textureY); // Side tube
		headModel[80] = new ModelRendererTurbo(this, 166, 66, textureX, textureY); // Tusk
		headModel[81] = new ModelRendererTurbo(this, 166, 66, textureX, textureY); // Tusk
		headModel[82] = new ModelRendererTurbo(this, 62, 79, textureX, textureY); // Tusk
		headModel[83] = new ModelRendererTurbo(this, 62, 79, textureX, textureY); // Tusk
		headModel[84] = new ModelRendererTurbo(this, 110, 111, textureX, textureY); // Tusk
		headModel[85] = new ModelRendererTurbo(this, 110, 111, textureX, textureY); // Tusk
		headModel[86] = new ModelRendererTurbo(this, 0, 17, textureX, textureY); // Chin vent
		headModel[87] = new ModelRendererTurbo(this, 186, 17, textureX, textureY); // Jaw
		headModel[88] = new ModelRendererTurbo(this, 0, 48, textureX, textureY); // Throat
		headModel[89] = new ModelRendererTurbo(this, 0, 39, textureX, textureY); // Neck flare

		headModel[0].addShapeBox(-4.55F, -7.6F, -4.6F, 15, 13, 15, 0F, 0F, 0F, 0F, -5.9F, 0F, 0F, -5.9F, 0F, -5.85F, 0F, 0F, -5.85F, 0F, -5.35F, 0F, -5.9F, -5.35F, 0F, -5.9F, -5.35F, -5.85F, 0F, -5.35F, -5.85F); // Inner shell
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-3F, -10.55F, -2.4F, 11, 3, 9, 0F, -1.3F, 0F, -0.7F, -6.3F, 0F, -0.7F, -6.3F, 0F, -4.7F, -1.3F, 0F, -4.7F, 0F, -2.65F, 0F, -5F, -2.65F, 0F, -5F, -2.65F, -3.9F, 0F, -2.65F, -3.9F); // Dome 1
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-3F, -10.55F, -3.9F, 11, 3, 4, 0F, -2.2F, 0F, -1.3F, -7.2F, 0F, -1.3F, -6.3F, 0F, -1.8F, -1.3F, 0F, -1.8F, -1.5F, -2.65F, 0F, -6.5F, -2.65F, 0F, -5F, -2.65F, -2.5F, 0F, -2.65F, -2.5F); // Dome front 1
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-3F, -10.55F, 1.9F, 11, 3, 4, 0F, -1.3F, 0F, 0F, -6.3F, 0F, 0F, -7.2F, 0F, -3.1F, -2.2F, 0F, -3.1F, 0F, -2.65F, -0.8F, -5F, -2.65F, -0.8F, -6.5F, -2.65F, -1.7F, -1.5F, -2.65F, -1.7F); // Dome back 1
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-4.15F, -10.2F, -3.15F, 15, 3, 12, 0F, -1.15F, 0F, -0.75F, -7.85F, 0F, -0.75F, -7.85F, 0F, -6.15F, -1.15F, 0F, -6.15F, 0F, -2.15F, 0F, -6.7F, -2.15F, 0F, -6.7F, -2.15F, -5.45F, 0F, -2.15F, -5.45F); // Dome 2
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-4.15F, -10.2F, -5.05F, 15, 3, 5, 0F, -2.65F, 0F, -1.15F, -9.35F, 0F, -1.15F, -7.85F, 0F, -2.35F, -1.15F, 0F, -2.35F, -1.9F, -2.15F, 0F, -8.6F, -2.15F, 0F, -6.7F, -2.15F, -3.1F, 0F, -2.15F, -3.1F); // Dome front 2
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-4.15F, -10.2F, 2.7F, 15, 3, 5, 0F, -1.15F, 0F, 0F, -7.85F, 0F, 0F, -9.35F, 0F, -3.5F, -2.65F, 0F, -3.5F, 0F, -2.15F, -0.7F, -6.7F, -2.15F, -0.7F, -8.6F, -2.15F, -2.4F, -1.9F, -2.15F, -2.4F); // Dome back 2
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(-4.8F, -9.35F, -3.7F, 17, 3, 14, 0F, -0.65F, 0F, -0.55F, -8.05F, 0F, -0.55F, -8.05F, 0F, -6.9F, -0.65F, 0F, -6.9F, 0F, -1.9F, 0F, -7.4F, -1.9F, 0F, -7.4F, -1.9F, -6.35F, 0F, -1.9F, -6.35F); // Dome 3
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-4.8F, -9.35F, -5.7F, 17, 3, 5, 0F, -2.55F, 0F, -0.65F, -9.95F, 0F, -0.65F, -8.05F, 0F, -2.45F, -0.65F, 0F, -2.45F, -2F, -1.9F, 0F, -9.4F, -1.9F, 0F, -7.4F, -1.9F, -3F, 0F, -1.9F, -3F); // Dome front 3
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(-4.8F, -9.35F, 3.4F, 17, 3, 5, 0F, -0.65F, 0F, 0F, -8.05F, 0F, 0F, -9.95F, 0F, -3.1F, -2.55F, 0F, -3.1F, 0F, -1.9F, -0.55F, -7.4F, -1.9F, -0.55F, -9.4F, -1.9F, -2.45F, -2F, -1.9F, -2.45F); // Dome back 3
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(-5.05F, -8.25F, -3.9F, 18, 3, 14, 0F, -0.25F, 0F, -0.2F, -8.15F, 0F, -0.2F, -8.15F, 0F, -6.15F, -0.25F, 0F, -6.15F, 0F, -1.75F, 0F, -7.9F, -1.75F, 0F, -7.9F, -1.75F, -6F, 0F, -1.75F, -6F); // Dome 4
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(-5.05F, -8.25F, -5.9F, 18, 3, 5, 0F, -2.25F, 0F, -0.2F, -10.15F, 0F, -0.2F, -8.15F, 0F, -2.8F, -0.25F, 0F, -2.8F, -2F, -1.75F, 0F, -9.9F, -1.75F, 0F, -7.9F, -1.75F, -3F, 0F, -1.75F, -3F); // Dome front 4
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(-5.05F, -8.25F, 3.95F, 18, 3, 5, 0F, -0.25F, 0F, 0F, -8.15F, 0F, 0F, -10.15F, 0F, -3F, -2.25F, 0F, -3F, 0F, -1.75F, -0.15F, -7.9F, -1.75F, -0.15F, -9.9F, -1.75F, -2.85F, -2F, -1.75F, -2.85F); // Dome back 4
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(-5.05F, -7F, -4.6F, 16, 3, 14, 0F, 0F, 0F, 0F, -5.9F, 0F, 0F, -5.9F, 0F, -5.3F, 0F, 0F, -5.3F, -0.15F, -1.2F, -0.6F, -6.05F, -1.2F, -0.6F, -6.05F, -1.2F, -5.45F, -0.15F, -1.2F, -5.45F); // Dome base
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(-5.05F, -7F, 3.95F, 16, 3, 5, 0F, 0F, 0F, -0.15F, -5.9F, 0F, -0.15F, -7.9F, 0F, -2.85F, -2F, 0F, -2.85F, -0.15F, -1.2F, 0F, -6.05F, -1.2F, 0F, -8F, -1.2F, -3.05F, -2.1F, -1.2F, -3.05F); // Dome base back
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(-5.32F, -6.15F, -4.1F, 1, 2, 7, 0F, 0F, 0F, 0F, -0.48F, 0F, 0F, -0.48F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, -0.85F, 0F, -0.48F, -0.85F, 0F, -0.48F, -0.85F, -0.4F, 0F, -0.85F, -0.4F); // Seam filler
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(4.8F, -6.15F, -4.1F, 1, 2, 7, 0F, 0F, 0F, 0F, -0.48F, 0F, 0F, -0.48F, 0F, -0.4F, 0F, 0F, -0.4F, 0F, -0.85F, 0F, -0.48F, -0.85F, 0F, -0.48F, -0.85F, -0.4F, 0F, -0.85F, -0.4F); // Seam filler
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(-0.55F, -10.74F, -2.65F, 4, 2, 17, 0F, 0F, 0F, 0F, -2.9F, 0F, 0F, -2.9F, 0F, -11.5F, 0F, 0F, -11.5F, 0F, -1.66F, 0F, -2.9F, -1.66F, 0F, -2.9F, -1.66F, -11.5F, 0F, -1.66F, -11.5F); // Crest top
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(-0.55F, -10.74F, -4.09F, 4, 5, 3, 0F, 0F, 0F, -1.44F, -2.9F, 0F, -1.44F, -2.9F, -0.19F, -0.71F, 0F, -0.19F, -0.71F, 0F, -4.46F, 0F, -2.9F, -4.46F, 0F, -2.9F, -4.46F, -2.01F, 0F, -4.46F, -2.01F); // Crest front 1
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(-0.55F, -10.74F, 2F, 4, 5, 3, 0F, 0F, -0.19F, 0F, -2.9F, -0.19F, 0F, -2.9F, 0F, -2.15F, 0F, 0F, -2.15F, 0F, -4.46F, -1.4F, -2.9F, -4.46F, -1.4F, -2.9F, -4.46F, -0.61F, 0F, -4.46F, -0.61F); // Crest back 1
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(-0.55F, -10.2F, -5.24F, 4, 5, 3, 0F, 0F, 0F, -1.15F, -2.9F, 0F, -1.15F, -2.9F, 0F, -0.86F, 0F, 0F, -0.86F, 0F, -4.15F, 0F, -2.9F, -4.15F, 0F, -2.9F, -4.15F, -2.01F, 0F, -4.15F, -2.01F); // Crest front 2
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(-0.55F, -10.2F, 3.4F, 4, 5, 3, 0F, 0F, 0F, 0F, -2.9F, 0F, 0F, -2.9F, 0F, -2.01F, 0F, 0F, -2.01F, 0F, -4.15F, -1.1F, -2.9F, -4.15F, -1.1F, -2.9F, -4.15F, -0.91F, 0F, -4.15F, -0.91F); // Crest back 2
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(-0.55F, -9.35F, -5.89F, 4, 4, 3, 0F, 0F, 0F, -0.65F, -2.9F, 0F, -0.65F, -2.9F, 0F, -1.36F, 0F, 0F, -1.36F, 0F, -2.9F, 0F, -2.9F, -2.9F, 0F, -2.9F, -2.9F, -2.01F, 0F, -2.9F, -2.01F); // Crest front 3
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(-0.55F, -9.35F, 4.5F, 4, 4, 3, 0F, 0F, 0F, 0F, -2.9F, 0F, 0F, -2.9F, 0F, -2.01F, 0F, 0F, -2.01F, 0F, -2.9F, -0.65F, -2.9F, -2.9F, -0.65F, -2.9F, -2.9F, -1.36F, 0F, -2.9F, -1.36F); // Crest back 3
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(-0.55F, -8.25F, -6.09F, 4, 4, 3, 0F, 0F, 0F, -0.2F, -2.9F, 0F, -0.2F, -2.9F, 0F, -1.81F, 0F, 0F, -1.81F, 0F, -2.75F, 0F, -2.9F, -2.75F, 0F, -2.9F, -2.75F, -2.01F, 0F, -2.75F, -2.01F); // Crest front 4
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(-0.55F, -8.25F, 5.15F, 4, 4, 3, 0F, 0F, 0F, 0F, -2.9F, 0F, 0F, -2.9F, 0F, -2.01F, 0F, 0F, -2.01F, 0F, -2.75F, -0.15F, -2.9F, -2.75F, -0.15F, -2.9F, -2.75F, -1.86F, 0F, -2.75F, -1.86F); // Crest back 4
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(-0.55F, -7F, 5.6F, 4, 5, 3, 0F, 0F, 0F, 0F, -2.9F, 0F, 0F, -2.9F, 0F, -2.27F, 0F, 0F, -2.27F, 0F, -3.5F, 0F, -2.9F, -3.5F, 0F, -2.9F, -3.5F, -2.27F, 0F, -3.5F, -2.27F); // Crest back base
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(-5.95F, -7.05F, -4.85F, 1, 4, 14, 0F, -0.85F, 0F, 0F, 0.15F, 0F, 0F, -0.3F, -0.7F, -6.85F, -0.4F, -0.7F, -6.85F, -0.45F, -2.15F, -0.6F, -0.25F, -2.15F, -0.6F, -0.7F, -1.55F, -6.75F, 0F, -1.55F, -6.75F); // Skirt 1 side
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(4.8F, -7.05F, -4.85F, 1, 4, 14, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.25F, -0.7F, -6.85F, -0.45F, -0.7F, -6.85F, -0.4F, -2.15F, -0.6F, -0.3F, -2.15F, -0.6F, 0.15F, -1.55F, -6.75F, -0.85F, -1.55F, -6.75F); // Skirt 1 side
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(-5.95F, -6.35F, 2.3F, 1, 4, 6, 0F, -0.4F, 0F, 0F, -0.3F, 0F, 0F, 0.27F, -0.4F, -3.52F, -1.05F, -0.4F, -3.3F, 0F, -2.25F, -0.1F, -0.7F, -2.25F, -0.1F, -0.13F, -1.9F, -3.07F, -0.65F, -1.9F, -2.85F); // Skirt 1 rear side
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(4.68F, -6.35F, 2.3F, 1, 4, 6, 0F, -0.57F, 0F, 0F, -0.13F, 0F, 0F, -0.78F, -0.4F, -3.3F, 0F, -0.4F, -3.52F, -0.97F, -2.25F, -0.1F, 0.27F, -2.25F, -0.1F, -0.38F, -1.9F, -2.85F, -0.4F, -1.9F, -3.07F); // Skirt 1 rear side
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(-5.3F, -5.95F, 4.78F, 1, 4, 6, 0F, -0.4F, 0F, -0.22F, -0.38F, 0F, 0F, 1.5F, -0.15F, -4.63F, -2.5F, -0.15F, -4.33F, 0F, -2.3F, -0.67F, -0.78F, -2.3F, -0.45F, 1.2F, -2.15F, -4.13F, -2.2F, -2.15F, -3.83F); // Skirt 1 rear corner
		headModel[31].setRotationPoint(0F, 0F, 0F);

		headModel[32].addShapeBox(2.8F, -5.95F, 4.78F, 1, 4, 6, 0F, -1.88F, 0F, 0F, 1.1F, 0F, -0.22F, -1F, -0.15F, -4.33F, 0F, -0.15F, -4.63F, -2.28F, -2.3F, -0.45F, 1.5F, -2.3F, -0.67F, -0.7F, -2.15F, -3.83F, -0.3F, -2.15F, -4.13F); // Skirt 1 rear corner
		headModel[32].setRotationPoint(0F, 0F, 0F);

		headModel[33].addShapeBox(-3.1F, -5.8F, 6.15F, 12, 4, 1, 0F, -0.3F, 0F, 0F, -6.1F, 0F, 0F, -6.1F, 0F, -0.7F, -0.3F, 0F, -0.7F, 0F, -2.3F, -0.5F, -5.8F, -2.3F, -0.5F, -5.8F, -2.3F, -0.2F, 0F, -2.3F, -0.2F); // Skirt 1 back
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(-6.5F, -5.2F, -4.25F, 1, 5, 13, 0F, -1F, 0F, 0F, 0.3F, 0F, 0F, -0.15F, -0.6F, -6.35F, -0.55F, -0.6F, -6.35F, -0.4F, -3F, -0.35F, -0.3F, -3F, -0.35F, -0.7F, -2.55F, -6.25F, 0F, -2.55F, -6.25F); // Skirt 2 side
		headModel[34].setRotationPoint(0F, 0F, 0F);

		headModel[35].addShapeBox(5.2F, -5.2F, -4.25F, 1, 5, 13, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.25F, -0.6F, -6.35F, -0.45F, -0.6F, -6.35F, -0.6F, -3F, -0.35F, -0.1F, -3F, -0.35F, 0.3F, -2.55F, -6.25F, -1F, -2.55F, -6.25F); // Skirt 2 side
		headModel[35].setRotationPoint(0F, 0F, 0F);

		headModel[36].addShapeBox(-6.5F, -4.6F, 2.4F, 1, 4, 7, 0F, -0.55F, 0F, 0F, -0.15F, 0F, 0F, 0.42F, -0.35F, -4.17F, -1.2F, -0.35F, -3.95F, 0F, -2.15F, -0.1F, -0.7F, -2.15F, -0.1F, -0.08F, -1.8F, -3.67F, -0.7F, -1.8F, -3.45F); // Skirt 2 rear side
		headModel[36].setRotationPoint(0F, 0F, 0F);

		headModel[37].addShapeBox(5.08F, -4.6F, 2.4F, 1, 4, 7, 0F, -0.57F, 0F, 0F, -0.13F, 0F, 0F, -0.78F, -0.35F, -3.95F, 0F, -0.35F, -4.17F, -1.12F, -2.15F, -0.1F, 0.42F, -2.15F, -0.1F, -0.28F, -1.8F, -3.45F, -0.5F, -1.8F, -3.67F); // Skirt 2 rear side
		headModel[37].setRotationPoint(0F, 0F, 0F);

		headModel[38].addShapeBox(-5.8F, -4.25F, 5.23F, 1, 4, 6, 0F, -0.5F, 0F, -0.22F, -0.28F, 0F, 0F, 1.7F, -0.15F, -4.58F, -2.7F, -0.15F, -4.28F, 0F, -2.15F, -0.72F, -0.78F, -2.15F, -0.5F, 1.4F, -1.95F, -4.03F, -2.4F, -1.95F, -3.73F); // Skirt 2 rear corner
		headModel[38].setRotationPoint(0F, 0F, 0F);

		headModel[39].addShapeBox(3.1F, -4.25F, 5.23F, 1, 4, 6, 0F, -1.98F, 0F, 0F, 1.2F, 0F, -0.22F, -1F, -0.15F, -4.28F, 0F, -0.15F, -4.58F, -2.48F, -2.15F, -0.5F, 1.7F, -2.15F, -0.72F, -0.7F, -1.95F, -3.73F, -0.3F, -1.95F, -4.03F); // Skirt 2 rear corner
		headModel[39].setRotationPoint(0F, 0F, 0F);

		headModel[40].addShapeBox(-3.4F, -4.1F, 6.65F, 13, 4, 1, 0F, -0.3F, 0F, 0F, -6.5F, 0F, 0F, -6.5F, 0F, -0.7F, -0.3F, 0F, -0.7F, 0F, -2.1F, -0.55F, -6.2F, -2.1F, -0.55F, -6.2F, -2.1F, -0.15F, 0F, -2.1F, -0.15F); // Skirt 2 back
		headModel[40].setRotationPoint(0F, 0F, 0F);

		headModel[41].addShapeBox(-7.05F, -3.2F, -3.9F, 1, 4, 13, 0F, -0.95F, 0F, 0F, 0.25F, 0F, 0F, -0.15F, -0.45F, -6.6F, -0.55F, -0.45F, -6.6F, -0.4F, -2.25F, -0.3F, -0.3F, -2.25F, -0.3F, -0.7F, -1.85F, -6.5F, 0F, -1.85F, -6.5F); // Skirt 3 side
		headModel[41].setRotationPoint(0F, 0F, 0F);

		headModel[42].addShapeBox(5.8F, -3.2F, -3.9F, 1, 4, 13, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.3F, -0.45F, -6.6F, -0.4F, -0.45F, -6.6F, -0.55F, -2.25F, -0.3F, -0.15F, -2.25F, -0.3F, 0.25F, -1.85F, -6.5F, -0.95F, -1.85F, -6.5F); // Skirt 3 side
		headModel[42].setRotationPoint(0F, 0F, 0F);

		headModel[43].addShapeBox(-7.05F, -2.75F, 2.5F, 1, 4, 8, 0F, -0.55F, 0F, 0F, -0.15F, 0F, 0F, 0.47F, -0.35F, -4.77F, -1.25F, -0.35F, -4.55F, 0F, -2.3F, -0.1F, -0.7F, -2.3F, -0.1F, -0.03F, -2F, -4.32F, -0.75F, -2F, -4.1F); // Skirt 3 rear side
		headModel[43].setRotationPoint(0F, 0F, 0F);

		headModel[44].addShapeBox(5.58F, -2.75F, 2.5F, 1, 4, 8, 0F, -0.62F, 0F, 0F, -0.08F, 0F, 0F, -0.78F, -0.35F, -4.55F, 0F, -0.35F, -4.77F, -1.17F, -2.3F, -0.1F, 0.47F, -2.3F, -0.1F, -0.28F, -2F, -4.1F, -0.5F, -2F, -4.32F); // Skirt 3 rear side
		headModel[44].setRotationPoint(0F, 0F, 0F);

		headModel[45].addShapeBox(-6.3F, -2.4F, 5.73F, 1, 4, 6, 0F, -0.5F, 0F, -0.22F, -0.28F, 0F, 0F, 1.9F, -0.2F, -4.53F, -2.9F, -0.2F, -4.23F, 0F, -2.35F, -0.67F, -0.78F, -2.35F, -0.45F, 1.6F, -2.15F, -3.98F, -2.6F, -2.15F, -3.68F); // Skirt 3 rear corner
		headModel[45].setRotationPoint(0F, 0F, 0F);

		headModel[46].addShapeBox(3.4F, -2.4F, 5.73F, 1, 4, 6, 0F, -2.18F, 0F, 0F, 1.4F, 0F, -0.22F, -1F, -0.2F, -4.23F, 0F, -0.2F, -4.53F, -2.68F, -2.35F, -0.45F, 1.9F, -2.35F, -0.67F, -0.7F, -2.15F, -3.68F, -0.3F, -2.15F, -3.98F); // Skirt 3 rear corner
		headModel[46].setRotationPoint(0F, 0F, 0F);

		headModel[47].addShapeBox(-3.7F, -2.2F, 7.2F, 15, 4, 1, 0F, -0.3F, 0F, 0F, -7.9F, 0F, 0F, -7.9F, 0F, -0.7F, -0.3F, 0F, -0.7F, 0F, -2.35F, -0.55F, -7.6F, -2.35F, -0.55F, -7.6F, -2.35F, -0.15F, 0F, -2.35F, -0.15F); // Skirt 3 back
		headModel[47].setRotationPoint(0F, 0F, 0F);

		headModel[48].addShapeBox(-1.2F, -7.92F, -6.35F, 5, 3, 8, 0F, 0F, 0F, -0.05F, -3.8F, -0.3F, 0F, -3.8F, -0.3F, -6.15F, 0F, 0F, -6.05F, 0F, -2.38F, -0.05F, -3.8F, -2.06F, 0F, -3.8F, -2.06F, -6.15F, 0F, -2.38F, -6.05F); // Brow 1
		headModel[48].setRotationPoint(0F, 0F, 0F);

		headModel[49].addShapeBox(0F, -7.92F, -6.35F, 5, 3, 8, 0F, 0F, -0.3F, 0F, -3.8F, 0F, -0.05F, -3.8F, 0F, -6.05F, 0F, -0.3F, -6.15F, 0F, -2.06F, 0F, -3.8F, -2.38F, -0.05F, -3.8F, -2.38F, -6.05F, 0F, -2.06F, -6.15F); // Brow 1
		headModel[49].setRotationPoint(0F, 0F, 0F);

		headModel[50].addShapeBox(-2.6F, -8F, -6.3F, 6, 3, 8, 0F, 0F, 0F, -0.22F, -4.6F, -0.08F, 0F, -4.6F, -0.08F, -6.2F, 0F, 0F, -6.1F, 0F, -2.32F, -0.22F, -4.6F, -2.3F, 0F, -4.6F, -2.3F, -6.2F, 0F, -2.32F, -6.1F); // Brow 2
		headModel[50].setRotationPoint(0F, 0F, 0F);

		headModel[51].addShapeBox(1.2F, -8F, -6.3F, 6, 3, 8, 0F, 0F, -0.08F, 0F, -4.6F, 0F, -0.22F, -4.6F, 0F, -6.1F, 0F, -0.08F, -6.2F, 0F, -2.3F, 0F, -4.6F, -2.32F, -0.22F, -4.6F, -2.32F, -6.1F, 0F, -2.3F, -6.2F); // Brow 2
		headModel[51].setRotationPoint(0F, 0F, 0F);

		headModel[52].addShapeBox(-4F, -8F, -6.08F, 7, 5, 7, 0F, 0F, -0.25F, -0.46F, -5.6F, 0F, 0F, -5.6F, 0F, -5.42F, 0F, -0.25F, -5.32F, 0F, -3.7F, -0.46F, -5.6F, -4.32F, 0F, -5.6F, -4.32F, -5.42F, 0F, -3.7F, -5.32F); // Brow 3
		headModel[52].setRotationPoint(0F, 0F, 0F);

		headModel[53].addShapeBox(2.6F, -8F, -6.08F, 7, 5, 7, 0F, 0F, 0F, 0F, -5.6F, -0.25F, -0.46F, -5.6F, -0.25F, -5.32F, 0F, 0F, -5.42F, 0F, -4.32F, 0F, -5.6F, -3.7F, -0.46F, -5.6F, -3.7F, -5.32F, 0F, -4.32F, -5.42F); // Brow 3
		headModel[53].setRotationPoint(0F, 0F, 0F);

		headModel[54].addShapeBox(-5F, -7.75F, -5.62F, 8, 7, 5, 0F, 0F, -0.65F, -0.9F, -7F, 0F, 0F, -7F, 0F, -3.88F, 0F, -0.65F, -3.78F, 0F, -4.6F, -0.9F, -7F, -5.95F, 0F, -7F, -5.95F, -3.88F, 0F, -4.6F, -3.78F); // Brow 4
		headModel[54].setRotationPoint(0F, 0F, 0F);

		headModel[55].addShapeBox(4F, -7.75F, -5.62F, 8, 7, 5, 0F, 0F, 0F, 0F, -7F, -0.65F, -0.9F, -7F, -0.65F, -3.78F, 0F, 0F, -3.88F, 0F, -5.95F, 0F, -7F, -4.6F, -0.9F, -7F, -4.6F, -3.78F, 0F, -5.95F, -3.88F); // Brow 4
		headModel[55].setRotationPoint(0F, 0F, 0F);

		headModel[56].addShapeBox(-3.75F, -7.4F, -4.95F, 15, 6, 2, 0F, 0F, 0F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -1.45F, 0F, 0F, -1.45F, -0.05F, -3.2F, 0F, -7.55F, -3.2F, 0F, -7.55F, -3.2F, -1.45F, -0.05F, -3.2F, -1.45F); // Eye panel
		headModel[56].setRotationPoint(0F, 0F, 0F);

		headModel[57].addShapeBox(-3.68F, -7.22F, -5.3F, 14, 5, 3, 0F, -0.965F, -0.091F, 0F, -11.645F, -0.091F, 0F, -11.593F, 0F, -2.4F, -0.913F, 0F, -2.4F, -0.116F, -4.244F, 0F, -10.796F, -4.244F, 0F, -10.68F, -4.285F, -2.4F, 0F, -4.285F, -2.4F); // Eye rim
		headModel[57].setRotationPoint(0F, 0F, 0F);

		headModel[58].addShapeBox(0.36F, -7.22F, -5.3F, 14, 5, 3, 0F, -0.965F, -0.091F, 0F, -11.645F, -0.091F, 0F, -11.593F, 0F, -2.4F, -0.913F, 0F, -2.4F, -0.116F, -4.244F, 0F, -10.796F, -4.244F, 0F, -10.68F, -4.285F, -2.4F, 0F, -4.285F, -2.4F); // Eye rim
		headModel[58].setRotationPoint(0F, 0F, 0F);

		headModel[59].addShapeBox(-3.68F, -6.505F, -5.3F, 14, 5, 3, 0F, -0.116F, -0.041F, 0F, -10.796F, -0.041F, 0F, -10.68F, 0F, -2.4F, 0F, 0F, -2.4F, -0.116F, -3.871F, 0F, -10.796F, -3.871F, 0F, -10.68F, -3.83F, -2.4F, 0F, -3.83F, -2.4F); // Eye rim
		headModel[59].setRotationPoint(0F, 0F, 0F);

		headModel[60].addShapeBox(0.36F, -6.505F, -5.3F, 14, 5, 3, 0F, -0.116F, -0.041F, 0F, -10.796F, -0.041F, 0F, -10.68F, 0F, -2.4F, 0F, 0F, -2.4F, -0.116F, -3.871F, 0F, -10.796F, -3.871F, 0F, -10.68F, -3.83F, -2.4F, 0F, -3.83F, -2.4F); // Eye rim
		headModel[60].setRotationPoint(0F, 0F, 0F);

		headModel[61].addShapeBox(-3.68F, -5.376F, -5.3F, 14, 5, 3, 0F, -0.116F, 0F, 0F, -10.796F, 0F, 0F, -10.68F, -0.041F, -2.4F, 0F, -0.041F, -2.4F, -0.965F, -4.335F, 0F, -11.645F, -4.335F, 0F, -11.593F, -4.244F, -2.4F, -0.913F, -4.244F, -2.4F); // Eye rim
		headModel[61].setRotationPoint(0F, 0F, 0F);

		headModel[62].addShapeBox(0.36F, -5.376F, -5.3F, 14, 5, 3, 0F, -0.116F, 0F, 0F, -10.796F, 0F, 0F, -10.68F, -0.041F, -2.4F, 0F, -0.041F, -2.4F, -0.965F, -4.335F, 0F, -11.645F, -4.335F, 0F, -11.593F, -4.244F, -2.4F, -0.913F, -4.244F, -2.4F); // Eye rim
		headModel[62].setRotationPoint(0F, 0F, 0F);

		headModel[63].addShapeBox(-3.34F, -6.94F, -5.72F, 11, 4, 3, 0F, -0.88F, -0.265F, 0F, -9.24F, -0.265F, 0F, -9.086F, 0F, -2.48F, -0.726F, 0F, -2.48F, -0.343F, -3.32F, 0F, -8.703F, -3.32F, 0F, -8.36F, -3.439F, -2.48F, 0F, -3.439F, -2.48F); // Lens
		headModel[63].setRotationPoint(0F, 0F, 0F);

		headModel[64].addShapeBox(0.7F, -6.94F, -5.72F, 11, 4, 3, 0F, -0.88F, -0.265F, 0F, -9.24F, -0.265F, 0F, -9.086F, 0F, -2.48F, -0.726F, 0F, -2.48F, -0.343F, -3.32F, 0F, -8.703F, -3.32F, 0F, -8.36F, -3.439F, -2.48F, 0F, -3.439F, -2.48F); // Lens
		headModel[64].setRotationPoint(0F, 0F, 0F);

		headModel[65].addShapeBox(-3.34F, -6.379F, -5.72F, 11, 4, 3, 0F, -0.343F, -0.119F, 0F, -8.703F, -0.119F, 0F, -8.36F, 0F, -2.48F, 0F, 0F, -2.48F, -0.343F, -3.201F, 0F, -8.703F, -3.201F, 0F, -8.36F, -3.082F, -2.48F, 0F, -3.082F, -2.48F); // Lens
		headModel[65].setRotationPoint(0F, 0F, 0F);

		headModel[66].addShapeBox(0.7F, -6.379F, -5.72F, 11, 4, 3, 0F, -0.343F, -0.119F, 0F, -8.703F, -0.119F, 0F, -8.36F, 0F, -2.48F, 0F, 0F, -2.48F, -0.343F, -3.201F, 0F, -8.703F, -3.201F, 0F, -8.36F, -3.082F, -2.48F, 0F, -3.082F, -2.48F); // Lens
		headModel[66].setRotationPoint(0F, 0F, 0F);

		headModel[67].addShapeBox(-3.34F, -5.58F, -5.72F, 11, 4, 3, 0F, -0.343F, 0F, 0F, -8.703F, 0F, 0F, -8.36F, -0.119F, -2.48F, 0F, -0.119F, -2.48F, -0.88F, -3.585F, 0F, -9.24F, -3.585F, 0F, -9.086F, -3.32F, -2.48F, -0.726F, -3.32F, -2.48F); // Lens
		headModel[67].setRotationPoint(0F, 0F, 0F);

		headModel[68].addShapeBox(0.7F, -5.58F, -5.72F, 11, 4, 3, 0F, -0.343F, 0F, 0F, -8.703F, 0F, 0F, -8.36F, -0.119F, -2.48F, 0F, -0.119F, -2.48F, -0.88F, -3.585F, 0F, -9.24F, -3.585F, 0F, -9.086F, -3.32F, -2.48F, -0.726F, -3.32F, -2.48F); // Lens
		headModel[68].setRotationPoint(0F, 0F, 0F);

		headModel[69].addShapeBox(-0.4F, -7.2F, -6.2F, 4, 11, 7, 0F, -0.04F, 0F, -0.15F, -3.24F, 0F, -0.15F, -3.24F, 0F, -5.6F, -0.04F, 0F, -5.6F, 0F, -8.9F, 0F, -3.2F, -8.9F, 0F, -3.2F, -8.9F, -5.6F, 0F, -8.9F, -5.6F); // Nose bridge
		headModel[69].setRotationPoint(0F, 0F, 0F);

		headModel[70].addShapeBox(-0.66F, -5.2F, -6.7F, 7, 6, 9, 0F, -0.28F, 0F, -0.6F, -5.96F, 0F, -0.6F, -5.96F, 0F, -7.3F, -0.28F, 0F, -7.3F, 0F, -5.15F, 0F, -5.68F, -5.15F, 0F, -5.68F, -5.15F, -7.3F, 0F, -5.15F, -7.3F); // Nose
		headModel[70].setRotationPoint(0F, 0F, 0F);

		headModel[71].addShapeBox(-0.46F, -4.95F, -6.92F, 5, 5, 5, 0F, -0.16F, 0F, -0.3F, -4.24F, 0F, -0.3F, -4.24F, 0F, -4.08F, -0.16F, 0F, -4.08F, 0F, -4.15F, 0F, -4.08F, -4.15F, 0F, -4.08F, -4.15F, -4.08F, 0F, -4.15F, -4.08F); // Nose tip
		headModel[71].setRotationPoint(0F, 0F, 0F);

		headModel[72].addShapeBox(-3.62F, -5.08F, -6.42F, 17, 15, 10, 0F, 0F, -0.16F, -1.37F, -13.88F, 0F, -0.12F, -13.88F, 0F, -8.08F, 0F, -0.16F, -8.08F, -1.22F, -12.62F, -0.12F, -15.28F, -12.57F, 0F, -15.28F, -12.57F, -8.08F, -1.22F, -12.62F, -8.08F); // Cheek plate
		headModel[72].setRotationPoint(0F, 0F, 0F);

		headModel[73].addShapeBox(0.5F, -5.08F, -6.42F, 17, 15, 10, 0F, 0F, 0F, -0.12F, -13.88F, -0.16F, -1.37F, -13.88F, -0.16F, -8.08F, 0F, 0F, -8.08F, -1.4F, -12.57F, 0F, -15.1F, -12.62F, -0.12F, -15.1F, -12.62F, -8.08F, -1.4F, -12.57F, -8.08F); // Cheek plate
		headModel[73].setRotationPoint(0F, 0F, 0F);

		headModel[74].addShapeBox(-2.28F, -4.62F, -6.8F, 3, 13, 4, 0F, -1.42F, 0F, -0.14F, -1.18F, -0.12F, -0.08F, -1.18F, -0.12F, -3.3F, -1.42F, 0F, -3.3F, 0F, -10.83F, -0.02F, -2.57F, -10.7F, 0F, -2.57F, -10.7F, -3.3F, 0F, -10.83F, -3.3F); // Mouth tube
		headModel[74].setRotationPoint(0F, 0F, 0F);

		headModel[75].addShapeBox(0.46F, -4.62F, -6.8F, 3, 13, 4, 0F, 0F, -0.12F, -0.08F, -2.6F, 0F, -0.14F, -2.6F, 0F, -3.3F, 0F, -0.12F, -3.3F, -1.39F, -10.7F, 0F, -1.18F, -10.83F, -0.02F, -1.18F, -10.83F, -3.3F, -1.39F, -10.7F, -3.3F); // Mouth tube
		headModel[75].setRotationPoint(0F, 0F, 0F);

		headModel[76].addShapeBox(-1.9F, -4.35F, -6.52F, 19, 12, 9, 0F, -1.4F, 0F, -0.07F, -16.6F, 0F, -0.07F, -16.6F, 0F, -7.28F, -1.4F, 0F, -7.28F, 0F, -10.1F, 0F, -15.2F, -10.1F, 0F, -15.2F, -10.1F, -7.28F, 0F, -10.1F, -7.28F); // Mouth grille
		headModel[76].setRotationPoint(0F, 0F, 0F);

		headModel[77].addShapeBox(-2.05F, -2.55F, -6.8F, 17, 2, 3, 0F, 0F, 0F, 0F, -12.9F, 0F, 0F, -12.9F, 0F, -2.3F, 0F, 0F, -2.3F, 0F, -1.69F, 0F, -12.9F, -1.69F, 0F, -12.9F, -1.69F, -2.3F, 0F, -1.69F, -2.3F); // Mouth bar
		headModel[77].setRotationPoint(0F, 0F, 0F);

		headModel[78].addShapeBox(-4.5F, -3.46F, -6.75F, 2, 2, 11, 0F, -2.18F, -0.8F, 0F, 0.54F, -0.8F, 0F, -1.6F, 0F, -8.55F, 0F, 0F, -8.55F, -2.18F, -0.84F, 0F, 0.54F, -0.84F, 0F, -1.6F, -1.58F, -8.55F, 0F, -1.58F, -8.55F); // Side tube
		headModel[78].setRotationPoint(0F, 0F, 0F);

		headModel[79].addShapeBox(1.96F, -3.46F, -6.75F, 2, 2, 11, 0F, 0F, -0.8F, 0F, -1.64F, -0.8F, 0F, 0.54F, 0F, -8.55F, -2.14F, 0F, -8.55F, 0F, -0.84F, 0F, -1.64F, -0.84F, 0F, 0.54F, -1.58F, -8.55F, -2.14F, -1.58F, -8.55F); // Side tube
		headModel[79].setRotationPoint(0F, 0F, 0F);

		headModel[80].addShapeBox(-2.45F, -2.77F, -7.2F, 4, 2, 4, 0F, -0.18F, 0F, 0F, -3.56F, 0F, 0F, -3.56F, 0F, -3.35F, -0.18F, 0F, -3.35F, 0F, -1.82F, 0F, -3.38F, -1.82F, 0F, -3.38F, -1.82F, -3.35F, 0F, -1.82F, -3.35F); // Tusk
		headModel[80].setRotationPoint(0F, 0F, 0F);

		headModel[81].addShapeBox(1.83F, -2.77F, -7.2F, 4, 2, 4, 0F, -0.18F, 0F, 0F, -3.56F, 0F, 0F, -3.56F, 0F, -3.35F, -0.18F, 0F, -3.35F, 0F, -1.82F, 0F, -3.38F, -1.82F, 0F, -3.38F, -1.82F, -3.35F, 0F, -1.82F, -3.35F); // Tusk
		headModel[81].setRotationPoint(0F, 0F, 0F);

		headModel[82].addShapeBox(-2.45F, -2.59F, -7.2F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -3.35F, 0F, 0F, -3.35F, 0F, -1.74F, 0F, -3.38F, -1.74F, 0F, -3.38F, -1.74F, -3.35F, 0F, -1.74F, -3.35F); // Tusk
		headModel[82].setRotationPoint(0F, 0F, 0F);

		headModel[83].addShapeBox(1.83F, -2.59F, -7.2F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -3.35F, 0F, 0F, -3.35F, 0F, -1.74F, 0F, -3.38F, -1.74F, 0F, -3.38F, -1.74F, -3.35F, 0F, -1.74F, -3.35F); // Tusk
		headModel[83].setRotationPoint(0F, 0F, 0F);

		headModel[84].addShapeBox(-2.45F, -2.33F, -7.2F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -3.35F, 0F, 0F, -3.35F, -0.18F, -1.82F, 0F, -3.56F, -1.82F, 0F, -3.56F, -1.82F, -3.35F, -0.18F, -1.82F, -3.35F); // Tusk
		headModel[84].setRotationPoint(0F, 0F, 0F);

		headModel[85].addShapeBox(1.83F, -2.33F, -7.2F, 4, 2, 4, 0F, 0F, 0F, 0F, -3.38F, 0F, 0F, -3.38F, 0F, -3.35F, 0F, 0F, -3.35F, -0.18F, -1.82F, 0F, -3.56F, -1.82F, 0F, -3.56F, -1.82F, -3.35F, -0.18F, -1.82F, -3.35F); // Tusk
		headModel[85].setRotationPoint(0F, 0F, 0F);

		headModel[86].addShapeBox(-1.75F, -2.3F, -6.42F, 18, 12, 10, 0F, 0F, 0F, 0F, -14.5F, 0F, 0F, -14.5F, 0F, -8.08F, 0F, 0F, -8.08F, -1.33F, -10.4F, -0.82F, -15.83F, -10.4F, -0.82F, -15.83F, -10.4F, -8.08F, -1.33F, -10.4F, -8.08F); // Chin vent
		headModel[86].setRotationPoint(0F, 0F, 0F);

		headModel[87].addShapeBox(-3.6F, -5F, -5.7F, 22, 10, 6, 0F, 0F, 0F, -0.7F, -14.8F, 0F, -0.7F, -14.8F, 0F, -4.3F, 0F, 0F, -4.3F, -0.55F, -7F, 0F, -15.35F, -7F, 0F, -15.35F, -7F, -4.3F, -0.55F, -7F, -4.3F); // Jaw
		headModel[87].setRotationPoint(0F, 0F, 0F);

		headModel[88].addShapeBox(-3.05F, -2F, -5.7F, 19, 3, 6, 0F, 0F, 0F, 0F, -12.9F, 0F, 0F, -12.9F, 0F, -4.3F, 0F, 0F, -4.3F, -0.2F, -2.15F, -0.4F, -13.1F, -2.15F, -0.4F, -13.1F, -2.15F, -4.3F, -0.2F, -2.15F, -4.3F); // Throat
		headModel[88].setRotationPoint(0F, 0F, 0F);

		headModel[89].addShapeBox(-3.55F, -1.15F, -5.5F, 22, 4, 5, 0F, -0.7F, 0F, -0.2F, -15.6F, 0F, -0.2F, -15.6F, 0F, -3.5F, -0.7F, 0F, -3.5F, 0F, -2.97F, 0F, -14.9F, -2.97F, 0F, -14.9F, -2.97F, -3.5F, 0F, -2.97F, -3.5F); // Neck flare
		headModel[89].setRotationPoint(0F, 0F, 0F);
	}
}
