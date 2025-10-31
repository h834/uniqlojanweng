package zl;

import am.e;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class w1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f38974a;

    public w1(m1 m1Var) {
        this.f38974a = m1Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        int intValue = ((Number) obj).intValue();
        m1 m1Var = this.f38974a;
        if (!m1Var.K()) {
            e.c.a aVar = e.c.Companion;
            Integer valueOf = Integer.valueOf(intValue);
            aVar.getClass();
            e.c a10 = e.c.a.a(valueOf);
            if (a10 != m1Var.g0) {
                m1Var.g0 = a10;
                m1Var.A.s(a10);
            }
        }
        Boolean bool = Boolean.FALSE;
        m1.z(m1Var, true, false, bool, bool, m1Var.f38770l1, bool, 40);
    }
}
