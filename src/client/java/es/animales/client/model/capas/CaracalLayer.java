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
				.texOffs(0, 0).addBox(-2.5F, -3.0F, -7.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(22, 0).addBox(-2.0F, -2.8F, -1.0F, 4.0F, 5.0F, 5.0F)
				.texOffs(40, 0).addBox(-2.5F, -3.0F, 4.0F, 5.0F, 6.0F, 4.0F)
				.texOffs(40, 22).addBox(-1.5F, 2.5F, -7.5F, 3.0F, 2.0F, 4.0F)
				.texOffs(30, 12).addBox(-2.0F, -3.4F, -9.0F, 4.0F, 5.0F, 3.0F)
				.texOffs(0, 12).addBox(-3.0F, -1.0F, 3.5F, 1.0F, 5.0F, 5.0F)
				.texOffs(0, 12).addBox(2.0F, -1.0F, 3.5F, 1.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 8.0F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(6, 30).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(12, 12).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(54, 22).addBox(-3.0F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(54, 22).addBox(2.0F, -1.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(38, 30).addBox(-1.5F, -0.5F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(52, 30).addBox(-1.0F, -0.8F, -6.3F, 2.0F, 1.0F, 1.0F)
				.texOffs(12, 22).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(14, 30).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-1.0F, -5.0F, -0.5F, 2.0F, 5.0F, 1.0F)
				.texOffs(48, 30).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.5F, -1.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-1.0F, -5.0F, -0.5F, 2.0F, 5.0F, 1.0F)
				.texOffs(48, 30).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.5F, -1.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 12).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 22).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(26, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(44, 12).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 22).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(26, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 22).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(26, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 15.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 22).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(26, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 15.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
