package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CastorLayer {
	private CastorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-3.5F, -3.0F, -6.0F, 7.0F, 6.0F, 6.0F)
				.texOffs(0, 0).addBox(-4.5F, -4.0F, -1.0F, 9.0F, 8.0F, 7.0F)
				.texOffs(90, 0).addBox(-3.5F, -4.0F, -5.0F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.03F))
				.texOffs(58, 0).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.03F))
				.texOffs(82, 15).addBox(-4.5F, -2.0F, -5.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(82, 15).addBox(3.5F, -2.0F, -5.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(18, 15).addBox(-5.3F, -1.0F, 0.5F, 1.0F, 4.0F, 4.0F)
				.texOffs(18, 15).addBox(4.3F, -1.0F, 0.5F, 1.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 24).addBox(-2.0F, -0.5F, 0.0F, 4.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 6.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-4.0F, -0.5F, 0.0F, 8.0F, 1.0F, 5.0F)
				.texOffs(28, 24).addBox(-3.0F, -0.5F, 5.0F, 6.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(98, 15).addBox(-2.0F, -0.5F, -6.0F, 4.0F, 3.0F, 2.0F)
				.texOffs(78, 24).addBox(-1.0F, -0.3F, -6.7F, 2.0F, 1.0F, 1.0F)
				.texOffs(64, 24).addBox(-1.0F, 2.3F, -5.6F, 2.0F, 2.0F, 1.0F)
				.texOffs(90, 15).addBox(-3.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(90, 15).addBox(2.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(110, 15).addBox(-2.0F, -3.0F, -3.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 24).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(22, 24).addBox(-2.9F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(22, 24).addBox(1.9F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 17.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(90, 24).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.3F, -2.2F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(90, 24).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.3F, -2.2F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(14, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(56, 24).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(84, 24).addBox(-1.0F, 2.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(14, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(56, 24).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(84, 24).addBox(-1.0F, 2.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(70, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(54, 15).addBox(-1.5F, 3.0F, -3.5F, 3.0F, 1.0F, 5.0F)
				.texOffs(70, 24).addBox(-1.5F, 3.0F, -4.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 20.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(70, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(54, 15).addBox(-1.5F, 3.0F, -3.5F, 3.0F, 1.0F, 5.0F)
				.texOffs(70, 24).addBox(-1.5F, 3.0F, -4.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 20.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
