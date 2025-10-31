package r9;

import android.app.Application;
import android.content.SharedPreferences;
import com.fastretailing.data.order.entity.local.OrderStatusCache;
import com.uniqlo.sg.catalogue.R;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import q8.w0;
import rk.x0;
import zl.g2;
import zl.r2;

/* compiled from: PaymentOnboardingViewModel_Factory.java */
/* loaded from: classes.dex */
public final class n implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29546a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f29547b;

    public /* synthetic */ n(wr.a aVar, int i10) {
        this.f29546a = i10;
        this.f29547b = aVar;
    }

    public final File a() {
        int i10 = this.f29546a;
        wr.a aVar = this.f29547b;
        switch (i10) {
            case 2:
                Application application = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                File cacheDir = application.getCacheDir();
                Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
                ac.g.h(cacheDir);
                return cacheDir;
            default:
                Application app = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(app, "app");
                return new File(app.getCacheDir(), "video");
        }
    }

    public final String b() {
        int i10 = this.f29546a;
        wr.a aVar = this.f29547b;
        switch (i10) {
            case 8:
                k7.b endpoint = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                String c10 = endpoint.c();
                ac.g.h(c10);
                return c10;
            case 9:
                k7.b endpoint2 = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint2, "endpoint");
                String g4 = endpoint2.g();
                ac.g.h(g4);
                return g4;
            case 10:
            case 11:
            default:
                Application application = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                String str = application.getFilesDir().getPath() + "/taxonomy_tree.json";
                ac.g.h(str);
                return str;
            case 12:
                Application application2 = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application2, "application");
                String string = application2.getString(R.string.text_app_update_instruction01);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ac.g.h(string);
                return string;
            case 13:
                Application application3 = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application3, "application");
                String str2 = application3.getFilesDir().getPath() + "/messageId.json";
                ac.g.h(str2);
                return str2;
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f29546a;
        wr.a aVar = this.f29547b;
        switch (i10) {
            case 0:
                return new i((h9.q) aVar.get());
            case 1:
                m8.e remote = (m8.e) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                return new m8.b(remote);
            case 2:
                return a();
            case 3:
                Application application = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                return new zm.c(application);
            case 4:
                w7.h localFactory = (w7.h) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                SharedPreferences preferences = localFactory.f34082d;
                Intrinsics.checkNotNullExpressionValue(preferences, "preferences");
                return new p7.h(preferences);
            case 5:
                w7.h localFactory2 = (w7.h) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory2, "localFactory");
                localFactory2.getClass();
                return new l7.i0();
            case 6:
                w7.h localFactory3 = (w7.h) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory3, "localFactory");
                io.objectbox.a C = localFactory3.a().C(OrderStatusCache.class);
                Intrinsics.checkNotNullExpressionValue(C, "boxFor(T::class.java)");
                return new n8.g(C);
            case 7:
                w7.h localFactory4 = (w7.h) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory4, "localFactory");
                SharedPreferences preferences2 = localFactory4.f34082d;
                Intrinsics.checkNotNullExpressionValue(preferences2, "preferences");
                return new y8.b(preferences2);
            case 8:
                return b();
            case 9:
                return b();
            case 10:
                Application application2 = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application2, "application");
                SharedPreferences sharedPreferences = application2.getSharedPreferences("environment_data", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                return new w0(sharedPreferences);
            case 11:
                Application application3 = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(application3, "application");
                return new a8.b(application3);
            case 12:
                return b();
            case 13:
                return b();
            case 14:
                return b();
            case 15:
                return a();
            case 16:
                return new rk.j((hj.j) aVar.get());
            case 17:
                return new x0((tl.c) aVar.get());
            case 18:
                return new wl.s((hj.j) aVar.get());
            case 19:
                return new r2((g2) aVar.get());
            case 20:
                return new im.j((an.a0) aVar.get());
            default:
                return new xm.e((xm.b) aVar.get());
        }
    }
}
