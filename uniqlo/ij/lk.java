package ij;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DialogStoreChangeSkuBinding.java */
/* loaded from: classes2.dex */
public abstract class lk extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final ConstraintLayout F;
    public pm.l G;

    public lk(Object obj, View view, Button button, ConstraintLayout constraintLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout2) {
        super(0, view, obj);
        this.C = button;
        this.D = constraintLayout;
        this.E = recyclerView;
        this.F = constraintLayout2;
    }

    public abstract void n0(pm.l lVar);
}
