package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import ms.y;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.m2;
import ws.t;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzao extends j implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzap zzc;
    final /* synthetic */ zzdf zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzao(zzap zzapVar, zzdf zzdfVar, a aVar) {
        super(2, aVar);
        this.zzc = zzapVar;
        this.zzd = zzdfVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzao(this.zzc, this.zzd, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzao) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Exception e10;
        Throwable th2;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (this.zzb != 0) {
            obj2 = this.zza;
            try {
                i.b(obj);
            } catch (Exception e11) {
                e10 = e11;
                t zzf = this.zzc.zzf();
                th2 = (Throwable) ((y) obj2).f23716a;
                if (th2 == null) {
                }
                zzf.h0(th2);
                this.zzc.zze = zzat.zza;
                this.zzd.zzb(new zzbj(zzbh.zzb, zzbg.zza, e10.getMessage()));
                return Unit.f21786a;
            }
        } else {
            i.b(obj);
            y yVar = new y();
            try {
                zzan zzanVar = new zzan(this.zzc, this.zzd, yVar, null);
                this.zza = yVar;
                this.zzb = 1;
                if (m2.a(60000L, zzanVar, this) == aVar) {
                    return aVar;
                }
            } catch (Exception e12) {
                obj2 = yVar;
                e10 = e12;
                t zzf2 = this.zzc.zzf();
                th2 = (Throwable) ((y) obj2).f23716a;
                if (th2 == null) {
                    th2 = e10;
                }
                zzf2.h0(th2);
                this.zzc.zze = zzat.zza;
                this.zzd.zzb(new zzbj(zzbh.zzb, zzbg.zza, e10.getMessage()));
                return Unit.f21786a;
            }
        }
        return Unit.f21786a;
    }
}
