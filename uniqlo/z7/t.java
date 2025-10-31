package z7;

import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponItem_;
import com.fastretailing.data.history.entity.SearchHistory;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38130a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38131b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38132c;

    public /* synthetic */ t(int i10, Object obj, Object obj2) {
        this.f38130a = i10;
        this.f38132c = obj;
        this.f38131b = obj2;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f38130a;
        Object obj = this.f38131b;
        Object obj2 = this.f38132c;
        switch (i10) {
            case 0:
                u this$0 = (u) obj2;
                String memberCouponId = (String) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(memberCouponId, "$memberCouponId");
                QueryBuilder<CouponItem> builder = this$0.f38134b.i();
                Intrinsics.checkNotNullExpressionValue(builder, "builder");
                builder.e(CouponItem_.memberCouponId, memberCouponId, QueryBuilder.b.CASE_INSENSITIVE);
                Query<CouponItem> a10 = builder.a();
                Intrinsics.checkNotNullExpressionValue(a10, "builder.build()");
                a10.C();
                CouponItem couponItem = (CouponItem) a10.a(new a8.g(a10, 6));
                if (couponItem != null) {
                    this$0.f38134b.g(CouponItem.copy$default(couponItem, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.TRUE, null, 196607, null));
                    return;
                }
                return;
            case 1:
                a8.i this$02 = (a8.i) obj2;
                String newLoginHash = (String) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(newLoginHash, "$newLoginHash");
                this$02.f408c.z(newLoginHash);
                return;
            case 2:
                d8.d this$03 = (d8.d) obj2;
                SearchHistory history = (SearchHistory) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(history, "$history");
                this$03.f11795a.b(history);
                return;
            default:
                q8.o this$04 = (q8.o) obj2;
                String sub = (String) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intrinsics.checkNotNullParameter(sub, "$sub");
                this$04.f28243a.h(sub);
                return;
        }
    }
}
