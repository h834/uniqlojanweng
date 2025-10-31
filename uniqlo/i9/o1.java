package i9;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: LibPaymentFragmentCardListBinding.java */
/* loaded from: classes.dex */
public abstract class o1 extends h1.v {
    public static final /* synthetic */ int I = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final Button D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final SwipeRefreshLayout G;
    public p9.t H;

    public o1(Object obj, View view, RecyclerView recyclerView, Button button, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SwipeRefreshLayout swipeRefreshLayout) {
        super(4, view, obj);
        this.C = recyclerView;
        this.D = button;
        this.E = constraintLayout;
        this.F = constraintLayout2;
        this.G = swipeRefreshLayout;
    }

    public abstract void n0(p9.t tVar);
}
