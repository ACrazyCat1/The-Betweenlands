package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class AnadiaMotion extends ModelMotion {
    private final ModelPart set1_pectoralfin_right1a;
    private final ModelPart set1_pectoralfin_right1b;
    private final ModelPart set1_pelvicfin_right1;
    private final ModelPart set1_pectoralfin_left1b;
    private final ModelPart set1_tail_bass;
    private final ModelPart set1_pelvicfin_left1;
    private final ModelPart set1_caudalfin1;
    private final ModelPart set1_pectoralfin_left1a;
    private final ModelPart set1_jaw;
    private final ModelPart set1_tail_back;
    private final ModelPart set2_tail_back;
    private final ModelPart set2_pelvicfin_left1;
    private final ModelPart set2_pectoralfin_left1b;
    private final ModelPart set2_pelvicfin_right1;
    private final ModelPart set2_pectoralfin_right1b;
    private final ModelPart set2_head_jaw;
    private final ModelPart set2_pectoralfin_right1a;
    private final ModelPart set2_tail_bass;
    private final ModelPart set2_pectoralfin_left1a;
    private final ModelPart set2_caudalfin1;
    private final ModelPart set3_pectoralfin_left1a;
    private final ModelPart set3_pectoralfin_right1b;
    private final ModelPart set3_pelvicfin_right1;
    private final ModelPart set3_pectoralfin_left1b;
    private final ModelPart set3_head_jaw;
    private final ModelPart set3_tail_back;
    private final ModelPart set3_pelvicfin_left1;
    private final ModelPart set3_pectoralfin_right1a;
    private final ModelPart set3_tail_bass;
    private final ModelPart set3_caudalfin1;

    AnadiaMotion(ModelPart tree) {
        super(tree);
        set1_pectoralfin_right1a = tree.getChild("set1_body_main").getChild("set1_body_bass").getChild("set1_pectoralfin_right1a");
        set1_pectoralfin_right1b = set1_pectoralfin_right1a.getChild("set1_pectoralfin_right1b");
        set1_pelvicfin_right1 = tree.getChild("set1_body_main").getChild("set1_body_bass").getChild("set1_body_back").getChild("set1_pelvicfin_right1");
        set1_pectoralfin_left1b = tree.getChild("set1_body_main").getChild("set1_body_bass").getChild("set1_pectoralfin_left1a").getChild("set1_pectoralfin_left1b");
        set1_tail_bass = tree.getChild("set1_tail_main").getChild("set1_tail_bass");
        set1_pelvicfin_left1 = tree.getChild("set1_body_main").getChild("set1_body_bass").getChild("set1_body_back").getChild("set1_pelvicfin_left1");
        set1_caudalfin1 = tree.getChild("set1_tail_main").getChild("set1_tail_bass").getChild("set1_tail_back").getChild("set1_caudalfin1");
        set1_pectoralfin_left1a = tree.getChild("set1_body_main").getChild("set1_body_bass").getChild("set1_pectoralfin_left1a");
        set1_jaw = tree.getChild("set1_head_main").getChild("set1_head_bass").getChild("set1_jaw");
        set1_tail_back = set1_tail_bass.getChild("set1_tail_back");
        set2_tail_back = tree.getChild("set2_tail_main").getChild("set2_tail_bass").getChild("set2_tail_back");
        set2_pelvicfin_left1 = tree.getChild("set2_body_main").getChild("set2_body_bass").getChild("set2_body_back").getChild("set2_pelvicfin_left1");
        set2_pectoralfin_left1b = tree.getChild("set2_body_main").getChild("set2_body_bass").getChild("set2_pectoralfin_left1a").getChild("set2_pectoralfin_left1b");
        set2_pelvicfin_right1 = tree.getChild("set2_body_main").getChild("set2_body_bass").getChild("set2_body_back").getChild("set2_pelvicfin_right1");
        set2_pectoralfin_right1b = tree.getChild("set2_body_main").getChild("set2_body_bass").getChild("set2_pectoralfin_right1a").getChild("set2_pectoralfin_right1b");
        set2_head_jaw = tree.getChild("set2_head_main").getChild("set2_head_bass").getChild("set2_head_jaw");
        set2_pectoralfin_right1a = tree.getChild("set2_body_main").getChild("set2_body_bass").getChild("set2_pectoralfin_right1a");
        set2_tail_bass = tree.getChild("set2_tail_main").getChild("set2_tail_bass");
        set2_pectoralfin_left1a = tree.getChild("set2_body_main").getChild("set2_body_bass").getChild("set2_pectoralfin_left1a");
        set2_caudalfin1 = set2_tail_back.getChild("set2_caudalfin1");
        set3_pectoralfin_left1a = tree.getChild("set3_body_main").getChild("set3_body_bass").getChild("set3_pectoralfin_left1a");
        set3_pectoralfin_right1b = tree.getChild("set3_body_main").getChild("set3_body_bass").getChild("set3_pectoralfin_right1a").getChild("set3_pectoralfin_right1b");
        set3_pelvicfin_right1 = tree.getChild("set3_body_main").getChild("set3_body_bass").getChild("set3_body_mid").getChild("set3_body_back").getChild("set3_pelvicfin_right1");
        set3_pectoralfin_left1b = set3_pectoralfin_left1a.getChild("set3_pectoralfin_left1b");
        set3_head_jaw = tree.getChild("set3_head_main").getChild("set3_head_bass").getChild("set3_head_2").getChild("set3_head_jaw");
        set3_tail_back = tree.getChild("set3_tail_main").getChild("set3_tail_bass").getChild("set3_tail_mid").getChild("set3_tail_back");
        set3_pelvicfin_left1 = tree.getChild("set3_body_main").getChild("set3_body_bass").getChild("set3_body_mid").getChild("set3_body_back").getChild("set3_pelvicfin_left1");
        set3_pectoralfin_right1a = tree.getChild("set3_body_main").getChild("set3_body_bass").getChild("set3_pectoralfin_right1a");
        set3_tail_bass = tree.getChild("set3_tail_main").getChild("set3_tail_bass");
        set3_caudalfin1 = set3_tail_back.getChild("set3_caudalfin1");
    }

    @Override
    protected void animate(MotionInput input) {
        float swing = input.swing();
        float speed = input.speed();
        float frame = input.age();
        if (input.flag("Still")) {
            swing = 0;
            speed = 0;
            frame = 0;
        }
        switch (input.skin().charAt(7) - '0') {
        default:
        case 1:
            walk(set1_jaw, (1.5F - input.value("FishSize", 1F)) * 0.25F, 0.35F, false, 0.0F, 0F, frame, 1F - speed);
            break;
        case 2:
            walk(set2_head_jaw, (1.5F - input.value("FishSize", 1F)) * 0.25F, 0.35F, false, 0.0F, 0F, frame, 1F - speed);
            break;
        case 3:
            walk(set3_head_jaw, (1.5F - input.value("FishSize", 1F)) * 0.25F, 0.35F, false, 0.0F, 0F, frame, 1F - speed);
            break;
        }
        switch (input.skin().charAt(7) - '0') {
        default:
        case 1:
            swing(set1_tail_bass, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.0625F + speed);
            swing(set1_tail_back, 0.5F, 0.5F, false, 1.0F, 0F, frame, 0.0625F + speed);
            swing(set1_caudalfin1, 0.5F, 0.5F, false, 2.0F, 0F, frame, 0.0625F + speed);
            break;
        case 2:
            swing(set2_tail_bass, 0.75F, 0.35F, false, 0.0F, 0F, frame, 0.0625F + speed);
            swing(set2_tail_back, 0.75F, 0.35F, false, 1.0F, 0F, frame, 0.0625F + speed);
            swing(set2_caudalfin1, 0.75F, 0.35F, false, 2.0F, 0F, frame, 0.0625F + speed);
            break;
        case 3:
            swing(set3_tail_bass, 1F, 0.25F, false, 0.0F, 0F, frame, 0.0625F + speed);
            swing(set3_tail_back, 1F, 0.25F, false, 1.0F, 0F, frame, 0.0625F + speed);
            swing(set3_caudalfin1, 1F, 0.25F, false, 2.0F, 0F, frame, 0.0625F + speed);
            break;
        }
        switch (input.skin().charAt(7) - '0') {
        default:
        case 1:
            swing(set1_pelvicfin_left1, 0.25F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
            swing(set1_pelvicfin_right1, 0.25F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
            swing(set1_pectoralfin_left1a, 0.25F, 0.5F, true, 1.0F, 0F, frame, 0.125F + speed);
            swing(set1_pectoralfin_left1b, 0.25F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
            swing(set1_pectoralfin_right1a, 0.25F, 0.5F, false, 1.0F, 0F, frame, 0.125F + speed);
            swing(set1_pectoralfin_right1b, 0.25F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
            walk(set1_pectoralfin_left1a, 0.25F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            walk(set1_pectoralfin_right1a, 0.25F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            flap(set1_pectoralfin_left1a, 0.25F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            flap(set1_pectoralfin_right1a, 0.25F, 0.5F, true, 0.0F, 0F, frame, 0.125F + speed);
            break;
        case 2:
            swing(set2_pelvicfin_left1, 0.5F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
            swing(set2_pelvicfin_right1, 0.5F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
            swing(set2_pectoralfin_left1a, 0.5F, 0.5F, true, 1.0F, 0F, frame, 0.125F + speed);
            swing(set2_pectoralfin_left1b, 0.5F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
            swing(set2_pectoralfin_right1a, 0.5F, 0.5F, false, 1.0F, 0F, frame, 0.125F + speed);
            swing(set2_pectoralfin_right1b, 0.5F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
            walk(set2_pectoralfin_left1a, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            walk(set2_pectoralfin_right1a, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            flap(set2_pectoralfin_left1a, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            flap(set2_pectoralfin_right1a, 0.5F, 0.5F, true, 0.0F, 0F, frame, 0.125F + speed);
            break;
        case 3:
            swing(set3_pelvicfin_left1, 0.5F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
            swing(set3_pelvicfin_right1, 0.5F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
            swing(set3_pectoralfin_left1a, 0.5F, 0.5F, true, 1.0F, 0F, frame, 0.125F + speed);
            swing(set3_pectoralfin_left1b, 0.5F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
            swing(set3_pectoralfin_right1a, 0.5F, 0.5F, false, 1.0F, 0F, frame, 0.125F + speed);
            swing(set3_pectoralfin_right1b, 0.5F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
            walk(set3_pectoralfin_left1a, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            walk(set3_pectoralfin_right1a, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            flap(set3_pectoralfin_left1a, 0.5F, 0.5F, false, 0.0F, 0F, frame, 0.125F + speed);
            flap(set3_pectoralfin_right1a, 0.5F, 0.5F, true, 0.0F, 0F, frame, 0.125F + speed);
            break;
        }
    }
}
