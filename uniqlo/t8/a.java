package t8;

import k7.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: AddQueueItCookiesInterceptor.kt */
/* loaded from: classes.dex */
public final class a implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final q8.a f31536a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k7.b f31537b;

    /* compiled from: AddQueueItCookiesInterceptor.kt */
    /* renamed from: t8.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0442a extends j implements Function1<Cookie, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final C0442a f31538a = new C0442a();

        public C0442a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(Cookie cookie) {
            Cookie it = cookie;
            Intrinsics.checkNotNullParameter(it, "it");
            String cookie2 = it.toString();
            Intrinsics.checkNotNullExpressionValue(cookie2, "toString(...)");
            return cookie2;
        }
    }

    public a(@NotNull q8.a accountPreferences, @NotNull k7.b endpoint) {
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f31536a = accountPreferences;
        this.f31537b = endpoint;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        String str;
        boolean z10;
        Intrinsics.checkNotNullParameter(chain, "chain");
        k7.b bVar = this.f31537b;
        String a10 = bVar.a();
        HttpUrl.f26028k.getClass();
        String z11 = z.z(this.f31536a.K(HttpUrl.Companion.e(a10)), ";", null, null, C0442a.f31538a, 30);
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        String a11 = request.a("Cookie");
        if (!(bVar instanceof b.d) && !(bVar instanceof b.e)) {
            str = "";
        } else {
            str = "qitFlag=true";
        }
        if (a11 != null) {
            str = str + ';' + a11;
        }
        if (z11.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = str + ';' + z11;
        }
        Request.Builder builder = new Request.Builder(request);
        builder.a("Cookie", str);
        Response b9 = realInterceptorChain.b(builder.b());
        Intrinsics.checkNotNullExpressionValue(b9, "proceed(...)");
        return b9;
    }
}
