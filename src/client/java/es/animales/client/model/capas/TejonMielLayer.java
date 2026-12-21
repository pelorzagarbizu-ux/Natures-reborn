package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TejonMielLayer {
	private TejonMielLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-3.5F, -3.0F, -7.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(24, 13).addBox(-3.2F, -3.0F, -2.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(0, 13).addBox(-3.5F, -3.0F, 3.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.0F, 2.5F, -6.0F, 6.0F, 1.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 8.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 13).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(24, 31).addBox(-1.5F, -0.5F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(0, 24).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(40, 31).addBox(-3.0F, -2.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(40, 31).addBox(2.0F, -2.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 17.5F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 31).addBox(-1.5F, 1.5F, -2.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 31).addBox(-1.5F, 3.0F, -3.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 31).addBox(-0.5F, 3.0F, -3.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(34, 31).addBox(0.5F, 3.0F, -3.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.2F, 20.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 31).addBox(-1.5F, 1.5F, -2.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 31).addBox(-1.5F, 3.0F, -3.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 31).addBox(-0.5F, 3.0F, -3.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(34, 31).addBox(0.5F, 3.0F, -3.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.2F, 20.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(32, 24).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(12, 31).addBox(-1.5F, 1.5F, -2.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 31).addBox(-1.0F, 3.0F, -3.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 20.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(32, 24).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(12, 31).addBox(-1.5F, 1.5F, -2.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 31).addBox(-1.0F, 3.0F, -3.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 20.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
