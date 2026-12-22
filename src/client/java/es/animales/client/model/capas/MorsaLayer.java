package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MorsaLayer {
	private MorsaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -6.0F, -8.0F, 12.0F, 12.0F, 13.0F)
				.texOffs(0, 38).addBox(-5.0F, -7.0F, -6.0F, 10.0F, 1.0F, 9.0F)
				.texOffs(0, 25).addBox(-6.5F, -2.0F, -7.0F, 13.0F, 2.0F, 11.0F)
				.texOffs(48, 25).addBox(-5.0F, -6.0F, -9.5F, 10.0F, 11.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("rear", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-4.5F, -4.0F, 0.0F, 9.0F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_hind_flipper", CubeListBuilder.create()
				.texOffs(84, 38).addBox(-2.0F, 0.0F, 0.0F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.0F, 3.0F, 6.0F, 0.0F, 0.4363F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_hind_flipper", CubeListBuilder.create()
				.texOffs(84, 38).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.0F, 3.0F, 6.0F, 0.0F, -0.4363F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-4.5F, -4.0F, -6.0F, 9.0F, 8.0F, 7.0F)
				.texOffs(42, 38).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 5.0F, 3.0F)
				.texOffs(100, 38).addBox(-2.0F, -1.0F, -9.6F, 4.0F, 1.0F, 1.0F)
				.texOffs(88, 25).addBox(-5.0F, -2.0F, -3.0F, 10.0F, 7.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 11.0F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(38, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 4.5F, -8.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(38, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 4.5F, -8.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(72, 25).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 7.0F, 5.0F)
				.texOffs(64, 38).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-5.5F, 17.0F, -5.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(72, 25).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 7.0F, 5.0F)
				.texOffs(64, 38).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(5.5F, 17.0F, -5.0F, 0.0F, 0.0F, -0.3491F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
