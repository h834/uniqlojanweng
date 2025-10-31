package zl;

import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductRecommendationListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class a3<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d3 f38524a;

    public a3(d3 d3Var) {
        this.f38524a = d3Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        o.a b9;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, a0.a.k("error: ", it.getMessage()), new Object[0]);
        d3 d3Var = this.f38524a;
        d3Var.E5();
        b9 = gk.p.b(it, o.a.DEFAULT);
        o.a aVar = o.a.ACCESS_RESTRICTION;
        if (b9 == aVar) {
            d3Var.C5(new gk.o(it, null, aVar, null, null, 26));
        }
    }
}
