package v9;

import android.app.Application;
import kj.p6;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import r8.b1;
import zl.f3;
import zl.i0;

/* compiled from: CardRegistrationViewModel_Factory.java */
/* loaded from: classes.dex */
public final class e0 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33234a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f33235b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f33236c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f33237d;

    public /* synthetic */ e0(wr.a aVar, wr.a aVar2, wr.a aVar3, int i10) {
        this.f33234a = i10;
        this.f33235b = aVar;
        this.f33236c = aVar2;
        this.f33237d = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        l7.a aVar;
        p7.a aVar2;
        z7.a aVar3;
        u8.a aVar4;
        int i10 = this.f33234a;
        wr.a aVar5 = this.f33237d;
        wr.a aVar6 = this.f33236c;
        wr.a aVar7 = this.f33235b;
        switch (i10) {
            case 0:
                return new d0((l7.a) aVar6.get(), (g9.h) aVar5.get(), (h9.q) aVar7.get());
            case 1:
                an.a0 config = (an.a0) aVar7.get();
                jp.a accountDataManagerV1 = lp.a.a(aVar6);
                jp.a accountDataManagerV2 = lp.a.a(aVar5);
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(accountDataManagerV1, "accountDataManagerV1");
                Intrinsics.checkNotNullParameter(accountDataManagerV2, "accountDataManagerV2");
                if (kj.a.f20870a[config.x().ordinal()] == 1) {
                    Object obj = accountDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    aVar = (l7.a) obj;
                } else {
                    Object obj2 = accountDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    aVar = (l7.a) obj2;
                }
                ac.g.h(aVar);
                return aVar;
            case 2:
                an.a0 config2 = (an.a0) aVar7.get();
                jp.a basketDataManagerV1 = lp.a.a(aVar6);
                jp.a basketDataManagerV2 = lp.a.a(aVar5);
                Intrinsics.checkNotNullParameter(config2, "config");
                Intrinsics.checkNotNullParameter(basketDataManagerV1, "basketDataManagerV1");
                Intrinsics.checkNotNullParameter(basketDataManagerV2, "basketDataManagerV2");
                if (kj.a.f20870a[config2.x().ordinal()] == 1) {
                    Object obj3 = basketDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    aVar2 = (p7.a) obj3;
                } else {
                    Object obj4 = basketDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    aVar2 = (p7.a) obj4;
                }
                ac.g.h(aVar2);
                return aVar2;
            case 3:
                an.a0 config3 = (an.a0) aVar7.get();
                jp.a couponDataManagerV1 = lp.a.a(aVar6);
                jp.a couponDataManagerV2 = lp.a.a(aVar5);
                Intrinsics.checkNotNullParameter(config3, "config");
                Intrinsics.checkNotNullParameter(couponDataManagerV1, "couponDataManagerV1");
                Intrinsics.checkNotNullParameter(couponDataManagerV2, "couponDataManagerV2");
                if (kj.a.f20870a[config3.x().ordinal()] == 1) {
                    Object obj5 = couponDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    aVar3 = (z7.a) obj5;
                } else {
                    Object obj6 = couponDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    aVar3 = (z7.a) obj6;
                }
                ac.g.h(aVar3);
                return aVar3;
            case 4:
                an.a0 config4 = (an.a0) aVar7.get();
                jp.a reviewDataManagerV1 = lp.a.a(aVar6);
                jp.a reviewDataManagerV2 = lp.a.a(aVar5);
                Intrinsics.checkNotNullParameter(config4, "config");
                Intrinsics.checkNotNullParameter(reviewDataManagerV1, "reviewDataManagerV1");
                Intrinsics.checkNotNullParameter(reviewDataManagerV2, "reviewDataManagerV2");
                if (kj.a.f20870a[config4.x().ordinal()] == 1) {
                    Object obj7 = reviewDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                    aVar4 = (u8.a) obj7;
                } else {
                    Object obj8 = reviewDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                    aVar4 = (u8.a) obj8;
                }
                ac.g.h(aVar4);
                return aVar4;
            case 5:
                p6 p6Var = (p6) aVar7.get();
                OkHttpClient okHttpClient = (OkHttpClient) aVar6.get();
                String str = (String) aVar5.get();
                b1 b1Var = (b1) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, b1.class);
                ac.g.h(b1Var);
                return b1Var;
            case 6:
                Application application = (Application) aVar7.get();
                q8.a accountPreferences = (q8.a) aVar6.get();
                w7.b0 userAgentProvider = (w7.b0) aVar5.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(userAgentProvider, "userAgentProvider");
                return new t8.d(application, accountPreferences, userAgentProvider.a());
            case 7:
                return new ak.m((ak.a) aVar7.get(), (dm.b) aVar6.get(), (wq.o) aVar5.get());
            case 8:
                return new ol.e((ol.c) aVar7.get(), (km.a) aVar6.get(), (hj.j) aVar5.get());
            case 9:
                return new dm.y((i0) aVar7.get(), (an.a0) aVar6.get(), (f3) aVar5.get());
            default:
                return new rm.c((rm.a) aVar7.get(), (wq.o) aVar6.get(), (wq.o) aVar5.get());
        }
    }
}
