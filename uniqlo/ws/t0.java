package ws;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: DispatchedTask.kt */
/* loaded from: classes2.dex */
public abstract class t0<T> extends dt.g {

    /* renamed from: c, reason: collision with root package name */
    public int f34973c;

    public t0(int i10) {
        this.f34973c = i10;
    }

    @NotNull
    public abstract cs.a<T> c();

    public Throwable d(Object obj) {
        w wVar;
        if (obj instanceof w) {
            wVar = (w) obj;
        } else {
            wVar = null;
        }
        if (wVar == null) {
            return null;
        }
        return wVar.f35005a;
    }

    public final void h(Throwable th2, Throwable th3) {
        if (th2 == null && th3 == null) {
            return;
        }
        if (th2 != null && th3 != null) {
            yr.a.a(th2, th3);
        }
        if (th2 == null) {
            th2 = th3;
        }
        Intrinsics.c(th2);
        f0.a(c().getContext(), new j0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object i();

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        r6 = (ws.o1) r6.get(ws.o1.b.f34963a);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object a10;
        o2<?> o2Var;
        Object a11;
        dt.h hVar = this.f12367b;
        try {
            cs.a<T> c10 = c();
            Intrinsics.d(c10, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            bt.i iVar = (bt.i) c10;
            cs.a<T> aVar = iVar.f6974e;
            Object obj = iVar.f6976i;
            CoroutineContext context = aVar.getContext();
            Object b9 = bt.a0.b(context, obj);
            if (b9 != bt.a0.f6951a) {
                o2Var = b0.c(aVar, context, b9);
            } else {
                o2Var = null;
            }
            try {
                CoroutineContext context2 = aVar.getContext();
                Object i10 = i();
                Throwable d5 = d(i10);
                if (d5 == null) {
                    int i11 = this.f34973c;
                    boolean z10 = true;
                    if (i11 != 1 && i11 != 2) {
                        z10 = false;
                    }
                }
                o1 o1Var = null;
                if (o1Var != null && !o1Var.isActive()) {
                    CancellationException cancellationException = o1Var.getCancellationException();
                    a(i10, cancellationException);
                    h.a aVar2 = yr.h.f37737b;
                    aVar.resumeWith(yr.i.a(cancellationException));
                } else if (d5 != null) {
                    h.a aVar3 = yr.h.f37737b;
                    aVar.resumeWith(yr.i.a(d5));
                } else {
                    h.a aVar4 = yr.h.f37737b;
                    aVar.resumeWith(g(i10));
                }
                Unit unit = Unit.f21786a;
                if (o2Var == null || o2Var.a0()) {
                    bt.a0.a(context, b9);
                }
                try {
                    hVar.a();
                    a11 = Unit.f21786a;
                } catch (Throwable th2) {
                    h.a aVar5 = yr.h.f37737b;
                    a11 = yr.i.a(th2);
                }
                h(null, yr.h.a(a11));
            } catch (Throwable th3) {
                if (o2Var == null || o2Var.a0()) {
                    bt.a0.a(context, b9);
                }
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                h.a aVar6 = yr.h.f37737b;
                hVar.a();
                a10 = Unit.f21786a;
            } catch (Throwable th5) {
                h.a aVar7 = yr.h.f37737b;
                a10 = yr.i.a(th5);
            }
            h(th4, yr.h.a(a10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(Object obj) {
        return obj;
    }

    public void a(Object obj, @NotNull CancellationException cancellationException) {
    }
}
