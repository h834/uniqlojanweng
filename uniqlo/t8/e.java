package t8;

import com.fastretailing.data.common.QueueItException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import ms.b0;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;
import w7.a0;
import zr.l0;

/* compiled from: QueueITInterceptor.kt */
/* loaded from: classes.dex */
public final class e implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Map<String, a0> f31547a = l0.f(new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/products/details", a0.PRODUCT_DETAILS), new Pair("/native_app/v\\d{1,2}/uq/[a-z]{2}/queue-it/add-to-cart", a0.ADD_TO_CART));

    /* renamed from: b, reason: collision with root package name */
    public static String f31548b;

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        Object obj;
        boolean z10;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        HttpUrl.Builder f10 = request.f26109a.f();
        String str = f31548b;
        if (str != null) {
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f10.a("queueittoken", str);
            }
        }
        Request.Builder builder = new Request.Builder(request);
        builder.a("x-queueit-ajaxpageurl", request.f26109a.f26037i);
        HttpUrl url = f10.c();
        Intrinsics.checkNotNullParameter(url, "url");
        builder.f26115a = url;
        Request b9 = builder.b();
        Response b10 = realInterceptorChain.b(b9);
        Headers headers = b10.f26132f;
        headers.getClass();
        Intrinsics.checkNotNullParameter(b0.f23703a, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeSet treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
        int length = headers.f26026a.length / 2;
        for (int i10 = 0; i10 < length; i10++) {
            treeSet.add(headers.h(i10));
        }
        Set unmodifiableSet = Collections.unmodifiableSet(treeSet);
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(result)");
        if (unmodifiableSet.contains("x-queueit-redirect")) {
            String b11 = b9.f26109a.b();
            Map<String, a0> map = f31547a;
            Iterator<T> it = map.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    Regex regex = new Regex((String) obj);
                    Intrinsics.c(b11);
                    if (regex.a(b11)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            a0 a0Var = map.get(obj);
            f31548b = null;
            throw new QueueItException(b10.f26130d, headers.a("x-queueit-redirect"), a0Var);
        }
        return b10;
    }
}
