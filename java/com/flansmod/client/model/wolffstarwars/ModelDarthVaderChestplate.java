// This file is for Flan's Flying Mod Version 4.0.x+

// Model: DarthVaderChestplate

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelDarthVaderChestplate extends ModelCustomArmour //Same as Filename
{
	int textureX = 256;
	int textureY = 256;

	public ModelDarthVaderChestplate() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[41];
		bodyModel[0] = new ModelRendererTurbo(this, 200, 27, textureX, textureY); // Padded suit
		bodyModel[1] = new ModelRendererTurbo(this, 176, 97, textureX, textureY); // Robe
		bodyModel[2] = new ModelRendererTurbo(this, 38, 101, textureX, textureY); // Robe
		bodyModel[3] = new ModelRendererTurbo(this, 138, 97, textureX, textureY); // Robe back
		bodyModel[4] = new ModelRendererTurbo(this, 212, 102, textureX, textureY); // Robe lower
		bodyModel[5] = new ModelRendererTurbo(this, 74, 113, textureX, textureY); // Robe lower
		bodyModel[6] = new ModelRendererTurbo(this, 212, 118, textureX, textureY); // Shoulder armour
		bodyModel[7] = new ModelRendererTurbo(this, 136, 123, textureX, textureY); // Shoulder armour
		bodyModel[8] = new ModelRendererTurbo(this, 138, 78, textureX, textureY); // Shoulder armour outer
		bodyModel[9] = new ModelRendererTurbo(this, 196, 137, textureX, textureY); // Shoulder armour outer
		bodyModel[10] = new ModelRendererTurbo(this, 108, 148, textureX, textureY); // Centre rib
		bodyModel[11] = new ModelRendererTurbo(this, 224, 150, textureX, textureY); // Inner rib
		bodyModel[12] = new ModelRendererTurbo(this, 0, 151, textureX, textureY); // Inner rib
		bodyModel[13] = new ModelRendererTurbo(this, 130, 151, textureX, textureY); // Outer rib
		bodyModel[14] = new ModelRendererTurbo(this, 150, 153, textureX, textureY); // Outer rib
		bodyModel[15] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Shoulder yoke
		bodyModel[16] = new ModelRendererTurbo(this, 166, 64, textureX, textureY); // Collar
		bodyModel[17] = new ModelRendererTurbo(this, 116, 52, textureX, textureY); // Control panel
		bodyModel[18] = new ModelRendererTurbo(this, 138, 18, textureX, textureY); // Blue lamp
		bodyModel[19] = new ModelRendererTurbo(this, 62, 20, textureX, textureY); // Red lamp
		bodyModel[20] = new ModelRendererTurbo(this, 62, 25, textureX, textureY); // Switch
		bodyModel[21] = new ModelRendererTurbo(this, 62, 25, textureX, textureY); // Switch
		bodyModel[22] = new ModelRendererTurbo(this, 62, 25, textureX, textureY); // Switch
		bodyModel[23] = new ModelRendererTurbo(this, 62, 33, textureX, textureY); // Red switch
		bodyModel[24] = new ModelRendererTurbo(this, 74, 0, textureX, textureY); // Belt
		bodyModel[25] = new ModelRendererTurbo(this, 224, 137, textureX, textureY); // Buckle
		bodyModel[26] = new ModelRendererTurbo(this, 92, 98, textureX, textureY); // Belt box
		bodyModel[27] = new ModelRendererTurbo(this, 0, 101, textureX, textureY); // Belt box
		bodyModel[28] = new ModelRendererTurbo(this, 138, 23, textureX, textureY); // Green lamp
		bodyModel[29] = new ModelRendererTurbo(this, 62, 41, textureX, textureY); // Green lamp
		bodyModel[30] = new ModelRendererTurbo(this, 138, 23, textureX, textureY); // Green lamp
		bodyModel[31] = new ModelRendererTurbo(this, 62, 41, textureX, textureY); // Green lamp
		bodyModel[32] = new ModelRendererTurbo(this, 116, 45, textureX, textureY); // Belt back
		bodyModel[33] = new ModelRendererTurbo(this, 166, 127, textureX, textureY); // Codpiece
		bodyModel[34] = new ModelRendererTurbo(this, 166, 52, textureX, textureY); // Codpiece tip
		bodyModel[35] = new ModelRendererTurbo(this, 166, 140, textureX, textureY); // Cloak collar
		bodyModel[36] = new ModelRendererTurbo(this, 60, 142, textureX, textureY); // Cloak collar
		bodyModel[37] = new ModelRendererTurbo(this, 74, 129, textureX, textureY); // Cloak shoulder
		bodyModel[38] = new ModelRendererTurbo(this, 30, 131, textureX, textureY); // Cloak shoulder
		bodyModel[39] = new ModelRendererTurbo(this, 136, 142, textureX, textureY); // Cloak nape
		bodyModel[40] = new ModelRendererTurbo(this, 216, 64, textureX, textureY); // Cloak lining

		bodyModel[0].addShapeBox(-4.05F, -0.02F, -2.2F, 18, 27, 10, 0F, 0F, 0F, 0F, -9.9F, 0F, 0F, -9.9F, 0F, -5.6F, 0F, 0F, -5.6F, 0F, -14.93F, 0F, -9.9F, -14.93F, 0F, -9.9F, -14.93F, -5.6F, 0F, -14.93F, -5.6F); // Padded suit
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-4.28F, 1F, -2.6F, 7, 19, 11, 0F, -0.06F, 0F, -0.15F, -4.67F, 0F, 0F, -4.67F, 0F, -6.05F, -0.06F, 0F, -6.05F, 0F, -10.8F, -0.1F, -4.22F, -10.8F, -0.05F, -4.22F, -10.8F, -6.05F, 0F, -10.8F, -6.05F); // Robe
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(1.5F, 1F, -2.6F, 7, 19, 11, 0F, -0.45F, 0F, 0F, -4.28F, 0F, -0.15F, -4.28F, 0F, -6.05F, -0.45F, 0F, -6.05F, 0F, -10.8F, -0.05F, -4.22F, -10.8F, -0.1F, -4.22F, -10.8F, -6.05F, 0F, -10.8F, -6.05F); // Robe
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(-4.2F, 0.4F, 1.8F, 17, 24, 2, 0F, 0F, 0F, 0F, -8.6F, 0F, 0F, -8.6F, 0F, -1.2F, 0F, 0F, -1.2F, 0F, -12.39F, 0F, -8.6F, -12.39F, 0F, -8.6F, -12.39F, -1.2F, 0F, -12.39F, -1.2F); // Robe back
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(-4.32F, 9.2F, -2.55F, 6, 6, 10, 0F, -0.04F, 0F, -0.05F, -3.18F, 0F, 0F, -3.18F, 0F, -5.1F, -0.04F, 0F, -5.1F, 0F, -3.1F, 0F, -3.18F, -3.1F, 0F, -3.18F, -3.1F, -5.1F, 0F, -3.1F, -5F); // Robe lower
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(1.5F, 9.2F, -2.55F, 6, 6, 10, 0F, 0F, 0F, 0F, -3.22F, 0F, -0.05F, -3.22F, 0F, -5.1F, 0F, 0F, -5.1F, 0F, -3.1F, 0F, -3.18F, -3.1F, 0F, -3.18F, -3.1F, -5F, 0F, -3.1F, -5.1F); // Robe lower
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(-2.5F, -0.35F, -3.4F, 9, 13, 6, 0F, -0.125F, -0.225F, -0.7F, -6.5F, 0F, -0.65F, -6.5F, 0F, -4.5F, -0.125F, -0.225F, -4.5F, 0F, -9.55F, -0.105F, -6.5F, -9.4F, 0F, -6.5F, -9.4F, -4.5F, 0F, -9.55F, -4.5F); // Shoulder armour
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(0F, -0.35F, -3.4F, 9, 13, 6, 0F, 0F, 0F, -0.65F, -6.625F, -0.225F, -0.7F, -6.625F, -0.225F, -4.5F, 0F, 0F, -4.5F, 0F, -9.4F, 0F, -6.5F, -9.55F, -0.105F, -6.5F, -9.55F, -4.5F, 0F, -9.4F, -4.5F); // Shoulder armour
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(-5F, -0.125F, -3.295F, 9, 12, 5, 0F, -0.25F, -0.225F, -0.645F, -6.375F, 0F, -0.595F, -6.375F, 0F, -3.605F, -0.25F, -0.225F, -3.605F, 0F, -9.225F, -0.315F, -6.5F, -8.775F, 0F, -6.5F, -8.775F, -3.605F, 0F, -9.225F, -3.605F); // Shoulder armour outer
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(2.375F, -0.125F, -3.295F, 9, 12, 5, 0F, 0F, 0F, -0.595F, -6.625F, -0.225F, -0.645F, -6.625F, -0.225F, -3.605F, 0F, 0F, -3.605F, -0.125F, -8.775F, 0F, -6.375F, -9.225F, -0.315F, -6.375F, -9.225F, -3.605F, -0.125F, -8.775F, -3.605F); // Shoulder armour outer
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(-0.52F, -0.36F, -3.51F, 5, 15, 6, 0F, -0.16F, 0F, -0.65F, -4.12F, 0F, -0.65F, -4.12F, 0F, -4.69F, -0.16F, 0F, -4.69F, 0F, -11.36F, 0F, -3.96F, -11.36F, 0F, -3.96F, -11.36F, -4.69F, 0F, -11.36F, -4.69F); // Centre rib
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(-2.9F, -0.341F, -3.467F, 5, 13, 5, 0F, -0.861F, -0.086F, -0.668F, -3.286F, 0F, -0.651F, -3.286F, 0F, -3.633F, -0.861F, -0.086F, -3.633F, 0F, -9.611F, -0.098F, -3.7F, -9.47F, 0F, -3.7F, -9.47F, -3.633F, 0F, -9.611F, -3.633F); // Inner rib
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(1.186F, -0.341F, -3.467F, 5, 13, 5, 0F, 0F, 0F, -0.651F, -4.147F, -0.086F, -0.668F, -4.147F, -0.086F, -3.633F, 0F, 0F, -3.633F, -0.414F, -9.47F, 0F, -3.286F, -9.611F, -0.098F, -3.286F, -9.611F, -3.633F, -0.414F, -9.47F, -3.633F); // Inner rib
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(-4.6F, -0.212F, -3.327F, 5, 12, 5, 0F, -1.091F, -0.107F, -0.556F, -2.866F, 0F, -0.537F, -2.866F, 0F, -3.773F, -1.091F, -0.107F, -3.773F, 0F, -9.046F, -0.172F, -3.7F, -8.799F, 0F, -3.7F, -8.799F, -3.773F, 0F, -9.046F, -3.773F); // Outer rib
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(2.466F, -0.212F, -3.327F, 5, 12, 5, 0F, 0F, 0F, -0.537F, -3.957F, -0.107F, -0.556F, -3.957F, -0.107F, -3.773F, 0F, 0F, -3.773F, -0.834F, -8.799F, 0F, -2.866F, -9.046F, -0.172F, -2.866F, -9.046F, -3.773F, -0.834F, -8.799F, -3.773F); // Outer rib
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(-4.75F, -0.62F, -2.7F, 24, 7, 13, 0F, -2.25F, 0F, -0.4F, -16.75F, 0F, -0.4F, -16.75F, 0F, -8.1F, -2.25F, 0F, -8.1F, 0F, -6.26F, 0F, -14.5F, -6.26F, 0F, -14.5F, -6.26F, -7.8F, 0F, -6.26F, -7.8F); // Shoulder yoke
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(-3.5F, -1F, -2.75F, 14, 2, 11, 0F, -0.2F, 0F, -0.15F, -7.2F, 0F, -0.15F, -7.2F, 0F, -5.65F, -0.2F, 0F, -5.65F, 0F, -1.4F, 0F, -7F, -1.4F, 0F, -7F, -1.4F, -5.5F, 0F, -1.4F, -5.5F); // Collar
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(-1.75F, 3.6F, -3.4F, 18, 19, 7, 0F, 0F, 0F, 0F, -14.55F, 0F, 0F, -14.55F, 0F, -5.6F, 0F, 0F, -5.6F, 0F, -15.2F, 0F, -14.55F, -15.2F, 0F, -14.55F, -15.2F, -5.6F, 0F, -15.2F, -5.6F); // Control panel
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(0.27F, 4.14F, -3.53F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.42F, 0F, 0F, -2.42F, 0F, -1.77F, 0F, 0F, -1.77F, 0F, -2.44F, 0F, -2.42F, -2.44F, 0F, -2.42F, -2.44F, -1.77F, 0F, -2.44F, -1.77F); // Blue lamp
		bodyModel[18].setRotationPoint(0F, 0F, 0F);
		bodyModel[18].glow = true;

		bodyModel[19].addShapeBox(0.27F, 4.88F, -3.53F, 3, 3, 2, 0F, 0F, 0F, 0F, -2.42F, 0F, 0F, -2.42F, 0F, -1.77F, 0F, 0F, -1.77F, 0F, -2.44F, 0F, -2.42F, -2.44F, 0F, -2.42F, -2.44F, -1.77F, 0F, -2.44F, -1.77F); // Red lamp
		bodyModel[19].setRotationPoint(0F, 0F, 0F);
		bodyModel[19].glow = true;

		bodyModel[20].addShapeBox(-1.05F, 5.86F, -3.62F, 2, 6, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -4.98F, -0.14F, -1.6F, -4.98F, -0.14F, -1.6F, -4.98F, -1.68F, 0F, -4.98F, -1.68F); // Switch
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(-0.51F, 5.86F, -3.62F, 2, 6, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -4.98F, -0.14F, -1.6F, -4.98F, -0.14F, -1.6F, -4.98F, -1.68F, 0F, -4.98F, -1.68F); // Switch
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(0.03F, 5.86F, -3.62F, 2, 6, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -4.98F, -0.14F, -1.6F, -4.98F, -0.14F, -1.6F, -4.98F, -1.68F, 0F, -4.98F, -1.68F); // Switch
		bodyModel[22].setRotationPoint(0F, 0F, 0F);

		bodyModel[23].addShapeBox(0.57F, 5.86F, -3.62F, 2, 6, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.68F, 0F, 0F, -1.68F, 0F, -4.98F, -0.14F, -1.6F, -4.98F, -0.14F, -1.6F, -4.98F, -1.68F, 0F, -4.98F, -1.68F); // Red switch
		bodyModel[23].setRotationPoint(0F, 0F, 0F);
		bodyModel[23].glow = true;

		bodyModel[24].addShapeBox(-4.42F, 8.85F, -2.78F, 23, 4, 14, 0F, 0F, 0F, 0F, -14.16F, 0F, 0F, -14.16F, 0F, -8.44F, 0F, 0F, -8.44F, 0F, -2.75F, 0F, -14.16F, -2.75F, 0F, -14.16F, -2.75F, -8.44F, 0F, -2.75F, -8.44F); // Belt
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(-1.08F, 8.55F, -3.18F, 11, 10, 3, 0F, 0F, 0F, 0F, -8.84F, 0F, 0F, -8.84F, 0F, -2.42F, 0F, 0F, -2.42F, 0F, -8.17F, 0F, -8.84F, -8.17F, 0F, -8.84F, -8.17F, -2.42F, 0F, -8.17F, -2.42F); // Buckle
		bodyModel[25].setRotationPoint(0F, 0F, 0F);

		bodyModel[26].addShapeBox(-4.5F, 8.4F, -3.42F, 14, 10, 5, 0F, 0F, 0F, 0F, -11.3F, 0F, 0F, -11.3F, 0F, -4.18F, 0F, 0F, -4.18F, 0F, -8F, 0F, -11.3F, -8F, 0F, -11.3F, -8F, -4.18F, 0F, -8F, -4.18F); // Belt box
		bodyModel[26].setRotationPoint(0F, 0F, 0F);

		bodyModel[27].addShapeBox(1.8F, 8.4F, -3.42F, 14, 10, 5, 0F, 0F, 0F, 0F, -11.3F, 0F, 0F, -11.3F, 0F, -4.18F, 0F, 0F, -4.18F, 0F, -8F, 0F, -11.3F, -8F, 0F, -11.3F, -8F, -4.18F, 0F, -8F, -4.18F); // Belt box
		bodyModel[27].setRotationPoint(0F, 0F, 0F);

		bodyModel[28].addShapeBox(-2.56F, 8.79F, -3.52F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.78F, 0F, 0F, -1.78F, 0F, -1.6F, 0F, -1.6F, -1.6F, 0F, -1.6F, -1.6F, -1.78F, 0F, -1.6F, -1.78F); // Green lamp
		bodyModel[28].setRotationPoint(0F, 0F, 0F);
		bodyModel[28].glow = true;

		bodyModel[29].addShapeBox(2.16F, 8.79F, -3.52F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.78F, 0F, 0F, -1.78F, 0F, -1.6F, 0F, -1.6F, -1.6F, 0F, -1.6F, -1.6F, -1.78F, 0F, -1.6F, -1.78F); // Green lamp
		bodyModel[29].setRotationPoint(0F, 0F, 0F);
		bodyModel[29].glow = true;

		bodyModel[30].addShapeBox(-3.18F, 8.79F, -3.52F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.78F, 0F, 0F, -1.78F, 0F, -1.6F, 0F, -1.6F, -1.6F, 0F, -1.6F, -1.6F, -1.78F, 0F, -1.6F, -1.78F); // Green lamp
		bodyModel[30].setRotationPoint(0F, 0F, 0F);
		bodyModel[30].glow = true;

		bodyModel[31].addShapeBox(2.78F, 8.79F, -3.52F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.6F, 0F, 0F, -1.6F, 0F, -1.78F, 0F, 0F, -1.78F, 0F, -1.6F, 0F, -1.6F, -1.6F, 0F, -1.6F, -1.6F, -1.78F, 0F, -1.6F, -1.78F); // Green lamp
		bodyModel[31].setRotationPoint(0F, 0F, 0F);
		bodyModel[31].glow = true;

		bodyModel[32].addShapeBox(-1.9F, 9F, 2.6F, 10, 3, 1, 0F, 0F, 0F, 0F, -6.2F, 0F, 0F, -6.2F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -2F, 0F, -6.2F, -2F, 0F, -6.2F, -2F, -0.65F, 0F, -2F, -0.65F); // Belt back
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		bodyModel[33].addShapeBox(-1.35F, 10F, -2.95F, 11, 9, 4, 0F, 0F, 0F, -0.23F, -8.3F, 0F, -0.23F, -8.3F, 0F, -3.05F, 0F, 0F, -3.05F, -0.35F, -6.9F, 0F, -8.65F, -6.9F, 0F, -8.65F, -6.9F, -3.05F, -0.35F, -6.9F, -3.05F); // Codpiece
		bodyModel[33].setRotationPoint(0F, 0F, 0F);

		bodyModel[34].addShapeBox(-1F, 12.1F, -2.95F, 8, 7, 5, 0F, 0F, 0F, 0F, -6F, 0F, 0F, -6F, 0F, -3.85F, 0F, 0F, -3.85F, -0.5F, -5.6F, -0.35F, -6.5F, -5.6F, -0.35F, -6.5F, -5.6F, -3.85F, -0.5F, -5.6F, -3.85F); // Codpiece tip
		bodyModel[34].setRotationPoint(0F, 0F, 0F);

		bodyModel[35].addShapeBox(-3.6F, -1.1F, -3.08F, 4, 4, 9, 0F, -0.25F, -0.28F, -0.36F, -2.65F, -0.1F, -0.36F, -2.65F, 0F, -5.72F, -0.25F, -0.15F, -5.72F, 0F, -2.45F, -0.08F, -2.55F, -2.55F, 0F, -2.55F, -2.55F, -5.72F, 0F, -2.45F, -5.72F); // Cloak collar
		bodyModel[35].setRotationPoint(0F, 0F, 0F);

		bodyModel[36].addShapeBox(2.15F, -1.1F, -3.08F, 4, 4, 9, 0F, -0.1F, -0.1F, -0.36F, -2.8F, -0.28F, -0.36F, -2.8F, -0.15F, -5.72F, -0.1F, 0F, -5.72F, 0F, -2.55F, 0F, -2.55F, -2.45F, -0.08F, -2.55F, -2.45F, -5.72F, 0F, -2.55F, -5.72F); // Cloak collar
		bodyModel[36].setRotationPoint(0F, 0F, 0F);

		bodyModel[37].addShapeBox(-4.95F, -1.05F, -0.4F, 7, 5, 8, 0F, 0F, -0.75F, 0F, -4.05F, -0.05F, 0F, -4.05F, 0F, -4.67F, 0F, -0.63F, -4.67F, 0F, -2.75F, 0F, -4.05F, -2.75F, 0F, -4.05F, -2.75F, -4.67F, 0F, -2.75F, -4.67F); // Cloak shoulder
		bodyModel[37].setRotationPoint(0F, 0F, 0F);

		bodyModel[38].addShapeBox(2F, -1.05F, -0.4F, 7, 5, 8, 0F, 0F, -0.05F, 0F, -4.05F, -0.75F, 0F, -4.05F, -0.63F, -4.67F, 0F, 0F, -4.67F, 0F, -2.75F, 0F, -4.05F, -2.75F, 0F, -4.05F, -2.75F, -4.67F, 0F, -2.75F, -4.67F); // Cloak shoulder
		bodyModel[38].setRotationPoint(0F, 0F, 0F);

		bodyModel[39].addShapeBox(-2.05F, -1.08F, 2F, 10, 6, 3, 0F, 0F, 0F, 0F, -5.9F, 0F, 0F, -5.9F, 0F, -2.03F, 0F, 0F, -2.03F, 0F, -3.69F, 0F, -5.9F, -3.69F, 0F, -5.9F, -3.69F, -2.03F, 0F, -3.69F, -2.03F); // Cloak nape
		bodyModel[39].setRotationPoint(0F, 0F, 0F);

		bodyModel[40].addShapeBox(-4.95F, 1.2F, 2.2F, 16, 11, 2, 0F, 0F, 0F, 0F, -6.1F, 0F, 0F, -6.1F, 0F, -1.27F, 0F, 0F, -1.27F, -0.35F, -4.7F, 0F, -6.45F, -4.7F, 0F, -6.45F, -4.7F, -1.05F, -0.35F, -4.7F, -1.05F); // Cloak lining
		bodyModel[40].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[6];
		leftArmModel[0] = new ModelRendererTurbo(this, 46, 71, textureX, textureY); // Sleeve
		leftArmModel[1] = new ModelRendererTurbo(this, 74, 18, textureX, textureY); // Shoulder cap
		leftArmModel[2] = new ModelRendererTurbo(this, 138, 27, textureX, textureY); // Shoulder bell
		leftArmModel[3] = new ModelRendererTurbo(this, 212, 77, textureX, textureY); // Cloak over the shoulder
		leftArmModel[4] = new ModelRendererTurbo(this, 58, 45, textureX, textureY); // Gauntlet cuff
		leftArmModel[5] = new ModelRendererTurbo(this, 92, 78, textureX, textureY); // Glove

		leftArmModel[0].addShapeBox(-1.08F, -2.1F, -2.12F, 11, 18, 12, 0F, 0F, 0F, 0F, -6.8F, 0F, 0F, -6.8F, 0F, -7.76F, 0F, 0F, -7.76F, 0F, -11.3F, 0F, -6.8F, -11.3F, 0F, -6.8F, -11.3F, -7.76F, 0F, -11.3F, -7.76F); // Sleeve
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-1.05F, -2.52F, -2.95F, 15, 10, 17, 0F, 0F, 0F, -0.65F, -11.05F, -0.32F, -0.65F, -11.05F, -0.32F, -11.85F, 0F, 0F, -11.85F, 0F, -7.03F, 0F, -10.3F, -7.68F, 0F, -10.3F, -7.68F, -11.55F, 0F, -7.03F, -11.55F); // Shoulder cap
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1.11F, -0.4F, -2.7F, 15, 9, 16, 0F, 0F, -0.6F, -0.2F, -10.54F, 0F, -0.2F, -10.54F, 0F, -10.9F, 0F, -0.6F, -10.9F, 0F, -6.9F, 0F, -10.29F, -6.3F, 0F, -10.29F, -6.3F, -10.75F, 0F, -6.9F, -10.75F); // Shoulder bell
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(-1.03F, -2.72F, -0.7F, 12, 16, 9, 0F, 0F, 0F, -0.2F, -7.77F, -0.27F, 0F, -7.67F, -0.32F, -5.55F, 0F, 0F, -5.4F, 0F, -10.68F, -1.6F, -7.02F, -10.38F, -1.7F, -7.02F, -9.38F, -5.5F, 0F, -9.68F, -5.45F); // Cloak over the shoulder
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(-1.14F, 3.7F, -2.62F, 14, 11, 15, 0F, 0F, -0.5F, 0F, -9.21F, 0F, 0F, -9.21F, 0F, -9.76F, 0F, -0.5F, -9.76F, -0.01F, -7.1F, -0.32F, -9.54F, -7.1F, -0.32F, -9.54F, -7.1F, -10.08F, -0.01F, -7.1F, -10.08F); // Gauntlet cuff
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(-1.09F, 7.4F, -2.14F, 11, 8, 12, 0F, 0F, 0F, 0F, -6.77F, 0F, 0F, -6.77F, 0F, -7.72F, 0F, 0F, -7.72F, 0F, -5.3F, 0F, -6.77F, -5.3F, 0F, -6.77F, -5.3F, -7.72F, 0F, -5.3F, -7.72F); // Glove
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[6];
		rightArmModel[0] = new ModelRendererTurbo(this, 0, 71, textureX, textureY); // Sleeve
		rightArmModel[1] = new ModelRendererTurbo(this, 148, 0, textureX, textureY); // Shoulder cap
		rightArmModel[2] = new ModelRendererTurbo(this, 0, 20, textureX, textureY); // Shoulder bell
		rightArmModel[3] = new ModelRendererTurbo(this, 212, 0, textureX, textureY); // Cloak over the shoulder
		rightArmModel[4] = new ModelRendererTurbo(this, 0, 45, textureX, textureY); // Gauntlet cuff
		rightArmModel[5] = new ModelRendererTurbo(this, 166, 77, textureX, textureY); // Glove

		rightArmModel[0].addShapeBox(-3.12F, -2.1F, -2.12F, 11, 18, 12, 0F, 0F, 0F, 0F, -6.8F, 0F, 0F, -6.8F, 0F, -7.76F, 0F, 0F, -7.76F, 0F, -11.3F, 0F, -6.8F, -11.3F, 0F, -6.8F, -11.3F, -7.76F, 0F, -11.3F, -7.76F); // Sleeve
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-3.65F, -2.52F, -2.95F, 15, 10, 17, 0F, -0.75F, -0.32F, -0.65F, -10.3F, 0F, -0.65F, -10.3F, 0F, -11.85F, -0.75F, -0.32F, -11.85F, 0F, -7.68F, 0F, -10.3F, -7.03F, 0F, -10.3F, -7.03F, -11.55F, 0F, -7.68F, -11.55F); // Shoulder cap
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-3.6F, -0.4F, -2.7F, 15, 9, 16, 0F, -0.25F, 0F, -0.2F, -10.29F, -0.6F, -0.2F, -10.29F, -0.6F, -10.9F, -0.25F, 0F, -10.9F, 0F, -6.3F, 0F, -10.29F, -6.9F, 0F, -10.29F, -6.9F, -10.75F, 0F, -6.3F, -10.75F); // Shoulder bell
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-3.95F, -2.72F, -0.7F, 12, 16, 9, 0F, -0.75F, -0.27F, 0F, -7.02F, 0F, -0.2F, -7.02F, 0F, -5.4F, -0.65F, -0.32F, -5.55F, 0F, -10.38F, -1.7F, -7.02F, -10.68F, -1.6F, -7.02F, -9.68F, -5.45F, 0F, -9.38F, -5.5F); // Cloak over the shoulder
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-3.65F, 3.7F, -2.62F, 14, 11, 15, 0F, 0F, 0F, 0F, -9.21F, -0.5F, 0F, -9.21F, -0.5F, -9.76F, 0F, 0F, -9.76F, -0.33F, -7.1F, -0.32F, -9.22F, -7.1F, -0.32F, -9.22F, -7.1F, -10.08F, -0.33F, -7.1F, -10.08F); // Gauntlet cuff
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-3.14F, 7.4F, -2.14F, 11, 8, 12, 0F, 0F, 0F, 0F, -6.77F, 0F, 0F, -6.77F, 0F, -7.72F, 0F, 0F, -7.72F, 0F, -5.3F, 0F, -6.77F, -5.3F, 0F, -6.77F, -5.3F, -7.72F, 0F, -5.3F, -7.72F); // Glove
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);

		leftLegModel = new ModelRendererTurbo[3];
		leftLegModel[0] = new ModelRendererTurbo(this, 0, 116, textureX, textureY); // Robe side
		leftLegModel[1] = new ModelRendererTurbo(this, 184, 154, textureX, textureY); // Robe front
		leftLegModel[2] = new ModelRendererTurbo(this, 86, 148, textureX, textureY); // Robe back

		leftLegModel[0].addShapeBox(2.3F, -0.37F, -3.25F, 1, 21, 14, 0F, 0F, 0F, -0.63F, -0.84F, 0F, -0.63F, -0.84F, 0F, -8.15F, 0F, 0F, -8.15F, -1F, -9.76F, 0F, 0.26F, -9.76F, 0F, 0.26F, -9.76F, -6.7F, -1F, -9.76F, -6.7F); // Robe side
		leftLegModel[0].setRotationPoint(0F, 0F, 0F);

		leftLegModel[1].addShapeBox(0.05F, -0.4F, -3.4F, 6, 26, 1, 0F, 0F, 0F, -0.74F, -3.55F, 0F, -0.68F, -3.55F, 0F, -0.05F, 0F, 0F, 0F, -1.7F, -14.7F, -0.1F, -2.45F, -14.7F, 0F, -2.45F, -14.7F, -0.7F, -1.7F, -14.7F, -0.65F); // Robe front
		leftLegModel[1].setRotationPoint(0F, 0F, 0F);

		leftLegModel[2].addShapeBox(-1.9F, -0.4F, 2.4F, 10, 21, 1, 0F, 0F, 0F, 0F, -5.6F, 0F, 0F, -5.6F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -9.7F, -1.5F, -4.5F, -9.7F, -1.45F, -4.5F, -9.7F, 0.72F, 0F, -9.7F, 0.8F); // Robe back
		leftLegModel[2].setRotationPoint(0F, 0F, 0F);

		rightLegModel = new ModelRendererTurbo[3];
		rightLegModel[0] = new ModelRendererTurbo(this, 106, 113, textureX, textureY); // Robe side
		rightLegModel[1] = new ModelRendererTurbo(this, 170, 153, textureX, textureY); // Robe front
		rightLegModel[2] = new ModelRendererTurbo(this, 30, 144, textureX, textureY); // Robe back

		rightLegModel[0].addShapeBox(-3.56F, -0.37F, -3.25F, 1, 21, 14, 0F, -1.1F, 0F, -0.63F, 0.26F, 0F, -0.63F, 0.26F, 0F, -8.15F, -1.1F, 0F, -8.15F, 0F, -9.76F, 0F, -0.74F, -9.76F, 0F, -0.74F, -9.76F, -6.7F, 0F, -9.76F, -6.7F); // Robe side
		rightLegModel[0].setRotationPoint(0F, 0F, 0F);

		rightLegModel[1].addShapeBox(-3.6F, -0.4F, -3.4F, 6, 26, 1, 0F, -1.1F, 0F, -0.68F, -2.45F, 0F, -0.74F, -2.45F, 0F, 0F, -1.1F, 0F, -0.05F, 0F, -14.7F, 0F, -4.15F, -14.7F, -0.1F, -4.15F, -14.7F, -0.65F, 0F, -14.7F, -0.7F); // Robe front
		rightLegModel[1].setRotationPoint(0F, 0F, 0F);

		rightLegModel[2].addShapeBox(-3.6F, -0.4F, 2.4F, 10, 21, 1, 0F, -1.1F, 0F, 0F, -4.5F, 0F, 0F, -4.5F, 0F, -0.75F, -1.1F, 0F, -0.75F, 0F, -9.7F, -1.45F, -4.5F, -9.7F, -1.5F, -4.5F, -9.7F, 0.8F, 0F, -9.7F, 0.72F); // Robe back
		rightLegModel[2].setRotationPoint(0F, 0F, 0F);
	}
}
