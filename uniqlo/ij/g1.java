package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import em.e;

/* compiled from: CellCategorySuggestionBinding.java */
/* loaded from: classes2.dex */
public abstract class g1 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;
    public e.a E;
    public dm.q F;

    public g1(Object obj, View view, TextView textView, TextView textView2) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
    }

    public abstract void n0(e.a aVar);

    public abstract void o0(dm.q qVar);
}
