package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class g0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f36942b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f36943c;

    public /* synthetic */ g0(i0 i0Var, long j10, int i10) {
        this.f36941a = i10;
        this.f36942b = j10;
        this.f36943c = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f36941a;
        long j10 = this.f36942b;
        i0 i0Var = this.f36943c;
        switch (i10) {
            case 0:
                ((t) i0Var).t(j10);
                return;
            default:
                j4 j4Var = (j4) i0Var;
                ((d2) j4Var.f15764b).h().p(j10);
                j4Var.f37051f = null;
                return;
        }
    }
}
