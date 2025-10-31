package r;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import o0.b;

/* compiled from: BiometricManager.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final d f28921a;

    /* renamed from: b, reason: collision with root package name */
    public final BiometricManager f28922b;

    /* renamed from: c, reason: collision with root package name */
    public final o0.b f28923c;

    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public static class a {
        public static int a(@NonNull BiometricManager biometricManager) {
            int canAuthenticate;
            canAuthenticate = biometricManager.canAuthenticate();
            return canAuthenticate;
        }

        public static BiometricManager b(@NonNull Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }
    }

    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public static class b {
        public static int a(@NonNull BiometricManager biometricManager, int i10) {
            int canAuthenticate;
            canAuthenticate = biometricManager.canAuthenticate(i10);
            return canAuthenticate;
        }
    }

    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public static class c implements d {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f28924a;

        public c(@NonNull Context context) {
            this.f28924a = context.getApplicationContext();
        }
    }

    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public interface d {
    }

    public p(@NonNull c cVar) {
        BiometricManager biometricManager;
        this.f28921a = cVar;
        int i10 = Build.VERSION.SDK_INT;
        Context context = cVar.f28924a;
        if (i10 >= 29) {
            biometricManager = a.b(context);
        } else {
            biometricManager = null;
        }
        this.f28922b = biometricManager;
        this.f28923c = i10 <= 29 ? new o0.b(context) : null;
    }

    @NonNull
    public static p c(@NonNull Context context) {
        return new p(new c(context));
    }

    public final int a() {
        boolean z10;
        boolean b9;
        boolean b10;
        int i10 = Build.VERSION.SDK_INT;
        BiometricManager biometricManager = this.f28922b;
        int i11 = 1;
        if (i10 >= 30) {
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return b.a(biometricManager, 255);
        }
        if (!r.c.b(255)) {
            return -2;
        }
        d dVar = this.f28921a;
        c cVar = (c) dVar;
        int i12 = 0;
        if (e0.a(cVar.f28924a) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            boolean a10 = r.c.a(255);
            Context context = cVar.f28924a;
            if (a10) {
                KeyguardManager a11 = e0.a(context);
                if (a11 == null) {
                    b10 = false;
                } else {
                    b10 = e0.b(a11);
                }
                if (!b10) {
                    return 11;
                }
            } else {
                if (i10 == 29) {
                    if (biometricManager == null) {
                        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    } else {
                        i11 = a.a(biometricManager);
                    }
                    return i11;
                }
                if (i10 == 28) {
                    if (context == null || context.getPackageManager() == null || !f0.a(context.getPackageManager())) {
                        i11 = 0;
                    }
                    if (i11 != 0) {
                        KeyguardManager a12 = e0.a(((c) dVar).f28924a);
                        if (a12 == null) {
                            b9 = false;
                        } else {
                            b9 = e0.b(a12);
                        }
                        if (!b9) {
                            return b();
                        }
                        if (b() != 0) {
                            i12 = -1;
                        }
                    }
                } else {
                    return b();
                }
            }
            return i12;
        }
        return 12;
    }

    public final int b() {
        boolean z10;
        boolean z11 = true;
        o0.b bVar = this.f28923c;
        if (bVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = bVar.f25531a;
        FingerprintManager c10 = b.a.c(context);
        if (c10 != null && b.a.e(c10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return 12;
        }
        FingerprintManager c11 = b.a.c(context);
        if (c11 == null || !b.a.d(c11)) {
            z11 = false;
        }
        if (z11) {
            return 0;
        }
        return 11;
    }
}
