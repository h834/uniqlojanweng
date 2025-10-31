package jk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final g<T> f20342a = new g<>();

    @Override // yq.k
    public final boolean test(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, a0.a.k("consumeCoupons error message = ", it.getMessage()), new Object[0]);
        return true;
    }
}
