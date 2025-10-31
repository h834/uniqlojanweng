package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzajj implements zzanf {
    private final zzajg zza;

    private zzajj(zzajg zzajgVar) {
        zzajg zzajgVar2 = (zzajg) zzakb.zza(zzajgVar, "output");
        this.zza = zzajgVar2;
        zzajgVar2.zze = this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzb(int i10, List<Double> list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof zzaji)) {
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += zzajg.zza(list.get(i13).doubleValue());
                }
                this.zza.zzn(i12);
                while (i11 < list.size()) {
                    this.zza.zzb(list.get(i11).doubleValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                this.zza.zzb(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        zzaji zzajiVar = (zzaji) list;
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < zzajiVar.size(); i15++) {
                i14 += zzajg.zza(zzajiVar.zzb(i15));
            }
            this.zza.zzn(i14);
            while (i11 < zzajiVar.size()) {
                this.zza.zzb(zzajiVar.zzb(i11));
                i11++;
            }
            return;
        }
        while (i11 < zzajiVar.size()) {
            this.zza.zzb(i10, zzajiVar.zzb(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzc(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof zzajz)) {
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += zzajg.zzc(list.get(i13).intValue());
                }
                this.zza.zzn(i12);
                while (i11 < list.size()) {
                    this.zza.zzl(list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                this.zza.zzi(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        zzajz zzajzVar = (zzajz) list;
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < zzajzVar.size(); i15++) {
                i14 += zzajg.zzc(zzajzVar.zzb(i15));
            }
            this.zza.zzn(i14);
            while (i11 < zzajzVar.size()) {
                this.zza.zzl(zzajzVar.zzb(i11));
                i11++;
            }
            return;
        }
        while (i11 < zzajzVar.size()) {
            this.zza.zzi(i10, zzajzVar.zzb(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzd(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof zzajz)) {
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += zzajg.zzd(list.get(i13).intValue());
                }
                this.zza.zzn(i12);
                while (i11 < list.size()) {
                    this.zza.zzk(list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                this.zza.zzh(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        zzajz zzajzVar = (zzajz) list;
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < zzajzVar.size(); i15++) {
                i14 += zzajg.zzd(zzajzVar.zzb(i15));
            }
            this.zza.zzn(i14);
            while (i11 < zzajzVar.size()) {
                this.zza.zzk(zzajzVar.zzb(i11));
                i11++;
            }
            return;
        }
        while (i11 < zzajzVar.size()) {
            this.zza.zzh(i10, zzajzVar.zzb(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zze(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof zzakr)) {
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += zzajg.zzc(list.get(i13).longValue());
                }
                this.zza.zzn(i12);
                while (i11 < list.size()) {
                    this.zza.zzh(list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                this.zza.zzf(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        zzakr zzakrVar = (zzakr) list;
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < zzakrVar.size(); i15++) {
                i14 += zzajg.zzc(zzakrVar.zzb(i15));
            }
            this.zza.zzn(i14);
            while (i11 < zzakrVar.size()) {
                this.zza.zzh(zzakrVar.zzb(i11));
                i11++;
            }
            return;
        }
        while (i11 < zzakrVar.size()) {
            this.zza.zzf(i10, zzakrVar.zzb(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzf(int i10, List<Float> list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof zzajx)) {
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += zzajg.zza(list.get(i13).floatValue());
                }
                this.zza.zzn(i12);
                while (i11 < list.size()) {
                    this.zza.zzb(list.get(i11).floatValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                this.zza.zzb(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        zzajx zzajxVar = (zzajx) list;
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < zzajxVar.size(); i15++) {
                i14 += zzajg.zza(zzajxVar.zzb(i15));
            }
            this.zza.zzn(i14);
            while (i11 < zzajxVar.size()) {
                this.zza.zzb(zzajxVar.zzb(i11));
                i11++;
            }
            return;
        }
        while (i11 < zzajxVar.size()) {
            this.zza.zzb(i10, zzajxVar.zzb(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzg(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzajzVar.size(); i13++) {
                    i12 += zzajg.zze(zzajzVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzajzVar.size()) {
                    this.zza.zzl(zzajzVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzajzVar.size()) {
                this.zza.zzi(i10, zzajzVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zze(list.get(i15).intValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzl(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzi(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzh(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzakrVar.size(); i13++) {
                    i12 += zzajg.zzd(zzakrVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzakrVar.size()) {
                    this.zza.zzj(zzakrVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzakrVar.size()) {
                this.zza.zzh(i10, zzakrVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zzd(list.get(i15).longValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzj(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzh(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzi(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzajzVar.size(); i13++) {
                    i12 += zzajg.zzg(zzajzVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzajzVar.size()) {
                    this.zza.zzk(zzajzVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzajzVar.size()) {
                this.zza.zzh(i10, zzajzVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zzg(list.get(i15).intValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzk(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzh(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzj(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzakrVar.size(); i13++) {
                    i12 += zzajg.zze(zzakrVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzakrVar.size()) {
                    this.zza.zzh(zzakrVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzakrVar.size()) {
                this.zza.zzf(i10, zzakrVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zze(list.get(i15).longValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzh(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzf(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzk(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzajzVar.size(); i13++) {
                    i12 += zzajg.zzh(zzajzVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzajzVar.size()) {
                    this.zza.zzm(zzajzVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzajzVar.size()) {
                this.zza.zzj(i10, zzajzVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zzh(list.get(i15).intValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzm(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzj(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzl(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzakrVar.size(); i13++) {
                    i12 += zzajg.zzf(zzakrVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzakrVar.size()) {
                    this.zza.zzi(zzakrVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzakrVar.size()) {
                this.zza.zzg(i10, zzakrVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zzf(list.get(i15).longValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzi(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzg(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzm(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzajzVar.size(); i13++) {
                    i12 += zzajg.zzj(zzajzVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzajzVar.size()) {
                    this.zza.zzn(zzajzVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzajzVar.size()) {
                this.zza.zzl(i10, zzajzVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zzj(list.get(i15).intValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzn(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzl(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzn(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzakrVar.size(); i13++) {
                    i12 += zzajg.zzg(zzakrVar.zzb(i13));
                }
                this.zza.zzn(i12);
                while (i11 < zzakrVar.size()) {
                    this.zza.zzj(zzakrVar.zzb(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzakrVar.size()) {
                this.zza.zzh(i10, zzakrVar.zzb(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzajg.zzg(list.get(i15).longValue());
            }
            this.zza.zzn(i14);
            while (i11 < list.size()) {
                this.zza.zzj(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzh(i10, list.get(i11).longValue());
            i11++;
        }
    }

    public static zzajj zza(zzajg zzajgVar) {
        zzajj zzajjVar = zzajgVar.zze;
        return zzajjVar != null ? zzajjVar : new zzajj(zzajgVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, boolean z10) {
        this.zza.zzb(i10, z10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, List<Boolean> list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof zzain)) {
            if (z10) {
                this.zza.zzk(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += zzajg.zza(list.get(i13).booleanValue());
                }
                this.zza.zzn(i12);
                while (i11 < list.size()) {
                    this.zza.zzb(list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                this.zza.zzb(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        zzain zzainVar = (zzain) list;
        if (z10) {
            this.zza.zzk(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < zzainVar.size(); i15++) {
                i14 += zzajg.zza(zzainVar.zzb(i15));
            }
            this.zza.zzn(i14);
            while (i11 < zzainVar.size()) {
                this.zza.zzb(zzainVar.zzb(i11));
                i11++;
            }
            return;
        }
        while (i11 < zzainVar.size()) {
            this.zza.zzb(i10, zzainVar.zzb(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzb(int i10, int i11) {
        this.zza.zzh(i10, i11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzd(int i10, int i11) {
        this.zza.zzh(i10, i11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zze(int i10, int i11) {
        this.zza.zzj(i10, i11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzf(int i10, int i11) {
        this.zza.zzl(i10, i11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzb(int i10, long j10) {
        this.zza.zzh(i10, j10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zze(int i10, long j10) {
        this.zza.zzh(i10, j10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzd(int i10, long j10) {
        this.zza.zzg(i10, j10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzb(int i10, Object obj, zzalv zzalvVar) {
        this.zza.zzc(i10, (zzalc) obj, zzalvVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, zzaip zzaipVar) {
        this.zza.zzc(i10, zzaipVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzb(int i10, List<?> list, zzalv zzalvVar) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzb(i10, list.get(i11), zzalvVar);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzc(int i10, int i11) {
        this.zza.zzi(i10, i11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, List<zzaip> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.zza.zzc(i10, list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzc(int i10, long j10) {
        this.zza.zzf(i10, j10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    @Deprecated
    public final void zzb(int i10) {
        this.zza.zzk(i10, 3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, double d5) {
        this.zza.zzb(i10, d5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zzb(int i10, List<String> list) {
        int i11 = 0;
        if (list instanceof zzakn) {
            zzakn zzaknVar = (zzakn) list;
            while (i11 < list.size()) {
                Object zza = zzaknVar.zza(i11);
                if (zza instanceof String) {
                    this.zza.zzb(i10, (String) zza);
                } else {
                    this.zza.zzc(i10, (zzaip) zza);
                }
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzb(i10, list.get(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    @Deprecated
    public final void zza(int i10) {
        this.zza.zzk(i10, 4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, int i11) {
        this.zza.zzi(i10, i11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, long j10) {
        this.zza.zzf(i10, j10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, float f10) {
        this.zza.zzb(i10, f10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, Object obj, zzalv zzalvVar) {
        zzajg zzajgVar = this.zza;
        zzajgVar.zzk(i10, 3);
        zzalvVar.zza((zzalv) obj, (zzanf) zzajgVar.zze);
        zzajgVar.zzk(i10, 4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, List<?> list, zzalv zzalvVar) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            zza(i10, list.get(i11), zzalvVar);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final <K, V> void zza(int i10, zzakx<K, V> zzakxVar, Map<K, V> map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zzk(i10, 2);
            this.zza.zzn(zzaku.zza(zzakxVar, entry.getKey(), entry.getValue()));
            zzaku.zza(this.zza, zzakxVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, Object obj) {
        if (obj instanceof zzaip) {
            this.zza.zzd(i10, (zzaip) obj);
        } else {
            this.zza.zzb(i10, (zzalc) obj);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanf
    public final void zza(int i10, String str) {
        this.zza.zzb(i10, str);
    }
}
