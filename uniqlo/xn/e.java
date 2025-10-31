package xn;

import android.content.res.Resources;
import android.widget.ImageView;
import com.uniqlo.sg.catalogue.R;
import d9.k;
import gk.o;
import gp.i;
import ij.u6;
import ij.w6;
import kotlin.jvm.internal.Intrinsics;
import lj.z;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: MessagePagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class e implements d9.g<ll.d> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final kl.f f36298a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f36299b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36300c;

    /* renamed from: d, reason: collision with root package name */
    public final int f36301d;

    /* compiled from: MessagePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<w6> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ll.d f36302d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final kl.f f36303e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f36304f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f36305g;

        public a(@NotNull ll.d item, @NotNull kl.f viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f36302d = item;
            this.f36303e = viewModel;
            this.f36304f = resources;
            this.f36305g = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_message_history;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f36304f.getInteger(R.integer.message_history_list_column_num);
        }

        @Override // gp.i
        public final boolean r(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f36302d, ((a) other).f36302d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f36302d.f22566a, ((a) other).f36302d.f22566a)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(w6 w6Var, int i10) {
            ImageView.ScaleType scaleType;
            w6 viewBinding = w6Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.p0(this.f36303e);
            ll.d dVar = this.f36302d;
            viewBinding.o0(dVar);
            String imageRatioValue = v.THREE_BY_FOUR.getImageRatioValue();
            String str = this.f36305g;
            if (Intrinsics.a(str, imageRatioValue)) {
                scaleType = ImageView.ScaleType.FIT_START;
            } else {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            viewBinding.E.setScaleType(scaleType);
            viewBinding.n0(str);
            ImageView messageImage = viewBinding.E;
            Intrinsics.checkNotNullExpressionValue(messageImage, "messageImage");
            z.d(messageImage, dVar.f22576l, null, null, null, Integer.valueOf(R.drawable.ic_message_noimage), false, false, false, null, 4062);
            viewBinding.H();
        }
    }

    /* compiled from: MessagePagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<u6> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final kl.f f36306d;

        public b(@NotNull kl.f viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f36306d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_message_failure;
        }

        @Override // hp.a
        public final void w(u6 u6Var, int i10) {
            u6 viewBinding = u6Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f36306d);
        }
    }

    public e(@NotNull kl.f viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f36298a = viewModel;
        this.f36299b = resources;
        this.f36300c = imageRatio;
        this.f36301d = resources.getInteger(R.integer.message_history_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final i<?> a() {
        return new d9.b(R.layout.cell_message_empty, 1);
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
        kl.f fVar = this.f36298a;
        if (num != null && num.intValue() == value) {
            return new ep.i(fVar);
        }
        return new b(fVar);
    }

    @Override // d9.g
    public final int d() {
        return this.f36301d;
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new d9.a(R.layout.cell_message_placeholder, this.f36301d);
    }

    @Override // d9.g
    public final i g(ll.d dVar) {
        ll.d content = dVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f36298a, this.f36299b, this.f36300c);
    }
}
