package vm;

import com.fastretailing.data.product.entity.StyleHintGender;
import com.fastretailing.data.product.entity.StyleHintUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleListApiMapper.kt */
/* loaded from: classes2.dex */
public final class k {

    /* compiled from: StyleListApiMapper.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33536a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f33537b;

        static {
            int[] iArr = new int[wm.g.values().length];
            try {
                iArr[wm.g.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wm.g.WOMEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wm.g.MEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wm.g.KIDS_BABY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f33536a = iArr;
            int[] iArr2 = new int[gk.m.values().length];
            try {
                iArr2[gk.m.INCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[gk.m.CM.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f33537b = iArr2;
        }
    }

    @NotNull
    public static String a(@NotNull wm.g option) {
        Intrinsics.checkNotNullParameter(option, "option");
        int i10 = a.f33536a[option.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return StyleHintGender.KIDS_BABY.getApiRequestVal();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return StyleHintGender.MEN.getApiRequestVal();
            }
            return StyleHintGender.WOMEN.getApiRequestVal();
        }
        return StyleHintGender.ALL.getApiRequestVal();
    }

    @NotNull
    public static String b(@NotNull gk.m unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        int i10 = a.f33537b[unit.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return "";
            }
            return StyleHintUnit.CM.getApiRequestVal();
        }
        return StyleHintUnit.INCH.getApiRequestVal();
    }
}
