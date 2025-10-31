package com.google.android.gms.internal.p002firebaseauthapi;

import mb.j;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public class zzaib implements zzadt<zzaib> {
    private static final String zza = "zzaib";
    private String zzb;
    private String zzc;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadt
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzaib zza(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.zzb = j.a(jSONObject.optString("idToken", null));
            this.zzc = j.a(jSONObject.optString("refreshToken", null));
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw zzaid.zza(e10, zza, str);
        }
    }

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }
}
