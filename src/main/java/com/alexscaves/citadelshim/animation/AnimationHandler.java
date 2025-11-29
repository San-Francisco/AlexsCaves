package com.alexscaves.citadelshim.animation;

public enum AnimationHandler {
    INSTANCE;

    public void updateAnimations(IAnimatedEntity entity) {
        Animation current = entity.getAnimation();
        if (current != null && current != Animation.NONE) {
            entity.setAnimationTick(entity.getAnimationTick() + 1);
        }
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
