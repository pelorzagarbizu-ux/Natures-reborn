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
				.texOffs(26, 17).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 3.0F)
				.texOffs(0, 17).addBox(-2.0F, -2.5F, -1.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(46, 17).addBox(-2.0F, 1.5F, -1.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F)
				.texOffs(42, 0).addBox(-1.5F, 0.0F, 0.5F, 1.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-2.5F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(42, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F)
				.texOffs(42, 0).addBox(0.5F, 0.0F, 0.5F, 1.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(2.5F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 26).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(6, 31).addBox(-2.0F, -1.5F, 1.0F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("train", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, -1.5F, 3.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("feather_0", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3491F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("feather_1", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, -0.05F, 0.0F, 0.0F, -0.2618F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("feather_2", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, 0.0F, -0.1745F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("feather_3", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.15F, 0.0F, 0.0F, -0.0873F, 0.0F));
		PartDefinition p10 = p5.addOrReplaceChild("feather_4", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p5.addOrReplaceChild("feather_5", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 0.0F, 0.0F, 0.0873F, 0.0F));
		PartDefinition p12 = p5.addOrReplaceChild("feather_6", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, 0.0F, 0.0F, 0.1745F, 0.0F));
		PartDefinition p13 = p5.addOrReplaceChild("feather_7", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, -0.35F, 0.0F, 0.0F, 0.2618F, 0.0F));
		PartDefinition p14 = p5.addOrReplaceChild("feather_8", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.0F, 0.3491F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(0, 26).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, -3.5F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(12, 26).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p16.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(50, 26).addBox(-2.5F, -3.0F, 0.0F, 5.0F, 3.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -0.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(34, 26).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(42, 17).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(42, 26).addBox(-1.5F, 6.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(42, 26).addBox(-0.5F, 6.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(42, 26).addBox(0.5F, 6.0F, -2.5F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.2F, 17.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(34, 26).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(42, 17).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(42, 26).addBox(-1.5F, 6.0F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(42, 26).addBox(-0.5F, 6.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(42, 26).addBox(0.5F, 6.0F, -2.5F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.2F, 17.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
