package z7;

import com.fastretailing.data.coupon.entity.CouponItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s<Object, Object, Object> f38111a;

    public n(s<Object, Object, Object> sVar) {
        this.f38111a = sVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List<CouponItem> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f38111a.f38125c.a(it);
    }
}
