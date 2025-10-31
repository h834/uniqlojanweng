package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzel {

    @NotNull
    private final Map zza = new LinkedHashMap();

    @NotNull
    private final Set zzb = new LinkedHashSet();

    private final List zzh(List list) {
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zza((zzrr) it.next()));
        }
        return arrayList;
    }

    public final Object zza(@NotNull zzrr zzrrVar) {
        int zzQ = zzrrVar.zzQ();
        int i10 = zzQ - 1;
        if (zzQ != 0) {
            switch (i10) {
                case 0:
                    return this.zza.get(Integer.valueOf(zzrrVar.zzi()));
                case 1:
                    return Boolean.valueOf(zzrrVar.zzO());
                case 2:
                    byte[] zzl = zzrrVar.zzK().zzl();
                    if (zzl.length == 1) {
                        return Byte.valueOf(zzl[0]);
                    }
                    throw new zzby(4, 6, null);
                case 3:
                    String zzM = zzrrVar.zzM();
                    if (zzM.length() == 1) {
                        return Character.valueOf(zzM.charAt(0));
                    }
                    throw new zzby(4, 6, null);
                case 4:
                    int zzj = zzrrVar.zzj();
                    if (zzj >= -32768 && zzj <= 32767) {
                        return Short.valueOf((short) zzj);
                    }
                    throw new zzby(4, 6, null);
                case 5:
                    return Integer.valueOf(zzrrVar.zzk());
                case 6:
                case 8:
                    throw new zzby(4, 6, null);
                case 7:
                    return Long.valueOf(zzrrVar.zzJ());
                case 9:
                    return Float.valueOf(zzrrVar.zzg());
                case 10:
                    return Double.valueOf(zzrrVar.zzf());
                case 11:
                    return zzrrVar.zzN();
                case 12:
                    return null;
                default:
                    throw new zzby(4, 5, null);
            }
        }
        throw null;
    }

    public final Object zzb(int i10) {
        return this.zza.remove(Integer.valueOf(i10));
    }

    public final void zzc() {
        this.zza.clear();
    }

    public final void zzd(int i10, Object obj) {
        zze(173, obj);
        this.zzb.add(173);
    }

    public final void zze(int i10, Object obj) {
        this.zza.put(Integer.valueOf(i10), obj);
    }

    @NotNull
    public final Class[] zzf(@NotNull List list) {
        List zzh = zzh(list);
        ArrayList arrayList = new ArrayList(q.i(zzh));
        Iterator it = zzh.iterator();
        while (it.hasNext()) {
            arrayList.add(zzej.zza(it.next()));
        }
        return (Class[]) arrayList.toArray(new Class[0]);
    }

    @NotNull
    public final Object[] zzg(@NotNull List list) {
        return zzh(list).toArray(new Object[0]);
    }
}
