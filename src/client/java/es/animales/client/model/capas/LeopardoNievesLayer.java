package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoNievesLayer {
	private LeopardoNievesLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -4.5F, -9.0F, 10.0F, 9.0F, 8.0F)
				.texOffs(36, 0).addBox(-5.3F, -4.7F, -1.0F, 11.0F, 9.0F, 6.0F)
				.texOffs(70, 0).addBox(-5.0F, -4.8F, 5.0F, 10.0F, 9.0F, 5.0F)
				.texOffs(36, 17).addBox(-4.0F, 3.0F, -6.0F, 8.0F, 1.0F, 10.0F)
				.texOffs(100, 29).addBox(-4.0F, -5.1F, -7.5F, 8.0F, 1.0F, 5.0F)
				.texOffs(0, 39).addBox(-4.5F, -3.5F, -9.6F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(36, 39).addBox(-4.0F, 3.1F, -7.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 17).addBox(-1.7F, 0.0F, -1.7F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.2F)),
			PartPose.offsetAndRotation(0.0F, -2.5F, 10.0F, 1.3963F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(94, 17).addBox(-1.9F, 0.0F, -1.9F, 4.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.2F, 0.0F, -2.2F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F)),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(100, 0).addBox(-4.5F, -4.0F, -5.0F, 9.0F, 7.0F, 5.0F)
				.texOffs(84, 29).addBox(-5.3F, -0.5F, -4.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(92, 29).addBox(4.3F, -0.5F, -4.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(80, 39).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 3.0F, 2.0F)
				.texOffs(0, 45).addBox(-5.0F, 1.0F, -6.5F, 10.0F, 2.0F, 0.0F)
				.texOffs(60, 39).addBox(-3.0F, -4.5F, -4.5F, 6.0F, 1.0F, 4.0F)
				.texOffs(20, 39).addBox(-4.9F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(20, 39).addBox(3.9F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 29).addBox(-5.5F, -3.0F, -3.0F, 11.0F, 7.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(28, 39).addBox(-5.9F, 0.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(28, 39).addBox(3.9F, 0.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 10.5F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(102, 39).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(94, 39).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.4F, -4.0F, -2.0F, 0.0F, 0.0F, -0.2618F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(94, 39).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.4F, -4.0F, -2.0F, 0.0F, 0.0F, 0.2618F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(28, 29).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(48, 29).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(64, 29).addBox(-2.25F, 5.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 16.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(28, 29).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(48, 29).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(64, 29).addBox(-2.25F, 5.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 16.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(72, 17).addBox(-2.5F, -1.5F, -2.7F, 5.0F, 5.0F, 6.0F)
				.texOffs(48, 29).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(64, 29).addBox(-2.25F, 5.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 16.5F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(72, 17).addBox(-2.5F, -1.5F, -2.7F, 5.0F, 5.0F, 6.0F)
				.texOffs(48, 29).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(64, 29).addBox(-2.25F, 5.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 16.5F, 7.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
