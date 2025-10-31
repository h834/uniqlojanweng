package yb;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class n2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37160c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f37161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f37162e;

    public n2(h2 h2Var, String str, String str2, String str3, long j10) {
        this.f37158a = str;
        this.f37159b = str2;
        this.f37160c = str3;
        this.f37161d = j10;
        this.f37162e = h2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f37159b;
        h2 h2Var = this.f37162e;
        String str2 = this.f37158a;
        if (str2 == null) {
            s5 s5Var = h2Var.f36980a;
            s5Var.zzl().i();
            String str3 = s5Var.N;
            if (str3 == null || str3.equals(str)) {
                s5Var.N = str;
                s5Var.M = null;
                return;
            }
            return;
        }
        k4 k4Var = new k4(this.f37160c, str2, this.f37161d);
        s5 s5Var2 = h2Var.f36980a;
        s5Var2.zzl().i();
        String str4 = s5Var2.N;
        if (str4 != null) {
            str4.equals(str);
        }
        s5Var2.N = str;
        s5Var2.M = k4Var;
    }
}
