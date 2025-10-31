package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellProductStoreInventoryHeaderItemBinding.java */
/* loaded from: classes2.dex */
public abstract class ld extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;
    public wl.i1 E;

    public ld(View view, ImageView imageView, TextView textView, Object obj) {
        super(1, view, obj);
        this.C = textView;
        this.D = imageView;
    }

    public abstract void n0(wl.i1 i1Var);
}
