package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MurcielagoHerraduraLayer {
	private MurcielagoHerraduraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 3.0F, 5.0F)
				.texOffs(0, 12).addBox(-2.0F, -1.5F, -2.5F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(12, 12).addBox(-1.5F, -2.0F, -1.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(42, 12).addBox(-1.0F, 0.5F, -3.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 7.0F)
				.texOffs(44, 0).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(20, 16).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 12).addBox(-1.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(44, 0).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1047F, 0.0F, 0.2793F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 7.0F)
				.texOffs(44, 0).addBox(0.5F, 0.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(20, 16).addBox(0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(54, 12).addBox(0.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(44, 0).addBox(0.5F, 0.0F, 0.0F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1047F, 0.0F, -0.2793F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 16).addBox(-1.5F, -0.5F, -3.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(24, 16).addBox(-1.5F, 0.5F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(24, 16).addBox(0.5F, 0.5F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(24, 12).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 20.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(8, 16).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(34, 12).addBox(-2.0F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F)
				.texOffs(14, 16).addBox(-1.5F, -3.0F, -0.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(28, 16).addBox(-1.0F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, -1.5F, -0.5F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p10 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(34, 12).addBox(0.0F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F)
				.texOffs(14, 16).addBox(0.5F, -3.0F, -0.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(28, 16).addBox(1.0F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, -1.5F, -0.5F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p11 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(32, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 12).addBox(-0.5F, 1.0F, -1.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(36, 16).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.0F, 22.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(32, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 12).addBox(-0.5F, 1.0F, -1.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(36, 16).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.0F, 22.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
