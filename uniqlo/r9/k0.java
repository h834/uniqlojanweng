package r9;

import an.i1;
import java.io.File;
import kj.p6;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import r8.z0;

/* compiled from: SMSAuthViewModel_Factory.java */
/* loaded from: classes.dex */
public final class k0 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29540a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f29541b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f29542c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f29543d;

    public /* synthetic */ k0(wr.a aVar, wr.a aVar2, wr.a aVar3, int i10) {
        this.f29540a = i10;
        this.f29541b = aVar;
        this.f29542c = aVar2;
        this.f29543d = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        c8.i iVar;
        v8.a aVar;
        w7.x xVar;
        k8.l lVar;
        int i10 = this.f29540a;
        wr.a aVar2 = this.f29543d;
        wr.a aVar3 = this.f29542c;
        wr.a aVar4 = this.f29541b;
        switch (i10) {
            case 0:
                h9.q qVar = (h9.q) aVar4.get();
                return new w((l7.a) aVar2.get(), (g9.h) aVar3.get(), qVar);
            case 1:
                s7.h remote = (s7.h) aVar4.get();
                w7.x mapper = (w7.x) aVar3.get();
                a8.f devicesDataManager = (a8.f) aVar2.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                return new s7.f(remote, mapper, devicesDataManager);
            case 2:
                an.a0 config = (an.a0) aVar4.get();
                jp.a favoriteDataManagerV1 = lp.a.a(aVar3);
                jp.a favoriteDataManagerV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(favoriteDataManagerV1, "favoriteDataManagerV1");
                Intrinsics.checkNotNullParameter(favoriteDataManagerV2, "favoriteDataManagerV2");
                if (kj.a.f20870a[config.x().ordinal()] == 1) {
                    Object obj = favoriteDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    iVar = (c8.i) obj;
                } else {
                    Object obj2 = favoriteDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    iVar = (c8.i) obj2;
                }
                ac.g.h(iVar);
                return iVar;
            case 3:
                an.a0 config2 = (an.a0) aVar4.get();
                jp.a searchDataManagerV1 = lp.a.a(aVar3);
                jp.a searchDataManagerV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config2, "config");
                Intrinsics.checkNotNullParameter(searchDataManagerV1, "searchDataManagerV1");
                Intrinsics.checkNotNullParameter(searchDataManagerV2, "searchDataManagerV2");
                if (kj.a.f20870a[config2.x().ordinal()] == 1) {
                    Object obj3 = searchDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    aVar = (v8.a) obj3;
                } else {
                    Object obj4 = searchDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    aVar = (v8.a) obj4;
                }
                ac.g.h(aVar);
                return aVar;
            case 4:
                an.a0 config3 = (an.a0) aVar4.get();
                jp.a productMapperV1 = lp.a.a(aVar3);
                jp.a productMapperV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config3, "config");
                Intrinsics.checkNotNullParameter(productMapperV1, "productMapperV1");
                Intrinsics.checkNotNullParameter(productMapperV2, "productMapperV2");
                vt.a.f33658a.a("Initializing mapper", new Object[0]);
                if (kj.s.f21289a[config3.x().ordinal()] == 1) {
                    Object obj5 = productMapperV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    xVar = (w7.x) obj5;
                } else {
                    Object obj6 = productMapperV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    xVar = (w7.x) obj6;
                }
                ac.g.h(xVar);
                return xVar;
            case 5:
                an.a0 config4 = (an.a0) aVar4.get();
                jp.a messageRemoteV1 = lp.a.a(aVar3);
                jp.a messageRemoteV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config4, "config");
                Intrinsics.checkNotNullParameter(messageRemoteV1, "messageRemoteV1");
                Intrinsics.checkNotNullParameter(messageRemoteV2, "messageRemoteV2");
                if (kj.j0.f21064a[config4.x().ordinal()] == 1) {
                    Object obj7 = messageRemoteV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                    lVar = (k8.l) obj7;
                } else {
                    Object obj8 = messageRemoteV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                    lVar = (k8.l) obj8;
                }
                ac.g.h(lVar);
                return lVar;
            case 6:
                a8.f devicesDataManager2 = (a8.f) aVar4.get();
                g8.c liveStationBannerRemote = (g8.c) aVar3.get();
                w7.x liveStationBannerMapper = (w7.x) aVar2.get();
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                Intrinsics.checkNotNullParameter(liveStationBannerRemote, "liveStationBannerRemote");
                Intrinsics.checkNotNullParameter(liveStationBannerMapper, "liveStationBannerMapper");
                return new g8.b(devicesDataManager2, liveStationBannerRemote, liveStationBannerMapper);
            case 7:
                w7.h localFactory = (w7.h) aVar4.get();
                String messageFilename = (String) aVar3.get();
                String messageIdFilename = (String) aVar2.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                Intrinsics.checkNotNullParameter(messageFilename, "messageFilename");
                Intrinsics.checkNotNullParameter(messageIdFilename, "messageIdFilename");
                localFactory.getClass();
                Intrinsics.checkNotNullParameter(messageFilename, "messageFilename");
                Intrinsics.checkNotNullParameter(messageIdFilename, "messageIdFilename");
                return new k8.k(new File(messageFilename), new File(messageIdFilename), localFactory.f34079a);
            case 8:
                p6 p6Var = (p6) aVar4.get();
                OkHttpClient okHttpClient = (OkHttpClient) aVar3.get();
                String str = (String) aVar2.get();
                z0 z0Var = (z0) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, z0.class);
                ac.g.h(z0Var);
                return z0Var;
            case 9:
                return new qk.h((qk.a) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get());
            case 10:
                return new sl.c((wq.o) aVar4.get(), (wq.o) aVar3.get(), (i1) aVar2.get());
            default:
                return new gm.l((gm.e) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get());
        }
    }
}
