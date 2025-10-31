package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentNewOnboardingFashionTasteBinding.java */
/* loaded from: classes2.dex */
public abstract class wm extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final ir D;

    @NonNull
    public final NestedScrollView E;
    public ol.a F;
    public ol.e G;

    public wm(Object obj, View view, RecyclerView recyclerView, ir irVar, NestedScrollView nestedScrollView) {
        super(1, view, obj);
        this.C = recyclerView;
        this.D = irVar;
        this.E = nestedScrollView;
    }

    public abstract void n0(ol.a aVar);

    public abstract void o0(ol.e eVar);
}
