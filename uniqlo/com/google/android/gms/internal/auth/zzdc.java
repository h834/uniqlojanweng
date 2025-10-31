package com.google.android.gms.internal.auth;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public abstract class zzdc {
    public static final /* synthetic */ int zzd = 0;
    private static volatile zzda zze = null;
    private static volatile boolean zzf = false;
    final zzcz zzb;
    final String zzc;
    private final Object zzj;
    private volatile int zzk = -1;
    private volatile Object zzl;
    private final boolean zzm;
    private static final Object zza = new Object();
    private static final AtomicReference zzg = new AtomicReference();
    private static final zzde zzh = new zzde(new Object() { // from class: com.google.android.gms.internal.auth.zzcu
    }, null);
    private static final AtomicInteger zzi = new AtomicInteger();

    public /* synthetic */ zzdc(zzcz zzczVar, String str, Object obj, boolean z10, zzdb zzdbVar) {
        if (zzczVar.zzb != null) {
            this.zzb = zzczVar;
            this.zzc = str;
            this.zzj = obj;
            this.zzm = true;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context context) {
        if (zze == null) {
            Object obj = zza;
            synchronized (obj) {
                if (zze == null) {
                    synchronized (obj) {
                        zzda zzdaVar = zze;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzdaVar == null || zzdaVar.zza() != context) {
                            zzcg.zzd();
                            zzdd.zzc();
                            zzco.zze();
                            zze = new zzcd(context, zzdn.zza(new zzdj() { // from class: com.google.android.gms.internal.auth.zzct
                                @Override // com.google.android.gms.internal.auth.zzdj
                                public final Object zza() {
                                    Context context2 = context;
                                    int i10 = zzdc.zzd;
                                    return zzcp.zza(context2);
                                }
                            }));
                            zzi.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    public abstract Object zza(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:43:0x009f A[Catch: all -> 0x00d9, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:22:0x0066, B:24:0x0070, B:27:0x00a1, B:29:0x00b1, B:31:0x00c5, B:32:0x00c8, B:33:0x00cc, B:34:0x0079, B:36:0x007f, B:39:0x0091, B:41:0x0097, B:43:0x009f, B:44:0x008f, B:48:0x0056, B:49:0x00d1, B:50:0x00d6, B:51:0x00d7), top: B:11:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb() {
        zzcl zza2;
        Object obj;
        String str;
        Object zzb;
        if (!this.zzm && this.zzc == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i10 = zzi.get();
        if (this.zzk < i10) {
            synchronized (this) {
                if (this.zzk < i10) {
                    zzda zzdaVar = zze;
                    if (zzdaVar != null) {
                        zzcz zzczVar = this.zzb;
                        boolean z10 = zzczVar.zzf;
                        if (zzczVar.zzb != null) {
                            if (zzcq.zza(zzdaVar.zza(), this.zzb.zzb)) {
                                boolean z11 = this.zzb.zzh;
                                zza2 = zzcg.zza(zzdaVar.zza().getContentResolver(), this.zzb.zzb, new Runnable() { // from class: com.google.android.gms.internal.auth.zzcs
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        zzdc.zzd();
                                    }
                                });
                            } else {
                                zza2 = null;
                            }
                        } else {
                            Context zza3 = zzdaVar.zza();
                            String str2 = this.zzb.zza;
                            zza2 = zzdd.zza(zza3, null, new Runnable() { // from class: com.google.android.gms.internal.auth.zzcs
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zzdc.zzd();
                                }
                            });
                        }
                        if (zza2 != null && (zzb = zza2.zzb(zzc())) != null) {
                            obj = zza(zzb);
                        } else {
                            obj = null;
                        }
                        if (obj == null) {
                            if (!this.zzb.zze) {
                                zzco zza4 = zzco.zza(zzdaVar.zza());
                                if (this.zzb.zze) {
                                    str = null;
                                } else {
                                    str = this.zzc;
                                }
                                String zzb2 = zza4.zzb(str);
                                if (zzb2 != null) {
                                    obj = zza(zzb2);
                                    if (obj == null) {
                                        obj = this.zzj;
                                    }
                                }
                            }
                            obj = null;
                            if (obj == null) {
                            }
                        }
                        zzdh zzdhVar = (zzdh) zzdaVar.zzb().zza();
                        if (zzdhVar.zzb()) {
                            zzci zzciVar = (zzci) zzdhVar.zza();
                            zzcz zzczVar2 = this.zzb;
                            String zza5 = zzciVar.zza(zzczVar2.zzb, null, zzczVar2.zzd, this.zzc);
                            if (zza5 == null) {
                                obj = this.zzj;
                            } else {
                                obj = zza(zza5);
                            }
                        }
                        this.zzl = obj;
                        this.zzk = i10;
                    } else {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                }
            }
        }
        return this.zzl;
    }

    public final String zzc() {
        String str = this.zzb.zzd;
        return this.zzc;
    }
}
