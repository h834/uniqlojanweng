package bt;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import ws.z1;

/* compiled from: MainDispatchers.kt */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z1 f7001a;

    static {
        String str;
        Object next;
        int i10 = z.f7011a;
        z1 z1Var = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        Iterator u = a0.a.u();
        Intrinsics.checkNotNullParameter(u, "<this>");
        Sequence kVar = new us.k(u);
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        if (!(kVar instanceof us.a)) {
            kVar = new us.a(kVar);
        }
        List<? extends p> e10 = us.p.e(kVar);
        Iterator it = e10.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int c10 = ((p) next).c();
                do {
                    Object next2 = it.next();
                    int c11 = ((p) next2).c();
                    if (c10 < c11) {
                        next = next2;
                        c10 = c11;
                    }
                } while (it.hasNext());
            }
        }
        p pVar = (p) next;
        if (pVar != null) {
            try {
                z1Var = pVar.b(e10);
            } catch (Throwable unused2) {
                pVar.a();
            }
            if (z1Var != null) {
                f7001a = z1Var;
                return;
            }
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
