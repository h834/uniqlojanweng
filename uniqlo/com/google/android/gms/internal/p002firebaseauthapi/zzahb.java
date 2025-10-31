package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzahb implements zzadq {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzj;
    private boolean zzh = true;
    private zzahq zzg = new zzahq();
    private zzahq zzi = new zzahq();

    @NonNull
    public final zzahb zza(String str) {
        r.f(str);
        this.zzi.zzb().add(str);
        return this;
    }

    @NonNull
    public final zzahb zzb(String str) {
        if (str == null) {
            this.zzg.zzb().add("DISPLAY_NAME");
        } else {
            this.zzb = str;
        }
        return this;
    }

    @NonNull
    public final zzahb zzc(String str) {
        if (str == null) {
            this.zzg.zzb().add("EMAIL");
        } else {
            this.zzc = str;
        }
        return this;
    }

    @NonNull
    public final zzahb zzd(String str) {
        r.f(str);
        this.zza = str;
        return this;
    }

    @NonNull
    public final zzahb zze(String str) {
        r.f(str);
        this.zze = str;
        return this;
    }

    @NonNull
    public final zzahb zzf(String str) {
        if (str == null) {
            this.zzg.zzb().add("PASSWORD");
        } else {
            this.zzd = str;
        }
        return this;
    }

    @NonNull
    public final zzahb zzg(String str) {
        if (str == null) {
            this.zzg.zzb().add("PHOTO_URL");
        } else {
            this.zzf = str;
        }
        return this;
    }

    @NonNull
    public final zzahb zzh(String str) {
        this.zzj = str;
        return this;
    }

    public final boolean zzi(String str) {
        r.f(str);
        return this.zzg.zzb().contains(str);
    }

    public final String zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zza() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("returnSecureToken", this.zzh);
        if (!this.zzi.zzb().isEmpty()) {
            List<String> zzb = this.zzi.zzb();
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < zzb.size(); i10++) {
                jSONArray.put(zzb.get(i10));
            }
            jSONObject.put("deleteProvider", jSONArray);
        }
        List<String> zzb2 = this.zzg.zzb();
        int size = zzb2.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < zzb2.size(); i11++) {
            String str = zzb2.get(i11);
            str.getClass();
            int i12 = 2;
            char c10 = 65535;
            switch (str.hashCode()) {
                case -333046776:
                    if (str.equals("DISPLAY_NAME")) {
                        c10 = 0;
                    }
                    switch (c10) {
                        case 0:
                            break;
                        case 1:
                            i12 = 1;
                            break;
                        case 2:
                            i12 = 4;
                            break;
                        case 3:
                            i12 = 5;
                            break;
                        default:
                            i12 = 0;
                            break;
                    }
                    iArr[i11] = i12;
                case 66081660:
                    if (str.equals("EMAIL")) {
                        c10 = 1;
                    }
                    switch (c10) {
                    }
                    iArr[i11] = i12;
                    break;
                case 1939891618:
                    if (str.equals("PHOTO_URL")) {
                        c10 = 2;
                    }
                    switch (c10) {
                    }
                    iArr[i11] = i12;
                    break;
                case 1999612571:
                    if (str.equals("PASSWORD")) {
                        c10 = 3;
                    }
                    switch (c10) {
                    }
                    iArr[i11] = i12;
                    break;
                default:
                    switch (c10) {
                    }
                    iArr[i11] = i12;
                    break;
            }
        }
        if (size > 0) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i13 = 0; i13 < size; i13++) {
                jSONArray2.put(iArr[i13]);
            }
            jSONObject.put("deleteAttribute", jSONArray2);
        }
        String str2 = this.zza;
        if (str2 != null) {
            jSONObject.put("idToken", str2);
        }
        String str3 = this.zzc;
        if (str3 != null) {
            jSONObject.put("email", str3);
        }
        String str4 = this.zzd;
        if (str4 != null) {
            jSONObject.put("password", str4);
        }
        String str5 = this.zzb;
        if (str5 != null) {
            jSONObject.put("displayName", str5);
        }
        String str6 = this.zzf;
        if (str6 != null) {
            jSONObject.put("photoUrl", str6);
        }
        String str7 = this.zze;
        if (str7 != null) {
            jSONObject.put("oobCode", str7);
        }
        String str8 = this.zzj;
        if (str8 != null) {
            jSONObject.put("tenantId", str8);
        }
        return jSONObject.toString();
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }
}
