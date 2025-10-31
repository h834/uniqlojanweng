package hc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* compiled from: BottomAppBar.java */
/* loaded from: classes2.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f15772a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f15773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15774c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f15776e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i10, boolean z10) {
        this.f15776e = bottomAppBar;
        this.f15773b = actionMenuView;
        this.f15774c = i10;
        this.f15775d = z10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f15772a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z10;
        if (!this.f15772a) {
            BottomAppBar bottomAppBar = this.f15776e;
            int i10 = bottomAppBar.f9018o0;
            if (i10 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i10 != 0) {
                bottomAppBar.f9018o0 = 0;
                bottomAppBar.getMenu().clear();
                bottomAppBar.k(i10);
            }
            bottomAppBar.C(this.f15773b, this.f15774c, this.f15775d, z10);
        }
    }
}
