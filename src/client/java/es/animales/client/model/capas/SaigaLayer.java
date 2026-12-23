package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SaigaLayer {
	private SaigaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.25F, -3.9F, -6.25F, 6.5F, 8.0F, 6.5F)
				.texOffs(26, 0).addBox(-3.125F, -3.6F, 0.0F, 6.0F, 7.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 42).addBox(-0.7F, -0.2F, -0.4F, 1.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.6F, 6.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.95F, -5.25F, -1.75F, 4.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.75F, -5.4F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 15).addBox(-2.3F, -3.1F, -4.0F, 4.5F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -4.6F, -0.4F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(46, 26).addBox(-1.95F, -1.4F, -3.75F, 4.0F, 3.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.4F, -3.6F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("trunk_tip", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-1.8F, -1.6F, -1.75F, 3.5F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.6F, -3.1F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(28, 35).addBox(-1.125F, -0.1F, -2.6F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(12, 35).addBox(-0.575F, -3.6F, -0.55F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.25F, -2.9F, -0.4F, 0.2443F, 0.0F, -0.2094F));
		PartDefinition p9 = p8.addOrReplaceChild("right_horn_mid", CubeListBuilder.create()
				.texOffs(16, 35).addBox(-0.5F, -3.1F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.3491F, 0.0F, 0.2793F));
		PartDefinition p10 = p9.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(35, 42).addBox(-0.375F, -2.1F, -0.35F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, -0.384F, 0.0F, 0.1396F));
		PartDefinition p11 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(20, 35).addBox(-0.575F, -3.6F, -0.55F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.25F, -2.9F, -0.4F, 0.2443F, 0.0F, 0.2094F));
		PartDefinition p12 = p11.addOrReplaceChild("left_horn_mid", CubeListBuilder.create()
				.texOffs(24, 35).addBox(-0.5F, -3.1F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.3491F, 0.0F, -0.2793F));
		PartDefinition p13 = p12.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(39, 42).addBox(-0.375F, -2.1F, -0.35F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, -0.384F, 0.0F, -0.1396F));
		PartDefinition p14 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(18, 42).addBox(-0.875F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.1F, -1.9F, 0.4F, 0.0F, 0.1396F, -1.117F));
		PartDefinition p15 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(24, 42).addBox(-0.875F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.1F, -1.9F, 0.4F, 0.0F, -0.1396F, 1.117F));
		PartDefinition p16 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.2F, -2.6F, -1.5F, 2.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 14.0F, -4.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 26).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 7.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 35).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(11, 26).addBox(-1.2F, -2.6F, -1.5F, 2.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 14.0F, -4.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 26).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 7.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 35).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(35, 15).addBox(-1.3F, -3.0F, -1.9F, 2.5F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-1.75F, 14.0F, 4.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 26).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 7.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.45F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 15).addBox(-1.3F, -3.0F, -1.9F, 2.5F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(1.75F, 14.0F, 4.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 7.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.45F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(9, 42).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
