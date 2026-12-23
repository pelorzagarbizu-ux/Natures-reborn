package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TejonLayer {
	private TejonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-3.5F, -3.25F, -7.5F, 7.0F, 6.0F, 7.5F)
				.texOffs(0, 0).addBox(-4.0F, -3.75F, -0.5F, 8.0F, 7.0F, 8.0F)
				.texOffs(0, 25).addBox(-2.75F, -4.25F, 0.5F, 5.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(21, 25).addBox(-1.25F, -0.75F, -0.5F, 2.5F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 7.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(32, 37).addBox(-1.0F, -0.75F, -0.25F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.875F, -2.75F, -4.5F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(33, 25).addBox(-1.5F, -0.75F, -7.25F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 19.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 37).addBox(-0.75F, -1.25F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-2.3F, -2.3F, -0.8F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(45, 37).addBox(-0.75F, -1.25F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(2.3F, -2.3F, -0.8F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(45, 25).addBox(-1.375F, -2.0F, -1.25F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-2.4F, 20.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 31).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 37).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.375F, -2.0F, -1.25F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(2.4F, 20.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 31).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 37).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(22, 15).addBox(-1.5F, -2.0F, -1.75F, 3.0F, 3.5F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, 20.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 31).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(12, 31).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(36, 15).addBox(-1.5F, -2.0F, -1.75F, 3.0F, 3.5F, 4.0F),
			PartPose.offsetAndRotation(2.6F, 20.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(25, 31).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
