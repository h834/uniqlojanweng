package com.google.android.recaptcha.internal;

import com.facebook.stetho.common.Utf8Charset;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import cs.a;
import es.j;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdp extends j implements Function2 {
    final /* synthetic */ zzdq zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzqt zzc;
    final /* synthetic */ zzdc zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdp(zzdq zzdqVar, String str, zzqt zzqtVar, zzdc zzdcVar, a aVar) {
        super(2, aVar);
        this.zza = zzdqVar;
        this.zzb = str;
        this.zzc = zzqtVar;
        this.zzd = zzdcVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzdp(this.zza, this.zzb, this.zzc, this.zzd, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdp) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        i.b(obj);
        zzdf zzf = this.zzd.zzf(22);
        zzqt zzqtVar = this.zzc;
        String str2 = this.zzb;
        try {
            if (zzdt.zzb(str2)) {
                try {
                    URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str2).openConnection());
                    Intrinsics.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
                    String encode = URLEncoder.encode(zzqtVar.zzL(), Utf8Charset.NAME);
                    String encode2 = URLEncoder.encode(zzqtVar.zzk(), Utf8Charset.NAME);
                    int zzS = zzqtVar.zzS();
                    if (zzS != 2) {
                        if (zzS != 3) {
                            if (zzS != 4) {
                                if (zzS != 5) {
                                    str = "UNRECOGNIZED";
                                } else {
                                    str = "IOS";
                                }
                            } else {
                                str = "ANDROID_OFFPLAY";
                            }
                        } else {
                            str = "ANDROID_ONPLAY";
                        }
                    } else {
                        str = "UNSPECIFIED";
                    }
                    try {
                        byte[] bytes = ("k=" + encode + "&pk=" + encode2 + "&mst=" + URLEncoder.encode(str, Utf8Charset.NAME) + "&msv=" + URLEncoder.encode(zzqtVar.zzJ(), Utf8Charset.NAME) + "&msi=" + URLEncoder.encode(zzqtVar.zzK(), Utf8Charset.NAME) + "&mov=" + zzqtVar.zzj() + "&mkc=" + zzqtVar.zzi()).getBytes(Charset.forName(Utf8Charset.NAME));
                        try {
                            zzdr.zza(httpURLConnection);
                            try {
                                zzdr.zzd(httpURLConnection).write(bytes);
                                if (httpURLConnection.getResponseCode() == 200) {
                                    try {
                                        zzpq zzi = zzpq.zzi(zzdr.zzc(httpURLConnection));
                                        httpURLConnection.disconnect();
                                        zzf.zza();
                                        return zzi;
                                    } catch (Exception unused) {
                                        throw new zzbj(zzbh.zzb, zzbg.zzG, null);
                                    }
                                }
                                try {
                                    int responseCode = httpURLConnection.getResponseCode();
                                    byte[] b9 = js.a.b(httpURLConnection.getErrorStream());
                                    if (responseCode == 400) {
                                        zzrb zzg = zzrb.zzg(b9);
                                        int i10 = zzbj.zza;
                                        throw zzbi.zza(zzg.zzi());
                                    }
                                    throw zzdr.zzb(responseCode);
                                } catch (Exception unused2) {
                                    throw new zzbj(zzbh.zzc, zzbg.zzai, null);
                                }
                            } catch (IOException e10) {
                                throw new zzbj(zzbh.zzc, zzbg.zzah, e10.getMessage());
                            } catch (Exception e11) {
                                throw new zzbj(zzbh.zzc, zzbg.zzam, e11.getMessage());
                            }
                        } catch (Exception e12) {
                            if (e12 instanceof zzbj) {
                                throw ((zzbj) e12);
                            }
                            throw new zzbj(zzbh.zzc, zzbg.zzF, e12.getMessage());
                        }
                    } catch (Throwable th2) {
                        httpURLConnection.disconnect();
                        throw th2;
                    }
                } catch (Exception e13) {
                    throw new zzbj(zzbh.zzc, zzbg.zzaj, e13.getMessage());
                }
            }
            throw new zzbj(zzbh.zzc, zzbg.zzQ, null);
        } catch (zzbj e14) {
            zzf.zzb(e14);
            throw e14;
        } catch (Exception e15) {
            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zza, e15.getMessage());
            zzf.zzb(zzbjVar);
            throw zzbjVar;
        }
    }
}
