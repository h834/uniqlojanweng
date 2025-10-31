package zl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class t0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38924a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38925b;

    public t0(j0 j0Var, boolean z10) {
        this.f38924a = j0Var;
        this.f38925b = z10;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z10 = this.f38925b;
        j0 j0Var = this.f38924a;
        j0Var.C5(new gk.o(it, null, null, new s0(j0Var, z10), null, 22));
    }
}
