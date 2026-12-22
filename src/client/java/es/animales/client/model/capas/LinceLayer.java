package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LinceLayer {
	private LinceLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -8.0F, 7.0F, 8.0F, 6.0F)
				.texOffs(52, 0).addBox(-3.3F, -3.7F, -2.0F, 7.0F, 7.0F, 4.0F)
				.texOffs(26, 0).addBox(-3.5F, -4.3F, 2.0F, 7.0F, 8.0F, 6.0F)
				.texOffs(30, 14).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 4.0F, 4.0F)
				.texOffs(30, 23).addBox(-2.5F, -5.0F, -8.0F, 5.0F, 1.0F, 4.0F)
				.texOffs(0, 14).addBox(-3.0F, -5.5F, -10.0F, 6.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(82, 23).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 7.5F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(14, 30).addBox(-1.1F, -1.1F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(92, 0).addBox(-3.5F, -4.0F, -4.5F, 7.0F, 5.0F, 5.0F)
				.texOffs(86, 14).addBox(-4.0F, 1.0F, -4.5F, 8.0F, 2.0F, 5.0F)
				.texOffs(108, 23).addBox(-2.5F, -0.2F, -6.5F, 5.0F, 2.0F, 2.0F)
				.texOffs(24, 30).addBox(-1.5F, -1.0F, -5.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 23).addBox(-2.5F, -4.5F, -4.0F, 5.0F, 1.0F, 4.0F)
				.texOffs(92, 23).addBox(-3.9F, -1.5F, -3.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(92, 23).addBox(2.9F, -1.5F, -3.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 23).addBox(-4.5F, -3.0F, -1.5F, 9.0F, 5.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(22, 23).addBox(-4.9F, -2.0F, -3.5F, 2.0F, 4.0F, 2.0F)
				.texOffs(22, 23).addBox(2.9F, -2.0F, -3.5F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_beard", CubeListBuilder.create()
				.texOffs(78, 14).addBox(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-4.4F, 1.5F, -2.0F, 0.0F, 0.0F, 0.1047F));
		PartDefinition p7 = p4.addOrReplaceChild("left_beard", CubeListBuilder.create()
				.texOffs(78, 14).addBox(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(4.4F, 1.5F, -2.0F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p8 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(100, 23).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -4.0F, -1.8F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p9 = p8.addOrReplaceChild("right_tuft", CubeListBuilder.create()
				.texOffs(22, 30).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(100, 23).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -4.0F, -1.8F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p11 = p10.addOrReplaceChild("left_tuft", CubeListBuilder.create()
				.texOffs(22, 30).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(50, 14).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(18, 14).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(66, 23).addBox(-2.0F, 9.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(-2.2F, 13.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(50, 14).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(18, 14).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(66, 23).addBox(-2.0F, 9.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(2.2F, 13.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 6.0F, 5.0F)
				.texOffs(66, 14).addBox(-1.5F, 6.0F, -1.0F, 3.0F, 5.0F, 3.0F)
				.texOffs(66, 23).addBox(-2.0F, 11.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(-2.3F, 12.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 6.0F, 5.0F)
				.texOffs(66, 14).addBox(-1.5F, 6.0F, -1.0F, 3.0F, 5.0F, 3.0F)
				.texOffs(66, 23).addBox(-2.0F, 11.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(2.3F, 12.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
