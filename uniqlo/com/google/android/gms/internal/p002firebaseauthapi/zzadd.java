package com.google.android.gms.internal.p002firebaseauthapi;

import ac.g;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import qe.a1;
import qe.c1;
import qe.d1;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzadd extends zzady<String, v0> {
    private final String zzu;
    private final String zzv;

    public zzadd(String str, String str2) {
        super(4);
        r.g("code cannot be null or empty", str);
        this.zzu = str;
        this.zzv = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return "verifyPasswordResetCode";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzady
    public final void zzb() {
        zzagv zzagvVar = this.zzm;
        if (zzagvVar.zzg()) {
            zzagvVar.zzc();
        } else {
            zzagvVar.zzb();
        }
        zzagvVar.zzb();
        char c10 = 3;
        if (zzagvVar.zzh()) {
            String zzd = zzagvVar.zzd();
            zzd.getClass();
            char c11 = 65535;
            char c12 = 5;
            switch (zzd.hashCode()) {
                case -1874510116:
                    if (zzd.equals("REVERT_SECOND_FACTOR_ADDITION")) {
                        c11 = 0;
                        break;
                    }
                    break;
                case -1452371317:
                    if (zzd.equals("PASSWORD_RESET")) {
                        c11 = 1;
                        break;
                    }
                    break;
                case -1341836234:
                    if (zzd.equals("VERIFY_EMAIL")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case -1099157829:
                    if (zzd.equals("VERIFY_AND_CHANGE_EMAIL")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case 870738373:
                    if (zzd.equals("EMAIL_SIGNIN")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case 970484929:
                    if (zzd.equals("RECOVER_EMAIL")) {
                        c11 = 5;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    c12 = 6;
                    break;
                case 1:
                    c12 = 0;
                    break;
                case 2:
                    c12 = 1;
                    break;
                case 3:
                    break;
                case 4:
                    c12 = 4;
                    break;
                case 5:
                    c12 = 2;
                    break;
                default:
                    c12 = 3;
                    break;
            }
            if (c12 != 4 && c12 != 3) {
                if (zzagvVar.zzf()) {
                    new c1(zzagvVar.zzb(), g.H(zzagvVar.zza()));
                } else if (zzagvVar.zzg()) {
                    new a1(zzagvVar.zzc(), zzagvVar.zzb());
                } else if (zzagvVar.zze()) {
                    new d1(zzagvVar.zzb());
                }
            }
            c10 = c12;
        }
        if (c10 != 0) {
            zza(new Status(17499, null, null, null));
        } else {
            zzb(this.zzm.zzb());
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zzd(this.zzu, this.zzv, this.zzb);
    }
}
