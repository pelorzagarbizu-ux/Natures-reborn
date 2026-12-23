package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TortugaCaimanLayer {
	private TortugaCaimanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -1.0F, -7.25F, 13.0F, 2.0F, 14.5F)
				.texOffs(55, 0).addBox(-5.5F, -3.4F, -6.25F, 11.0F, 3.0F, 12.5F)
				.texOffs(39, 17).addBox(-3.25F, -4.5F, -5.0F, 6.5F, 1.0F, 10.0F)
				.texOffs(0, 17).addBox(-4.25F, 1.0F, -5.5F, 8.5F, 1.5F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("k26_62", CubeListBuilder.create()
				.texOffs(92, 38).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(109, 44).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-3.6F, -3.76F, -4.6F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("k26_75", CubeListBuilder.create()
				.texOffs(103, 38).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(115, 44).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-3.6F, -3.46F, -1.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("k26_86", CubeListBuilder.create()
				.texOffs(114, 38).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(121, 44).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-3.6F, -3.64F, 1.6F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("k26_98", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(0, 49).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-3.6F, -3.94F, 4.7F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("k40_62", CubeListBuilder.create()
				.texOffs(11, 44).addBox(-1.2F, -1.265F, -1.375F, 2.5F, 2.0F, 3.0F)
				.texOffs(6, 49).addBox(-0.66F, -2.3F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.86F, -4.6F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("k40_75", CubeListBuilder.create()
				.texOffs(22, 44).addBox(-1.2F, -1.265F, -1.375F, 2.5F, 2.0F, 3.0F)
				.texOffs(12, 49).addBox(-0.66F, -2.3F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.56F, -1.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("k40_86", CubeListBuilder.create()
				.texOffs(33, 44).addBox(-1.2F, -1.265F, -1.375F, 2.5F, 2.0F, 3.0F)
				.texOffs(18, 49).addBox(-0.66F, -2.3F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.74F, 1.6F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("k40_98", CubeListBuilder.create()
				.texOffs(44, 44).addBox(-1.2F, -1.265F, -1.375F, 2.5F, 2.0F, 3.0F)
				.texOffs(24, 49).addBox(-0.66F, -2.3F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -5.04F, 4.7F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("k54_62", CubeListBuilder.create()
				.texOffs(55, 44).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(30, 49).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(3.6F, -3.76F, -4.6F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("k54_75", CubeListBuilder.create()
				.texOffs(66, 44).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(36, 49).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(3.6F, -3.46F, -1.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("k54_86", CubeListBuilder.create()
				.texOffs(77, 44).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(42, 49).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(3.6F, -3.64F, 1.6F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("k54_98", CubeListBuilder.create()
				.texOffs(88, 44).addBox(-1.2F, -1.045F, -1.375F, 2.5F, 1.5F, 3.0F)
				.texOffs(48, 49).addBox(-0.66F, -1.9F, -0.275F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(3.6F, -3.94F, 4.7F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(84, 30).addBox(-1.5F, -1.25F, -0.4F, 3.0F, 2.5F, 4.5F)
				.texOffs(59, 49).addBox(-0.5F, -2.0F, 0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(63, 49).addBox(-0.5F, -2.0F, 2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.3F, 6.75F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(113, 30).addBox(-1.0F, -0.9F, -0.25F, 2.0F, 2.0F, 4.0F)
				.texOffs(67, 49).addBox(-0.375F, -1.6F, 0.75F, 1.0F, 1.0F, 1.0F)
				.texOffs(71, 49).addBox(-0.375F, -1.6F, 2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(99, 44).addBox(-0.55F, -0.5F, -0.25F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(95, 17).addBox(-2.5F, -1.9F, -3.5F, 5.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(72, 17).addBox(-3.25F, -2.6F, -4.5F, 6.5F, 4.5F, 5.0F)
				.texOffs(99, 30).addBox(-2.0F, -0.7F, -6.75F, 4.0F, 2.5F, 3.0F)
				.texOffs(54, 49).addBox(-0.75F, 1.2F, -7.1F, 1.5F, 1.5F, 1.0F)
				.texOffs(79, 49).addBox(-3.5F, -2.2F, -1.75F, 0.5F, 1.0F, 1.0F)
				.texOffs(82, 49).addBox(2.9F, -2.2F, -1.75F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-2.125F, -0.1F, -5.9F, 4.0F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.7F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("lure", CubeListBuilder.create()
				.texOffs(75, 49).addBox(-0.4F, -0.8F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(85, 49).addBox(-1.1F, -0.6F, -0.3F, 1.0F, 0.5F, 0.5F)
				.texOffs(88, 49).addBox(0.3F, -0.6F, -0.3F, 1.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -0.1F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 30).addBox(-3.435F, -1.43F, -1.56F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-4.2F, 19.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-2.9F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.08F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 38).addBox(-3.35F, 0.0F, -2.18F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(36, 30).addBox(-1.675F, -1.43F, -1.56F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(4.2F, 19.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 38).addBox(0.3F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.08F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(53, 38).addBox(0.15F, 0.0F, -2.18F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(52, 30).addBox(-3.33F, -1.43F, -1.56F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-4.2F, 19.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 38).addBox(-2.8F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.08F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = p28.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(66, 38).addBox(-3.25F, 0.0F, -2.18F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p30 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(68, 30).addBox(-1.68F, -1.43F, -1.56F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(4.2F, 19.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 38).addBox(0.2F, -1.0F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.08F, 0.0F, 0.0F, 0.0F));
		PartDefinition p32 = p31.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(79, 38).addBox(0.05F, 0.0F, -2.18F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
