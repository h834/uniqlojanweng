package okhttp3;

import a0.f;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import org.jetbrains.annotations.NotNull;
import zr.l0;
import zr.p;

/* compiled from: Request.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Request {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final HttpUrl f26109a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f26110b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Headers f26111c;

    /* renamed from: d, reason: collision with root package name */
    public final RequestBody f26112d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<Class<?>, Object> f26113e;

    /* renamed from: f, reason: collision with root package name */
    public CacheControl f26114f;

    public Request(@NotNull HttpUrl url, @NotNull String method, @NotNull Headers headers, RequestBody requestBody, @NotNull Map<Class<?>, ? extends Object> tags) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f26109a = url;
        this.f26110b = method;
        this.f26111c = headers;
        this.f26112d = requestBody;
        this.f26113e = tags;
    }

    public final String a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f26111c.a(name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f26110b);
        sb2.append(", url=");
        sb2.append(this.f26109a);
        Headers headers = this.f26111c;
        if (headers.f26026a.length / 2 != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Pair<? extends String, ? extends String> pair : headers) {
                int i11 = i10 + 1;
                if (i10 >= 0) {
                    Pair<? extends String, ? extends String> pair2 = pair;
                    String str = (String) pair2.f21784a;
                    String str2 = (String) pair2.f21785b;
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(str);
                    sb2.append(':');
                    sb2.append(str2);
                    i10 = i11;
                } else {
                    p.h();
                    throw null;
                }
            }
            sb2.append(']');
        }
        Map<Class<?>, Object> map = this.f26113e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    /* compiled from: Request.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        public HttpUrl f26115a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public String f26116b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public Headers.Builder f26117c;

        /* renamed from: d, reason: collision with root package name */
        public RequestBody f26118d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public Map<Class<?>, Object> f26119e;

        public Builder() {
            this.f26119e = new LinkedHashMap();
            this.f26116b = "GET";
            this.f26117c = new Headers.Builder();
        }

        @NotNull
        public final void a(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f26117c.a(name, value);
        }

        @NotNull
        public final Request b() {
            Map unmodifiableMap;
            HttpUrl httpUrl = this.f26115a;
            if (httpUrl != null) {
                String str = this.f26116b;
                Headers d5 = this.f26117c.d();
                RequestBody requestBody = this.f26118d;
                Map<Class<?>, Object> map = this.f26119e;
                byte[] bArr = Util.f26162a;
                Intrinsics.checkNotNullParameter(map, "<this>");
                if (map.isEmpty()) {
                    unmodifiableMap = l0.d();
                } else {
                    unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
                    Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
                }
                return new Request(httpUrl, str, d5, requestBody, unmodifiableMap);
            }
            throw new IllegalStateException("url == null".toString());
        }

        @NotNull
        public final void c(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Headers.Builder builder = this.f26117c;
            builder.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Headers.f26025b.getClass();
            Headers.Companion.a(name);
            Headers.Companion.b(value, name);
            builder.f(name);
            builder.c(name, value);
        }

        @NotNull
        public final void d(@NotNull Headers headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Headers.Builder j10 = headers.j();
            Intrinsics.checkNotNullParameter(j10, "<set-?>");
            this.f26117c = j10;
        }

        @NotNull
        public final void e(@NotNull String method, RequestBody requestBody) {
            boolean z10;
            Intrinsics.checkNotNullParameter(method, "method");
            boolean z11 = false;
            if (method.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (requestBody == null) {
                    HttpMethod httpMethod = HttpMethod.f26358a;
                    Intrinsics.checkNotNullParameter(method, "method");
                    if (Intrinsics.a(method, "POST") || Intrinsics.a(method, "PUT") || Intrinsics.a(method, "PATCH") || Intrinsics.a(method, "PROPPATCH") || Intrinsics.a(method, "REPORT")) {
                        z11 = true;
                    }
                    if (!(!z11)) {
                        throw new IllegalArgumentException(f.i("method ", method, " must have a request body.").toString());
                    }
                } else if (!HttpMethod.b(method)) {
                    throw new IllegalArgumentException(f.i("method ", method, " must not have a request body.").toString());
                }
                Intrinsics.checkNotNullParameter(method, "<set-?>");
                this.f26116b = method;
                this.f26118d = requestBody;
                return;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        @NotNull
        public final void f(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f26117c.f(name);
        }

        @NotNull
        public final void g(Object obj, @NotNull Class type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (obj == null) {
                this.f26119e.remove(type);
                return;
            }
            if (this.f26119e.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
                this.f26119e = linkedHashMap;
            }
            Map<Class<?>, Object> map = this.f26119e;
            Object cast = type.cast(obj);
            Intrinsics.c(cast);
            map.put(type, cast);
        }

        public Builder(@NotNull Request request) {
            LinkedHashMap l10;
            Intrinsics.checkNotNullParameter(request, "request");
            this.f26119e = new LinkedHashMap();
            this.f26115a = request.f26109a;
            this.f26116b = request.f26110b;
            this.f26118d = request.f26112d;
            Map<Class<?>, Object> map = request.f26113e;
            if (map.isEmpty()) {
                l10 = new LinkedHashMap();
            } else {
                l10 = l0.l(map);
            }
            this.f26119e = l10;
            this.f26117c = request.f26111c.j();
        }
    }
}
