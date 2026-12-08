package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TortugaGiganteLayer {
	private TortugaGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("shell", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -4.0F, -7.0F, 12.0F, 6.0F, 14.0F)
				.texOffs(0, 20).addBox(-5.0F, -7.0F, -6.0F, 10.0F, 3.0F, 12.0F)
				.texOffs(44, 20).addBox(-3.0F, -8.0F, -4.0F, 6.0F, 1.0F, 8.0F)
				.texOffs(52, 0).addBox(-6.5F, 1.0F, -7.5F, 13.0F, 1.0F, 15.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(72, 20).addBox(-1.5F, -1.5F, -5.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, -6.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(100, 20).addBox(-2.0F, -2.5F, -4.0F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(116, 20).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(88, 20).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(-4.0F, 18.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(88, 20).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(4.0F, 18.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(88, 20).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(-4.0F, 18.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(88, 20).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(4.0F, 18.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 7.0F, 0.5236F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
