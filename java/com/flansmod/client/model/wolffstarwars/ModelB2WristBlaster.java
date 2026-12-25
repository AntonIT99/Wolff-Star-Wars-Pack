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
		gunModel = new ModelRendererTurbo[38];
		gunModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Gauntlet
		gunModel[1] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Gauntlet
		gunModel[2] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Gauntlet cuff
		gunModel[3] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Gauntlet cuff side
		gunModel[4] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Gauntlet hole
		gunModel[5] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Gauntlet hole
		gunModel[6] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Gauntlet hole
		gunModel[7] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Gauntlet recess
		gunModel[8] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Wrist
		gunModel[9] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Wrist
		gunModel[10] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Wrist
		gunModel[11] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Hand
		gunModel[12] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Fingers front
		gunModel[13] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Fingers rear
		gunModel[14] = new ModelRendererTurbo(this, 16, 1, textureX, textureY); // Thumb
		gunModel[15] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Hand seam
		gunModel[16] = new ModelRendererTurbo(this, 26, 1, textureX, textureY); // Blaster housing
		gunModel[17] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Blaster housing ridge
		gunModel[18] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Blaster cooling rib
		gunModel[19] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Blaster cooling rib
		gunModel[20] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Blaster cooling rib
		gunModel[21] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Blaster charge light
		gunModel[22] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Blaster barrel
		gunModel[23] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Blaster barrel clamp
		gunModel[24] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Blaster barrel ring
		gunModel[25] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle top
		gunModel[26] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle bottom
		gunModel[27] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle side
		gunModel[28] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle side
		gunModel[29] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Blaster emitter
		gunModel[30] = new ModelRendererTurbo(this, 6, 4, textureX, textureY); // Blaster barrel
		gunModel[31] = new ModelRendererTurbo(this, 11, 1, textureX, textureY); // Blaster barrel clamp
		gunModel[32] = new ModelRendererTurbo(this, 21, 1, textureX, textureY); // Blaster barrel ring
		gunModel[33] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle top
		gunModel[34] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle bottom
		gunModel[35] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle side
		gunModel[36] = new ModelRendererTurbo(this, 6, 1, textureX, textureY); // Blaster muzzle side
		gunModel[37] = new ModelRendererTurbo(this, 1, 4, textureX, textureY); // Blaster emitter

		gunModel[0].addShapeBox(-2F, -4F, -2F, 1, 1, 1, 0F, -1.611F, -1.15F, -0.282F, 2.995F, -0.82F, -0.282F, 2.995F, -0.82F, 1.959F, -1.611F, -1.15F, 1.959F, -0.838F, 3.29F, -0.282F, 2.995F, 3.455F, -0.282F, 2.995F, 3.455F, 1.959F, -0.838F, 3.29F, 1.959F); // Gauntlet
		gunModel[0].setRotationPoint(0F, 0F, 0F);

		gunModel[1].addShapeBox(1F, -4F, -2F, 1, 1, 1, 0F, -0.931F, -0.82F, -0.334F, 2.315F, -1.315F, -0.334F, 2.315F, -1.315F, 1.854F, -0.931F, -0.82F, 1.854F, -0.931F, 3.455F, -0.334F, 2.315F, 2.85F, -0.334F, 2.315F, 2.85F, 1.854F, -0.931F, 3.455F, 1.854F); // Gauntlet
		gunModel[1].setRotationPoint(0F, 0F, 0F);

		gunModel[2].addShapeBox(-4F, -1F, -2F, 1, 1, 1, 0F, -1.136F, -0.567F, -0.334F, 2.52F, -0.347F, -0.334F, 2.52F, -0.347F, 1.645F, -1.136F, -0.567F, 1.645F, -0.672F, 0.344F, -0.334F, 2.211F, 0.455F, -0.334F, 2.211F, 0.455F, 1.645F, -0.672F, 0.344F, 1.645F); // Gauntlet cuff
		gunModel[2].setRotationPoint(0F, 0F, 0F);

		gunModel[3].addShapeBox(-4F, -3F, -2F, 1, 1, 1, 0F, -0.982F, -0.259F, -0.02F, 3.758F, -0.259F, -0.02F, 3.758F, -0.259F, -0.445F, -1.446F, -0.259F, -0.445F, -0.982F, 2.126F, -0.02F, 3.758F, 2.126F, -0.02F, 3.758F, 2.126F, -0.445F, -1.446F, 2.126F, -0.445F); // Gauntlet cuff side
		gunModel[3].setRotationPoint(0F, 0F, 0F);

		gunModel[4].addShapeBox(-1F, -3F, -3F, 1, 1, 1, 0F, -0.766F, -0.754F, -0.989F, 0.294F, -0.754F, -0.989F, 0.294F, -0.754F, 0.502F, -0.766F, -0.754F, 0.502F, -0.766F, 0.147F, -0.989F, 0.294F, 0.147F, -0.989F, 0.294F, 0.147F, 0.502F, -0.766F, 0.147F, 0.502F); // Gauntlet hole
		gunModel[4].setRotationPoint(0F, 0F, 0F);

		gunModel[5].addShapeBox(-1F, -2F, -3F, 1, 1, 1, 0F, -0.766F, -0.413F, -0.989F, 0.294F, -0.413F, -0.989F, 0.294F, -0.413F, 0.502F, -0.766F, -0.413F, 0.502F, -0.766F, -0.194F, -0.989F, 0.294F, -0.194F, -0.989F, 0.294F, -0.194F, 0.502F, -0.766F, -0.194F, 0.502F); // Gauntlet hole
		gunModel[5].setRotationPoint(0F, 0F, 0F);

		gunModel[6].addShapeBox(-1F, -1F, -3F, 1, 1, 1, 0F, -0.766F, -0.072F, -0.989F, 0.294F, -0.072F, -0.989F, 0.294F, -0.072F, 0.502F, -0.766F, -0.072F, 0.502F, -0.766F, -0.535F, -0.989F, 0.294F, -0.535F, -0.989F, 0.294F, -0.535F, 0.502F, -0.766F, -0.535F, 0.502F); // Gauntlet hole
		gunModel[6].setRotationPoint(0F, 0F, 0F);

		gunModel[7].addShapeBox(1F, -3F, -2F, 1, 1, 1, 0F, -0.467F, -0.809F, -0.156F, 1.696F, -1.029F, -0.156F, 1.696F, -1.029F, -0.445F, -0.467F, -0.809F, -0.445F, -0.467F, 1.411F, -0.156F, 1.696F, 1.191F, -0.156F, 1.696F, 1.191F, -0.445F, -0.467F, 1.411F, -0.445F); // Gauntlet recess
		gunModel[7].setRotationPoint(0F, 0F, 0F);

		gunModel[8].addShapeBox(2F, -3F, -2F, 1, 1, 1, 0F, -0.912F, -1.197F, -0.255F, 0.502F, -0.671F, -0.255F, 0.502F, -0.671F, 1.506F, -0.912F, -1.197F, 1.506F, -0.912F, 1.023F, -0.255F, 0.502F, 1.549F, -0.255F, 0.502F, 1.549F, 1.506F, -0.912F, 1.023F, 1.506F); // Wrist
		gunModel[8].setRotationPoint(0F, 0F, 0F);

		gunModel[9].addShapeBox(3F, -3F, -2F, 1, 1, 1, 0F, -0.438F, -0.671F, -0.255F, 0.264F, -0.671F, -0.255F, 0.264F, -0.671F, 1.506F, -0.438F, -0.671F, 1.506F, -0.438F, 1.549F, -0.255F, 0.264F, 1.549F, -0.255F, 0.264F, 1.549F, 1.506F, -0.438F, 1.549F, 1.506F); // Wrist
		gunModel[9].setRotationPoint(0F, 0F, 0F);

		gunModel[10].addShapeBox(4F, -3F, -2F, 1, 1, 1, 0F, -0.2F, -0.671F, -0.255F, -0.21F, -1.197F, -0.255F, -0.21F, -1.197F, 1.506F, -0.2F, -0.671F, 1.506F, -0.2F, 1.549F, -0.255F, -0.21F, 1.023F, -0.255F, -0.21F, 1.023F, 1.506F, -0.2F, 1.549F, 1.506F); // Wrist
		gunModel[10].setRotationPoint(0F, 0F, 0F);

		gunModel[11].addShapeBox(4F, -3F, -2F, 1, 1, 1, 0F, -0.406F, -0.369F, -0.595F, 1.171F, -0.369F, -0.595F, 1.171F, -0.369F, 1.698F, -0.406F, -0.369F, 1.698F, -0.406F, 1.85F, -0.595F, 1.171F, 1.85F, -0.595F, 1.171F, 1.85F, 1.698F, -0.406F, 1.85F, 1.698F); // Hand
		gunModel[11].setRotationPoint(0F, 0F, 0F);

		gunModel[12].addShapeBox(6F, -3F, -2F, 1, 1, 1, 0F, -0.107F, -0.424F, -0.7F, 0.408F, -0.424F, -0.7F, 0.408F, -0.424F, 1.593F, -0.107F, -0.424F, 1.593F, -0.107F, 0.532F, -0.7F, 0.408F, 0.532F, -0.7F, 0.408F, 0.532F, 1.593F, -0.107F, 0.532F, 1.593F); // Fingers front
		gunModel[12].setRotationPoint(0F, 0F, 0F);

		gunModel[13].addShapeBox(6F, -2F, -2F, 1, 1, 1, 0F, -0.107F, -0.688F, -0.7F, 0.408F, -0.688F, -0.7F, 0.408F, -0.688F, 1.593F, -0.107F, -0.688F, 1.593F, -0.107F, 0.796F, -0.7F, 0.408F, 0.796F, -0.7F, 0.408F, 0.796F, 1.593F, -0.107F, 0.796F, 1.593F); // Fingers rear
		gunModel[13].setRotationPoint(0F, 0F, 0F);

		gunModel[14].addShapeBox(4F, -3F, 0F, 1, 1, 1, 0F, -0.87F, -0.479F, -0.581F, 1.944F, -0.479F, -0.581F, 1.944F, -0.479F, 0.063F, -0.87F, -0.479F, 0.063F, -0.87F, 0.312F, -0.581F, 1.944F, 0.312F, -0.581F, 1.944F, 0.312F, 0.063F, -0.87F, 0.312F, 0.063F); // Thumb
		gunModel[14].setRotationPoint(0F, 0F, 0F);

		gunModel[15].addShapeBox(5F, -3F, -2F, 1, 1, 1, 0F, -0.179F, -0.315F, -0.491F, -0.37F, -0.315F, -0.491F, -0.37F, -0.315F, -0.236F, -0.179F, -0.315F, -0.236F, -0.179F, 1.905F, -0.491F, -0.37F, 1.905F, -0.491F, -0.37F, 1.905F, -0.236F, -0.179F, 1.905F, -0.236F); // Hand seam
		gunModel[15].setRotationPoint(0F, 0F, 0F);

		gunModel[16].addShapeBox(0F, -4F, -2F, 1, 1, 1, 0F, -0.045F, -0.478F, -0.585F, 2.571F, -0.478F, -0.585F, 2.571F, -0.478F, 1.655F, -0.045F, -0.478F, 1.655F, -0.045F, 0.511F, -0.585F, 2.571F, 0.511F, -0.585F, 2.571F, 0.511F, 1.655F, -0.045F, 0.511F, 1.655F); // Blaster housing
		gunModel[16].setRotationPoint(0F, 0F, 0F);

		gunModel[17].addShapeBox(0F, -4F, -1F, 1, 1, 1, 0F, -0.354F, -0.522F, -0.265F, 0.808F, -0.094F, -0.265F, 0.808F, -0.094F, -0.024F, -0.354F, -0.522F, -0.024F, -0.354F, -0.038F, -0.265F, 1.272F, -0.038F, -0.265F, 1.272F, -0.038F, -0.024F, -0.354F, -0.038F, -0.024F); // Blaster housing ridge
		gunModel[17].setRotationPoint(0F, 0F, 0F);

		gunModel[18].addShapeBox(0F, -4F, -2F, 1, 1, 1, 0F, -0.648F, -0.687F, -0.533F, -0.042F, -0.687F, -0.533F, -0.042F, -0.687F, 1.707F, -0.648F, -0.687F, 1.707F, -0.648F, 0.127F, -0.533F, -0.042F, 0.127F, -0.533F, -0.042F, 0.127F, 1.707F, -0.648F, 0.127F, 1.707F); // Blaster cooling rib
		gunModel[18].setRotationPoint(0F, 0F, 0F);

		gunModel[19].addShapeBox(1F, -4F, -2F, 1, 1, 1, 0F, -0.422F, -0.687F, -0.533F, -0.269F, -0.687F, -0.533F, -0.269F, -0.687F, 1.707F, -0.422F, -0.687F, 1.707F, -0.422F, 0.127F, -0.533F, -0.269F, 0.127F, -0.533F, -0.269F, 0.127F, 1.707F, -0.422F, 0.127F, 1.707F); // Blaster cooling rib
		gunModel[19].setRotationPoint(0F, 0F, 0F);

		gunModel[20].addShapeBox(2F, -4F, -2F, 1, 1, 1, 0F, -0.195F, -0.687F, -0.533F, -0.496F, -0.687F, -0.533F, -0.496F, -0.687F, 1.707F, -0.195F, -0.687F, 1.707F, -0.195F, 0.127F, -0.533F, -0.496F, 0.127F, -0.533F, -0.496F, 0.127F, 1.707F, -0.195F, 0.127F, 1.707F); // Blaster cooling rib
		gunModel[20].setRotationPoint(0F, 0F, 0F);

		gunModel[21].addShapeBox(2F, -4F, -1F, 1, 1, 1, 0F, -0.04F, -0.424F, -0.463F, -0.573F, -0.424F, -0.463F, -0.573F, -0.424F, -0.223F, -0.04F, -0.424F, -0.223F, -0.04F, -0.148F, -0.463F, -0.573F, -0.148F, -0.463F, -0.573F, -0.148F, -0.223F, -0.04F, -0.148F, -0.223F); // Blaster charge light
		gunModel[21].setRotationPoint(0F, 0F, 0F);

		gunModel[22].addShapeBox(1F, -4F, -2F, 1, 1, 1, 0F, -0.963F, -0.314F, -0.847F, 4.448F, -0.314F, -0.847F, 4.448F, -0.314F, 0.453F, -0.963F, -0.314F, 0.453F, -0.963F, -0.049F, -0.847F, 4.448F, -0.049F, -0.847F, 4.448F, -0.049F, 0.453F, -0.963F, -0.049F, 0.453F); // Blaster barrel
		gunModel[22].setRotationPoint(0F, 0F, 0F);

		gunModel[23].addShapeBox(3F, -4F, -2F, 1, 1, 1, 0F, -0.448F, -0.248F, -0.784F, 0.19F, -0.248F, -0.784F, 0.19F, -0.248F, 0.516F, -0.448F, -0.248F, 0.516F, -0.448F, 0.401F, -0.784F, 0.19F, 0.401F, -0.784F, 0.19F, 0.401F, 0.516F, -0.448F, 0.401F, 0.516F); // Blaster barrel clamp
		gunModel[23].setRotationPoint(0F, 0F, 0F);

		gunModel[24].addShapeBox(5F, -4F, -2F, 1, 1, 1, 0F, -0.211F, -0.248F, -0.784F, -0.48F, -0.248F, -0.784F, -0.48F, -0.248F, 0.516F, -0.211F, -0.248F, 0.516F, -0.211F, 0.017F, -0.784F, -0.48F, 0.017F, -0.784F, -0.48F, 0.017F, 0.516F, -0.211F, 0.017F, 0.516F); // Blaster barrel ring
		gunModel[24].setRotationPoint(0F, 0F, 0F);

		gunModel[25].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.448F, -0.248F, -0.784F, 0.222F, -0.248F, -0.784F, 0.222F, -0.248F, 0.516F, -0.448F, -0.248F, 0.516F, -0.448F, -0.587F, -0.784F, 0.222F, -0.587F, -0.784F, 0.222F, -0.587F, 0.516F, -0.448F, -0.587F, 0.516F); // Blaster muzzle top
		gunModel[25].setRotationPoint(0F, 0F, 0F);

		gunModel[26].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.448F, -0.852F, -0.784F, 0.222F, -0.852F, -0.784F, 0.222F, -0.852F, 0.516F, -0.448F, -0.852F, 0.516F, -0.448F, 0.017F, -0.784F, 0.222F, 0.017F, -0.784F, 0.222F, 0.017F, 0.516F, -0.448F, 0.017F, 0.516F); // Blaster muzzle bottom
		gunModel[26].setRotationPoint(0F, 0F, 0F);

		gunModel[27].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.448F, -0.413F, -0.784F, 0.222F, -0.413F, -0.784F, 0.222F, -0.413F, -0.059F, -0.448F, -0.413F, -0.059F, -0.448F, -0.148F, -0.784F, 0.222F, -0.148F, -0.784F, 0.222F, -0.148F, -0.059F, -0.448F, -0.148F, -0.059F); // Blaster muzzle side
		gunModel[27].setRotationPoint(0F, 0F, 0F);

		gunModel[28].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.448F, -0.413F, -0.359F, 0.222F, -0.413F, -0.359F, 0.222F, -0.413F, -0.484F, -0.448F, -0.413F, -0.484F, -0.448F, -0.148F, -0.359F, 0.222F, -0.148F, -0.359F, 0.222F, -0.148F, -0.484F, -0.448F, -0.148F, -0.484F); // Blaster muzzle side
		gunModel[28].setRotationPoint(0F, 0F, 0F);

		gunModel[29].addShapeBox(6F, -4F, -2F, 1, 1, 1, 0F, -0.448F, -0.413F, -0.941F, -0.366F, -0.413F, -0.941F, -0.366F, -0.413F, 0.359F, -0.448F, -0.413F, 0.359F, -0.448F, -0.148F, -0.941F, -0.366F, -0.148F, -0.941F, -0.366F, -0.148F, 0.359F, -0.448F, -0.148F, 0.359F); // Blaster emitter
		gunModel[29].setRotationPoint(0F, 0F, 0F);

		gunModel[30].addShapeBox(1F, -4F, -1F, 1, 1, 1, 0F, -0.963F, -0.314F, -0.787F, 4.448F, -0.314F, -0.787F, 4.448F, -0.314F, 0.394F, -0.963F, -0.314F, 0.394F, -0.963F, -0.049F, -0.787F, 4.448F, -0.049F, -0.787F, 4.448F, -0.049F, 0.394F, -0.963F, -0.049F, 0.394F); // Blaster barrel
		gunModel[30].setRotationPoint(0F, 0F, 0F);

		gunModel[31].addShapeBox(3F, -4F, -1F, 1, 1, 1, 0F, -0.448F, -0.248F, -0.725F, 0.19F, -0.248F, -0.725F, 0.19F, -0.248F, 0.457F, -0.448F, -0.248F, 0.457F, -0.448F, 0.401F, -0.725F, 0.19F, 0.401F, -0.725F, 0.19F, 0.401F, 0.457F, -0.448F, 0.401F, 0.457F); // Blaster barrel clamp
		gunModel[31].setRotationPoint(0F, 0F, 0F);

		gunModel[32].addShapeBox(5F, -4F, -1F, 1, 1, 1, 0F, -0.211F, -0.248F, -0.725F, -0.48F, -0.248F, -0.725F, -0.48F, -0.248F, 0.457F, -0.211F, -0.248F, 0.457F, -0.211F, 0.017F, -0.725F, -0.48F, 0.017F, -0.725F, -0.48F, 0.017F, 0.457F, -0.211F, 0.017F, 0.457F); // Blaster barrel ring
		gunModel[32].setRotationPoint(0F, 0F, 0F);

		gunModel[33].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.448F, -0.248F, -0.725F, 0.222F, -0.248F, -0.725F, 0.222F, -0.248F, 0.457F, -0.448F, -0.248F, 0.457F, -0.448F, -0.587F, -0.725F, 0.222F, -0.587F, -0.725F, 0.222F, -0.587F, 0.457F, -0.448F, -0.587F, 0.457F); // Blaster muzzle top
		gunModel[33].setRotationPoint(0F, 0F, 0F);

		gunModel[34].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.448F, -0.852F, -0.725F, 0.222F, -0.852F, -0.725F, 0.222F, -0.852F, 0.457F, -0.448F, -0.852F, 0.457F, -0.448F, 0.017F, -0.725F, 0.222F, 0.017F, -0.725F, 0.222F, 0.017F, 0.457F, -0.448F, 0.017F, 0.457F); // Blaster muzzle bottom
		gunModel[34].setRotationPoint(0F, 0F, 0F);

		gunModel[35].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.448F, -0.413F, -0.725F, 0.222F, -0.413F, -0.725F, 0.222F, -0.413F, -0.118F, -0.448F, -0.413F, -0.118F, -0.448F, -0.148F, -0.725F, 0.222F, -0.148F, -0.725F, 0.222F, -0.148F, -0.118F, -0.448F, -0.148F, -0.118F); // Blaster muzzle side
		gunModel[35].setRotationPoint(0F, 0F, 0F);

		gunModel[36].addShapeBox(6F, -4F, 0F, 1, 1, 1, 0F, -0.448F, -0.413F, -0.3F, 0.222F, -0.413F, -0.3F, 0.222F, -0.413F, -0.543F, -0.448F, -0.413F, -0.543F, -0.448F, -0.148F, -0.3F, 0.222F, -0.148F, -0.3F, 0.222F, -0.148F, -0.543F, -0.448F, -0.148F, -0.543F); // Blaster muzzle side
		gunModel[36].setRotationPoint(0F, 0F, 0F);

		gunModel[37].addShapeBox(6F, -4F, -1F, 1, 1, 1, 0F, -0.448F, -0.413F, -0.882F, -0.366F, -0.413F, -0.882F, -0.366F, -0.413F, 0.3F, -0.448F, -0.413F, 0.3F, -0.448F, -0.148F, -0.882F, -0.366F, -0.148F, -0.882F, -0.366F, -0.148F, 0.3F, -0.448F, -0.148F, 0.3F); // Blaster emitter
		gunModel[37].setRotationPoint(0F, 0F, 0F);

		hasFlash = true;
		muzzleFlashPoint = new Vector3f(7.222F /16F, 3.368F /16F, 0.38F /16F);
		thirdPersonOffset = new Vector3f(-5.313F /16F, -2.079F /16F, -0.422F /16F);
		aimOffset = new Vector3f(-4F, 0.4F, -0.38F);

		translateAll(0F, 0F, 0F);

		flipAll();
	}
}
