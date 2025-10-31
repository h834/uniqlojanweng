package ij;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: FragmentStartupConsentBinding.java */
/* loaded from: classes2.dex */
public abstract class qo extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final CheckBox C;

    @NonNull
    public final Button D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final ImageView H;
    public km.c I;

    public qo(Object obj, View view, CheckBox checkBox, Button button, TextView textView, TextView textView2, TextView textView3, ImageView imageView) {
        super(2, view, obj);
        this.C = checkBox;
        this.D = button;
        this.E = textView;
        this.F = textView2;
        this.G = textView3;
        this.H = imageView;
    }

    public abstract void n0(km.c cVar);
}
