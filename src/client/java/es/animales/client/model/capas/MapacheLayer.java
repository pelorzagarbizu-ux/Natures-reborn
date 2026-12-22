package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MapacheLayer {
	private MapacheLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(29, 0).addBox(-3.5F, -3.25F, -5.0F, 7.0F, 6.5F, 5.0F)
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -0.5F, 8.0F, 7.5F, 6.5F)
				.texOffs(0, 33).addBox(-2.5F, -4.75F, 0.5F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 14).addBox(-1.75F, -1.75F, -0.5F, 3.5F, 3.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 5.5F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(45, 14).addBox(-1.75F, -1.75F, -0.25F, 3.5F, 3.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-4.0F, -3.25F, -4.0F, 8.0F, 6.0F, 5.0F)
				.texOffs(16, 38).addBox(-4.75F, 0.5F, -2.5F, 1.0F, 2.0F, 2.5F)
				.texOffs(23, 38).addBox(3.75F, 0.5F, -2.5F, 1.0F, 2.0F, 2.5F)
				.texOffs(46, 33).addBox(-1.5F, 0.25F, -6.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(52, 38).addBox(-1.25F, -1.75F, -0.5F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -2.8F, -1.6F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 43).addBox(-1.25F, -1.75F, -0.5F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -2.8F, -1.6F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-1.25F, -0.5F, -1.25F, 2.5F, 3.5F, 2.5F),
			PartPose.offsetAndRotation(-2.2F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(36, 25).addBox(-1.25F, -0.5F, -1.25F, 2.5F, 3.5F, 2.5F),
			PartPose.offsetAndRotation(2.2F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 38).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 38).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.375F, -1.0F, -1.75F, 3.0F, 4.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 25).addBox(-1.125F, -1.0F, -1.25F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 33).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(13, 25).addBox(-1.375F, -1.0F, -1.75F, 3.0F, 4.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(55, 25).addBox(-1.125F, -1.0F, -1.25F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 33).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
