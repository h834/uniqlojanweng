package q9;

import a8.g0;
import a8.z;
import h9.q;
import hj.j;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import q8.a1;
import s7.k;
import w7.x;
import wl.t;

/* compiled from: DPayRegistrationWebViewModel_Factory.java */
/* loaded from: classes.dex */
public final class h implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28304a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f28305b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f28306c;

    public /* synthetic */ h(wr.a aVar, wr.a aVar2, int i10) {
        this.f28304a = i10;
        this.f28305b = aVar;
        this.f28306c = aVar2;
    }

    public final OkHttpClient a() {
        int i10 = this.f28304a;
        wr.a aVar = this.f28306c;
        wr.a aVar2 = this.f28305b;
        switch (i10) {
            case 7:
                OkHttpClient base = (OkHttpClient) aVar2.get();
                File cacheDir = (File) aVar.get();
                Intrinsics.checkNotNullParameter(base, "base");
                Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
                Cache cache = new Cache(cacheDir, 10485760L);
                base.getClass();
                OkHttpClient.Builder builder = new OkHttpClient.Builder(base);
                builder.f26094k = cache;
                return new OkHttpClient(builder);
            default:
                OkHttpClient base2 = (OkHttpClient) aVar2.get();
                File cacheDir2 = (File) aVar.get();
                Intrinsics.checkNotNullParameter(base2, "base");
                Intrinsics.checkNotNullParameter(cacheDir2, "cacheDir");
                Cache cache2 = new Cache(cacheDir2, 10485760L);
                base2.getClass();
                OkHttpClient.Builder builder2 = new OkHttpClient.Builder(base2);
                builder2.f26094k = cache2;
                return new OkHttpClient(builder2);
        }
    }

    public final x b() {
        int i10 = this.f28304a;
        wr.a aVar = this.f28306c;
        wr.a aVar2 = this.f28305b;
        switch (i10) {
            case 2:
                k7.b endpoint = (k7.b) aVar2.get();
                w7.b apiParameter = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                return new ck.a(endpoint, apiParameter);
            case 3:
                k7.b endpoint2 = (k7.b) aVar2.get();
                w7.b apiParameter2 = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint2, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter2, "apiParameter");
                return new t(endpoint2, apiParameter2);
            default:
                k7.b endpoint3 = (k7.b) aVar2.get();
                w7.b apiParameter3 = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint3, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter3, "apiParameter");
                return new zk.a(endpoint3, apiParameter3);
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f28304a;
        wr.a aVar = this.f28306c;
        wr.a aVar2 = this.f28305b;
        switch (i10) {
            case 0:
                return new g((h9.b) aVar2.get(), (q) aVar.get());
            case 1:
                k remote = (k) aVar2.get();
                x mapper = (x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                return new s7.g(remote, mapper);
            case 2:
                return b();
            case 3:
                return b();
            case 4:
                a1 regionPreferences = (a1) aVar2.get();
                z localDataManager = (z) aVar.get();
                Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
                Intrinsics.checkNotNullParameter(localDataManager, "localDataManager");
                return new g0(regionPreferences, localDataManager);
            case 5:
                w7.h localFactory = (w7.h) aVar2.get();
                String filename = (String) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                Intrinsics.checkNotNullParameter(filename, "filename");
                localFactory.getClass();
                Intrinsics.checkNotNullParameter(filename, "filename");
                return new l8.e(new File(filename), localFactory.f34079a);
            case 6:
                return b();
            case 7:
                return a();
            case 8:
                q8.a accountPreferences = (q8.a) aVar2.get();
                k7.b endpoint = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                return new t8.g(accountPreferences, endpoint);
            case 9:
                return a();
            case 10:
                k7.b endpoint2 = (k7.b) aVar2.get();
                w7.b apiParameter = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint2, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                String str = endpoint2.d() + "/" + apiParameter.B0() + "/" + apiParameter.getLocale() + "/cart?basket_id=";
                ac.g.h(str);
                return str;
            default:
                return new pj.g((pj.a) aVar2.get(), (j) aVar.get());
        }
    }
}
