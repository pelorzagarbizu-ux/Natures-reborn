package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class WombatLayer {
	private WombatLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-5.0F, -4.5F, -6.0F, 10.0F, 9.0F, 6.0F)
				.texOffs(0, 0).addBox(-5.5F, -5.0F, -1.0F, 11.0F, 10.0F, 6.0F)
				.texOffs(0, 16).addBox(-5.0F, -4.5F, 4.0F, 10.0F, 9.0F, 4.0F)
				.texOffs(66, 0).addBox(-4.5F, 3.5F, -5.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 16).addBox(-4.5F, -4.0F, -5.0F, 9.0F, 7.0F, 5.0F)
				.texOffs(0, 29).addBox(-2.5F, -0.5F, -8.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(16, 29).addBox(-5.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(16, 29).addBox(4.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(56, 16).addBox(-3.0F, -3.5F, -0.5F, 6.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 29).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.6F, -4.0F, -1.5F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(24, 29).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.6F, -4.0F, -1.5F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(76, 16).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(96, 16).addBox(-2.5F, 1.5F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(32, 29).addBox(-1.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.6F, 21.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(76, 16).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(96, 16).addBox(-2.5F, 1.5F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(32, 29).addBox(-1.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.6F, 21.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(76, 16).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(96, 16).addBox(-2.5F, 1.5F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.06F))
				.texOffs(32, 29).addBox(-1.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.6F, 21.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(76, 16).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(96, 16).addBox(-2.5F, 1.5F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.06F))
				.texOffs(32, 29).addBox(-1.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 29).addBox(0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.6F, 21.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
