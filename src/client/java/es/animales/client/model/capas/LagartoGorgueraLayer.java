package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LagartoGorgueraLayer {
	private LagartoGorgueraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.875F, -1.6F, -4.0F, 4.0F, 3.5F, 4.0F)
				.texOffs(44, 0).addBox(-2.0F, -1.75F, 0.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(17, 10).addBox(-1.125F, -1.1F, -0.25F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, 3.75F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(45, 10).addBox(-0.75F, -0.75F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(31, 10).addBox(-1.75F, -1.6F, -3.1F, 3.5F, 3.0F, 3.5F)
				.texOffs(32, 24).addBox(-1.125F, -0.6F, -4.75F, 2.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.75F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(33, 17).addBox(-1.2F, 0.1F, -4.0F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("left_frill", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, -4.5F, -0.15F, 6.5F, 9.0F, 0.5F),
			PartPose.offsetAndRotation(1.2F, 0.0F, 0.3F, 0.0F, -1.2217F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("right_frill", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-6.5F, -4.5F, -0.15F, 6.5F, 9.0F, 0.5F),
			PartPose.offsetAndRotation(-1.2F, 0.0F, 0.3F, 0.0F, 1.2217F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("frill_low", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-4.0F, 0.0F, -0.15F, 8.0F, 6.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.2F, 1.0821F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 17).addBox(-1.6837F, -0.6875F, -0.75F, 2.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.6F, 19.5F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 24).addBox(-1.425F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.05F, -0.0625F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(48, 24).addBox(-1.9F, 0.0F, -1.5125F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(54, 17).addBox(-0.8037F, -0.6875F, -0.75F, 2.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.6F, 19.5F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 24).addBox(0.175F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.05F, -0.0625F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(56, 24).addBox(0.0F, 0.0F, -1.5125F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(13, 17).addBox(-1.9575F, -0.825F, -0.9F, 3.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(-1.6F, 19.5F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.65F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.05F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(12, 24).addBox(-2.1F, 0.0F, -2.325F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(23, 17).addBox(-0.9675F, -0.825F, -0.9F, 3.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(1.6F, 19.5F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 24).addBox(0.15F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.05F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 24).addBox(0.0F, 0.0F, -2.325F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
