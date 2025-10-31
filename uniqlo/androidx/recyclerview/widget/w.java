package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView.n f5829a;

    /* renamed from: b, reason: collision with root package name */
    public int f5830b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f5831c = new Rect();

    public w(RecyclerView.n nVar) {
        this.f5829a = nVar;
    }

    public static w a(int i10, RecyclerView.n nVar) {
        if (i10 != 0) {
            if (i10 == 1) {
                return new v(nVar);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return new u(nVar);
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
        if (Integer.MIN_VALUE == this.f5830b) {
            return 0;
        }
        return l() - this.f5830b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i10);
}
