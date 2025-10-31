package qo;

import am.e;
import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import com.uniqlo.sg.catalogue.R;
import ij.ex;
import ij.y2;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterPriceSectionCell.kt */
/* loaded from: classes2.dex */
public final class t0 extends c0 {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final dm.y f28752i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public List<e.d> f28753j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final an.s1 f28754k;

    /* renamed from: l, reason: collision with root package name */
    public ex f28755l;

    /* renamed from: m, reason: collision with root package name */
    public e.d f28756m;

    /* compiled from: FilterPriceSectionCell.kt */
    /* loaded from: classes2.dex */
    public static final class a implements SimpleRangeView.c {
        public a() {
        }

        @Override // com.fastretailing.design.widget.rangeview.SimpleRangeView.c
        public final void a(@NotNull SimpleRangeView rangeView, int i10) {
            Intrinsics.checkNotNullParameter(rangeView, "rangeView");
            t0 t0Var = t0.this;
            ex exVar = t0Var.f28755l;
            if (exVar != null) {
                exVar.o0(t0.A(t0Var, i10));
            } else {
                Intrinsics.k("contentBinding");
                throw null;
            }
        }

        @Override // com.fastretailing.design.widget.rangeview.SimpleRangeView.c
        public final void b(@NotNull SimpleRangeView rangeView, int i10) {
            Intrinsics.checkNotNullParameter(rangeView, "rangeView");
            t0 t0Var = t0.this;
            ex exVar = t0Var.f28755l;
            if (exVar != null) {
                exVar.n0(t0.A(t0Var, i10));
            } else {
                Intrinsics.k("contentBinding");
                throw null;
            }
        }
    }

    /* compiled from: FilterPriceSectionCell.kt */
    /* loaded from: classes2.dex */
    public static final class b implements SimpleRangeView.a {
        public b() {
        }

        @Override // com.fastretailing.design.widget.rangeview.SimpleRangeView.a
        public final void a(@NotNull SimpleRangeView rangeView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(rangeView, "rangeView");
            t0 t0Var = t0.this;
            t0Var.f28756m = t0.A(t0Var, i10);
            e.d maxPrice = t0.A(t0Var, i11);
            t0Var.getClass();
            e.d minPrice = t0Var.f28756m;
            if (minPrice != null) {
                dm.y yVar = t0Var.f28752i;
                yVar.getClass();
                Intrinsics.checkNotNullParameter(minPrice, "minPrice");
                Intrinsics.checkNotNullParameter(maxPrice, "maxPrice");
                ArrayList arrayList = yVar.X;
                arrayList.clear();
                arrayList.add(0, minPrice);
                arrayList.add(1, maxPrice);
                yVar.f12122y.c(em.b.PRICE);
                yVar.K();
                yVar.x();
                yVar.f12120w.c(an.o1.f1589a);
                return;
            }
            Intrinsics.k("minPrice");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(@NotNull dm.w viewModel, @NotNull dm.y searchFilterViewModel, @NotNull List<e.d> items, @NotNull an.s1 region, boolean z10) {
        super(viewModel, R.layout.view_search_filter_price, em.b.PRICE, z10);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(searchFilterViewModel, "searchFilterViewModel");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(region, "region");
        this.f28752i = searchFilterViewModel;
        this.f28753j = items;
        this.f28754k = region;
    }

    public static final e.d A(t0 t0Var, int i10) {
        boolean z10;
        for (e.d dVar : t0Var.f28753j) {
            if (dVar.f1248a == i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new e.d(dVar.f1249b, i10, false);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void B() {
        if (this.f28753j.isEmpty()) {
            ex exVar = this.f28755l;
            if (exVar != null) {
                exVar.D.setVisibility(4);
                return;
            } else {
                Intrinsics.k("contentBinding");
                throw null;
            }
        }
        ex exVar2 = this.f28755l;
        if (exVar2 != null) {
            exVar2.D.setVisibility(0);
            ex exVar3 = this.f28755l;
            if (exVar3 != null) {
                exVar3.C.setCount(this.f28753j.size());
                e.d dVar = this.f28753j.get(0);
                List<e.d> list = this.f28753j;
                e.d dVar2 = list.get(list.size() - 1);
                ex exVar4 = this.f28755l;
                if (exVar4 != null) {
                    exVar4.p0(dVar.a(this.f28754k));
                    dm.y yVar = this.f28752i;
                    if (!yVar.X.isEmpty()) {
                        ArrayList arrayList = yVar.X;
                        e.d dVar3 = (e.d) arrayList.get(0);
                        dVar2 = (e.d) arrayList.get(1);
                        dVar = dVar3;
                    }
                    ex exVar5 = this.f28755l;
                    if (exVar5 != null) {
                        exVar5.C.setStart(dVar.f1248a);
                        ex exVar6 = this.f28755l;
                        if (exVar6 != null) {
                            exVar6.C.setEnd(dVar2.f1248a);
                            ex exVar7 = this.f28755l;
                            if (exVar7 != null) {
                                exVar7.o0(dVar);
                                ex exVar8 = this.f28755l;
                                if (exVar8 != null) {
                                    exVar8.n0(dVar2);
                                    return;
                                } else {
                                    Intrinsics.k("contentBinding");
                                    throw null;
                                }
                            }
                            Intrinsics.k("contentBinding");
                            throw null;
                        }
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                    Intrinsics.k("contentBinding");
                    throw null;
                }
                Intrinsics.k("contentBinding");
                throw null;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof t0;
    }

    @Override // qo.c0, hp.a
    /* renamed from: y */
    public final void w(@NotNull y2 viewBinding, int i10) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.w(viewBinding, i10);
        h1.v vVar = z().C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewSearchFilterPriceBinding");
        this.f28755l = (ex) vVar;
        B();
        ex exVar = this.f28755l;
        if (exVar != null) {
            exVar.q0(this.f28754k);
            ex exVar2 = this.f28755l;
            if (exVar2 != null) {
                exVar2.C.setOnTrackRangeListener(new a());
                ex exVar3 = this.f28755l;
                if (exVar3 != null) {
                    exVar3.C.setOnChangeRangeListener(new b());
                    return;
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }
}
