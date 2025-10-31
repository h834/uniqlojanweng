package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: CouponDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class g extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object, Object> f38090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<CouponEnvironment> f38091b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CouponOrder f38092c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponSortBy f38093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<String> f38094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f38095f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Boolean f38096i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(j<Object, Object, Object> jVar, List<? extends CouponEnvironment> list, CouponOrder couponOrder, CouponSortBy couponSortBy, List<String> list2, Boolean bool, Boolean bool2) {
        super(0);
        this.f38090a = jVar;
        this.f38091b = list;
        this.f38092c = couponOrder;
        this.f38093d = couponSortBy;
        this.f38094e = list2;
        this.f38095f = bool;
        this.f38096i = bool2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f38090a.f(this.f38091b, this.f38092c, this.f38093d, this.f38094e, this.f38095f, this.f38096i, false);
    }
}
