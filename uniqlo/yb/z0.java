package yb;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.zzfy;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class z0 extends o5 {
    public z0(s5 s5Var) {
        super(s5Var);
    }

    public static byte[] r(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
            }
        } catch (Throwable th2) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th2;
        }
    }

    @Override // yb.o5
    public final boolean o() {
        return false;
    }

    public final void p(String str, URL url, byte[] bArr, Map<String, String> map, c1 c1Var) {
        i();
        m();
        zzl().o(new d1(this, str, url, bArr, map, c1Var));
    }

    public final void q(String str, t5 t5Var, zzfy.zzj zzjVar, c1 c1Var) {
        String str2 = t5Var.f37316a;
        i();
        m();
        try {
            URL url = new URI(str2).toURL();
            j();
            byte[] zzca = zzjVar.zzca();
            a2 zzl = zzl();
            Map<String, String> map = t5Var.f37317b;
            if (map == null) {
                map = Collections.emptyMap();
            }
            zzl.o(new d1(this, str, url, zzca, map, c1Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            w0 zzj = zzj();
            zzj.f37404i.c("Failed to parse URL. Not uploading MeasurementBatch. appId", w0.o(str), str2);
        }
    }

    public final boolean s() {
        m();
        ConnectivityManager connectivityManager = (ConnectivityManager) zza().getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }
}
