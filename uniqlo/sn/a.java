package sn;

import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.i3;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import rk.u0;
import sk.s0;

/* compiled from: FloatingTickersPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class a implements d9.g<s0> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final u0 f31173a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31174b;

    /* compiled from: FloatingTickersPagingItemFactory.kt */
    /* renamed from: sn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0433a extends hp.a<i3> {

        /* renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f31175f = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final s0 f31176d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final u0 f31177e;

        public C0433a(@NotNull s0 floatingTicker, @NotNull u0 viewModel) {
            Intrinsics.checkNotNullParameter(floatingTicker, "floatingTicker");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f31176d = floatingTicker;
            this.f31177e = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_floating_ticker;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof C0433a) {
                s0 s0Var = this.f31176d;
                C0433a c0433a = (C0433a) other;
                if (Intrinsics.a(s0Var.f31076b, c0433a.f31176d.f31076b) && Intrinsics.a(s0Var.f31077c, c0433a.f31176d.f31077c)) {
                    return true;
                }
            }
            return false;
        }

        @Override // hp.a
        public final void w(i3 i3Var, int i10) {
            i3 viewBinding = i3Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            s0 s0Var = this.f31176d;
            viewBinding.n0(s0Var);
            viewBinding.o0(this.f31177e);
            viewBinding.C.setOnClickListener(new en.c(this, i10, 1));
            boolean f10 = o0.f(s0Var.f31077c);
            String str = s0Var.f31076b;
            TextView textView = viewBinding.E;
            if (f10) {
                if (str != null) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new UnderlineSpan(), 0, str.length(), 0);
                    textView.setText(spannableString);
                    return;
                }
                return;
            }
            textView.setText(str);
        }
    }

    public a(@NotNull u0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f31173a = viewModel;
        this.f31174b = 1;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new d9.b(R.layout.cell_floating_ticker_placeholder, this.f31174b);
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new d9.b(R.layout.cell_floating_ticker_placeholder, this.f31174b);
    }

    @Override // d9.g
    public final int d() {
        return this.f31174b;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, this.f31174b);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.b(R.layout.cell_floating_ticker_placeholder, this.f31174b);
    }

    @Override // d9.g
    public final gp.i g(s0 s0Var) {
        s0 content = s0Var;
        Intrinsics.checkNotNullParameter(content, "content");
        return new C0433a(content, this.f31173a);
    }
}
