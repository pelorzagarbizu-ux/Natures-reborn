package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BinturongLayer {
	private BinturongLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-3.25F, -3.0F, -6.5F, 6.5F, 6.5F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(0, 0).addBox(-3.625F, -3.5F, 0.0F, 7.0F, 7.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(21, 14).addBox(-1.75F, -1.75F, -0.4F, 3.5F, 3.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -1.6F, 6.25F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-1.4F, -1.4F, -0.3F, 3.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.6F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(28, 24).addBox(-1.1F, -1.1F, -0.3F, 2.0F, 2.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-2.8F, -3.1F, -4.25F, 5.5F, 5.0F, 5.0F)
				.texOffs(34, 40).addBox(-1.4F, -0.4F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(14, 45).addBox(-4.4F, 0.3F, -5.2F, 3.0F, 0.0F, 0.0F)
				.texOffs(20, 45).addBox(-4.4F, 1.0F, -5.2F, 3.0F, 0.0F, 0.0F)
				.texOffs(26, 45).addBox(1.5F, 0.3F, -5.2F, 3.0F, 0.0F, 0.0F)
				.texOffs(32, 45).addBox(1.5F, 1.0F, -5.2F, 3.0F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 14.75F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(44, 40).addBox(-1.125F, 0.2F, -2.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 40).addBox(-0.95F, -1.4F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(6, 45).addBox(-1.1F, -2.6F, -0.3F, 0.5F, 2.0F, 0.5F)
				.texOffs(10, 45).addBox(-1.4F, -1.8F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-2.2F, -2.5F, -0.8F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-0.95F, -1.4F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(8, 45).addBox(0.4F, -2.6F, -0.3F, 0.5F, 2.0F, 0.5F)
				.texOffs(12, 45).addBox(0.8F, -1.8F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(2.2F, -2.5F, -0.8F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(43, 24).addBox(-1.25F, -1.6F, -1.4F, 2.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-2.2F, 18.0F, -4.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(11, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(12, 40).addBox(-1.25F, 0.0F, -1.9F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.25F, -1.6F, -1.4F, 2.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(2.2F, 18.0F, -4.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(19, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(23, 40).addBox(-1.25F, 0.0F, -1.9F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.375F, -2.0F, -1.9F, 3.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-2.4F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(27, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(43, 33).addBox(-1.25F, 0.0F, -2.3F, 2.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.35F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(14, 24).addBox(-1.375F, -2.0F, -1.9F, 3.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(2.4F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(35, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.25F, 0.0F, -2.3F, 2.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.35F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
