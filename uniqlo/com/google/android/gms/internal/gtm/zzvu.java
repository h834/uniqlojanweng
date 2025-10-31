package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzvu extends zzvy {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public /* synthetic */ zzvu(zzvt zzvtVar) {
        super(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> zzf(Object obj, long j10, int i10) {
        zzvr zzvrVar;
        List<L> arrayList;
        List<L> list = (List) zzxy.zzf(obj, j10);
        if (list.isEmpty()) {
            if (list instanceof zzvs) {
                arrayList = new zzvr(i10);
            } else if ((list instanceof zzws) && (list instanceof zzvh)) {
                arrayList = ((zzvh) list).zzd(i10);
            } else {
                arrayList = new ArrayList<>(i10);
            }
            zzxy.zzs(obj, j10, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList2 = new ArrayList(list.size() + i10);
            arrayList2.addAll(list);
            zzxy.zzs(obj, j10, arrayList2);
            zzvrVar = arrayList2;
        } else if (list instanceof zzxt) {
            zzvr zzvrVar2 = new zzvr(list.size() + i10);
            zzvrVar2.addAll(zzvrVar2.size(), (zzxt) list);
            zzxy.zzs(obj, j10, zzvrVar2);
            zzvrVar = zzvrVar2;
        } else {
            if ((list instanceof zzws) && (list instanceof zzvh)) {
                zzvh zzvhVar = (zzvh) list;
                if (!zzvhVar.zzc()) {
                    zzvh zzd = zzvhVar.zzd(list.size() + i10);
                    zzxy.zzs(obj, j10, zzd);
                    return zzd;
                }
                return list;
            }
            return list;
        }
        return zzvrVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    public final <L> List<L> zza(Object obj, long j10) {
        return zzf(obj, j10, 10);
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    public final void zzb(Object obj, long j10) {
        Object unmodifiableList;
        List list = (List) zzxy.zzf(obj, j10);
        if (list instanceof zzvs) {
            unmodifiableList = ((zzvs) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzws) && (list instanceof zzvh)) {
                zzvh zzvhVar = (zzvh) list;
                if (zzvhVar.zzc()) {
                    zzvhVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        zzxy.zzs(obj, j10, unmodifiableList);
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    public final <E> void zzc(Object obj, Object obj2, long j10) {
        List list = (List) zzxy.zzf(obj2, j10);
        List zzf = zzf(obj, j10, list.size());
        int size = zzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            zzf.addAll(list);
        }
        if (size > 0) {
            list = zzf;
        }
        zzxy.zzs(obj, j10, list);
    }

    private zzvu() {
        super(null);
    }
}
