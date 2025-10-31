package bt;

import bt.w;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.c2;

/* compiled from: ConcurrentLinkedList.kt */
/* loaded from: classes2.dex */
public abstract class w<S extends w<S>> extends e<S> implements c2 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f7007d = AtomicIntegerFieldUpdater.newUpdater(w.class, "cleanedAndPointers");

    /* renamed from: c, reason: collision with root package name */
    public final long f7008c;
    private volatile int cleanedAndPointers;

    public w(long j10, S s10, int i10) {
        super(s10);
        this.f7008c = j10;
        this.cleanedAndPointers = i10 << 16;
    }

    @Override // bt.e
    public final boolean c() {
        boolean z10;
        if (f7007d.get(this) != f()) {
            return false;
        }
        if (b() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        boolean z10;
        if (f7007d.addAndGet(this, -65536) != f()) {
            return false;
        }
        if (b() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        return true;
    }

    public abstract int f();

    public abstract void g(int i10, @NotNull CoroutineContext coroutineContext);

    public final void h() {
        if (f7007d.incrementAndGet(this) == f()) {
            d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        boolean z10;
        boolean z11;
        do {
            atomicIntegerFieldUpdater = f7007d;
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == f()) {
                if (b() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    z10 = false;
                    if (z10) {
                        return false;
                    }
                }
            }
            z10 = true;
            if (z10) {
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
