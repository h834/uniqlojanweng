package sa;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzez;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class f extends zzbs {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f30648a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f30649b;

    /* renamed from: c, reason: collision with root package name */
    public final zzez f30650c;

    /* renamed from: d, reason: collision with root package name */
    public final z f30651d;

    public f(zzbv zzbvVar, String str) {
        super(zzbvVar);
        HashMap hashMap = new HashMap();
        this.f30648a = hashMap;
        this.f30649b = new HashMap();
        if (str != null) {
            hashMap.put("&tid", str);
        }
        hashMap.put("useSecure", "1");
        hashMap.put("&a", Integer.toString(new Random().nextInt(a.e.API_PRIORITY_OTHER) + 1));
        this.f30650c = new zzez(60, 2000L, "tracking", zzC());
        this.f30651d = new z(this, zzbvVar);
    }

    public static void M(HashMap hashMap, HashMap hashMap2) {
        if (hashMap == null) {
            return;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            String d02 = d0(entry);
            if (d02 != null) {
                hashMap2.put(d02, (String) entry.getValue());
            }
        }
    }

    public static String d0(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        if (key.startsWith("&") && key.length() >= 2) {
            return entry.getKey().substring(1);
        }
        return null;
    }

    public final void C(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f30648a.put(str, str2);
    }

    public final void h(@NonNull HashMap hashMap) {
        boolean z10;
        ((mp.t) zzC()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        zzp().getClass();
        boolean z11 = zzp().f30642i;
        HashMap hashMap2 = new HashMap();
        M(this.f30648a, hashMap2);
        M(hashMap, hashMap2);
        String str = (String) this.f30648a.get("useSecure");
        int i10 = 1;
        if (str != null && !str.equalsIgnoreCase("true") && !str.equalsIgnoreCase("yes") && !str.equalsIgnoreCase("1") && (str.equalsIgnoreCase("false") || str.equalsIgnoreCase("no") || str.equalsIgnoreCase("0"))) {
            z10 = false;
        } else {
            z10 = true;
        }
        for (Map.Entry entry : this.f30649b.entrySet()) {
            String d02 = d0(entry);
            if (d02 != null && !hashMap2.containsKey(d02)) {
                hashMap2.put(d02, (String) entry.getValue());
            }
        }
        this.f30649b.clear();
        String str2 = (String) hashMap2.get("t");
        if (TextUtils.isEmpty(str2)) {
            zzz().zzc(hashMap2, "Missing hit type parameter");
            return;
        }
        String str3 = (String) hashMap2.get("tid");
        if (!TextUtils.isEmpty(str3)) {
            synchronized (this) {
                if ("screenview".equalsIgnoreCase(str2) || "pageview".equalsIgnoreCase(str2) || "appview".equalsIgnoreCase(str2) || TextUtils.isEmpty(str2)) {
                    String str4 = (String) this.f30648a.get("&a");
                    com.google.android.gms.common.internal.r.j(str4);
                    int parseInt = Integer.parseInt(str4) + 1;
                    if (parseInt < Integer.MAX_VALUE) {
                        i10 = parseInt;
                    }
                    this.f30648a.put("&a", Integer.toString(i10));
                }
            }
            v zzq = zzq();
            y yVar = new y(this, hashMap2, str2, currentTimeMillis, z11, z10, str3);
            zzq.getClass();
            zzq.f30682c.submit(yVar);
            return;
        }
        zzz().zzc(hashMap2, "Missing tracking id parameter");
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
        this.f30651d.zzX();
        String zza = zzB().zza();
        if (zza != null) {
            C("&an", zza);
        }
        String zzb = zzB().zzb();
        if (zzb != null) {
            C("&av", zzb);
        }
    }
}
