package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class c4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f36859a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f36860b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f36861c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f36862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i3 f36863e;

    public c4(i3 i3Var, z2 z2Var, long j10, boolean z10, z2 z2Var2) {
        this.f36859a = z2Var;
        this.f36860b = j10;
        this.f36861c = z10;
        this.f36862d = z2Var2;
        this.f36863e = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i3 i3Var = this.f36863e;
        z2 z2Var = this.f36859a;
        i3Var.D(z2Var);
        i3.F(this.f36863e, this.f36859a, this.f36860b, false, this.f36861c);
        i3.G(i3Var, z2Var, this.f36862d);
    }
}
