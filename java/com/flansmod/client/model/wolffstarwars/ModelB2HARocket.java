// Model: B2HARocket
// The rocket of the B2-HA launcher, its nose points along the y axis

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmodultimate.client.model.ModelBase;

public class ModelB2HARocket extends ModelBase
{
	public ModelRendererTurbo[] rocketModel;

	int textureX = 64;
	int textureY = 32;

	public ModelB2HARocket()
	{
		rocketModel = new ModelRendererTurbo[25];
		rocketModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Body
		rocketModel[1] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Body
		rocketModel[2] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Body
		rocketModel[3] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Band
		rocketModel[4] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Band
		rocketModel[5] = new ModelRendererTurbo(this, 26, 1, textureX, textureY); // Band
		rocketModel[6] = new ModelRendererTurbo(this, 31, 1, textureX, textureY); // Nose
		rocketModel[7] = new ModelRendererTurbo(this, 36, 1, textureX, textureY); // Nose
		rocketModel[8] = new ModelRendererTurbo(this, 41, 1, textureX, textureY); // Nose
		rocketModel[9] = new ModelRendererTurbo(this, 46, 1, textureX, textureY); // Seeker
		rocketModel[10] = new ModelRendererTurbo(this, 51, 1, textureX, textureY); // Seeker
		rocketModel[11] = new ModelRendererTurbo(this, 56, 1, textureX, textureY); // Seeker
		rocketModel[12] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Rear band
		rocketModel[13] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Rear band
		rocketModel[14] = new ModelRendererTurbo(this, 11, 4, textureX, textureY); // Rear band
		rocketModel[15] = new ModelRendererTurbo(this, 16, 4, textureX, textureY); // Nozzle
		rocketModel[16] = new ModelRendererTurbo(this, 21, 4, textureX, textureY); // Nozzle
		rocketModel[17] = new ModelRendererTurbo(this, 26, 4, textureX, textureY); // Nozzle
		rocketModel[18] = new ModelRendererTurbo(this, 31, 4, textureX, textureY); // Exhaust
		rocketModel[19] = new ModelRendererTurbo(this, 36, 4, textureX, textureY); // Exhaust
		rocketModel[20] = new ModelRendererTurbo(this, 41, 4, textureX, textureY); // Exhaust
		rocketModel[21] = new ModelRendererTurbo(this, 46, 4, textureX, textureY); // Fin
		rocketModel[22] = new ModelRendererTurbo(this, 51, 4, textureX, textureY); // Fin
		rocketModel[23] = new ModelRendererTurbo(this, 56, 4, textureX, textureY); // Fin
		rocketModel[24] = new ModelRendererTurbo(this, 1, 7, textureX, textureY); // Fin

		rocketModel[0].addShapeBox(-1F, -5F, -1F, 1, 1, 1, 0F, -0.639F, -0.8F, -0.14F, 0.361F, -0.8F, -0.14F, 0.86F, -0.8F, -0.361F, -0.14F, -0.8F, -0.361F, -0.639F, 6.2F, -0.14F, 0.361F, 6.2F, -0.14F, 0.86F, 6.2F, -0.361F, -0.14F, 6.2F, -0.361F); // Body
		rocketModel[0].setRotationPoint(0F, 0F, 0F);

		rocketModel[1].addShapeBox(-1F, -5F, -1F, 1, 1, 1, 0F, -0.14F, -0.8F, -0.639F, 0.86F, -0.8F, -0.639F, 0.86F, -0.8F, 0.361F, -0.14F, -0.8F, 0.361F, -0.14F, 6.2F, -0.639F, 0.86F, 6.2F, -0.639F, 0.86F, 6.2F, 0.361F, -0.14F, 6.2F, 0.361F); // Body
		rocketModel[1].setRotationPoint(0F, 0F, 0F);

		rocketModel[2].addShapeBox(-1F, -5F, 0F, 1, 1, 1, 0F, -0.14F, -0.8F, -0.361F, 0.86F, -0.8F, -0.361F, 0.361F, -0.8F, -0.14F, -0.639F, -0.8F, -0.14F, -0.14F, 6.2F, -0.361F, 0.86F, 6.2F, -0.361F, 0.361F, 6.2F, -0.14F, -0.639F, 6.2F, -0.14F); // Body
		rocketModel[2].setRotationPoint(0F, 0F, 0F);

		rocketModel[3].addShapeBox(-1F, 2F, -1F, 1, 1, 1, 0F, -0.622F, -0.2F, -0.1F, 0.378F, -0.2F, -0.1F, 0.9F, -0.2F, -0.378F, -0.1F, -0.2F, -0.378F, -0.622F, -0.5F, -0.1F, 0.378F, -0.5F, -0.1F, 0.9F, -0.5F, -0.378F, -0.1F, -0.5F, -0.378F); // Band
		rocketModel[3].setRotationPoint(0F, 0F, 0F);

		rocketModel[4].addShapeBox(-1F, 2F, -1F, 1, 1, 1, 0F, -0.1F, -0.2F, -0.622F, 0.9F, -0.2F, -0.622F, 0.9F, -0.2F, 0.378F, -0.1F, -0.2F, 0.378F, -0.1F, -0.5F, -0.622F, 0.9F, -0.5F, -0.622F, 0.9F, -0.5F, 0.378F, -0.1F, -0.5F, 0.378F); // Band
		rocketModel[4].setRotationPoint(0F, 0F, 0F);

		rocketModel[5].addShapeBox(-1F, 2F, 0F, 1, 1, 1, 0F, -0.1F, -0.2F, -0.378F, 0.9F, -0.2F, -0.378F, 0.378F, -0.2F, -0.1F, -0.622F, -0.2F, -0.1F, -0.1F, -0.5F, -0.378F, 0.9F, -0.5F, -0.378F, 0.378F, -0.5F, -0.1F, -0.622F, -0.5F, -0.1F); // Band
		rocketModel[5].setRotationPoint(0F, 0F, 0F);

		rocketModel[6].addShapeBox(-1F, 2F, -1F, 1, 1, 1, 0F, -0.639F, -0.5F, -0.14F, 0.361F, -0.5F, -0.14F, 0.86F, -0.5F, -0.361F, -0.14F, -0.5F, -0.361F, -0.832F, 0.6F, -0.6F, 0.168F, 0.6F, -0.6F, 0.4F, 0.6F, -0.168F, -0.6F, 0.6F, -0.168F); // Nose
		rocketModel[6].setRotationPoint(0F, 0F, 0F);

		rocketModel[7].addShapeBox(-1F, 2F, -1F, 1, 1, 1, 0F, -0.14F, -0.5F, -0.639F, 0.86F, -0.5F, -0.639F, 0.86F, -0.5F, 0.361F, -0.14F, -0.5F, 0.361F, -0.6F, 0.6F, -0.832F, 0.4F, 0.6F, -0.832F, 0.4F, 0.6F, 0.168F, -0.6F, 0.6F, 0.168F); // Nose
		rocketModel[7].setRotationPoint(0F, 0F, 0F);

		rocketModel[8].addShapeBox(-1F, 2F, 0F, 1, 1, 1, 0F, -0.14F, -0.5F, -0.361F, 0.86F, -0.5F, -0.361F, 0.361F, -0.5F, -0.14F, -0.639F, -0.5F, -0.14F, -0.6F, 0.6F, -0.168F, 0.4F, 0.6F, -0.168F, 0.168F, 0.6F, -0.6F, -0.832F, 0.6F, -0.6F); // Nose
		rocketModel[8].setRotationPoint(0F, 0F, 0F);

		rocketModel[9].addShapeBox(-1F, 3F, -1F, 1, 1, 1, 0F, -0.832F, -0.6F, -0.6F, 0.168F, -0.6F, -0.6F, 0.4F, -0.6F, -0.168F, -0.6F, -0.6F, -0.168F, -0.916F, -0.2F, -0.8F, 0.084F, -0.2F, -0.8F, 0.2F, -0.2F, -0.084F, -0.8F, -0.2F, -0.084F); // Seeker
		rocketModel[9].setRotationPoint(0F, 0F, 0F);

		rocketModel[10].addShapeBox(-1F, 3F, -1F, 1, 1, 1, 0F, -0.6F, -0.6F, -0.832F, 0.4F, -0.6F, -0.832F, 0.4F, -0.6F, 0.168F, -0.6F, -0.6F, 0.168F, -0.8F, -0.2F, -0.916F, 0.2F, -0.2F, -0.916F, 0.2F, -0.2F, 0.084F, -0.8F, -0.2F, 0.084F); // Seeker
		rocketModel[10].setRotationPoint(0F, 0F, 0F);

		rocketModel[11].addShapeBox(-1F, 3F, 0F, 1, 1, 1, 0F, -0.6F, -0.6F, -0.168F, 0.4F, -0.6F, -0.168F, 0.168F, -0.6F, -0.6F, -0.832F, -0.6F, -0.6F, -0.8F, -0.2F, -0.084F, 0.2F, -0.2F, -0.084F, 0.084F, -0.2F, -0.8F, -0.916F, -0.2F, -0.8F); // Seeker
		rocketModel[11].setRotationPoint(0F, 0F, 0F);

		rocketModel[12].addShapeBox(-1F, -4F, -1F, 1, 1, 1, 0F, -0.622F, -0.6F, -0.1F, 0.378F, -0.6F, -0.1F, 0.9F, -0.6F, -0.378F, -0.1F, -0.6F, -0.378F, -0.622F, -0.1F, -0.1F, 0.378F, -0.1F, -0.1F, 0.9F, -0.1F, -0.378F, -0.1F, -0.1F, -0.378F); // Rear band
		rocketModel[12].setRotationPoint(0F, 0F, 0F);

		rocketModel[13].addShapeBox(-1F, -4F, -1F, 1, 1, 1, 0F, -0.1F, -0.6F, -0.622F, 0.9F, -0.6F, -0.622F, 0.9F, -0.6F, 0.378F, -0.1F, -0.6F, 0.378F, -0.1F, -0.1F, -0.622F, 0.9F, -0.1F, -0.622F, 0.9F, -0.1F, 0.378F, -0.1F, -0.1F, 0.378F); // Rear band
		rocketModel[13].setRotationPoint(0F, 0F, 0F);

		rocketModel[14].addShapeBox(-1F, -4F, 0F, 1, 1, 1, 0F, -0.1F, -0.6F, -0.378F, 0.9F, -0.6F, -0.378F, 0.378F, -0.6F, -0.1F, -0.622F, -0.6F, -0.1F, -0.1F, -0.1F, -0.378F, 0.9F, -0.1F, -0.378F, 0.378F, -0.1F, -0.1F, -0.622F, -0.1F, -0.1F); // Rear band
		rocketModel[14].setRotationPoint(0F, 0F, 0F);

		rocketModel[15].addShapeBox(-1F, -5F, -1F, 1, 1, 1, 0F, -0.748F, -0.2F, -0.4F, 0.252F, -0.2F, -0.4F, 0.6F, -0.2F, -0.252F, -0.4F, -0.2F, -0.252F, -0.685F, -0.2F, -0.25F, 0.315F, -0.2F, -0.25F, 0.75F, -0.2F, -0.315F, -0.25F, -0.2F, -0.315F); // Nozzle
		rocketModel[15].setRotationPoint(0F, 0F, 0F);

		rocketModel[16].addShapeBox(-1F, -5F, -1F, 1, 1, 1, 0F, -0.4F, -0.2F, -0.748F, 0.6F, -0.2F, -0.748F, 0.6F, -0.2F, 0.252F, -0.4F, -0.2F, 0.252F, -0.25F, -0.2F, -0.685F, 0.75F, -0.2F, -0.685F, 0.75F, -0.2F, 0.315F, -0.25F, -0.2F, 0.315F); // Nozzle
		rocketModel[16].setRotationPoint(0F, 0F, 0F);

		rocketModel[17].addShapeBox(-1F, -5F, 0F, 1, 1, 1, 0F, -0.4F, -0.2F, -0.252F, 0.6F, -0.2F, -0.252F, 0.252F, -0.2F, -0.4F, -0.748F, -0.2F, -0.4F, -0.25F, -0.2F, -0.315F, 0.75F, -0.2F, -0.315F, 0.315F, -0.2F, -0.25F, -0.685F, -0.2F, -0.25F); // Nozzle
		rocketModel[17].setRotationPoint(0F, 0F, 0F);

		rocketModel[18].addShapeBox(-1F, -5F, -1F, 1, 1, 1, 0F, -0.832F, -0.1F, -0.6F, 0.168F, -0.1F, -0.6F, 0.4F, -0.1F, -0.168F, -0.6F, -0.1F, -0.168F, -0.832F, -0.8F, -0.6F, 0.168F, -0.8F, -0.6F, 0.4F, -0.8F, -0.168F, -0.6F, -0.8F, -0.168F); // Exhaust
		rocketModel[18].setRotationPoint(0F, 0F, 0F);

		rocketModel[19].addShapeBox(-1F, -5F, -1F, 1, 1, 1, 0F, -0.6F, -0.1F, -0.832F, 0.4F, -0.1F, -0.832F, 0.4F, -0.1F, 0.168F, -0.6F, -0.1F, 0.168F, -0.6F, -0.8F, -0.832F, 0.4F, -0.8F, -0.832F, 0.4F, -0.8F, 0.168F, -0.6F, -0.8F, 0.168F); // Exhaust
		rocketModel[19].setRotationPoint(0F, 0F, 0F);

		rocketModel[20].addShapeBox(-1F, -5F, 0F, 1, 1, 1, 0F, -0.6F, -0.1F, -0.168F, 0.4F, -0.1F, -0.168F, 0.168F, -0.1F, -0.6F, -0.832F, -0.1F, -0.6F, -0.6F, -0.8F, -0.168F, 0.4F, -0.8F, -0.168F, 0.168F, -0.8F, -0.6F, -0.832F, -0.8F, -0.6F); // Exhaust
		rocketModel[20].setRotationPoint(0F, 0F, 0F);

		rocketModel[21].addShapeBox(0F, -5F, -1F, 1, 1, 1, 0F, -0.8F, -0.8F, -0.91F, 1F, -0.3F, -0.91F, 1F, -0.3F, 0.09F, -0.8F, -0.8F, 0.09F, -0.8F, 1.8F, -0.91F, 1F, 0.4F, -0.91F, 1F, 0.4F, 0.09F, -0.8F, 1.8F, 0.09F); // Fin
		rocketModel[21].setRotationPoint(0F, 0F, 0F);

		rocketModel[22].addShapeBox(-1F, -5F, 0F, 1, 1, 1, 0F, -1.09F, -0.8F, -0.8F, 0.09F, -0.3F, -2F, -0.09F, -0.3F, 1F, -0.91F, -0.8F, -0.2F, -1.09F, 1.8F, -0.8F, 0.09F, 0.4F, -2F, -0.09F, 0.4F, 1F, -0.91F, 1.8F, -0.2F); // Fin
		rocketModel[22].setRotationPoint(0F, 0F, 0F);

		rocketModel[23].addShapeBox(-2F, -5F, -1F, 1, 1, 1, 0F, 0F, -0.3F, -0.91F, 0.2F, -0.8F, -0.91F, 0.2F, -0.8F, 0.09F, 0F, -0.3F, 0.09F, 0F, 0.4F, -0.91F, 0.2F, 1.8F, -0.91F, 0.2F, 1.8F, 0.09F, 0F, 0.4F, 0.09F); // Fin
		rocketModel[23].setRotationPoint(0F, 0F, 0F);

		rocketModel[24].addShapeBox(-1F, -5F, -2F, 1, 1, 1, 0F, -1.09F, -0.3F, 0F, 0.09F, -0.8F, -1.2F, -0.09F, -0.8F, 0.2F, -0.91F, -0.3F, -1F, -1.09F, 0.4F, 0F, 0.09F, 1.8F, -1.2F, -0.09F, 1.8F, 0.2F, -0.91F, 0.4F, -1F); // Fin
		rocketModel[24].setRotationPoint(0F, 0F, 0F);
	}
}
