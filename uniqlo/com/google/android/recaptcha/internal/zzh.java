package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.d;
import ws.g0;
import ws.h;
import ws.n0;
import yr.h;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzh extends j implements Function2 {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzl zzlVar, String str, long j10, a aVar) {
        super(2, aVar);
        this.zzb = zzlVar;
        this.zzc = str;
        this.zzd = j10;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        zzh zzhVar = new zzh(this.zzb, this.zzc, this.zzd, aVar);
        zzhVar.zze = obj;
        return zzhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzh) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzdf zzdfVar;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (this.zza != 0) {
            zzdfVar = (zzdf) this.zze;
            i.b(obj);
        } else {
            i.b(obj);
            g0 g0Var = (g0) this.zze;
            zzl zzlVar = this.zzb;
            String str = this.zzc;
            zzdc zza = zzlVar.zza();
            zza.zzc(str);
            zzdf zzf = zza.zzf(31);
            ArrayList arrayList = new ArrayList();
            for (zze zzeVar : this.zzb.zzd()) {
                if (zzeVar.zzl()) {
                    arrayList.add(h.a(g0Var, new zzg(zzeVar, this.zzc, this.zzd, null)));
                }
            }
            n0[] n0VarArr = (n0[]) arrayList.toArray(new n0[0]);
            n0[] n0VarArr2 = (n0[]) Arrays.copyOf(n0VarArr, n0VarArr.length);
            this.zze = zzf;
            this.zza = 1;
            obj = d.a(n0VarArr2, this);
            if (obj != aVar) {
                zzdfVar = zzf;
            } else {
                return aVar;
            }
        }
        String str2 = this.zzc;
        zzpv zzf2 = zzpw.zzf();
        zzf2.zzd(str2);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((yr.h) it.next()).f37738a;
            if (!(obj2 instanceof h.b)) {
                zzf2.zzg((zzpw) obj2);
            }
        }
        zzpw zzpwVar = (zzpw) zzf2.zzj();
        zzdfVar.zza();
        return zzpwVar;
    }
}
