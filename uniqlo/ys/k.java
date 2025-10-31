package ys;

import bt.w;
import bt.y;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.q2;

/* compiled from: BufferedChannel.kt */
/* loaded from: classes2.dex */
public final class k<E> extends w<k<E>> {

    /* renamed from: e, reason: collision with root package name */
    public final b<E> f37804e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final AtomicReferenceArray f37805f;

    public k(long j10, k<E> kVar, b<E> bVar, int i10) {
        super(j10, kVar, i10);
        this.f37804e = bVar;
        this.f37805f = new AtomicReferenceArray(e.f37780b * 2);
    }

    @Override // bt.w
    public final int f() {
        return e.f37780b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x005b, code lost:
    
        m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005e, code lost:
    
        if (r1 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0060, code lost:
    
        kotlin.jvm.internal.Intrinsics.c(r4);
        r7 = r4.f37764b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0065, code lost:
    
        if (r7 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0067, code lost:
    
        bt.j.a(r7, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    @Override // bt.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i10, @NotNull CoroutineContext coroutineContext) {
        boolean z10;
        y yVar;
        int i11 = e.f37780b;
        if (i10 >= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 -= i11;
        }
        Object obj = this.f37805f.get(i10 * 2);
        while (true) {
            Object k10 = k(i10);
            boolean z11 = k10 instanceof q2;
            b<E> bVar = this.f37804e;
            if (!z11 && !(k10 instanceof u)) {
                if (k10 == e.f37787j || k10 == e.f37788k) {
                    break;
                }
                if (k10 != e.f37785g && k10 != e.f37784f) {
                    if (k10 == e.f37786i || k10 == e.f37782d || k10 == e.f37789l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + k10).toString());
                }
            } else {
                if (z10) {
                    yVar = e.f37787j;
                } else {
                    yVar = e.f37788k;
                }
                if (j(i10, k10, yVar)) {
                    m(i10, null);
                    l(i10, !z10);
                    if (z10) {
                        Intrinsics.c(bVar);
                        Function1<E, Unit> function1 = bVar.f37764b;
                        if (function1 != null) {
                            bt.j.a(function1, obj, coroutineContext);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final boolean j(int i10, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f37805f;
        int i11 = (i10 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
            if (atomicReferenceArray.get(i11) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i10) {
        return this.f37805f.get((i10 * 2) + 1);
    }

    public final void l(int i10, boolean z10) {
        if (z10) {
            b<E> bVar = this.f37804e;
            Intrinsics.c(bVar);
            bVar.L((this.f7008c * e.f37780b) + i10);
        }
        h();
    }

    public final void m(int i10, Object obj) {
        this.f37805f.lazySet(i10 * 2, obj);
    }

    public final void n(int i10, y yVar) {
        this.f37805f.set((i10 * 2) + 1, yVar);
    }
}
