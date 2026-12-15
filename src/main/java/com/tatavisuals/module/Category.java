package com.tatavisuals.module;

public enum Category {
    VISUALS("Visuals"),
    WORLD("World"),
    HUD("HUD"),
    UTILITIES("Utilities");

    public final String title;

    Category(String title) {
        this.title = title;
    }
}
