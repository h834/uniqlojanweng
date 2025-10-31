package com.google.android.recaptcha.internal;

import cs.a;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ws.m2;
import yr.h;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public abstract class zze {
    private boolean zza;

    public zzdf zza(@NotNull String str) {
        throw null;
    }

    public zzdf zzb() {
        throw null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|(1:(1:(1:(3:11|12|13)(2:15|16))(5:17|18|(1:20)|12|13))(4:21|22|23|24))(4:42|43|44|(1:46)(1:47))|25|26|(1:28)|13))|51|6|(0)(0)|25|26|(0)|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        r10 = r0;
        r16 = r3;
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        r4.zzb(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00dc, code lost:
    
        return r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:26:0x0080, B:28:0x008b), top: B:25:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(@NotNull String str, long j10, @NotNull a aVar) {
        zza zzaVar;
        int i10;
        zzdf zza;
        Exception exc;
        long j11;
        zzdf zzdfVar;
        Object obj;
        Object obj2;
        String str2 = str;
        long j12 = j10;
        if (aVar instanceof zza) {
            zzaVar = (zza) aVar;
            int i11 = zzaVar.zze;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzaVar.zze = i11 - Integer.MIN_VALUE;
                Object obj3 = zzaVar.zzc;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzaVar.zze;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                i.b(obj3);
                                h.a aVar3 = h.f37737b;
                                return obj3;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = zzaVar.zzf;
                        obj = zzaVar.zza;
                        i.b(obj3);
                        h.a aVar4 = h.f37737b;
                        zzaVar.zza = null;
                        zzaVar.zzf = null;
                        zzaVar.zze = 3;
                        obj3 = ((zze) obj).zzd(str2, zzaVar);
                        if (obj3 == aVar2) {
                            return aVar2;
                        }
                        h.a aVar32 = h.f37737b;
                        return obj3;
                    }
                    long j13 = zzaVar.zzb;
                    zzdfVar = zzaVar.zzg;
                    String str3 = zzaVar.zzf;
                    obj2 = zzaVar.zza;
                    try {
                        i.b(obj3);
                        zza = zzdfVar;
                        j12 = j13;
                        str2 = str3;
                    } catch (Exception e10) {
                        exc = e10;
                        long j14 = j13;
                        str2 = str3;
                        obj = obj2;
                        j11 = j14;
                        zzbj zza2 = zzf.zza(exc, new zzbj(zzbh.zzb, zzbg.zzaq, exc.getClass().getSimpleName()));
                        if (zzdfVar != null) {
                        }
                        zzaVar.zza = obj;
                        zzaVar.zzf = str2;
                        zzaVar.zzg = null;
                        zzaVar.zze = 2;
                        if (((zze) obj).zzi(str2, j11, exc, zzaVar) == aVar2) {
                        }
                        h.a aVar42 = h.f37737b;
                        zzaVar.zza = null;
                        zzaVar.zzf = null;
                        zzaVar.zze = 3;
                        obj3 = ((zze) obj).zzd(str2, zzaVar);
                        if (obj3 == aVar2) {
                        }
                        h.a aVar322 = h.f37737b;
                        return obj3;
                    }
                } else {
                    i.b(obj3);
                    zza = zza(str);
                    try {
                        zzb zzbVar = new zzb(this, str2, null);
                        zzaVar.zza = this;
                        zzaVar.zzf = str2;
                        zzaVar.zzg = zza;
                        zzaVar.zzb = j12;
                        zzaVar.zze = 1;
                        obj3 = m2.a(j12, zzbVar, zzaVar);
                        if (obj3 != aVar2) {
                            obj2 = this;
                        } else {
                            return aVar2;
                        }
                    } catch (Exception e11) {
                        exc = e11;
                        j11 = j12;
                        zzdfVar = zza;
                        obj = this;
                        zzbj zza22 = zzf.zza(exc, new zzbj(zzbh.zzb, zzbg.zzaq, exc.getClass().getSimpleName()));
                        if (zzdfVar != null) {
                        }
                        zzaVar.zza = obj;
                        zzaVar.zzf = str2;
                        zzaVar.zzg = null;
                        zzaVar.zze = 2;
                        if (((zze) obj).zzi(str2, j11, exc, zzaVar) == aVar2) {
                        }
                        h.a aVar422 = h.f37737b;
                        zzaVar.zza = null;
                        zzaVar.zzf = null;
                        zzaVar.zze = 3;
                        obj3 = ((zze) obj).zzd(str2, zzaVar);
                        if (obj3 == aVar2) {
                        }
                        h.a aVar3222 = h.f37737b;
                        return obj3;
                    }
                }
                Object obj4 = ((h) obj3).f37738a;
                i.b(obj4);
                obj3 = (zzpw) obj4;
                if (zza != null) {
                    zza.zza();
                }
                return obj3;
            }
        }
        zzaVar = new zza(this, aVar);
        Object obj32 = zzaVar.zzc;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzaVar.zze;
        if (i10 == 0) {
        }
        Object obj42 = ((h) obj32).f37738a;
        i.b(obj42);
        obj32 = (zzpw) obj42;
        if (zza != null) {
        }
        return obj32;
    }

    public abstract Object zzd(@NotNull String str, @NotNull a aVar);

    /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
    
        if (r12 != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[Catch: Exception -> 0x004f, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:27:0x004b, B:28:0x0079, B:30:0x0086), top: B:26:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(long j10, @NotNull zzpq zzpqVar, @NotNull a aVar) {
        zzc zzcVar;
        int i10;
        Exception e10;
        zze zzeVar;
        zzdf zzdfVar;
        Object obj;
        Object obj2;
        zzbj zzbjVar;
        if (aVar instanceof zzc) {
            zzcVar = (zzc) aVar;
            int i11 = zzcVar.zzd;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcVar.zzd = i11 - Integer.MIN_VALUE;
                Object obj3 = zzcVar.zzb;
                Object obj4 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcVar.zzd;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                zzbjVar = (zzbj) zzcVar.zza;
                                i.b(obj3);
                                h.a aVar2 = h.f37737b;
                                return i.a(zzbjVar);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zzdfVar = zzcVar.zze;
                        zzeVar = (zze) zzcVar.zza;
                        i.b(obj3);
                        obj2 = obj3;
                        zzbj zzbjVar2 = (zzbj) obj2;
                        if (zzdfVar != null) {
                            zzdfVar.zzb(zzbjVar2);
                        }
                        zzcVar.zza = zzbjVar2;
                        zzcVar.zze = null;
                        zzcVar.zzd = 3;
                        if (zzeVar.zzg(zzbjVar2, zzcVar) != obj4) {
                            zzbjVar = zzbjVar2;
                            h.a aVar22 = h.f37737b;
                            return i.a(zzbjVar);
                        }
                        return obj4;
                    }
                    zzdfVar = zzcVar.zze;
                    zzeVar = (zze) zzcVar.zza;
                    try {
                        i.b(obj3);
                        obj = obj3;
                    } catch (Exception e11) {
                        e10 = e11;
                        zzeVar.zza = false;
                        zzcVar.zza = zzeVar;
                        zzcVar.zze = zzdfVar;
                        zzcVar.zzd = 2;
                        Object zzj = zzeVar.zzj(e10, zzcVar);
                        obj2 = zzj;
                    }
                } else {
                    i.b(obj3);
                    zzdf zzb = zzb();
                    if (this.zza) {
                        zzb.zza();
                        h.a aVar3 = h.f37737b;
                        return Unit.f21786a;
                    }
                    try {
                        zzd zzdVar = new zzd(this, zzpqVar, null);
                        zzcVar.zza = this;
                        zzcVar.zze = zzb;
                        zzcVar.zzd = 1;
                        Object a10 = m2.a(j10, zzdVar, zzcVar);
                        if (a10 != obj4) {
                            zzeVar = this;
                            obj = a10;
                            zzdfVar = zzb;
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        zzeVar = this;
                        zzdfVar = zzb;
                        zzeVar.zza = false;
                        zzcVar.zza = zzeVar;
                        zzcVar.zze = zzdfVar;
                        zzcVar.zzd = 2;
                        Object zzj2 = zzeVar.zzj(e10, zzcVar);
                        obj2 = zzj2;
                    }
                    return obj4;
                }
                i.b(((h) obj).f37738a);
                Unit unit = Unit.f21786a;
                zzeVar.zza = true;
                if (zzdfVar != null) {
                    zzdfVar.zza();
                }
                return unit;
            }
        }
        zzcVar = new zzc(this, aVar);
        Object obj32 = zzcVar.zzb;
        Object obj42 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcVar.zzd;
        if (i10 == 0) {
        }
        i.b(((h) obj).f37738a);
        Unit unit2 = Unit.f21786a;
        zzeVar.zza = true;
        if (zzdfVar != null) {
        }
        return unit2;
    }

    public abstract Object zzf(@NotNull String str, @NotNull a aVar);

    public Object zzg(@NotNull zzbj zzbjVar, @NotNull a aVar) {
        return Unit.f21786a;
    }

    public abstract Object zzh(@NotNull zzpq zzpqVar, @NotNull a aVar);

    public Object zzi(@NotNull String str, long j10, @NotNull Exception exc, @NotNull a aVar) {
        return Unit.f21786a;
    }

    public Object zzj(@NotNull Exception exc, @NotNull a aVar) {
        return zzf.zza(exc, new zzbj(zzbh.zzb, zzbg.zzaq, exc.getClass().getSimpleName()));
    }

    public final boolean zzl() {
        return this.zza;
    }

    public void zzk(@NotNull zzqf zzqfVar) {
    }
}
