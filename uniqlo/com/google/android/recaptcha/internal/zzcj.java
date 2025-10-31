package com.google.android.recaptcha.internal;

import android.app.Application;
import android.os.Build;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzcj extends j implements Function2 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzdc zzd;
    final /* synthetic */ zzbl zze;
    final /* synthetic */ zzdq zzf;
    final /* synthetic */ zzbv zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcj(Application application, String str, zzdc zzdcVar, zzbl zzblVar, zzdq zzdqVar, zzbv zzbvVar, a aVar) {
        super(2, aVar);
        this.zzb = application;
        this.zzc = str;
        this.zzd = zzdcVar;
        this.zze = zzblVar;
        this.zzf = zzdqVar;
        this.zzg = zzbvVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzcj(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 == 0) {
            Application application = this.zzb;
            int i11 = zzbz.zza;
            String str = this.zzc;
            zzdc zzdcVar = this.zzd;
            zzbl zzblVar = this.zze;
            int zza = zzbz.zza(application);
            String packageName = application.getPackageName();
            String zzd = zzdcVar.zzd();
            int i12 = Build.VERSION.SDK_INT;
            String zza2 = zzblVar.zza();
            zzqs zzf = zzqt.zzf();
            zzf.zzs(str);
            zzf.zzp(packageName);
            zzf.zzt(zza);
            zzf.zzq("18.5.1");
            zzf.zzr(zzd);
            zzf.zze(String.valueOf(i12));
            zzf.zzd(zza2);
            zzqt zzqtVar = (zzqt) zzf.zzj();
            zzdq zzdqVar = this.zzf;
            zzbv zzbvVar = this.zzg;
            zzdc zzdcVar2 = this.zzd;
            String zzb = zzbvVar.zzb();
            this.zza = 1;
            obj = zzdqVar.zza(zzb, zzqtVar, zzdcVar2, this);
            if (obj == aVar) {
                return aVar;
            }
        }
        return obj;
    }
}
