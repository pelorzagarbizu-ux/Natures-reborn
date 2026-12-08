package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BufaloLayer {
	private BufaloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.0F, -9.0F, 13.0F, 12.0F, 18.0F)
				.texOffs(0, 45).addBox(-6.0F, -8.0F, -8.0F, 12.0F, 4.0F, 8.0F)
				.texOffs(62, 0).addBox(-5.5F, -6.6F, -7.5F, 11.0F, 1.0F, 15.0F)
				.texOffs(40, 45).addBox(-6.0F, -5.0F, -9.6F, 12.0F, 9.0F, 1.0F)
				.texOffs(0, 30).addBox(-5.5F, 5.6F, -7.0F, 11.0F, 1.0F, 14.0F)
				.texOffs(0, 57).addBox(-3.0F, 4.0F, -9.5F, 6.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(86, 45).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 9.0F, 1.0F)
				.texOffs(112, 57).addBox(-1.0F, 8.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 9.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 30).addBox(-4.0F, -3.5F, -7.0F, 8.0F, 7.0F, 7.0F)
				.texOffs(102, 45).addBox(-3.5F, -4.0F, -6.5F, 7.0F, 1.0F, 6.0F)
				.texOffs(90, 45).addBox(-4.4F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(90, 45).addBox(3.4F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(20, 57).addBox(-3.0F, -0.5F, -10.0F, 6.0F, 4.0F, 3.0F)
				.texOffs(54, 57).addBox(-5.0F, -5.0F, -6.0F, 10.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, -9.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(10, 64).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F)
				.texOffs(18, 64).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(-3.5F, -3.5F, -3.5F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 64).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F)
				.texOffs(18, 64).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(3.5F, -3.5F, -3.5F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p6 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(98, 57).addBox(-4.0F, 0.0F, -1.5F, 4.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-5.0F, -4.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(0, 64).addBox(-3.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-4.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.2217F));
		PartDefinition p8 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(98, 57).addBox(0.0F, 0.0F, -1.5F, 4.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(5.0F, -4.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(0, 64).addBox(0.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(4.0F, 1.0F, 0.0F, 0.0F, 0.0F, -1.2217F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(38, 57).addBox(-2.3F, -1.5F, -2.3F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.3F))
				.texOffs(80, 30).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(82, 57).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-4.5F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(38, 57).addBox(-2.3F, -1.5F, -2.3F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.3F))
				.texOffs(80, 30).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(82, 57).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(4.5F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(66, 45).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(80, 30).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(82, 57).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-4.5F, 14.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(66, 45).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(80, 30).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(82, 57).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(4.5F, 14.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
