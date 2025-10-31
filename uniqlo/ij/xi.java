package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RecommendationItemWidget;

/* compiled from: DialogCartAddedBinding.java */
/* loaded from: classes2.dex */
public abstract class xi extends h1.v {
    public static final /* synthetic */ int S = 0;

    @NonNull
    public final PriceView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final View E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final Button G;

    @NonNull
    public final ConstraintLayout H;

    @NonNull
    public final ImageView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final PriceView K;

    @NonNull
    public final Button L;

    @NonNull
    public final RecommendationItemWidget M;

    @NonNull
    public final RecyclerView N;

    @NonNull
    public final TextView O;
    public yj.b P;
    public xk.j Q;
    public String R;

    public xi(Object obj, View view, PriceView priceView, TextView textView, View view2, ImageView imageView, Button button, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView2, PriceView priceView2, Button button2, RecommendationItemWidget recommendationItemWidget, RecyclerView recyclerView, TextView textView3) {
        super(8, view, obj);
        this.C = priceView;
        this.D = textView;
        this.E = view2;
        this.F = imageView;
        this.G = button;
        this.H = constraintLayout;
        this.I = imageView2;
        this.J = textView2;
        this.K = priceView2;
        this.L = button2;
        this.M = recommendationItemWidget;
        this.N = recyclerView;
        this.O = textView3;
    }

    public abstract void n0(xk.j jVar);

    public abstract void o0(String str);

    public abstract void p0(yj.b bVar);
}
