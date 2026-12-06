package com.mcabutt.client.gui;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;

import java.util.function.Consumer;
import java.util.function.DoubleFunction;

/**
 * Slider that shows "Label: formattedValue". Value is stored normalized 0..1
 * and mapped to [min, max] for the consumer.
 */
public class ValueShowingSlider extends AbstractSliderButton {

    private final Component label;
    private final double min;
    private final double max;
    private final DoubleFunction<String> formatter;
    private final Consumer<Double> onValueChanged;

    public ValueShowingSlider(int x, int y, int width, int height,
                              Component label,
                              double currentRealValue,
                              double min, double max,
                              DoubleFunction<String> formatter,
                              Consumer<Double> onValueChanged) {
        super(x, y, width, height, Component.empty(),
                Mth.clamp((currentRealValue - min) / (max - min), 0.0, 1.0));
        this.label = label;
        this.min = min;
        this.max = max;
        this.formatter = formatter;
        this.onValueChanged = onValueChanged;
        this.updateMessage();
    }

    public double getRealValue() {
        return Mth.lerp(this.value, min, max);
    }

    @Override
    protected void updateMessage() {
        MutableComponent msg = Component.empty()
                .append(label)
                .append(": ")
                .append(formatter.apply(getRealValue()));
        this.setMessage(msg);
    }

    @Override
    protected void applyValue() {
        onValueChanged.accept(getRealValue());
    }
}
