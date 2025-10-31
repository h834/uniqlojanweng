package np;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class i1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f24945a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24946b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f24947c;

    public i1(c1 c1Var, x xVar, boolean z10) {
        this.f24947c = c1Var;
        this.f24945a = xVar;
        this.f24946b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f24947c.u.d(this.f24945a, this.f24946b);
    }
}
