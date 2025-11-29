package com.alexscaves.citadelshim.animation;

public interface IAnimatedEntity {
    Animation NO_ANIMATION = Animation.NONE;

    default Animation getAnimation() {
        return NO_ANIMATION;
    }

    default void setAnimation(Animation animation) {
    }

    default int getAnimationTick() {
        return 0;
    }

    default void setAnimationTick(int tick) {
    }
}
