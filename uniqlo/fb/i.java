package fb;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.errorprone.annotations.RestrictedInheritance;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
/* loaded from: classes.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static i f13696c;

    /* renamed from: a, reason: collision with root package name */
    public final Context f13697a;

    /* renamed from: b, reason: collision with root package name */
    public volatile String f13698b;

    public i(@NonNull Context context) {
        this.f13697a = context.getApplicationContext();
    }

    @NonNull
    public static i a(@NonNull Context context) {
        com.google.android.gms.common.internal.r.j(context);
        synchronized (i.class) {
            if (f13696c == null) {
                q qVar = w.f13712a;
                synchronized (w.class) {
                    if (w.f13716e == null) {
                        w.f13716e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f13696c = new i(context);
            }
        }
        return f13696c;
    }

    public static final s c(PackageInfo packageInfo, s... sVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            t tVar = new t(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < sVarArr.length; i10++) {
                if (sVarArr[i10].equals(tVar)) {
                    return sVarArr[i10];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(@NonNull PackageInfo packageInfo, boolean z10) {
        PackageInfo packageInfo2;
        s c10;
        if (z10) {
            if (packageInfo != null) {
                if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo == null || (applicationInfo.flags & 129) == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
            } else {
                packageInfo2 = null;
                if (packageInfo != null && packageInfo2.signatures != null) {
                    if (!z10) {
                        c10 = c(packageInfo2, v.f13711a);
                    } else {
                        c10 = c(packageInfo2, v.f13711a[0]);
                    }
                    if (c10 == null) {
                        return true;
                    }
                }
                return false;
            }
        }
        packageInfo2 = packageInfo;
        if (packageInfo != null) {
            if (!z10) {
            }
            if (c10 == null) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int i10) {
        e0 b9;
        int length;
        boolean z10;
        ApplicationInfo applicationInfo;
        PackageManager.NameNotFoundException nameNotFoundException;
        String[] packagesForUid = this.f13697a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            b9 = null;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    String str = packagesForUid[i11];
                    if (str == null) {
                        b9 = e0.b("null pkg");
                    } else if (!str.equals(this.f13698b)) {
                        q qVar = w.f13712a;
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            try {
                                w.b();
                                z10 = w.f13714c.zzi();
                            } finally {
                            }
                        } catch (RemoteException | DynamiteModule.LoadingException e10) {
                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                            z10 = false;
                        }
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        if (z10) {
                            boolean a10 = h.a(this.f13697a);
                            allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                com.google.android.gms.common.internal.r.j(w.f13716e);
                                try {
                                    w.b();
                                    try {
                                        z I = w.f13714c.I(new x(str, a10, false, new pb.b(w.f13716e), false, true));
                                        if (I.f13723a) {
                                            fe.b.r(I.f13726d);
                                            b9 = new e0(true, null, null);
                                        } else {
                                            String str2 = I.f13724b;
                                            if (fe.b.s(I.f13725c) == 4) {
                                                nameNotFoundException = new PackageManager.NameNotFoundException();
                                            } else {
                                                nameNotFoundException = null;
                                            }
                                            if (str2 == null) {
                                                str2 = "error checking package certificate";
                                            }
                                            fe.b.r(I.f13726d);
                                            fe.b.s(I.f13725c);
                                            b9 = new e0(false, str2, nameNotFoundException);
                                        }
                                    } catch (RemoteException e11) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                                        b9 = e0.c("module call", e11);
                                    }
                                } catch (DynamiteModule.LoadingException e12) {
                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
                                    b9 = e0.c("module init: ".concat(String.valueOf(e12.getMessage())), e12);
                                }
                            } finally {
                            }
                        } else {
                            try {
                                PackageInfo packageInfo = this.f13697a.getPackageManager().getPackageInfo(str, 64);
                                boolean a11 = h.a(this.f13697a);
                                if (packageInfo == null) {
                                    b9 = e0.b("null pkg");
                                } else {
                                    Signature[] signatureArr = packageInfo.signatures;
                                    if (signatureArr != null && signatureArr.length == 1) {
                                        t tVar = new t(packageInfo.signatures[0].toByteArray());
                                        String str3 = packageInfo.packageName;
                                        allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                        try {
                                            e0 a12 = w.a(str3, tVar, a11, false);
                                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                                            if (a12.f13686a && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0) {
                                                allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                                try {
                                                    e0 a13 = w.a(str3, tVar, false, true);
                                                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                                                    if (a13.f13686a) {
                                                        b9 = e0.b("debuggable release cert app rejected");
                                                    }
                                                } finally {
                                                }
                                            }
                                            b9 = a12;
                                        } finally {
                                        }
                                    } else {
                                        b9 = e0.b("single cert required");
                                    }
                                    if (b9.f13686a) {
                                        this.f13698b = str;
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException e13) {
                                b9 = e0.c("no pkg ".concat(str), e13);
                            }
                        }
                        if (b9.f13686a) {
                        }
                    } else {
                        b9 = e0.f13685d;
                    }
                    if (b9.f13686a) {
                        break;
                    }
                    i11++;
                } else {
                    com.google.android.gms.common.internal.r.j(b9);
                    break;
                }
            }
        } else {
            b9 = e0.b("no pkgs");
        }
        if (!b9.f13686a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th2 = b9.f13688c;
            if (th2 != null) {
                Log.d("GoogleCertificatesRslt", b9.a(), th2);
            } else {
                Log.d("GoogleCertificatesRslt", b9.a());
            }
        }
        return b9.f13686a;
    }
}
