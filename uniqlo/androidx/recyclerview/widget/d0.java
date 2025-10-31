package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: SnapHelper.java */
/* loaded from: classes.dex */
public abstract class d0 extends RecyclerView.q {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f5676a;

    /* renamed from: b, reason: collision with root package name */
    public final a f5677b = new a();

    /* compiled from: SnapHelper.java */
    /* loaded from: classes.dex */
    public class a extends RecyclerView.s {

        /* renamed from: a, reason: collision with root package name */
        public boolean f5678a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(int i10, RecyclerView recyclerView) {
            if (i10 == 0 && this.f5678a) {
                this.f5678a = false;
                d0.this.f();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void b(RecyclerView recyclerView, int i10, int i11) {
            if (i10 != 0 || i11 != 0) {
                this.f5678a = true;
            }
        }
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5676a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        a aVar = this.f5677b;
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f5491r0;
            if (arrayList != null) {
                arrayList.remove(aVar);
            }
            this.f5676a.setOnFlingListener(null);
        }
        this.f5676a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() == null) {
                this.f5676a.i(aVar);
                this.f5676a.setOnFlingListener(this);
                new Scroller(this.f5676a.getContext(), new DecelerateInterpolator());
                f();
                return;
            }
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
    }

    public abstract int[] b(@NonNull RecyclerView.n nVar, @NonNull View view);

    public abstract RecyclerView.z c(@NonNull RecyclerView.n nVar);

    public abstract View d(RecyclerView.n nVar);

    public abstract int e(RecyclerView.n nVar, int i10, int i11);

    public final void f() {
        RecyclerView.n layoutManager;
        View d5;
        RecyclerView recyclerView = this.f5676a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (d5 = d(layoutManager)) == null) {
            return;
        }
        int[] b9 = b(layoutManager, d5);
        int i10 = b9[0];
        if (i10 != 0 || b9[1] != 0) {
            this.f5676a.f0(i10, b9[1], false);
        }
    }
}
