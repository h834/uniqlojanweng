package i9;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;

/* compiled from: LibPaymentCellCardSettingBinding.java */
/* loaded from: classes.dex */
public abstract class k0 extends h1.v {

    @NonNull
    public final SwitchCompat C;

    @NonNull
    public final View D;

    @NonNull
    public final TextView E;
    public String F;
    public Drawable G;
    public boolean H;
    public boolean I;
    public boolean J;
    public View.OnClickListener K;

    public k0(Object obj, View view, SwitchCompat switchCompat, View view2, TextView textView) {
        super(0, view, obj);
        this.C = switchCompat;
        this.D = view2;
        this.E = textView;
    }

    public abstract void n0(Drawable drawable);

    public abstract void o0(m9.b bVar);

    public abstract void p0();

    public abstract void q0();

    public abstract void r0(boolean z10);

    public abstract void s0(String str);
}
