package yb;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final d2 f37157a;

    public n1(s5 s5Var) {
        this.f37157a = s5Var.f37288t;
    }

    public final boolean a() {
        d2 d2Var = this.f37157a;
        try {
            ob.b a10 = ob.c.a(d2Var.f36886a);
            if (a10 == null) {
                w0 w0Var = d2Var.f36894q;
                d2.d(w0Var);
                w0Var.f37411w.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                return false;
            }
            if (a10.b(128, "com.android.vending").versionCode < 80837300) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            w0 w0Var2 = d2Var.f36894q;
            d2.d(w0Var2);
            w0Var2.f37411w.b("Failed to retrieve Play Store version for Install Referrer", e10);
            return false;
        }
    }
}
