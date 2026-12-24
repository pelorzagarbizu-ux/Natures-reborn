package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MonoNarigudoLayer {
	private MonoNarigudoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-2.8F, -3.1F, -6.0F, 5.5F, 6.0F, 6.0F)
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -0.25F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 14.9F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(47, 13).addBox(-0.7F, -0.7F, -0.25F, 1.5F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -1.75F, 5.25F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(48, 24).addBox(-0.625F, -0.6F, -0.25F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-0.7F, -0.7F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-2.7F, -3.75F, -3.4F, 5.5F, 6.0F, 5.0F)
				.texOffs(32, 32).addBox(-2.0F, -4.4F, -2.6F, 4.0F, 1.0F, 3.5F)
				.texOffs(13, 32).addBox(-3.0F, 0.75F, -2.4F, 6.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 12.0F, -5.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("nose", CubeListBuilder.create()
				.texOffs(40, 39).addBox(-0.7F, -0.4F, -1.6F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, -3.1F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("nose_tip", CubeListBuilder.create()
				.texOffs(47, 32).addBox(-0.95F, -0.2F, -1.1F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -1.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(47, 39).addBox(-1.3F, 0.0F, -1.1F, 2.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 39).addBox(-0.7F, -0.9F, -0.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -1.0F, -0.6F, 0.0F, 0.4189F, 0.0F));
		PartDefinition p10 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(60, 39).addBox(-0.1F, -0.9F, -0.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -1.0F, -0.6F, 0.0F, -0.4189F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.1F, -1.6F, -1.2F, 2.0F, 5.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.9F, 15.9F, -4.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 24).addBox(-0.85F, -1.0F, -1.0F, 1.5F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-0.95F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(9, 24).addBox(-1.1F, -1.6F, -1.2F, 2.0F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(1.9F, 15.9F, -4.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(41, 24).addBox(-0.85F, -1.0F, -1.0F, 1.5F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 39).addBox(-0.95F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(21, 13).addBox(-1.3F, -2.0F, -1.75F, 2.5F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(-2.1F, 15.9F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 24).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.1F, 0.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 39).addBox(-0.95F, 0.0F, -2.05F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(34, 13).addBox(-1.3F, -2.0F, -1.75F, 2.5F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(2.1F, 15.9F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 24).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.1F, 0.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 39).addBox(-0.95F, 0.0F, -2.05F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
