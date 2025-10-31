package bq;

/* compiled from: Completable.java */
/* loaded from: classes2.dex */
public abstract class b implements d {
    @Override // bq.d
    public final void b(c cVar) {
        if (cVar != null) {
            try {
                e(cVar);
                return;
            } catch (NullPointerException e10) {
                throw e10;
            } catch (Throwable th2) {
                a7.g.P(th2);
                uq.a.b(th2);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                nullPointerException.initCause(th2);
                throw nullPointerException;
            }
        }
        throw new NullPointerException("s is null");
    }

    public final kq.a c(b bVar) {
        return new kq.a(new d[]{this, bVar});
    }

    public final jq.e d() {
        jq.e eVar = new jq.e();
        b(eVar);
        return eVar;
    }

    public abstract void e(c cVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> i<T> f() {
        if (this instanceof iq.c) {
            return ((iq.c) this).b();
        }
        return new mq.j(this);
    }
}
