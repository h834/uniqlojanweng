package r;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import r.w;
import r.y;

/* compiled from: AuthenticationCallbackProvider.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public BiometricPrompt.AuthenticationCallback f28885a;

    /* renamed from: b, reason: collision with root package name */
    public r.a f28886b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final c f28887c;

    /* compiled from: AuthenticationCallbackProvider.java */
    /* renamed from: r.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0396b {
        public static int a(@NonNull BiometricPrompt.AuthenticationResult authenticationResult) {
            int authenticationType;
            authenticationType = authenticationResult.getAuthenticationType();
            return authenticationType;
        }
    }

    /* compiled from: AuthenticationCallbackProvider.java */
    /* loaded from: classes.dex */
    public static class c {
        public void a(int i10, CharSequence charSequence) {
            throw null;
        }

        public void b() {
            throw null;
        }

        public void c(@NonNull r rVar) {
            throw null;
        }
    }

    public b(@NonNull w.a aVar) {
        this.f28887c = aVar;
    }

    /* compiled from: AuthenticationCallbackProvider.java */
    /* loaded from: classes.dex */
    public static class a {
        @NonNull
        public static BiometricPrompt.AuthenticationCallback a(@NonNull c cVar) {
            return new C0395a(cVar);
        }

        /* compiled from: AuthenticationCallbackProvider.java */
        /* renamed from: r.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0395a extends BiometricPrompt.AuthenticationCallback {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f28888a;

            public C0395a(c cVar) {
                this.f28888a = cVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f28888a.a(i10, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f28888a.b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.CryptoObject cryptoObject;
                IdentityCredential b9;
                s sVar = null;
                if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
                    Cipher d5 = y.a.d(cryptoObject);
                    if (d5 != null) {
                        sVar = new s(d5);
                    } else {
                        Signature f10 = y.a.f(cryptoObject);
                        if (f10 != null) {
                            sVar = new s(f10);
                        } else {
                            Mac e10 = y.a.e(cryptoObject);
                            if (e10 != null) {
                                sVar = new s(e10);
                            } else if (Build.VERSION.SDK_INT >= 30 && (b9 = y.b.b(cryptoObject)) != null) {
                                sVar = new s(b9);
                            }
                        }
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                int i11 = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        i11 = C0396b.a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    i11 = 2;
                }
                this.f28888a.c(new r(sVar, i11));
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }
        }
    }
}
