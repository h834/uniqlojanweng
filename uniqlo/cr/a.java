package cr;

import wq.n;

/* compiled from: BasicFuseableObserver.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> implements n<T>, br.b<R> {

    /* renamed from: a, reason: collision with root package name */
    public final n<? super R> f11245a;

    /* renamed from: b, reason: collision with root package name */
    public xq.b f11246b;

    /* renamed from: c, reason: collision with root package name */
    public br.b<T> f11247c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11248d;

    /* renamed from: e, reason: collision with root package name */
    public int f11249e;

    public a(n<? super R> nVar) {
        this.f11245a = nVar;
    }

    @Override // wq.n
    public final void a() {
        if (this.f11248d) {
            return;
        }
        this.f11248d = true;
        this.f11245a.a();
    }

    @Override // wq.n
    public final void b(xq.b bVar) {
        if (zq.b.validate(this.f11246b, bVar)) {
            this.f11246b = bVar;
            if (bVar instanceof br.b) {
                this.f11247c = (br.b) bVar;
            }
            this.f11245a.b(this);
        }
    }

    @Override // br.f
    public final void clear() {
        this.f11247c.clear();
    }

    public final int d(int i10) {
        br.b<T> bVar = this.f11247c;
        if (bVar != null && (i10 & 4) == 0) {
            int requestFusion = bVar.requestFusion(i10);
            if (requestFusion != 0) {
                this.f11249e = requestFusion;
            }
            return requestFusion;
        }
        return 0;
    }

    @Override // xq.b
    public final void dispose() {
        this.f11246b.dispose();
    }

    @Override // br.f
    public final boolean isEmpty() {
        return this.f11247c.isEmpty();
    }

    @Override // br.f
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        if (this.f11248d) {
            rr.a.a(th2);
        } else {
            this.f11248d = true;
            this.f11245a.onError(th2);
        }
    }
}
