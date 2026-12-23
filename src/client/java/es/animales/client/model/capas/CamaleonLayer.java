package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CamaleonLayer {
	private CamaleonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(15, 0).addBox(-1.625F, -3.0F, -3.75F, 3.0F, 5.5F, 3.0F)
				.texOffs(0, 0).addBox(-1.875F, -3.9F, -1.25F, 4.0F, 7.0F, 3.5F)
				.texOffs(41, 0).addBox(-1.55F, -3.0F, 1.75F, 3.0F, 5.0F, 2.0F)
				.texOffs(27, 21).addBox(-0.3F, -4.04F, -3.4F, 0.5F, 1.0F, 1.0F)
				.texOffs(30, 21).addBox(-0.3F, -4.32F, -1.95F, 0.5F, 1.0F, 1.0F)
				.texOffs(33, 21).addBox(-0.3F, -4.6F, -0.5F, 0.5F, 1.0F, 1.0F)
				.texOffs(36, 21).addBox(-0.3F, -4.32F, 0.95F, 0.5F, 1.0F, 1.0F)
				.texOffs(39, 21).addBox(-0.3F, -4.04F, 2.4F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-0.875F, -1.0F, -0.25F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 3.5F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(20, 11).addBox(-0.7F, -0.75F, -0.25F, 1.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, -0.9076F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(8, 21).addBox(-0.55F, -0.6F, -0.2F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.3F, -1.117F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_end", CubeListBuilder.create()
				.texOffs(14, 21).addBox(-0.45F, -0.5F, -0.2F, 1.0F, 1.0F, 1.5F)
				.texOffs(19, 21).addBox(-0.4F, -1.1F, 0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 1.8F, -1.3614F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(27, 0).addBox(-1.8F, -2.0F, -3.0F, 3.5F, 4.0F, 3.5F)
				.texOffs(8, 16).addBox(-1.375F, -0.75F, -4.25F, 3.0F, 2.5F, 1.5F)
				.texOffs(10, 11).addBox(-0.875F, -3.6F, -1.75F, 2.0F, 2.0F, 3.0F)
				.texOffs(33, 16).addBox(-0.55F, -4.75F, -0.25F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 14.75F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(17, 16).addBox(-1.0F, -1.1F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.7F, -0.9F, -1.7F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(25, 16).addBox(-1.0F, -1.1F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.7F, -0.9F, -1.7F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p6.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(51, 0).addBox(-1.3F, 0.0F, -3.25F, 2.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.6F, -0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p6.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(23, 21).addBox(-0.375F, -0.35F, -1.25F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(29, 11).addBox(-1.1F, -0.75F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.5F, 18.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(53, 11).addBox(-1.15F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(39, 16).addBox(-1.55F, 0.0F, -1.15F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(35, 11).addBox(-0.3F, -0.75F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.5F, 18.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(57, 11).addBox(0.05F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 16).addBox(-0.35F, 0.0F, -1.15F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(41, 11).addBox(-1.1F, -0.75F, -0.75F, 1.5F, 3.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.5F, 18.25F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.15F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 16).addBox(-1.55F, 0.0F, -1.15F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(47, 11).addBox(-0.3F, -0.75F, -0.75F, 1.5F, 3.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.5F, 18.25F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(4, 16).addBox(0.05F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.35F, 0.0F, -1.15F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
