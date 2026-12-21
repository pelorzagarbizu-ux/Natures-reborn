package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CocodriloLayer {
	private CocodriloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -2.5F, -8.0F, 8.0F, 5.0F, 16.0F)
				.texOffs(48, 0).addBox(-2.5F, -3.4F, -7.0F, 1.0F, 1.0F, 14.0F)
				.texOffs(48, 0).addBox(1.5F, -3.4F, -7.0F, 1.0F, 1.0F, 14.0F)
				.texOffs(48, 0).addBox(-0.5F, -3.4F, -7.0F, 1.0F, 1.0F, 14.0F)
				.texOffs(78, 0).addBox(-4.6F, -1.5F, -6.0F, 1.0F, 3.0F, 12.0F)
				.texOffs(78, 0).addBox(3.6F, -1.5F, -6.0F, 1.0F, 3.0F, 12.0F)
				.texOffs(0, 21).addBox(-3.0F, -3.1F, -6.5F, 6.0F, 1.0F, 13.0F)
				.texOffs(64, 46).addBox(-3.5F, -1.5F, -8.6F, 7.0F, 2.0F, 1.0F)
				.texOffs(38, 21).addBox(-3.0F, 2.1F, -6.0F, 6.0F, 1.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(74, 21).addBox(-3.0F, -2.0F, 0.0F, 6.0F, 4.0F, 8.0F)
				.texOffs(96, 35).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail2", CubeListBuilder.create()
				.texOffs(102, 21).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail3", CubeListBuilder.create()
				.texOffs(76, 35).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(52, 35).addBox(-3.0F, -2.5F, -6.0F, 6.0F, 4.0F, 6.0F)
				.texOffs(0, 35).addBox(-2.0F, -1.5F, -14.0F, 4.0F, 3.0F, 8.0F)
				.texOffs(90, 46).addBox(-2.6F, -3.5F, -4.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(90, 46).addBox(1.6F, -3.5F, -4.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(80, 46).addBox(-1.5F, -2.2F, -13.6F, 3.0F, 1.0F, 2.0F)
				.texOffs(38, 46).addBox(-3.0F, -3.9F, -5.0F, 6.0F, 1.0F, 3.0F)
				.texOffs(114, 35).addBox(-3.4F, -2.0F, -6.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(114, 35).addBox(2.4F, -2.0F, -6.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(0, 46).addBox(-2.5F, -3.0F, -5.5F, 5.0F, 1.0F, 5.0F)
				.texOffs(20, 46).addBox(-3.4F, -1.0F, -5.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(20, 46).addBox(2.4F, -1.0F, -5.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 20.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(24, 35).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 46).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(56, 46).addBox(-1.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(-0.5F, 2.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(0.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(96, 46).addBox(-1.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(-0.5F, 2.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(0.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 20.5F, -5.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(30, 46).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(56, 46).addBox(-1.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(-0.5F, 2.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(0.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(96, 46).addBox(-1.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(-0.5F, 2.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(0.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 20.5F, -5.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(30, 46).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(56, 46).addBox(-1.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(-0.5F, 2.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(0.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(96, 46).addBox(-1.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(-0.5F, 2.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(0.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 20.5F, 5.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(30, 46).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(56, 46).addBox(-1.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(-0.5F, 2.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(56, 46).addBox(0.5F, 2.5F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(96, 46).addBox(-1.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(-0.5F, 2.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 46).addBox(0.5F, 2.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 20.5F, 5.0F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
