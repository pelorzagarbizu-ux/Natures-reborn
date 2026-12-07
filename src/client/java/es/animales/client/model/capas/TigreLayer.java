package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TigreLayer {
	private TigreLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.5F, -10.0F, 9.0F, 9.0F, 20.0F)
				.texOffs(90, 0).addBox(-5.0F, -5.0F, -11.0F, 10.0F, 6.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(34, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 10.0F, 0.8727F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(42, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(58, 0).addBox(-4.5F, -4.0F, -7.0F, 9.0F, 8.0F, 7.0F)
				.texOffs(70, 29).addBox(-2.5F, 0.5F, -10.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(86, 29).addBox(-6.0F, -1.5F, -5.0F, 12.0F, 5.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -11.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(110, 29).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 43).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(8, 43).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(50, 29).addBox(-2.5F, 8.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(18, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(50, 29).addBox(-2.5F, 8.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 9.0F, 5.0F)
				.texOffs(50, 29).addBox(-2.5F, 9.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.0F, 13.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 9.0F, 5.0F)
				.texOffs(50, 29).addBox(-2.5F, 9.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.0F, 13.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
