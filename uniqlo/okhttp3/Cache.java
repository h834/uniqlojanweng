package okhttp3;

import aj.t;
import com.facebook.stetho.server.http.HttpHeaders;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import ms.b0;
import mt.d0;
import mt.g;
import mt.j;
import mt.k;
import mt.m;
import mt.n;
import mt.s;
import mt.w;
import mt.x;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

/* compiled from: Cache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Cache implements Closeable, Flushable {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f25901b = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final DiskLruCache f25902a;

    /* compiled from: Cache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class CacheResponseBody extends ResponseBody {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final DiskLruCache.Snapshot f25903a;

        /* renamed from: b, reason: collision with root package name */
        public final String f25904b;

        /* renamed from: c, reason: collision with root package name */
        public final String f25905c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final x f25906d;

        public CacheResponseBody(@NotNull DiskLruCache.Snapshot snapshot, String str, String str2) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.f25903a = snapshot;
            this.f25904b = str;
            this.f25905c = str2;
            this.f25906d = s.b(new n(this) { // from class: okhttp3.Cache.CacheResponseBody.1

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ CacheResponseBody f25908c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(d0.this);
                    this.f25908c = this;
                }

                @Override // mt.n, mt.d0, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    this.f25908c.f25903a.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            String str = this.f25905c;
            if (str == null) {
                return -1L;
            }
            byte[] bArr = Util.f26162a;
            Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            String str = this.f25904b;
            if (str == null) {
                return null;
            }
            MediaType.f26047d.getClass();
            return MediaType.Companion.b(str);
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public final j source() {
            return this.f25906d;
        }
    }

    /* compiled from: Cache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        @NotNull
        public static String a(@NotNull HttpUrl url) {
            Intrinsics.checkNotNullParameter(url, "url");
            k kVar = k.f23745d;
            return k.a.c(url.f26037i).h("MD5").j();
        }

        public static int b(@NotNull x source) {
            boolean z10;
            Intrinsics.checkNotNullParameter(source, "source");
            try {
                long h = source.h();
                String g0 = source.g0();
                if (h >= 0 && h <= 2147483647L) {
                    if (g0.length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        return (int) h;
                    }
                }
                throw new IOException("expected an int but was \"" + h + g0 + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public static Set c(Headers headers) {
            int length = headers.f26026a.length / 2;
            TreeSet treeSet = null;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                if (kotlin.text.n.j("Vary", headers.h(i10), true)) {
                    String m4 = headers.m(i10);
                    if (treeSet == null) {
                        Intrinsics.checkNotNullParameter(b0.f23703a, "<this>");
                        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
                        Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                        treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
                    }
                    Iterator it = r.K(m4, new char[]{','}).iterator();
                    while (it.hasNext()) {
                        treeSet.add(r.S((String) it.next()).toString());
                    }
                }
                i10 = i11;
            }
            if (treeSet == null) {
                return zr.d0.f39238a;
            }
            return treeSet;
        }
    }

    /* compiled from: Cache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class RealCacheRequest implements CacheRequest {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final DiskLruCache.Editor f25920a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final mt.b0 f25921b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final AnonymousClass1 f25922c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f25923d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Cache f25924e;

        /* JADX WARN: Type inference failed for: r0v3, types: [okhttp3.Cache$RealCacheRequest$1] */
        public RealCacheRequest(@NotNull final Cache this$0, DiskLruCache.Editor editor) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.f25924e = this$0;
            this.f25920a = editor;
            mt.b0 d5 = editor.d(1);
            this.f25921b = d5;
            this.f25922c = new m(d5) { // from class: okhttp3.Cache.RealCacheRequest.1
                @Override // mt.m, mt.b0, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    Cache cache = Cache.this;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache) {
                        if (realCacheRequest.f25923d) {
                            return;
                        }
                        realCacheRequest.f25923d = true;
                        super.close();
                        this.f25920a.b();
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public final void abort() {
            synchronized (this.f25924e) {
                if (this.f25923d) {
                    return;
                }
                this.f25923d = true;
                Util.c(this.f25921b);
                try {
                    this.f25920a.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        @NotNull
        public final AnonymousClass1 body() {
            return this.f25922c;
        }
    }

    public Cache(@NotNull File directory, long j10) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        FileSystem fileSystem = FileSystem.f26554a;
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        this.f25902a = new DiskLruCache(fileSystem, directory, j10, TaskRunner.f26248i);
    }

    public static void C(@NotNull Response cached, @NotNull Response network) {
        DiskLruCache.Editor editor;
        Intrinsics.checkNotNullParameter(cached, "cached");
        Intrinsics.checkNotNullParameter(network, "network");
        Entry entry = new Entry(network);
        ResponseBody responseBody = cached.f26133i;
        if (responseBody != null) {
            DiskLruCache.Snapshot snapshot = ((CacheResponseBody) responseBody).f25903a;
            try {
                String str = snapshot.f26227a;
                editor = snapshot.f26230d.C(snapshot.f26228b, str);
                if (editor == null) {
                    return;
                }
                try {
                    entry.c(editor);
                    editor.b();
                } catch (IOException unused) {
                    if (editor != null) {
                        try {
                            editor.a();
                        } catch (IOException unused2) {
                        }
                    }
                }
            } catch (IOException unused3) {
                editor = null;
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
    }

    public final Response a(@NotNull Request newRequest) {
        boolean z10;
        Intrinsics.checkNotNullParameter(newRequest, "request");
        HttpUrl httpUrl = newRequest.f26109a;
        f25901b.getClass();
        try {
            DiskLruCache.Snapshot snapshot = this.f25902a.M(Companion.a(httpUrl));
            if (snapshot == null) {
                return null;
            }
            try {
                boolean z11 = false;
                Entry entry = new Entry(snapshot.f26229c.get(0));
                Headers cachedRequest = entry.f25912b;
                String str = entry.f25913c;
                HttpUrl url = entry.f25911a;
                Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                Headers headers = entry.f25917g;
                String a10 = headers.a(HttpHeaders.CONTENT_TYPE);
                String a11 = headers.a(HttpHeaders.CONTENT_LENGTH);
                Request.Builder builder = new Request.Builder();
                Intrinsics.checkNotNullParameter(url, "url");
                builder.f26115a = url;
                builder.e(str, null);
                builder.d(cachedRequest);
                Request request = builder.b();
                Response.Builder builder2 = new Response.Builder();
                Intrinsics.checkNotNullParameter(request, "request");
                builder2.f26140a = request;
                Protocol protocol = entry.f25914d;
                Intrinsics.checkNotNullParameter(protocol, "protocol");
                builder2.f26141b = protocol;
                builder2.f26142c = entry.f25915e;
                String message = entry.f25916f;
                Intrinsics.checkNotNullParameter(message, "message");
                builder2.f26143d = message;
                builder2.c(headers);
                builder2.f26146g = new CacheResponseBody(snapshot, a10, a11);
                builder2.f26144e = entry.h;
                builder2.f26149k = entry.f25918i;
                builder2.f26150l = entry.f25919j;
                Response cachedResponse = builder2.a();
                Intrinsics.checkNotNullParameter(newRequest, "request");
                Intrinsics.checkNotNullParameter(cachedResponse, "response");
                if (Intrinsics.a(url, newRequest.f26109a) && Intrinsics.a(str, newRequest.f26110b)) {
                    Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
                    Intrinsics.checkNotNullParameter(cachedRequest, "cachedRequest");
                    Intrinsics.checkNotNullParameter(newRequest, "newRequest");
                    Set<String> c10 = Companion.c(cachedResponse.f26132f);
                    if (!(c10 instanceof Collection) || !c10.isEmpty()) {
                        for (String name : c10) {
                            List<String> n10 = cachedRequest.n(name);
                            Intrinsics.checkNotNullParameter(name, "name");
                            if (!Intrinsics.a(n10, newRequest.f26111c.n(name))) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                    z10 = true;
                    if (z10) {
                        z11 = true;
                    }
                }
                if (!z11) {
                    ResponseBody responseBody = cachedResponse.f26133i;
                    if (responseBody != null) {
                        Util.c(responseBody);
                    }
                    return null;
                }
                return cachedResponse;
            } catch (IOException unused) {
                Util.c(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f25902a.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f25902a.flush();
    }

    public final CacheRequest h(@NotNull Response response) {
        DiskLruCache.Editor editor;
        Intrinsics.checkNotNullParameter(response, "response");
        String str = response.f26127a.f26110b;
        HttpMethod.f26358a.getClass();
        boolean a10 = HttpMethod.a(str);
        Request request = response.f26127a;
        if (a10) {
            try {
                Intrinsics.checkNotNullParameter(request, "request");
                HttpUrl httpUrl = request.f26109a;
                f25901b.getClass();
                String key = Companion.a(httpUrl);
                DiskLruCache diskLruCache = this.f25902a;
                synchronized (diskLruCache) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    diskLruCache.d0();
                    diskLruCache.a();
                    DiskLruCache.u0(key);
                    DiskLruCache.Entry entry = diskLruCache.f26201s.get(key);
                    if (entry != null) {
                        diskLruCache.s0(entry);
                        if (diskLruCache.f26199q <= diskLruCache.f26195e) {
                            diskLruCache.f26206y = false;
                        }
                    }
                }
            } catch (IOException unused) {
            }
            return null;
        }
        if (!Intrinsics.a(str, "GET")) {
            return null;
        }
        f25901b.getClass();
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (Companion.c(response.f26132f).contains("*")) {
            return null;
        }
        Entry entry2 = new Entry(response);
        try {
            editor = this.f25902a.C(DiskLruCache.I, Companion.a(request.f26109a));
            if (editor == null) {
                return null;
            }
            try {
                entry2.c(editor);
                return new RealCacheRequest(this, editor);
            } catch (IOException unused2) {
                if (editor != null) {
                    try {
                        editor.a();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            }
        } catch (IOException unused4) {
            editor = null;
        }
    }

    /* compiled from: Cache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Entry {

        /* renamed from: k, reason: collision with root package name */
        @NotNull
        public static final String f25909k;

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        public static final String f25910l;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final HttpUrl f25911a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final Headers f25912b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f25913c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final Protocol f25914d;

        /* renamed from: e, reason: collision with root package name */
        public final int f25915e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f25916f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final Headers f25917g;
        public final Handshake h;

        /* renamed from: i, reason: collision with root package name */
        public final long f25918i;

        /* renamed from: j, reason: collision with root package name */
        public final long f25919j;

        /* compiled from: Cache.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i10) {
                this();
            }
        }

        static {
            new Companion(0);
            Platform.f26585a.getClass();
            Platform.f26586b.getClass();
            f25909k = Intrinsics.i("-Sent-Millis", "OkHttp");
            Platform.f26586b.getClass();
            f25910l = Intrinsics.i("-Received-Millis", "OkHttp");
        }

        public Entry(@NotNull d0 rawSource) {
            TlsVersion tlsVersion;
            Intrinsics.checkNotNullParameter(rawSource, "rawSource");
            try {
                x b9 = s.b(rawSource);
                String g0 = b9.g0();
                HttpUrl.f26028k.getClass();
                HttpUrl e10 = HttpUrl.Companion.e(g0);
                if (e10 != null) {
                    this.f25911a = e10;
                    this.f25913c = b9.g0();
                    Headers.Builder builder = new Headers.Builder();
                    Cache.f25901b.getClass();
                    int b10 = Companion.b(b9);
                    int i10 = 0;
                    while (i10 < b10) {
                        i10++;
                        builder.b(b9.g0());
                    }
                    this.f25912b = builder.d();
                    StatusLine.Companion companion = StatusLine.f26372d;
                    String g02 = b9.g0();
                    companion.getClass();
                    StatusLine a10 = StatusLine.Companion.a(g02);
                    this.f25914d = a10.f26373a;
                    this.f25915e = a10.f26374b;
                    this.f25916f = a10.f26375c;
                    Headers.Builder builder2 = new Headers.Builder();
                    Cache.f25901b.getClass();
                    int b11 = Companion.b(b9);
                    int i11 = 0;
                    while (i11 < b11) {
                        i11++;
                        builder2.b(b9.g0());
                    }
                    String str = f25909k;
                    String e11 = builder2.e(str);
                    String str2 = f25910l;
                    String e12 = builder2.e(str2);
                    builder2.f(str);
                    builder2.f(str2);
                    long j10 = 0;
                    this.f25918i = e11 == null ? 0L : Long.parseLong(e11);
                    if (e12 != null) {
                        j10 = Long.parseLong(e12);
                    }
                    this.f25919j = j10;
                    this.f25917g = builder2.d();
                    if (Intrinsics.a(this.f25911a.f26030a, "https")) {
                        String g03 = b9.g0();
                        if (!(g03.length() > 0)) {
                            CipherSuite b12 = CipherSuite.f25956b.b(b9.g0());
                            List a11 = a(b9);
                            List a12 = a(b9);
                            if (!b9.z()) {
                                TlsVersion.Companion companion2 = TlsVersion.Companion;
                                String g04 = b9.g0();
                                companion2.getClass();
                                tlsVersion = TlsVersion.Companion.a(g04);
                            } else {
                                tlsVersion = TlsVersion.SSL_3_0;
                            }
                            Handshake.f26017e.getClass();
                            this.h = Handshake.Companion.b(tlsVersion, b12, a11, a12);
                        } else {
                            throw new IOException("expected \"\" but was \"" + g03 + '\"');
                        }
                    } else {
                        this.h = null;
                    }
                    Unit unit = Unit.f21786a;
                    t.F(rawSource, null);
                    return;
                }
                IOException iOException = new IOException(Intrinsics.i(g0, "Cache corruption for "));
                Platform.f26585a.getClass();
                Platform.f26586b.getClass();
                Platform.i(5, "cache corruption", iOException);
                throw iOException;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    t.F(rawSource, th2);
                    throw th3;
                }
            }
        }

        public static List a(x xVar) {
            Cache.f25901b.getClass();
            int b9 = Companion.b(xVar);
            if (b9 == -1) {
                return zr.b0.f39229a;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(b9);
                int i10 = 0;
                while (i10 < b9) {
                    i10++;
                    String g0 = xVar.g0();
                    g gVar = new g();
                    k kVar = k.f23745d;
                    k a10 = k.a.a(g0);
                    Intrinsics.c(a10);
                    gVar.M0(a10);
                    arrayList.add(certificateFactory.generateCertificate(new g.b()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public static void b(w wVar, List list) {
            try {
                wVar.A0(list.size());
                wVar.writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = ((Certificate) it.next()).getEncoded();
                    k kVar = k.f23745d;
                    Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                    wVar.Q(k.a.d(bytes).d());
                    wVar.writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final void c(@NotNull DiskLruCache.Editor editor) {
            HttpUrl httpUrl = this.f25911a;
            Handshake handshake = this.h;
            Headers headers = this.f25917g;
            Headers headers2 = this.f25912b;
            Intrinsics.checkNotNullParameter(editor, "editor");
            w a10 = s.a(editor.d(0));
            try {
                a10.Q(httpUrl.f26037i);
                a10.writeByte(10);
                a10.Q(this.f25913c);
                a10.writeByte(10);
                a10.A0(headers2.f26026a.length / 2);
                a10.writeByte(10);
                int length = headers2.f26026a.length / 2;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10 + 1;
                    a10.Q(headers2.h(i10));
                    a10.Q(": ");
                    a10.Q(headers2.m(i10));
                    a10.writeByte(10);
                    i10 = i11;
                }
                a10.Q(new StatusLine(this.f25914d, this.f25915e, this.f25916f).toString());
                a10.writeByte(10);
                a10.A0((headers.f26026a.length / 2) + 2);
                a10.writeByte(10);
                int length2 = headers.f26026a.length / 2;
                for (int i12 = 0; i12 < length2; i12++) {
                    a10.Q(headers.h(i12));
                    a10.Q(": ");
                    a10.Q(headers.m(i12));
                    a10.writeByte(10);
                }
                a10.Q(f25909k);
                a10.Q(": ");
                a10.A0(this.f25918i);
                a10.writeByte(10);
                a10.Q(f25910l);
                a10.Q(": ");
                a10.A0(this.f25919j);
                a10.writeByte(10);
                if (Intrinsics.a(httpUrl.f26030a, "https")) {
                    a10.writeByte(10);
                    Intrinsics.c(handshake);
                    a10.Q(handshake.f26019b.f25974a);
                    a10.writeByte(10);
                    b(a10, handshake.a());
                    b(a10, handshake.f26020c);
                    a10.Q(handshake.f26018a.javaName());
                    a10.writeByte(10);
                }
                Unit unit = Unit.f21786a;
                t.F(a10, null);
            } finally {
            }
        }

        public Entry(@NotNull Response response) {
            Headers d5;
            Intrinsics.checkNotNullParameter(response, "response");
            Request request = response.f26127a;
            this.f25911a = request.f26109a;
            Cache.f25901b.getClass();
            Intrinsics.checkNotNullParameter(response, "<this>");
            Response response2 = response.f26134p;
            Intrinsics.c(response2);
            Headers headers = response2.f26127a.f26111c;
            Headers headers2 = response.f26132f;
            Set c10 = Companion.c(headers2);
            if (c10.isEmpty()) {
                d5 = Util.f26163b;
            } else {
                Headers.Builder builder = new Headers.Builder();
                int length = headers.f26026a.length / 2;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10 + 1;
                    String h = headers.h(i10);
                    if (c10.contains(h)) {
                        builder.a(h, headers.m(i10));
                    }
                    i10 = i11;
                }
                d5 = builder.d();
            }
            this.f25912b = d5;
            this.f25913c = request.f26110b;
            this.f25914d = response.f26128b;
            this.f25915e = response.f26130d;
            this.f25916f = response.f26129c;
            this.f25917g = headers2;
            this.h = response.f26131e;
            this.f25918i = response.f26137s;
            this.f25919j = response.f26138t;
        }
    }
}
