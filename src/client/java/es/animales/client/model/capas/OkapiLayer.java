package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OkapiLayer {
	private OkapiLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.0F, -9.0F, 9.0F, 10.0F, 18.0F)
				.texOffs(0, 28).addBox(-4.6F, 0.0F, 4.0F, 9.0F, 5.0F, 5.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 28).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 8.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-2.5F, -9.0F, -3.5F, 5.0F, 9.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -8.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-2.5F, -3.0F, -6.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(64, 28).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(110, 28).addBox(-2.0F, -4.0F, -3.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(110, 28).addBox(1.0F, -4.0F, -3.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(80, 28).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -3.0F, -3.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(80, 28).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -3.0F, -3.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p7 = p4.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(88, 28).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(54, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(98, 28).addBox(-1.5F, 12.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-3.0F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(54, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(98, 28).addBox(-1.5F, 12.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(3.0F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 28).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(54, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(98, 28).addBox(-1.5F, 12.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-3.0F, 11.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 28).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(54, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(98, 28).addBox(-1.5F, 12.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(3.0F, 11.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
