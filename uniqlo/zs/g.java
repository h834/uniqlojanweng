package zs;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import ms.y;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* loaded from: classes2.dex */
public final class g {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(@NotNull cs.a aVar, @NotNull e eVar, @NotNull f fVar) {
        k kVar;
        int i10;
        Throwable th2;
        y yVar;
        Throwable th3;
        boolean z10;
        if (aVar instanceof k) {
            kVar = (k) aVar;
            int i11 = kVar.f39307c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kVar.f39307c = i11 - Integer.MIN_VALUE;
                Object obj = kVar.f39306b;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = kVar.f39307c;
                boolean z11 = true;
                if (i10 == 0) {
                    if (i10 == 1) {
                        yVar = kVar.f39305a;
                        try {
                            yr.i.b(obj);
                        } catch (Throwable th4) {
                            th2 = th4;
                            th3 = (Throwable) yVar.f23716a;
                            boolean z12 = false;
                            if (th3 == null && Intrinsics.a(th3, th2)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                o1 o1Var = (o1) kVar.getContext().get(o1.b.f34963a);
                                if (o1Var != null && o1Var.isCancelled()) {
                                    CancellationException cancellationException = o1Var.getCancellationException();
                                    if (cancellationException == null || !Intrinsics.a(cancellationException, th2)) {
                                        z11 = false;
                                    }
                                    z12 = z11;
                                }
                                if (!z12) {
                                    if (th3 == null) {
                                        return th2;
                                    }
                                    if (th2 instanceof CancellationException) {
                                        yr.a.a(th3, th2);
                                        throw th3;
                                    }
                                    yr.a.a(th2, th3);
                                    throw th2;
                                }
                                throw th2;
                            }
                            throw th2;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    y yVar2 = new y();
                    try {
                        l lVar = new l(fVar, yVar2);
                        kVar.f39305a = yVar2;
                        kVar.f39307c = 1;
                        if (eVar.a(lVar, kVar) == aVar2) {
                            return aVar2;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        yVar = yVar2;
                        th3 = (Throwable) yVar.f23716a;
                        boolean z122 = false;
                        if (th3 == null) {
                        }
                        z10 = false;
                        if (z10) {
                        }
                    }
                }
                return null;
            }
        }
        kVar = new k(aVar);
        Object obj2 = kVar.f39306b;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = kVar.f39307c;
        boolean z112 = true;
        if (i10 == 0) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(@NotNull e<? extends T> eVar, @NotNull cs.a<? super T> aVar) {
        o oVar;
        Object obj;
        int i10;
        T t7;
        y yVar;
        AbortFlowException e10;
        n nVar;
        if (aVar instanceof o) {
            oVar = (o) aVar;
            int i11 = oVar.f39326d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                oVar.f39326d = i11 - Integer.MIN_VALUE;
                Object obj2 = oVar.f39325c;
                obj = ds.a.COROUTINE_SUSPENDED;
                i10 = oVar.f39326d;
                t7 = (T) at.j.f6314a;
                if (i10 == 0) {
                    if (i10 == 1) {
                        nVar = oVar.f39324b;
                        yVar = oVar.f39323a;
                        try {
                            yr.i.b(obj2);
                        } catch (AbortFlowException e11) {
                            e10 = e11;
                            if (e10.f21854a != nVar) {
                                throw e10;
                            }
                            obj = yVar.f23716a;
                            if (obj == t7) {
                            }
                            return obj;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj2);
                    y yVar2 = new y();
                    yVar2.f23716a = t7;
                    n nVar2 = new n(yVar2);
                    try {
                        oVar.f39323a = yVar2;
                        oVar.f39324b = nVar2;
                        oVar.f39326d = 1;
                        if (eVar.a(nVar2, oVar) != obj) {
                            yVar = yVar2;
                        }
                    } catch (AbortFlowException e12) {
                        yVar = yVar2;
                        e10 = e12;
                        nVar = nVar2;
                        if (e10.f21854a != nVar) {
                        }
                        obj = yVar.f23716a;
                        if (obj == t7) {
                        }
                        return obj;
                    }
                    return obj;
                }
                obj = yVar.f23716a;
                if (obj == t7) {
                    throw new NoSuchElementException("Expected at least one element");
                }
                return obj;
            }
        }
        oVar = new o(aVar);
        Object obj22 = oVar.f39325c;
        obj = ds.a.COROUTINE_SUSPENDED;
        i10 = oVar.f39326d;
        t7 = (T) at.j.f6314a;
        if (i10 == 0) {
        }
        obj = yVar.f23716a;
        if (obj == t7) {
        }
        return obj;
    }
}
