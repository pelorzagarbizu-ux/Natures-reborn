package es.animales.client.render;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Modelos de las armaduras con piezas 3D propias (GENERADO por tools/gen/armaduras3d.py: no editar a mano). */
public final class ArmadurasModelos {
	private ArmadurasModelos() {}

	/** Pantalón: la malla interior de Minecraft, sin piezas extra. */
	public static LayerDefinition interior() {
		return LayerDefinition.create(HumanoidModel.createMesh(new CubeDeformation(0.5F), 0.0F), 64, 32);
	}

	public static LayerDefinition polar() {
		MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
		PartDefinition root = mesh.getRoot();
		root.getChild("head").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-4.5F, -11.5F, -1.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(64, 0).addBox(1.5F, -11.5F, -1.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(74, 0).addBox(-3.0F, -10.0F, -9.0F, 6.0F, 3.0F, 4.0F)
				.texOffs(94, 0).addBox(-1.5F, -10.5F, -9.5F, 3.0F, 1.0F, 1.0F)
				.texOffs(102, 0).addBox(-3.0F, -7.0F, -9.0F, 6.0F, 1.0F, 4.0F)
				.texOffs(64, 7).addBox(-5.5F, -9.5F, -5.5F, 11.0F, 2.0F, 11.0F),
			PartPose.ZERO);
		root.getChild("body").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 20).addBox(-5.5F, -1.0F, -3.5F, 11.0F, 2.0F, 7.0F),
			PartPose.ZERO);
		root.getChild("right_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(100, 20).addBox(-4.5F, -3.5F, -3.0F, 6.0F, 2.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("left_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(100, 20).addBox(-1.5F, -3.5F, -3.0F, 6.0F, 2.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("right_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-3.5F, 6.0F, -3.5F, 7.0F, 2.0F, 7.0F),
			PartPose.ZERO);
		root.getChild("left_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-3.5F, 6.0F, -3.5F, 7.0F, 2.0F, 7.0F),
			PartPose.ZERO);
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition sabana() {
		MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
		PartDefinition root = mesh.getRoot();
		root.getChild("head").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-8.0F, -13.0F, 3.0F, 16.0F, 16.0F, 2.0F)
				.texOffs(100, 0).addBox(-8.0F, -11.0F, -5.0F, 3.0F, 13.0F, 8.0F)
				.texOffs(100, 0).addBox(5.0F, -11.0F, -5.0F, 3.0F, 13.0F, 8.0F)
				.texOffs(0, 32).addBox(-6.0F, -13.0F, -5.5F, 12.0F, 3.0F, 9.0F)
				.texOffs(42, 32).addBox(-5.0F, 0.5F, -5.5F, 10.0F, 2.0F, 8.0F)
				.texOffs(78, 32).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(78, 32).addBox(2.5F, -12.5F, -2.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(84, 32).addBox(-5.0F, -9.5F, -5.6F, 10.0F, 2.0F, 1.0F),
			PartPose.ZERO);
		root.getChild("body").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(106, 32).addBox(-4.0F, 0.5F, -3.6F, 8.0F, 3.0F, 0.0F),
			PartPose.ZERO);
		root.getChild("right_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-4.5F, -3.5F, -3.0F, 5.0F, 3.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("left_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-0.5F, -3.5F, -3.0F, 5.0F, 3.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("right_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(22, 44).addBox(-3.5F, 9.0F, -3.5F, 7.0F, 1.0F, 7.0F),
			PartPose.ZERO);
		root.getChild("left_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(22, 44).addBox(-3.5F, 9.0F, -3.5F, 7.0F, 1.0F, 7.0F),
			PartPose.ZERO);
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition escamas() {
		MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
		PartDefinition root = mesh.getRoot();
		root.getChild("head").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-3.0F, -10.0F, -12.0F, 6.0F, 2.0F, 7.0F)
				.texOffs(90, 0).addBox(-3.0F, -8.0F, -12.0F, 6.0F, 1.0F, 7.0F)
				.texOffs(116, 0).addBox(-1.5F, -10.8F, -12.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(64, 9).addBox(-3.5F, -11.0F, -4.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(64, 9).addBox(1.5F, -11.0F, -4.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(72, 9).addBox(-0.5F, -11.0F, -2.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(72, 9).addBox(-0.5F, -11.0F, 0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(72, 9).addBox(-0.5F, -10.5F, 3.0F, 1.0F, 2.0F, 1.0F),
			PartPose.ZERO);
		root.getChild("body").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(76, 9).addBox(-0.5F, 1.0F, 3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(76, 9).addBox(-0.5F, 4.5F, 3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(76, 9).addBox(-0.5F, 8.0F, 3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.ZERO);
		root.getChild("right_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(82, 9).addBox(-4.5F, -3.5F, -3.0F, 6.0F, 2.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("left_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(82, 9).addBox(-1.5F, -3.5F, -3.0F, 6.0F, 2.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("right_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(106, 9).addBox(-2.5F, 11.0F, -5.0F, 5.0F, 1.0F, 2.0F),
			PartPose.ZERO);
		root.getChild("left_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(106, 9).addBox(-2.5F, 11.0F, -5.0F, 5.0F, 1.0F, 2.0F),
			PartPose.ZERO);
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition coloso() {
		MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
		PartDefinition root = mesh.getRoot();
		root.getChild("head").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-1.5F, -11.0F, -7.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(74, 0).addBox(-1.0F, -14.0F, -7.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(82, 0).addBox(-0.5F, -16.0F, -6.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(86, 0).addBox(-1.0F, -12.0F, -4.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(94, 0).addBox(-6.0F, -7.0F, -5.5F, 1.0F, 7.0F, 6.0F)
				.texOffs(94, 0).addBox(5.0F, -7.0F, -5.5F, 1.0F, 7.0F, 6.0F)
				.texOffs(108, 0).addBox(-1.0F, -10.5F, -3.0F, 2.0F, 2.0F, 8.0F),
			PartPose.ZERO);
		root.getChild("body").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 13).addBox(-3.5F, 1.0F, -3.6F, 7.0F, 6.0F, 1.0F),
			PartPose.ZERO);
		root.getChild("right_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(80, 13).addBox(-5.5F, -4.5F, -3.5F, 7.0F, 4.0F, 7.0F)
				.texOffs(82, 0).addBox(-3.5F, -6.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.ZERO);
		root.getChild("left_arm").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(80, 13).addBox(-1.5F, -4.5F, -3.5F, 7.0F, 4.0F, 7.0F)
				.texOffs(82, 0).addBox(2.5F, -6.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.ZERO);
		root.getChild("right_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(108, 13).addBox(-3.0F, 9.0F, -4.5F, 6.0F, 3.0F, 2.0F),
			PartPose.ZERO);
		root.getChild("left_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(108, 13).addBox(-3.0F, 9.0F, -4.5F, 6.0F, 3.0F, 2.0F),
			PartPose.ZERO);
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition plumas() {
		MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
		PartDefinition root = mesh.getRoot();
		root.getChild("right_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-3.5F, 4.0F, -3.5F, 7.0F, 4.0F, 0.0F)
				.texOffs(78, 0).addBox(-3.6F, 4.0F, -3.0F, 0.0F, 4.0F, 6.0F),
			PartPose.ZERO);
		root.getChild("left_leg").addOrReplaceChild("extra", CubeListBuilder.create()
				.texOffs(64, 0).addBox(-3.5F, 4.0F, -3.5F, 7.0F, 4.0F, 0.0F)
				.texOffs(78, 0).addBox(3.6F, 4.0F, -3.0F, 0.0F, 4.0F, 6.0F),
			PartPose.ZERO);
		return LayerDefinition.create(mesh, 128, 64);
	}
}
