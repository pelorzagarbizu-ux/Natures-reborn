package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CabraMontesLayer {
	private CabraMontesLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -6.5F, 8.0F, 8.0F, 13.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 32).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 6.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(12, 21).addBox(-2.0F, -5.0F, -3.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -5.5F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-2.5F, -2.5F, -6.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(52, 21).addBox(-1.5F, -0.5F, -9.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 32).addBox(-1.0F, 2.5F, -6.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 32).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.5F, -3.0F, 0.0F, 0.0F, -0.8727F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(24, 32).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.5F, -3.0F, 0.0F, 0.0F, 0.8727F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(44, 21).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(-1.5F, -2.5F, -3.0F, -0.9599F, 0.0F, -0.1745F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(8, 32).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.7854F, 0.0F, -0.2618F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(44, 21).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(1.5F, -2.5F, -3.0F, -0.9599F, 0.0F, 0.1745F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(8, 32).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.7854F, 0.0F, 0.2618F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(12, 32).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 15.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(12, 32).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 15.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(28, 21).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 21).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(12, 32).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 15.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(28, 21).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 21).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(12, 32).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 15.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
