package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellSearchHistoryBinding.java */
/* loaded from: classes2.dex */
public abstract class ze extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;
    public em.g F;
    public dm.q G;
    public Boolean H;

    public ze(View view, ImageView imageView, TextView textView, TextView textView2, Object obj) {
        super(0, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = textView2;
    }

    public abstract void n0(em.g gVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(dm.q qVar);
}
