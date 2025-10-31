package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzce extends j implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Application zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzbv zzf;
    final /* synthetic */ zzbo zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzce(String str, Application application, long j10, zzbv zzbvVar, WebView webView, zzdq zzdqVar, zzbo zzboVar, a aVar) {
        super(2, aVar);
        this.zzc = str;
        this.zzd = application;
        this.zze = j10;
        this.zzf = zzbvVar;
        this.zzg = zzboVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        zzce zzceVar = new zzce(this.zzc, this.zzd, this.zze, this.zzf, null, null, this.zzg, aVar);
        zzceVar.zzb = obj;
        return zzceVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzce) create((zzdc) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 == 0) {
            zzdc zzdcVar = (zzdc) this.zzb;
            String str = this.zzc;
            zzco zzcoVar = zzco.zza;
            zzcx zza = zzco.zza(zzcoVar, str);
            if (zza != null) {
                return zza;
            }
            Application application = this.zzd;
            if (this.zze >= 5000) {
                if (j0.a.checkSelfPermission(application, "android.permission.INTERNET") == 0) {
                    Application application2 = this.zzd;
                    String str2 = this.zzc;
                    long j10 = this.zze;
                    zzbv zzbvVar = this.zzf;
                    zzbo zzboVar = this.zzg;
                    this.zza = 1;
                    obj = zzcoVar.zzm(application2, str2, j10, zzbvVar, null, null, zzboVar, zzdcVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    throw new zzbj(zzbh.zzc, zzbg.zzap, null);
                }
            } else {
                throw new zzbj(zzbh.zzj, zzbg.zzI, null);
            }
        }
        return obj;
    }
}
