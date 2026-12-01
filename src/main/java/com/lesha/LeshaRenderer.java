package com.lesha;

import net.minecraft.client.render.entity.*;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class LeshaRenderer extends MobEntityRenderer<LeshaEntity, LivingEntityRenderState, LeshaModel> {
    private static final Identifier TEX = Identifier.of("lesha", "textures/entity/lesha.png");

    public LeshaRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new LeshaModel(ctx.getPart(LeshaClient.LAYER)), 0.4f);
    }

    @Override public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
    @Override public Identifier getTexture(LivingEntityRenderState s) { return TEX; }

    @Override
    protected void scale(LivingEntityRenderState s, MatrixStack m) {
        m.scale(0.048f, 0.048f, 0.048f);
    }
}
