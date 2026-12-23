package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class WombatLayer {
	private WombatLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-4.375F, -4.5F, -6.5F, 9.0F, 9.0F, 7.0F)
				.texOffs(0, 0).addBox(-4.75F, -5.0F, 0.0F, 9.5F, 10.0F, 7.0F)
				.texOffs(26, 17).addBox(-3.25F, -5.5F, 1.0F, 6.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(49, 25).addBox(-0.625F, -0.5F, -0.25F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 6.9F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(65, 0).addBox(-3.5F, -3.75F, -4.75F, 7.0F, 7.0F, 5.5F)
				.texOffs(49, 17).addBox(-2.25F, -0.6F, -6.75F, 4.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 14.75F, -6.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(37, 25).addBox(-0.95F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -3.3F, -1.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(43, 25).addBox(-0.95F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -3.3F, -1.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.625F, -2.0F, -1.6F, 3.0F, 4.5F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.8F, 18.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(91, 17).addBox(-1.375F, -1.0F, -1.25F, 3.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 25).addBox(-1.5F, -0.1F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(13, 17).addBox(-1.625F, -2.0F, -1.6F, 3.0F, 4.5F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.8F, 18.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(102, 17).addBox(-1.375F, -1.0F, -1.25F, 3.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(24, 25).addBox(-1.5F, -0.1F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(90, 0).addBox(-1.75F, -2.25F, -2.0F, 3.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-2.9F, 18.5F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(113, 17).addBox(-1.375F, -1.0F, -1.25F, 3.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(63, 17).addBox(-1.5F, -0.1F, -2.05F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(105, 0).addBox(-1.75F, -2.25F, -2.0F, 3.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(2.9F, 18.5F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.375F, -1.0F, -1.25F, 3.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(77, 17).addBox(-1.5F, -0.1F, -2.05F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
