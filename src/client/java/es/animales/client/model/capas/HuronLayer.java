package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class HuronLayer {
	private HuronLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.875F, -1.9F, -6.0F, 4.0F, 4.0F, 4.5F)
				.texOffs(34, 0).addBox(-2.0F, -2.1F, -1.75F, 4.0F, 4.0F, 4.0F)
				.texOffs(17, 0).addBox(-2.2F, -2.35F, 2.0F, 4.5F, 4.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 19.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 9).addBox(-0.95F, -0.9F, -0.25F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 5.75F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(28, 9).addBox(-1.05F, -1.0F, -0.25F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.25F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-2.05F, -2.1F, -3.25F, 4.0F, 3.5F, 4.0F)
				.texOffs(14, 17).addBox(-1.0F, -0.2F, -4.75F, 2.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, -5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(14, 22).addBox(-0.7F, -1.1F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-1.7F, -1.6F, -1.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(19, 22).addBox(-0.7F, -1.1F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(1.7F, -1.6F, -1.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.85F, -1.25F, -0.9F, 1.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(-1.3F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-0.85F, -0.1F, -1.4F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(7, 17).addBox(-0.85F, -1.25F, -0.9F, 1.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(1.3F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 17).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(7, 22).addBox(-0.85F, -0.1F, -1.4F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(40, 9).addBox(-1.0F, -1.6F, -1.4F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-1.45F, 21.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 17).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 17).addBox(-0.85F, -0.1F, -1.45F, 1.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(50, 9).addBox(-1.0F, -1.6F, -1.4F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(1.45F, 21.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 17).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 17).addBox(-0.85F, -0.1F, -1.45F, 1.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
