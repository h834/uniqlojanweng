package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: DialogStoreCheckinBinding.java */
/* loaded from: classes2.dex */
public abstract class nk extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public wj.y G;
    public String H;
    public String I;

    public nk(Object obj, View view, Button button, ImageView imageView, TextView textView, TextView textView2) {
        super(0, view, obj);
        this.C = button;
        this.D = imageView;
        this.E = textView;
        this.F = textView2;
    }

    public abstract void n0(String str);

    public abstract void o0(String str);

    public abstract void p0(wj.y yVar);
}
