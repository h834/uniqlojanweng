package jk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class m<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f20363a;

    public m(j jVar) {
        this.f20363a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f20363a.C5(new gk.o(it, null, null, null, null, 30));
    }
}
