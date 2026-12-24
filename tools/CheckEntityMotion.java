import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.nbt.CompoundTag;
import thebetweenlands.client.render.model.animation.EntityMotions;
import thebetweenlands.client.render.model.animation.ModelMotion;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.client.render.model.entity.EntityModelCatalog;

/** Sample shared model trees without starting a client or loading a save. */
public class CheckEntityMotion {
    public static void main(String[] args) {
        var idle = new CompoundTag();
        var action = new CompoundTag();
        String keys = "Attack SwellCount Screaming Ambush Slamming Hanging Eating FlameAttack Hungry RaisedWings "
                + "Chewing Landing LeftHand Blocking Leap RollWeight Scream EyeX EyeY DisappearTicks Jaw Open Tongue "
                + "AttackTicks Hidden Sitting Lantern";
        for (String key : keys.split(" ")) action.putFloat(key, 1);
        action.putFloat("ScreamTicks", 24);
        action.putFloat("ScreechTicks", 38);
        action.putFloat("DeathTicks", 63);
        action.putFloat("PearlTicks", 60);

        int count = 0;
        for (var entry : EntityModelCatalog.entries()) {
            String name = entry.name();
            if (name.startsWith("player")) continue;
            ModelPart root = entry.bake();
            ModelMotion motion = EntityMotions.bind(name, root);
            if (motion == null) continue;
            var first = sample(root, motion, name, 3.5F, idle);
            var next = sample(root, motion, name, 37.125F, idle);
            var other = sample(root, motion, name, 58.6F, action);
            var repeated = sample(root, motion, name, 3.5F, idle);
            if (!first.equals(repeated)) throw new AssertionError("Pose leaked between frames for " + name);
            if (first.equals(next) && first.equals(other)) throw new AssertionError("No pose change for " + name);
            count++;
        }
        if (count < 98) throw new AssertionError("Expected at least 98 animated selections, found " + count);
        System.out.println("Checked " + count + " animated model selections");
    }

    private static List<Float> sample(ModelPart root, ModelMotion motion, String name, float age, CompoundTag actions) {
        motion.apply(new MotionInput(name, null, age, age % 1, age, 0.52F, 17, -11, actions));
        var pose = new ArrayList<Float>();
        root.getAllParts().forEach(p -> {
            for (float value : new float[]{p.xRot, p.yRot, p.zRot, p.x, p.y, p.z,
                    p.xScale, p.yScale, p.zScale, p.visible ? 1 : 0}) {
                if (!Float.isFinite(value)) throw new AssertionError("Invalid transform in " + name);
                pose.add(value);
            }
        });
        return pose;
    }
}
