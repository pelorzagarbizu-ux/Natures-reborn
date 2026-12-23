package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GlotonLayer {
	private GlotonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -3.75F, -7.5F, 8.0F, 7.5F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(32, 0).addBox(-4.25F, -4.25F, 0.0F, 8.5F, 8.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(18, 16).addBox(-1.625F, -1.5F, -0.25F, 3.0F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 7.25F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.875F, -1.75F, -0.25F, 4.0F, 3.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-3.375F, -3.0F, -4.75F, 7.0F, 6.0F, 5.5F)
				.texOffs(51, 25).addBox(-1.75F, -0.25F, -7.25F, 3.5F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 14.5F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(77, 25).addBox(-0.95F, -1.4F, -0.5F, 2.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -2.5F, -1.4F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(83, 25).addBox(-0.95F, -1.4F, -0.5F, 2.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -2.5F, -1.4F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(64, 25).addBox(-1.45F, 0.3F, -2.9F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.1F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(33, 16).addBox(-1.625F, -2.0F, -1.75F, 3.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-2.7F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(61, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(109, 16).addBox(-1.875F, 0.0F, -3.0F, 4.0F, 1.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(47, 16).addBox(-1.625F, -2.0F, -1.75F, 3.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(2.7F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(73, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.875F, 0.0F, -3.0F, 4.0F, 1.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(89, 0).addBox(-1.75F, -2.5F, -2.25F, 3.5F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(-2.8F, 18.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(85, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(17, 25).addBox(-1.875F, 0.0F, -2.75F, 4.0F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-1.75F, -2.5F, -2.25F, 3.5F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(2.8F, 18.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(97, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 25).addBox(-1.875F, 0.0F, -2.75F, 4.0F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
