package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: ViewBarcodeBinding.java */
/* loaded from: classes2.dex */
public abstract class iu extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;
    public String F;
    public String G;
    public Integer H;
    public Integer I;

    public iu(View view, ImageView imageView, TextView textView, TextView textView2, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
    }

    public abstract void n0(Integer num);

    public abstract void o0(Integer num);

    public abstract void p0(String str);

    public abstract void q0(String str);
}
