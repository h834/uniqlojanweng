package mk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class u<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23279a;

    public u(v vVar) {
        this.f23279a = vVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        tj.a it = (tj.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        v vVar = this.f23279a;
        vVar.f23287x = it;
        if (it.f31711c) {
            Runnable runnable = vVar.f23288y;
            if (runnable != null) {
                runnable.run();
            }
            vVar.f23288y = null;
        }
    }
}
