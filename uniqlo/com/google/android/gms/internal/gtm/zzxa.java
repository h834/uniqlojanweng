package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzxa extends zzxk {
    public zzxa(int i10) {
        super(i10, null);
    }

    @Override // com.google.android.gms.internal.gtm.zzxk
    public final void zza() {
        if (!zzj()) {
            for (int i10 = 0; i10 < zzb(); i10++) {
                ((zzun) zzg(i10).getKey()).zzg();
            }
            Iterator it = zzc().iterator();
            while (it.hasNext()) {
                ((zzun) ((Map.Entry) it.next()).getKey()).zzg();
            }
        }
        super.zza();
    }
}
