package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzjh implements zzno {
    private final zzjg zza;

    private zzjh(zzjg zzjgVar) {
        byte[] bArr = zzla.zzb;
        this.zza = zzjgVar;
        zzjgVar.zza = this;
    }

    public static zzjh zza(zzjg zzjgVar) {
        zzjh zzjhVar = zzjgVar.zza;
        if (zzjhVar != null) {
            return zzjhVar;
        }
        return new zzjh(zzjgVar);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzA(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzlmVar.size(); i13++) {
                    zzlmVar.zze(i13);
                    i12 += 8;
                }
                this.zza.zzq(i12);
                while (i11 < zzlmVar.size()) {
                    this.zza.zzi(zzlmVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzlmVar.size()) {
                this.zza.zzh(i10, zzlmVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Long) list.get(i15)).longValue();
                i14 += 8;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzi(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzh(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzB(int i10, int i11) {
        this.zza.zzp(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzC(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzktVar.size(); i13++) {
                    int zze = zzktVar.zze(i13);
                    i12 += zzjg.zzx((zze >> 31) ^ (zze + zze));
                }
                this.zza.zzq(i12);
                while (i11 < zzktVar.size()) {
                    zzjg zzjgVar = this.zza;
                    int zze2 = zzktVar.zze(i11);
                    zzjgVar.zzq((zze2 >> 31) ^ (zze2 + zze2));
                    i11++;
                }
                return;
            }
            while (i11 < zzktVar.size()) {
                zzjg zzjgVar2 = this.zza;
                int zze3 = zzktVar.zze(i11);
                zzjgVar2.zzp(i10, (zze3 >> 31) ^ (zze3 + zze3));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                int intValue = ((Integer) list.get(i15)).intValue();
                i14 += zzjg.zzx((intValue >> 31) ^ (intValue + intValue));
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                zzjg zzjgVar3 = this.zza;
                int intValue2 = ((Integer) list.get(i11)).intValue();
                zzjgVar3.zzq((intValue2 >> 31) ^ (intValue2 + intValue2));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            zzjg zzjgVar4 = this.zza;
            int intValue3 = ((Integer) list.get(i11)).intValue();
            zzjgVar4.zzp(i10, (intValue3 >> 31) ^ (intValue3 + intValue3));
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzD(int i10, long j10) {
        this.zza.zzr(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzE(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzlmVar.size(); i13++) {
                    long zze = zzlmVar.zze(i13);
                    i12 += zzjg.zzy((zze >> 63) ^ (zze + zze));
                }
                this.zza.zzq(i12);
                while (i11 < zzlmVar.size()) {
                    zzjg zzjgVar = this.zza;
                    long zze2 = zzlmVar.zze(i11);
                    zzjgVar.zzs((zze2 >> 63) ^ (zze2 + zze2));
                    i11++;
                }
                return;
            }
            while (i11 < zzlmVar.size()) {
                zzjg zzjgVar2 = this.zza;
                long zze3 = zzlmVar.zze(i11);
                zzjgVar2.zzr(i10, (zze3 >> 63) ^ (zze3 + zze3));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                long longValue = ((Long) list.get(i15)).longValue();
                i14 += zzjg.zzy((longValue >> 63) ^ (longValue + longValue));
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                zzjg zzjgVar3 = this.zza;
                long longValue2 = ((Long) list.get(i11)).longValue();
                zzjgVar3.zzs((longValue2 >> 63) ^ (longValue2 + longValue2));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            zzjg zzjgVar4 = this.zza;
            long longValue3 = ((Long) list.get(i11)).longValue();
            zzjgVar4.zzr(i10, (longValue3 >> 63) ^ (longValue3 + longValue3));
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    @Deprecated
    public final void zzF(int i10) {
        this.zza.zzo(i10, 3);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzG(int i10, String str) {
        this.zza.zzm(i10, str);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzH(int i10, List list) {
        int i11 = 0;
        if (list instanceof zzlj) {
            zzlj zzljVar = (zzlj) list;
            while (i11 < list.size()) {
                Object zzc = zzljVar.zzc();
                if (zzc instanceof String) {
                    this.zza.zzm(i10, (String) zzc);
                } else {
                    this.zza.zze(i10, (zziv) zzc);
                }
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzm(i10, (String) list.get(i11));
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzI(int i10, int i11) {
        this.zza.zzp(i10, i11);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzJ(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzktVar.size(); i13++) {
                    i12 += zzjg.zzx(zzktVar.zze(i13));
                }
                this.zza.zzq(i12);
                while (i11 < zzktVar.size()) {
                    this.zza.zzq(zzktVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzktVar.size()) {
                this.zza.zzp(i10, zzktVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzjg.zzx(((Integer) list.get(i15)).intValue());
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzq(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzp(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzK(int i10, long j10) {
        this.zza.zzr(i10, j10);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzL(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzlmVar.size(); i13++) {
                    i12 += zzjg.zzy(zzlmVar.zze(i13));
                }
                this.zza.zzq(i12);
                while (i11 < zzlmVar.size()) {
                    this.zza.zzs(zzlmVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzlmVar.size()) {
                this.zza.zzr(i10, zzlmVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzjg.zzy(((Long) list.get(i15)).longValue());
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzs(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzr(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzb(int i10, boolean z10) {
        this.zza.zzd(i10, z10);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzc(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzim) {
            zzim zzimVar = (zzim) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzimVar.size(); i13++) {
                    zzimVar.zzf(i13);
                    i12++;
                }
                this.zza.zzq(i12);
                while (i11 < zzimVar.size()) {
                    this.zza.zzb(zzimVar.zzf(i11) ? (byte) 1 : (byte) 0);
                    i11++;
                }
                return;
            }
            while (i11 < zzimVar.size()) {
                this.zza.zzd(i10, zzimVar.zzf(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Boolean) list.get(i15)).booleanValue();
                i14++;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzd(i10, ((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzd(int i10, zziv zzivVar) {
        this.zza.zze(i10, zzivVar);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zze(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.zza.zze(i10, (zziv) list.get(i11));
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzf(int i10, double d5) {
        this.zza.zzh(i10, Double.doubleToRawLongBits(d5));
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzg(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzjx) {
            zzjx zzjxVar = (zzjx) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzjxVar.size(); i13++) {
                    zzjxVar.zze(i13);
                    i12 += 8;
                }
                this.zza.zzq(i12);
                while (i11 < zzjxVar.size()) {
                    this.zza.zzi(Double.doubleToRawLongBits(zzjxVar.zze(i11)));
                    i11++;
                }
                return;
            }
            while (i11 < zzjxVar.size()) {
                this.zza.zzh(i10, Double.doubleToRawLongBits(zzjxVar.zze(i11)));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Double) list.get(i15)).doubleValue();
                i14 += 8;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzh(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    @Deprecated
    public final void zzh(int i10) {
        this.zza.zzo(i10, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzi(int i10, int i11) {
        this.zza.zzj(i10, i11);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzj(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzktVar.size(); i13++) {
                    i12 += zzjg.zzy(zzktVar.zze(i13));
                }
                this.zza.zzq(i12);
                while (i11 < zzktVar.size()) {
                    this.zza.zzk(zzktVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzktVar.size()) {
                this.zza.zzj(i10, zzktVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzjg.zzy(((Integer) list.get(i15)).intValue());
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzk(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzj(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzk(int i10, int i11) {
        this.zza.zzf(i10, i11);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzl(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzktVar.size(); i13++) {
                    zzktVar.zze(i13);
                    i12 += 4;
                }
                this.zza.zzq(i12);
                while (i11 < zzktVar.size()) {
                    this.zza.zzg(zzktVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzktVar.size()) {
                this.zza.zzf(i10, zzktVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Integer) list.get(i15)).intValue();
                i14 += 4;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzg(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzf(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzm(int i10, long j10) {
        this.zza.zzh(i10, j10);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzn(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzlmVar.size(); i13++) {
                    zzlmVar.zze(i13);
                    i12 += 8;
                }
                this.zza.zzq(i12);
                while (i11 < zzlmVar.size()) {
                    this.zza.zzi(zzlmVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzlmVar.size()) {
                this.zza.zzh(i10, zzlmVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Long) list.get(i15)).longValue();
                i14 += 8;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzi(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzh(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzo(int i10, float f10) {
        this.zza.zzf(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzp(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkk) {
            zzkk zzkkVar = (zzkk) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzkkVar.size(); i13++) {
                    zzkkVar.zze(i13);
                    i12 += 4;
                }
                this.zza.zzq(i12);
                while (i11 < zzkkVar.size()) {
                    this.zza.zzg(Float.floatToRawIntBits(zzkkVar.zze(i11)));
                    i11++;
                }
                return;
            }
            while (i11 < zzkkVar.size()) {
                this.zza.zzf(i10, Float.floatToRawIntBits(zzkkVar.zze(i11)));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Float) list.get(i15)).floatValue();
                i14 += 4;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzf(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzq(int i10, Object obj, zzmk zzmkVar) {
        zzjg zzjgVar = this.zza;
        zzjgVar.zzo(i10, 3);
        zzmkVar.zzj((zzlx) obj, zzjgVar.zza);
        zzjgVar.zzo(i10, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzr(int i10, int i11) {
        this.zza.zzj(i10, i11);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzs(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzktVar.size(); i13++) {
                    i12 += zzjg.zzy(zzktVar.zze(i13));
                }
                this.zza.zzq(i12);
                while (i11 < zzktVar.size()) {
                    this.zza.zzk(zzktVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzktVar.size()) {
                this.zza.zzj(i10, zzktVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzjg.zzy(((Integer) list.get(i15)).intValue());
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzk(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzj(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzt(int i10, long j10) {
        this.zza.zzr(i10, j10);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzu(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzlmVar.size(); i13++) {
                    i12 += zzjg.zzy(zzlmVar.zze(i13));
                }
                this.zza.zzq(i12);
                while (i11 < zzlmVar.size()) {
                    this.zza.zzs(zzlmVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzlmVar.size()) {
                this.zza.zzr(i10, zzlmVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += zzjg.zzy(((Long) list.get(i15)).longValue());
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzs(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzr(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzv(int i10, Object obj, zzmk zzmkVar) {
        zzlx zzlxVar = (zzlx) obj;
        zzjd zzjdVar = (zzjd) this.zza;
        zzjdVar.zzq((i10 << 3) | 2);
        zzjdVar.zzq(((zzig) zzlxVar).zza(zzmkVar));
        zzmkVar.zzj(zzlxVar, zzjdVar.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzw(int i10, Object obj) {
        if (obj instanceof zziv) {
            zzjd zzjdVar = (zzjd) this.zza;
            zzjdVar.zzq(11);
            zzjdVar.zzp(2, i10);
            zzjdVar.zze(3, (zziv) obj);
            zzjdVar.zzq(12);
            return;
        }
        zzjg zzjgVar = this.zza;
        zzlx zzlxVar = (zzlx) obj;
        zzjd zzjdVar2 = (zzjd) zzjgVar;
        zzjdVar2.zzq(11);
        zzjdVar2.zzp(2, i10);
        zzjdVar2.zzq(26);
        zzjdVar2.zzq(zzlxVar.zzn());
        zzlxVar.zze(zzjgVar);
        zzjdVar2.zzq(12);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzx(int i10, int i11) {
        this.zza.zzf(i10, i11);
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzy(int i10, List list, boolean z10) {
        int i11 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            if (z10) {
                this.zza.zzo(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < zzktVar.size(); i13++) {
                    zzktVar.zze(i13);
                    i12 += 4;
                }
                this.zza.zzq(i12);
                while (i11 < zzktVar.size()) {
                    this.zza.zzg(zzktVar.zze(i11));
                    i11++;
                }
                return;
            }
            while (i11 < zzktVar.size()) {
                this.zza.zzf(i10, zzktVar.zze(i11));
                i11++;
            }
            return;
        }
        if (z10) {
            this.zza.zzo(i10, 2);
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ((Integer) list.get(i15)).intValue();
                i14 += 4;
            }
            this.zza.zzq(i14);
            while (i11 < list.size()) {
                this.zza.zzg(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zza.zzf(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzno
    public final void zzz(int i10, long j10) {
        this.zza.zzh(i10, j10);
    }
}
