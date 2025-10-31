package z7;

import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import hr.a0;
import hr.f0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponDataManager.kt */
/* loaded from: classes.dex */
public interface a<COUPON_LIST, UNREAD_COUPON, COUPON> {
    @NotNull
    a0 a();

    @NotNull
    a0 b();

    @NotNull
    f0 c();

    @NotNull
    dr.r d(Boolean bool, boolean z10);

    @NotNull
    hr.v e(boolean z10);

    @NotNull
    dr.r f(List list, CouponOrder couponOrder, CouponSortBy couponSortBy, List list2, Boolean bool, Boolean bool2, boolean z10);

    @NotNull
    dr.h p0(@NotNull String str);

    @NotNull
    dr.a z0(@NotNull ArrayList arrayList);
}
