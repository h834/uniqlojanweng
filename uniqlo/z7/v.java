package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import com.fastretailing.data.coupon.entity.CouponUnreads;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponRemote.kt */
/* loaded from: classes.dex */
public interface v {

    /* compiled from: CouponRemote.kt */
    /* loaded from: classes.dex */
    public static final class a {
    }

    @NotNull
    wq.p<CouponUnreads> a(Boolean bool);

    @NotNull
    dr.r b(@NotNull String str, @NotNull CouponEnvironment couponEnvironment, Long l10, String str2, String str3, String str4, String str5, String str6);

    @NotNull
    ir.h c(List list, CouponOrder couponOrder, CouponSortBy couponSortBy, Boolean bool, Boolean bool2);
}
