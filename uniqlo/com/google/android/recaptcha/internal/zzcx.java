package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import cs.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import yr.h;
import yr.i;
import zr.k0;
import zr.q;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzcx implements RecaptchaClient, RecaptchaTasksClient {

    @NotNull
    private static final Regex zza = new Regex("^[a-zA-Z0-9/_]{0,100}$");

    @NotNull
    private final Application zzb;

    @NotNull
    private final zzl zzc;

    @NotNull
    private final String zzd;

    @NotNull
    private final zzbv zze;

    @NotNull
    private final zzpq zzf;

    @NotNull
    private final zzdc zzg;

    @NotNull
    private final zzbl zzh;

    @NotNull
    private final zzbo zzi;

    public zzcx(@NotNull Application application, @NotNull zzl zzlVar, @NotNull String str, @NotNull zzbo zzboVar, @NotNull zzbv zzbvVar, @NotNull zzpq zzpqVar, @NotNull zzdc zzdcVar, @NotNull zzbl zzblVar, @NotNull zzds zzdsVar) {
        this.zzb = application;
        this.zzc = zzlVar;
        this.zzd = str;
        this.zzi = zzboVar;
        this.zze = zzbvVar;
        this.zzf = zzpqVar;
        this.zzg = zzdcVar;
        this.zzh = zzblVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(long j10, String str, zzdc zzdcVar, a aVar) {
        zzcp zzcpVar;
        int i10;
        Exception e10;
        zzdf zzdfVar;
        zzbj zzbjVar;
        if (aVar instanceof zzcp) {
            zzcpVar = (zzcp) aVar;
            int i11 = zzcpVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcpVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzcpVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcpVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        zzdfVar = zzcpVar.zzd;
                        try {
                            i.b(obj);
                        } catch (Exception e11) {
                            e10 = e11;
                            if (!(e10 instanceof zzbj)) {
                            }
                            zzdfVar.zzb(zzbjVar);
                            throw zzbjVar;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    zzdf zzf = zzdcVar.zzf(27);
                    try {
                        zzl zzlVar = this.zzc;
                        zzcpVar.zzd = zzf;
                        zzcpVar.zzc = 1;
                        obj = zzlVar.zzb(str, j10, zzcpVar);
                        if (obj != aVar2) {
                            zzdfVar = zzf;
                        } else {
                            return aVar2;
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        zzdfVar = zzf;
                        if (!(e10 instanceof zzbj)) {
                            zzbjVar = (zzbj) e10;
                        } else {
                            zzbjVar = new zzbj(zzbh.zzb, zzbg.zzaa, null);
                        }
                        zzdfVar.zzb(zzbjVar);
                        throw zzbjVar;
                    }
                }
                zzpw zzpwVar = (zzpw) obj;
                zzdfVar.zza();
                return zzpwVar;
            }
        }
        zzcpVar = new zzcp(this, aVar);
        Object obj2 = zzcpVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcpVar.zzc;
        if (i10 == 0) {
        }
        zzpw zzpwVar2 = (zzpw) obj2;
        zzdfVar.zza();
        return zzpwVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(RecaptchaAction recaptchaAction, long j10, a aVar) {
        zzcs zzcsVar;
        Object obj;
        ds.a aVar2;
        int i10;
        zzdc zza2;
        zzcx zzcxVar;
        zzdf zzdfVar;
        zzbj zzbjVar;
        RecaptchaAction recaptchaAction2;
        double d5;
        zzdf zzdfVar2;
        zzcx zzcxVar2;
        zzdc zzdcVar;
        zzbj zzbjVar2;
        if (aVar instanceof zzcs) {
            zzcsVar = (zzcs) aVar;
            int i11 = zzcsVar.zzf;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcsVar.zzf = i11 - Integer.MIN_VALUE;
                zzcs zzcsVar2 = zzcsVar;
                obj = zzcsVar2.zzd;
                aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcsVar2.zzf;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            zzdfVar2 = (zzdf) zzcsVar2.zzb;
                            zzdcVar = (zzdc) zzcsVar2.zza;
                            zzcxVar2 = zzcsVar2.zzg;
                            try {
                                i.b(obj);
                                zzqf zzqfVar = (zzqf) obj;
                                zzcxVar2.zzh(zzqfVar, zzdcVar);
                                zzdfVar2.zza();
                                h.a aVar3 = h.f37737b;
                                return zzqfVar.zzj();
                            } catch (Exception e10) {
                                e = e10;
                                zzcxVar = zzcxVar2;
                                zzdfVar = zzdfVar2;
                                if (e instanceof zzbj) {
                                }
                                zzdfVar.zzb(zzbjVar2);
                                h.a aVar4 = h.f37737b;
                                return i.a(zzbjVar2.zzc());
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d5 = zzcsVar2.zzc;
                    zzdfVar = zzcsVar2.zzh;
                    zzdc zzdcVar2 = (zzdc) zzcsVar2.zzb;
                    RecaptchaAction recaptchaAction3 = (RecaptchaAction) zzcsVar2.zza;
                    zzcxVar = zzcsVar2.zzg;
                    try {
                        i.b(obj);
                        zza2 = zzdcVar2;
                        recaptchaAction2 = recaptchaAction3;
                    } catch (Exception e11) {
                        e = e11;
                        if (e instanceof zzbj) {
                            zzbjVar2 = (zzbj) e;
                            zzbh zzb = zzbjVar2.zzb();
                            zzbh zzbhVar = zzbh.zzc;
                            if (Intrinsics.a(zzb, zzbhVar) && !zzcxVar.zzi(zzcxVar.zzb)) {
                                zzbjVar2 = new zzbj(zzbhVar, zzbg.zzap, null);
                            }
                        } else {
                            zzbjVar2 = new zzbj(zzbh.zzb, zzbg.zzX, e.getClass().getSimpleName());
                        }
                        zzdfVar.zzb(zzbjVar2);
                        h.a aVar42 = h.f37737b;
                        return i.a(zzbjVar2.zzc());
                    }
                } else {
                    i.b(obj);
                    String uuid = UUID.randomUUID().toString();
                    zza2 = this.zzg.zza();
                    zza2.zzc(uuid);
                    zzdf zzf = zza2.zzf(9);
                    double d10 = j10;
                    try {
                        zzdf zzf2 = zza2.zzf(7);
                        if (!zza.c(recaptchaAction.getAction())) {
                            zzbjVar = new zzbj(zzbh.zzg, zzbg.zzh, null);
                        } else {
                            zzbjVar = null;
                        }
                        if (j10 < 5000) {
                            zzbjVar = new zzbj(zzbh.zzb, zzbg.zzI, null);
                        }
                        if (zzbjVar == null) {
                            zzf2.zza();
                            zzcsVar2.zzg = this;
                            zzcsVar2.zza = recaptchaAction;
                            zzcsVar2.zzb = zza2;
                            zzcsVar2.zzh = zzf;
                            double d11 = 0.55d * d10;
                            zzcsVar2.zzc = d11;
                            zzcsVar2.zzf = 1;
                            obj = zzf((long) (0.45d * d10), uuid, zza2, zzcsVar2);
                            if (obj != aVar2) {
                                zzcxVar = this;
                                recaptchaAction2 = recaptchaAction;
                                zzdfVar = zzf;
                                d5 = d11;
                            }
                            return aVar2;
                        }
                        zzf2.zzb(zzbjVar);
                        throw zzbjVar;
                    } catch (Exception e12) {
                        e = e12;
                        zzcxVar = this;
                        zzdfVar = zzf;
                        if (e instanceof zzbj) {
                        }
                        zzdfVar.zzb(zzbjVar2);
                        h.a aVar422 = h.f37737b;
                        return i.a(zzbjVar2.zzc());
                    }
                }
                zzcsVar2.zzg = zzcxVar;
                zzcsVar2.zza = zza2;
                zzcsVar2.zzb = zzdfVar;
                zzcsVar2.zzh = null;
                zzcsVar2.zzf = 2;
                obj = ws.h.d(zzcsVar2, zzcxVar.zzi.zza().i(), new zzcv((long) d5, zza2, zzcxVar, recaptchaAction2, (zzpw) obj, null));
                if (obj != aVar2) {
                    zzdfVar2 = zzdfVar;
                    zzcxVar2 = zzcxVar;
                    zzdcVar = zza2;
                    zzqf zzqfVar2 = (zzqf) obj;
                    zzcxVar2.zzh(zzqfVar2, zzdcVar);
                    zzdfVar2.zza();
                    h.a aVar32 = h.f37737b;
                    return zzqfVar2.zzj();
                }
                return aVar2;
            }
        }
        zzcsVar = new zzcs(this, aVar);
        zzcs zzcsVar22 = zzcsVar;
        obj = zzcsVar22.zzd;
        aVar2 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcsVar22.zzf;
        if (i10 == 0) {
        }
        zzcsVar22.zzg = zzcxVar;
        zzcsVar22.zza = zza2;
        zzcsVar22.zzb = zzdfVar;
        zzcsVar22.zzh = null;
        zzcsVar22.zzf = 2;
        obj = ws.h.d(zzcsVar22, zzcxVar.zzi.zza().i(), new zzcv((long) d5, zza2, zzcxVar, recaptchaAction2, (zzpw) obj, null));
        if (obj != aVar2) {
        }
        return aVar2;
    }

    private final void zzh(zzqf zzqfVar, zzdc zzdcVar) {
        zzbj zzbjVar;
        zzdf zzf = zzdcVar.zzf(29);
        try {
            List<zzqh> zzk = zzqfVar.zzk();
            int a10 = k0.a(q.i(zzk));
            if (a10 < 16) {
                a10 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
            for (zzqh zzqhVar : zzk) {
                linkedHashMap.put(zzqhVar.zzg(), zzqhVar.zzi());
            }
            this.zzh.zzb(linkedHashMap);
            this.zzc.zzf(zzqfVar);
            zzf.zza();
        } catch (Exception e10) {
            if (e10 instanceof zzbj) {
                zzbjVar = (zzbj) e10;
            } else {
                zzbjVar = new zzbj(zzbh.zzb, zzbg.zzaa, null);
            }
            zzf.zzb(zzbjVar);
            throw zzbjVar;
        }
    }

    private final boolean zzi(Application application) {
        int i10 = zzbb.zza;
        return zzbk.zzb(application);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* renamed from: execute-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2execute0E7RQCE(@NotNull RecaptchaAction recaptchaAction, long j10, @NotNull a<? super h<String>> aVar) {
        zzcq zzcqVar;
        int i10;
        if (aVar instanceof zzcq) {
            zzcqVar = (zzcq) aVar;
            int i11 = zzcqVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcqVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzcqVar.zza;
                Object obj2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcqVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                        return ((h) obj).f37738a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i.b(obj);
                zzcqVar.zzc = 1;
                Object zzg = zzg(recaptchaAction, j10, zzcqVar);
                if (zzg == obj2) {
                    return obj2;
                }
                return zzg;
            }
        }
        zzcqVar = new zzcq(this, aVar);
        Object obj3 = zzcqVar.zza;
        Object obj22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcqVar.zzc;
        if (i10 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* renamed from: execute-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3executegIAlus(@NotNull RecaptchaAction recaptchaAction, @NotNull a<? super h<String>> aVar) {
        zzcr zzcrVar;
        int i10;
        if (aVar instanceof zzcr) {
            zzcrVar = (zzcr) aVar;
            int i11 = zzcrVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcrVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzcrVar.zza;
                Object obj2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcrVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                        return ((h) obj).f37738a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i.b(obj);
                zzcrVar.zzc = 1;
                Object mo2execute0E7RQCE = mo2execute0E7RQCE(recaptchaAction, 10000L, zzcrVar);
                if (mo2execute0E7RQCE == obj2) {
                    return obj2;
                }
                return mo2execute0E7RQCE;
            }
        }
        zzcrVar = new zzcr(this, aVar);
        Object obj3 = zzcrVar.zza;
        Object obj22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcrVar.zzc;
        if (i10 == 0) {
        }
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    @NotNull
    public final Task<String> executeTask(@NotNull RecaptchaAction recaptchaAction) {
        return zzax.zza(ws.h.a(this.zzi.zzb(), new zzct(this, recaptchaAction, 10000L, null)));
    }

    @NotNull
    public final String zze() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    @NotNull
    public final Task<String> executeTask(@NotNull RecaptchaAction recaptchaAction, long j10) {
        return zzax.zza(ws.h.a(this.zzi.zzb(), new zzct(this, recaptchaAction, j10, null)));
    }
}
