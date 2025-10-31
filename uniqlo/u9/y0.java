package u9;

import an.f1;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import com.fastretailing.data.history.entity.SearchHistory;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import zl.a2;
import zl.f2;

/* compiled from: BankSelectionViewModel_Factory.java */
/* loaded from: classes.dex */
public final class y0 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32465a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f32466b;

    public /* synthetic */ y0(Object obj, int i10) {
        this.f32465a = i10;
        this.f32466b = obj;
    }

    public final String a() {
        int i10 = this.f32465a;
        Object obj = this.f32466b;
        switch (i10) {
            case 6:
                an.a0 config = (an.a0) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(config, "config");
                String w10 = config.w();
                ac.g.h(w10);
                return w10;
            case 7:
                Application application = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application, "application");
                String string = application.getString(R.string.text_app_error_excessive_access_dialog_description);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ac.g.h(string);
                return string;
            default:
                Application application2 = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application2, "application");
                String str = application2.getFilesDir().getPath() + "/product_category_keys_cache.json";
                ac.g.h(str);
                return str;
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f32465a;
        Object obj = this.f32466b;
        switch (i10) {
            case 0:
                return new x0((h9.q) ((wr.a) obj).get());
            case 1:
                q8.a accountPreferences = (q8.a) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                return new q8.o(accountPreferences);
            case 2:
                w7.h factory = (w7.h) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(factory, "factory");
                io.objectbox.a C = factory.a().C(SearchHistory.class);
                Intrinsics.checkNotNullExpressionValue(C, "boxFor(T::class.java)");
                return new d8.f(C);
            case 3:
                Interceptor interceptor = (Interceptor) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(interceptor, "affiliateInterceptor");
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.h = true;
                builder.f26092i = true;
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new androidx.activity.b());
                httpLoggingInterceptor.b(HttpLoggingInterceptor.Level.BODY);
                builder.a(httpLoggingInterceptor);
                builder.a(interceptor);
                Intrinsics.checkNotNullParameter(interceptor, "interceptor");
                builder.f26088d.add(interceptor);
                builder.f26094k = null;
                return new OkHttpClient(builder);
            case 4:
                ConnectivityManager manager = (ConnectivityManager) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(manager, "manager");
                return new f1(manager);
            case 5:
                Application application = (Application) ((wr.a) obj).get();
                Intrinsics.checkNotNullParameter(application, "application");
                SharedPreferences sharedPreferences = application.getSharedPreferences("uniqlo-app-v4", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                SharedPreferences sharedPreferences2 = application.getSharedPreferences("barcode-history", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                return new q8.z0(sharedPreferences, sharedPreferences2);
            case 6:
                return a();
            case 7:
                return a();
            case 8:
                return a();
            case 9:
                return new yj.k((yj.c) ((wr.a) obj).get());
            case 10:
                return new f2((a2) ((wr.a) obj).get());
            case 11:
                return new km.c((km.a) ((wr.a) obj).get());
            default:
                fg.b<ah.h> bVar = ((qg.a) obj).f28483c;
                ac.g.f(bVar);
                return bVar;
        }
    }
}
