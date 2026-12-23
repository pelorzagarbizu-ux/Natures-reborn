package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboCrinLayer {
	private LoboCrinLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -3.0F, -5.0F, 5.0F, 6.5F, 5.5F)
				.texOffs(21, 0).addBox(-2.25F, -2.75F, 0.25F, 4.5F, 5.5F, 5.0F)
				.texOffs(20, 23).addBox(-1.5F, -3.75F, -5.25F, 3.0F, 1.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(12, 31).addBox(-1.125F, -0.25F, -1.25F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 4.75F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(37, 23).addBox(-1.75F, -2.0F, -0.5F, 3.5F, 4.5F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(30, 12).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 4.5F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 31).addBox(-1.125F, -0.75F, -7.5F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(48, 23).addBox(-0.875F, 0.25F, -4.0F, 2.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(20, 31).addBox(-1.125F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F)
				.texOffs(10, 37).addBox(-0.625F, -4.75F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.6F, -2.7F, -1.2F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(26, 31).addBox(-1.125F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F)
				.texOffs(14, 37).addBox(-0.625F, -4.75F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.6F, -2.7F, -1.2F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.125F, -2.0F, -1.25F, 2.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 12.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 31).addBox(-1.125F, 0.0F, -1.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-1.125F, -2.0F, -1.25F, 2.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 12.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 31).addBox(-1.125F, 0.0F, -1.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(8, 12).addBox(-1.125F, -2.5F, -1.75F, 2.0F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(-1.4F, 12.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 0).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 31).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(19, 12).addBox(-1.125F, -2.5F, -1.75F, 2.0F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(1.4F, 12.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
