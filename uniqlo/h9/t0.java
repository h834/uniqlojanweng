package h9;

import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentRemote.kt */
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f15734a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f15735b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f15736c;

    /* compiled from: PaymentRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @ut.o("{region}/api/native-app/v5/{locale}/coupons/promotion/{promotionCode}")
        @NotNull
        wq.p<st.d<SPAResponseT<k9.y>>> a(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("promotionCode") @NotNull String str3);

        @ut.o("{region}/api/native-app/v5/{locale}/uqpay/payment-options/activation")
        @NotNull
        wq.b b(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.a @NotNull k9.d dVar, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.b("{region}/api/native-app/v5/{locale}/uqpay/payment-options")
        wq.b c(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("type") @NotNull String str3, @ut.t("code") @NotNull String str4, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/email/verification")
        wq.p<st.d<SPAResponseT<k9.p>>> d(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2);

        @ut.o("{region}/api/native-app/v5/{locale}/uqpay/payment-options/registration")
        @NotNull
        wq.p<st.d<k9.a0>> e(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.a @NotNull k9.q qVar, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.b("{region}/api/native-app/v5/{locale}/uqpay")
        wq.b f(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("sendEmail") boolean z10, @ut.t("httpFailure") boolean z11);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/uqpay/access-token")
        wq.p<st.d<SPAResponseT<k9.b>>> g(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("deviceId") @NotNull String str3);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/uqpay/payment-options")
        wq.p<st.d<SPAResponseT<k9.c>>> h(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2);

        @ut.o("{region}/api/native-app/v5/{locale}/notifications/devices/token")
        @NotNull
        wq.b i(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.a @NotNull k9.r rVar, @ut.i("fr-app-name") @NotNull String str3);

        @ut.o("{region}/api/native-app/v5/{locale}/uqpay/accounts")
        @NotNull
        wq.b j(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.a @NotNull k9.v vVar);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/uqpay/banks")
        wq.p<st.d<k9.h>> k(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("httpFailure") boolean z10);
    }

    public t0(@NotNull a spaApi, @NotNull w7.b apiParameter, @NotNull w7.a apiErrorHandler) {
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        this.f15734a = spaApi;
        this.f15735b = apiParameter;
        this.f15736c = apiErrorHandler;
    }

    @NotNull
    public final dr.r a() {
        vt.a.f33658a.a("deleteDevice", new Object[0]);
        w7.b bVar = this.f15735b;
        return w7.s.e(this.f15734a.f(bVar.B0(), bVar.getLocale(), false, true), this.f15736c);
    }

    @NotNull
    public final dr.r b(@NotNull k9.v type) {
        Intrinsics.checkNotNullParameter(type, "type");
        vt.a.f33658a.a("registerDevice : " + type, new Object[0]);
        w7.b bVar = this.f15735b;
        return w7.s.e(this.f15734a.j(bVar.B0(), bVar.getLocale(), type), this.f15736c);
    }

    @NotNull
    public final ir.h c(@NotNull k9.q type) {
        Intrinsics.checkNotNullParameter(type, "type");
        vt.a.f33658a.a("registerPayment : " + type, new Object[0]);
        w7.b bVar = this.f15735b;
        return w7.s.f(this.f15734a.e(bVar.B0(), bVar.getLocale(), type, true), this.f15736c);
    }
}
