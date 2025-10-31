package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: TextErBinding.java */
/* loaded from: classes2.dex */
public abstract class yt extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;
    public ek.q1 E;

    public yt(View view, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
    }

    public abstract void n0(ek.q1 q1Var);
}
