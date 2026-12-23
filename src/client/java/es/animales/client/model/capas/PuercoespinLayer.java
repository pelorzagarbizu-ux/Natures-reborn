package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PuercoespinLayer {
	private PuercoespinLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(27, 0).addBox(-3.125F, -3.0F, -6.0F, 6.0F, 6.5F, 6.5F)
				.texOffs(0, 0).addBox(-3.75F, -4.0F, 0.0F, 7.5F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("quills", CubeListBuilder.create()
				.texOffs(60, 14).addBox(-2.975F, 0.0F, 0.0F, 1.0F, 1.0F, 8.5F)
				.texOffs(52, 0).addBox(-1.575F, -0.4F, 0.5F, 1.0F, 1.0F, 9.5F)
				.texOffs(94, 0).addBox(-0.075F, -0.1F, 0.0F, 1.0F, 1.0F, 9.0F)
				.texOffs(73, 0).addBox(1.325F, -0.5F, 0.4F, 1.0F, 1.0F, 9.5F)
				.texOffs(98, 14).addBox(2.625F, 0.0F, 0.0F, 1.0F, 1.0F, 8.0F)
				.texOffs(79, 14).addBox(-2.275F, 0.9F, 2.4F, 1.0F, 1.0F, 8.5F)
				.texOffs(0, 14).addBox(-0.775F, 0.7F, 2.8F, 1.0F, 1.0F, 9.0F)
				.texOffs(20, 14).addBox(0.625F, 0.9F, 2.4F, 1.0F, 1.0F, 9.0F)
				.texOffs(0, 24).addBox(2.025F, 0.8F, 2.8F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, -2.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("rear_quills", CubeListBuilder.create()
				.texOffs(0, 41).addBox(-3.375F, 0.0F, 0.0F, 1.0F, 1.0F, 6.0F)
				.texOffs(69, 24).addBox(-1.975F, -0.6F, 0.3F, 1.0F, 1.0F, 7.0F)
				.texOffs(18, 24).addBox(-0.375F, -0.9F, 0.2F, 1.0F, 1.0F, 7.5F)
				.texOffs(85, 24).addBox(1.225F, -0.6F, 0.3F, 1.0F, 1.0F, 7.0F)
				.texOffs(14, 41).addBox(2.625F, 0.0F, 0.0F, 1.0F, 1.0F, 6.0F)
				.texOffs(28, 41).addBox(-2.675F, 1.4F, 0.6F, 1.0F, 1.0F, 6.0F)
				.texOffs(16, 33).addBox(-1.175F, 1.0F, 0.8F, 1.0F, 1.0F, 6.5F)
				.texOffs(31, 33).addBox(0.425F, 1.1F, 0.7F, 1.0F, 1.0F, 6.5F)
				.texOffs(42, 41).addBox(1.925F, 1.4F, 0.6F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 3.4F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_quills", CubeListBuilder.create()
				.texOffs(101, 24).addBox(-0.375F, -0.8F, 0.0F, 1.0F, 1.0F, 7.0F)
				.texOffs(35, 24).addBox(-0.575F, 0.5F, 0.5F, 1.0F, 1.0F, 7.5F)
				.texOffs(46, 33).addBox(-0.375F, 1.8F, 0.2F, 1.0F, 1.0F, 6.5F)
				.texOffs(56, 41).addBox(-0.275F, 3.0F, 0.8F, 1.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(-3.2F, -1.4F, -0.75F, 0.1745F, -0.4538F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("left_quills", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-0.375F, -0.8F, 0.0F, 1.0F, 1.0F, 7.0F)
				.texOffs(52, 24).addBox(-0.175F, 0.5F, 0.5F, 1.0F, 1.0F, 7.5F)
				.texOffs(61, 33).addBox(-0.375F, 1.8F, 0.2F, 1.0F, 1.0F, 6.5F)
				.texOffs(69, 41).addBox(-0.475F, 3.0F, 0.8F, 1.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(3.2F, -1.4F, -0.75F, 0.1745F, 0.4538F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 48).addBox(-0.875F, -0.75F, -0.25F, 2.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.75F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-2.5F, -2.75F, -4.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(112, 41).addBox(-1.75F, -0.4F, -5.75F, 3.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.25F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(100, 33).addBox(-1.25F, -0.5F, 0.0F, 2.5F, 1.0F, 5.5F)
				.texOffs(82, 41).addBox(-0.625F, -1.1F, 1.0F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, -2.5F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(83, 48).addBox(-0.5F, -0.9F, -0.4F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -1.0F, -0.75F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p10 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(87, 48).addBox(-0.5F, -0.9F, -0.4F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -1.0F, -0.75F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(94, 41).addBox(-1.125F, -1.5F, -1.25F, 2.0F, 3.5F, 2.5F),
			PartPose.offsetAndRotation(-2.1F, 19.25F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(9, 48).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(63, 48).addBox(-1.125F, 0.0F, -1.8F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.05F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(103, 41).addBox(-1.125F, -1.5F, -1.25F, 2.0F, 3.5F, 2.5F),
			PartPose.offsetAndRotation(2.1F, 19.25F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(17, 48).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(73, 48).addBox(-1.125F, 0.0F, -1.8F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.05F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(76, 33).addBox(-1.3F, -2.0F, -1.6F, 2.5F, 4.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 19.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(25, 48).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 48).addBox(-1.15F, 0.0F, -1.7F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(88, 33).addBox(-1.3F, -2.0F, -1.6F, 2.5F, 4.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 19.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(33, 48).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 48).addBox(-1.15F, 0.0F, -1.7F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
