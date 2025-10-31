package com.google.android.recaptcha.internal;

import android.content.Context;
import ds.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import org.jetbrains.annotations.NotNull;
import us.f;
import ws.g0;
import ws.h;
import zr.a0;
import zr.o0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdk implements zzdg {
    private static Timer zza;

    @NotNull
    private final Context zzb;

    @NotNull
    private final zzdl zzc;

    @NotNull
    private final g0 zzd;
    private final zzda zze;

    public zzdk(@NotNull Context context, @NotNull zzdl zzdlVar, @NotNull g0 g0Var) {
        zzda zzdaVar;
        this.zzb = context;
        this.zzc = zzdlVar;
        this.zzd = g0Var;
        zzda zzdaVar2 = null;
        try {
            zzdaVar = zzda.zzd;
            zzdaVar = zzdaVar == null ? new zzda(context, null) : zzdaVar;
            zzda.zzd = zzdaVar;
            zzdaVar2 = zzdaVar;
        } catch (Exception unused) {
        }
        this.zze = zzdaVar2;
        zzh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() {
        ArrayList<List> arrayList;
        Iterator it;
        zzda zzdaVar;
        zzre zzk;
        int zzL;
        int i10;
        int i11;
        boolean z10;
        zzda zzdaVar2 = this.zze;
        if (zzdaVar2 != null) {
            List zzd = zzdaVar2.zzd();
            Intrinsics.checkNotNullParameter(zzd, "<this>");
            t.h(20, 20);
            if ((zzd instanceof RandomAccess) && (zzd instanceof List)) {
                List list = zzd;
                int size = list.size();
                int i12 = size / 20;
                if (size % 20 == 0) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
                arrayList = new ArrayList(i12 + i11);
                int i13 = 0;
                while (true) {
                    if (i13 >= 0 && i13 < size) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        break;
                    }
                    int i14 = size - i13;
                    if (20 <= i14) {
                        i14 = 20;
                    }
                    ArrayList arrayList2 = new ArrayList(i14);
                    for (int i15 = 0; i15 < i14; i15++) {
                        arrayList2.add(list.get(i15 + i13));
                    }
                    arrayList.add(arrayList2);
                    i13 += 20;
                }
            } else {
                arrayList = new ArrayList();
                Iterator iterator = zzd.iterator();
                Intrinsics.checkNotNullParameter(iterator, "iterator");
                if (!iterator.hasNext()) {
                    it = a0.f39225a;
                } else {
                    o0 block = new o0(20, 20, iterator, false, true, null);
                    Intrinsics.checkNotNullParameter(block, "block");
                    f fVar = new f();
                    fVar.f32806c = b.b(block, fVar, fVar);
                    it = fVar;
                }
                while (it.hasNext()) {
                    arrayList.add((List) it.next());
                }
            }
            for (List<zzdb> list2 : arrayList) {
                zzor zzi = zzos.zzi();
                ArrayList arrayList3 = new ArrayList();
                for (zzdb zzdbVar : list2) {
                    try {
                        zzk = zzre.zzk(zzhz.zzg().zzj(zzdbVar.zzc()));
                        zzL = zzk.zzL();
                        i10 = zzL - 1;
                    } catch (Exception unused) {
                        zzda zzdaVar3 = this.zze;
                        if (zzdaVar3 != null) {
                            zzdaVar3.zzf(zzdbVar);
                        }
                    }
                    if (zzL != 0) {
                        if (i10 != 0) {
                            if (i10 == 1) {
                                zzi.zzq(zzk.zzg());
                            }
                        } else {
                            zzi.zzp(zzk.zzf());
                        }
                        arrayList3.add(zzdbVar);
                    } else {
                        throw null;
                    }
                }
                if (zzi.zze() + zzi.zzd() != 0) {
                    if (this.zzc.zza(((zzos) zzi.zzj()).zzd()) && (zzdaVar = this.zze) != null) {
                        zzdaVar.zza(arrayList3);
                    }
                }
            }
        }
    }

    private final void zzh() {
        if (zza == null) {
            Timer timer = new Timer();
            zza = timer;
            timer.schedule(new zzdh(this), 120000L, 120000L);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzdg
    public final void zza(@NotNull zzre zzreVar) {
        h.c(this.zzd, null, new zzdj(this, zzreVar, null), 3);
        zzh();
    }
}
