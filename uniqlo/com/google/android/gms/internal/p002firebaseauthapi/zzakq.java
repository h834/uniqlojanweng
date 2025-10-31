package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzakq implements zzalu {
    private static final zzald zza = new zzakt();
    private final zzald zzb;

    public zzakq() {
        this(new zzakv(zzajw.zza(), zza));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalu
    public final <T> zzalv<T> zza(Class<T> cls) {
        zzajm<?> zzajmVar;
        zzalx.zza((Class<?>) cls);
        zzala zza2 = this.zzb.zza(cls);
        if (zza2.zzc()) {
            return zzali.zza(zzalx.zza(), zzajo.zza(), zza2.zza());
        }
        zzalk zza3 = zzalm.zza();
        zzakm zza4 = zzako.zza();
        zzamo<?, ?> zza5 = zzalx.zza();
        boolean z10 = true;
        if (zzaks.zza[zza2.zzb().ordinal()] == 1) {
            z10 = false;
        }
        if (z10) {
            zzajmVar = zzajo.zza();
        } else {
            zzajmVar = null;
        }
        return zzalg.zza(cls, zza2, zza3, zza4, zza5, zzajmVar, zzalb.zza());
    }

    private zzakq(zzald zzaldVar) {
        this.zzb = (zzald) zzakb.zza(zzaldVar, "messageInfoFactory");
    }
}
