package is;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qs.b;
import qs.c;

/* compiled from: JDK8PlatformImplementations.kt */
/* loaded from: classes2.dex */
public final class a extends hs.a {

    /* compiled from: JDK8PlatformImplementations.kt */
    @Metadata
    /* renamed from: is.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0248a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0248a f17545a = new C0248a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f17546b;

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
                f17546b = num2;
            }
            num = null;
            if (num != null) {
            }
            f17546b = num2;
        }
    }

    @NotNull
    public final c b() {
        boolean z10;
        Integer num = C0248a.f17546b;
        if (num != null && num.intValue() < 34) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return new rs.a();
        }
        return new b();
    }
}
