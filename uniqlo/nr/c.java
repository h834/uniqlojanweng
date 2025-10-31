package nr;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import nr.e;
import wq.n;

/* compiled from: AtomicThrowable.java */
/* loaded from: classes2.dex */
public final class c extends AtomicReference {
    public Throwable a() {
        e.a aVar = e.f25512a;
        Throwable th2 = (Throwable) get();
        e.a aVar2 = e.f25512a;
        if (th2 != aVar2) {
            return (Throwable) getAndSet(aVar2);
        }
        return th2;
    }

    public boolean b(Throwable th2) {
        boolean z10;
        Throwable compositeException;
        e.a aVar = e.f25512a;
        do {
            Throwable th3 = (Throwable) get();
            z10 = false;
            if (th3 == e.f25512a) {
                return false;
            }
            if (th3 == null) {
                compositeException = th2;
            } else {
                compositeException = new CompositeException(th3, th2);
            }
            while (true) {
                if (compareAndSet(th3, compositeException)) {
                    z10 = true;
                    break;
                }
                if (get() != th3) {
                    break;
                }
            }
        } while (!z10);
        return true;
    }

    public boolean c(Throwable th2) {
        if (b(th2)) {
            return true;
        }
        rr.a.a(th2);
        return false;
    }

    public void d() {
        Throwable a10 = a();
        if (a10 != null && a10 != e.f25512a) {
            rr.a.a(a10);
        }
    }

    public void e(qt.b bVar) {
        Throwable a10 = a();
        if (a10 == null) {
            bVar.a();
        } else if (a10 != e.f25512a) {
            bVar.onError(a10);
        }
    }

    public void f(wq.c cVar) {
        Throwable a10 = a();
        if (a10 == null) {
            cVar.a();
        } else if (a10 != e.f25512a) {
            cVar.onError(a10);
        }
    }

    public void g(n nVar) {
        Throwable a10 = a();
        if (a10 == null) {
            nVar.a();
        } else if (a10 != e.f25512a) {
            nVar.onError(a10);
        }
    }
}
