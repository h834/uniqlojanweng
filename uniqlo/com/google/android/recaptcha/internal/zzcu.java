package com.google.android.recaptcha.internal;

import com.facebook.stetho.server.http.HttpHeaders;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import cs.a;
import es.j;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzcu extends j implements Function2 {
    final /* synthetic */ zzdc zza;
    final /* synthetic */ zzcx zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ zzpw zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcu(zzdc zzdcVar, zzcx zzcxVar, RecaptchaAction recaptchaAction, zzpw zzpwVar, a aVar) {
        super(2, aVar);
        this.zza = zzdcVar;
        this.zzb = zzcxVar;
        this.zzc = recaptchaAction;
        this.zzd = zzpwVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzcu(this.zza, this.zzb, this.zzc, this.zzd, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcu) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzpq zzpqVar;
        zzpq zzpqVar2;
        zzbj zzbjVar;
        zzbv zzbvVar;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        i.b(obj);
        zzdf zzf = this.zza.zzf(28);
        zzqc zzf2 = zzqd.zzf();
        zzcx zzcxVar = this.zzb;
        zzf2.zzu(zzcxVar.zze());
        zzf2.zzd(this.zzc.getAction());
        zzpqVar = zzcxVar.zzf;
        zzf2.zzp(zzpqVar.zzL());
        zzpqVar2 = zzcxVar.zzf;
        zzf2.zzq(zzpqVar2.zzK());
        zzpw zzpwVar = this.zzd;
        zzf2.zzs(zzpwVar.zzJ());
        zzf2.zze(zzpwVar.zzj());
        zzf2.zzr(zzpwVar.zzK());
        zzf2.zzt(zzpwVar);
        zzqd zzqdVar = (zzqd) zzf2.zzj();
        try {
            zzbvVar = this.zzb.zze;
            try {
                int i10 = zzdt.zza;
                if (zzdt.zzb(zzbvVar.zzd())) {
                    URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(zzbvVar.zzd()).openConnection());
                    Intrinsics.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-protobuffer");
                    httpURLConnection.connect();
                    httpURLConnection.getOutputStream().write(zzqdVar.zzd());
                    if (httpURLConnection.getResponseCode() == 200) {
                        try {
                            zzqf zzi = zzqf.zzi(httpURLConnection.getInputStream());
                            zzf.zza();
                            return zzi;
                        } catch (Exception unused) {
                            throw new zzbj(zzbh.zzb, zzbg.zzG, null);
                        }
                    }
                    throw zzdr.zzb(httpURLConnection.getResponseCode());
                }
                throw new zzbj(zzbh.zzc, zzbg.zzQ, null);
            } catch (Exception e10) {
                if (e10 instanceof zzbj) {
                    throw ((zzbj) e10);
                }
                throw new zzbj(zzbh.zzc, zzbg.zzF, null);
            }
        } catch (Exception e11) {
            if (e11 instanceof zzbj) {
                zzbjVar = (zzbj) e11;
            } else {
                zzbjVar = new zzbj(zzbh.zzb, zzbg.zzZ, null);
            }
            zzf.zzb(zzbjVar);
            throw zzbjVar;
        }
    }
}
