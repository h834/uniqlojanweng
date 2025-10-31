package ij;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellIqChatSettingMenuItemBinding.java */
/* loaded from: classes2.dex */
public abstract class b6 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final RadioButton D;

    @NonNull
    public final TextView E;

    @NonNull
    public final View F;
    public uj.e G;
    public uj.d H;
    public Boolean I;
    public Boolean J;

    public b6(View view, View view2, View view3, RadioButton radioButton, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = view2;
        this.D = radioButton;
        this.E = textView;
        this.F = view3;
    }

    public abstract void n0(uj.d dVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(uj.e eVar);
}
