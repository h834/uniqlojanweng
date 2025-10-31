package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreSelectionBinding.java */
/* loaded from: classes2.dex */
public abstract class yg extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final Button G;

    @NonNull
    public final TextView H;
    public qm.g I;
    public um.z J;
    public Boolean K;

    public yg(Object obj, View view, TextView textView, ImageView imageView, TextView textView2, TextView textView3, Button button, TextView textView4) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
        this.F = textView3;
        this.G = button;
        this.H = textView4;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(qm.g gVar);

    public abstract void p0(um.z zVar);
}
