package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrixLayer {
	private OrixLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.625F, -4.5F, -7.5F, 7.0F, 9.0F, 8.0F)
				.texOffs(30, 0).addBox(-3.375F, -3.75F, 0.0F, 7.0F, 8.0F, 8.0F)
				.texOffs(108, 17).addBox(-2.25F, -5.4F, -6.5F, 4.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-0.5F, 0.0F, -0.4F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.5F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(100, 17).addBox(-1.0F, -0.25F, -0.9F, 2.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-2.0F, -8.75F, -2.0F, 4.0F, 11.0F, 5.0F)
				.texOffs(44, 17).addBox(-0.5F, -8.5F, 2.25F, 1.0F, 9.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, -6.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(48, 17).addBox(-2.375F, -3.25F, -3.75F, 5.0F, 5.0F, 5.0F)
				.texOffs(84, 17).addBox(-1.625F, -1.4F, -8.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(48, 29).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.1F, -2.0F, 0.6F, 0.0F, 0.1745F, -1.0821F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 29).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.1F, -2.0F, 0.6F, 0.0F, -0.1745F, 1.0821F));
		PartDefinition p8 = p5.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(68, 17).addBox(-0.625F, -8.0F, -0.6F, 1.0F, 8.5F, 1.0F),
			PartPose.offsetAndRotation(-1.1F, -3.0F, -0.6F, -0.6981F, 0.0F, -0.1047F));
		PartDefinition p9 = p8.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(76, 17).addBox(-0.4F, -7.25F, -0.4F, 1.0F, 7.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -7.75F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p10 = p5.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(72, 17).addBox(-0.625F, -8.0F, -0.6F, 1.0F, 8.5F, 1.0F),
			PartPose.offsetAndRotation(1.1F, -3.0F, -0.6F, -0.6981F, 0.0F, 0.1047F));
		PartDefinition p11 = p10.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(80, 17).addBox(-0.4F, -7.25F, -0.4F, 1.0F, 7.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -7.75F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(16, 17).addBox(-1.375F, -4.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.1F, 11.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(110, 0).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 9.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(4, 29).addBox(-1.2F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(30, 17).addBox(-1.375F, -4.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.1F, 11.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(118, 0).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 9.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(15, 29).addBox(-1.2F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(78, 0).addBox(-1.5F, -4.0F, -2.25F, 3.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(-1.9F, 11.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 9.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(26, 29).addBox(-1.2F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(94, 0).addBox(-1.5F, -4.0F, -2.25F, 3.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(1.9F, 11.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 17).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 9.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(37, 29).addBox(-1.2F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
