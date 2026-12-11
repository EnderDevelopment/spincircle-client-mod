package com.enderdev.derpmod;

/**
 * Holds the state of the derp (spin) effect. Pure client-side, only visible to the local user.
 */
public final class DerpState {

    public enum Speed {
        OFF("Off", 0.0f),
        SLOW("Slow", 3.0f),
        NORMAL("Normal", 10.0f),
        FAST("Fast", 30.0f),
        EXTREME("Extreme", 90.0f);

        private final String label;
        private final float degreesPerTick;

        Speed(String label, float degreesPerTick) {
            this.label = label;
            this.degreesPerTick = degreesPerTick;
        }

        public String label() {
            return label;
        }

        public float degreesPerTick() {
            return degreesPerTick;
        }
    }

    private static Speed speed = Speed.NORMAL;
    private static float spinAngle = 0.0f;
    private static float lastSpinAngle = 0.0f;

    private DerpState() {
    }

    public static Speed speed() {
        return speed;
    }

    public static void setSpeed(Speed newSpeed) {
        speed = newSpeed;
    }

    /** Advances the spin by one tick and stores the previous angle for interpolation. */
    public static void tick() {
        lastSpinAngle = spinAngle;
        spinAngle += speed.degreesPerTick();
        if (spinAngle >= 360.0f) {
            spinAngle -= 360.0f;
            lastSpinAngle -= 360.0f;
        }
    }

    /** Interpolated spin angle for rendering with a partial tick. */
    public static float angle(float partialTick) {
        float delta = spinAngle - lastSpinAngle;
        float result = lastSpinAngle + delta * partialTick;
        return normalize(result);
    }

    private static float normalize(float angle) {
        float a = angle % 360.0f;
        if (a < 0.0f) {
            a += 360.0f;
        }
        return a;
    }
}
