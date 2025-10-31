package r9;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Onboarding.kt */
/* loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final b FIRST;
    public static final b LAST;
    public static final b SECOND;
    public static final b THIRD;

    @NotNull
    private static final List<b> allOnboardings;
    private final int animation;
    private final int buttonBottomBackgroundColor;
    private final int buttonBottomText;
    private final int buttonBottomTextColor;
    private final int buttonTopBackgroundColor;
    private final int buttonTopText;
    private final int buttonTopTextColor;
    private final int desc;
    private final int position;
    private final boolean useCheckBox;

    /* compiled from: Onboarding.kt */
    /* loaded from: classes.dex */
    public static final class a {
    }

    private static final /* synthetic */ b[] $values() {
        return new b[]{FIRST, SECOND, THIRD, LAST};
    }

    static {
        b bVar = new b("FIRST", 0, R.string.text_uqpay_onboarding_instruction01_with_newline, R.raw.lib_payment_onboarding_scene_1, 0, 0, 0, 0, 0, 0, 0, false, 1016, null);
        FIRST = bVar;
        b bVar2 = new b("SECOND", 1, R.string.text_uqpay_onboarding_instruction02_with_newline, R.raw.lib_payment_onboarding_scene_2, 1, 0, 0, 0, 0, 0, 0, false, 1016, null);
        SECOND = bVar2;
        b bVar3 = new b("THIRD", 2, R.string.text_uqpay_onboarding_instruction03, R.raw.lib_payment_onboarding_scene_3, 2, 0, 0, 0, 0, 0, 0, false, 1016, null);
        THIRD = bVar3;
        b bVar4 = new b("LAST", 3, R.string.text_uqpay_onboarding_instruction04_with_newline, R.raw.lib_payment_onboarding_scene_4, 3, R.string.text_uqpay_terms_of_use, R.color.lib_payment_onboading_3_button_top_text_color, R.color.lib_payment_onboading_3_button_top_background_color, R.string.text_uqpay_start, R.color.lib_payment_onboading_3_button_bottom_text_color, R.color.lib_payment_onboading_3_button_bottom_background_color, true);
        LAST = bVar4;
        b[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
        allOnboardings = zr.p.e(bVar, bVar2, bVar3, bVar4);
    }

    private b(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z10) {
        this.desc = i11;
        this.animation = i12;
        this.position = i13;
        this.buttonTopText = i14;
        this.buttonTopTextColor = i15;
        this.buttonTopBackgroundColor = i16;
        this.buttonBottomText = i17;
        this.buttonBottomTextColor = i18;
        this.buttonBottomBackgroundColor = i19;
        this.useCheckBox = z10;
    }

    @NotNull
    public static fs.a<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final int getAnimation() {
        return this.animation;
    }

    public final int getButtonBottomBackgroundColor() {
        return this.buttonBottomBackgroundColor;
    }

    public final int getButtonBottomText() {
        return this.buttonBottomText;
    }

    public final int getButtonBottomTextColor() {
        return this.buttonBottomTextColor;
    }

    public final int getButtonTopBackgroundColor() {
        return this.buttonTopBackgroundColor;
    }

    public final int getButtonTopText() {
        return this.buttonTopText;
    }

    public final int getButtonTopTextColor() {
        return this.buttonTopTextColor;
    }

    public final int getDesc() {
        return this.desc;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getUseCheckBox() {
        return this.useCheckBox;
    }

    public final boolean isLastPage() {
        if (this == LAST) {
            return true;
        }
        return false;
    }

    public /* synthetic */ b(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z10, int i20, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, i12, i13, (i20 & 8) != 0 ? R.string.lib_payment_empty : i14, (i20 & 16) != 0 ? R.color.zxing_transparent : i15, (i20 & 32) != 0 ? R.color.zxing_transparent : i16, (i20 & 64) != 0 ? R.string.lib_payment_empty : i17, (i20 & 128) != 0 ? R.color.zxing_transparent : i18, (i20 & 256) != 0 ? R.color.zxing_transparent : i19, (i20 & 512) != 0 ? false : z10);
    }
}
