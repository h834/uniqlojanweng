package mo;

import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import ek.o1;
import ek.p1;
import ij.ws;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: PLPGenderTab.kt */
/* loaded from: classes2.dex */
public final class b0 extends hp.a<ws> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f23355f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final p1 f23356d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23357e;

    public b0(@NotNull p1 tabLayoutData, @NotNull zl.c productListViewModel) {
        Intrinsics.checkNotNullParameter(tabLayoutData, "tabLayoutData");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f23356d = tabLayoutData;
        this.f23357e = productListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.plp_gender_tab;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof b0)) {
            if (Intrinsics.a(this.f23356d, ((b0) other).f23356d)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(ws wsVar, int i10) {
        boolean z10;
        ws viewBinding = wsVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        TabLayout tabLayout = viewBinding.C;
        tabLayout.j();
        p1 p1Var = this.f23356d;
        List<ek.o> list = p1Var.f13178b;
        if (list != null) {
            List<ek.o> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                String str = null;
                if (i11 >= 0) {
                    ek.o oVar = (ek.o) obj;
                    Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.TabChildrenLayoutData");
                    o1 o1Var = (o1) oVar;
                    TabLayout.g h = tabLayout.h();
                    h.f9523d = o1Var.f13169d;
                    TabLayout.i iVar = h.f9527i;
                    if (iVar != null) {
                        iVar.e();
                    }
                    String str2 = o1Var.f13169d;
                    if (str2 != null) {
                        str = str2.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
                    }
                    h.b(str);
                    h.f9520a = Integer.valueOf(i11);
                    Integer num = p1Var.f13179c;
                    if (num != null && i11 == num.intValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    tabLayout.a(h, z10);
                    arrayList.add(Unit.f21786a);
                    i11 = i12;
                } else {
                    zr.p.h();
                    throw null;
                }
            }
        }
        s0.b(tabLayout, new a0(viewBinding, this));
        if (!lj.g.b(this.f23357e.W0)) {
            viewBinding.C.post(new s1.b(16, viewBinding, this));
        }
    }
}
