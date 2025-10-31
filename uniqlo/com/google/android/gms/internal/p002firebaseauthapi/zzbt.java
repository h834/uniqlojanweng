package com.google.android.gms.internal.p002firebaseauthapi;

import ag.x;
import com.google.android.gms.internal.p002firebaseauthapi.zzvq;
import com.google.android.gms.internal.p002firebaseauthapi.zzwa;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzbt {
    private final zzwa zza;
    private final List<zzca> zzb;
    private final zzng zzc;

    public /* synthetic */ zzbt(zzwa zzwaVar, List list, zzng zzngVar, zzbz zzbzVar) {
        this(zzwaVar, list, zzngVar);
    }

    public static /* synthetic */ zzwa.zzb zza(zzbp zzbpVar, zzbr zzbrVar, int i10) {
        return zzb(zzbpVar, zzbrVar, i10);
    }

    public static /* synthetic */ void zzb(zzwa zzwaVar) {
        zzd(zzwaVar);
    }

    private static List<zzca> zzc(zzwa zzwaVar) {
        boolean z10;
        ArrayList arrayList = new ArrayList(zzwaVar.zza());
        for (zzwa.zzb zzbVar : zzwaVar.zze()) {
            int zza = zzbVar.zza();
            try {
                zzbp zza2 = zza(zzbVar);
                zzbr zza3 = zza(zzbVar.zzc());
                if (zza == zzwaVar.zzb()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(new zzca(zza2, zza3, zza, z10));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static void zzd(zzwa zzwaVar) {
        if (zzwaVar != null && zzwaVar.zza() > 0) {
        } else {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    public final String toString() {
        return zzcs.zza(this.zza).toString();
    }

    private zzbt(zzwa zzwaVar, List<zzca> list) {
        this.zza = zzwaVar;
        this.zzb = list;
        this.zzc = zzng.zza;
    }

    private static zzbp zza(zzwa.zzb zzbVar) {
        zzpc zza = zzpc.zza(zzbVar.zzb().zzf(), zzbVar.zzb().zze(), zzbVar.zzb().zzb(), zzbVar.zzf(), zzbVar.zzf() == zzws.RAW ? null : Integer.valueOf(zzbVar.zza()));
        zzof zza2 = zzof.zza();
        zzcn zza3 = zzcn.zza();
        if (!zza2.zzb(zza)) {
            return new zznc(zza, zza3);
        }
        return zza2.zza((zzof) zza, zza3);
    }

    public static zzwa.zzb zzb(zzbp zzbpVar, zzbr zzbrVar, int i10) {
        zzvv zzvvVar;
        zzpc zzpcVar = (zzpc) zzof.zza().zza(zzbpVar, zzpc.class, zzcn.zza());
        Integer zze = zzpcVar.zze();
        if (zze != null && zze.intValue() != i10) {
            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
        }
        if (zzbr.zza.equals(zzbrVar)) {
            zzvvVar = zzvv.ENABLED;
        } else if (zzbr.zzb.equals(zzbrVar)) {
            zzvvVar = zzvv.DISABLED;
        } else if (zzbr.zzc.equals(zzbrVar)) {
            zzvvVar = zzvv.DESTROYED;
        } else {
            throw new IllegalStateException("Unknown key status");
        }
        return (zzwa.zzb) ((zzajy) zzwa.zzb.zzd().zza(zzvq.zza().zza(zzpcVar.zzf()).zza(zzpcVar.zzd()).zza(zzpcVar.zza())).zza(zzvvVar).zza(i10).zza(zzpcVar.zzb()).zze());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zzbt(zzwa zzwaVar, List<zzca> list, zzng zzngVar) {
        this.zza = zzwaVar;
        this.zzb = list;
        this.zzc = zzngVar;
    }

    private static zzbr zza(zzvv zzvvVar) {
        int i10 = zzbw.zza[zzvvVar.ordinal()];
        if (i10 == 1) {
            return zzbr.zza;
        }
        if (i10 == 2) {
            return zzbr.zzb;
        }
        if (i10 == 3) {
            return zzbr.zzc;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    public static final zzbt zza(zzwa zzwaVar) {
        zzd(zzwaVar);
        return new zzbt(zzwaVar, zzc(zzwaVar));
    }

    public static final zzbt zza(zzbu zzbuVar) {
        return new zzbv().zza(new zzby(zzbuVar.zza()).zzb().zza()).zza();
    }

    public final zzwa zzb() {
        return this.zza;
    }

    public final zzbt zza() {
        zzwa.zzb zzbVar;
        zzca zzcaVar;
        if (this.zza != null) {
            zzwa.zza zzc = zzwa.zzc();
            ArrayList arrayList = new ArrayList(this.zzb.size());
            int i10 = 0;
            for (zzca zzcaVar2 : this.zzb) {
                if (zzcaVar2 != null && (zzcaVar2.zzb() instanceof zzck)) {
                    zzbp zzb = ((zzck) zzcaVar2.zzb()).zzb();
                    zzcaVar = new zzca(zzb, zzcaVar2.zzc(), zzcaVar2.zza(), zzcaVar2.zzd());
                    zzbVar = zzb(zzb, zzcaVar2.zzc(), zzcaVar2.zza());
                } else {
                    zzwa.zzb zza = this.zza.zza(i10);
                    zzvq zzb2 = zza.zzb();
                    if (zzb2.zzb() == zzvq.zzb.ASYMMETRIC_PRIVATE) {
                        zzbVar = (zzwa.zzb) ((zzajy) zza.zzn().zza(zzco.zza(zzb2.zzf(), zzb2.zze())).zze());
                        try {
                            zzbp zza2 = zza(zzbVar);
                            int zza3 = zzbVar.zza();
                            zzcaVar = new zzca(zza2, zza(zzbVar.zzc()), zza3, zza3 == this.zza.zzb());
                        } catch (GeneralSecurityException unused) {
                            zzcaVar = null;
                        }
                    } else {
                        throw new GeneralSecurityException("The keyset contains a non-private key");
                    }
                }
                zzc.zza(zzbVar);
                arrayList.add(zzcaVar);
                i10++;
            }
            zzc.zza(this.zza.zzb());
            return new zzbt((zzwa) ((zzajy) zzc.zze()), arrayList, this.zzc);
        }
        throw new GeneralSecurityException("cleartext keyset is not available");
    }

    public static final zzbt zza(zzcb zzcbVar, zzbg zzbgVar, byte[] bArr) {
        zzuo zza = zzcbVar.zza();
        if (zza != null && zza.zzc().zzb() != 0) {
            return zza(zza(zza, zzbgVar, bArr));
        }
        throw new GeneralSecurityException("empty keyset");
    }

    private static zzwa zza(zzuo zzuoVar, zzbg zzbgVar, byte[] bArr) {
        try {
            zzwa zza = zzwa.zza(zzbgVar.zza(zzuoVar.zzc().zzd(), bArr), zzajk.zza());
            zzd(zza);
            return zza;
        } catch (zzakf unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public final <P> P zza(zzbk zzbkVar, Class<P> cls) {
        if (zzbkVar instanceof zzmq) {
            zzmq zzmqVar = (zzmq) zzbkVar;
            Class<?> zza = zzmqVar.zza(cls);
            if (zza != null) {
                return (P) zza(zzmqVar, cls, zza);
            }
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <B, P> P zza(zzmq zzmqVar, Class<P> cls, Class<B> cls2) {
        zzcs.zzb(this.zza);
        zzoy zza = zzoz.zza(cls2);
        zza.zza(this.zzc);
        for (int i10 = 0; i10 < this.zzb.size(); i10++) {
            zzwa.zzb zza2 = this.zza.zza(i10);
            if (zza2.zzc().equals(zzvv.ENABLED)) {
                zzca zzcaVar = this.zzb.get(i10);
                if (zzcaVar != null) {
                    zzbp zzb = zzcaVar.zzb();
                    try {
                        Object zza3 = zzmqVar.zza(zzb, cls2);
                        if (zza2.zza() == this.zza.zzb()) {
                            zza.zzb(zza3, zzb, zza2);
                        } else {
                            zza.zza(zza3, zzb, zza2);
                        }
                    } catch (GeneralSecurityException e10) {
                        throw new GeneralSecurityException(x.i("Unable to get primitive ", String.valueOf(cls2), " for key of type ", zza2.zzb().zzf(), ", see https://developers.google.com/tink/faq/registration_errors"), e10);
                    }
                } else {
                    throw new GeneralSecurityException("Key parsing of key with index " + i10 + " and type_url " + zza2.zzb().zzf() + " failed, unable to get primitive");
                }
            }
        }
        return (P) zzmqVar.zza(zza.zza(), cls);
    }

    public final void zza(zzce zzceVar) {
        for (zzwa.zzb zzbVar : this.zza.zze()) {
            if (zzbVar.zzb().zzb() == zzvq.zzb.UNKNOWN_KEYMATERIAL || zzbVar.zzb().zzb() == zzvq.zzb.SYMMETRIC || zzbVar.zzb().zzb() == zzvq.zzb.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", zzbVar.zzb().zzb().name(), zzbVar.zzb().zzf()));
            }
        }
        zzceVar.zza(this.zza);
    }

    public final void zza(zzce zzceVar, zzbg zzbgVar, byte[] bArr) {
        zzwa zzwaVar = this.zza;
        zzceVar.zza((zzuo) ((zzajy) zzuo.zza().zza(zzaip.zza(zzbgVar.zzb(zzwaVar.zzk(), bArr))).zza(zzcs.zza(zzwaVar)).zze()));
    }
}
