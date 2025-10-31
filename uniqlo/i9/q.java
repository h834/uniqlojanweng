package i9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: LibPaymentCellBankListBinding.java */
/* loaded from: classes.dex */
public abstract class q extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final View G;
    public p9.t H;
    public n9.e I;
    public boolean J;

    public q(Object obj, View view, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, View view2) {
        super(2, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
        this.F = imageView2;
        this.G = view2;
    }

    public abstract void n0(n9.e eVar);

    public abstract void o0(boolean z10);

    public abstract void p0(p9.t tVar);
}
