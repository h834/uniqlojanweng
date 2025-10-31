package sa;

import android.text.TextUtils;
import com.google.android.gms.internal.gtm.zzav;
import com.google.android.gms.internal.gtm.zzbt;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzex;
import com.google.android.gms.internal.gtm.zzfs;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f30685a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f30686b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f30687c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f30688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f30689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f30690f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f30691i;

    public y(f fVar, HashMap hashMap, String str, long j10, boolean z10, boolean z11, String str2) {
        this.f30691i = fVar;
        this.f30685a = hashMap;
        this.f30686b = str;
        this.f30687c = j10;
        this.f30688d = z10;
        this.f30689e = z11;
        this.f30690f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        double d5;
        z zVar = this.f30691i.f30651d;
        synchronized (zVar) {
            z10 = zVar.f30695d;
            zVar.f30695d = false;
        }
        if (z10) {
            this.f30685a.put("sc", "start");
        }
        Map map = this.f30685a;
        a zzp = this.f30691i.zzp();
        com.google.android.gms.common.internal.r.i("getClientId can not be called from the main thread");
        String zzb = zzp.f30655d.zzi().zzb();
        if (zzb != null && TextUtils.isEmpty((CharSequence) map.get("cid"))) {
            map.put("cid", zzb);
        }
        String str = (String) this.f30685a.get("sf");
        if (str != null) {
            try {
                d5 = Double.parseDouble(str);
            } catch (NumberFormatException unused) {
                d5 = 100.0d;
            }
            if (zzfs.zzj(d5, (String) this.f30685a.get("cid"))) {
                this.f30691i.zzG("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(d5));
                return;
            }
        }
        this.f30691i.zzr();
        this.f30685a.remove("ate");
        this.f30685a.remove("adid");
        zzav zza = this.f30691i.zzu().zza();
        zzfs.zzg(this.f30685a, "an", zza.zzf());
        zzfs.zzg(this.f30685a, "av", zza.zzg());
        zzfs.zzg(this.f30685a, "aid", zza.zzd());
        zzfs.zzg(this.f30685a, "aiid", zza.zze());
        this.f30685a.put("v", "1");
        this.f30685a.put("_v", zzbt.zzb);
        zzfs.zzg(this.f30685a, "ul", this.f30691i.zzx().zza().zzd());
        zzfs.zzg(this.f30685a, "sr", this.f30691i.zzx().zzb());
        if (!this.f30686b.equals("transaction") && !this.f30686b.equals("item") && !this.f30691i.f30650c.zza()) {
            this.f30691i.zzz().zzc(this.f30685a, "Too many hits sent too quickly, rate limiting invoked");
            return;
        }
        long zza2 = zzfs.zza((String) this.f30685a.get("ht"));
        if (zza2 == 0) {
            zza2 = this.f30687c;
        }
        long j10 = zza2;
        if (this.f30688d) {
            this.f30691i.zzz().zzN("Dry run enabled. Would have sent hit", new zzex(this.f30691i, this.f30685a, j10, this.f30689e));
            return;
        }
        String str2 = (String) this.f30685a.get("cid");
        HashMap hashMap = new HashMap();
        zzfs.zzh(hashMap, "uid", this.f30685a);
        zzfs.zzh(hashMap, "an", this.f30685a);
        zzfs.zzh(hashMap, "aid", this.f30685a);
        zzfs.zzh(hashMap, "av", this.f30685a);
        zzfs.zzh(hashMap, "aiid", this.f30685a);
        com.google.android.gms.common.internal.r.j(str2);
        this.f30685a.put("_s", String.valueOf(this.f30691i.zzs().zza(new zzbx(0L, str2, this.f30690f, !TextUtils.isEmpty((CharSequence) this.f30685a.get("adid")), 0L, hashMap))));
        this.f30691i.zzs().zzh(new zzex(this.f30691i, this.f30685a, j10, this.f30689e));
    }
}
