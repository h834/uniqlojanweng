package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultExecutor.kt */
/* loaded from: classes2.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p0 f34955a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String str;
        boolean z10;
        p0 p0Var;
        int i10 = bt.z.f7011a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z10 = Boolean.parseBoolean(str);
        } else {
            z10 = false;
        }
        if (!z10) {
            p0Var = l0.f34946r;
        } else {
            dt.c cVar = w0.f35006a;
            z1 z1Var = bt.q.f7001a;
            z1Var.J0();
            if (!(z1Var instanceof p0)) {
                p0Var = l0.f34946r;
            } else {
                p0Var = (p0) z1Var;
            }
        }
        f34955a = p0Var;
    }
}
