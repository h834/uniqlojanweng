package z7;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponItemSpa;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import com.fastretailing.data.coupon.entity.CouponUnreads;
import com.fastretailing.data.coupon.entity.CouponUnreadsResult;
import com.fastretailing.data.coupon.entity.CouponUsedV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponRemoteV2.kt */
/* loaded from: classes.dex */
public final class x implements v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f38138a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f38139b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f38140c;

    /* compiled from: CouponRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/coupons/unreads")
        wq.p<st.d<SPAResponseT<CouponUnreadsResult>>> a(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2);

        @ut.p("{region}/api/native-app/v5/{locale}/coupons/{couponId}")
        @NotNull
        wq.b b(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("couponId") @NotNull String str3, @ut.a @NotNull CouponUsedV2 couponUsedV2);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/coupons")
        wq.p<st.d<SPAResponseT<List<CouponItemSpa>>>> c(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("couponEnv") String str3);
    }

    /* compiled from: CouponRemoteV2.kt */
    /* loaded from: classes.dex */
    public static final class b<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final b<T, R> f38141a = new b<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return new CouponUnreads(it.getStatus(), (CouponUnreadsResult) it.getResult());
        }
    }

    public x(@NotNull a spaApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f38138a = spaApi;
        this.f38139b = apiParameter;
        this.f38140c = handler;
    }

    @Override // z7.v
    @NotNull
    public final wq.p<CouponUnreads> a(Boolean bool) {
        w7.b bVar = this.f38139b;
        ir.n nVar = new ir.n(w7.s.f(this.f38138a.a(bVar.B0(), bVar.getLocale()), this.f38140c), b.f38141a);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // z7.v
    @NotNull
    public final dr.r b(@NotNull String couponId, @NotNull CouponEnvironment environment, Long l10, String str, String str2, String str3, String str4, String str5) {
        String str6;
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        w7.b bVar = this.f38139b;
        String B0 = bVar.B0();
        String locale = bVar.getLocale();
        if (l10 != null) {
            str6 = l10.toString();
        } else {
            str6 = null;
        }
        return w7.s.e(this.f38138a.b(B0, locale, couponId, new CouponUsedV2(str6, str, str2, str3, str5)), this.f38140c);
    }

    @Override // z7.v
    @NotNull
    public final ir.h c(List list, CouponOrder couponOrder, CouponSortBy couponSortBy, Boolean bool, Boolean bool2) {
        String str;
        w7.b bVar = this.f38139b;
        String B0 = bVar.B0();
        String locale = bVar.getLocale();
        if (list != null) {
            str = w7.s.g(list);
        } else {
            str = null;
        }
        return w7.s.f(this.f38138a.c(B0, locale, str), this.f38140c);
    }
}
