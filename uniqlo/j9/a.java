package j9;

import ac.g;
import an.a0;
import an.i1;
import android.app.Application;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import com.fastretailing.data.bodygram.entity.BodygramLocalImpl;
import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCache;
import com.uniqlo.sg.catalogue.R;
import dm.o;
import gk.u;
import hj.j;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import s7.k;
import uj.e;
import uj.q;
import w7.h;

/* compiled from: PaymentDataModule_ProvideDocomoDataManagerFactory.java */
/* loaded from: classes.dex */
public final class a implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17866a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17867b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f17866a = i10;
        this.f17867b = obj;
    }

    public final String a() {
        int i10 = this.f17866a;
        Object obj = this.f17867b;
        switch (i10) {
            case 7:
                k7.b endpoint = (k7.b) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                endpoint.f();
                return "https://conf.uw.docomo.ne.jp";
            case 8:
            default:
                Application application = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application, "application");
                String str = application.getFilesDir().getPath() + "/navigation_cms.json";
                g.h(str);
                return str;
            case 9:
                Application application2 = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application2, "application");
                String string = application2.getString(R.string.playstore_default_url, application2.getPackageName());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                g.h(string);
                return string;
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f17866a;
        Object obj = this.f17867b;
        switch (i10) {
            case 0:
                h9.c remote = (h9.c) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                return new h9.b(remote);
            case 1:
                Application app = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(app, "app");
                return new i1(app);
            case 2:
                k cmsRemoteV2 = (k) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(cmsRemoteV2, "cmsRemoteV2");
                return new l8.c(cmsRemoteV2);
            case 3:
                p8.a remote2 = (p8.a) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(remote2, "remote");
                return new p8.c(remote2);
            case 4:
                Application application = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application, "application");
                Object systemService = application.getSystemService("connectivity");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                return (ConnectivityManager) systemService;
            case 5:
                Application application2 = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application2, "application");
                Resources resources = application2.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                return new u(resources);
            case 6:
                h localFactory = (h) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                io.objectbox.a C = localFactory.a().C(BodyGramRecommendedSizeCache.class);
                Intrinsics.checkNotNullExpressionValue(C, "boxFor(T::class.java)");
                return new BodygramLocalImpl(C);
            case 7:
                return a();
            case 8:
                Application application3 = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application3, "application");
                SharedPreferences sharedPreferences = application3.getSharedPreferences("favorite_all", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                return new c8.d(sharedPreferences);
            case 9:
                return a();
            case 10:
                return a();
            case 11:
                File cacheDir = (File) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
                return new Cache(cacheDir, 314572800L);
            case 12:
                return new e((j) ((wr.a) obj).get());
            case 13:
                return new q((j) ((wr.a) obj).get());
            case 14:
                return new lk.c((lk.a) ((wr.a) obj).get());
            case 15:
                return new o((a0) ((wr.a) obj).get());
            default:
                gg.c cVar = ((qg.a) obj).f28482b;
                g.f(cVar);
                return cVar;
        }
    }
}
