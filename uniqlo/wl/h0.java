package wl;

import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34493b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gm.a f34494c;

    public h0(e0 e0Var, int i10, gm.a aVar) {
        this.f34492a = e0Var;
        this.f34493b = i10;
        this.f34494c = aVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        o.a b9;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        e0 e0Var = this.f34492a;
        e0Var.S.c(new hm.e(this.f34493b, this.f34494c, false));
        b9 = gk.p.b(it, o.a.DEFAULT);
        if (b9 == o.a.DUPLICATE_SUBMISSION_ERROR) {
            e0Var.W.c(an.o1.f1589a);
        } else {
            e0Var.C5(new gk.o(it, null, b9, null, null, 26));
        }
    }
}
