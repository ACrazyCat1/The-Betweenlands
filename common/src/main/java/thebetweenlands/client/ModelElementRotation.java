package thebetweenlands.client;

import org.joml.Quaternionf;

public interface ModelElementRotation {
    Transform thebetweenlands$getTransform();

    void thebetweenlands$setTransform(Transform transform);

    record Transform(Quaternionf rotation, boolean localCoordinates, Slope slope) {}

    // The unrotated stair faces east. Model rotations handle other facings and top halves.
    enum Slope {
        STRAIGHT, OUTER, INNER;

        public float height(float x, float z) {
            boolean raised = switch (this) {
                case STRAIGHT -> x > 0.5F;
                case OUTER -> x > 0.5F && z > 0.5F;
                case INNER -> x > 0.5F || z > 0.5F;
            };
            return raised ? 1.0F : 3.0F / 16.0F;
        }
    }
}
