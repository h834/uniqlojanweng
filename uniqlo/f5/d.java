package f5;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ViewPager2.java */
/* loaded from: classes.dex */
public final class d implements RecyclerView.p {
    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(@NonNull View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) oVar).width == -1 && ((ViewGroup.MarginLayoutParams) oVar).height == -1) {
        } else {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void a(@NonNull View view) {
    }
}
