package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PolillaLunaLayer {
	private PolillaLunaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(84, 15).addBox(-1.25F, -1.3F, -2.25F, 2.5F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 21.4F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(108, 15).addBox(-1.125F, -1.1F, -1.4F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(116, 15).addBox(-0.875F, -0.1F, -3.0F, 2.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(-0.6F, -1.0F, -1.2F, -0.6632F, 0.5934F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-0.875F, -0.1F, -3.0F, 2.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(0.6F, -1.0F, -1.2F, -0.6632F, -0.5934F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(96, 15).addBox(-1.05F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-10.8F, -0.1F, -7.4F, 11.0F, 0.0F, 10.0F),
			PartPose.offsetAndRotation(-0.7F, -0.9F, -0.6F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(42, 15).addBox(0.0F, -0.1F, -7.4F, 11.0F, 0.0F, 10.0F),
			PartPose.offsetAndRotation(0.7F, -0.9F, -0.6F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p8 = p1.addOrReplaceChild("right_wing_low", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-8.0F, -0.1F, -1.6F, 8.0F, 0.0F, 14.5F),
			PartPose.offsetAndRotation(-0.7F, -0.6F, 0.4F, 0.0F, 0.0F, 0.0698F));
		PartDefinition p9 = p1.addOrReplaceChild("left_wing_low", CubeListBuilder.create()
				.texOffs(45, 0).addBox(0.0F, -0.1F, -1.6F, 8.0F, 0.0F, 14.5F),
			PartPose.offsetAndRotation(0.7F, -0.6F, 0.4F, 0.0F, 0.0F, -0.0698F));
		PartDefinition p10 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.8F, 0.8F, -1.5F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(58, 25).addBox(-1.552F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.384F));
		PartDefinition p12 = p11.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(24, 25).addBox(-2.4736F, -0.19F, -0.19F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.4F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6057F));
		PartDefinition p13 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.8F, 0.8F, -0.6F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(62, 25).addBox(-1.652F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.384F));
		PartDefinition p15 = p14.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(30, 25).addBox(-2.5135F, -0.19F, -0.19F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6057F));
		PartDefinition p16 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.8F, 0.8F, 0.3F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-1.852F, -0.225F, -0.225F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.384F));
		PartDefinition p18 = p17.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(10, 25).addBox(-2.5932F, -0.19F, -0.19F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.7F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6057F));
		PartDefinition p19 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.8F, 0.8F, -1.5F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(66, 25).addBox(0.0F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.384F));
		PartDefinition p21 = p20.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(36, 25).addBox(-0.2F, -0.19F, -0.19F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.4F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6057F));
		PartDefinition p22 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.8F, 0.8F, -0.6F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(70, 25).addBox(0.0F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.384F));
		PartDefinition p24 = p23.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(42, 25).addBox(-0.2F, -0.19F, -0.19F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6057F));
		PartDefinition p25 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.8F, 0.8F, 0.3F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(53, 25).addBox(0.0F, -0.225F, -0.225F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.384F));
		PartDefinition p27 = p26.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(17, 25).addBox(-0.2F, -0.19F, -0.19F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.7F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6057F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
