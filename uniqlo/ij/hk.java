package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DialogSelectableBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class hk extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final TextView D;
    public String E;

    public hk(Object obj, View view, RecyclerView recyclerView, TextView textView) {
        super(0, view, obj);
        this.C = recyclerView;
        this.D = textView;
    }

    public abstract void n0(String str);
}
