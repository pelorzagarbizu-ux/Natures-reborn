package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PangolinLayer {
	private PangolinLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(39, 0).addBox(-2.5F, -2.5F, -5.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 0).addBox(-3.0F, -3.5F, -1.5F, 6.0F, 6.0F, 4.0F)
				.texOffs(20, 0).addBox(-2.75F, -3.0F, 2.25F, 5.5F, 5.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-2.375F, -1.6F, -0.25F, 5.0F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 5.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(35, 10).addBox(-2.0F, -1.3F, -0.25F, 4.0F, 2.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(11, 18).addBox(-1.5F, -1.0F, -0.25F, 3.0F, 2.0F, 4.0F)
				.texOffs(0, 30).addBox(-0.875F, -0.7F, 3.5F, 2.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(19, 10).addBox(-1.875F, -1.75F, -3.0F, 4.0F, 3.5F, 4.0F)
				.texOffs(43, 18).addBox(-1.125F, -0.4F, -5.25F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.75F, -4.75F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(8, 30).addBox(-0.25F, -0.6F, -0.4F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, -0.4F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(11, 30).addBox(-0.25F, -0.6F, -0.4F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.9F, -0.4F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(25, 18).addBox(-1.125F, -1.5F, -1.1F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-1.9F, 19.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 25).addBox(-0.9F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(53, 18).addBox(-1.05F, 0.0F, -2.0F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(34, 18).addBox(-1.125F, -1.5F, -1.1F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(1.9F, 19.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 25).addBox(-0.9F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.05F, 0.0F, -2.0F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(52, 10).addBox(-1.25F, -1.75F, -1.4F, 2.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-2.1F, 19.25F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 25).addBox(-1.1F, 0.0F, -1.6F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.25F, -1.75F, -1.4F, 2.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(2.1F, 19.25F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 25).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 25).addBox(-1.1F, 0.0F, -1.6F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
