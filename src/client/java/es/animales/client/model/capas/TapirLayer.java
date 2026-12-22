package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TapirLayer {
	private TapirLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-5.5F, -5.5F, -9.0F, 11.0F, 11.0F, 9.0F)
				.texOffs(0, 0).addBox(-5.7F, -6.0F, 0.0F, 11.0F, 12.0F, 9.0F, new CubeDeformation(0.1F))
				.texOffs(22, 21).addBox(-4.5F, -7.3F, -4.0F, 9.0F, 2.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(72, 33).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, 9.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(80, 0).addBox(-4.0F, -4.5F, -6.0F, 8.0F, 8.0F, 7.0F)
				.texOffs(0, 33).addBox(-3.0F, -0.3F, -9.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(78, 21).addBox(-0.5F, -5.8F, -4.5F, 1.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -8.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(62, 33).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.8F, -4.5F, -0.5F, 0.0F, -0.1396F, -0.3142F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(62, 33).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.8F, -4.5F, -0.5F, 0.0F, 0.1396F, 0.3142F));
		PartDefinition p6 = p3.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(50, 33).addBox(-1.5F, -0.8F, -3.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, -9.2F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 21).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(18, 33).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(92, 21).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.7F, 16.0F, -6.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 21).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(18, 33).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(92, 21).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.7F, 16.0F, -6.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(34, 33).addBox(-2.0F, 4.0F, -1.6F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(92, 21).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.7F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(34, 33).addBox(-2.0F, 4.0F, -1.6F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(92, 21).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.7F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
