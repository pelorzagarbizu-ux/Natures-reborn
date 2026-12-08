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
				.texOffs(0, 0).addBox(-4.0F, -9.0F, -2.5F, 8.0F, 9.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(26, 14).addBox(-2.0F, -3.5F, -4.5F, 4.0F, 3.0F, 2.0F)
				.texOffs(0, 23).addBox(-2.5F, -4.0F, -2.7F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 8.85F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(48, 14).addBox(-2.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(48, 14).addBox(0.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 12.0F, 2.0F)
				.texOffs(54, 14).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-5.0F, 10.0F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 12.0F, 2.0F)
				.texOffs(54, 14).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(5.0F, 10.0F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("stick", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, -1.0F, 1.0472F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(18, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F)
				.texOffs(38, 14).addBox(-1.0F, 6.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 17.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(18, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F)
				.texOffs(38, 14).addBox(-1.0F, 6.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 17.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
