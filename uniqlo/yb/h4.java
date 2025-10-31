package yb;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzcy;
import com.google.android.gms.internal.measurement.zzov;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class h4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final URL f36983a;

    /* renamed from: b, reason: collision with root package name */
    public final n2.p f36984b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f4 f36985c;

    public h4(f4 f4Var, String str, URL url, n2.p pVar) {
        this.f36985c = f4Var;
        com.google.android.gms.common.internal.r.f(str);
        this.f36983a = url;
        this.f36984b = pVar;
    }

    public final void a(final int i10, final IOException iOException, final byte[] bArr, final Map map) {
        this.f36985c.zzl().r(new Runnable() { // from class: yb.g4
            /* JADX WARN: Removed duplicated region for block: B:41:0x00eb A[Catch: JSONException -> 0x014d, TryCatch #1 {JSONException -> 0x014d, blocks: (B:19:0x005b, B:21:0x006a, B:23:0x0076, B:27:0x0099, B:29:0x00a4, B:31:0x00ad, B:33:0x00b9, B:35:0x00bf, B:36:0x00c2, B:38:0x00c8, B:39:0x00e5, B:41:0x00eb, B:42:0x00f0, B:45:0x010c, B:48:0x0113, B:50:0x013e, B:55:0x0130, B:60:0x00d0, B:62:0x00d9), top: B:18:0x005b }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x013e A[Catch: JSONException -> 0x014d, TRY_LEAVE, TryCatch #1 {JSONException -> 0x014d, blocks: (B:19:0x005b, B:21:0x006a, B:23:0x0076, B:27:0x0099, B:29:0x00a4, B:31:0x00ad, B:33:0x00b9, B:35:0x00bf, B:36:0x00c2, B:38:0x00c8, B:39:0x00e5, B:41:0x00eb, B:42:0x00f0, B:45:0x010c, B:48:0x0113, B:50:0x013e, B:55:0x0130, B:60:0x00d0, B:62:0x00d9), top: B:18:0x005b }] */
            /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z10;
                String str;
                double d5;
                boolean z11;
                boolean z12;
                d2 d2Var = (d2) h4.this.f36984b.f23956a;
                d2Var.getClass();
                int i11 = i10;
                Exception exc = iOException;
                if ((i11 == 200 || i11 == 204 || i11 == 304) && exc == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                w0 w0Var = d2Var.f36894q;
                if (!z10) {
                    d2.d(w0Var);
                    w0Var.f37407r.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i11), exc);
                    return;
                }
                i1 i1Var = d2Var.f36893p;
                d2.c(i1Var);
                i1Var.D.a(true);
                byte[] bArr2 = bArr;
                if (bArr2 != null && bArr2.length != 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(bArr2));
                        String optString = jSONObject.optString("deeplink", "");
                        if (TextUtils.isEmpty(optString)) {
                            d2.d(w0Var);
                            w0Var.f37410v.a("Deferred Deep Link is empty.");
                            return;
                        }
                        String optString2 = jSONObject.optString("gclid", "");
                        String optString3 = jSONObject.optString("gbraid", "");
                        String optString4 = jSONObject.optString("gad_source", "");
                        double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                        Bundle bundle = new Bundle();
                        boolean zza = zzov.zza();
                        e eVar = d2Var.f36892i;
                        e6 e6Var = d2Var.f36897t;
                        if (zza) {
                            str = "timestamp";
                            d5 = optDouble;
                            if (eVar.v(null, b0.S0)) {
                                d2.c(e6Var);
                                if (!e6Var.q0(optString)) {
                                    d2.d(w0Var);
                                    w0Var.f37407r.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", optString2, optString3, optString);
                                    return;
                                }
                                if (!TextUtils.isEmpty(optString3)) {
                                    bundle.putString("gbraid", optString3);
                                }
                                if (!TextUtils.isEmpty(optString4)) {
                                    bundle.putString("gad_source", optString4);
                                }
                                if (zzov.zza()) {
                                    eVar.m(b0.S0);
                                }
                                bundle.putString("gclid", optString2);
                                bundle.putString("_cis", "ddp");
                                d2Var.f36900x.Q("auto", "_cmp", bundle);
                                d2.c(e6Var);
                                if (TextUtils.isEmpty(optString)) {
                                    try {
                                        z11 = false;
                                    } catch (RuntimeException e10) {
                                        e = e10;
                                        z11 = false;
                                    }
                                    try {
                                        SharedPreferences.Editor edit = e6Var.zza().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                        edit.putString("deeplink", optString);
                                        edit.putLong(str, Double.doubleToRawLongBits(d5));
                                        z12 = edit.commit();
                                    } catch (RuntimeException e11) {
                                        e = e11;
                                        e6Var.zzj().f37404i.b("Failed to persist Deferred Deep Link. exception", e);
                                        z12 = z11;
                                        if (!z12) {
                                        }
                                    }
                                    if (!z12) {
                                        e6Var.zza().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        } else {
                            str = "timestamp";
                            d5 = optDouble;
                        }
                        d2.c(e6Var);
                        if (!e6Var.q0(optString)) {
                            d2.d(w0Var);
                            w0Var.f37407r.c("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                            return;
                        }
                        if (zzov.zza()) {
                        }
                        bundle.putString("gclid", optString2);
                        bundle.putString("_cis", "ddp");
                        d2Var.f36900x.Q("auto", "_cmp", bundle);
                        d2.c(e6Var);
                        if (TextUtils.isEmpty(optString)) {
                        }
                    } catch (JSONException e12) {
                        d2.d(w0Var);
                        w0Var.f37404i.b("Failed to parse the Deferred Deep Link response. exception", e12);
                    }
                } else {
                    d2.d(w0Var);
                    w0Var.f37410v.a("Deferred Deep Link response empty.");
                }
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> map;
        IOException e10;
        a2 a2Var = ((d2) this.f36985c.f15764b).f36895r;
        d2.d(a2Var);
        a2Var.u();
        int i10 = 0;
        try {
            URLConnection zza = zzcy.zza().zza(this.f36983a, "client-measurement");
            if (zza instanceof HttpURLConnection) {
                httpURLConnection = (HttpURLConnection) zza;
                httpURLConnection.setDefaultUseCaches(false);
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setReadTimeout(61000);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoInput(true);
                try {
                    i10 = httpURLConnection.getResponseCode();
                    map = httpURLConnection.getHeaderFields();
                } catch (IOException e11) {
                    e10 = e11;
                    map = null;
                } catch (Throwable th3) {
                    th2 = th3;
                    map = null;
                }
                try {
                    byte[] m4 = f4.m(httpURLConnection);
                    httpURLConnection.disconnect();
                    a(i10, null, m4, map);
                    return;
                } catch (IOException e12) {
                    e10 = e12;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    a(i10, e10, null, map);
                    return;
                } catch (Throwable th4) {
                    th2 = th4;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    a(i10, null, null, map);
                    throw th2;
                }
            }
            throw new IOException("Failed to obtain HTTP connection");
        } catch (IOException e13) {
            e10 = e13;
            httpURLConnection = null;
            map = null;
        } catch (Throwable th5) {
            th2 = th5;
            httpURLConnection = null;
            map = null;
        }
    }
}
