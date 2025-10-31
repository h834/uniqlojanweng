package rq;

import iq.g;

/* compiled from: BasicFuseableConditionalSubscriber.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> implements iq.a<T>, g<R> {

    /* renamed from: a, reason: collision with root package name */
    public final iq.a<? super R> f30035a;

    /* renamed from: b, reason: collision with root package name */
    public qt.c f30036b;

    /* renamed from: c, reason: collision with root package name */
    public g<T> f30037c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30038d;

    /* renamed from: e, reason: collision with root package name */
    public int f30039e;

    public a(iq.a<? super R> aVar) {
        this.f30035a = aVar;
    }

    @Override // qt.b
    public void a() {
        if (this.f30038d) {
            return;
        }
        this.f30038d = true;
        this.f30035a.a();
    }

    public final void b(Throwable th2) {
        a7.g.P(th2);
        this.f30036b.cancel();
        onError(th2);
    }

    @Override // qt.c
    public final void cancel() {
        this.f30036b.cancel();
    }

    @Override // iq.j
    public final void clear() {
        this.f30037c.clear();
    }

    @Override // bq.h, qt.b
    public final void d(qt.c cVar) {
        if (sq.g.validate(this.f30036b, cVar)) {
            this.f30036b = cVar;
            if (cVar instanceof g) {
                this.f30037c = (g) cVar;
            }
            this.f30035a.d(this);
        }
    }

    public final int f(int i10) {
        g<T> gVar = this.f30037c;
        if (gVar != null && (i10 & 4) == 0) {
            int requestFusion = gVar.requestFusion(i10);
            if (requestFusion != 0) {
                this.f30039e = requestFusion;
            }
            return requestFusion;
        }
        return 0;
    }

    @Override // iq.j
    public final boolean isEmpty() {
        return this.f30037c.isEmpty();
    }

    @Override // iq.j
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // qt.b
    public void onError(Throwable th2) {
        if (this.f30038d) {
            uq.a.b(th2);
        } else {
            this.f30038d = true;
            this.f30035a.onError(th2);
        }
    }

    @Override // qt.c
    public final void request(long j10) {
        this.f30036b.request(j10);
    }
}
