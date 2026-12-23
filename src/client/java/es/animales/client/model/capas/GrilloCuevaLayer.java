package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GrilloCuevaLayer {
	private GrilloCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(17, 0).addBox(-2.0F, -2.6F, -3.75F, 4.0F, 4.5F, 3.0F)
				.texOffs(0, 0).addBox(-2.25F, -3.25F, -1.25F, 4.5F, 5.0F, 4.0F)
				.texOffs(31, 0).addBox(-1.8F, -2.25F, 2.5F, 3.5F, 4.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 18.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.625F, -2.1F, -2.0F, 3.0F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -3.6F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(48, 9).addBox(-0.25F, -0.25F, -5.0F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(-0.75F, -1.5F, -1.9F, -0.5934F, 0.2793F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_antenna_mid", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-0.25F, -0.25F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, 0.384F, 0.2793F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_antenna_tip", CubeListBuilder.create()
				.texOffs(12, 9).addBox(-0.25F, -0.25F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -5.4F, 0.4189F, 0.384F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.25F, -0.25F, -5.0F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.75F, -1.5F, -1.9F, -0.5934F, -0.2793F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("left_antenna_mid", CubeListBuilder.create()
				.texOffs(24, 9).addBox(-0.25F, -0.25F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.9F, 0.384F, -0.2793F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("left_antenna_tip", CubeListBuilder.create()
				.texOffs(36, 9).addBox(-0.25F, -0.25F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -5.4F, 0.4189F, -0.384F, 0.0F));
		PartDefinition p9 = p2.addOrReplaceChild("right_palp", CubeListBuilder.create()
				.texOffs(47, 15).addBox(-0.3F, 0.0F, -0.4F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-0.7F, 1.5F, -1.8F, 0.5585F, 0.1745F, 0.0F));
		PartDefinition p10 = p2.addOrReplaceChild("left_palp", CubeListBuilder.create()
				.texOffs(49, 15).addBox(-0.3F, 0.0F, -0.4F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.7F, 1.5F, -1.8F, 0.5585F, -0.1745F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(11, 15).addBox(-0.375F, -0.4F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, 5.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("right_cercus", CubeListBuilder.create()
				.texOffs(35, 15).addBox(-0.25F, -0.25F, 0.0F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(-0.8F, -0.4F, 0.0F, 0.1745F, -0.3491F, 0.0F));
		PartDefinition p13 = p11.addOrReplaceChild("left_cercus", CubeListBuilder.create()
				.texOffs(41, 15).addBox(-0.25F, -0.25F, 0.0F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.8F, -0.4F, 0.0F, 0.1745F, 0.3491F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.7F, 1.0F, -2.4F, 0.0F, -0.6632F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-3.14F, -0.4F, -0.4F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-6.143F, -0.3F, -0.3F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.7F, 1.0F, -0.5F, 0.0F, 0.1047F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(18, 23).addBox(-3.24F, -0.4F, -0.4F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-6.1918F, -0.3F, -0.3F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.7F, 1.0F, -2.4F, 0.0F, 0.6632F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(26, 23).addBox(0.0F, -0.4F, -0.4F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(14, 25).addBox(-0.2F, -0.3F, -0.3F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.7F, 1.0F, -0.5F, 0.0F, -0.1047F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(34, 23).addBox(0.0F, -0.4F, -0.4F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(28, 25).addBox(-0.2F, -0.3F, -0.3F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.9F, 0.2F, 1.6F, 0.0F, 0.9076F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(19, 15).addBox(-3.2F, -0.95F, -0.6F, 3.0F, 2.0F, 1.0F)
				.texOffs(46, 21).addBox(-7.05F, -0.6F, -0.45F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8029F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-10.3047F, -0.375F, -0.375F, 10.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-6.75F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.9F, 0.2F, 1.6F, 0.0F, -0.9076F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(27, 15).addBox(0.0F, -0.95F, -0.6F, 3.0F, 2.0F, 1.0F)
				.texOffs(0, 23).addBox(3.0F, -0.6F, -0.45F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8029F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(23, 21).addBox(-0.2F, -0.375F, -0.375F, 10.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(6.75F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
