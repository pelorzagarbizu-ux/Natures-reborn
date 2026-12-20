package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoNegroLayer {
	private OsoNegroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 10.0F)
				.texOffs(0, 16).addBox(-4.5F, -2.5F, 2.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(0, 16).addBox(3.5F, -2.5F, 2.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(8, 16).addBox(-4.5F, -2.5F, -5.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(8, 16).addBox(3.5F, -2.5F, -5.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(40, 16).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(16, 23).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(0, 23).addBox(-1.5F, -2.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(34, 23).addBox(-0.5F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-3.5F, -1.5F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(16, 16).addBox(2.5F, -1.5F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(22, 23).addBox(-2.5F, -3.5F, -2.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(28, 23).addBox(0.5F, -3.5F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.4F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(24, 16).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(38, 23).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(24, 16).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(38, 23).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(24, 16).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(38, 23).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(24, 16).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(38, 23).addBox(-1.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 23).addBox(-0.5F, 4.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
