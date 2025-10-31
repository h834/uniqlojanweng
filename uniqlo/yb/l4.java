package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class l4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f37122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f37123b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f37124c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f37126e;

    public l4(j4 j4Var, k4 k4Var, k4 k4Var2, long j10, boolean z10) {
        this.f37122a = k4Var;
        this.f37123b = k4Var2;
        this.f37124c = j10;
        this.f37125d = z10;
        this.f37126e = j4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f37126e.w(this.f37122a, this.f37123b, this.f37124c, this.f37125d, null);
    }
}
