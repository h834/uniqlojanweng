package u9;

import kj.p6;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* compiled from: BankInputFormViewModel_Factory.java */
/* loaded from: classes.dex */
public final class j0 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32415a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f32416b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f32417c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f32418d;

    public /* synthetic */ j0(wr.a aVar, wr.a aVar2, wr.a aVar3, int i10) {
        this.f32415a = i10;
        this.f32416b = aVar;
        this.f32417c = aVar2;
        this.f32418d = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        l7.a aVar;
        l8.a aVar2;
        m8.a aVar3;
        int i10 = this.f32415a;
        wr.a aVar4 = this.f32418d;
        wr.a aVar5 = this.f32417c;
        wr.a aVar6 = this.f32416b;
        switch (i10) {
            case 0:
                h9.q qVar = (h9.q) aVar6.get();
                return new i0((l7.a) aVar4.get(), (g9.h) aVar5.get(), qVar);
            case 1:
                an.a0 config = (an.a0) aVar6.get();
                jp.a accountDataManagerV1 = lp.a.a(aVar5);
                jp.a accountDataManagerV2 = lp.a.a(aVar4);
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
                an.a0 config2 = (an.a0) aVar6.get();
                jp.a cmsERDataManagerV1 = lp.a.a(aVar5);
                jp.a cmsERDataManagerV2 = lp.a.a(aVar4);
                Intrinsics.checkNotNullParameter(config2, "config");
                Intrinsics.checkNotNullParameter(cmsERDataManagerV1, "cmsERDataManagerV1");
                Intrinsics.checkNotNullParameter(cmsERDataManagerV2, "cmsERDataManagerV2");
                if (kj.a.f20870a[config2.x().ordinal()] == 1) {
                    Object obj3 = cmsERDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    aVar2 = (l8.a) obj3;
                } else {
                    Object obj4 = cmsERDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    aVar2 = (l8.a) obj4;
                }
                ac.g.h(aVar2);
                return aVar2;
            case 3:
                an.a0 config3 = (an.a0) aVar6.get();
                jp.a phAccountDataManagerV1 = lp.a.a(aVar5);
                jp.a phAccountDataManagerV2 = lp.a.a(aVar4);
                Intrinsics.checkNotNullParameter(config3, "config");
                Intrinsics.checkNotNullParameter(phAccountDataManagerV1, "phAccountDataManagerV1");
                Intrinsics.checkNotNullParameter(phAccountDataManagerV2, "phAccountDataManagerV2");
                if (kj.a.f20870a[config3.x().ordinal()] == 1) {
                    Object obj5 = phAccountDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    aVar3 = (m8.a) obj5;
                } else {
                    Object obj6 = phAccountDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    aVar3 = (m8.a) obj6;
                }
                ac.g.h(aVar3);
                return aVar3;
            case 4:
                p6 p6Var = (p6) aVar6.get();
                OkHttpClient okHttpClient = (OkHttpClient) aVar5.get();
                String str = (String) aVar4.get();
                r8.a1 a1Var = (r8.a1) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, r8.a1.class);
                ac.g.h(a1Var);
                return a1Var;
            case 5:
                w8.h remote = (w8.h) aVar6.get();
                a8.f devicesDataManager = (a8.f) aVar5.get();
                w7.x mapper = (w7.x) aVar4.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                return new w8.g(remote, devicesDataManager, mapper);
            case 6:
                p6 p6Var2 = (p6) aVar6.get();
                OkHttpClient okHttpClient2 = (OkHttpClient) aVar5.get();
                String str2 = (String) aVar4.get();
                a9.a aVar7 = (a9.a) a0.a.i(p6Var2, "factory", okHttpClient2, "okHttpClient", str2, "baseUrl", okHttpClient2, str2, a9.a.class);
                ac.g.h(aVar7);
                return aVar7;
            case 7:
                return new rk.i((nd.b) aVar6.get(), (rk.e) aVar5.get(), (zm.d) aVar4.get());
            case 8:
                return new dl.h((dl.a) aVar6.get(), (wq.o) aVar5.get(), (wq.o) aVar4.get());
            case 9:
                return new kl.f((kl.a) aVar6.get(), (hj.a) aVar5.get(), (hj.j) aVar4.get());
            default:
                return new vm.i((vm.l) aVar6.get(), (an.a0) aVar5.get(), (wq.o) aVar4.get());
        }
    }
}
