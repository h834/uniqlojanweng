package np;

import mp.c;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class e1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f24762a;

    public e1(c1 c1Var) {
        this.f24762a = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f24762a.f24698x.f23515a == mp.l.IDLE) {
            this.f24762a.f24685j.a(c.a.INFO, "CONNECTING as requested");
            c1.b(this.f24762a, mp.l.CONNECTING);
            c1.i(this.f24762a);
        }
    }
}
