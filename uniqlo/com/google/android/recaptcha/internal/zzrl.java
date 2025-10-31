package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzrl extends zzks implements zzly {
    private static final zzrl zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zzrl zzrlVar = new zzrl();
        zzb = zzrlVar;
        zzks.zzF(zzrl.class, zzrlVar);
    }

    private zzrl() {
    }

    public static /* synthetic */ void zzJ(zzrl zzrlVar, double d5) {
        zzrlVar.zzd = 10;
        zzrlVar.zze = Double.valueOf(d5);
    }

    public static /* synthetic */ void zzK(zzrl zzrlVar, String str) {
        str.getClass();
        zzrlVar.zzd = 11;
        zzrlVar.zze = str;
    }

    public static /* synthetic */ void zzL(zzrl zzrlVar, boolean z10) {
        zzrlVar.zzd = 1;
        zzrlVar.zze = Boolean.valueOf(z10);
    }

    public static /* synthetic */ void zzM(zzrl zzrlVar, zziv zzivVar) {
        zzrlVar.zzd = 2;
        zzrlVar.zze = zzivVar;
    }

    public static /* synthetic */ void zzN(zzrl zzrlVar, String str) {
        str.getClass();
        zzrlVar.zzd = 3;
        zzrlVar.zze = str;
    }

    public static /* synthetic */ void zzO(zzrl zzrlVar, int i10) {
        zzrlVar.zzd = 4;
        zzrlVar.zze = Integer.valueOf(i10);
    }

    public static zzrk zzf() {
        return (zzrk) zzb.zzp();
    }

    public static /* synthetic */ void zzi(zzrl zzrlVar, int i10) {
        zzrlVar.zzd = 5;
        zzrlVar.zze = Integer.valueOf(i10);
    }

    public static /* synthetic */ void zzj(zzrl zzrlVar, long j10) {
        zzrlVar.zzd = 7;
        zzrlVar.zze = Long.valueOf(j10);
    }

    public static /* synthetic */ void zzk(zzrl zzrlVar, float f10) {
        zzrlVar.zzd = 9;
        zzrlVar.zze = Float.valueOf(f10);
    }

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    zzqr zzqrVar = null;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new zzrk(zzqrVar);
                }
                return new zzrl();
            }
            return zzks.zzC(zzb, "\u0000\u000b\u0001\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001:\u0000\u0002=\u0000\u0003Ȼ\u0000\u0004B\u0000\u0005B\u0000\u0006>\u0000\u0007C\u0000\b6\u0000\t4\u0000\n3\u0000\u000bȻ\u0000", new Object[]{"zze", "zzd"});
        }
        return (byte) 1;
    }
}
