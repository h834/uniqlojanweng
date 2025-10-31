package bt;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: LockFreeTaskQueue.kt */
/* loaded from: classes2.dex */
public class n<E> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6992a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_cur");
    private volatile Object _cur = new o(8, false);

    public final boolean a(@NotNull E e10) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6992a;
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            int a10 = oVar.a(e10);
            if (a10 == 0) {
                return true;
            }
            if (a10 != 1) {
                if (a10 == 2) {
                    return false;
                }
            } else {
                o<E> c10 = oVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, oVar, c10) && atomicReferenceFieldUpdater.get(this) == oVar) {
                }
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6992a;
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            if (oVar.b()) {
                return;
            }
            o<E> c10 = oVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, oVar, c10) && atomicReferenceFieldUpdater.get(this) == oVar) {
            }
        }
    }

    public final int c() {
        o oVar = (o) f6992a.get(this);
        oVar.getClass();
        long j10 = o.f6994f.get(oVar);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j10) >> 0))) & 1073741823;
    }

    public final E d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6992a;
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) oVar.d();
            if (e10 != o.f6995g) {
                return e10;
            }
            o<E> c10 = oVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, oVar, c10) && atomicReferenceFieldUpdater.get(this) == oVar) {
            }
        }
    }
}
