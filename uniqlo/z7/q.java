package z7;

import com.fastretailing.data.coupon.entity.CouponUnreads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class q<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s<Object, Object, Object> f38120a;

    public q(s<Object, Object, Object> sVar) {
        this.f38120a = sVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        CouponUnreads it = (CouponUnreads) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        s<Object, Object, Object> sVar = this.f38120a;
        sVar.f38129g.c(sVar.f38126d.a(it));
    }
}
