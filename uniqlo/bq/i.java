package bq;

import com.google.protobuf.u;
import hq.a;

/* compiled from: Maybe.java */
/* loaded from: classes2.dex */
public abstract class i<T> implements l<T> {
    public static <T> i<T> c() {
        return mq.d.f23617a;
    }

    public static <T> i<T> e(T t7) {
        if (t7 != null) {
            return new mq.m(t7);
        }
        throw new NullPointerException("item is null");
    }

    @Override // bq.l
    public final void a(k<? super T> kVar) {
        if (kVar != null) {
            try {
                g(kVar);
                return;
            } catch (NullPointerException e10) {
                throw e10;
            } catch (Throwable th2) {
                a7.g.P(th2);
                NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                nullPointerException.initCause(th2);
                throw nullPointerException;
            }
        }
        throw new NullPointerException("observer is null");
    }

    public final i b(u uVar) {
        if (uVar != null) {
            return h(e(uVar));
        }
        throw new NullPointerException("item is null");
    }

    public final i f(i iVar) {
        if (iVar != null) {
            return new mq.p(this, new a.g(iVar));
        }
        throw new NullPointerException("next is null");
    }

    public abstract void g(k<? super T> kVar);

    public final i h(i iVar) {
        if (iVar != null) {
            return new mq.s(this, iVar);
        }
        throw new NullPointerException("other is null");
    }
}
