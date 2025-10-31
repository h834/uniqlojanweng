package h2;

/* compiled from: StandaloneMediaClock.java */
/* loaded from: classes.dex */
public final class j1 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final d2.b f15338a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f15339b;

    /* renamed from: c, reason: collision with root package name */
    public long f15340c;

    /* renamed from: d, reason: collision with root package name */
    public long f15341d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.media3.common.o f15342e = androidx.media3.common.o.f4179d;

    public j1(d2.b bVar) {
        this.f15338a = bVar;
    }

    @Override // h2.m0
    public final void a(androidx.media3.common.o oVar) {
        if (this.f15339b) {
            b(l());
        }
        this.f15342e = oVar;
    }

    public final void b(long j10) {
        this.f15340c = j10;
        if (this.f15339b) {
            this.f15341d = this.f15338a.d();
        }
    }

    @Override // h2.m0
    public final androidx.media3.common.o d() {
        return this.f15342e;
    }

    @Override // h2.m0
    public final long l() {
        long j10;
        long j11 = this.f15340c;
        if (this.f15339b) {
            long d5 = this.f15338a.d() - this.f15341d;
            if (this.f15342e.f4180a == 1.0f) {
                j10 = d2.y.K(d5);
            } else {
                j10 = d5 * r4.f4182c;
            }
            return j11 + j10;
        }
        return j11;
    }
}
