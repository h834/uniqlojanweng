package no;

import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.a;
import com.uniqlo.sg.catalogue.R;
import ek.j0;
import ek.n0;
import ek.o;
import ek.t;
import ek.v0;
import h1.v;
import ij.ks;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LineupImageTextListAdapter.kt */
/* loaded from: classes2.dex */
public final class f extends RecyclerView.f<a> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<o> f24607d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final zl.c f24608e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f24609f;

    /* compiled from: LineupImageTextListAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a extends RecyclerView.d0 {

        @NotNull
        public final ks u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ks viewBinding) {
            super(viewBinding.f15082e);
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            this.u = viewBinding;
        }

        public static boolean r(n0 n0Var, zl.c cVar) {
            String str;
            j0 j0Var;
            n0 n0Var2 = (n0) lj.g.a(cVar.f38766j1);
            String str2 = null;
            if (n0Var2 != null) {
                str = n0Var2.f13140f;
            } else {
                str = null;
            }
            if (Intrinsics.a(str, n0Var.f13140f)) {
                n0 n0Var3 = (n0) lj.g.a(cVar.f38766j1);
                if (n0Var3 != null && (j0Var = n0Var3.f13138d) != null) {
                    str2 = j0Var.f13103a;
                }
                if (Intrinsics.a(str2, n0Var.f13138d.f13103a)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull List<? extends o> data, @NotNull zl.c productListViewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f24607d = data;
        this.f24608e = productListViewModel;
        this.f24609f = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        if (this.f24609f) {
            return a.e.API_PRIORITY_OTHER;
        }
        return this.f24607d.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0098, code lost:
    
        if (r14 != true) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    @Override // androidx.recyclerview.widget.RecyclerView.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(a aVar, int i10) {
        boolean z10;
        v0 v0Var;
        String str;
        String str2;
        boolean z11;
        String str3;
        boolean z12;
        a holder = aVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z13 = this.f24609f;
        List<o> list = this.f24607d;
        if (z13) {
            i10 %= list.size();
        }
        o oVar = list.get(i10);
        Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.LinkLayoutData");
        n0 linkImagePlusTextData = (n0) oVar;
        Intrinsics.checkNotNullParameter(linkImagePlusTextData, "linkImagePlusTextData");
        zl.c productListViewModel = this.f24608e;
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        j0 j0Var = linkImagePlusTextData.f13138d;
        ek.c cVar = new ek.c(new t.a(j0Var.f13103a, linkImagePlusTextData.f13137c, linkImagePlusTextData.f13135a, linkImagePlusTextData.f13136b, 94));
        ks ksVar = holder.u;
        ksVar.n0(cVar);
        ksVar.q0(linkImagePlusTextData);
        ksVar.p0(a.r(linkImagePlusTextData, productListViewModel));
        h1.o<n0> oVar2 = productListViewModel.f38766j1;
        oVar2.h(new e(oVar2, ksVar, holder, linkImagePlusTextData, productListViewModel));
        ksVar.r0(productListViewModel);
        n0 n0Var = (n0) lj.g.a(productListViewModel.f38766j1);
        boolean z14 = true;
        if (n0Var != null && (str3 = n0Var.f13140f) != null) {
            if (str3.length() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                z10 = true;
                if (z10) {
                    lj.g.c(productListViewModel.f38764i1, false);
                }
                v0Var = j0Var.f13106d;
                if (v0Var != null && (str2 = v0Var.f13247f) != null) {
                    if (str2.length() <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                z14 = false;
                if (!z14) {
                    str = v0Var.f13248i;
                } else if (v0Var != null) {
                    str = v0Var.f13244c;
                } else {
                    str = null;
                }
                ksVar.o0(str);
            }
        }
        z10 = false;
        if (z10) {
        }
        v0Var = j0Var.f13106d;
        if (v0Var != null) {
            if (str2.length() <= 0) {
            }
        }
        z14 = false;
        if (!z14) {
        }
        ksVar.o0(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.d0 u(RecyclerView parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i11 = ks.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ks ksVar = (ks) v.Y(from, R.layout.line_up_image_plus_text, parent, false, null);
        Intrinsics.checkNotNullExpressionValue(ksVar, "inflate(...)");
        return new a(ksVar);
    }
}
