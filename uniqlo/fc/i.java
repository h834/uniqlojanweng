package fc;

import android.view.View;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ViewOffsetHelper.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final View f13753a;

    /* renamed from: b, reason: collision with root package name */
    public int f13754b;

    /* renamed from: c, reason: collision with root package name */
    public int f13755c;

    /* renamed from: d, reason: collision with root package name */
    public int f13756d;

    public i(View view) {
        this.f13753a = view;
    }

    public final void a() {
        int i10 = this.f13756d;
        View view = this.f13753a;
        int top = i10 - (view.getTop() - this.f13754b);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f13755c));
    }

    public final boolean b(int i10) {
        if (this.f13756d != i10) {
            this.f13756d = i10;
            a();
            return true;
        }
        return false;
    }
}
