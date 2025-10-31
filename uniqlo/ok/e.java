package ok;

import kotlin.jvm.internal.Intrinsics;
import ok.d;

/* compiled from: FavoriteActionMenuViewModel.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f25876a;

    public e(d dVar) {
        this.f25876a = dVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f25876a.x(d.a.DELETE_FAILED);
    }
}
