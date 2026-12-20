package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoLayer {
	private LeopardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.5F, -5.5F, 5.0F, 5.0F, 11.0F)
				.texOffs(0, 16).addBox(-2.5F, -3.0F, -5.5F, 5.0F, 5.0F, 4.0F)
				.texOffs(38, 16).addBox(-2.5F, -2.5F, 2.5F, 5.0F, 5.0F, 3.0F)
				.texOffs(28, 25).addBox(-1.5F, -2.5F, -7.0F, 3.0F, 4.0F, 2.0F)
				.texOffs(18, 16).addBox(-1.5F, 2.5F, -3.5F, 3.0F, 1.0F, 7.0F)
				.texOffs(38, 25).addBox(-3.5F, -2.0F, 2.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(38, 25).addBox(2.5F, -2.0F, 2.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(46, 25).addBox(-3.5F, -2.0F, -5.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(46, 25).addBox(2.5F, -2.0F, -5.5F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 8.0F)
				.texOffs(40, 33).addBox(-1.0F, -1.0F, 8.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 38).addBox(-1.0F, -1.5F, -5.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(30, 33).addBox(-1.0F, 0.5F, -4.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(12, 38).addBox(-0.5F, -1.5F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(48, 33).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 1.0F, 2.0F)
				.texOffs(16, 38).addBox(-2.5F, -1.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 38).addBox(1.5F, -1.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(14, 33).addBox(-3.0F, -0.5F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(14, 33).addBox(2.0F, -0.5F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(20, 38).addBox(-1.0F, 0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(20, 38).addBox(0.0F, 0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(6, 38).addBox(-4.0F, -1.0F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(6, 38).addBox(2.0F, -1.0F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(6, 38).addBox(-4.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(6, 38).addBox(2.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(24, 38).addBox(-2.0F, -3.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 38).addBox(1.0F, -3.0F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(16, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(22, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(0, 33).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 17.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(16, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(22, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(0, 33).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 17.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(16, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(22, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(0, 33).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 17.5F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(16, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(22, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(0, 33).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 17.5F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
