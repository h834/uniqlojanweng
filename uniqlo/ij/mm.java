package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentMemberBinding.java */
/* loaded from: classes2.dex */
public abstract class mm extends h1.v {
    public static final /* synthetic */ int T = 0;

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final Toolbar D;

    @NonNull
    public final FrameLayout E;

    @NonNull
    public final CoordinatorLayout F;

    @NonNull
    public final RecyclerView G;

    @NonNull
    public final RecyclerView H;

    @NonNull
    public final uv I;

    @NonNull
    public final ProgressBar J;

    @NonNull
    public final is K;

    @NonNull
    public final TextView L;

    @NonNull
    public final sv M;
    public gl.j N;
    public Integer O;
    public Integer P;
    public Boolean Q;
    public gl.c R;
    public gl.c S;

    public mm(Object obj, View view, FrameLayout frameLayout, Toolbar toolbar, FrameLayout frameLayout2, CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, RecyclerView recyclerView2, uv uvVar, ProgressBar progressBar, is isVar, TextView textView, sv svVar) {
        super(9, view, obj);
        this.C = frameLayout;
        this.D = toolbar;
        this.E = frameLayout2;
        this.F = coordinatorLayout;
        this.G = recyclerView;
        this.H = recyclerView2;
        this.I = uvVar;
        this.J = progressBar;
        this.K = isVar;
        this.L = textView;
        this.M = svVar;
    }

    public abstract void n0(Integer num);

    public abstract void o0(Integer num);

    public abstract void p0(Boolean bool);

    public abstract void q0(gl.c cVar);

    public abstract void r0(gl.c cVar);

    public abstract void s0(gl.j jVar);
}
