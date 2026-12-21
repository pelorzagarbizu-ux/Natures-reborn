package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CisneLayer {
	private CisneLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.0F, -6.0F, 7.0F, 6.0F, 12.0F)
				.texOffs(50, 29).addBox(-3.0F, -2.0F, -6.7F, 6.0F, 4.0F, 1.0F)
				.texOffs(0, 18).addBox(-3.0F, -3.5F, -5.0F, 6.0F, 1.0F, 10.0F)
				.texOffs(32, 18).addBox(-1.5F, -7.0F, -8.0F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 9.0F)
				.texOffs(26, 29).addBox(-1.0F, 0.5F, 9.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-3.5F, -2.5F, -5.0F, 0.0F, 0.0F, 0.1047F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(38, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 9.0F)
				.texOffs(26, 29).addBox(0.0F, 0.5F, 9.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(3.5F, -2.5F, -5.0F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(34, 29).addBox(-2.5F, 0.0F, 0.0F, 5.0F, 2.0F, 3.0F)
				.texOffs(26, 36).addBox(-1.0F, 0.0F, 3.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 5.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(14, 29).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(44, 18).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, -6.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(34, 36).addBox(-1.0F, -2.0F, 1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -8.5F, 0.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(14, 36).addBox(-1.0F, -0.5F, -4.0F, 2.0F, 1.0F, 4.0F)
				.texOffs(44, 36).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(40, 36).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 36).addBox(-1.5F, 2.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.25F, 21.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(40, 36).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 36).addBox(-1.5F, 2.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.25F, 21.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
