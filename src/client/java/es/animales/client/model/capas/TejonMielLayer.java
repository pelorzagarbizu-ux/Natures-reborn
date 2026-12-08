package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TejonMielLayer {
	private TejonMielLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.0F, -6.0F, 7.0F, 6.0F, 12.0F)
				.texOffs(0, 18).addBox(-2.5F, -3.6F, -4.5F, 5.0F, 1.0F, 9.0F)
				.texOffs(0, 36).addBox(-3.0F, -2.0F, -6.6F, 6.0F, 3.0F, 1.0F)
				.texOffs(28, 18).addBox(-2.5F, 2.6F, -4.0F, 5.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(18, 28).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 5.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-2.5F, -2.0F, -4.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(14, 36).addBox(-2.0F, -2.5F, -3.5F, 4.0F, 1.0F, 3.0F)
				.texOffs(48, 36).addBox(-2.9F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(48, 36).addBox(1.9F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(28, 36).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(30, 28).addBox(-2.0F, -2.6F, -4.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 36).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.0F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 36).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(38, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 20.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(46, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(38, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 20.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(46, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(38, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 20.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(46, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(38, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 20.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
