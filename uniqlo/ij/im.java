package ij;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: FragmentLoginBinding.java */
/* loaded from: classes2.dex */
public abstract class im extends h1.v {
    public static final /* synthetic */ int O = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final EditText F;

    @NonNull
    public final EditText G;

    @NonNull
    public final Button H;

    @NonNull
    public final TextView I;

    @NonNull
    public final Button J;

    @NonNull
    public final TextView K;

    @NonNull
    public final ImageButton L;

    @NonNull
    public final Toolbar M;
    public ml.d N;

    public im(Object obj, View view, AppBarLayout appBarLayout, TextView textView, TextView textView2, EditText editText, EditText editText2, Button button, TextView textView3, Button button2, TextView textView4, ImageButton imageButton, Toolbar toolbar) {
        super(5, view, obj);
        this.C = appBarLayout;
        this.D = textView;
        this.E = textView2;
        this.F = editText;
        this.G = editText2;
        this.H = button;
        this.I = textView3;
        this.J = button2;
        this.K = textView4;
        this.L = imageButton;
        this.M = toolbar;
    }

    public abstract void n0(ml.d dVar);
}
