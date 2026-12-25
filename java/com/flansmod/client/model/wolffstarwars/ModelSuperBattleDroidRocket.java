// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SuperBattleDroidRocket

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.tmt.ModelRendererTurbo;
import org.apache.commons.lang3.ArrayUtils;

public class ModelSuperBattleDroidRocket extends ModelSuperBattleDroid //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelSuperBattleDroidRocket() //Same as Filename
	{
		ModelRendererTurbo[] rocketModel = new ModelRendererTurbo[18];
		rocketModel[0] = new ModelRendererTurbo(this, 26, 40, textureX, textureY); // Rocket pod lower
		rocketModel[1] = new ModelRendererTurbo(this, 31, 40, textureX, textureY); // Rocket pod
		rocketModel[2] = new ModelRendererTurbo(this, 36, 40, textureX, textureY); // Rocket pod top
		rocketModel[3] = new ModelRendererTurbo(this, 41, 40, textureX, textureY); // Rocket pod hood
		rocketModel[4] = new ModelRendererTurbo(this, 46, 40, textureX, textureY); // Rocket pod band
		rocketModel[5] = new ModelRendererTurbo(this, 51, 40, textureX, textureY); // Rocket pod intake
		rocketModel[6] = new ModelRendererTurbo(this, 56, 40, textureX, textureY); // Rocket nozzle
		rocketModel[7] = new ModelRendererTurbo(this, 61, 40, textureX, textureY); // Rocket nozzle glow
		rocketModel[8] = new ModelRendererTurbo(this, 66, 40, textureX, textureY); // Rocket pod lower
		rocketModel[9] = new ModelRendererTurbo(this, 71, 40, textureX, textureY); // Rocket pod
		rocketModel[10] = new ModelRendererTurbo(this, 76, 40, textureX, textureY); // Rocket pod top
		rocketModel[11] = new ModelRendererTurbo(this, 81, 40, textureX, textureY); // Rocket pod hood
		rocketModel[12] = new ModelRendererTurbo(this, 86, 40, textureX, textureY); // Rocket pod band
		rocketModel[13] = new ModelRendererTurbo(this, 91, 40, textureX, textureY); // Rocket pod intake
		rocketModel[14] = new ModelRendererTurbo(this, 96, 40, textureX, textureY); // Rocket nozzle
		rocketModel[15] = new ModelRendererTurbo(this, 101, 40, textureX, textureY); // Rocket nozzle glow
		rocketModel[16] = new ModelRendererTurbo(this, 106, 40, textureX, textureY); // Rocket pod mount
		rocketModel[17] = new ModelRendererTurbo(this, 111, 40, textureX, textureY); // Rocket pod mount

		rocketModel[0].addShapeBox(1F, -9F, 2F, 1, 1, 1, 0F, -0.526F, -0.8F, -0.9F, 2.726F, -0.8F, -0.9F, 2.726F, -0.8F, 3.3F, -0.526F, -0.8F, 3.3F, -0.5F, 2.4F, -1.5F, 2.7F, 2.4F, -1.5F, 2.7F, 2.4F, 2.7F, -0.5F, 2.4F, 2.7F); // Rocket pod lower
		rocketModel[0].setRotationPoint(0F, 0F, 0F);

		rocketModel[1].addShapeBox(1F, -15F, 2F, 1, 1, 1, 0F, -1.206F, -0.8F, -0.5F, 3.606F, -0.8F, -0.5F, 3.606F, -0.8F, 3.7F, -1.206F, -0.8F, 3.7F, -0.426F, 5.8F, -0.9F, 2.826F, 5.8F, -0.9F, 2.826F, 5.8F, 3.3F, -0.426F, 5.8F, 3.3F); // Rocket pod
		rocketModel[1].setRotationPoint(0F, 0F, 0F);

		rocketModel[2].addShapeBox(2F, -18F, 1F, 1, 1, 1, 0F, -0.492F, -1.6F, -0.6F, 2.892F, -1.6F, -0.6F, 2.996F, -0.8F, 3.4F, -0.596F, -0.8F, 3.4F, -0.206F, 2.8F, -1.5F, 2.606F, 2.8F, -1.5F, 2.606F, 2.8F, 4.7F, -0.206F, 2.8F, 4.7F); // Rocket pod top
		rocketModel[2].setRotationPoint(0F, 0F, 0F);

		rocketModel[3].addShapeBox(2F, -17F, 0F, 1, 1, 1, 0F, -0.362F, -1.6F, -0.2F, 2.762F, -1.6F, -0.2F, 2.892F, -0.6F, 0.6F, -0.492F, -0.6F, 0.6F, -0.102F, 2.6F, -0.9F, 2.502F, 2.6F, -0.9F, 2.606F, 1.8F, 1.5F, -0.206F, 1.8F, 1.5F); // Rocket pod hood
		rocketModel[3].setRotationPoint(0F, 0F, 0F);

		rocketModel[4].addShapeBox(1F, -13F, 2F, 1, 1, 1, 0F, -0.937F, -0.1F, -0.35F, 3.537F, -0.1F, -0.35F, 3.537F, -0.1F, 3.72F, -0.937F, -0.1F, 3.72F, -0.729F, 0.7F, -0.45F, 3.329F, 0.7F, -0.45F, 3.329F, 0.7F, 3.6F, -0.729F, 0.7F, 3.6F); // Rocket pod band
		rocketModel[4].setRotationPoint(0F, 0F, 0F);

		rocketModel[5].addShapeBox(2F, -14F, 2F, 1, 1, 1, 0F, -0.667F, -0.1F, -0.3F, 2.067F, -0.1F, -0.3F, 2.067F, -0.1F, -0.3F, -0.667F, -0.1F, -0.3F, -0.03F, 4F, -0.6F, 1.43F, 4F, -0.6F, 1.43F, 4F, -0.05F, -0.03F, 4F, -0.05F); // Rocket pod intake
		rocketModel[5].setRotationPoint(0F, 0F, 0F);

		rocketModel[6].addShapeBox(2F, -6F, 3F, 1, 1, 1, 0F, 0F, -0.4F, -0.7F, 1.2F, -0.4F, -0.7F, 1.2F, -0.4F, 1.5F, 0F, -0.4F, 1.5F, 0F, 0.5F, -0.4F, 1.2F, 0.5F, -0.4F, 1.2F, 0.5F, 1.8F, 0F, 0.5F, 1.8F); // Rocket nozzle
		rocketModel[6].setRotationPoint(0F, 0F, 0F);

		rocketModel[7].addShapeBox(2F, -5F, 3F, 1, 1, 1, 0F, -0.4F, -0.4F, -1F, 0.8F, -0.4F, -1F, 0.8F, -0.4F, 1.2F, -0.4F, -0.4F, 1.2F, -0.4F, -0.3F, -0.9F, 0.8F, -0.3F, -0.9F, 0.8F, -0.3F, 1.3F, -0.4F, -0.3F, 1.3F); // Rocket nozzle glow
		rocketModel[7].setRotationPoint(0F, 0F, 0F);

		rocketModel[8].addShapeBox(-5F, -9F, 2F, 1, 1, 1, 0F, -0.274F, -0.8F, -0.9F, 2.474F, -0.8F, -0.9F, 2.474F, -0.8F, 3.3F, -0.274F, -0.8F, 3.3F, -0.3F, 2.4F, -1.5F, 2.5F, 2.4F, -1.5F, 2.5F, 2.4F, 2.7F, -0.3F, 2.4F, 2.7F); // Rocket pod lower
		rocketModel[8].setRotationPoint(0F, 0F, 0F);

		rocketModel[9].addShapeBox(-6F, -15F, 2F, 1, 1, 1, 0F, -0.394F, -0.8F, -0.5F, 2.794F, -0.8F, -0.5F, 2.794F, -0.8F, 3.7F, -0.394F, -0.8F, 3.7F, -1.174F, 5.8F, -0.9F, 3.574F, 5.8F, -0.9F, 3.574F, 5.8F, 3.3F, -1.174F, 5.8F, 3.3F); // Rocket pod
		rocketModel[9].setRotationPoint(0F, 0F, 0F);

		rocketModel[10].addShapeBox(-6F, -18F, 1F, 1, 1, 1, 0F, -0.108F, -1.6F, -0.6F, 2.508F, -1.6F, -0.6F, 2.404F, -0.8F, 3.4F, -0.004F, -0.8F, 3.4F, -0.394F, 2.8F, -1.5F, 2.794F, 2.8F, -1.5F, 2.794F, 2.8F, 4.7F, -0.394F, 2.8F, 4.7F); // Rocket pod top
		rocketModel[10].setRotationPoint(0F, 0F, 0F);

		rocketModel[11].addShapeBox(-6F, -17F, 0F, 1, 1, 1, 0F, -0.238F, -1.6F, -0.2F, 2.638F, -1.6F, -0.2F, 2.508F, -0.6F, 0.6F, -0.108F, -0.6F, 0.6F, -0.498F, 2.6F, -0.9F, 2.898F, 2.6F, -0.9F, 2.794F, 1.8F, 1.5F, -0.394F, 1.8F, 1.5F); // Rocket pod hood
		rocketModel[11].setRotationPoint(0F, 0F, 0F);

		rocketModel[12].addShapeBox(-6F, -13F, 2F, 1, 1, 1, 0F, -0.463F, -0.1F, -0.35F, 3.063F, -0.1F, -0.35F, 3.063F, -0.1F, 3.72F, -0.463F, -0.1F, 3.72F, -0.671F, 0.7F, -0.45F, 3.271F, 0.7F, -0.45F, 3.271F, 0.7F, 3.6F, -0.671F, 0.7F, 3.6F); // Rocket pod band
		rocketModel[12].setRotationPoint(0F, 0F, 0F);

		rocketModel[13].addShapeBox(-6F, -14F, 2F, 1, 1, 1, 0F, -0.933F, -0.1F, -0.3F, 2.333F, -0.1F, -0.3F, 2.333F, -0.1F, -0.3F, -0.933F, -0.1F, -0.3F, -1.57F, 4F, -0.6F, 2.97F, 4F, -0.6F, 2.97F, 4F, -0.05F, -1.57F, 4F, -0.05F); // Rocket pod intake
		rocketModel[13].setRotationPoint(0F, 0F, 0F);

		rocketModel[14].addShapeBox(-5F, -6F, 3F, 1, 1, 1, 0F, -0.8F, -0.4F, -0.7F, 2F, -0.4F, -0.7F, 2F, -0.4F, 1.5F, -0.8F, -0.4F, 1.5F, -0.8F, 0.5F, -0.4F, 2F, 0.5F, -0.4F, 2F, 0.5F, 1.8F, -0.8F, 0.5F, 1.8F); // Rocket nozzle
		rocketModel[14].setRotationPoint(0F, 0F, 0F);

		rocketModel[15].addShapeBox(-4F, -5F, 3F, 1, 1, 1, 0F, -0.2F, -0.4F, -1F, 0.6F, -0.4F, -1F, 0.6F, -0.4F, 1.2F, -0.2F, -0.4F, 1.2F, -0.2F, -0.3F, -0.9F, 0.6F, -0.3F, -0.9F, 0.6F, -0.3F, 1.3F, -0.2F, -0.3F, 1.3F); // Rocket nozzle glow
		rocketModel[15].setRotationPoint(0F, 0F, 0F);

		rocketModel[16].addShapeBox(-2F, -11F, 2F, 1, 1, 1, 0F, 0F, -0.4F, -0.2F, 3F, -0.4F, -0.2F, 3F, -0.4F, 1.6F, 0F, -0.4F, 1.6F, 0F, 0.8F, -0.2F, 3F, 0.8F, -0.2F, 3F, 0.8F, 1.6F, 0F, 0.8F, 1.6F); // Rocket pod mount
		rocketModel[16].setRotationPoint(0F, 0F, 0F);

		rocketModel[17].addShapeBox(-2F, -8F, 2F, 1, 1, 1, 0F, -0.1F, 0F, -0.2F, 2.9F, 0F, -0.2F, 2.9F, 0F, 1.4F, -0.1F, 0F, 1.4F, -0.1F, 0.1F, -0.2F, 2.9F, 0.1F, -0.2F, 2.9F, 0.1F, 1.4F, -0.1F, 0.1F, 1.4F); // Rocket pod mount
		rocketModel[17].setRotationPoint(0F, 0F, 0F);

		bodyModel = ArrayUtils.addAll(bodyModel, rocketModel);
	}
}
