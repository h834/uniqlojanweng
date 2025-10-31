package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellNotificationSettingMenuItemBinding.java */
/* loaded from: classes2.dex */
public abstract class r8 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final SwitchCompat D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;
    public uj.i H;
    public uj.f I;
    public Boolean J;

    public r8(Object obj, View view, View view2, SwitchCompat switchCompat, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(2, view, obj);
        this.C = view2;
        this.D = switchCompat;
        this.E = constraintLayout;
        this.F = textView;
        this.G = textView2;
    }

    public abstract void n0(uj.f fVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(uj.i iVar);
}
