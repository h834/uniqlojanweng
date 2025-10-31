package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellHomeCategoryItemBinding.java */
/* loaded from: classes2.dex */
public abstract class t3 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    public t3(View view, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
    }
}
