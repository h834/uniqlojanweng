package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.c;

/* compiled from: RecyclerView.java */
/* loaded from: classes.dex */
public final class y implements c.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f5835a;

    public y(RecyclerView recyclerView) {
        this.f5835a = recyclerView;
    }

    public final int a() {
        return this.f5835a.getChildCount();
    }

    public final void b(int i10) {
        RecyclerView recyclerView = this.f5835a;
        View childAt = recyclerView.getChildAt(i10);
        if (childAt != null) {
            recyclerView.p(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i10);
    }
}
