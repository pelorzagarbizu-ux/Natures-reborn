package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GecoCuevaLayer {
	private GecoCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.5F, -1.1F, -3.75F, 3.0F, 2.5F, 3.0F)
				.texOffs(0, 0).addBox(-1.8F, -1.35F, -1.0F, 3.5F, 3.0F, 3.5F)
				.texOffs(40, 0).addBox(-1.45F, -1.1F, 2.1F, 3.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.05F, -0.9F, -0.4F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-0.8F, -0.75F, -0.25F, 1.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(40, 7).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-2.0F, -1.5F, -2.75F, 4.0F, 3.0F, 3.0F)
				.texOffs(30, 12).addBox(-1.45F, -0.4F, -4.0F, 3.0F, 1.5F, 1.5F)
				.texOffs(48, 7).addBox(-2.2F, -2.1F, -2.85F, 1.5F, 2.0F, 2.0F)
				.texOffs(55, 7).addBox(0.6F, -2.1F, -2.85F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(27, 7).addBox(-1.375F, -0.05F, -3.3F, 3.0F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-2.04F, -0.55F, -0.6F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.2F, 20.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 12).addBox(-1.8F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(39, 12).addBox(-2.325F, -0.1F, -1.45F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(7, 12).addBox(-0.61F, -0.55F, -0.6F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.2F, 20.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 12).addBox(0.8F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 12).addBox(0.575F, -0.1F, -1.45F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(9, 7).addBox(-2.1075F, -0.605F, -0.66F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.2F, 20.0F, 2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-1.85F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.005F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 12).addBox(-2.4F, -0.1F, -1.455F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(18, 7).addBox(-0.6775F, -0.605F, -0.66F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.2F, 20.0F, 2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 12).addBox(0.75F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.005F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 16).addBox(0.5F, -0.1F, -1.455F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
