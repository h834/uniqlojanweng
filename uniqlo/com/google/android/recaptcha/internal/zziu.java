package com.google.android.recaptcha.internal;

import a0.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public class zziu extends zzit {
    protected final byte[] zza;

    public zziu(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zziv) || zzd() != ((zziv) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (obj instanceof zziu) {
            zziu zziuVar = (zziu) obj;
            int zzj = zzj();
            int zzj2 = zziuVar.zzj();
            if (zzj != 0 && zzj2 != 0 && zzj != zzj2) {
                return false;
            }
            int zzd = zzd();
            if (zzd <= zziuVar.zzd()) {
                if (zzd <= zziuVar.zzd()) {
                    byte[] bArr = this.zza;
                    byte[] bArr2 = zziuVar.zza;
                    zziuVar.zzc();
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < zzd) {
                        if (bArr[i10] != bArr2[i11]) {
                            return false;
                        }
                        i10++;
                        i11++;
                    }
                    return true;
                }
                throw new IllegalArgumentException(a.j("Ran off end of other: 0, ", zzd, ", ", zziuVar.zzd()));
            }
            throw new IllegalArgumentException("Length too large: " + zzd + zzd());
        }
        return obj.equals(this);
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public byte zzb(int i10) {
        return this.zza[i10];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zza, 0, bArr, 0, i12);
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public final int zzf(int i10, int i11, int i12) {
        return zzla.zzb(i10, this.zza, 0, i12);
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public final zziv zzg(int i10, int i11) {
        int zzi = zziv.zzi(0, i11, zzd());
        if (zzi == 0) {
            return zziv.zzb;
        }
        return new zziq(this.zza, 0, zzi);
    }

    @Override // com.google.android.recaptcha.internal.zziv
    public final void zzh(zzin zzinVar) {
        ((zzjd) zzinVar).zzc(this.zza, 0, zzd());
    }
}
