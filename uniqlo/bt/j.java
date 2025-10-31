package bt;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
import ws.c1;
import ws.f0;
import ws.k2;
import ws.o1;
import ws.o2;

/* compiled from: DispatchedContinuation.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f6977a = new y("UNDEFINED");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final y f6978b = new y("REUSABLE_CLAIMED");

    public static final void a(@NotNull Function1 function1, Object obj, @NotNull CoroutineContext coroutineContext) {
        UndeliveredElementException b9 = b(function1, obj, null);
        if (b9 != null) {
            f0.a(coroutineContext, b9);
        }
    }

    public static final UndeliveredElementException b(@NotNull Function1 function1, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            function1.invoke(obj);
        } catch (Throwable th2) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th2) {
                yr.a.a(undeliveredElementException, th2);
            } else {
                return new UndeliveredElementException(a2.p.i("Exception in undelivered element handler for ", obj), th2);
            }
        }
        return undeliveredElementException;
    }

    /* JADX WARN: Finally extract failed */
    public static final void c(@NotNull cs.a aVar, @NotNull Object obj, Function1 function1) {
        Object wVar;
        o2<?> o2Var;
        if (aVar instanceof i) {
            i iVar = (i) aVar;
            Throwable a10 = yr.h.a(obj);
            boolean z10 = false;
            if (a10 == null) {
                if (function1 != null) {
                    wVar = new ws.x(obj, function1);
                } else {
                    wVar = obj;
                }
            } else {
                wVar = new ws.w(a10, false);
            }
            ws.d0 d0Var = iVar.f6973d;
            cs.a<T> aVar2 = iVar.f6974e;
            iVar.getContext();
            if (d0Var.I0()) {
                iVar.f6975f = wVar;
                iVar.f34973c = 1;
                iVar.f6973d.G0(iVar.getContext(), iVar);
                return;
            }
            c1 a11 = k2.a();
            if (a11.M0()) {
                iVar.f6975f = wVar;
                iVar.f34973c = 1;
                a11.K0(iVar);
                return;
            }
            a11.L0(true);
            try {
                o1 o1Var = (o1) iVar.getContext().get(o1.b.f34963a);
                if (o1Var != null && !o1Var.isActive()) {
                    CancellationException cancellationException = o1Var.getCancellationException();
                    iVar.a(wVar, cancellationException);
                    iVar.resumeWith(yr.i.a(cancellationException));
                    z10 = true;
                }
                if (!z10) {
                    Object obj2 = iVar.f6976i;
                    CoroutineContext context = aVar2.getContext();
                    Object b9 = a0.b(context, obj2);
                    if (b9 != a0.f6951a) {
                        o2Var = ws.b0.c(aVar2, context, b9);
                    } else {
                        o2Var = null;
                    }
                    try {
                        aVar2.resumeWith(obj);
                        Unit unit = Unit.f21786a;
                        if (o2Var == null || o2Var.a0()) {
                            a0.a(context, b9);
                        }
                    } catch (Throwable th2) {
                        if (o2Var == null || o2Var.a0()) {
                            a0.a(context, b9);
                        }
                        throw th2;
                    }
                }
                do {
                } while (a11.O0());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        aVar.resumeWith(obj);
    }
}
