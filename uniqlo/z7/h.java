package z7;

import com.fastretailing.data.coupon.entity.CouponUnreads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class h<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object, Object> f38097a;

    public h(j<Object, Object, Object> jVar) {
        this.f38097a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        CouponUnreads it = (CouponUnreads) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        j<Object, Object, Object> jVar = this.f38097a;
        jVar.f38106g.c(jVar.f38103d.a(it));
    }
}
