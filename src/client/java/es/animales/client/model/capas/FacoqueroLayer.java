package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FacoqueroLayer {
	private FacoqueroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.375F, -5.0F, -8.0F, 9.0F, 9.5F, 8.5F)
				.texOffs(35, 0).addBox(-4.0F, -4.25F, 0.0F, 8.0F, 8.5F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-0.25F, -3.25F, -4.5F, 0.5F, 3.5F, 7.5F)
				.texOffs(46, 18).addBox(-1.0F, -2.5F, -4.25F, 0.5F, 3.0F, 6.5F)
				.texOffs(60, 18).addBox(0.5F, -2.5F, -4.25F, 0.5F, 3.0F, 6.5F)
				.texOffs(102, 18).addBox(-0.25F, -2.0F, 2.5F, 0.5F, 2.0F, 6.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -4.75F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(51, 29).addBox(-0.375F, 0.0F, -0.35F, 1.0F, 5.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 7.25F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(113, 29).addBox(-0.75F, -0.25F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-3.5F, -4.0F, -5.5F, 7.0F, 7.0F, 6.5F)
				.texOffs(93, 0).addBox(-2.5F, -1.5F, -11.0F, 5.0F, 4.5F, 6.0F)
				.texOffs(55, 29).addBox(-2.875F, -1.75F, -11.75F, 6.0F, 3.5F, 1.0F)
				.texOffs(119, 29).addBox(-4.525F, -1.0F, -4.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 36).addBox(3.275F, -1.0F, -4.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(32, 36).addBox(-3.4F, -1.4F, -8.5F, 1.0F, 1.0F, 1.5F)
				.texOffs(37, 36).addBox(2.4F, -1.4F, -8.5F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 10.5F, -7.0F, 0.384F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(6, 36).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -3.6F, -1.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(12, 36).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -3.6F, -1.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-1.875F, -0.25F, -5.0F, 4.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(69, 29).addBox(-0.625F, -3.25F, -0.6F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, 1.6F, -8.0F, -0.1745F, 0.0F, -1.1519F));
		PartDefinition p10 = p9.addOrReplaceChild("right_tusk_mid", CubeListBuilder.create()
				.texOffs(24, 36).addBox(-0.5F, -2.6F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, 0.0F, 0.0F, 0.8378F));
		PartDefinition p11 = p10.addOrReplaceChild("right_tusk_tip", CubeListBuilder.create()
				.texOffs(42, 36).addBox(-0.35F, -2.0F, -0.35F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.3F, 0.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p12 = p5.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(73, 29).addBox(-0.625F, -3.25F, -0.6F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(2.6F, 1.6F, -8.0F, -0.1745F, 0.0F, 1.1519F));
		PartDefinition p13 = p12.addOrReplaceChild("left_tusk_mid", CubeListBuilder.create()
				.texOffs(28, 36).addBox(-0.5F, -2.6F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, 0.0F, 0.0F, -0.8378F));
		PartDefinition p14 = p13.addOrReplaceChild("left_tusk_tip", CubeListBuilder.create()
				.texOffs(44, 36).addBox(-0.35F, -2.0F, -0.35F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.3F, 0.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p15 = p5.addOrReplaceChild("fringe", CubeListBuilder.create()
				.texOffs(18, 36).addBox(-1.25F, -2.5F, 0.0F, 2.5F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -4.0F, -2.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(74, 18).addBox(-1.5F, -3.0F, -1.75F, 3.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, 16.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(19, 29).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(77, 29).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(88, 18).addBox(-1.5F, -3.0F, -1.75F, 3.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(2.6F, 16.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(27, 29).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(86, 29).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(16, 18).addBox(-1.55F, -3.5F, -2.0F, 3.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(-2.4F, 16.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(35, 29).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(95, 29).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(31, 18).addBox(-1.55F, -3.5F, -2.0F, 3.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(2.4F, 16.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(43, 29).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(104, 29).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
