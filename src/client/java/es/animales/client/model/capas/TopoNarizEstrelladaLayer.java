package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TopoNarizEstrelladaLayer {
	private TopoNarizEstrelladaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.5F, -4.5F, 6.0F, 5.0F, 9.0F)
				.texOffs(0, 14).addBox(-2.5F, -4.0F, -2.5F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(34, 21).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-2.0F, -2.5F, -4.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(24, 21).addBox(-1.5F, -1.5F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(22, 14).addBox(-2.5F, -2.0F, -1.0F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("star", CubeListBuilder.create()
				.texOffs(50, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(56, 21).addBox(-2.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(60, 21).addBox(1.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 28).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(4, 28).addBox(-0.5F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 28).addBox(-1.75F, -1.75F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(12, 28).addBox(0.75F, -1.75F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(16, 28).addBox(-1.75F, 0.75F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(20, 28).addBox(0.75F, 0.75F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 21).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(38, 14).addBox(-2.0F, 0.5F, -3.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(24, 28).addBox(-1.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 28).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 28).addBox(0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(42, 21).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(0, 21).addBox(-1.0F, 0.5F, -3.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(24, 28).addBox(-1.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 28).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 28).addBox(0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(14, 21).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 21.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(14, 21).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 21.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
