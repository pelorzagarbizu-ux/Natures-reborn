package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class DikDikLayer {
	private DikDikLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -2.4F, -4.25F, 4.0F, 5.0F, 4.5F)
				.texOffs(17, 0).addBox(-2.125F, -2.75F, 0.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 17).addBox(-0.5F, -0.2F, -0.3F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.4F, 4.0F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-1.05F, -4.25F, -1.1F, 2.0F, 5.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 14.75F, -3.4F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-1.75F, -2.6F, -2.9F, 3.5F, 3.5F, 4.0F)
				.texOffs(50, 10).addBox(-0.95F, -0.75F, -4.9F, 2.0F, 2.0F, 2.0F)
				.texOffs(22, 17).addBox(-0.7F, -1.1F, -5.4F, 1.5F, 1.0F, 1.5F)
				.texOffs(56, 17).addBox(-0.6F, -1.2F, -5.6F, 1.0F, 0.5F, 0.5F)
				.texOffs(6, 17).addBox(-0.875F, -3.4F, -1.9F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(14, 17).addBox(-0.7F, 0.0F, -2.0F, 1.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.7F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(52, 17).addBox(-0.3F, -1.75F, -0.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-0.85F, -2.5F, -0.4F, -0.384F, 0.0F, -0.1396F));
		PartDefinition p7 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(54, 17).addBox(-0.3F, -1.75F, -0.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.85F, -2.5F, -0.4F, -0.384F, 0.0F, 0.1396F));
		PartDefinition p8 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(58, 10).addBox(-0.875F, -2.75F, -0.4F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -1.9F, 0.3F, 0.0F, 0.2094F, -0.733F));
		PartDefinition p9 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.875F, -2.75F, -0.4F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -1.9F, 0.3F, 0.0F, -0.2094F, 0.733F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 10).addBox(-0.8F, -1.5F, -1.0F, 1.5F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(-1.15F, 17.5F, -2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 10).addBox(-0.475F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 17).addBox(-0.6F, 0.0F, -0.8F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(27, 10).addBox(-0.8F, -1.5F, -1.0F, 1.5F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(1.15F, 17.5F, -2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 10).addBox(-0.475F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(33, 17).addBox(-0.6F, 0.0F, -0.8F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-0.9F, -1.9F, -1.4F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-1.15F, 17.5F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 10).addBox(-0.475F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-0.6F, 0.0F, -0.8F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(10, 10).addBox(-0.9F, -1.9F, -1.4F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(1.15F, 17.5F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 10).addBox(-0.475F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(43, 17).addBox(-0.6F, 0.0F, -0.8F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
