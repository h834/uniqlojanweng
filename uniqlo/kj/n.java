package kj;

import android.app.Application;
import com.fastretailing.data.bodygram.entity.BodygramLocal;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideInventoryDataManagerFactory.java */
/* loaded from: classes2.dex */
public final class n implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21143a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21144b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21145c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21146d;

    public /* synthetic */ n(wr.a aVar, wr.a aVar2, wr.a aVar3, int i10) {
        this.f21143a = i10;
        this.f21144b = aVar;
        this.f21145c = aVar2;
        this.f21146d = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        e8.a aVar;
        r8.u2 u2Var;
        a8.v vVar;
        x8.m mVar;
        int i10 = this.f21143a;
        wr.a aVar2 = this.f21146d;
        wr.a aVar3 = this.f21145c;
        wr.a aVar4 = this.f21144b;
        switch (i10) {
            case 0:
                an.a0 config = (an.a0) aVar4.get();
                jp.a inventoryDataManagerV1 = lp.a.a(aVar3);
                jp.a inventoryDataManagerV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(inventoryDataManagerV1, "inventoryDataManagerV1");
                Intrinsics.checkNotNullParameter(inventoryDataManagerV2, "inventoryDataManagerV2");
                if (a.f20870a[config.x().ordinal()] == 1) {
                    Object obj = inventoryDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    aVar = (e8.a) obj;
                } else {
                    Object obj2 = inventoryDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    aVar = (e8.a) obj2;
                }
                ac.g.h(aVar);
                return aVar;
            case 1:
                m8.f remote = (m8.f) aVar4.get();
                a8.f devicesDataManager = (a8.f) aVar3.get();
                q8.a accountPreferences = (q8.a) aVar2.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                return new m8.d(remote, devicesDataManager, accountPreferences);
            case 2:
                u8.d remote2 = (u8.d) aVar4.get();
                w7.x reviewMapper = (w7.x) aVar3.get();
                a8.f devicesDataManager2 = (a8.f) aVar2.get();
                Intrinsics.checkNotNullParameter(remote2, "remote");
                Intrinsics.checkNotNullParameter(reviewMapper, "reviewMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                return new u8.b(remote2, reviewMapper, devicesDataManager2);
            case 3:
                an.a0 config2 = (an.a0) aVar4.get();
                jp.a stylesDataManagerV1 = lp.a.a(aVar3);
                jp.a stylesDataManagerV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config2, "config");
                Intrinsics.checkNotNullParameter(stylesDataManagerV1, "stylesDataManagerV1");
                Intrinsics.checkNotNullParameter(stylesDataManagerV2, "stylesDataManagerV2");
                if (a.f20870a[config2.x().ordinal()] == 1) {
                    Object obj3 = stylesDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    u2Var = (r8.u2) obj3;
                } else {
                    Object obj4 = stylesDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    u2Var = (r8.u2) obj4;
                }
                ac.g.h(u2Var);
                return u2Var;
            case 4:
                an.a0 config3 = (an.a0) aVar4.get();
                jp.a devicesRemoteV1 = lp.a.a(aVar3);
                jp.a devicesRemoteV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config3, "config");
                Intrinsics.checkNotNullParameter(devicesRemoteV1, "devicesRemoteV1");
                Intrinsics.checkNotNullParameter(devicesRemoteV2, "devicesRemoteV2");
                if (j0.f21064a[config3.x().ordinal()] == 1) {
                    Object obj5 = devicesRemoteV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    vVar = (a8.v) obj5;
                } else {
                    Object obj6 = devicesRemoteV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    vVar = (a8.v) obj6;
                }
                ac.g.h(vVar);
                return vVar;
            case 5:
                an.a0 config4 = (an.a0) aVar4.get();
                jp.a storeRemoteV1 = lp.a.a(aVar3);
                jp.a storeRemoteV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config4, "config");
                Intrinsics.checkNotNullParameter(storeRemoteV1, "storeRemoteV1");
                Intrinsics.checkNotNullParameter(storeRemoteV2, "storeRemoteV2");
                if (j0.f21064a[config4.x().ordinal()] == 1) {
                    Object obj7 = storeRemoteV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                    mVar = (x8.m) obj7;
                } else {
                    Object obj8 = storeRemoteV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                    mVar = (x8.m) obj8;
                }
                ac.g.h(mVar);
                return mVar;
            case 6:
                q7.d bodygramRemote = (q7.d) aVar4.get();
                BodygramLocal bodygramLocal = (BodygramLocal) aVar3.get();
                w7.x garmentSupportMapper = (w7.x) aVar2.get();
                Intrinsics.checkNotNullParameter(bodygramRemote, "bodygramRemote");
                Intrinsics.checkNotNullParameter(bodygramLocal, "bodygramLocal");
                Intrinsics.checkNotNullParameter(garmentSupportMapper, "garmentSupportMapper");
                return new q7.c(bodygramRemote, bodygramLocal, garmentSupportMapper);
            case 7:
                Application application = (Application) aVar4.get();
                q8.a accountPreferences2 = (q8.a) aVar3.get();
                an.a0 featureFlagsConfiguration = (an.a0) aVar2.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(accountPreferences2, "accountPreferences");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(application);
                Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                return new hj.j(firebaseAnalytics, accountPreferences2, featureFlagsConfiguration);
            case 8:
                i8.e remote3 = (i8.e) aVar4.get();
                w7.x loginMapper = (w7.x) aVar3.get();
                a8.f devicesDataManager3 = (a8.f) aVar2.get();
                Intrinsics.checkNotNullParameter(remote3, "remote");
                Intrinsics.checkNotNullParameter(loginMapper, "loginMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager3, "devicesDataManager");
                return new i8.d(remote3, loginMapper, devicesDataManager3);
            case 9:
                Application application2 = (Application) aVar4.get();
                y7.a cookieDataManager = (y7.a) aVar3.get();
                w7.b0 userAgentProvider = (w7.b0) aVar2.get();
                Intrinsics.checkNotNullParameter(application2, "application");
                Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
                Intrinsics.checkNotNullParameter(userAgentProvider, "userAgentProvider");
                return new t8.b(application2, cookieDataManager, userAgentProvider.a());
            default:
                return new jl.h((jl.a) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get());
        }
    }
}
