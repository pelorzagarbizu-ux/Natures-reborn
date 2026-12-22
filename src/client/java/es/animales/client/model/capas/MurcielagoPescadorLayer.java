package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MurcielagoPescadorLayer {
	private MurcielagoPescadorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 6.0F)
				.texOffs(40, 19).addBox(-2.5F, -1.5F, -3.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(0, 25).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(48, 25).addBox(-1.0F, 0.5F, -3.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(36, 19).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(14, 31).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(60, 25).addBox(-1.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(36, 19).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1047F, 0.0F, 0.2793F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(36, 19).addBox(0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(14, 31).addBox(0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(60, 25).addBox(0.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(36, 19).addBox(0.5F, 0.0F, 0.0F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1047F, 0.0F, -0.2793F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 25).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(56, 29).addBox(-1.5F, 0.5F, -3.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(0, 31).addBox(-1.5F, 1.5F, -3.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(38, 25).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 20.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(8, 31).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 25).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(18, 31).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(22, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, -1.5F, -0.5F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p10 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 25).addBox(0.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(18, 31).addBox(0.5F, -3.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(22, 31).addBox(0.5F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, -1.5F, -0.5F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p11 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(26, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 25).addBox(-1.0F, 1.0F, -2.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(30, 31).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(30, 31).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.0F, 22.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(26, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 25).addBox(-1.0F, 1.0F, -2.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(30, 31).addBox(-1.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(30, 31).addBox(0.0F, 1.5F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.0F, 22.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-6.0F, -0.25F, -2.0F, 6.0F, 1.0F, 7.0F)
				.texOffs(0, 29).addBox(-6.0F, -0.5F, -2.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.0F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(26, 11).addBox(-6.0F, 0.0F, -2.0F, 6.0F, 0.0F, 6.0F)
				.texOffs(14, 29).addBox(-6.0F, -0.3F, -2.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(0, 11).addBox(0.0F, -0.25F, -2.0F, 6.0F, 1.0F, 7.0F)
				.texOffs(28, 29).addBox(0.0F, -0.5F, -2.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.0F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(0, 19).addBox(0.0F, 0.0F, -2.0F, 6.0F, 0.0F, 6.0F)
				.texOffs(42, 29).addBox(0.0F, -0.3F, -2.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
