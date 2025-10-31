package ij;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentCartBinding.java */
/* loaded from: classes2.dex */
public abstract class ml extends h1.v {
    public static final /* synthetic */ int K = 0;

    @NonNull
    public final ow C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final Button E;

    @NonNull
    public final Button F;

    @NonNull
    public final CollapsingToolbarLayout G;

    @NonNull
    public final TextView H;

    @NonNull
    public final Toolbar I;
    public yj.k J;

    public ml(Object obj, View view, ow owVar, RecyclerView recyclerView, Button button, Button button2, CollapsingToolbarLayout collapsingToolbarLayout, TextView textView, Toolbar toolbar) {
        super(2, view, obj);
        this.C = owVar;
        this.D = recyclerView;
        this.E = button;
        this.F = button2;
        this.G = collapsingToolbarLayout;
        this.H = textView;
        this.I = toolbar;
    }

    public abstract void n0(yj.k kVar);
}
