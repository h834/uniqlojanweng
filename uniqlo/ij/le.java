package ij;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellRecommendStoreDescriptionBinding.java */
/* loaded from: classes2.dex */
public abstract class le extends h1.v {

    @NonNull
    public final Button C;

    @NonNull
    public final ConstraintLayout D;
    public pm.l0 E;

    public le(View view, Button button, ConstraintLayout constraintLayout, Object obj) {
        super(1, view, obj);
        this.C = button;
        this.D = constraintLayout;
    }

    public abstract void n0(pm.l0 l0Var);
}
