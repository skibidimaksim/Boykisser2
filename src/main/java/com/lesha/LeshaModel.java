package com.lesha;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;

public class LeshaModel extends EntityModel<LivingEntityRenderState> {
    public LeshaModel(ModelPart root) { super(root); }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        data.getRoot().addChild("body",
            ModelPartBuilder.create()
            .uv(0, 0).cuboid(-31.0f, -285.0f, -7.0f, 21f, 8f, 14f)
            .uv(0, 22).cuboid(-38.0f, -277.0f, -7.0f, 34f, 8f, 14f)
            .uv(0, 44).cuboid(43.0f, -277.0f, -7.0f, 27f, 8f, 14f)
            .uv(0, 66).cuboid(-44.0f, -269.0f, -7.0f, 45f, 8f, 14f)
            .uv(0, 88).cuboid(32.0f, -269.0f, -7.0f, 42f, 8f, 14f)
            .uv(0, 110).cuboid(-47.0f, -261.0f, -7.0f, 51f, 8f, 14f)
            .uv(0, 132).cuboid(23.0f, -261.0f, -7.0f, 53f, 8f, 14f)
            .uv(0, 154).cuboid(-50.0f, -253.0f, -7.0f, 57f, 8f, 14f)
            .uv(0, 176).cuboid(16.0f, -253.0f, -7.0f, 62f, 8f, 14f)
            .uv(0, 198).cuboid(-52.0f, -245.0f, -7.0f, 130f, 8f, 14f)
            .uv(0, 220).cuboid(-53.0f, -237.0f, -7.5f, 132f, 8f, 15f)
            .uv(0, 243).cuboid(-53.0f, -229.0f, -22.0f, 131f, 8f, 44f)
            .uv(0, 295).cuboid(-53.0f, -221.0f, -30.0f, 131f, 8f, 60f)
            .uv(0, 363).cuboid(-57.0f, -213.0f, -35.5f, 133f, 8f, 71f)
            .uv(0, 442).cuboid(-62.0f, -205.0f, -40.5f, 136f, 8f, 81f)
            .uv(0, 531).cuboid(-71.0f, -197.0f, -44.0f, 142f, 8f, 88f)
            .uv(0, 627).cuboid(-74.0f, -189.0f, -46.0f, 149f, 8f, 92f)
            .uv(0, 727).cuboid(-84.0f, -181.0f, -50.0f, 164f, 8f, 100f)
            .uv(0, 835).cuboid(-95.0f, -173.0f, -52.5f, 184f, 8f, 105f)
            .uv(0, 948).cuboid(-103.0f, -165.0f, -54.5f, 199f, 8f, 109f)
            .uv(0, 1065).cuboid(-107.0f, -157.0f, -56.0f, 208f, 8f, 112f)
            .uv(0, 1185).cuboid(-109.0f, -149.0f, -57.0f, 215f, 8f, 114f)
            .uv(0, 1307).cuboid(-110.0f, -141.0f, -58.0f, 221f, 8f, 116f)
            .uv(0, 1431).cuboid(-114.0f, -133.0f, -59.0f, 228f, 8f, 118f)
            .uv(0, 1557).cuboid(137.0f, -133.0f, -12.0f, 4f, 8f, 24f)
            .uv(0, 1589).cuboid(-118.0f, -125.0f, -59.5f, 236f, 8f, 119f)
            .uv(0, 1716).cuboid(118.0f, -125.0f, -12.0f, 26f, 8f, 24f)
            .uv(0, 1748).cuboid(-121.0f, -117.0f, -59.5f, 239f, 8f, 119f)
            .uv(0, 1875).cuboid(118.0f, -117.0f, -12.0f, 26f, 8f, 24f)
            .uv(0, 1907).cuboid(-124.0f, -109.0f, -59.5f, 242f, 8f, 119f)
            .uv(0, 2034).cuboid(118.0f, -109.0f, -12.0f, 27f, 8f, 24f)
            .uv(0, 2066).cuboid(-126.0f, -101.0f, -59.5f, 244f, 8f, 119f)
            .uv(0, 2193).cuboid(118.0f, -101.0f, -12.0f, 26f, 8f, 24f)
            .uv(0, 2225).cuboid(-126.0f, -93.0f, -59.0f, 244f, 8f, 118f)
            .uv(0, 2351).cuboid(118.0f, -93.0f, -12.0f, 23f, 8f, 24f)
            .uv(0, 2383).cuboid(-126.0f, -85.0f, -58.0f, 244f, 8f, 116f)
            .uv(0, 2507).cuboid(118.0f, -85.0f, -12.0f, 20f, 8f, 24f)
            .uv(0, 2539).cuboid(-126.0f, -77.0f, -57.0f, 260f, 8f, 114f)
            .uv(0, 2661).cuboid(-124.0f, -69.0f, -56.0f, 247f, 8f, 112f)
            .uv(0, 2781).cuboid(-121.0f, -61.0f, -54.5f, 238f, 8f, 109f)
            .uv(0, 2898).cuboid(-118.0f, -53.0f, -52.5f, 230f, 8f, 105f)
            .uv(0, 3011).cuboid(-111.0f, -45.0f, -50.0f, 216f, 8f, 100f)
            .uv(0, 3119).cuboid(-101.0f, -37.0f, -47.5f, 200f, 8f, 95f)
            .uv(0, 3222).cuboid(-91.0f, -29.0f, -44.0f, 183f, 8f, 88f)
            .uv(0, 3318).cuboid(-88.0f, -21.0f, -40.5f, 174f, 8f, 81f)
            .uv(0, 3407).cuboid(-84.0f, -13.0f, -12.0f, 40f, 8f, 24f)
            .uv(0, 3439).cuboid(-36.0f, -13.0f, -35.5f, 118f, 8f, 71f)
            .uv(0, 3518).cuboid(30.0f, -5.0f, -13.5f, 44f, 5f, 27f)
            .uv(0, 3550).cuboid(-101.0f, -170.0f, -71.7f, 30f, 8f, 32f)
            .uv(0, 3590).cuboid(-106.0f, -162.0f, -86.3f, 40f, 8f, 53f)
            .uv(0, 3651).cuboid(-109.0f, -154.0f, -93.8f, 46f, 8f, 63f)
            .uv(0, 3722).cuboid(-110.0f, -146.0f, -97.8f, 48f, 8f, 68f)
            .uv(0, 3798).cuboid(-110.0f, -138.0f, -99.4f, 48f, 8f, 69f)
            .uv(0, 3875).cuboid(-110.0f, -130.0f, -98.6f, 48f, 8f, 66f)
            .uv(0, 3949).cuboid(-108.0f, -122.0f, -94.9f, 44f, 8f, 59f)
            .uv(0, 4016).cuboid(-104.0f, -114.0f, -86.5f, 36f, 8f, 45f)
            .uv(0, 4069).cuboid(-97.0f, -106.0f, -73.3f, 22f, 4f, 23f)
            .uv(0, 4096).cuboid(47.0f, -161.0f, -75.2f, 42f, 8f, 32f)
            .uv(0, 4136).cuboid(41.0f, -153.0f, -88.8f, 54f, 8f, 53f)
            .uv(0, 4197).cuboid(37.0f, -145.0f, -95.8f, 62f, 8f, 63f)
            .uv(0, 4268).cuboid(36.0f, -137.0f, -99.8f, 64f, 8f, 68f)
            .uv(0, 4344).cuboid(36.0f, -129.0f, -100.9f, 64f, 8f, 69f)
            .uv(0, 4421).cuboid(37.0f, -121.0f, -99.1f, 62f, 8f, 66f)
            .uv(0, 4495).cuboid(39.0f, -113.0f, -94.9f, 58f, 8f, 59f)
            .uv(0, 4562).cuboid(44.0f, -105.0f, -86.5f, 48f, 8f, 45f)
            .uv(0, 4615).cuboid(53.0f, -97.0f, -73.3f, 30f, 4f, 23f),
            ModelTransform.origin(0f, 24f, 0f));
        return TexturedModelData.of(data, 748, 4642);
    }
}
