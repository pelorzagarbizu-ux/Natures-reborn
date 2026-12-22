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
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -9.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(32, 0).addBox(-4.3F, -4.2F, -1.0F, 9.0F, 8.0F, 6.0F)
				.texOffs(62, 0).addBox(-4.0F, -4.3F, 5.0F, 8.0F, 8.0F, 5.0F)
				.texOffs(0, 16).addBox(-3.0F, 3.5F, -6.0F, 6.0F, 1.0F, 10.0F)
				.texOffs(8, 27).addBox(-3.0F, -4.6F, -7.5F, 6.0F, 1.0F, 5.0F)
				.texOffs(48, 27).addBox(-3.5F, -3.0F, -9.6F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(72, 27).addBox(-3.0F, 3.6F, -7.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(108, 0).addBox(-1.7F, 0.0F, -1.7F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.2F)),
			PartPose.offsetAndRotation(0.0F, -2.5F, 10.0F, 1.3963F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(56, 16).addBox(-1.9F, 0.0F, -1.9F, 4.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-2.2F, 0.0F, -2.2F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F)),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(32, 16).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(118, 16).addBox(-4.3F, -0.5F, -4.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(0, 27).addBox(3.3F, -0.5F, -4.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(112, 27).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 3.0F, 2.0F)
				.texOffs(16, 34).addBox(-5.0F, 1.0F, -6.5F, 10.0F, 2.0F, 0.0F)
				.texOffs(92, 27).addBox(-3.0F, -3.5F, -4.5F, 6.0F, 1.0F, 4.0F)
				.texOffs(64, 27).addBox(-3.9F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(64, 27).addBox(2.9F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 10.5F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(10, 34).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -3.0F, -2.0F, 0.0F, 0.0F, -0.2618F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 34).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -3.0F, -2.0F, 0.0F, 0.0F, 0.2618F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(106, 16).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(30, 27).addBox(-2.2F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.6F, 16.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(106, 16).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(30, 27).addBox(-2.2F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.6F, 16.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(72, 16).addBox(-2.0F, -1.5F, -2.2F, 4.0F, 5.0F, 5.0F)
				.texOffs(106, 16).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(30, 27).addBox(-2.2F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.6F, 16.5F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(72, 16).addBox(-2.0F, -1.5F, -2.2F, 4.0F, 5.0F, 5.0F)
				.texOffs(106, 16).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(30, 27).addBox(-2.2F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.6F, 16.5F, 7.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
