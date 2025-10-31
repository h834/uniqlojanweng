package yb;

import com.google.android.gms.internal.measurement.zzcy;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class d1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final URL f36880a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f36881b;

    /* renamed from: c, reason: collision with root package name */
    public final c1 f36882c;

    /* renamed from: d, reason: collision with root package name */
    public final String f36883d;

    /* renamed from: e, reason: collision with root package name */
    public final Map<String, String> f36884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f36885f;

    public d1(z0 z0Var, String str, URL url, byte[] bArr, Map<String, String> map, c1 c1Var) {
        this.f36885f = z0Var;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(url);
        this.f36880a = url;
        this.f36881b = bArr;
        this.f36882c = c1Var;
        this.f36883d = str;
        this.f36884e = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        IOException e10;
        Map<String, List<String>> map;
        Map<String, List<String>> map2;
        IOException iOException;
        IOException iOException2;
        Map<String, List<String>> map3;
        Throwable th3;
        int i10;
        String str = this.f36883d;
        z0 z0Var = this.f36885f;
        a2 a2Var = ((d2) z0Var.f15764b).f36895r;
        d2.d(a2Var);
        a2Var.u();
        OutputStream outputStream = null;
        int i11 = 0;
        try {
            URLConnection zza = zzcy.zza().zza(this.f36880a, "client-measurement");
            if (zza instanceof HttpURLConnection) {
                httpURLConnection = (HttpURLConnection) zza;
                httpURLConnection.setDefaultUseCaches(false);
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setReadTimeout(61000);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoInput(true);
                try {
                    Map<String, String> map4 = this.f36884e;
                    if (map4 != null) {
                        for (Map.Entry<String, String> entry : map4.entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    byte[] bArr = this.f36881b;
                    if (bArr != null) {
                        byte[] S = z0Var.j().S(bArr);
                        z0Var.zzj().f37411w.b("Uploading data. size", Integer.valueOf(S.length));
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                        httpURLConnection.setFixedLengthStreamingMode(S.length);
                        httpURLConnection.connect();
                        OutputStream outputStream2 = httpURLConnection.getOutputStream();
                        try {
                            outputStream2.write(S);
                            outputStream2.close();
                        } catch (IOException e11) {
                            map3 = null;
                            outputStream = outputStream2;
                            iOException2 = e11;
                            int i12 = i11;
                            if (outputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            z0Var.zzl().r(new b1(this.f36883d, this.f36882c, i12, iOException2, null, map3));
                            return;
                        } catch (Throwable th4) {
                            th2 = th4;
                            map = null;
                            outputStream = outputStream2;
                            th3 = th2;
                            i10 = 0;
                            if (outputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            z0Var.zzl().r(new b1(this.f36883d, this.f36882c, i10, null, null, map));
                            throw th3;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        map2 = httpURLConnection.getHeaderFields();
                    } catch (IOException e12) {
                        e = e12;
                        map2 = null;
                    } catch (Throwable th5) {
                        th3 = th5;
                        i10 = responseCode;
                        map = null;
                    }
                    try {
                        byte[] r10 = z0.r(httpURLConnection);
                        httpURLConnection.disconnect();
                        z0Var.zzl().r(new b1(this.f36883d, this.f36882c, responseCode, null, r10, map2));
                        return;
                    } catch (IOException e13) {
                        e = e13;
                        iOException = e;
                        i11 = responseCode;
                        iOException2 = iOException;
                        map3 = map2;
                        int i122 = i11;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e14) {
                                z0Var.zzj().f37404i.c("Error closing HTTP compressed POST connection output stream. appId", w0.o(str), e14);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        z0Var.zzl().r(new b1(this.f36883d, this.f36882c, i122, iOException2, null, map3));
                        return;
                    } catch (Throwable th6) {
                        th3 = th6;
                        i10 = responseCode;
                        map = map2;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e15) {
                                z0Var.zzj().f37404i.c("Error closing HTTP compressed POST connection output stream. appId", w0.o(str), e15);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        z0Var.zzl().r(new b1(this.f36883d, this.f36882c, i10, null, null, map));
                        throw th3;
                    }
                } catch (IOException e16) {
                    e10 = e16;
                    map2 = null;
                    iOException = e10;
                    iOException2 = iOException;
                    map3 = map2;
                    int i1222 = i11;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    z0Var.zzl().r(new b1(this.f36883d, this.f36882c, i1222, iOException2, null, map3));
                    return;
                } catch (Throwable th7) {
                    th2 = th7;
                    map = null;
                    th3 = th2;
                    i10 = 0;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    z0Var.zzl().r(new b1(this.f36883d, this.f36882c, i10, null, null, map));
                    throw th3;
                }
            }
            throw new IOException("Failed to obtain HTTP connection");
        } catch (IOException e17) {
            e10 = e17;
            httpURLConnection = null;
        } catch (Throwable th8) {
            th2 = th8;
            httpURLConnection = null;
        }
    }
}
