package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzyo extends zzuz<zzyo, zzyn> implements zzwl {
    private static final zzyo zza;
    private int zze;
    private byte zzh = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        zzyo zzyoVar = new zzyo();
        zza = zzyoVar;
        zzuz.zzak(zzyo.class, zzyoVar);
    }

    private zzyo() {
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            byte b9 = 1;
            if (i11 != 2) {
                if (i11 != 3) {
                    zzyj zzyjVar = null;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (obj == null) {
                                b9 = 0;
                            }
                            this.zzh = b9;
                            return null;
                        }
                        return zza;
                    }
                    return new zzyn(zzyjVar);
                }
                return new zzyo();
            }
            return zzuz.zzaj(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        return Byte.valueOf(this.zzh);
    }
}
