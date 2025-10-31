package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.RecaptchaActivity;
import fe.f;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaep {
    private final FirebaseAuth zza;
    private final Activity zzb;

    public zzaep(FirebaseAuth firebaseAuth, Activity activity) {
        this.zza = firebaseAuth;
        this.zzb = activity;
    }

    public final void zza() {
        String str;
        String str2;
        Intent intent = new Intent("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
        intent.setClass(this.zzb, RecaptchaActivity.class);
        intent.setPackage(this.zzb.getPackageName());
        f fVar = this.zza.f9830a;
        fVar.a();
        intent.putExtra("com.google.firebase.auth.KEY_API_KEY", fVar.f13784c.f13794a);
        FirebaseAuth firebaseAuth = this.zza;
        synchronized (firebaseAuth.f9837i) {
            str = firebaseAuth.f9838j;
        }
        if (!TextUtils.isEmpty(str)) {
            FirebaseAuth firebaseAuth2 = this.zza;
            synchronized (firebaseAuth2.f9837i) {
                str2 = firebaseAuth2.f9838j;
            }
            intent.putExtra("com.google.firebase.auth.KEY_TENANT_ID", str2);
        }
        intent.putExtra("com.google.firebase.auth.internal.CLIENT_VERSION", zzads.zza().zzb());
        f fVar2 = this.zza.f9830a;
        fVar2.a();
        intent.putExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME", fVar2.f13783b);
        this.zza.getClass();
        intent.putExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", (String) null);
        this.zzb.startActivity(intent);
    }
}
