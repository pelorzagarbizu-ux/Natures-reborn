package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MusaranaCuevaLayer {
	private MusaranaCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 6.0F)
				.texOffs(0, 0).addBox(-2.0F, -2.0F, -3.5F, 4.0F, 4.0F, 7.0F)
				.texOffs(14, 11).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(24, 11).addBox(-1.5F, -1.5F, 1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 18).addBox(-0.5F, -1.5F, -4.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(56, 18).addBox(-0.5F, 1.5F, -1.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(54, 11).addBox(-2.5F, -1.0F, 0.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(54, 11).addBox(1.5F, -1.0F, 0.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(0, 18).addBox(-2.5F, -1.0F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(0, 18).addBox(1.5F, -1.0F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(0, 23).addBox(-0.5F, -2.5F, -1.2F, 1.0F, 1.0F, 2.0F)
				.texOffs(40, 18).addBox(-1.0F, 1.0F, -3.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(30, 23).addBox(-0.5F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(30, 23).addBox(-0.5F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(6, 23).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(12, 23).addBox(-0.5F, -0.5F, 2.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(40, 0).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 11).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(18, 18).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(44, 11).addBox(-0.5F, 0.5F, -5.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(26, 18).addBox(-0.5F, -1.5F, -6.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(34, 23).addBox(-2.0F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.12F))
				.texOffs(34, 23).addBox(1.0F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.12F))
				.texOffs(38, 23).addBox(-0.5F, -0.5F, -7.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(48, 18).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(42, 23).addBox(-1.5F, 0.0F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(42, 23).addBox(0.5F, 0.0F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(0, 11).addBox(-1.5F, -1.5F, -3.5F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(18, 23).addBox(-2.0F, 0.5F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(18, 23).addBox(1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(24, 23).addBox(-3.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(24, 23).addBox(1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(24, 23).addBox(-3.0F, 1.0F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(24, 23).addBox(1.0F, 1.0F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 20.2F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 23).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(58, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 21.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(46, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 23).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(58, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 21.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(46, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 23).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(58, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 21.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(46, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 23).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(58, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 21.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
