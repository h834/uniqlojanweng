package mk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f23267a;

    public i(e eVar) {
        this.f23267a = eVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        nk.e it = (nk.e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f23267a.f23248k = it;
    }
}
