package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RenoLayer {
	private RenoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -5.0F, -9.0F, 10.0F, 10.0F, 9.0F)
				.texOffs(38, 0).addBox(-5.0F, -4.5F, 0.0F, 10.0F, 9.0F, 8.0F, new CubeDeformation(0.05F))
				.texOffs(80, 19).addBox(-4.0F, -6.0F, -8.0F, 8.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(70, 31).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-2.5F, -9.0F, -3.0F, 5.0F, 11.0F, 6.0F, new CubeDeformation(0.1F))
				.texOffs(96, 0).addBox(-3.0F, -4.0F, -3.5F, 6.0F, 6.0F, 7.0F)
				.texOffs(42, 19).addBox(-2.5F, -7.0F, -5.1F, 5.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -7.5F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-3.0F, -4.0F, -5.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(110, 19).addBox(-2.5F, -1.5F, -8.6F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -8.5F, 0.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(78, 31).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -3.4F, 0.3F, 0.0F, -0.1745F, -0.9599F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(78, 31).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -3.4F, 0.3F, 0.0F, 0.1745F, 0.9599F));
		PartDefinition p7 = p4.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(0, 31).addBox(-0.5F, -9.0F, -1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(38, 31).addBox(-0.5F, -15.0F, 4.0F, 1.0F, 6.0F, 1.0F)
				.texOffs(58, 31).addBox(-0.5F, -16.0F, 0.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(114, 31).addBox(-0.5F, -18.0F, 0.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(92, 31).addBox(-0.5F, -13.0F, 1.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(118, 31).addBox(-0.5F, -15.0F, 1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(108, 31).addBox(-0.5F, -11.0F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(100, 31).addBox(-0.5F, -5.0F, -4.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(86, 31).addBox(-0.5F, -8.0F, -5.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.1F, -4.0F, -1.2F, -0.1745F, 0.0F, -0.384F));
		PartDefinition p8 = p4.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(0, 31).addBox(-0.5F, -9.0F, -1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(38, 31).addBox(-0.5F, -15.0F, 4.0F, 1.0F, 6.0F, 1.0F)
				.texOffs(58, 31).addBox(-0.5F, -16.0F, 0.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(114, 31).addBox(-0.5F, -18.0F, 0.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(92, 31).addBox(-0.5F, -13.0F, 1.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(118, 31).addBox(-0.5F, -15.0F, 1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(108, 31).addBox(-0.5F, -11.0F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(100, 31).addBox(-0.5F, -5.0F, -4.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(86, 31).addBox(-0.5F, -8.0F, -5.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.1F, -4.0F, -1.2F, -0.1745F, 0.0F, 0.384F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 19).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(14, 31).addBox(-1.5F, 5.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(42, 31).addBox(-1.8F, 8.0F, -2.1F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(-2.9F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 19).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(14, 31).addBox(-1.5F, 5.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(42, 31).addBox(-1.8F, 8.0F, -2.1F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(2.9F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.08F))
				.texOffs(26, 31).addBox(-1.5F, 5.0F, -1.1F, 3.0F, 4.0F, 3.0F)
				.texOffs(42, 31).addBox(-1.8F, 8.0F, -2.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.9F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.08F))
				.texOffs(26, 31).addBox(-1.5F, 5.0F, -1.1F, 3.0F, 4.0F, 3.0F)
				.texOffs(42, 31).addBox(-1.8F, 8.0F, -2.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.9F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
