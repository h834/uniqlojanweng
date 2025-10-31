package zl;

import am.e;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38653a;

    public h1(j0 j0Var) {
        this.f38653a = j0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        am.e eVar;
        boolean z10;
        e.g gVar;
        am.f it = (am.f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        j0 j0Var = this.f38653a;
        y8.a P = j0Var.f38683g.P();
        am.e eVar2 = it.f1261d;
        if (eVar2 != null) {
            if (P.f36720a.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                gVar = null;
            } else {
                String str = P.f36721b;
                if (str == null) {
                    str = "";
                }
                gVar = new e.g(P.f36720a, str);
            }
            e.c.a aVar = e.c.Companion;
            Integer num = j0Var.f38695t;
            aVar.getClass();
            eVar = am.e.a(eVar2, gVar, e.c.a.a(num));
        } else {
            eVar = null;
        }
        return am.f.a(it, null, eVar, false, 119);
    }
}
