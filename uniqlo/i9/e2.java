package i9;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: LibPaymentFragmentPaycardBinding.java */
/* loaded from: classes.dex */
public abstract class e2 extends h1.v {
    public static final /* synthetic */ int K = 0;

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final CardView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final m2 G;

    @NonNull
    public final o2 H;

    @NonNull
    public final q2 I;
    public s9.k J;

    public e2(Object obj, View view, FrameLayout frameLayout, ImageView imageView, CardView cardView, ConstraintLayout constraintLayout, m2 m2Var, o2 o2Var, q2 q2Var) {
        super(6, view, obj);
        this.C = frameLayout;
        this.D = imageView;
        this.E = cardView;
        this.F = constraintLayout;
        this.G = m2Var;
        this.H = o2Var;
        this.I = q2Var;
    }

    public abstract void n0();

    public abstract void o0();

    public abstract void p0(s9.k kVar);
}
