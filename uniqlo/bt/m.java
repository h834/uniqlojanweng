package bt;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.k0;

/* compiled from: LockFreeLinkedList.kt */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6987a = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6988b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_prev");

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6989c = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static abstract class a extends bt.b<m> {

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final m f6990b;

        /* renamed from: c, reason: collision with root package name */
        public m f6991c;

        public a(@NotNull m mVar) {
            this.f6990b = mVar;
        }

        @Override // bt.b
        public final void b(m mVar, Object obj) {
            boolean z10;
            m mVar2;
            m mVar3 = mVar;
            boolean z11 = true;
            if (obj == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            m mVar4 = this.f6990b;
            if (z10) {
                mVar2 = mVar4;
            } else {
                mVar2 = this.f6991c;
            }
            if (mVar2 != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f6987a;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(mVar3, this, mVar2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(mVar3) != this) {
                        z11 = false;
                        break;
                    }
                }
                if (z11 && z10) {
                    m mVar5 = this.f6991c;
                    Intrinsics.c(mVar5);
                    mVar4.f(mVar5);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r6 = ((bt.t) r6).f7005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (r5.compareAndSet(r4, r2, r6) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (r5.get(r4) == r2) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        if (r7 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004e, code lost:
    
        r7 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6988b;
            m mVar = (m) atomicReferenceFieldUpdater.get(this);
            m mVar2 = mVar;
            while (true) {
                m mVar3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6987a;
                    Object obj = atomicReferenceFieldUpdater2.get(mVar2);
                    boolean z10 = false;
                    if (obj == this) {
                        if (mVar == mVar2) {
                            return mVar2;
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, mVar, mVar2)) {
                                z10 = true;
                                break;
                            }
                            if (atomicReferenceFieldUpdater.get(this) != mVar) {
                                break;
                            }
                        }
                        if (z10) {
                            return mVar2;
                        }
                    } else {
                        if (k()) {
                            return null;
                        }
                        if (obj == null) {
                            return mVar2;
                        }
                        if (obj instanceof s) {
                            ((s) obj).a(mVar2);
                            break;
                        }
                        if (obj instanceof t) {
                            if (mVar3 != null) {
                                break;
                            }
                            mVar2 = (m) atomicReferenceFieldUpdater.get(mVar2);
                        } else {
                            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                            mVar3 = mVar2;
                            mVar2 = (m) obj;
                        }
                    }
                }
                mVar2 = mVar3;
            }
        }
    }

    public final void f(m mVar) {
        boolean z10;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6988b;
            m mVar2 = (m) atomicReferenceFieldUpdater.get(mVar);
            if (g() != mVar) {
                return;
            }
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(mVar, mVar2, this)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(mVar) != mVar2) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
        if (k()) {
            mVar.d();
        }
    }

    @NotNull
    public final Object g() {
        while (true) {
            Object obj = f6987a.get(this);
            if (!(obj instanceof s)) {
                return obj;
            }
            ((s) obj).a(this);
        }
    }

    @NotNull
    public final m h() {
        t tVar;
        m mVar;
        Object g4 = g();
        if (g4 instanceof t) {
            tVar = (t) g4;
        } else {
            tVar = null;
        }
        if (tVar == null || (mVar = tVar.f7005a) == null) {
            Intrinsics.d(g4, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            return (m) g4;
        }
        return mVar;
    }

    @NotNull
    public final m i() {
        m d5 = d();
        if (d5 == null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6988b;
            Object obj = atomicReferenceFieldUpdater.get(this);
            while (true) {
                d5 = (m) obj;
                if (!d5.k()) {
                    break;
                }
                obj = atomicReferenceFieldUpdater.get(d5);
            }
        }
        return d5;
    }

    public boolean k() {
        return g() instanceof t;
    }

    @NotNull
    public String toString() {
        return new ms.p(this) { // from class: bt.m.b
            @Override // ts.e
            public final Object get() {
                return this.f23697b.getClass().getSimpleName();
            }
        } + '@' + k0.a(this);
    }
}
