package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CaracalLayer {
	private CaracalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.5F, -7.0F, 6.0F, 7.0F, 6.0F)
				.texOffs(24, 0).addBox(-2.5F, -3.3F, -1.0F, 5.0F, 6.0F, 5.0F)
				.texOffs(44, 0).addBox(-3.0F, -3.5F, 4.0F, 6.0F, 7.0F, 4.0F)
				.texOffs(16, 32).addBox(-2.0F, 2.0F, -7.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(32, 13).addBox(-2.5F, -3.9F, -9.0F, 5.0F, 6.0F, 3.0F)
				.texOffs(0, 13).addBox(-3.5F, -1.0F, 3.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(0, 13).addBox(2.5F, -1.0F, 3.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 8.0F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(12, 13).addBox(-3.0F, -3.5F, -4.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(32, 32).addBox(-3.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 32).addBox(2.5F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(14, 39).addBox(-2.0F, -0.5F, -6.0F, 4.0F, 2.0F, 2.0F)
				.texOffs(38, 39).addBox(-1.5F, -0.8F, -6.3F, 3.0F, 1.0F, 1.0F)
				.texOffs(48, 23).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(28, 23).addBox(-4.0F, -2.5F, -2.0F, 8.0F, 5.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(40, 32).addBox(-4.4F, -1.5F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(40, 32).addBox(2.4F, -1.5F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(26, 39).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(8, 32).addBox(-1.5F, -6.0F, -0.5F, 3.0F, 6.0F, 1.0F)
				.texOffs(8, 39).addBox(-1.0F, -9.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.5F, -1.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(8, 32).addBox(-1.5F, -6.0F, -0.5F, 3.0F, 6.0F, 1.0F)
				.texOffs(8, 39).addBox(-1.0F, -9.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.5F, -1.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(48, 13).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(16, 23).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(48, 32).addBox(-2.0F, 8.0F, -2.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.3F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 13).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(16, 23).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(48, 32).addBox(-2.0F, 8.0F, -2.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.3F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(16, 23).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(48, 32).addBox(-2.0F, 8.0F, -2.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.4F, 15.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(16, 23).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(48, 32).addBox(-2.0F, 8.0F, -2.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.4F, 15.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
