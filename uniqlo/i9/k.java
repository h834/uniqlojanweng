package i9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: LibPaymentBarcodeDialogBinding.java */
/* loaded from: classes.dex */
public abstract class k extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ConstraintLayout E;

    public k(Object obj, View view, ImageView imageView, TextView textView, ConstraintLayout constraintLayout) {
        super(1, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = constraintLayout;
    }
}
