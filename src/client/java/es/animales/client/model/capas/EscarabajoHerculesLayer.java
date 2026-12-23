package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EscarabajoHerculesLayer {
	private EscarabajoHerculesLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.875F, -1.6F, -1.6F, 6.0F, 3.0F, 7.0F)
				.texOffs(38, 31).addBox(-2.125F, -0.75F, 5.0F, 4.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(21, 26).addBox(-1.5F, -1.4F, -2.0F, 3.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.4F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("horn", CubeListBuilder.create()
				.texOffs(14, 31).addBox(-0.6F, -0.6F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, -1.75F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("horn_tip", CubeListBuilder.create()
				.texOffs(31, 26).addBox(-0.425F, -0.45F, -3.4F, 1.0F, 1.0F, 3.5F)
				.texOffs(0, 37).addBox(-0.25F, -1.1F, -1.6F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, -0.733F, 0.0F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(41, 35).addBox(-0.2F, -0.2F, -1.5F, 0.5F, 0.5F, 1.5F)
				.texOffs(45, 35).addBox(-0.4F, -0.4F, -2.1F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, 0.3F, -1.6F, 0.1745F, 0.8727F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(49, 35).addBox(-0.2F, -0.2F, -1.5F, 0.5F, 0.5F, 1.5F)
				.texOffs(53, 35).addBox(-0.4F, -0.4F, -2.1F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, 0.3F, -1.6F, 0.1745F, -0.8727F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("thorax", CubeListBuilder.create()
				.texOffs(21, 10).addBox(-3.05F, -2.1F, -3.25F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 31).addBox(-2.0F, -2.6F, -2.75F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("thorax_horn", CubeListBuilder.create()
				.texOffs(15, 20).addBox(-0.875F, -0.9F, -3.4F, 2.0F, 2.0F, 3.5F)
				.texOffs(22, 31).addBox(-0.55F, 0.6F, -3.2F, 1.0F, 0.5F, 3.0F)
				.texOffs(57, 35).addBox(-1.35F, -0.1F, -3.2F, 0.5F, 0.5F, 1.0F)
				.texOffs(60, 35).addBox(0.65F, -0.1F, -3.2F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.9F, -2.6F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("thorax_horn_mid", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-0.625F, -0.75F, -3.2F, 1.0F, 1.5F, 3.5F)
				.texOffs(30, 31).addBox(-0.4F, 0.4F, -3.0F, 1.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.2F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("thorax_horn_tip", CubeListBuilder.create()
				.texOffs(49, 26).addBox(-0.425F, -0.6F, -3.1F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("right_elytron", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-3.4F, -0.2F, 0.0F, 3.5F, 3.0F, 7.0F)
				.texOffs(41, 10).addBox(-2.8F, -0.75F, 0.75F, 2.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-0.2F, -2.6F, -0.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("left_elytron", CubeListBuilder.create()
				.texOffs(0, 10).addBox(0.0F, -0.2F, 0.0F, 3.5F, 3.0F, 7.0F)
				.texOffs(0, 20).addBox(0.2F, -0.75F, 0.75F, 2.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.2F, -2.6F, -0.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(26, 20).addBox(-6.2F, -0.1F, -2.0F, 6.0F, 0.0F, 4.5F),
			PartPose.offsetAndRotation(-0.6F, -1.9F, 0.4F, 0.0F, 1.4312F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 26).addBox(0.0F, -0.1F, -2.0F, 6.0F, 0.0F, 4.5F),
			PartPose.offsetAndRotation(0.6F, -1.9F, 0.4F, 0.0F, -1.4312F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.5F, 0.4F, -2.4F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(9, 35).addBox(-2.88F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p17 = p16.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(50, 37).addBox(-5.0152F, -0.35F, -0.35F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7104F));
		PartDefinition p18 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.5F, 0.4F, -0.3F, 0.0F, 0.1047F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(17, 35).addBox(-3.08F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p20 = p19.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(2, 37).addBox(-5.123F, -0.35F, -0.35F, 5.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.8F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7104F));
		PartDefinition p21 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.5F, 0.4F, 1.8F, 0.0F, 0.6981F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(48, 31).addBox(-3.28F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p23 = p22.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(14, 37).addBox(-5.2309F, -0.35F, -0.35F, 5.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7104F));
		PartDefinition p24 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.5F, 0.4F, -2.4F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(25, 35).addBox(0.0F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-0.2F, -0.35F, -0.35F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7104F));
		PartDefinition p27 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.5F, 0.4F, -0.3F, 0.0F, -0.1047F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(33, 35).addBox(0.0F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p29 = p28.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(26, 37).addBox(-0.2F, -0.35F, -0.35F, 5.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.8F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7104F));
		PartDefinition p30 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.5F, 0.4F, 1.8F, 0.0F, -0.6981F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(0, 35).addBox(0.0F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p32 = p31.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(38, 37).addBox(-0.2F, -0.35F, -0.35F, 5.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7104F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
