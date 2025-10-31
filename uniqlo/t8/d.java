package t8;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: AppBffHeaderInterceptor.kt */
/* loaded from: classes.dex */
public final class d implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f31544a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q8.a f31545b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31546c;

    public d(@NotNull Application context, @NotNull q8.a accountPreferences, @NotNull String userAgent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        this.f31544a = context;
        this.f31545b = accountPreferences;
        this.f31546c = userAgent;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        boolean z13;
        Intrinsics.checkNotNullParameter(chain, "chain");
        q8.a aVar = this.f31545b;
        String d5 = aVar.d();
        String str2 = "";
        if (d5 == null) {
            d5 = "";
        }
        String str3 = Build.VERSION.RELEASE;
        Context context = this.f31544a;
        String str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String N = aVar.N();
        if (N != null) {
            str2 = N;
        }
        String E = aVar.E();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        request.getClass();
        Request.Builder builder = new Request.Builder(request);
        builder.c("accept", "application/json");
        builder.c("Fr-App-Platform", "Android-mobile");
        builder.c("Fr-App-Platform-Version", str3);
        builder.c("Fr-App-Version", str4);
        builder.e(request.f26110b, request.f26112d);
        boolean z14 = true;
        if (d5.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            builder.c("Fr-App-Session-Id", d5);
        }
        builder.c("Fr-App-Sub-Enabled", "true");
        if (E.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            builder.c("Fr-App-Sub", E);
        }
        String str5 = this.f31546c;
        if (str5.length() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            builder.c("User-Agent", str5);
        }
        Request b9 = builder.b();
        Response b10 = realInterceptorChain.b(b9);
        Headers headers = b10.f26132f;
        String a10 = headers.a("Fr-App-Session-Id");
        String a11 = headers.a("Authorization");
        List list = (List) headers.l().get("Set-Cookie");
        if (list != null) {
            str = z.z(list, ";", null, null, null, 62);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (!z13) {
            Log.d("AppBffHeaderInterceptor", "cookies : " + str);
            aVar.Q(str);
        }
        if (a10 != null && a10.length() != 0) {
            z14 = false;
        }
        if (!z14 && !Intrinsics.a(d5, a10) && b10.C()) {
            if (aVar.A()) {
                String str6 = b9.f26109a.f26037i;
                Intrinsics.checkNotNullExpressionValue(str6, "toString(...)");
                Intrinsics.checkNotNullParameter(str6, "<this>");
                if (r.q(str6, "/devices/auth", false)) {
                    String str7 = b9.f26110b;
                    Intrinsics.checkNotNullExpressionValue(str7, "method(...)");
                    Intrinsics.checkNotNullParameter(str7, "<this>");
                    if (Intrinsics.a(str7, "POST")) {
                        aVar.Y(a10);
                    }
                }
            } else {
                aVar.Y(a10);
            }
        }
        if (a11 != null && !Intrinsics.a(str2, a11)) {
            aVar.C(a11);
        }
        return b10;
    }
}
