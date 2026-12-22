package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MurcielagoOrejudoLayer {
	private MurcielagoOrejudoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(34, 17).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(46, 17).addBox(-1.5F, -2.0F, -1.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(18, 23).addBox(-1.0F, 0.5F, -2.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(12, 17).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(36, 26).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 23).addBox(-1.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 6.0F, 4.0F)
				.texOffs(12, 17).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1047F, 0.0F, 0.2793F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(12, 17).addBox(0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(36, 26).addBox(0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(30, 23).addBox(0.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 6.0F, 4.0F)
				.texOffs(12, 17).addBox(0.5F, 0.0F, 0.0F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1047F, 0.0F, -0.2793F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 17).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 23).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 20.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(24, 26).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-2.0F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F)
				.texOffs(30, 26).addBox(-1.5F, -3.0F, -0.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(16, 17).addBox(-1.0F, -7.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, -1.5F, -0.5F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p10 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 23).addBox(0.0F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F)
				.texOffs(30, 26).addBox(0.5F, -3.0F, -0.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(16, 17).addBox(1.0F, -7.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, -1.5F, -0.5F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p11 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(24, 23).addBox(-0.5F, 1.0F, -1.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(44, 26).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.0F, 22.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(24, 23).addBox(-0.5F, 1.0F, -1.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(44, 26).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.0F, 22.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-5.0F, -0.25F, -2.0F, 5.0F, 1.0F, 7.0F)
				.texOffs(0, 26).addBox(-5.0F, -0.5F, -2.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.5F, 19.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-6.0F, 0.0F, -2.0F, 6.0F, 0.0F, 6.0F)
				.texOffs(34, 23).addBox(-6.0F, -0.3F, -2.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(38, 0).addBox(0.0F, -0.25F, -2.0F, 5.0F, 1.0F, 7.0F)
				.texOffs(12, 26).addBox(0.0F, -0.5F, -2.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.5F, 19.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(38, 10).addBox(0.0F, 0.0F, -2.0F, 6.0F, 0.0F, 6.0F)
				.texOffs(48, 23).addBox(0.0F, -0.3F, -2.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
