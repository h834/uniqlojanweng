package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentStoreSelectionBinding.java */
/* loaded from: classes2.dex */
public abstract class yo extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ow C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final kh E;

    @NonNull
    public final Toolbar F;
    public um.z G;

    public yo(Object obj, View view, ow owVar, RecyclerView recyclerView, kh khVar, Toolbar toolbar) {
        super(3, view, obj);
        this.C = owVar;
        this.D = recyclerView;
        this.E = khVar;
        this.F = toolbar;
    }

    public abstract void n0(um.z zVar);
}
