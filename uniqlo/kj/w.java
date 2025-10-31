package kj;

import android.app.Application;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalMapperModule_ProvideCmsInfoContentV2MapperFactory.java */
/* loaded from: classes2.dex */
public final class w implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21357a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21358b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21359c;

    public /* synthetic */ w(lp.d dVar, lp.d dVar2, int i10) {
        this.f21357a = i10;
        this.f21358b = dVar;
        this.f21359c = dVar2;
    }

    public final w7.x a() {
        int i10 = this.f21357a;
        wr.a aVar = this.f21359c;
        wr.a aVar2 = this.f21358b;
        switch (i10) {
            case 0:
                k7.b endpoint = (k7.b) aVar2.get();
                w7.b apiParameter = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                return new zl.l(endpoint, apiParameter);
            default:
                an.a0 featureFlagsConfiguration = (an.a0) aVar2.get();
                gk.t resourceProvider = (gk.t) aVar.get();
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
                return new wl.u(featureFlagsConfiguration, resourceProvider);
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21357a;
        wr.a aVar = this.f21359c;
        wr.a aVar2 = this.f21358b;
        switch (i10) {
            case 0:
                return a();
            case 1:
                return a();
            case 2:
                Application application = (Application) aVar2.get();
                an.a0 featureFlagsConfiguration = (an.a0) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                if (featureFlagsConfiguration.t0()) {
                    return new hj.c(application);
                }
                return new hj.h();
            case 3:
                Application application2 = (Application) aVar2.get();
                k7.a dataErrorObserver = (k7.a) aVar.get();
                Intrinsics.checkNotNullParameter(application2, "application");
                Intrinsics.checkNotNullParameter(dataErrorObserver, "dataErrorObserver");
                Context applicationContext = application2.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new h8.d(applicationContext, dataErrorObserver);
            default:
                q8.a accountPreferences = (q8.a) aVar2.get();
                k7.b endpoint = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                return new t8.a(accountPreferences, endpoint);
        }
    }
}
