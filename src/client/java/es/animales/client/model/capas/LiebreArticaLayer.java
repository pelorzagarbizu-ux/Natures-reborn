package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LiebreArticaLayer {
	private LiebreArticaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -3.0F, -4.5F, 5.0F, 6.0F, 9.0F)
				.texOffs(46, 0).addBox(-1.5F, -3.6F, -3.0F, 3.0F, 1.0F, 6.0F)
				.texOffs(30, 22).addBox(-2.0F, -2.0F, -5.1F, 4.0F, 3.0F, 1.0F)
				.texOffs(6, 15).addBox(-1.5F, 2.6F, -2.5F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(12, 22).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.3F)),
			PartPose.offsetAndRotation(0.0F, -2.0F, 4.5F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(30, 15).addBox(-1.5F, -2.5F, -4.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(22, 22).addBox(-2.4F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(22, 22).addBox(1.4F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(50, 22).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.0F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -2.5F, 0.0F, 0.0F, -0.0873F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.0F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -2.5F, 0.0F, 0.0F, 0.0873F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(22, 15).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(40, 22).addBox(-1.0F, 4.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 15).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(40, 22).addBox(-1.0F, 4.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(44, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(22, 15).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(40, 22).addBox(-1.0F, 4.0F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(0, 22).addBox(-1.0F, 3.0F, -4.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 19.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(44, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(22, 15).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(40, 22).addBox(-1.0F, 4.0F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(0, 22).addBox(-1.0F, 3.0F, -4.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 19.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
