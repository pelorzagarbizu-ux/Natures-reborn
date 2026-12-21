package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KomodoLayer {
	private KomodoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -2.0F, -8.0F, 6.0F, 4.0F, 16.0F)
				.texOffs(86, 20).addBox(-3.5F, -2.5F, -8.0F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(0, 33).addBox(-3.5F, -2.5F, 1.0F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(44, 0).addBox(-1.5F, -2.9F, -7.0F, 3.0F, 1.0F, 14.0F)
				.texOffs(86, 33).addBox(-4.1F, -1.5F, -7.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(86, 33).addBox(3.1F, -1.5F, -7.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(96, 33).addBox(-4.1F, -1.5F, 3.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(96, 33).addBox(3.1F, -1.5F, 3.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(78, 0).addBox(-2.0F, -2.6F, -6.5F, 4.0F, 1.0F, 13.0F)
				.texOffs(42, 45).addBox(-2.5F, -1.0F, -8.6F, 5.0F, 2.0F, 1.0F)
				.texOffs(0, 20).addBox(-2.0F, 1.6F, -6.0F, 4.0F, 1.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-2.5F, -1.5F, 0.0F, 5.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 8.0F, -0.0873F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(60, 20).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 3.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 9.0F, 0.0873F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(70, 33).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(12, 45).addBox(-2.0F, 1.5F, -3.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 33).addBox(-2.5F, -2.0F, -5.0F, 5.0F, 3.0F, 5.0F)
				.texOffs(106, 33).addBox(-1.5F, -1.5F, -9.0F, 3.0F, 2.0F, 4.0F)
				.texOffs(62, 45).addBox(-2.5F, -2.8F, -4.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(62, 45).addBox(1.5F, -2.8F, -4.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(68, 45).addBox(-1.0F, -2.1F, -8.6F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(28, 33).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(54, 45).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F)
				.texOffs(74, 45).addBox(-1.0F, 0.0F, -5.0F, 1.0F, 0.0F, 2.0F)
				.texOffs(80, 45).addBox(0.0F, 0.0F, -5.0F, 1.0F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(26, 45).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 45).addBox(-1.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(-0.5F, 3.5F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(0.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(86, 45).addBox(-1.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(-0.5F, 3.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(0.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 20.0F, -5.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(26, 45).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 45).addBox(-1.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(-0.5F, 3.5F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(0.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(86, 45).addBox(-1.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(-0.5F, 3.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(0.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 20.0F, -5.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(26, 45).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 45).addBox(-1.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(-0.5F, 3.5F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(0.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(86, 45).addBox(-1.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(-0.5F, 3.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(0.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 20.0F, 5.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(26, 45).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 45).addBox(-1.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(-0.5F, 3.5F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(34, 45).addBox(0.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(86, 45).addBox(-1.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(-0.5F, 3.5F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(86, 45).addBox(0.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 20.0F, 5.0F, 0.0F, 0.0F, -0.6109F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
