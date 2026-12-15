package com.tatavisuals.settings;

import java.awt.Color;

public abstract class Setting<T> {
    public final String name;
    protected T value;

    protected Setting(String name, T value) {
        this.name = name;
        this.value = value;
    }

    public T get() {
        return value;
    }

    public void set(T value) {
        this.value = value;
    }

    public static class Bool extends Setting<Boolean> {
        public Bool(String name, boolean value) {
            super(name, value);
        }

        public void toggle() {
            value = !value;
        }
    }

    public static class Number extends Setting<Double> {
        public final double min;
        public final double max;
        public final double step;

        public Number(String name, double value, double min, double max, double step) {
            super(name, value);
            this.min = min;
            this.max = max;
            this.step = step;
        }

        public float asFloat() {
            return value.floatValue();
        }

        public int asInt() {
            return (int) Math.round(value);
        }

        public void setFromRatio(double ratio) {
            double raw = min + (max - min) * Math.max(0.0, Math.min(1.0, ratio));
            value = Math.round(raw / step) * step;
            value = Math.max(min, Math.min(max, value));
        }

        public double ratio() {
            return (value - min) / (max - min);
        }
    }

    public static class ColorSetting extends Setting<Integer> {
        public ColorSetting(String name, int rgb) {
            super(name, rgb & 0xFFFFFF);
        }

        public int rgb() {
            return value & 0xFFFFFF;
        }

        public int argb(int alpha) {
            return (alpha << 24) | rgb();
        }

        public float[] hsb() {
            int c = rgb();
            return Color.RGBtoHSB((c >> 16) & 255, (c >> 8) & 255, c & 255, null);
        }

        public void setHsb(float h, float s, float b) {
            value = Color.HSBtoRGB(h, s, b) & 0xFFFFFF;
        }
    }

    public static class Mode<E extends Enum<E>> extends Setting<E> {
        private final E[] values;

        public Mode(String name, E value) {
            super(name, value);
            this.values = value.getDeclaringClass().getEnumConstants();
        }

        public void cycle() {
            int index = value.ordinal();
            value = values[(index + 1) % values.length];
        }
    }
}
