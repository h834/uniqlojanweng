package fb;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.r0;
import com.google.android.gms.common.internal.s0;
import com.google.android.gms.common.internal.t0;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final q f13712a;

    /* renamed from: b, reason: collision with root package name */
    public static final r f13713b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile t0 f13714c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f13715d;

    /* renamed from: e, reason: collision with root package name */
    public static Context f13716e;

    static {
        new o(s.b("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new p(s.b("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f13712a = new q(s.b("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f13713b = new r(s.b("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f13715d = new Object();
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [fb.n] */
    public static e0 a(final String str, final s sVar, final boolean z10, boolean z11) {
        try {
            b();
            com.google.android.gms.common.internal.r.j(f13716e);
            try {
                if (f13714c.M(new b0(str, sVar, z10, z11), new pb.b(f13716e.getPackageManager()))) {
                    return e0.f13685d;
                }
                return new d0(new Callable() { // from class: fb.n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z12;
                        String str2;
                        MessageDigest messageDigest;
                        boolean z13 = z10;
                        String str3 = str;
                        s sVar2 = sVar;
                        if (!z13 && w.a(str3, sVar2, true, false).f13686a) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (true != z12) {
                            str2 = "not allowed";
                        } else {
                            str2 = "debug cert rejected";
                        }
                        Object[] objArr = new Object[5];
                        objArr[0] = str2;
                        objArr[1] = str3;
                        int i10 = 0;
                        while (true) {
                            if (i10 < 2) {
                                try {
                                    messageDigest = MessageDigest.getInstance("SHA-256");
                                } catch (NoSuchAlgorithmException unused) {
                                }
                                if (messageDigest != null) {
                                    break;
                                }
                                i10++;
                            } else {
                                messageDigest = null;
                                break;
                            }
                        }
                        com.google.android.gms.common.internal.r.j(messageDigest);
                        byte[] digest = messageDigest.digest(sVar2.c());
                        int length = digest.length;
                        char[] cArr = new char[length + length];
                        int i11 = 0;
                        for (byte b9 : digest) {
                            int i12 = b9 & 255;
                            int i13 = i11 + 1;
                            char[] cArr2 = mb.e.f23152b;
                            cArr[i11] = cArr2[i12 >>> 4];
                            cArr[i13] = cArr2[i12 & 15];
                            i11 = i13 + 1;
                        }
                        objArr[2] = new String(cArr);
                        objArr[3] = Boolean.valueOf(z13);
                        objArr[4] = "12451000.false";
                        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", objArr);
                    }
                });
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return e0.c("module call", e10);
            }
        } catch (DynamiteModule.LoadingException e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return e0.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }

    public static void b() {
        t0 r0Var;
        if (f13714c != null) {
            return;
        }
        com.google.android.gms.common.internal.r.j(f13716e);
        synchronized (f13715d) {
            if (f13714c == null) {
                IBinder b9 = DynamiteModule.c(f13716e, DynamiteModule.f8812c, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                int i10 = s0.f8787a;
                if (b9 == null) {
                    r0Var = null;
                } else {
                    IInterface queryLocalInterface = b9.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                    if (queryLocalInterface instanceof t0) {
                        r0Var = (t0) queryLocalInterface;
                    } else {
                        r0Var = new r0(b9);
                    }
                }
                f13714c = r0Var;
            }
        }
    }
}
