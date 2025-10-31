package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentStickyBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class so extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final LinearLayout E;

    @NonNull
    public final AppCompatTextView F;
    public String G;

    public so(Object obj, View view, ImageView imageView, RecyclerView recyclerView, LinearLayout linearLayout, AppCompatTextView appCompatTextView) {
        super(0, view, obj);
        this.C = imageView;
        this.D = recyclerView;
        this.E = linearLayout;
        this.F = appCompatTextView;
    }

    public abstract void n0(String str);
}
