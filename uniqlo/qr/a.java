package qr;

import nr.e;
import nr.f;
import wq.n;
import xq.b;

/* compiled from: SerializedObserver.java */
/* loaded from: classes2.dex */
public final class a<T> implements n<T>, b {

    /* renamed from: a, reason: collision with root package name */
    public final n<? super T> f28876a;

    /* renamed from: b, reason: collision with root package name */
    public b f28877b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f28878c;

    /* renamed from: d, reason: collision with root package name */
    public nr.a<Object> f28879d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f28880e;

    public a(n<? super T> nVar) {
        this.f28876a = nVar;
    }

    @Override // wq.n
    public final void a() {
        if (this.f28880e) {
            return;
        }
        synchronized (this) {
            if (this.f28880e) {
                return;
            }
            if (this.f28878c) {
                nr.a<Object> aVar = this.f28879d;
                if (aVar == null) {
                    aVar = new nr.a<>();
                    this.f28879d = aVar;
                }
                aVar.a(f.complete());
                return;
            }
            this.f28880e = true;
            this.f28878c = true;
            this.f28876a.a();
        }
    }

    @Override // wq.n
    public final void b(b bVar) {
        if (zq.b.validate(this.f28877b, bVar)) {
            this.f28877b = bVar;
            this.f28876a.b(this);
        }
    }

    @Override // wq.n
    public final void c(T t7) {
        boolean z10;
        Object[] objArr;
        if (this.f28880e) {
            return;
        }
        if (t7 == null) {
            this.f28877b.dispose();
            onError(e.a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            if (this.f28880e) {
                return;
            }
            if (this.f28878c) {
                nr.a<Object> aVar = this.f28879d;
                if (aVar == null) {
                    aVar = new nr.a<>();
                    this.f28879d = aVar;
                }
                aVar.a(f.next(t7));
                return;
            }
            this.f28878c = true;
            this.f28876a.c(t7);
            do {
                synchronized (this) {
                    nr.a<Object> aVar2 = this.f28879d;
                    z10 = false;
                    if (aVar2 == null) {
                        this.f28878c = false;
                        return;
                    }
                    this.f28879d = null;
                    n<? super T> nVar = this.f28876a;
                    Object[] objArr2 = aVar2.f25509a;
                    while (true) {
                        if (objArr2 == null) {
                            break;
                        }
                        for (int i10 = 0; i10 < 4 && (objArr = objArr2[i10]) != null; i10++) {
                            if (f.acceptFull(objArr, nVar)) {
                                z10 = true;
                                break;
                            }
                        }
                        objArr2 = objArr2[4];
                    }
                }
            } while (!z10);
        }
    }

    @Override // xq.b
    public final void dispose() {
        this.f28880e = true;
        this.f28877b.dispose();
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        if (this.f28880e) {
            rr.a.a(th2);
            return;
        }
        synchronized (this) {
            boolean z10 = true;
            if (!this.f28880e) {
                if (this.f28878c) {
                    this.f28880e = true;
                    nr.a<Object> aVar = this.f28879d;
                    if (aVar == null) {
                        aVar = new nr.a<>();
                        this.f28879d = aVar;
                    }
                    aVar.f25509a[0] = f.error(th2);
                    return;
                }
                this.f28880e = true;
                this.f28878c = true;
                z10 = false;
            }
            if (z10) {
                rr.a.a(th2);
            } else {
                this.f28876a.onError(th2);
            }
        }
    }
}
