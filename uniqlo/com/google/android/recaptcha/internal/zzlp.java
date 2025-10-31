package com.google.android.recaptcha.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzlp implements zzml {
    private static final zzlv zza = new zzln();
    private final zzlv zzb;

    public zzlp() {
        zzlv zzlvVar;
        zzlv[] zzlvVarArr = new zzlv[2];
        zzlvVarArr[0] = zzkl.zza();
        try {
            zzlvVar = (zzlv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzlvVar = zza;
        }
        zzlvVarArr[1] = zzlvVar;
        zzlo zzloVar = new zzlo(zzlvVarArr);
        byte[] bArr = zzla.zzb;
        this.zzb = zzloVar;
    }

    private static boolean zzb(zzlu zzluVar) {
        if (zzluVar.zzc() - 1 != 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzml
    public final zzmk zza(Class cls) {
        zzke zzkeVar;
        zzke zzkeVar2;
        zzmm.zzs(cls);
        zzlu zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            if (zzks.class.isAssignableFrom(cls)) {
                return zzmb.zzc(zzmm.zzn(), zzkg.zzb(), zzb.zza());
            }
            return zzmb.zzc(zzmm.zzm(), zzkg.zza(), zzb.zza());
        }
        if (zzks.class.isAssignableFrom(cls)) {
            zzmd zzb2 = zzme.zzb();
            zzlk zzb3 = zzll.zzb();
            zznb zzn = zzmm.zzn();
            if (zzb(zzb)) {
                zzkeVar2 = zzkg.zzb();
            } else {
                zzkeVar2 = null;
            }
            return zzma.zzm(cls, zzb, zzb2, zzb3, zzn, zzkeVar2, zzlt.zzb());
        }
        zzmd zza2 = zzme.zza();
        zzlk zza3 = zzll.zza();
        zznb zzm = zzmm.zzm();
        if (zzb(zzb)) {
            zzkeVar = zzkg.zza();
        } else {
            zzkeVar = null;
        }
        return zzma.zzm(cls, zzb, zza2, zza3, zzm, zzkeVar, zzlt.zza());
    }
}
