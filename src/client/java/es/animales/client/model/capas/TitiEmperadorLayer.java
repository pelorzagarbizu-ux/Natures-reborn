package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TitiEmperadorLayer {
	private TitiEmperadorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.7F, -1.9F, -3.6F, 3.5F, 4.0F, 4.0F)
				.texOffs(15, 0).addBox(-1.875F, -2.0F, 0.0F, 4.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(45, 0).addBox(-0.7F, -0.7F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -1.1F, 3.25F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-0.7F, -0.7F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(13, 8).addBox(-0.75F, -0.75F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-1.875F, -2.75F, -2.75F, 4.0F, 3.5F, 3.5F)
				.texOffs(14, 15).addBox(-0.95F, -0.4F, -3.5F, 2.0F, 1.5F, 1.0F)
				.texOffs(62, 15).addBox(-0.3F, 0.8F, -3.3F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 17.5F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_whisker", CubeListBuilder.create()
				.texOffs(8, 15).addBox(-0.9F, -0.3F, -0.25F, 1.0F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(-0.55F, 0.55F, -3.4F, -0.2094F, 0.0F, 0.6981F));
		PartDefinition p7 = p6.addOrReplaceChild("right_whisker_tip", CubeListBuilder.create()
				.texOffs(44, 15).addBox(-0.375F, 0.0F, -0.2F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-0.6F, 2.6F, 0.0F, 0.0F, 0.0F, 0.8029F));
		PartDefinition p8 = p5.addOrReplaceChild("left_whisker", CubeListBuilder.create()
				.texOffs(11, 15).addBox(-0.3F, -0.3F, -0.25F, 1.0F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.55F, 0.55F, -3.4F, -0.2094F, 0.0F, -0.6981F));
		PartDefinition p9 = p8.addOrReplaceChild("left_whisker_tip", CubeListBuilder.create()
				.texOffs(47, 15).addBox(-0.375F, 0.0F, -0.2F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.6F, 2.6F, 0.0F, 0.0F, 0.0F, -0.8029F));
		PartDefinition p10 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(50, 15).addBox(-0.65F, 0.0F, -0.9F, 1.5F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 15).addBox(-0.85F, -0.9F, -0.3F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, -1.1F, 0.2F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p12 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(59, 15).addBox(-0.25F, -0.9F, -0.3F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, -1.1F, 0.2F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p13 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 8).addBox(-0.65F, -1.1F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(-1.15F, 20.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 8).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 15).addBox(-0.625F, 0.0F, -1.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 8).addBox(-0.65F, -1.1F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(1.15F, 20.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(58, 8).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(26, 15).addBox(-0.625F, 0.0F, -1.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(26, 8).addBox(-0.8F, -1.4F, -1.2F, 1.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-1.3F, 20.25F, 2.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 15).addBox(-0.625F, 0.0F, -1.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(34, 8).addBox(-0.8F, -1.4F, -1.2F, 1.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(1.3F, 20.25F, 2.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(4, 15).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 15).addBox(-0.625F, 0.0F, -1.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
