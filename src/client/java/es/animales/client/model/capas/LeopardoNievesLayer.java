package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoNievesLayer {
	private LeopardoNievesLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -9.0F, 8.0F, 8.0F, 9.0F)
				.texOffs(34, 0).addBox(-4.125F, -3.75F, 0.0F, 8.0F, 8.0F, 6.0F)
				.texOffs(90, 0).addBox(-4.0F, -4.25F, 5.0F, 8.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(116, 0).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 8.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 10.0F, 1.3963F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(52, 17).addBox(-1.75F, -0.25F, -1.75F, 3.5F, 7.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(36, 17).addBox(-2.0F, -0.25F, -2.0F, 4.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(62, 0).addBox(-4.0F, -3.5F, -5.0F, 8.0F, 6.5F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(104, 28).addBox(-4.75F, 0.0F, -3.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(112, 28).addBox(3.75F, 0.0F, -3.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 36).addBox(-2.0F, -0.5F, -7.0F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(12, 36).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 36).addBox(-1.25F, -1.5F, -0.5F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, -3.2F, -2.4F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(31, 36).addBox(-1.25F, -1.5F, -0.5F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, -3.2F, -2.4F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(66, 17).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(98, 17).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 28).addBox(-2.25F, 0.0F, -3.0F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(82, 17).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(2.6F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 28).addBox(-2.25F, 0.0F, -3.0F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(-2.6F, 16.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(66, 28).addBox(-2.25F, 0.0F, -3.0F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(2.6F, 16.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 28).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(85, 28).addBox(-2.25F, 0.0F, -3.0F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
