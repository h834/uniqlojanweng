package mp;

import wd.h;

/* compiled from: PartialForwardingClientCall.java */
/* loaded from: classes2.dex */
public abstract class h0<ReqT, RespT> extends d<ReqT, RespT> {
    @Override // mp.d
    public void a(String str, Throwable th2) {
        f().a(str, th2);
    }

    @Override // mp.d
    public final void b() {
        f().b();
    }

    @Override // mp.d
    public final void c(int i10) {
        f().c(i10);
    }

    public abstract d<?, ?> f();

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(f(), "delegate");
        return c10.toString();
    }
}
