package np;

import mp.c;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class d1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f24755a;

    public d1(c1 c1Var) {
        this.f24755a = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1Var = this.f24755a;
        c1Var.f24692q = null;
        c1Var.f24685j.a(c.a.INFO, "CONNECTING after backoff");
        c1.b(c1Var, mp.l.CONNECTING);
        c1.i(c1Var);
    }
}
