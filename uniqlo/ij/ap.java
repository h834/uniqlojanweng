package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* compiled from: FragmentStoremodeBinding.java */
/* loaded from: classes2.dex */
public abstract class ap extends h1.v {
    public static final /* synthetic */ int P = 0;

    @NonNull
    public final Toolbar C;

    @NonNull
    public final DecoratedBarcodeView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final TextView G;

    @NonNull
    public final ow H;

    @NonNull
    public final TextView I;

    @NonNull
    public final ImageView J;

    @NonNull
    public final RecyclerView K;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;
    public tl.j N;
    public String O;

    public ap(Object obj, View view, Toolbar toolbar, DecoratedBarcodeView decoratedBarcodeView, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, ow owVar, TextView textView2, ImageView imageView2, RecyclerView recyclerView, TextView textView3, TextView textView4) {
        super(4, view, obj);
        this.C = toolbar;
        this.D = decoratedBarcodeView;
        this.E = imageView;
        this.F = constraintLayout;
        this.G = textView;
        this.H = owVar;
        this.I = textView2;
        this.J = imageView2;
        this.K = recyclerView;
        this.L = textView3;
        this.M = textView4;
    }

    public abstract void n0(String str);

    public abstract void o0(tl.j jVar);
}
