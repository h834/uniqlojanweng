package co;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import ij.nh;
import ij.vc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreModePagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class s implements d9.g<tl.a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final tl.j f7649a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f7650b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7651c;

    /* compiled from: StoreModePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<nh> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final tl.a f7652d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final tl.j f7653e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f7654f;

        public a(@NotNull tl.a item, @NotNull tl.j viewModel, @NotNull Resources resources) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f7652d = item;
            this.f7653e = viewModel;
            this.f7654f = resources;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_storemode_product;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f7654f.getInteger(R.integer.store_mode_list_column_num);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            a aVar;
            tl.a aVar2;
            Intrinsics.checkNotNullParameter(other, "other");
            String str = null;
            if (other instanceof a) {
                aVar = (a) other;
            } else {
                aVar = null;
            }
            if (aVar != null && (aVar2 = aVar.f7652d) != null) {
                str = aVar2.f31715a;
            }
            return Intrinsics.a(str, this.f7652d.f31715a);
        }

        @Override // hp.a
        public final void w(nh nhVar, int i10) {
            nh viewBinding = nhVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f7652d);
            viewBinding.o0(this.f7653e);
            viewBinding.H();
        }
    }

    /* compiled from: StoreModePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f7655d;

        public b(int i10) {
            this.f7655d = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f7655d;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.H();
        }
    }

    public s(@NotNull tl.j viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f7649a = viewModel;
        this.f7650b = resources;
        this.f7651c = resources.getInteger(R.integer.store_mode_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new d9.b(R.layout.cell_store_mode_empty, 1);
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ep.i(this.f7649a);
    }

    @Override // d9.g
    public final int d() {
        return this.f7651c;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new b(this.f7651c);
    }

    @Override // d9.g
    public final gp.i g(tl.a aVar) {
        tl.a content = aVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f7649a, this.f7650b);
    }
}
