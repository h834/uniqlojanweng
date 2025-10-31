package v0;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* compiled from: ViewGroup.kt */
/* loaded from: classes.dex */
public final class l0 implements Iterator<View>, ns.a {

    /* renamed from: a, reason: collision with root package name */
    public int f32872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f32873b;

    public l0(ViewGroup viewGroup) {
        this.f32873b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f32872a < this.f32873b.getChildCount()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final View next() {
        int i10 = this.f32872a;
        this.f32872a = i10 + 1;
        View childAt = this.f32873b.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f32872a - 1;
        this.f32872a = i10;
        this.f32873b.removeViewAt(i10);
    }
}
