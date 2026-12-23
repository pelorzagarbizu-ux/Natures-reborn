package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class VaranoRocaLayer {
	private VaranoRocaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.875F, -1.4F, -4.0F, 4.0F, 3.0F, 3.5F)
				.texOffs(0, 0).addBox(-2.25F, -1.7F, -1.0F, 4.5F, 3.5F, 3.5F)
				.texOffs(51, 7).addBox(-1.8F, -1.4F, 2.25F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(31, 0).addBox(-1.2F, -1.0F, -0.4F, 2.5F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -0.1F, 4.25F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-0.8F, -0.75F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(39, 7).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(45, 0).addBox(-1.375F, -1.1F, -3.75F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, -3.5F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(13, 7).addBox(-1.75F, -1.4F, -2.75F, 3.5F, 2.5F, 3.0F)
				.texOffs(0, 14).addBox(-1.2F, -0.75F, -5.0F, 2.5F, 2.0F, 3.0F)
				.texOffs(28, 19).addBox(-1.95F, -1.75F, -2.9F, 1.5F, 1.5F, 2.0F)
				.texOffs(35, 19).addBox(0.45F, -1.75F, -2.9F, 1.5F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.25F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(26, 7).addBox(-1.125F, -0.1F, -4.25F, 2.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.2F, 0.0F, -1.75F, 0.5F, 0.0F, 2.0F)
				.texOffs(5, 23).addBox(-0.45F, 0.0F, -2.4F, 0.5F, 0.0F, 1.0F)
				.texOffs(8, 23).addBox(0.15F, 0.0F, -2.4F, 0.5F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.85F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(31, 14).addBox(-2.1375F, -0.715F, -0.78F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.6F, 19.75F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 19).addBox(-1.85F, -1.0F, -0.5F, 1.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.925F, -0.085F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-2.3F, 0.0F, -1.765F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-0.8175F, -0.715F, -0.78F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.6F, 19.75F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(59, 19).addBox(0.55F, -1.0F, -0.5F, 1.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.925F, -0.085F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 19).addBox(0.4F, 0.0F, -1.765F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(11, 14).addBox(-2.2725F, -0.825F, -0.9F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.6F, 19.75F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 19).addBox(-1.95F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.925F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(49, 14).addBox(-2.4F, 0.0F, -2.075F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(21, 14).addBox(-0.9525F, -0.825F, -0.9F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.6F, 19.75F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 19).addBox(0.45F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.925F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 19).addBox(0.3F, 0.0F, -2.075F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
