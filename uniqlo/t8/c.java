package t8;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;
import zr.k0;
import zr.l0;

/* compiled from: ApiCacheInterceptor.kt */
/* loaded from: classes.dex */
public final class c implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Map<String, Integer> f31542a = l0.f(new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/search/stores", 300), new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/search/new-stores", 300), new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/search/recommendedStores", 86400), new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/products/details", 60), new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/inventories/l2s", 30), new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/inventories/stores", 300), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/products/.+/styles", 1200), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/products$", 300), new Pair("/[a-z]{2}/api/typeahead-proxy/v1/[a-z]{2}/trending-words", 86400), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/l2s/.+/stores", 300), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/stores/[0-9]{6}", 300), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/products/.+/price-groups/[0-9]{2}/stores/stock", 300), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/products/.+/price-groups/[0-9]{2}/stock", 30), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/products/.+/price-groups/[0-9]{2}$", 60), new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/cms/membership-banners", 3600));

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Map<String, Integer> f31543b = k0.b(new Pair("/[a-z]{2}/api/native-app/v5/[a-z]{2}/cms[?]path[=]%2Fapp%2F.+-categorymenu", 86400));

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        Response response;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        String b9 = request.f26109a.b();
        String str = "?" + request.f26109a.d();
        Response b10 = realInterceptorChain.b(request);
        Map<String, Integer> map = f31543b;
        Iterator<T> it = map.keySet().iterator();
        while (true) {
            response = null;
            if (it.hasNext()) {
                obj = it.next();
                if (new Regex((String) obj).a(b9 + str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Integer num = map.get(obj);
        if (num == null) {
            Map<String, Integer> map2 = f31542a;
            Iterator<T> it2 = map2.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj2 = it2.next();
                    Regex regex = new Regex((String) obj2);
                    Intrinsics.c(b9);
                    if (regex.a(b9)) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            num = map2.get(obj2);
        }
        if (num != null) {
            int intValue = num.intValue();
            CacheControl.Builder builder = new CacheControl.Builder();
            builder.b(intValue, TimeUnit.SECONDS);
            CacheControl a10 = builder.a();
            Response.Builder builder2 = new Response.Builder(b10);
            Intrinsics.checkNotNullParameter("Pragma", "name");
            builder2.f26145f.f("Pragma");
            Intrinsics.checkNotNullParameter("Cache-Control", "name");
            builder2.f26145f.f("Cache-Control");
            String value = a10.toString();
            Intrinsics.checkNotNullParameter("Cache-Control", "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Headers.Builder builder3 = builder2.f26145f;
            builder3.getClass();
            Intrinsics.checkNotNullParameter("Cache-Control", "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Headers.f26025b.getClass();
            Headers.Companion.a("Cache-Control");
            Headers.Companion.b(value, "Cache-Control");
            builder3.f("Cache-Control");
            builder3.c("Cache-Control", value);
            response = builder2.a();
        }
        if (response != null) {
            return response;
        }
        return b10;
    }
}
