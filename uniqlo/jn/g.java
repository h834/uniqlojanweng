package jn;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import d9.k;
import gk.o;
import gp.i;
import ij.k0;
import ij.m0;
import ij.vc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wj.y;

/* compiled from: BarcodeReaderPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class g implements d9.g<wj.a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final y f20493a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f20494b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f20495c;

    /* renamed from: d, reason: collision with root package name */
    public final int f20496d;

    /* compiled from: BarcodeReaderPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<m0> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final wj.a f20497d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final y f20498e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f20499f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f20500g;

        public a(@NotNull wj.a item, @NotNull y viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f20497d = item;
            this.f20498e = viewModel;
            this.f20499f = resources;
            this.f20500g = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_barcode_product;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f20499f.getInteger(R.integer.barcode_history_list_column_num);
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            a aVar;
            wj.a aVar2;
            Intrinsics.checkNotNullParameter(other, "other");
            String str = null;
            if (other instanceof a) {
                aVar = (a) other;
            } else {
                aVar = null;
            }
            if (aVar != null && (aVar2 = aVar.f20497d) != null) {
                str = aVar2.f34289a;
            }
            return Intrinsics.a(str, this.f20497d.f34289a);
        }

        @Override // hp.a
        public final void w(m0 m0Var, int i10) {
            m0 viewBinding = m0Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.o0(this.f20497d);
            viewBinding.p0(this.f20498e);
            viewBinding.n0(this.f20500g);
            viewBinding.H();
        }
    }

    /* compiled from: BarcodeReaderPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<k0> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final y f20501d;

        public b(@NotNull y viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f20501d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_barcode_failure;
        }

        @Override // hp.a
        public final void w(k0 k0Var, int i10) {
            k0 viewBinding = k0Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f20501d);
        }
    }

    /* compiled from: BarcodeReaderPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f20502d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f20503e;

        public c(int i10, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f20502d = i10;
            this.f20503e = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f20502d;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f20503e);
            viewBinding.H();
        }
    }

    public g(@NotNull y viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f20493a = viewModel;
        this.f20494b = resources;
        this.f20495c = imageRatio;
        this.f20496d = resources.getInteger(R.integer.barcode_history_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final i<?> a() {
        return new d9.b(R.layout.cell_barcode_history_empty, 1);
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
        y yVar = this.f20493a;
        if (num != null && num.intValue() == value) {
            return new ep.i(yVar);
        }
        return new b(yVar);
    }

    @Override // d9.g
    public final int d() {
        return this.f20496d;
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new c(this.f20496d, this.f20495c);
    }

    @Override // d9.g
    public final i g(wj.a aVar) {
        wj.a content = aVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f20493a, this.f20494b, this.f20495c);
    }
}
