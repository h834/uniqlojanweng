package cr;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import wq.n;
import yb.x1;

/* compiled from: QueueDrainObserver.java */
/* loaded from: classes2.dex */
public abstract class l<T, U, V> extends x1 implements n<T> {

    /* renamed from: c, reason: collision with root package name */
    public final n<? super V> f11272c;

    /* renamed from: d, reason: collision with root package name */
    public final br.e<U> f11273d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f11274e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f11275f;

    public l(qr.a aVar, jr.a aVar2) {
        super(7);
        this.f11272c = aVar;
        this.f11273d = aVar2;
    }

    public abstract void h(Object obj, n nVar);

    public final boolean i() {
        if (((AtomicInteger) this.f37430b).getAndIncrement() == 0) {
            return true;
        }
        return false;
    }

    public final void j(Collection collection, xq.b bVar) {
        Object obj = this.f37430b;
        AtomicInteger atomicInteger = (AtomicInteger) obj;
        int i10 = atomicInteger.get();
        n<? super V> nVar = this.f11272c;
        br.e<U> eVar = this.f11273d;
        if (i10 == 0 && atomicInteger.compareAndSet(0, 1)) {
            if (eVar.isEmpty()) {
                h(collection, nVar);
                if (((AtomicInteger) obj).addAndGet(-1) == 0) {
                    return;
                }
            } else {
                eVar.offer(collection);
            }
        } else {
            eVar.offer(collection);
            if (!i()) {
                return;
            }
        }
        a7.g.F(eVar, nVar, bVar, this);
    }
}
