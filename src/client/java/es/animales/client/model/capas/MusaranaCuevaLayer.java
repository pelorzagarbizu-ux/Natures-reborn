package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MusaranaCuevaLayer {
	private MusaranaCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 6.0F)
				.texOffs(0, 0).addBox(-2.0F, -2.0F, -3.5F, 4.0F, 4.0F, 7.0F)
				.texOffs(14, 11).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(24, 11).addBox(-1.5F, -1.5F, 1.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(26, 18).addBox(-0.5F, -1.5F, -4.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(40, 18).addBox(-0.5F, 1.5F, -1.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(54, 11).addBox(-2.5F, -1.0F, 0.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(54, 11).addBox(1.5F, -1.0F, 0.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(0, 18).addBox(-2.5F, -1.0F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(0, 18).addBox(1.5F, -1.0F, -3.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 18).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(52, 18).addBox(-0.5F, -0.5F, 2.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(40, 0).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 11).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(18, 18).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(44, 11).addBox(-0.5F, 0.5F, -5.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(6, 23).addBox(-0.5F, -0.5F, -7.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 18).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(10, 23).addBox(-1.5F, 0.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 23).addBox(0.5F, 0.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 11).addBox(-1.5F, -1.5F, -3.5F, 3.0F, 3.0F, 4.0F)
				.texOffs(58, 18).addBox(-2.0F, 0.5F, -2.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(58, 18).addBox(1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(0, 23).addBox(-3.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 23).addBox(1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 23).addBox(-3.0F, 1.0F, -2.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 23).addBox(1.0F, 1.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 20.2F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(22, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(22, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 21.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(22, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(22, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 21.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(22, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(22, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 21.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 23).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 18).addBox(-1.0F, 1.5F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(22, 23).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(22, 23).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 21.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
