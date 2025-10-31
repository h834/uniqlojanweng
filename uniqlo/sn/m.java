package sn;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import ij.y3;
import ij.y4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import rk.u0;
import sk.l1;
import sk.x;
import sk.z0;

/* compiled from: HomePagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class m implements d9.g<x> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final u0 f31252a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final rk.d f31253b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final xq.a f31254c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Context f31255d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f31256e;

    /* renamed from: f, reason: collision with root package name */
    public final int f31257f;

    /* compiled from: HomePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends b<y3> {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final sk.p f31258e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final sk.m f31259f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final u0 f31260g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull sk.p data, @NotNull sk.m destination, @NotNull u0 viewModel, String str) {
            super(str);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f31258e = data;
            this.f31259f = destination;
            this.f31260g = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_home_emergency;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // sn.m.b, gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof a)) {
                a aVar = (a) other;
                if (Intrinsics.a(this.f31258e, aVar.f31258e) && Intrinsics.a(this.f31259f, aVar.f31259f)) {
                    return true;
                }
            }
            return false;
        }

        @Override // hp.a
        public final void w(h1.v vVar, int i10) {
            y3 viewBinding = (y3) vVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.p0(this.f31260g);
            viewBinding.o0(this.f31258e);
            viewBinding.n0(this.f31259f);
        }
    }

    /* compiled from: HomePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static abstract class b<T extends h1.v> extends hp.a<T> {

        /* renamed from: d, reason: collision with root package name */
        public final String f31261d;

        public b(String str) {
            this.f31261d = str;
        }

        @Override // gp.i
        public boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof b) {
                if (Intrinsics.a(this.f31261d, ((b) other).f31261d)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: HomePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends b<y4> {
        public c(String str) {
            super(str);
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_home_no_item;
        }

        @Override // sn.m.b, gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof c)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(h1.v vVar, int i10) {
            y4 viewBinding = (y4) vVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        }
    }

    public m(@NotNull u0 viewModel, @NotNull rk.d bottomNavigationViewModel, @NotNull xq.a disposables, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomNavigationViewModel, "bottomNavigationViewModel");
        Intrinsics.checkNotNullParameter(disposables, "disposables");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f31252a = viewModel;
        this.f31253b = bottomNavigationViewModel;
        this.f31254c = disposables;
        this.f31255d = context;
        this.f31256e = videoOkHttpClient;
        this.f31257f = 1;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new d9.b(R.layout.cell_home_failure, 1);
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new d9.b(R.layout.cell_home_failure, 1);
    }

    @Override // d9.g
    public final int d() {
        return this.f31257f;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_home_loading, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.b(R.layout.cell_home_placeholder, this.f31257f);
    }

    @Override // d9.g
    public final gp.i g(x xVar) {
        x content = xVar;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.datastore.preferences.protobuf.m mVar = content.f31125a;
        boolean z10 = mVar instanceof z0;
        u0 u0Var = this.f31252a;
        if (z10) {
            return new q((z0) mVar, this.f31255d, u0Var, this.f31253b, this.f31254c, this.f31256e, u0Var.f29836h0);
        }
        if (mVar instanceof l1) {
            return new c(u0Var.f29836h0);
        }
        Intrinsics.d(mVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.home.businessmodel.EmergencyData");
        return new a((sk.p) mVar, content.f31126b.get(0), u0Var, u0Var.f29836h0);
    }
}
