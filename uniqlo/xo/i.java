package xo;

import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.rf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class i extends a<rf> {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final nm.j f36345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull nm.j vm2) {
        super(R.layout.cell_store_detail_name, "name");
        Intrinsics.checkNotNullParameter(vm2, "vm");
        Intrinsics.checkNotNullParameter("name", "tag");
        this.f36345f = vm2;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof i;
    }

    @Override // hp.a
    public final void w(v vVar, int i10) {
        rf viewBinding = (rf) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f36345f);
    }
}
