package ij;

import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.NonNull;

/* compiled from: CellSelectableBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class bf extends h1.v {

    @NonNull
    public final RadioButton C;
    public String D;
    public Integer E;
    public Boolean F;

    public bf(Object obj, View view, RadioButton radioButton) {
        super(0, view, obj);
        this.C = radioButton;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(String str);

    public abstract void p0(Integer num);
}
