package nm;

import gk.n;
import kotlin.jvm.internal.Intrinsics;
import yq.k;

/* compiled from: StoreDetailViewModel.kt */
/* loaded from: classes2.dex */
public final class h<T> implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f24525a;

    public h(j jVar) {
        this.f24525a = jVar;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        n it = (n) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (lj.g.a(this.f24525a.f24530s) == null) {
            return true;
        }
        return false;
    }
}
