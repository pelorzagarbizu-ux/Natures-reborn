package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboCrinLayer {
	private LoboCrinLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -3.0F, -4.5F, 5.0F, 6.0F, 9.0F)
				.texOffs(28, 0).addBox(-2.0F, 0.5F, -3.5F, 4.0F, 2.0F, 7.0F)
				.texOffs(28, 15).addBox(-2.0F, -4.0F, -4.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 4.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(12, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(30, 30).addBox(-3.5F, -2.0F, -2.5F, 1.0F, 3.0F, 2.0F)
				.texOffs(30, 30).addBox(2.5F, -2.0F, -2.5F, 1.0F, 3.0F, 2.0F)
				.texOffs(34, 23).addBox(-1.5F, -0.5F, -6.0F, 3.0F, 2.0F, 4.0F)
				.texOffs(36, 30).addBox(-1.0F, -0.8F, -6.4F, 2.0F, 1.0F, 1.0F)
				.texOffs(22, 30).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(46, 15).addBox(-3.5F, -2.0F, -2.0F, 7.0F, 5.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(0, 30).addBox(-3.9F, -1.0F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(0, 30).addBox(1.9F, -1.0F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 23).addBox(-2.0F, -6.0F, -0.5F, 4.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(-1.7F, -3.0F, -1.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(24, 23).addBox(-2.0F, -6.0F, -0.5F, 4.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(1.7F, -3.0F, -1.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(48, 23).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(16, 15).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(8, 30).addBox(-1.5F, 11.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.7F, 12.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(16, 15).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(8, 30).addBox(-1.5F, 11.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.7F, 12.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(16, 15).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(8, 30).addBox(-1.5F, 11.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.7F, 12.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(16, 15).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(8, 30).addBox(-1.5F, 11.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.7F, 12.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
