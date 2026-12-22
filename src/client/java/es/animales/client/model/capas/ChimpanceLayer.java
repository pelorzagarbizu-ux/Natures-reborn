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
				.texOffs(0, 0).addBox(-4.5F, -9.0F, -2.5F, 9.0F, 9.0F, 5.0F)
				.texOffs(16, 14).addBox(-5.0F, -9.8F, -2.5F, 10.0F, 3.0F, 5.0F)
				.texOffs(0, 32).addBox(-3.5F, -5.0F, -3.4F, 7.0F, 5.0F, 1.0F)
				.texOffs(16, 32).addBox(-4.0F, -9.8F, -2.0F, 8.0F, 1.0F, 4.0F)
				.texOffs(40, 32).addBox(-4.0F, -3.0F, 2.4F, 8.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-3.0F, -6.0F, -2.5F, 6.0F, 6.0F, 5.0F)
				.texOffs(0, 43).addBox(-2.5F, -6.0F, -3.4F, 5.0F, 1.0F, 1.0F)
				.texOffs(0, 38).addBox(-2.5F, -3.0F, -4.5F, 5.0F, 3.0F, 2.0F)
				.texOffs(12, 43).addBox(-2.0F, -0.8F, -4.3F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 38).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 2.0F)
				.texOffs(12, 24).addBox(-3.0F, -6.6F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 8.85F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 38).addBox(-2.5F, -2.5F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 38).addBox(-0.5F, -2.5F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(0, 24).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(14, 38).addBox(-2.0F, 9.0F, -1.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(60, 38).addBox(-1.5F, 11.0F, -1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(60, 38).addBox(-0.5F, 11.0F, -1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(60, 38).addBox(0.5F, 11.0F, -1.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-5.4F, 10.0F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(0, 24).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(14, 38).addBox(-2.0F, 9.0F, -1.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(60, 38).addBox(-1.5F, 11.0F, -1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(60, 38).addBox(-0.5F, 11.0F, -1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(60, 38).addBox(0.5F, 11.0F, -1.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(5.4F, 10.0F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(46, 14).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(28, 38).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 24).addBox(-2.0F, 6.0F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.9F, 17.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(46, 14).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(28, 38).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 24).addBox(-2.0F, 6.0F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.9F, 17.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
