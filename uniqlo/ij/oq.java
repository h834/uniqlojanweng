package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: LayoutCartWithBadgeBinding.java */
/* loaded from: classes2.dex */
public abstract class oq extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;
    public jl.h E;
    public Boolean F;

    public oq(View view, ImageView imageView, TextView textView, Object obj) {
        super(1, view, obj);
        this.C = textView;
        this.D = imageView;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(jl.h hVar);
}
