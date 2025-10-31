package com.google.android.recaptcha.internal;

import android.content.Context;
import android.webkit.WebView;
import cs.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import ws.r1;
import ws.t;
import ws.u;
import yr.h;
import yr.i;
import zr.z;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgv extends zze {
    public t zza;
    public zzdv zzb;

    @NotNull
    private final WebView zzc;

    @NotNull
    private final Context zzd;

    @NotNull
    private final zzbv zze;

    @NotNull
    private final zzdc zzf;

    @NotNull
    private final zzdq zzg;

    @NotNull
    private final Map zzh = zzgw.zza();

    @NotNull
    private final Map zzi = new LinkedHashMap();

    @NotNull
    private final zzgz zzj = zzgz.zzc();

    @NotNull
    private final zzgo zzk;

    @NotNull
    private final zzdc zzl;
    private zzdf zzm;

    @NotNull
    private final zzbo zzn;

    public zzgv(@NotNull WebView webView, @NotNull Context context, @NotNull zzbv zzbvVar, @NotNull zzdc zzdcVar, @NotNull zzbo zzboVar, @NotNull zzdq zzdqVar) {
        this.zzc = webView;
        this.zzd = context;
        this.zze = zzbvVar;
        this.zzf = zzdcVar;
        this.zzn = zzboVar;
        this.zzg = zzdqVar;
        zzgo zzgoVar = new zzgo(this);
        this.zzk = zzgoVar;
        zzdc zza = zzdcVar.zza();
        zza.zzc(zzdcVar.zzd());
        this.zzl = zza;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(zzgoVar, "RN");
        webView.setWebViewClient(new zzgp(this));
    }

    public static final /* synthetic */ void zzv(zzgv zzgvVar, String str) {
        zzgvVar.zzm = zzgvVar.zzl.zzf(26);
        try {
            zzgvVar.zzc.loadDataWithBaseURL(zzgvVar.zze.zza(), str, "text/html", "utf-8", null);
        } catch (Exception unused) {
            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zzU, null);
            zzdf zzdfVar = zzgvVar.zzm;
            if (zzdfVar != null) {
                zzdfVar.zzb(zzbjVar);
            }
            zzgvVar.zzm = null;
            zzgvVar.zzu().h0(zzbjVar);
        }
    }

    @Override // com.google.android.recaptcha.internal.zze
    @NotNull
    public final zzdf zza(@NotNull String str) {
        zzdc zzdcVar = this.zzf;
        zzdcVar.zzc(str);
        return zzdcVar.zzf(33);
    }

    @Override // com.google.android.recaptcha.internal.zze
    @NotNull
    public final zzdf zzb() {
        zzdc zzdcVar = this.zzf;
        zzdcVar.zzc(zzdcVar.zzd());
        return zzdcVar.zzf(32);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzd(@NotNull String str, @NotNull a aVar) {
        zzpv zzf = zzpw.zzf();
        zzf.zzd(str);
        return zzf.zzj();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(@NotNull String str, @NotNull a aVar) {
        zzgs zzgsVar;
        int i10;
        zzgv zzgvVar;
        t tVar;
        if (aVar instanceof zzgs) {
            zzgsVar = (zzgs) aVar;
            int i11 = zzgsVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzgsVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzgsVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzgsVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        str = zzgsVar.zze;
                        zzgvVar = zzgsVar.zzd;
                        try {
                            i.b(obj);
                        } catch (Exception e10) {
                            e = e10;
                            zzbj zza = zzf.zza(e, new zzbj(zzbh.zzb, zzbg.zzW, e.getClass().getSimpleName()));
                            tVar = (t) zzgvVar.zzi.remove(str);
                            if (tVar != null) {
                            }
                            h.a aVar3 = h.f37737b;
                            return i.a(zza);
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    try {
                        u a10 = r1.a();
                        this.zzi.put(str, a10);
                        zzqw zzf = zzqx.zzf();
                        zzf.zzd(str);
                        byte[] zzd = ((zzqx) zzf.zzj()).zzd();
                        ws.h.c(this.zzn.zzb(), null, new zzgt(this, zzhz.zzh().zzi(zzd, 0, zzd.length), null), 3);
                        zzgsVar.zzd = this;
                        zzgsVar.zze = str;
                        zzgsVar.zzc = 1;
                        obj = a10.await(zzgsVar);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                        zzgvVar = this;
                    } catch (Exception e11) {
                        e = e11;
                        zzgvVar = this;
                        zzbj zza2 = zzf.zza(e, new zzbj(zzbh.zzb, zzbg.zzW, e.getClass().getSimpleName()));
                        tVar = (t) zzgvVar.zzi.remove(str);
                        if (tVar != null) {
                            tVar.h0(zza2);
                        }
                        h.a aVar32 = h.f37737b;
                        return i.a(zza2);
                    }
                }
                zzpw zzpwVar = (zzpw) obj;
                zzpv zzpvVar = (zzpv) zzpwVar.zzq();
                zzpz zzf2 = zzqa.zzf();
                zzf2.zzd(zzpwVar.zzJ());
                zzpvVar.zzp(zzf2);
                zzpx zzf3 = zzpy.zzf();
                zzf3.zzd(zzpwVar.zzj());
                zzf3.zze(zzpwVar.zzK());
                zzpvVar.zzq(zzf3);
                h.a aVar4 = h.f37737b;
                return zzpvVar.zzj();
            }
        }
        zzgsVar = new zzgs(this, aVar);
        Object obj2 = zzgsVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzgsVar.zzc;
        if (i10 == 0) {
        }
        zzpw zzpwVar2 = (zzpw) obj2;
        zzpv zzpvVar2 = (zzpv) zzpwVar2.zzq();
        zzpz zzf22 = zzqa.zzf();
        zzf22.zzd(zzpwVar2.zzJ());
        zzpvVar2.zzp(zzf22);
        zzpx zzf32 = zzpy.zzf();
        zzf32.zzd(zzpwVar2.zzj());
        zzf32.zze(zzpwVar2.zzK());
        zzpvVar2.zzq(zzf32);
        h.a aVar42 = h.f37737b;
        return zzpvVar2.zzj();
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzg(@NotNull zzbj zzbjVar, @NotNull a aVar) {
        if (Intrinsics.a(zzbjVar.zza(), zzbg.zzb)) {
            zzdf zzdfVar = this.zzm;
            if (zzdfVar != null) {
                zzdfVar.zzb(zzbjVar);
            }
            this.zzm = null;
        }
        return Unit.f21786a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(@NotNull zzpq zzpqVar, @NotNull a aVar) {
        zzgu zzguVar;
        int i10;
        try {
            if (aVar instanceof zzgu) {
                zzguVar = (zzgu) aVar;
                int i11 = zzguVar.zzc;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    zzguVar.zzc = i11 - Integer.MIN_VALUE;
                    Object obj = zzguVar.zza;
                    ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = zzguVar.zzc;
                    if (i10 == 0) {
                        if (i10 == 1) {
                            i.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        i.b(obj);
                        this.zzb = zzy(zzpqVar, new zzcb(zzpqVar.zzf()));
                        this.zza = r1.a();
                        new Integer(zzu().hashCode());
                        this.zzj.zzd();
                        this.zzj.zze();
                        ws.h.c(this.zzn.zza(), null, new zzgr(this, zzpqVar, null), 3);
                        new Integer(zzu().hashCode());
                        t zzu = zzu();
                        zzguVar.zzc = 1;
                        if (zzu.await(zzguVar) == aVar2) {
                            return aVar2;
                        }
                    }
                    Unit unit = Unit.f21786a;
                    h.a aVar3 = h.f37737b;
                    return unit;
                }
            }
            if (i10 == 0) {
            }
            Unit unit2 = Unit.f21786a;
            h.a aVar32 = h.f37737b;
            return unit2;
        } catch (Exception e10) {
            e10.getMessage();
            zzbj zza = zzf.zza(e10, new zzbj(zzbh.zzb, zzbg.zzV, e10.getClass().getSimpleName()));
            h.a aVar4 = h.f37737b;
            return i.a(zza);
        }
        zzguVar = new zzgu(this, aVar);
        Object obj2 = zzguVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzguVar.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzi(@NotNull String str, long j10, @NotNull Exception exc, @NotNull a aVar) {
        t tVar = (t) this.zzi.remove(str);
        if (tVar != null) {
            tVar.h0(exc);
        }
        return Unit.f21786a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzj(@NotNull Exception exc, @NotNull a aVar) {
        Long zza = this.zzk.zza();
        if ((exc instanceof TimeoutCancellationException) && zza == null) {
            return new zzbj(zzbh.zzc, zzbg.zzH, null);
        }
        return zzf.zza(exc, new zzbj(zzbh.zzb, zzbg.zzV, exc.getClass().getSimpleName()));
    }

    @NotNull
    public final WebView zzm() {
        return this.zzc;
    }

    @NotNull
    public final zzdq zzp() {
        return this.zzg;
    }

    @NotNull
    public final zzgo zzq() {
        return this.zzk;
    }

    @NotNull
    public final t zzu() {
        t tVar = this.zza;
        if (tVar != null) {
            return tVar;
        }
        return null;
    }

    @NotNull
    public final zzea zzy(@NotNull zzpq zzpqVar, @NotNull zzcb zzcbVar) {
        zzed zzedVar = new zzed(this.zzc, this.zzn.zzb());
        zzgf zzgfVar = new zzgf();
        zzgfVar.zzb(z.N(zzpqVar.zzN()));
        zzem zzemVar = new zzem(zzedVar, zzcbVar, new zzbu());
        zzgg zzggVar = new zzgg(zzgfVar, new zzgd());
        zzemVar.zze(3, this.zzd);
        zzemVar.zze(5, zzgm.class.getMethod("cs", new Object[0].getClass()));
        zzemVar.zze(6, new zzgh(this.zzd));
        zzemVar.zze(7, new zzgj());
        zzemVar.zze(8, new zzgn(this.zzd));
        zzemVar.zze(9, new zzgk(this.zzd));
        zzemVar.zze(10, new zzgi(this.zzd));
        return new zzea(this.zzn.zzd(), zzemVar, zzggVar, zzdu.zza());
    }
}
