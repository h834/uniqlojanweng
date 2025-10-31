package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: ViewSearchFilterTaxonomyBinding.java */
/* loaded from: classes2.dex */
public abstract class kx extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final Spinner D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final RelativeLayout G;

    @NonNull
    public final Spinner H;

    @NonNull
    public final RelativeLayout I;

    @NonNull
    public final Spinner J;

    public kx(Object obj, View view, TextView textView, Spinner spinner, ImageView imageView, TextView textView2, RelativeLayout relativeLayout, Spinner spinner2, RelativeLayout relativeLayout2, Spinner spinner3) {
        super(0, view, obj);
        this.C = textView;
        this.D = spinner;
        this.E = imageView;
        this.F = textView2;
        this.G = relativeLayout;
        this.H = spinner2;
        this.I = relativeLayout2;
        this.J = spinner3;
    }
}
