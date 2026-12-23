package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ManulLayer {
	private ManulLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-4.0F, -3.75F, -6.0F, 8.0F, 7.5F, 6.0F)
				.texOffs(0, 0).addBox(-4.25F, -4.0F, 0.0F, 8.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 15).addBox(-1.375F, -1.25F, -0.25F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 6.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-1.375F, -1.25F, -0.25F, 3.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(58, 0).addBox(-3.875F, -3.5F, -4.25F, 8.0F, 6.0F, 5.0F)
				.texOffs(41, 23).addBox(-1.375F, 0.1F, -5.4F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 14.5F, -5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_beard", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.225F, -1.75F, -1.75F, 2.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(-3.9F, 0.2F, -1.8F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p6 = p4.addOrReplaceChild("left_beard", CubeListBuilder.create()
				.texOffs(11, 15).addBox(-0.525F, -1.75F, -1.75F, 2.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(3.9F, 0.2F, -1.8F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(30, 23).addBox(-1.2F, 0.1F, -2.0F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(51, 23).addBox(-0.95F, -1.6F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, -2.4F, -1.4F, 0.0F, 0.0F, -1.0123F));
		PartDefinition p9 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(57, 23).addBox(-0.95F, -1.6F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, -2.4F, -1.4F, 0.0F, 0.0F, 1.0123F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(36, 15).addBox(-1.5F, -1.75F, -1.5F, 3.0F, 3.5F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.4F, 19.0F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(112, 15).addBox(-1.3F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(60, 15).addBox(-1.5F, 0.0F, -2.05F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 15).addBox(-1.5F, -1.75F, -1.5F, 3.0F, 3.5F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.4F, 19.0F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.3F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(73, 15).addBox(-1.5F, 0.0F, -2.05F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(100, 0).addBox(-1.625F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 19.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-1.3F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(86, 15).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(114, 0).addBox(-1.625F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 19.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 23).addBox(-1.3F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(99, 15).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
