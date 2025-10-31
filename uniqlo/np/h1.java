package np;

import mp.c;
import np.p1;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class h1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f24904a;

    public h1(c1 c1Var) {
        this.f24904a = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1Var = this.f24904a;
        c1Var.f24685j.a(c.a.INFO, "Terminated");
        p1.o oVar = p1.o.this;
        p1.this.A.remove(c1Var);
        p1 p1Var = p1.this;
        mp.w.b(p1Var.O.f23605b, c1Var);
        p1.i(p1Var);
    }
}
