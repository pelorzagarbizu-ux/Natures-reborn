package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GibonLayer {
	private GibonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.875F, -3.25F, -6.25F, 6.0F, 6.0F, 6.0F)
				.texOffs(0, 12).addBox(-2.625F, -2.75F, -0.5F, 5.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 1.75F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-2.5F, -3.75F, -3.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 27).addBox(-1.25F, 0.1F, -4.5F, 2.5F, 1.5F, 1.5F)
				.texOffs(8, 21).addBox(-1.75F, -4.25F, -2.75F, 3.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.125F, -1.0F, -1.25F, 2.0F, 7.5F, 2.5F),
			PartPose.offsetAndRotation(-3.4F, 9.75F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 12).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 6.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 21).addBox(-1.125F, 0.0F, -1.25F, 2.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(53, 0).addBox(-1.125F, -1.0F, -1.25F, 2.0F, 7.5F, 2.5F),
			PartPose.offsetAndRotation(3.4F, 9.75F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 6.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(51, 21).addBox(-1.125F, 0.0F, -1.25F, 2.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(18, 12).addBox(-1.25F, -1.5F, -1.5F, 2.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-1.75F, 16.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 12).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 21).addBox(-1.125F, 0.0F, -1.75F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(29, 12).addBox(-1.25F, -1.5F, -1.5F, 2.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(1.75F, 16.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 21).addBox(-1.125F, 0.0F, -1.75F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
