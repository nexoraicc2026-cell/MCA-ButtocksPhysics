package com.mcabutt.mixin;

import com.mcabutt.client.gui.ButtockEditorPage;
import com.mcabutt.client.gui.ValueShowingSlider;
import com.mcabutt.main.MCAButtocks;
import com.mcabutt.main.entitydata.ButtockStore;
import com.mcabutt.main.entitydata.Buttocks;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;

/**
 * MCA 7.7.3-compatible mixin.
 *
 * IMPORTANT: Do NOT @Shadow MCA fields. Field visibility/types differ across
 * MCA builds and cause InvalidMixinException ("field was not located").
 * All MCA access is done via reflection so APPLY never fails on missing shadows.
 *
 * Target: forge.net.conczin.mca.client.gui.VillagerEditorScreen
 */
@Mixin(targets = "forge.net.conczin.mca.client.gui.VillagerEditorScreen", remap = false)
public abstract class VillagerEditorScreenMixin extends Screen {

    private static final String BUTTOCK_PAGE = "buttock_extra";
    private static final int SLIDER_W = 85;
    private static final int SLIDER_H = 20;
    private static final int ROW = 22;

    protected VillagerEditorScreenMixin(Component title) {
        super(title);
    }

    // -------------------------------------------------------------------------
    // Insert page name into the tab list
    // -------------------------------------------------------------------------
    @Inject(method = "getPages", at = @At("RETURN"), cancellable = true, remap = false)
    private void mcabutt$addButtockPage(CallbackInfoReturnable<String[]> cir) {
        try {
            String[] pages = cir.getReturnValue();
            if (pages == null) return;
            String[] with = ButtockEditorPage.insert(pages);
            if (with != pages) {
                cir.setReturnValue(with);
            }
        } catch (Throwable t) {
            MCAButtocks.LOGGER.error("Failed to insert buttocks page", t);
        }
    }

    // -------------------------------------------------------------------------
    // When the Buttocks tab is selected, build sliders
    // -------------------------------------------------------------------------
    @Inject(method = "setPage", at = @At("TAIL"), remap = false)
    private void mcabutt$addButtockSliders(String page, CallbackInfo ci) {
        try {
            if (!BUTTOCK_PAGE.equals(page)) {
                return;
            }
            mcabutt$buildButtockWidgets();
        } catch (Throwable t) {
            MCAButtocks.LOGGER.error("Failed to build buttocks editor widgets", t);
        }
    }

    private void mcabutt$buildButtockWidgets() {
        Object villagerObj = mcabutt$readField(this, "villager");
        UUID id = mcabutt$readUuidField(this, "villagerUUID");
        if (id == null && villagerObj != null) {
            id = mcabutt$tryGetUuid(villagerObj);
        }
        if (id == null) {
            MCAButtocks.LOGGER.warn("No villager UUID – cannot show buttocks sliders");
            return;
        }

        final UUID villagerId = id;
        final Object villagerRef = villagerObj;
        Buttocks data = ButtockStore.get(villagerId);

        int panelW = SLIDER_W;
        int left = this.width / 2;
        int right = left + panelW + 5;
        int y = this.height / 2 - 62;

        // Size
        this.addRenderableWidget(new ValueShowingSlider(
                left, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.size"),
                data.getSize(), 0.3, 2.5,
                v -> String.format("%.2f", v),
                v -> {
                    data.updateSize(v.floatValue());
                    ButtockStore.put(villagerId, data);
                    mcabutt$tryWriteGene(villagerRef, "ButtockSize", v.floatValue());
                }));

        // Separation
        this.addRenderableWidget(new ValueShowingSlider(
                right, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.separation"),
                data.getSeparation(), -0.5, 0.5,
                v -> String.format("%+.2f", v),
                v -> {
                    data.updateSeparation(v.floatValue());
                    ButtockStore.put(villagerId, data);
                    mcabutt$tryWriteGene(villagerRef, "ButtockSeparation", (float) (v + 0.5));
                }));

        y += ROW;

        // Height
        this.addRenderableWidget(new ValueShowingSlider(
                left, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.height"),
                data.getHeight(), -0.5, 0.5,
                v -> String.format("%+.2f", v),
                v -> {
                    data.updateHeight(v.floatValue());
                    ButtockStore.put(villagerId, data);
                    mcabutt$tryWriteGene(villagerRef, "ButtockHeight", (float) (v + 0.5));
                }));

        // Depth
        this.addRenderableWidget(new ValueShowingSlider(
                right, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.depth"),
                data.getDepth(), -0.3, 1.0,
                v -> String.format("%.2f", v),
                v -> {
                    data.updateDepth(v.floatValue());
                    ButtockStore.put(villagerId, data);
                    mcabutt$tryWriteGene(villagerRef, "ButtockDepth", v.floatValue());
                }));

        y += ROW;

        // Rotation
        this.addRenderableWidget(new ValueShowingSlider(
                left, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.rotation"),
                data.getRotation(), -45.0, 45.0,
                v -> String.format("%+.0f°", v),
                v -> {
                    data.updateRotation(v.floatValue());
                    ButtockStore.put(villagerId, data);
                    mcabutt$tryWriteGene(villagerRef, "ButtockRotation", (float) ((v + 45.0) / 90.0));
                }));

        // Bounce
        this.addRenderableWidget(new ValueShowingSlider(
                right, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.bounce"),
                data.getBounceStrength(), 0.0, 3.0,
                v -> String.format("%.2fx", v),
                v -> {
                    data.updateBounceStrength(v.floatValue());
                    ButtockStore.put(villagerId, data);
                }));

        y += ROW;

        // Momentum
        this.addRenderableWidget(new ValueShowingSlider(
                left, y, panelW, SLIDER_H,
                Component.translatable("mcabutt.config.momentum"),
                data.getMomentum(), 0.0, 1.0,
                v -> String.format("%.0f%%", v * 100.0),
                v -> {
                    data.updateMomentum(v.floatValue());
                    ButtockStore.put(villagerId, data);
                }));

        // Physics toggle
        Component physLabel = Component.translatable("mcabutt.config.physics")
                .append(": ")
                .append(Component.translatable(data.isPhysicsEnabled() ? "options.on" : "options.off"));

        this.addRenderableWidget(Button.builder(physLabel, btn -> {
            data.updatePhysicsEnabled(!data.isPhysicsEnabled());
            ButtockStore.put(villagerId, data);
            btn.setMessage(Component.translatable("mcabutt.config.physics")
                    .append(": ")
                    .append(Component.translatable(data.isPhysicsEnabled() ? "options.on" : "options.off")));
        }).bounds(right, y, panelW, SLIDER_H).build());

        MCAButtocks.LOGGER.info("Built buttocks editor widgets for {}", villagerId);
    }

    // -------------------- reflection helpers (no @Shadow) --------------------

    private static Object mcabutt$readField(Object instance, String name) {
        Class<?> c = instance.getClass();
        while (c != null && c != Object.class) {
            try {
                Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                return f.get(instance);
            } catch (NoSuchFieldException e) {
                c = c.getSuperclass();
            } catch (Throwable t) {
                MCAButtocks.LOGGER.debug("readField {} failed: {}", name, t.toString());
                return null;
            }
        }
        return null;
    }

    private static UUID mcabutt$readUuidField(Object instance, String name) {
        Object v = mcabutt$readField(instance, name);
        return v instanceof UUID u ? u : null;
    }

    private static UUID mcabutt$tryGetUuid(Object villagerObj) {
        for (String method : new String[]{"getUUID", "uuid", "getUuid"}) {
            try {
                Method m = villagerObj.getClass().getMethod(method);
                Object r = m.invoke(villagerObj);
                if (r instanceof UUID u) return u;
            } catch (Throwable ignored) {}
        }
        return null;
    }

    private static void mcabutt$tryWriteGene(Object villagerObj, String geneName, float value) {
        if (villagerObj == null) return;
        try {
            Method getGenetics = villagerObj.getClass().getMethod("getGenetics");
            Object genetics = getGenetics.invoke(villagerObj);
            if (genetics == null) return;

            Class<?> geneTypeClass = Class.forName("forge.net.conczin.mca.entity.ai.Genetics$GeneType");
            Object geneType = geneTypeClass.getConstructor(String.class).newInstance(geneName);
            Method setGene = genetics.getClass().getMethod("setGene", geneTypeClass, float.class);
            setGene.invoke(genetics, geneType, value);
        } catch (Throwable t) {
            MCAButtocks.LOGGER.trace("Gene write skipped for {}: {}", geneName, t.toString());
        }
    }
}
