package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: AnnotationErBinding.java */
/* loaded from: classes2.dex */
public abstract class y extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;
    public ek.b E;
    public Boolean F;

    public y(View view, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
    }

    public abstract void n0(ek.b bVar);

    public abstract void o0(Boolean bool);
}
