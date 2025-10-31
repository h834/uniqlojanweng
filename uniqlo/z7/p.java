package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class p extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s<Object, Object, Object> f38113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<CouponEnvironment> f38114b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CouponOrder f38115c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponSortBy f38116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<String> f38117e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f38118f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Boolean f38119i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p(s<Object, Object, Object> sVar, List<? extends CouponEnvironment> list, CouponOrder couponOrder, CouponSortBy couponSortBy, List<String> list2, Boolean bool, Boolean bool2) {
        super(0);
        this.f38113a = sVar;
        this.f38114b = list;
        this.f38115c = couponOrder;
        this.f38116d = couponSortBy;
        this.f38117e = list2;
        this.f38118f = bool;
        this.f38119i = bool2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f38113a.f(this.f38114b, this.f38115c, this.f38116d, this.f38117e, this.f38118f, this.f38119i, false);
    }
}
