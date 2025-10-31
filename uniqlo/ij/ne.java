package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: CellRecommendStoreHeaderBinding.java */
/* loaded from: classes2.dex */
public abstract class ne extends h1.v {

    @NonNull
    public final h1.x C;

    @NonNull
    public final ExpandableLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView F;
    public Boolean G;
    public Boolean H;

    public ne(Object obj, View view, h1.x xVar, ExpandableLayout expandableLayout, TextView textView, ImageView imageView) {
        super(0, view, obj);
        this.C = xVar;
        this.D = expandableLayout;
        this.E = textView;
        this.F = imageView;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(Boolean bool);
}
