package ij;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.BarcodeView;

/* compiled from: DialogCouponBarcodeBinding.java */
/* loaded from: classes2.dex */
public abstract class dj extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final LinearLayout C;

    @NonNull
    public final Button D;

    @NonNull
    public final BarcodeView E;

    @NonNull
    public final ProgressBar F;

    @NonNull
    public final TextView G;
    public jk.a H;
    public String I;

    public dj(Object obj, View view, LinearLayout linearLayout, Button button, BarcodeView barcodeView, ProgressBar progressBar, TextView textView) {
        super(2, view, obj);
        this.C = linearLayout;
        this.D = button;
        this.E = barcodeView;
        this.F = progressBar;
        this.G = textView;
    }

    public abstract void n0(String str);

    public abstract void o0();

    public abstract void p0(String str);

    public abstract void q0(jk.a aVar);
}
