package ws;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletionHandlerException;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes2.dex */
public class m<T> extends t0<T> implements l<T>, es.d, q2 {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f34950f = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decisionAndIndex");

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f34951i = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state");

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f34952p = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final cs.a<T> f34953d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f34954e;

    public m(int i10, @NotNull cs.a aVar) {
        super(i10);
        this.f34953d = aVar;
        this.f34954e = aVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = b.f34892a;
    }

    public static Object C(c2 c2Var, Object obj, int i10, Function1 function1) {
        j jVar;
        if (!(obj instanceof w)) {
            boolean z10 = true;
            if (i10 != 1 && i10 != 2) {
                z10 = false;
            }
            if (z10) {
                if (function1 != null || (c2Var instanceof j)) {
                    if (c2Var instanceof j) {
                        jVar = (j) c2Var;
                    } else {
                        jVar = null;
                    }
                    return new v(obj, jVar, function1, (CancellationException) null, 16);
                }
                return obj;
            }
            return obj;
        }
        return obj;
    }

    public static void y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        p();
        cancel(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A() {
        bt.i iVar;
        cs.a<T> aVar = this.f34953d;
        Throwable th2 = null;
        if (aVar instanceof bt.i) {
            iVar = (bt.i) aVar;
        } else {
            iVar = null;
        }
        if (iVar == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bt.i.f6972p;
            Object obj = atomicReferenceFieldUpdater.get(iVar);
            bt.y yVar = bt.j.f6978b;
            boolean z10 = false;
            if (obj != yVar) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(iVar, obj, null)) {
                        z10 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(iVar) != obj) {
                        break;
                    }
                }
                if (z10) {
                    th2 = (Throwable) obj;
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(iVar, yVar, this)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(iVar) != yVar) {
                    break;
                }
            }
            if (z10) {
                break;
            }
        }
    }

    public final void B(Object obj, int i10, Function1<? super Throwable, Unit> function1) {
        boolean z10;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34951i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            z10 = false;
            if (obj2 instanceof c2) {
                Object C = C((c2) obj2, obj, i10, function1);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, C)) {
                        z10 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
            } else {
                if (obj2 instanceof o) {
                    o oVar = (o) obj2;
                    oVar.getClass();
                    if (o.f34961c.compareAndSet(oVar, 0, 1)) {
                        if (function1 != null) {
                            l(function1, oVar.f35005a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        } while (!z10);
        if (!x()) {
            p();
        }
        q(i10);
    }

    public final bt.y D(Object obj, Function1 function1) {
        bt.y yVar;
        boolean z10;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34951i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z11 = obj2 instanceof c2;
            yVar = n.f34958a;
            if (z11) {
                Object C = C((c2) obj2, obj, this.f34973c, function1);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, C)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z10 = false;
                        break;
                    }
                }
            } else {
                boolean z12 = obj2 instanceof v;
                return null;
            }
        } while (!z10);
        if (!x()) {
            p();
        }
        return yVar;
    }

    @Override // ws.t0
    public final void a(Object obj, @NotNull CancellationException cancellationException) {
        boolean z10;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34951i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof c2)) {
                if (obj2 instanceof w) {
                    return;
                }
                boolean z11 = true;
                if (obj2 instanceof v) {
                    v vVar = (v) obj2;
                    if (vVar.f35002e != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        v a10 = v.a(vVar, null, cancellationException, 15);
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, a10)) {
                                break;
                            } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                z11 = false;
                                break;
                            }
                        }
                        if (z11) {
                            j jVar = vVar.f34999b;
                            if (jVar != null) {
                                j(jVar, cancellationException);
                            }
                            Function1<Throwable, Unit> function1 = vVar.f35000c;
                            if (function1 != null) {
                                l(function1, cancellationException);
                                return;
                            }
                            return;
                        }
                    } else {
                        throw new IllegalStateException("Must be called at most once".toString());
                    }
                } else {
                    v vVar2 = new v(obj2, (j) null, (Function1) null, cancellationException, 14);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, vVar2)) {
                            break;
                        } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        return;
                    }
                }
            } else {
                throw new IllegalStateException("Not completed".toString());
            }
        }
    }

    @Override // ws.l
    public final bt.y b(Object obj, Function1 function1) {
        return D(obj, function1);
    }

    @Override // ws.t0
    @NotNull
    public final cs.a<T> c() {
        return this.f34953d;
    }

    @Override // ws.l
    public final boolean cancel(Throwable th2) {
        Object obj;
        boolean z10;
        boolean z11;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34951i;
            obj = atomicReferenceFieldUpdater.get(this);
            z10 = false;
            if (!(obj instanceof c2)) {
                return false;
            }
            if (!(obj instanceof j) && !(obj instanceof bt.w)) {
                z11 = false;
            } else {
                z11 = true;
            }
            o oVar = new o(this, th2, z11);
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    z10 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
        } while (!z10);
        c2 c2Var = (c2) obj;
        if (c2Var instanceof j) {
            j((j) obj, th2);
        } else if (c2Var instanceof bt.w) {
            m((bt.w) obj, th2);
        }
        if (!x()) {
            p();
        }
        q(this.f34973c);
        return true;
    }

    @Override // ws.t0
    public final Throwable d(Object obj) {
        Throwable d5 = super.d(obj);
        if (d5 == null) {
            return null;
        }
        return d5;
    }

    @Override // ws.q2
    public final void e(@NotNull bt.w<?> wVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        boolean z10;
        do {
            atomicIntegerFieldUpdater = f34950f;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) == 536870911) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        w(wVar);
    }

    @Override // ws.l
    public final bt.y f(@NotNull Throwable th2) {
        return D(new w(th2, false), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ws.t0
    public final <T> T g(Object obj) {
        if (obj instanceof v) {
            return (T) ((v) obj).f34998a;
        }
        return obj;
    }

    @Override // es.d
    public final es.d getCallerFrame() {
        cs.a<T> aVar = this.f34953d;
        if (aVar instanceof es.d) {
            return (es.d) aVar;
        }
        return null;
    }

    @Override // cs.a
    @NotNull
    public final CoroutineContext getContext() {
        return this.f34954e;
    }

    @Override // ws.t0
    public final Object i() {
        return f34951i.get(this);
    }

    public final void j(@NotNull j jVar, Throwable th2) {
        try {
            jVar.g(th2);
        } catch (Throwable th3) {
            f0.a(this.f34954e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // ws.l
    public final void k(T t7, Function1<? super Throwable, Unit> function1) {
        B(t7, this.f34973c, function1);
    }

    public final void l(@NotNull Function1<? super Throwable, Unit> function1, @NotNull Throwable th2) {
        try {
            function1.invoke(th2);
        } catch (Throwable th3) {
            f0.a(this.f34954e, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void m(bt.w<?> wVar, Throwable th2) {
        boolean z10;
        CoroutineContext coroutineContext = this.f34954e;
        int i10 = f34950f.get(this) & 536870911;
        if (i10 != 536870911) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                wVar.g(i10, coroutineContext);
                return;
            } catch (Throwable th3) {
                f0.a(coroutineContext, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
                return;
            }
        }
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
    }

    @Override // ws.l
    public final void n(@NotNull d0 d0Var, Unit unit) {
        bt.i iVar;
        d0 d0Var2;
        int i10;
        cs.a<T> aVar = this.f34953d;
        if (aVar instanceof bt.i) {
            iVar = (bt.i) aVar;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            d0Var2 = iVar.f6973d;
        } else {
            d0Var2 = null;
        }
        if (d0Var2 == d0Var) {
            i10 = 4;
        } else {
            i10 = this.f34973c;
        }
        B(unit, i10, null);
    }

    @Override // ws.l
    public final void o(@NotNull Object obj) {
        q(this.f34973c);
    }

    public final void p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34952p;
        y0 y0Var = (y0) atomicReferenceFieldUpdater.get(this);
        if (y0Var == null) {
            return;
        }
        y0Var.dispose();
        atomicReferenceFieldUpdater.set(this, b2.f34897a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r7 != 4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        r1 = r6.f34953d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r0 != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if ((r1 instanceof bt.i) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r7 == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r7 != 2) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r5 = r6.f34973c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r5 == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r5 != 2) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r7 != r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        r7 = ((bt.i) r1).f6973d;
        r0 = r1.getContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r7.I0() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        r7.G0(r0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        r7 = ws.k2.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (r7.M0() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        r7.K0(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006e, code lost:
    
        r7.L0(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        ws.u0.a(r6, r1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
    
        if (r7.O0() != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0088, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x004a, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0043, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0089, code lost:
    
        ws.u0.a(r6, r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0032, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        if (r0 == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i10) {
        boolean z10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f34950f;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            boolean z11 = false;
            if (i12 != 0) {
                if (i12 == 1) {
                    z10 = false;
                } else {
                    throw new IllegalStateException("Already resumed".toString());
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i11, (536870911 & i11) + 1073741824)) {
                z10 = true;
                break;
            }
        }
    }

    @NotNull
    public Throwable r(@NotNull t1 t1Var) {
        return t1Var.getCancellationException();
    }

    @Override // cs.a
    public final void resumeWith(@NotNull Object obj) {
        Throwable a10 = yr.h.a(obj);
        if (a10 != null) {
            obj = new w(a10, false);
        }
        B(obj, this.f34973c, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (((ws.y0) ws.m.f34952p.get(r8)) != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (r0 == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        A();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        return ds.a.COROUTINE_SUSPENDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r0 == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        A();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        r0 = ws.m.f34951i.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if ((r0 instanceof ws.w) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        r1 = r8.f34973c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r1 == 1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r1 != 2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r4 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r1 = (ws.o1) r8.f34954e.get(ws.o1.b.f34963a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (r1 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r1.isActive() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        r1 = r1.getCancellationException();
        a(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        return g(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        throw ((ws.w) r0).f35005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        if (r1 == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s() {
        boolean z10;
        boolean x10 = x();
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f34950f;
            int i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            boolean z11 = false;
            if (i11 != 0) {
                if (i11 == 2) {
                    z10 = false;
                } else {
                    throw new IllegalStateException("Already suspended".toString());
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i10, (536870911 & i10) + 536870912)) {
                z10 = true;
                break;
            }
        }
    }

    public final void t() {
        y0 u = u();
        if (u != null && (!(f34951i.get(this) instanceof c2))) {
            u.dispose();
            f34952p.set(this, b2.f34897a);
        }
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z());
        sb2.append('(');
        sb2.append(k0.b(this.f34953d));
        sb2.append("){");
        Object obj = f34951i.get(this);
        if (obj instanceof c2) {
            str = "Active";
        } else if (obj instanceof o) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(k0.a(this));
        return sb2.toString();
    }

    public final y0 u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        o1 o1Var = (o1) this.f34954e.get(o1.b.f34963a);
        if (o1Var == null) {
            return null;
        }
        y0 a10 = o1.a.a(o1Var, true, new p(this), 2);
        do {
            atomicReferenceFieldUpdater = f34952p;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, a10)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return a10;
    }

    public final void v(@NotNull Function1<? super Throwable, Unit> function1) {
        j l1Var;
        if (function1 instanceof j) {
            l1Var = (j) function1;
        } else {
            l1Var = new l1(function1);
        }
        w(l1Var);
    }

    public final void w(Object obj) {
        boolean z10;
        boolean z11;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34951i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z12 = true;
            if (obj2 instanceof b) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z12 = false;
                        break;
                    }
                }
                if (z12) {
                    return;
                }
            } else {
                if (obj2 instanceof j) {
                    z10 = true;
                } else {
                    z10 = obj2 instanceof bt.w;
                }
                Throwable th2 = null;
                if (!z10) {
                    boolean z13 = obj2 instanceof w;
                    if (z13) {
                        w wVar = (w) obj2;
                        wVar.getClass();
                        if (w.f35004b.compareAndSet(wVar, 0, 1)) {
                            if (obj2 instanceof o) {
                                if (!z13) {
                                    wVar = null;
                                }
                                if (wVar != null) {
                                    th2 = wVar.f35005a;
                                }
                                if (obj instanceof j) {
                                    j((j) obj, th2);
                                    return;
                                } else {
                                    Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                    m((bt.w) obj, th2);
                                    return;
                                }
                            }
                            return;
                        }
                        y(obj, obj2);
                        throw null;
                    }
                    if (obj2 instanceof v) {
                        v vVar = (v) obj2;
                        if (vVar.f34999b == null) {
                            if (obj instanceof bt.w) {
                                return;
                            }
                            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                            j jVar = (j) obj;
                            Throwable th3 = vVar.f35002e;
                            if (th3 != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                j(jVar, th3);
                                return;
                            }
                            v a10 = v.a(vVar, jVar, null, 29);
                            while (true) {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, a10)) {
                                    break;
                                } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                    z12 = false;
                                    break;
                                }
                            }
                            if (z12) {
                                return;
                            }
                        } else {
                            y(obj, obj2);
                            throw null;
                        }
                    } else {
                        if (obj instanceof bt.w) {
                            return;
                        }
                        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        v vVar2 = new v(obj2, (j) obj, (Function1) null, (CancellationException) null, 28);
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, vVar2)) {
                                break;
                            } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                z12 = false;
                                break;
                            }
                        }
                        if (z12) {
                            return;
                        }
                    }
                } else {
                    y(obj, obj2);
                    throw null;
                }
            }
        }
    }

    public final boolean x() {
        boolean z10;
        boolean z11;
        if (this.f34973c == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cs.a<T> aVar = this.f34953d;
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (bt.i.f6972p.get((bt.i) aVar) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String z() {
        return "CancellableContinuation";
    }
}
