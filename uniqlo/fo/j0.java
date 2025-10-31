package fo;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.xa;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class j0 extends hp.a<xa> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Context f14103d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14104e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final fn.a f14105f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final an.a0 f14106g;

    public j0(@NotNull Context context, @NotNull wl.i1 viewModel, @NotNull fn.a navigator, @NotNull an.a0 featureFlagsConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f14103d = context;
        this.f14104e = viewModel;
        this.f14105f = navigator;
        this.f14106g = featureFlagsConfiguration;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_exchange_return;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof j0) && Intrinsics.a(((j0) other).f14104e.B1, this.f14104e.B1)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof j0;
    }

    @Override // hp.a
    public final void w(xa xaVar, int i10) {
        xa viewBinding = xaVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14104e);
        SpannableString spannableString = new SpannableString("Procedures vary depending on the place of purchase and payment method. Click here for more details.");
        int x10 = kotlin.text.r.x("Procedures vary depending on the place of purchase and payment method. Click here for more details.", "Click here for more details.", 0, false, 6);
        spannableString.setSpan(new i0(this), x10, x10 + 28, 0);
        TextView textView = viewBinding.C;
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
