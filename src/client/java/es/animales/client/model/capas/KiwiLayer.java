package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KiwiLayer {
	private KiwiLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-3.0F, -3.5F, -4.5F, 6.0F, 6.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -1.5F, 7.0F, 7.0F, 5.0F)
				.texOffs(46, 0).addBox(-3.0F, -3.0F, 3.0F, 6.0F, 5.0F, 3.0F)
				.texOffs(0, 12).addBox(-2.5F, 3.0F, -3.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(20, 19).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-3.6F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0873F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 19).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(3.6F, -2.0F, 0.0F, 0.0F, 0.0F, -0.0873F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(42, 19).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 19).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(48, 19).addBox(-2.0F, 0.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 19).addBox(1.0F, 0.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("beak_tip", CubeListBuilder.create()
				.texOffs(26, 19).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 19).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 12).addBox(-1.5F, 2.5F, -3.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(52, 19).addBox(-1.5F, 2.7F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 19).addBox(-0.5F, 2.7F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 19).addBox(0.5F, 2.7F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, 21.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(34, 19).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 12).addBox(-1.5F, 2.5F, -3.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(52, 19).addBox(-1.5F, 2.7F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 19).addBox(-0.5F, 2.7F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 19).addBox(0.5F, 2.7F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.9F, 21.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
