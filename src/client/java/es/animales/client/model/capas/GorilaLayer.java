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
				.texOffs(0, 0).addBox(-6.0F, -7.0F, -8.0F, 12.0F, 13.0F, 9.0F)
				.texOffs(42, 0).addBox(-5.0F, -6.0F, 1.0F, 10.0F, 10.0F, 5.0F)
				.texOffs(72, 0).addBox(-5.5F, -8.5F, -7.0F, 11.0F, 2.0F, 12.0F)
				.texOffs(58, 22).addBox(-4.5F, 1.0F, -7.0F, 9.0F, 5.0F, 7.0F)
				.texOffs(0, 36).addBox(-6.5F, -9.0F, -8.0F, 13.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 2.0F, -0.3142F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-3.5F, -4.0F, -5.0F, 7.0F, 8.0F, 6.0F)
				.texOffs(72, 36).addBox(-2.0F, -6.0F, -3.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(88, 36).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(44, 44).addBox(-3.5F, -3.0F, -5.6F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(36, 44).addBox(-1.5F, 0.3F, -7.3F, 3.0F, 2.0F, 1.0F)
				.texOffs(30, 44).addBox(-4.2F, -1.0F, -2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(30, 44).addBox(3.2F, -1.0F, -2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 44).addBox(-2.5F, 3.6F, -6.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 5.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(26, 22).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 10.0F, 4.0F)
				.texOffs(42, 22).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(36, 36).addBox(-2.0F, 18.0F, -2.5F, 4.0F, 2.0F, 5.0F)
				.texOffs(16, 44).addBox(-2.3F, 17.0F, -3.0F, 5.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-7.0F, 4.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(26, 22).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 10.0F, 4.0F)
				.texOffs(42, 22).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(36, 36).addBox(-2.0F, 18.0F, -2.5F, 4.0F, 2.0F, 5.0F)
				.texOffs(16, 44).addBox(-2.3F, 17.0F, -3.0F, 5.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(7.0F, 4.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(90, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(102, 36).addBox(-2.0F, 5.0F, -1.5F, 4.0F, 3.0F, 3.0F)
				.texOffs(54, 36).addBox(-2.0F, 8.0F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-3.5F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(90, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(102, 36).addBox(-2.0F, 5.0F, -1.5F, 4.0F, 3.0F, 3.0F)
				.texOffs(54, 36).addBox(-2.0F, 8.0F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(3.5F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
