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
				.texOffs(22, 0).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(20, 10).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(42, 0).addBox(-3.2F, -3.4F, 2.0F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.2F))
				.texOffs(0, 0).addBox(-1.0F, -3.9F, -4.0F, 2.0F, 1.0F, 9.0F)
				.texOffs(40, 19).addBox(-2.5F, 0.6F, -5.6F, 5.0F, 3.0F, 3.0F)
				.texOffs(36, 27).addBox(-3.7F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(36, 27).addBox(2.7F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(32, 19).addBox(-4.0F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 19).addBox(3.0F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(38, 10).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 5.0F)
				.texOffs(0, 19).addBox(-2.0F, -2.0F, 1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -2.0F, 5.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(16, 19).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, -1.5F, 4.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(42, 33).addBox(-1.5F, 0.5F, -5.8F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(26, 38).addBox(-1.0F, 0.5F, -6.6F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(54, 27).addBox(-3.8F, 0.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(54, 27).addBox(2.8F, 0.0F, -3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(0, 38).addBox(-4.2F, 1.6F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 38).addBox(3.2F, 1.6F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(8, 33).addBox(-3.3F, -2.9F, -3.5F, 6.0F, 1.0F, 3.0F)
				.texOffs(26, 33).addBox(-2.5F, -3.0F, -3.5F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(6, 38).addBox(-3.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(6, 38).addBox(2.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(52, 33).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F)
				.texOffs(20, 38).addBox(-1.0F, -2.2F, -1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -2.5F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(52, 33).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F)
				.texOffs(20, 38).addBox(-1.0F, -2.2F, -1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -2.5F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(44, 27).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 2.0F, 3.0F)
				.texOffs(32, 38).addBox(-1.0F, 5.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(44, 27).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 2.0F, 3.0F)
				.texOffs(32, 38).addBox(-1.0F, 5.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(12, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(12, 38).addBox(-1.0F, 3.0F, -0.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(24, 27).addBox(-1.0F, 4.0F, -3.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(32, 38).addBox(-1.0F, 5.0F, -4.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(12, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(12, 38).addBox(-1.0F, 3.0F, -0.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(24, 27).addBox(-1.0F, 4.0F, -3.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(32, 38).addBox(-1.0F, 5.0F, -4.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
