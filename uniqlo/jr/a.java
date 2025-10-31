package jr;

import br.e;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MpscLinkedQueue.java */
/* loaded from: classes2.dex */
public final class a<T> implements e<T> {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<C0264a<T>> f20515a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0264a<T>> f20516b;

    /* compiled from: MpscLinkedQueue.java */
    /* renamed from: jr.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0264a<E> extends AtomicReference<C0264a<E>> {

        /* renamed from: a, reason: collision with root package name */
        public E f20517a;

        public C0264a() {
        }

        public C0264a(E e10) {
            this.f20517a = e10;
        }
    }

    public a() {
        AtomicReference<C0264a<T>> atomicReference = new AtomicReference<>();
        this.f20515a = atomicReference;
        AtomicReference<C0264a<T>> atomicReference2 = new AtomicReference<>();
        this.f20516b = atomicReference2;
        C0264a<T> c0264a = new C0264a<>();
        atomicReference2.lazySet(c0264a);
        atomicReference.getAndSet(c0264a);
    }

    @Override // br.f
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // br.f
    public final boolean isEmpty() {
        if (this.f20516b.get() == this.f20515a.get()) {
            return true;
        }
        return false;
    }

    @Override // br.f
    public final boolean offer(T t7) {
        if (t7 != null) {
            C0264a<T> c0264a = new C0264a<>(t7);
            this.f20515a.getAndSet(c0264a).lazySet(c0264a);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // br.e, br.f
    public final T poll() {
        C0264a<T> c0264a;
        AtomicReference<C0264a<T>> atomicReference = this.f20516b;
        C0264a<T> c0264a2 = atomicReference.get();
        C0264a<T> c0264a3 = (C0264a) c0264a2.get();
        if (c0264a3 != null) {
            T t7 = c0264a3.f20517a;
            c0264a3.f20517a = null;
            atomicReference.lazySet(c0264a3);
            return t7;
        }
        if (c0264a2 == this.f20515a.get()) {
            return null;
        }
        do {
            c0264a = (C0264a) c0264a2.get();
        } while (c0264a == null);
        T t10 = c0264a.f20517a;
        c0264a.f20517a = null;
        atomicReference.lazySet(c0264a);
        return t10;
    }
}
