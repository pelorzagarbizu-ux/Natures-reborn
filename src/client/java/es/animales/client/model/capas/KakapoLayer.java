package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KakapoLayer {
	private KakapoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-3.0F, -3.0F, -4.5F, 6.0F, 6.5F, 4.0F)
				.texOffs(0, 0).addBox(-3.5F, -3.4F, -1.0F, 7.0F, 7.5F, 5.0F)
				.texOffs(38, 24).addBox(-2.5F, -2.4F, 3.5F, 5.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.4538F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 24).addBox(-2.0F, -0.75F, -0.5F, 4.0F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 5.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-0.9F, 0.0F, 0.0F, 1.0F, 5.0F, 8.0F),
			PartPose.offsetAndRotation(-3.4F, -3.0F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(20, 13).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 4.9F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(42, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 8.0F),
			PartPose.offsetAndRotation(3.4F, -3.0F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(34, 13).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 4.9F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-2.625F, -4.0F, -2.75F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 34).addBox(-2.375F, 0.25F, -2.25F, 5.0F, 2.0F, 4.0F)
				.texOffs(13, 40).addBox(-0.95F, -2.1F, -4.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(41, 40).addBox(-0.7F, -1.1F, -4.5F, 1.5F, 2.0F, 1.0F)
				.texOffs(29, 40).addBox(-2.625F, -1.4F, -3.25F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(35, 40).addBox(0.875F, -1.4F, -3.25F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 12.75F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("lids", CubeListBuilder.create()
				.texOffs(46, 40).addBox(-2.7F, -0.9F, 0.0F, 2.0F, 2.0F, 0.5F)
				.texOffs(51, 40).addBox(0.8F, -0.9F, 0.0F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -2.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(56, 40).addBox(-0.7F, -0.1F, -1.1F, 1.5F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.4F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(18, 34).addBox(-1.25F, -0.5F, -1.375F, 2.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 19.25F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(21, 40).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 34).addBox(-1.375F, 0.0F, -2.15F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.95F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(29, 34).addBox(-1.25F, -0.5F, -1.375F, 2.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 19.25F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(25, 40).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.375F, 0.0F, -2.15F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.95F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
