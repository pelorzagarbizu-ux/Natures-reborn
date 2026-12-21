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
				.texOffs(0, 0).addBox(-3.0F, -8.0F, -2.0F, 6.0F, 8.0F, 4.0F)
				.texOffs(0, 12).addBox(-3.5F, -8.8F, -2.0F, 7.0F, 2.0F, 4.0F)
				.texOffs(12, 18).addBox(-2.0F, -4.0F, -2.9F, 4.0F, 4.0F, 1.0F)
				.texOffs(22, 18).addBox(-2.5F, -8.8F, -1.5F, 5.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(24, 23).addBox(-2.0F, -4.0F, -2.9F, 4.0F, 1.0F, 1.0F)
				.texOffs(0, 23).addBox(-1.5F, -2.0F, -3.4F, 3.0F, 2.0F, 1.0F)
				.texOffs(34, 23).addBox(-1.0F, -0.4F, -3.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 23).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(42, 12).addBox(-2.5F, -4.6F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(34, 12).addBox(-2.5F, -3.0F, -1.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(34, 12).addBox(1.5F, -3.0F, -1.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 9.7F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(16, 23).addBox(-1.0F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(16, 23).addBox(0.0F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(2.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(28, 0).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(0, 18).addBox(-1.5F, 12.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(20, 23).addBox(-1.5F, 14.0F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(20, 23).addBox(-0.5F, 14.0F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(20, 23).addBox(0.5F, 14.0F, -1.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 10.1F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(28, 0).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(0, 18).addBox(-1.5F, 12.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(20, 23).addBox(-1.5F, 14.0F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(20, 23).addBox(-0.5F, 14.0F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(20, 23).addBox(0.5F, 14.0F, -1.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 10.1F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(50, 18).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 18).addBox(-1.5F, 5.0F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(50, 18).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 18).addBox(-1.5F, 5.0F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
