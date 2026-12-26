// This file is for Flan's Flying Mod Version 4.0.x+

// Model: OldRepublicTrooperChestplate

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelOldRepublicTrooperChestplate extends ModelCustomArmour //Same as Filename
{
	int textureX = 256;
	int textureY = 128;

	public ModelOldRepublicTrooperChestplate() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[46];
		bodyModel[0] = new ModelRendererTurbo(this, 130, 32, textureX, textureY); // Body glove
		bodyModel[1] = new ModelRendererTurbo(this, 36, 52, textureX, textureY); // Neck collar
		bodyModel[2] = new ModelRendererTurbo(this, 88, 33, textureX, textureY); // Chest plate
		bodyModel[3] = new ModelRendererTurbo(this, 42, 34, textureX, textureY); // Chest plate
		bodyModel[4] = new ModelRendererTurbo(this, 130, 18, textureX, textureY); // Chest plate lower
		bodyModel[5] = new ModelRendererTurbo(this, 64, 67, textureX, textureY); // Chest plate lower
		bodyModel[6] = new ModelRendererTurbo(this, 204, 69, textureX, textureY); // Chest stripe
		bodyModel[7] = new ModelRendererTurbo(this, 92, 74, textureX, textureY); // Chest stripe lower
		bodyModel[8] = new ModelRendererTurbo(this, 92, 67, textureX, textureY); // Neck notch
		bodyModel[9] = new ModelRendererTurbo(this, 46, 17, textureX, textureY); // Back plate
		bodyModel[10] = new ModelRendererTurbo(this, 102, 85, textureX, textureY); // Side plate
		bodyModel[11] = new ModelRendererTurbo(this, 102, 85, textureX, textureY); // Side plate
		bodyModel[12] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Strap front
		bodyModel[13] = new ModelRendererTurbo(this, 0, 88, textureX, textureY); // Strap front
		bodyModel[14] = new ModelRendererTurbo(this, 170, 35, textureX, textureY); // Strap top
		bodyModel[15] = new ModelRendererTurbo(this, 170, 35, textureX, textureY); // Strap top
		bodyModel[16] = new ModelRendererTurbo(this, 40, 88, textureX, textureY); // Strap back
		bodyModel[17] = new ModelRendererTurbo(this, 40, 88, textureX, textureY); // Strap back
		bodyModel[18] = new ModelRendererTurbo(this, 58, 0, textureX, textureY); // Abdomen plate
		bodyModel[19] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Belt
		bodyModel[20] = new ModelRendererTurbo(this, 146, 58, textureX, textureY); // Buckle
		bodyModel[21] = new ModelRendererTurbo(this, 220, 86, textureX, textureY); // Front pouch
		bodyModel[22] = new ModelRendererTurbo(this, 220, 86, textureX, textureY); // Front pouch
		bodyModel[23] = new ModelRendererTurbo(this, 144, 74, textureX, textureY); // Side pouch
		bodyModel[24] = new ModelRendererTurbo(this, 0, 77, textureX, textureY); // Side pouch
		bodyModel[25] = new ModelRendererTurbo(this, 40, 78, textureX, textureY); // Rear side pouch
		bodyModel[26] = new ModelRendererTurbo(this, 40, 78, textureX, textureY); // Rear side pouch
		bodyModel[27] = new ModelRendererTurbo(this, 236, 86, textureX, textureY); // Rear pouch
		bodyModel[28] = new ModelRendererTurbo(this, 164, 80, textureX, textureY); // Loin plate
		bodyModel[29] = new ModelRendererTurbo(this, 184, 80, textureX, textureY); // Loin plate
		bodyModel[30] = new ModelRendererTurbo(this, 56, 88, textureX, textureY); // Loin plate tip
		bodyModel[31] = new ModelRendererTurbo(this, 16, 89, textureX, textureY); // Loin plate tip
		bodyModel[32] = new ModelRendererTurbo(this, 176, 58, textureX, textureY); // Seat plate
		bodyModel[33] = new ModelRendererTurbo(this, 146, 69, textureX, textureY); // Seat plate lower
		bodyModel[34] = new ModelRendererTurbo(this, 80, 51, textureX, textureY); // Backpack
		bodyModel[35] = new ModelRendererTurbo(this, 230, 69, textureX, textureY); // Backpack panel
		bodyModel[36] = new ModelRendererTurbo(this, 170, 52, textureX, textureY); // Backpack cylinder
		bodyModel[37] = new ModelRendererTurbo(this, 170, 52, textureX, textureY); // Backpack cylinder
		bodyModel[38] = new ModelRendererTurbo(this, 170, 52, textureX, textureY); // Backpack cylinder
		bodyModel[39] = new ModelRendererTurbo(this, 246, 16, textureX, textureY); // Cylinder cap
		bodyModel[40] = new ModelRendererTurbo(this, 246, 22, textureX, textureY); // Cylinder cap
		bodyModel[41] = new ModelRendererTurbo(this, 246, 28, textureX, textureY); // Cylinder cap
		bodyModel[42] = new ModelRendererTurbo(this, 246, 16, textureX, textureY); // Cylinder cap
		bodyModel[43] = new ModelRendererTurbo(this, 246, 22, textureX, textureY); // Cylinder cap
		bodyModel[44] = new ModelRendererTurbo(this, 246, 28, textureX, textureY); // Cylinder cap
		bodyModel[45] = new ModelRendererTurbo(this, 118, 74, textureX, textureY); // Backpack top

		bodyModel[0].addShapeBox(-4.05F, -0.02F, -2.2F, 13, 19, 7, 0F, 0F, 0F, 0F, -4.9F, 0F, 0F, -4.9F, 0F, -2.6F, 0F, 0F, -2.6F, 0F, -6.93F, 0F, -4.9F, -6.93F, 0F, -4.9F, -6.93F, -2.6F, 0F, -6.93F, -2.6F); // Body glove
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-2.9F, -0.22F, -2.4F, 9, 2, 8, 0F, -0.3F, 0F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -3.2F, -0.3F, 0F, -3.2F, 0F, -0.88F, 0F, -3.2F, -0.88F, 0F, -3.2F, -0.88F, -3.2F, 0F, -0.88F, -3.2F); // Neck collar
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(-4.25F, 0.95F, -3.6F, 13, 12, 6, 0F, -0.3F, 0F, -1F, -8.75F, -0.4F, -0.85F, -8.75F, -0.4F, -4.4F, -0.3F, 0F, -4.4F, 0F, -8.25F, -0.35F, -8.75F, -8.25F, 0F, -8.75F, -8.25F, -4.4F, 0F, -8.25F, -3.9F); // Chest plate
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(0F, 0.95F, -3.6F, 13, 12, 6, 0F, 0F, -0.4F, -0.85F, -9.05F, 0F, -1F, -9.05F, 0F, -4.4F, 0F, -0.4F, -4.4F, 0F, -8.25F, 0F, -8.75F, -8.25F, -0.35F, -8.75F, -8.25F, -3.9F, 0F, -8.25F, -4.4F); // Chest plate
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(-4.25F, 4.7F, -3.6F, 10, 6, 4, 0F, 0F, 0F, -0.35F, -5.75F, 0F, 0F, -5.75F, 0F, -2.4F, 0F, 0F, -1.9F, -0.05F, -3.25F, -0.75F, -5.75F, -4.55F, -0.4F, -5.75F, -4.55F, -2.4F, -0.05F, -3.25F, -1.9F); // Chest plate lower
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(0F, 4.7F, -3.6F, 10, 6, 4, 0F, 0F, 0F, 0F, -5.75F, 0F, -0.35F, -5.75F, 0F, -1.9F, 0F, 0F, -2.4F, 0F, -4.55F, -0.4F, -5.8F, -3.25F, -0.75F, -5.8F, -3.25F, -1.9F, 0F, -4.55F, -2.4F); // Chest plate lower
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(-1.3F, 1F, -3.7F, 8, 12, 5, 0F, -0.1F, 0F, -0.939F, -5.5F, 0F, -0.939F, -5.5F, 0F, -3.5F, -0.1F, 0F, -3.5F, 0F, -8.3F, 0F, -5.4F, -8.3F, 0F, -5.4F, -8.3F, -3.5F, 0F, -8.3F, -3.5F); // Chest stripe
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(-1.3F, 4.7F, -3.7F, 8, 6, 5, 0F, 0F, 0F, 0F, -5.4F, 0F, 0F, -5.4F, 0F, -3.5F, 0F, 0F, -3.5F, -0.4F, -4.4F, -0.441F, -5.8F, -4.4F, -0.441F, -5.8F, -4.4F, -3.5F, -0.4F, -4.4F, -3.5F); // Chest stripe lower
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(-0.72F, 0.85F, -3.06F, 5, 3, 3, 0F, 0F, 0F, -0.2F, -3.56F, 0F, -0.2F, -3.56F, 0F, -2.24F, 0F, 0F, -2.24F, -0.27F, -2.1F, 0F, -3.83F, -2.1F, 0F, -3.83F, -2.1F, -2.24F, -0.27F, -2.1F, -2.24F); // Neck notch
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(-4.3F, 0.8F, 1.5F, 18, 14, 3, 0F, -0.15F, 0F, -0.4F, -9.55F, 0F, -0.4F, -9.8F, 0F, -1.9F, -0.4F, 0F, -1.9F, 0F, -7.4F, 0F, -9.4F, -7.4F, 0F, -9.5F, -7.4F, -1.75F, -0.1F, -7.4F, -1.75F); // Back plate
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(-4.33F, 4.6F, -1.6F, 1, 6, 7, 0F, 0F, -0.7F, 0F, -0.67F, -0.7F, 0F, -0.67F, 0F, -3.7F, 0F, 0F, -3.7F, -0.03F, -3.18F, 0F, -0.67F, -3.18F, 0F, -0.67F, -3.2F, -3.7F, 0F, -3.2F, -3.7F); // Side plate
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(4F, 4.6F, -1.6F, 1, 6, 7, 0F, 0F, -0.7F, 0F, -0.67F, -0.7F, 0F, -0.67F, 0F, -3.7F, 0F, 0F, -3.7F, 0F, -3.18F, 0F, -0.7F, -3.18F, 0F, -0.67F, -3.2F, -3.7F, 0F, -3.2F, -3.7F); // Side plate
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(-3.7F, -0.3F, -2.85F, 5, 5, 3, 0F, -0.05F, 0F, -0.35F, -3.65F, 0F, -0.35F, -3.65F, 0F, -1.75F, -0.05F, 0F, -1.75F, 0F, -3.5F, -0.05F, -3.5F, -3.4F, 0F, -3.5F, -3.4F, -2.05F, 0F, -3.5F, -2.05F); // Strap front
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(2.2F, -0.3F, -2.85F, 5, 5, 3, 0F, -0.15F, 0F, -0.35F, -3.55F, 0F, -0.35F, -3.55F, 0F, -1.75F, -0.15F, 0F, -1.75F, 0F, -3.4F, 0F, -3.5F, -3.5F, -0.05F, -3.5F, -3.5F, -2.05F, 0F, -3.4F, -2.05F); // Strap front
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(-3.65F, -0.36F, -2.45F, 4, 2, 15, 0F, 0F, 0F, 0F, -2.7F, 0F, 0F, -2.7F, 0F, -10F, 0F, 0F, -10F, 0F, -1.54F, 0F, -2.7F, -1.54F, 0F, -2.7F, -1.54F, -10F, 0F, -1.54F, -10F); // Strap top
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(2.35F, -0.36F, -2.45F, 4, 2, 15, 0F, 0F, 0F, 0F, -2.7F, 0F, 0F, -2.7F, 0F, -10F, 0F, 0F, -10F, 0F, -1.54F, 0F, -2.7F, -1.54F, 0F, -2.7F, -1.54F, -10F, 0F, -1.54F, -10F); // Strap top
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(-3.6F, -0.3F, 1.6F, 4, 4, 4, 0F, 0F, 0F, 0F, -2.8F, 0F, 0F, -2.8F, 0F, -3F, 0F, 0F, -3F, 0F, -2.7F, 0F, -2.8F, -2.7F, 0F, -2.8F, -2.7F, -2.85F, 0F, -2.7F, -2.85F); // Strap back
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(2.4F, -0.3F, 1.6F, 4, 4, 4, 0F, 0F, 0F, 0F, -2.8F, 0F, 0F, -2.8F, 0F, -3F, 0F, 0F, -3F, 0F, -2.7F, 0F, -2.8F, -2.7F, 0F, -2.8F, -2.7F, -2.85F, 0F, -2.7F, -2.85F); // Strap back
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(-3.75F, 5.9F, -2.5F, 16, 6, 11, 0F, -0.05F, 0F, 0F, -8.55F, 0F, 0F, -8.55F, 0F, -6.05F, -0.05F, 0F, -6.05F, 0F, -3.5F, 0F, -8.5F, -3.5F, 0F, -8.5F, -3.5F, -6.05F, 0F, -3.5F, -6.05F); // Abdomen plate
		bodyModel[18].setRotationPoint(0F, 0F, 0F);

		bodyModel[19].addShapeBox(-4.3F, 8.1F, -2.7F, 18, 3, 11, 0F, 0F, 0F, 0F, -9.4F, 0F, 0F, -9.4F, 0F, -5.6F, 0F, 0F, -5.6F, 0F, -1.55F, 0F, -9.4F, -1.55F, 0F, -9.4F, -1.55F, -5.6F, 0F, -1.55F, -5.6F); // Belt
		bodyModel[19].setRotationPoint(0F, 0F, 0F);

		bodyModel[20].addShapeBox(-1.35F, 7.95F, -3.3F, 11, 7, 4, 0F, 0F, 0F, 0F, -8.3F, 0F, 0F, -8.3F, 0F, -3.2F, 0F, 0F, -3.2F, 0F, -5.25F, 0F, -8.3F, -5.25F, 0F, -8.3F, -5.25F, -3.2F, 0F, -5.25F, -3.2F); // Buckle
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(-3.3F, 7.9F, -3.45F, 5, 7, 3, 0F, 0F, 0F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -2.05F, 0F, 0F, -2.05F, -0.1F, -4.95F, -0.1F, -3.45F, -4.95F, -0.1F, -3.45F, -4.95F, -2.05F, -0.1F, -4.95F, -2.05F); // Front pouch
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(1.75F, 7.9F, -3.45F, 5, 7, 3, 0F, 0F, 0F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -2.05F, 0F, 0F, -2.05F, 0F, -4.95F, -0.1F, -3.55F, -4.95F, -0.1F, -3.55F, -4.95F, -2.05F, 0F, -4.95F, -2.05F); // Front pouch
		bodyModel[22].setRotationPoint(0F, 0F, 0F);

		bodyModel[23].addShapeBox(-4.95F, 7.7F, -3.2F, 4, 5, 6, 0F, 0F, 0F, -0.7F, -2.65F, 0F, 0F, -2.65F, 0F, -3.5F, 0F, 0F, -3.5F, -0.1F, -2.95F, -0.7F, -2.65F, -2.95F, -0.1F, -2.65F, -2.95F, -3.5F, -0.1F, -2.95F, -3.5F); // Side pouch
		bodyModel[23].setRotationPoint(0F, 0F, 0F);

		bodyModel[24].addShapeBox(3.6F, 7.7F, -3.2F, 4, 5, 6, 0F, 0F, 0F, 0F, -2.65F, 0F, -0.7F, -2.65F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -2.95F, -0.1F, -2.75F, -2.95F, -0.7F, -2.75F, -2.95F, -3.5F, 0F, -2.95F, -3.5F); // Side pouch
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(-4.75F, 7.8F, 1F, 5, 5, 5, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -2.65F, 0F, 0F, -2.65F, 0F, -3F, 0F, -3F, -3F, 0F, -3F, -3F, -2.65F, 0F, -3F, -2.65F); // Rear side pouch
		bodyModel[25].setRotationPoint(0F, 0F, 0F);

		bodyModel[26].addShapeBox(2.75F, 7.8F, 1F, 5, 5, 5, 0F, 0F, 0F, 0F, -3F, 0F, 0F, -3F, 0F, -2.65F, 0F, 0F, -2.65F, 0F, -3F, 0F, -3F, -3F, 0F, -3F, -3F, -2.65F, 0F, -3F, -2.65F); // Rear side pouch
		bodyModel[26].setRotationPoint(0F, 0F, 0F);

		bodyModel[27].addShapeBox(-0.75F, 7.75F, 2.5F, 5, 6, 3, 0F, 0F, 0F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -2F, 0F, 0F, -2F, 0F, -4F, 0F, -3.5F, -4F, 0F, -3.5F, -4F, -2F, 0F, -4F, -2F); // Rear pouch
		bodyModel[27].setRotationPoint(0F, 0F, 0F);

		bodyModel[28].addShapeBox(-2.6F, 9.5F, -3F, 7, 6, 3, 0F, 0F, 0F, -0.2F, -4.4F, 0F, -0.2F, -4.4F, 0F, -2.1F, 0F, 0F, -2.1F, -1.25F, -4.3F, 0F, -4.4F, -4.3F, 0F, -4.4F, -4.3F, -2.1F, -1.25F, -4.3F, -2.1F); // Loin plate
		bodyModel[28].setRotationPoint(0F, 0F, 0F);

		bodyModel[29].addShapeBox(0F, 9.5F, -3F, 7, 6, 3, 0F, 0F, 0F, -0.2F, -4.4F, 0F, -0.2F, -4.4F, 0F, -2.1F, 0F, 0F, -2.1F, 0F, -4.3F, 0F, -5.65F, -4.3F, 0F, -5.65F, -4.3F, -2.1F, 0F, -4.3F, -2.1F); // Loin plate
		bodyModel[29].setRotationPoint(0F, 0F, 0F);

		bodyModel[30].addShapeBox(-1.35F, 11.2F, -3F, 5, 5, 3, 0F, 0F, 0F, 0F, -3.65F, 0F, 0F, -3.65F, 0F, -2.1F, 0F, 0F, -2.1F, -0.8F, -3.7F, -0.15F, -3.65F, -3.7F, -0.15F, -3.65F, -3.7F, -2.1F, -0.8F, -3.7F, -2.1F); // Loin plate tip
		bodyModel[30].setRotationPoint(0F, 0F, 0F);

		bodyModel[31].addShapeBox(0F, 11.2F, -3F, 5, 5, 3, 0F, 0F, 0F, 0F, -3.65F, 0F, 0F, -3.65F, 0F, -2.1F, 0F, 0F, -2.1F, 0F, -3.7F, -0.15F, -4.45F, -3.7F, -0.15F, -4.45F, -3.7F, -2.1F, 0F, -3.7F, -2.1F); // Loin plate tip
		bodyModel[31].setRotationPoint(0F, 0F, 0F);

		bodyModel[32].addShapeBox(-3.1F, 9.5F, 2F, 13, 4, 2, 0F, 0F, 0F, 0F, -6.8F, 0F, 0F, -6.8F, 0F, -1.35F, 0F, 0F, -1.35F, -0.2F, -2.3F, 0F, -7F, -2.3F, 0F, -7F, -2.3F, -1F, -0.2F, -2.3F, -1F); // Seat plate
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		bodyModel[33].addShapeBox(-2.9F, 11.2F, 2F, 12, 3, 2, 0F, 0F, 0F, 0F, -6.2F, 0F, 0F, -6.2F, 0F, -1F, 0F, 0F, -1F, -0.9F, -2.17F, 0F, -7.1F, -2.17F, 0F, -7.1F, -2.17F, -1.3F, -0.9F, -2.17F, -1.3F); // Seat plate lower
		bodyModel[33].setRotationPoint(0F, 0F, 0F);

		bodyModel[34].addShapeBox(-2.95F, 0.9F, 2.6F, 13, 11, 5, 0F, -0.2F, 0F, 0F, -7.3F, 0F, 0F, -7.95F, -0.3F, -3.1F, -0.85F, -0.3F, -3.1F, 0F, -6.2F, 0F, -7.1F, -6.2F, 0F, -7.75F, -6.6F, -2.8F, -0.65F, -6.6F, -2.8F); // Backpack
		bodyModel[34].setRotationPoint(0F, 0F, 0F);

		bodyModel[35].addShapeBox(-1.2F, 1.5F, 4.3F, 10, 14, 3, 0F, 0F, 0F, 0F, -7.6F, 0F, 0F, -7.7F, -0.1F, -2.5F, -0.1F, -0.1F, -2.5F, 0F, -10.7F, -0.2F, -7.6F, -10.7F, -0.2F, -7.7F, -10.8F, -2.25F, -0.1F, -10.8F, -2.25F); // Backpack panel
		bodyModel[35].setRotationPoint(0F, 0F, 0F);

		bodyModel[36].addShapeBox(-2.9F, 5.014F, 3.95F, 13, 2, 4, 0F, 0F, 0F, 0F, -7.2F, 0F, 0F, -7.2F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -1.328F, 0F, -7.2F, -1.328F, 0F, -7.2F, -1.328F, -2.4F, 0F, -1.328F, -2.4F); // Backpack cylinder
		bodyModel[36].setRotationPoint(0F, 0F, 0F);

		bodyModel[37].addShapeBox(-2.9F, 4.55F, 3.95F, 13, 2, 4, 0F, 0F, 0F, -0.464F, -7.2F, 0F, -0.464F, -7.2F, 0F, -2.864F, 0F, 0F, -2.864F, 0F, -1.536F, 0F, -7.2F, -1.536F, 0F, -7.2F, -1.536F, -2.4F, 0F, -1.536F, -2.4F); // Backpack cylinder
		bodyModel[37].setRotationPoint(0F, 0F, 0F);

		bodyModel[38].addShapeBox(-2.9F, 5.686F, 3.95F, 13, 2, 4, 0F, 0F, 0F, 0F, -7.2F, 0F, 0F, -7.2F, 0F, -2.4F, 0F, 0F, -2.4F, 0F, -1.536F, -0.464F, -7.2F, -1.536F, -0.464F, -7.2F, -1.536F, -2.864F, 0F, -1.536F, -2.864F); // Backpack cylinder
		bodyModel[38].setRotationPoint(0F, 0F, 0F);

		bodyModel[39].addShapeBox(-3.1F, 5.098F, 4.15F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.7F, 0F, -2.8F, 0F, 0F, -2.8F, 0F, -1.496F, 0F, -0.7F, -1.496F, 0F, -0.7F, -1.496F, -2.8F, 0F, -1.496F, -2.8F); // Cylinder cap
		bodyModel[39].setRotationPoint(0F, 0F, 0F);

		bodyModel[40].addShapeBox(-3.1F, 4.75F, 4.15F, 1, 2, 4, 0F, 0F, 0F, -0.348F, -0.7F, 0F, -0.348F, -0.7F, 0F, -3.148F, 0F, 0F, -3.148F, 0F, -1.652F, 0F, -0.7F, -1.652F, 0F, -0.7F, -1.652F, -2.8F, 0F, -1.652F, -2.8F); // Cylinder cap
		bodyModel[40].setRotationPoint(0F, 0F, 0F);

		bodyModel[41].addShapeBox(-3.1F, 5.602F, 4.15F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.7F, 0F, -2.8F, 0F, 0F, -2.8F, 0F, -1.652F, -0.348F, -0.7F, -1.652F, -0.348F, -0.7F, -1.652F, -3.148F, 0F, -1.652F, -3.148F); // Cylinder cap
		bodyModel[41].setRotationPoint(0F, 0F, 0F);

		bodyModel[42].addShapeBox(2.8F, 5.098F, 4.15F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.7F, 0F, -2.8F, 0F, 0F, -2.8F, 0F, -1.496F, 0F, -0.7F, -1.496F, 0F, -0.7F, -1.496F, -2.8F, 0F, -1.496F, -2.8F); // Cylinder cap
		bodyModel[42].setRotationPoint(0F, 0F, 0F);

		bodyModel[43].addShapeBox(2.8F, 4.75F, 4.15F, 1, 2, 4, 0F, 0F, 0F, -0.348F, -0.7F, 0F, -0.348F, -0.7F, 0F, -3.148F, 0F, 0F, -3.148F, 0F, -1.652F, 0F, -0.7F, -1.652F, 0F, -0.7F, -1.652F, -2.8F, 0F, -1.652F, -2.8F); // Cylinder cap
		bodyModel[43].setRotationPoint(0F, 0F, 0F);

		bodyModel[44].addShapeBox(2.8F, 5.602F, 4.15F, 1, 2, 4, 0F, 0F, 0F, 0F, -0.7F, 0F, 0F, -0.7F, 0F, -2.8F, 0F, 0F, -2.8F, 0F, -1.652F, -0.348F, -0.7F, -1.652F, -0.348F, -0.7F, -1.652F, -3.148F, 0F, -1.652F, -3.148F); // Cylinder cap
		bodyModel[44].setRotationPoint(0F, 0F, 0F);

		bodyModel[45].addShapeBox(-2F, -0.1F, 2.6F, 9, 3, 4, 0F, -0.4F, 0F, -0.1F, -5.4F, 0F, -0.1F, -5.6F, -0.2F, -2.9F, -0.6F, -0.2F, -2.9F, 0F, -1.8F, 0F, -5F, -1.8F, 0F, -5.2F, -1.65F, -2.4F, -0.2F, -1.65F, -2.4F); // Backpack top
		bodyModel[45].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[13];
		leftArmModel[0] = new ModelRendererTurbo(this, 0, 43, textureX, textureY); // Sleeve and glove
		leftArmModel[1] = new ModelRendererTurbo(this, 88, 18, textureX, textureY); // Pauldron top
		leftArmModel[2] = new ModelRendererTurbo(this, 158, 0, textureX, textureY); // Pauldron
		leftArmModel[3] = new ModelRendererTurbo(this, 0, 14, textureX, textureY); // Pauldron lower
		leftArmModel[4] = new ModelRendererTurbo(this, 176, 64, textureX, textureY); // Pauldron patch
		leftArmModel[5] = new ModelRendererTurbo(this, 116, 58, textureX, textureY); // Pauldron patch lower
		leftArmModel[6] = new ModelRendererTurbo(this, 204, 16, textureX, textureY); // Upper arm plate
		leftArmModel[7] = new ModelRendererTurbo(this, 0, 30, textureX, textureY); // Elbow strap
		leftArmModel[8] = new ModelRendererTurbo(this, 118, 81, textureX, textureY); // Elbow pad
		leftArmModel[9] = new ModelRendererTurbo(this, 204, 86, textureX, textureY); // Elbow stripe
		leftArmModel[10] = new ModelRendererTurbo(this, 112, 0, textureX, textureY); // Gauntlet
		leftArmModel[11] = new ModelRendererTurbo(this, 138, 85, textureX, textureY); // Wrist unit
		leftArmModel[12] = new ModelRendererTurbo(this, 20, 78, textureX, textureY); // Hand guard

		leftArmModel[0].addShapeBox(-1.1F, -2.1F, -2.15F, 9, 25, 9, 0F, 0F, 0F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -4.7F, 0F, 0F, -4.7F, 0F, -12.82F, 0F, -4.75F, -12.82F, 0F, -4.75F, -12.82F, -4.7F, 0F, -12.82F, -4.7F); // Sleeve and glove
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-1.12F, -2.95F, -2.6F, 10, 4, 11, 0F, -0.57F, 0F, -0.9F, -6.43F, 0F, -0.9F, -6.43F, 0F, -6.7F, -0.57F, 0F, -6.7F, 0F, -3.35F, 0F, -5.33F, -3.05F, 0F, -5.33F, -3.05F, -5.8F, 0F, -3.35F, -5.8F); // Pauldron top
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1.14F, -2.3F, -2.85F, 11, 5, 12, 0F, -0.02F, 0F, -0.25F, -6.31F, -0.3F, -0.25F, -6.31F, -0.3F, -6.55F, -0.02F, 0F, -6.55F, 0F, -3.1F, 0F, -5.81F, -2.6F, 0F, -5.81F, -2.6F, -6.3F, 0F, -3.1F, -6.3F); // Pauldron
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(-1.14F, -0.4F, -2.85F, 11, 4, 12, 0F, 0F, 0F, 0F, -5.81F, -0.5F, 0F, -5.81F, -0.5F, -6.3F, 0F, 0F, -6.3F, -0.54F, -3.5F, -0.55F, -5.66F, -1.85F, -0.55F, -5.66F, -1.85F, -6.85F, -0.54F, -3.5F, -6.85F); // Pauldron lower
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(3.2F, -1.95F, -1.75F, 3, 5, 11, 0F, 0F, 0F, -0.2F, -2.518F, 0F, -0.2F, -2.518F, 0F, -7.7F, 0F, 0F, -7.7F, 0F, -3.4F, 0F, -2.137F, -3.4F, 0F, -2.137F, -3.4F, -7.5F, 0F, -3.4F, -7.5F); // Pauldron patch
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(3.2F, -0.05F, -1.75F, 4, 5, 11, 0F, 0F, 0F, 0F, -3.066F, 0F, 0F, -3.066F, 0F, -7.5F, 0F, 0F, -7.5F, 0F, -3.4F, -0.15F, -2.898F, -3.4F, -0.15F, -2.898F, -3.4F, -7.65F, 0F, -3.4F, -7.65F); // Pauldron patch lower
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		leftArmModel[6].addShapeBox(-1.13F, -0.2F, -2.45F, 10, 8, 11, 0F, 0F, 0F, -0.05F, -5.52F, 0F, -0.05F, -5.52F, 0F, -6.15F, 0F, 0F, -6.15F, 0F, -5.1F, 0F, -5.47F, -4.45F, 0F, -5.47F, -4.45F, -6.1F, 0F, -5.1F, -6.1F); // Upper arm plate
		leftArmModel[6].setRotationPoint(0F, 0F, 0F);

		leftArmModel[7].addShapeBox(-1.14F, 4.15F, -2.4F, 10, 2, 11, 0F, 0F, 0F, 0F, -5.46F, 0F, 0F, -5.46F, 0F, -6.2F, 0F, 0F, -6.2F, 0F, -1.2F, 0F, -5.46F, -1.2F, 0F, -5.46F, -1.2F, -6.2F, 0F, -1.2F, -6.2F); // Elbow strap
		leftArmModel[7].setRotationPoint(0F, 0F, 0F);

		leftArmModel[8].addShapeBox(-0.6F, 3.4F, 2.2F, 7, 6, 3, 0F, 0F, 0F, 0F, -3.8F, 0F, 0F, -4.4F, -0.3F, -2.2F, -0.6F, -0.3F, -2.2F, 0F, -3.5F, 0F, -3.8F, -3.5F, 0F, -4.4F, -3.8F, -2.2F, -0.6F, -3.8F, -2.2F); // Elbow pad
		leftArmModel[8].setRotationPoint(0F, 0F, 0F);

		leftArmModel[9].addShapeBox(0.25F, 3.25F, 2.3F, 5, 9, 3, 0F, 0F, 0F, 0F, -3.5F, 0F, 0F, -3.65F, -0.4F, -2.1F, -0.15F, -0.4F, -2.1F, 0F, -6.2F, 0F, -3.5F, -6.2F, 0F, -3.65F, -6.6F, -2.1F, -0.15F, -6.6F, -2.1F); // Elbow stripe
		leftArmModel[9].setRotationPoint(0F, 0F, 0F);

		leftArmModel[10].addShapeBox(-1.16F, 5.75F, -2.7F, 11, 6, 12, 0F, 0F, 0F, 0F, -6.19F, 0F, 0F, -6.19F, 0F, -6.6F, 0F, 0F, -6.6F, -0.03F, -3.3F, -0.35F, -6.52F, -3.3F, -0.35F, -6.52F, -3.3F, -6.95F, -0.03F, -3.3F, -6.95F); // Gauntlet
		leftArmModel[10].setRotationPoint(0F, 0F, 0F);

		leftArmModel[11].addShapeBox(3.1F, 6F, -1.3F, 3, 10, 6, 0F, -0.1F, 0F, 0F, -2.25F, 0F, -0.1F, -2.25F, 0F, -4.65F, -0.1F, 0F, -4.6F, 0F, -7.75F, -0.1F, -2.55F, -7.75F, -0.15F, -2.55F, -7.75F, -4.65F, 0F, -7.75F, -4.6F); // Wrist unit
		leftArmModel[11].setRotationPoint(0F, 0F, 0F);

		leftArmModel[12].addShapeBox(3F, 8.6F, -1.7F, 2, 3, 8, 0F, 0F, 0F, 0F, -1.5F, 0F, -0.2F, -1.5F, 0F, -4.8F, 0F, 0F, -4.6F, 0F, -1.7F, -0.3F, -1.65F, -1.8F, -0.5F, -1.65F, -1.8F, -5.1F, 0F, -1.7F, -4.9F); // Hand guard
		leftArmModel[12].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[13];
		rightArmModel[0] = new ModelRendererTurbo(this, 208, 35, textureX, textureY); // Sleeve and glove
		rightArmModel[1] = new ModelRendererTurbo(this, 158, 17, textureX, textureY); // Pauldron top
		rightArmModel[2] = new ModelRendererTurbo(this, 158, 0, textureX, textureY); // Pauldron
		rightArmModel[3] = new ModelRendererTurbo(this, 204, 0, textureX, textureY); // Pauldron lower
		rightArmModel[4] = new ModelRendererTurbo(this, 36, 62, textureX, textureY); // Pauldron patch
		rightArmModel[5] = new ModelRendererTurbo(this, 116, 58, textureX, textureY); // Pauldron patch lower
		rightArmModel[6] = new ModelRendererTurbo(this, 204, 16, textureX, textureY); // Upper arm plate
		rightArmModel[7] = new ModelRendererTurbo(this, 0, 30, textureX, textureY); // Elbow strap
		rightArmModel[8] = new ModelRendererTurbo(this, 118, 81, textureX, textureY); // Elbow pad
		rightArmModel[9] = new ModelRendererTurbo(this, 204, 86, textureX, textureY); // Elbow stripe
		rightArmModel[10] = new ModelRendererTurbo(this, 112, 0, textureX, textureY); // Gauntlet
		rightArmModel[11] = new ModelRendererTurbo(this, 84, 85, textureX, textureY); // Wrist unit
		rightArmModel[12] = new ModelRendererTurbo(this, 64, 77, textureX, textureY); // Hand guard

		rightArmModel[0].addShapeBox(-3.15F, -2.1F, -2.15F, 9, 25, 9, 0F, 0F, 0F, 0F, -4.75F, 0F, 0F, -4.75F, 0F, -4.7F, 0F, 0F, -4.7F, 0F, -12.82F, 0F, -4.75F, -12.82F, 0F, -4.75F, -12.82F, -4.7F, 0F, -12.82F, -4.7F); // Sleeve and glove
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-3.55F, -2.95F, -2.6F, 10, 4, 11, 0F, -1.1F, 0F, -0.9F, -5.9F, 0F, -0.9F, -5.9F, 0F, -6.7F, -1.1F, 0F, -6.7F, 0F, -3.05F, 0F, -5.33F, -3.35F, 0F, -5.33F, -3.35F, -5.8F, 0F, -3.05F, -5.8F); // Pauldron top
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-4.05F, -2.3F, -2.85F, 11, 5, 12, 0F, -0.5F, -0.3F, -0.25F, -5.83F, 0F, -0.25F, -5.83F, 0F, -6.55F, -0.5F, -0.3F, -6.55F, 0F, -2.6F, 0F, -5.81F, -3.1F, 0F, -5.81F, -3.1F, -6.3F, 0F, -2.6F, -6.3F); // Pauldron
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-4.2F, -0.4F, -2.85F, 11, 4, 12, 0F, -0.15F, -0.5F, 0F, -5.66F, 0F, 0F, -5.66F, 0F, -6.3F, -0.15F, -0.5F, -6.3F, 0F, -1.85F, -0.55F, -6.2F, -3.5F, -0.55F, -6.2F, -3.5F, -6.85F, 0F, -1.85F, -6.85F); // Pauldron lower
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-4.063F, -1.95F, -1.75F, 3, 5, 11, 0F, -0.381F, 0F, -0.2F, -2.137F, 0F, -0.2F, -2.137F, 0F, -7.7F, -0.381F, 0F, -7.7F, 0F, -3.4F, 0F, -2.137F, -3.4F, 0F, -2.137F, -3.4F, -7.5F, 0F, -3.4F, -7.5F); // Pauldron patch
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-4.302F, -0.05F, -1.75F, 4, 5, 11, 0F, -0.168F, 0F, 0F, -2.898F, 0F, 0F, -2.898F, 0F, -7.5F, -0.168F, 0F, -7.5F, 0F, -3.4F, -0.15F, -2.898F, -3.4F, -0.15F, -2.898F, -3.4F, -7.65F, 0F, -3.4F, -7.65F); // Pauldron patch lower
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel[6].addShapeBox(-3.4F, -0.2F, -2.45F, 10, 8, 11, 0F, -0.05F, 0F, -0.05F, -5.47F, 0F, -0.05F, -5.47F, 0F, -6.15F, -0.05F, 0F, -6.15F, 0F, -4.45F, 0F, -5.47F, -5.1F, 0F, -5.47F, -5.1F, -6.1F, 0F, -4.45F, -6.1F); // Upper arm plate
		rightArmModel[6].setRotationPoint(0F, 0F, 0F);

		rightArmModel[7].addShapeBox(-3.4F, 4.15F, -2.4F, 10, 2, 11, 0F, 0F, 0F, 0F, -5.46F, 0F, 0F, -5.46F, 0F, -6.2F, 0F, 0F, -6.2F, 0F, -1.2F, 0F, -5.46F, -1.2F, 0F, -5.46F, -1.2F, -6.2F, 0F, -1.2F, -6.2F); // Elbow strap
		rightArmModel[7].setRotationPoint(0F, 0F, 0F);

		rightArmModel[8].addShapeBox(-2.6F, 3.4F, 2.2F, 7, 6, 3, 0F, 0F, 0F, 0F, -3.8F, 0F, 0F, -4.4F, -0.3F, -2.2F, -0.6F, -0.3F, -2.2F, 0F, -3.5F, 0F, -3.8F, -3.5F, 0F, -4.4F, -3.8F, -2.2F, -0.6F, -3.8F, -2.2F); // Elbow pad
		rightArmModel[8].setRotationPoint(0F, 0F, 0F);

		rightArmModel[9].addShapeBox(-1.75F, 3.25F, 2.3F, 5, 9, 3, 0F, 0F, 0F, 0F, -3.5F, 0F, 0F, -3.65F, -0.4F, -2.1F, -0.15F, -0.4F, -2.1F, 0F, -6.2F, 0F, -3.5F, -6.2F, 0F, -3.65F, -6.6F, -2.1F, -0.15F, -6.6F, -2.1F); // Elbow stripe
		rightArmModel[9].setRotationPoint(0F, 0F, 0F);

		rightArmModel[10].addShapeBox(-3.65F, 5.75F, -2.7F, 11, 6, 12, 0F, 0F, 0F, 0F, -6.19F, 0F, 0F, -6.19F, 0F, -6.6F, 0F, 0F, -6.6F, -0.33F, -3.3F, -0.35F, -6.22F, -3.3F, -0.35F, -6.22F, -3.3F, -6.95F, -0.33F, -3.3F, -6.95F); // Gauntlet
		rightArmModel[10].setRotationPoint(0F, 0F, 0F);

		rightArmModel[11].addShapeBox(-3.85F, 6F, -1.3F, 3, 10, 6, 0F, 0F, 0F, -0.1F, -2.35F, 0F, 0F, -2.35F, 0F, -4.6F, 0F, 0F, -4.65F, -0.3F, -7.75F, -0.15F, -2.25F, -7.75F, -0.1F, -2.25F, -7.75F, -4.6F, -0.3F, -7.75F, -4.65F); // Wrist unit
		rightArmModel[11].setRotationPoint(0F, 0F, 0F);

		rightArmModel[12].addShapeBox(-3.5F, 8.6F, -1.7F, 2, 3, 8, 0F, 0F, 0F, -0.2F, -1.5F, 0F, 0F, -1.5F, 0F, -4.6F, 0F, 0F, -4.8F, -0.15F, -1.8F, -0.5F, -1.5F, -1.7F, -0.3F, -1.5F, -1.7F, -4.9F, -0.15F, -1.8F, -5.1F); // Hand guard
		rightArmModel[12].setRotationPoint(0F, 0F, 0F);
	}
}
