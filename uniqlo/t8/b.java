package t8;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.facebook.stetho.server.http.HttpStatus;
import cr.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: AffiliateInterceptor.kt */
/* loaded from: classes.dex */
public final class b implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f31539a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final y7.a f31540b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31541c;

    public b(@NotNull Application context, @NotNull y7.a cookieDataManager, @NotNull String userAgent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        this.f31539a = context;
        this.f31540b = cookieDataManager;
        this.f31541c = userAgent;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        MediaType mediaType;
        boolean z11;
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = Build.VERSION.RELEASE;
        Context context = this.f31539a;
        boolean z12 = false;
        String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        request.getClass();
        Request.Builder builder = new Request.Builder(request);
        builder.c("accept", "application/json");
        builder.c("Fr-App-Platform", "Android-mobile");
        builder.c("Fr-App-Platform-Version", str);
        builder.c("Fr-App-Version", str2);
        builder.e(request.f26110b, request.f26112d);
        HttpUrl url = request.f26109a;
        Intrinsics.checkNotNullParameter(url, "url");
        builder.f26115a = url;
        String str3 = this.f31541c;
        if (str3.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            builder.c("User-Agent", str3);
        }
        Request b9 = builder.b();
        Response b10 = realInterceptorChain.b(b9);
        Headers headers = b10.f26132f;
        List list = (List) headers.l().get("Set-Cookie");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str4 = (String) obj;
                if (str4 != null && str4.length() != 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                StringBuilder sb2 = new StringBuilder("URL : ");
                HttpUrl httpUrl = b9.f26109a;
                sb2.append(httpUrl.h().getHost());
                Log.d("AffiliateInterceptor", sb2.toString());
                Log.d("AffiliateInterceptor", "cookie : " + str5);
                String host = httpUrl.h().getHost();
                Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                Intrinsics.c(str5);
                zq.b.dispose((j) this.f31540b.f(host, str5).m());
            }
        }
        int i10 = b10.f26130d;
        if (i10 != 307 && i10 != 308) {
            switch (i10) {
            }
            if (!z12) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "ok");
                jSONObject.put("result", headers.a("Location"));
                ResponseBody responseBody = b10.f26133i;
                if (responseBody != null) {
                    mediaType = responseBody.contentType();
                } else {
                    mediaType = null;
                }
                ResponseBody create = ResponseBody.create(mediaType, jSONObject.toString());
                Response.Builder builder2 = new Response.Builder(b10);
                builder2.f26142c = HttpStatus.HTTP_OK;
                builder2.f26146g = create;
                return builder2.a();
            }
            return b10;
        }
        z12 = true;
        if (!z12) {
        }
    }
}
