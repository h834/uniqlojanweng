package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponList;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import com.fastretailing.data.coupon.entity.CouponUnreads;
import com.fastretailing.data.coupon.entity.CouponUsedV1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponRemoteV1.kt */
/* loaded from: classes.dex */
public final class w implements v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f38135a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f38136b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f38137c;

    /* compiled from: CouponRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/coupons/unreads")
        wq.p<st.d<CouponUnreads>> a(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("locale") String str3, @ut.t("testMode") Integer num);

        @NotNull
        @ut.f("{brand}/{region}/coupons")
        wq.p<st.d<CouponList>> b(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("locale") String str3, @ut.t("environments") List<CouponEnvironment> list, @ut.t("order") CouponOrder couponOrder, @ut.t("sortBy") CouponSortBy couponSortBy, @ut.t("testMode") Integer num, @ut.t("validate") Integer num2);

        @ut.p("{brand}/{region}/coupons/{couponId}/consumptions")
        @NotNull
        wq.b c(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.s("couponId") @NotNull String str3, @ut.a @NotNull CouponUsedV1 couponUsedV1);
    }

    public w(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f38135a = api;
        this.f38136b = apiParameter;
        this.f38137c = handler;
    }

    @Override // z7.v
    @NotNull
    public final wq.p<CouponUnreads> a(Boolean bool) {
        w7.b bVar = this.f38136b;
        return w7.s.d(this.f38135a.a(bVar.a(), bVar.B0(), bVar.getLocale(), w7.s.h(bool)), this.f38137c);
    }

    @Override // z7.v
    @NotNull
    public final dr.r b(@NotNull String couponId, @NotNull CouponEnvironment environment, Long l10, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        w7.b bVar = this.f38136b;
        return w7.s.c(this.f38135a.c(bVar.a(), bVar.B0(), couponId, new CouponUsedV1(environment, l10, str, str2, str3, str4, str5)), this.f38137c);
    }

    @Override // z7.v
    @NotNull
    public final ir.h c(List list, CouponOrder couponOrder, CouponSortBy couponSortBy, Boolean bool, Boolean bool2) {
        a aVar = this.f38135a;
        w7.b bVar = this.f38136b;
        return w7.s.d(aVar.b(bVar.a(), bVar.B0(), bVar.getLocale(), list, couponOrder, couponSortBy, w7.s.h(bool), w7.s.h(bool2)), this.f38137c);
    }
}
