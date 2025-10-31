package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzpj extends zzks implements zzly {
    private static final zzpj zzb;
    private int zzd;
    private zzph zze;
    private zzph zzf;

    static {
        zzpj zzpjVar = new zzpj();
        zzb = zzpjVar;
        zzks.zzF(zzpj.class, zzpjVar);
    }

    private zzpj() {
    }

    public static zzpj zzj(byte[] bArr) {
        return (zzpj) zzks.zzv(zzb, bArr);
    }

    public final zzph zzf() {
        zzph zzphVar = this.zze;
        if (zzphVar == null) {
            return zzph.zzg();
        }
        return zzphVar;
    }

    public final zzph zzg() {
        zzph zzphVar = this.zzf;
        if (zzphVar == null) {
            return zzph.zzg();
        }
        return zzphVar;
    }

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    zzpf zzpfVar = null;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new zzpi(zzpfVar);
                }
                return new zzpj();
            }
            return zzks.zzC(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
