package com.google.android.gms.internal.p002firebaseauthapi;

import a0.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public class zzaiw extends zzaix {
    protected final byte[] zzb;

    public zzaiw(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaip) || zzb() != ((zzaip) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (obj instanceof zzaiw) {
            zzaiw zzaiwVar = (zzaiw) obj;
            int zza = zza();
            int zza2 = zzaiwVar.zza();
            if (zza != 0 && zza2 != 0 && zza != zza2) {
                return false;
            }
            return zza(zzaiwVar, 0, zzb());
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public byte zza(int i10) {
        return this.zzb[i10];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public byte zzb(int i10) {
        return this.zzb[i10];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public final zzajb zzc() {
        return zzajb.zza(this.zzb, zze(), zzb(), true);
    }

    public int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public final zzaip zza(int i10, int i11) {
        int zza = zzaip.zza(0, i11, zzb());
        if (zza == 0) {
            return zzaip.zza;
        }
        return new zzait(this.zzb, zze(), zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public final int zzb(int i10, int i11, int i12) {
        return zzakb.zza(i10, this.zzb, zze(), i12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public void zza(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zzb, 0, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaip
    public final void zza(zzaim zzaimVar) {
        zzaimVar.zza(this.zzb, zze(), zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaix
    public final boolean zza(zzaip zzaipVar, int i10, int i11) {
        if (i11 <= zzaipVar.zzb()) {
            if (i11 <= zzaipVar.zzb()) {
                if (zzaipVar instanceof zzaiw) {
                    zzaiw zzaiwVar = (zzaiw) zzaipVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzaiwVar.zzb;
                    int zze = zze() + i11;
                    int zze2 = zze();
                    int zze3 = zzaiwVar.zze();
                    while (zze2 < zze) {
                        if (bArr[zze2] != bArr2[zze3]) {
                            return false;
                        }
                        zze2++;
                        zze3++;
                    }
                    return true;
                }
                return zzaipVar.zza(0, i11).equals(zza(0, i11));
            }
            throw new IllegalArgumentException(a.j("Ran off end of other: 0, ", i11, ", ", zzaipVar.zzb()));
        }
        throw new IllegalArgumentException("Length too large: " + i11 + zzb());
    }
}
