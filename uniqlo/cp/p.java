package cp;

import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.bi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.u;
import org.jetbrains.annotations.NotNull;

/* compiled from: SubfilterChipCell.kt */
/* loaded from: classes2.dex */
public final class p extends hp.a<bi> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wm.f f11230d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final vm.j f11231e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final vm.f f11232f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final xq.a f11233g;

    /* compiled from: SubfilterChipCell.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11234a;

        static {
            int[] iArr = new int[wm.f.values().length];
            try {
                iArr[wm.f.GENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wm.f.HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wm.f.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wm.f.SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11234a = iArr;
        }
    }

    public p(@NotNull wm.f filterType, @NotNull vm.j viewModel, @NotNull vm.f filterViewModel) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f11230d = filterType;
        this.f11231e = viewModel;
        this.f11232f = filterViewModel;
        this.f11233g = new xq.a();
    }

    public static void A(bi biVar, wm.e eVar) {
        boolean z10;
        if (eVar.f34814b.f34821a != wm.g.ALL) {
            z10 = true;
        } else {
            z10 = false;
        }
        y(biVar, z10);
        TextView textView = biVar.C;
        if (z10) {
            textView.setText(eVar.f34814b.f34821a.getTitleResId());
        } else {
            textView.setText(wm.f.GENDER.getTitleResId());
        }
    }

    public static void B(bi biVar, wm.e eVar) {
        boolean z10 = !eVar.f34814b.f34822b.f34820f;
        y(biVar, z10);
        TextView textView = biVar.C;
        if (z10) {
            textView.setText(eVar.f34814b.f34822b.f34817c);
        } else {
            textView.setText(wm.f.HEIGHT.getTitleResId());
        }
    }

    public static void C(bi biVar, wm.e eVar) {
        boolean z10 = !eVar.f34814b.f34824d.isEmpty();
        y(biVar, z10);
        TextView textView = biVar.C;
        if (z10) {
            wm.i iVar = eVar.f34814b;
            String str = iVar.f34824d.get(0).f34808a;
            if (iVar.f34824d.size() > 1) {
                str = a0.f.h(str, "…");
            }
            textView.setText(str);
            return;
        }
        textView.setText(wm.f.SIZE.getTitleResId());
    }

    public static void y(bi biVar, boolean z10) {
        int i10;
        if (z10) {
            i10 = R.drawable.bg_filter_item_selected;
        } else {
            i10 = R.drawable.bg_filter_item;
        }
        biVar.C.setBackground(j0.a.getDrawable(biVar.f15082e.getContext(), i10));
    }

    public static void z(bi biVar, wm.e eVar) {
        boolean z10 = !eVar.f34814b.f34823c.isEmpty();
        y(biVar, z10);
        TextView textView = biVar.C;
        if (z10) {
            wm.i iVar = eVar.f34814b;
            wm.d dVar = iVar.f34823c.get(0);
            String X = u.X(10, dVar.f34810a);
            if (iVar.f34823c.size() > 1 || dVar.f34810a.length() > 10) {
                X = a0.f.h(X, "…");
            }
            textView.setText(X);
            return;
        }
        textView.setText(wm.f.COLOR.getTitleResId());
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_style_hint_subfilter_chip;
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        this.f11233g.d();
    }

    @Override // hp.a
    public final void w(bi biVar, int i10) {
        bi viewBinding = biVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        wm.f fVar = this.f11230d;
        viewBinding.n0(fVar);
        viewBinding.o0(this.f11231e);
        vm.f fVar2 = this.f11232f;
        or.a.a(or.c.h(fVar2.f33515v, null, null, new q(this, viewBinding), 3), this.f11233g);
        wm.e F = fVar2.f33515v.F();
        if (F != null) {
            int i11 = a.f11234a[fVar.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 4) {
                            C(viewBinding, F);
                            return;
                        }
                        return;
                    }
                    z(viewBinding, F);
                    return;
                }
                B(viewBinding, F);
                return;
            }
            A(viewBinding, F);
        }
    }
}
