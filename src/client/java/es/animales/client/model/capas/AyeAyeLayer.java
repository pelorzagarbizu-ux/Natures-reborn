package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AyeAyeLayer {
	private AyeAyeLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.3F, -2.6F, -4.75F, 4.5F, 5.0F, 5.0F)
				.texOffs(0, 0).addBox(-2.625F, -3.0F, 0.0F, 5.0F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(17, 11).addBox(-1.375F, -1.4F, -0.25F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 4.25F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.7F, -1.75F, -0.25F, 3.5F, 3.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(33, 11).addBox(-1.55F, -1.6F, -0.25F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.75F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(39, 0).addBox(-2.5F, -3.1F, -3.25F, 5.0F, 4.5F, 4.0F)
				.texOffs(48, 28).addBox(-1.2F, -0.7F, -4.9F, 2.5F, 2.0F, 2.0F)
				.texOffs(37, 33).addBox(-0.5F, 1.2F, -4.95F, 1.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(51, 20).addBox(-2.0F, -3.75F, -0.4F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.1F, -2.2F, -0.4F, 0.0F, 0.1047F, -0.6283F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.0F, -3.75F, -0.4F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.1F, -2.2F, -0.4F, 0.0F, -0.1047F, 0.6283F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-0.875F, 0.1F, -2.0F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(11, 20).addBox(-0.875F, -1.6F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-1.6F, 18.0F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(27, 20).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 28).addBox(-0.875F, 0.0F, -1.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("right_finger", CubeListBuilder.create()
				.texOffs(9, 33).addBox(-0.25F, 0.0F, -2.6F, 0.5F, 0.5F, 2.5F)
				.texOffs(21, 33).addBox(-0.8F, 0.1F, -1.5F, 0.5F, 0.5F, 1.5F)
				.texOffs(25, 33).addBox(0.55F, 0.1F, -1.5F, 0.5F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.35F, -1.55F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(19, 20).addBox(-0.875F, -1.6F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(1.6F, 18.0F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(33, 20).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 28).addBox(-0.875F, 0.0F, -1.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("left_finger", CubeListBuilder.create()
				.texOffs(15, 33).addBox(-0.05F, 0.0F, -2.6F, 0.5F, 0.5F, 2.5F)
				.texOffs(29, 33).addBox(-0.8F, 0.1F, -1.5F, 0.5F, 0.5F, 1.5F)
				.texOffs(33, 33).addBox(0.55F, 0.1F, -1.5F, 0.5F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.35F, -1.55F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(49, 11).addBox(-1.1F, -1.75F, -1.6F, 2.0F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(-1.75F, 17.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(39, 20).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 28).addBox(-0.875F, -0.1F, -1.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-1.1F, -1.75F, -1.6F, 2.0F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(1.75F, 17.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(45, 20).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 28).addBox(-0.875F, -0.1F, -1.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
