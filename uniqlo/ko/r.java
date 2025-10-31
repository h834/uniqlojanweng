package ko;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import ko.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class r extends RecyclerView.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t.a f21715a;

    public r(t.a aVar) {
        this.f21715a = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(@NotNull RecyclerView rv, @NotNull MotionEvent e10) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (this.f21715a.f21729f.f38526a.size() > 1) {
            rv.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
        return false;
    }
}
