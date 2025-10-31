package i9;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: LibPaymentCellCardOptionBinding.java */
/* loaded from: classes.dex */
public abstract class i0 extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;
    public String E;
    public Drawable F;
    public boolean G;

    public i0(View view, ImageView imageView, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = imageView;
        this.D = textView;
    }

    public abstract void n0(boolean z10);

    public abstract void o0(Drawable drawable);

    public abstract void p0(String str);
}
