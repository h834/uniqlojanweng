package hs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JDK7PlatformImplementations.kt */
/* loaded from: classes2.dex */
public class a extends gs.a {

    /* compiled from: JDK7PlatformImplementations.kt */
    @Metadata
    /* renamed from: hs.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0228a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0228a f16585a = new C0228a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f16586b;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
        static {
            Integer num;
            boolean z10;
            Object obj;
            Integer num2 = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            if (obj instanceof Integer) {
                num = (Integer) obj;
                if (num != null) {
                    if (num.intValue() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        num2 = num;
                    }
                }
                f16586b = num2;
            }
            num = null;
            if (num != null) {
            }
            f16586b = num2;
        }
    }

    @Override // gs.a
    public final void a(@NotNull Throwable cause, @NotNull Throwable exception) {
        boolean z10;
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Integer num = C0228a.f16586b;
        if (num != null && num.intValue() < 19) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
