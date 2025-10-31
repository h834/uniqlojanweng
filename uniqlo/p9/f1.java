package p9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardItems.kt */
/* loaded from: classes.dex */
public final class f1 extends hp.a<i9.o> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t f27249d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e1 f27250e;

    public f1(@NotNull t viewModel, @NotNull e1 paymentMethod) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        this.f27249d = viewModel;
        this.f27250e = paymentMethod;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_button_add_payment_method;
    }

    @Override // hp.a
    public final void w(i9.o oVar, int i10) {
        i9.o binding = oVar;
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.o0(this.f27249d);
        binding.n0(this.f27250e);
    }
}
