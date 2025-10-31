package wq;

import ar.a;
import java.util.Objects;

/* compiled from: Completable.java */
/* loaded from: classes2.dex */
public abstract class b implements d {
    @SafeVarargs
    public static b e(d... dVarArr) {
        if (dVarArr.length == 0) {
            return dr.f.f12276a;
        }
        if (dVarArr.length == 1) {
            d dVar = dVarArr[0];
            Objects.requireNonNull(dVar, "source is null");
            if (dVar instanceof b) {
                return (b) dVar;
            }
            return new dr.k(dVar);
        }
        return new dr.b(dVarArr);
    }

    public static dr.g i(Throwable th2) {
        Objects.requireNonNull(th2, "throwable is null");
        return new dr.g(th2);
    }

    @SafeVarargs
    public static b j(d... dVarArr) {
        if (dVarArr.length == 0) {
            return dr.f.f12276a;
        }
        if (dVarArr.length == 1) {
            d dVar = dVarArr[0];
            Objects.requireNonNull(dVar, "source is null");
            if (dVar instanceof b) {
                return (b) dVar;
            }
            return new dr.k(dVar);
        }
        return new dr.m(dVarArr);
    }

    @Override // wq.d
    public final void b(c cVar) {
        Objects.requireNonNull(cVar, "observer is null");
        try {
            n(cVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final dr.a c(d dVar) {
        Objects.requireNonNull(dVar, "next is null");
        return new dr.a(this, dVar);
    }

    public final ir.b d(p pVar) {
        Objects.requireNonNull(pVar, "next is null");
        return new ir.b(pVar, this);
    }

    public final dr.q f(yq.a aVar) {
        a.i iVar = ar.a.f6229d;
        return h(iVar, iVar, aVar, ar.a.f6228c);
    }

    public final dr.q g(yq.e eVar) {
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        return h(iVar, eVar, hVar, hVar);
    }

    public final dr.q h(yq.e eVar, yq.e eVar2, yq.a aVar, yq.a aVar2) {
        return new dr.q(this, eVar, eVar2, aVar, aVar2);
    }

    public final dr.o k(o oVar) {
        Objects.requireNonNull(oVar, "scheduler is null");
        return new dr.o(this, oVar);
    }

    public final dr.p l() {
        return new dr.p(this, ar.a.f6231f);
    }

    public final xq.b m() {
        cr.j jVar = new cr.j();
        b(jVar);
        return jVar;
    }

    public abstract void n(c cVar);

    public final dr.s o(o oVar) {
        Objects.requireNonNull(oVar, "scheduler is null");
        return new dr.s(this, oVar);
    }
}
