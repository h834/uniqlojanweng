package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ViewStyleHintListFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class yy extends h1.v {
    public static final /* synthetic */ int I = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final RecyclerView F;
    public vm.i G;
    public vm.f H;

    public yy(Object obj, View view, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = imageView;
        this.F = recyclerView;
    }

    public abstract void n0(vm.f fVar);

    public abstract void o0(vm.i iVar);
}
