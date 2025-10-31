package in;

import com.uniqlo.sg.catalogue.R;
import ij.b6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqChatSettingMenuItem.kt */
/* loaded from: classes2.dex */
public final class i extends hp.a<b6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final uj.e f17121d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final uj.d f17122e;

    public i(@NotNull uj.e viewModel, @NotNull uj.d item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f17121d = viewModel;
        this.f17122e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_iq_chat_setting_menu_item;
    }

    @Override // hp.a
    public final void w(b6 b6Var, int i10) {
        b6 viewBinding = b6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        uj.d dVar = this.f17122e;
        boolean isLast = dVar.isLast();
        viewBinding.q0(this.f17121d);
        viewBinding.n0(dVar);
        viewBinding.o0(Boolean.valueOf(!isLast));
        viewBinding.p0(Boolean.valueOf(isLast));
    }
}
