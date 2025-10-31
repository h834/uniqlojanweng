package fc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: ViewOffsetBehavior.java */
/* loaded from: classes2.dex */
public class h<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public i f13751a;

    /* renamed from: b, reason: collision with root package name */
    public int f13752b;

    public h() {
        this.f13752b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
        y(coordinatorLayout, v4, i10);
        if (this.f13751a == null) {
            this.f13751a = new i(v4);
        }
        i iVar = this.f13751a;
        View view = iVar.f13753a;
        iVar.f13754b = view.getTop();
        iVar.f13755c = view.getLeft();
        this.f13751a.a();
        int i11 = this.f13752b;
        if (i11 != 0) {
            this.f13751a.b(i11);
            this.f13752b = 0;
            return true;
        }
        return true;
    }

    public final int x() {
        i iVar = this.f13751a;
        if (iVar != null) {
            return iVar.f13756d;
        }
        return 0;
    }

    public void y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
        coordinatorLayout.r(v4, i10);
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13752b = 0;
    }
}
