package com.google.android.recaptcha.internal;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import cs.a;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import js.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import org.jetbrains.annotations.NotNull;
import ws.h0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdq {
    private final zzav zza;

    public zzdq(zzav zzavVar, @NotNull zzdo zzdoVar) {
        this.zza = zzavVar;
    }

    public final Object zza(@NotNull String str, @NotNull zzqt zzqtVar, @NotNull zzdc zzdcVar, @NotNull a aVar) {
        return h0.b(new zzdp(this, str, zzqtVar, zzdcVar, null), aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zzb(@NotNull zzpq zzpqVar, @NotNull zzdc zzdcVar) {
        String str;
        zzdf zzdfVar;
        InputStreamReader inputStreamReader;
        try {
            String zzJ = zzpqVar.zzJ();
            String zzK = zzpqVar.zzK();
            boolean zzd = this.zza.zzd(zzK);
            zzdf zzdfVar2 = zzd;
            if (zzd == 1) {
                zzdf zzf = zzdcVar.zzf(25);
                try {
                    str = this.zza.zza(zzK);
                } catch (Exception unused) {
                    zzf.zzb(new zzbj(zzbh.zzk, zzbg.zzR, null));
                }
                if (str != null) {
                    zzf.zza();
                    zzdfVar = zzf;
                    if (str == null) {
                        try {
                            this.zza.zzb();
                            zzdf zzf2 = zzdcVar.zzf(23);
                            try {
                                try {
                                    URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(zzJ).openConnection());
                                    Intrinsics.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                                    httpURLConnection.setRequestMethod("GET");
                                    httpURLConnection.setDoInput(true);
                                    httpURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
                                    httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                                    httpURLConnection.connect();
                                    if (httpURLConnection.getResponseCode() == 200) {
                                        try {
                                            if (Intrinsics.a("gzip", httpURLConnection.getContentEncoding())) {
                                                inputStreamReader = new InputStreamReader(new GZIPInputStream(httpURLConnection.getInputStream()));
                                            } else {
                                                inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                            }
                                            str = j.b(inputStreamReader);
                                            zzf2.zza();
                                            zzdf zzf3 = zzdcVar.zzf(24);
                                            try {
                                                this.zza.zzc(zzK, str);
                                                zzf3.zza();
                                            } catch (Exception unused2) {
                                                zzf3.zzb(new zzbj(zzbh.zzk, zzbg.zzT, null));
                                            }
                                        } catch (Exception unused3) {
                                            throw new zzbj(zzbh.zzc, zzbg.zzP, null);
                                        }
                                    } else {
                                        throw new zzbj(zzbh.zzc, new zzbg(httpURLConnection.getResponseCode()), null);
                                    }
                                } catch (Exception unused4) {
                                    throw new zzbj(zzbh.zzc, zzbg.zzO, null);
                                }
                            } catch (Exception unused5) {
                                throw new zzbj(zzbh.zzb, zzbg.zzN, null);
                            }
                        } catch (zzbj e10) {
                            zzdfVar.zzb(e10);
                            throw e10;
                        }
                    }
                    return n.n(zzpqVar.zzk(), "JAVASCRIPT_TAG", str);
                }
                zzf.zzb(new zzbj(zzbh.zzk, zzbg.zzS, null));
                zzdfVar2 = zzf;
            }
            str = null;
            zzdfVar = zzdfVar2;
            if (str == null) {
            }
            return n.n(zzpqVar.zzk(), "JAVASCRIPT_TAG", str);
        } catch (Exception e11) {
            if (e11 instanceof zzbj) {
                throw e11;
            }
            throw new zzbj(zzbh.zzb, zzbg.zzL, null);
        }
    }
}
