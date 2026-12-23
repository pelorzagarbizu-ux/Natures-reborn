package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TarsioLayer {
	private TarsioLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-1.75F, -2.0F, -2.5F, 3.5F, 4.0F, 3.0F)
				.texOffs(19, 0).addBox(-1.875F, -2.1F, 0.25F, 4.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.4538F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-0.4F, -0.4F, -0.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 3.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(18, 8).addBox(-0.35F, -0.35F, -0.25F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(28, 8).addBox(-0.625F, -0.6F, -0.25F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.75F, -3.0F, -2.75F, 5.5F, 4.0F, 4.0F)
				.texOffs(9, 14).addBox(-2.7F, -2.4F, -3.35F, 2.5F, 2.5F, 1.0F)
				.texOffs(16, 14).addBox(0.2F, -2.4F, -3.35F, 2.5F, 2.5F, 1.0F)
				.texOffs(7, 18).addBox(-0.875F, -0.15F, -3.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.9F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(23, 14).addBox(-1.0F, -2.75F, -0.35F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -2.3F, -0.4F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(29, 14).addBox(-1.0F, -2.75F, -0.35F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -2.3F, -0.4F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(43, 14).addBox(-0.95F, 0.1F, -1.6F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(35, 14).addBox(-0.5F, -0.6F, -0.6F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, 19.25F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 8).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(51, 14).addBox(-0.8F, 0.0F, -1.4F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(39, 14).addBox(-0.5F, -0.6F, -0.6F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, 19.25F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 8).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-0.8F, 0.0F, -1.4F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-0.8F, -1.25F, -1.75F, 1.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 19.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 8).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(54, 8).addBox(-0.8F, 0.0F, -2.25F, 1.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(9, 8).addBox(-0.8F, -1.25F, -1.75F, 1.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 19.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 8).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-0.8F, 0.0F, -2.25F, 1.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
