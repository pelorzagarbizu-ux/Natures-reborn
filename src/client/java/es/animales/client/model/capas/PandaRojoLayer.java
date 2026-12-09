package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PandaRojoLayer {
	private PandaRojoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 10.0F)
				.texOffs(0, 16).addBox(-3.2F, -3.4F, 0.0F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.2F))
				.texOffs(0, 35).addBox(-2.5F, 1.0F, -5.4F, 5.0F, 3.0F, 4.0F)
				.texOffs(0, 27).addBox(-2.0F, -3.6F, -3.5F, 4.0F, 1.0F, 7.0F)
				.texOffs(16, 42).addBox(-2.5F, -2.0F, -5.6F, 5.0F, 3.0F, 1.0F)
				.texOffs(30, 27).addBox(-2.0F, 2.6F, -3.0F, 4.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 10.0F)
				.texOffs(22, 16).addBox(-2.0F, -2.0F, 2.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -2.0F, 5.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 16).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(28, 42).addBox(-1.5F, 0.3F, -5.5F, 3.0F, 2.0F, 2.0F)
				.texOffs(30, 35).addBox(-3.7F, 0.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(30, 35).addBox(2.7F, 0.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(38, 35).addBox(-3.3F, -2.9F, -3.5F, 6.0F, 1.0F, 3.0F)
				.texOffs(0, 42).addBox(-2.5F, -3.0F, -3.5F, 5.0F, 1.0F, 3.0F)
				.texOffs(46, 42).addBox(-3.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(46, 42).addBox(2.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(52, 42).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -2.5F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(52, 42).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -2.5F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(22, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F)
				.texOffs(38, 42).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-2.0F, 18.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F)
				.texOffs(38, 42).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(2.0F, 18.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(22, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F)
				.texOffs(18, 35).addBox(-1.5F, -0.8F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-2.2F, 18.5F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(22, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F)
				.texOffs(18, 35).addBox(-1.5F, -0.8F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(2.2F, 18.5F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
