package z7;

import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponItem_;
import com.fastretailing.data.coupon.entity.CouponUsageData;
import io.objectbox.BoxStore;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponLocal.kt */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final BoxStore f38133a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<CouponItem> f38134b;

    public u(@NotNull BoxStore boxStore, @NotNull io.objectbox.a<CouponItem> couponBox) {
        Intrinsics.checkNotNullParameter(boxStore, "boxStore");
        Intrinsics.checkNotNullParameter(couponBox, "couponBox");
        this.f38133a = boxStore;
        this.f38134b = couponBox;
    }

    public final void a(@NotNull String memberCouponId) {
        Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
        io.objectbox.a<CouponItem> aVar = this.f38134b;
        QueryBuilder<CouponItem> builder = aVar.i();
        Intrinsics.checkNotNullExpressionValue(builder, "builder");
        builder.e(CouponItem_.memberCouponId, memberCouponId, QueryBuilder.b.CASE_INSENSITIVE);
        Query<CouponItem> a10 = builder.a();
        Intrinsics.checkNotNullExpressionValue(a10, "builder.build()");
        CouponItem d02 = a10.d0();
        if (d02 != null) {
            aVar.g(CouponItem.copy$default(d02, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.TRUE, null, null, null, 245759, null));
        }
    }

    @NotNull
    public final hr.h b() {
        QueryBuilder<CouponItem> builder = this.f38134b.i();
        Intrinsics.checkNotNullExpressionValue(builder, "builder");
        Query<CouponItem> a10 = builder.a();
        Intrinsics.checkNotNullExpressionValue(a10, "builder.build()");
        hr.h a11 = zp.c.a(a10);
        Intrinsics.checkNotNullExpressionValue(a11, "observable(...)");
        return a11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(@NotNull ArrayList coupons, boolean z10) {
        Object obj;
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        QueryBuilder<CouponItem> builder = this.f38134b.i();
        Intrinsics.checkNotNullExpressionValue(builder, "builder");
        io.objectbox.f<CouponItem> memberCouponId = CouponItem_.memberCouponId;
        Intrinsics.checkNotNullExpressionValue(memberCouponId, "memberCouponId");
        ArrayList arrayList = new ArrayList();
        Iterator it = coupons.iterator();
        while (it.hasNext()) {
            String memberCouponId2 = ((CouponItem) ((Pair) it.next()).f21784a).getMemberCouponId();
            if (memberCouponId2 != null) {
                arrayList.add(memberCouponId2);
            }
        }
        builder.h(memberCouponId, (String[]) arrayList.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
        Intrinsics.checkNotNullExpressionValue(builder, "`in`(property, values, stringOrder)");
        Query<CouponItem> a10 = builder.a();
        Intrinsics.checkNotNullExpressionValue(a10, "builder.build()");
        List<CouponItem> M = a10.M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        ArrayList arrayList2 = new ArrayList(zr.q.i(coupons));
        Iterator it2 = coupons.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            CouponItem couponItem = (CouponItem) pair.f21784a;
            CouponUsageData couponUsageData = (CouponUsageData) pair.f21785b;
            Iterator<T> it3 = M.iterator();
            while (true) {
                if (it3.hasNext()) {
                    obj = it3.next();
                    if (Intrinsics.a(couponItem.getMemberCouponId(), ((CouponItem) obj).getMemberCouponId())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            arrayList2.add(couponItem.mergeWith((CouponItem) obj, couponUsageData, z10));
        }
        this.f38133a.s0(new s1.a(13, this, arrayList2));
    }
}
