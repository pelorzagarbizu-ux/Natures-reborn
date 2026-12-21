package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EquidnaLayer {
	private EquidnaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -2.5F, -5.0F, 7.0F, 5.0F, 10.0F)
				.texOffs(0, 15).addBox(-4.0F, -3.5F, -4.5F, 8.0F, 3.0F, 9.0F)
				.texOffs(0, 27).addBox(-3.0F, 2.5F, -4.5F, 6.0F, 1.0F, 9.0F)
				.texOffs(34, 15).addBox(0.0F, -5.5F, -5.0F, 0.0F, 2.0F, 10.0F)
				.texOffs(0, 42).addBox(-4.0F, -5.5F, -3.0F, 8.0F, 2.0F, 0.0F)
				.texOffs(0, 42).addBox(-4.0F, -5.5F, 0.0F, 8.0F, 2.0F, 0.0F)
				.texOffs(0, 42).addBox(-4.0F, -5.5F, 3.0F, 8.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("egg", CubeListBuilder.create()
				.texOffs(36, 37).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 27).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(30, 27).addBox(-0.5F, -0.5F, -8.5F, 1.0F, 1.0F, 6.0F)
				.texOffs(26, 37).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(46, 37).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(14, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 37).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, 22.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(14, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 37).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, 22.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(14, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(0, 37).addBox(-1.5F, 1.0F, -0.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, 22.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(14, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(0, 37).addBox(-1.5F, 1.0F, -0.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, 22.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
