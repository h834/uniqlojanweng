package ol;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Onboarding.kt */
/* loaded from: classes2.dex */
public final class m {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m CA_NATIVE_FIRST;
    public static final m CA_NATIVE_SECOND;
    public static final m CA_NATIVE_THIRD;

    @NotNull
    public static final a Companion;
    public static final m FIRST;
    public static final m GLOBAL_FIRST;
    public static final m GLOBAL_LAST;
    public static final m LAST;

    @NotNull
    private static final List<m> NativeCAOnboarding;
    public static final m SECOND;
    public static final m THIRD;

    @NotNull
    private static final List<m> allGlobalOnboardings;

    @NotNull
    private static final List<m> allOnboardings;

    @NotNull
    private static final List<m> allPlstOnboadings;
    private final int animation;
    private final int message;
    private final int position;
    private final int title;

    /* compiled from: Onboarding.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ m[] $values() {
        return new m[]{FIRST, SECOND, THIRD, LAST, GLOBAL_FIRST, GLOBAL_LAST, CA_NATIVE_FIRST, CA_NATIVE_SECOND, CA_NATIVE_THIRD};
    }

    static {
        m mVar = new m("FIRST", 0, R.string.text_app_onboarding_title01, R.string.text_onboarding_instruction01, R.raw.onboarding_scene_1, 0);
        FIRST = mVar;
        m mVar2 = new m("SECOND", 1, R.string.text_app_onboarding_title02, R.string.text_onboarding_instruction02, R.raw.onboarding_scene_2, 1);
        SECOND = mVar2;
        m mVar3 = new m("THIRD", 2, R.string.text_app_onboarding_title03, R.string.text_onboarding_instruction03, R.raw.onboarding_scene_3, 2);
        THIRD = mVar3;
        m mVar4 = new m("LAST", 3, R.string.text_app_onboarding_title04, R.string.text_onboarding_instruction04, R.raw.onboarding_scene_4, 3);
        LAST = mVar4;
        m mVar5 = new m("GLOBAL_FIRST", 4, R.string.text_app_onboarding_title01, R.string.text_onboarding_instruction01, R.raw.global_onboarding_scene_1, 0);
        GLOBAL_FIRST = mVar5;
        m mVar6 = new m("GLOBAL_LAST", 5, R.string.text_app_onboarding_title04, R.string.text_onboarding_instruction04, R.raw.global_onboarding_scene_4, 2);
        GLOBAL_LAST = mVar6;
        m mVar7 = new m("CA_NATIVE_FIRST", 6, R.string.text_app_onboarding_title01, R.string.text_onboarding_instruction01, R.raw.onboarding_scene_ca_fr_1, 0);
        CA_NATIVE_FIRST = mVar7;
        m mVar8 = new m("CA_NATIVE_SECOND", 7, R.string.text_app_onboarding_title02, R.string.text_onboarding_instruction02, R.raw.onboarding_scene_ca_fr_2, 1);
        CA_NATIVE_SECOND = mVar8;
        m mVar9 = new m("CA_NATIVE_THIRD", 8, R.string.text_app_onboarding_title04, R.string.text_onboarding_instruction04, R.raw.onboarding_scene_ca_fr_3, 2);
        CA_NATIVE_THIRD = mVar9;
        m[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
        allOnboardings = zr.p.e(mVar, mVar2, mVar3, mVar4);
        allPlstOnboadings = zr.p.e(mVar, mVar2, mVar4);
        allGlobalOnboardings = zr.p.e(mVar5, mVar2, mVar6);
        NativeCAOnboarding = zr.p.e(mVar7, mVar8, mVar9);
    }

    private m(String str, int i10, int i11, int i12, int i13, int i14) {
        this.title = i11;
        this.message = i12;
        this.animation = i13;
        this.position = i14;
    }

    @NotNull
    public static fs.a<m> getEntries() {
        return $ENTRIES;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    public final int getAnimation() {
        return this.animation;
    }

    public final int getMessage() {
        return this.message;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getTitle() {
        return this.title;
    }
}
