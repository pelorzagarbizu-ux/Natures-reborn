package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoNegroLayer {
	private OsoNegroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 10.0F)
				.texOffs(34, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(0, 16).addBox(-3.5F, -3.0F, 2.0F, 7.0F, 6.0F, 3.0F)
				.texOffs(0, 25).addBox(-2.5F, -3.0F, -6.5F, 5.0F, 5.0F, 2.0F)
				.texOffs(38, 16).addBox(-2.5F, 3.0F, -3.0F, 5.0F, 1.0F, 6.0F)
				.texOffs(14, 25).addBox(-4.5F, -2.5F, 2.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(14, 25).addBox(3.5F, -2.5F, 2.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(22, 25).addBox(-4.5F, -2.5F, -5.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(22, 25).addBox(3.5F, -2.5F, -5.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(34, 32).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 38).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(20, 38).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 16).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(52, 32).addBox(-1.5F, -2.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(20, 32).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(38, 38).addBox(-0.5F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 38).addBox(-2.5F, -3.5F, -3.5F, 5.0F, 1.0F, 2.0F)
				.texOffs(42, 38).addBox(-3.0F, -1.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(42, 38).addBox(2.0F, -1.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 32).addBox(-3.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(12, 32).addBox(2.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(46, 38).addBox(-1.5F, 0.0F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 38).addBox(0.5F, 0.0F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(26, 38).addBox(-2.5F, -3.5F, -2.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(32, 38).addBox(0.5F, -3.5F, -2.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(54, 38).addBox(-2.0F, -2.5F, -3.0F, 1.0F, 0.0F, 1.0F)
				.texOffs(58, 38).addBox(1.0F, -2.5F, -3.0F, 1.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.4F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 32).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(30, 25).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 38).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 32).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(30, 25).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 38).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 32).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(30, 25).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 38).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 32).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(30, 25).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 38).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 38).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
