package com.fastretailing.data.product.entity.local;

import an.i2;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.search.entity.SearchStoreItem;
import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.local.StoreCache;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.uniqlo.sg.catalogue.R;
import h9.q;
import io.objectbox.BoxStore;
import kotlin.jvm.internal.Intrinsics;
import p9.t0;
import q8.b1;
import q8.u0;
import q8.v;
import z7.u;

/* compiled from: ProductIqSharedPrefLocal_Factory.java */
/* loaded from: classes.dex */
public final class k implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8121a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8122b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f8121a = i10;
        this.f8122b = obj;
    }

    public final String a() {
        int i10 = this.f8121a;
        Object obj = this.f8122b;
        switch (i10) {
            case 9:
                k7.b endpoint = (k7.b) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                String a10 = endpoint.a();
                ac.g.h(a10);
                return a10;
            case 10:
                k7.b endpoint2 = (k7.b) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(endpoint2, "endpoint");
                String g4 = endpoint2.g();
                ac.g.h(g4);
                return g4;
            case 11:
            case 12:
            default:
                Application application = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application, "application");
                String string = application.getString(R.string.login_scheme);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ac.g.h(string);
                return string;
            case 13:
                Application application2 = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application2, "application");
                String str = application2.getFilesDir().getPath() + "/cms_new_home.json";
                ac.g.h(str);
                return str;
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f8121a;
        Object obj = this.f8122b;
        switch (i10) {
            case 0:
                return new j((SharedPreferences) ((wr.a) obj).get());
            case 1:
                q paymentDataManager = (q) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(paymentDataManager, "paymentDataManager");
                return new g9.h(paymentDataManager);
            case 2:
                return new t0((q) ((wr.a) obj).get());
            case 3:
                Application app = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(app, "app");
                Context applicationContext = app.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new i2(applicationContext);
            case 4:
                n7.c remote = (n7.c) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                return new n7.b(remote);
            case 5:
                v commonPreferences = (v) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(commonPreferences, "commonPreferences");
                return new q8.t0(commonPreferences);
            case 6:
                jh.h gson = (jh.h) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(gson, "gson");
                return new w7.a(gson);
            case 7:
                w7.h localFactory = (w7.h) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                BoxStore a10 = localFactory.a();
                io.objectbox.a C = localFactory.a().C(CouponItem.class);
                Intrinsics.checkNotNullExpressionValue(C, "boxFor(T::class.java)");
                return new u(a10, C);
            case 8:
                w7.h factory = (w7.h) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(factory, "factory");
                io.objectbox.a C2 = factory.a().C(StoreCache.class);
                Intrinsics.checkNotNullExpressionValue(C2, "boxFor(T::class.java)");
                jh.h hVar = factory.f34079a;
                return new x8.l(C2, new w7.e(Store.class, hVar), new w7.e(SearchStoreItem.class, hVar));
            case 9:
                return a();
            case 10:
                return a();
            case 11:
                SharedPreferences sharedPreferences = (SharedPreferences) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
                return new u0(sharedPreferences);
            case 12:
                Application application = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application, "application");
                SharedPreferences sharedPreferences2 = application.getSharedPreferences("region_data", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                return new b1(sharedPreferences2);
            case 13:
                return a();
            case 14:
                return a();
            case 15:
                return new zk.d((zk.b) ((wr.a) obj).get());
            case 16:
                return new fm.d((fm.a) ((wr.a) obj).get());
            default:
                ((qg.a) obj).getClass();
                RemoteConfigManager remoteConfigManager = RemoteConfigManager.getInstance();
                ac.g.f(remoteConfigManager);
                return remoteConfigManager;
        }
    }
}
