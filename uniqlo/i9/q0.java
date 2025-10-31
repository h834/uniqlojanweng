package i9;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: LibPaymentCellSmsAuthBinding.java */
/* loaded from: classes.dex */
public abstract class q0 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;
    public String E;
    public boolean F;
    public View.OnClickListener G;

    public q0(View view, View view2, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = view2;
        this.D = textView;
    }

    public abstract void n0(m9.b bVar);

    public abstract void o0();

    public abstract void p0(String str);
}
