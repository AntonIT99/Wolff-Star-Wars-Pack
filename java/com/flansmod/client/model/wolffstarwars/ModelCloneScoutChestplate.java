// This file is for Flan's Flying Mod Version 4.0.x+

// Model: CloneScoutChestplate

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelCloneScoutChestplate extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelCloneScoutChestplate() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[45];
		bodyModel[0] = new ModelRendererTurbo(this, 60, 0, textureX, textureY); // Import
		bodyModel[1] = new ModelRendererTurbo(this, 86, 0, textureX, textureY); // Box 3
		bodyModel[2] = new ModelRendererTurbo(this, 96, 0, textureX, textureY); // Box 5
		bodyModel[3] = new ModelRendererTurbo(this, 86, 5, textureX, textureY); // Box 14
		bodyModel[4] = new ModelRendererTurbo(this, 0, 9, textureX, textureY); // Box 19
		bodyModel[5] = new ModelRendererTurbo(this, 12, 9, textureX, textureY); // Box 20
		bodyModel[6] = new ModelRendererTurbo(this, 24, 9, textureX, textureY); // Box 21
		bodyModel[7] = new ModelRendererTurbo(this, 36, 9, textureX, textureY); // Box 22
		bodyModel[8] = new ModelRendererTurbo(this, 86, 10, textureX, textureY); // Box 30
		bodyModel[9] = new ModelRendererTurbo(this, 100, 10, textureX, textureY); // Box 32
		bodyModel[10] = new ModelRendererTurbo(this, 0, 15, textureX, textureY); // Box 34
		bodyModel[11] = new ModelRendererTurbo(this, 16, 15, textureX, textureY); // Box 43
		bodyModel[12] = new ModelRendererTurbo(this, 36, 15, textureX, textureY); // Box 44
		bodyModel[13] = new ModelRendererTurbo(this, 50, 16, textureX, textureY); // Box 45
		bodyModel[14] = new ModelRendererTurbo(this, 98, 26, textureX, textureY); // Cummerbund
		bodyModel[15] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Belt
		bodyModel[16] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Belt buckle
		bodyModel[17] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Belt buckle
		bodyModel[18] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Belt buckle
		bodyModel[19] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Belt buckle
		bodyModel[20] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Front strap
		bodyModel[21] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Strap clip
		bodyModel[22] = new ModelRendererTurbo(this, 122, 0, textureX, textureY); // Front pouch
		bodyModel[23] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Front pouch flap
		bodyModel[24] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Pouch strap
		bodyModel[25] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Hip box
		bodyModel[26] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Hip box lid
		bodyModel[27] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Rear pouch
		bodyModel[28] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear pouch flap
		bodyModel[29] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Front strap
		bodyModel[30] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Strap clip
		bodyModel[31] = new ModelRendererTurbo(this, 122, 4, textureX, textureY); // Front pouch
		bodyModel[32] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Front pouch flap
		bodyModel[33] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Pouch strap
		bodyModel[34] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Hip box
		bodyModel[35] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Hip box lid
		bodyModel[36] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Rear pouch
		bodyModel[37] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Rear pouch flap
		bodyModel[38] = new ModelRendererTurbo(this, 48, 9, textureX, textureY); // Codpiece
		bodyModel[39] = new ModelRendererTurbo(this, 32, 31, textureX, textureY); // Back plate
		bodyModel[40] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Back plate line
		bodyModel[41] = new ModelRendererTurbo(this, 116, 10, textureX, textureY); // Back plate panel
		bodyModel[42] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Back plate top
		bodyModel[43] = new ModelRendererTurbo(this, 118, 14, textureX, textureY); // Rear middle pouch
		bodyModel[44] = new ModelRendererTurbo(this, 20, 0, textureX, textureY); // Rear middle flap

		bodyModel[0].addShapeBox(-5F, -1F, -3F, 8, 11, 5, 0F, -0.99F, -0.9F, -0.6F, 1.01F, -0.9F, -0.6F, 1.01F, -0.9F, 0.4F, -0.99F, -0.9F, 0.4F, -0.99F, 1.1F, -0.6F, 1.01F, 1.1F, -0.6F, 1.01F, 1.1F, 0.4F, -0.99F, 1.1F, 0.4F); // Import
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-5F, 0F, -3F, 4, 4, 1, 0F, -0.99F, -0.9F, -0.1F, 0.95F, -0.9F, -0.1F, 0.95F, -0.9F, 0.1F, -0.99F, -0.9F, 0.1F, -0.99F, 1F, -0.1F, 0.95F, 0F, -0.1F, 0.95F, 0F, 0.1F, -0.99F, 1F, 0.1F); // Box 3
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(-5F, 0F, -3F, 8, 5, 5, 0F, -0.99F, -0.9F, -0.4F, 1.01F, -0.9F, -0.4F, 1.01F, -0.9F, 0.2F, -0.99F, -0.9F, 0.2F, -0.99F, 1.1F, -0.4F, 1.01F, 1.1F, -0.4F, 1.01F, 1.1F, 0.2F, -0.99F, 1.1F, 0.2F); // Box 5
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(0F, 0F, -3F, 4, 4, 1, 0F, -0.05F, -0.9F, -0.1F, 0.01F, -0.9F, -0.1F, 0.01F, -0.9F, 0.1F, -0.05F, -0.9F, 0.1F, -0.05F, 0F, -0.1F, 0.01F, 1F, -0.1F, 0.01F, 1F, 0.1F, -0.05F, 0F, 0.1F); // Box 14
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(-5F, -1F, -3F, 2, 2, 4, 0F, -0.99F, -0.9F, -0.1F, 1.25F, -0.9F, -0.1F, 1.25F, -0.9F, -0.1F, -0.99F, -0.9F, -0.1F, -0.99F, 0.8F, -0.1F, 1.25F, 0.8F, -0.1F, 1.25F, 0.8F, -0.1F, -0.99F, 0.8F, -0.1F); // Box 19
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(1F, -1F, -3F, 2, 2, 4, 0F, -0.75F, -0.9F, -0.1F, 1.01F, -0.9F, -0.1F, 1.01F, -0.9F, -0.1F, -0.75F, -0.9F, -0.1F, -0.75F, 0.8F, -0.1F, 1.01F, 0.8F, -0.1F, 1.01F, 0.8F, -0.1F, -0.75F, 0.8F, -0.1F); // Box 20
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(-2F, -1F, -3F, 2, 2, 4, 0F, -0.25F, -0.9F, -0.1F, -0.5F, -1.9F, -0.1F, -0.5F, -1.9F, -0.1F, -0.25F, -0.9F, -0.1F, -0.25F, 0.8F, -0.1F, -0.5F, 0.8F, -0.1F, -0.5F, 0.8F, -0.1F, -0.25F, 0.8F, -0.1F); // Box 21
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(0F, -1F, -3F, 2, 2, 4, 0F, -0.5F, -1.9F, -0.1F, -0.25F, -0.9F, -0.1F, -0.25F, -0.9F, -0.1F, -0.5F, -1.9F, -0.1F, -0.5F, 0.8F, -0.1F, -0.25F, 0.8F, -0.1F, -0.25F, 0.8F, -0.1F, -0.5F, 0.8F, -0.1F); // Box 22
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(-2F, 11F, -3F, 2, 2, 5, 0F, -0.75F, -0.1F, -0.6F, 1.25F, -0.1F, -0.6F, 1.25F, -0.1F, 0.4F, -0.75F, -0.1F, 0.4F, -0.75F, -0.3F, -0.6F, 1.25F, -0.3F, -0.6F, 1.25F, -0.3F, 0.4F, -0.75F, -0.3F, 0.4F); // Box 30
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(-5F, 11F, -3F, 3, 2, 5, 0F, -0.99F, -0.1F, -0.6F, 0.75F, -0.1F, -0.6F, 0.75F, -0.1F, 0.4F, -0.99F, -0.1F, 0.4F, -0.99F, -1.8F, -0.6F, 0.75F, -0.3F, -0.6F, 0.75F, -0.3F, 0.4F, -0.99F, -1.3F, 0.4F); // Box 32
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(1F, 11F, -3F, 3, 2, 5, 0F, -0.25F, -0.1F, -0.6F, 0.01F, -0.1F, -0.6F, 0.01F, -0.1F, 0.4F, -0.25F, -0.1F, 0.4F, -0.25F, -0.3F, -0.6F, 0.01F, -1.8F, -0.6F, 0.01F, -1.8F, 0.4F, -0.25F, -0.3F, 0.4F); // Box 34
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(-3F, -1F, -3F, 5, 1, 5, 0F, -0.5F, -0.7F, -0.4F, 0.5F, -0.7F, -0.4F, 0.5F, -0.7F, 0.2F, -0.5F, -0.7F, 0.2F, -0.5F, 0.9F, -0.4F, 0.5F, 0.9F, -0.4F, 0.5F, 0.9F, 0.2F, -0.5F, 0.9F, 0.2F); // Box 43
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(-4F, -1F, -3F, 2, 1, 5, 0F, -0.1F, -0.8F, -0.3F, 0.1F, -0.8F, -0.3F, 0.1F, -0.8F, 0.3F, -0.1F, -0.8F, 0.3F, -0.1F, 1F, -0.3F, 0.1F, 1F, -0.3F, 0.1F, 1F, 0.3F, -0.1F, 1F, 0.3F); // Box 44
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(1F, -1F, -3F, 2, 1, 5, 0F, -0.9F, -0.8F, -0.3F, 0.9F, -0.8F, -0.3F, 0.9F, -0.8F, 0.3F, -0.9F, -0.8F, 0.3F, -0.9F, 1F, -0.3F, 0.9F, 1F, -0.3F, 0.9F, 1F, 0.3F, -0.9F, 1F, 0.3F); // Box 45
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(-5F, 5F, -3F, 8, 3, 5, 0F, -0.95F, -0.6F, -0.35F, 1.05F, -0.6F, -0.35F, 1.05F, -0.6F, 0.65F, -0.95F, -0.6F, 0.65F, -0.95F, 1F, -0.35F, 1.05F, 1F, -0.35F, 1.05F, 1F, 0.65F, -0.95F, 1F, 0.65F); // Cummerbund
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(-5F, 9F, -3F, 1, 1, 1, 0F, -0.9F, 0F, -0.2F, 8.1F, 0F, -0.2F, 8.1F, 0F, 4.8F, -0.9F, 0F, 4.8F, -0.9F, -0.1F, -0.2F, 8.1F, -0.1F, -0.2F, 8.1F, -0.1F, 4.8F, -0.9F, -0.1F, 4.8F); // Belt
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(-1F, 8F, -3F, 1, 1, 1, 0F, 0F, -0.95F, 0F, 1F, -0.95F, 0F, 1F, -0.95F, -0.7F, 0F, -0.95F, -0.7F, 0F, 0.95F, 0F, 1F, 0.95F, 0F, 1F, 0.95F, -0.7F, 0F, 0.95F, -0.7F); // Belt buckle
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(-1F, 9F, -4F, 1, 1, 1, 0F, -0.35F, -0.25F, -0.92F, -0.35F, -0.25F, -0.92F, -0.35F, -0.25F, 0.1F, -0.35F, -0.25F, 0.1F, -0.35F, -0.35F, -0.92F, -0.35F, -0.35F, -0.92F, -0.35F, -0.35F, 0.1F, -0.35F, -0.35F, 0.1F); // Belt buckle
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(-1F, 9F, -4F, 1, 1, 1, 0F, -0.85F, -0.25F, -0.92F, 0.15F, -0.25F, -0.92F, 0.15F, -0.25F, 0.1F, -0.85F, -0.25F, 0.1F, -0.85F, -0.35F, -0.92F, 0.15F, -0.35F, -0.92F, 0.15F, -0.35F, 0.1F, -0.85F, -0.35F, 0.1F); // Belt buckle
		bodyModel[18].setRotationPoint(0F, 0F, 0F);

		bodyModel[19].addShapeBox(0F, 9F, -4F, 1, 1, 1, 0F, -0.35F, -0.25F, -0.92F, -0.35F, -0.25F, -0.92F, -0.35F, -0.25F, 0.1F, -0.35F, -0.25F, 0.1F, -0.35F, -0.35F, -0.92F, -0.35F, -0.35F, -0.92F, -0.35F, -0.35F, 0.1F, -0.35F, -0.35F, 0.1F); // Belt buckle
		bodyModel[19].setRotationPoint(0F, 0F, 0F);

		bodyModel[20].addShapeBox(0F, 6F, -3F, 1, 1, 1, 0F, -0.45F, 0F, -0.15F, -0.15F, 0F, -0.15F, -0.15F, 0F, -0.6F, -0.45F, 0F, -0.6F, -0.45F, 1.4F, -0.15F, -0.15F, 1.4F, -0.15F, -0.15F, 1.4F, -0.6F, -0.45F, 1.4F, -0.6F); // Front strap
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(0F, 6F, -3F, 1, 1, 1, 0F, -0.4F, -0.9F, -0.08F, -0.1F, -0.9F, -0.08F, -0.1F, -0.9F, -0.6F, -0.4F, -0.9F, -0.6F, -0.4F, 0.3F, -0.08F, -0.1F, 0.3F, -0.08F, -0.1F, 0.3F, -0.6F, -0.4F, 0.3F, -0.6F); // Strap clip
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(1F, 5F, -4F, 2, 3, 1, 0F, -0.5F, -0.9F, -0.55F, 0.95F, -0.9F, -0.55F, 0.95F, -0.9F, 0.4F, -0.5F, -0.9F, 0.4F, -0.5F, 0.9F, -0.55F, 0.95F, 0.9F, -0.55F, 0.95F, 0.9F, 0.4F, -0.5F, 0.9F, 0.4F); // Front pouch
		bodyModel[22].setRotationPoint(0F, 0F, 0F);

		bodyModel[23].addShapeBox(1F, 5F, -4F, 1, 1, 1, 0F, -0.42F, -0.75F, -0.4F, 2.03F, -0.75F, -0.4F, 2.03F, -0.75F, 0.4F, -0.42F, -0.75F, 0.4F, -0.42F, 0.8F, -0.4F, 2.03F, 0.8F, -0.4F, 2.03F, 0.8F, 0.4F, -0.42F, 0.8F, 0.4F); // Front pouch flap
		bodyModel[23].setRotationPoint(0F, 0F, 0F);

		bodyModel[24].addShapeBox(2F, 6F, -4F, 1, 1, 1, 0F, -0.55F, -0.55F, -0.32F, -0.1F, -0.55F, -0.32F, -0.1F, -0.55F, -0.4F, -0.55F, -0.55F, -0.4F, -0.55F, 0.1F, -0.32F, -0.1F, 0.1F, -0.32F, -0.1F, 0.1F, -0.4F, -0.55F, 0.1F, -0.4F); // Pouch strap
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(1F, 9F, -4F, 1, 1, 1, 0F, -0.75F, -0.9F, -0.65F, 1.55F, -0.9F, -0.65F, 1.55F, -0.9F, 0.5F, -0.75F, -0.9F, 0.5F, -0.9F, 2.4F, -0.65F, 1.85F, 2.4F, -0.65F, 1.85F, 2.4F, 0.5F, -0.9F, 2.4F, 0.5F); // Hip box
		bodyModel[25].setRotationPoint(0F, 0F, 0F);

		bodyModel[26].addShapeBox(1F, 9F, -4F, 1, 1, 1, 0F, -0.7F, -0.85F, -0.55F, 1.6F, -0.85F, -0.55F, 1.6F, -0.85F, 0.5F, -0.7F, -0.85F, 0.5F, -0.75F, 0.6F, -0.55F, 1.7F, 0.6F, -0.55F, 1.7F, 0.6F, 0.5F, -0.75F, 0.6F, 0.5F); // Hip box lid
		bodyModel[26].setRotationPoint(0F, 0F, 0F);

		bodyModel[27].addShapeBox(2F, 5F, 2F, 1, 1, 1, 0F, -0.05F, -0.9F, -0.6F, 1F, -0.9F, -0.6F, 1F, -0.9F, 0.6F, -0.05F, -0.9F, 0.6F, -0.05F, 3F, -0.6F, 1F, 3F, -0.6F, 1F, 3F, 0.6F, -0.05F, 3F, 0.6F); // Rear pouch
		bodyModel[27].setRotationPoint(0F, 0F, 0F);

		bodyModel[28].addShapeBox(2F, 5F, 2F, 1, 1, 1, 0F, 0F, -0.8F, -0.6F, 1.05F, -0.8F, -0.6F, 1.05F, -0.8F, 0.7F, 0F, -0.8F, 0.7F, 0F, 0.6F, -0.6F, 1.05F, 0.6F, -0.6F, 1.05F, 0.6F, 0.7F, 0F, 0.6F, 0.7F); // Rear pouch flap
		bodyModel[28].setRotationPoint(0F, 0F, 0F);

		bodyModel[29].addShapeBox(-1F, 6F, -3F, 1, 1, 1, 0F, -0.15F, 0F, -0.15F, -0.45F, 0F, -0.15F, -0.45F, 0F, -0.6F, -0.15F, 0F, -0.6F, -0.15F, 1.4F, -0.15F, -0.45F, 1.4F, -0.15F, -0.45F, 1.4F, -0.6F, -0.15F, 1.4F, -0.6F); // Front strap
		bodyModel[29].setRotationPoint(0F, 0F, 0F);

		bodyModel[30].addShapeBox(-1F, 6F, -3F, 1, 1, 1, 0F, -0.1F, -0.9F, -0.08F, -0.4F, -0.9F, -0.08F, -0.4F, -0.9F, -0.6F, -0.1F, -0.9F, -0.6F, -0.1F, 0.3F, -0.08F, -0.4F, 0.3F, -0.08F, -0.4F, 0.3F, -0.6F, -0.1F, 0.3F, -0.6F); // Strap clip
		bodyModel[30].setRotationPoint(0F, 0F, 0F);

		bodyModel[31].addShapeBox(-4F, 5F, -4F, 2, 3, 1, 0F, -0.05F, -0.9F, -0.55F, 0.5F, -0.9F, -0.55F, 0.5F, -0.9F, 0.4F, -0.05F, -0.9F, 0.4F, -0.05F, 0.9F, -0.55F, 0.5F, 0.9F, -0.55F, 0.5F, 0.9F, 0.4F, -0.05F, 0.9F, 0.4F); // Front pouch
		bodyModel[31].setRotationPoint(0F, 0F, 0F);

		bodyModel[32].addShapeBox(-5F, 5F, -4F, 1, 1, 1, 0F, -0.97F, -0.75F, -0.4F, 2.58F, -0.75F, -0.4F, 2.58F, -0.75F, 0.4F, -0.97F, -0.75F, 0.4F, -0.97F, 0.8F, -0.4F, 2.58F, 0.8F, -0.4F, 2.58F, 0.8F, 0.4F, -0.97F, 0.8F, 0.4F); // Front pouch flap
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		bodyModel[33].addShapeBox(-3F, 6F, -4F, 1, 1, 1, 0F, -0.1F, -0.55F, -0.32F, -0.55F, -0.55F, -0.32F, -0.55F, -0.55F, -0.4F, -0.1F, -0.55F, -0.4F, -0.1F, 0.1F, -0.32F, -0.55F, 0.1F, -0.32F, -0.55F, 0.1F, -0.4F, -0.1F, 0.1F, -0.4F); // Pouch strap
		bodyModel[33].setRotationPoint(0F, 0F, 0F);

		bodyModel[34].addShapeBox(-4F, 9F, -4F, 1, 1, 1, 0F, -0.45F, -0.9F, -0.65F, 1.25F, -0.9F, -0.65F, 1.25F, -0.9F, 0.5F, -0.45F, -0.9F, 0.5F, -0.15F, 2.4F, -0.65F, 1.1F, 2.4F, -0.65F, 1.1F, 2.4F, 0.5F, -0.15F, 2.4F, 0.5F); // Hip box
		bodyModel[34].setRotationPoint(0F, 0F, 0F);

		bodyModel[35].addShapeBox(-4F, 9F, -4F, 1, 1, 1, 0F, -0.4F, -0.85F, -0.55F, 1.3F, -0.85F, -0.55F, 1.3F, -0.85F, 0.5F, -0.4F, -0.85F, 0.5F, -0.3F, 0.6F, -0.55F, 1.25F, 0.6F, -0.55F, 1.25F, 0.6F, 0.5F, -0.3F, 0.6F, 0.5F); // Hip box lid
		bodyModel[35].setRotationPoint(0F, 0F, 0F);

		bodyModel[36].addShapeBox(-4F, 5F, 2F, 1, 1, 1, 0F, 0F, -0.9F, -0.6F, 0.95F, -0.9F, -0.6F, 0.95F, -0.9F, 0.6F, 0F, -0.9F, 0.6F, 0F, 3F, -0.6F, 0.95F, 3F, -0.6F, 0.95F, 3F, 0.6F, 0F, 3F, 0.6F); // Rear pouch
		bodyModel[36].setRotationPoint(0F, 0F, 0F);

		bodyModel[37].addShapeBox(-5F, 5F, 2F, 1, 1, 1, 0F, -0.95F, -0.8F, -0.6F, 2F, -0.8F, -0.6F, 2F, -0.8F, 0.7F, -0.95F, -0.8F, 0.7F, -0.95F, 0.6F, -0.6F, 2F, 0.6F, -0.6F, 2F, 0.6F, 0.7F, -0.95F, 0.6F, 0.7F); // Rear pouch flap
		bodyModel[37].setRotationPoint(0F, 0F, 0F);

		bodyModel[38].addShapeBox(-2F, 9F, -3F, 4, 4, 1, 0F, 0F, -0.9F, -0.25F, 0F, -0.9F, -0.25F, 0F, -0.9F, -0.3F, 0F, -0.9F, -0.3F, -1.65F, 0F, -0.25F, -1.65F, 0F, -0.25F, -1.65F, 0F, -0.3F, -1.65F, 0F, -0.3F); // Codpiece
		bodyModel[38].setRotationPoint(0F, 0F, 0F);

		bodyModel[39].addShapeBox(-3F, 0F, 2F, 6, 5, 1, 0F, -0.05F, -0.7F, -0.1F, -0.05F, -0.7F, -0.1F, -0.05F, -0.7F, 0.2F, -0.05F, -0.7F, 0.2F, -0.05F, 0.3F, -0.1F, -0.05F, 0.3F, -0.1F, -0.05F, 0.3F, 0.2F, -0.05F, 0.3F, 0.2F); // Back plate
		bodyModel[39].setRotationPoint(0F, 0F, 0F);

		bodyModel[40].addShapeBox(-3F, 1F, 3F, 1, 1, 1, 0F, -0.7F, -0.3F, -0.1F, 4.3F, -0.3F, -0.1F, 4.3F, -0.3F, -0.74F, -0.7F, -0.3F, -0.74F, -0.7F, 2.8F, -0.1F, 4.3F, 2.8F, -0.1F, 4.3F, 2.8F, -0.74F, -0.7F, 2.8F, -0.74F); // Back plate line
		bodyModel[40].setRotationPoint(0F, 0F, 0F);

		bodyModel[41].addShapeBox(-3F, 1F, 3F, 4, 3, 1, 0F, -0.85F, -0.45F, -0.15F, 1.15F, -0.45F, -0.15F, 1.15F, -0.45F, -0.58F, -0.85F, -0.45F, -0.58F, -0.85F, 0.65F, -0.15F, 1.15F, 0.65F, -0.15F, 1.15F, 0.65F, -0.58F, -0.85F, 0.65F, -0.58F); // Back plate panel
		bodyModel[41].setRotationPoint(0F, 0F, 0F);

		bodyModel[42].addShapeBox(-2F, 0F, 2F, 1, 1, 1, 0F, -0.6F, -0.45F, -0.4F, 2.4F, -0.45F, -0.4F, 2.4F, -0.45F, 0.1F, -0.6F, -0.45F, 0.1F, -0.6F, 0F, -0.4F, 2.4F, 0F, -0.4F, 2.4F, 0F, 0.1F, -0.6F, 0F, 0.1F); // Back plate top
		bodyModel[42].setRotationPoint(0F, 0F, 0F);

		bodyModel[43].addShapeBox(-2F, 5F, 2F, 4, 3, 1, 0F, -0.1F, -0.9F, -0.6F, -0.1F, -0.9F, -0.6F, -0.1F, -0.9F, 0.8F, -0.1F, -0.9F, 0.8F, -0.1F, 1.2F, -0.6F, -0.1F, 1.2F, -0.6F, -0.1F, 1.2F, 0.8F, -0.1F, 1.2F, 0.8F); // Rear middle pouch
		bodyModel[43].setRotationPoint(0F, 0F, 0F);

		bodyModel[44].addShapeBox(-2F, 5F, 2F, 1, 1, 1, 0F, -0.05F, -0.8F, -0.6F, 2.95F, -0.8F, -0.6F, 2.95F, -0.8F, 0.92F, -0.05F, -0.8F, 0.92F, -0.05F, 1.3F, -0.6F, 2.95F, 1.3F, -0.6F, 2.95F, 1.3F, 0.92F, -0.05F, 1.3F, 0.92F); // Rear middle flap
		bodyModel[44].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[11];
		leftArmModel[0] = new ModelRendererTurbo(this, 64, 16, textureX, textureY); // Box 36
		leftArmModel[1] = new ModelRendererTurbo(this, 80, 17, textureX, textureY); // Box 40
		leftArmModel[2] = new ModelRendererTurbo(this, 98, 17, textureX, textureY); // Box 42
		leftArmModel[3] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Glove
		leftArmModel[4] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Glove strap
		leftArmModel[5] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Glove strap
		leftArmModel[6] = new ModelRendererTurbo(this, 0, 22, textureX, textureY); // Forearm guard
		leftArmModel[7] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Forearm strap
		leftArmModel[8] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Left arm strap
		leftArmModel[9] = new ModelRendererTurbo(this, 10, 0, textureX, textureY); // Left arm device
		leftArmModel[10] = new ModelRendererTurbo(this, 25, 0, textureX, textureY); // Left arm device

		leftArmModel[0].addShapeBox(-2F, -3F, -3F, 4, 12, 4, 0F, -0.9F, -0.91F, -0.9F, 1.1F, -0.91F, -0.9F, 1.1F, -0.91F, 1.1F, -0.9F, -0.91F, 1.1F, -0.9F, 1.06F, -0.9F, 1.1F, 1.06F, -0.9F, 1.1F, 1.06F, 1.1F, -0.9F, 1.06F, 1.1F); // Box 36
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-2F, 3F, -3F, 4, 2, 5, 0F, -0.89F, -0.55F, -0.7F, 1.3F, -0.55F, -0.7F, 1.3F, -0.55F, 0.5F, -0.89F, -0.55F, 0.5F, -0.89F, -0.95F, -0.7F, 1.3F, -0.95F, -0.7F, 1.3F, 0.3F, 0.5F, -0.89F, 0.3F, 0.5F); // Box 40
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1F, -3F, -3F, 5, 4, 5, 0F, -0.4F, -0.55F, -0.5F, -0.4F, -0.55F, -0.5F, -0.4F, -0.55F, 0.5F, -0.4F, -0.55F, 0.5F, -0.4F, -1.95F, -0.5F, -0.4F, 0.8F, -0.5F, -0.4F, 0.8F, 0.5F, -0.4F, -1.95F, 0.5F); // Box 42
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(-2F, 7F, -3F, 1, 1, 1, 0F, -0.85F, -0.5F, -0.84F, 4.15F, -0.5F, -0.84F, 4.15F, -0.5F, 4.16F, -0.85F, -0.5F, 4.16F, -0.85F, 2.14F, -0.84F, 4.15F, 2.14F, -0.84F, 4.15F, 2.14F, 4.16F, -0.85F, 2.14F, 4.16F); // Glove
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(-2F, 7F, -3F, 1, 1, 1, 0F, -0.82F, -0.7F, -0.8F, 4.2F, -0.7F, -0.8F, 4.2F, -0.7F, 4.2F, -0.82F, -0.7F, 4.2F, -0.82F, 0.1F, -0.8F, 4.2F, 0.1F, -0.8F, 4.2F, 0.1F, 4.2F, -0.82F, 0.1F, 4.2F); // Glove strap
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(-2F, 8F, -3F, 1, 1, 1, 0F, -0.82F, -0.6F, -0.8F, 4.2F, -0.6F, -0.8F, 4.2F, -0.6F, 4.2F, -0.82F, -0.6F, 4.2F, -0.82F, 0F, -0.8F, 4.2F, 0F, -0.8F, 4.2F, 0F, 4.2F, -0.82F, 0F, 4.2F); // Glove strap
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		leftArmModel[6].addShapeBox(1F, 5F, -3F, 2, 2, 5, 0F, -0.2F, -0.45F, -0.7F, 0.35F, -0.45F, -0.7F, 0.35F, -0.45F, 0.3F, -0.2F, -0.45F, 0.3F, -0.2F, 0.2F, -0.7F, 0.35F, 0.2F, -0.7F, 0.35F, 0.2F, 0.3F, -0.2F, 0.2F, 0.3F); // Forearm guard
		leftArmModel[6].setRotationPoint(0F, 0F, 0F);

		leftArmModel[7].addShapeBox(-2F, 6F, -3F, 1, 1, 1, 0F, -0.86F, -0.1F, -0.66F, 4.38F, -0.1F, -0.66F, 4.38F, -0.1F, 4.34F, -0.86F, -0.1F, 4.34F, -0.86F, -0.6F, -0.66F, 4.38F, -0.6F, -0.66F, 4.38F, -0.6F, 4.34F, -0.86F, -0.6F, 4.34F); // Forearm strap
		leftArmModel[7].setRotationPoint(0F, 0F, 0F);

		leftArmModel[8].addShapeBox(-2F, 2F, -3F, 1, 1, 1, 0F, -0.86F, -0.35F, -0.8F, 4.2F, -0.35F, -0.8F, 4.2F, -0.35F, 4.2F, -0.86F, -0.35F, 4.2F, -0.86F, -0.25F, -0.8F, 4.2F, -0.25F, -0.8F, 4.2F, -0.25F, 4.2F, -0.86F, -0.25F, 4.2F); // Left arm strap
		leftArmModel[8].setRotationPoint(0F, 0F, 0F);

		leftArmModel[9].addShapeBox(3F, 2F, -1F, 1, 1, 1, 0F, -0.1F, -0.05F, 0F, -0.3F, -0.05F, 0F, -0.3F, -0.05F, 1F, -0.1F, -0.05F, 1F, -0.1F, 0.15F, 0F, -0.3F, 0.15F, 0F, -0.3F, 0.15F, 1F, -0.1F, 0.15F, 1F); // Left arm device
		leftArmModel[9].setRotationPoint(0F, 0F, 0F);

		leftArmModel[10].addShapeBox(3F, 2F, -1F, 1, 1, 1, 0F, -0.6F, -0.35F, -0.4F, -0.2F, -0.35F, -0.4F, -0.2F, -0.35F, 0.2F, -0.6F, -0.35F, 0.2F, -0.6F, -0.15F, -0.4F, -0.2F, -0.15F, -0.4F, -0.2F, -0.15F, 0.2F, -0.6F, -0.15F, 0.2F); // Left arm device
		leftArmModel[10].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[8];
		rightArmModel[0] = new ModelRendererTurbo(this, 16, 21, textureX, textureY); // Box 23
		rightArmModel[1] = new ModelRendererTurbo(this, 32, 22, textureX, textureY); // Box 24
		rightArmModel[2] = new ModelRendererTurbo(this, 80, 24, textureX, textureY); // Box 26
		rightArmModel[3] = new ModelRendererTurbo(this, 5, 0, textureX, textureY); // Glove
		rightArmModel[4] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Glove strap
		rightArmModel[5] = new ModelRendererTurbo(this, 15, 0, textureX, textureY); // Glove strap
		rightArmModel[6] = new ModelRendererTurbo(this, 0, 29, textureX, textureY); // Forearm guard
		rightArmModel[7] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Forearm strap

		rightArmModel[0].addShapeBox(-4F, -3F, -3F, 4, 12, 4, 0F, -0.9F, -0.91F, -0.9F, 1.1F, -0.91F, -0.9F, 1.1F, -0.91F, 1.1F, -0.9F, -0.91F, 1.1F, -0.9F, 1.06F, -0.9F, 1.1F, 1.06F, -0.9F, 1.1F, 1.06F, 1.1F, -0.9F, 1.06F, 1.1F); // Box 23
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-4F, -3F, -3F, 5, 4, 5, 0F, -0.4F, -0.55F, -0.5F, -0.4F, -0.55F, -0.5F, -0.4F, -0.55F, 0.5F, -0.4F, -0.55F, 0.5F, -0.4F, 0.8F, -0.5F, -0.4F, -1.95F, -0.5F, -0.4F, -1.95F, 0.5F, -0.4F, 0.8F, 0.5F); // Box 24
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-4F, 3F, -3F, 4, 2, 5, 0F, -0.7F, -0.55F, -0.7F, 1.11F, -0.55F, -0.7F, 1.11F, -0.55F, 0.5F, -0.7F, -0.55F, 0.5F, -0.7F, -0.95F, -0.7F, 1.11F, -0.95F, -0.7F, 1.11F, 0.3F, 0.5F, -0.7F, 0.3F, 0.5F); // Box 26
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-4F, 7F, -3F, 1, 1, 1, 0F, -0.85F, -0.5F, -0.84F, 4.15F, -0.5F, -0.84F, 4.15F, -0.5F, 4.16F, -0.85F, -0.5F, 4.16F, -0.85F, 2.14F, -0.84F, 4.15F, 2.14F, -0.84F, 4.15F, 2.14F, 4.16F, -0.85F, 2.14F, 4.16F); // Glove
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-4F, 7F, -3F, 1, 1, 1, 0F, -0.8F, -0.7F, -0.8F, 4.18F, -0.7F, -0.8F, 4.18F, -0.7F, 4.2F, -0.8F, -0.7F, 4.2F, -0.8F, 0.1F, -0.8F, 4.18F, 0.1F, -0.8F, 4.18F, 0.1F, 4.2F, -0.8F, 0.1F, 4.2F); // Glove strap
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-4F, 8F, -3F, 1, 1, 1, 0F, -0.8F, -0.6F, -0.8F, 4.18F, -0.6F, -0.8F, 4.18F, -0.6F, 4.2F, -0.8F, -0.6F, 4.2F, -0.8F, 0F, -0.8F, 4.18F, 0F, -0.8F, 4.18F, 0F, 4.2F, -0.8F, 0F, 4.2F); // Glove strap
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel[6].addShapeBox(-4F, 5F, -3F, 2, 2, 5, 0F, -0.65F, -0.45F, -0.7F, 0.8F, -0.45F, -0.7F, 0.8F, -0.45F, 0.3F, -0.65F, -0.45F, 0.3F, -0.65F, 0.2F, -0.7F, 0.8F, 0.2F, -0.7F, 0.8F, 0.2F, 0.3F, -0.65F, 0.2F, 0.3F); // Forearm guard
		rightArmModel[6].setRotationPoint(0F, 0F, 0F);

		rightArmModel[7].addShapeBox(-4F, 6F, -3F, 1, 1, 1, 0F, -0.62F, -0.1F, -0.66F, 4.14F, -0.1F, -0.66F, 4.14F, -0.1F, 4.34F, -0.62F, -0.1F, 4.34F, -0.62F, -0.6F, -0.66F, 4.14F, -0.6F, -0.66F, 4.14F, -0.6F, 4.34F, -0.62F, -0.6F, 4.34F); // Forearm strap
		rightArmModel[7].setRotationPoint(0F, 0F, 0F);
	}
}
