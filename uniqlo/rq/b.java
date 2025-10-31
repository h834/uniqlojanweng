package rq;

import bq.h;
import iq.g;

/* compiled from: BasicFuseableSubscriber.java */
/* loaded from: classes2.dex */
public abstract class b<T, R> implements h<T>, g<R> {

    /* renamed from: a, reason: collision with root package name */
    public final qt.b<? super R> f30040a;

    /* renamed from: b, reason: collision with root package name */
    public qt.c f30041b;

    /* renamed from: c, reason: collision with root package name */
    public g<T> f30042c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30043d;

    /* renamed from: e, reason: collision with root package name */
    public int f30044e;

    public b(qt.b<? super R> bVar) {
        this.f30040a = bVar;
    }

    @Override // qt.b
    public void a() {
        if (this.f30043d) {
            return;
        }
        this.f30043d = true;
        this.f30040a.a();
    }

    public final int b(int i10) {
        g<T> gVar = this.f30042c;
        if (gVar != null && (i10 & 4) == 0) {
            int requestFusion = gVar.requestFusion(i10);
            if (requestFusion != 0) {
                this.f30044e = requestFusion;
            }
            return requestFusion;
        }
        return 0;
    }

    @Override // qt.c
    public final void cancel() {
        this.f30041b.cancel();
    }

    @Override // iq.j
    public final void clear() {
        this.f30042c.clear();
    }

    @Override // bq.h, qt.b
    public final void d(qt.c cVar) {
        if (sq.g.validate(this.f30041b, cVar)) {
            this.f30041b = cVar;
            if (cVar instanceof g) {
                this.f30042c = (g) cVar;
            }
            this.f30040a.d(this);
        }
    }

    @Override // iq.j
    public final boolean isEmpty() {
        return this.f30042c.isEmpty();
    }

    @Override // iq.j
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // qt.b
    public void onError(Throwable th2) {
        if (this.f30043d) {
            uq.a.b(th2);
        } else {
            this.f30043d = true;
            this.f30040a.onError(th2);
        }
    }

    @Override // qt.c
    public final void request(long j10) {
        this.f30041b.request(j10);
    }
}
