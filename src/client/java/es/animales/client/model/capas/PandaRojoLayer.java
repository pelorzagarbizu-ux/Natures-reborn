package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PandaRojoLayer {
	private PandaRojoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 4.0F)
				.texOffs(90, 0).addBox(-3.5F, -3.5F, -1.0F, 7.0F, 7.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(22, 0).addBox(-3.7F, -3.9F, 2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.2F))
				.texOffs(68, 0).addBox(-1.0F, -4.4F, -4.0F, 2.0F, 1.0F, 9.0F)
				.texOffs(0, 19).addBox(-3.0F, 0.1F, -5.6F, 6.0F, 3.0F, 3.0F)
				.texOffs(56, 19).addBox(-4.2F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(56, 19).addBox(3.2F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(104, 11).addBox(-4.5F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.09F))
				.texOffs(104, 11).addBox(3.5F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 11).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 5.0F)
				.texOffs(40, 11).addBox(-2.0F, -2.0F, 1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -2.5F, 5.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(56, 11).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(32, 19).addBox(-1.5F, -1.5F, 4.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 6.0F, 4.0F)
				.texOffs(0, 25).addBox(-2.0F, 0.5F, -5.8F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(54, 25).addBox(-1.5F, 0.5F, -6.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(82, 19).addBox(-4.8F, 0.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(82, 19).addBox(3.8F, 0.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(32, 25).addBox(-5.2F, 1.6F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(32, 25).addBox(4.2F, 1.6F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(90, 19).addBox(-3.3F, -3.9F, -3.5F, 6.0F, 1.0F, 3.0F)
				.texOffs(108, 19).addBox(-2.5F, -4.0F, -3.5F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(38, 25).addBox(-4.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(38, 25).addBox(3.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(0, 11).addBox(-5.0F, -2.5F, -2.0F, 10.0F, 6.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(64, 19).addBox(-5.4F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(64, 19).addBox(3.4F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 16.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(72, 19).addBox(-2.0F, -4.0F, -0.5F, 4.0F, 4.0F, 1.0F)
				.texOffs(24, 25).addBox(-1.5F, -3.2F, -1.0F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.4F, -3.5F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(72, 19).addBox(-2.0F, -4.0F, -0.5F, 4.0F, 4.0F, 1.0F)
				.texOffs(24, 25).addBox(-1.5F, -3.2F, -1.0F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.4F, -3.5F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 19).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(18, 19).addBox(-1.5F, 3.0F, -2.0F, 3.0F, 2.0F, 4.0F)
				.texOffs(44, 25).addBox(-1.5F, 5.0F, -3.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.4F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(44, 19).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(18, 19).addBox(-1.5F, 3.0F, -2.0F, 3.0F, 2.0F, 4.0F)
				.texOffs(44, 25).addBox(-1.5F, 5.0F, -3.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.4F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(72, 11).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(12, 25).addBox(-1.5F, 3.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(88, 11).addBox(-1.5F, 4.0F, -3.5F, 3.0F, 2.0F, 5.0F)
				.texOffs(44, 25).addBox(-1.5F, 5.0F, -4.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.8F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(72, 11).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(12, 25).addBox(-1.5F, 3.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(88, 11).addBox(-1.5F, 4.0F, -3.5F, 3.0F, 2.0F, 5.0F)
				.texOffs(44, 25).addBox(-1.5F, 5.0F, -4.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.8F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
