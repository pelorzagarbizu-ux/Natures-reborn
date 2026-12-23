package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EquidnaLayer {
	private EquidnaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.75F, -2.75F, -4.5F, 5.5F, 5.5F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(21, 0).addBox(-3.125F, -3.25F, 0.0F, 6.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("quills0", CubeListBuilder.create()
				.texOffs(50, 11).addBox(-2.575F, 0.75F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(79, 0).addBox(-1.1083F, 0.25F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(59, 11).addBox(0.3583F, 0.25F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(89, 0).addBox(1.825F, 0.75F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.6F, -3.6F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("quills1", CubeListBuilder.create()
				.texOffs(99, 0).addBox(-2.975F, 1.0F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(68, 11).addBox(-1.675F, 0.5F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(109, 0).addBox(-0.375F, 0.0F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(77, 11).addBox(0.925F, 0.5F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(0, 11).addBox(2.225F, 1.0F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, -1.4F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("quills2", CubeListBuilder.create()
				.texOffs(86, 11).addBox(-2.975F, 1.0F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(10, 11).addBox(-1.675F, 0.5F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(95, 11).addBox(-0.375F, 0.0F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(20, 11).addBox(0.925F, 0.5F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(104, 11).addBox(2.225F, 1.0F, 0.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 1.0F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("quills3", CubeListBuilder.create()
				.texOffs(30, 11).addBox(-2.575F, 0.75F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(113, 11).addBox(-1.1083F, 0.25F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(40, 11).addBox(0.3583F, 0.25F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(0, 16).addBox(1.825F, 0.75F, 0.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -2.6F, 3.2F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_quills", CubeListBuilder.create()
				.texOffs(9, 16).addBox(-0.375F, -0.6F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(18, 16).addBox(-0.375F, 0.6F, 0.4F, 1.0F, 1.0F, 3.5F)
				.texOffs(27, 16).addBox(-0.375F, 1.7F, 0.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-2.9F, -1.2F, -2.2F, 0.2443F, -0.6632F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_quills2", CubeListBuilder.create()
				.texOffs(36, 16).addBox(-0.375F, -0.7F, 0.2F, 1.0F, 1.0F, 3.5F)
				.texOffs(45, 16).addBox(-0.375F, 0.5F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(54, 16).addBox(-0.375F, 1.6F, 0.3F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-3.0F, -1.2F, 0.8F, 0.1745F, -0.5934F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_quills", CubeListBuilder.create()
				.texOffs(63, 16).addBox(-0.375F, -0.6F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(72, 16).addBox(-0.375F, 0.6F, 0.4F, 1.0F, 1.0F, 3.5F)
				.texOffs(81, 16).addBox(-0.375F, 1.7F, 0.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(2.9F, -1.2F, -2.2F, 0.2443F, 0.6632F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("left_quills2", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-0.375F, -0.7F, 0.2F, 1.0F, 1.0F, 3.5F)
				.texOffs(99, 16).addBox(-0.375F, 0.5F, 0.0F, 1.0F, 1.0F, 3.5F)
				.texOffs(108, 16).addBox(-0.375F, 1.6F, 0.3F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(3.0F, -1.2F, 0.8F, 0.1745F, 0.5934F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-2.0F, -2.0F, -3.0F, 4.0F, 4.0F, 3.5F)
				.texOffs(84, 21).addBox(-1.0F, -0.25F, -4.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(92, 21).addBox(-0.625F, 0.1F, -7.25F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 18.25F, -4.25F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(100, 21).addBox(-0.2F, 0.0F, -3.0F, 0.5F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.7F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(117, 16).addBox(-1.1F, -1.25F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.3F, 20.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 21).addBox(-1.2F, 0.0F, -2.1F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(8, 21).addBox(-1.1F, -1.25F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.3F, 20.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 21).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(51, 21).addBox(-1.2F, 0.0F, -2.1F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(57, 0).addBox(-1.2F, -1.5F, -1.25F, 2.5F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 20.25F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 21).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(62, 21).addBox(-1.2F, 0.0F, -1.2F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-1.2F, -1.5F, -1.25F, 2.5F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 20.25F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(32, 21).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(73, 21).addBox(-1.2F, 0.0F, -1.2F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
