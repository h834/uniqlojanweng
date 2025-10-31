package h2;

/* compiled from: DefaultMediaClock.java */
/* loaded from: classes.dex */
public final class j implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final j1 f15329a;

    /* renamed from: b, reason: collision with root package name */
    public final a f15330b;

    /* renamed from: c, reason: collision with root package name */
    public e1 f15331c;

    /* renamed from: d, reason: collision with root package name */
    public m0 f15332d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15333e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15334f;

    /* compiled from: DefaultMediaClock.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public j(a aVar, d2.b bVar) {
        this.f15330b = aVar;
        this.f15329a = new j1(bVar);
    }

    @Override // h2.m0
    public final void a(androidx.media3.common.o oVar) {
        m0 m0Var = this.f15332d;
        if (m0Var != null) {
            m0Var.a(oVar);
            oVar = this.f15332d.d();
        }
        this.f15329a.a(oVar);
    }

    @Override // h2.m0
    public final androidx.media3.common.o d() {
        m0 m0Var = this.f15332d;
        if (m0Var != null) {
            return m0Var.d();
        }
        return this.f15329a.f15342e;
    }

    @Override // h2.m0
    public final long l() {
        if (this.f15333e) {
            return this.f15329a.l();
        }
        m0 m0Var = this.f15332d;
        m0Var.getClass();
        return m0Var.l();
    }
}
