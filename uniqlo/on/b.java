package on;

import an.s1;
import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import d9.g;
import d9.k;
import gk.o;
import gp.i;
import ij.e2;
import ij.g2;
import ij.i2;
import kotlin.jvm.internal.Intrinsics;
import lj.l0;
import mk.v;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* compiled from: FavoriteListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class b implements g<nk.b> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f26710a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f26711b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f26712c;

    /* compiled from: FavoriteListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<i2> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final v f26713d;

        /* renamed from: e, reason: collision with root package name */
        public final int f26714e;

        public a(@NotNull v viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f26713d = viewModel;
            this.f26714e = 1;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_favorite_product_empty;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f26714e;
        }

        @Override // hp.a
        public final void w(i2 i2Var, int i10) {
            i2 viewBinding = i2Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(Boolean.valueOf(this.f26713d.T));
        }
    }

    /* compiled from: FavoriteListPagingItemFactory.kt */
    /* renamed from: on.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0349b extends hp.a<e2> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final v f26715d;

        public C0349b(@NotNull v viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f26715d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_favorite_failure;
        }

        @Override // hp.a
        public final void w(e2 e2Var, int i10) {
            e2 viewBinding = e2Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f26715d);
        }
    }

    /* compiled from: FavoriteListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<g2> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final nk.b f26716d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final v f26717e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f26718f;

        public c(@NotNull nk.b item, @NotNull v viewModel, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f26716d = item;
            this.f26717e = viewModel;
            this.f26718f = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_favorite_product;
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof c) {
                return Intrinsics.a(((c) other).f26716d.f24461a, this.f26716d.f24461a);
            }
            return false;
        }

        @Override // hp.a
        public final void w(g2 g2Var, int i10) {
            boolean z10;
            int i11;
            g2 viewBinding = g2Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            nk.b bVar = this.f26716d;
            viewBinding.o0(bVar);
            viewBinding.p0(this.f26717e);
            viewBinding.n0(this.f26718f);
            a1 a1Var = ac.g.f451b;
            if (a1Var != null) {
                if (l0.a(a1Var) == s1.JP) {
                    String str = bVar.f24473n;
                    boolean z11 = true;
                    int i12 = 0;
                    if (str != null && str.length() != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    boolean z12 = bVar.f24482x;
                    if (!z10 && bVar.C == null && z12) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    viewBinding.C.setVisibility(i11);
                    String str2 = bVar.f24473n;
                    if (str2 != null && str2.length() != 0) {
                        z11 = false;
                    }
                    if (!z11 || !z12) {
                        i12 = 8;
                    }
                    viewBinding.R.setVisibility(i12);
                }
                viewBinding.H();
                return;
            }
            Intrinsics.k("regionPreferences");
            throw null;
        }
    }

    public b(@NotNull v viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f26710a = viewModel;
        this.f26711b = resources;
        this.f26712c = imageRatio;
    }

    @Override // d9.g
    @NotNull
    public final i<?> a() {
        return new a(this.f26710a);
    }

    @Override // d9.g
    public final i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final i<?> c(@NotNull k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Integer num = status.f11807a;
        int value = o.a.OFFLINE.getValue();
        v vVar = this.f26710a;
        if (num != null && num.intValue() == value) {
            return new ep.i(vVar);
        }
        return new C0349b(vVar);
    }

    @Override // d9.g
    public final int d() {
        return this.f26711b.getInteger(R.integer.favorite_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new d9.a(R.layout.cell_favorite_product_placeholder, d());
    }

    @Override // d9.g
    public final i g(nk.b bVar) {
        nk.b content = bVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new c(content, this.f26710a, this.f26712c);
    }
}
