package r;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import o0.b;
import r.b;
import r.w;
import r.x;
import r0.e;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public class e extends Fragment {

    /* renamed from: f0, reason: collision with root package name */
    public final Handler f28900f0 = new Handler(Looper.getMainLooper());
    public w g0;

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f28901a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CharSequence f28902b;

        public a(int i10, CharSequence charSequence) {
            this.f28901a = i10;
            this.f28902b = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            w wVar = e.this.g0;
            if (wVar.f28937e == null) {
                wVar.f28937e = new v();
            }
            wVar.f28937e.a(this.f28901a, this.f28902b);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class b {
        public static Intent a(@NonNull KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class c {
        public static void a(@NonNull BiometricPrompt biometricPrompt, @NonNull BiometricPrompt.CryptoObject cryptoObject, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        public static void b(@NonNull BiometricPrompt biometricPrompt, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        @NonNull
        public static BiometricPrompt c(@NonNull BiometricPrompt.Builder builder) {
            return builder.build();
        }

        @NonNull
        public static BiometricPrompt.Builder d(@NonNull Context context) {
            return new BiometricPrompt.Builder(context);
        }

        public static void e(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        public static void f(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence, @NonNull Executor executor, @NonNull DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        public static void g(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class d {
        public static void a(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }

        public static void b(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* renamed from: r.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0397e {
        public static void a(@NonNull BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class f implements Executor {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f28904a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            this.f28904a.post(runnable);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<e> f28905a;

        public g(e eVar) {
            this.f28905a = new WeakReference<>(eVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<e> weakReference = this.f28905a;
            if (weakReference.get() != null) {
                weakReference.get().C0();
            }
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<w> f28906a;

        public h(w wVar) {
            this.f28906a = new WeakReference<>(wVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<w> weakReference = this.f28906a;
            if (weakReference.get() != null) {
                weakReference.get().f28947x = false;
            }
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<w> f28907a;

        public i(w wVar) {
            this.f28907a = new WeakReference<>(wVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<w> weakReference = this.f28907a;
            if (weakReference.get() != null) {
                weakReference.get().f28948y = false;
            }
        }
    }

    public final void A0(@NonNull r rVar) {
        w wVar = this.g0;
        if (!wVar.f28945v) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            wVar.f28945v = false;
            Executor executor = wVar.f28936d;
            if (executor == null) {
                executor = new w.b();
            }
            executor.execute(new o(this, rVar));
        }
        t0();
    }

    public final void B0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = y(R.string.default_error_msg);
        }
        this.g0.w(2);
        this.g0.v(charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        CharSequence charSequence;
        String str;
        Object[] objArr;
        Object[] objArr2;
        int i10;
        boolean b9;
        b.c cVar;
        w wVar;
        x xVar;
        w wVar2;
        r.b bVar;
        FingerprintManager c10;
        if (!this.g0.u) {
            if (u() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            w wVar3 = this.g0;
            wVar3.u = true;
            wVar3.f28945v = true;
            CharSequence charSequence2 = null;
            CancellationSignal cancellationSignal = null;
            boolean z10 = false;
            if (w0()) {
                Context applicationContext = g0().getApplicationContext();
                FingerprintManager c11 = b.a.c(applicationContext);
                if (c11 != null && b.a.e(c11)) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (objArr == false) {
                    i10 = 12;
                } else {
                    FingerprintManager c12 = b.a.c(applicationContext);
                    if (c12 != null && b.a.d(c12)) {
                        objArr2 = true;
                    } else {
                        objArr2 = false;
                    }
                    if (objArr2 == false) {
                        i10 = 11;
                    } else {
                        i10 = 0;
                    }
                }
                if (i10 != 0) {
                    y0(i10, a0.a(applicationContext, i10));
                    return;
                }
                if (D()) {
                    this.g0.E = true;
                    String str2 = Build.MODEL;
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 != 28) {
                        b9 = false;
                    } else {
                        b9 = z.b(R.array.hide_fingerprint_instantly_prefixes, applicationContext, str2);
                    }
                    if (!b9) {
                        this.f28900f0.postDelayed(new m(this), 500L);
                        new b0().z0(w(), "androidx.biometric.FingerprintDialogFragment");
                    }
                    w wVar4 = this.g0;
                    wVar4.f28944t = 0;
                    s sVar = wVar4.f28939i;
                    try {
                        if (sVar != null) {
                            Cipher cipher = sVar.f28928b;
                            if (cipher != null) {
                                cVar = new b.c(cipher);
                            } else {
                                Signature signature = sVar.f28927a;
                                if (signature != null) {
                                    cVar = new b.c(signature);
                                } else {
                                    Mac mac = sVar.f28929c;
                                    if (mac != null) {
                                        cVar = new b.c(mac);
                                    } else if (i11 >= 30 && sVar.f28930d != null) {
                                        Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                    }
                                }
                            }
                            wVar = this.g0;
                            if (wVar.f28941q == null) {
                                wVar.f28941q = new x();
                            }
                            xVar = wVar.f28941q;
                            if (xVar.f28955c == null) {
                                xVar.f28953a.getClass();
                                xVar.f28955c = new r0.e();
                            }
                            r0.e eVar = xVar.f28955c;
                            wVar2 = this.g0;
                            if (wVar2.f28940p == null) {
                                wVar2.f28940p = new r.b(new w.a(wVar2));
                            }
                            bVar = wVar2.f28940p;
                            if (bVar.f28886b == null) {
                                bVar.f28886b = new r.a(bVar);
                            }
                            r.a aVar = bVar.f28886b;
                            c10 = b.a.c(applicationContext);
                            if (c10 == null) {
                                if (eVar != null) {
                                    synchronized (eVar) {
                                        if (eVar.f28958c == null) {
                                            CancellationSignal b10 = e.a.b();
                                            eVar.f28958c = b10;
                                            if (eVar.f28956a) {
                                                e.a.a(b10);
                                            }
                                        }
                                        cancellationSignal = eVar.f28958c;
                                    }
                                }
                                b.a.a(c10, b.a.g(cVar), cancellationSignal, 0, new o0.a(aVar), null);
                                return;
                            }
                            return;
                        }
                        c10 = b.a.c(applicationContext);
                        if (c10 == null) {
                        }
                    } catch (NullPointerException e10) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
                        y0(1, a0.a(applicationContext, 1));
                        return;
                    }
                    cVar = null;
                    wVar = this.g0;
                    if (wVar.f28941q == null) {
                    }
                    xVar = wVar.f28941q;
                    if (xVar.f28955c == null) {
                    }
                    r0.e eVar2 = xVar.f28955c;
                    wVar2 = this.g0;
                    if (wVar2.f28940p == null) {
                    }
                    bVar = wVar2.f28940p;
                    if (bVar.f28886b == null) {
                    }
                    r.a aVar2 = bVar.f28886b;
                }
            } else {
                BiometricPrompt.Builder d5 = c.d(g0().getApplicationContext());
                w wVar5 = this.g0;
                t tVar = wVar5.f28938f;
                if (tVar != null) {
                    charSequence = tVar.f28931a;
                } else {
                    charSequence = null;
                }
                wVar5.getClass();
                t tVar2 = this.g0.f28938f;
                if (tVar2 != null) {
                    charSequence2 = tVar2.f28932b;
                }
                if (charSequence != null) {
                    c.g(d5, charSequence);
                }
                if (charSequence2 != null) {
                    c.e(d5, charSequence2);
                }
                CharSequence t7 = this.g0.t();
                if (!TextUtils.isEmpty(t7)) {
                    Executor executor = this.g0.f28936d;
                    if (executor == null) {
                        executor = new w.b();
                    }
                    w wVar6 = this.g0;
                    if (wVar6.f28942r == null) {
                        wVar6.f28942r = new w.c(wVar6);
                    }
                    c.f(d5, t7, executor, wVar6.f28942r);
                }
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 29) {
                    t tVar3 = this.g0.f28938f;
                    if (tVar3 == null || tVar3.f28933c) {
                        z10 = true;
                    }
                    d.a(d5, z10);
                }
                int s10 = this.g0.s();
                if (i12 >= 30) {
                    C0397e.a(d5, s10);
                } else if (i12 >= 29) {
                    d.b(d5, r.c.a(s10));
                }
                BiometricPrompt c13 = c.c(d5);
                Context u = u();
                BiometricPrompt.CryptoObject a10 = y.a(this.g0.f28939i);
                w wVar7 = this.g0;
                if (wVar7.f28941q == null) {
                    wVar7.f28941q = new x();
                }
                x xVar2 = wVar7.f28941q;
                if (xVar2.f28954b == null) {
                    xVar2.f28953a.getClass();
                    xVar2.f28954b = x.b.b();
                }
                CancellationSignal cancellationSignal2 = xVar2.f28954b;
                f fVar = new f();
                w wVar8 = this.g0;
                if (wVar8.f28940p == null) {
                    wVar8.f28940p = new r.b(new w.a(wVar8));
                }
                r.b bVar2 = wVar8.f28940p;
                if (bVar2.f28885a == null) {
                    bVar2.f28885a = b.a.a(bVar2.f28887c);
                }
                BiometricPrompt.AuthenticationCallback authenticationCallback = bVar2.f28885a;
                try {
                    if (a10 == null) {
                        c.b(c13, cancellationSignal2, fVar, authenticationCallback);
                    } else {
                        c.a(c13, a10, cancellationSignal2, fVar, authenticationCallback);
                    }
                } catch (NullPointerException e11) {
                    Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e11);
                    if (u != null) {
                        str = u.getString(R.string.default_error_msg);
                    } else {
                        str = "";
                    }
                    y0(1, str);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        super.I(i10, i11, intent);
        if (i10 == 1) {
            this.g0.f28946w = false;
            if (i11 == -1) {
                A0(new r(null, 1));
            } else {
                y0(10, y(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (s() != null) {
            w wVar = (w) new r0(s()).a(w.class);
            this.g0 = wVar;
            if (wVar.f28949z == null) {
                wVar.f28949z = new androidx.lifecycle.x<>();
            }
            wVar.f28949z.d(this, new r.g(this));
            w wVar2 = this.g0;
            if (wVar2.A == null) {
                wVar2.A = new androidx.lifecycle.x<>();
            }
            wVar2.A.d(this, new r.h(this));
            w wVar3 = this.g0;
            if (wVar3.B == null) {
                wVar3.B = new androidx.lifecycle.x<>();
            }
            wVar3.B.d(this, new r.i(this));
            w wVar4 = this.g0;
            if (wVar4.C == null) {
                wVar4.C = new androidx.lifecycle.x<>();
            }
            wVar4.C.d(this, new j(this));
            w wVar5 = this.g0;
            if (wVar5.D == null) {
                wVar5.D = new androidx.lifecycle.x<>();
            }
            wVar5.D.d(this, new k(this));
            w wVar6 = this.g0;
            if (wVar6.F == null) {
                wVar6.F = new androidx.lifecycle.x<>();
            }
            wVar6.F.d(this, new l(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.M = true;
        if (Build.VERSION.SDK_INT == 29 && r.c.a(this.g0.s())) {
            w wVar = this.g0;
            wVar.f28948y = true;
            this.f28900f0.postDelayed(new i(wVar), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        boolean z10 = true;
        this.M = true;
        if (Build.VERSION.SDK_INT < 29 && !this.g0.f28946w) {
            androidx.fragment.app.v s10 = s();
            if (s10 == null || !s10.isChangingConfigurations()) {
                z10 = false;
            }
            if (!z10) {
                s0(0);
            }
        }
    }

    public final void s0(int i10) {
        if (i10 != 3 && this.g0.f28948y) {
            return;
        }
        if (w0()) {
            this.g0.f28944t = i10;
            if (i10 == 1) {
                z0(10, a0.a(u(), 10));
            }
        }
        w wVar = this.g0;
        if (wVar.f28941q == null) {
            wVar.f28941q = new x();
        }
        x xVar = wVar.f28941q;
        CancellationSignal cancellationSignal = xVar.f28954b;
        if (cancellationSignal != null) {
            try {
                x.b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            xVar.f28954b = null;
        }
        r0.e eVar = xVar.f28955c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            xVar.f28955c = null;
        }
    }

    public final void t0() {
        boolean z10 = false;
        this.g0.u = false;
        u0();
        if (!this.g0.f28946w && D()) {
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(w());
            aVar.n(this);
            aVar.h();
        }
        Context u = u();
        if (u != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29) {
                z10 = z.a(R.array.delay_showing_prompt_models, u, str);
            }
            if (z10) {
                w wVar = this.g0;
                wVar.f28947x = true;
                this.f28900f0.postDelayed(new h(wVar), 600L);
            }
        }
    }

    public final void u0() {
        this.g0.u = false;
        if (D()) {
            h0 w10 = w();
            b0 b0Var = (b0) w10.z("androidx.biometric.FingerprintDialogFragment");
            if (b0Var != null) {
                if (b0Var.D()) {
                    b0Var.t0();
                    return;
                }
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(w10);
                aVar.n(b0Var);
                aVar.h();
            }
        }
    }

    public final boolean v0() {
        if (Build.VERSION.SDK_INT <= 28 && r.c.a(this.g0.s())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w0() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i10 = Build.VERSION.SDK_INT;
        androidx.fragment.app.v s10 = s();
        if (s10 != null && this.g0.f28939i != null) {
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
            if (i10 == 28) {
                if (str != null) {
                    for (String str3 : s10.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                        if (str.equalsIgnoreCase(str3)) {
                            z14 = true;
                            break;
                        }
                    }
                }
                z14 = false;
                if (z14 || z.b(R.array.crypto_fingerprint_fallback_prefixes, s10, str2)) {
                    z13 = true;
                    if (z13) {
                        z10 = true;
                        if (!z10) {
                            if (Build.VERSION.SDK_INT == 28) {
                                Context u = u();
                                if (u != null && u.getPackageManager() != null && f0.a(u.getPackageManager())) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    z11 = true;
                                    if (!z11) {
                                        return false;
                                    }
                                }
                            }
                            z11 = false;
                            if (!z11) {
                            }
                        }
                        return true;
                    }
                }
            }
            z13 = false;
            if (z13) {
            }
        }
        z10 = false;
        if (!z10) {
        }
        return true;
    }

    public final void x0() {
        CharSequence charSequence;
        CharSequence charSequence2;
        androidx.fragment.app.v s10 = s();
        if (s10 == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a10 = e0.a(s10);
        if (a10 == null) {
            y0(12, y(R.string.generic_error_no_keyguard));
            return;
        }
        w wVar = this.g0;
        t tVar = wVar.f28938f;
        if (tVar != null) {
            charSequence = tVar.f28931a;
        } else {
            charSequence = null;
        }
        wVar.getClass();
        t tVar2 = this.g0.f28938f;
        if (tVar2 != null) {
            charSequence2 = tVar2.f28932b;
        } else {
            charSequence2 = null;
        }
        Intent a11 = b.a(a10, charSequence, charSequence2);
        if (a11 == null) {
            y0(14, y(R.string.generic_error_no_device_credential));
            return;
        }
        this.g0.f28946w = true;
        if (w0()) {
            u0();
        }
        a11.setFlags(134742016);
        r0(a11, 1, null);
    }

    public final void y0(int i10, @NonNull CharSequence charSequence) {
        z0(i10, charSequence);
        t0();
    }

    public final void z0(int i10, @NonNull CharSequence charSequence) {
        w wVar = this.g0;
        if (wVar.f28946w) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!wVar.f28945v) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        wVar.f28945v = false;
        Executor executor = wVar.f28936d;
        if (executor == null) {
            executor = new w.b();
        }
        executor.execute(new a(i10, charSequence));
    }
}
