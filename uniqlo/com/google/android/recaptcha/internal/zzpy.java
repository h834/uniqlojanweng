package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzpy extends zzks implements zzly {
    private static final zzpy zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zzpy zzpyVar = new zzpy();
        zzb = zzpyVar;
        zzks.zzF(zzpy.class, zzpyVar);
    }

    private zzpy() {
    }

    public static zzpx zzf() {
        return (zzpx) zzb.zzp();
    }

    public static /* synthetic */ void zzi(zzpy zzpyVar, String str) {
        str.getClass();
        zzpyVar.zzd |= 1;
        zzpyVar.zze = str;
    }

    public static /* synthetic */ void zzj(zzpy zzpyVar, String str) {
        str.getClass();
        zzpyVar.zzd |= 2;
        zzpyVar.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new zzpx(null);
                }
                return new zzpy();
            }
            return zzks.zzC(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
