package cg;

import aj.t;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.google.common.io.BaseEncoding;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.BitSet;
import java.util.concurrent.Executor;
import mp.f0;
import yb.e0;

/* compiled from: ApiClientModule_ProvidesFirebaseAppFactory.java */
/* loaded from: classes2.dex */
public final class f implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7400a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7401b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f7400a = i10;
        this.f7401b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    @Override // wr.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        String str;
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        int i10 = this.f7400a;
        Object obj = this.f7401b;
        switch (i10) {
            case 0:
                fe.f fVar = ((c) obj).f7390a;
                t.x(fVar);
                return fVar;
            case 1:
                nf.d dVar = ((j) obj).f7410b;
                t.x(dVar);
                return dVar;
            case 2:
                Executor executor = ((m) obj).f7416c;
                t.x(executor);
                return executor;
            case 3:
                p pVar = (p) obj;
                pVar.getClass();
                f0.a aVar = f0.f23477d;
                BitSet bitSet = f0.d.f23482d;
                f0.b bVar = new f0.b("X-Goog-Api-Key", aVar);
                f0.b bVar2 = new f0.b("X-Android-Package", aVar);
                f0.b bVar3 = new f0.b("X-Android-Cert", aVar);
                f0 f0Var = new f0();
                fe.f fVar2 = pVar.f7419a;
                fVar2.a();
                Context context = fVar2.f13782a;
                String packageName = context.getPackageName();
                fVar2.a();
                f0Var.e(bVar, fVar2.f13784c.f13794a);
                f0Var.e(bVar2, packageName);
                fVar2.a();
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
                } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
                }
                if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length != 0 && (signature = signatureArr[0]) != null) {
                    str = BaseEncoding.f9811b.h().c(MessageDigest.getInstance("SHA1").digest(signature.toByteArray()));
                    if (str != null) {
                        f0Var.e(bVar3, str);
                    }
                    return f0Var;
                }
                str = null;
                if (str != null) {
                }
                return f0Var;
            default:
                ((e0) obj).getClass();
                return new dg.b();
        }
    }
}
