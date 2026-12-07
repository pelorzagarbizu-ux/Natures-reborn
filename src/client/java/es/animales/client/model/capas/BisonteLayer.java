package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BisonteLayer {
	private BisonteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7.5F, -8.0F, -12.0F, 15.0F, 15.0F, 12.0F)
				.texOffs(66, 27).addBox(-6.5F, -11.5F, -11.0F, 13.0F, 5.0F, 9.0F)
				.texOffs(74, 57).addBox(-5.0F, -13.0F, -9.5F, 10.0F, 2.0F, 6.0F)
				.texOffs(54, 0).addBox(-6.0F, -6.0F, 0.0F, 12.0F, 12.0F, 13.0F)
				.texOffs(34, 27).addBox(-6.4F, -7.0F, -0.5F, 13.0F, 13.0F, 3.0F)
				.texOffs(66, 44).addBox(-5.0F, 6.0F, -11.0F, 10.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(62, 44).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 10.0F, 1.0F)
				.texOffs(18, 67).addBox(-1.5F, 9.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 13.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-5.0F, -5.0F, -7.0F, 10.0F, 10.0F, 7.0F)
				.texOffs(0, 57).addBox(-5.5F, -7.0F, -6.5F, 11.0F, 4.0F, 6.0F)
				.texOffs(106, 57).addBox(-3.5F, 1.0F, -9.5F, 7.0F, 4.0F, 3.0F)
				.texOffs(34, 57).addBox(-3.5F, 5.0F, -7.0F, 7.0F, 5.0F, 5.0F)
				.texOffs(0, 67).addBox(-2.5F, 5.0F, -6.5F, 5.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -12.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(30, 67).addBox(-2.0F, -0.5F, -0.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 67).addBox(-2.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-5.0F, -3.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(30, 67).addBox(0.0F, -0.5F, -0.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 67).addBox(1.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(5.0F, -3.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 7.0F, 6.0F)
				.texOffs(58, 57).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-4.5F, 13.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 7.0F, 6.0F)
				.texOffs(58, 57).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(4.5F, 13.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(24, 44).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(46, 44).addBox(-1.8F, 4.5F, -1.8F, 4.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(-3.8F, 12.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(24, 44).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(46, 44).addBox(-1.8F, 4.5F, -1.8F, 4.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(3.8F, 12.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
