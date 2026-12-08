package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MarmotaLayer {
	private MarmotaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -4.5F, 6.0F, 6.0F, 9.0F)
				.texOffs(0, 15).addBox(-2.0F, -3.6F, -3.0F, 4.0F, 1.0F, 6.0F)
				.texOffs(0, 22).addBox(-2.5F, -2.0F, -5.1F, 5.0F, 3.0F, 1.0F)
				.texOffs(20, 15).addBox(-2.0F, 2.6F, -2.5F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(38, 15).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 4.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-2.5F, -2.0F, -4.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(50, 15).addBox(-2.0F, -2.5F, -3.5F, 4.0F, 1.0F, 3.0F)
				.texOffs(40, 22).addBox(-2.9F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(40, 22).addBox(1.9F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(12, 22).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(50, 22).addBox(-0.5F, 2.0F, -6.1F, 1.0F, 1.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(46, 22).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.0F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(46, 22).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(32, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(22, 22).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 21.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(32, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(22, 22).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 21.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(32, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(22, 22).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 21.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(32, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(22, 22).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 21.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
