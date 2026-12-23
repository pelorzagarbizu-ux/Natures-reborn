package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BueyAlmizcleroLayer {
	private BueyAlmizcleroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(69, 0).addBox(-6.5F, -7.5F, -10.0F, 13.0F, 13.0F, 11.0F)
				.texOffs(0, 29).addBox(-6.125F, -6.0F, 0.5F, 12.0F, 11.5F, 11.0F, new CubeDeformation(0.03F))
				.texOffs(38, 52).addBox(-4.25F, -8.75F, -8.0F, 8.5F, 2.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("falda", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.8F, 0.0F, -9.75F, 13.5F, 7.5F, 21.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(51, 72).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 11.25F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 29).addBox(-3.875F, -4.25F, -5.5F, 8.0F, 8.0F, 7.0F)
				.texOffs(70, 52).addBox(-2.75F, -0.25F, -9.5F, 5.5F, 4.5F, 5.0F)
				.texOffs(63, 63).addBox(-4.375F, -5.6F, -5.25F, 9.0F, 2.5F, 4.0F)
				.texOffs(46, 63).addBox(-2.5F, 3.0F, -3.5F, 5.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 8.5F, -10.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(89, 63).addBox(-2.125F, 0.0F, -5.0F, 4.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(28, 63).addBox(-1.0F, -0.4F, -1.25F, 2.0F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(-3.9F, -4.4F, -2.6F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_mid", CubeListBuilder.create()
				.texOffs(57, 72).addBox(-0.75F, -0.4F, -0.9F, 1.5F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.2F, 0.0F, -0.5236F, 0.0F, 0.384F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(81, 72).addBox(-0.5F, -0.3F, -0.55F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.8F, 0.0F, -0.9076F, 0.0F, 0.3491F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(37, 63).addBox(-1.0F, -0.4F, -1.25F, 2.0F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(3.9F, -4.4F, -2.6F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_mid", CubeListBuilder.create()
				.texOffs(63, 72).addBox(-0.75F, -0.4F, -0.9F, 1.5F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.2F, 0.0F, -0.5236F, 0.0F, -0.384F));
		PartDefinition p11 = p10.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(85, 72).addBox(-0.5F, -0.3F, -0.55F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.8F, 0.0F, -0.9076F, 0.0F, -0.3491F));
		PartDefinition p12 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(69, 72).addBox(-1.0F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.9F, -2.2F, 0.0F, 0.0F, 0.0F, -1.8151F));
		PartDefinition p13 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(75, 72).addBox(-1.0F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.9F, -2.2F, 0.0F, 0.0F, 0.0F, 1.8151F));
		PartDefinition p14 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(76, 29).addBox(-2.25F, -3.0F, -2.25F, 4.5F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(-3.7F, 15.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(91, 52).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(108, 63).addBox(-2.125F, 0.0F, -2.25F, 4.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(95, 29).addBox(-2.25F, -3.0F, -2.25F, 4.5F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(3.7F, 15.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(105, 52).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 72).addBox(-2.125F, 0.0F, -2.25F, 4.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 52).addBox(-2.25F, -3.0F, -2.5F, 4.5F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(-3.5F, 15.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 63).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(17, 72).addBox(-2.125F, 0.0F, -2.25F, 4.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(19, 52).addBox(-2.25F, -3.0F, -2.5F, 4.5F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(3.5F, 15.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 63).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 72).addBox(-2.125F, 0.0F, -2.25F, 4.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
