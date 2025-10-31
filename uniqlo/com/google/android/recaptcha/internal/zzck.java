package com.google.android.recaptcha.internal;

import android.app.Application;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.m2;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzck extends j implements Function2 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ Application zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzdc zze;
    final /* synthetic */ zzbl zzf;
    final /* synthetic */ zzdq zzg;
    final /* synthetic */ zzbv zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzck(long j10, Application application, String str, zzdc zzdcVar, zzbl zzblVar, zzdq zzdqVar, zzbv zzbvVar, a aVar) {
        super(2, aVar);
        this.zzb = j10;
        this.zzc = application;
        this.zzd = str;
        this.zze = zzdcVar;
        this.zzf = zzblVar;
        this.zzg = zzdqVar;
        this.zzh = zzbvVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzck(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzbj zzbjVar;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        try {
            if (this.zza != 0) {
                i.b(obj);
            } else {
                i.b(obj);
                long j10 = this.zzb;
                zzcj zzcjVar = new zzcj(this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, null);
                this.zza = 1;
                obj = m2.a(j10, zzcjVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return (zzpq) obj;
        } catch (Exception e10) {
            zzco zzcoVar = zzco.zza;
            if (!(e10 instanceof TimeoutCancellationException)) {
                if (!(e10 instanceof zzbj)) {
                    zzbjVar = new zzbj(zzbh.zzb, zzbg.zza, e10.getMessage());
                } else {
                    throw ((zzbj) e10);
                }
            } else {
                zzbjVar = new zzbj(zzbh.zzc, zzbg.zzb, e10.getMessage());
            }
            throw zzbjVar;
        }
    }
}
