package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.v;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.p002firebaseauthapi.zzadj;
import com.google.android.gms.internal.p002firebaseauthapi.zzadk;
import com.google.android.gms.internal.p002firebaseauthapi.zzadl;
import com.google.android.gms.internal.p002firebaseauthapi.zzadx;
import com.google.android.gms.internal.p002firebaseauthapi.zzafb;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import com.google.android.gms.internal.p002firebaseauthapi.zzb;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.RecaptchaActivity;
import fe.f;
import fg.b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import mb.e;
import qe.a0;
import qe.b1;
import qe.m0;
import qe.o0;
import qe.p;
import qe.z0;
import yb.x1;
import z1.a;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public class RecaptchaActivity extends v implements zzadl {

    /* renamed from: b, reason: collision with root package name */
    public static long f9873b;

    /* renamed from: c, reason: collision with root package name */
    public static final o0 f9874c = o0.f28415b;

    /* renamed from: a, reason: collision with root package name */
    public boolean f9875a = false;

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(@NonNull Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("RecaptchaActivity", "Could not do operation - unknown action: " + action);
            v();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f9873b < 30000) {
            Log.e("RecaptchaActivity", "Could not start operation - already in progress");
            return;
        }
        f9873b = currentTimeMillis;
        if (bundle != null) {
            this.f9875a = bundle.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
        }
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onResume() {
        String str;
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                u(m0.a(intent.getStringExtra("firebaseError")));
                return;
            }
            if (intent.hasExtra("link") && intent.hasExtra("eventId")) {
                String stringExtra = intent.getStringExtra("link");
                z0 z0Var = z0.f28458a;
                Context applicationContext = getApplicationContext();
                String packageName = getPackageName();
                String stringExtra2 = intent.getStringExtra("eventId");
                synchronized (z0Var) {
                    r.f(packageName);
                    r.f(stringExtra2);
                    SharedPreferences a10 = z0.a(applicationContext, packageName);
                    String format = String.format("com.google.firebase.auth.internal.EVENT_ID.%s.OPERATION", stringExtra2);
                    str = null;
                    String string = a10.getString(format, null);
                    String format2 = String.format("com.google.firebase.auth.internal.EVENT_ID.%s.FIREBASE_APP_NAME", stringExtra2);
                    String string2 = a10.getString(format2, null);
                    SharedPreferences.Editor edit = a10.edit();
                    edit.remove(format);
                    edit.remove(format2);
                    edit.apply();
                    if (!TextUtils.isEmpty(string)) {
                        str = string2;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    Log.e("RecaptchaActivity", "Failed to find registration for this event - failing to prevent session injection.");
                    u(p.a("Failed to find registration for this reCAPTCHA event"));
                }
                if (intent.getBooleanExtra("encryptionEnabled", true)) {
                    stringExtra = b1.c(getApplicationContext(), f.e(str).f()).b(stringExtra);
                }
                String queryParameter = Uri.parse(stringExtra).getQueryParameter("recaptchaToken");
                f9873b = 0L;
                this.f9875a = false;
                Intent intent2 = new Intent();
                intent2.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", queryParameter);
                intent2.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
                if (!a.a(this).c(intent2)) {
                    Context applicationContext2 = getApplicationContext();
                    zzal<String> zzalVar = a0.f28329c;
                    SharedPreferences.Editor edit2 = applicationContext2.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
                    edit2.putString("recaptchaToken", queryParameter);
                    edit2.putString("operation", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                    edit2.putLong("timestamp", System.currentTimeMillis());
                    edit2.commit();
                } else {
                    f9874c.a(this);
                }
                finish();
                return;
            }
            v();
            return;
        }
        if (!this.f9875a) {
            Intent intent3 = getIntent();
            String packageName2 = getPackageName();
            try {
                String lowerCase = e.a(mb.a.a(this, packageName2)).toLowerCase(Locale.US);
                f e10 = f.e(intent3.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(e10);
                if (!zzafb.zza(e10)) {
                    new zzadj(packageName2, lowerCase, intent3, e10, this).executeOnExecutor(firebaseAuth.f9849v, new Void[0]);
                } else {
                    e10.a();
                    zza(t(Uri.parse(zzafb.zza(e10.f13784c.f13794a)).buildUpon(), getIntent(), packageName2, lowerCase).build(), packageName2, firebaseAuth.f9847s);
                }
            } catch (PackageManager.NameNotFoundException e11) {
                Log.e("RecaptchaActivity", "Could not get package signature: " + packageName2 + " " + String.valueOf(e11));
                zzadk.zzb(this, packageName2);
            }
            this.f9875a = true;
            return;
        }
        v();
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f9875a);
    }

    public final Uri.Builder t(Uri.Builder builder, Intent intent, String str, String str2) {
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String uuid = UUID.randomUUID().toString();
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        f e10 = f.e(stringExtra3);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(e10);
        z0 z0Var = z0.f28458a;
        Context applicationContext = getApplicationContext();
        synchronized (z0Var) {
            r.f(str);
            r.f(uuid);
            SharedPreferences a10 = z0.a(applicationContext, str);
            z0.b(a10);
            SharedPreferences.Editor edit = a10.edit();
            edit.putString(String.format("com.google.firebase.auth.internal.EVENT_ID.%s.OPERATION", uuid), "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            edit.putString(String.format("com.google.firebase.auth.internal.EVENT_ID.%s.FIREBASE_APP_NAME", uuid), stringExtra3);
            edit.apply();
        }
        String a11 = b1.c(getApplicationContext(), e10.f()).a();
        String str3 = null;
        if (TextUtils.isEmpty(a11)) {
            Log.e("RecaptchaActivity", "Could not generate an encryption key for reCAPTCHA - cancelling flow.");
            u(p.a("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
            return null;
        }
        synchronized (firebaseAuth.h) {
        }
        if (!TextUtils.isEmpty(null)) {
            synchronized (firebaseAuth.h) {
            }
        } else {
            str3 = zzadx.zza();
        }
        builder.appendQueryParameter("apiKey", stringExtra).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", str).appendQueryParameter("hl", str3).appendQueryParameter("eventId", uuid).appendQueryParameter("v", "X" + stringExtra2).appendQueryParameter("eid", "p").appendQueryParameter("appName", stringExtra3).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", a11);
        return builder;
    }

    public final void u(Status status) {
        f9873b = 0L;
        this.f9875a = false;
        Intent intent = new Intent();
        HashMap hashMap = m0.f28409a;
        Parcel obtain = Parcel.obtain();
        status.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", marshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).c(intent);
        f9874c.a(this);
        finish();
    }

    public final void v() {
        f9873b = 0L;
        this.f9875a = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).c(intent);
        f9874c.a(this);
        finish();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadl
    @NonNull
    public final Context zza() {
        return getApplicationContext();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadl
    public final Uri.Builder zza(@NonNull Intent intent, @NonNull String str, @NonNull String str2) {
        return t(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadl
    @NonNull
    public final String zza(@NonNull String str) {
        return zzafb.zzb(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadl
    public final HttpURLConnection zza(@NonNull URL url) {
        try {
            return (HttpURLConnection) zzb.zza().zza(url, "client-firebase-auth-api");
        } catch (IOException unused) {
            zzadl.zza.c("Error generating connection", new Object[0]);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadl
    public final void zza(@NonNull String str, Status status) {
        if (status == null) {
            v();
        } else {
            u(status);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadl
    public final void zza(@NonNull Uri uri, @NonNull final String str, @NonNull b<oe.a> bVar) {
        Task forResult;
        oe.a aVar = bVar.get();
        if (aVar != null) {
            forResult = aVar.a().continueWith(new x1(uri, 3));
        } else {
            forResult = Tasks.forResult(uri);
        }
        forResult.addOnCompleteListener(new OnCompleteListener() { // from class: qe.b0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                boolean z10;
                boolean z11;
                RecaptchaActivity recaptchaActivity = RecaptchaActivity.this;
                recaptchaActivity.getClass();
                if (recaptchaActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                String str2 = str;
                if (z10) {
                    List<ResolveInfo> queryIntentServices = recaptchaActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                            Bundle bundle = new Bundle();
                            h0.d.b(bundle, "android.support.customtabs.extra.SESSION", null);
                            intent.putExtras(bundle);
                        }
                        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                        intent.putExtras(new Bundle());
                        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                        intent.addFlags(1073741824);
                        intent.addFlags(268435456);
                        intent.setData((Uri) task.getResult());
                        j0.a.startActivity(recaptchaActivity, intent, null);
                        return;
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent2.putExtra("com.android.browser.application_id", str2);
                    intent2.addFlags(1073741824);
                    intent2.addFlags(268435456);
                    recaptchaActivity.startActivity(intent2);
                    return;
                }
                Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                zzadk.zzb(recaptchaActivity, str2);
            }
        });
    }
}
