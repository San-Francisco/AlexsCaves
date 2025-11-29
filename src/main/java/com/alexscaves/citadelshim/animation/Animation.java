package com.alexscaves.citadelshim.animation;

public class Animation {
    public static final Animation NONE = new Animation("none", 0);

    private final String name;
    private final int lengthInTicks;

    public Animation(String name, int lengthInTicks) {
        this.name = name;
        this.lengthInTicks = Math.max(lengthInTicks, 0);
    }

    public String getName() {
        return name;
    }

    public int getLengthInTicks() {
        return lengthInTicks;
    }
}
