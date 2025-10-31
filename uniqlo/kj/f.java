package kj;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideBasketOrderDataManagerV1Factory.java */
/* loaded from: classes2.dex */
public final class f implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20976a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f20977b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f20978c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f20979d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f20980e;

    public /* synthetic */ f(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, int i10) {
        this.f20976a = i10;
        this.f20977b = dVar;
        this.f20978c = dVar2;
        this.f20979d = dVar3;
        this.f20980e = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f20976a;
        wr.a aVar = this.f20980e;
        wr.a aVar2 = this.f20979d;
        wr.a aVar3 = this.f20978c;
        wr.a aVar4 = this.f20977b;
        switch (i10) {
            case 0:
                p7.i remote = (p7.i) aVar4.get();
                p7.h local = (p7.h) aVar3.get();
                a8.f devicesDataManager = (a8.f) aVar2.get();
                w7.x addBasketMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(addBasketMapper, "addBasketMapper");
                return new p7.b(local, remote, addBasketMapper, devicesDataManager);
            case 1:
                Application application = (Application) aVar4.get();
                q8.a newPreferences = (q8.a) aVar3.get();
                a8.a androidIdProvider = (a8.a) aVar2.get();
                String brand = (String) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(newPreferences, "newPreferences");
                Intrinsics.checkNotNullParameter(androidIdProvider, "androidIdProvider");
                Intrinsics.checkNotNullParameter(brand, "brand");
                return new a8.e0(application, newPreferences, androidIdProvider, brand);
            case 2:
                return new pk.k((pk.d) aVar4.get(), (wl.b0) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
            case 3:
                return new km.b((wq.o) aVar4.get(), (wq.o) aVar3.get(), (an.i1) aVar2.get(), (q8.b) aVar.get());
            default:
                return new pm.s((com.uniqlo.ja.catalogue.screen.storelist.a) aVar4.get(), (an.a0) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
        }
    }
}
