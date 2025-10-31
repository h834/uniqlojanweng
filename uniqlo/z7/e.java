package z7;

import com.fastretailing.data.coupon.entity.CouponItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class e<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object, Object> f38088a;

    public e(j<Object, Object, Object> jVar) {
        this.f38088a = jVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List<CouponItem> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f38088a.f38102c.a(it);
    }
}
