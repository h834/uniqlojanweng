package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzyp extends zzuz<zzyp, zzym> implements zzwl {
    private static final zzyp zza;
    private byte zzf = 2;
    private zzvh<zzyo> zze = zzuz.zzag();

    static {
        zzyp zzypVar = new zzyp();
        zza = zzypVar;
        zzuz.zzak(zzyp.class, zzypVar);
    }

    private zzyp() {
    }

    public static zzyp zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            byte b9 = 1;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (obj == null) {
                                b9 = 0;
                            }
                            this.zzf = b9;
                            return null;
                        }
                        return zza;
                    }
                    return new zzym(null);
                }
                return new zzyp();
            }
            return zzuz.zzaj(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zze", zzyo.class});
        }
        return Byte.valueOf(this.zzf);
    }
}
