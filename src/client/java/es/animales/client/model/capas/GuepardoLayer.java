package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GuepardoLayer {
	private GuepardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -8.0F, 7.0F, 7.0F, 7.0F)
				.texOffs(28, 0).addBox(-3.0F, -3.2F, -1.0F, 6.0F, 6.0F, 7.0F)
				.texOffs(12, 14).addBox(-3.5F, -3.6F, 6.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(0, 25).addBox(-3.0F, 0.5F, -8.0F, 6.0F, 4.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 25).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 10.0F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(12, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 14).addBox(-3.0F, -3.5F, -4.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(50, 34).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 2.0F, 2.0F)
				.texOffs(36, 34).addBox(-2.0F, -4.0F, -3.5F, 4.0F, 1.0F, 3.0F)
				.texOffs(24, 41).addBox(-3.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(24, 41).addBox(2.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 41).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(30, 41).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.3F, -3.4F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(30, 41).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.3F, -3.4F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(12, 41).addBox(-1.7F, 8.0F, -2.1F, 3.0F, 1.0F, 3.0F)
				.texOffs(24, 34).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-2.2F, 15.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(12, 41).addBox(-1.7F, 8.0F, -2.1F, 3.0F, 1.0F, 3.0F)
				.texOffs(24, 34).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(2.2F, 15.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(40, 25).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 34).addBox(-1.5F, 5.0F, -1.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(12, 41).addBox(-1.7F, 9.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.4F, 14.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(40, 25).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 34).addBox(-1.5F, 5.0F, -1.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(12, 41).addBox(-1.7F, 9.0F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.4F, 14.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
