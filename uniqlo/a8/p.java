package a8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import q8.y0;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class p<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f425a;

    public p(i iVar) {
        this.f425a = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        String b9;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Boolean bool = (Boolean) pair.f21784a;
        Boolean bool2 = (Boolean) pair.f21785b;
        Intrinsics.c(bool);
        boolean booleanValue = bool.booleanValue();
        i iVar = this.f425a;
        if (booleanValue) {
            return iVar.f(iVar.f408c, true);
        }
        Intrinsics.c(bool2);
        if (bool2.booleanValue()) {
            if (iVar.f408c.b() != null) {
                b9 = iVar.e(null);
            } else {
                y0 y0Var = iVar.f407b;
                if (y0Var.R()) {
                    b9 = iVar.e(null);
                } else {
                    b9 = y0Var.b();
                    Intrinsics.c(b9);
                }
            }
            String u = iVar.f408c.u();
            Intrinsics.c(u);
            ir.h a10 = iVar.f406a.a(b9, u);
            o oVar = new o(iVar, b9);
            a10.getClass();
            return new ir.i(a10, oVar);
        }
        return dr.f.f12276a;
    }
}
