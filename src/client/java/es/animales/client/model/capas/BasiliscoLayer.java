package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BasiliscoLayer {
	private BasiliscoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.625F, -1.6F, -4.0F, 3.0F, 3.5F, 4.0F)
				.texOffs(43, 0).addBox(-1.7F, -1.6F, 0.0F, 3.5F, 3.5F, 4.0F)
				.texOffs(0, 0).addBox(-0.175F, -5.0F, -3.25F, 0.5F, 3.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 11).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 5.0F)
				.texOffs(15, 0).addBox(-0.175F, -3.75F, 0.25F, 0.5F, 3.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, -0.2F, 3.75F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(28, 11).addBox(-0.7F, -0.7F, -0.25F, 1.5F, 1.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(27, 0).addBox(-0.45F, -0.45F, -0.25F, 1.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 11).addBox(-1.55F, -1.75F, -3.0F, 3.0F, 3.0F, 3.5F)
				.texOffs(28, 25).addBox(-1.0F, -0.6F, -4.75F, 2.0F, 1.5F, 2.0F)
				.texOffs(55, 11).addBox(-0.175F, -4.75F, -1.75F, 0.5F, 3.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 17.25F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(46, 19).addBox(-1.05F, 0.1F, -4.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.6162F, -0.6325F, -0.69F, 2.5F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(-1.4F, 19.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 25).addBox(-1.375F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.175F, -0.0175F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(44, 25).addBox(-1.9F, 0.0F, -1.6075F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.775F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(8, 25).addBox(-0.7362F, -0.6325F, -0.69F, 2.5F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(1.4F, 19.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 25).addBox(0.225F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.175F, -0.0175F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 25).addBox(0.0F, 0.0F, -1.6075F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.775F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.9575F, -0.825F, -0.9F, 3.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, 19.25F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 25).addBox(-1.65F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.175F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 19).addBox(-2.35F, 0.0F, -3.325F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.775F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-0.9675F, -0.825F, -0.9F, 3.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(1.4F, 19.25F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 25).addBox(0.15F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.175F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(33, 19).addBox(-0.25F, 0.0F, -3.325F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.775F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
