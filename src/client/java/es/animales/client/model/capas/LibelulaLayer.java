package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LibelulaLayer {
	private LibelulaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.05F, -1.5F, -2.1F, 2.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.875F, -0.7F, -1.4F, 2.0F, 1.5F, 1.5F)
				.texOffs(49, 11).addBox(-1.7F, -1.1F, -1.5F, 1.5F, 2.0F, 1.5F)
				.texOffs(55, 11).addBox(0.1F, -1.1F, -1.5F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.6F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(13, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, -0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(29, 11).addBox(-0.6F, -0.6F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 1.4F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail2", CubeListBuilder.create()
				.texOffs(39, 11).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail3", CubeListBuilder.create()
				.texOffs(7, 16).addBox(-0.6F, -0.6F, 0.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(17, 16).addBox(-0.4F, -0.2F, 2.0F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(11, 0).addBox(-10.5F, -0.1F, -3.0F, 10.5F, 0.0F, 5.0F),
			PartPose.offsetAndRotation(-0.7F, -1.5F, -0.8F, 0.0F, -0.1047F, 0.0698F));
		PartDefinition p8 = p1.addOrReplaceChild("right_wing_low", CubeListBuilder.create()
				.texOffs(31, 6).addBox(-9.5F, -0.1F, -2.0F, 9.5F, 0.0F, 5.0F),
			PartPose.offsetAndRotation(-0.7F, -1.45F, 0.6F, 0.0F, 0.1745F, 0.0349F));
		PartDefinition p9 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 6).addBox(0.0F, -0.1F, -3.0F, 10.5F, 0.0F, 5.0F),
			PartPose.offsetAndRotation(0.7F, -1.5F, -0.8F, 0.0F, 0.1047F, -0.0698F));
		PartDefinition p10 = p1.addOrReplaceChild("left_wing_low", CubeListBuilder.create()
				.texOffs(0, 11).addBox(0.0F, -0.1F, -2.0F, 9.5F, 0.0F, 5.0F),
			PartPose.offsetAndRotation(0.7F, -1.45F, 0.6F, 0.0F, -0.1745F, -0.0349F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.6F, 0.7F, -1.7F, 0.0F, -0.7679F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(18, 19).addBox(-1.82F, -0.2F, -0.2F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(21, 16).addBox(-3.8237F, -0.15F, -0.15F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.7F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6406F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.6F, 0.7F, -1.1F, 0.0F, -0.2443F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(23, 19).addBox(-2.02F, -0.2F, -0.2F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(30, 16).addBox(-3.9182F, -0.15F, -0.15F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6406F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.6F, 0.7F, -0.5F, 0.0F, 0.3491F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(28, 19).addBox(-2.22F, -0.2F, -0.2F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(39, 16).addBox(-4.0128F, -0.15F, -0.15F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.1F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6406F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.6F, 0.7F, -1.7F, 0.0F, 0.7679F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(33, 19).addBox(0.0F, -0.2F, -0.2F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(48, 16).addBox(-0.2F, -0.15F, -0.15F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.7F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6406F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.6F, 0.7F, -1.1F, 0.0F, 0.2443F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(38, 19).addBox(0.0F, -0.2F, -0.2F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.2F, -0.15F, -0.15F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6406F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.6F, 0.7F, -0.5F, 0.0F, -0.3491F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(43, 19).addBox(0.0F, -0.2F, -0.2F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(9, 19).addBox(-0.2F, -0.15F, -0.15F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.1F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6406F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
