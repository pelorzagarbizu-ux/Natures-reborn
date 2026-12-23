package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraPolarLayer {
	private ArmaduraPolarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.9F, -9.2F, -4.8F, 10.0F, 9.5F, 10.0F)
				.texOffs(0, 44).addBox(-4.2F, -10.6F, -4.2F, 8.5F, 1.5F, 8.5F)
				.texOffs(44, 72).addBox(-2.6F, -9.4F, -8.6F, 5.0F, 3.0F, 4.0F)
				.texOffs(0, 79).addBox(-1.7F, -9.9F, -7.4F, 3.5F, 1.0F, 3.0F)
				.texOffs(75, 79).addBox(-1.2F, -9.7F, -9.3F, 2.5F, 1.5F, 1.0F)
				.texOffs(62, 72).addBox(-2.4F, -6.6F, -8.4F, 5.0F, 1.0F, 4.0F)
				.texOffs(0, 20).addBox(-5.3F, -0.6F, -5.2F, 10.5F, 2.0F, 10.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("q1", CubeListBuilder.create()
				.texOffs(80, 72).addBox(-1.8F, -1.9F, -0.8F, 3.5F, 3.0F, 1.5F)
				.texOffs(59, 79).addBox(-1.2F, -2.4F, -0.7F, 2.5F, 1.0F, 1.5F)
				.texOffs(82, 79).addBox(-1.0F, -1.4F, -1.05F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-3.6F, -10.2F, -1.6F, 0.0F, 0.25F, -0.3F));
		PartDefinition p4 = p1.addOrReplaceChild("q2", CubeListBuilder.create()
				.texOffs(90, 72).addBox(-1.8F, -1.9F, -0.8F, 3.5F, 3.0F, 1.5F)
				.texOffs(67, 79).addBox(-1.2F, -2.4F, -0.7F, 2.5F, 1.0F, 1.5F)
				.texOffs(87, 79).addBox(-1.0F, -1.4F, -1.05F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(3.6F, -10.2F, -1.6F, 0.0F, -0.25F, 0.3F));
		PartDefinition p5 = p1.addOrReplaceChild("q3", CubeListBuilder.create()
				.texOffs(27, 79).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.5F, 1.0F)
				.texOffs(12, 83).addBox(0.6F, 0.0F, 0.1F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, -6.6F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("q4", CubeListBuilder.create()
				.texOffs(31, 79).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.5F, 1.0F)
				.texOffs(14, 83).addBox(-1.3F, 0.0F, 0.1F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(1.9F, -6.6F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("q5", CubeListBuilder.create()
				.texOffs(0, 83).addBox(-0.55F, -0.7F, -0.3F, 1.0F, 1.5F, 0.5F)
				.texOffs(16, 83).addBox(0.0F, -0.7F, -0.45F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.0F, -8.8F, -5.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("q6", CubeListBuilder.create()
				.texOffs(3, 83).addBox(-0.55F, -0.7F, -0.3F, 1.0F, 1.5F, 0.5F)
				.texOffs(18, 83).addBox(-0.5F, -0.7F, -0.45F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.0F, -8.8F, -5.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("q7", CubeListBuilder.create()
				.texOffs(93, 33).addBox(-0.6F, 0.0F, -2.0F, 1.0F, 6.5F, 4.5F)
				.texOffs(98, 79).addBox(-0.65F, 5.4F, -0.4F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-5.0F, -5.0F, -1.6F, 0.0F, 0.0F, 0.08F));
		PartDefinition p10 = p1.addOrReplaceChild("q8", CubeListBuilder.create()
				.texOffs(104, 33).addBox(-0.6F, 0.0F, -2.0F, 1.0F, 6.5F, 4.5F)
				.texOffs(100, 79).addBox(-0.05F, 5.4F, -0.4F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(5.0F, -5.0F, -1.6F, 0.0F, 0.0F, -0.08F));
		PartDefinition p11 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-4.8F, -0.8F, -3.0F, 9.5F, 12.5F, 6.0F)
				.texOffs(24, 54).addBox(-5.1F, 10.6F, -3.3F, 10.0F, 2.0F, 6.5F)
				.texOffs(13, 79).addBox(-1.3F, 10.3F, -3.9F, 2.5F, 2.5F, 1.0F)
				.texOffs(6, 83).addBox(-0.6F, 10.9F, -4.15F, 1.0F, 1.5F, 0.5F)
				.texOffs(0, 64).addBox(-4.95F, 12.2F, -3.2F, 10.0F, 1.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("q9", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-5.5F, -1.6F, -3.9F, 11.0F, 3.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, 0.12F, 0.0F, 0.0F));
		PartDefinition p13 = p11.addOrReplaceChild("q10", CubeListBuilder.create()
				.texOffs(42, 20).addBox(-0.85F, -6.0F, -0.35F, 1.5F, 12.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.6F, -3.1F, 0.0F, 0.0F, -0.72F));
		PartDefinition p14 = p11.addOrReplaceChild("q11", CubeListBuilder.create()
				.texOffs(46, 20).addBox(-0.85F, -6.0F, -0.35F, 1.5F, 12.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.6F, 3.1F, 0.0F, 0.0F, 0.72F));
		PartDefinition p15 = p11.addOrReplaceChild("q12", CubeListBuilder.create()
				.texOffs(20, 79).addBox(-1.2F, -1.2F, -0.5F, 2.5F, 2.5F, 1.0F)
				.texOffs(9, 83).addBox(-0.6F, -0.6F, -0.75F, 1.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.4F, -3.6F, 0.0F, 0.0F, 0.79F));
		PartDefinition p16 = p11.addOrReplaceChild("q13", CubeListBuilder.create()
				.texOffs(92, 79).addBox(-0.4F, 0.0F, -0.35F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-3.2F, 1.6F, -3.7F, 0.1F, 0.0F, 0.0F));
		PartDefinition p17 = p11.addOrReplaceChild("q14", CubeListBuilder.create()
				.texOffs(95, 79).addBox(-0.4F, 0.0F, -0.35F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(3.2F, 1.6F, -3.7F, 0.1F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(71, 0).addBox(-3.3F, -2.82F, -2.765F, 5.5F, 8.0F, 5.5F)
				.texOffs(84, 44).addBox(-3.45F, 4.98F, -3.065F, 6.0F, 3.5F, 6.0F)
				.texOffs(57, 54).addBox(-3.6F, 8.18F, -3.215F, 6.0F, 2.0F, 6.5F),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("q15", CubeListBuilder.create()
				.texOffs(37, 33).addBox(-3.7F, -1.6F, -3.7F, 6.5F, 3.5F, 7.5F)
				.texOffs(0, 72).addBox(-3.3F, -2.4F, -2.8F, 5.5F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(-0.6F, -2.62F, 0.035F, 0.0F, 0.0F, -0.14F));
		PartDefinition p20 = p18.addOrReplaceChild("q16", CubeListBuilder.create()
				.texOffs(35, 79).addBox(-0.6F, 0.0F, -2.2F, 1.0F, 2.5F, 1.0F)
				.texOffs(39, 79).addBox(-0.6F, 0.0F, -0.4F, 1.0F, 2.5F, 1.0F)
				.texOffs(43, 79).addBox(-0.6F, 0.0F, 1.4F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(-3.4F, 8.98F, 0.035F, 0.0F, 0.0F, 0.12F));
		PartDefinition p21 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(50, 20).addBox(-2.6F, 5.98F, -2.765F, 5.0F, 6.5F, 5.5F)
				.texOffs(33, 64).addBox(-2.7F, 10.78F, -3.065F, 5.5F, 1.5F, 6.0F)
				.texOffs(79, 64).addBox(-2.75F, 7.58F, -2.915F, 5.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("q17", CubeListBuilder.create()
				.texOffs(34, 44).addBox(-3.0F, -1.4F, -3.3F, 6.0F, 3.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 6.18F, 0.035F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p21.addOrReplaceChild("q18", CubeListBuilder.create()
				.texOffs(100, 72).addBox(-2.4F, -0.4F, -1.4F, 5.0F, 2.0F, 2.0F)
				.texOffs(102, 79).addBox(-1.9F, 0.4F, -2.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(106, 79).addBox(-0.4F, 0.4F, -2.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(110, 79).addBox(1.1F, 0.4F, -2.3F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 10.38F, -2.965F, 0.1F, 0.0F, 0.0F));
		PartDefinition p24 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(93, 0).addBox(-2.3F, -2.8F, -2.8F, 5.5F, 8.0F, 5.5F)
				.texOffs(0, 54).addBox(-2.45F, 5.0F, -3.1F, 6.0F, 3.5F, 6.0F)
				.texOffs(82, 54).addBox(-2.6F, 8.2F, -3.25F, 6.0F, 2.0F, 6.5F),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("q19", CubeListBuilder.create()
				.texOffs(65, 33).addBox(-2.9F, -1.6F, -3.7F, 6.5F, 3.5F, 7.5F)
				.texOffs(22, 72).addBox(-2.1F, -2.4F, -2.8F, 5.5F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.6F, -2.6F, 0.0F, 0.0F, 0.0F, 0.14F));
		PartDefinition p26 = p24.addOrReplaceChild("q20", CubeListBuilder.create()
				.texOffs(47, 79).addBox(-0.2F, 0.0F, -2.2F, 1.0F, 2.5F, 1.0F)
				.texOffs(51, 79).addBox(-0.2F, 0.0F, -0.4F, 1.0F, 2.5F, 1.0F)
				.texOffs(55, 79).addBox(-0.2F, 0.0F, 1.4F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(3.4F, 9.0F, 0.0F, 0.0F, 0.0F, -0.12F));
		PartDefinition p27 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(71, 20).addBox(-2.6F, 6.0F, -2.8F, 5.0F, 6.5F, 5.5F)
				.texOffs(56, 64).addBox(-2.7F, 10.8F, -3.1F, 5.5F, 1.5F, 6.0F)
				.texOffs(102, 64).addBox(-2.75F, 7.6F, -2.95F, 5.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("q21", CubeListBuilder.create()
				.texOffs(59, 44).addBox(-3.0F, -1.4F, -3.3F, 6.0F, 3.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 6.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = p27.addOrReplaceChild("q22", CubeListBuilder.create()
				.texOffs(114, 72).addBox(-2.4F, -0.4F, -1.4F, 5.0F, 2.0F, 2.0F)
				.texOffs(114, 79).addBox(-1.9F, 0.4F, -2.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(118, 79).addBox(-0.4F, 0.4F, -2.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(122, 79).addBox(1.1F, 0.4F, -2.3F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 10.4F, -3.0F, 0.1F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
