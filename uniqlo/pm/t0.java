package pm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class t0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27728a;

    public t0(l0 l0Var) {
        this.f27728a = l0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        tj.a it = (tj.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        l0 l0Var = this.f27728a;
        l0Var.e0 = it;
        if (it.f31711c) {
            Runnable runnable = l0Var.f27655f0;
            if (runnable != null) {
                runnable.run();
            }
            l0Var.f27655f0 = null;
        }
    }
}
