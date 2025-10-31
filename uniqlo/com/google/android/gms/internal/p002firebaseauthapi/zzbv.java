package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.activity.b;
import com.google.android.gms.internal.p002firebaseauthapi.zzwa;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzbv {
    private final List<zzby> zza = new ArrayList();
    private zzng zzb = zzng.zza;
    private boolean zzc = false;

    public final void zzb() {
        Iterator<zzby> it = this.zza.iterator();
        while (it.hasNext()) {
            it.next().zza = false;
        }
    }

    public final zzbv zza(zzby zzbyVar) {
        zzbv zzbvVar;
        boolean z10;
        zzbvVar = zzbyVar.zze;
        if (zzbvVar == null) {
            z10 = zzbyVar.zza;
            if (z10) {
                zzb();
            }
            zzbyVar.zze = this;
            this.zza.add(zzbyVar);
            return this;
        }
        throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
    }

    public final zzbt zza() {
        zzbr zzbrVar;
        zzbx zzbxVar;
        zzbx zzbxVar2;
        zzbx zzbxVar3;
        zzbx zzbxVar4;
        int zza;
        zzch zzchVar;
        zzch zzchVar2;
        zzbr zzbrVar2;
        boolean z10;
        zzbr zzbrVar3;
        zzwa.zzb zzb;
        boolean z11;
        zzbr zzbrVar4;
        zzbx zzbxVar5;
        zzbx zzbxVar6;
        zzbx zzbxVar7;
        zzbx zzbxVar8;
        if (!this.zzc) {
            this.zzc = true;
            zzwa.zza zzc = zzwa.zzc();
            ArrayList arrayList = new ArrayList(this.zza.size());
            List<zzby> list = this.zza;
            for (int i10 = 0; i10 < list.size() - 1; i10++) {
                zzbxVar5 = list.get(i10).zzd;
                zzbxVar6 = zzbx.zza;
                if (zzbxVar5 == zzbxVar6) {
                    zzbxVar7 = list.get(i10 + 1).zzd;
                    zzbxVar8 = zzbx.zza;
                    if (zzbxVar7 != zzbxVar8) {
                        throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                    }
                }
            }
            HashSet hashSet = new HashSet();
            Integer num = null;
            for (zzby zzbyVar : this.zza) {
                zzbrVar = zzbyVar.zzb;
                if (zzbrVar != null) {
                    zzbxVar = zzbyVar.zzd;
                    if (zzbxVar != null) {
                        zzbxVar2 = zzbyVar.zzd;
                        zzbxVar3 = zzbx.zza;
                        if (zzbxVar2 == zzbxVar3) {
                            zza = 0;
                            while (true) {
                                if (zza != 0 && !hashSet.contains(Integer.valueOf(zza))) {
                                    break;
                                }
                                zza = zzpr.zza();
                            }
                        } else {
                            zzbxVar4 = zzbyVar.zzd;
                            zza = zzbx.zza(zzbxVar4);
                        }
                        if (!hashSet.contains(Integer.valueOf(zza))) {
                            hashSet.add(Integer.valueOf(zza));
                            zzchVar = zzbyVar.zzc;
                            Integer valueOf = zzchVar.zza() ? Integer.valueOf(zza) : null;
                            zznv zza2 = zznv.zza();
                            zzchVar2 = zzbyVar.zzc;
                            zzbp zza3 = zza2.zza(zzchVar2, valueOf);
                            zzbrVar2 = zzbyVar.zzb;
                            z10 = zzbyVar.zza;
                            zzca zzcaVar = new zzca(zza3, zzbrVar2, zza, z10);
                            zzbrVar3 = zzbyVar.zzb;
                            zzb = zzbt.zzb(zza3, zzbrVar3, zza);
                            zzc.zza(zzb);
                            z11 = zzbyVar.zza;
                            if (z11) {
                                if (num == null) {
                                    num = Integer.valueOf(zza);
                                    zzbrVar4 = zzbyVar.zzb;
                                    if (zzbrVar4 != zzbr.zza) {
                                        throw new GeneralSecurityException("Primary key is not enabled");
                                    }
                                } else {
                                    throw new GeneralSecurityException("Two primaries were set");
                                }
                            }
                            arrayList.add(zzcaVar);
                        } else {
                            throw new GeneralSecurityException(b.c("Id ", zza, " is used twice in the keyset"));
                        }
                    } else {
                        throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                    }
                } else {
                    throw new GeneralSecurityException("Key Status not set.");
                }
            }
            if (num != null) {
                zzc.zza(num.intValue());
                zzwa zzwaVar = (zzwa) ((zzajy) zzc.zze());
                zzbt.zzd(zzwaVar);
                return new zzbt(zzwaVar, arrayList, this.zzb);
            }
            throw new GeneralSecurityException("No primary was set");
        }
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }
}
