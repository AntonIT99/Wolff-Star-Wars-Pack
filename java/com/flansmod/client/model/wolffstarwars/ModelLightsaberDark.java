package com.flansmod.client.model.wolffstarwars;

/** Squared hilt with an angled guard and a flat, pointed black blade. */
public class ModelLightsaberDark extends ModelLightsaberBase
{
	public ModelLightsaberDark()
	{
		box(22, 13, 8, 1, 3, -0.95F, 0.95F, 3.2F, 2.95F, -0.42F, 0.42F, 0F, 0F);
		box(76, 0, 10, 2, 4, -1.1F, 1.35F, 2.95F, 2.35F, -0.52F, 0.52F, 0F, 0.35F);
		box(104, 0, 8, 1, 4, -1F, 0.9F, 2.35F, 2.1F, -0.46F, 0.46F, 0F, 0F);
		box(18, 0, 6, 5, 3, -0.82F, 0.72F, 2.1F, 0.95F, -0.42F, 0.42F, 0F, 0F);
		box(0, 13, 7, 1, 4, -0.95F, 0.85F, 0.95F, 0.72F, -0.5F, 0.5F, 0F, 0F);
		box(0, 0, 6, 10, 3, -0.76F, 0.62F, 0.72F, -1.75F, -0.4F, 0.4F, 0F, 0F);
		box(0, 13, 7, 1, 4, -0.92F, 0.78F, -1.75F, -2F, -0.5F, 0.5F, 0F, 0F);
		box(36, 0, 6, 2, 4, -0.82F, 0.68F, -2F, -2.5F, -0.44F, 0.44F, 0F, 0F);
		box(56, 0, 6, 2, 4, -1F, 0.6F, -2.5F, -2.9F, -0.5F, 0.5F, 0F, 0F);
		box(52, 13, 1, 1, 1, 0.72F, 0.86F, 1.8F, 1.5F, -0.14F, 0.14F, 0F, 0F);
		box(60, 13, 1, 1, 1, 0.72F, 0.8F, 1.32F, 1.14F, -0.14F, 0.14F, 0F, 0F);
		box(44, 13, 3, 2, 1, -0.5F, 0.35F, 1.75F, 1.25F, 0.42F, 0.52F, 0F, 0F);
		box(44, 13, 3, 2, 1, -0.5F, 0.35F, 1.75F, 1.25F, -0.52F, -0.42F, 0F, 0F);
		shellBox(64, 13, 1, 1, 1, -1.02F, 1.02F, 19.9F, 3F, -0.24F, 0.24F, 2.6F, 0F);
		coreBox(56, 13, 1, 1, 1, -0.78F, 0.78F, 19.2F, 3F, -0.13F, 0.13F, 2.2F, 0F);
		assemble();
	}
}
