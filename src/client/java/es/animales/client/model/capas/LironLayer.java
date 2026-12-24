package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LironLayer {
	private LironLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(18, 0).addBox(-2.0F, -2.0F, -3.25F, 4.0F, 4.5F, 3.5F)
				.texOffs(0, 0).addBox(-2.5F, -2.75F, -0.25F, 5.0F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 20.3F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(31, 10).addBox(-0.75F, -0.75F, -0.25F, 1.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 3.25F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.125F, -1.1F, -0.25F, 2.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-1.45F, -1.4F, -0.25F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-2.0F, -2.5F, -2.75F, 4.0F, 4.0F, 3.5F)
				.texOffs(8, 16).addBox(-1.0F, -0.4F, -3.75F, 2.0F, 1.5F, 1.5F)
				.texOffs(59, 16).addBox(-3.4F, 0.2F, -3.1F, 2.5F, 0.0F, 0.0F)
				.texOffs(0, 19).addBox(-3.4F, 0.7F, -3.1F, 2.5F, 0.0F, 0.0F)
				.texOffs(5, 19).addBox(0.9F, 0.2F, -3.1F, 2.5F, 0.0F, 0.0F)
				.texOffs(10, 19).addBox(0.9F, 0.7F, -3.1F, 2.5F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 19.05F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(15, 16).addBox(-1.125F, -1.9F, -0.35F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-1.6F, -2.0F, -0.3F, 0.0F, 0.1745F, -0.4887F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(20, 16).addBox(-1.125F, -1.9F, -0.35F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(1.6F, -2.0F, -0.3F, 0.0F, -0.1745F, 0.4887F));
		PartDefinition p8 = p5.addOrReplaceChild("lids", CubeListBuilder.create()
				.texOffs(25, 16).addBox(-1.975F, -0.75F, 0.0F, 1.5F, 2.0F, 0.5F)
				.texOffs(29, 16).addBox(0.525F, -0.75F, 0.0F, 1.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -1.3F, -2.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(40, 10).addBox(-0.6F, -0.9F, -0.7F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.25F, 21.55F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(33, 16).addBox(-0.475F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(49, 16).addBox(-0.6F, -0.15F, -1.0F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(45, 10).addBox(-0.6F, -0.9F, -0.7F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.25F, 21.55F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 16).addBox(-0.475F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(54, 16).addBox(-0.6F, -0.15F, -1.0F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(11, 10).addBox(-0.875F, -1.3F, -1.4F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-1.75F, 21.3F, 1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(41, 16).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 10).addBox(-0.7F, -0.1F, -1.5F, 1.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(21, 10).addBox(-0.875F, -1.3F, -1.4F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(1.75F, 21.3F, 1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(45, 16).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.7F, -0.1F, -1.5F, 1.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
