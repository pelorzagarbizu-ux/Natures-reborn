package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MantisLayer {
	private MantisLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-0.85F, -0.9F, -5.6F, 1.5F, 1.5F, 5.5F)
				.texOffs(46, 10).addBox(-1.0F, -0.9F, -0.4F, 2.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 15.1F, 0.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 22).addBox(-1.25F, -1.6F, -1.6F, 2.5F, 1.5F, 1.5F)
				.texOffs(43, 22).addBox(-0.7F, -0.1F, -1.4F, 1.5F, 1.0F, 1.5F)
				.texOffs(23, 22).addBox(-2.35F, -2.0F, -1.7F, 1.5F, 2.0F, 1.5F)
				.texOffs(29, 22).addBox(0.85F, -2.0F, -1.7F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -1.9F, -5.6F, 0.384F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(55, 10).addBox(-0.125F, -0.12F, -4.5F, 0.0F, 0.0F, 4.5F),
			PartPose.offsetAndRotation(-0.5F, -1.6F, -0.9F, -1.0123F, 0.2793F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.125F, -0.12F, -4.5F, 0.0F, 0.0F, 4.5F),
			PartPose.offsetAndRotation(0.5F, -1.6F, -0.9F, -1.0123F, -0.2793F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(49, 22).addBox(-0.45F, 0.0F, -0.4F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(38, 10).addBox(-0.475F, -0.4F, -0.5F, 1.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(-1.15F, 0.3F, -4.4F, -0.2443F, 0.1745F, 0.1047F));
		PartDefinition p7 = p6.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-0.55F, -0.75F, -4.5F, 1.0F, 1.5F, 5.0F)
				.texOffs(58, 27).addBox(-0.175F, 0.6F, -0.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(60, 27).addBox(-0.175F, 0.6F, -1.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(62, 27).addBox(-0.175F, 0.6F, -2.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(0, 28).addBox(-0.175F, 0.6F, -3.9F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(9, 17).addBox(-0.35F, -0.45F, -3.6F, 0.5F, 1.0F, 4.0F)
				.texOffs(53, 22).addBox(-0.2F, -0.3F, -4.2F, 0.5F, 0.5F, 1.0F)
				.texOffs(2, 28).addBox(-0.15F, -0.75F, -0.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(4, 28).addBox(-0.15F, -0.75F, -1.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(6, 28).addBox(-0.15F, -0.75F, -2.9F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, -4.3F, 2.6529F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(42, 10).addBox(-0.475F, -0.4F, -0.5F, 1.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(1.15F, 0.3F, -4.4F, -0.2443F, -0.1745F, -0.1047F));
		PartDefinition p10 = p9.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(26, 10).addBox(-0.55F, -0.75F, -4.5F, 1.0F, 1.5F, 5.0F)
				.texOffs(8, 28).addBox(-0.175F, 0.6F, -0.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(10, 28).addBox(-0.175F, 0.6F, -1.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(12, 28).addBox(-0.175F, 0.6F, -2.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(14, 28).addBox(-0.175F, 0.6F, -3.9F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-0.35F, -0.45F, -3.6F, 0.5F, 1.0F, 4.0F)
				.texOffs(56, 22).addBox(-0.2F, -0.3F, -4.2F, 0.5F, 0.5F, 1.0F)
				.texOffs(16, 28).addBox(-0.15F, -0.75F, -0.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(18, 28).addBox(-0.15F, -0.75F, -1.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(20, 28).addBox(-0.15F, -0.75F, -2.9F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, -4.3F, 2.6529F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.375F, -0.7F, 0.0F, 3.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 1.6F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("right_elytron", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.425F, -0.3F, 0.0F, 2.0F, 0.5F, 9.0F),
			PartPose.offsetAndRotation(-0.7F, -1.1F, 0.4F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p14 = p1.addOrReplaceChild("left_elytron", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-0.325F, -0.3F, 0.0F, 2.0F, 0.5F, 9.0F),
			PartPose.offsetAndRotation(0.7F, -1.1F, 0.4F, 0.0F, 0.0F, 0.1047F));
		PartDefinition p15 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(27, 17).addBox(-7.5F, -0.1F, -1.8F, 7.5F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(-0.5F, -0.9F, 1.0F, 0.0F, 1.3963F, 0.0F));
		PartDefinition p16 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 22).addBox(0.0F, -0.1F, -1.8F, 7.5F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(0.5F, -0.9F, 1.0F, 0.0F, -1.3963F, 0.0F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.8F, 0.9F, -0.2F, 0.0F, -0.384F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-3.992F, -0.3F, -0.3F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(42, 26).addBox(-9.4412F, -0.24F, -0.24F, 9.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.8F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.8F, 0.9F, 1.4F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(20, 27).addBox(-4.392F, -0.3F, -0.3F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-9.686F, -0.24F, -0.24F, 10.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-4.2F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.8F, 0.9F, -0.2F, 0.0F, 0.384F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(49, 27).addBox(0.0F, -0.3F, -0.3F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-0.2F, -0.24F, -0.24F, 9.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.8F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.8F, 0.9F, 1.4F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(30, 27).addBox(0.0F, -0.3F, -0.3F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(21, 26).addBox(-0.2F, -0.24F, -0.24F, 10.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(4.2F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
