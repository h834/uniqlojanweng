package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: MainCoroutineDispatcher.kt */
/* loaded from: classes2.dex */
public abstract class z1 extends d0 {
    @NotNull
    public abstract z1 J0();

    @Override // ws.d0
    @NotNull
    public String toString() {
        z1 z1Var;
        String str;
        dt.c cVar = w0.f35006a;
        z1 z1Var2 = bt.q.f7001a;
        if (this == z1Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                z1Var = z1Var2.J0();
            } catch (UnsupportedOperationException unused) {
                z1Var = null;
            }
            if (this == z1Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            return getClass().getSimpleName() + '@' + k0.a(this);
        }
        return str;
    }
}
