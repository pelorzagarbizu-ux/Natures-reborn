package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MartaLayer {
	private MartaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.875F, -2.1F, -6.0F, 4.0F, 4.0F, 4.5F)
				.texOffs(49, 0).addBox(-1.75F, -2.0F, -1.75F, 3.5F, 4.0F, 4.0F)
				.texOffs(17, 0).addBox(-2.0F, -2.4F, 2.0F, 4.0F, 4.5F, 4.0F)
				.texOffs(0, 16).addBox(-1.375F, -0.4F, -6.4F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 18.25F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 9).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.25F, 5.5F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-1.25F, -1.25F, -0.25F, 2.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(13, 9).addBox(-1.1F, -1.1F, -0.25F, 2.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-2.0F, -2.4F, -3.1F, 4.0F, 4.0F, 4.0F)
				.texOffs(20, 21).addBox(-1.05F, -0.4F, -4.6F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(9, 16).addBox(-1.55F, -1.4F, 0.3F, 3.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 16.6F, -5.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(44, 21).addBox(-0.8F, 0.1F, -1.75F, 1.5F, 0.5F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(51, 21).addBox(-0.875F, -1.6F, -0.4F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -0.7F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(57, 21).addBox(-0.875F, -1.6F, -0.4F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -0.7F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 16).addBox(-0.875F, -1.3F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.25F, 19.25F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 16).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 21).addBox(-0.875F, -0.15F, -1.35F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(26, 16).addBox(-0.875F, -1.3F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.25F, 19.25F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 16).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(36, 21).addBox(-0.875F, -0.15F, -1.35F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(26, 9).addBox(-0.95F, -1.6F, -1.5F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-1.3F, 19.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 16).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.875F, -0.1F, -1.65F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(36, 9).addBox(-0.95F, -1.6F, -1.5F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(1.3F, 19.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(52, 16).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 21).addBox(-0.875F, -0.1F, -1.65F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
