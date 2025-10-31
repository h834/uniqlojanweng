package kj;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideCmsERDataManagerV1Factory.java */
/* loaded from: classes2.dex */
public final class i implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21039a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21040b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21041c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21042d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21043e;

    public /* synthetic */ i(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, int i10) {
        this.f21039a = i10;
        this.f21040b = dVar;
        this.f21041c = dVar2;
        this.f21042d = dVar3;
        this.f21043e = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21039a;
        wr.a aVar = this.f21043e;
        wr.a aVar2 = this.f21042d;
        wr.a aVar3 = this.f21041c;
        wr.a aVar4 = this.f21040b;
        switch (i10) {
            case 0:
                s7.j cmsRemoteV1 = (s7.j) aVar4.get();
                a8.f devicesDataManager = (a8.f) aVar3.get();
                w7.x navigationMapper = (w7.x) aVar2.get();
                l8.d localNavigationReader = (l8.d) aVar.get();
                Intrinsics.checkNotNullParameter(cmsRemoteV1, "cmsRemoteV1");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(navigationMapper, "navigationMapper");
                Intrinsics.checkNotNullParameter(localNavigationReader, "localNavigationReader");
                return new l8.b(cmsRemoteV1, devicesDataManager, navigationMapper, localNavigationReader);
            case 1:
                n8.h remote = (n8.h) aVar4.get();
                n8.g local = (n8.g) aVar3.get();
                a8.f devicesDataManager2 = (a8.f) aVar2.get();
                w7.x mapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                return new n8.f(remote, local, devicesDataManager2, mapper);
            case 2:
                Application application = (Application) aVar4.get();
                q8.a accountPreferences = (q8.a) aVar3.get();
                w7.b0 userAgentProvider = (w7.b0) aVar2.get();
                k7.b endpoint = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(userAgentProvider, "userAgentProvider");
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                return new t8.i(application, accountPreferences, userAgentProvider.a(), endpoint);
            case 3:
                String defaultPlayStoreLink = (String) aVar4.get();
                String defaultForceUpdateText = (String) aVar3.get();
                String defaultVPRoomRestrictionMessageText = (String) aVar2.get();
                ah.d remoteConfig = (ah.d) aVar.get();
                Intrinsics.checkNotNullParameter(defaultPlayStoreLink, "defaultPlayStoreLink");
                Intrinsics.checkNotNullParameter(defaultForceUpdateText, "defaultForceUpdateText");
                Intrinsics.checkNotNullParameter(defaultVPRoomRestrictionMessageText, "defaultVPRoomRestrictionMessageText");
                Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
                return new s8.e(defaultPlayStoreLink, defaultForceUpdateText, defaultVPRoomRestrictionMessageText, remoteConfig);
            case 4:
                return new uj.l((w8.a) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get(), (an.i1) aVar.get());
            case 5:
                return new ok.c((wq.o) aVar4.get(), (wq.o) aVar3.get(), (an.i1) aVar2.get(), (c8.i) aVar.get());
            case 6:
                return new kl.g((kl.a) aVar4.get(), (rk.l) aVar3.get(), (hj.a) aVar2.get(), (hj.j) aVar.get());
            default:
                return new ql.i((ql.b) aVar4.get(), (hj.j) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
        }
    }
}
