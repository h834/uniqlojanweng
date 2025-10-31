package np;

import io.grpc.l;
import wd.h;

/* compiled from: ForwardingNameResolver.java */
/* loaded from: classes2.dex */
public abstract class s0 extends io.grpc.l {

    /* renamed from: a, reason: collision with root package name */
    public final io.grpc.l f25260a;

    public s0(io.grpc.l lVar) {
        this.f25260a = lVar;
    }

    @Override // io.grpc.l
    public String a() {
        return this.f25260a.a();
    }

    @Override // io.grpc.l
    public final void b() {
        this.f25260a.b();
    }

    @Override // io.grpc.l
    public void c() {
        this.f25260a.c();
    }

    @Override // io.grpc.l
    public void d(l.d dVar) {
        this.f25260a.d(dVar);
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f25260a, "delegate");
        return c10.toString();
    }
}
