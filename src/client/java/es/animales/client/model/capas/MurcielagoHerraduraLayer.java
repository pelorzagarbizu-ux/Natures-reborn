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
				.texOffs(0, 13).addBox(-1.9F, -1.805F, -2.6125F, 4.0F, 3.5F, 2.5F)
				.texOffs(13, 13).addBox(-1.6625F, -1.52F, -0.25F, 3.5F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, 0.25F, -1.0123F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 13).addBox(-1.1875F, -0.25F, -0.25F, 2.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.375F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-0.5F, 0.0F, 0.0F, 0.5F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(-1.9F, -1.6625F, -2.375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 7.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 5.65F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(37, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(1.9F, -1.6625F, -2.375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(12, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 7.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 5.65F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.875F, -3.1F, -1.75F, 4.0F, 3.5F, 3.0F)
				.texOffs(35, 13).addBox(-1.0F, -1.4F, -2.4F, 2.0F, 1.5F, 1.0F)
				.texOffs(9, 19).addBox(-0.875F, -1.6F, -2.75F, 2.0F, 1.5F, 0.5F, new CubeDeformation(0.06F))
				.texOffs(24, 19).addBox(-0.45F, -2.5F, -2.5F, 1.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 16.9F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(41, 13).addBox(-1.125F, -2.0F, -0.4F, 2.0F, 2.0F, 1.0F)
				.texOffs(27, 19).addBox(-1.075F, -3.1F, -0.3F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-1.2F, -2.9F, -0.2F, -0.1396F, 0.0F, -0.1745F));
		PartDefinition p9 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(47, 13).addBox(-1.125F, -2.0F, -0.4F, 2.0F, 2.0F, 1.0F)
				.texOffs(30, 19).addBox(-0.175F, -3.1F, -0.3F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(1.2F, -2.9F, -0.2F, -0.1396F, 0.0F, 0.1745F));
		PartDefinition p10 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(2, 19).addBox(-0.875F, 0.0F, -1.1F, 2.0F, 0.5F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.4F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(53, 13).addBox(-0.6F, -0.5F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-0.855F, 21.6F, 0.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(61, 13).addBox(-0.3F, -1.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 19).addBox(-0.625F, 0.0F, -0.45F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(57, 13).addBox(-0.6F, -0.5F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.855F, 21.6F, 0.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.3F, -1.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 19).addBox(-0.625F, 0.0F, -0.45F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
