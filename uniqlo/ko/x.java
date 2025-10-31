package ko;

import lj.b;
import zl.g3;

/* compiled from: ProductListTabFragment.kt */
/* loaded from: classes2.dex */
public final class x implements b.InterfaceC0295b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g3 f21779a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f21780b;

    public x(g3 g3Var, w wVar) {
        this.f21779a = g3Var;
        this.f21780b = wVar;
    }

    @Override // lj.b.InterfaceC0295b
    public final void a(int i10) {
        g3.a aVar;
        String str;
        g3 g3Var = this.f21779a;
        if (i10 < g3Var.f38635c.size() && (str = (aVar = g3Var.f38635c.get(i10)).f38642f) != null) {
            w wVar = this.f21780b;
            wVar.u0().f(wVar, str, aVar.f38638b);
        }
    }
}
