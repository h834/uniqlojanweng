package ij;

import android.view.View;
import androidx.annotation.NonNull;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: CellFilterExpandableBinding.java */
/* loaded from: classes2.dex */
public abstract class y2 extends h1.v {

    @NonNull
    public final h1.x C;

    @NonNull
    public final ExpandableLayout D;
    public dm.w E;

    public y2(Object obj, View view, h1.x xVar, ExpandableLayout expandableLayout) {
        super(0, view, obj);
        this.C = xVar;
        this.D = expandableLayout;
    }

    public abstract void n0(dm.w wVar);
}
