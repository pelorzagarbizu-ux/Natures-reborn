package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PulpoLayer {
	private PulpoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-2.75F, 0.4F, -2.9F, 5.5F, 2.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mantle", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -6.5F, -2.75F, 7.0F, 7.0F, 7.0F)
				.texOffs(80, 14).addBox(-2.75F, -7.5F, -1.75F, 5.5F, 1.5F, 5.0F)
				.texOffs(101, 14).addBox(-2.75F, -5.5F, 3.75F, 5.5F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 0.75F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(51, 0).addBox(-3.0F, -2.75F, -2.6F, 6.0F, 4.0F, 5.0F)
				.texOffs(68, 29).addBox(-3.0F, -3.5F, -2.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(76, 29).addBox(1.0F, -3.5F, -2.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.25F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("siphon", CubeListBuilder.create()
				.texOffs(60, 29).addBox(-0.75F, -0.75F, -2.25F, 1.5F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(2.6F, 1.0F, 0.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(73, 0).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.9184F, 2.4F, 2.5173F, -0.5934F, 0.3927F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("armb0", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("armc0", CubeListBuilder.create()
				.texOffs(104, 22).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(89, 0).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(2.2173F, 2.4F, 1.2184F, -0.5934F, 1.1781F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("armb1", CubeListBuilder.create()
				.texOffs(13, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("armc1", CubeListBuilder.create()
				.texOffs(114, 22).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(105, 0).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(2.2173F, 2.4F, -0.6184F, -0.5934F, 1.9635F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("armb2", CubeListBuilder.create()
				.texOffs(26, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("armc2", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.9184F, 2.4F, -1.9173F, -0.5934F, 2.7489F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("armb3", CubeListBuilder.create()
				.texOffs(39, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("armc3", CubeListBuilder.create()
				.texOffs(10, 29).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p17 = p1.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(16, 14).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(-0.9184F, 2.4F, -1.9173F, -0.5934F, 3.5343F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("armb4", CubeListBuilder.create()
				.texOffs(52, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("armc4", CubeListBuilder.create()
				.texOffs(20, 29).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p20 = p1.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(-2.2173F, 2.4F, -0.6184F, -0.5934F, 4.3197F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("armb5", CubeListBuilder.create()
				.texOffs(65, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("armc5", CubeListBuilder.create()
				.texOffs(30, 29).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p23 = p1.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(48, 14).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(-2.2173F, 2.4F, 1.2184F, -0.5934F, 5.1051F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("armb6", CubeListBuilder.create()
				.texOffs(78, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("armc6", CubeListBuilder.create()
				.texOffs(40, 29).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		PartDefinition p26 = p1.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(64, 14).addBox(-1.1F, -1.1F, -0.75F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(-0.9184F, 2.4F, 2.5173F, -0.5934F, 5.8905F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("armb7", CubeListBuilder.create()
				.texOffs(91, 22).addBox(-0.7F, -0.7F, -0.4F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.1F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("armc7", CubeListBuilder.create()
				.texOffs(50, 29).addBox(-0.45F, -0.45F, -0.3F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.384F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
