package ij;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: DialogSimpleMessageBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class jk extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final Button D;

    @NonNull
    public final TextView E;
    public wl.h2 F;

    public jk(View view, Button button, TextView textView, TextView textView2, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = button;
        this.E = textView2;
    }

    public abstract void n0(wl.h2 h2Var);
}
