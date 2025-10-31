package i9;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

/* compiled from: LibPaymentFragmentBankAgreementBinding.java */
/* loaded from: classes.dex */
public abstract class e1 extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final View D;

    @NonNull
    public final Toolbar E;
    public u9.c F;

    public e1(Object obj, View view, TextView textView, View view2, Toolbar toolbar) {
        super(2, view, obj);
        this.C = textView;
        this.D = view2;
        this.E = toolbar;
    }

    public abstract void n0(u9.c cVar);
}
