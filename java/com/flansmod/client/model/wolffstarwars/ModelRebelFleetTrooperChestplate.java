// This file is for Flan's Flying Mod Version 4.0.x+

// Model: RebelFleetTrooperChestplate

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelRebelFleetTrooperChestplate extends ModelCustomArmour //Same as Filename
{
	int textureX = 256;
	int textureY = 128;

	public ModelRebelFleetTrooperChestplate() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[33];
		bodyModel[0] = new ModelRendererTurbo(this, 54, 0, textureX, textureY); // Shirt
		bodyModel[1] = new ModelRendererTurbo(this, 106, 0, textureX, textureY); // Shirt collar
		bodyModel[2] = new ModelRendererTurbo(this, 236, 59, textureX, textureY); // Collar wing
		bodyModel[3] = new ModelRendererTurbo(this, 94, 64, textureX, textureY); // Collar wing
		bodyModel[4] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Belt
		bodyModel[5] = new ModelRendererTurbo(this, 38, 17, textureX, textureY); // Buckle
		bodyModel[6] = new ModelRendererTurbo(this, 38, 20, textureX, textureY); // Buckle
		bodyModel[7] = new ModelRendererTurbo(this, 38, 23, textureX, textureY); // Buckle
		bodyModel[8] = new ModelRendererTurbo(this, 106, 54, textureX, textureY); // Vest front upper
		bodyModel[9] = new ModelRendererTurbo(this, 74, 56, textureX, textureY); // Vest front upper
		bodyModel[10] = new ModelRendererTurbo(this, 232, 0, textureX, textureY); // Vest front
		bodyModel[11] = new ModelRendererTurbo(this, 144, 49, textureX, textureY); // Vest front
		bodyModel[12] = new ModelRendererTurbo(this, 182, 43, textureX, textureY); // Vest shoulder
		bodyModel[13] = new ModelRendererTurbo(this, 0, 44, textureX, textureY); // Vest shoulder
		bodyModel[14] = new ModelRendererTurbo(this, 164, 49, textureX, textureY); // Vest side
		bodyModel[15] = new ModelRendererTurbo(this, 126, 54, textureX, textureY); // Vest side
		bodyModel[16] = new ModelRendererTurbo(this, 152, 0, textureX, textureY); // Vest back
		bodyModel[17] = new ModelRendererTurbo(this, 182, 56, textureX, textureY); // Chest pocket
		bodyModel[18] = new ModelRendererTurbo(this, 96, 28, textureX, textureY); // Pen loop
		bodyModel[19] = new ModelRendererTurbo(this, 232, 18, textureX, textureY); // Vest pocket
		bodyModel[20] = new ModelRendererTurbo(this, 218, 59, textureX, textureY); // Chest pocket
		bodyModel[21] = new ModelRendererTurbo(this, 232, 18, textureX, textureY); // Vest pocket
		bodyModel[22] = new ModelRendererTurbo(this, 74, 47, textureX, textureY); // Back pocket
		bodyModel[23] = new ModelRendererTurbo(this, 76, 40, textureX, textureY); // Vest rear pockets
		bodyModel[24] = new ModelRendererTurbo(this, 112, 64, textureX, textureY); // Bandolier
		bodyModel[25] = new ModelRendererTurbo(this, 74, 66, textureX, textureY); // Bandolier back
		bodyModel[26] = new ModelRendererTurbo(this, 114, 40, textureX, textureY); // Bandolier shoulder
		bodyModel[27] = new ModelRendererTurbo(this, 38, 13, textureX, textureY); // Bandolier capsule
		bodyModel[28] = new ModelRendererTurbo(this, 38, 13, textureX, textureY); // Bandolier capsule
		bodyModel[29] = new ModelRendererTurbo(this, 0, 57, textureX, textureY); // Hip pouch
		bodyModel[30] = new ModelRendererTurbo(this, 18, 57, textureX, textureY); // Hip pouch
		bodyModel[31] = new ModelRendererTurbo(this, 76, 28, textureX, textureY); // Hip pouch rear
		bodyModel[32] = new ModelRendererTurbo(this, 200, 56, textureX, textureY); // Canteen pouch

		bodyModel[0].addShapeBox(-4.1F, -0.02F, -2.16F, 17, 19, 9, 0F, 0F, 0F, 0F, -8.8F, 0F, 0F, -8.8F, 0F, -4.68F, 0F, 0F, -4.68F, 0F, -9.53F, 0F, -8.8F, -9.53F, 0F, -8.8F, -9.53F, -4.68F, 0F, -9.53F, -4.68F); // Shirt
		bodyModel[0].setRotationPoint(0F, 0F, 0F);

		bodyModel[1].addShapeBox(-3F, -0.45F, -2.6F, 12, 3, 11, 0F, -0.25F, 0F, 0F, -6.25F, 0F, 0F, -6.25F, 0F, -5.8F, -0.25F, 0F, -5.8F, 0F, -1.65F, -0.15F, -6F, -1.65F, -0.15F, -6F, -1.65F, -5.9F, 0F, -1.65F, -5.9F); // Shirt collar
		bodyModel[1].setRotationPoint(0F, 0F, 0F);

		bodyModel[2].addShapeBox(-2.7F, -0.45F, -2.8F, 7, 5, 2, 0F, 0F, 0F, -0.05F, -4.8F, -0.6F, 0F, -4.8F, -0.6F, -1.5F, 0F, 0F, -1.5F, -0.1F, -3.6F, -0.1F, -5.3F, -3F, -0.08F, -5.3F, -3F, -1.5F, -0.1F, -3.6F, -1.5F); // Collar wing
		bodyModel[2].setRotationPoint(0F, 0F, 0F);

		bodyModel[3].addShapeBox(0.5F, -0.45F, -2.8F, 7, 5, 2, 0F, 0F, -0.6F, 0F, -4.8F, 0F, -0.05F, -4.8F, 0F, -1.5F, 0F, -0.6F, -1.5F, -0.5F, -3F, -0.08F, -4.9F, -3.6F, -0.1F, -4.9F, -3.6F, -1.5F, -0.5F, -3F, -1.5F); // Collar wing
		bodyModel[3].setRotationPoint(0F, 0F, 0F);

		bodyModel[4].addShapeBox(-4.2F, 8.3F, -2.42F, 17, 3, 10, 0F, 0F, 0F, 0F, -8.6F, 0F, 0F, -8.6F, 0F, -5.16F, 0F, 0F, -5.16F, 0F, -1.8F, 0F, -8.6F, -1.8F, 0F, -8.6F, -1.8F, -5.16F, 0F, -1.8F, -5.16F); // Belt
		bodyModel[4].setRotationPoint(0F, 0F, 0F);

		bodyModel[5].addShapeBox(-0.86F, 8.28F, -2.68F, 6, 2, 1, 0F, -0.499F, 0F, 0F, -4.779F, 0F, 0F, -4.779F, 0F, -0.72F, -0.499F, 0F, -0.72F, 0F, -1.64F, 0F, -4.28F, -1.64F, 0F, -4.28F, -1.64F, -0.72F, 0F, -1.64F, -0.72F); // Buckle
		bodyModel[5].setRotationPoint(0F, 0F, 0F);

		bodyModel[6].addShapeBox(-0.86F, 8.64F, -2.68F, 6, 2, 1, 0F, 0F, 0F, 0F, -4.28F, 0F, 0F, -4.28F, 0F, -0.72F, 0F, 0F, -0.72F, 0F, -1.48F, 0F, -4.28F, -1.48F, 0F, -4.28F, -1.48F, -0.72F, 0F, -1.48F, -0.72F); // Buckle
		bodyModel[6].setRotationPoint(0F, 0F, 0F);

		bodyModel[7].addShapeBox(-0.86F, 9.16F, -2.68F, 6, 2, 1, 0F, 0F, 0F, 0F, -4.28F, 0F, 0F, -4.28F, 0F, -0.72F, 0F, 0F, -0.72F, -0.499F, -1.64F, 0F, -4.779F, -1.64F, 0F, -4.779F, -1.64F, -0.72F, -0.499F, -1.64F, -0.72F); // Buckle
		bodyModel[7].setRotationPoint(0F, 0F, 0F);

		bodyModel[8].addShapeBox(-4.436F, 0.2F, -2.616F, 7, 7, 3, 0F, -0.034F, 0F, -0.062F, -4.714F, 0F, -0.062F, -4.714F, 0F, -2.484F, -0.036F, 0F, -1.984F, 0F, -4F, 0F, -3.764F, -4F, 0F, -3.764F, -4F, -2.484F, -0.036F, -4F, -1.984F); // Vest front upper
		bodyModel[8].setRotationPoint(0F, 0F, 0F);

		bodyModel[9].addShapeBox(1.2F, 0.2F, -2.616F, 7, 7, 3, 0F, -0.95F, 0F, -0.062F, -3.798F, 0F, -0.062F, -3.8F, 0F, -1.984F, -0.95F, 0F, -2.484F, 0F, -4F, 0F, -3.764F, -4F, 0F, -3.8F, -4F, -1.984F, 0F, -4F, -2.484F); // Vest front upper
		bodyModel[9].setRotationPoint(0F, 0F, 0F);

		bodyModel[10].addShapeBox(-4.52F, 3.2F, -2.77F, 7, 15, 3, 0F, -0.084F, 0F, -0.154F, -3.68F, 0F, -0.154F, -3.68F, 0F, -2.33F, -0.12F, 0F, -1.83F, 0F, -7.6F, 0F, -3.803F, -7.6F, 0F, -3.803F, -7.6F, -2.33F, -0.12F, -7.6F, -1.83F); // Vest front
		bodyModel[10].setRotationPoint(0F, 0F, 0F);

		bodyModel[11].addShapeBox(1.2F, 3.2F, -2.77F, 7, 15, 3, 0F, 0F, 0F, -0.154F, -3.764F, 0F, -0.154F, -3.8F, 0F, -1.83F, 0F, 0F, -2.33F, -0.123F, -7.6F, 0F, -3.68F, -7.6F, 0F, -3.8F, -7.6F, -1.83F, -0.123F, -7.6F, -2.33F); // Vest front
		bodyModel[11].setRotationPoint(0F, 0F, 0F);

		bodyModel[12].addShapeBox(-4.42F, -0.36F, -2.56F, 5, 2, 11, 0F, -0.07F, 0F, -0.06F, -2.73F, 0F, -0.06F, -2.73F, 0F, -5.94F, -0.07F, 0F, -5.94F, 0F, -1.39F, 0F, -2.7F, -1.39F, 0F, -2.7F, -1.39F, -5.84F, 0F, -1.39F, -5.84F); // Vest shoulder
		bodyModel[12].setRotationPoint(0F, 0F, 0F);

		bodyModel[13].addShapeBox(2.12F, -0.36F, -2.56F, 5, 2, 11, 0F, -0.03F, 0F, -0.06F, -2.77F, 0F, -0.06F, -2.77F, 0F, -5.94F, -0.03F, 0F, -5.94F, 0F, -1.39F, 0F, -2.7F, -1.39F, 0F, -2.7F, -1.39F, -5.84F, 0F, -1.39F, -5.84F); // Vest shoulder
		bodyModel[13].setRotationPoint(0F, 0F, 0F);

		bodyModel[14].addShapeBox(-4.53F, 1.3F, -1.7F, 2, 17, 7, 0F, -0.08F, 0F, 0F, -1.37F, 0F, 0F, -1.37F, 0F, -3.4F, -0.08F, 0F, -3.4F, 0F, -7.7F, 0F, -1.37F, -7.7F, 0F, -1.37F, -7.7F, -3.4F, 0F, -7.7F, -3.4F); // Vest side
		bodyModel[14].setRotationPoint(0F, 0F, 0F);

		bodyModel[15].addShapeBox(3.9F, 1.3F, -1.7F, 2, 17, 7, 0F, 0F, 0F, 0F, -1.45F, 0F, 0F, -1.45F, 0F, -3.4F, 0F, 0F, -3.4F, 0F, -7.7F, 0F, -1.37F, -7.7F, 0F, -1.37F, -7.7F, -3.4F, 0F, -7.7F, -3.4F); // Vest side
		bodyModel[15].setRotationPoint(0F, 0F, 0F);

		bodyModel[16].addShapeBox(-4.52F, 0.1F, 1.85F, 19, 22, 2, 0F, -0.12F, 0F, 0F, -10.08F, 0F, 0F, -10.08F, 0F, -1.25F, -0.12F, 0F, -1.25F, 0F, -11.5F, 0F, -9.96F, -11.5F, 0F, -9.96F, -11.5F, -1.05F, 0F, -11.5F, -1.05F); // Vest back
		bodyModel[16].setRotationPoint(0F, 0F, 0F);

		bodyModel[17].addShapeBox(-3.55F, 2.7F, -2.912F, 6, 10, 3, 0F, 0F, 0F, -0.146F, -4.2F, 0F, -0.146F, -4.2F, 0F, -2.288F, 0F, 0F, -2.288F, 0F, -6.8F, 0F, -4.2F, -6.8F, 0F, -4.2F, -6.8F, -2.288F, 0F, -6.8F, -2.288F); // Chest pocket
		bodyModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel[18].addShapeBox(-3F, 3.95F, -3.029F, 2, 6, 3, 0F, 0F, 0F, -0.117F, -1.55F, 0F, -0.117F, -1.55F, 0F, -2.171F, 0F, 0F, -2.171F, 0F, -4.2F, 0F, -1.55F, -4.2F, 0F, -1.55F, -4.2F, -2.171F, 0F, -4.2F, -2.171F); // Pen loop
		bodyModel[18].setRotationPoint(0F, 0F, 0F);

		bodyModel[19].addShapeBox(-4F, 7.2F, -2.998F, 7, 9, 3, 0F, 0F, 0F, -0.139F, -4.75F, 0F, -0.139F, -4.75F, 0F, -2.202F, 0F, 0F, -2.202F, 0F, -6.2F, 0F, -4.75F, -6.2F, 0F, -4.75F, -6.2F, -2.202F, 0F, -6.2F, -2.202F); // Vest pocket
		bodyModel[19].setRotationPoint(0F, 0F, 0F);

		bodyModel[20].addShapeBox(1.75F, 4.4F, -2.922F, 6, 6, 3, 0F, 0F, 0F, -0.121F, -4.05F, 0F, -0.121F, -4.05F, 0F, -2.278F, 0F, 0F, -2.278F, 0F, -4.05F, 0F, -4.05F, -4.05F, 0F, -4.05F, -4.05F, -2.278F, 0F, -4.05F, -2.278F); // Chest pocket
		bodyModel[20].setRotationPoint(0F, 0F, 0F);

		bodyModel[21].addShapeBox(1.75F, 7.2F, -2.998F, 7, 9, 3, 0F, 0F, 0F, -0.139F, -4.75F, 0F, -0.139F, -4.75F, 0F, -2.202F, 0F, 0F, -2.202F, 0F, -6.2F, 0F, -4.75F, -6.2F, 0F, -4.75F, -6.2F, -2.202F, 0F, -6.2F, -2.202F); // Vest pocket
		bodyModel[21].setRotationPoint(0F, 0F, 0F);

		bodyModel[22].addShapeBox(-3.3F, 2F, 2.2F, 14, 7, 2, 0F, 0F, 0F, 0F, -7.4F, 0F, 0F, -7.4F, 0F, -1.402F, 0F, 0F, -1.402F, 0F, -3.6F, 0F, -7.4F, -3.6F, 0F, -7.4F, -3.6F, -1.278F, 0F, -3.6F, -1.278F); // Back pocket
		bodyModel[22].setRotationPoint(0F, 0F, 0F);

		bodyModel[23].addShapeBox(-4.2F, 7.9F, 2.2F, 17, 5, 2, 0F, 0F, 0F, 0F, -8.6F, 0F, 0F, -8.6F, 0F, -1.291F, 0F, 0F, -1.291F, 0F, -2.8F, 0F, -8.6F, -2.8F, 0F, -8.6F, -2.8F, -1.189F, 0F, -2.8F, -1.189F); // Vest rear pockets
		bodyModel[23].setRotationPoint(0F, 0F, 0F);

		bodyModel[24].addShapeBox(-4.4F, -0.483F, -3.12F, 3, 22, 2, 0F, -6.95F, 0F, -0.2F, 4.75F, -0.666F, -0.2F, 4.75F, -0.666F, -1.18F, -6.95F, 0F, -1.18F, 0F, -13.65F, 0F, -2.2F, -12.984F, 0F, -2.2F, -12.984F, -1.28F, 0F, -13.65F, -1.28F); // Bandolier
		bodyModel[24].setRotationPoint(0F, 0F, 0F);

		bodyModel[25].addShapeBox(-4.4F, -0.483F, 2.4F, 3, 22, 2, 0F, -6.95F, 0F, 0F, 4.75F, -0.666F, 0F, 4.75F, -0.666F, -1.42F, -6.95F, 0F, -1.42F, 0F, -13.65F, 0F, -2.2F, -12.984F, 0F, -2.2F, -12.984F, -1.28F, 0F, -13.65F, -1.28F); // Bandolier back
		bodyModel[25].setRotationPoint(0F, 0F, 0F);

		bodyModel[26].addShapeBox(2.35F, -0.56F, -2.92F, 3, 2, 12, 0F, 0F, 0F, -0.17F, -1.85F, 0F, -0.17F, -1.85F, 0F, -6.28F, 0F, 0F, -6.28F, 0F, -1.34F, 0F, -1.8F, -1.34F, 0F, -1.8F, -1.34F, -6.1F, 0F, -1.34F, -6.1F); // Bandolier shoulder
		bodyModel[26].setRotationPoint(0F, 0F, 0F);

		bodyModel[27].addShapeBox(0.387F, 1.219F, -3.5F, 5, 2, 2, 0F, -0.409F, 0F, 0F, -3.392F, -0.998F, 0F, -3.392F, -0.998F, -1.4F, -0.409F, 0F, -1.4F, 0F, -1.508F, 0F, -3.801F, -0.51F, 0F, -3.801F, -0.51F, -1.4F, 0F, -1.508F, -1.4F); // Bandolier capsule
		bodyModel[27].setRotationPoint(0F, 0F, 0F);

		bodyModel[28].addShapeBox(-0.381F, 2.141F, -3.5F, 5, 2, 2, 0F, -0.409F, 0F, 0F, -3.392F, -0.998F, 0F, -3.392F, -0.998F, -1.4F, -0.409F, 0F, -1.4F, 0F, -1.508F, 0F, -3.801F, -0.51F, 0F, -3.801F, -0.51F, -1.4F, 0F, -1.508F, -1.4F); // Bandolier capsule
		bodyModel[28].setRotationPoint(0F, 0F, 0F);

		bodyModel[29].addShapeBox(-4.75F, 7.3F, -3.95F, 4, 7, 5, 0F, 0F, 0F, -0.25F, -2.7F, 0F, -0.1F, -2.7F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -5F, -0.15F, -2.7F, -5F, 0F, -2.7F, -5F, -3.45F, 0F, -5F, -3.45F); // Hip pouch
		bodyModel[29].setRotationPoint(0F, 0F, 0F);

		bodyModel[30].addShapeBox(-3.35F, 6.95F, -3.95F, 4, 6, 5, 0F, 0F, 0F, -0.1F, -2.8F, 0F, -0.2F, -2.8F, 0F, -3.45F, 0F, 0F, -3.45F, 0F, -4.15F, 0F, -2.8F, -4.15F, -0.15F, -2.8F, -4.15F, -3.45F, 0F, -4.15F, -3.45F); // Hip pouch
		bodyModel[30].setRotationPoint(0F, 0F, 0F);

		bodyModel[31].addShapeBox(-3.7F, 7.1F, 2.5F, 5, 7, 5, 0F, 0F, 0F, 0F, -3.5F, 0F, 0F, -3.5F, 0F, -3.65F, 0F, 0F, -3.65F, 0F, -4.9F, 0F, -3.5F, -4.9F, 0F, -3.5F, -4.9F, -3.65F, 0F, -4.9F, -3.65F); // Hip pouch rear
		bodyModel[31].setRotationPoint(0F, 0F, 0F);

		bodyModel[32].addShapeBox(-5.1F, 7.3F, 2.4F, 4, 8, 5, 0F, -0.1F, 0F, 0F, -2.5F, 0F, 0F, -2.5F, -0.1F, -3.3F, -0.2F, -0.1F, -3.45F, 0F, -4.9F, 0F, -2.5F, -4.9F, 0F, -2.5F, -5F, -3.05F, -0.1F, -5F, -3.3F); // Canteen pouch
		bodyModel[32].setRotationPoint(0F, 0F, 0F);

		leftArmModel = new ModelRendererTurbo[6];
		leftArmModel[0] = new ModelRendererTurbo(this, 38, 41, textureX, textureY); // Sleeve
		leftArmModel[1] = new ModelRendererTurbo(this, 144, 37, textureX, textureY); // Sleeve shoulder
		leftArmModel[2] = new ModelRendererTurbo(this, 0, 13, textureX, textureY); // Sleeve upper
		leftArmModel[3] = new ModelRendererTurbo(this, 194, 18, textureX, textureY); // Sleeve elbow
		leftArmModel[4] = new ModelRendererTurbo(this, 106, 27, textureX, textureY); // Sleeve elbow lower
		leftArmModel[5] = new ModelRendererTurbo(this, 0, 31, textureX, textureY); // Cuff

		leftArmModel[0].addShapeBox(-1.12F, -1.6F, -2.18F, 9, 19, 9, 0F, 0F, 0F, 0F, -4.68F, 0F, 0F, -4.68F, 0F, -4.64F, 0F, 0F, -4.64F, 0F, -9.8F, 0F, -4.68F, -9.8F, 0F, -4.68F, -9.8F, -4.64F, 0F, -9.8F, -4.64F); // Sleeve
		leftArmModel[0].setRotationPoint(0F, 0F, 0F);

		leftArmModel[1].addShapeBox(-1.13F, -2.32F, -2.32F, 9, 2, 10, 0F, -0.005F, 0F, -0.2F, -4.82F, 0F, -0.2F, -4.82F, 0F, -5.56F, -0.005F, 0F, -5.56F, 0F, -1.13F, 0F, -4.51F, -1.13F, 0F, -4.51F, -1.13F, -5.36F, 0F, -1.13F, -5.36F); // Sleeve shoulder
		leftArmModel[1].setRotationPoint(0F, 0F, 0F);

		leftArmModel[2].addShapeBox(-1.13F, -1.45F, -2.32F, 9, 8, 10, 0F, 0F, 0F, 0F, -4.51F, 0F, 0F, -4.51F, 0F, -5.36F, 0F, 0F, -5.36F, -0.009F, -4.35F, -0.13F, -4.66F, -4.35F, -0.13F, -4.66F, -4.35F, -5.49F, -0.009F, -4.35F, -5.49F); // Sleeve upper
		leftArmModel[2].setRotationPoint(0F, 0F, 0F);

		leftArmModel[3].addShapeBox(-1.13F, 3F, -2.28F, 9, 3, 10, 0F, 0F, 0F, -0.08F, -4.65F, 0F, -0.08F, -4.65F, 0F, -5.52F, 0F, 0F, -5.52F, 0F, -2F, 0F, -4.53F, -2F, 0F, -4.53F, -2F, -5.34F, 0F, -2F, -5.34F); // Sleeve elbow
		leftArmModel[3].setRotationPoint(0F, 0F, 0F);

		leftArmModel[4].addShapeBox(-1.13F, 4F, -2.28F, 9, 3, 10, 0F, 0F, 0F, 0F, -4.53F, 0F, 0F, -4.53F, 0F, -5.34F, 0F, 0F, -5.34F, 0F, -1.9F, -0.08F, -4.65F, -1.9F, -0.08F, -4.65F, -1.9F, -5.52F, 0F, -1.9F, -5.52F); // Sleeve elbow lower
		leftArmModel[4].setRotationPoint(0F, 0F, 0F);

		leftArmModel[5].addShapeBox(-1.14F, 7.3F, -2.3F, 9, 3, 10, 0F, 0F, 0F, 0F, -4.54F, 0F, 0F, -4.54F, 0F, -5.4F, 0F, 0F, -5.4F, -0.005F, -1.95F, -0.04F, -4.59F, -1.95F, -0.04F, -4.59F, -1.95F, -5.44F, -0.005F, -1.95F, -5.44F); // Cuff
		leftArmModel[5].setRotationPoint(0F, 0F, 0F);

		rightArmModel = new ModelRendererTurbo[6];
		rightArmModel[0] = new ModelRendererTurbo(this, 220, 31, textureX, textureY); // Sleeve
		rightArmModel[1] = new ModelRendererTurbo(this, 182, 31, textureX, textureY); // Sleeve shoulder
		rightArmModel[2] = new ModelRendererTurbo(this, 194, 0, textureX, textureY); // Sleeve upper
		rightArmModel[3] = new ModelRendererTurbo(this, 106, 14, textureX, textureY); // Sleeve elbow
		rightArmModel[4] = new ModelRendererTurbo(this, 144, 24, textureX, textureY); // Sleeve elbow lower
		rightArmModel[5] = new ModelRendererTurbo(this, 38, 28, textureX, textureY); // Cuff

		rightArmModel[0].addShapeBox(-3.2F, -1.6F, -2.18F, 9, 19, 9, 0F, 0F, 0F, 0F, -4.68F, 0F, 0F, -4.68F, 0F, -4.64F, 0F, 0F, -4.64F, 0F, -9.8F, 0F, -4.68F, -9.8F, 0F, -4.68F, -9.8F, -4.64F, 0F, -9.8F, -4.64F); // Sleeve
		rightArmModel[0].setRotationPoint(0F, 0F, 0F);

		rightArmModel[1].addShapeBox(-3.36F, -2.32F, -2.32F, 9, 2, 10, 0F, -0.31F, 0F, -0.2F, -4.515F, 0F, -0.2F, -4.515F, 0F, -5.56F, -0.31F, 0F, -5.56F, 0F, -1.13F, 0F, -4.51F, -1.13F, 0F, -4.51F, -1.13F, -5.36F, 0F, -1.13F, -5.36F); // Sleeve shoulder
		rightArmModel[1].setRotationPoint(0F, 0F, 0F);

		rightArmModel[2].addShapeBox(-3.36F, -1.45F, -2.32F, 9, 8, 10, 0F, 0F, 0F, 0F, -4.51F, 0F, 0F, -4.51F, 0F, -5.36F, 0F, 0F, -5.36F, -0.15F, -4.35F, -0.13F, -4.519F, -4.35F, -0.13F, -4.519F, -4.35F, -5.49F, -0.15F, -4.35F, -5.49F); // Sleeve upper
		rightArmModel[2].setRotationPoint(0F, 0F, 0F);

		rightArmModel[3].addShapeBox(-3.34F, 3F, -2.28F, 9, 3, 10, 0F, -0.12F, 0F, -0.08F, -4.53F, 0F, -0.08F, -4.53F, 0F, -5.52F, -0.12F, 0F, -5.52F, 0F, -2F, 0F, -4.53F, -2F, 0F, -4.53F, -2F, -5.34F, 0F, -2F, -5.34F); // Sleeve elbow
		rightArmModel[3].setRotationPoint(0F, 0F, 0F);

		rightArmModel[4].addShapeBox(-3.34F, 4F, -2.28F, 9, 3, 10, 0F, 0F, 0F, 0F, -4.53F, 0F, 0F, -4.53F, 0F, -5.34F, 0F, 0F, -5.34F, -0.12F, -1.9F, -0.08F, -4.53F, -1.9F, -0.08F, -4.53F, -1.9F, -5.52F, -0.12F, -1.9F, -5.52F); // Sleeve elbow lower
		rightArmModel[4].setRotationPoint(0F, 0F, 0F);

		rightArmModel[5].addShapeBox(-3.32F, 7.3F, -2.3F, 9, 3, 10, 0F, 0F, 0F, 0F, -4.54F, 0F, 0F, -4.54F, 0F, -5.4F, 0F, 0F, -5.4F, -0.05F, -1.95F, -0.04F, -4.545F, -1.95F, -0.04F, -4.545F, -1.95F, -5.44F, -0.05F, -1.95F, -5.44F); // Cuff
		rightArmModel[5].setRotationPoint(0F, 0F, 0F);
	}
}
