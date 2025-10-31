package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.c;
import fe.f;
import fe.h;
import i2.q;
import i2.y;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mb.e;
import mp.t;
import org.json.JSONObject;

/* compiled from: ConfigRealtimeHttpClient.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f10164p = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f10165q = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a, reason: collision with root package name */
    public final Set<ah.c> f10166a;

    /* renamed from: c, reason: collision with root package name */
    public int f10168c;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f10171f;

    /* renamed from: g, reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.b f10172g;
    public final f h;

    /* renamed from: i, reason: collision with root package name */
    public final gg.c f10173i;

    /* renamed from: j, reason: collision with root package name */
    public final bh.b f10174j;

    /* renamed from: k, reason: collision with root package name */
    public final Context f10175k;

    /* renamed from: l, reason: collision with root package name */
    public final String f10176l;

    /* renamed from: o, reason: collision with root package name */
    public final c f10179o;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10167b = false;

    /* renamed from: m, reason: collision with root package name */
    public final Random f10177m = new Random();

    /* renamed from: n, reason: collision with root package name */
    public final t f10178n = t.f23564i0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10169d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10170e = false;

    /* compiled from: ConfigRealtimeHttpClient.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = d.this;
            if (dVar.a()) {
                c.b b9 = dVar.f10179o.b();
                dVar.f10178n.getClass();
                if (new Date(System.currentTimeMillis()).before(b9.f10163b)) {
                    dVar.h();
                    return;
                }
                gg.c cVar = dVar.f10173i;
                Task a10 = cVar.a();
                Task<String> id2 = cVar.getId();
                Task<List<Task<?>>> whenAllComplete = Tasks.whenAllComplete((Task<?>[]) new Task[]{a10, id2});
                q qVar = new q(5, dVar, a10, id2);
                ScheduledExecutorService scheduledExecutorService = dVar.f10171f;
                Task continueWithTask = whenAllComplete.continueWithTask(scheduledExecutorService, qVar);
                Tasks.whenAllComplete((Task<?>[]) new Task[]{continueWithTask}).continueWith(scheduledExecutorService, new y(7, dVar, continueWithTask));
            }
        }
    }

    public d(f fVar, gg.c cVar, com.google.firebase.remoteconfig.internal.b bVar, bh.b bVar2, Context context, String str, LinkedHashSet linkedHashSet, c cVar2, ScheduledExecutorService scheduledExecutorService) {
        this.f10166a = linkedHashSet;
        this.f10171f = scheduledExecutorService;
        this.f10168c = Math.max(8 - cVar2.b().f10162a, 1);
        this.h = fVar;
        this.f10172g = bVar;
        this.f10173i = cVar;
        this.f10174j = bVar2;
        this.f10175k = context;
        this.f10176l = str;
        this.f10179o = cVar2;
    }

    public static void b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    public static boolean d(int i10) {
        if (i10 != 408 && i10 != 429 && i10 != 502 && i10 != 503 && i10 != 504) {
            return false;
        }
        return true;
    }

    public static String f(InputStream inputStream) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb2.append(readLine);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    public final synchronized boolean a() {
        boolean z10;
        if (!this.f10166a.isEmpty() && !this.f10167b && !this.f10169d) {
            if (!this.f10170e) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    public final URL c() {
        String str;
        try {
            String str2 = this.f10176l;
            Object[] objArr = new Object[2];
            f fVar = this.h;
            fVar.a();
            Matcher matcher = f10165q.matcher(fVar.f13784c.f13795b);
            if (matcher.matches()) {
                str = matcher.group(1);
            } else {
                str = null;
            }
            objArr[0] = str;
            objArr[1] = str2;
            return new URL(String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", objArr));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    public final synchronized void e(long j10) {
        if (!a()) {
            return;
        }
        int i10 = this.f10168c;
        if (i10 > 0) {
            this.f10168c = i10 - 1;
            this.f10171f.schedule(new a(), j10, TimeUnit.MILLISECONDS);
        } else if (!this.f10170e) {
            FirebaseRemoteConfigException.a aVar = FirebaseRemoteConfigException.a.UNKNOWN;
            g(new FirebaseRemoteConfigClientException());
        }
    }

    public final synchronized void g(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<ah.c> it = this.f10166a.iterator();
        while (it.hasNext()) {
            it.next().b(firebaseRemoteConfigException);
        }
    }

    public final synchronized void h() {
        this.f10178n.getClass();
        e(Math.max(0L, this.f10179o.b().f10163b.getTime() - new Date(System.currentTimeMillis()).getTime()));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(HttpURLConnection httpURLConnection, String str, String str2) {
        String str3;
        Matcher matcher;
        byte[] a10;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
        f fVar = this.h;
        fVar.a();
        h hVar = fVar.f13784c;
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", hVar.f13794a);
        Context context = this.f10175k;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        String str4 = null;
        try {
            a10 = mb.a.a(context, context.getPackageName());
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + context.getPackageName());
        }
        if (a10 == null) {
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + context.getPackageName());
            str3 = null;
            httpURLConnection.setRequestProperty("X-Android-Cert", str3);
            httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
            httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            HashMap hashMap = new HashMap();
            fVar.a();
            matcher = f10165q.matcher(hVar.f13795b);
            if (matcher.matches()) {
                str4 = matcher.group(1);
            }
            hashMap.put("project", str4);
            hashMap.put("namespace", this.f10176l);
            hashMap.put("lastKnownVersionNumber", Long.toString(this.f10172g.f10150g.f10156a.getLong("last_template_version", 0L)));
            fVar.a();
            hashMap.put("appId", hVar.f13795b);
            hashMap.put("sdkVersion", "22.0.1");
            hashMap.put("appInstanceId", str);
            byte[] bytes = new JSONObject(hashMap).toString().getBytes("utf-8");
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            bufferedOutputStream.write(bytes);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        }
        str3 = e.a(a10);
        httpURLConnection.setRequestProperty("X-Android-Cert", str3);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        HashMap hashMap2 = new HashMap();
        fVar.a();
        matcher = f10165q.matcher(hVar.f13795b);
        if (matcher.matches()) {
        }
        hashMap2.put("project", str4);
        hashMap2.put("namespace", this.f10176l);
        hashMap2.put("lastKnownVersionNumber", Long.toString(this.f10172g.f10150g.f10156a.getLong("last_template_version", 0L)));
        fVar.a();
        hashMap2.put("appId", hVar.f13795b);
        hashMap2.put("sdkVersion", "22.0.1");
        hashMap2.put("appInstanceId", str);
        byte[] bytes2 = new JSONObject(hashMap2).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream2.write(bytes2);
        bufferedOutputStream2.flush();
        bufferedOutputStream2.close();
    }

    public final synchronized com.google.firebase.remoteconfig.internal.a j(HttpURLConnection httpURLConnection) {
        return new com.google.firebase.remoteconfig.internal.a(httpURLConnection, this.f10172g, this.f10174j, this.f10166a, new b(), this.f10171f);
    }

    public final void k(Date date) {
        c cVar = this.f10179o;
        int i10 = cVar.b().f10162a + 1;
        int i11 = 8;
        if (i10 < 8) {
            i11 = i10;
        }
        cVar.d(i10, new Date(date.getTime() + (TimeUnit.MINUTES.toMillis(f10164p[i11 - 1]) / 2) + this.f10177m.nextInt((int) r2)));
    }

    /* compiled from: ConfigRealtimeHttpClient.java */
    /* loaded from: classes2.dex */
    public class b implements ah.c {
        public b() {
        }

        @Override // ah.c
        public final void b(@NonNull FirebaseRemoteConfigException firebaseRemoteConfigException) {
            d dVar = d.this;
            synchronized (dVar) {
                dVar.f10169d = true;
            }
            d.this.g(firebaseRemoteConfigException);
        }

        @Override // ah.c
        public final void a() {
        }
    }
}
