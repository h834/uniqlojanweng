package qo;

import am.e;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.e3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterItemCell.kt */
/* loaded from: classes2.dex */
public final class k0 extends hp.a<e3> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final em.b f28702d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final zl.m1 f28703e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final an.s1 f28704f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final xq.a f28705g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public String f28706i;

    /* renamed from: j, reason: collision with root package name */
    public String f28707j;

    /* renamed from: k, reason: collision with root package name */
    public String f28708k;

    /* compiled from: FilterItemCell.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28709a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f28710b;

        static {
            int[] iArr = new int[em.b.values().length];
            try {
                iArr[em.b.STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[em.b.TAXONOMY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[em.b.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[em.b.PRICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[em.b.SIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[em.b.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f28709a = iArr;
            int[] iArr2 = new int[e.c.values().length];
            try {
                iArr2[e.c.STORE_AND_ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[e.c.ONLINE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[e.c.STORE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f28710b = iArr2;
        }
    }

    public k0(em.b filterSectionType, zl.m1 productListViewModel, an.s1 region, xq.a disposables) {
        boolean z10;
        if (productListViewModel.f38771m0 == filterSectionType && lj.g.b(productListViewModel.K)) {
            z10 = true;
        } else {
            z10 = false;
        }
        Intrinsics.checkNotNullParameter(filterSectionType, "filterSectionType");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(disposables, "disposables");
        this.f28702d = filterSectionType;
        this.f28703e = productListViewModel;
        this.f28704f = region;
        this.f28705g = disposables;
        this.h = z10;
    }

    public static void z(e3 e3Var, boolean z10) {
        int i10;
        if (z10) {
            i10 = R.drawable.bg_filter_item_selected;
        } else {
            i10 = R.drawable.bg_filter_item;
        }
        e3Var.C.setBackground(j0.a.getDrawable(e3Var.f15082e.getContext(), i10));
    }

    public final void A(e3 e3Var, e.h hVar) {
        boolean z10;
        String str;
        if (hVar != null || this.f28703e.E.f15070b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        z(e3Var, z10);
        if (z10 && hVar != null) {
            str = hVar.f1257b;
        } else {
            str = null;
        }
        this.f28707j = str;
        F(e3Var);
    }

    public final void B(e3 e3Var, List<e.a> list) {
        boolean z10;
        e.a aVar;
        String str;
        List<e.a> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z11 = !z10;
        z(e3Var, z11);
        TextView textView = e3Var.C;
        if (z11) {
            if (list != null && (aVar = (e.a) zr.z.v(list)) != null) {
                if (list.size() > 1) {
                    str = "…";
                } else {
                    str = "";
                }
                textView.setText(aVar.f1244d + str);
            }
        } else {
            textView.setText(em.b.COLOR.getTitle());
        }
        G(e3Var, em.b.COLOR);
    }

    public final void C(e3 e3Var, List<e.b> list) {
        boolean z10;
        e.b bVar;
        String str;
        List<e.b> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z11 = !z10;
        z(e3Var, z11);
        TextView textView = e3Var.C;
        if (z11) {
            if (list != null && (bVar = (e.b) zr.z.v(list)) != null) {
                if (list.size() > 1) {
                    str = "…";
                } else {
                    str = "";
                }
                textView.setText(bVar.f1247b + str);
            }
        } else {
            textView.setText(em.b.OTHER.getTitle());
        }
        G(e3Var, em.b.OTHER);
    }

    public final void D(e3 e3Var, List<e.d> list) {
        boolean z10;
        boolean z11;
        List<e.d> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && !lj.s0.d(list)) {
            z11 = true;
        } else {
            z11 = false;
        }
        z(e3Var, z11);
        TextView textView = e3Var.C;
        if (z11) {
            Intrinsics.c(list);
            e.d dVar = list.get(0);
            e.d dVar2 = list.get(1);
            View view = e3Var.f15082e;
            Context context = view.getContext();
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView.setText(context.getString(R.string.price_range_subtitle, H(context2, dVar), H(context3, dVar2)));
        } else {
            textView.setText(em.b.PRICE.getTitle());
        }
        G(e3Var, em.b.PRICE);
    }

    public final void E(e3 e3Var, List<e.f> list) {
        boolean z10;
        e.f fVar;
        String str;
        List<e.f> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z11 = !z10;
        z(e3Var, z11);
        TextView textView = e3Var.C;
        if (z11) {
            if (list != null && (fVar = (e.f) zr.z.v(list)) != null) {
                if (list.size() > 1) {
                    str = "…";
                } else {
                    str = "";
                }
                textView.setText(fVar.f1253b + str);
            }
        } else {
            textView.setText(em.b.SIZE.getTitle());
        }
        G(e3Var, em.b.SIZE);
    }

    public final void F(e3 e3Var) {
        String str;
        String str2;
        boolean z10;
        Context context = e3Var.f15082e.getContext();
        String[] elements = {this.f28706i, this.f28707j, this.f28708k};
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean isEmpty = zr.m.h(elements).isEmpty();
        TextView textView = e3Var.C;
        if (isEmpty) {
            textView.setText(context.getString(R.string.text_gender) + " > " + context.getString(R.string.text_category));
        } else {
            Intrinsics.c(context);
            String str3 = this.f28706i;
            String str4 = null;
            if (str3 != null) {
                str = kotlin.text.u.X(10, str3);
            } else {
                str = null;
            }
            String str5 = this.f28706i;
            if (str5 != null && str5.length() > 10) {
                str = ((Object) str) + "…";
            }
            String str6 = this.f28707j;
            if (str6 != null) {
                str2 = kotlin.text.u.X(10, str6);
            } else {
                str2 = null;
            }
            String str7 = this.f28707j;
            if (str7 != null && str7.length() > 10) {
                str2 = ((Object) str2) + "…";
            }
            String str8 = this.f28708k;
            if (str8 != null) {
                str4 = kotlin.text.u.X(10, str8);
            }
            String str9 = this.f28708k;
            if (str9 != null && str9.length() > 10) {
                str4 = ((Object) str4) + "…";
            }
            if (lj.o0.f(str)) {
                if (str2 != null && str2.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    str2 = context.getString(R.string.text_category);
                }
            }
            if (str4 == null) {
                str4 = str2;
            }
            String[] elements2 = {str, str4};
            Intrinsics.checkNotNullParameter(elements2, "elements");
            textView.setText(zr.z.z(zr.m.h(elements2), " > ", null, null, null, 62));
        }
        G(e3Var, em.b.TAXONOMY);
    }

    public final void G(e3 e3Var, em.b bVar) {
        int i10;
        zl.m1 m1Var = this.f28703e;
        if (m1Var.f38771m0 == bVar && lj.g.b(m1Var.K)) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        e3Var.C.setTypeface(null, i10);
    }

    public final String H(Context context, e.d dVar) {
        boolean z10;
        if (dVar.f1249b == Float.MAX_VALUE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String string = context.getString(R.string.text_app_price_max);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return dVar.a(this.f28704f);
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_filter_item;
    }

    @Override // hp.a
    public final void w(e3 e3Var, int i10) {
        boolean z10;
        String str;
        e3 viewBinding = e3Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        em.b bVar = this.f28702d;
        viewBinding.o0(bVar);
        zl.m1 m1Var = this.f28703e;
        viewBinding.n0(m1Var);
        int[] iArr = a.f28709a;
        int i11 = iArr[bVar.ordinal()];
        String str2 = null;
        xq.a aVar = this.f28705g;
        switch (i11) {
            case 1:
                or.a.a(or.c.h(m1Var.I, null, null, new m0(this, viewBinding, m1Var), 3), aVar);
                break;
            case 2:
                or.a.a(or.c.h(m1Var.I, null, null, new n0(this, viewBinding, m1Var), 3), aVar);
                break;
            case 3:
                or.a.a(or.c.h(m1Var.I, null, null, new o0(this, viewBinding, m1Var), 3), aVar);
                break;
            case 4:
                or.a.a(or.c.h(m1Var.I, null, null, new p0(this, viewBinding, m1Var), 3), aVar);
                break;
            case 5:
                or.a.a(or.c.h(m1Var.I, null, null, new q0(this, viewBinding, m1Var), 3), aVar);
                break;
            case 6:
                or.a.a(or.c.h(m1Var.I, null, null, new r0(this, viewBinding, m1Var), 3), aVar);
                break;
        }
        if (bVar == em.b.STORE) {
            y(viewBinding, m1Var.A.f15070b);
        }
        h1.n nVar = m1Var.K;
        nVar.h(new l0(nVar, viewBinding));
        boolean z11 = this.h;
        boolean z12 = false;
        TextView textView = viewBinding.C;
        if (!z11) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_filter_down_arrow, 0);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_up_arrow, 0);
        }
        hr.h0 r10 = m1Var.N.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new s0(this, viewBinding), 3), aVar);
        switch (iArr[bVar.ordinal()]) {
            case 1:
                y(viewBinding, m1Var.A.f15070b);
                return;
            case 2:
                e.h hVar = m1Var.E.f15070b;
                if (hVar != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z(viewBinding, z10);
                if (z10 && hVar != null) {
                    str = hVar.f1257b;
                } else {
                    str = null;
                }
                this.f28706i = str;
                F(viewBinding);
                A(viewBinding, m1Var.F.f15070b);
                e.h hVar2 = m1Var.G.f15070b;
                if (hVar2 != null) {
                    z12 = true;
                }
                z(viewBinding, z12);
                if (z12 && hVar2 != null) {
                    str2 = hVar2.f1257b;
                }
                this.f28708k = str2;
                F(viewBinding);
                return;
            case 3:
                B(viewBinding, m1Var.B.f15070b);
                return;
            case 4:
                D(viewBinding, m1Var.D.f15070b);
                return;
            case 5:
                E(viewBinding, m1Var.C.f15070b);
                return;
            case 6:
                C(viewBinding, m1Var.H.f15070b);
                return;
            default:
                return;
        }
    }

    public final void y(e3 e3Var, e.c cVar) {
        boolean z10;
        int i10;
        int i11;
        boolean z11 = false;
        if (this.f28703e.f38793z.f15070b == null ? cVar != e.c.ONLINE_ONLY : !(cVar != e.c.ONLINE_ONLY && cVar != e.c.STORE_ONLY)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (cVar != null && z10) {
            z11 = true;
        }
        z(e3Var, z11);
        if (cVar == null) {
            i10 = -1;
        } else {
            i10 = a.f28710b[cVar.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2 && i10 == 3) {
                i11 = R.string.text_search_filter_selected_store_stock;
            } else {
                i11 = R.string.text_search_filter_online_store_stock;
            }
        } else {
            i11 = R.string.text_search_filter_all_stock;
        }
        e3Var.C.setText(i11);
        G(e3Var, em.b.STORE);
    }
}
