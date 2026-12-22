package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JaguarLayer {
	private JaguarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.0F, -9.0F, 9.0F, 9.5F, 8.5F)
				.texOffs(93, 0).addBox(-4.0F, -4.25F, -0.5F, 8.0F, 8.5F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(35, 0).addBox(-4.25F, -4.75F, 4.0F, 8.5F, 9.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(100, 18).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 9.0F, -0.6632F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(111, 32).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(63, 0).addBox(-4.25F, -4.25F, -5.5F, 8.5F, 7.5F, 6.5F)
				.texOffs(15, 41).addBox(-5.0F, -0.25F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(23, 41).addBox(4.0F, -0.25F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(96, 32).addBox(-2.25F, -0.5F, -8.25F, 4.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 41).addBox(-1.75F, 0.5F, -3.25F, 3.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(31, 41).addBox(-1.25F, -1.5F, -0.5F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.0F, -2.6F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(38, 41).addBox(-1.25F, -1.5F, -0.5F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.0F, -2.6F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(38, 18).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(-2.8F, 13.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(72, 18).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(24, 32).addBox(-2.125F, 0.0F, -2.75F, 4.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(55, 18).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(2.8F, 13.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(86, 18).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-2.125F, 0.0F, -2.75F, 4.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.0F, -3.0F, -2.75F, 4.0F, 8.0F, 5.5F),
			PartPose.offsetAndRotation(-2.6F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(60, 32).addBox(-2.125F, 0.0F, -2.75F, 4.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(19, 18).addBox(-2.0F, -3.0F, -2.75F, 4.0F, 8.0F, 5.5F),
			PartPose.offsetAndRotation(2.6F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 32).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(78, 32).addBox(-2.125F, 0.0F, -2.75F, 4.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
