package l6;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.HttpException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import l6.d;

/* compiled from: HttpUrlFetcher.java */
/* loaded from: classes.dex */
public final class j implements d<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final r6.g f22210a;

    /* renamed from: b, reason: collision with root package name */
    public final int f22211b;

    /* renamed from: c, reason: collision with root package name */
    public HttpURLConnection f22212c;

    /* renamed from: d, reason: collision with root package name */
    public InputStream f22213d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f22214e;

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes.dex */
    public static class a {
    }

    static {
        new a();
    }

    public j(r6.g gVar, int i10) {
        this.f22210a = gVar;
        this.f22211b = i10;
    }

    @Override // l6.d
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // l6.d
    public final void b() {
        InputStream inputStream = this.f22213d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f22212c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f22212c = null;
    }

    @Override // l6.d
    public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        r6.g gVar = this.f22210a;
        int i10 = h7.f.f15608b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                aVar.f(d(gVar.d(), 0, null, gVar.f29056b.a()));
            } catch (IOException e10) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
                }
                aVar.d(e10);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    sb2 = new StringBuilder("Finished http url fetcher fetch in ");
                } else {
                    return;
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder("Finished http url fetcher fetch in ");
                sb2.append(h7.f.a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb2.toString());
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + h7.f.a(elapsedRealtimeNanos));
            }
            throw th2;
        }
    }

    @Override // l6.d
    public final void cancel() {
        this.f22214e = true;
    }

    public final InputStream d(URL url, int i10, URL url2, Map<String, String> map) {
        boolean z10;
        boolean z11;
        if (i10 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f22212c = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f22212c.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.f22212c.setConnectTimeout(this.f22211b);
            this.f22212c.setReadTimeout(this.f22211b);
            this.f22212c.setUseCaches(false);
            this.f22212c.setDoInput(true);
            this.f22212c.setInstanceFollowRedirects(false);
            this.f22212c.connect();
            this.f22213d = this.f22212c.getInputStream();
            if (this.f22214e) {
                return null;
            }
            int responseCode = this.f22212c.getResponseCode();
            int i11 = responseCode / 100;
            if (i11 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                HttpURLConnection httpURLConnection = this.f22212c;
                if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                    this.f22213d = new h7.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
                } else {
                    if (Log.isLoggable("HttpUrlFetcher", 3)) {
                        Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                    }
                    this.f22213d = httpURLConnection.getInputStream();
                }
                return this.f22213d;
            }
            if (i11 == 3) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                String headerField = this.f22212c.getHeaderField("Location");
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    b();
                    return d(url3, i10 + 1, url, map);
                }
                throw new HttpException("Received empty or null redirect url");
            }
            if (responseCode == -1) {
                throw new HttpException(responseCode);
            }
            throw new HttpException(this.f22212c.getResponseMessage(), 0);
        }
        throw new HttpException("Too many (> 5) redirects!");
    }

    @Override // l6.d
    @NonNull
    public final k6.a e() {
        return k6.a.REMOTE;
    }
}
