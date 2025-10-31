package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentRegionSettingBinding.java */
/* loaded from: classes2.dex */
public abstract class co extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final Toolbar D;
    public fm.d E;

    public co(Object obj, View view, RecyclerView recyclerView, Toolbar toolbar) {
        super(1, view, obj);
        this.C = recyclerView;
        this.D = toolbar;
    }

    public abstract void n0(fm.d dVar);
}
