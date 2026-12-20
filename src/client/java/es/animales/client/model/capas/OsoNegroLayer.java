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
				.texOffs(38, 0).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 10.0F)
				.texOffs(0, 0).addBox(-4.0F, -3.5F, -5.5F, 8.0F, 7.0F, 11.0F)
				.texOffs(94, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(0, 18).addBox(-3.5F, -3.0F, 2.0F, 7.0F, 6.0F, 3.0F)
				.texOffs(60, 18).addBox(-2.5F, -3.0F, -6.5F, 5.0F, 5.0F, 2.0F)
				.texOffs(38, 18).addBox(-2.5F, 3.0F, -3.0F, 5.0F, 1.0F, 6.0F)
				.texOffs(74, 18).addBox(-4.5F, -2.5F, 2.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(74, 18).addBox(3.5F, -2.5F, 2.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(82, 18).addBox(-4.5F, -2.5F, -5.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(82, 18).addBox(3.5F, -2.5F, -5.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(20, 27).addBox(-2.5F, -4.0F, -2.0F, 5.0F, 1.0F, 4.0F)
				.texOffs(90, 27).addBox(-3.0F, 2.5F, -5.5F, 6.0F, 1.0F, 2.0F)
				.texOffs(30, 33).addBox(-2.5F, 3.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 33).addBox(1.5F, 3.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 33).addBox(-2.5F, 3.5F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 33).addBox(1.5F, 3.5F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 33).addBox(-2.5F, 3.5F, 2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 33).addBox(1.5F, 3.5F, 2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(62, 27).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(6, 33).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(52, 27).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 18).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(80, 27).addBox(-1.5F, -2.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(38, 27).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(120, 27).addBox(-1.0F, -3.0F, -6.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(34, 33).addBox(-2.5F, -1.5F, -5.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(34, 33).addBox(1.5F, -1.5F, -5.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 33).addBox(-3.5F, 2.0F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(12, 33).addBox(2.5F, 2.0F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(38, 33).addBox(-0.5F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(106, 27).addBox(-2.5F, -3.5F, -3.5F, 5.0F, 1.0F, 2.0F)
				.texOffs(42, 33).addBox(-3.0F, -1.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(42, 33).addBox(2.0F, -1.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(72, 0).addBox(-3.0F, -3.0F, -4.5F, 6.0F, 6.0F, 5.0F)
				.texOffs(12, 27).addBox(-3.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(12, 27).addBox(2.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(46, 33).addBox(-1.5F, 0.0F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 33).addBox(0.5F, 0.0F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 33).addBox(-2.5F, -3.5F, -2.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(24, 33).addBox(0.5F, -3.5F, -2.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(62, 33).addBox(-2.0F, -2.5F, -3.0F, 1.0F, 0.0F, 1.0F)
				.texOffs(66, 33).addBox(1.0F, -2.5F, -3.0F, 1.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.4F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(108, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(90, 18).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 33).addBox(-1.5F, 1.0F, 1.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-2.0F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(108, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(90, 18).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 33).addBox(-1.5F, 1.0F, 1.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-2.0F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(108, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(90, 18).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 33).addBox(-1.5F, 1.0F, 1.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-2.0F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(108, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(90, 18).addBox(-2.0F, 4.5F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(50, 33).addBox(-1.5F, 1.0F, 1.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-2.0F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(-0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 33).addBox(0.6667F, 4.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 33).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
