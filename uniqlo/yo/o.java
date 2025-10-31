package yo;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import gk.q;
import gk.x;
import ij.fg;
import ij.hf;
import ij.ig;
import ij.ug;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm.l0;
import v0.e0;
import v0.p0;
import zr.z;

/* compiled from: StoreListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class o implements d9.g<qm.g> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final l0 f37720a;

    /* renamed from: b, reason: collision with root package name */
    public final int f37721b;

    /* compiled from: StoreListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<hf> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final qm.g f37722d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final l0 f37723e;

        public a(@NotNull qm.g item, @NotNull l0 viewModel) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f37722d = item;
            this.f37723e = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_store;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f37722d, ((a) other).f37722d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f37722d.f28576k, ((a) other).f37722d.f28576k)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(hf hfVar, int i10) {
            boolean z10;
            String str;
            int i11;
            hf viewBinding = hfVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            l0 l0Var = this.f37723e;
            h1.l lVar = l0Var.H0;
            qm.g gVar = this.f37722d;
            boolean contains = lVar.contains(gVar.f28576k);
            viewBinding.o0(gVar);
            viewBinding.q0(l0Var);
            viewBinding.n0(Boolean.valueOf(contains));
            viewBinding.p0(Boolean.FALSE);
            x xVar = gVar.f28573g;
            if (xVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && ((xVar == x.LOW_STOCK || xVar == x.IN_STOCK) && l0Var.G0.f15069b && contains && l0Var.f27677w.F0())) {
                String str2 = gVar.f28576k;
                if (str2 == null) {
                    str2 = "";
                }
                l0Var.B(str2);
                if (l0Var.f27664p.U3() && !l0Var.A && ((i11 = l0Var.f27683z) == -1 || i11 >= i10)) {
                    l0Var.f27683z = i10;
                    viewBinding.p0(Boolean.TRUE);
                }
            }
            List<q> list = gVar.f28569c;
            if (!lj.h.c(list)) {
                Context context = viewBinding.f15082e.getContext();
                if (list != null) {
                    List<q> list2 = list;
                    Intrinsics.c(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    CharSequence text = context.getText(R.string.text_dot_separator);
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    str = z.z(list2, ((Object) text) + " ", null, null, new n(context), 30);
                } else {
                    str = null;
                }
                viewBinding.E.setText(str);
            }
        }
    }

    /* compiled from: StoreListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<fg> {
        @Override // gp.i
        public final int e() {
            return R.layout.cell_store_empty;
        }

        @Override // hp.a
        public final void w(fg fgVar, int i10) {
            fg viewBinding = fgVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            LinearLayout view = viewBinding.D;
            Intrinsics.checkNotNullExpressionValue(view, "view");
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.g.c(view) && !view.isLayoutRequested()) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int c10 = lj.i.c(context);
                ViewParent parent = view.getParent();
                Intrinsics.d(parent, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView recyclerView = (RecyclerView) parent;
                int top = (c10 - recyclerView.getTop()) - view.getTop();
                if (top <= viewBinding.C.getHeight()) {
                    top = recyclerView.getHeight() - view.getTop();
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(top, 1073741824));
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + top);
                return;
            }
            view.addOnLayoutChangeListener(new p(viewBinding));
        }
    }

    /* compiled from: StoreListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<ig> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final l0 f37724d;

        public c(@NotNull l0 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f37724d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_store_header;
        }

        @Override // hp.a
        public final void w(ig igVar, int i10) {
            ig viewBinding = igVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f37724d);
        }
    }

    /* compiled from: StoreListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<ug> {
        @Override // gp.i
        public final int e() {
            return R.layout.cell_store_list_placeholder;
        }

        @Override // hp.a
        public final void w(ug ugVar, int i10) {
            ug viewBinding = ugVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        }
    }

    public o(@NotNull l0 viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f37720a = viewModel;
        this.f37721b = resources.getInteger(R.integer.store_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new b();
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new d();
    }

    @Override // d9.g
    public final int d() {
        return this.f37721b;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d();
    }

    @Override // d9.g
    public final gp.i g(qm.g gVar) {
        qm.g content = gVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f37720a);
    }
}
