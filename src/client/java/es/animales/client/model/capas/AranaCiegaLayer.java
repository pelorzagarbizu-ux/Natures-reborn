package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AranaCiegaLayer {
	private AranaCiegaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.375F, -1.75F, -2.25F, 5.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-2.0F, -1.6F, -2.0F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_fang", CubeListBuilder.create()
				.texOffs(46, 10).addBox(-0.75F, -0.6F, -1.1F, 1.5F, 2.5F, 1.5F)
				.texOffs(33, 22).addBox(-0.375F, 1.75F, -0.9F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-0.9F, 0.4F, -1.9F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_fang", CubeListBuilder.create()
				.texOffs(52, 10).addBox(-0.75F, -0.6F, -1.1F, 1.5F, 2.5F, 1.5F)
				.texOffs(37, 22).addBox(-0.375F, 1.75F, -0.9F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.9F, 0.4F, -1.9F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("right_palp", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-0.45F, -0.45F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 0.3F, -1.6F, -0.2443F, 0.3491F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_palp_tip", CubeListBuilder.create()
				.texOffs(22, 10).addBox(-0.4F, -0.4F, -2.5F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.9F, 0.9076F, 0.0F, 0.0F));
		PartDefinition p7 = p2.addOrReplaceChild("left_palp", CubeListBuilder.create()
				.texOffs(30, 10).addBox(-0.45F, -0.45F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 0.3F, -1.6F, -0.2443F, -0.3491F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("left_palp_tip", CubeListBuilder.create()
				.texOffs(38, 10).addBox(-0.4F, -0.4F, -2.5F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.9F, 0.9076F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.625F, -2.6F, 0.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(40, 0).addBox(-2.0F, -2.0F, 4.5F, 4.0F, 4.0F, 2.0F)
				.texOffs(0, 10).addBox(-1.875F, -3.1F, 1.0F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 2.25F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("spinners", CubeListBuilder.create()
				.texOffs(41, 22).addBox(-0.9F, -0.3F, 0.0F, 0.5F, 0.5F, 1.0F)
				.texOffs(44, 22).addBox(0.3F, -0.3F, 0.0F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, 6.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 0.2F, -1.6F, 0.0F, -0.9076F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(26, 20).addBox(-5.05F, -0.475F, -0.475F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8378F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-9.3919F, -0.375F, -0.375F, 9.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.75F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9897F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 0.2F, -0.45F, 0.0F, -0.2793F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(50, 20).addBox(-4.55F, -0.475F, -0.475F, 4.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8378F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(42, 16).addBox(-8.9852F, -0.375F, -0.375F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.25F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9897F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 0.2F, 0.7F, 0.0F, 0.3142F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-4.55F, -0.475F, -0.475F, 4.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8378F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-8.9852F, -0.375F, -0.375F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.25F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9897F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 0.2F, 1.85F, 0.0F, 0.9076F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-5.3F, -0.475F, -0.475F, 5.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8378F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-9.5953F, -0.375F, -0.375F, 10.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9897F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 0.2F, -1.6F, 0.0F, 0.9076F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(38, 20).addBox(0.0F, -0.475F, -0.475F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8378F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(21, 16).addBox(-0.2F, -0.375F, -0.375F, 9.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.75F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9897F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 0.2F, -0.45F, 0.0F, 0.2793F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(11, 22).addBox(0.0F, -0.475F, -0.475F, 4.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8378F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(20, 18).addBox(-0.2F, -0.375F, -0.375F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.25F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9897F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 0.2F, 0.7F, 0.0F, -0.3142F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(22, 22).addBox(0.0F, -0.475F, -0.475F, 4.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8378F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(40, 18).addBox(-0.2F, -0.375F, -0.375F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.25F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9897F));
		PartDefinition p32 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 0.2F, 1.85F, 0.0F, -0.9076F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(13, 20).addBox(0.0F, -0.475F, -0.475F, 5.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8378F));
		PartDefinition p34 = p33.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(22, 14).addBox(-0.2F, -0.375F, -0.375F, 10.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9897F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
