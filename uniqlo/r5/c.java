package r5;

import ce.e;
import r5.a;

/* compiled from: SettableFuture.java */
/* loaded from: classes.dex */
public final class c<V> extends a<V> {
    public final boolean i(V v4) {
        if (v4 == null) {
            v4 = (V) a.f29014i;
        }
        if (a.f29013f.b(this, null, v4)) {
            a.b(this);
            return true;
        }
        return false;
    }

    public final boolean j(Throwable th2) {
        th2.getClass();
        if (a.f29013f.b(this, null, new a.c(th2))) {
            a.b(this);
            return true;
        }
        return false;
    }

    public final boolean k(e<? extends V> eVar) {
        a.c cVar;
        eVar.getClass();
        Object obj = this.f29015a;
        if (obj == null) {
            if (eVar.isDone()) {
                if (!a.f29013f.b(this, null, a.f(eVar))) {
                    return false;
                }
                a.b(this);
            } else {
                a.f fVar = new a.f(this, eVar);
                if (a.f29013f.b(this, null, fVar)) {
                    try {
                        eVar.d(fVar, b.INSTANCE);
                    } catch (Throwable th2) {
                        try {
                            cVar = new a.c(th2);
                        } catch (Throwable unused) {
                            cVar = a.c.f29022b;
                        }
                        a.f29013f.b(this, fVar, cVar);
                    }
                } else {
                    obj = this.f29015a;
                }
            }
            return true;
        }
        if (!(obj instanceof a.b)) {
            return false;
        }
        eVar.cancel(((a.b) obj).f29020a);
        return false;
    }
}
