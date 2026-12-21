package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MedusaLayer {
	private MedusaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-3.0F, -9.0F, -3.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(0, 31).addBox(-5.0F, -8.0F, -5.0F, 10.0F, 1.0F, 10.0F)
				.texOffs(0, 17).addBox(-6.0F, -7.0F, -6.0F, 12.0F, 2.0F, 12.0F)
				.texOffs(0, 0).addBox(-7.0F, -5.0F, -7.0F, 14.0F, 3.0F, 14.0F)
				.texOffs(64, 31).addBox(-4.0F, -4.5F, -4.0F, 8.0F, 1.0F, 8.0F)
				.texOffs(24, 42).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("skirt", CubeListBuilder.create()
				.texOffs(56, 0).addBox(-7.0F, 0.0F, -7.0F, 14.0F, 1.0F, 14.0F)
				.texOffs(48, 17).addBox(-6.0F, 1.0F, -6.0F, 12.0F, 2.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tentacles_0", CubeListBuilder.create()
				.texOffs(96, 17).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.03F))
				.texOffs(96, 17).addBox(-6.0F, 0.0F, 6.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("tentacles_1", CubeListBuilder.create()
				.texOffs(40, 31).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 10.0F, 0.0F, new CubeDeformation(0.03F))
				.texOffs(40, 31).addBox(-6.0F, 0.0F, 6.0F, 12.0F, 10.0F, 0.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("tentacles_2", CubeListBuilder.create()
				.texOffs(104, 31).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 8.0F, 0.0F)
				.texOffs(104, 31).addBox(-4.0F, 0.0F, 4.0F, 8.0F, 8.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("tentacles_3", CubeListBuilder.create()
				.texOffs(104, 31).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 8.0F, 0.0F)
				.texOffs(104, 31).addBox(-4.0F, 0.0F, 4.0F, 8.0F, 8.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
		PartDefinition p7 = p2.addOrReplaceChild("arm_0", CubeListBuilder.create()
				.texOffs(96, 31).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 9.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p2.addOrReplaceChild("arm_1", CubeListBuilder.create()
				.texOffs(40, 42).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 7.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition p9 = p2.addOrReplaceChild("arm_2", CubeListBuilder.create()
				.texOffs(120, 31).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 8.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition p10 = p2.addOrReplaceChild("arm_3", CubeListBuilder.create()
				.texOffs(48, 42).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
