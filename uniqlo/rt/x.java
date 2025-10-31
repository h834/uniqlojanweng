package rt;

import com.facebook.stetho.server.http.HttpHeaders;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* compiled from: RequestBuilder.java */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: l, reason: collision with root package name */
    public static final char[] f30176l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f30177m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a, reason: collision with root package name */
    public final String f30178a;

    /* renamed from: b, reason: collision with root package name */
    public final HttpUrl f30179b;

    /* renamed from: c, reason: collision with root package name */
    public String f30180c;

    /* renamed from: d, reason: collision with root package name */
    public HttpUrl.Builder f30181d;

    /* renamed from: e, reason: collision with root package name */
    public final Request.Builder f30182e = new Request.Builder();

    /* renamed from: f, reason: collision with root package name */
    public final Headers.Builder f30183f;

    /* renamed from: g, reason: collision with root package name */
    public MediaType f30184g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final MultipartBody.Builder f30185i;

    /* renamed from: j, reason: collision with root package name */
    public final FormBody.Builder f30186j;

    /* renamed from: k, reason: collision with root package name */
    public RequestBody f30187k;

    /* compiled from: RequestBuilder.java */
    /* loaded from: classes2.dex */
    public static class a extends RequestBody {

        /* renamed from: b, reason: collision with root package name */
        public final RequestBody f30188b;

        /* renamed from: c, reason: collision with root package name */
        public final MediaType f30189c;

        public a(RequestBody requestBody, MediaType mediaType) {
            this.f30188b = requestBody;
            this.f30189c = mediaType;
        }

        @Override // okhttp3.RequestBody
        public final long a() {
            return this.f30188b.a();
        }

        @Override // okhttp3.RequestBody
        public final MediaType b() {
            return this.f30189c;
        }

        @Override // okhttp3.RequestBody
        public final void d(mt.i iVar) {
            this.f30188b.d(iVar);
        }
    }

    public x(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.f30178a = str;
        this.f30179b = httpUrl;
        this.f30180c = str2;
        this.f30184g = mediaType;
        this.h = z10;
        if (headers != null) {
            this.f30183f = headers.j();
        } else {
            this.f30183f = new Headers.Builder();
        }
        if (z11) {
            this.f30186j = new FormBody.Builder();
            return;
        }
        if (z12) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f30185i = builder;
            MediaType type = MultipartBody.f26054g;
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.a(type.f26051b, "multipart")) {
                builder.f26062b = type;
                return;
            }
            throw new IllegalArgumentException(Intrinsics.i(type, "multipart != ").toString());
        }
    }

    public final void a(String name, String value, boolean z10) {
        FormBody.Builder builder = this.f30186j;
        if (z10) {
            builder.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList arrayList = builder.f26015b;
            HttpUrl.Companion companion = HttpUrl.f26028k;
            arrayList.add(HttpUrl.Companion.a(companion, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, builder.f26014a, 83));
            builder.f26016c.add(HttpUrl.Companion.a(companion, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, builder.f26014a, 83));
            return;
        }
        builder.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList2 = builder.f26015b;
        HttpUrl.Companion companion2 = HttpUrl.f26028k;
        arrayList2.add(HttpUrl.Companion.a(companion2, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, builder.f26014a, 91));
        builder.f26016c.add(HttpUrl.Companion.a(companion2, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, builder.f26014a, 91));
    }

    public final void b(String str, String str2) {
        if (HttpHeaders.CONTENT_TYPE.equalsIgnoreCase(str)) {
            try {
                MediaType.f26047d.getClass();
                this.f30184g = MediaType.Companion.a(str2);
                return;
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(a0.a.k("Malformed content type: ", str2), e10);
            }
        }
        this.f30183f.a(str, str2);
    }

    public final void c(Headers headers, RequestBody body) {
        String a10;
        boolean z10;
        MultipartBody.Builder builder = this.f30185i;
        builder.getClass();
        Intrinsics.checkNotNullParameter(body, "body");
        MultipartBody.Part.f26064c.getClass();
        Intrinsics.checkNotNullParameter(body, "body");
        String str = null;
        if (headers == null) {
            a10 = null;
        } else {
            a10 = headers.a(HttpHeaders.CONTENT_TYPE);
        }
        boolean z11 = true;
        if (a10 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (headers != null) {
                str = headers.a(HttpHeaders.CONTENT_LENGTH);
            }
            if (str != null) {
                z11 = false;
            }
            if (z11) {
                MultipartBody.Part part = new MultipartBody.Part(headers, body);
                Intrinsics.checkNotNullParameter(part, "part");
                builder.f26063c.add(part);
                return;
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
        }
        throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
    }

    public final void d(String str, String str2, boolean z10) {
        HttpUrl.Builder builder;
        String link = this.f30180c;
        if (link != null) {
            HttpUrl httpUrl = this.f30179b;
            httpUrl.getClass();
            Intrinsics.checkNotNullParameter(link, "link");
            try {
                builder = new HttpUrl.Builder();
                builder.f(link, httpUrl);
            } catch (IllegalArgumentException unused) {
                builder = null;
            }
            this.f30181d = builder;
            if (builder != null) {
                this.f30180c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl + ", Relative: " + this.f30180c);
            }
        }
        if (z10) {
            this.f30181d.a(str, str2);
        } else {
            this.f30181d.b(str, str2);
        }
    }
}
