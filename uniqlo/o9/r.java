package o9;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r.e;

/* compiled from: BiometricAuthenticator.kt */
/* loaded from: classes.dex */
public final class r {

    /* compiled from: BiometricAuthenticator.kt */
    /* loaded from: classes.dex */
    public interface a {
        void a(@NotNull CharSequence charSequence);

        void b();

        void c(@NotNull r.r rVar);
    }

    /* compiled from: BiometricAuthenticator.kt */
    /* loaded from: classes.dex */
    public static final class b extends r.q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f25750a;

        public b(a aVar) {
            this.f25750a = aVar;
        }

        @Override // r.q
        public final void a(int i10, @NotNull CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            this.f25750a.a(errString);
        }

        @Override // r.q
        public final void b() {
            this.f25750a.b();
        }

        @Override // r.q
        public final void c(@NotNull r.r result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.f25750a.c(result);
        }
    }

    public static void a(@NotNull Fragment fragment, @NotNull a listener) {
        r.w wVar;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int i10 = Build.VERSION.SDK_INT;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        b bVar = new b(listener);
        if (newSingleThreadExecutor != null) {
            androidx.fragment.app.v s10 = fragment.s();
            h0 t7 = fragment.t();
            if (s10 != null) {
                wVar = (r.w) new r0(s10).a(r.w.class);
            } else {
                wVar = null;
            }
            if (wVar != null) {
                fragment.W.a(new r.u(wVar));
            }
            if (wVar != null) {
                wVar.f28936d = newSingleThreadExecutor;
                wVar.f28937e = bVar;
            }
            String y10 = fragment.y(R.string.lib_payment_text_uqpay_biometricauthentication_title);
            String y11 = fragment.y(R.string.lib_payment_text_uqpay_biometricauthentication_description);
            if (!TextUtils.isEmpty(y10)) {
                if (r.c.b(0)) {
                    TextUtils.isEmpty(null);
                    if (TextUtils.isEmpty(null)) {
                        r.t tVar = new r.t(y10, y11, true, true);
                        Intrinsics.checkNotNullExpressionValue(tVar, "build(...)");
                        if (t7 == null) {
                            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
                            return;
                        }
                        if (t7.M()) {
                            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
                            return;
                        }
                        r.e eVar = (r.e) t7.z("androidx.biometric.BiometricFragment");
                        if (eVar == null) {
                            eVar = new r.e();
                            androidx.fragment.app.a aVar = new androidx.fragment.app.a(t7);
                            aVar.d(0, eVar, "androidx.biometric.BiometricFragment", 1);
                            aVar.h();
                            t7.u(true);
                            t7.A();
                        }
                        androidx.fragment.app.v s11 = eVar.s();
                        if (s11 == null) {
                            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                            return;
                        }
                        r.w wVar2 = eVar.g0;
                        wVar2.f28938f = tVar;
                        wVar2.f28939i = null;
                        if (eVar.v0()) {
                            eVar.g0.f28943s = eVar.y(R.string.confirm_device_credential_password);
                        } else {
                            eVar.g0.f28943s = null;
                        }
                        if (eVar.v0() && r.p.c(s11).a() != 0) {
                            eVar.g0.f28945v = true;
                            eVar.x0();
                            return;
                        } else if (eVar.g0.f28947x) {
                            eVar.f28900f0.postDelayed(new e.g(eVar), 600L);
                            return;
                        } else {
                            eVar.C0();
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                }
                StringBuilder l10 = a2.p.l("Authenticator combination is unsupported on API ", i10, ": ");
                l10.append(String.valueOf(0));
                throw new IllegalArgumentException(l10.toString());
            }
            throw new IllegalArgumentException("Title must be set and non-empty.");
        }
        throw new IllegalArgumentException("Executor must not be null.");
    }
}
