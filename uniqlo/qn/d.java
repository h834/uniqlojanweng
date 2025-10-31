package qn;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import d9.g;
import gp.i;
import ij.o2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pk.k;
import pk.p;

/* compiled from: FavoriteSizeSelectionPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class d implements g<p> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f28615a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final pk.a f28616b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28617c;

    /* compiled from: FavoriteSizeSelectionPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<o2> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final p f28618d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final pk.a f28619e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final k f28620f;

        /* renamed from: g, reason: collision with root package name */
        public final int f28621g;

        public a(@NotNull p item, @NotNull pk.a colorItem, @NotNull k viewModel, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(colorItem, "colorItem");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f28618d = item;
            this.f28619e = colorItem;
            this.f28620f = viewModel;
            this.f28621g = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_favorite_size_selection;
        }

        public final boolean equals(Object obj) {
            a aVar;
            p pVar;
            String str = null;
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar != null && (pVar = aVar.f28618d) != null) {
                str = pVar.f27582b;
            }
            return Intrinsics.a(str, this.f28618d.f27582b);
        }

        public final int hashCode() {
            return ((this.f28620f.hashCode() + ((this.f28619e.hashCode() + (this.f28618d.hashCode() * 31)) * 31)) * 31) + this.f28621g;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f28621g;
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            a aVar;
            p pVar;
            Intrinsics.checkNotNullParameter(other, "other");
            String str = null;
            if (other instanceof a) {
                aVar = (a) other;
            } else {
                aVar = null;
            }
            if (aVar != null && (pVar = aVar.f28618d) != null) {
                str = pVar.f27582b;
            }
            return Intrinsics.a(str, this.f28618d.f27582b);
        }

        @Override // hp.a
        public final void w(o2 o2Var, int i10) {
            o2 viewBinding = o2Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.o0(this.f28618d);
            viewBinding.n0(this.f28619e);
            viewBinding.p0(this.f28620f);
            viewBinding.H();
        }
    }

    public d(@NotNull k viewModel, @NotNull Resources resources, @NotNull pk.a colorItem, boolean z10) {
        int integer;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(colorItem, "colorItem");
        this.f28615a = viewModel;
        this.f28616b = colorItem;
        if (z10) {
            integer = resources.getInteger(R.integer.favorite_selection_column_num);
        } else {
            integer = resources.getInteger(R.integer.favorite_selection_sizes_column_num);
        }
        this.f28617c = integer;
    }

    @Override // d9.g
    @NotNull
    public final i<?> a() {
        return new d9.b(R.layout.cell_empty, 1);
    }

    @Override // d9.g
    public final i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ep.i(this.f28615a);
    }

    @Override // d9.g
    public final int d() {
        return this.f28617c;
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new d9.a(R.layout.cell_message_placeholder, this.f28617c);
    }

    @Override // d9.g
    public final i g(p pVar) {
        p content = pVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f28616b, this.f28615a, this.f28617c);
    }
}
