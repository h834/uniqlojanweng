package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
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
public final class zzk extends j implements Function2 {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzpq zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzl zzlVar, long j10, zzpq zzpqVar, a aVar) {
        super(2, aVar);
        this.zzb = zzlVar;
        this.zzc = j10;
        this.zzd = zzpqVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, aVar);
        zzkVar.zze = obj;
        return zzkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzdf zzdfVar;
        Object obj2;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (this.zza != 0) {
            zzdfVar = (zzdf) this.zze;
            i.b(obj);
        } else {
            i.b(obj);
            g0 g0Var = (g0) this.zze;
            zzl zzlVar = this.zzb;
            zzdc zza = zzlVar.zza();
            zza.zzc(zzlVar.zza().zzd());
            zzdf zzf = zza.zzf(30);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(h.a(g0Var, new zzj((zze) it.next(), this.zzc, this.zzd, null)));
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
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((yr.h) it2.next()).f37738a instanceof h.b)) {
                    zzdfVar.zza();
                    obj2 = Unit.f21786a;
                    break;
                }
            }
        }
        zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zzY, null);
        zzdfVar.zzb(zzbjVar);
        h.a aVar2 = yr.h.f37737b;
        obj2 = i.a(zzbjVar);
        return new yr.h(obj2);
    }
}
