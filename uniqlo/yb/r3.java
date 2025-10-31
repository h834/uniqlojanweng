package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class r3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f37256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i3 f37257b;

    public r3(i3 i3Var, boolean z10) {
        this.f37256a = z10;
        this.f37257b = i3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        if (r2 != r4) goto L20;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z10;
        i3 i3Var = this.f37257b;
        boolean e10 = ((d2) i3Var.f15764b).e();
        d2 d2Var = (d2) i3Var.f15764b;
        boolean z11 = true;
        if (d2Var.I != null && d2Var.I.booleanValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        d2 d2Var2 = (d2) i3Var.f15764b;
        boolean z12 = this.f37256a;
        d2Var2.I = Boolean.valueOf(z12);
        if (z10 == z12) {
            w0 w0Var = ((d2) i3Var.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37411w.b("Default data collection state already set to", Boolean.valueOf(z12));
        }
        if (((d2) i3Var.f15764b).e() != e10) {
            boolean e11 = ((d2) i3Var.f15764b).e();
            d2 d2Var3 = (d2) i3Var.f15764b;
            if (d2Var3.I == null || !d2Var3.I.booleanValue()) {
                z11 = false;
            }
        }
        w0 w0Var2 = ((d2) i3Var.f15764b).f36894q;
        d2.d(w0Var2);
        w0Var2.f37409t.c("Default data collection is different than actual status", Boolean.valueOf(z12), Boolean.valueOf(e10));
        i3Var.N();
    }
}
