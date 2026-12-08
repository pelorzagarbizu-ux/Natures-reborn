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
				.texOffs(0, 0).addBox(-4.0F, -3.5F, -5.5F, 8.0F, 7.0F, 11.0F)
				.texOffs(0, 18).addBox(-3.0F, -4.1F, -4.0F, 6.0F, 1.0F, 8.0F)
				.texOffs(26, 27).addBox(-3.5F, -2.5F, -6.1F, 7.0F, 4.0F, 1.0F)
				.texOffs(0, 27).addBox(-3.0F, 3.1F, -3.5F, 6.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 18).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(0, 35).addBox(-2.5F, -3.0F, -3.5F, 5.0F, 1.0F, 3.0F)
				.texOffs(34, 35).addBox(-3.4F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(34, 35).addBox(2.4F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(42, 27).addBox(-2.0F, -0.5F, -6.0F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 35).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -2.5F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 35).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -2.5F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(26, 35).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(16, 35).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-3.0F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(26, 35).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(16, 35).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(3.0F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(26, 35).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(16, 35).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-3.0F, 21.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(26, 35).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(16, 35).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(3.0F, 21.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
