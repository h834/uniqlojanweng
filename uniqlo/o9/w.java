package o9;

import a8.f0;
import an.b1;
import an.d1;
import an.m1;
import an.n1;
import an.r1;
import an.s1;
import an.t0;
import an.z;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import q8.a1;
import wl.b0;

/* compiled from: PayWebViewModel_Factory.java */
/* loaded from: classes.dex */
public final class w implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25762a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f25763b;

    public /* synthetic */ w(wr.a aVar, int i10) {
        this.f25762a = i10;
        this.f25763b = aVar;
    }

    public final String a() {
        s1 s1Var;
        int i10 = this.f25762a;
        wr.a aVar = this.f25763b;
        switch (i10) {
            case 8:
                k7.b endpoint = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                endpoint.b();
                return "https://fitfinder.body2fit.bodygram.com/v2/";
            case 11:
                Application application = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                String str = application.getFilesDir().getPath() + "/message.json";
                ac.g.h(str);
                return str;
            default:
                f0 regionDataManager = (f0) aVar.get();
                Intrinsics.checkNotNullParameter(regionDataManager, "regionDataManager");
                s1.Companion.getClass();
                s1Var = s1.DEFAULT;
                String a10 = regionDataManager.a(s1Var.getCode());
                ac.g.h(a10);
                return a10;
        }
    }

    @Override // wr.a
    public final Object get() {
        nd.p pVar;
        r1 r1Var;
        s1 s1Var;
        List e10;
        switch (this.f25762a) {
            case 0:
                return new v((h9.q) this.f25763b.get());
            case 1:
                Context app = (Application) this.f25763b.get();
                Intrinsics.checkNotNullParameter(app, "app");
                synchronized (nd.d.class) {
                    if (nd.d.f24368a == null) {
                        hb.b bVar = new hb.b();
                        Context applicationContext = app.getApplicationContext();
                        if (applicationContext != null) {
                            app = applicationContext;
                        }
                        d6.b bVar2 = new d6.b(app, 1);
                        bVar.f15764b = bVar2;
                        nd.d.f24368a = new nd.p(bVar2);
                    }
                    pVar = nd.d.f24368a;
                }
                nd.b bVar3 = (nd.b) pVar.f24404a.zza();
                Intrinsics.checkNotNullExpressionValue(bVar3, "create(...)");
                ac.g.h(bVar3);
                return bVar3;
            case 2:
                k7.b endpoint = (k7.b) this.f25763b.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                CookieManager cookieManager = CookieManager.getInstance();
                Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
                return new y7.d(cookieManager, endpoint);
            case 3:
                a1 regionPreferences = (a1) this.f25763b.get();
                Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
                r1.Companion.getClass();
                r1Var = r1.DEFAULT;
                String code = r1Var.getCode();
                s1.Companion.getClass();
                s1Var = s1.DEFAULT;
                return new w7.c(code, s1Var.getCode(), regionPreferences);
            case 4:
                String brand = (String) this.f25763b.get();
                Intrinsics.checkNotNullParameter(brand, "brand");
                boolean a10 = Intrinsics.a(brand, r1.UQ.getCode());
                b1 b1Var = b1.f1312c;
                z zVar = z.f1904c;
                n1 n1Var = n1.f1587c;
                t0 t0Var = t0.f1613c;
                if (a10) {
                    e10 = zr.p.e(t0Var, n1Var, zVar, m1.f1585c, b1Var);
                } else {
                    e10 = zr.p.e(t0Var, n1Var, zVar, d1.f1423c, b1Var);
                }
                ac.g.h(e10);
                return e10;
            case 5:
                w7.h localFactory = (w7.h) this.f25763b.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                SharedPreferences preferences = localFactory.f34082d;
                Intrinsics.checkNotNullExpressionValue(preferences, "preferences");
                return new o7.d(preferences, localFactory.f34079a);
            case 6:
                c8.c sharedPreference = (c8.c) this.f25763b.get();
                Intrinsics.checkNotNullParameter(sharedPreference, "sharedPreference");
                return new c8.b(sharedPreference);
            case 7:
                w7.h localFactory2 = (w7.h) this.f25763b.get();
                Intrinsics.checkNotNullParameter(localFactory2, "localFactory");
                SharedPreferences preferences2 = localFactory2.f34082d;
                Intrinsics.checkNotNullExpressionValue(preferences2, "preferences");
                return new p8.f(preferences2, localFactory2.f34079a);
            case 8:
                return a();
            case 9:
                Application application = (Application) this.f25763b.get();
                Intrinsics.checkNotNullParameter(application, "application");
                SharedPreferences sharedPreferences = application.getSharedPreferences("account_data", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                return new q8.r(sharedPreferences);
            case 10:
                Application application2 = (Application) this.f25763b.get();
                Intrinsics.checkNotNullParameter(application2, "application");
                SharedPreferences sharedPreferences2 = application2.getSharedPreferences("uqapp", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                ac.g.h(sharedPreferences2);
                return sharedPreferences2;
            case 11:
                return a();
            case 12:
                return a();
            case 13:
                return new sl.d((sl.b) this.f25763b.get());
            case 14:
                return new wl.e((b0) this.f25763b.get());
            default:
                return new pm.n((b0) this.f25763b.get());
        }
    }
}
