package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaException;
import ft.a;
import ft.d;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import us.p;
import ws.h;
import ws.o1;
import yr.e;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzco {
    private static zzcx zzb;

    @NotNull
    public static final zzco zza = new zzco();

    @NotNull
    private static final String zzc = UUID.randomUUID().toString();

    @NotNull
    private static final a zzd = new d(false);

    @NotNull
    private static final zzbo zzf = new zzbo();

    @NotNull
    private static final zzl zze = new zzl(null, 1, null);

    static {
        int i10 = zzbb.zza;
        zzba.zzb(new zzbc(915034663, new zzbf(null, 1, null)), new zzbc(915034752, new zzeb()), new zzbc(915034668, new zzbk()));
    }

    private zzco() {
    }

    public static final /* synthetic */ zzcx zza(zzco zzcoVar, String str) {
        zzcx zzcxVar = zzb;
        if (zzcxVar == null) {
            return null;
        }
        if (!Intrinsics.a(zzcxVar.zze(), str)) {
            throw new zzbj(zzbh.zzd, zzbg.zzan, null);
        }
        return zzcxVar;
    }

    public static final Object zzg(@NotNull Application application, @NotNull String str, long j10, zzdq zzdqVar, @NotNull cs.a aVar) {
        return h.d(aVar, zzf.zzb().i(), new zzcc(application, str, j10, null, null));
    }

    @NotNull
    public static final Task zzh(@NotNull Application application, @NotNull String str, long j10) {
        return zzax.zza(h.a(zzf.zza(), new zzch(application, str, j10, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Application application, Function2 function2, cs.a aVar) {
        zzcn zzcnVar;
        int i10;
        zzdf zzdfVar;
        if (aVar instanceof zzcn) {
            zzcnVar = (zzcn) aVar;
            int i11 = zzcnVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcnVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzcnVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcnVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        zzdfVar = zzcnVar.zzd;
                        try {
                            i.b(obj);
                        } catch (zzbj e10) {
                            e = e10;
                            zzdfVar.zzb(e);
                            throw e.zzc();
                        } catch (Exception e11) {
                            e = e11;
                            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zza, e.getMessage());
                            zzdfVar.zzb(zzbjVar);
                            throw zzbjVar.zzc();
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    zzbv zzbvVar = new zzbv("https://www.recaptcha.net/recaptcha/api3");
                    zzbo zzboVar = zzf;
                    String uuid = UUID.randomUUID().toString();
                    zzdc zzdcVar = new zzdc(str, zzc, uuid, application, new zzdk(application, new zzdm(zzbvVar.zzc()), zzboVar.zza()), null);
                    zzdcVar.zzc(uuid);
                    zzdf zzf2 = zzdcVar.zzf(6);
                    try {
                        zzcnVar.zzd = zzf2;
                        zzcnVar.zzc = 1;
                        obj = function2.invoke(zzdcVar, zzcnVar);
                        if (obj != aVar2) {
                            zzdfVar = zzf2;
                        } else {
                            return aVar2;
                        }
                    } catch (zzbj e12) {
                        e = e12;
                        zzdfVar = zzf2;
                        zzdfVar.zzb(e);
                        throw e.zzc();
                    } catch (Exception e13) {
                        e = e13;
                        zzdfVar = zzf2;
                        zzbj zzbjVar2 = new zzbj(zzbh.zzb, zzbg.zza, e.getMessage());
                        zzdfVar.zzb(zzbjVar2);
                        throw zzbjVar2.zzc();
                    }
                }
                zzdfVar.zza();
                return obj;
            }
        }
        zzcnVar = new zzcn(this, aVar);
        Object obj2 = zzcnVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcnVar.zzc;
        if (i10 == 0) {
        }
        zzdfVar.zza();
        return obj2;
    }

    private final void zzj(String str) {
        try {
            zzpj zzj = zzpj.zzj(zzhz.zzh().zzj(str));
            int i10 = zzbb.zza;
            ((zzeb) e.a(zzci.zza).getValue()).zza(zzj);
        } catch (Exception e10) {
            throw new zzbj(zzbh.zzl, zzbg.zzao, e10.getMessage());
        }
    }

    private final boolean zzk(Application application) {
        int i10 = zzbb.zza;
        return zzbk.zzb(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(Application application, String str, long j10, zzdc zzdcVar, zzbv zzbvVar, WebView webView, zzdq zzdqVar, zzbo zzboVar, cs.a aVar) {
        zzcf zzcfVar;
        ds.a aVar2;
        int i10;
        String str2;
        char c10;
        zzco zzcoVar;
        zzdc zzdcVar2;
        zzbv zzbvVar2;
        zzdq zzdqVar2;
        Object obj;
        zzbl zzblVar;
        double d5;
        WebView webView2;
        Application application2;
        zzbo zzboVar2;
        Object d10;
        zzbv zzbvVar3;
        zzbo zzboVar3;
        zzdc zzdcVar3;
        String str3;
        zzpq zzpqVar;
        double d11;
        zzbl zzblVar2;
        CancellationException cancellationException;
        Object zzc2;
        zzpq zzpqVar2;
        Application application3;
        zzdc zzdcVar4;
        String str4;
        Throwable a10;
        Sequence<o1> children;
        if (aVar instanceof zzcf) {
            zzcfVar = (zzcf) aVar;
            int i11 = zzcfVar.zzk;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcfVar.zzk = i11 - Integer.MIN_VALUE;
                zzcf zzcfVar2 = zzcfVar;
                Object obj2 = zzcfVar2.zzi;
                aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzcfVar2.zzk;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                if (i10 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Throwable th2 = (Throwable) zzcfVar2.zza;
                                i.b(obj2);
                                throw th2;
                            }
                            zzpq zzpqVar3 = (zzpq) zzcfVar2.zzf;
                            zzbo zzboVar4 = (zzbo) zzcfVar2.zze;
                            zzbv zzbvVar4 = (zzbv) zzcfVar2.zzd;
                            zzdc zzdcVar5 = (zzdc) zzcfVar2.zzc;
                            String str5 = (String) zzcfVar2.zzb;
                            Application application4 = (Application) zzcfVar2.zza;
                            i.b(obj2);
                            zzc2 = ((yr.h) obj2).f37738a;
                            zzdcVar4 = zzdcVar5;
                            str4 = str5;
                            cancellationException = null;
                            zzpqVar2 = zzpqVar3;
                            zzboVar3 = zzboVar4;
                            application3 = application4;
                            zzbvVar3 = zzbvVar4;
                            a10 = yr.h.a(zzc2);
                            if (a10 != null) {
                                return new zzcx(application3, zze, str4, zzboVar3, zzbvVar3, zzpqVar2, zzdcVar4, new zzbl(application3), new zzds());
                            }
                            CoroutineContext i12 = zzboVar3.zzd().i();
                            o1.b bVar = o1.b.f34963a;
                            o1 o1Var = (o1) i12.get(bVar);
                            if (o1Var != null && (children = o1Var.getChildren()) != null) {
                                Iterator<o1> it = children.iterator();
                                while (it.hasNext()) {
                                    it.next().cancel(cancellationException);
                                }
                            }
                            CoroutineContext i13 = zzboVar3.zzd().i();
                            o1 o1Var2 = (o1) i13.get(bVar);
                            if (o1Var2 != null) {
                                List e10 = p.e(o1Var2.getChildren());
                                zzcfVar2.zza = a10;
                                zzcfVar2.zzb = cancellationException;
                                zzcfVar2.zzc = cancellationException;
                                zzcfVar2.zzd = cancellationException;
                                zzcfVar2.zze = cancellationException;
                                zzcfVar2.zzf = cancellationException;
                                zzcfVar2.zzk = 4;
                                if (ws.d.b(e10, zzcfVar2) != aVar2) {
                                    throw a10;
                                }
                                return aVar2;
                            }
                            throw new IllegalStateException(("Current context doesn't contain Job in it: " + i13).toString());
                        }
                        double d12 = zzcfVar2.zzh;
                        zzpq zzpqVar4 = (zzpq) zzcfVar2.zzg;
                        zzbl zzblVar3 = (zzbl) zzcfVar2.zzf;
                        zzboVar3 = (zzbo) zzcfVar2.zze;
                        zzbvVar3 = (zzbv) zzcfVar2.zzd;
                        zzdc zzdcVar6 = (zzdc) zzcfVar2.zzc;
                        str3 = (String) zzcfVar2.zzb;
                        Application application5 = (Application) zzcfVar2.zza;
                        i.b(obj2);
                        zzblVar2 = zzblVar3;
                        c10 = 1;
                        zzdcVar3 = zzdcVar6;
                        application2 = application5;
                        zzpqVar = zzpqVar4;
                        d11 = d12;
                        zzx zzxVar = new zzx(zzblVar2, application2, zzdcVar3.zza(), zzboVar3, null, 16, null);
                        zzl zzlVar = zze;
                        zze[] zzeVarArr = new zze[2];
                        zzeVarArr[0] = zzxVar;
                        zzeVarArr[c10] = (zzgv) obj2;
                        zzlVar.zze(zzeVarArr);
                        zzlVar.zza = zzdcVar3.zza();
                        zzcfVar2.zza = application2;
                        zzcfVar2.zzb = str3;
                        zzcfVar2.zzc = zzdcVar3;
                        zzcfVar2.zzd = zzbvVar3;
                        zzcfVar2.zze = zzboVar3;
                        zzcfVar2.zzf = zzpqVar;
                        cancellationException = null;
                        zzcfVar2.zzg = null;
                        zzcfVar2.zzk = 3;
                        zzc2 = zzlVar.zzc((long) d11, zzpqVar, zzcfVar2);
                        if (zzc2 != aVar2) {
                            zzpqVar2 = zzpqVar;
                            application3 = application2;
                            String str6 = str3;
                            zzdcVar4 = zzdcVar3;
                            str4 = str6;
                            a10 = yr.h.a(zzc2);
                            if (a10 != null) {
                            }
                        }
                        return aVar2;
                    }
                    double d13 = zzcfVar2.zzh;
                    zzbl zzblVar4 = zzcfVar2.zzl;
                    zzbo zzboVar5 = zzcfVar2.zzm;
                    zzdq zzdqVar3 = (zzdq) zzcfVar2.zzg;
                    WebView webView3 = (WebView) zzcfVar2.zzf;
                    zzbv zzbvVar5 = (zzbv) zzcfVar2.zze;
                    zzdcVar2 = (zzdc) zzcfVar2.zzd;
                    str2 = (String) zzcfVar2.zzc;
                    application2 = (Application) zzcfVar2.zzb;
                    zzco zzcoVar2 = (zzco) zzcfVar2.zza;
                    i.b(obj2);
                    zzblVar = zzblVar4;
                    zzdqVar2 = zzdqVar3;
                    zzbvVar2 = zzbvVar5;
                    zzcoVar = zzcoVar2;
                    c10 = 1;
                    d5 = d13;
                    webView2 = webView3;
                    obj = obj2;
                    zzboVar2 = zzboVar5;
                } else {
                    i.b(obj2);
                    double d14 = j10;
                    zzbl zzblVar5 = new zzbl(application);
                    zzcfVar2.zza = this;
                    zzcfVar2.zzb = application;
                    str2 = str;
                    zzcfVar2.zzc = str2;
                    zzcfVar2.zzd = zzdcVar;
                    zzcfVar2.zze = zzbvVar;
                    zzcfVar2.zzf = null;
                    zzcfVar2.zzg = zzdqVar;
                    zzcfVar2.zzm = zzboVar;
                    zzcfVar2.zzl = zzblVar5;
                    double d15 = d14 * 0.4d;
                    zzcfVar2.zzh = d15;
                    zzcfVar2.zzk = 1;
                    c10 = 1;
                    Object d16 = h.d(zzcfVar2, zzboVar.zza().i(), new zzck((long) (d14 * 0.6d), application, str, zzdcVar, zzblVar5, zzdqVar, zzbvVar, null));
                    if (d16 != aVar2) {
                        zzcoVar = this;
                        zzdcVar2 = zzdcVar;
                        zzbvVar2 = zzbvVar;
                        zzdqVar2 = zzdqVar;
                        obj = d16;
                        zzblVar = zzblVar5;
                        d5 = d15;
                        webView2 = null;
                        application2 = application;
                        zzboVar2 = zzboVar;
                    }
                    return aVar2;
                }
                zzpq zzpqVar5 = (zzpq) obj;
                zzcoVar.zzj(zzpqVar5.zzM());
                zzdc zza2 = zzdcVar2.zza();
                zzcfVar2.zza = application2;
                zzcfVar2.zzb = str2;
                zzcfVar2.zzc = zzdcVar2;
                zzcfVar2.zzd = zzbvVar2;
                zzcfVar2.zze = zzboVar2;
                zzcfVar2.zzf = zzblVar;
                zzcfVar2.zzg = zzpqVar5;
                zzcfVar2.zzm = null;
                zzcfVar2.zzl = null;
                zzcfVar2.zzh = d5;
                zzcfVar2.zzk = 2;
                zzbl zzblVar6 = zzblVar;
                double d17 = d5;
                d10 = h.d(zzcfVar2, zzboVar2.zzb().i(), new zzcg(webView2, application2, zzbvVar2, zza2, zzboVar2, zzdqVar2, null));
                if (d10 != aVar2) {
                    zzbvVar3 = zzbvVar2;
                    zzboVar3 = zzboVar2;
                    obj2 = d10;
                    zzdcVar3 = zzdcVar2;
                    str3 = str2;
                    zzpqVar = zzpqVar5;
                    d11 = d17;
                    zzblVar2 = zzblVar6;
                    zzx zzxVar2 = new zzx(zzblVar2, application2, zzdcVar3.zza(), zzboVar3, null, 16, null);
                    zzl zzlVar2 = zze;
                    zze[] zzeVarArr2 = new zze[2];
                    zzeVarArr2[0] = zzxVar2;
                    zzeVarArr2[c10] = (zzgv) obj2;
                    zzlVar2.zze(zzeVarArr2);
                    zzlVar2.zza = zzdcVar3.zza();
                    zzcfVar2.zza = application2;
                    zzcfVar2.zzb = str3;
                    zzcfVar2.zzc = zzdcVar3;
                    zzcfVar2.zzd = zzbvVar3;
                    zzcfVar2.zze = zzboVar3;
                    zzcfVar2.zzf = zzpqVar;
                    cancellationException = null;
                    zzcfVar2.zzg = null;
                    zzcfVar2.zzk = 3;
                    zzc2 = zzlVar2.zzc((long) d11, zzpqVar, zzcfVar2);
                    if (zzc2 != aVar2) {
                    }
                }
                return aVar2;
            }
        }
        zzcfVar = new zzcf(this, aVar);
        zzcf zzcfVar22 = zzcfVar;
        Object obj22 = zzcfVar22.zzi;
        aVar2 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcfVar22.zzk;
        if (i10 == 0) {
        }
        zzpq zzpqVar52 = (zzpq) obj;
        zzcoVar.zzj(zzpqVar52.zzM());
        zzdc zza22 = zzdcVar2.zza();
        zzcfVar22.zza = application2;
        zzcfVar22.zzb = str2;
        zzcfVar22.zzc = zzdcVar2;
        zzcfVar22.zzd = zzbvVar2;
        zzcfVar22.zze = zzboVar2;
        zzcfVar22.zzf = zzblVar;
        zzcfVar22.zzg = zzpqVar52;
        zzcfVar22.zzm = null;
        zzcfVar22.zzl = null;
        zzcfVar22.zzh = d5;
        zzcfVar22.zzk = 2;
        zzbl zzblVar62 = zzblVar;
        double d172 = d5;
        d10 = h.d(zzcfVar22, zzboVar2.zzb().i(), new zzcg(webView2, application2, zzbvVar2, zza22, zzboVar2, zzdqVar2, null));
        if (d10 != aVar2) {
        }
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(Application application, String str, long j10, zzbv zzbvVar, WebView webView, zzdq zzdqVar, zzbo zzboVar, zzdc zzdcVar, cs.a aVar) {
        zzcm zzcmVar;
        int i10;
        zzco zzcoVar;
        zzbh zzb2;
        zzbh zzbhVar;
        Application application2 = application;
        try {
            try {
                if (aVar instanceof zzcm) {
                    zzcmVar = (zzcm) aVar;
                    int i11 = zzcmVar.zzd;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        zzcmVar.zzd = i11 - Integer.MIN_VALUE;
                        zzcm zzcmVar2 = zzcmVar;
                        Object obj = zzcmVar2.zzb;
                        ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                        i10 = zzcmVar2.zzd;
                        if (i10 == 0) {
                            if (i10 == 1) {
                                Object obj2 = zzcmVar2.zza;
                                zzcoVar = zzcmVar2.zze;
                                try {
                                    i.b(obj);
                                    application2 = obj2;
                                } catch (zzbj e10) {
                                    e = e10;
                                    application2 = obj2;
                                    zzb2 = e.zzb();
                                    zzbhVar = zzbh.zzc;
                                    if (!Intrinsics.a(zzb2, zzbhVar)) {
                                    }
                                    throw e;
                                }
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            i.b(obj);
                            try {
                                zzdq zzdqVar2 = new zzdq(new zzbs(application2), new zzdo());
                                zzcmVar2.zze = this;
                                zzcmVar2.zza = application2;
                                zzcmVar2.zzd = 1;
                                obj = zzl(application, str, j10, zzdcVar, zzbvVar, null, zzdqVar2, zzboVar, zzcmVar2);
                                if (obj == aVar2) {
                                    return aVar2;
                                }
                                zzcoVar = this;
                            } catch (zzbj e11) {
                                e = e11;
                                zzcoVar = this;
                                zzb2 = e.zzb();
                                zzbhVar = zzbh.zzc;
                                if (!Intrinsics.a(zzb2, zzbhVar) && !zzcoVar.zzk(application2)) {
                                    throw new zzbj(zzbhVar, zzbg.zzap, null);
                                }
                                throw e;
                            }
                        }
                        zzcx zzcxVar = (zzcx) obj;
                        zzb = zzcxVar;
                        return zzcxVar;
                    }
                }
                zzcx zzcxVar2 = (zzcx) obj;
                zzb = zzcxVar2;
                return zzcxVar2;
            } catch (zzbj e12) {
                e = e12;
                zzb2 = e.zzb();
                zzbhVar = zzbh.zzc;
                if (!Intrinsics.a(zzb2, zzbhVar)) {
                }
                throw e;
            }
            if (i10 == 0) {
            }
        } catch (RecaptchaException e13) {
            throw e13;
        } catch (Exception e14) {
            throw new zzbj(zzbh.zzb, zzbg.zza, e14.getMessage());
        }
        zzcmVar = new zzcm(this, aVar);
        zzcm zzcmVar22 = zzcmVar;
        Object obj3 = zzcmVar22.zzb;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcmVar22.zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(@NotNull Application application, @NotNull String str, long j10, @NotNull zzbv zzbvVar, WebView webView, zzdq zzdqVar, @NotNull zzbo zzboVar, @NotNull cs.a aVar) {
        zzcd zzcdVar;
        Object obj;
        ds.a aVar2;
        int i10;
        Application application2;
        long j11;
        a aVar3;
        String str2;
        zzbv zzbvVar2;
        zzbo zzboVar2;
        a aVar4;
        try {
            if (aVar instanceof zzcd) {
                zzcdVar = (zzcd) aVar;
                int i11 = zzcdVar.zzf;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    zzcdVar.zzf = i11 - Integer.MIN_VALUE;
                    obj = zzcdVar.zzd;
                    aVar2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = zzcdVar.zzf;
                    if (i10 == 0) {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                aVar4 = (a) zzcdVar.zza;
                                try {
                                    i.b(obj);
                                    zzcx zzcxVar = (zzcx) obj;
                                    aVar4.b(null);
                                    return zzcxVar;
                                } catch (Throwable th2) {
                                    th = th2;
                                    aVar3 = aVar4;
                                    aVar3.b(null);
                                    throw th;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long j12 = zzcdVar.zzc;
                        Object obj2 = zzcdVar.zzb;
                        zzbo zzboVar3 = zzcdVar.zzi;
                        zzbv zzbvVar3 = zzcdVar.zzh;
                        String str3 = zzcdVar.zzg;
                        Application application3 = (Application) zzcdVar.zza;
                        i.b(obj);
                        zzboVar2 = zzboVar3;
                        zzbvVar2 = zzbvVar3;
                        application2 = application3;
                        aVar3 = obj2;
                        str2 = str3;
                        j11 = j12;
                    } else {
                        i.b(obj);
                        a aVar5 = zzd;
                        application2 = application;
                        zzcdVar.zza = application2;
                        zzcdVar.zzg = str;
                        zzcdVar.zzh = zzbvVar;
                        zzcdVar.zzi = zzboVar;
                        zzcdVar.zzb = aVar5;
                        j11 = j10;
                        zzcdVar.zzc = j11;
                        zzcdVar.zzf = 1;
                        if (aVar5.a(zzcdVar) != aVar2) {
                            aVar3 = aVar5;
                            str2 = str;
                            zzbvVar2 = zzbvVar;
                            zzboVar2 = zzboVar;
                        }
                        return aVar2;
                    }
                    zzco zzcoVar = zza;
                    zzce zzceVar = new zzce(str2, application2, j11, zzbvVar2, null, null, zzboVar2, null);
                    zzcdVar.zza = aVar3;
                    zzcdVar.zzg = null;
                    zzcdVar.zzh = null;
                    zzcdVar.zzi = null;
                    zzcdVar.zzb = null;
                    zzcdVar.zzf = 2;
                    obj = zzcoVar.zzi(str2, application2, zzceVar, zzcdVar);
                    if (obj != aVar2) {
                        aVar4 = aVar3;
                        zzcx zzcxVar2 = (zzcx) obj;
                        aVar4.b(null);
                        return zzcxVar2;
                    }
                    return aVar2;
                }
            }
            zzco zzcoVar2 = zza;
            zzce zzceVar2 = new zzce(str2, application2, j11, zzbvVar2, null, null, zzboVar2, null);
            zzcdVar.zza = aVar3;
            zzcdVar.zzg = null;
            zzcdVar.zzh = null;
            zzcdVar.zzi = null;
            zzcdVar.zzb = null;
            zzcdVar.zzf = 2;
            obj = zzcoVar2.zzi(str2, application2, zzceVar2, zzcdVar);
            if (obj != aVar2) {
            }
            return aVar2;
        } catch (Throwable th3) {
            th = th3;
            aVar3.b(null);
            throw th;
        }
        zzcdVar = new zzcd(this, aVar);
        obj = zzcdVar.zzd;
        aVar2 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzcdVar.zzf;
        if (i10 == 0) {
        }
    }
}
