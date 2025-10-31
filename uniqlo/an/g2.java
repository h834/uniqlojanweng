package an;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Urls.kt */
/* loaded from: classes2.dex */
public final class g2 {

    /* compiled from: Urls.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1504a;

        static {
            int[] iArr = new int[xl.e1.values().length];
            try {
                iArr[xl.e1.BOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xl.e1.HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1504a = iArr;
        }
    }

    public static final String a(xl.e1 e1Var, String str) {
        int i10 = a.f1504a[e1Var.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return "stylehint";
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.a(str, "V1")) {
            return "stylebook";
        }
        return "stylingbook";
    }
}
