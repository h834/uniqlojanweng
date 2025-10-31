package com.google.android.gms.internal.p002firebaseauthapi;

import ag.x;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaff extends zzagt {
    private final String zza;
    private final String zzb;

    public zzaff(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzagt) {
            zzagt zzagtVar = (zzagt) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzagtVar.zzb()) : zzagtVar.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzagtVar.zza()) : zzagtVar.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.zza;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.zzb;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 ^ i10;
    }

    public final String toString() {
        return x.i("RecaptchaEnforcementState{provider=", this.zza, ", enforcementState=", this.zzb, "}");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzagt
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzagt
    public final String zzb() {
        return this.zza;
    }
}
