package com.google.android.recaptcha.internal;

import ag.x;
import com.google.android.gms.common.api.a;
import com.google.android.recaptcha.internal.zzkm;
import com.google.android.recaptcha.internal.zzks;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public abstract class zzks<MessageType extends zzks<MessageType, BuilderType>, BuilderType extends zzkm<MessageType, BuilderType>> extends zzig<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zznc zzc = zznc.zzc();

    public static zzkz zzA(zzkz zzkzVar) {
        int i10;
        int size = zzkzVar.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        return zzkzVar.zzd(i10);
    }

    public static Object zzB(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static Object zzC(zzlx zzlxVar, String str, Object[] objArr) {
        return new zzmi(zzlxVar, str, objArr);
    }

    public static void zzF(Class cls, zzks zzksVar) {
        zzksVar.zzE();
        zzb.put(cls, zzksVar);
    }

    public static final boolean zzH(zzks zzksVar, boolean z10) {
        zzks zzksVar2;
        byte byteValue = ((Byte) zzksVar.zzh(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzl = zzmg.zza().zzb(zzksVar.getClass()).zzl(zzksVar);
        if (z10) {
            if (true != zzl) {
                zzksVar2 = null;
            } else {
                zzksVar2 = zzksVar;
            }
            zzksVar.zzh(2, zzksVar2, null);
        }
        return zzl;
    }

    private final int zzf(zzmk zzmkVar) {
        return zzmg.zza().zzb(getClass()).zza(this);
    }

    private static zzks zzg(zzks zzksVar) {
        if (zzksVar != null && !zzksVar.zzo()) {
            throw new zzna(zzksVar).zza();
        }
        return zzksVar;
    }

    private static zzks zzi(zzks zzksVar, byte[] bArr, int i10, int i11, zzkd zzkdVar) {
        if (i11 == 0) {
            return zzksVar;
        }
        zzks zzt = zzksVar.zzt();
        try {
            zzmk zzb2 = zzmg.zza().zzb(zzt.getClass());
            zzb2.zzi(zzt, bArr, 0, i11, new zzik(zzkdVar));
            zzb2.zzf(zzt);
            return zzt;
        } catch (zzlc e10) {
            if (e10.zzk()) {
                throw new zzlc(e10);
            }
            throw e10;
        } catch (zzna e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzlc) {
                throw ((zzlc) e12.getCause());
            }
            throw new zzlc(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw zzlc.zzi();
        }
    }

    public static zzkq zzr(zzlx zzlxVar, Object obj, zzlx zzlxVar2, zzkv zzkvVar, int i10, zznm zznmVar, Class cls) {
        return new zzkq(zzlxVar, "", null, new zzkp(null, i10, zznmVar, false, false), cls);
    }

    public static zzks zzs(Class cls) {
        Map map = zzb;
        zzks zzksVar = (zzks) map.get(cls);
        if (zzksVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzksVar = (zzks) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzksVar == null) {
            zzksVar = (zzks) ((zzks) zzni.zze(cls)).zzh(6, null, null);
            if (zzksVar != null) {
                map.put(cls, zzksVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return zzksVar;
    }

    public static zzks zzu(zzks zzksVar, InputStream inputStream) {
        zzjb zzizVar;
        if (inputStream == null) {
            byte[] bArr = zzla.zzb;
            int length = bArr.length;
            zzizVar = zzjb.zzH(bArr, 0, 0, false);
        } else {
            zzizVar = new zziz(inputStream, 4096, null);
        }
        zzkd zzkdVar = zzkd.zza;
        zzks zzt = zzksVar.zzt();
        try {
            zzmk zzb2 = zzmg.zza().zzb(zzt.getClass());
            zzb2.zzh(zzt, zzjc.zzq(zzizVar), zzkdVar);
            zzb2.zzf(zzt);
            zzg(zzt);
            return zzt;
        } catch (zzlc e10) {
            if (e10.zzk()) {
                throw new zzlc(e10);
            }
            throw e10;
        } catch (zzna e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzlc) {
                throw ((zzlc) e12.getCause());
            }
            throw new zzlc(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof zzlc) {
                throw ((zzlc) e13.getCause());
            }
            throw e13;
        }
    }

    public static zzks zzv(zzks zzksVar, byte[] bArr) {
        zzks zzi = zzi(zzksVar, bArr, 0, bArr.length, zzkd.zza);
        zzg(zzi);
        return zzi;
    }

    public static zzkx zzw() {
        return zzkt.zzf();
    }

    public static zzkx zzx(zzkx zzkxVar) {
        int i10;
        int size = zzkxVar.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        return zzkxVar.zzd(i10);
    }

    public static zzky zzy() {
        return zzlm.zzf();
    }

    public static zzkz zzz() {
        return zzmh.zze();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzmg.zza().zzb(getClass()).zzk(this, (zzks) obj);
    }

    public final int hashCode() {
        if (!zzI()) {
            int i10 = this.zza;
            if (i10 == 0) {
                int zzm = zzm();
                this.zza = zzm;
                return zzm;
            }
            return i10;
        }
        return zzm();
    }

    public final String toString() {
        return zzlz.zza(this, super.toString());
    }

    public final void zzD() {
        zzmg.zza().zzb(getClass()).zzf(this);
        zzE();
    }

    public final void zzE() {
        this.zzd &= a.e.API_PRIORITY_OTHER;
    }

    public final void zzG(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | a.e.API_PRIORITY_OTHER;
    }

    public final boolean zzI() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzig
    public final int zza(zzmk zzmkVar) {
        if (zzI()) {
            int zza = zzmkVar.zza(this);
            if (zza >= 0) {
                return zza;
            }
            throw new IllegalStateException(x.f("serialized size must be non-negative, was ", zza));
        }
        int i10 = this.zzd & a.e.API_PRIORITY_OTHER;
        if (i10 == Integer.MAX_VALUE) {
            int zza2 = zzmkVar.zza(this);
            if (zza2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | zza2;
                return zza2;
            }
            throw new IllegalStateException(x.f("serialized size must be non-negative, was ", zza2));
        }
        return i10;
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final /* synthetic */ zzlw zzaa() {
        return (zzkm) zzh(5, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final /* synthetic */ zzlw zzab() {
        zzkm zzkmVar = (zzkm) zzh(5, null, null);
        zzkmVar.zzg(this);
        return zzkmVar;
    }

    @Override // com.google.android.recaptcha.internal.zzly
    public final /* synthetic */ zzlx zzac() {
        return (zzks) zzh(6, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final void zze(zzjg zzjgVar) {
        zzmg.zza().zzb(getClass()).zzj(this, zzjh.zza(zzjgVar));
    }

    public abstract Object zzh(int i10, Object obj, Object obj2);

    public final int zzm() {
        return zzmg.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final int zzn() {
        int i10;
        if (zzI()) {
            i10 = zzf(null);
            if (i10 < 0) {
                throw new IllegalStateException(x.f("serialized size must be non-negative, was ", i10));
            }
        } else {
            i10 = this.zzd & a.e.API_PRIORITY_OTHER;
            if (i10 == Integer.MAX_VALUE) {
                i10 = zzf(null);
                if (i10 >= 0) {
                    this.zzd = (this.zzd & Integer.MIN_VALUE) | i10;
                } else {
                    throw new IllegalStateException(x.f("serialized size must be non-negative, was ", i10));
                }
            }
        }
        return i10;
    }

    @Override // com.google.android.recaptcha.internal.zzly
    public final boolean zzo() {
        return zzH(this, true);
    }

    public final zzkm zzp() {
        return (zzkm) zzh(5, null, null);
    }

    public final zzkm zzq() {
        zzkm zzkmVar = (zzkm) zzh(5, null, null);
        zzkmVar.zzg(this);
        return zzkmVar;
    }

    public final zzks zzt() {
        return (zzks) zzh(4, null, null);
    }
}
