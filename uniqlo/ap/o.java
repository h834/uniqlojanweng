package ap;

import android.widget.Button;
import com.uniqlo.sg.catalogue.R;
import ij.yg;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import lj.q0;
import org.jetbrains.annotations.NotNull;
import um.z;

/* compiled from: StoreSelectionItems.kt */
/* loaded from: classes2.dex */
public final class o extends hp.a<yg> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f6215f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final qm.g f6216d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final z f6217e;

    public o(@NotNull qm.g item, @NotNull z storeSelectionViewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(storeSelectionViewModel, "storeSelectionViewModel");
        this.f6216d = item;
        this.f6217e = storeSelectionViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_selection;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof o) && Intrinsics.a(this.f6216d.f28576k, ((o) other).f6216d.f28576k)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(yg ygVar, int i10) {
        yg viewBinding = ygVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        z zVar = this.f6217e;
        viewBinding.p0(zVar);
        qm.g item = this.f6216d;
        viewBinding.o0(item);
        Button selectStoreButton = viewBinding.G;
        Intrinsics.checkNotNullExpressionValue(selectStoreButton, "selectStoreButton");
        int a10 = k0.a(16);
        Intrinsics.checkNotNullParameter(selectStoreButton, "<this>");
        selectStoreButton.post(new q0(selectStoreButton, a10));
        selectStoreButton.setVisibility(0);
        zVar.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        qm.g x10 = zVar.x();
        viewBinding.n0(Boolean.valueOf(Intrinsics.a(x10.f28576k, item.f28576k)));
        selectStoreButton.setOnClickListener(new f4.e(this, 13));
    }
}
