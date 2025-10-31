package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellRegionSettingBinding.java */
/* loaded from: classes2.dex */
public abstract class re extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;
    public an.s1 E;
    public boolean F;
    public fm.d G;

    public re(View view, ImageView imageView, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = imageView;
        this.D = textView;
    }

    public abstract void n0(fm.d dVar);

    public abstract void o0(an.s1 s1Var);

    public abstract void p0(boolean z10);
}
