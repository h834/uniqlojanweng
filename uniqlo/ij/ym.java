package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentNewOnboardingGenderBinding.java */
/* loaded from: classes2.dex */
public abstract class ym extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ir C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final RecyclerView E;
    public ol.a F;
    public ol.e G;

    public ym(Object obj, View view, ir irVar, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(1, view, obj);
        this.C = irVar;
        this.D = constraintLayout;
        this.E = recyclerView;
    }

    public abstract void n0(ol.a aVar);

    public abstract void o0(ol.e eVar);
}
