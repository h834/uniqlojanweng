package lq;

import java.util.concurrent.Callable;

/* compiled from: FlowableScalarXMap.java */
/* loaded from: classes2.dex */
public final class w {

    /* compiled from: FlowableScalarXMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends bq.e<R> {

        /* renamed from: b, reason: collision with root package name */
        public final T f22934b;

        /* renamed from: c, reason: collision with root package name */
        public final fq.c<? super T, ? extends qt.a<? extends R>> f22935c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(fq.c cVar, Object obj) {
            this.f22934b = obj;
            this.f22935c = cVar;
        }

        @Override // bq.e
        public final void e(qt.b<? super R> bVar) {
            try {
                qt.a<? extends R> apply = this.f22935c.apply(this.f22934b);
                aj.t.Z(apply, "The mapper returned a null Publisher");
                qt.a<? extends R> aVar = apply;
                if (aVar instanceof Callable) {
                    try {
                        Object call = ((Callable) aVar).call();
                        if (call == null) {
                            sq.d.complete(bVar);
                            return;
                        } else {
                            bVar.d(new sq.e(call, bVar));
                            return;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        sq.d.error(th2, bVar);
                        return;
                    }
                }
                aVar.a(bVar);
            } catch (Throwable th3) {
                sq.d.error(th3, bVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(bq.e eVar, qt.b bVar, fq.c cVar) {
        if (eVar instanceof Callable) {
            try {
                Object call = ((Callable) eVar).call();
                if (call == null) {
                    sq.d.complete(bVar);
                    return true;
                }
                try {
                    Object apply = cVar.apply(call);
                    aj.t.Z(apply, "The mapper returned a null Publisher");
                    qt.a aVar = (qt.a) apply;
                    if (aVar instanceof Callable) {
                        try {
                            Object call2 = ((Callable) aVar).call();
                            if (call2 == null) {
                                sq.d.complete(bVar);
                                return true;
                            }
                            bVar.d(new sq.e(call2, bVar));
                        } catch (Throwable th2) {
                            a7.g.P(th2);
                            sq.d.error(th2, bVar);
                            return true;
                        }
                    } else {
                        aVar.a(bVar);
                    }
                    return true;
                } catch (Throwable th3) {
                    a7.g.P(th3);
                    sq.d.error(th3, bVar);
                    return true;
                }
            } catch (Throwable th4) {
                a7.g.P(th4);
                sq.d.error(th4, bVar);
                return true;
            }
        }
        return false;
    }
}
