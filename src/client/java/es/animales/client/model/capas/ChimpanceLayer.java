package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ChimpanceLayer {
	private ChimpanceLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -5.5F, -6.5F, 8.0F, 9.0F, 6.5F)
				.texOffs(29, 0).addBox(-3.75F, -4.5F, -0.5F, 7.5F, 8.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 13.25F, 1.5F, -0.384F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(55, 0).addBox(-2.75F, -4.0F, -4.0F, 5.5F, 6.5F, 5.0F)
				.texOffs(12, 26).addBox(-2.5F, -2.5F, -4.6F, 5.0F, 1.0F, 1.0F)
				.texOffs(91, 16).addBox(-1.875F, 0.25F, -6.0F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.75F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-2.225F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -0.25F, -1.5F, 0.0F, 0.3142F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(6, 26).addBox(-0.025F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -0.25F, -1.5F, 0.0F, -0.3142F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(76, 0).addBox(-1.625F, -1.25F, -1.75F, 3.0F, 8.0F, 3.5F),
			PartPose.offsetAndRotation(-4.6F, 8.75F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(15, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(104, 16).addBox(-1.5F, 0.0F, -1.7F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(89, 0).addBox(-1.625F, -1.25F, -1.75F, 3.0F, 8.0F, 3.5F),
			PartPose.offsetAndRotation(4.6F, 8.75F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(27, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(116, 16).addBox(-1.5F, 0.0F, -1.7F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-1.75F, -2.0F, -2.0F, 3.5F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, 16.5F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(39, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(63, 16).addBox(-1.5F, 0.0F, -2.35F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.75F, -2.0F, -2.0F, 3.5F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(2.5F, 16.5F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(51, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(77, 16).addBox(-1.5F, 0.0F, -2.35F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
