package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GambaCiegaLayer {
	private GambaCiegaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.375F, -1.75F, -4.0F, 3.0F, 3.0F, 4.5F)
				.texOffs(25, 8).addBox(-0.3F, -2.1F, -5.75F, 0.5F, 1.0F, 3.0F)
				.texOffs(0, 8).addBox(-1.2F, -1.5F, 0.25F, 2.5F, 3.0F, 2.0F)
				.texOffs(9, 8).addBox(-1.05F, -1.1F, 2.0F, 2.0F, 2.5F, 2.0F)
				.texOffs(17, 8).addBox(-0.95F, -0.5F, 3.75F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(32, 8).addBox(-0.75F, -0.75F, -0.5F, 1.5F, 1.5F, 2.0F)
				.texOffs(7, 13).addBox(-0.55F, -0.3F, 1.25F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 5.4F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("uro_r", CubeListBuilder.create()
				.texOffs(53, 8).addBox(-1.025F, -0.3F, 0.0F, 1.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(-0.5F, 0.0F, 1.0F, 0.0F, -0.5585F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("uro_l", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-0.225F, -0.3F, 0.0F, 1.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.5F, 0.0F, 1.0F, 0.0F, 0.5585F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("ant_r", CubeListBuilder.create()
				.texOffs(15, 0).addBox(-0.25F, -0.25F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(-0.7F, -1.0F, -3.8F, -0.1745F, 0.2793F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("ant_r_tip", CubeListBuilder.create()
				.texOffs(39, 0).addBox(-0.25F, -0.25F, -4.4F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -5.4F, 0.2793F, 0.2234F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("ant_l", CubeListBuilder.create()
				.texOffs(27, 0).addBox(-0.25F, -0.25F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.7F, -1.0F, -3.8F, -0.1745F, -0.2793F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("ant_l_tip", CubeListBuilder.create()
				.texOffs(49, 0).addBox(-0.25F, -0.25F, -4.4F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -5.4F, 0.2793F, -0.2234F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("antb_r", CubeListBuilder.create()
				.texOffs(13, 13).addBox(-0.25F, -0.25F, -2.5F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(-0.4F, -1.0F, -3.8F, -0.5236F, 0.1745F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("antb_r_tip", CubeListBuilder.create()
				.texOffs(37, 13).addBox(-0.25F, -0.25F, -2.0F, 0.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.4F, 0.2793F, 0.1396F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("antb_l", CubeListBuilder.create()
				.texOffs(19, 13).addBox(-0.25F, -0.25F, -2.5F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.4F, -1.0F, -3.8F, -0.5236F, -0.1745F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("antb_l_tip", CubeListBuilder.create()
				.texOffs(42, 13).addBox(-0.25F, -0.25F, -2.0F, 0.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.4F, 0.2793F, -0.1396F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("claw_r", CubeListBuilder.create()
				.texOffs(39, 8).addBox(-0.35F, -0.35F, -2.75F, 0.5F, 0.5F, 3.0F)
				.texOffs(25, 13).addBox(-0.55F, -0.55F, -4.75F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-1.1F, 0.9F, -3.2F, 0.3142F, 0.2443F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("claw_l", CubeListBuilder.create()
				.texOffs(46, 8).addBox(-0.35F, -0.35F, -2.75F, 0.5F, 0.5F, 3.0F)
				.texOffs(31, 13).addBox(-0.55F, -0.55F, -4.75F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(1.1F, 0.9F, -3.2F, 0.3142F, -0.2443F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("leg0r", CubeListBuilder.create()
				.texOffs(47, 13).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(-1.1F, 1.1F, -2.0F, -0.1396F, 0.0F, 0.2793F));
		PartDefinition p16 = p1.addOrReplaceChild("leg0l", CubeListBuilder.create()
				.texOffs(49, 13).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(1.1F, 1.1F, -2.0F, -0.1396F, 0.0F, -0.2793F));
		PartDefinition p17 = p1.addOrReplaceChild("leg1r", CubeListBuilder.create()
				.texOffs(51, 13).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(-1.1F, 1.1F, -0.9F, 0.0349F, 0.0F, 0.2793F));
		PartDefinition p18 = p1.addOrReplaceChild("leg1l", CubeListBuilder.create()
				.texOffs(53, 13).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(1.1F, 1.1F, -0.9F, 0.0349F, 0.0F, -0.2793F));
		PartDefinition p19 = p1.addOrReplaceChild("leg2r", CubeListBuilder.create()
				.texOffs(55, 13).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(-1.1F, 1.1F, 0.2F, 0.2094F, 0.0F, 0.2793F));
		PartDefinition p20 = p1.addOrReplaceChild("leg2l", CubeListBuilder.create()
				.texOffs(57, 13).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(1.1F, 1.1F, 0.2F, 0.2094F, 0.0F, -0.2793F));
		PartDefinition p21 = p1.addOrReplaceChild("pleo0r", CubeListBuilder.create()
				.texOffs(59, 13).addBox(-0.375F, 0.0F, -0.25F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-0.8F, 1.1F, 1.2F, 0.4189F, 0.0F, 0.2443F));
		PartDefinition p22 = p1.addOrReplaceChild("pleo0l", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.375F, 0.0F, -0.25F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.8F, 1.1F, 1.2F, 0.4189F, 0.0F, -0.2443F));
		PartDefinition p23 = p1.addOrReplaceChild("pleo1r", CubeListBuilder.create()
				.texOffs(3, 16).addBox(-0.375F, 0.0F, -0.25F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-0.8F, 1.45F, 2.7F, 0.4189F, 0.0F, 0.2443F));
		PartDefinition p24 = p1.addOrReplaceChild("pleo1l", CubeListBuilder.create()
				.texOffs(6, 16).addBox(-0.375F, 0.0F, -0.25F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.8F, 1.45F, 2.7F, 0.4189F, 0.0F, -0.2443F));
		PartDefinition p25 = p1.addOrReplaceChild("pleo2r", CubeListBuilder.create()
				.texOffs(9, 16).addBox(-0.375F, 0.0F, -0.25F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-0.8F, 1.8F, 4.2F, 0.4189F, 0.0F, 0.2443F));
		PartDefinition p26 = p1.addOrReplaceChild("pleo2l", CubeListBuilder.create()
				.texOffs(12, 16).addBox(-0.375F, 0.0F, -0.25F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.8F, 1.8F, 4.2F, 0.4189F, 0.0F, -0.2443F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
