package mk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final h<T> f23266a = new h<>();

    @Override // yq.k
    public final boolean test(Object obj) {
        nk.e it = (nk.e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.f24509a != -1 || (!it.a().isEmpty())) {
            return true;
        }
        return false;
    }
}
