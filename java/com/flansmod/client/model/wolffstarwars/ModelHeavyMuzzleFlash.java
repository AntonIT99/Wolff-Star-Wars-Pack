// This file is for Flan's Flying Mod Version 4.0.x+

// Model: HeavyMuzzleFlash

package com.flansmod.client.model.wolffstarwars; //Path where the model is located

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

/** The blaster muzzle flash at the size of a sniper rifle's shot. */
public class ModelHeavyMuzzleFlash extends ModelMuzzleFlash //Same as Filename
{
	private static final float SIZE = 1.4F;

	@Override
	public void renderFlash(int flashIndex, PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha, float scale)
	{
		super.renderFlash(flashIndex, poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha, scale * SIZE);
	}
}
