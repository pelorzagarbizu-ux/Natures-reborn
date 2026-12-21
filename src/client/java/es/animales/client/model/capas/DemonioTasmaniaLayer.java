package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class DemonioTasmaniaLayer {
	private DemonioTasmaniaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -7.0F, 7.0F, 7.0F, 5.0F)
				.texOffs(24, 12).addBox(-3.0F, -3.2F, -2.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(0, 23).addBox(-3.5F, -3.7F, 3.0F, 7.0F, 7.0F, 4.0F)
				.texOffs(24, 0).addBox(-2.5F, 3.0F, -6.0F, 5.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(12, 34).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 7.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(24, 34).addBox(-4.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(24, 34).addBox(3.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(32, 34).addBox(-2.0F, -0.5F, -8.0F, 4.0F, 2.0F, 3.0F)
				.texOffs(22, 23).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 16.5F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(46, 34).addBox(-1.5F, 0.0F, -3.3F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(26, 40).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, -3.0F, -1.8F, 0.0F, 0.0F, -0.384F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(26, 40).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, -3.0F, -1.8F, 0.0F, 0.0F, 0.384F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(14, 40).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 40).addBox(-1.5F, 4.0F, -2.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-2.5F, 19.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(14, 40).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 40).addBox(-1.5F, 4.0F, -2.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(2.5F, 19.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(14, 40).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 40).addBox(-1.5F, 4.0F, -2.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-2.5F, 19.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(14, 40).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 40).addBox(-1.5F, 4.0F, -2.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(2.5F, 19.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
