package h5;

import r5.a;

/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public final class p0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ce.e f15510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f15511b;

    public p0(r0 r0Var, r5.c cVar) {
        this.f15511b = r0Var;
        this.f15510a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f15511b.f15543x.f29015a instanceof a.b) {
            return;
        }
        try {
            this.f15510a.get();
            g5.l.d().a(r0.f15528z, "Starting work for " + this.f15511b.f15531c.f27071c);
            r0 r0Var = this.f15511b;
            r0Var.f15543x.k(r0Var.f15532d.d());
        } catch (Throwable th2) {
            this.f15511b.f15543x.j(th2);
        }
    }
}
