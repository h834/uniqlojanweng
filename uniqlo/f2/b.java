package f2;

import a2.l;
import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.a;
import ce.f;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import d2.y;
import e2.d;
import e2.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import wd.k;

/* compiled from: OkHttpDataSource.java */
/* loaded from: classes.dex */
public final class b extends e2.a implements HttpDataSource {

    /* renamed from: e, reason: collision with root package name */
    public final Call.Factory f13461e;

    /* renamed from: f, reason: collision with root package name */
    public final HttpDataSource.a f13462f;

    /* renamed from: g, reason: collision with root package name */
    public final String f13463g;
    public final CacheControl h;

    /* renamed from: i, reason: collision with root package name */
    public final HttpDataSource.a f13464i;

    /* renamed from: j, reason: collision with root package name */
    public final k<String> f13465j;

    /* renamed from: k, reason: collision with root package name */
    public Response f13466k;

    /* renamed from: l, reason: collision with root package name */
    public InputStream f13467l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13468m;

    /* renamed from: n, reason: collision with root package name */
    public long f13469n;

    /* renamed from: o, reason: collision with root package name */
    public long f13470o;

    /* compiled from: OkHttpDataSource.java */
    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0040a {

        /* renamed from: a, reason: collision with root package name */
        public final HttpDataSource.a f13471a = new HttpDataSource.a();

        /* renamed from: b, reason: collision with root package name */
        public final Call.Factory f13472b;

        /* renamed from: c, reason: collision with root package name */
        public String f13473c;

        public a(OkHttpClient okHttpClient) {
            this.f13472b = okHttpClient;
        }

        @Override // androidx.media3.datasource.a.InterfaceC0040a
        public final androidx.media3.datasource.a a() {
            return new b(this.f13472b, this.f13473c, this.f13471a);
        }
    }

    static {
        l.a("media3.datasource.okhttp");
    }

    public b(Call.Factory factory, String str, HttpDataSource.a aVar) {
        super(true);
        factory.getClass();
        this.f13461e = factory;
        this.f13463g = str;
        this.h = null;
        this.f13464i = aVar;
        this.f13465j = null;
        this.f13462f = new HttpDataSource.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2;
        String str;
        String str2;
        boolean z10;
        long j10 = 0;
        this.f13470o = 0L;
        this.f13469n = 0L;
        p(dVar);
        long j11 = dVar.f12417f;
        String uri = dVar.f12412a.toString();
        HttpUrl.f26028k.getClass();
        HttpUrl url = HttpUrl.Companion.e(uri);
        if (url != null) {
            Request.Builder builder = new Request.Builder();
            Intrinsics.checkNotNullParameter(url, "url");
            builder.f26115a = url;
            boolean z11 = false;
            CacheControl cacheControl = this.h;
            if (cacheControl != null) {
                Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
                String cacheControl2 = cacheControl.toString();
                if (cacheControl2.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    builder.f("Cache-Control");
                } else {
                    builder.c("Cache-Control", cacheControl2);
                }
            }
            HashMap hashMap = new HashMap();
            HttpDataSource.a aVar = this.f13464i;
            if (aVar != null) {
                hashMap.putAll(aVar.a());
            }
            hashMap.putAll(this.f13462f.a());
            hashMap.putAll(dVar.f12416e);
            for (Map.Entry entry : hashMap.entrySet()) {
                builder.c((String) entry.getKey(), (String) entry.getValue());
            }
            long j12 = dVar.f12418g;
            String a10 = g.a(j11, j12);
            if (a10 != null) {
                builder.a("Range", a10);
            }
            String str3 = this.f13463g;
            if (str3 != null) {
                builder.a("User-Agent", str3);
            }
            if ((dVar.f12419i & 1) == 1) {
                z11 = true;
            }
            if (!z11) {
                builder.a("Accept-Encoding", "identity");
            }
            DataSourceException dataSourceException = null;
            int i10 = dVar.f12414c;
            byte[] bArr = dVar.f12415d;
            if (bArr != null) {
                requestBody$Companion$toRequestBody$2 = RequestBody.c(bArr);
            } else if (i10 == 2) {
                requestBody$Companion$toRequestBody$2 = RequestBody.c(y.f11366f);
            } else {
                requestBody$Companion$toRequestBody$2 = null;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        str = "HEAD";
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    str = "POST";
                }
            } else {
                str = "GET";
            }
            builder.e(str, requestBody$Companion$toRequestBody$2);
            RealCall b9 = this.f13461e.b(builder.b());
            try {
                f fVar = new f();
                FirebasePerfOkHttpClient.enqueue(b9, new f2.a(fVar));
                try {
                    Response response = (Response) fVar.get();
                    this.f13466k = response;
                    ResponseBody responseBody = response.f26133i;
                    responseBody.getClass();
                    this.f13467l = responseBody.byteStream();
                    boolean C = response.C();
                    int i11 = response.f26130d;
                    long j13 = -1;
                    long j14 = dVar.f12417f;
                    if (!C) {
                        Headers headers = response.f26132f;
                        if (i11 == 416 && j14 == g.b(headers.a("Content-Range"))) {
                            this.f13468m = true;
                            q(dVar);
                            if (j12 == -1) {
                                return 0L;
                            }
                            return j12;
                        }
                        try {
                            InputStream inputStream = this.f13467l;
                            inputStream.getClass();
                            y.T(inputStream);
                        } catch (IOException unused) {
                            int i12 = y.f11361a;
                        }
                        TreeMap l10 = headers.l();
                        r();
                        if (i11 == 416) {
                            dataSourceException = new DataSourceException(2008);
                        }
                        throw new HttpDataSource.InvalidResponseCodeException(i11, dataSourceException, l10);
                    }
                    MediaType contentType = responseBody.contentType();
                    if (contentType != null) {
                        str2 = contentType.f26050a;
                    } else {
                        str2 = "";
                    }
                    k<String> kVar = this.f13465j;
                    if (kVar != null && !kVar.apply(str2)) {
                        r();
                        throw new HttpDataSource.InvalidContentTypeException(str2);
                    }
                    if (i11 == 200 && j14 != 0) {
                        j10 = j14;
                    }
                    if (j12 != -1) {
                        this.f13469n = j12;
                    } else {
                        long contentLength = responseBody.contentLength();
                        if (contentLength != -1) {
                            j13 = contentLength - j10;
                        }
                        this.f13469n = j13;
                    }
                    this.f13468m = true;
                    q(dVar);
                    try {
                        s(j10, dVar);
                        return this.f13469n;
                    } catch (HttpDataSource.HttpDataSourceException e10) {
                        r();
                        throw e10;
                    }
                } catch (InterruptedException unused2) {
                    b9.cancel();
                    throw new InterruptedIOException();
                } catch (ExecutionException e11) {
                    throw new IOException(e11);
                }
            } catch (IOException e12) {
                throw HttpDataSource.HttpDataSourceException.a(e12, 1);
            }
        }
        throw new HttpDataSource.HttpDataSourceException("Malformed URL", 1004);
    }

    @Override // androidx.media3.datasource.a
    public final Map<String, List<String>> b() {
        Response response = this.f13466k;
        if (response == null) {
            return Collections.emptyMap();
        }
        return response.f26132f.l();
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        if (this.f13468m) {
            this.f13468m = false;
            o();
            r();
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        Response response = this.f13466k;
        if (response == null) {
            return null;
        }
        return Uri.parse(response.f26127a.f26109a.f26037i);
    }

    public final void r() {
        Response response = this.f13466k;
        if (response != null) {
            ResponseBody responseBody = response.f26133i;
            responseBody.getClass();
            responseBody.close();
            this.f13466k = null;
        }
        this.f13467l = null;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f13469n;
            if (j10 != -1) {
                long j11 = j10 - this.f13470o;
                if (j11 == 0) {
                    return -1;
                }
                i11 = (int) Math.min(i11, j11);
            }
            InputStream inputStream = this.f13467l;
            int i12 = y.f11361a;
            int read = inputStream.read(bArr, i10, i11);
            if (read != -1) {
                this.f13470o += read;
                n(read);
                return read;
            }
            return -1;
        } catch (IOException e10) {
            int i13 = y.f11361a;
            throw HttpDataSource.HttpDataSourceException.a(e10, 2);
        }
    }

    public final void s(long j10, d dVar) {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            try {
                int min = (int) Math.min(j10, 4096);
                InputStream inputStream = this.f13467l;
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
                    throw new InterruptedIOException();
                }
            } catch (IOException e10) {
                if (e10 instanceof HttpDataSource.HttpDataSourceException) {
                    throw ((HttpDataSource.HttpDataSourceException) e10);
                }
                throw new HttpDataSource.HttpDataSourceException(2000);
            }
        }
    }
}
