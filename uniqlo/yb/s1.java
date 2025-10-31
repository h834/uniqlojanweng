package yb;

import com.google.android.gms.internal.measurement.zzx;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final /* synthetic */ class s1 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37264a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37265b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37266c;

    public /* synthetic */ s1(r1 r1Var, String str) {
        this.f37265b = r1Var;
        this.f37266c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f37264a;
        Object obj = this.f37266c;
        Object obj2 = this.f37265b;
        switch (i10) {
            case 0:
                final r1 r1Var = (r1) obj2;
                final String str = (String) obj;
                return new zzx("internal.appMetadata", new Callable() { // from class: yb.q1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        j k10 = r1.this.k();
                        String str2 = str;
                        l0 j02 = k10.j0(str2);
                        HashMap hashMap = new HashMap();
                        hashMap.put("platform", "android");
                        hashMap.put("package_name", str2);
                        hashMap.put("gmp_version", 106000L);
                        if (j02 != null) {
                            String h = j02.h();
                            if (h != null) {
                                hashMap.put("app_version", h);
                            }
                            hashMap.put("app_version_int", Long.valueOf(j02.y()));
                            hashMap.put("dynamite_version", Long.valueOf(j02.M()));
                        }
                        return hashMap;
                    }
                });
            default:
                s5 s5Var = (s5) obj;
                u5 u5Var = (u5) obj2;
                String str2 = u5Var.f37339a;
                com.google.android.gms.common.internal.r.j(str2);
                if (s5Var.C(str2).q() && z2.k(u5Var.D).q()) {
                    return s5Var.g(u5Var).g();
                }
                s5Var.zzj().f37411w.a("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }

    public s1(s5 s5Var, u5 u5Var) {
        this.f37265b = u5Var;
        this.f37266c = s5Var;
    }
}
