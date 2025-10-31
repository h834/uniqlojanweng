package i9;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: LibPaymentFragmentBankSelectionBinding.java */
/* loaded from: classes.dex */
public abstract class i1 extends h1.v {
    public static final /* synthetic */ int I = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final EditText E;

    @NonNull
    public final LinearLayout F;

    @NonNull
    public final Toolbar G;
    public u9.x0 H;

    public i1(Object obj, View view, AppBarLayout appBarLayout, RecyclerView recyclerView, EditText editText, LinearLayout linearLayout, Toolbar toolbar) {
        super(4, view, obj);
        this.C = appBarLayout;
        this.D = recyclerView;
        this.E = editText;
        this.F = linearLayout;
        this.G = toolbar;
    }

    public abstract void n0(u9.x0 x0Var);
}
