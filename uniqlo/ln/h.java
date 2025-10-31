package ln;

import an.o1;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import ln.f;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChildCategoryPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class h implements RecyclerView.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f.g f22662a;

    public h(f.g gVar) {
        this.f22662a = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(@NotNull RecyclerView rv, @NotNull MotionEvent e10) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(@NotNull RecyclerView rv, @NotNull MotionEvent e10) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e10, "e");
        int action = e10.getAction();
        f.g gVar = this.f22662a;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    gVar.f22651e.f1156y.c(o1.f1589a);
                    return false;
                }
            }
            gVar.f22651e.f1157z.c(o1.f1589a);
            return false;
        }
        gVar.f22651e.f1156y.c(o1.f1589a);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void b() {
    }
}
