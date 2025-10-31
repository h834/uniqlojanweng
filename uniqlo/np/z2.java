package np;

import java.io.Closeable;
import np.c3;
import np.z1;

/* compiled from: SquelchLateMessagesAvailableDeframerListener.java */
/* loaded from: classes2.dex */
public final class z2 extends q0 {

    /* renamed from: a, reason: collision with root package name */
    public final z1.b f25426a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f25427b;

    public z2(y0 y0Var) {
        this.f25426a = y0Var;
    }

    @Override // np.z1.b
    public final void a(c3.a aVar) {
        if (this.f25427b) {
            if (aVar instanceof Closeable) {
                v0.b((Closeable) aVar);
                return;
            }
            return;
        }
        this.f25426a.a(aVar);
    }

    @Override // np.z1.b
    public final void c(boolean z10) {
        this.f25427b = true;
        this.f25426a.c(z10);
    }

    @Override // np.z1.b
    public final void e(Throwable th2) {
        this.f25427b = true;
        this.f25426a.e(th2);
    }
}
