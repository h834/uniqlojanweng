package lj;

import an.s1;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* compiled from: TimeZone.kt */
/* loaded from: classes2.dex */
public final class p0 {

    /* compiled from: TimeZone.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22530a;

        static {
            int[] iArr = new int[s1.values().length];
            try {
                iArr[s1.JP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s1.CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s1.AU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s1.TH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[s1.ID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[s1.VN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[s1.IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[s1.PH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[s1.SG.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[s1.MY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[s1.US.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f22530a = iArr;
        }
    }

    @NotNull
    public static final TimeZone a() {
        String str;
        a1 a1Var = ac.g.f451b;
        if (a1Var != null) {
            switch (a.f22530a[l0.a(a1Var).ordinal()]) {
                case 1:
                    str = "GMT+9";
                    break;
                case 2:
                    str = "GMT-5";
                    break;
                case 3:
                    str = "GMT+10";
                    break;
                case 4:
                case 5:
                case 6:
                    str = "GMT+7";
                    break;
                case 7:
                    str = "GMT+5:30";
                    break;
                case 8:
                case 9:
                case 10:
                    str = "GMT+8";
                    break;
                case 11:
                    str = "GMT-4";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            TimeZone timeZone = TimeZone.getTimeZone(str);
            Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(...)");
            return timeZone;
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }
}
