package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzyi extends zzuj {
    private zzyi() {
        super(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.gtm.zzuj
    public final <CT extends zzwk> zzux<CT, ?> zzc(CT ct2, int i10) {
        char c10;
        String name = ct2.getClass().getName();
        switch (name.hashCode()) {
            case -1328301759:
                if (name.equals("com.google.android.gms.internal.gtm.zzak")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -1328301158:
                if (name.equals("com.google.android.gms.internal.gtm.zztw")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1328301155:
                if (name.equals("com.google.android.gms.internal.gtm.zztz")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -1328301148:
                if (name.equals("com.google.android.gms.internal.gtm.zzub")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        return null;
                    }
                    if (i10 != 101) {
                        if (i10 != 47497405) {
                            return null;
                        }
                        return zze.zza;
                    }
                    return zzae.zza;
                }
                if (i10 != 21596320) {
                    if (i10 != 28993747) {
                        return null;
                    }
                    return zzyq.zzn;
                }
                return zzyq.zzm;
            }
            switch (i10) {
                case 21467048:
                    return zzyq.zzk;
                case 21596320:
                    return zzyq.zzj;
                case 21623477:
                    return zzyq.zzi;
                case 21713708:
                    return zzyq.zzh;
                case 26652850:
                    return zzyq.zzl;
                default:
                    return null;
            }
        }
        switch (i10) {
            case 21596320:
                return zzyq.zzd;
            case 21623477:
                return zzyq.zzb;
            case 21713708:
                return zzyq.zza;
            case 23459630:
                return zzyq.zzc;
            case 26652850:
                return zzyq.zze;
            case 53697879:
                return zzyq.zzf;
            case 56871503:
                return zzyq.zzg;
            default:
                return null;
        }
    }

    public /* synthetic */ zzyi(zzyg zzygVar) {
        super(true);
    }
}
