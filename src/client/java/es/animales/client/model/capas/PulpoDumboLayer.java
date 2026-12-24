package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PulpoDumboLayer {
	private PulpoDumboLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.625F, -4.5F, -3.5F, 7.0F, 7.5F, 7.0F)
				.texOffs(28, 0).addBox(-2.875F, -6.0F, -2.75F, 6.0F, 2.0F, 5.5F)
				.texOffs(0, 15).addBox(-3.125F, 2.75F, -3.0F, 6.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-0.7F, 0.6F, -4.1F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 15).addBox(-5.25F, -0.25F, -2.25F, 5.0F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(-3.0F, -4.4F, 0.4F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p4 = p1.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(43, 15).addBox(0.0F, -0.25F, -2.25F, 5.0F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(3.0F, -4.4F, 0.4F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p5 = p1.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(56, 22).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(0, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.995F, 2.6F, 2.4021F, -0.4189F, 3.5343F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("armb0", CubeListBuilder.create()
				.texOffs(24, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(56, 27).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(60, 22).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(7, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(2.4021F, 2.6F, 0.995F, -0.4189F, 4.3197F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("armb1", CubeListBuilder.create()
				.texOffs(28, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(0, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(14, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(2.4021F, 2.6F, -0.995F, -0.4189F, 5.1051F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("armb2", CubeListBuilder.create()
				.texOffs(32, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(6, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(4, 27).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(21, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.995F, 2.6F, -2.4021F, -0.4189F, 5.8905F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("armb3", CubeListBuilder.create()
				.texOffs(36, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(12, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(8, 27).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(28, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(-0.995F, 2.6F, -2.4021F, -0.4189F, 6.6759F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("armb4", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(18, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(12, 27).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(35, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(-2.4021F, 2.6F, -0.995F, -0.4189F, 7.4613F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("armb5", CubeListBuilder.create()
				.texOffs(44, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(24, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p17 = p1.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(16, 27).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(42, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(-2.4021F, 2.6F, 0.995F, -0.4189F, 8.2467F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("armb6", CubeListBuilder.create()
				.texOffs(48, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(30, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p19 = p1.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(20, 27).addBox(-0.55F, -0.4F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(49, 22).addBox(-1.55F, -0.2F, 0.1F, 3.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(-0.995F, 2.6F, 2.4021F, -0.4189F, 9.0321F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("armb7", CubeListBuilder.create()
				.texOffs(52, 27).addBox(-0.4F, -0.2F, -0.4F, 1.0F, 3.0F, 1.0F)
				.texOffs(36, 32).addBox(-1.25F, -0.2F, 0.1F, 2.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.2443F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
