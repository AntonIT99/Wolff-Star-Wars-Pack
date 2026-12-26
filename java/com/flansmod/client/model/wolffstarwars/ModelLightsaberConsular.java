package com.flansmod.client.model.wolffstarwars;

/** Elegant hilt: smooth tube with metal bands and dark inlays. */
public class ModelLightsaberConsular extends ModelLightsaberBase
{
	public ModelLightsaberConsular()
	{
		tube(96, 0, 12, 1, 12, 3.3F, 2.95F, 0.66F, 0.9F);
		tube(72, 0, 12, 1, 12, 2.95F, 2.75F, 0.96F, 0.96F);
		tube(24, 0, 12, 3, 12, 2.75F, 1.95F, 0.86F, 0.58F);
		tube(72, 0, 12, 1, 12, 1.95F, 1.8F, 0.74F, 0.74F);
		tube(0, 0, 12, 6, 12, 1.8F, 0.35F, 0.74F, 0.74F);
		tube(72, 0, 12, 1, 12, 0.35F, 0.15F, 0.86F, 0.86F);
		tube(24, 18, 12, 1, 12, 0.15F, -0.05F, 0.74F, 0.74F);
		tube(72, 0, 12, 1, 12, -0.05F, -0.25F, 0.86F, 0.86F);
		tube(0, 0, 12, 6, 12, -0.25F, -1.7F, 0.74F, 0.74F);
		tube(72, 0, 12, 1, 12, -1.7F, -1.9F, 0.88F, 0.88F);
		tube(48, 0, 12, 2, 12, -1.9F, -2.3F, 0.6F, 0.78F);
		tube(0, 18, 12, 1, 12, -2.3F, -2.65F, 0.86F, 0.86F);
		tube(72, 0, 12, 1, 12, -2.65F, -2.95F, 0.7F, 0.3F);
		box(48, 18, 1, 3, 2, 0.6F, 0.94F, 1.45F, 0.75F, -0.2F, 0.2F, 0F, 0F);
		box(74, 18, 1, 1, 1, 0.94F, 1.06F, 1.28F, 0.96F, -0.12F, 0.12F, 0F, 0F);
		box(70, 18, 1, 1, 1, -0.92F, -0.66F, -1F, -1.35F, -0.16F, 0.16F, 0F, 0F);
		roundBlade(62, 18, 54, 18);
		assemble();
	}
}
