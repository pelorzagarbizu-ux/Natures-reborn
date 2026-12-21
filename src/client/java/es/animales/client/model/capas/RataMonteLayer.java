package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RataMonteLayer {
	private RataMonteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-2.0F, -1.5F, -3.5F, 4.0F, 3.0F, 7.0F)
				.texOffs(0, 0).addBox(-2.5F, -2.0F, -4.0F, 5.0F, 4.0F, 8.0F)
				.texOffs(0, 22).addBox(-2.0F, -2.0F, -3.5F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(12, 22).addBox(-2.0F, -1.5F, 1.5F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(20, 27).addBox(-1.0F, -1.5F, -5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(40, 22).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(24, 22).addBox(-3.0F, -1.0F, 0.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(24, 22).addBox(2.0F, -1.0F, 0.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(32, 22).addBox(-3.0F, -1.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(32, 22).addBox(2.0F, -1.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(50, 22).addBox(-1.0F, -2.5F, -1.4F, 2.0F, 1.0F, 3.0F)
				.texOffs(36, 27).addBox(-1.5F, 1.0F, -4.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(26, 31).addBox(-1.0F, 2.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(26, 31).addBox(0.0F, 2.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 12).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(56, 27).addBox(-0.5F, -0.5F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(0, 12).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(28, 27).addBox(-1.0F, -1.0F, -5.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 27).addBox(-1.0F, 1.0F, -4.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 31).addBox(-0.5F, -2.0F, -5.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(30, 31).addBox(-2.0F, -0.5F, -4.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 31).addBox(1.0F, -0.5F, -4.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(34, 31).addBox(-2.5F, 1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(34, 31).addBox(1.5F, 1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(38, 31).addBox(-0.5F, -1.0F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 27).addBox(-1.5F, -2.5F, -2.5F, 3.0F, 1.0F, 2.0F)
				.texOffs(42, 31).addBox(-2.0F, -0.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(42, 31).addBox(1.0F, -0.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(20, 12).addBox(-2.0F, -2.0F, -3.5F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(6, 31).addBox(-2.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(6, 31).addBox(1.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(20, 31).addBox(-3.5F, -0.5F, -3.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(20, 31).addBox(1.5F, -0.5F, -3.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(20, 31).addBox(-3.5F, 0.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(20, 31).addBox(1.5F, 0.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(12, 31).addBox(-1.5F, -3.5F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(16, 31).addBox(0.5F, -3.5F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 20.2F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 31).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 27).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 31).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(58, 31).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 31).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 21.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(46, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 31).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 27).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 31).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(58, 31).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 31).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 21.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(46, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 31).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 27).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 31).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(58, 31).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 31).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-1.5F, 21.5F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(46, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(50, 31).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 27).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 31).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(58, 31).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(58, 31).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 21.5F, 2.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
