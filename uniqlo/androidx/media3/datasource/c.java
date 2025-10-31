package androidx.media3.datasource;

import ag.x;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.a;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import d2.y;
import e2.d;
import e2.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import wd.k;
import xd.g0;
import xd.h;
import xd.o0;
import xd.p;
import xd.w0;

/* compiled from: DefaultHttpDataSource.java */
/* loaded from: classes.dex */
public final class c extends e2.a implements HttpDataSource {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4371e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4372f;

    /* renamed from: g, reason: collision with root package name */
    public final int f4373g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final HttpDataSource.a f4374i;

    /* renamed from: j, reason: collision with root package name */
    public final HttpDataSource.a f4375j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4376k;

    /* renamed from: l, reason: collision with root package name */
    public final k<String> f4377l;

    /* renamed from: m, reason: collision with root package name */
    public HttpURLConnection f4378m;

    /* renamed from: n, reason: collision with root package name */
    public InputStream f4379n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4380o;

    /* renamed from: p, reason: collision with root package name */
    public int f4381p;

    /* renamed from: q, reason: collision with root package name */
    public long f4382q;

    /* renamed from: r, reason: collision with root package name */
    public long f4383r;

    /* compiled from: DefaultHttpDataSource.java */
    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0040a {

        /* renamed from: b, reason: collision with root package name */
        public String f4385b;

        /* renamed from: a, reason: collision with root package name */
        public final HttpDataSource.a f4384a = new HttpDataSource.a();

        /* renamed from: c, reason: collision with root package name */
        public final int f4386c = 8000;

        /* renamed from: d, reason: collision with root package name */
        public final int f4387d = 8000;

        @Override // androidx.media3.datasource.a.InterfaceC0040a
        public final androidx.media3.datasource.a a() {
            return new c(this.f4385b, this.f4386c, this.f4387d, this.f4384a);
        }
    }

    /* compiled from: DefaultHttpDataSource.java */
    /* loaded from: classes.dex */
    public static class b extends p<String, List<String>> {

        /* renamed from: a, reason: collision with root package name */
        public final Map<String, List<String>> f4388a;

        public b(Map<String, List<String>> map) {
            this.f4388a = map;
        }

        @Override // xd.q
        public final Object a() {
            return this.f4388a;
        }

        @Override // xd.p, java.util.Map
        public final boolean containsKey(Object obj) {
            if (obj != null && super.containsKey(obj)) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        
            if (r0.hasNext() == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        
            if (r3.equals(((java.util.Map.Entry) r0.next()).getValue()) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:2:0x000f, code lost:
        
            if (r3 == null) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
        
            if (r0.hasNext() == false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        
            if (((java.util.Map.Entry) r0.next()).getValue() != null) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
        
            return true;
         */
        @Override // xd.p, java.util.Map
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean containsValue(Object obj) {
            Iterator it = ((h) entrySet()).iterator();
            it.getClass();
            Iterator it2 = it;
        }

        @Override // xd.p
        public final Map<String, List<String>> d() {
            return this.f4388a;
        }

        @Override // xd.p, java.util.Map
        public final Set<Map.Entry<String, List<String>>> entrySet() {
            return w0.b(super.entrySet(), new k() { // from class: e2.e
                @Override // wd.k
                public final boolean apply(Object obj) {
                    if (((Map.Entry) obj).getKey() != null) {
                        return true;
                    }
                    return false;
                }
            });
        }

        @Override // xd.p, java.util.Map
        public final boolean equals(Object obj) {
            if (obj != null && g0.a(this, obj)) {
                return true;
            }
            return false;
        }

        @Override // xd.p, java.util.Map
        public final Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // xd.p, java.util.Map
        public final int hashCode() {
            return w0.c(entrySet());
        }

        @Override // xd.p, java.util.Map
        public final boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            if (super.size() == 1 && super.containsKey(null)) {
                return true;
            }
            return false;
        }

        @Override // xd.p, java.util.Map
        public final Set<String> keySet() {
            return w0.b(super.keySet(), new k() { // from class: e2.f
                @Override // wd.k
                public final boolean apply(Object obj) {
                    if (((String) obj) != null) {
                        return true;
                    }
                    return false;
                }
            });
        }

        @Override // xd.p, java.util.Map
        public final int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    public c(String str, int i10, int i11, HttpDataSource.a aVar) {
        super(true);
        this.h = str;
        this.f4372f = i10;
        this.f4373g = i11;
        this.f4371e = false;
        this.f4374i = aVar;
        this.f4377l = null;
        this.f4375j = new HttpDataSource.a();
        this.f4376k = false;
    }

    public static void v(HttpURLConnection httpURLConnection, long j10) {
        int i10;
        if (httpURLConnection != null && (i10 = y.f11361a) >= 19 && i10 <= 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j10 == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j10 <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                    superclass.getClass();
                    Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0139 A[Catch: IOException -> 0x0164, TRY_LEAVE, TryCatch #1 {IOException -> 0x0164, blocks: (B:26:0x0131, B:28:0x0139), top: B:25:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122  */
    @Override // androidx.media3.datasource.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(d dVar) {
        DataSourceException dataSourceException;
        HttpURLConnection httpURLConnection;
        c cVar;
        long parseLong;
        long j10;
        long j11;
        long j12;
        long parseLong2;
        this.f4383r = 0L;
        this.f4382q = 0L;
        p(dVar);
        try {
            HttpURLConnection t7 = t(dVar);
            this.f4378m = t7;
            this.f4381p = t7.getResponseCode();
            t7.getResponseMessage();
            int i10 = this.f4381p;
            long j13 = dVar.f12417f;
            long j14 = dVar.f12418g;
            if (i10 >= 200 && i10 <= 299) {
                String contentType = t7.getContentType();
                k<String> kVar = this.f4377l;
                if (kVar != null && !kVar.apply(contentType)) {
                    r();
                    throw new HttpDataSource.InvalidContentTypeException(contentType);
                }
                if (this.f4381p != 200 || j13 == 0) {
                    j13 = 0;
                }
                boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(t7.getHeaderField("Content-Encoding"));
                if (!equalsIgnoreCase) {
                    if (j14 != -1) {
                        this.f4382q = j14;
                        httpURLConnection = t7;
                        cVar = this;
                    } else {
                        String headerField = t7.getHeaderField(HttpHeaders.CONTENT_LENGTH);
                        String headerField2 = t7.getHeaderField("Content-Range");
                        Pattern pattern = g.f12421a;
                        if (!TextUtils.isEmpty(headerField)) {
                            try {
                                parseLong = Long.parseLong(headerField);
                            } catch (NumberFormatException unused) {
                                d2.k.c("HttpUtil", "Unexpected Content-Length [" + headerField + "]");
                            }
                            long j15 = parseLong;
                            if (!TextUtils.isEmpty(headerField2)) {
                                Matcher matcher = g.f12421a.matcher(headerField2);
                                if (matcher.matches()) {
                                    try {
                                        String group = matcher.group(2);
                                        group.getClass();
                                        long parseLong3 = Long.parseLong(group);
                                        String group2 = matcher.group(1);
                                        group2.getClass();
                                        httpURLConnection = t7;
                                        parseLong2 = (parseLong3 - Long.parseLong(group2)) + 1;
                                        j10 = j15;
                                    } catch (NumberFormatException unused2) {
                                        httpURLConnection = t7;
                                        j10 = j15;
                                    }
                                    if (j10 < 0) {
                                        j11 = parseLong2;
                                    } else {
                                        if (j10 != parseLong2) {
                                            try {
                                                d2.k.f("HttpUtil", "Inconsistent headers [" + headerField + "] [" + headerField2 + "]");
                                                j11 = Math.max(j10, parseLong2);
                                            } catch (NumberFormatException unused3) {
                                                d2.k.c("HttpUtil", "Unexpected Content-Range [" + headerField2 + "]");
                                                j11 = j10;
                                                if (j11 == -1) {
                                                }
                                                cVar = this;
                                                cVar.f4382q = j12;
                                                cVar.f4379n = httpURLConnection.getInputStream();
                                                if (equalsIgnoreCase) {
                                                }
                                                cVar.f4380o = true;
                                                q(dVar);
                                                cVar.w(j13, dVar);
                                                return cVar.f4382q;
                                            }
                                        }
                                        j11 = j10;
                                    }
                                    if (j11 == -1) {
                                        j12 = j11 - j13;
                                    } else {
                                        j12 = -1;
                                    }
                                    cVar = this;
                                    cVar.f4382q = j12;
                                }
                            }
                            httpURLConnection = t7;
                            j10 = j15;
                            j11 = j10;
                            if (j11 == -1) {
                            }
                            cVar = this;
                            cVar.f4382q = j12;
                        }
                        parseLong = -1;
                        long j152 = parseLong;
                        if (!TextUtils.isEmpty(headerField2)) {
                        }
                        httpURLConnection = t7;
                        j10 = j152;
                        j11 = j10;
                        if (j11 == -1) {
                        }
                        cVar = this;
                        cVar.f4382q = j12;
                    }
                } else {
                    httpURLConnection = t7;
                    cVar = this;
                    cVar.f4382q = j14;
                }
                try {
                    cVar.f4379n = httpURLConnection.getInputStream();
                    if (equalsIgnoreCase) {
                        cVar.f4379n = new GZIPInputStream(cVar.f4379n);
                    }
                    cVar.f4380o = true;
                    q(dVar);
                    try {
                        cVar.w(j13, dVar);
                        return cVar.f4382q;
                    } catch (IOException e10) {
                        r();
                        if (e10 instanceof HttpDataSource.HttpDataSourceException) {
                            throw ((HttpDataSource.HttpDataSourceException) e10);
                        }
                        throw new HttpDataSource.HttpDataSourceException(e10, 2000, 1);
                    }
                } catch (IOException e11) {
                    r();
                    throw new HttpDataSource.HttpDataSourceException(e11, 2000, 1);
                }
            }
            Map<String, List<String>> headerFields = t7.getHeaderFields();
            if (this.f4381p == 416 && j13 == g.b(t7.getHeaderField("Content-Range"))) {
                this.f4380o = true;
                q(dVar);
                if (j14 == -1) {
                    return 0L;
                }
                return j14;
            }
            InputStream errorStream = t7.getErrorStream();
            try {
                if (errorStream != null) {
                    y.T(errorStream);
                } else {
                    int i11 = y.f11361a;
                }
            } catch (IOException unused4) {
                int i12 = y.f11361a;
            }
            r();
            if (this.f4381p == 416) {
                dataSourceException = new DataSourceException(2008);
            } else {
                dataSourceException = null;
            }
            throw new HttpDataSource.InvalidResponseCodeException(this.f4381p, dataSourceException, headerFields);
        } catch (IOException e12) {
            r();
            throw HttpDataSource.HttpDataSourceException.a(e12, 1);
        }
    }

    @Override // androidx.media3.datasource.a
    public final Map<String, List<String>> b() {
        HttpURLConnection httpURLConnection = this.f4378m;
        if (httpURLConnection == null) {
            return o0.f35472i;
        }
        return new b(httpURLConnection.getHeaderFields());
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        try {
            InputStream inputStream = this.f4379n;
            if (inputStream != null) {
                long j10 = this.f4382q;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f4383r;
                }
                v(this.f4378m, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    int i10 = y.f11361a;
                    throw new HttpDataSource.HttpDataSourceException(e10, 2000, 3);
                }
            }
        } finally {
            this.f4379n = null;
            r();
            if (this.f4380o) {
                this.f4380o = false;
                o();
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f4378m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final void r() {
        HttpURLConnection httpURLConnection = this.f4378m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                d2.k.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f4378m = null;
        }
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f4382q;
            if (j10 != -1) {
                long j11 = j10 - this.f4383r;
                if (j11 == 0) {
                    return -1;
                }
                i11 = (int) Math.min(i11, j11);
            }
            InputStream inputStream = this.f4379n;
            int i12 = y.f11361a;
            int read = inputStream.read(bArr, i10, i11);
            if (read != -1) {
                this.f4383r += read;
                n(read);
                return read;
            }
            return -1;
        } catch (IOException e10) {
            int i13 = y.f11361a;
            throw HttpDataSource.HttpDataSourceException.a(e10, 2);
        }
    }

    public final URL s(URL url, String str) {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                    throw new HttpDataSource.HttpDataSourceException(a0.a.k("Unsupported protocol redirect: ", protocol), 2001);
                }
                if (!this.f4371e && !protocol.equals(url.getProtocol())) {
                    throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
                }
                return url2;
            } catch (MalformedURLException e10) {
                throw new HttpDataSource.HttpDataSourceException(e10, 2001, 1);
            }
        }
        throw new HttpDataSource.HttpDataSourceException("Null location redirect", 2001);
    }

    public final HttpURLConnection t(d dVar) {
        boolean z10;
        HttpURLConnection u;
        boolean z11;
        d dVar2 = dVar;
        URL url = new URL(dVar2.f12412a.toString());
        int i10 = dVar2.f12414c;
        byte[] bArr = dVar2.f12415d;
        long j10 = dVar2.f12417f;
        long j11 = dVar2.f12418g;
        if ((dVar2.f12419i & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = this.f4371e;
        boolean z13 = this.f4376k;
        if (!z12 && !z13) {
            return u(url, i10, bArr, j10, j11, z10, true, dVar2.f12416e);
        }
        URL url2 = url;
        int i11 = i10;
        byte[] bArr2 = bArr;
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 <= 20) {
                Map<String, String> map = dVar2.f12416e;
                URL url3 = url2;
                int i14 = i11;
                boolean z14 = z13;
                long j12 = j11;
                u = u(url2, i11, bArr2, j10, j11, z10, false, map);
                int responseCode = u.getResponseCode();
                String headerField = u.getHeaderField("Location");
                if ((i14 != 1 && i14 != 3) || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308)) {
                    if (i14 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                        break;
                    }
                    u.disconnect();
                    if (z14 && responseCode == 302) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        bArr2 = null;
                        i11 = 1;
                    } else {
                        i11 = i14;
                    }
                    url2 = s(url3, headerField);
                } else {
                    u.disconnect();
                    url2 = s(url3, headerField);
                    i11 = i14;
                }
                dVar2 = dVar;
                i12 = i13;
                z13 = z14;
                j11 = j12;
            } else {
                throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException(x.f("Too many redirects: ", i13)), 2001, 1);
            }
        }
        return u;
    }

    public final HttpURLConnection u(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) {
        String str;
        boolean z12;
        String str2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setConnectTimeout(this.f4372f);
        httpURLConnection.setReadTimeout(this.f4373g);
        HashMap hashMap = new HashMap();
        HttpDataSource.a aVar = this.f4374i;
        if (aVar != null) {
            hashMap.putAll(aVar.a());
        }
        hashMap.putAll(this.f4375j.a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String a10 = g.a(j10, j11);
        if (a10 != null) {
            httpURLConnection.setRequestProperty("Range", a10);
        }
        String str3 = this.h;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str3);
        }
        if (z10) {
            str = "gzip";
        } else {
            str = "identity";
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", str);
        httpURLConnection.setInstanceFollowRedirects(z11);
        if (bArr != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        httpURLConnection.setDoOutput(z12);
        int i11 = d.f12411k;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    str2 = "HEAD";
                } else {
                    throw new IllegalStateException();
                }
            } else {
                str2 = "POST";
            }
        } else {
            str2 = "GET";
        }
        httpURLConnection.setRequestMethod(str2);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final void w(long j10, d dVar) {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int min = (int) Math.min(j10, 4096);
            InputStream inputStream = this.f4379n;
            int i10 = y.f11361a;
            int read = inputStream.read(bArr, 0, min);
            if (!Thread.currentThread().isInterrupted()) {
                if (read != -1) {
                    j10 -= read;
                    n(read);
                } else {
                    throw new HttpDataSource.HttpDataSourceException(2008);
                }
            } else {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), 2000, 1);
            }
        }
    }
}
