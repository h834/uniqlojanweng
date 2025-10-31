package ap;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stetho.server.http.HttpStatus;
import com.fastretailing.data.search.entity.BusinessStatus;
import com.uniqlo.sg.catalogue.R;
import ij.fg;
import ij.ug;
import ij.yg;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import um.z;
import v0.e0;
import v0.p0;

/* compiled from: StoreSelectionPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class k implements d9.g<qm.g> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final z f6207a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6208b;

    /* compiled from: StoreSelectionPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<yg> {

        /* renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f6209f = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final qm.g f6210d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final z f6211e;

        public a(@NotNull qm.g item, @NotNull z viewModel) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f6210d = item;
            this.f6211e = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_store_selection;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f6210d, ((a) other).f6210d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f6210d.f28576k, ((a) other).f6210d.f28576k)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(yg ygVar, int i10) {
            int i11;
            yg viewBinding = ygVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            qm.g item = this.f6210d;
            viewBinding.o0(item);
            z zVar = this.f6211e;
            viewBinding.p0(zVar);
            if (item.f28577l != BusinessStatus.SUSPENDED) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            Button button = viewBinding.G;
            button.setVisibility(i11);
            zVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            qm.g x10 = zVar.x();
            viewBinding.n0(Boolean.valueOf(Intrinsics.a(x10.f28576k, item.f28576k)));
            button.setOnClickListener(new gd.h(4, this, viewBinding));
        }
    }

    /* compiled from: StoreSelectionPagingItemFactory.kt */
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
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + top + HttpStatus.HTTP_OK);
                return;
            }
            view.addOnLayoutChangeListener(new l(viewBinding));
        }
    }

    /* compiled from: StoreSelectionPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<ug> {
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

    public k(@NotNull z viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f6207a = viewModel;
        this.f6208b = resources.getInteger(R.integer.store_list_column_num);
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
        return new c();
    }

    @Override // d9.g
    public final int d() {
        return this.f6208b;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new c();
    }

    @Override // d9.g
    public final gp.i g(qm.g gVar) {
        qm.g content = gVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f6207a);
    }
}
