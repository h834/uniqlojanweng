package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.fragment.app.v;
import androidx.lifecycle.r;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.d;
import db.f;
import db.n;
import db.u;
import java.lang.reflect.Modifier;
import java.util.Set;
import w.i;
import x1.a;
import x1.b;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
@KeepName
/* loaded from: classes.dex */
public class SignInHubActivity extends v {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f8473f = false;

    /* renamed from: a, reason: collision with root package name */
    public boolean f8474a = false;

    /* renamed from: b, reason: collision with root package name */
    public SignInConfiguration f8475b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8476c;

    /* renamed from: d, reason: collision with root package name */
    public int f8477d;

    /* renamed from: e, reason: collision with root package name */
    public Intent f8478e;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f8474a) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f8469b) != null) {
                n a10 = n.a(this);
                GoogleSignInOptions googleSignInOptions = this.f8475b.f8472b;
                googleSignInAccount.getClass();
                synchronized (a10) {
                    a10.f11926a.d(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f8476c = true;
                this.f8477d = i11;
                this.f8478e = intent;
                t();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                u(intExtra);
                return;
            }
        }
        u(8);
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            u(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        bundleExtra.getClass();
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f8475b = signInConfiguration;
        if (bundle == null) {
            if (f8473f) {
                setResult(0);
                u(12502);
                return;
            }
            f8473f = true;
            Intent intent2 = new Intent(action);
            if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
                intent2.setPackage("com.google.android.gms");
            } else {
                intent2.setPackage(getPackageName());
            }
            intent2.putExtra("config", this.f8475b);
            try {
                startActivityForResult(intent2, 40962);
                return;
            } catch (ActivityNotFoundException unused) {
                this.f8474a = true;
                Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
                u(17);
                return;
            }
        }
        boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
        this.f8476c = z10;
        if (z10) {
            this.f8477d = bundle.getInt("signInResultCode");
            Intent intent3 = (Intent) bundle.getParcelable("signInResultData");
            intent3.getClass();
            this.f8478e = intent3;
            t();
        }
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f8473f = false;
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f8476c);
        if (this.f8476c) {
            bundle.putInt("signInResultCode", this.f8477d);
            bundle.putParcelable("signInResultData", this.f8478e);
        }
    }

    public final void t() {
        a supportLoaderManager = getSupportLoaderManager();
        u uVar = new u(this);
        b bVar = (b) supportLoaderManager;
        b.c cVar = bVar.f35053b;
        if (!cVar.f35064e) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                i<b.a> iVar = cVar.f35063d;
                b.a aVar = (b.a) iVar.d(0, null);
                r rVar = bVar.f35052a;
                if (aVar == null) {
                    try {
                        cVar.f35064e = true;
                        Set set = d.f8502a;
                        synchronized (set) {
                        }
                        f fVar = new f(this, set);
                        if (f.class.isMemberClass() && !Modifier.isStatic(f.class.getModifiers())) {
                            throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + fVar);
                        }
                        b.a aVar2 = new b.a(fVar);
                        iVar.e(0, aVar2);
                        cVar.f35064e = false;
                        b.C0506b<D> c0506b = new b.C0506b<>(aVar2.f35056n, uVar);
                        aVar2.d(rVar, c0506b);
                        Object obj = aVar2.f35058p;
                        if (obj != null) {
                            aVar2.g(obj);
                        }
                        aVar2.f35057o = rVar;
                        aVar2.f35058p = c0506b;
                    } catch (Throwable th2) {
                        cVar.f35064e = false;
                        throw th2;
                    }
                } else {
                    b.C0506b<D> c0506b2 = new b.C0506b<>(aVar.f35056n, uVar);
                    aVar.d(rVar, c0506b2);
                    Object obj2 = aVar.f35058p;
                    if (obj2 != null) {
                        aVar.g(obj2);
                    }
                    aVar.f35057o = rVar;
                    aVar.f35058p = c0506b2;
                }
                f8473f = false;
                return;
            }
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public final void u(int i10) {
        Status status = new Status(i10, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f8473f = false;
    }
}
