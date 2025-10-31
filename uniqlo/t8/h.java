package t8;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import java.util.List;
import k7.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaBffHeaderInterceptor.kt */
/* loaded from: classes.dex */
public final class h implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f31555a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f31556b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final q8.a f31557c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f31558d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final k7.b f31559e;

    public h(boolean z10, @NotNull Application context, @NotNull q8.a accountPreferences, @NotNull String userAgent, @NotNull k7.b endpoint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f31555a = z10;
        this.f31556b = context;
        this.f31557c = accountPreferences;
        this.f31558d = userAgent;
        this.f31559e = endpoint;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0110  */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        HttpUrl url;
        String str;
        boolean z11;
        String str2;
        boolean z12;
        String i10;
        String a10;
        String a11;
        String str3;
        boolean z13;
        Intrinsics.checkNotNullParameter(chain, "chain");
        q8.a aVar = this.f31557c;
        String d5 = aVar.d();
        String str4 = "";
        if (d5 == null) {
            d5 = "";
        }
        String str5 = Build.VERSION.RELEASE;
        Context context = this.f31556b;
        String str6 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String N = aVar.N();
        if (N != null) {
            str4 = N;
        }
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        if (this.f31555a) {
            String path = request.f26109a.h().getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (r.q(path, "native-app/v5", false)) {
                HttpUrl httpUrl = request.f26109a;
                httpUrl.getClass();
                Intrinsics.checkNotNullParameter("httpFailure", "name");
                List<String> list = httpUrl.f26036g;
                if (list != null) {
                    kotlin.ranges.c b9 = kotlin.ranges.f.b(kotlin.ranges.f.c(0, list.size()), 2);
                    int i11 = b9.f21807a;
                    int i12 = b9.f21808b;
                    int i13 = b9.f21809c;
                    if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                        while (true) {
                            int i14 = i11 + i13;
                            if (Intrinsics.a("httpFailure", list.get(i11))) {
                                z10 = true;
                                str3 = list.get(i11 + 1);
                                break;
                            }
                            z10 = true;
                            if (i11 == i12) {
                                break;
                            }
                            i11 = i14;
                        }
                        if (str3 == null && str3.length() != 0) {
                            z13 = false;
                        } else {
                            z13 = z10;
                        }
                        if (z13) {
                            HttpUrl.Builder f10 = httpUrl.f();
                            f10.b("httpFailure", "true");
                            url = f10.c();
                            request.getClass();
                            Request.Builder builder = new Request.Builder(request);
                            builder.c("accept", "application/json");
                            builder.c("Fr-App-Platform", "Android-mobile");
                            builder.c("Fr-App-Platform-Version", str5);
                            builder.c("Fr-App-Version", str6);
                            StringBuilder sb2 = new StringBuilder();
                            k7.b bVar = this.f31559e;
                            sb2.append(bVar.f20610a);
                            sb2.append('.');
                            str = bVar.f20611b;
                            sb2.append(str);
                            sb2.append(".native-app.android");
                            builder.c("X-FR-Clientid", sb2.toString());
                            builder.e(request.f26110b, request.f26112d);
                            Intrinsics.checkNotNullParameter(url, "url");
                            builder.f26115a = url;
                            if (d5.length() <= 0) {
                                z11 = z10;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                builder.c("Fr-App-Session-Id", d5);
                            }
                            str2 = this.f31558d;
                            if (str2.length() <= 0) {
                                z12 = z10;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                builder.c("User-Agent", str2);
                            }
                            if (!Intrinsics.a(str, "jp")) {
                                if ((bVar instanceof b.c) || (bVar instanceof b.e)) {
                                    builder.a("Cookie", "marty_flag=canary;stage_flag=s4v1;path=/jp/");
                                }
                            } else if (Intrinsics.a(str, "us")) {
                                if (!(bVar instanceof b.c) && !(bVar instanceof b.e)) {
                                    i10 = a0.f.i("stage_flag=stage3;path=/", str, ";SameSite=None;Secure");
                                } else {
                                    i10 = a0.f.i("marty_flag=canary;stage_flag=stage3;path=/", str, ";SameSite=None;Secure");
                                }
                                builder.a("Cookie", i10);
                            }
                            Request b10 = builder.b();
                            Response b11 = realInterceptorChain.b(b10);
                            Headers headers = b11.f26132f;
                            a10 = headers.a("Fr-App-Session-Id");
                            a11 = headers.a("Authorization");
                            if (a10 != null && a10.length() != 0) {
                                z10 = false;
                            }
                            if (!z10 && !Intrinsics.a(d5, a10) && b11.C()) {
                                if (!aVar.A()) {
                                    String str7 = b10.f26109a.f26037i;
                                    Intrinsics.checkNotNullExpressionValue(str7, "toString(...)");
                                    Intrinsics.checkNotNullParameter(str7, "<this>");
                                    if (r.q(str7, "/devices/auth", false)) {
                                        String str8 = b10.f26110b;
                                        Intrinsics.checkNotNullExpressionValue(str8, "method(...)");
                                        Intrinsics.checkNotNullParameter(str8, "<this>");
                                        if (Intrinsics.a(str8, "POST")) {
                                            aVar.Y(a10);
                                        }
                                    }
                                } else {
                                    aVar.Y(a10);
                                }
                            }
                            if (a11 != null && !Intrinsics.a(str4, a11)) {
                                aVar.C(a11);
                            }
                            return b11;
                        }
                        url = request.f26109a;
                        request.getClass();
                        Request.Builder builder2 = new Request.Builder(request);
                        builder2.c("accept", "application/json");
                        builder2.c("Fr-App-Platform", "Android-mobile");
                        builder2.c("Fr-App-Platform-Version", str5);
                        builder2.c("Fr-App-Version", str6);
                        StringBuilder sb22 = new StringBuilder();
                        k7.b bVar2 = this.f31559e;
                        sb22.append(bVar2.f20610a);
                        sb22.append('.');
                        str = bVar2.f20611b;
                        sb22.append(str);
                        sb22.append(".native-app.android");
                        builder2.c("X-FR-Clientid", sb22.toString());
                        builder2.e(request.f26110b, request.f26112d);
                        Intrinsics.checkNotNullParameter(url, "url");
                        builder2.f26115a = url;
                        if (d5.length() <= 0) {
                        }
                        if (z11) {
                        }
                        str2 = this.f31558d;
                        if (str2.length() <= 0) {
                        }
                        if (z12) {
                        }
                        if (!Intrinsics.a(str, "jp")) {
                        }
                        Request b102 = builder2.b();
                        Response b112 = realInterceptorChain.b(b102);
                        Headers headers2 = b112.f26132f;
                        a10 = headers2.a("Fr-App-Session-Id");
                        a11 = headers2.a("Authorization");
                        if (a10 != null) {
                            z10 = false;
                        }
                        if (!z10) {
                            if (!aVar.A()) {
                            }
                        }
                        if (a11 != null) {
                            aVar.C(a11);
                        }
                        return b112;
                    }
                }
                z10 = true;
                str3 = null;
                if (str3 == null) {
                }
                z13 = z10;
                if (z13) {
                }
                url = request.f26109a;
                request.getClass();
                Request.Builder builder22 = new Request.Builder(request);
                builder22.c("accept", "application/json");
                builder22.c("Fr-App-Platform", "Android-mobile");
                builder22.c("Fr-App-Platform-Version", str5);
                builder22.c("Fr-App-Version", str6);
                StringBuilder sb222 = new StringBuilder();
                k7.b bVar22 = this.f31559e;
                sb222.append(bVar22.f20610a);
                sb222.append('.');
                str = bVar22.f20611b;
                sb222.append(str);
                sb222.append(".native-app.android");
                builder22.c("X-FR-Clientid", sb222.toString());
                builder22.e(request.f26110b, request.f26112d);
                Intrinsics.checkNotNullParameter(url, "url");
                builder22.f26115a = url;
                if (d5.length() <= 0) {
                }
                if (z11) {
                }
                str2 = this.f31558d;
                if (str2.length() <= 0) {
                }
                if (z12) {
                }
                if (!Intrinsics.a(str, "jp")) {
                }
                Request b1022 = builder22.b();
                Response b1122 = realInterceptorChain.b(b1022);
                Headers headers22 = b1122.f26132f;
                a10 = headers22.a("Fr-App-Session-Id");
                a11 = headers22.a("Authorization");
                if (a10 != null) {
                }
                if (!z10) {
                }
                if (a11 != null) {
                }
                return b1122;
            }
        }
        z10 = true;
        url = request.f26109a;
        request.getClass();
        Request.Builder builder222 = new Request.Builder(request);
        builder222.c("accept", "application/json");
        builder222.c("Fr-App-Platform", "Android-mobile");
        builder222.c("Fr-App-Platform-Version", str5);
        builder222.c("Fr-App-Version", str6);
        StringBuilder sb2222 = new StringBuilder();
        k7.b bVar222 = this.f31559e;
        sb2222.append(bVar222.f20610a);
        sb2222.append('.');
        str = bVar222.f20611b;
        sb2222.append(str);
        sb2222.append(".native-app.android");
        builder222.c("X-FR-Clientid", sb2222.toString());
        builder222.e(request.f26110b, request.f26112d);
        Intrinsics.checkNotNullParameter(url, "url");
        builder222.f26115a = url;
        if (d5.length() <= 0) {
        }
        if (z11) {
        }
        str2 = this.f31558d;
        if (str2.length() <= 0) {
        }
        if (z12) {
        }
        if (!Intrinsics.a(str, "jp")) {
        }
        Request b10222 = builder222.b();
        Response b11222 = realInterceptorChain.b(b10222);
        Headers headers222 = b11222.f26132f;
        a10 = headers222.a("Fr-App-Session-Id");
        a11 = headers222.a("Authorization");
        if (a10 != null) {
        }
        if (!z10) {
        }
        if (a11 != null) {
        }
        return b11222;
    }
}
