package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PavoRealLayer {
	private PavoRealLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(26, 18).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F),
			PartPose.offsetAndRotation(-2.5F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(26, 18).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F),
			PartPose.offsetAndRotation(2.5F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(12, 31).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("train", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, -1.5F, 3.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("feather_0", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3142F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("feather_1", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.05F, 0.0F, 0.0F, -0.2094F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("feather_2", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, 0.0F, -0.1047F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("feather_3", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p5.addOrReplaceChild("feather_4", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, 0.0F, 0.0F, 0.1047F, 0.0F));
		PartDefinition p11 = p5.addOrReplaceChild("feather_5", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 0.0F, 0.0F, 0.2094F, 0.0F));
		PartDefinition p12 = p5.addOrReplaceChild("feather_6", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, 0.0F, 0.0F, 0.3142F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, -3.5F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(42, 31).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p14.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(32, 31).addBox(-2.5F, -3.0F, 0.0F, 5.0F, 3.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -0.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(50, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F)
				.texOffs(22, 31).addBox(-1.0F, 6.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.2F, 17.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(50, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F)
				.texOffs(22, 31).addBox(-1.0F, 6.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.2F, 17.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
