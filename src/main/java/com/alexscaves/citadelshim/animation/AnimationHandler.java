package com.alexscaves.citadelshim.animation;

public enum AnimationHandler {
    INSTANCE;

    public void updateAnimations(IAnimatedEntity entity) {
        // no-op placeholder
    }

    public void playAnimation(IAnimatedEntity entity, Animation animation) {
        entity.setAnimation(animation);
        entity.setAnimationTick(0);
    }

    public void stopAnimation(IAnimatedEntity entity) {
        entity.setAnimation(Animation.NONE);
        entity.setAnimationTick(0);
    }
}
