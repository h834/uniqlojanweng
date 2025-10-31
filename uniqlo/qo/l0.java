package qo;

import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import h1.k;
import ij.e3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class l0 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f28713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e3 f28714b;

    public l0(h1.n nVar, e3 e3Var) {
        this.f28713a = nVar;
        this.f28714b = e3Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.n) {
            if (!lj.g.b((h1.n) sender)) {
                TextView textView = this.f28714b.C;
                textView.setTypeface(null, 0);
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_filter_down_arrow, 0);
                return;
            }
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f28713a);
        throw new IllegalStateException(o10.toString());
    }
}
