package wl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class o0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final o0<T> f34754a = new o0<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, a0.a.k("fetchProductListByRecommendation error: ", it.getMessage()), new Object[0]);
    }
}
