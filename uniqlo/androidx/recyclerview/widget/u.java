package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* loaded from: classes.dex */
public final class u extends w {
    public u(RecyclerView.n nVar) {
        super(nVar);
    }

    @Override // androidx.recyclerview.widget.w
    public final int b(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f5829a.getClass();
        return RecyclerView.n.Q(view) + view.getRight() + ((ViewGroup.MarginLayoutParams) oVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.w
    public final int c(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f5829a.getClass();
        Rect rect = ((RecyclerView.o) view.getLayoutParams()).f5583b;
        return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) oVar).leftMargin + ((ViewGroup.MarginLayoutParams) oVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.w
    public final int d(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f5829a.getClass();
        Rect rect = ((RecyclerView.o) view.getLayoutParams()).f5583b;
        return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) oVar).topMargin + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.w
    public final int e(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f5829a.getClass();
        return (view.getLeft() - RecyclerView.n.N(view)) - ((ViewGroup.MarginLayoutParams) oVar).leftMargin;
    }

    @Override // androidx.recyclerview.widget.w
    public final int f() {
        return this.f5829a.f5574v;
    }

    @Override // androidx.recyclerview.widget.w
    public final int g() {
        RecyclerView.n nVar = this.f5829a;
        return nVar.f5574v - nVar.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.w
    public final int h() {
        return this.f5829a.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.w
    public final int i() {
        return this.f5829a.f5573t;
    }

    @Override // androidx.recyclerview.widget.w
    public final int j() {
        return this.f5829a.u;
    }

    @Override // androidx.recyclerview.widget.w
    public final int k() {
        return this.f5829a.getPaddingLeft();
    }

    @Override // androidx.recyclerview.widget.w
    public final int l() {
        RecyclerView.n nVar = this.f5829a;
        return (nVar.f5574v - nVar.getPaddingLeft()) - nVar.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.w
    public final int n(View view) {
        RecyclerView.n nVar = this.f5829a;
        Rect rect = this.f5831c;
        nVar.T(view, rect);
        return rect.right;
    }

    @Override // androidx.recyclerview.widget.w
    public final int o(View view) {
        RecyclerView.n nVar = this.f5829a;
        Rect rect = this.f5831c;
        nVar.T(view, rect);
        return rect.left;
    }

    @Override // androidx.recyclerview.widget.w
    public final void p(int i10) {
        this.f5829a.X(i10);
    }
}
