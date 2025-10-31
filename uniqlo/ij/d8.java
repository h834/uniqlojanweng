package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellNewOnboardingFashionTasteHeaderItemBinding.java */
/* loaded from: classes2.dex */
public abstract class d8 extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final TextView D;
    public ol.e E;

    public d8(View view, TextView textView, RecyclerView recyclerView, Object obj) {
        super(0, view, obj);
        this.C = recyclerView;
        this.D = textView;
    }

    public abstract void n0(ol.e eVar);
}
