package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AvestruzLayer {
	private AvestruzLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 8.0F, 10.0F)
				.texOffs(16, 18).addBox(-3.5F, -3.0F, -7.0F, 7.0F, 6.0F, 3.0F)
				.texOffs(36, 18).addBox(-3.5F, -3.5F, 5.0F, 7.0F, 6.0F, 3.0F)
				.texOffs(84, 0).addBox(-3.5F, -5.0F, -4.0F, 7.0F, 1.0F, 9.0F)
				.texOffs(12, 28).addBox(-2.0F, 4.0F, -6.0F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F)
				.texOffs(56, 0).addBox(-1.0F, 5.0F, 0.0F, 0.0F, 4.0F, 10.0F),
			PartPose.offsetAndRotation(-4.0F, -3.0F, -4.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(36, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F)
				.texOffs(56, 0).addBox(1.0F, 5.0F, 0.0F, 0.0F, 4.0F, 10.0F),
			PartPose.offsetAndRotation(4.0F, -3.0F, -4.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(56, 18).addBox(-3.0F, -2.0F, 0.0F, 6.0F, 4.0F, 3.0F)
				.texOffs(104, 18).addBox(-3.5F, -3.0F, 2.0F, 7.0F, 5.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("belly_fluff", CubeListBuilder.create()
				.texOffs(46, 28).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 3.0F, 0.0F)
				.texOffs(46, 28).addBox(-4.0F, 0.0F, 6.0F, 8.0F, 3.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(88, 18).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(76, 0).addBox(-1.0F, -15.0F, -1.0F, 2.0F, 11.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -6.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(74, 18).addBox(-1.5F, -2.5F, -2.5F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -15.0F, 0.0F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(26, 28).addBox(-1.5F, -0.5F, -2.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(38, 28).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(100, 18).addBox(-0.5F, 7.0F, -0.5F, 1.0F, 6.0F, 1.0F)
				.texOffs(0, 28).addBox(-1.0F, 13.0F, -3.5F, 2.0F, 1.0F, 4.0F)
				.texOffs(68, 28).addBox(-1.0F, 13.0F, -4.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(62, 28).addBox(1.0F, 13.0F, -2.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, 10.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(38, 28).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(100, 18).addBox(-0.5F, 7.0F, -0.5F, 1.0F, 6.0F, 1.0F)
				.texOffs(0, 28).addBox(-1.0F, 13.0F, -3.5F, 2.0F, 1.0F, 4.0F)
				.texOffs(68, 28).addBox(-1.0F, 13.0F, -4.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(62, 28).addBox(1.0F, 13.0F, -2.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, 10.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
