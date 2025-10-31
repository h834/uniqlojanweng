package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import fe.f;
import java.net.URLConnection;
import java.util.concurrent.ExecutionException;
import oe.a;
import of.d;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzadu {
    private Context zza;
    private zzaen zzb;
    private String zzc;
    private final f zzd;
    private boolean zze;
    private String zzf;

    public zzadu(Context context, f fVar, String str) {
        this.zze = false;
        r.j(context);
        this.zza = context;
        r.j(fVar);
        this.zzd = fVar;
        this.zzc = String.format("Android/%s/%s", "Fallback", str);
    }

    private static String zza(f fVar) {
        a aVar = FirebaseAuth.getInstance(fVar).f9847s.get();
        if (aVar == null) {
            return null;
        }
        try {
            ne.a aVar2 = (ne.a) Tasks.await(aVar.a());
            if (aVar2.a() != null) {
                Log.w("LocalRequestInterceptor", "Error getting App Check token; using placeholder token instead. Error: ".concat(String.valueOf(aVar2.a())));
            }
            return aVar2.b();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("LocalRequestInterceptor", "Unexpected error getting App Check token: " + e10.getMessage());
            return null;
        }
    }

    private static String zzb(f fVar) {
        d dVar = FirebaseAuth.getInstance(fVar).f9848t.get();
        if (dVar != null) {
            try {
                return (String) Tasks.await(dVar.a());
            } catch (InterruptedException | ExecutionException e10) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + e10.getMessage());
            }
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzadu(f fVar, String str) {
        this(fVar.f13782a, fVar, str);
        fVar.a();
    }

    public final void zzb(String str) {
        this.zzf = str;
    }

    public final void zza(URLConnection uRLConnection) {
        String h;
        if (this.zze) {
            h = a0.f.h(this.zzc, "/FirebaseUI-Android");
        } else {
            h = a0.f.h(this.zzc, "/FirebaseCore-Android");
        }
        if (this.zzb == null) {
            this.zzb = new zzaen(this.zza);
        }
        uRLConnection.setRequestProperty("X-Android-Package", this.zzb.zzb());
        uRLConnection.setRequestProperty("X-Android-Cert", this.zzb.zza());
        uRLConnection.setRequestProperty("Accept-Language", zzadx.zza());
        uRLConnection.setRequestProperty("X-Client-Version", h);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.zzf);
        f fVar = this.zzd;
        fVar.a();
        uRLConnection.setRequestProperty("X-Firebase-GMPID", fVar.f13784c.f13795b);
        uRLConnection.setRequestProperty("X-Firebase-Client", zzb(this.zzd));
        String zza = zza(this.zzd);
        if (!TextUtils.isEmpty(zza)) {
            uRLConnection.setRequestProperty("X-Firebase-AppCheck", zza);
        }
        this.zzf = null;
    }

    public final void zza(String str) {
        this.zze = !TextUtils.isEmpty(str);
    }
}
