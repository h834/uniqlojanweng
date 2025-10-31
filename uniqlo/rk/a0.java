package rk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class a0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29733a;

    public a0(u0 u0Var) {
        this.f29733a = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Object obj2;
        boolean z10;
        boolean z11;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        List list = (List) lVar.f37747a;
        int intValue = ((Number) lVar.f37748b).intValue();
        ArrayList O = zr.z.O(list);
        u0 u0Var = this.f29733a;
        if (u0Var.M) {
            O.add("for YOU");
        }
        if (intValue >= 0 && intValue <= zr.p.d(O)) {
            obj2 = O.get(intValue);
        } else {
            if (!O.isEmpty()) {
                if (!O.isEmpty()) {
                    Iterator it = O.iterator();
                    while (it.hasNext()) {
                        z10 = true;
                        if (((String) it.next()).length() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            break;
                        }
                    }
                }
                z10 = false;
                if (!z10) {
                    obj2 = (String) O.get(0);
                    intValue = 0;
                }
            }
            obj2 = null;
        }
        String str = (String) obj2;
        u0Var.f29836h0 = str;
        u0Var.f29847s0.s(str);
        return new Pair(zr.z.M(O), Integer.valueOf(intValue));
    }
}
