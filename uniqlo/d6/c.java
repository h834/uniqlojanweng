package d6;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.ZipInputStream;
import u5.d;
import u5.o;

/* compiled from: NetworkFetcher.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11747a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11748b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11749c;

    public /* synthetic */ c(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f11747a = applicationContext;
        this.f11748b = str;
        if (str2 == null) {
            this.f11749c = null;
        } else {
            this.f11749c = new b(applicationContext, 0);
        }
    }

    public static String b(HttpURLConnection httpURLConnection) {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb2.append(readLine);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    public final o a() {
        Object obj = this.f11748b;
        g6.c.a();
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL((String) obj).openConnection()));
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                o c10 = c(httpURLConnection);
                V v4 = c10.f32152a;
                g6.c.a();
                return c10;
            }
            return new o(new IllegalArgumentException("Unable to fetch " + ((String) obj) + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + b(httpURLConnection)));
        } catch (Exception e10) {
            return new o(e10);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public final o c(HttpURLConnection httpURLConnection) {
        a aVar;
        o<u5.c> b9;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        boolean contains = contentType.contains("application/zip");
        Object obj = this.f11749c;
        Object obj2 = this.f11748b;
        if (contains) {
            g6.c.a();
            aVar = a.ZIP;
            b bVar = (b) obj;
            if (bVar == null) {
                b9 = d.d(new ZipInputStream(httpURLConnection.getInputStream()), null);
            } else {
                String str = (String) obj2;
                b9 = d.d(new ZipInputStream(new FileInputStream(bVar.c(str, httpURLConnection.getInputStream(), aVar))), str);
            }
        } else {
            g6.c.a();
            aVar = a.JSON;
            b bVar2 = (b) obj;
            if (bVar2 == null) {
                b9 = d.b(httpURLConnection.getInputStream(), null);
            } else {
                String str2 = (String) obj2;
                b9 = d.b(new FileInputStream(new File(bVar2.c(str2, httpURLConnection.getInputStream(), aVar).getAbsolutePath())), str2);
            }
        }
        b bVar3 = (b) obj;
        if (bVar3 != null && b9.f32152a != null) {
            bVar3.getClass();
            File file = new File(bVar3.b(), b.a((String) obj2, aVar, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean renameTo = file.renameTo(file2);
            file2.toString();
            g6.c.a();
            if (!renameTo) {
                g6.c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return b9;
    }
}
