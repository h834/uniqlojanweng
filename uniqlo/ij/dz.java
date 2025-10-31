package ij;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: ViewWithdrawalFromAppMembershipBinding.java */
/* loaded from: classes2.dex */
public abstract class dz extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final CheckBox D;

    @NonNull
    public final Button E;
    public pj.g F;

    public dz(Object obj, View view, TextView textView, CheckBox checkBox, Button button) {
        super(1, view, obj);
        this.C = textView;
        this.D = checkBox;
        this.E = button;
    }

    public abstract void n0(pj.g gVar);
}
