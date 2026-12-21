package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CeciliaLayer {
	private CeciliaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.0F, -7.0F, 3.0F, 2.0F, 14.0F)
				.texOffs(0, 16).addBox(-1.0F, -0.7F, -8.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(54, 0).addBox(-1.5F, -1.5F, 5.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 16).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(52, 16).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(56, 16).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(24, 16).addBox(-0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(8, 16).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(44, 0).addBox(-0.5F, 1.0F, -4.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(30, 16).addBox(-2.0F, -1.5F, -2.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(36, 16).addBox(1.0F, -1.5F, -2.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(42, 16).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.9F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(60, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 19).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 19).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, 22.7F, -5.0F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(60, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 19).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 19).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, 22.7F, -5.0F, 0.0F, 0.0F, 0.9599F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(60, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 19).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 19).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, 22.7F, 5.0F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(60, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 19).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 19).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, 22.7F, 5.0F, 0.0F, 0.0F, 0.9599F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
