package t8;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import k7.b;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaBffNoSessionHeaderInterceptor.kt */
/* loaded from: classes.dex */
public final class i implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f31560a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q8.a f31561b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31562c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final k7.b f31563d;

    public i(@NotNull Application context, @NotNull q8.a accountPreferences, @NotNull String userAgent, @NotNull k7.b endpoint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f31560a = context;
        this.f31561b = accountPreferences;
        this.f31562c = userAgent;
        this.f31563d = endpoint;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        String i10;
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = Build.VERSION.RELEASE;
        Context context = this.f31560a;
        boolean z10 = false;
        String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        q8.a aVar = this.f31561b;
        String N = aVar.N();
        String str3 = "";
        if (N == null) {
            N = "";
        }
        String H = aVar.H();
        if (H != null) {
            str3 = H;
        }
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        request.getClass();
        Request.Builder builder = new Request.Builder(request);
        builder.c("accept", "application/json");
        builder.c("Fr-App-Platform", "Android-mobile");
        builder.c("Fr-App-Platform-Version", str);
        builder.c("Fr-App-Version", str2);
        StringBuilder sb2 = new StringBuilder();
        k7.b bVar = this.f31563d;
        sb2.append(bVar.f20610a);
        sb2.append('.');
        String str4 = bVar.f20611b;
        sb2.append(str4);
        sb2.append(".native-app.android");
        builder.c("X-FR-Clientid", sb2.toString());
        builder.c("Cookie", str3);
        builder.e(request.f26110b, request.f26112d);
        String str5 = this.f31562c;
        if (str5.length() > 0) {
            z10 = true;
        }
        if (z10) {
            builder.c("User-Agent", str5);
        }
        if (Intrinsics.a(str4, "jp")) {
            if ((bVar instanceof b.c) || (bVar instanceof b.e)) {
                builder.a("Cookie", "marty_flag=canary;stage_flag=s4v1;path=/jp/");
            }
        } else if (Intrinsics.a(str4, "us")) {
            if (!(bVar instanceof b.c) && !(bVar instanceof b.e)) {
                i10 = a0.f.i("stage_flag=stage3;path=/", str4, ";SameSite=None;Secure");
            } else {
                i10 = a0.f.i("marty_flag=canary;stage_flag=stage3;path=/", str4, ";SameSite=None;Secure");
            }
            builder.a("Cookie", i10);
        }
        Response b9 = realInterceptorChain.b(builder.b());
        String a10 = b9.f26132f.a("Authorization");
        if (a10 != null && !Intrinsics.a(N, a10)) {
            aVar.C(a10);
        }
        return b9;
    }
}
