package bq;

import aj.t;
import com.google.android.gms.common.api.a;
import java.util.concurrent.atomic.AtomicReference;
import lq.v;

/* compiled from: Flowable.java */
/* loaded from: classes2.dex */
public abstract class e<T> implements qt.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6943a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @Override // qt.a
    public final void a(qt.b<? super T> bVar) {
        if (bVar instanceof h) {
            d((h) bVar);
        } else {
            if (bVar != null) {
                d(new rq.d(bVar));
                return;
            }
            throw new NullPointerException("s is null");
        }
    }

    public final lq.j b(fq.c cVar) {
        if (cVar != null) {
            t.g0(a.e.API_PRIORITY_OTHER, "maxConcurrency");
            return new lq.j(this, cVar);
        }
        throw new NullPointerException("mapper is null");
    }

    public final v c() {
        int i10 = f6943a;
        t.g0(i10, "bufferSize");
        AtomicReference atomicReference = new AtomicReference();
        return new v(new v.a(atomicReference, i10), this, atomicReference, i10);
    }

    public final void d(h<? super T> hVar) {
        if (hVar != null) {
            try {
                e(hVar);
                return;
            } catch (NullPointerException e10) {
                throw e10;
            } catch (Throwable th2) {
                a7.g.P(th2);
                uq.a.b(th2);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException.initCause(th2);
                throw nullPointerException;
            }
        }
        throw new NullPointerException("s is null");
    }

    public abstract void e(qt.b<? super T> bVar);
}
