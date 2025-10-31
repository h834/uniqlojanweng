package com.google.android.gms.internal.gtm;

import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public class zzta extends zzsz {
    protected final byte[] zza;

    public zzta(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zztd) || zzd() != ((zztd) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (obj instanceof zzta) {
            zzta zztaVar = (zzta) obj;
            int zzl = zzl();
            int zzl2 = zztaVar.zzl();
            if (zzl != 0 && zzl2 != 0 && zzl != zzl2) {
                return false;
            }
            int zzd = zzd();
            if (zzd <= zztaVar.zzd()) {
                if (zzd <= zztaVar.zzd()) {
                    byte[] bArr = this.zza;
                    byte[] bArr2 = zztaVar.zza;
                    int zzc = zzc() + zzd;
                    int zzc2 = zzc();
                    int zzc3 = zztaVar.zzc();
                    while (zzc2 < zzc) {
                        if (bArr[zzc2] != bArr2[zzc3]) {
                            return false;
                        }
                        zzc2++;
                        zzc3++;
                    }
                    return true;
                }
                int zzd2 = zztaVar.zzd();
                StringBuilder sb2 = new StringBuilder(59);
                sb2.append("Ran off end of other: 0, ");
                sb2.append(zzd);
                sb2.append(", ");
                sb2.append(zzd2);
                throw new IllegalArgumentException(sb2.toString());
            }
            int zzd3 = zzd();
            StringBuilder sb3 = new StringBuilder(40);
            sb3.append("Length too large: ");
            sb3.append(zzd);
            sb3.append(zzd3);
            throw new IllegalArgumentException(sb3.toString());
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public byte zzb(int i10) {
        return this.zza[i10];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zza, 0, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final int zzf(int i10, int i11, int i12) {
        return zzvi.zzd(i10, this.zza, zzc(), i12);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final zztd zzg(int i10, int i11) {
        int zzk = zztd.zzk(0, i11, zzd());
        if (zzk == 0) {
            return zztd.zzb;
        }
        return new zzsx(this.zza, zzc(), zzk);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final String zzh(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final void zzi(zzss zzssVar) {
        ((zztl) zzssVar).zzc(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final boolean zzj() {
        int zzc = zzc();
        return zzyd.zzf(this.zza, zzc, zzd() + zzc);
    }
}
