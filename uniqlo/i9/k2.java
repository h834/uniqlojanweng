package i9;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: LibPaymentFragmentSmsSendBinding.java */
/* loaded from: classes.dex */
public abstract class k2 extends h1.v {

    @NonNull
    public final Button C;

    @NonNull
    public final TextInputEditText D;

    @NonNull
    public final TextInputLayout E;
    public r9.w F;

    public k2(Object obj, View view, Button button, TextInputEditText textInputEditText, TextInputLayout textInputLayout) {
        super(5, view, obj);
        this.C = button;
        this.D = textInputEditText;
        this.E = textInputLayout;
    }

    public abstract void n0(r9.w wVar);
}
