package in;

import com.uniqlo.sg.catalogue.R;
import ij.r8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationSettingMenuItem.kt */
/* loaded from: classes2.dex */
public final class u extends hp.a<r8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final uj.i f17143d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final uj.f f17144e;

    public u(@NotNull uj.i viewModel, @NotNull uj.f item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f17143d = viewModel;
        this.f17144e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_notification_setting_menu_item;
    }

    @Override // hp.a
    public final void w(r8 r8Var, int i10) {
        r8 viewBinding = r8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        uj.f fVar = this.f17144e;
        boolean isLast = fVar.isLast();
        viewBinding.p0(this.f17143d);
        viewBinding.n0(fVar);
        viewBinding.o0(Boolean.valueOf(!isLast));
    }
}
