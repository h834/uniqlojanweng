package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStatusBarNotchBinding.java */
/* loaded from: classes2.dex */
public abstract class ff extends h1.v {
    public static final /* synthetic */ int I = 0;

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;
    public Boolean E;
    public Integer F;
    public Boolean G;
    public Boolean H;

    public ff(View view, View view2, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = view2;
        this.D = textView;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(Integer num);
}
