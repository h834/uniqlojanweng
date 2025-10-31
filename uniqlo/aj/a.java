package aj;

import org.jetbrains.annotations.NotNull;

/* compiled from: ArrowOrientation.kt */
/* loaded from: classes2.dex */
public enum a {
    BOTTOM,
    TOP,
    START,
    END;


    @NotNull
    public static final C0015a Companion = new C0015a();

    /* compiled from: ArrowOrientation.kt */
    /* renamed from: aj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0015a {

        /* compiled from: ArrowOrientation.kt */
        /* renamed from: aj.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0016a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1023a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.END.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f1023a = iArr;
            }
        }
    }
}
