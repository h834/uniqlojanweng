package ij;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellVideoSettingMenuItemBinding.java */
/* loaded from: classes2.dex */
public abstract class ni extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;

    @NonNull
    public final RadioButton E;

    @NonNull
    public final View F;
    public uj.q G;
    public uj.p H;
    public Boolean I;
    public Boolean J;

    public ni(View view, View view2, View view3, RadioButton radioButton, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = view2;
        this.D = textView;
        this.E = radioButton;
        this.F = view3;
    }

    public abstract void n0(uj.p pVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(uj.q qVar);
}
