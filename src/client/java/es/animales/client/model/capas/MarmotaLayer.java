package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MarmotaLayer {
	private MarmotaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-3.125F, -3.25F, -5.0F, 6.0F, 6.5F, 5.0F)
				.texOffs(0, 0).addBox(-3.5F, -3.75F, 0.0F, 7.0F, 7.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 17.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(11, 23).addBox(-1.125F, -1.1F, -0.25F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.25F, -1.25F, -0.25F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-2.625F, -3.0F, -4.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(49, 23).addBox(-1.5F, -0.3F, -5.75F, 3.0F, 2.0F, 2.0F)
				.texOffs(48, 28).addBox(-0.5F, 1.5F, -5.85F, 1.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 16.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(38, 28).addBox(-0.7F, -1.1F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-2.1F, -2.5F, -0.9F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(43, 28).addBox(-0.7F, -1.1F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(2.1F, -2.5F, -0.9F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 13).addBox(-1.05F, -1.6F, -1.1F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-1.9F, 19.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 23).addBox(-0.85F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 28).addBox(-1.0F, 0.0F, -1.55F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(53, 13).addBox(-1.05F, -1.6F, -1.1F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(1.9F, 19.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(43, 23).addBox(-0.85F, -1.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(29, 28).addBox(-1.0F, 0.0F, -1.55F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(20, 13).addBox(-1.3F, -2.0F, -1.75F, 2.5F, 4.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.2F, 19.75F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(21, 23).addBox(-0.9F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.05F, 0.0F, -1.8F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(32, 13).addBox(-1.3F, -2.0F, -1.75F, 2.5F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(2.2F, 19.75F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(29, 23).addBox(-0.9F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 28).addBox(-1.05F, 0.0F, -1.8F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
