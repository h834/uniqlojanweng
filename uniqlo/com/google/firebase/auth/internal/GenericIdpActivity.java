package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.v;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.p002firebaseauthapi.zzadj;
import com.google.android.gms.internal.p002firebaseauthapi.zzadk;
import com.google.android.gms.internal.p002firebaseauthapi.zzadl;
import com.google.android.gms.internal.p002firebaseauthapi.zzafb;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import com.google.android.gms.internal.p002firebaseauthapi.zzb;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import fe.f;
import fg.b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import mb.e;
import org.json.JSONException;
import org.json.JSONObject;
import qe.a0;
import qe.b1;
import qe.m0;
import qe.o0;
import qe.p;
import qe.r0;
import qe.y0;
import qe.z0;
import td.i;
import z1.a;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
@KeepName
/* loaded from: classes2.dex */
public class GenericIdpActivity extends v implements zzadl {

    /* renamed from: b, reason: collision with root package name */
    public static long f9870b;

    /* renamed from: c, reason: collision with root package name */
    public static final o0 f9871c = o0.f28415b;

    /* renamed from: a, reason: collision with root package name */
    public boolean f9872a = false;

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(@NonNull Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("GenericIdpActivity", "Could not do operation - unknown action: " + action);
            v();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f9870b < 30000) {
            Log.e("GenericIdpActivity", "Could not start operation - already in progress");
            return;
        }
        f9870b = currentTimeMillis;
        if (bundle != null) {
            this.f9872a = bundle.getBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN");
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
        y0 y0Var;
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                u(m0.a(intent.getStringExtra("firebaseError")));
                return;
            }
            if (intent.hasExtra("link") && intent.hasExtra("eventId")) {
                String stringExtra = intent.getStringExtra("link");
                String stringExtra2 = intent.getStringExtra("eventId");
                String packageName = getPackageName();
                boolean booleanExtra = intent.getBooleanExtra("encryptionEnabled", true);
                synchronized (z0.f28458a) {
                    r.f(packageName);
                    r.f(stringExtra2);
                    SharedPreferences a10 = z0.a(this, packageName);
                    String format = String.format("com.google.firebase.auth.internal.EVENT_ID.%s.SESSION_ID", stringExtra2);
                    String format2 = String.format("com.google.firebase.auth.internal.EVENT_ID.%s.OPERATION", stringExtra2);
                    String format3 = String.format("com.google.firebase.auth.internal.EVENT_ID.%s.PROVIDER_ID", stringExtra2);
                    String format4 = String.format("com.google.firebase.auth.internal.EVENT_ID.%s.FIREBASE_APP_NAME", stringExtra2);
                    str = null;
                    String string = a10.getString(format, null);
                    String string2 = a10.getString(format2, null);
                    String string3 = a10.getString(format3, null);
                    String string4 = a10.getString("com.google.firebase.auth.api.gms.config.tenant.id", null);
                    String string5 = a10.getString(format4, null);
                    SharedPreferences.Editor edit = a10.edit();
                    edit.remove(format);
                    edit.remove(format2);
                    edit.remove(format3);
                    edit.remove(format4);
                    edit.apply();
                    if (string != null && string2 != null && string3 != null) {
                        y0Var = new y0(string, string2, string3, string4, string5);
                    } else {
                        y0Var = null;
                    }
                }
                if (y0Var == null) {
                    v();
                }
                if (booleanExtra) {
                    stringExtra = b1.c(getApplicationContext(), f.e(y0Var.f28455e).f()).b(stringExtra);
                }
                zzahr zzahrVar = new zzahr(y0Var, stringExtra);
                String str2 = y0Var.f28454d;
                String str3 = y0Var.f28452b;
                zzahrVar.zzb(str2);
                if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(str3) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(str3) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(str3)) {
                    Log.e("GenericIdpActivity", "unsupported operation: " + str3);
                    v();
                    return;
                }
                f9870b = 0L;
                this.f9872a = false;
                Intent intent2 = new Intent();
                Parcel obtain = Parcel.obtain();
                zzahrVar.writeToParcel(obtain, 0);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                intent2.putExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", marshall);
                intent2.putExtra("com.google.firebase.auth.internal.OPERATION", str3);
                intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
                if (!a.a(this).c(intent2)) {
                    Context applicationContext = getApplicationContext();
                    zzal<String> zzalVar = a0.f28329c;
                    SharedPreferences.Editor edit2 = applicationContext.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
                    Parcel obtain2 = Parcel.obtain();
                    zzahrVar.writeToParcel(obtain2, 0);
                    byte[] marshall2 = obtain2.marshall();
                    obtain2.recycle();
                    if (marshall2 != null) {
                        str = Base64.encodeToString(marshall2, 10);
                    }
                    edit2.putString("verifyAssertionRequest", str);
                    edit2.putString("operation", str3);
                    edit2.putString("tenantId", str2);
                    edit2.putLong("timestamp", System.currentTimeMillis());
                    edit2.commit();
                } else {
                    f9871c.a(this);
                }
                finish();
                return;
            }
            v();
            return;
        }
        if (!this.f9872a) {
            String packageName2 = getPackageName();
            try {
                String lowerCase = e.a(mb.a.a(this, packageName2)).toLowerCase(Locale.US);
                f e10 = f.e(getIntent().getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(e10);
                if (!zzafb.zza(e10)) {
                    new zzadj(packageName2, lowerCase, getIntent(), e10, this).executeOnExecutor(firebaseAuth.f9849v, new Void[0]);
                } else {
                    e10.a();
                    zza(t(Uri.parse(zzafb.zza(e10.f13784c.f13794a)).buildUpon(), getIntent(), packageName2, lowerCase).build(), packageName2, firebaseAuth.f9847s);
                }
            } catch (PackageManager.NameNotFoundException e11) {
                Log.e("GenericIdpActivity", "Could not get package signature: " + packageName2 + " " + String.valueOf(e11));
                zzadk.zzb(this, packageName2);
            }
            this.f9872a = true;
            return;
        }
        v();
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN", this.f9872a);
    }

    public final Uri.Builder t(Uri.Builder builder, Intent intent, String str, String str2) {
        String str3;
        String jSONObject;
        String str4;
        String str5;
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.KEY_PROVIDER_ID");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.KEY_TENANT_ID");
        String stringExtra4 = intent.getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.google.firebase.auth.KEY_PROVIDER_SCOPES");
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            str3 = TextUtils.join(",", stringArrayListExtra);
        } else {
            str3 = null;
        }
        Bundle bundleExtra = intent.getBundleExtra("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS");
        if (bundleExtra == null) {
            jSONObject = null;
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                for (String str6 : bundleExtra.keySet()) {
                    String string = bundleExtra.getString(str6);
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject2.put(str6, string);
                    }
                }
            } catch (JSONException unused) {
                Log.e("GenericIdpActivity", "Unexpected JSON exception when serializing developer specified custom params");
            }
            jSONObject = jSONObject2.toString();
        }
        String uuid = UUID.randomUUID().toString();
        String zza = zzadk.zza(this, UUID.randomUUID().toString());
        String action = intent.getAction();
        String stringExtra5 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        z0 z0Var = z0.f28458a;
        Context applicationContext = getApplicationContext();
        synchronized (z0Var) {
            r.f(str);
            r.f(uuid);
            r.f(zza);
            r.f(stringExtra4);
            SharedPreferences a10 = z0.a(applicationContext, str);
            z0.b(a10);
            SharedPreferences.Editor edit = a10.edit();
            str4 = jSONObject;
            str5 = str3;
            edit.putString(String.format("com.google.firebase.auth.internal.EVENT_ID.%s.SESSION_ID", uuid), zza);
            edit.putString(String.format("com.google.firebase.auth.internal.EVENT_ID.%s.OPERATION", uuid), action);
            edit.putString(String.format("com.google.firebase.auth.internal.EVENT_ID.%s.PROVIDER_ID", uuid), stringExtra2);
            edit.putString(String.format("com.google.firebase.auth.internal.EVENT_ID.%s.FIREBASE_APP_NAME", uuid), stringExtra4);
            edit.putString("com.google.firebase.auth.api.gms.config.tenant.id", stringExtra3);
            edit.apply();
        }
        String a11 = b1.c(getApplicationContext(), f.e(stringExtra4).f()).a();
        if (TextUtils.isEmpty(a11)) {
            Log.e("GenericIdpActivity", "Could not generate an encryption key for Generic IDP - cancelling flow.");
            u(p.a("Failed to generate/retrieve public encryption key for Generic IDP flow."));
            return null;
        }
        if (zza == null) {
            return null;
        }
        builder.appendQueryParameter("eid", "p").appendQueryParameter("v", "X" + stringExtra5).appendQueryParameter("authType", "signInWithRedirect").appendQueryParameter("apiKey", stringExtra).appendQueryParameter("providerId", stringExtra2).appendQueryParameter("sessionId", zza).appendQueryParameter("eventId", uuid).appendQueryParameter("apn", str).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", a11);
        if (!TextUtils.isEmpty(str5)) {
            builder.appendQueryParameter("scopes", str5);
        }
        if (!TextUtils.isEmpty(str4)) {
            builder.appendQueryParameter("customParameters", str4);
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            builder.appendQueryParameter("tid", stringExtra3);
        }
        return builder;
    }

    public final void u(Status status) {
        f9870b = 0L;
        this.f9872a = false;
        Intent intent = new Intent();
        HashMap hashMap = m0.f28409a;
        Parcel obtain = Parcel.obtain();
        status.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", marshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (!a.a(this).c(intent)) {
            a0.a(getApplicationContext(), status);
        } else {
            f9871c.a(this);
        }
        finish();
    }

    public final void v() {
        f9870b = 0L;
        this.f9872a = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (!a.a(this).c(intent)) {
            a0.a(this, p.a("WEB_CONTEXT_CANCELED"));
        } else {
            f9871c.a(this);
        }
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
            Log.e("GenericIdpActivity", "Error generating URL connection");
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
    public final void zza(@NonNull Uri uri, @NonNull String str, @NonNull b<oe.a> bVar) {
        Task forResult;
        oe.a aVar = bVar.get();
        if (aVar != null) {
            forResult = aVar.a().continueWith(new r0(uri, 2));
        } else {
            forResult = Tasks.forResult(uri);
        }
        forResult.addOnCompleteListener(new i(2, this, str));
    }
}
