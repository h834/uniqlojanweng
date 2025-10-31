package cr;

import ar.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import wq.n;

/* compiled from: LambdaObserver.java */
/* loaded from: classes2.dex */
public final class k<T> extends AtomicReference<xq.b> implements n<T>, xq.b {

    /* renamed from: a, reason: collision with root package name */
    public final yq.e<? super T> f11268a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super Throwable> f11269b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.a f11270c;

    /* renamed from: d, reason: collision with root package name */
    public final yq.e<? super xq.b> f11271d;

    public k(yq.e eVar, yq.e eVar2, yq.a aVar) {
        a.i iVar = ar.a.f6229d;
        this.f11268a = eVar;
        this.f11269b = eVar2;
        this.f11270c = aVar;
        this.f11271d = iVar;
    }

    @Override // wq.n
    public final void a() {
        if (!d()) {
            lazySet(zq.b.DISPOSED);
            try {
                this.f11270c.run();
            } catch (Throwable th2) {
                fe.b.o(th2);
                rr.a.a(th2);
            }
        }
    }

    @Override // wq.n
    public final void b(xq.b bVar) {
        if (zq.b.setOnce(this, bVar)) {
            try {
                this.f11271d.accept(this);
            } catch (Throwable th2) {
                fe.b.o(th2);
                bVar.dispose();
                onError(th2);
            }
        }
    }

    @Override // wq.n
    public final void c(T t7) {
        if (!d()) {
            try {
                this.f11268a.accept(t7);
            } catch (Throwable th2) {
                fe.b.o(th2);
                get().dispose();
                onError(th2);
            }
        }
    }

    public final boolean d() {
        if (get() == zq.b.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // xq.b
    public final void dispose() {
        zq.b.dispose(this);
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        if (!d()) {
            lazySet(zq.b.DISPOSED);
            try {
                this.f11269b.accept(th2);
                return;
            } catch (Throwable th3) {
                fe.b.o(th3);
                rr.a.a(new CompositeException(th2, th3));
                return;
            }
        }
        rr.a.a(th2);
    }
}
