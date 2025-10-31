package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzjv extends zzks implements zzly {
    private static final zzjv zzb;
    private int zzd;
    private boolean zzf;
    private byte zzg = 2;
    private String zze = "";

    static {
        zzjv zzjvVar = new zzjv();
        zzb = zzjvVar;
        zzks.zzF(zzjv.class, zzjvVar);
    }

    private zzjv() {
    }

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            byte b9 = 1;
            if (i11 != 2) {
                if (i11 != 3) {
                    zzji zzjiVar = null;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (obj == null) {
                                b9 = 0;
                            }
                            this.zzg = b9;
                            return null;
                        }
                        return zzb;
                    }
                    return new zzju(zzjiVar);
                }
                return new zzjv();
            }
            return new zzmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return Byte.valueOf(this.zzg);
    }
}
