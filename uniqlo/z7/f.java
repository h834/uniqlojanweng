package z7;

import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponList;
import com.fastretailing.data.coupon.entity.CouponListItem;
import com.fastretailing.data.coupon.entity.CouponResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class f<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object, Object> f38089a;

    public f(j<Object, Object, Object> jVar) {
        this.f38089a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<CouponListItem> items;
        Pair pair;
        CouponItem copy$default;
        CouponList couponList = (CouponList) obj;
        Intrinsics.checkNotNullParameter(couponList, "couponList");
        CouponResult result = couponList.getResult();
        if (result != null && (items = result.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (CouponListItem couponListItem : items) {
                CouponItem coupon = couponListItem.getCoupon();
                if (coupon != null && (copy$default = CouponItem.copy$default(coupon, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, couponListItem.getMemberCouponId(), 131071, null)) != null) {
                    pair = new Pair(copy$default, couponListItem.getUsageData());
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            j<Object, Object, Object> jVar = this.f38089a;
            jVar.h.c(Boolean.TRUE);
            jVar.f38101b.c(arrayList, false);
        }
    }
}
