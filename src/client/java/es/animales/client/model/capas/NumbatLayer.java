package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NumbatLayer {
	private NumbatLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -2.0F, -3.5F, 3.0F, 4.0F, 7.0F)
				.texOffs(20, 0).addBox(-1.0F, 0.5F, -2.5F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 3.5F, 1.309F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(12, 11).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(42, 11).addBox(-2.5F, -0.5F, -2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(42, 11).addBox(1.5F, -0.5F, -2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(34, 11).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.09F))
				.texOffs(14, 17).addBox(-0.5F, -0.3F, -5.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.12F))
				.texOffs(48, 11).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 11).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-0.7F, -1.5F, -1.0F, 0.0F, 0.0F, -0.0873F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 11).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.7F, -1.5F, -1.0F, 0.0F, 0.0F, 0.0873F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(24, 11).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(6, 17).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 17).addBox(-0.5F, 2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 17).addBox(-0.5F, 4.0F, -1.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-1.3F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(6, 17).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 17).addBox(-0.5F, 2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 17).addBox(-0.5F, 4.0F, -1.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(1.3F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(6, 17).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(10, 17).addBox(-0.5F, 2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 17).addBox(-0.5F, 4.0F, -1.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-1.3F, 19.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(6, 17).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(10, 17).addBox(-0.5F, 2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 17).addBox(-0.5F, 4.0F, -1.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(1.3F, 19.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
