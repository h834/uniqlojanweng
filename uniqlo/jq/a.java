package jq;

import bq.o;

/* compiled from: BasicFuseableObserver.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> implements o<T>, iq.e<R> {

    /* renamed from: a, reason: collision with root package name */
    public final o<? super R> f20506a;

    /* renamed from: b, reason: collision with root package name */
    public dq.b f20507b;

    /* renamed from: c, reason: collision with root package name */
    public iq.e<T> f20508c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20509d;

    /* renamed from: e, reason: collision with root package name */
    public int f20510e;

    public a(o<? super R> oVar) {
        this.f20506a = oVar;
    }

    @Override // bq.o
    public final void a() {
        if (this.f20509d) {
            return;
        }
        this.f20509d = true;
        this.f20506a.a();
    }

    @Override // bq.o
    public final void b(dq.b bVar) {
        if (gq.b.validate(this.f20507b, bVar)) {
            this.f20507b = bVar;
            if (bVar instanceof iq.e) {
                this.f20508c = (iq.e) bVar;
            }
            this.f20506a.b(this);
        }
    }

    @Override // iq.j
    public final void clear() {
        this.f20508c.clear();
    }

    public final int d(int i10) {
        iq.e<T> eVar = this.f20508c;
        if (eVar != null && (i10 & 4) == 0) {
            int requestFusion = eVar.requestFusion(i10);
            if (requestFusion != 0) {
                this.f20510e = requestFusion;
            }
            return requestFusion;
        }
        return 0;
    }

    @Override // dq.b
    public final void dispose() {
        this.f20507b.dispose();
    }

    @Override // iq.j
    public final boolean isEmpty() {
        return this.f20508c.isEmpty();
    }

    @Override // iq.j
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // bq.o
    public final void onError(Throwable th2) {
        if (this.f20509d) {
            uq.a.b(th2);
        } else {
            this.f20509d = true;
            this.f20506a.onError(th2);
        }
    }
}
