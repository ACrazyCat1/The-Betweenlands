package thebetweenlands.client;

import org.joml.Quaternionf;

public interface ModelElementRotation {
    Transform thebetweenlands$getTransform();

    void thebetweenlands$setTransform(Transform transform);

    record Transform(Quaternionf rotation, boolean localCoordinates) {}
}
