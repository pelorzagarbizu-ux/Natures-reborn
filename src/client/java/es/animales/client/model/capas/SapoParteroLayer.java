package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SapoParteroLayer {
	private SapoParteroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 4.0F, 7.0F)
				.texOffs(18, 11).addBox(-2.0F, -2.5F, 1.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 11).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(14, 21).addBox(-1.5F, -3.5F, 0.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(36, 17).addBox(-2.0F, -1.5F, -3.5F, 4.0F, 3.0F, 1.0F)
				.texOffs(10, 11).addBox(-3.0F, -1.0F, 0.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(10, 11).addBox(2.0F, -1.0F, 0.5F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 21.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-2.5F, -1.5F, -4.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(0, 17).addBox(-2.0F, -0.5F, -6.0F, 4.0F, 2.0F, 2.0F)
				.texOffs(42, 0).addBox(-2.0F, 1.5F, -5.5F, 4.0F, 1.0F, 5.0F)
				.texOffs(46, 11).addBox(-2.0F, 1.0F, -2.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(46, 17).addBox(-3.5F, -3.0F, -3.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(54, 17).addBox(1.5F, -3.0F, -3.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(24, 21).addBox(-3.5F, -3.5F, -3.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(32, 21).addBox(1.5F, -3.5F, -3.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 20.4F, -3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(40, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(12, 17).addBox(-1.5F, 1.5F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(44, 21).addBox(-1.5F, 1.5F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 21).addBox(0.5F, 1.5F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, 22.0F, -2.2F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p4 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(12, 17).addBox(-1.5F, 1.5F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(44, 21).addBox(-1.5F, 1.5F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 21).addBox(0.5F, 1.5F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, 22.0F, -2.2F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p5 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.0F, -0.5F, -1.5F, 2.0F, 3.0F, 3.0F)
				.texOffs(0, 21).addBox(-0.5F, 2.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(8, 21).addBox(-1.5F, 0.5F, -1.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(48, 21).addBox(0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(24, 17).addBox(-1.5F, 2.0F, -4.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(44, 21).addBox(-1.5F, 2.0F, -5.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 21).addBox(0.5F, 2.0F, -5.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, 21.6F, 2.8F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p6 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.0F, -0.5F, -1.5F, 2.0F, 3.0F, 3.0F)
				.texOffs(0, 21).addBox(-0.5F, 2.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(8, 21).addBox(-1.5F, 0.5F, -1.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(48, 21).addBox(0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(24, 17).addBox(-1.5F, 2.0F, -4.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(44, 21).addBox(-1.5F, 2.0F, -5.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 21).addBox(0.5F, 2.0F, -5.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, 21.6F, 2.8F, 0.0F, 0.0F, 0.1047F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
