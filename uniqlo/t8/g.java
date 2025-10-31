package t8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import ms.j;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;
import zr.u;
import zr.z;

/* compiled from: ReceivedCookiesInterceptor.kt */
/* loaded from: classes.dex */
public final class g implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final q8.a f31550a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k7.b f31551b;

    /* compiled from: ReceivedCookiesInterceptor.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function1<Cookie, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f31552a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Cookie cookie) {
            boolean z10;
            Cookie it = cookie;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.f25993c < System.currentTimeMillis()) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* compiled from: ReceivedCookiesInterceptor.kt */
    /* loaded from: classes.dex */
    public static final class b extends j implements Function1<Cookie, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f31553a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Cookie cookie) {
            boolean z10;
            Cookie it = cookie;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.f25993c < System.currentTimeMillis()) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* compiled from: ReceivedCookiesInterceptor.kt */
    /* loaded from: classes.dex */
    public static final class c extends j implements Function1<Cookie, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f31554a = new c();

        public c() {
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

    public g(@NotNull q8.a accountPreferences, @NotNull k7.b endpoint) {
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f31550a = accountPreferences;
        this.f31551b = endpoint;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Response b9 = realInterceptorChain.b(realInterceptorChain.f26363e);
        List list = (List) b9.f26132f.l().get("Set-Cookie");
        if (list != null) {
            String a10 = this.f31551b.a();
            HttpUrl.f26028k.getClass();
            HttpUrl e10 = HttpUrl.Companion.e(a10);
            q8.a aVar = this.f31550a;
            ArrayList K = aVar.K(e10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str = (String) obj;
                Intrinsics.c(str);
                if (n.p(str, "QueueITAccepted-")) {
                    arrayList.add(obj);
                }
            }
            final ArrayList O = z.O(aVar.S(z.z(arrayList, "key_queue_it_cookies_unique_delimiters_for_native_android_code", null, null, null, 62), e10));
            ArrayList O2 = z.O(z.D(O, K));
            u.n(O2, a.f31552a);
            u.n(O, b.f31553a);
            O2.replaceAll(new UnaryOperator() { // from class: t8.f
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    Object obj3;
                    Cookie localCookie = (Cookie) obj2;
                    List queueItAcceptedCookiesFromRemote = O;
                    Intrinsics.checkNotNullParameter(queueItAcceptedCookiesFromRemote, "$queueItAcceptedCookiesFromRemote");
                    Intrinsics.checkNotNullParameter(localCookie, "localCookie");
                    Iterator it = queueItAcceptedCookiesFromRemote.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj3 = it.next();
                            if (Intrinsics.a(((Cookie) obj3).f25991a, localCookie.f25991a)) {
                                break;
                            }
                        } else {
                            obj3 = null;
                            break;
                        }
                    }
                    Cookie cookie = (Cookie) obj3;
                    if (cookie != null) {
                        return cookie;
                    }
                    return localCookie;
                }
            });
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = O2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String str2 = ((Cookie) next).f25991a;
                Intrinsics.checkNotNullExpressionValue(str2, "name(...)");
                if (linkedHashSet.add(str2)) {
                    arrayList2.add(next);
                }
            }
            aVar.B(z.z(arrayList2, "key_queue_it_cookies_unique_delimiters_for_native_android_code", null, null, c.f31554a, 30));
        }
        return b9;
    }
}
