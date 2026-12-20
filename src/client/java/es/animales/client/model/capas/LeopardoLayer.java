package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoLayer {
	private LeopardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.5F, -6.0F, 5.0F, 5.0F, 12.0F)
				.texOffs(34, 0).addBox(-3.0F, -3.0F, -6.5F, 6.0F, 6.0F, 4.0F)
				.texOffs(30, 26).addBox(-2.5F, -3.0F, -2.5F, 5.0F, 1.0F, 5.0F)
				.texOffs(48, 17).addBox(-2.5F, -2.5F, 3.5F, 5.0F, 5.0F, 3.0F)
				.texOffs(16, 26).addBox(-2.0F, -3.0F, -9.0F, 4.0F, 5.0F, 3.0F)
				.texOffs(28, 17).addBox(-1.5F, 2.5F, -3.0F, 3.0F, 1.0F, 7.0F)
				.texOffs(18, 17).addBox(-3.5F, -2.0F, 2.5F, 1.0F, 5.0F, 4.0F)
				.texOffs(18, 17).addBox(2.5F, -2.0F, 2.5F, 1.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 6.0F)
				.texOffs(50, 26).addBox(-1.0F, -2.0F, 6.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(34, 34).addBox(-1.0F, -3.0F, 10.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(54, 34).addBox(-1.0F, -3.5F, 13.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(44, 34).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(22, 40).addBox(-1.0F, 1.7F, -5.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(54, 40).addBox(-0.5F, -0.5F, -6.6F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 40).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 1.0F, 2.0F)
				.texOffs(12, 34).addBox(-3.5F, -0.5F, -3.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(12, 34).addBox(2.5F, -0.5F, -3.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(58, 40).addBox(-0.5F, 1.2F, -6.1F, 1.0F, 1.0F, 1.0F)
				.texOffs(42, 40).addBox(-4.5F, 0.3F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(42, 40).addBox(2.5F, 0.3F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(42, 40).addBox(-4.5F, 1.2F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(42, 40).addBox(2.5F, 1.2F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(30, 40).addBox(-3.0F, -4.0F, -1.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(36, 40).addBox(1.0F, -4.0F, -1.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 40).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 34).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(0, 44).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 40).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 34).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(0, 44).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 40).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 34).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(0, 44).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(48, 40).addBox(-1.0F, 2.0F, 1.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 40).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 34).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(0, 44).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 44).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(48, 40).addBox(-1.0F, 2.0F, 1.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
