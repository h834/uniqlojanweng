package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h0;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdy extends j implements Function2 {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zzek zzb;
    final /* synthetic */ zzea zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Exception exc, zzek zzekVar, zzea zzeaVar, a aVar) {
        super(2, aVar);
        this.zza = exc;
        this.zzb = zzekVar;
        this.zzc = zzeaVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        zzdy zzdyVar = new zzdy(this.zza, this.zzb, this.zzc, aVar);
        zzdyVar.zzd = obj;
        return zzdyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzrh zzrhVar;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        i.b(obj);
        g0 g0Var = (g0) this.zzd;
        Exception exc = this.zza;
        if (exc instanceof zzby) {
            zzrhVar = ((zzby) exc).zza();
            zzrhVar.zzd(this.zzb.zza());
        } else {
            zzek zzekVar = this.zzb;
            zzrh zzf = zzri.zzf();
            zzf.zzd(zzekVar.zza());
            zzf.zzq(2);
            zzf.zzp(2);
            zzrhVar = zzf;
        }
        zzri zzriVar = (zzri) zzrhVar.zzj();
        zzriVar.zzJ();
        zzriVar.zzk();
        z.a(this.zza.getClass()).b();
        this.zza.getMessage();
        zzek zzekVar2 = this.zzb;
        zzbt zzb = zzekVar2.zzb();
        zzbt zzbtVar = zzekVar2.zza;
        if (zzbtVar == null) {
            zzbtVar = null;
        }
        zzoy zza = zzdn.zza(zzb, zzbtVar);
        String zzd = this.zzb.zzd();
        if (zzd.length() == 0) {
            zzd = "recaptcha.m.Main.rge";
        }
        if (h0.c(g0Var)) {
            zzea zzeaVar = this.zzc;
            zzhz zzh = zzhz.zzh();
            byte[] zzd2 = zzriVar.zzd();
            zzhz zzh2 = zzhz.zzh();
            byte[] zzd3 = zza.zzd();
            zzeaVar.zzb.zzd().zzb(zzd, (String[]) Arrays.copyOf(new String[]{zzh.zzi(zzd2, 0, zzd2.length), zzh2.zzi(zzd3, 0, zzd3.length)}, 2));
        }
        return Unit.f21786a;
    }
}
