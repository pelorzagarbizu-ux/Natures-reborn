package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GorilaLayer {
	private GorilaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -7.5F, -8.0F, 13.0F, 14.0F, 9.0F)
				.texOffs(44, 0).addBox(-5.5F, -6.5F, 1.0F, 11.0F, 10.0F, 5.0F)
				.texOffs(0, 23).addBox(-6.0F, -9.0F, -7.0F, 12.0F, 2.0F, 12.0F)
				.texOffs(0, 37).addBox(-5.0F, 0.5F, -7.0F, 10.0F, 5.0F, 7.0F)
				.texOffs(90, 37).addBox(-7.0F, -9.5F, -8.0F, 14.0F, 3.0F, 5.0F)
				.texOffs(34, 37).addBox(-5.0F, -8.5F, -7.0F, 10.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 2.0F, -0.3142F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(48, 23).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 8.0F, 6.0F)
				.texOffs(62, 49).addBox(-2.0F, -6.0F, -3.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(78, 49).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 57).addBox(-3.5F, -3.0F, -5.6F, 7.0F, 1.0F, 1.0F)
				.texOffs(24, 57).addBox(-2.0F, 0.3F, -7.3F, 4.0F, 2.0F, 1.0F)
				.texOffs(18, 57).addBox(-4.7F, -1.0F, -2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(18, 57).addBox(3.7F, -1.0F, -2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 57).addBox(-3.0F, 3.6F, -6.0F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 5.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(76, 0).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 10.0F, 5.0F)
				.texOffs(76, 23).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(0, 49).addBox(-2.5F, 18.0F, -3.0F, 5.0F, 2.0F, 6.0F)
				.texOffs(94, 49).addBox(-2.8F, 17.0F, -3.5F, 6.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-7.4F, 4.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(76, 0).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 10.0F, 5.0F)
				.texOffs(76, 23).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(0, 49).addBox(-2.5F, 18.0F, -3.0F, 5.0F, 2.0F, 6.0F)
				.texOffs(94, 49).addBox(-2.8F, 17.0F, -3.5F, 6.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(7.4F, 4.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(70, 37).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(44, 49).addBox(-2.5F, 5.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(22, 49).addBox(-2.5F, 8.0F, -3.5F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-3.9F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(70, 37).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(44, 49).addBox(-2.5F, 5.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(22, 49).addBox(-2.5F, 8.0F, -3.5F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(3.9F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
