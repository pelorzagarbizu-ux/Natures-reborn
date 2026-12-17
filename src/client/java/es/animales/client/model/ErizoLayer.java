package es.animales.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Modelo del erizo. La vista previa y las texturas salen de tools/gen/erizo_variantes.py. */
public final class ErizoLayer {
	private ErizoLayer() {}

	@SuppressWarnings("unused")
	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
			.texOffs(0, 0).addBox(-3.5F, -2.5F, -4.5F, 7.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p_spines = p_body.addOrReplaceChild("spines", CubeListBuilder.create()
			.texOffs(0, 14).addBox(-4.5F, -4.5F, -4.0F, 9.0F, 5.0F, 10.0F)
			.texOffs(0, 29).addBox(-3.5F, -5.5F, -3.0F, 7.0F, 1.0F, 8.0F)
			.texOffs(38, 14).addBox(-3.5F, -3.5F, 6.0F, 7.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p_fringe_left = p_spines.addOrReplaceChild("fringe_left", CubeListBuilder.create()
			.texOffs(0, 38).addBox(0.0F, -6.0F, -5.5F, 0.0F, 6.0F, 11.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, 1.0F, 0.0F, 0.0F, 0.32F));
		PartDefinition p_fringe_right = p_spines.addOrReplaceChild("fringe_right", CubeListBuilder.create()
			.texOffs(0, 38).addBox(0.0F, -6.0F, -5.5F, 0.0F, 6.0F, 11.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, 1.0F, 0.0F, 0.0F, -0.32F));
		PartDefinition p_fringe_back = p_spines.addOrReplaceChild("fringe_back", CubeListBuilder.create()
			.texOffs(0, 55).addBox(-5.0F, -6.5F, 0.0F, 10.0F, 7.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 6.5F, -0.38F, 0.0F, 0.0F));
		PartDefinition p_head = p_body.addOrReplaceChild("head", CubeListBuilder.create()
			.texOffs(32, 0).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 4.0F, 4.0F)
			.texOffs(54, 5).addBox(-2.5F, -3.5F, -2.5F, 1.0F, 1.0F, 1.0F)
			.texOffs(54, 5).addBox(1.5F, -3.5F, -2.5F, 1.0F, 1.0F, 1.0F)
			.texOffs(38, 19).addBox(-3.5F, -3.5F, -1.0F, 7.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		p_head.addOrReplaceChild("hocico", CubeListBuilder.create()
			.texOffs(50, 0).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 2.0F)
			.texOffs(50, 5).addBox(-0.5F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		p_head.addOrReplaceChild("lengua", CubeListBuilder.create()
			.texOffs(54, 46).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, -3.5F, 0.25F, 0.0F, 0.0F));
		PartDefinition p_right_front_leg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
			.texOffs(50, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 22.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p_left_front_leg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
			.texOffs(50, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 22.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p_right_hind_leg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
			.texOffs(50, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 22.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p_left_hind_leg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
			.texOffs(50, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 22.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p_ball = root.addOrReplaceChild("ball", CubeListBuilder.create()
			.texOffs(30, 29).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
			.texOffs(22, 45).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.75F)),
			PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		// el morrito que asoma cuando duerme hecho bola
		p_ball.addOrReplaceChild("morrito", CubeListBuilder.create()
			.texOffs(50, 0).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 2.0F)
			.texOffs(50, 5).addBox(-0.5F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -4.6F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
