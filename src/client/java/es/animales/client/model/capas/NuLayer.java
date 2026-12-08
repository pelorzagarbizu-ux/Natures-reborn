package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NuLayer {
	private NuLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.5F, -8.0F, 9.0F, 11.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F)
				.texOffs(40, 27).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 8.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-2.5F, -7.0F, -4.0F, 5.0F, 7.0F, 6.0F)
				.texOffs(50, 0).addBox(-1.0F, -8.0F, -1.0F, 2.0F, 8.0F, 6.0F)
				.texOffs(32, 27).addBox(-1.0F, -1.0F, -5.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -7.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-2.5F, -3.0F, -6.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(12, 27).addBox(-2.0F, -1.0F, -10.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(70, 27).addBox(-5.0F, -4.0F, -4.0F, 3.0F, 1.0F, 1.0F)
				.texOffs(70, 27).addBox(2.0F, -4.0F, -4.0F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(52, 27).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -3.0F, -3.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(52, 27).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -3.0F, -3.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p7 = p4.addOrReplaceChild("horn_tips", CubeListBuilder.create()
				.texOffs(58, 27).addBox(-5.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(58, 27).addBox(4.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(62, 27).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.5F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(62, 27).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.5F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(88, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(62, 27).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.5F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(88, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(62, 27).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.5F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
