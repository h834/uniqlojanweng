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
import ws.o1;
import yr.h;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzu extends j implements Function2 {
    int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzx zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(String str, zzx zzxVar, a aVar) {
        super(2, aVar);
        this.zzb = str;
        this.zzc = zzxVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        zzu zzuVar = new zzu(this.zzb, this.zzc, aVar);
        zzuVar.zzd = obj;
        return zzuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzu) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzpw zzt;
        List list;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 == 0) {
            g0 g0Var = (g0) this.zzd;
            String str = this.zzb;
            zzqm zzf = zzqn.zzf();
            zzf.zze(str);
            zzx zzxVar = this.zzc;
            zzxVar.zzr().put(this.zzb, zzf);
            ArrayList arrayList = new ArrayList();
            list = this.zzc.zzb;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzaa) obj2).zzf()) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(h.c(g0Var, null, new zzt(this.zzc, this.zzb, (zzaa) it.next(), zzf, null), 3));
            }
            o1[] o1VarArr = (o1[]) arrayList.toArray(new o1[0]);
            o1[] o1VarArr2 = (o1[]) Arrays.copyOf(o1VarArr, o1VarArr.length);
            this.zza = 1;
            if (d.c(o1VarArr2, this) == aVar) {
                return aVar;
            }
        }
        h.a aVar2 = yr.h.f37737b;
        zzt = this.zzc.zzt(this.zzb);
        return new yr.h(zzt);
    }
}
