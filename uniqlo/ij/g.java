package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.design.widget.HideViewLayout;

/* compiled from: ActivityHomeBinding.java */
/* loaded from: classes2.dex */
public abstract class g extends h1.v {

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final HideViewLayout D;

    @NonNull
    public final LinearLayout E;

    @NonNull
    public final cq F;

    @NonNull
    public final ConstraintLayout G;
    public rk.d H;

    public g(Object obj, View view, FrameLayout frameLayout, HideViewLayout hideViewLayout, LinearLayout linearLayout, cq cqVar, ConstraintLayout constraintLayout) {
        super(1, view, obj);
        this.C = frameLayout;
        this.D = hideViewLayout;
        this.E = linearLayout;
        this.F = cqVar;
        this.G = constraintLayout;
    }

    public abstract void n0(rk.d dVar);
}
