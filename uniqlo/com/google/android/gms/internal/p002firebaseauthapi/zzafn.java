package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Log;
import com.google.android.gms.common.internal.j;
import com.google.android.gms.common.internal.r;
import org.json.JSONObject;
import pe.b;
import pe.d;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public class zzafn implements zzadq {
    private static final String zza = "zzafn";
    private final String zzb;
    private final String zzc;
    private final d zzd;
    private final String zze;
    private final String zzf;

    static {
        String[] strArr = new String[0];
        if (strArr.length != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str);
            }
            sb2.append("] ");
        }
        new j(zza, null);
        for (int i10 = 2; i10 <= 7 && !Log.isLoggable(zza, i10); i10++) {
        }
    }

    public zzafn(d dVar, String str, String str2) {
        r.j(dVar);
        this.zzd = dVar;
        String str3 = dVar.f27399a;
        r.f(str3);
        this.zzb = str3;
        String str4 = dVar.f27401c;
        r.f(str4);
        this.zzc = str4;
        this.zze = str;
        this.zzf = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadq
    public final String zza() {
        b bVar;
        String str;
        String str2 = this.zzc;
        int i10 = b.f27391c;
        r.f(str2);
        String str3 = null;
        try {
            bVar = new b(str2);
        } catch (IllegalArgumentException unused) {
            bVar = null;
        }
        if (bVar != null) {
            str = bVar.f27392a;
        } else {
            str = null;
        }
        if (bVar != null) {
            str3 = bVar.f27393b;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.zzb);
        if (str != null) {
            jSONObject.put("oobCode", str);
        }
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.zze;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        String str5 = this.zzf;
        if (str5 != null) {
            zzaid.zza(jSONObject, "captchaResp", str5);
        } else {
            zzaid.zza(jSONObject);
        }
        return jSONObject.toString();
    }

    public final d zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzf;
    }
}
