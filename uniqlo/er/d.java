package er;

import aj.t;
import ar.a;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableOnBackpressureBuffer.java */
/* loaded from: classes2.dex */
public final class d<T> extends b<T, T> {

    /* renamed from: c, reason: collision with root package name */
    public final int f13381c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13382d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13383e;

    /* renamed from: f, reason: collision with root package name */
    public final yq.a f13384f;

    /* compiled from: FlowableOnBackpressureBuffer.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends mr.a<T> implements wq.f<T> {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f13385a;

        /* renamed from: b, reason: collision with root package name */
        public final br.e<T> f13386b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f13387c;

        /* renamed from: d, reason: collision with root package name */
        public final yq.a f13388d;

        /* renamed from: e, reason: collision with root package name */
        public qt.c f13389e;

        /* renamed from: f, reason: collision with root package name */
        public volatile boolean f13390f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f13391i;

        /* renamed from: p, reason: collision with root package name */
        public Throwable f13392p;

        /* renamed from: q, reason: collision with root package name */
        public final AtomicLong f13393q = new AtomicLong();

        public a(qt.b<? super T> bVar, int i10, boolean z10, boolean z11, yq.a aVar) {
            br.e<T> bVar2;
            this.f13385a = bVar;
            this.f13388d = aVar;
            this.f13387c = z11;
            if (z10) {
                bVar2 = new jr.c<>(i10);
            } else {
                bVar2 = new jr.b<>(i10);
            }
            this.f13386b = bVar2;
        }

        @Override // qt.b
        public final void a() {
            this.f13391i = true;
            f();
        }

        public final boolean b(boolean z10, boolean z11, qt.b<? super T> bVar) {
            if (this.f13390f) {
                this.f13386b.clear();
                return true;
            }
            if (z10) {
                if (this.f13387c) {
                    if (z11) {
                        Throwable th2 = this.f13392p;
                        if (th2 != null) {
                            bVar.onError(th2);
                        } else {
                            bVar.a();
                        }
                        return true;
                    }
                    return false;
                }
                Throwable th3 = this.f13392p;
                if (th3 != null) {
                    this.f13386b.clear();
                    bVar.onError(th3);
                    return true;
                }
                if (z11) {
                    bVar.a();
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // qt.b
        public final void c(T t7) {
            if (!this.f13386b.offer(t7)) {
                this.f13389e.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.f13388d.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    missingBackpressureException.initCause(th2);
                }
                onError(missingBackpressureException);
                return;
            }
            f();
        }

        @Override // qt.c
        public final void cancel() {
            if (!this.f13390f) {
                this.f13390f = true;
                this.f13389e.cancel();
                if (getAndIncrement() == 0) {
                    this.f13386b.clear();
                }
            }
        }

        @Override // br.f
        public final void clear() {
            this.f13386b.clear();
        }

        @Override // qt.b
        public final void d(qt.c cVar) {
            if (mr.b.validate(this.f13389e, cVar)) {
                this.f13389e = cVar;
                this.f13385a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public final void f() {
            boolean z10;
            if (getAndIncrement() == 0) {
                br.e<T> eVar = this.f13386b;
                qt.b<? super T> bVar = this.f13385a;
                int i10 = 1;
                while (!b(this.f13391i, eVar.isEmpty(), bVar)) {
                    long j10 = this.f13393q.get();
                    long j11 = 0;
                    while (j11 != j10) {
                        boolean z11 = this.f13391i;
                        T poll = eVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b(z11, z10, bVar)) {
                            return;
                        }
                        if (z10) {
                            break;
                        }
                        bVar.c(poll);
                        j11++;
                    }
                    if (j11 == j10 && b(this.f13391i, eVar.isEmpty(), bVar)) {
                        return;
                    }
                    if (j11 != 0 && j10 != Long.MAX_VALUE) {
                        this.f13393q.addAndGet(-j11);
                    }
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            }
        }

        @Override // br.f
        public final boolean isEmpty() {
            return this.f13386b.isEmpty();
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            this.f13392p = th2;
            this.f13391i = true;
            f();
        }

        @Override // br.f
        public final T poll() {
            return this.f13386b.poll();
        }

        @Override // qt.c
        public final void request(long j10) {
            if (mr.b.validate(j10)) {
                t.g(this.f13393q, j10);
                f();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, int i10) {
        super(cVar);
        a.h hVar = ar.a.f6228c;
        this.f13381c = i10;
        this.f13382d = true;
        this.f13383e = false;
        this.f13384f = hVar;
    }

    @Override // wq.e
    public final void c(qt.b<? super T> bVar) {
        this.f13377b.b(new a(bVar, this.f13381c, this.f13382d, this.f13383e, this.f13384f));
    }
}
