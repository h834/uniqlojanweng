package i9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

/* compiled from: LibPaymentButtonAddPaymentMethodBinding.java */
/* loaded from: classes.dex */
public abstract class o extends h1.v {

    @NonNull
    public final CardView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public p9.t G;
    public p9.e1 H;

    public o(Object obj, View view, CardView cardView, ImageView imageView, TextView textView, TextView textView2) {
        super(2, view, obj);
        this.C = cardView;
        this.D = imageView;
        this.E = textView;
        this.F = textView2;
    }

    public abstract void n0(p9.e1 e1Var);

    public abstract void o0(p9.t tVar);
}
