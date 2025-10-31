package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;

/* compiled from: CellHomeImagePlusTextWithMarginBinding.java */
/* loaded from: classes2.dex */
public abstract class i4 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final Guideline H;

    public i4(Object obj, View view, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, Guideline guideline) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
        this.F = textView3;
        this.G = textView4;
        this.H = guideline;
    }
}
