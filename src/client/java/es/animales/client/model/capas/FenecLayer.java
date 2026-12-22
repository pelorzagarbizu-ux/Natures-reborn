package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FenecLayer {
	private FenecLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(0, 11).addBox(-2.5F, -2.3F, 2.0F, 5.0F, 5.0F, 2.0F)
				.texOffs(30, 18).addBox(-2.0F, 1.0F, -4.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(38, 11).addBox(-3.0F, -1.0F, 1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(38, 11).addBox(1.0F, -1.0F, 1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 11).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 4.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(26, 11).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-3.0F, -3.5F, -3.5F, 6.0F, 5.0F, 4.0F)
				.texOffs(0, 18).addBox(-3.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(0, 18).addBox(2.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(52, 18).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 2.0F)
				.texOffs(8, 24).addBox(-1.0F, -0.2F, -5.8F, 2.0F, 1.0F, 1.0F)
				.texOffs(20, 18).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 14.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-2.5F, -7.0F, -0.5F, 5.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(-2.3F, -3.4F, -1.0F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-2.5F, -7.0F, -0.5F, 5.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(2.3F, -3.4F, -1.0F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(48, 11).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(44, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 18).addBox(-1.3F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 11).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(44, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 18).addBox(-1.3F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 11).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(44, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 18).addBox(-1.3F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-1.8F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 11).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(44, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 18).addBox(-1.3F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(1.8F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
