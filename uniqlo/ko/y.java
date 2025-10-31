package ko;

import ko.p;
import kotlin.jvm.internal.Intrinsics;
import zl.g3;
import zl.k3;

/* compiled from: ProductListTabFragment.kt */
/* loaded from: classes2.dex */
public final class y implements p.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g3 f21781a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f21782b;

    public y(g3 g3Var, w wVar) {
        this.f21781a = g3Var;
        this.f21782b = wVar;
    }

    @Override // ko.p.a
    public final void a(int i10) {
        boolean z10;
        g3 g3Var = this.f21781a;
        int size = g3Var.f38635c.size();
        w fragment = this.f21782b;
        if (i10 < size) {
            g3.a aVar = g3Var.f38635c.get(i10);
            fragment.J0 = aVar.f38638b;
            String genderKey = aVar.f38644p;
            fragment.K0 = genderKey;
            fragment.L0 = i10;
            if (((g3) fragment.f21758z0.getValue()) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                hj.j u02 = fragment.u0();
                String categoryKey = "";
                if (genderKey == null) {
                    genderKey = "";
                }
                String classKey = aVar.f38645q;
                if (classKey == null) {
                    classKey = "";
                }
                String str = aVar.f38646r;
                if (str != null) {
                    categoryKey = str;
                }
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(genderKey, "genderKey");
                Intrinsics.checkNotNullParameter(classKey, "classKey");
                Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
                hj.j.j(u02, "/app/" + genderKey + "/" + classKey + "/" + categoryKey, w.class.getName(), null, null, null, null, "l3", null, 188);
            }
        }
        k3 k3Var = fragment.f21757y0;
        if (k3Var != null) {
            k3Var.E.c(Integer.valueOf(i10));
        } else {
            Intrinsics.k("tabListVm");
            throw null;
        }
    }
}
