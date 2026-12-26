// This file is for Flan's Flying Mod Version 4.0.x+

// Model: SithEmpireTrooperHelmet

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.tmt.ModelRendererTurbo;

public class ModelSithEmpireTrooperHelmet extends ModelCustomArmour //Same as Filename
{
	int textureX = 128;
	int textureY = 128;

	public ModelSithEmpireTrooperHelmet() //Same as Filename
	{
		headModel = new ModelRendererTurbo[57];
		headModel[0] = new ModelRendererTurbo(this, 112, 36, textureX, textureY); // Neck seal
		headModel[1] = new ModelRendererTurbo(this, 0, 75, textureX, textureY); // Crown top
		headModel[2] = new ModelRendererTurbo(this, 0, 53, textureX, textureY); // Crown
		headModel[3] = new ModelRendererTurbo(this, 88, 0, textureX, textureY); // Stripe top
		headModel[4] = new ModelRendererTurbo(this, 112, 60, textureX, textureY); // Stripe crown
		headModel[5] = new ModelRendererTurbo(this, 112, 65, textureX, textureY); // Stripe crown
		headModel[6] = new ModelRendererTurbo(this, 112, 70, textureX, textureY); // Crown groove
		headModel[7] = new ModelRendererTurbo(this, 0, 27, textureX, textureY); // Helmet band
		headModel[8] = new ModelRendererTurbo(this, 32, 95, textureX, textureY); // Stripe band
		headModel[9] = new ModelRendererTurbo(this, 60, 106, textureX, textureY); // Stripe band
		headModel[10] = new ModelRendererTurbo(this, 112, 106, textureX, textureY); // Brow point
		headModel[11] = new ModelRendererTurbo(this, 120, 29, textureX, textureY); // Marker
		headModel[12] = new ModelRendererTurbo(this, 120, 29, textureX, textureY); // Marker
		headModel[13] = new ModelRendererTurbo(this, 120, 29, textureX, textureY); // Marker
		headModel[14] = new ModelRendererTurbo(this, 120, 29, textureX, textureY); // Marker
		headModel[15] = new ModelRendererTurbo(this, 122, 5, textureX, textureY); // Marker
		headModel[16] = new ModelRendererTurbo(this, 122, 5, textureX, textureY); // Marker
		headModel[17] = new ModelRendererTurbo(this, 122, 5, textureX, textureY); // Marker
		headModel[18] = new ModelRendererTurbo(this, 122, 5, textureX, textureY); // Marker
		headModel[19] = new ModelRendererTurbo(this, 112, 44, textureX, textureY); // Cheek guard
		headModel[20] = new ModelRendererTurbo(this, 112, 52, textureX, textureY); // Cheek guard
		headModel[21] = new ModelRendererTurbo(this, 66, 75, textureX, textureY); // Rib vent
		headModel[22] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Neck guard
		headModel[23] = new ModelRendererTurbo(this, 66, 92, textureX, textureY); // Neck guard rim
		headModel[24] = new ModelRendererTurbo(this, 46, 118, textureX, textureY); // Nose bridge
		headModel[25] = new ModelRendererTurbo(this, 88, 14, textureX, textureY); // Vent grille
		headModel[26] = new ModelRendererTurbo(this, 0, 114, textureX, textureY); // Mouth ribs
		headModel[27] = new ModelRendererTurbo(this, 0, 114, textureX, textureY); // Mouth ribs
		headModel[28] = new ModelRendererTurbo(this, 88, 22, textureX, textureY); // Face plate
		headModel[29] = new ModelRendererTurbo(this, 80, 36, textureX, textureY); // Face plate
		headModel[30] = new ModelRendererTurbo(this, 80, 50, textureX, textureY); // Face plate lower
		headModel[31] = new ModelRendererTurbo(this, 0, 95, textureX, textureY); // Face plate lower
		headModel[32] = new ModelRendererTurbo(this, 122, 0, textureX, textureY); // Red tab
		headModel[33] = new ModelRendererTurbo(this, 122, 0, textureX, textureY); // Red tab
		headModel[34] = new ModelRendererTurbo(this, 88, 106, textureX, textureY); // Respirator grille
		headModel[35] = new ModelRendererTurbo(this, 76, 63, textureX, textureY); // Jaw plate
		headModel[36] = new ModelRendererTurbo(this, 94, 63, textureX, textureY); // Jaw plate
		headModel[37] = new ModelRendererTurbo(this, 42, 109, textureX, textureY); // Jaw side
		headModel[38] = new ModelRendererTurbo(this, 112, 110, textureX, textureY); // Jaw side
		headModel[39] = new ModelRendererTurbo(this, 0, 108, textureX, textureY); // Jaw wing
		headModel[40] = new ModelRendererTurbo(this, 14, 108, textureX, textureY); // Jaw wing
		headModel[41] = new ModelRendererTurbo(this, 12, 118, textureX, textureY); // Air hose
		headModel[42] = new ModelRendererTurbo(this, 36, 118, textureX, textureY); // Air hose
		headModel[43] = new ModelRendererTurbo(this, 120, 22, textureX, textureY); // Hose bracket
		headModel[44] = new ModelRendererTurbo(this, 80, 27, textureX, textureY); // Hose bracket
		headModel[45] = new ModelRendererTurbo(this, 28, 109, textureX, textureY); // Filter
		headModel[46] = new ModelRendererTurbo(this, 28, 109, textureX, textureY); // Filter
		headModel[47] = new ModelRendererTurbo(this, 28, 109, textureX, textureY); // Filter
		headModel[48] = new ModelRendererTurbo(this, 28, 109, textureX, textureY); // Filter
		headModel[49] = new ModelRendererTurbo(this, 28, 109, textureX, textureY); // Filter
		headModel[50] = new ModelRendererTurbo(this, 28, 109, textureX, textureY); // Filter
		headModel[51] = new ModelRendererTurbo(this, 24, 114, textureX, textureY); // Filter cap
		headModel[52] = new ModelRendererTurbo(this, 12, 114, textureX, textureY); // Filter cap
		headModel[53] = new ModelRendererTurbo(this, 24, 117, textureX, textureY); // Filter cap
		headModel[54] = new ModelRendererTurbo(this, 24, 114, textureX, textureY); // Filter cap
		headModel[55] = new ModelRendererTurbo(this, 12, 114, textureX, textureY); // Filter cap
		headModel[56] = new ModelRendererTurbo(this, 24, 117, textureX, textureY); // Filter cap

		headModel[0].addShapeBox(-4.35F, -8.3F, -4.35F, 4, 4, 4, 0F, 0F, 0F, 0F, 4.7F, 0F, 0F, 4.7F, 0F, 4.7F, 0F, 0F, 4.7F, 0F, 4.35F, 0F, 4.7F, 4.35F, 0F, 4.7F, 4.35F, 4.7F, 0F, 4.35F, 4.7F); // Neck seal
		headModel[0].setRotationPoint(0F, 0F, 0F);

		headModel[1].addShapeBox(-3.9F, -9.75F, -4F, 16, 3, 17, 0F, -1F, 0F, -1F, -9.2F, 0F, -1F, -9.2F, 0F, -9.8F, -1F, 0F, -9.8F, 0F, -2.6F, 0F, -8.2F, -2.6F, 0F, -8.2F, -2.6F, -8.9F, 0F, -2.6F, -8.9F); // Crown top
		headModel[1].setRotationPoint(0F, 0F, 0F);

		headModel[2].addShapeBox(-4.55F, -9.35F, -4.65F, 19, 3, 19, 0F, -0.65F, 0F, -0.65F, -10.55F, 0F, -0.65F, -10.55F, 0F, -10.25F, -0.65F, 0F, -10.25F, 0F, -1.85F, 0F, -9.9F, -1.85F, 0F, -9.9F, -1.85F, -9.65F, 0F, -1.85F, -9.65F); // Crown
		headModel[2].setRotationPoint(0F, 0F, 0F);

		headModel[3].addShapeBox(-1.45F, -9.83F, -4.05F, 5, 2, 12, 0F, 0F, 0F, -1.03F, -2.1F, 0F, -1.03F, -2.1F, 0F, -4.73F, 0F, 0F, -4.73F, 0F, -1.55F, 0F, -2.1F, -1.55F, 0F, -2.1F, -1.55F, -3.8F, 0F, -1.55F, -3.8F); // Stripe top
		headModel[3].setRotationPoint(0F, 0F, 0F);

		headModel[4].addShapeBox(-1.45F, -9.38F, -4.72F, 6, 3, 2, 0F, 0F, 0F, -0.65F, -3.1F, 0F, -0.65F, -3.1F, 0F, -1.08F, 0F, 0F, -1.08F, 0F, -1.8F, 0F, -3.1F, -1.8F, 0F, -3.1F, -1.8F, -1.08F, 0F, -1.8F, -1.08F); // Stripe crown
		headModel[4].setRotationPoint(0F, 0F, 0F);

		headModel[5].addShapeBox(-1.45F, -9.38F, 3.8F, 6, 3, 2, 0F, 0F, 0F, 0F, -3.1F, 0F, 0F, -3.1F, 0F, -1.63F, 0F, 0F, -1.63F, 0F, -1.8F, 0F, -3.1F, -1.8F, 0F, -3.1F, -1.8F, -1.03F, 0F, -1.8F, -1.03F); // Stripe crown
		headModel[5].setRotationPoint(0F, 0F, 0F);

		headModel[6].addShapeBox(-4.42F, -8.2F, -4.5F, 4, 1, 4, 0F, 0F, 0F, 0F, 4.84F, 0F, 0F, 4.84F, 0F, 5.05F, 0F, 0F, 5.05F, 0F, -0.75F, 0F, 4.84F, -0.75F, 0F, 4.84F, -0.75F, 5.05F, 0F, -0.75F, 5.05F); // Crown groove
		headModel[6].setRotationPoint(0F, 0F, 0F);

		headModel[7].addShapeBox(-5F, -7.95F, -4.98F, 20, 6, 20, 0F, -0.35F, 0F, -0.26F, -10.35F, 0F, -0.26F, -10.35F, 0F, -10.22F, -0.35F, 0F, -10.22F, 0F, -3.15F, 0F, -10F, -3.15F, 0F, -10F, -3.15F, -10.02F, 0F, -3.15F, -10.02F); // Helmet band
		headModel[7].setRotationPoint(0F, 0F, 0F);

		headModel[8].addShapeBox(-1.45F, -7.97F, -5.03F, 12, 12, 2, 0F, 0F, 0F, -0.23F, -9.1F, 0F, -0.23F, -9.1F, 0F, -1.57F, 0F, 0F, -1.57F, 0F, -9.15F, 0F, -9.1F, -9.15F, 0F, -9.1F, -9.15F, -1.57F, 0F, -9.15F, -1.57F); // Stripe band
		headModel[8].setRotationPoint(0F, 0F, 0F);

		headModel[9].addShapeBox(-1.45F, -7.97F, 4.7F, 12, 12, 2, 0F, 0F, 0F, 0F, -9.1F, 0F, 0F, -9.1F, 0F, -1.82F, 0F, 0F, -1.82F, 0F, -9.15F, 0F, -9.1F, -9.15F, 0F, -9.1F, -9.15F, -1.62F, 0F, -9.15F, -1.62F); // Stripe band
		headModel[9].setRotationPoint(0F, 0F, 0F);

		headModel[10].addShapeBox(-1.45F, -6.12F, -5.12F, 6, 2, 2, 0F, 0F, 0F, -0.04F, -3.1F, 0F, -0.04F, -3.1F, 0F, -1.48F, 0F, 0F, -1.48F, -0.35F, -1.5F, 0F, -3.45F, -1.5F, 0F, -3.45F, -1.5F, -1.48F, -0.35F, -1.5F, -1.48F); // Brow point
		headModel[10].setRotationPoint(0F, 0F, 0F);

		headModel[11].addShapeBox(-4.913F, -7.4F, -3.38F, 2, 2, 2, 0F, -0.095F, 0F, 0F, -1.087F, 0F, 0F, -1.087F, 0F, -1.24F, -0.095F, 0F, -1.24F, 0F, -1.22F, 0F, -1.087F, -1.22F, 0F, -1.087F, -1.22F, -1.24F, 0F, -1.22F, -1.24F); // Marker
		headModel[11].setRotationPoint(0F, 0F, 0F);

		headModel[12].addShapeBox(4F, -7.4F, -3.38F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.182F, 0F, 0F, -1.182F, 0F, -1.24F, 0F, 0F, -1.24F, 0F, -1.22F, 0F, -1.087F, -1.22F, 0F, -1.087F, -1.22F, -1.24F, 0F, -1.22F, -1.24F); // Marker
		headModel[12].setRotationPoint(0F, 0F, 0F);

		headModel[13].addShapeBox(-4.913F, -7.4F, 2.52F, 2, 2, 2, 0F, -0.095F, 0F, 0F, -1.087F, 0F, 0F, -1.087F, 0F, -1.24F, -0.095F, 0F, -1.24F, 0F, -1.22F, 0F, -1.087F, -1.22F, 0F, -1.087F, -1.22F, -1.24F, 0F, -1.22F, -1.24F); // Marker
		headModel[13].setRotationPoint(0F, 0F, 0F);

		headModel[14].addShapeBox(4F, -7.4F, 2.52F, 2, 2, 2, 0F, 0F, 0F, 0F, -1.182F, 0F, 0F, -1.182F, 0F, -1.24F, 0F, 0F, -1.24F, 0F, -1.22F, 0F, -1.087F, -1.22F, 0F, -1.087F, -1.22F, -1.24F, 0F, -1.22F, -1.24F); // Marker
		headModel[14].setRotationPoint(0F, 0F, 0F);

		headModel[15].addShapeBox(-4.05F, -7.4F, -4.95F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.25F, 0F, 0F, -1.25F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -1.22F, 0F, -1.25F, -1.22F, 0F, -1.25F, -1.22F, -0.65F, 0F, -1.22F, -0.65F); // Marker
		headModel[15].setRotationPoint(0F, 0F, 0F);

		headModel[16].addShapeBox(3.3F, -7.4F, -4.95F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.25F, 0F, 0F, -1.25F, 0F, -0.65F, 0F, 0F, -0.65F, 0F, -1.22F, 0F, -1.25F, -1.22F, 0F, -1.25F, -1.22F, -0.65F, 0F, -1.22F, -0.65F); // Marker
		headModel[16].setRotationPoint(0F, 0F, 0F);

		headModel[17].addShapeBox(-4.05F, -7.4F, 4.6F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.25F, 0F, 0F, -1.25F, 0F, -0.6F, 0F, 0F, -0.6F, 0F, -1.22F, 0F, -1.25F, -1.22F, 0F, -1.25F, -1.22F, -0.6F, 0F, -1.22F, -0.6F); // Marker
		headModel[17].setRotationPoint(0F, 0F, 0F);

		headModel[18].addShapeBox(3.3F, -7.4F, 4.6F, 2, 2, 1, 0F, 0F, 0F, 0F, -1.25F, 0F, 0F, -1.25F, 0F, -0.6F, 0F, 0F, -0.6F, 0F, -1.22F, 0F, -1.25F, -1.22F, 0F, -1.25F, -1.22F, -0.6F, 0F, -1.22F, -0.6F); // Marker
		headModel[18].setRotationPoint(0F, 0F, 0F);

		headModel[19].addShapeBox(-5.15F, -6.3F, -5.05F, 4, 4, 4, 0F, -0.3F, 0F, -0.05F, -2.05F, 0F, -0.05F, -2.05F, 0F, -2.35F, -0.3F, 0F, -2.35F, 0F, -2.25F, 0F, -2.6F, -2.55F, 0F, -2.6F, -2.55F, -2.35F, 0F, -2.25F, -2.35F); // Cheek guard
		headModel[19].setRotationPoint(0F, 0F, 0F);

		headModel[20].addShapeBox(3.2F, -6.3F, -5.05F, 4, 4, 4, 0F, 0F, 0F, -0.05F, -2.35F, 0F, -0.05F, -2.35F, 0F, -2.35F, 0F, 0F, -2.35F, -0.55F, -2.55F, 0F, -2.05F, -2.25F, 0F, -2.05F, -2.25F, -2.35F, -0.55F, -2.55F, -2.35F); // Cheek guard
		headModel[20].setRotationPoint(0F, 0F, 0F);

		headModel[21].addShapeBox(-4.9F, -5.1F, -4.4F, 15, 2, 15, 0F, -0.18F, 0F, 0F, -5.38F, 0F, 0F, -5.38F, 0F, -5.85F, -0.18F, 0F, -5.85F, 0F, -1.1F, 0F, -5.2F, -1.1F, 0F, -5.2F, -1.1F, -5.65F, 0F, -1.1F, -5.65F); // Rib vent
		headModel[21].setRotationPoint(0F, 0F, 0F);

		headModel[22].addShapeBox(-6F, -4.2F, -4.35F, 24, 7, 20, 0F, -0.95F, 0F, 0F, -12.95F, 0F, 0F, -12.95F, 0F, -10.6F, -0.95F, 0F, -10.6F, 0F, -4.55F, -0.2F, -12F, -4.55F, -0.2F, -12F, -4.05F, -10.2F, 0F, -4.05F, -10.2F); // Neck guard
		headModel[22].setRotationPoint(0F, 0F, 0F);

		headModel[23].addShapeBox(-6F, -1.75F, -4.15F, 16, 1, 13, 0F, 0F, 0F, 0F, -4F, 0F, 0F, -4F, -0.5F, -3.4F, 0F, -0.5F, -3.4F, -0.05F, -0.5F, -0.1F, -4.05F, -0.5F, -0.1F, -4.05F, 0.05F, -3.35F, -0.05F, 0.05F, -3.35F); // Neck guard rim
		headModel[23].setRotationPoint(0F, 0F, 0F);

		headModel[24].addShapeBox(-0.58F, -6F, -5.3F, 3, 5, 2, 0F, 0F, 0F, 0F, -1.84F, 0F, 0F, -1.84F, 0F, -1.2F, 0F, 0F, -1.2F, 0F, -2.7F, 0F, -1.84F, -2.7F, 0F, -1.84F, -2.7F, -1.2F, 0F, -2.7F, -1.2F); // Nose bridge
		headModel[24].setRotationPoint(0F, 0F, 0F);

		headModel[25].addShapeBox(-3.6F, -4.1F, -4.95F, 15, 6, 2, 0F, 0F, 0F, -0.2F, -7.8F, 0F, -0.2F, -7.8F, 0F, -1.05F, 0F, 0F, -1.05F, -0.1F, -3.5F, 0F, -7.9F, -3.5F, 0F, -7.9F, -3.5F, -1.05F, -0.1F, -3.5F, -1.05F); // Vent grille
		headModel[25].setRotationPoint(0F, 0F, 0F);

		headModel[26].addShapeBox(-1.9F, -4.25F, -5.35F, 4, 6, 2, 0F, -1.35F, -0.2F, -0.1F, -2.08F, 0F, -0.1F, -2.08F, 0F, -1.45F, -1.35F, -0.2F, -1.45F, 0F, -3.65F, 0F, -2.08F, -3.65F, 0F, -2.08F, -3.65F, -1.45F, 0F, -3.65F, -1.45F); // Mouth ribs
		headModel[26].setRotationPoint(0F, 0F, 0F);

		headModel[27].addShapeBox(-0.02F, -4.25F, -5.35F, 4, 6, 2, 0F, 0F, 0F, -0.1F, -3.43F, -0.2F, -0.1F, -3.43F, -0.2F, -1.45F, 0F, 0F, -1.45F, 0F, -3.65F, 0F, -2.08F, -3.65F, 0F, -2.08F, -3.65F, -1.45F, 0F, -3.65F, -1.45F); // Mouth ribs
		headModel[27].setRotationPoint(0F, 0F, 0F);

		headModel[28].addShapeBox(-4.45F, -6.1F, -5.55F, 12, 10, 4, 0F, -1.4F, 0F, -0.4F, -8.11F, -0.75F, -0.05F, -8.11F, -0.75F, -2.95F, -1.4F, 0F, -2.95F, 0F, -7.15F, -0.6F, -8.11F, -7.85F, 0F, -8.11F, -7.85F, -2.95F, 0F, -7.15F, -2.95F); // Face plate
		headModel[28].setRotationPoint(0F, 0F, 0F);

		headModel[29].addShapeBox(0.56F, -6.1F, -5.55F, 12, 10, 4, 0F, 0F, -0.75F, -0.05F, -9.51F, 0F, -0.4F, -9.51F, 0F, -2.95F, 0F, -0.75F, -2.95F, 0F, -7.85F, 0F, -8.11F, -7.15F, -0.6F, -8.11F, -7.15F, -2.95F, 0F, -7.85F, -2.95F); // Face plate
		headModel[29].setRotationPoint(0F, 0F, 0F);

		headModel[30].addShapeBox(-4.45F, -3.95F, -5.55F, 12, 9, 4, 0F, 0F, -0.7F, -0.6F, -8.11F, 0F, 0F, -8.11F, 0F, -2.95F, 0F, -0.7F, -2.95F, -1.1F, -7.45F, -0.25F, -10.3F, -7.35F, -0.1F, -10.3F, -7.35F, -2.95F, -1.1F, -7.45F, -2.95F); // Face plate lower
		headModel[30].setRotationPoint(0F, 0F, 0F);

		headModel[31].addShapeBox(0.56F, -3.95F, -5.55F, 12, 9, 4, 0F, 0F, 0F, 0F, -8.11F, -0.7F, -0.6F, -8.11F, -0.7F, -2.95F, 0F, 0F, -2.95F, -2.19F, -7.35F, -0.1F, -9.21F, -7.45F, -0.25F, -9.21F, -7.45F, -2.95F, -2.19F, -7.35F, -2.95F); // Face plate lower
		headModel[31].setRotationPoint(0F, 0F, 0F);

		headModel[32].addShapeBox(-1.62F, -4.22F, -5.72F, 1, 3, 2, 0F, 0F, -0.24F, 0F, -0.58F, 0F, 0F, -0.58F, 0F, -1.48F, 0F, -0.24F, -1.48F, -0.6F, -1.94F, 0F, 0F, -2.2F, 0F, 0F, -2.2F, -1.48F, -0.6F, -1.94F, -1.48F); // Red tab
		headModel[32].setRotationPoint(0F, 0F, 0F);

		headModel[33].addShapeBox(0.62F, -4.22F, -5.72F, 1, 3, 2, 0F, -0.58F, 0F, 0F, 0F, -0.24F, 0F, 0F, -0.24F, -1.48F, -0.58F, 0F, -1.48F, 0F, -2.2F, 0F, -0.6F, -1.94F, 0F, -0.6F, -1.94F, -1.48F, 0F, -2.2F, -1.48F); // Red tab
		headModel[33].setRotationPoint(0F, 0F, 0F);

		headModel[34].addShapeBox(-1F, -2.15F, -6.05F, 6, 10, 6, 0F, 0F, 0F, 0F, -4F, 0F, 0F, -4F, 0F, -4.25F, 0F, 0F, -4.25F, 0F, -6.85F, -0.1F, -4F, -6.85F, -0.1F, -4F, -6.85F, -4.25F, 0F, -6.85F, -4.25F); // Respirator grille
		headModel[34].setRotationPoint(0F, 0F, 0F);

		headModel[35].addShapeBox(-3.1F, -2.1F, -5.95F, 5, 7, 4, 0F, 0F, -0.15F, -0.55F, -2.9F, 0F, 0F, -2.9F, 0F, -2.25F, 0F, -0.15F, -2.25F, -1.2F, -4.1F, -0.35F, -2.9F, -3.95F, -0.1F, -2.9F, -3.95F, -2.25F, -1.2F, -4.1F, -2.25F); // Jaw plate
		headModel[35].setRotationPoint(0F, 0F, 0F);

		headModel[36].addShapeBox(1F, -2.1F, -5.95F, 5, 7, 4, 0F, 0F, 0F, 0F, -2.9F, -0.15F, -0.55F, -2.9F, -0.15F, -2.25F, 0F, 0F, -2.25F, 0F, -3.95F, -0.1F, -4.1F, -4.1F, -0.35F, -4.1F, -4.1F, -2.25F, 0F, -3.95F, -2.25F); // Jaw plate
		headModel[36].setRotationPoint(0F, 0F, 0F);

		headModel[37].addShapeBox(-4F, -1.7F, -5.55F, 3, 6, 3, 0F, 0F, -0.35F, -0.55F, -1.9F, 0F, -0.2F, -1.9F, 0F, -1.65F, 0F, -0.35F, -1.65F, -1.3F, -3.95F, -0.35F, -0.85F, -3.55F, 0F, -0.85F, -3.55F, -1.65F, -1.3F, -3.95F, -1.65F); // Jaw side
		headModel[37].setRotationPoint(0F, 0F, 0F);

		headModel[38].addShapeBox(1.85F, -1.7F, -5.55F, 3, 6, 3, 0F, -1.05F, 0F, -0.2F, -0.85F, -0.35F, -0.55F, -0.85F, -0.35F, -1.65F, -1.05F, 0F, -1.65F, 0F, -3.55F, 0F, -2.15F, -3.95F, -0.35F, -2.15F, -3.95F, -1.65F, 0F, -3.55F, -1.65F); // Jaw side
		headModel[38].setRotationPoint(0F, 0F, 0F);

		headModel[39].addShapeBox(-5.75F, -1.55F, -5.2F, 5, 4, 2, 0F, 0F, 0F, -1.3F, -3F, 0F, -0.15F, -3F, 0F, -1.2F, 0F, 0F, -0.1F, -1.2F, -2.8F, -0.6F, -2.2F, -2.25F, 0F, -2.2F, -2.25F, -1F, -1.2F, -2.8F, -0.7F); // Jaw wing
		headModel[39].setRotationPoint(0F, 0F, 0F);

		headModel[40].addShapeBox(2.95F, -1.55F, -5.2F, 5, 4, 2, 0F, -0.8F, 0F, -0.15F, -2.2F, 0F, -1.3F, -2.2F, 0F, -0.1F, -0.8F, 0F, -1.2F, 0F, -2.25F, 0F, -3.4F, -2.8F, -0.6F, -3.4F, -2.8F, -0.7F, 0F, -2.25F, -1F); // Jaw wing
		headModel[40].setRotationPoint(0F, 0F, 0F);

		headModel[41].addShapeBox(-4.55F, -3.1F, -5.7F, 2, 5, 3, 0F, 0F, -0.1F, -0.7F, -1.5F, 0F, -0.6F, -1.5F, 0F, -1.7F, 0F, -0.1F, -1.7F, -1.05F, -2.85F, -0.1F, -0.45F, -3F, 0F, -0.45F, -3F, -1.7F, -1.05F, -2.85F, -1.7F); // Air hose
		headModel[41].setRotationPoint(0F, 0F, 0F);

		headModel[42].addShapeBox(3F, -3.1F, -5.7F, 2, 5, 3, 0F, -1.05F, 0F, -0.6F, -0.45F, -0.1F, -0.7F, -0.45F, -0.1F, -1.7F, -1.05F, 0F, -1.7F, 0F, -3F, 0F, -1.5F, -2.85F, -0.1F, -1.5F, -2.85F, -1.7F, 0F, -3F, -1.7F); // Air hose
		headModel[42].setRotationPoint(0F, 0F, 0F);

		headModel[43].addShapeBox(-4.95F, -3.05F, -5.35F, 1, 4, 3, 0F, 0F, -0.15F, -0.6F, -0.65F, 0F, -0.5F, -0.65F, 0F, -1.85F, 0F, -0.15F, -1.85F, -0.8F, -2.3F, -0.15F, 0.2F, -2.35F, 0F, 0.2F, -2.35F, -1.85F, -0.8F, -2.3F, -1.85F); // Hose bracket
		headModel[43].setRotationPoint(0F, 0F, 0F);

		headModel[44].addShapeBox(3.75F, -3.05F, -5.35F, 1, 4, 3, 0F, -0.85F, 0F, -0.5F, 0.2F, -0.15F, -0.6F, 0.2F, -0.15F, -1.85F, -0.85F, 0F, -1.85F, 0F, -2.35F, 0F, -0.6F, -2.3F, -0.15F, -0.6F, -2.3F, -1.85F, 0F, -2.35F, -1.85F); // Hose bracket
		headModel[44].setRotationPoint(0F, 0F, 0F);

		headModel[45].addShapeBox(-3.15F, -0.95F, -6.35F, 4, 2, 3, 0F, -0.58F, 0F, 0F, -2.58F, 0F, 0F, -2.58F, 0F, -1.65F, -0.58F, 0F, -1.65F, 0F, -1.42F, 0F, -2F, -1.42F, 0F, -2F, -1.42F, -1.65F, 0F, -1.42F, -1.65F); // Filter
		headModel[45].setRotationPoint(0F, 0F, 0F);

		headModel[46].addShapeBox(-3.15F, -0.37F, -6.35F, 4, 2, 3, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.65F, 0F, 0F, -1.65F, 0F, -1.16F, 0F, -2F, -1.16F, 0F, -2F, -1.16F, -1.65F, 0F, -1.16F, -1.65F); // Filter
		headModel[46].setRotationPoint(0F, 0F, 0F);

		headModel[47].addShapeBox(-3.15F, 0.47F, -6.35F, 4, 2, 3, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.65F, 0F, 0F, -1.65F, -0.58F, -1.42F, 0F, -2.58F, -1.42F, 0F, -2.58F, -1.42F, -1.65F, -0.58F, -1.42F, -1.65F); // Filter
		headModel[47].setRotationPoint(0F, 0F, 0F);

		headModel[48].addShapeBox(1.15F, -0.95F, -6.35F, 4, 2, 3, 0F, -0.58F, 0F, 0F, -2.58F, 0F, 0F, -2.58F, 0F, -1.65F, -0.58F, 0F, -1.65F, 0F, -1.42F, 0F, -2F, -1.42F, 0F, -2F, -1.42F, -1.65F, 0F, -1.42F, -1.65F); // Filter
		headModel[48].setRotationPoint(0F, 0F, 0F);

		headModel[49].addShapeBox(1.15F, -0.37F, -6.35F, 4, 2, 3, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.65F, 0F, 0F, -1.65F, 0F, -1.16F, 0F, -2F, -1.16F, 0F, -2F, -1.16F, -1.65F, 0F, -1.16F, -1.65F); // Filter
		headModel[49].setRotationPoint(0F, 0F, 0F);

		headModel[50].addShapeBox(1.15F, 0.47F, -6.35F, 4, 2, 3, 0F, 0F, 0F, 0F, -2F, 0F, 0F, -2F, 0F, -1.65F, 0F, 0F, -1.65F, -0.58F, -1.42F, 0F, -2.58F, -1.42F, 0F, -2.58F, -1.42F, -1.65F, -0.58F, -1.42F, -1.65F); // Filter
		headModel[50].setRotationPoint(0F, 0F, 0F);

		headModel[51].addShapeBox(-2.95F, -0.75F, -6.55F, 5, 2, 1, 0F, -0.464F, 0F, 0F, -3.864F, 0F, 0F, -3.864F, 0F, -0.75F, -0.464F, 0F, -0.75F, 0F, -1.536F, 0F, -3.4F, -1.536F, 0F, -3.4F, -1.536F, -0.75F, 0F, -1.536F, -0.75F); // Filter cap
		headModel[51].setRotationPoint(0F, 0F, 0F);

		headModel[52].addShapeBox(-2.95F, -0.286F, -6.55F, 5, 3, 1, 0F, 0F, 0F, 0F, -3.4F, 0F, 0F, -3.4F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.328F, 0F, -3.4F, -2.328F, 0F, -3.4F, -2.328F, -0.75F, 0F, -2.328F, -0.75F); // Filter cap
		headModel[52].setRotationPoint(0F, 0F, 0F);

		headModel[53].addShapeBox(-2.95F, 0.386F, -6.55F, 5, 2, 1, 0F, 0F, 0F, 0F, -3.4F, 0F, 0F, -3.4F, 0F, -0.75F, 0F, 0F, -0.75F, -0.464F, -1.536F, 0F, -3.864F, -1.536F, 0F, -3.864F, -1.536F, -0.75F, -0.464F, -1.536F, -0.75F); // Filter cap
		headModel[53].setRotationPoint(0F, 0F, 0F);

		headModel[54].addShapeBox(1.35F, -0.75F, -6.55F, 5, 2, 1, 0F, -0.464F, 0F, 0F, -3.864F, 0F, 0F, -3.864F, 0F, -0.75F, -0.464F, 0F, -0.75F, 0F, -1.536F, 0F, -3.4F, -1.536F, 0F, -3.4F, -1.536F, -0.75F, 0F, -1.536F, -0.75F); // Filter cap
		headModel[54].setRotationPoint(0F, 0F, 0F);

		headModel[55].addShapeBox(1.35F, -0.286F, -6.55F, 5, 3, 1, 0F, 0F, 0F, 0F, -3.4F, 0F, 0F, -3.4F, 0F, -0.75F, 0F, 0F, -0.75F, 0F, -2.328F, 0F, -3.4F, -2.328F, 0F, -3.4F, -2.328F, -0.75F, 0F, -2.328F, -0.75F); // Filter cap
		headModel[55].setRotationPoint(0F, 0F, 0F);

		headModel[56].addShapeBox(1.35F, 0.386F, -6.55F, 5, 2, 1, 0F, 0F, 0F, 0F, -3.4F, 0F, 0F, -3.4F, 0F, -0.75F, 0F, 0F, -0.75F, -0.464F, -1.536F, 0F, -3.864F, -1.536F, 0F, -3.864F, -1.536F, -0.75F, -0.464F, -1.536F, -0.75F); // Filter cap
		headModel[56].setRotationPoint(0F, 0F, 0F);
	}
}
