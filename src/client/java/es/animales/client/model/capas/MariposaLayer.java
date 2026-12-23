package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MariposaLayer {
	private MariposaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(39, 18).addBox(-0.8F, -0.95F, -1.75F, 1.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 21.4F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.8F, -0.8F, -1.3F, 1.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.2F, -1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(48, 18).addBox(-0.15F, -0.15F, -3.0F, 0.5F, 0.5F, 3.0F)
				.texOffs(6, 26).addBox(-0.3F, -0.3F, -3.6F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(-0.4F, -0.7F, -1.0F, -0.733F, 0.4189F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(55, 18).addBox(-0.15F, -0.15F, -3.0F, 0.5F, 0.5F, 3.0F)
				.texOffs(9, 26).addBox(-0.3F, -0.3F, -3.6F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.4F, -0.7F, -1.0F, -0.733F, -0.4189F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("trompa", CubeListBuilder.create()
				.texOffs(12, 26).addBox(-0.15F, 0.0F, -0.2F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -1.2F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(29, 18).addBox(-0.6F, -0.6F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.8F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-8.6F, -0.1F, -6.6F, 8.5F, 0.0F, 9.0F),
			PartPose.offsetAndRotation(-0.5F, -0.8F, -0.4F, 0.0F, 0.0F, 0.6632F));
		PartDefinition p8 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 9).addBox(0.0F, -0.1F, -6.6F, 8.5F, 0.0F, 9.0F),
			PartPose.offsetAndRotation(0.5F, -0.8F, -0.4F, 0.0F, 0.0F, -0.6632F));
		PartDefinition p9 = p1.addOrReplaceChild("right_wing_low", CubeListBuilder.create()
				.texOffs(35, 9).addBox(-6.4F, -0.1F, -1.4F, 6.5F, 0.0F, 8.0F),
			PartPose.offsetAndRotation(-0.5F, -0.6F, 0.2F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p10 = p1.addOrReplaceChild("left_wing_low", CubeListBuilder.create()
				.texOffs(0, 18).addBox(0.0F, -0.1F, -1.4F, 6.5F, 0.0F, 8.0F),
			PartPose.offsetAndRotation(0.5F, -0.6F, 0.2F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.5F, 0.5F, -1.3F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(56, 26).addBox(-1.42F, -0.175F, -0.175F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(14, 26).addBox(-2.7975F, -0.15F, -0.15F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.3F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6406F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.5F, 0.5F, -0.6F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(60, 26).addBox(-1.52F, -0.175F, -0.175F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(21, 26).addBox(-2.8407F, -0.15F, -0.15F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.4F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6406F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.5F, 0.5F, 0.1F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-1.72F, -0.175F, -0.175F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(28, 26).addBox(-2.9273F, -0.15F, -0.15F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6406F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.5F, 0.5F, -1.3F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(4, 29).addBox(0.0F, -0.175F, -0.175F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(35, 26).addBox(-0.2F, -0.15F, -0.15F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.3F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6406F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.5F, 0.5F, -0.6F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(8, 29).addBox(0.0F, -0.175F, -0.175F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(42, 26).addBox(-0.2F, -0.15F, -0.15F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.4F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6406F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.5F, 0.5F, 0.1F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(12, 29).addBox(0.0F, -0.175F, -0.175F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(49, 26).addBox(-0.2F, -0.15F, -0.15F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6406F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
