package com.flansmod.client.model.wolffstarwars;

/** Ancient hilt: four prongs around the emitter and a wrapped grip. */
public class ModelLightsaberSentinel extends ModelLightsaberBase
{
	public ModelLightsaberSentinel()
	{
		tube(0, 22, 12, 1, 12, 2.9F, 2.6F, 0.74F, 0.74F);
		tube(72, 0, 12, 2, 8, 2.6F, 2.1F, 0.9F, 0.9F);
		tube(96, 0, 12, 1, 8, 2.1F, 1.95F, 1F, 1F);
		tube(24, 0, 12, 4, 12, 1.95F, 1F, 0.72F, 0.72F);
		tube(96, 0, 12, 1, 12, 1F, 0.85F, 0.86F, 0.86F);
		tube(0, 0, 12, 10, 12, 0.85F, -1.65F, 0.8F, 0.76F);
		tube(96, 0, 12, 1, 12, -1.65F, -1.8F, 0.88F, 0.88F);
		tube(72, 0, 12, 2, 8, -1.8F, -2.3F, 0.8F, 0.9F);
		tube(96, 0, 12, 1, 8, -2.3F, -2.45F, 1F, 1F);
		tube(48, 0, 12, 2, 8, -2.45F, -2.95F, 0.84F, 0.46F);
		box(44, 22, 2, 3, 2, 0.55F, 0.98F, 1.8F, 1.12F, -0.28F, 0.28F, 0F, 0F);
		box(60, 22, 1, 1, 1, 0.98F, 1.1F, 1.68F, 1.44F, -0.13F, 0.13F, 0F, 0F);
		box(64, 22, 1, 1, 1, 0.98F, 1.06F, 1.34F, 1.2F, -0.13F, 0.13F, 0F, 0F);
		box(24, 22, 1, 6, 2, 0.66F, 0.96F, 3.6F, 2.1F, -0.2F, 0.2F, 0F, 0F);
		box(24, 22, 1, 6, 2, -0.96F, -0.66F, 3.6F, 2.1F, -0.2F, 0.2F, 0F, 0F);
		box(30, 22, 2, 6, 1, -0.2F, 0.2F, 3.6F, 2.1F, 0.66F, 0.96F, 0F, 0F);
		box(30, 22, 2, 6, 1, -0.2F, 0.2F, 3.6F, 2.1F, -0.96F, -0.66F, 0F, 0F);
		roundBlade(52, 22, 36, 22);
		assemble();
	}
}
