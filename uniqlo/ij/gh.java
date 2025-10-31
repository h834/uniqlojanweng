package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreSelectionProductBinding.java */
/* loaded from: classes2.dex */
public abstract class gh extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public sm.d G;

    public gh(Object obj, View view, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        super(6, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
        this.F = textView3;
    }

    public abstract void n0(sm.d dVar);
}
