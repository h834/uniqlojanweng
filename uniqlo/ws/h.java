package ws;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final bt.y f34938a = new bt.y("REMOVED_TASK");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final bt.y f34939b = new bt.y("CLOSED_EMPTY");

    public static o0 a(g0 g0Var, Function2 function2) {
        o0 o0Var;
        kotlin.coroutines.e eVar = kotlin.coroutines.e.f21798a;
        i0 i0Var = i0.DEFAULT;
        CoroutineContext b9 = b0.b(g0Var, eVar);
        if (i0Var.isLazy()) {
            o0Var = new x1(b9, function2);
        } else {
            o0Var = new o0(b9, true);
        }
        i0Var.invoke(function2, o0Var, o0Var);
        return o0Var;
    }

    @NotNull
    public static final m b(@NotNull cs.a aVar) {
        m mVar;
        m mVar2;
        boolean z10;
        boolean z11 = true;
        if (!(aVar instanceof bt.i)) {
            return new m(1, aVar);
        }
        bt.i iVar = (bt.i) aVar;
        iVar.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bt.i.f6972p;
            Object obj = atomicReferenceFieldUpdater.get(iVar);
            bt.y yVar = bt.j.f6978b;
            mVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(iVar, yVar);
                mVar2 = null;
                break;
            }
            if (obj instanceof m) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(iVar, obj, yVar)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(iVar) != obj) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    mVar2 = (m) obj;
                    break;
                }
            } else if (obj != yVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (mVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = m.f34951i;
            Object obj2 = atomicReferenceFieldUpdater2.get(mVar2);
            if ((obj2 instanceof v) && ((v) obj2).f35001d != null) {
                mVar2.p();
                z11 = false;
            } else {
                m.f34950f.set(mVar2, 536870911);
                atomicReferenceFieldUpdater2.set(mVar2, b.f34892a);
            }
            if (z11) {
                mVar = mVar2;
            }
            if (mVar != null) {
                return mVar;
            }
        }
        return new m(2, aVar);
    }

    public static h2 c(g0 g0Var, d0 d0Var, Function2 function2, int i10) {
        i0 i0Var;
        h2 h2Var;
        CoroutineContext coroutineContext = d0Var;
        if ((i10 & 1) != 0) {
            coroutineContext = kotlin.coroutines.e.f21798a;
        }
        if ((i10 & 2) != 0) {
            i0Var = i0.DEFAULT;
        } else {
            i0Var = null;
        }
        CoroutineContext b9 = b0.b(g0Var, coroutineContext);
        if (i0Var.isLazy()) {
            h2Var = new y1(b9, function2);
        } else {
            h2Var = new h2(b9, true);
        }
        i0Var.invoke(function2, h2Var, h2Var);
        return h2Var;
    }

    public static final Object d(@NotNull cs.a frame, @NotNull CoroutineContext coroutineContext, @NotNull Function2 function2) {
        CoroutineContext a10;
        Object a11;
        CoroutineContext context = frame.getContext();
        boolean z10 = false;
        if (!((Boolean) coroutineContext.fold(Boolean.FALSE, c0.f34905a)).booleanValue()) {
            a10 = context.plus(coroutineContext);
        } else {
            a10 = b0.a(context, coroutineContext, false);
        }
        r1.c(a10);
        if (a10 == context) {
            bt.v vVar = new bt.v(frame, a10);
            a11 = ct.a.a(vVar, vVar, function2);
        } else {
            d.a aVar = kotlin.coroutines.d.f21796l;
            if (Intrinsics.a(a10.get(aVar), context.get(aVar))) {
                o2 o2Var = new o2(frame, a10);
                CoroutineContext coroutineContext2 = o2Var.f34890c;
                Object b9 = bt.a0.b(coroutineContext2, null);
                try {
                    Object a12 = ct.a.a(o2Var, o2Var, function2);
                    bt.a0.a(coroutineContext2, b9);
                    a11 = a12;
                } catch (Throwable th2) {
                    bt.a0.a(coroutineContext2, b9);
                    throw th2;
                }
            } else {
                s0 s0Var = new s0(frame, a10);
                try {
                    cs.a c10 = ds.b.c(ds.b.b(function2, s0Var, s0Var));
                    h.a aVar2 = yr.h.f37737b;
                    bt.j.c(c10, Unit.f21786a, null);
                    while (true) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = s0.f34971e;
                        int i10 = atomicIntegerFieldUpdater.get(s0Var);
                        if (i10 != 0) {
                            if (i10 != 2) {
                                throw new IllegalStateException("Already suspended".toString());
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(s0Var, 0, 1)) {
                            z10 = true;
                            break;
                        }
                    }
                    if (z10) {
                        a11 = ds.a.COROUTINE_SUSPENDED;
                    } else {
                        a11 = w1.a(s0Var.F());
                        if (a11 instanceof w) {
                            throw ((w) a11).f35005a;
                        }
                    }
                } catch (Throwable th3) {
                    h.a aVar3 = yr.h.f37737b;
                    s0Var.resumeWith(yr.i.a(th3));
                    throw th3;
                }
            }
        }
        if (a11 == ds.a.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return a11;
    }
}
