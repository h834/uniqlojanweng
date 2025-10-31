package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellListEmptyBinding.java */
/* loaded from: classes2.dex */
public abstract class h6 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;
    public int E;

    public h6(View view, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
    }

    public abstract void n0(int i10);
}
