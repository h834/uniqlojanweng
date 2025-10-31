package np;

import mp.o0;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class g1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mp.l0 f24891a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f24892b;

    public g1(c1 c1Var, mp.l0 l0Var) {
        this.f24892b = c1Var;
        this.f24891a = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mp.l lVar = this.f24892b.f24698x.f23515a;
        mp.l lVar2 = mp.l.SHUTDOWN;
        if (lVar == lVar2) {
            return;
        }
        c1 c1Var = this.f24892b;
        c1Var.f24699y = this.f24891a;
        y1 y1Var = c1Var.f24697w;
        c1 c1Var2 = this.f24892b;
        x xVar = c1Var2.f24696v;
        c1Var2.f24697w = null;
        c1 c1Var3 = this.f24892b;
        c1Var3.f24696v = null;
        c1.b(c1Var3, lVar2);
        this.f24892b.f24688m.a();
        if (this.f24892b.f24695t.isEmpty()) {
            c1 c1Var4 = this.f24892b;
            c1Var4.getClass();
            c1Var4.f24687l.execute(new h1(c1Var4));
        }
        c1 c1Var5 = this.f24892b;
        c1Var5.f24687l.d();
        o0.b bVar = c1Var5.f24692q;
        if (bVar != null) {
            bVar.a();
            c1Var5.f24692q = null;
            c1Var5.f24690o = null;
        }
        o0.b bVar2 = this.f24892b.f24693r;
        if (bVar2 != null) {
            bVar2.a();
            this.f24892b.f24694s.h(this.f24891a);
            c1 c1Var6 = this.f24892b;
            c1Var6.f24693r = null;
            c1Var6.f24694s = null;
        }
        if (y1Var != null) {
            y1Var.h(this.f24891a);
        }
        if (xVar != null) {
            xVar.h(this.f24891a);
        }
    }
}
