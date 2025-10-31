package wq;

import ar.a;
import ir.v;
import ir.w;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: Single.java */
/* loaded from: classes2.dex */
public abstract class p<T> implements t<T> {
    public static ir.g e(Throwable th2) {
        Objects.requireNonNull(th2, "throwable is null");
        return new ir.g(new a.l(th2));
    }

    public static ir.m f(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new ir.m(obj);
    }

    public static p m(t tVar, p pVar, yq.b bVar) {
        Objects.requireNonNull(tVar, "source1 is null");
        Objects.requireNonNull(pVar, "source2 is null");
        return n(new a.C0063a(bVar), tVar, pVar);
    }

    @SafeVarargs
    public static <T, R> p<R> n(yq.j<? super Object[], ? extends R> jVar, t<? extends T>... tVarArr) {
        if (tVarArr.length == 0) {
            return e(new NoSuchElementException());
        }
        return new w(jVar, tVarArr);
    }

    @Override // wq.t
    public final void c(r<? super T> rVar) {
        Objects.requireNonNull(rVar, "observer is null");
        try {
            j(rVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            fe.b.o(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final T d() {
        cr.e eVar = new cr.e();
        c(eVar);
        if (eVar.getCount() != 0) {
            try {
                eVar.await();
            } catch (InterruptedException e10) {
                eVar.f11257d = true;
                xq.b bVar = eVar.f11256c;
                if (bVar != null) {
                    bVar.dispose();
                }
                throw nr.e.c(e10);
            }
        }
        Throwable th2 = eVar.f11255b;
        if (th2 == null) {
            return eVar.f11254a;
        }
        throw nr.e.c(th2);
    }

    public final ir.p g(o oVar) {
        Objects.requireNonNull(oVar, "scheduler is null");
        return new ir.p(this, oVar);
    }

    public final cr.g h(yq.e eVar, yq.e eVar2) {
        Objects.requireNonNull(eVar, "onSuccess is null");
        Objects.requireNonNull(eVar2, "onError is null");
        cr.g gVar = new cr.g(eVar, eVar2);
        c(gVar);
        return gVar;
    }

    public final xq.b i() {
        return h(ar.a.f6229d, ar.a.f6230e);
    }

    public abstract void j(r<? super T> rVar);

    public final ir.t k(o oVar) {
        Objects.requireNonNull(oVar, "scheduler is null");
        return new ir.t(this, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final j<T> l() {
        if (this instanceof br.a) {
            return ((br.a) this).a();
        }
        return new v(this);
    }
}
