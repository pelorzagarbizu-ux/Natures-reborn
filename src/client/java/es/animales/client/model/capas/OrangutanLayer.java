package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrangutanLayer {
	private OrangutanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -11.0F, -3.5F, 10.0F, 11.0F, 7.0F)
				.texOffs(38, 28).addBox(-4.0F, -6.5F, -4.5F, 8.0F, 6.0F, 1.0F)
				.texOffs(8, 28).addBox(-4.5F, -11.8F, -3.0F, 9.0F, 1.0F, 6.0F)
				.texOffs(24, 18).addBox(-5.5F, -10.0F, -3.0F, 1.0F, 5.0F, 5.0F)
				.texOffs(24, 18).addBox(4.5F, -10.0F, -3.0F, 1.0F, 5.0F, 5.0F)
				.texOffs(86, 18).addBox(-5.5F, -6.0F, -4.0F, 11.0F, 7.0F, 1.0F)
				.texOffs(0, 18).addBox(-5.5F, -7.0F, 3.0F, 11.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-3.5F, -6.5F, -2.5F, 7.0F, 7.0F, 5.0F)
				.texOffs(96, 28).addBox(-2.0F, -3.5F, -4.5F, 4.0F, 3.0F, 2.0F)
				.texOffs(0, 28).addBox(-5.5F, -5.5F, -3.5F, 2.0F, 6.0F, 2.0F)
				.texOffs(0, 28).addBox(3.5F, -5.5F, -3.5F, 2.0F, 6.0F, 2.0F)
				.texOffs(58, 18).addBox(-4.0F, -7.6F, -3.0F, 8.0F, 2.0F, 6.0F)
				.texOffs(0, 36).addBox(-2.0F, -0.8F, -4.4F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(110, 18).addBox(-3.8F, -5.5F, 1.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 8.2F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(18, 36).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(18, 36).addBox(0.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F)
				.texOffs(36, 18).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(68, 28).addBox(-2.0F, 11.0F, -1.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(10, 36).addBox(-2.0F, 13.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(10, 36).addBox(-0.5F, 13.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(10, 36).addBox(1.0F, 13.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(14, 36).addBox(-2.5F, 12.0F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(48, 18).addBox(-2.5F, 2.0F, -2.5F, 5.0F, 9.0F, 0.0F),
			PartPose.offsetAndRotation(-7.0F, 9.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("umbrella", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 0.0F, 12.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F)
				.texOffs(36, 18).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(68, 28).addBox(-2.0F, 11.0F, -1.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(10, 36).addBox(-2.0F, 13.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(10, 36).addBox(-0.5F, 13.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(10, 36).addBox(1.0F, 13.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(14, 36).addBox(1.5F, 12.0F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(48, 18).addBox(-2.5F, 2.0F, -2.5F, 5.0F, 9.0F, 0.0F),
			PartPose.offsetAndRotation(7.0F, 9.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(56, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(108, 28).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(82, 28).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(-3.0F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(56, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(108, 28).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(82, 28).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(3.0F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
