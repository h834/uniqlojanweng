package com.google.android.recaptcha.internal;

import android.content.Context;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import ft.a;
import ft.d;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;
import ws.n0;
import ws.r1;
import ws.t;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzap {
    public t zza;

    @NotNull
    private final g0 zzb;

    @NotNull
    private final zzdc zzc;

    @NotNull
    private final StandardIntegrityManager zzd;
    private long zzf;
    private boolean zzh;

    @NotNull
    private zzat zze = zzat.zza;

    @NotNull
    private final a zzg = new d(false);

    public zzap(@NotNull Context context, @NotNull g0 g0Var, @NotNull zzdc zzdcVar, @NotNull StandardIntegrityManager standardIntegrityManager, long j10) {
        this.zzb = g0Var;
        this.zzc = zzdcVar;
        this.zzd = standardIntegrityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(cs.a aVar) {
        zzai zzaiVar;
        int i10;
        if (aVar instanceof zzai) {
            zzaiVar = (zzai) aVar;
            int i11 = zzaiVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzaiVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzaiVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzaiVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    n0 zza = zzas.zza(this.zzd.prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zzf).build()));
                    zzaiVar.zzc = 1;
                    obj = zza.await(zzaiVar);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                }
                return obj;
            }
        }
        zzaiVar = new zzai(this, aVar);
        Object obj2 = zzaiVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzaiVar.zzc;
        if (i10 == 0) {
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r7 != r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r7 != r1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, cs.a aVar) {
        zzaj zzajVar;
        int i10;
        if (aVar instanceof zzaj) {
            zzajVar = (zzaj) aVar;
            int i11 = zzajVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzajVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzajVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzajVar.zzc;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            i.b(obj);
                            return ((StandardIntegrityManager.StandardIntegrityToken) obj).token();
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = zzajVar.zzd;
                    i.b(obj);
                } else {
                    i.b(obj);
                    t zzf = zzf();
                    zzajVar.zzd = str;
                    zzajVar.zzc = 1;
                    obj = zzf.await(zzajVar);
                }
                n0 zza = zzas.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
                zzajVar.zzd = null;
                zzajVar.zzc = 2;
                obj = zza.await(zzajVar);
            }
        }
        zzajVar = new zzaj(this, aVar);
        Object obj2 = zzajVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzajVar.zzc;
        if (i10 == 0) {
        }
        n0 zza2 = zzas.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj2).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzajVar.zzd = null;
        zzajVar.zzc = 2;
        obj2 = zza2.await(zzajVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        if (r2.zze(r0) != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(@NotNull String str, @NotNull cs.a aVar) {
        zzah zzahVar;
        int i10;
        zzap zzapVar;
        if (aVar instanceof zzah) {
            zzahVar = (zzah) aVar;
            int i11 = zzahVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzahVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzahVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzahVar.zzc;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                i.b(obj);
                                return obj;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = zzahVar.zze;
                        zzapVar = zzahVar.zzd;
                        i.b(obj);
                        zzahVar.zzd = null;
                        zzahVar.zze = null;
                        zzahVar.zzc = 3;
                        Object zzj = zzapVar.zzj(str, zzahVar);
                        if (zzj != aVar2) {
                            return zzj;
                        }
                        return aVar2;
                    }
                    str = zzahVar.zze;
                    zzapVar = zzahVar.zzd;
                    try {
                        i.b(obj);
                        return obj;
                    } catch (Exception unused) {
                    }
                } else {
                    i.b(obj);
                    try {
                        zzahVar.zzd = this;
                        zzahVar.zze = str;
                        zzahVar.zzc = 1;
                        Object zzj2 = zzj(str, zzahVar);
                        if (zzj2 != aVar2) {
                            return zzj2;
                        }
                    } catch (Exception unused2) {
                        zzapVar = this;
                    }
                    return aVar2;
                }
                zzahVar.zzd = zzapVar;
                zzahVar.zze = str;
                zzahVar.zzc = 2;
            }
        }
        zzahVar = new zzah(this, aVar);
        Object obj2 = zzahVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzahVar.zzc;
        if (i10 == 0) {
        }
        zzahVar.zzd = zzapVar;
        zzahVar.zze = str;
        zzahVar.zzc = 2;
    }

    public final Object zzd(long j10, @NotNull cs.a aVar) {
        this.zzf = j10;
        return Unit.f21786a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
    
        if (kotlin.Unit.f21786a == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #0 {all -> 0x00af, blocks: (B:19:0x004e, B:21:0x0058, B:24:0x005e), top: B:18:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x00af, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00af, blocks: (B:19:0x004e, B:21:0x0058, B:24:0x005e), top: B:18:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(@NotNull cs.a aVar) {
        zzam zzamVar;
        int i10;
        zzap zzapVar;
        a aVar2;
        try {
            if (aVar instanceof zzam) {
                zzamVar = (zzam) aVar;
                int i11 = zzamVar.zzd;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    zzamVar.zzd = i11 - Integer.MIN_VALUE;
                    Object obj = zzamVar.zzb;
                    ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                    i10 = zzamVar.zzd;
                    if (i10 == 0) {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                i.b(obj);
                                return Unit.f21786a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj2 = zzamVar.zza;
                        zzapVar = zzamVar.zze;
                        i.b(obj);
                        aVar2 = obj2;
                    } else {
                        i.b(obj);
                        a aVar4 = this.zzg;
                        zzamVar.zze = this;
                        zzamVar.zza = aVar4;
                        zzamVar.zzd = 1;
                        if (aVar4.a(zzamVar) != aVar3) {
                            zzapVar = this;
                            aVar2 = aVar4;
                        }
                        return aVar3;
                    }
                    if (Intrinsics.a(zzapVar.zze, zzat.zza)) {
                        return Unit.f21786a;
                    }
                    zzapVar.zze = zzat.zzb;
                    Unit unit = Unit.f21786a;
                    aVar2.b(null);
                    zzdc zzdcVar = zzapVar.zzc;
                    zzdcVar.zzc(zzdcVar.zzd());
                    zzdcVar.zzb(2);
                    zzdf zzf = zzdcVar.zzf(38);
                    zzapVar.zza = r1.a();
                    h.c(zzapVar.zzb, null, new zzao(zzapVar, zzf, null), 3);
                    zzamVar.zze = null;
                    zzamVar.zza = null;
                    zzamVar.zzd = 2;
                    if (!zzapVar.zzh) {
                        new Timer().schedule(new zzak(zzapVar), 28800000L, 28800000L);
                        zzapVar.zzh = true;
                    }
                }
            }
            if (Intrinsics.a(zzapVar.zze, zzat.zza)) {
            }
        } finally {
            aVar2.b(null);
        }
        zzamVar = new zzam(this, aVar);
        Object obj3 = zzamVar.zzb;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzamVar.zzd;
        if (i10 == 0) {
        }
    }

    @NotNull
    public final t zzf() {
        t tVar = this.zza;
        if (tVar != null) {
            return tVar;
        }
        return null;
    }
}
