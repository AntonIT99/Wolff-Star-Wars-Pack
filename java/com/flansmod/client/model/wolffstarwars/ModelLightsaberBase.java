package com.flansmod.client.model.wolffstarwars;

import com.flansmod.client.model.ModelGun;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;

import java.util.ArrayList;
import java.util.List;

/**
 * Shared parts of the lightsabers: hilts are built from tubes and boxes around one upright axis, and the blade from a white-hot core inside a coloured shell.
 * Heights are measured upwards from the grip. The main mod draws the soft light around the blade, extends it and trails it from bladeBase to bladeTip.
 */
@SuppressWarnings("java:S107") // Every part states its texture position, sizes and corners, like the ModelRendererTurbo shapes
public abstract class ModelLightsaberBase extends ModelGun
{
	private static final int TEXTURE_X = 128;
	private static final int TEXTURE_Y = 64;
	/** The hilt's axis lies slightly beside the model origin, where the hand holds it */
	private static final float AXIS_X = -0.5F;
	private static final float BLADE_BASE = 3F;
	private static final float BLADE_TIP = 19.9F;

	private final List<ModelRendererTurbo> hiltParts = new ArrayList<>();
	private final List<ModelRendererTurbo> bladeParts = new ArrayList<>();

	/** Turns the added parts into the model; call it at the end of the constructor. */
	protected void assemble()
	{
		gunModel = hiltParts.toArray(new ModelRendererTurbo[0]);
		toggleModel = bladeParts.toArray(new ModelRendererTurbo[0]);
		bladeBase = new Vector3f(AXIS_X / 16F, BLADE_BASE / 16F, 0F);
		bladeTip = new Vector3f(AXIS_X / 16F, BLADE_TIP / 16F, 0F);
		flipAll();
	}

	/** Round blade with a tapered tip; the arguments are the texture positions of its shell and its core. */
	protected void roundBlade(int shellU, int shellV, int coreU, int coreV)
	{
		shell(shellU, shellV, 4, 1, 8, 18.9F, 3F, 0.6F, 0.66F);
		shell(shellU, shellV, 4, 1, 8, 19.7F, 18.9F, 0.22F, 0.6F);
		core(coreU, coreV, 4, 1, 8, 18.8F, 3F, 0.36F, 0.38F);
		core(coreU, coreV, 4, 1, 8, 19.4F, 18.8F, 0.13F, 0.36F);
	}

	/** Upright tube or cone. The texture holds two circles of the diameter for the ends, and the side below them. */
	protected void tube(int u, int v, int diameter, int side, int segments, float top, float bottom, float topRadius, float bottomRadius)
	{
		hiltParts.add(tubePart(u, v, diameter, side, segments, top, bottom, topRadius, bottomRadius));
	}

	/** Upright box; the drops lower its top edge on either side for slanted shapes. */
	protected void box(int u, int v, int width, int height, int depth, float x0, float x1, float top, float bottom, float z0, float z1, float drop0, float drop1)
	{
		hiltParts.add(boxPart(u, v, width, height, depth, x0, x1, top, bottom, z0, z1, drop0, drop1));
	}

	protected void shell(int u, int v, int diameter, int side, int segments, float top, float bottom, float topRadius, float bottomRadius)
	{
		addShell(tubePart(u, v, diameter, side, segments, top, bottom, topRadius, bottomRadius));
	}

	protected void core(int u, int v, int diameter, int side, int segments, float top, float bottom, float topRadius, float bottomRadius)
	{
		addCore(tubePart(u, v, diameter, side, segments, top, bottom, topRadius, bottomRadius));
	}

	protected void shellBox(int u, int v, int width, int height, int depth, float x0, float x1, float top, float bottom, float z0, float z1, float drop0, float drop1)
	{
		addShell(boxPart(u, v, width, height, depth, x0, x1, top, bottom, z0, z1, drop0, drop1));
	}

	protected void coreBox(int u, int v, int width, int height, int depth, float x0, float x1, float top, float bottom, float z0, float z1, float drop0, float drop1)
	{
		addCore(boxPart(u, v, width, height, depth, x0, x1, top, bottom, z0, z1, drop0, drop1));
	}

	private void addShell(ModelRendererTurbo part)
	{
		part.glowNoDepthWrite = true;
		bladeParts.add(part);
	}

	private void addCore(ModelRendererTurbo part)
	{
		part.glow = true;
		bladeParts.add(part);
	}

	private ModelRendererTurbo tubePart(int u, int v, int diameter, int side, int segments, float top, float bottom, float topRadius, float bottomRadius)
	{
		ModelRendererTurbo part = new ModelRendererTurbo(this, u, v, TEXTURE_X, TEXTURE_Y);
		part.addCylinder(AXIS_X, -top, 0F, 1F, top - bottom, segments, topRadius, bottomRadius, ModelRendererTurbo.MR_TOP, diameter, diameter, side);
		return part;
	}

	private ModelRendererTurbo boxPart(int u, int v, int width, int height, int depth, float x0, float x1, float top, float bottom, float z0, float z1, float drop0, float drop1)
	{
		ModelRendererTurbo part = new ModelRendererTurbo(this, u, v, TEXTURE_X, TEXTURE_Y);
		// The texture size is a whole number of pixels, so the box is made in that size and its corners moved to the real one
		float x = x1 - x0 - width;
		float y = top - bottom - height;
		float z = z1 - z0 - depth;
		part.addShapeBox(AXIS_X + x0, -top, z0, width, height, depth, 0F, 0F, -drop0, 0F, x, -drop1, 0F, x, -drop1, z, 0F, -drop0, z, 0F, y, 0F, x, y, 0F, x, y, z, 0F, y, z);
		return part;
	}
}
